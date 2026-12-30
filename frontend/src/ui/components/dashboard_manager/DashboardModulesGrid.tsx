import React from "react";
import { Badge, Box, Flex, HStack, SimpleGrid, Text } from "@chakra-ui/react";
import { DashboardModuleItem } from "./dashboard.types";

type DashboardModulesGridProps = {
  items: DashboardModuleItem[];
  onSelectModule?: (item: DashboardModuleItem) => void;
};

const DashboardModulesGrid = ({ items, onSelectModule }: DashboardModulesGridProps) => {
  return (
    <Box>
      <Flex align="center" justify="space-between" mb={5}>
        <HStack spacing={2.5}>
          <Box w="5px" h="24px" borderRadius="full" bg="#1FA2B0" />
          <Text fontSize="lg" fontWeight="700" color="#134E55">
            بخش‌های مدیریتی
          </Text>
        </HStack>
        <Text fontSize="xs" color="#64748B">
          {items.length} ماژول در دسترس
        </Text>
      </Flex>

      <SimpleGrid columns={{ base: 1, sm: 2, lg: 4 }} spacing={5}>
        {items.map((item) => (
          <Box
            key={item.id}
            role="group"
            position="relative"
            bg="rgba(255, 255, 255, 0.88)"
            backdropFilter="blur(14px)"
            p={6}
            borderRadius="2xl"
            border="1px solid rgba(31, 162, 176, 0.12)"
            boxShadow="0 10px 30px rgba(14, 111, 121, 0.06)"
            cursor="pointer"
            overflow="hidden"
            transition="all 0.25s cubic-bezier(0.4, 0, 0.2, 1)"
            _hover={{
              transform: "translateY(-6px)",
              bg: "white",
              borderColor: "rgba(31, 162, 176, 0.45)",
              boxShadow: "0 20px 40px rgba(31, 162, 176, 0.16)",
            }}
            _active={{ transform: "translateY(-2px)" }}
            onClick={() => onSelectModule?.(item)}
          >
            <Box
              position="absolute"
              top="0"
              left="0"
              right="0"
              h="3px"
              bg={`linear-gradient(90deg, transparent, ${item.accent}, transparent)`}
              opacity={0}
              transition="opacity 0.25s ease"
              _groupHover={{ opacity: 1 }}
            />

            <Flex align="center" justify="space-between" mb={5}>
              <Flex
                w="52px"
                h="52px"
                borderRadius="2xl"
                align="center"
                justify="center"
                bg={item.softBg}
                color={item.accent}
                transition="all 0.25s ease"
                _groupHover={{
                  bg: item.accent,
                  color: "white",
                  transform: "scale(1.06) rotate(-3deg)",
                }}
              >
                {item.icon}
              </Flex>

              {item.badge && (
                <Badge
                  bg={item.softBg}
                  color={item.accent}
                  px={2.5}
                  py={1}
                  borderRadius="full"
                  fontSize="11px"
                  fontWeight="700"
                >
                  {item.badge}
                </Badge>
              )}
            </Flex>

            <Text
              fontSize="md"
              fontWeight="800"
              color="#1E293B"
              mb={1.5}
              transition="color 0.2s"
              _groupHover={{ color: item.accent }}
            >
              {item.title}
            </Text>

            <Text fontSize="xs" color="#64748B" lineHeight="1.7" minH="40px">
              {item.desc}
            </Text>

            <Flex
              align="center"
              justify="space-between"
              mt={4}
              pt={3}
              borderTop="1px dashed"
              borderColor="gray.200"
            >
              <Text fontSize="xs" fontWeight="700" color={item.accent} opacity={0.85}>
                ورود به بخش
              </Text>
              <Box
                color={item.accent}
                transition="transform 0.25s ease"
                _groupHover={{ transform: "translateX(-5px)" }}
              >
                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="2.5" strokeLinecap="round" strokeLinejoin="round">
                  <path d="M19 12H5" />
                  <path d="m12 19-7-7 7-7" />
                </svg>
              </Box>
            </Flex>
          </Box>
        ))}
      </SimpleGrid>
    </Box>
  );
};

export default DashboardModulesGrid;