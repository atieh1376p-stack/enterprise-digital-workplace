import React from "react";
import {
  Box,
  Flex,
  HStack,
  keyframes,
  SimpleGrid,
  Text,
  VStack,
} from "@chakra-ui/react";
import { QuickStatItem } from "./dashboard.types";

type DashboardHeroProps = {
  stats: QuickStatItem[];
  title?: string;
  subtitle?: string;
  badgeText?: string;
};

const pulseDot = keyframes`
  0%, 100% { opacity: 0.4; transform: scale(1); }
  50% { opacity: 1; transform: scale(1.45); }
`;

const sheenSweep = keyframes`
  0% { transform: translateX(160%) skewX(-22deg); }
  100% { transform: translateX(-260%) skewX(-22deg); }
`;

const floatOrbA = keyframes`
  0%, 100% { transform: translate(0px, 0px) scale(1); }
  50% { transform: translate(24px, 18px) scale(1.08); }
`;

const floatOrbB = keyframes`
  0%, 100% { transform: translate(0px, 0px) scale(1); }
  50% { transform: translate(-26px, -16px) scale(1.07); }
`;

const HERO_FONT_STACK =
  '"Vazirmatn", "IBM Plex Sans Arabic", "IRANSansX", "Ossem", "Noto Sans Arabic", sans-serif';

const DashboardHero = ({
  stats,
  title = "داشبورد مدیریت",
  subtitle = "مرکز فرماندهی یکپارچه برای پایش کاربران، ارتباطات سازمانی، گزارش‌های تحلیلی و تنظیمات کلیدی.",
  badgeText = "سامانه دیجیتال سازمانی",
}: DashboardHeroProps) => {
  return (
    <Box
      position="relative"
      overflow="hidden"
      borderRadius="32px"
      mb={7}
      px={{ base: 5, md: 8 }}
      py={{ base: 6, md: 7 }}
      dir="rtl"
      background="linear-gradient(135deg, #0F6F7A 0%, #1FA1AF 50%, #4FD1DB 100%)"
      color="white"
      border="1px solid rgba(255, 255, 255, 0.42)"
      boxShadow="0 24px 56px rgba(14, 111, 121, 0.28), inset 0 1px 0 rgba(255, 255, 255, 0.52)"
      fontFamily={HERO_FONT_STACK}
      sx={{
        "@import url('https://fonts.googleapis.com/css2?family=IBM+Plex+Sans+Arabic:wght@400;500;600;700&family=Vazirmatn:wght@400;500;600;700;800;900&display=swap');":
          {},
        WebkitFontSmoothing: "antialiased",
        MozOsxFontSmoothing: "grayscale",
        textRendering: "optimizeLegibility",
      }}
    >
      {/* Aurora + Mesh چندلایه */}
      <Box
        position="absolute"
        inset={0}
        background="radial-gradient(circle at 6% 16%, rgba(167, 243, 208, 0.34) 0%, transparent 42%), radial-gradient(circle at 82% 14%, rgba(255, 255, 255, 0.26) 0%, transparent 44%), radial-gradient(circle at 92% 90%, rgba(6, 40, 46, 0.44) 0%, transparent 52%), radial-gradient(circle at 35% 95%, rgba(56, 189, 248, 0.24) 0%, transparent 48%)"
        pointerEvents="none"
      />

      {/* شبکه شیشه‌ای بسیار ظریف با ماسک محو */}
      <Box
        position="absolute"
        inset={0}
        opacity={0.2}
        backgroundImage="linear-gradient(to right, rgba(255,255,255,0.35) 1px, transparent 1px), linear-gradient(to bottom, rgba(255,255,255,0.35) 1px, transparent 1px)"
        backgroundSize="28px 28px"
        sx={{
          maskImage:
            "radial-gradient(ellipse 82% 85% at 50% 45%, #000 30%, transparent 100%)",
          WebkitMaskImage:
            "radial-gradient(ellipse 82% 85% at 50% 45%, #000 30%, transparent 100%)",
        }}
        pointerEvents="none"
      />

      {/* هاله‌های شناور */}
      <Box
        position="absolute"
        top="-75px"
        right="18%"
        w="260px"
        h="260px"
        borderRadius="full"
        bg="radial-gradient(circle, rgba(153, 246, 228, 0.32), transparent 70%)"
        filter="blur(12px)"
        animation={`${floatOrbA} 11s ease-in-out infinite`}
        pointerEvents="none"
      />
      <Box
        position="absolute"
        bottom="-100px"
        left="6%"
        w="300px"
        h="300px"
        borderRadius="full"
        bg="radial-gradient(circle, rgba(6, 40, 46, 0.38), transparent 70%)"
        filter="blur(16px)"
        animation={`${floatOrbB} 13s ease-in-out infinite`}
        pointerEvents="none"
      />

      {/* نوار نورانی بالا */}
      <Box
        position="absolute"
        top={0}
        left={0}
        right={0}
        h="2px"
        bg="linear-gradient(90deg, transparent 0%, #99F6E4 30%, #FFFFFF 50%, #7DD3FC 70%, transparent 100%)"
        pointerEvents="none"
      />

      {/* انعکاس مورب متحرک */}
      <Box
        position="absolute"
        top="-35%"
        left="0"
        w="32%"
        h="170%"
        bg="linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.14), transparent)"
        animation={`${sheenSweep} 10s ease-in-out infinite`}
        pointerEvents="none"
      />

      <Flex
        position="relative"
        zIndex={1}
        direction={{ base: "column", xl: "row" }}
        align={{ base: "stretch", xl: "center" }}
        justify="space-between"
        gap={{ base: 6, xl: 8 }}
      >
        {/* بخش متن و عنوان */}
        <VStack align="flex-start" spacing={3.5} maxW="540px">
          <HStack spacing={2.5} flexWrap="wrap">
            <HStack
              spacing={2}
              px={3.5}
              py={1.5}
              borderRadius="full"
              bg="rgba(6, 40, 46, 0.44)"
              border="1px solid rgba(153, 246, 228, 0.45)"
              backdropFilter="blur(12px)"
            >
              <Box position="relative" w="8px" h="8px">
                <Box
                  position="absolute"
                  inset={0}
                  borderRadius="full"
                  bg="#34D399"
                  animation={`${pulseDot} 2.2s ease-in-out infinite`}
                />
                <Box position="relative" w="8px" h="8px" borderRadius="full" bg="#10B981" />
              </Box>
              <Text fontSize="12px" fontWeight="600" color="#D1FAE5" letterSpacing="0">
                {badgeText}
              </Text>
            </HStack>

            <Box
              px={3}
              py={1.5}
              borderRadius="full"
              bg="rgba(255, 255, 255, 0.15)"
              border="1px solid rgba(255, 255, 255, 0.32)"
              backdropFilter="blur(10px)"
            >
              <Text fontSize="11px" fontWeight="600" color="#F0FDFA" letterSpacing="0">
                پایش لحظه‌ای
              </Text>
            </Box>
          </HStack>

          <Box>
            <Text
              as="h1"
              fontSize={{ base: "26px", md: "34px", lg: "38px" }}
              fontWeight="800"
              lineHeight="1.25"
              letterSpacing="-0.02em"
              color="#FFFFFF"
              textShadow="0 6px 20px rgba(6, 40, 46, 0.32)"
            >
              {title}
            </Text>
            <HStack mt={2.5} spacing={1.5}>
              <Box w="56px" h="3.5px" borderRadius="full" bg="#99F6E4" />
              <Box w="14px" h="3.5px" borderRadius="full" bg="#7DD3FC" />
              <Box w="6px" h="3.5px" borderRadius="full" bg="rgba(255,255,255,0.65)" />
            </HStack>
          </Box>

          <Text
            fontSize={{ base: "13px", md: "14.5px" }}
            fontWeight="400"
            lineHeight="1.9"
            color="rgba(240, 253, 250, 0.94)"
          >
            {subtitle}
          </Text>
        </VStack>

        {/* جداکننده عمودی محو */}
        <Box
          display={{ base: "none", xl: "block" }}
          w="1px"
          alignSelf="stretch"
          bg="linear-gradient(180deg, transparent 0%, rgba(153,246,228,0.62) 50%, transparent 100%)"
          flexShrink={0}
        />

        {/* کارت‌های آمار: بالا و پایینی، متن راست و عدد چپ */}
        <SimpleGrid
          columns={{ base: 1, sm: 3 }}
          spacing={4}
          w={{ base: "100%", xl: "auto" }}
          flexShrink={0}
        >
          {stats.map((stat) => {
            const isStatusText = Number.isNaN(
              Number(stat.value.replace(/[,٬\s]/g, ""))
            );

            return (
              <Flex
                key={stat.id}
                role="group"
                position="relative"
                overflow="hidden"
                direction="column"
                justify="space-between"
                minW={{ base: "auto", sm: "178px" }}
                px={4.5}
                py={4}
                borderRadius="22px"
                bg="rgba(6, 40, 46, 0.34)"
                border="1px solid rgba(255, 255, 255, 0.28)"
                backdropFilter="blur(18px)"
                boxShadow="inset 0 1px 0 rgba(255, 255, 255, 0.32), 0 14px 28px rgba(6, 40, 46, 0.2)"
                transition="all 0.26s cubic-bezier(0.22, 1, 0.36, 1)"
                _hover={{
                  bg: "rgba(6, 40, 46, 0.48)",
                  borderColor: "#99F6E4",
                  transform: "translateY(-5px)",
                  boxShadow:
                    "inset 0 1px 0 rgba(255, 255, 255, 0.45), 0 20px 38px rgba(6, 40, 46, 0.32)",
                }}
              >
                {/* نوار ظریف رنگی در لبه بالا */}
                <Box
                  position="absolute"
                  top={0}
                  left={0}
                  right={0}
                  h="2px"
                  bg={`linear-gradient(90deg, ${stat.dotColor}, rgba(255,255,255,0.22))`}
                />

                <HStack spacing={2} mb={4} justify="flex-start" w="100%">
                  <Box
                    w="8px"
                    h="8px"
                    borderRadius="full"
                    bg={stat.dotColor}
                    boxShadow={`0 0 0 3px ${stat.dotColor}38, 0 0 12px ${stat.dotColor}`}
                    flexShrink={0}
                  />
                  <Text
                    fontSize="12px"
                    fontWeight="600"
                    color="#CCFBF1"
                    textAlign="right"
                    whiteSpace="nowrap"
                  >
                    {stat.label}
                  </Text>
                </HStack>

                <Flex w="100%" justify="flex-start" align="center">
                  <Text
                    dir="ltr"
                    textAlign="left"
                    fontFamily='"Vazirmatn", "IBM Plex Sans Arabic", sans-serif'
                    fontSize={
                      isStatusText ? "18px" : { base: "24px", md: "28px" }
                    }
                    fontWeight="800"
                    color={isStatusText ? "#6EE7B7" : "#FFFFFF"}
                    lineHeight="1.1"
                    w="100%"
                    transition="transform 0.25s ease"
                    _groupHover={{ transform: "translateX(-3px)" }}
                    style={{
                      fontVariantNumeric: "tabular-nums lining-nums",
                      fontFeatureSettings: '"tnum" 1, "lnum" 1',
                    }}
                  >
                    {stat.value}
                  </Text>
                </Flex>
              </Flex>
            );
          })}
        </SimpleGrid>
      </Flex>
    </Box>
  );
};

export default DashboardHero;