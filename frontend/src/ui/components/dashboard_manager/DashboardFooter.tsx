import React from "react";
import {
  Box,
  Flex,
  HStack,
  IconButton,
  Image,
  keyframes,
  Link,
  Text,
  VStack,
} from "@chakra-ui/react";
import { DashboardFooterProps } from "./dashboard.types";

type FooterLinkItem = {
  label: string;
  href?: string;
  route?: string;
  external?: boolean;
  icon: React.ReactNode;
};

const pulseGlow = keyframes`
  0%, 100% { opacity: 0.45; transform: scale(1); }
  50% { opacity: 1; transform: scale(1.3); }
`;

const shimmerLine = keyframes`
  0% { background-position: 0% 50%; }
  100% { background-position: 200% 50%; }
`;

const footerLinks: FooterLinkItem[] = [
  {
    label: "سایت دانشگاه",
    href: "https://university.example.ir",
    external: true,
    icon: (
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1" strokeLinecap="round" strokeLinejoin="round">
        <path d="M22 10v6M2 10l10-5 10 5-10 5z" />
        <path d="M6 12v5c3 3 9 3 12 0v-5" />
      </svg>
    ),
  },
  {
    label: "سامانه گلستان",
    href: "https://golestan.example.ir",
    external: true,
    icon: (
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1" strokeLinecap="round" strokeLinejoin="round">
        <path d="M4 19.5v-15A2.5 2.5 0 0 1 6.5 2H20v20H6.5a2.5 2.5 0 0 1 0-5H20" />
      </svg>
    ),
  },
  {
    label: "تماس با ما",
    route: "/contact",
    icon: (
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1" strokeLinecap="round" strokeLinejoin="round">
        <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72c.127.96.361 1.903.7 2.81a2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0 1 22 16.92z" />
      </svg>
    ),
  },
  {
    label: "راهنمای سامانه",
    route: "/help",
    icon: (
      <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.1" strokeLinecap="round" strokeLinejoin="round">
        <circle cx="12" cy="12" r="10" />
        <path d="M9.09 9a3 3 0 0 1 5.83 1c0 2-3 3-3 3" />
        <path d="M12 17h.01" strokeWidth="3" />
      </svg>
    ),
  },
];

const linkSx = {
  display: "inline-flex",
  alignItems: "center",
  flexShrink: 0,
  px: 5,
  py: 2.5,
  mx: 2,
  my: 1.5,
  borderRadius: "xl",
  bg: "rgba(255, 255, 255, 0.08)",
  border: "1px solid rgba(255, 255, 255, 0.16)",
  backdropFilter: "blur(10px)",
  transition: "all 0.22s ease",
  _hover: {
    textDecoration: "none",
    bg: "rgba(255, 255, 255, 0.16)",
    borderColor: "rgba(153, 246, 228, 0.55)",
    transform: "translateY(-2px)",
    boxShadow: "0 10px 22px rgba(6, 20, 26, 0.26)",
  },
} as const;

const DashboardFooter = ({
  version = "v1.0",
  onNavigate,
}: DashboardFooterProps) => {
  const scrollToTop = () => {
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  return (
    <Box
      as="footer"
      dir="rtl"
      position="relative"
      w="100%"
      mt={14}
      overflow="hidden"
      background="radial-gradient(circle at 18% 20%, rgba(45, 212, 191, 0.14), transparent 46%), radial-gradient(circle at 85% 80%, rgba(56, 189, 248, 0.12), transparent 48%), linear-gradient(135deg, #0F2933 0%, #163C49 52%, #1C4F5E 100%)"
      color="white"
      borderTop="1px solid rgba(148, 210, 218, 0.22)"
      boxShadow="0 -14px 40px rgba(10, 28, 36, 0.24)"
      fontFamily="'Ossem', 'Vazirmatn', 'IRANSans', Tahoma, sans-serif"
      sx={{ WebkitFontSmoothing: "antialiased", MozOsxFontSmoothing: "grayscale" }}
    >
      {/* نوار نورانی ملایم در لبه بالا */}
      <Box
        position="absolute"
        top={0}
        left={0}
        right={0}
        h="2px"
        background="linear-gradient(90deg, rgba(22,60,73,0.4), rgba(94,234,212,0.8), rgba(125,211,252,0.85), rgba(22,60,73,0.4))"
        backgroundSize="200% 100%"
        animation={`${shimmerLine} 8s linear infinite`}
        pointerEvents="none"
      />

      <Box
        position="relative"
        zIndex={1}
        maxW="1380px"
        mx="auto"
        px={{ base: 4, md: 8 }}
        pt={{ base: 6, md: 7 }}
        pb={{ base: 5, md: 6 }}
      >
        <Flex
          direction={{ base: "column", xl: "row" }}
          align={{ base: "stretch", xl: "center" }}
          justify="space-between"
          gap={7}
        >
          {/* لوگو و عنوان بالایی */}
          <HStack spacing={4} flexShrink={0}>
            <Flex
              w="50px"
              h="50px"
              borderRadius="2xl"
              bg="rgba(255, 255, 255, 0.94)"
              border="1px solid rgba(255, 255, 255, 0.5)"
              boxShadow="0 8px 20px rgba(6, 20, 26, 0.25)"
              align="center"
              justify="center"
              p={1.5}
            >
              <Image
                src="/talkie-logo.png"
                alt="لوگو"
                w="100%"
                h="100%"
                objectFit="contain"
                fallback={<Box w="14px" h="14px" borderRadius="full" bg="#1FA2B0" />}
              />
            </Flex>

            <VStack align="flex-start" spacing={1}>
              <Text
                fontSize="13px"
                fontWeight="700"
                letterSpacing="-0.01em"
                color="rgba(248, 253, 254, 0.96)"
                whiteSpace="nowrap"
              >
                دسترسی سریع به لینک‌ها و خدمات اصلی
              </Text>
            </VStack>
          </HStack>

          {/* لینک‌های اصلی با فاصله قطعی */}
          <Flex
            as="nav"
            aria-label="لینک‌های اصلی"
            wrap="wrap"
            mx={-2}
            my={-1.5}
            justify={{ base: "flex-start", xl: "center" }}
          >
            {footerLinks.map((item) => {
              const content = (
                <HStack spacing={3}>
                  <Flex
                    w="28px"
                    h="28px"
                    borderRadius="lg"
                    bg="rgba(94, 234, 212, 0.14)"
                    color="#7DE8DF"
                    align="center"
                    justify="center"
                    transition="all 0.22s ease"
                    _groupHover={{
                      bg: "#5EEAD4",
                      color: "#0F2933",
                    }}
                  >
                    {item.icon}
                  </Flex>
                  <Text
                    fontSize="13px"
                    fontWeight="600"
                    letterSpacing="-0.01em"
                    color="rgba(248, 253, 254, 0.96)"
                    whiteSpace="nowrap"
                  >
                    {item.label}
                  </Text>
                </HStack>
              );

              if (item.external && item.href) {
                return (
                  <Link
                    key={item.label}
                    role="group"
                    href={item.href}
                    isExternal
                    sx={linkSx}
                  >
                    {content}
                  </Link>
                );
              }

              return (
                <Box
                  key={item.label}
                  as="button"
                  type="button"
                  role="group"
                  onClick={() => item.route && onNavigate?.(item.route)}
                  sx={linkSx}
                >
                  {content}
                </Box>
              );
            })}
          </Flex>

          {/* وضعیت اتصال + بازگشت به بالا */}
          <HStack spacing={4} flexShrink={0} justify={{ base: "space-between", xl: "flex-end" }}>
            <HStack
              spacing={2.5}
              px={4}
              py={2}
              borderRadius="full"
              bg="rgba(16, 185, 129, 0.12)"
              border="1px solid rgba(110, 231, 183, 0.28)"
            >
              <Box position="relative" w="8px" h="8px">
                <Box
                  position="absolute"
                  inset={0}
                  borderRadius="full"
                  bg="#34D399"
                  animation={`${pulseGlow} 2.2s ease-in-out infinite`}
                />
                <Box position="relative" w="8px" h="8px" borderRadius="full" bg="#10B981" />
              </Box>
              <Text fontSize="12px" fontWeight="600" color="#A7F3D0" whiteSpace="nowrap">
                اتصال پایدار
              </Text>
            </HStack>

            <IconButton
              aria-label="بازگشت به بالا"
              size="md"
              w="40px"
              h="40px"
              borderRadius="xl"
              bg="rgba(255, 255, 255, 0.1)"
              color="white"
              border="1px solid rgba(255, 255, 255, 0.2)"
              transition="all 0.2s ease"
              _hover={{
                bg: "#5EEAD4",
                color: "#0F2933",
                borderColor: "#5EEAD4",
                transform: "translateY(-2px)",
              }}
              onClick={scrollToTop}
              icon={
                <svg
                  width="18"
                  height="18"
                  viewBox="0 0 24 24"
                  fill="none"
                  stroke="currentColor"
                  strokeWidth="2.5"
                  strokeLinecap="round"
                  strokeLinejoin="round"
                >
                  <path d="m18 15-6-6-6 6" />
                </svg>
              }
            />
          </HStack>
        </Flex>

        {/* خط جداکننده محو */}
        <Box
          mt={6}
          h="1px"
          w="100%"
          bg="linear-gradient(90deg, transparent 0%, rgba(148,210,218,0.32) 50%, transparent 100%)"
        />

        {/* ردیف پایین: نسخه و فضای کاری متمایل به وسط */}
        <Flex
          pt={4}
          direction={{ base: "column", sm: "row" }}
          align="center"
          justify="space-between"
          gap={3}
          fontSize="12px"
          letterSpacing="-0.01em"
          color="rgba(224, 242, 245, 0.78)"
        >
          <HStack
            spacing={3}
            ms={{ base: 0, sm: "48px", md: "88px" }}
          >
            <Box
              px={2.5}
              py={0.5}
              borderRadius="full"
              bg="rgba(255, 255, 255, 0.12)"
              border="1px solid rgba(153, 246, 228, 0.28)"
              color="#CCFBF1"
              fontSize="11px"
              fontWeight="700"
              style={{ fontFeatureSettings: '"tnum"' }}
            >
              {version}
            </Box>
            <Text fontWeight="500">فضای کاری شبکه داخلی</Text>
          </HStack>

          <Text fontWeight="600" color="rgba(248, 253, 254, 0.94)">
            تمامی حقوق محفوظ است
          </Text>
        </Flex>
      </Box>
    </Box>
  );
};

export default DashboardFooter;