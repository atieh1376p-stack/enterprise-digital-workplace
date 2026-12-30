import React from "react";

export type QuickStatItem = {
  id: string;
  label: string;
  value: string;
  dotColor: string;
};

export type DashboardSubModuleItem = {
  id: string;
  title: string;
  route?: string;
};

export type DashboardModuleItem = {
  id: string;
  title: string;
  desc: string;
  badge?: string;
  route?: string;
  accent: string;
  softBg: string;
  icon: React.ReactNode;
  children?: DashboardSubModuleItem[];
};

export type NotificationItem = {
  id: string;
  title: string;
  time: string;
  unread?: boolean;
};

export type DashboardHeaderProps = {
  userName?: string;
  userRole?: string;
  userAvatar?: string;
  searchQuery?: string;
  notifications?: NotificationItem[];
  onMarkAllNotificationsRead?: () => void;
  onClearNotifications?: () => void;
  onSearchChange?: (value: string) => void;
  onOpenMessenger?: () => void;
  onLogout?: () => void;
  onProfileClick?: () => void;
  onSettingsClick?: () => void;
};

export type DashboardSidebarProps = {
  items: DashboardModuleItem[];
  activeId?: string;
  activeSubId?: string;
  onSelectItem?: (item: DashboardModuleItem) => void;
  onSelectSubItem?: (parent: DashboardModuleItem, sub: DashboardSubModuleItem) => void;
  isOpenMobile?: boolean;
  onCloseMobile?: () => void;
};

export type DashboardFooterProps = {
  brandName?: string;
  subtitle?: string;
  version?: string;
  onNavigate?: (route: string) => void;
};