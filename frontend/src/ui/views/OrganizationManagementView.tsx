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
  Portal,
  Text,
  VStack,
} from "@chakra-ui/react";
import { useHistory, useLocation } from "react-router-dom";
import {
  DashboardHeader,
  DashboardFooter,
  NotificationItem,
} from "../components/dashboard_manager";
import type { DashboardModuleItem } from "../components/dashboard_manager/dashboard.types";
import {
  OrganizationTreeView,
  organizationTreeData,
} from "../components/organization_manager";

const FONT_STACK =
  '"Vazirmatn", "IBM Plex Sans Arabic", "IRANSansX", "Ossem", "Noto Sans Arabic", sans-serif';

const initialNotifications: NotificationItem[] = [
  { id: "1", title: "۳ تیکت جدید در بخش پشتیبانی ثبت شد.", time: "۵ دقیقه پیش", unread: true },
  { id: "2", title: "گزارش فعالیت هفتگی کاربران آماده است.", time: "۱ ساعت پیش", unread: true },
];

type SidebarSection = {
  id: string;
  label: string;
  items: DashboardModuleItem[];
};

const sidebarSections: SidebarSection[] = [
  {
    id: "main",
    label: "ناوبری اصلی",
    items: [
      {
        id: "dashboard",
        title: "داشبورد مدیریت",
        accent: "#0E6F79",
        softBg: "#DFF5F7",
        route: "/dashboard",
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <rect x="3" y="3" width="8" height="8" rx="2" />
            <rect x="13" y="3" width="8" height="5" rx="2" />
            <rect x="13" y="10" width="8" height="11" rx="2" />
            <rect x="3" y="13" width="8" height="8" rx="2" />
          </svg>
        ),
      },
      {
        id: "messenger",
        title: "پیام‌رسان",
        accent: "#0D9488",
        softBg: "#CCFBF1",
        badge: "آنلاین",
        route: "/preview/chat",
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z" />
          </svg>
        ),
      },
    ],
  },
  {
    id: "org",
    label: "مدیریت سازمان",
    items: [
      {
        id: "organization",
        title: "مدیریت سازمان",
        accent: "#0F6F7A",
        softBg: "#D5F2F5",
        badge: "مرکزی",
        route: "/admin/organization",
        children: [
          { id: "org-tree", title: "ساختار سازمانی", route: "/admin/organization" },
          { id: "org-branches", title: "شعب و پردیس‌ها", route: "/admin/organization/branches" },
          { id: "org-policies", title: "قوانین و سیاست‌ها", route: "/admin/organization/policies" },
        ],
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <path d="M3 21h18" />
            <path d="M5 21V7l7-4 7 4v14" />
          </svg>
        ),
      },
      {
        id: "org-units",
        title: "واحدهای سازمانی",
        accent: "#0284C7",
        softBg: "#E0F2FE",
        badge: "۸ واحد",
        route: "/admin/organization/branches",
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <rect x="9" y="3" width="6" height="5" rx="1" />
            <path d="M12 8v4M5 12h14M5 12v4M12 12v4M19 12v4" />
          </svg>
        ),
      },
    ],
  },
  {
    id: "ops",
    label: "پایش و تنظیمات",
    items: [
      {
        id: "users",
        title: "مدیریت کاربران",
        accent: "#0E6F79",
        softBg: "#DCF5F8",
        badge: "۱۲۴ کاربر",
        route: "/admin/users",
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" />
            <circle cx="9" cy="7" r="4" />
          </svg>
        ),
      },
      {
        id: "settings",
        title: "تنظیمات سامانه",
        accent: "#475569",
        softBg: "#F1F5F9",
        route: "/settings/",
        icon: (
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1">
            <circle cx="12" cy="12" r="3" />
          </svg>
        ),
      },
    ],
  },
];

const HoverHamburgerSlot = ({
  sections,
  activeId,
  activeSubId,
  onNavigate,
}: {
  sections: SidebarSection[];
  activeId: string;
  activeSubId: string;
  onNavigate: (route: string) => void;
}) => {
  const [isOpen, setIsOpen] = useState(false);
  const [openGroups, setOpenGroups] = useState<Record<string, boolean>>({});
  const closeTimerRef = useRef<number | null>(null);

  const openMenu = () => {
    if (closeTimerRef.current) {
      window.clearTimeout(closeTimerRef.current);
      closeTimerRef.current = null;
    }
    setIsOpen(true);
  };

  const scheduleClose = () => {
    if (closeTimerRef.current) window.clearTimeout(closeTimerRef.current);
    closeTimerRef.current = window.setTimeout(() => setIsOpen(false), 180);
  };

  const toggleGroup = (id: string) => {
    setOpenGroups((prev) => ({ ...prev, [id]: !prev[id] }));
  };

  return (
    <Box
      display={{ base: "none", lg: "flex" }}
      flexDirection="column"
      alignItems="flex-start"
      w="260px"
      flexShrink={0}
      minH="520px"
      position="relative"
      onMouseLeave={scheduleClose}
    >
      <Box onMouseEnter={openMenu}>
        <IconButton
          aria-label="باز کردن منوی دسترسی سریع"
          size="md"
          w="46px"
          h="46px"
          borderRadius="2xl"
          background="linear-gradient(145deg, #FFFFFF 0%, #EEF8FA 100%)"
          color="#0F6F7A"
          border="1.5px solid #9BD0D9"
          boxShadow="0 10px 24px rgba(15, 111, 122, 0.12)"
          transition="all 0.2s ease"
          _hover={{
            background: "linear-gradient(145deg, #168C9B 0%, #24B0BE 100%)",
            color: "white",
            borderColor: "transparent",
            transform: "translateY(-1px) scale(1.03)",
          }}
          onClick={() => setIsOpen((prev) => !prev)}
          icon={
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.4" strokeLinecap="round">
              <path d="M3 6h18" />
              <path d="M3 12h18" />
              <path d="M3 18h18" />
            </svg>
          }
        />
      </Box>

      {isOpen && (
        <Portal>
          <Box
            position="fixed"
            top="205px"
            right={{ lg: "32px", xl: "40px" }}
            w="276px"
            maxH="calc(100vh - 230px)"
            overflowY="auto"
            dir="rtl"
            zIndex={1500}
            background="linear-gradient(180deg, #FFFFFF 0%, #F4FAFB 100%)"
            backdropFilter="blur(18px)"
            borderRadius="28px"
            border="1.5px solid #9BD0D9"
            boxShadow="0 22px 52px rgba(15, 111, 122, 0.2)"
            px={4}
            py={5}
            fontFamily={FONT_STACK}
            onMouseEnter={openMenu}
            onMouseLeave={scheduleClose}
          >
            <VStack align="stretch" spacing={4.5}>
              {sections.map((section, sIdx) => (
                <Box key={section.id}>
                  {sIdx > 0 && <Divider mb={4} borderColor="#DCECEF" />}
                  <Text fontSize="11px" fontWeight="800" color="#4E737A" px={2} mb={2}>
                    {section.label}
                  </Text>
                  <VStack align="stretch" spacing={1.5}>
                    {section.items.map((item) => {
                      const hasChildren = Boolean(item.children?.length);
                      const isGroupOpen = Boolean(openGroups[item.id]) || item.id === activeId;
                      const isActive = activeId === item.id;

                      return (
                        <Box key={item.id}>
                          <Flex
                            as="button"
                            type="button"
                            align="center"
                            justify="space-between"
                            w="100%"
                            px={2.5}
                            py={2.2}
                            borderRadius="xl"
                            textAlign="right"
                            bg={isActive ? "rgba(31, 161, 175, 0.14)" : "transparent"}
                            color="#09393F"
                            _hover={{ bg: "rgba(31, 161, 175, 0.1)" }}
                            onClick={() => {
                              if (hasChildren) return toggleGroup(item.id);
                              if (item.route) {
                                setIsOpen(false);
                                onNavigate(item.route);
                              }
                            }}
                          >
                            <HStack spacing={2.5} minW={0}>
                              <Flex
                                w="30px"
                                h="30px"
                                borderRadius="lg"
                                align="center"
                                justify="center"
                                bg={isActive ? item.accent : item.softBg}
                                color={isActive ? "white" : item.accent}
                                sx={{ "& svg": { width: "16px", height: "16px" } }}
                              >
                                {item.icon}
                              </Flex>
                              <Text fontSize="12.5px" fontWeight={isActive ? "800" : "600"} noOfLines={1}>
                                {item.title}
                              </Text>
                            </HStack>
                            {item.badge && (
                              <Badge bg={item.softBg} color={item.accent} fontSize="9.5px" px={2} borderRadius="full">
                                {item.badge}
                              </Badge>
                            )}
                          </Flex>

                          {hasChildren && (
                            <Collapse in={isGroupOpen} animateOpacity unmountOnExit>
                              <VStack
                                align="stretch"
                                spacing={1}
                                mt={1.5}
                                mr={4}
                                pr={2.5}
                                borderRight="1.5px solid rgba(31, 161, 175, 0.3)"
                              >
                                {item.children!.map((sub) => (
                                  <Flex
                                    key={sub.id}
                                    as="button"
                                    type="button"
                                    px={2.5}
                                    py={1.8}
                                    borderRadius="lg"
                                    fontSize="11.5px"
                                    fontWeight={activeSubId === sub.id ? "700" : "500"}
                                    color={activeSubId === sub.id ? "#0F6F7A" : "#456368"}
                                    _hover={{ bg: "rgba(31, 161, 175, 0.09)" }}
                                    onClick={() => {
                                      if (sub.route) {
                                        setIsOpen(false);
                                        onNavigate(sub.route);
                                      }
                                    }}
                                  >
                                    {sub.title}
                                  </Flex>
                                ))}
                              </VStack>
                            </Collapse>
                          )}
                        </Box>
                      );
                    })}
                  </VStack>
                </Box>
              ))}
            </VStack>
          </Box>
        </Portal>
      )}
    </Box>
  );
};

const OrganizationManagementView = () => {
  const history = useHistory();
  const location = useLocation();

  const [searchQuery, setSearchQuery] = useState("");
  const [notifications, setNotifications] = useState<NotificationItem[]>(initialNotifications);

  const sectionMeta = useMemo(() => {
    if (location.pathname.endsWith("/policies")) {
      return {
        activeSubId: "org-policies",
        badge: "قوانین و ضوابط",
        title: "سیاست‌ها و قوانین سازمان",
        subtitle: "ضوابط ساختاری، مجوزها و آیین‌نامه‌های زیرمجموعه‌ها",
      };
    }
    if (location.pathname.endsWith("/branches")) {
      return {
        activeSubId: "org-branches",
        badge: "شعب فعال",
        title: "شعب و دفاتر سازمانی",
        subtitle: "مدیریت پردیس‌ها، معاونت‌ها، گروه‌ها و مراکز تابعه",
      };
    }
    return {
      activeSubId: "org-tree",
      badge: "ساختار درختی",
      title: "مدیریت سازمان",
      subtitle: "مدیریت سلسله‌مراتب دانشگاه‌ها، معاونت‌ها، گروه‌ها و مراکز",
    };
  }, [location.pathname]);

  const handleNavigate = (route: string) => {
    history.push(route === "/messenger" ? "/preview/chat" : route);
  };

  const handleLogout = () => {
    localStorage.removeItem("access_token");
    localStorage.removeItem("token");
    localStorage.removeItem("user");
    window.location.replace("/login");
  };

  const rootsProp = useMemo(() => (organizationTreeData ? [organizationTreeData] : []), []);

  return (
    <Flex
      minH="100vh"
      direction="column"
      dir="rtl"
      background="radial-gradient(circle at 88% 12%, rgba(224, 244, 247, 0.85) 0%, transparent 45%), linear-gradient(155deg, #F3F9FA 0%, #E7F2F5 52%, #DCEBEF 100%)"
      fontFamily={FONT_STACK}
    >
      <DashboardHeader
        userName="علیرضا محمدی"
        userRole="مدیر ارشد سامانه"
        searchQuery={searchQuery}
        notifications={notifications}
        onMarkAllNotificationsRead={() => setNotifications((p) => p.map((i) => ({ ...i, unread: false })))}
        onClearNotifications={() => setNotifications([])}
        onSearchChange={setSearchQuery}
        onOpenMessenger={() => history.push("/preview/chat")}
        onLogout={handleLogout}
      />

      <Box flex="1" w="100%" px={{ base: 4, md: 7, xl: 10 }} py={{ base: 6, md: 8 }}>
        {/* بنر هدر فیروزه‌ایِ روشن و هماهنگ با بقیهٔ کارت‌ها */}
        <Flex
          align={{ base: "flex-start", md: "center" }}
          justify="space-between"
          direction={{ base: "column", md: "row" }}
          mb={8}
          gap={5}
          px={{ base: 5, md: 7 }}
          py={{ base: 5, md: 6 }}
          borderRadius="30px"
          background="linear-gradient(125deg, #147D8A 0%, #1FA1AF 55%, #37B9C5 100%)"
          border="1px solid rgba(255, 255, 255, 0.35)"
          color="white"
          boxShadow="0 16px 36px rgba(20, 125, 138, 0.2)"
        >
          <Box>
            <HStack spacing={3} mb={2} flexWrap="wrap">
              <Text fontSize={{ base: "21px", md: "26px" }} fontWeight="900" lineHeight="1.3">
                {sectionMeta.title}
              </Text>
              <Badge
                bg="rgba(255, 255, 255, 0.22)"
                color="#FFFFFF"
                border="1px solid rgba(255, 255, 255, 0.35)"
                borderRadius="full"
                px={3}
                py={0.5}
                fontSize="11px"
              >
                {sectionMeta.badge}
              </Badge>
            </HStack>
            <Text fontSize="13px" color="#E8FAFC" fontWeight="500">
              {sectionMeta.subtitle}
            </Text>
          </Box>

          <Button
            size="md"
            h="42px"
            px={5}
            borderRadius="2xl"
            bg="#FFFFFF"
            color="#0F6F7A"
            fontWeight="800"
            fontSize="13px"
            boxShadow="0 8px 20px rgba(9, 57, 63, 0.12)"
            _hover={{ bg: "#F2FBFD", transform: "translateY(-1px)" }}
            onClick={() => history.push("/dashboard")}
          >
            بازگشت به داشبورد
          </Button>
        </Flex>

        <Flex align="flex-start" gap={{ base: 6, lg: 8 }} w="100%">
          <HoverHamburgerSlot
            sections={sidebarSections}
            activeId="organization"
            activeSubId={sectionMeta.activeSubId}
            onNavigate={handleNavigate}
          />

          <Box flex="1" minW={0}>
            <OrganizationTreeView roots={rootsProp} />
          </Box>
        </Flex>
      </Box>

      <DashboardFooter onNavigate={handleNavigate} />
    </Flex>
  );
};

export default OrganizationManagementView;