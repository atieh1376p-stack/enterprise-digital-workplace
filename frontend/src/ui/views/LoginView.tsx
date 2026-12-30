
import {
  Box,
  Button,
  Flex,
  FormControl,
  FormLabel,
  Heading,
  IconButton,
  Image,
  Input,
  InputGroup,
  InputLeftElement,
  InputRightElement,
  Text,
  VStack,
} from '@chakra-ui/react';

import React, { useState } from 'react';

import { FontAwesomeIcon } from '@fortawesome/react-fontawesome';
import {
  faUser,
  faEye,
  faEyeSlash,
  faLock,
} from '@fortawesome/free-solid-svg-icons';

// حساب‌های آزمایشی Talkie
const MOCK_ACCOUNTS = [
  {
    username: 'admin',
    password: '123456',
    id: 'mock-admin',
    name: 'مدیر سیستم آزمایشی',
    jobTitle: 'مدیر کل سامانه',
    role: 'system_admin',
    roleLabel: 'مدیر سیستم',
  },
  {
    username: 'manager',
    password: '123456',
    id: 'mock-manager',
    name: 'مدیر واحد آزمایشی',
    jobTitle: 'مدیر واحد سازمانی',
    role: 'unit_manager',
    roleLabel: 'مدیر واحد',
  },
  {
    username: 'expert',
    password: '123456',
    id: 'mock-expert',
    name: 'کارشناس آزمایشی',
    jobTitle: 'کارشناس پشتیبانی',
    role: 'support_expert',
    roleLabel: 'کارشناس پشتیبانی',
  },
  {
    username: 'reviewer',
    password: '123456',
    id: 'mock-reviewer',
    name: 'مسئول بازخورد آزمایشی',
    jobTitle: 'مسئول بررسی بازخورد',
    role: 'feedback_reviewer',
    roleLabel: 'مسئول بررسی بازخورد',
  },
  {
    username: 'user',
    password: '123456',
    id: 'mock-user',
    name: 'کاربر آزمایشی',
    jobTitle: 'کاربر سازمان',
    role: 'ordinary_user',
    roleLabel: 'کاربر عادی',
  },
];

export default function LoginView() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [showPassword, setShowPassword] = useState(false);
  const [authStatus, setAuthStatus] = useState('');
  const [isSigningIn, setIsSigningIn] = useState(false);

  function submitLogin() {
    setAuthStatus('');

    const cleanUsername = username.trim().toLowerCase();

    if (!cleanUsername || !password) {
      setAuthStatus(
        'لطفاً نام کاربری و رمز عبور خود را وارد کنید.'
      );
      return;
    }

    const account = MOCK_ACCOUNTS.find(
      (item) =>
        item.username === cleanUsername &&
        item.password === password
    );

    if (!account) {
      setAuthStatus(
        'نام کاربری یا رمز عبور اشتباه است.'
      );
      return;
    }

    setIsSigningIn(true);

    localStorage.setItem(
      'access_token',
      `mock-token-${account.id}`
    );

    localStorage.removeItem('token');
    localStorage.removeItem('pending_tfa_login_token');

    localStorage.setItem(
      'user',
      JSON.stringify({
        id: account.id,
        username: account.username,
        email: `${account.username}@talkie.local`,
        name: account.name,
        fullName: account.name,
        jobTitle: account.jobTitle,
        role: account.role,
        roleLabel: account.roleLabel,
        avatar: null,
        isMockUser: true,
      })
    );

    window.location.replace('/preview/chat');
  }

  return (
    <Flex
      minH="100vh"
      w="100%"
      align="center"
      justify="center"
      position="relative"
      overflow="hidden"
      p={{ base: 4, md: 8 }}
      dir="rtl"
      background="linear-gradient(135deg, #12818C 0%, #1FA2B0 45%, #46CBD4 100%)"
    >
      {/* حباب وای فای */}
      <Flex
        position="absolute"
        top={{ base: '4%', md: '8%' }}
        left={{ base: '10%', md: '32%' }}
        w="90px"
        h="90px"
        borderRadius="full"
        align="center"
        justify="center"
        background="radial-gradient(circle at 30% 30%, rgba(255,255,255,0.35), rgba(255,255,255,0.06))"
        boxShadow="inset 0 0 20px rgba(255,255,255,0.25), 0 10px 25px rgba(0,70,80,0.12)"
        backdropFilter="blur(6px)"
        border="1px solid rgba(255,255,255,0.25)"
        pointerEvents="none"
      >
        <svg width="34" height="34" viewBox="0 0 24 24" fill="none" stroke="rgba(255,255,255,0.85)" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
          <path d="M12 20h.01" strokeWidth="3" />
          <path d="M8.5 16.5a5 5 0 0 1 7 0" />
          <path d="M5 13a10 10 0 0 1 14 0" />
          <path d="M1.5 9.5a15 15 0 0 1 21 0" />
        </svg>
      </Flex>

      {/* حباب شبکه */}
      <Flex
        position="absolute"
        top={{ base: '25%', md: '35%' }}
        left={{ base: '5%', md: '10%' }}
        w="160px"
        h="160px"
        borderRadius="full"
        align="center"
        justify="center"
        background="radial-gradient(circle at 30% 30%, rgba(255,255,255,0.32), rgba(255,255,255,0.05))"
        boxShadow="inset 0 0 30px rgba(255,255,255,0.25), 0 15px 35px rgba(0,70,80,0.15)"
        backdropFilter="blur(6px)"
        border="1px solid rgba(255,255,255,0.25)"
        pointerEvents="none"
      >
        <svg width="58" height="58" viewBox="0 0 24 24" fill="none" stroke="rgba(255,255,255,0.85)" strokeWidth="1.8" strokeLinecap="round" strokeLinejoin="round">
          <circle cx="12" cy="12" r="3" />
          <circle cx="18" cy="6" r="2.5" />
          <circle cx="6" cy="6" r="2.5" />
          <circle cx="18" cy="18" r="2.5" />
          <circle cx="6" cy="18" r="2.5" />
          <line x1="12" y1="12" x2="18" y2="6" />
          <line x1="12" y1="12" x2="6" y2="6" />
          <line x1="12" y1="12" x2="18" y2="18" />
          <line x1="12" y1="12" x2="6" y2="18" />
        </svg>
      </Flex>

      {/* حباب گفتگو */}
      <Flex
        position="absolute"
        top={{ base: '10%', md: '22%' }}
        right={{ base: '8%', md: '28%' }}
        w="75px"
        h="75px"
        borderRadius="full"
        align="center"
        justify="center"
        background="radial-gradient(circle at 30% 30%, rgba(255,255,255,0.35), rgba(255,255,255,0.05))"
        boxShadow="inset 0 0 20px rgba(255,255,255,0.22), 0 8px 20px rgba(0,70,80,0.1)"
        backdropFilter="blur(5px)"
        border="1px solid rgba(255,255,255,0.22)"
        pointerEvents="none"
      >
        <svg width="26" height="26" viewBox="0 0 24 24" fill="none" stroke="rgba(255,255,255,0.85)" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round">
          <path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z" />
          <circle cx="8" cy="10" r="1" fill="rgba(255,255,255,0.85)" />
          <circle cx="12" cy="10" r="1" fill="rgba(255,255,255,0.85)" />
          <circle cx="16" cy="10" r="1" fill="rgba(255,255,255,0.85)" />
        </svg>
      </Flex>

      {/* حباب امواج صوتی */}
      <Flex
        position="absolute"
        top={{ base: '42%', md: '45%' }}
        right={{ base: '4%', md: '12%' }}
        w="165px"
        h="165px"
        borderRadius="full"
        align="center"
        justify="center"
        background="radial-gradient(circle at 30% 30%, rgba(255,255,255,0.32), rgba(255,255,255,0.05))"
        boxShadow="inset 0 0 32px rgba(255,255,255,0.25), 0 15px 35px rgba(0,70,80,0.15)"
        backdropFilter="blur(6px)"
        border="1px solid rgba(255,255,255,0.25)"
        pointerEvents="none"
      >
        <svg width="55" height="55" viewBox="0 0 24 24" fill="none" stroke="rgba(255,255,255,0.85)" strokeWidth="2" strokeLinecap="round">
          <line x1="4" y1="10" x2="4" y2="14" />
          <line x1="8" y1="7" x2="8" y2="17" />
          <line x1="12" y1="4" x2="12" y2="20" />
          <line x1="16" y1="6" x2="16" y2="18" />
          <line x1="20" y1="10" x2="20" y2="14" />
        </svg>
      </Flex>

      {/* نیم دایره درخشان */}
      <Box
        position="absolute"
        w={{ base: '600px', md: '1050px' }}
        h={{ base: '600px', md: '1050px' }}
        borderRadius="full"
        bottom={{ base: '-400px', md: '-600px' }}
        left="50%"
        transform="translateX(-50%)"
        background="radial-gradient(circle, rgba(255,255,255,0.12) 0%, rgba(255,255,255,0.48) 100%)"
        border="1px solid rgba(255,255,255,0.35)"
        pointerEvents="none"
      />

      {/* خط موج ارتباطی */}
      <Box
        position="absolute"
        bottom={{ base: '12%', md: '16%' }}
        left="0"
        right="0"
        h="70px"
        opacity={0.35}
        pointerEvents="none"
      >
        <svg width="100%" height="100%" viewBox="0 0 1440 70" preserveAspectRatio="none">
          <path
            d="M0,35 L450,35 L470,25 L485,45 L500,20 L515,55 L530,10 L545,60 L560,30 L575,40 L590,35 L910,35 L925,20 L940,55 L955,10 L970,60 L985,25 L1000,45 L1015,35 L1440,35"
            fill="none"
            stroke="#ffffff"
            strokeWidth="2.5"
            strokeLinecap="round"
            strokeLinejoin="round"
          />
        </svg>
      </Box>

      {/* کارت ورود */}
      <Box
        position="relative"
        zIndex={2}
        w="100%"
        maxW="430px"
        bg="rgba(255,255,255,0.9)"
        backdropFilter="blur(20px)"
        border="1px solid rgba(255,255,255,0.75)"
        borderRadius="3xl"
        p={{ base: 7, md: 9 }}
        boxShadow="0 30px 65px rgba(0,60,70,0.18), inset 0 0 20px rgba(255,255,255,0.2)"
      >
        <VStack spacing={5} align="stretch">

          {/* لوگو و عنوان */}
          <VStack spacing={2} align="center">
            <Image
              src="/talkie-logo.png"
              alt="Talkie"
              boxSize="250px"
              objectFit="contain"
              fallback={
                <Box
                  w="180px"
                  h="180px"
                  borderRadius="full"
                  bgGradient="linear(to-br, #1FA2B0, #14808C)"
                  display="flex"
                  alignItems="center"
                  justifyContent="center"
                  boxShadow="0 8px 20px rgba(31,162,176,0.25)"
                >
                  <FontAwesomeIcon
                    icon={faUser}
                    color="white"
                    style={{ fontSize: '38px' }}
                  />
                </Box>
              }
            />


            <Text
              color="#64748B"
              fontSize="sm"
              textAlign="center"
              lineHeight="1.9"
            >
              برای ورود به سامانه، اطلاعات حساب کاربری خود را وارد کنید.
            </Text>
          </VStack>

          {/* پیام خطا */}
          {authStatus && (
            <Box
              bg="rgba(255,247,237,0.95)"
              border="1px solid #FED7AA"
              borderRadius="xl"
              p={3}
            >
              <Text
                color="#C2410C"
                fontSize="sm"
                textAlign="center"
                fontWeight="600"
              >
                {authStatus}
              </Text>
            </Box>
          )}

          {/* فرم نام کاربری و رمز عبور */}
          <VStack spacing={5} align="stretch">

            {/* نام کاربری */}
            <FormControl>
              <FormLabel
                color="#177A85"
                fontSize="sm"
                fontWeight="700"
                mb={2}
              >
                نام کاربری
              </FormLabel>

              <InputGroup>
                <Input
                  variant="flushed"
                  value={username}
                  onChange={(e) => setUsername(e.target.value)}
                  onKeyDown={(e) => {
                    if (e.key === 'Enter') submitLogin();
                  }}
                  placeholder="شناسه کاربری سازمانی"
                  autoComplete="username"
                  color="#2D3748"
                  fontSize="sm"
                  pr={10}
                  borderColor="#CBD5E1"
                  _placeholder={{ color: '#94A3B8' }}
                  _hover={{ borderColor: '#94A3B8' }}
                  _focus={{
                    borderColor: '#1FA2B0',
                    boxShadow: '0 1px 0 0 #1FA2B0',
                  }}
                />

                <InputLeftElement pointerEvents="none" pt={1}>
                  <FontAwesomeIcon
                    icon={faUser}
                    color="#64748B"
                    style={{ fontSize: '15px' }}
                  />
                </InputLeftElement>
              </InputGroup>
            </FormControl>

            {/* رمز عبور */}
            <FormControl>
              <FormLabel
                color="#177A85"
                fontSize="sm"
                fontWeight="700"
                mb={2}
              >
                <FontAwesomeIcon
                  icon={faLock}
                  style={{
                    marginLeft: '8px',
                    fontSize: '13px',
                  }}
                />
                رمز عبور
              </FormLabel>

              
<InputGroup>
  <Input
    variant="flushed"
    type={showPassword ? 'text' : 'password'}
    value={password}
    onChange={(e) => setPassword(e.target.value)}
    onKeyDown={(e) => {
      if (e.key === 'Enter') submitLogin();
    }}
    placeholder="رمز عبور سازمانی"
    autoComplete="current-password"
    color="#2D3748"
    fontSize="sm"
    pl={10}
    pr={2}
    borderColor="#CBD5E1"
    _placeholder={{ color: '#94A3B8' }}
    _hover={{ borderColor: '#94A3B8' }}
    _focus={{
      borderColor: '#1FA2B0',
      boxShadow: '0 1px 0 0 #1FA2B0',
    }}
    sx={{
      '&::-ms-reveal': {
        display: 'none',
      },
      '&::-ms-clear': {
        display: 'none',
      },
    }}
  />

  <InputLeftElement pt={1}>
    <IconButton
      aria-label={showPassword ? 'مخفی کردن رمز عبور' : 'نمایش رمز عبور'}
      variant="ghost"
      size="sm"
      onClick={() => setShowPassword(!showPassword)}
      _hover={{ bg: 'transparent' }}
      icon={
        <FontAwesomeIcon
          icon={showPassword ? faEyeSlash : faEye}
          color="#64748B"
          style={{ fontSize: '15px' }}
        />
      }
    />
  </InputLeftElement>
</InputGroup>

            </FormControl>
          </VStack>

          {/* دکمه ورود */}
          <Button
            onClick={submitLogin}
            isLoading={isSigningIn}
            loadingText="در حال ورود..."
            isDisabled={isSigningIn}
            w="100%"
            h="52px"
            mt={2}
            borderRadius="xl"
            bg="#1FA2B0"
            color="white"
            fontWeight="bold"
            fontSize="md"
            boxShadow="0 8px 20px rgba(31,162,176,0.25)"
            _hover={{
              bg: '#188894',
              transform: 'translateY(-2px)',
              boxShadow: '0 12px 25px rgba(31,162,176,0.3)',
            }}
            _active={{
              bg: '#136F79',
              transform: 'translateY(0)',
            }}
            transition="all 0.2s ease"
          >
            ورود به حساب کاربری
          </Button>

          {/* پایین کارت */}
          <Text
            color="#64748B"
            fontSize="xs"
            textAlign="center"
            pt={2}
          >
            ارتباطی امن، سریع و یکپارچه
          </Text>

          <Text
            color="#94A3B8"
            fontSize="10px"
            textAlign="center"
          >
            EDW | سامانه ارتباطات داخلی سازمان
          </Text>

        </VStack>
      </Box>
    </Flex>
  );
}
