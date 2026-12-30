import React, { useState } from "react";
import {
  Badge,
  Box,
  Collapse,
  Drawer,
  DrawerBody,
  DrawerCloseButton,
  DrawerContent,
  DrawerHeader,
  DrawerOverlay,
  Flex,
  HStack,
  Text,
  VStack,
} from "@chakra-ui/react";
import {
  DashboardModuleItem,
  DashboardSidebarProps,
  DashboardSubModuleItem,
} from "./dashboard.types";

const SidebarList = ({
  items,
  activeId,
  activeSubId,
  onSelectItem,
  onSelectSubItem,
  onCloseMobile,
}: {
  items?: DashboardModuleItem[];
  activeId?: string;
  activeSubId?: string;
  onSelectItem?: (item: DashboardModuleItem) => void;
  onSelectSubItem?: (parent: DashboardModuleItem, sub: DashboardSubModuleItem) => void;
  onCloseMobile?: () => void;
}) => {
  const [openGroups, setOpenGroups] = useState<Record<string, boolean>>({});
  const safeItems = Array.isArray(items) ? items : [];

  const toggleGroup = (id: string) => {
    setOpenGroups((prev) => ({ ...prev, [id]: !prev[id] }));
  };

  return (
    <VStack align="stretch" spacing={2.5}>
      <Flex align="center" justify="space-between" px={3} pb={2}>
        <Text
          fontSize="11px"
          fontWeight="700"
          color="#4D7378"
          letterSpacing="-0.01em"
        >
          منوی دسترسی سریع
        </Text>
        <Box w="6px" h="6px" borderRadius="full" bg="#1FA2B0" opacity={0.7} />
      </Flex>

      {safeItems.map((item) => {
        const hasChildren = Boolean(item.children && item.children.length > 0);
        const isOpen = Boolean(openGroups[item.id]);
        const isActive = activeId === item.id;

        return (
          <Box key={item.id}>
            <Flex
              as="button"
              type="button"
              role="group"
              align="center"
              justify="space-between"
              w="100%"
              px={3.5}
              py={3}
              borderRadius="xl"
              textAlign="right"
              transition="all 0.2s ease"
              bg={
                isActive
                  ? "linear-gradient(135deg, rgba(14,111,121,0.16), rgba(31,162,176,0.24))"
                  : "transparent"
              }
              border="1px solid"
              borderColor={isActive ? "rgba(31,162,176,0.42)" : "transparent"}
              color={isActive ? "#09393F" : "#1E3A40"}
              _hover={{
                bg: "rgba(31, 162, 176, 0.12)",
                color: "#09393F",
                transform: "translateX(-2px)",
              }}
              onClick={() => {
                if (hasChildren) {
                  toggleGroup(item.id);
                  return;
                }
                onSelectItem?.(item);
              }}
            >
              <HStack spacing={3} minW={0}>
                <Flex
                  w="34px"
                  h="34px"
                  borderRadius="lg"
                  flexShrink={0}
                  align="center"
                  justify="center"
                  bg={isActive ? item.accent : item.softBg}
                  color={isActive ? "white" : item.accent}
                  transition="all 0.2s ease"
                  sx={{ "& svg": { width: "18px", height: "18px" } }}
                >
                  {item.icon}
                </Flex>

                <Text
                  fontSize="13px"
                  fontWeight={isActive ? "800" : "600"}
                  letterSpacing="-0.015em"
                  lineHeight="1.35"
                  noOfLines={1}
                >
                  {item.title}
                </Text>
              </HStack>

              <HStack spacing={1.5} flexShrink={0}>
                {item.badge && (
                  <Badge
                    bg={isActive ? "white" : item.softBg}
                    color={isActive ? "#0E6F79" : item.accent}
                    fontSize="10px"
                    px={2}
                    py={0.5}
                    borderRadius="full"
                    fontWeight="700"
                  >
                    {item.badge}
                  </Badge>
                )}

                {hasChildren && (
                  <Box
                    color="#4D7378"
                    transform={isOpen ? "rotate(180deg)" : "rotate(0deg)"}
                    transition="transform 0.2s ease"
                  >
                    <svg
                      width="14"
                      height="14"
                      viewBox="0 0 24 24"
                      fill="none"
                      stroke="currentColor"
                      strokeWidth="2.4"
                      strokeLinecap="round"
                      strokeLinejoin="round"
                    >
                      <path d="m6 9 6 6 6-6" />
                    </svg>
                  </Box>
                )}
              </HStack>
            </Flex>

            {hasChildren && (
              <Collapse in={isOpen} animateOpacity unmountOnExit>
                <VStack
                  align="stretch"
                  spacing={1.5}
                  mt={2}
                  mb={1}
                  mr={4}
                  pr={3}
                  borderRight="1.5px solid rgba(31, 162, 176, 0.28)"
                >
                  {item.children!.map((sub) => {
                    const isSubActive = activeSubId === sub.id;

                    return (
                      <Flex
                        key={sub.id}
                        as="button"
                        type="button"
                        align="center"
                        gap={2.5}
                        w="100%"
                        px={3}
                        py={2.2}
                        borderRadius="lg"
                        textAlign="right"
                        fontSize="12px"
                        fontWeight={isSubActive ? "700" : "500"}
                        letterSpacing="-0.01em"
                        color={isSubActive ? "#0E6F79" : "#456368"}
                        bg={isSubActive ? "rgba(31, 162, 176, 0.14)" : "transparent"}
                        transition="all 0.18s ease"
                        _hover={{
                          bg: "rgba(31, 162, 176, 0.09)",
                          color: "#09393F",
                        }}
                        onClick={() => {
                          onSelectSubItem?.(item, sub);
                          onCloseMobile?.();
                        }}
                      >
                        <Box
                          w="5px"
                          h="5px"
                          borderRadius="full"
                          bg={isSubActive ? "#1FA2B0" : "rgba(77, 115, 120, 0.45)"}
                          flexShrink={0}
                        />
                        <Text noOfLines={1}>{sub.title}</Text>
                      </Flex>
                    );
                  })}
                </VStack>
              </Collapse>
            )}
          </Box>
        );
      })}
    </VStack>
  );
};

const DashboardSidebar = ({
  items,
  activeId,
  activeSubId,
  onSelectItem,
  onSelectSubItem,
  isOpenMobile = false,
  onCloseMobile,
}: DashboardSidebarProps) => {
  return (
    <>
      <Box
        as="aside"
        dir="rtl"
        display={{ base: "none", lg: "block" }}
        w="276px"
        flexShrink={0}
        position="sticky"
        top="108px"
        alignSelf="flex-start"
        bg="rgba(255, 255, 255, 0.9)"
        backdropFilter="blur(18px)"
        borderRadius="3xl"
        border="1px solid rgba(14, 111, 121, 0.18)"
        boxShadow="0 16px 38px rgba(11, 62, 68, 0.08)"
        p={4}
        fontFamily="'Ossem', 'Vazirmatn', 'IRANSans', Tahoma, sans-serif"
        sx={{
          WebkitFontSmoothing: "antialiased",
          MozOsxFontSmoothing: "grayscale",
        }}
      >
        <SidebarList
          items={items}
          activeId={activeId}
          activeSubId={activeSubId}
          onSelectItem={onSelectItem}
          onSelectSubItem={onSelectSubItem}
        />
      </Box>

      <Drawer
        isOpen={isOpenMobile}
        placement="right"
        onClose={() => onCloseMobile?.()}
      >
        <DrawerOverlay backdropFilter="blur(4px)" />
        <DrawerContent
          dir="rtl"
          bg="#F4FBFC"
          fontFamily="'Ossem', 'Vazirmatn', 'IRANSans', Tahoma, sans-serif"
        >
          <DrawerCloseButton left="14px" right="auto" top="14px" />
          <DrawerHeader
            borderBottom="1px solid rgba(14, 111, 121, 0.14)"
            color="#0B3E44"
            fontSize="md"
            fontWeight="800"
          >
            بخش‌های سامانه
          </DrawerHeader>
          <DrawerBody p={4}>
            <SidebarList
              items={items}
              activeId={activeId}
              activeSubId={activeSubId}
              onSelectItem={(item) => {
                onSelectItem?.(item);
                if (!item.children?.length) {
                  onCloseMobile?.();
                }
              }}
              onSelectSubItem={onSelectSubItem}
              onCloseMobile={onCloseMobile}
            />
          </DrawerBody>
        </DrawerContent>
      </Drawer>
    </>
  );
};

export default DashboardSidebar;