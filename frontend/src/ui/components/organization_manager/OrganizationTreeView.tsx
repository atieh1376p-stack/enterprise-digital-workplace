import React, { useMemo, useRef, useState } from "react";
import {
  Badge,
  Box,
  Button,
  Collapse,
  Divider,
  Flex,
  HStack,
  IconButton,
  Input,
  InputGroup,
  InputRightElement,
  keyframes,
  Select,
  SimpleGrid,
  Text,
  useToast,
  VStack,
} from "@chakra-ui/react";
import { OrgNodeLevel, OrgTreeNode } from "./organization.types";

const FONT_STACK =
  '"Vazirmatn", "IBM Plex Sans Arabic", "IRANSansX", "Ossem", "Noto Sans Arabic", sans-serif';

const panelPopHighlight = keyframes`
  0% {
    opacity: 0.45;
    transform: translateX(-22px) scale(0.965);
    box-shadow: 0 0 0 0 rgba(31, 161, 175, 0.55), 0 18px 42px rgba(11, 62, 68, 0.14);
  }
  45% {
    opacity: 1;
    transform: translateX(4px) scale(1.022);
    box-shadow: 0 0 0 12px rgba(79, 209, 219, 0.26), 0 26px 56px rgba(15, 111, 122, 0.28);
  }
  75% {
    transform: translateX(-2px) scale(0.996);
  }
  100% {
    opacity: 1;
    transform: translateX(0) scale(1);
    box-shadow: 0 18px 42px rgba(11, 62, 68, 0.12);
  }
`;

const branchReveal = keyframes`
  0% {
    opacity: 0;
    transform: translateX(14px) scale(0.985);
  }
  100% {
    opacity: 1;
    transform: translateX(0) scale(1);
  }
`;

const softFloat = keyframes`
  0%, 100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-3px);
  }
`;

const levelMeta: Record<
  OrgNodeLevel,
  {
    childLabel: string;
    color: string;
    bg: string;
    border: string;
    accent: string;
    cardTint: string;
  }
> = {
  organization: {
    childLabel: "دانشگاه",
    color: "#09393F",
    bg: "#D5F2F5",
    border: "#7FCAD3",
    accent: "#0F6F7A",
    cardTint: "linear-gradient(135deg, #DDF4F7 0%, #FFFFFF 100%)",
  },
  university: {
    childLabel: "شعبه یا پردیس",
    color: "#075985",
    bg: "#E0F2FE",
    border: "#7DD3FC",
    accent: "#0284C7",
    cardTint: "linear-gradient(135deg, #E0F2FE 0%, #FFFFFF 100%)",
  },
  campus: {
    childLabel: "معاونت",
    color: "#9A3412",
    bg: "#FFEDD5",
    border: "#FDBA74",
    accent: "#EA580C",
    cardTint: "linear-gradient(135deg, #FFEDD5 0%, #FFFFFF 100%)",
  },
  vice_presidency: {
    childLabel: "گروه",
    color: "#065F46",
    bg: "#D1FAE5",
    border: "#6EE7B7",
    accent: "#059669",
    cardTint: "linear-gradient(135deg, #D1FAE5 0%, #FFFFFF 100%)",
  },
  department: {
    childLabel: "مرکز",
    color: "#1E40AF",
    bg: "#DBEAFE",
    border: "#93C5FD",
    accent: "#2563EB",
    cardTint: "linear-gradient(135deg, #E5EEFF 0%, #FFFFFF 100%)",
  },
  center: {
    childLabel: "واحد زیرمجموعه",
    color: "#5B21B6",
    bg: "#EDE9FE",
    border: "#C4B5FD",
    accent: "#7C3AED",
    cardTint: "linear-gradient(135deg, #EFE9FF 0%, #FFFFFF 100%)",
  },
};

const nextLevelMap: Record<OrgNodeLevel, OrgNodeLevel> = {
  organization: "university",
  university: "campus",
  campus: "vice_presidency",
  vice_presidency: "department",
  department: "center",
  center: "center",
};

const SelectChevron = () => (
  <svg
    width="14"
    height="14"
    viewBox="0 0 24 24"
    fill="none"
    stroke="#0F6F7A"
    strokeWidth="2.4"
    strokeLinecap="round"
    strokeLinejoin="round"
  >
    <path d="m6 9 6 6 6-6" />
  </svg>
);

const collectAllIds = (node: OrgTreeNode): string[] => {
  const ids = [node.id];
  node.children?.forEach((child) => ids.push(...collectAllIds(child)));
  return ids;
};

const collectStatsFromNode = (node: OrgTreeNode) => {
  let totalNodes = 1;
  let organizations = node.level === "organization" ? 1 : 0;
  let vicePresidencies = node.level === "vice_presidency" ? 1 : 0;
  let centers = node.level === "center" ? 1 : 0;

  for (const child of node.children ?? []) {
    const s = collectStatsFromNode(child);
    totalNodes += s.totalNodes;
    organizations += s.organizations;
    vicePresidencies += s.vicePresidencies;
    centers += s.centers;
  }

  return { totalNodes, organizations, vicePresidencies, centers };
};

const collectStats = (roots: OrgTreeNode[]) => {
  return roots.reduce(
    (acc, r) => {
      const s = collectStatsFromNode(r);
      return {
        totalNodes: acc.totalNodes + s.totalNodes,
        organizations: acc.organizations + s.organizations,
        vicePresidencies: acc.vicePresidencies + s.vicePresidencies,
        centers: acc.centers + s.centers,
      };
    },
    { totalNodes: 0, organizations: 0, vicePresidencies: 0, centers: 0 }
  );
};

const filterTree = (
  node: OrgTreeNode,
  query: string,
  levelFilter: string
): OrgTreeNode | null => {
  const q = query.trim().toLowerCase();
  const matchedChildren =
    node.children
      ?.map((child) => filterTree(child, q, levelFilter))
      .filter((c): c is OrgTreeNode => c !== null) ?? [];

  const title = (node.title ?? "").toLowerCase();
  const matchesQuery = !q || title.includes(q);
  const matchesLevel = levelFilter === "all" || node.level === levelFilter;

  if ((matchesQuery && matchesLevel) || matchedChildren.length > 0) {
    return { ...node, children: matchedChildren };
  }
  return null;
};

const findPath = (
  node: OrgTreeNode,
  targetId: string,
  acc: OrgTreeNode[] = []
): OrgTreeNode[] => {
  const next = [...acc, node];
  if (node.id === targetId) return next;
  for (const child of node.children ?? []) {
    const found = findPath(child, targetId, next);
    if (found.length) return found;
  }
  return [];
};

const findParentId = (
  node: OrgTreeNode,
  targetId: string,
  parentId: string | null = null
): string | null => {
  if (node.id === targetId) return parentId;
  for (const child of node.children ?? []) {
    const found = findParentId(child, targetId, node.id);
    if (found !== null) return found;
  }
  return null;
};

const findNodeById = (node: OrgTreeNode, id: string): OrgTreeNode | null => {
  if (node.id === id) return node;
  for (const child of node.children ?? []) {
    const found = findNodeById(child, id);
    if (found) return found;
  }
  return null;
};

const appendChildToTree = (
  node: OrgTreeNode,
  parentId: string,
  newChild: OrgTreeNode
): OrgTreeNode => {
  if (node.id === parentId) {
    return { ...node, children: [...(node.children ?? []), newChild] };
  }
  if (!node.children?.length) return node;
  return {
    ...node,
    children: node.children.map((c) => appendChildToTree(c, parentId, newChild)),
  };
};

const updateNodeInTree = (
  node: OrgTreeNode,
  targetId: string,
  patch: Partial<OrgTreeNode>
): OrgTreeNode => {
  if (node.id === targetId) {
    return { ...node, ...patch };
  }
  if (!node.children?.length) return node;
  return {
    ...node,
    children: node.children.map((c) => updateNodeInTree(c, targetId, patch)),
  };
};

const removeNodeFromTree = (
  node: OrgTreeNode,
  targetId: string
): OrgTreeNode => {
  if (!node.children?.length) return node;
  return {
    ...node,
    children: node.children
      .filter((c) => c.id !== targetId)
      .map((c) => removeNodeFromTree(c, targetId)),
  };
};

const TreeBranch = ({
  node,
  depth,
  expandedIds,
  selectedId,
  onToggle,
  onSelect,
}: {
  node: OrgTreeNode;
  depth: number;
  expandedIds: Record<string, boolean>;
  selectedId: string;
  onToggle: (id: string) => void;
  onSelect: (node: OrgTreeNode) => void;
}) => {
  const hasChildren = Boolean(node.children && node.children.length > 0);
  const isExpanded = Boolean(expandedIds[node.id]);
  const isSelected = selectedId === node.id;
  const meta = levelMeta[node.level] ?? levelMeta.department;

  return (
    <Box position="relative" animation={`${branchReveal} 0.34s ease-out`}>
      {depth > 0 && (
        <Box
          position="absolute"
          top="28px"
          right="-20px"
          w="20px"
          h="2.5px"
          bg={meta.border}
          borderRadius="full"
          pointerEvents="none"
        />
      )}

      <Flex
        position="relative"
        zIndex={1}
        align="center"
        justify="space-between"
        gap={4}
        px={5}
        py={3.5}
        borderRadius="22px"
        cursor="pointer"
        overflow="hidden"
        transition="all 0.24s cubic-bezier(0.22, 1, 0.36, 1)"
        background={
          isSelected
            ? `linear-gradient(135deg, ${meta.bg} 0%, #FFFFFF 100%)`
            : meta.cardTint
        }
        border="1.5px solid"
        borderColor={isSelected ? meta.accent : meta.border}
        boxShadow={
          isSelected
            ? `0 14px 30px ${meta.accent}2E, 0 0 0 3px ${meta.accent}1A`
            : "0 4px 14px rgba(11,62,68,0.06)"
        }
        _hover={{
          borderColor: meta.accent,
          transform: "translateX(-6px) scale(1.01)",
          boxShadow: `0 14px 28px ${meta.accent}24`,
        }}
        onClick={() => onSelect(node)}
      >
        <Box
          position="absolute"
          top="2px"
          bottom="2px"
          right={0}
          w="5px"
          borderTopRightRadius="22px"
          borderBottomRightRadius="22px"
          bg={meta.accent}
          opacity={isSelected ? 1 : 0.78}
        />

        <HStack spacing={3.5} minW={0}>
          {hasChildren ? (
            <Box
              as="button"
              type="button"
              w="32px"
              h="32px"
              borderRadius="xl"
              bg="#FFFFFF"
              color={meta.color}
              border={`1.5px solid ${meta.accent}66`}
              display="flex"
              alignItems="center"
              justifyContent="center"
              flexShrink={0}
              transform={isExpanded ? "rotate(90deg)" : "rotate(0deg)"}
              transition="transform 0.25s cubic-bezier(0.22, 1, 0.36, 1)"
              onClick={(e) => {
                e.stopPropagation();
                onToggle(node.id);
              }}
            >
              <svg
                width="14"
                height="14"
                viewBox="0 0 24 24"
                fill="none"
                stroke="currentColor"
                strokeWidth="2.6"
                strokeLinecap="round"
                strokeLinejoin="round"
              >
                <path d="m15 18-6-6 6-6" />
              </svg>
            </Box>
          ) : (
            <Flex
              w="32px"
              h="32px"
              borderRadius="xl"
              bg="#FFFFFF"
              border={`1.5px solid ${meta.accent}55`}
              align="center"
              justify="center"
              flexShrink={0}
            >
              <Box w="8px" h="8px" borderRadius="full" bg={meta.accent} />
            </Flex>
          )}

          <HStack spacing={2.5} minW={0} flexWrap="wrap">
            <Text
              fontSize={depth <= 1 ? "15px" : "14px"}
              fontWeight="800"
              color="#09393F"
              noOfLines={1}
            >
              {node.title}
            </Text>
            {node.status === "pending" && (
              <Badge
                bg="#FEF3C7"
                color="#92400E"
                borderRadius="full"
                fontSize="10px"
                px={2.5}
                py={0.5}
                fontWeight="700"
              >
                نیازمند بررسی
              </Badge>
            )}
          </HStack>
        </HStack>

        <HStack spacing={2.5} flexShrink={0}>
          {hasChildren && (
            <Badge
              bg="#FFFFFF"
              color="#35585E"
              border="1px solid #DCECEF"
              borderRadius="full"
              px={3}
              py={0.5}
              fontSize="10.5px"
              fontWeight="700"
              display={{ base: "none", sm: "inline-flex" }}
              style={{ fontVariantNumeric: "tabular-nums" }}
            >
              {node.children!.length.toLocaleString("fa-IR")} زیرمجموعه
            </Badge>
          )}
          {typeof node.membersCount === "number" && node.membersCount > 0 && (
            <Badge
              bg="#FFFFFF"
              color={meta.color}
              border={`1px solid ${meta.border}`}
              borderRadius="full"
              px={3}
              py={0.5}
              fontSize="11px"
              fontWeight="800"
              style={{ fontVariantNumeric: "tabular-nums" }}
            >
              {node.membersCount.toLocaleString("fa-IR")} نفر
            </Badge>
          )}
        </HStack>
      </Flex>

      {hasChildren && (
        <Collapse in={isExpanded} animateOpacity unmountOnExit>
          <VStack
            align="stretch"
            spacing={4}
            mt={4}
            mb={3}
            mr={{ base: 4, md: 6 }}
            pr={{ base: 4, md: 5 }}
            borderRight={`2.5px solid ${meta.accent}66`}
          >
            {node.children!.map((child) => (
              <TreeBranch
                key={child.id}
                node={child}
                depth={depth + 1}
                expandedIds={expandedIds}
                selectedId={selectedId}
                onToggle={onToggle}
                onSelect={onSelect}
              />
            ))}
          </VStack>
        </Collapse>
      )}
    </Box>
  );
};

export const OrganizationTreeView = ({
  root,
  roots,
}: {
  root?: OrgTreeNode;
  roots?: OrgTreeNode[];
}) => {
  const toast = useToast();
  const treeScrollRef = useRef<HTMLDivElement | null>(null);

  const initialRoots = useMemo<OrgTreeNode[]>(() => {
    if (roots && roots.length > 0) return roots;
    if (root) return [root];
    return [
      {
        id: "org-root",
        title: "سازمان",
        code: "",
        level: "organization",
        membersCount: 0,
        status: "active",
        children: [],
      },
    ];
  }, [root, roots]);

  const [treeRoots, setTreeRoots] = useState<OrgTreeNode[]>(initialRoots);
  const [query, setQuery] = useState("");
  const [levelFilter, setLevelFilter] = useState<string>("all");
  const [selectedId, setSelectedId] = useState<string>(initialRoots[0]?.id ?? "org-root");
  const [expandedIds, setExpandedIds] = useState<Record<string, boolean>>({
    [initialRoots[0]?.id ?? "org-root"]: true,
    "uni-main": true,
    "campus-tehran": true,
  });

  const [addMode, setAddMode] = useState<"child" | "organization">("child");
  const [newTitle, setNewTitle] = useState("");
  const [newMembers, setNewMembers] = useState("");

  const [isEditing, setIsEditing] = useState(false);
  const [editTitle, setEditTitle] = useState("");
  const [editMembers, setEditMembers] = useState("");

  const selectedNode = useMemo<OrgTreeNode>(() => {
    for (const r of treeRoots) {
      const found = findNodeById(r, selectedId);
      if (found) return found;
    }
    return treeRoots[0];
  }, [treeRoots, selectedId]);

  const isRootOrganization = treeRoots.some((r) => r.id === selectedNode?.id);
  const stats = useMemo(() => collectStats(treeRoots), [treeRoots]);

  const filteredRoots = useMemo<OrgTreeNode[]>(() => {
    return treeRoots
      .map((r) => filterTree(r, query, levelFilter))
      .filter((n): n is OrgTreeNode => n !== null);
  }, [treeRoots, query, levelFilter]);

  const breadcrumbPath = useMemo<OrgTreeNode[]>(() => {
    if (!selectedNode) return [];
    for (const r of treeRoots) {
      const path = findPath(r, selectedNode.id);
      if (path.length) return path;
    }
    return [selectedNode];
  }, [treeRoots, selectedNode]);

  const selectNode = (node: OrgTreeNode) => {
    setSelectedId(node.id);
    setIsEditing(false);
  };

  const scrollTreeBy = (deltaY: number) => {
    treeScrollRef.current?.scrollBy({ top: deltaY, behavior: "smooth" });
  };

  const startEdit = () => {
    if (!selectedNode) return;
    setEditTitle(selectedNode.title);
    setEditMembers(String(selectedNode.membersCount ?? 0));
    setIsEditing(true);
  };

  const handleSaveEdit = (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedNode || !editTitle.trim()) return;

    setTreeRoots((prev) =>
      prev.map((r) =>
        updateNodeInTree(r, selectedNode.id, {
          title: editTitle.trim(),
          membersCount: Math.max(0, Number(editMembers) || 0),
        })
      )
    );
    setIsEditing(false);
    toast({
      title: "تغییرات با موفقیت ثبت شد",
      description: `«${editTitle.trim()}» به‌روزرسانی شد.`,
      status: "success",
      duration: 2400,
      isClosable: true,
    });
  };

  const handleDeleteNode = () => {
    if (!selectedNode) return;
    if (isRootOrganization && treeRoots.length <= 1) {
      toast({
        title: "امکان حذف آخرین سازمان نیست",
        description: "حداقل یک سازمان باید در ساختار باقی بماند.",
        status: "error",
        duration: 2400,
        isClosable: true,
      });
      return;
    }

    const deletedTitle = selectedNode.title;

    if (isRootOrganization) {
      const remaining = treeRoots.filter((r) => r.id !== selectedNode.id);
      setTreeRoots(remaining);
      setSelectedId(remaining[0].id);
    } else {
      let fallbackId = treeRoots[0].id;
      for (const r of treeRoots) {
        const pId = findParentId(r, selectedNode.id);
        if (pId) {
          fallbackId = pId;
          break;
        }
      }
      setTreeRoots((prev) =>
        prev.map((r) => removeNodeFromTree(r, selectedNode.id))
      );
      setSelectedId(fallbackId);
    }

    setIsEditing(false);
    toast({
      title: "حذف شد",
      description: `«${deletedTitle}» و زیرمجموعه‌هایش حذف شدند.`,
      status: "warning",
      duration: 2600,
      isClosable: true,
    });
  };

  const handleCreateEntry = (e: React.FormEvent) => {
    e.preventDefault();
    if (!selectedNode || !newTitle.trim()) return;

    const membersNum = Math.max(0, Number(newMembers) || 0);

    if (addMode === "organization") {
      const newOrg: OrgTreeNode = {
        id: `org-${Date.now()}`,
        title: newTitle.trim(),
        code: "",
        level: "organization",
        membersCount: membersNum,
        status: "active",
        children: [],
      };

      setTreeRoots((prev) => [...prev, newOrg]);
      setExpandedIds((prev) => ({ ...prev, [newOrg.id]: true }));
      setSelectedId(newOrg.id);
      setNewTitle("");
      setNewMembers("");

      toast({
        title: "سازمان جدید اضافه شد",
        description: `«${newOrg.title}» به فهرست افزوده شد.`,
        status: "success",
        duration: 2600,
        isClosable: true,
      });
      return;
    }

    const childLevel = nextLevelMap[selectedNode.level] ?? "center";
    const created: OrgTreeNode = {
      id: `node-${Date.now()}`,
      title: newTitle.trim(),
      code: "",
      level: childLevel,
      membersCount: membersNum,
      status: "active",
      children: [],
    };

    setTreeRoots((prev) =>
      prev.map((r) => appendChildToTree(r, selectedNode.id, created))
    );
    setExpandedIds((prev) => ({ ...prev, [selectedNode.id]: true }));
    setNewTitle("");
    setNewMembers("");

    toast({
      title: "زیرمجموعه جدید ایجاد شد",
      description: `«${created.title}» زیرمجموعه «${selectedNode.title}» اضافه شد.`,
      status: "success",
      duration: 2600,
      isClosable: true,
    });
  };

  const handleToggle = (id: string) => {
    setExpandedIds((prev) => ({ ...prev, [id]: !prev[id] }));
  };

  const handleExpandAll = () => {
    const all: Record<string, boolean> = {};
    treeRoots.forEach((r) => {
      collectAllIds(r).forEach((id) => {
        all[id] = true;
      });
    });
    setExpandedIds(all);
  };

  const handleCollapseAll = () => {
    const rootsOnly: Record<string, boolean> = {};
    treeRoots.forEach((r) => {
      rootsOnly[r.id] = true;
    });
    setExpandedIds(rootsOnly);
  };

  const handleToggleStatus = () => {
    if (!selectedNode) return;
    setTreeRoots((prev) =>
      prev.map((r) =>
        updateNodeInTree(r, selectedNode.id, {
          status: selectedNode.status === "active" ? "pending" : "active",
        })
      )
    );
  };

  if (!selectedNode) return null;

  const activeMeta = levelMeta[selectedNode.level] ?? levelMeta.department;

  return (
    <VStack align="stretch" spacing={7} w="100%" dir="rtl" fontFamily={FONT_STACK}>
      <SimpleGrid columns={{ base: 2, lg: 4 }} spacing={5}>
        {[
          { label: "سازمان‌ها", value: stats.organizations, color: "#0F6F7A", bg: "#CFF1F5" },
          { label: "کل واحدها", value: stats.totalNodes, color: "#0284C7", bg: "#D6EEFF" },
          { label: "معاونت‌ها", value: stats.vicePresidencies, color: "#059669", bg: "#D1FAE5" },
          { label: "مراکز", value: stats.centers, color: "#7C3AED", bg: "#EDE9FE" },
        ].map((item, i) => (
          <Box
            key={item.label}
            position="relative"
            overflow="hidden"
            px={5}
            py={4.5}
            borderRadius="26px"
            background={`linear-gradient(135deg, ${item.bg} 0%, #FFFFFF 100%)`}
            border="1.5px solid rgba(15,111,122,0.18)"
            boxShadow="0 12px 28px rgba(11,62,68,0.08)"
            animation={`${softFloat} ${5.5 + i * 0.6}s ease-in-out infinite`}
          >
            <Box
              position="absolute"
              top={0}
              left={0}
              right={0}
              h="3.5px"
              bg={`linear-gradient(90deg, ${item.color}, #4FD1DB)`}
            />
            <Flex align="center" justify="space-between" gap={3}>
              <HStack spacing={2.5} minW={0}>
                <Box w="10px" h="10px" borderRadius="full" bg={item.color} flexShrink={0} />
                <Text fontSize="13px" fontWeight="700" color="#1C464D" noOfLines={1}>
                  {item.label}
                </Text>
              </HStack>
              <Text
                dir="ltr"
                fontSize="23px"
                fontWeight="900"
                color={item.color}
                style={{ fontVariantNumeric: "tabular-nums" }}
              >
                {item.value.toLocaleString("fa-IR")}
              </Text>
            </Flex>
          </Box>
        ))}
      </SimpleGrid>

      <Flex
        direction={{ base: "column", xl: "row" }}
        gap={{ base: 6, xl: 8 }}
        align="flex-start"
        w="100%"
      >
        <Box
          flex="1"
          minW={0}
          w="100%"
          background="linear-gradient(180deg, #E2F4F7 0%, #F4FBFD 100%)"
          borderRadius="32px"
          border="2px solid #A9D6DF"
          boxShadow="0 18px 44px rgba(11,62,68,0.1)"
          overflow="hidden"
        >
          <Box
            px={{ base: 4, md: 6 }}
            pt={{ base: 4, md: 5 }}
            pb={4}
            bg="#FFFFFF"
            borderBottom="1.5px solid #D3E8ED"
          >
            <Flex
              direction={{ base: "column", md: "row" }}
              justify="space-between"
              align={{ base: "stretch", md: "center" }}
              gap={3.5}
              mb={4}
            >
              <HStack flex="1" spacing={3} flexWrap={{ base: "wrap", sm: "nowrap" }}>
                <InputGroup maxW={{ base: "100%", sm: "320px" }}>
                  <InputRightElement pointerEvents="none" color="#0F6F7A">
                    <svg
                      width="16"
                      height="16"
                      viewBox="0 0 24 24"
                      fill="none"
                      stroke="currentColor"
                      strokeWidth="2.3"
                    >
                      <circle cx="11" cy="11" r="8" />
                      <path d="m21 21-4.3-4.3" />
                    </svg>
                  </InputRightElement>
                  <Input
                    value={query}
                    onChange={(e) => setQuery(e.target.value)}
                    placeholder="جستجو در نام واحد..."
                    bg="#F4FAFB"
                    color="#09393F"
                    borderColor="#C4DDE2"
                    _placeholder={{ color: "#718D93" }}
                    borderRadius="full"
                    fontSize="13px"
                    pr="38px"
                    _focus={{
                      bg: "#FFFFFF",
                      borderColor: "#1FA1AF",
                      boxShadow: "0 0 0 2px rgba(31,161,175,0.22)",
                    }}
                  />
                </InputGroup>

                <Select
                  value={levelFilter}
                  onChange={(e) => setLevelFilter(e.target.value)}
                  minW={{ base: "100%", sm: "160px" }}
                  maxW={{ base: "100%", sm: "175px" }}
                  bg="#F4FAFB"
                  color="#09393F"
                  borderColor="#C4DDE2"
                  borderRadius="full"
                  fontSize="12.5px"
                  fontWeight="700"
                  pr={3.5}
                  pl={8}
                  icon={<SelectChevron />}
                  iconSize="14px"
                  sx={{
                    "& option": {
                      backgroundColor: "#FFFFFF",
                      color: "#09393F",
                    },
                  }}
                >
                  <option value="all">همه موارد</option>
                  <option value="organization">سازمان</option>
                  <option value="university">دانشگاه</option>
                  <option value="campus">شعبه</option>
                  <option value="vice_presidency">معاونت</option>
                  <option value="department">گروه</option>
                  <option value="center">مرکز</option>
                </Select>
              </HStack>

              <HStack spacing={2.5} flexShrink={0}>
                <Button
                  size="sm"
                  borderRadius="xl"
                  bg="linear-gradient(135deg, #0F6F7A, #1FA1AF)"
                  color="white"
                  fontWeight="700"
                  transition="transform 0.2s ease"
                  _hover={{ transform: "translateY(-2px)", opacity: 0.96 }}
                  onClick={handleExpandAll}
                >
                  گسترش همه
                </Button>
                <Button
                  size="sm"
                  variant="outline"
                  borderRadius="xl"
                  bg="#FFFFFF"
                  borderColor="#C4DDE2"
                  color="#09393F"
                  fontWeight="700"
                  transition="transform 0.2s ease"
                  _hover={{ bg: "#E7F7F9", transform: "translateY(-2px)" }}
                  onClick={handleCollapseAll}
                >
                  جمع‌کردن همه
                </Button>
              </HStack>
            </Flex>

            <Flex
              align="center"
              justify="space-between"
              wrap="wrap"
              gap={2}
              px={4}
              py={2.5}
              borderRadius="xl"
              bg="#EAF6F8"
              border="1px solid #C4E2E8"
            >
              <Flex align="center" wrap="wrap" gap={1.5}>
                <Text fontSize="11.5px" fontWeight="700" color="#4D7378">
                  مسیر:
                </Text>
                {breadcrumbPath.map((item, idx) => (
                  <HStack key={item.id} spacing={1.5}>
                    <Text
                      fontSize="12px"
                      fontWeight={idx === breadcrumbPath.length - 1 ? "800" : "600"}
                      color={idx === breadcrumbPath.length - 1 ? "#0F6F7A" : "#294D54"}
                      cursor="pointer"
                      onClick={() => selectNode(item)}
                    >
                      {item.title}
                    </Text>
                    {idx < breadcrumbPath.length - 1 && (
                      <Text fontSize="11px" color="#94A3B8">
                        /
                      </Text>
                    )}
                  </HStack>
                ))}
              </Flex>

              <HStack spacing={1}>
                <IconButton
                  aria-label="اسکرول به بالا"
                  size="xs"
                  variant="ghost"
                  color="#0F6F7A"
                  _hover={{ bg: "#D4ECEF" }}
                  onClick={() => scrollTreeBy(-320)}
                  icon={
                    <svg width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5">
                      <path d="m18 15-6-6-6 6" />
                    </svg>
                  }
                />
                <IconButton
                  aria-label="اسکرول به پایین"
                  size="xs"
                  variant="ghost"
                  color="#0F6F7A"
                  _hover={{ bg: "#D4ECEF" }}
                  onClick={() => scrollTreeBy(320)}
                  icon={
                    <svg width="13" height="13" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5">
                      <path d="m6 9 6 6 6-6" />
                    </svg>
                  }
                />
              </HStack>
            </Flex>
          </Box>

          <Box
            ref={treeScrollRef}
            dir="ltr"
            maxH={{ base: "580px", xl: "calc(100vh - 280px)" }}
            overflowY="auto"
            overscrollBehavior="contain"
            scrollBehavior="smooth"
            px={{ base: 4, md: 6 }}
            py={{ base: 5, md: 6 }}
            sx={{
              scrollbarWidth: "auto",
              scrollbarColor: "rgba(15, 111, 122, 0.58) rgba(15, 111, 122, 0.09)",
              "&::-webkit-scrollbar": { width: "11px" },
              "&::-webkit-scrollbar-thumb": {
                background: "linear-gradient(180deg, #0F6F7A, #1FA1AF)",
                borderRadius: "999px",
                border: "2px solid #E2F4F7",
              },
              "&::-webkit-scrollbar-thumb:hover": {
                background: "#09393F",
              },
              "&::-webkit-scrollbar-track": {
                background: "rgba(15, 111, 122, 0.09)",
                borderRadius: "999px",
              },
            }}
          >
            <Box dir="rtl">
              {filteredRoots.length > 0 ? (
                <VStack align="stretch" spacing={4.5}>
                  {filteredRoots.map((orgRoot) => (
                    <TreeBranch
                      key={orgRoot.id}
                      node={orgRoot}
                      depth={0}
                      expandedIds={expandedIds}
                      selectedId={selectedNode.id}
                      onToggle={handleToggle}
                      onSelect={selectNode}
                    />
                  ))}
                </VStack>
              ) : (
                <Box py={12} textAlign="center" color="#5C7C82" fontSize="sm" fontWeight="500">
                  موردی منطبق با جستجو یا فیلتر پیدا نشد.
                </Box>
              )}
            </Box>
          </Box>
        </Box>

        <Box
          key={selectedNode.id}
          w={{ base: "100%", xl: "410px" }}
          flexShrink={0}
          position={{ base: "static", xl: "sticky" }}
          top="24px"
          background="linear-gradient(180deg, #F5FBF9 0%, #FFFFFF 100%)"
          borderRadius="32px"
          border="2px solid #67C5D0"
          boxShadow="0 18px 42px rgba(11,62,68,0.12)"
          overflow="hidden"
          animation={`${panelPopHighlight} 0.62s cubic-bezier(0.22, 1, 0.36, 1)`}
        >
          <Box
            px={6}
            pt={5}
            pb={6}
            background="linear-gradient(135deg, #094D56 0%, #0284C7 55%, #7C3AED 100%)"
            color="white"
          >
            <Flex align="center" justify="space-between" mb={3}>
              <Box
                w="10px"
                h="10px"
                borderRadius="full"
                bg="#6EE7B7"
                boxShadow="0 0 12px #6EE7B7"
              />

              <HStack spacing={1.5}>
                <IconButton
                  aria-label="ویرایش"
                  size="xs"
                  variant="ghost"
                  color="white"
                  _hover={{ bg: "rgba(255,255,255,0.22)", transform: "scale(1.1)" }}
                  onClick={startEdit}
                  icon={
                    <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.2">
                      <path d="M12 20h9" />
                      <path d="M16.5 3.5a2.1 2.1 0 0 1 3 3L7 19l-4 1 1-4Z" />
                    </svg>
                  }
                />
                {!(isRootOrganization && treeRoots.length <= 1) && (
                  <IconButton
                    aria-label="حذف"
                    size="xs"
                    variant="ghost"
                    color="#FEE2E2"
                    _hover={{ bg: "rgba(220,38,38,0.38)", color: "white", transform: "scale(1.1)" }}
                    onClick={handleDeleteNode}
                    icon={
                      <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.2">
                        <path d="M3 6h18" />
                        <path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6" />
                        <path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2" />
                      </svg>
                    }
                  />
                )}
              </HStack>
            </Flex>

            <Text fontSize="19px" fontWeight="800" lineHeight="1.35">
              {selectedNode.title}
            </Text>
          </Box>

          <Box px={6} py={6}>
            {isEditing ? (
              <Box as="form" onSubmit={handleSaveEdit} mb={5}>
                <Text fontSize="13px" fontWeight="800" color="#09393F" mb={3}>
                  ویرایش مشخصات
                </Text>
                <VStack spacing={3}>
                  <Input
                    size="sm"
                    borderRadius="xl"
                    bg="#FFFFFF"
                    color="#09393F"
                    borderColor="#C4DDE2"
                    value={editTitle}
                    onChange={(e) => setEditTitle(e.target.value)}
                    placeholder="عنوان"
                  />
                  <Input
                    size="sm"
                    borderRadius="xl"
                    bg="#FFFFFF"
                    color="#09393F"
                    borderColor="#C4DDE2"
                    type="number"
                    min={0}
                    value={editMembers}
                    onChange={(e) => setEditMembers(e.target.value)}
                    placeholder="تعداد اعضا"
                  />
                  <HStack w="100%" spacing={2.5}>
                    <Button
                      type="submit"
                      size="sm"
                      flex="1"
                      borderRadius="xl"
                      bg="#0F6F7A"
                      color="white"
                      fontWeight="700"
                      _hover={{ bg: "#0B5861" }}
                    >
                      ذخیره
                    </Button>
                    <Button
                      type="button"
                      size="sm"
                      variant="outline"
                      borderRadius="xl"
                      borderColor="#C4DDE2"
                      color="#09393F"
                      fontWeight="600"
                      onClick={() => setIsEditing(false)}
                    >
                      انصراف
                    </Button>
                  </HStack>
                </VStack>
              </Box>
            ) : (
              <VStack
                align="stretch"
                spacing={3}
                p={4}
                borderRadius="22px"
                bg="#EBF7F9"
                border="1px solid #C8E3E8"
                fontSize="12.5px"
              >
                <Flex justify="space-between">
                  <Text color="#5C7C82" fontWeight="500">اعضا</Text>
                  <Text fontWeight="800" color="#0F6F7A" style={{ fontVariantNumeric: "tabular-nums" }}>
                    {(selectedNode.membersCount ?? 0).toLocaleString("fa-IR")} نفر
                  </Text>
                </Flex>
                <Flex justify="space-between">
                  <Text color="#5C7C82" fontWeight="500">زیرمجموعه</Text>
                  <Text fontWeight="700" color="#09393F" style={{ fontVariantNumeric: "tabular-nums" }}>
                    {(selectedNode.children?.length ?? 0).toLocaleString("fa-IR")} مورد
                  </Text>
                </Flex>
                <Flex justify="space-between" align="center">
                  <Text color="#5C7C82" fontWeight="500">وضعیت</Text>
                  <Button
                    size="xs"
                    borderRadius="full"
                    fontWeight="700"
                    bg={selectedNode.status === "active" ? "#DCFCE7" : "#FEF3C7"}
                    color={selectedNode.status === "active" ? "#166534" : "#92400E"}
                    _hover={{ opacity: 0.9 }}
                    onClick={handleToggleStatus}
                  >
                    {selectedNode.status === "active" ? "فعال" : "در حال بررسی"}
                  </Button>
                </Flex>
              </VStack>
            )}

            <Divider my={5} borderColor="#DCECEF" />

            <HStack
              spacing={2}
              p={1.5}
              mb={4.5}
              borderRadius="xl"
              bg="#E7F4F6"
              border="1px solid #C4E0E6"
            >
              <Button
                type="button"
                size="xs"
                flex="1"
                borderRadius="lg"
                fontWeight="700"
                bg={addMode === "child" ? "#0F6F7A" : "transparent"}
                color={addMode === "child" ? "white" : "#09393F"}
                _hover={{ bg: addMode === "child" ? "#0F6F7A" : "#D3EBF0" }}
                onClick={() => setAddMode("child")}
              >
                زیرمجموعه جدید
              </Button>
              <Button
                type="button"
                size="xs"
                flex="1"
                borderRadius="lg"
                fontWeight="700"
                bg={addMode === "organization" ? "#0F6F7A" : "transparent"}
                color={addMode === "organization" ? "white" : "#09393F"}
                _hover={{ bg: addMode === "organization" ? "#0F6F7A" : "#D3EBF0" }}
                onClick={() => setAddMode("organization")}
              >
                + سازمان جدید
              </Button>
            </HStack>

            <Box as="form" onSubmit={handleCreateEntry}>
              <Text fontSize="13.5px" fontWeight="800" color="#09393F" mb={1}>
                {addMode === "organization"
                  ? "ثبت سازمان جدید"
                  : `افزودن ${activeMeta.childLabel}`}
              </Text>
              <Text fontSize="11px" color="#64748B" mb={3.5}>
                {addMode === "organization"
                  ? "در بالاترین سطح فهرست ثبت می‌شود."
                  : `زیرمجموعهٔ «${selectedNode.title}» ثبت می‌شود.`}
              </Text>

              <VStack spacing={3}>
                <Input
                  size="sm"
                  borderRadius="xl"
                  bg="#FFFFFF"
                  color="#09393F"
                  borderColor="#C4DDE2"
                  _placeholder={{ color: "#718D93" }}
                  placeholder={
                    addMode === "organization"
                      ? "نام سازمان جدید"
                      : `نام ${activeMeta.childLabel}`
                  }
                  value={newTitle}
                  onChange={(e) => setNewTitle(e.target.value)}
                />
                <Input
                  size="sm"
                  borderRadius="xl"
                  bg="#FFFFFF"
                  color="#09393F"
                  borderColor="#C4DDE2"
                  _placeholder={{ color: "#718D93" }}
                  placeholder="تعداد اعضا (اختیاری)"
                  type="number"
                  min={0}
                  value={newMembers}
                  onChange={(e) => setNewMembers(e.target.value)}
                />
                <Button
                  type="submit"
                  size="sm"
                  w="100%"
                  mt={1}
                  borderRadius="xl"
                  bg="linear-gradient(135deg, #0F6F7A, #1FA1AF)"
                  color="white"
                  fontWeight="700"
                  transition="all 0.2s ease"
                  _hover={{ transform: "translateY(-2px)", opacity: 0.96 }}
                  isDisabled={!newTitle.trim()}
                >
                  {addMode === "organization" ? "افزودن سازمان" : "افزودن به ساختار"}
                </Button>
              </VStack>
            </Box>
          </Box>
        </Box>
      </Flex>
    </VStack>
  );
};

export default OrganizationTreeView;