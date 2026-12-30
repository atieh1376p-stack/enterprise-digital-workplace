import React, { useMemo, useState } from "react";
import { Box, Button, Flex, HStack, Text, useDisclosure } from "@chakra-ui/react";
import { useHistory } from "react-router-dom";
import {
  DashboardFooter,
  DashboardHeader,
  DashboardHero,
  DashboardModuleItem,
  DashboardModulesGrid,
  DashboardSidebar,
  DashboardSubModuleItem,
  NotificationItem,
  QuickStatItem,
} from "../components/dashboard_manager";

const quickStats: QuickStatItem[] = [
  { id: "online", label: "کاربران آنلاین", value: "۳۸", dotColor: "#4ADE80" },
  { id: "messages", label: "پیام‌های امروز", value: "۱,۲۴۰", dotColor: "#38BDF8" },
  { id: "status", label: "وضعیت سرویس", value: "پایدار", dotColor: "#A7F3D0" },
];

const initialNotifications: NotificationItem[] = [
  {
    id: "1",
    title: "۳ تیکت جدید در بخش پشتیبانی ثبت شد.",
    time: "۵ دقیقه پیش",
    unread: true,
  },
  {
    id: "2",
    title: "گزارش فعالیت هفتگی کاربران آماده است.",
    time: "۱ ساعت پیش",
    unread: true,
  },
];

const modules: DashboardModuleItem[] = [
  {
    id: "messenger",
    title: "پیام‌رسان",
    desc: "گفتگوهای سازمانی، کانال‌ها و ارسال فایل آنی",
    badge: "آنلاین",
    route: "/preview/chat",
    accent: "#1FA2B0",
    softBg: "rgba(31, 162, 176, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z" />
        <path d="M8 10h.01" strokeWidth="3" />
        <path d="M12 10h.01" strokeWidth="3" />
        <path d="M16 10h.01" strokeWidth="3" />
      </svg>
    ),
  },
  {
    id: "organization",
    title: "مدیریت سازمان",
    desc: "ساختار کلان سازمان، سیاست‌ها و هماهنگی بخش‌ها",
    badge: "مرکزی",
    route: "/admin/organization",
    accent: "#0F766E",
    softBg: "rgba(15, 118, 110, 0.12)",
    children: [
      { id: "org-overview", title: "نمای کلی سازمان", route: "/admin/organization" },
      { id: "org-policies", title: "سیاست‌ها و قوانین", route: "/admin/organization/policies" },
      { id: "org-branches", title: "شعب و دفاتر", route: "/admin/organization/branches" },
    ],
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M3 21h18" />
        <path d="M5 21V7l8-4v18" />
        <path d="M19 21V11l-6-4" />
        <path d="M9 9v.01" />
        <path d="M9 12v.01" />
        <path d="M9 15v.01" />
        <path d="M9 18v.01" />
      </svg>
    ),
  },
  {
    id: "users",
    title: "مدیریت کاربران",
    desc: "افزودن، ویرایش، وضعیت فعالیت و حساب‌های کاربری",
    badge: "۱۲۴ کاربر",
    route: "/admin/users",
    accent: "#0E7C86",
    softBg: "rgba(14, 124, 134, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M16 21v-2a4 4 0 0 0-4-4H6a4 4 0 0 0-4 4v2" />
        <circle cx="9" cy="7" r="4" />
        <path d="M22 21v-2a4 4 0 0 0-3-3.87" />
        <path d="M16 3.13a4 4 0 0 1 0 7.75" />
      </svg>
    ),
  },
  {
    id: "roles",
    title: "مدیریت نقش‌ها",
    desc: "تعریف سطح دسترسی‌ها و مجوزهای امنیتی سامانه",
    badge: "۶ نقش",
    route: "/admin/roles",
    accent: "#2563EB",
    softBg: "rgba(37, 99, 235, 0.10)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z" />
        <path d="m9 12 2 2 4-4" />
      </svg>
    ),
  },
  {
    id: "units",
    title: "واحدهای سازمانی",
    desc: "چارت سازمانی، دپارتمان‌ها و مدیریت تیم‌ها",
    badge: "۸ واحد",
    route: "/admin/units",
    accent: "#0891B2",
    softBg: "rgba(8, 145, 178, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <rect x="9" y="2" width="6" height="6" rx="1" />
        <rect x="2" y="16" width="6" height="6" rx="1" />
        <rect x="16" y="16" width="6" height="6" rx="1" />
        <path d="M5 16v-3a1 1 0 0 1 1-1h12a1 1 0 0 1 1 1v3" />
        <path d="M12 8v4" />
      </svg>
    ),
  },
  {
    id: "support",
    title: "پشتیبانی",
    desc: "تیکت‌های باز، درخواست‌های کاربران و پیگیری‌ها",
    badge: "۳ جدید",
    route: "/admin/support",
    accent: "#D97706",
    softBg: "rgba(217, 119, 6, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M3 18v-6a9 9 0 0 1 18 0v6" />
        <path d="M21 19a2 2 0 0 1-2 2h-1a2 2 0 0 1-2-2v-3a2 2 0 0 1 2-2h3zM3 19a2 2 0 0 0 2 2h1a2 2 0 0 0 2-2v-3a2 2 0 0 0-2-2H3z" />
      </svg>
    ),
  },
  {
    id: "surveys",
    title: "نظرسنجی‌ها",
    desc: "ساخت فرم، دریافت بازخورد و تحلیل پاسخ‌های تیم",
    badge: "۲ فعال",
    route: "/admin/surveys",
    accent: "#7C3AED",
    softBg: "rgba(124, 58, 237, 0.10)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M9 11l3 3L22 4" />
        <path d="M21 12v7a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h11" />
      </svg>
    ),
  },
  {
    id: "reports",
    title: "گزارش‌ها",
    desc: "آمار عملکرد، لاگ فعالیت‌ها و خروجی تحلیلی",
    badge: "به‌روز",
    route: "/admin/reports",
    accent: "#059669",
    softBg: "rgba(5, 150, 105, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <path d="M3 3v18h18" />
        <path d="m19 9-5 5-4-4-3 3" />
      </svg>
    ),
  },
  {
    id: "settings",
    title: "تنظیمات سامانه",
    desc: "پیکربندی عمومی، امنیت، نوتیفیکیشن‌ها و اتصال‌ها",
    route: "/admin/settings",
    accent: "#475569",
    softBg: "rgba(71, 85, 105, 0.12)",
    icon: (
      <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
        <circle cx="12" cy="12" r="3" />
        <path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1 0 2.83 2 2 0 0 1-2.83 0l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-2 2 2 2 0 0 1-2-2v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83 0 2 2 0 0 1 0-2.83l.06-.06a1.65 1.65 0 0 0 .33-1.82 1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1-2-2 2 2 0 0 1 2-2h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 0-2.83 2 2 0 0 1 2.83 0l.06.06a1.65 1.65 0 0 0 1.82.33H9a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 2-2 2 2 0 0 1 2 2v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 0 2 2 0 0 1 0 2.83l-.06.06a1.65 1.65 0 0 0-.33 1.82V9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 2 2 2 2 0 0 1-2 2h-.09a1.65 1.65 0 0 0-1.51 1z" />
      </svg>
    ),
  },
];

const AdminDashboardView = () => {
  const history = useHistory();
  const mobileMenu = useDisclosure();

  const [searchQuery, setSearchQuery] = useState("");
  const [activeModuleId, setActiveModuleId] = useState<string | undefined>(undefined);
  const [activeSubId, setActiveSubId] = useState<string | undefined>(undefined);
  const [notifications, setNotifications] =
    useState<NotificationItem[]>(initialNotifications);

  const filteredModules = useMemo(() => {
    const q = searchQuery.trim().toLowerCase();
    if (!q) return modules;

    return modules.filter(
      (item) =>
        item.title.toLowerCase().includes(q) ||
        item.desc.toLowerCase().includes(q)
    );
  }, [searchQuery]);

  const handleMarkAllNotificationsRead = () => {
    setNotifications((prev) =>
      prev.map((item) => ({ ...item, unread: false }))
    );
  };

  const handleClearNotifications = () => {
    setNotifications([]);
  };

  const handleLogout = () => {
    localStorage.removeItem("access_token");
    localStorage.removeItem("token");
    localStorage.removeItem("user");
    window.location.replace("/login");
  };

  const handleOpenMessenger = () => {
    history.push("/preview/chat");
  };

  const handleFooterNavigate = (route: string) => {
    const normalizedRoute = route === "/messenger" ? "/preview/chat" : route;
    history.push(normalizedRoute);
  };

  const handleSelectModule = (item: DashboardModuleItem) => {
    setActiveModuleId(item.id);
    setActiveSubId(undefined);
    if (item.route) {
      history.push(item.route);
    }
  };

  const handleSelectSubItem = (
    parent: DashboardModuleItem,
    sub: DashboardSubModuleItem
  ) => {
    setActiveModuleId(parent.id);
    setActiveSubId(sub.id);
    if (sub.route) {
      history.push(sub.route);
    }
  };

  return (
    <Flex
      minH="100vh"
      direction="column"
      dir="rtl"
      position="relative"
      overflow="hidden"
      bg="#F0F8F9"
      fontFamily="'Ossem', 'Vazirmatn', 'IRANSans', Tahoma, sans-serif"
      sx={{
        WebkitFontSmoothing: "antialiased",
        MozOsxFontSmoothing: "grayscale",
      }}
    >
      {/* هاله‌های نورانی ظریف پس‌زمینه */}
      <Box
        position="absolute"
        top="-120px"
        left="-120px"
        w="420px"
        h="420px"
        borderRadius="full"
        bg="radial-gradient(circle, rgba(31,162,176,0.18), transparent 70%)"
        pointerEvents="none"
      />
      <Box
        position="absolute"
        bottom="-140px"
        right="-100px"
        w="460px"
        h="460px"
        borderRadius="full"
        bg="radial-gradient(circle, rgba(70,203,212,0.16), transparent 70%)"
        pointerEvents="none"
      />

      <DashboardHeader
        userName="علیرضا محمدی"
        userRole="مدیر ارشد سامانه"
        searchQuery={searchQuery}
        notifications={notifications}
        onMarkAllNotificationsRead={handleMarkAllNotificationsRead}
        onClearNotifications={handleClearNotifications}
        onSearchChange={setSearchQuery}
        onOpenMessenger={handleOpenMessenger}
        onLogout={handleLogout}
      />

      <Flex
        flex="1"
        w="100%"
        maxW="1380px"
        mx="auto"
        px={{ base: 4, md: 8 }}
        py={{ base: 6, md: 8 }}
        gap={{ base: 0, lg: 6 }}
        position="relative"
        zIndex={1}
      >
        <DashboardSidebar
          items={modules}
          activeId={activeModuleId}
          activeSubId={activeSubId}
          onSelectItem={handleSelectModule}
          onSelectSubItem={handleSelectSubItem}
          isOpenMobile={mobileMenu.isOpen}
          onCloseMobile={mobileMenu.onClose}
        />

        <Box flex="1" minW={0}>
          {/* دکمه منوی کناری در موبایل و تبلت */}
          <HStack mb={4} display={{ base: "flex", lg: "none" }}>
            <Button
              size="sm"
              borderRadius="xl"
              bg="white"
              color="#0B3E44"
              border="1px solid rgba(14, 111, 121, 0.2)"
              onClick={mobileMenu.onOpen}
            >
              منوی بخش‌ها
            </Button>
          </HStack>

          <DashboardHero stats={quickStats} />

          {filteredModules.length > 0 ? (
            <DashboardModulesGrid
              items={filteredModules}
              onSelectModule={handleSelectModule}
            />
          ) : (
            <Box
              bg="rgba(255,255,255,0.85)"
              borderRadius="2xl"
              p={10}
              textAlign="center"
              border="1px dashed rgba(31,162,176,0.3)"
            >
              <Text fontWeight="700" color="#134E55" mb={1}>
                موردی با این عبارت پیدا نشد
              </Text>
              <Text fontSize="xs" color="#64748B">
                عبارت جستجو را تغییر دهید یا پاک کنید.
              </Text>
            </Box>
          )}
        </Box>
      </Flex>

      <DashboardFooter onNavigate={handleFooterNavigate} />
    </Flex>
  );
};

export default AdminDashboardView;