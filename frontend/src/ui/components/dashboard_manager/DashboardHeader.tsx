import React, { useState } from "react";
import {
  Avatar,
  Box,
  Button,
  Divider,
  Flex,
  FormControl,
  FormLabel,
  HStack,
  IconButton,
  Image,
  Input,
  InputGroup,
  InputRightElement,
  Menu,
  MenuButton,
  MenuDivider,
  MenuItem,
  MenuList,
  Modal,
  ModalBody,
  ModalCloseButton,
  ModalContent,
  ModalFooter,
  ModalHeader,
  ModalOverlay,
  Popover,
  PopoverArrow,
  PopoverBody,
  PopoverContent,
  PopoverHeader,
  PopoverTrigger,
  Switch,
  Text,
  useDisclosure,
  VStack,
} from "@chakra-ui/react";
import { DashboardHeaderProps, NotificationItem } from "./dashboard.types";

const defaultNotifications: NotificationItem[] = [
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

const DashboardHeader = ({
  userName = "علیرضا محمدی",
  userRole = "مدیر ارشد سامانه",
  userAvatar,
  searchQuery = "",
  notifications,
  onMarkAllNotificationsRead,
  onClearNotifications,
  onSearchChange,
  onOpenMessenger,
  onLogout,
  onProfileClick,
  onSettingsClick,
}: DashboardHeaderProps) => {
  const [localNotifications, setLocalNotifications] =
    useState<NotificationItem[]>(defaultNotifications);

  const [systemAlerts, setSystemAlerts] = useState(true);

  const profileModal = useDisclosure();
  const settingsModal = useDisclosure();

  const activeNotifications = notifications ?? localNotifications;
  const hasUnread = activeNotifications.some((n) => n.unread);

  const handleMarkAllRead = () => {
    if (onMarkAllNotificationsRead) {
      onMarkAllNotificationsRead();
      return;
    }
    setLocalNotifications((prev) => prev.map((item) => ({ ...item, unread: false })));
  };

  const handleClearAll = () => {
    if (onClearNotifications) {
      onClearNotifications();
      return;
    }
    if (!notifications) {
      setLocalNotifications([]);
    }
  };

  const handleOpenProfile = () => {
    profileModal.onOpen();
    onProfileClick?.();
  };

  const handleOpenSettings = () => {
    settingsModal.onOpen();
    onSettingsClick?.();
  };

  const handleLogout = () => {
    if (onLogout) {
      onLogout();
      return;
    }
    localStorage.removeItem("access_token");
    localStorage.removeItem("token");
    localStorage.removeItem("user");
    window.location.replace("/login");
  };

  return (
    <>
      {/* فضای رزرو شده برای اینکه هدر ثابت روی محتوای ابتدایی نیفتد */}
      <Box h={{ base: "78px", md: "88px" }} flexShrink={0} />

      <Box
        as="header"
        position="fixed"
        top={0}
        left={0}
        right={0}
        zIndex={1000}
        dir="rtl"
        background="linear-gradient(180deg, rgba(226, 245, 248, 0.96) 0%, rgba(244, 251, 252, 0.93) 100%)"
        backdropFilter="blur(22px)"
        borderBottom="1px solid rgba(14, 111, 121, 0.18)"
        boxShadow="0 10px 35px rgba(11, 62, 68, 0.1)"
        fontFamily="'Ossem', Tahoma, sans-serif"
      >
        {/* خط نورانی ظریف در پایین هدر */}
        <Box
          position="absolute"
          bottom={0}
          left={0}
          right={0}
          h="2.5px"
          bg="linear-gradient(90deg, transparent 0%, #1FA2B0 25%, #48CCD5 50%, #1FA2B0 75%, transparent 100%)"
          opacity={0.9}
          pointerEvents="none"
        />

        <Flex
          maxW="1380px"
          mx="auto"
          h={{ base: "78px", md: "88px" }}
          px={{ base: 4, md: 8 }}
          align="center"
          justify="space-between"
          gap={{ base: 3, md: 5 }}
        >
          {/* ================= سمت راست: لوگو واضح و عنوان بدون EDW ================= */}
          <HStack spacing={4} flexShrink={0} cursor="pointer" role="group">
            <Flex
              w={{ base: "52px", md: "60px" }}
              h={{ base: "52px", md: "60px" }}
              borderRadius="2xl"
              bg="white"
              border="1.5px solid rgba(31, 162, 176, 0.28)"
              boxShadow="0 8px 20px rgba(14, 111, 121, 0.12)"
              align="center"
              justify="center"
              p={1.5}
              overflow="hidden"
              transition="all 0.25s ease"
              _groupHover={{
                transform: "translateY(-1px) scale(1.03)",
                borderColor: "#1FA2B0",
                boxShadow: "0 12px 24px rgba(14, 111, 121, 0.2)",
              }}
            >
              <Image
                src="/talkie-logo.png"
                alt="لوگوی سامانه"
                w="100%"
                h="100%"
                objectFit="contain"
                fallback={
                  <Text
                    fontSize="xs"
                    fontWeight="900"
                    bgGradient="linear(to-br, #0E6F79, #1FA2B0)"
                    bgClip="text"
                  >
                    LOGO
                  </Text>
                }
              />
            </Flex>

            <VStack align="flex-start" spacing={1.5} display={{ base: "none", sm: "flex" }}>
              <HStack
                spacing={1.5}
                px={3.5}
                py={1.5}
                borderRadius="full"
                background="linear-gradient(135deg, #0E6F79 0%, #1FA2B0 100%)"
                boxShadow="0 4px 12px rgba(31, 162, 176, 0.28)"
              >
                <Box w="7px" h="7px" borderRadius="full" bg="#A7F3D0" />
                <Text fontSize="12px" fontWeight="800" color="white" lineHeight="1">
                  پنل مدیریت
                </Text>
              </HStack>

              <Text fontSize="13.5px" fontWeight="700" color="#0B3E44" lineHeight="1.3">
                سامانه دیجیتال سازمانی
              </Text>
            </VStack>
          </HStack>

          {/* ================= وسط: نوار جستجو ================= */}
          <Box flex="1" maxW="460px" display={{ base: "none", lg: "block" }}>
            <InputGroup size="lg">
              <InputRightElement
                h="48px"
                w="46px"
                right="2px"
                pointerEvents="none"
                color="#0E6F79"
              >
                <svg
                  width="19"
                  height="19"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2.3"
                  strokeLinecap="round"
                  strokeLinejoin="round"
                >
                  <circle cx="11" cy="11" r="8" />
                  <path d="m21 21-4.3-4.3" />
                </svg>
              </InputRightElement>

              <Input
                value={searchQuery}
                placeholder="جستجو در ماژول‌ها، کاربران یا گزارش‌ها..."
                h="48px"
                bg="rgba(255, 255, 255, 0.88)"
                border="1.5px solid rgba(14, 111, 121, 0.18)"
                borderRadius="full"
                fontSize="14px"
                fontWeight="500"
                color="#0B3E44"
                pr="48px"
                pl="70px"
                _placeholder={{ color: "#648388" }}
                _hover={{
                  borderColor: "rgba(31, 162, 176, 0.45)",
                  bg: "white",
                }}
                _focus={{
                  bg: "white",
                  borderColor: "#1FA2B0",
                  boxShadow: "0 0 0 4px rgba(31, 162, 176, 0.14)",
                }}
                onChange={(e) => onSearchChange?.(e.target.value)}
              />

              <Box
                position="absolute"
                left="12px"
                top="50%"
                transform="translateY(-50%)"
                px={2.5}
                py={1}
                borderRadius="md"
                bg="white"
                border="1px solid rgba(14, 111, 121, 0.18)"
                color="#4D7378"
                fontSize="11px"
                fontWeight="700"
                pointerEvents="none"
                zIndex={2}
              >
                Ctrl K
              </Box>
            </InputGroup>
          </Box>

          {/* ================= سمت چپ: پیام‌رسان، هشدارها و پروفایل ================= */}
          <HStack spacing={{ base: 2, md: 3 }} flexShrink={0}>
            <Button
              onClick={onOpenMessenger}
              h="44px"
              px={{ base: 3, md: 4.5 }}
              borderRadius="xl"
              background="linear-gradient(135deg, #0E6F79 0%, #1FA2B0 100%)"
              color="white"
              fontSize="13px"
              fontWeight="800"
              boxShadow="0 8px 18px rgba(31, 162, 176, 0.28)"
              _hover={{
                background: "linear-gradient(135deg, #0B5C64 0%, #188894 100%)",
                transform: "translateY(-1px)",
                boxShadow: "0 10px 22px rgba(31, 162, 176, 0.35)",
              }}
              _active={{ transform: "translateY(0)" }}
              leftIcon={
                <svg
                  width="18"
                  height="18"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2.2"
                  strokeLinecap="round"
                  strokeLinejoin="round"
                >
                  <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z" />
                </svg>
              }
            >
              <Text display={{ base: "none", sm: "inline" }}>ورود به پیام‌رسان</Text>
            </Button>

            {/* پاپ‌اور هشدارها / اعلان‌ها */}
            <Popover placement="bottom-end">
              <PopoverTrigger>
                <Box position="relative">
                  <IconButton
                    aria-label="هشدارها"
                    variant="ghost"
                    borderRadius="xl"
                    w="44px"
                    h="44px"
                    color="#0E6F79"
                    bg="rgba(255, 255, 255, 0.85)"
                    border="1px solid rgba(14, 111, 121, 0.16)"
                    _hover={{
                      bg: "rgba(31, 162, 176, 0.15)",
                      color: "#094E56",
                    }}
                    icon={
                      <svg
                        width="20"
                        height="20"
                        viewBox="0 0 24 24"
                        fill="none"
                        stroke="currentColor"
                        strokeWidth="2.2"
                        strokeLinecap="round"
                        strokeLinejoin="round"
                      >
                        <path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9" />
                        <path d="M13.73 21a2 2 0 0 1-3.46 0" />
                      </svg>
                    }
                  />
                  {hasUnread && (
                    <Box
                      position="absolute"
                      top="9px"
                      right="10px"
                      w="9px"
                      h="9px"
                      borderRadius="full"
                      bg="#EF4444"
                      border="2px solid white"
                      pointerEvents="none"
                    />
                  )}
                </Box>
              </PopoverTrigger>

              <PopoverContent
                bg="white"
                color="#0B3E44"
                border="1px solid rgba(14, 111, 121, 0.2)"
                borderRadius="2xl"
                boxShadow="0 20px 45px rgba(11, 62, 68, 0.18)"
                w="320px"
                dir="rtl"
                zIndex={1250}
              >
                <PopoverArrow bg="white" />
                <PopoverHeader
                  borderBottom="1px solid rgba(14, 111, 121, 0.12)"
                  py={3}
                  px={4}
                >
                  <Flex align="center" justify="space-between">
                    <Text fontSize="13.5px" fontWeight="800" color="#0B3E44">
                      هشدارها و اعلان‌ها
                    </Text>
                    {activeNotifications.length > 0 && (
                      <HStack spacing={2}>
                        <Button
                          size="xs"
                          variant="ghost"
                          color="#0E6F79"
                          onClick={handleMarkAllRead}
                        >
                          خواندن همه
                        </Button>
                        <Button
                          size="xs"
                          variant="ghost"
                          color="#64748B"
                          onClick={handleClearAll}
                        >
                          پاک کردن
                        </Button>
                      </HStack>
                    )}
                  </Flex>
                </PopoverHeader>

                <PopoverBody p={2.5} maxH="280px" overflowY="auto">
                  {activeNotifications.length === 0 ? (
                    <Box py={7} textAlign="center">
                      <Text fontSize="13.5px" fontWeight="700" color="#4D7378">
                        اعلانی نداری
                      </Text>
                    </Box>
                  ) : (
                    <VStack spacing={2} align="stretch">
                      {activeNotifications.map((item) => (
                        <Box
                          key={item.id}
                          p={3}
                          borderRadius="xl"
                          bg={item.unread ? "#EBF7F8" : "#F8FAFC"}
                          border="1px solid rgba(14, 111, 121, 0.1)"
                        >
                          <HStack justify="space-between" align="start" spacing={2}>
                            <Text fontSize="12.5px" fontWeight="700" color="#0B3E44">
                              {item.title}
                            </Text>
                            {item.unread && (
                              <Box
                                mt="5px"
                                w="7px"
                                h="7px"
                                flexShrink={0}
                                borderRadius="full"
                                bg="#1FA2B0"
                              />
                            )}
                          </HStack>
                          <Text fontSize="11px" color="#64748B" mt={1}>
                            {item.time}
                          </Text>
                        </Box>
                      ))}
                    </VStack>
                  )}
                </PopoverBody>
              </PopoverContent>
            </Popover>

            <Box h="32px" w="1px" bg="rgba(14, 111, 121, 0.16)" display={{ base: "none", sm: "block" }} />

            {/* منوی پروفایل کاربر */}
            <Menu placement="bottom-end">
              <MenuButton
                as={Box}
                cursor="pointer"
                px={3}
                py={2}
                borderRadius="2xl"
                bg="rgba(255, 255, 255, 0.85)"
                border="1px solid rgba(14, 111, 121, 0.16)"
                transition="all 0.2s"
                _hover={{
                  bg: "rgba(31, 162, 176, 0.12)",
                  borderColor: "rgba(31, 162, 176, 0.4)",
                }}
              >
                <HStack spacing={3}>
                  <Avatar
                    size="sm"
                    name={userName}
                    src={userAvatar}
                    bg="linear-gradient(135deg, #0E6F79, #1FA2B0)"
                    color="white"
                    fontWeight="800"
                  />
                  <VStack align="flex-start" spacing={0.5} display={{ base: "none", md: "flex" }}>
                    <Text fontSize="13.5px" fontWeight="800" color="#0B3E44" lineHeight="1.15">
                      {userName}
                    </Text>
                    <Text fontSize="11px" fontWeight="600" color="#4D7378" lineHeight="1.1">
                      {userRole}
                    </Text>
                  </VStack>
                  <Box color="#0E6F79" display={{ base: "none", md: "block" }}>
                    <svg
                      width="15"
                      height="15"
                      viewBox="0 0 24 24"
                      fill="none"
                      stroke="currentColor"
                      strokeWidth="2.5"
                      strokeLinecap="round"
                      strokeLinejoin="round"
                    >
                      <path d="m6 9 6 6 6-6" />
                    </svg>
                  </Box>
                </HStack>
              </MenuButton>

              <MenuList
                bg="white"
                color="#0B3E44"
                borderRadius="2xl"
                border="1px solid rgba(14, 111, 121, 0.2)"
                boxShadow="0 20px 45px rgba(11, 62, 68, 0.18)"
                p={2}
                minW="220px"
                zIndex={1200}
              >
                <Box px={3} py={2} mb={1} bg="#F2F9FA" borderRadius="xl">
                  <Text fontSize="13px" fontWeight="800" color="#0B3E44">
                    {userName}
                  </Text>
                  <Text fontSize="11px" color="#4D7378">
                    {userRole}
                  </Text>
                </Box>

                <MenuItem
                  bg="white"
                  color="#0B3E44"
                  borderRadius="xl"
                  fontSize="13.5px"
                  fontWeight="600"
                  py={2.5}
                  _hover={{ bg: "#E6F6F8", color: "#0E6F79" }}
                  _focus={{ bg: "#E6F6F8", color: "#0E6F79" }}
                  onClick={handleOpenProfile}
                >
                  پروفایل کاربری
                </MenuItem>
                <MenuItem
                  bg="white"
                  color="#0B3E44"
                  borderRadius="xl"
                  fontSize="13.5px"
                  fontWeight="600"
                  py={2.5}
                  _hover={{ bg: "#E6F6F8", color: "#0E6F79" }}
                  _focus={{ bg: "#E6F6F8", color: "#0E6F79" }}
                  onClick={handleOpenSettings}
                >
                  تنظیمات حساب
                </MenuItem>
                <MenuDivider borderColor="rgba(14, 111, 121, 0.12)" my={1.5} />
                <MenuItem
                  bg="white"
                  color="#DC2626"
                  borderRadius="xl"
                  fontSize="13.5px"
                  fontWeight="800"
                  py={2.5}
                  _hover={{ bg: "#FEE2E2" }}
                  _focus={{ bg: "#FEE2E2" }}
                  onClick={handleLogout}
                >
                  خروج از سامانه
                </MenuItem>
              </MenuList>
            </Menu>
          </HStack>
        </Flex>
      </Box>

      {/* ================= مودال پروفایل کاربری ================= */}
      <Modal isOpen={profileModal.isOpen} onClose={profileModal.onClose} isCentered size="md">
        <ModalOverlay backdropFilter="blur(6px)" bg="rgba(11, 62, 68, 0.35)" />
        <ModalContent
          dir="rtl"
          bg="white"
          color="#0B3E44"
          borderRadius="2xl"
          border="1px solid rgba(14, 111, 121, 0.18)"
          fontFamily="'Ossem', Tahoma, sans-serif"
        >
          <ModalHeader fontSize="md" fontWeight="800" pr={6} pl={12}>
            پروفایل کاربری
          </ModalHeader>
          <ModalCloseButton left="14px" right="auto" top="14px" />
          <ModalBody>
            <VStack spacing={4} align="stretch">
              <HStack spacing={4} p={4} borderRadius="xl" bg="#F2F9FA">
                <Avatar
                  size="lg"
                  name={userName}
                  src={userAvatar}
                  bg="linear-gradient(135deg, #0E6F79, #1FA2B0)"
                  color="white"
                  fontWeight="800"
                />
                <VStack align="flex-start" spacing={1}>
                  <Text fontSize="md" fontWeight="800" color="#0B3E44">
                    {userName}
                  </Text>
                  <Text fontSize="xs" color="#4D7378">
                    {userRole}
                  </Text>
                </VStack>
              </HStack>

              <Divider borderColor="rgba(14, 111, 121, 0.12)" />

              <Flex justify="space-between" fontSize="sm">
                <Text color="#64748B">وضعیت حساب</Text>
                <Text fontWeight="700" color="#059669">فعال و تأییدشده</Text>
              </Flex>
              <Flex justify="space-between" fontSize="sm">
                <Text color="#64748B">سطح دسترسی</Text>
                <Text fontWeight="700" color="#0B3E44">{userRole}</Text>
              </Flex>
            </VStack>
          </ModalBody>
          <ModalFooter>
            <Button
              borderRadius="xl"
              bg="#1FA2B0"
              color="white"
              _hover={{ bg: "#188894" }}
              onClick={profileModal.onClose}
            >
              بستن
            </Button>
          </ModalFooter>
        </ModalContent>
      </Modal>

      {/* ================= مودال تنظیمات حساب ================= */}
      <Modal isOpen={settingsModal.isOpen} onClose={settingsModal.onClose} isCentered size="md">
        <ModalOverlay backdropFilter="blur(6px)" bg="rgba(11, 62, 68, 0.35)" />
        <ModalContent
          dir="rtl"
          bg="white"
          color="#0B3E44"
          borderRadius="2xl"
          border="1px solid rgba(14, 111, 121, 0.18)"
          fontFamily="'Ossem', Tahoma, sans-serif"
        >
          <ModalHeader fontSize="md" fontWeight="800" pr={6} pl={12}>
            تنظیمات حساب
          </ModalHeader>
          <ModalCloseButton left="14px" right="auto" top="14px" />
          <ModalBody>
            <VStack spacing={4} align="stretch">
              <FormControl display="flex" alignItems="center" justifyContent="space-between">
                <Box>
                  <FormLabel mb={0} fontSize="sm" fontWeight="700" color="#0B3E44">
                    هشدارهای سامانه
                  </FormLabel>
                  <Text fontSize="xs" color="#64748B">
                    نمایش اعلان رویدادها و تیکت‌های جدید داخل پنل
                  </Text>
                </Box>
                <Switch
                  colorScheme="teal"
                  isChecked={systemAlerts}
                  onChange={(e) => setSystemAlerts(e.target.checked)}
                />
              </FormControl>
            </VStack>
          </ModalBody>
          <ModalFooter gap={2}>
            <Button variant="ghost" borderRadius="xl" onClick={settingsModal.onClose}>
              انصراف
            </Button>
            <Button
              borderRadius="xl"
              bg="#1FA2B0"
              color="white"
              _hover={{ bg: "#188894" }}
              onClick={settingsModal.onClose}
            >
              ذخیره تغییرات
            </Button>
          </ModalFooter>
        </ModalContent>
      </Modal>
    </>
  );
};

export default DashboardHeader;