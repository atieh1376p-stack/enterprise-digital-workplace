
import React, { useState } from 'react';
import {
  Avatar,
  Badge,
  Box,
  Button,
  Divider,
  Flex,
  HStack,
  Input,
  Text,
  VStack,
  Table,
  Thead,
  Tbody,
  Tr,
  Th,
  Td,
  TableContainer,
} from '@chakra-ui/react';

type Attachment = {
  name: string;
  size: number;
  type: string;
  url: string;
};

type Message = {
  id: number;
  sender: string;
  text: string;
  time: string;
  mine: boolean;
  attachments?: Attachment[];
};

const initialMessagesByRoom: Record<string, Message[]> = {
  general: [
    { id: 1, sender: 'علی رضایی', text: 'سلام، صبح همگی بخیر 🌷', time: '08:30', mine: false },
    { id: 2, sender: 'سارا محمدی', text: 'صبح شما هم بخیر. جلسه امروز چه ساعتی برگزار می‌شود؟', time: '08:32', mine: false },
    { id: 3, sender: 'کاربر آزمایشی', text: 'سلام، جلسه ساعت ۱۰ برگزار می‌شود.', time: '08:35', mine: true },
  ],
  management: [
    { id: 4, sender: 'مدیر واحد', text: 'گزارش عملکرد هفتگی لطفاً تا پایان امروز ارسال شود.', time: '09:00', mine: false },
  ],
  support: [
    { id: 5, sender: 'کارشناس پشتیبانی', text: 'برای ثبت درخواست پشتیبانی، مشکل خود را توضیح دهید.', time: '09:15', mine: false },
  ],
  projects: [
    { id: 6, sender: 'محمد کریمی', text: 'وضعیت پیشرفت پروژه را در این اتاق به اشتراک می‌گذاریم.', time: '09:20', mine: false },
  ],
};

const rooms = [
  { id: 'general', name: 'عمومی', count: 12 },
  { id: 'management', name: 'مدیریت', count: 5 },
  { id: 'support', name: 'پشتیبانی', count: 8 },
  { id: 'projects', name: 'پروژه‌ها', count: 3 },
];
const roleMenus: Record<string, { label: string; icon: string }[]> = {
  system_admin: [
    { label: 'مدیریت کاربران', icon: '👥' },
    { label: 'مدیریت نقش‌ها', icon: '🛡️' },
    { label: 'تنظیمات سامانه', icon: '⚙️' },
    { label: 'گزارش‌های مدیریتی', icon: '📊' },
  ],

  unit_manager: [
    { label: 'اعضای واحد', icon: '👥' },
    { label: 'گزارش عملکرد واحد', icon: '📊' },
    { label: 'درخواست‌های واحد', icon: '📨' },
  ],

  support_expert: [
    { label: 'درخواست‌های پشتیبانی', icon: '🎫' },
    { label: 'تیکت‌های من', icon: '📋' },
  ],

  feedback_reviewer: [
    { label: 'بازخوردهای دریافتی', icon: '💬' },
    { label: 'بررسی پیشنهادها', icon: '📝' },
  ],

  ordinary_user: [
    { label: 'ثبت درخواست', icon: '➕' },
    { label: 'درخواست‌های من', icon: '📋' },
  ],
};
const members = [
  { name: 'علی رضایی', role: 'مدیر واحد', online: true },
  { name: 'سارا محمدی', role: 'کارشناس', online: true },
  { name: 'محمد کریمی', role: 'عضو سازمان', online: true },
  { name: 'مریم احمدی', role: 'عضو سازمان', online: false },
  { name: 'رضا حسینی', role: 'کارشناس پشتیبانی', online: false },
];
const mockUsers = [
  {
    id: 1,
    name: 'علی رضایی',
    username: 'ali.rezaei',
    jobTitle: 'مدیر واحد فناوری',
    role: 'مدیر واحد',
    status: 'فعال',
  },
  {
    id: 2,
    name: 'سارا محمدی',
    username: 'sara.mohammadi',
    jobTitle: 'کارشناس پشتیبانی',
    role: 'کارشناس',
    status: 'فعال',
  },
  {
    id: 3,
    name: 'محمد کریمی',
    username: 'mohammad.karimi',
    jobTitle: 'کارشناس شبکه',
    role: 'کاربر عادی',
    status: 'فعال',
  },
  {
    id: 4,
    name: 'مریم احمدی',
    username: 'maryam.ahmadi',
    jobTitle: 'کارشناس اداری',
    role: 'کاربر عادی',
    status: 'غیرفعال',
  },
  {
    id: 5,
    name: 'رضا حسینی',
    username: 'reza.hosseini',
    jobTitle: 'کارشناس فنی',
    role: 'کارشناس پشتیبانی',
    status: 'فعال',
  },
];
type CurrentUser = {
  id: string;
  username: string;
  name: string;
  fullName: string;
  jobTitle: string;
  role: string;
  roleLabel: string;
};

const getCurrentUser = (): CurrentUser => {
  const savedUser = localStorage.getItem('user');

  if (savedUser) {
    try {
      return JSON.parse(savedUser) as CurrentUser;
    } catch {
      console.error('اطلاعات کاربر قابل خواندن نیست.');
    }
  }

  return {
    id: 'guest',
    username: 'guest',
    name: 'کاربر مهمان',
    fullName: 'کاربر مهمان',
    jobTitle: 'بدون سمت سازمانی',
    role: 'ordinary_user',
    roleLabel: 'کاربر عادی',
  };
};


export default function MockChatPreviewView() {
  const [currentUser] = useState<CurrentUser>(() => getCurrentUser());

  const currentMenu = roleMenus[currentUser.role] || roleMenus.ordinary_user;

  const [activeRoom, setActiveRoom] = useState('general');
  const [activeMenu, setActiveMenu] = useState('all');
  const [userSearch, setUserSearch] = useState('');

  const [message, setMessage] = useState('');
  const [selectedFiles, setSelectedFiles] = useState<File[]>([]);
  const [messagesByRoom, setMessagesByRoom] = useState(initialMessagesByRoom);
  const [searchOpen, setSearchOpen] = useState(false);
  const [searchQuery, setSearchQuery] = useState('');
  const messages = messagesByRoom[activeRoom] || [];
  const selectedRoom = rooms.find((room) => room.id === activeRoom);
  const filteredUsers = mockUsers.filter((user) =>
  user.name.toLowerCase().includes(userSearch.toLowerCase()) ||
  user.username.toLowerCase().includes(userSearch.toLowerCase()) ||
  user.jobTitle.toLowerCase().includes(userSearch.toLowerCase())
);
  const filteredMessages = messages.filter((item) => {
  const query = searchQuery.trim().toLowerCase();

    if (!query) return true;

    return (
      item.text.toLowerCase().includes(query) ||
      item.sender.toLowerCase().includes(query)
    );
  });

    const sendMessage = () => {
  const value = message.trim();

  if (!value && selectedFiles.length === 0) return;

  const attachments: Attachment[] = selectedFiles.map((file) => ({
    name: file.name,
    size: file.size,
    type: file.type,
    url: URL.createObjectURL(file),
  }));

  const newMessage: Message = {
    id: Date.now(),
    sender: currentUser.fullName || currentUser.name,
    text: value,
    time: new Date().toLocaleTimeString('fa-IR', {
      hour: '2-digit',
      minute: '2-digit',
    }),
    mine: true,
    attachments,
  };

  setMessagesByRoom((previous) => ({
    ...previous,
    [activeRoom]: [...(previous[activeRoom] || []), newMessage],
  }));

  setMessage('');
  setSelectedFiles([]);
};

  return (
    <Flex
      height="100vh"
      width="100%"
      bg="#F4F7FB"
      color="#1E293B"
      direction="row"
      overflow="hidden"
      dir="rtl"
    >
      {/* Organization sidebar */}
      <Flex
        width="265px"
        bg="white"
        borderLeft="1px solid"
        borderColor="#E2E8F0"
        direction="column"
        p={4}
        flexShrink={0}
      >
        <HStack mb={2}>
          <Box bg="#2563EB" color="white" borderRadius="lg" p={2}>
            <Text fontWeight="bold" fontSize="lg">T</Text>
          </Box>
          <Box>
            <Text fontSize="xl" fontWeight="bold">Talkie</Text>
            <Text fontSize="xs" color="gray.500">سامانه ارتباطات سازمانی</Text>
          </Box>
        </HStack>

        <Box bg="#F1F5F9" p={3} borderRadius="lg" my={5}>
          <Text fontSize="xs" color="gray.500" mb={1}>سازمان فعال</Text>
          <Text fontWeight="bold" fontSize="sm">سازمان مرکزی</Text>
          <Text fontSize="xs" color="gray.500">۵ واحد سازمانی</Text>
        </Box>

        <Text fontSize="xs" color="gray.500" fontWeight="bold" mb={3}>
          فضای کاری
        </Text>

        <VStack align="stretch" spacing={2}>
  <Flex
  p={3}
  borderRadius="lg"
  bg={activeMenu === 'all' ? '#EFF6FF' : 'transparent'}
  color={activeMenu === 'all' ? '#2563EB' : '#475569'}
  align="center"
  cursor="pointer"
  _hover={{ bg: '#F1F5F9' }}
  onClick={() => setActiveMenu('all')}
  transition="all 0.2s"
>
  <Text fontSize="sm" fontWeight={activeMenu === 'all' ? 'bold' : 'normal'}>
    ▦ همه گفتگوها
  </Text>
</Flex>

  {currentMenu.map((item) => (
  <Flex
    key={item.label}
    p={3}
    borderRadius="lg"
    align="center"
    cursor="pointer"
    bg={activeMenu === item.label ? '#EFF6FF' : 'transparent'}
    color={activeMenu === item.label ? '#2563EB' : 'gray.600'}
    _hover={{ bg: '#F1F5F9' }}
    onClick={() => setActiveMenu(item.label)}
    transition="all 0.2s"
  >
    <Text fontSize="sm" fontWeight={activeMenu === item.label ? 'bold' : 'normal'}>
      {item.icon} {item.label}
    </Text>
  </Flex>
  ))}
</VStack>

        <Divider my={5} borderColor="#E2E8F0" />

        <HStack justify="space-between" mb={3}>
          <Text fontSize="xs" color="gray.500" fontWeight="bold">
            اتاق‌های گفتگو
          </Text>
          <Text fontSize="lg" color="blue.500">+</Text>
        </HStack>

        <VStack align="stretch" spacing={2}>
          {rooms.map((room) => (
            <Flex
              key={room.id}
              p={3}
              borderRadius="lg"
              bg={activeRoom === room.id ? '#EFF6FF' : 'transparent'}
              color={activeRoom === room.id ? '#2563EB' : '#475569'}
              cursor="pointer"
              justify="space-between"
              align="center"
              onClick={() => setActiveRoom(room.id)}
              _hover={{ bg: '#F1F5F9' }}
            >
              <Text fontSize="sm" fontWeight={activeRoom === room.id ? 'bold' : 'normal'}>
                # {room.name}
              </Text>
              <Badge colorScheme={activeRoom === room.id ? 'blue' : 'gray'}>
                {room.count}
              </Badge>
            </Flex>
          ))}
        </VStack>

        <Box flex="1" />

        <Divider mb={4} borderColor="#E2E8F0" />

        
        <HStack spacing={3}>
          <Avatar
            size="md"
            name={currentUser.fullName || currentUser.name}
            bg="#DCEFEB"
            color="#087E75"
          />

          <Box flex="1" minWidth="0">
            <Text
              fontSize="sm"
              fontWeight="bold"
              color="#1E293B"
              noOfLines={1}
            >
              {currentUser.fullName || currentUser.name}
            </Text>

            <Text fontSize="xs" color="gray.500" noOfLines={1}>
              {currentUser.jobTitle}
            </Text>

            <Badge colorScheme="teal" mt={1}>
              {currentUser.roleLabel}
            </Badge>
          </Box>

                    <Text color="gray.500">⚙</Text>
        </HStack>

        <Button
          mt={3}
          width="100%"
          size="sm"
          variant="outline"
          colorScheme="red"
          onClick={() => {
            localStorage.removeItem('access_token');
            localStorage.removeItem('user');
            localStorage.removeItem('pending_tfa_login_token');

            window.location.replace('/login');
          }}
        >
          خروج از حساب
        </Button>

      </Flex>
      {activeMenu === 'مدیریت کاربران' ? (
  <Flex flex="1" direction="column" minWidth="0" bg="#F8FAFC" p={6}>
    <HStack justify="space-between" mb={6}>
      <Box>
        <Text fontSize="2xl" fontWeight="bold" color="#1E293B">
          مدیریت کاربران
        </Text>
        <Text fontSize="sm" color="gray.500" mt={2}>
          مشاهده و مدیریت کاربران سامانه Talkie
        </Text>
      </Box>

      <Button colorScheme="blue">
        + افزودن کاربر جدید
      </Button>
    </HStack>

    <HStack mb={5}>
      <Input
        placeholder="جستجو بر اساس نام، نام کاربری یا سمت..."
        value={userSearch}
        onChange={(event) => setUserSearch(event.target.value)}
        bg="white"
        maxWidth="450px"
      />
      <Badge colorScheme="blue" p={2}>
        {filteredUsers.length} کاربر
      </Badge>
    </HStack>

    <Box bg="white" borderRadius="xl" border="1px solid #E2E8F0" overflowX="auto">
      <TableContainer>
        <Table variant="simple">
          <Thead bg="#F8FAFC">
            <Tr>
              <Th>نام و نام خانوادگی</Th>
              <Th>نام کاربری</Th>
              <Th>سمت سازمانی</Th>
              <Th>نقش</Th>
              <Th>وضعیت</Th>
              <Th>عملیات</Th>
            </Tr>
          </Thead>

          <Tbody>
            {filteredUsers.map((user) => (
              <Tr key={user.id}>
                <Td>
                  <HStack>
                    <Avatar size="sm" name={user.name} />
                    <Text fontWeight="medium">{user.name}</Text>
                  </HStack>
                </Td>
                <Td>{user.username}</Td>
                <Td>{user.jobTitle}</Td>
                <Td>{user.role}</Td>
                <Td>
                  <Badge colorScheme={user.status === 'فعال' ? 'green' : 'red'}>
                    {user.status}
                  </Badge>
                </Td>
                <Td>
                  <Button size="xs" colorScheme="blue" variant="ghost">
                    ویرایش
                  </Button>
                  <Button size="xs" colorScheme="red" variant="ghost">
                    حذف
                  </Button>
                </Td>
              </Tr>
            ))}

            {filteredUsers.length === 0 && (
              <Tr>
                <Td colSpan={6}>
                  <Text textAlign="center" color="gray.500" py={5}>
                    کاربری پیدا نشد.
                  </Text>
                </Td>
              </Tr>
            )}
          </Tbody>
        </Table>
      </TableContainer>
    </Box>
  </Flex>
) : (
  <>
    {/* Main chat */}
    <Flex flex="1" direction="column" minWidth="0" bg="#F8FAFC">
        <Flex
          bg="white"
          p={4}
          borderBottom="1px solid"
          borderColor="#E2E8F0"
          align="center"
          justify="space-between"
          wrap="wrap"
          gap={3}
        >
          <Box>
            <Text fontSize="lg" fontWeight="bold"># {selectedRoom?.name}</Text>
            <Text fontSize="xs" color="gray.500">
              فضای گفتگوی سازمانی · {selectedRoom?.count} عضو
            </Text>
          </Box>

          <HStack spacing={2}>
            <Button
  		size="sm"
  		variant="outline"
  		colorScheme="blue"
  		onClick={() => {
   		setSearchOpen((previous) => !previous);
    		setSearchQuery('');
  		}}
		>
  		{searchOpen ? 'بستن جستجو' : 'جستجو'}
		</Button>
            <Button size="sm" variant="outline" colorScheme="blue">فایل‌ها</Button>
            <Button size="sm" variant="outline" colorScheme="blue">اطلاعات اتاق</Button>
          </HStack>
        </Flex>

        <Flex flex="1" direction="column" minHeight="0" p={5}>
	{searchOpen && (
  		<Box mb={4}>
    		<Input
      		value={searchQuery}
      		onChange={(event) => setSearchQuery(event.target.value)}
      		placeholder="جستجو در متن پیام یا نام کاربر..."
      		bg="white"
      		borderColor="#CBD5E1"
      		color="#1E293B"
      		autoFocus
    		/>
    		<Text fontSize="xs" color="gray.500" mt={2}>
      		{filteredMessages.length} پیام پیدا شد
    		</Text>
  		</Box>
		)}
          <Box flex="1" overflowY="auto">
            <VStack align="stretch" spacing={5}>
              <Text textAlign="center" color="gray.400" fontSize="xs">
                امروز
              </Text>

              {filteredMessages.map((item) => (
                <Flex
                  key={item.id}
                  justify={item.mine ? 'flex-start' : 'flex-end'}
                  align="flex-start"
                  gap={2}
                >
                  {!item.mine && <Avatar size="sm" name={item.sender} />}

                  <Box
                    maxWidth="75%"
                    bg={item.mine ? '#DBEAFE' : 'white'}
                    border="1px solid"
                    borderColor={item.mine ? '#BFDBFE' : '#E2E8F0'}
                    borderRadius="xl"
                    p={3}
                    boxShadow="sm"
                  >
                    <HStack justify="space-between" mb={2} spacing={4}>
                      <Text fontSize="xs" fontWeight="bold" color="#334155">
                        {item.sender}
                      </Text>
                      <Text fontSize="xs" color="gray.500">{item.time}</Text>
                    </HStack>
                    <Text fontSize="sm" color="#1E293B" whiteSpace="pre-wrap">
                      {item.text}
                    </Text>
                  </Box>

                  {item.mine && (
  <Avatar
    size="sm"
    name={currentUser.fullName || currentUser.name}
    bg="#DCEFEB"
    color="#087E75"
  />
)}
                </Flex>
              ))}
            </VStack>
          </Box>

          <Box
            mt={4}
            bg="white"
            p={3}
            borderRadius="xl"
            border="1px solid"
            borderColor="#E2E8F0"
            boxShadow="sm"
          >
            <Input
              value={message}
              onChange={(event) => setMessage(event.target.value)}
              onKeyDown={(event) => {
                if (event.key === 'Enter') sendMessage();
              }}
              placeholder="پیام خود را بنویسید..."
              border="none"
              color="#1E293B"
              _focus={{ boxShadow: 'none' }}
            />
	    {selectedFiles.length > 0 && (
  		<VStack align="stretch" spacing={1} mt={2}>
    		{selectedFiles.map((file, index) => (
      		<HStack key={`${file.name}-${index}`} justify="space-between">
        		<Text fontSize="xs" color="blue.600">
         		 📎 {file.name}
        		</Text>
        		<Button
         		size="xs"
         		colorScheme="red"
          		variant="ghost"
          		onClick={() =>
            		setSelectedFiles((previous) =>
              		previous.filter((_, i) => i !== index)
            		)
          		}
        		>
          		حذف				
        		</Button>
      		</HStack>
    		))}
  		</VStack>
		)}
	    <Flex justify="space-between" align="center" mt={2}>
  		<HStack spacing={2}>
    		<Box as="label" position="relative" display="inline-flex">
      		<Button
        		as="span"
        		size="sm"
        		variant="ghost"
        		colorScheme="gray"
        		pointerEvents="none"
      		>
        		📎 پیوست فایل
      		</Button>

      		<input
        		type="file"
        		multiple
        		onChange={(event) => {
          		const files = Array.from(event.target.files || []);
          		setSelectedFiles((previous) => [...previous, ...files]);
          		event.target.value = '';
        		}}
        		style={{
          		position: 'absolute',
          		inset: 0,
          		width: '100%',
          		height: '100%',
          		opacity: 0,
          		cursor: 'pointer',
        		}}
      		/>
    		</Box>

    		<Button size="sm" variant="ghost" colorScheme="gray">
      		ایموجی
    		</Button>
  		</HStack>

  		<Button
    		size="sm"
    		colorScheme="blue"
    		onClick={sendMessage}
    		isDisabled={!message.trim() && selectedFiles.length === 0}
  		>
   		 ارسال پیام
  		</Button>
		</Flex>
          </Box>
        </Flex>
            </Flex>
  </>
)}
      {/* Members sidebar */}
      <Flex
        width="245px"
        bg="white"
        borderRight="1px solid"
        borderColor="#E2E8F0"
        direction="column"
        p={4}
        flexShrink={0}
      >
        <Text fontWeight="bold" fontSize="md" mb={1}>اعضای اتاق</Text>
        <Text fontSize="xs" color="gray.500" mb={5}>
          {members.length} عضو در فهرست نمونه
        </Text>

        <Text fontSize="xs" color="green.600" fontWeight="bold" mb={3}>
          آنلاین
        </Text>

        <VStack align="stretch" spacing={4}>
          {members.filter((member) => member.online).map((member) => (
            <HStack key={member.name}>
              <Avatar size="sm" name={member.name} />
              <Box flex="1">
                <Text fontSize="sm" fontWeight="medium">{member.name}</Text>
                <Text fontSize="xs" color="gray.500">{member.role}</Text>
              </Box>
              <Box width="8px" height="8px" borderRadius="full" bg="green.400" />
            </HStack>
          ))}
        </VStack>

        <Divider my={5} borderColor="#E2E8F0" />

        <Text fontSize="xs" color="gray.500" fontWeight="bold" mb={3}>
          آفلاین
        </Text>

        <VStack align="stretch" spacing={4}>
          {members.filter((member) => !member.online).map((member) => (
            <HStack key={member.name}>
              <Avatar size="sm" name={member.name} opacity={0.55} />
              <Box flex="1">
                <Text fontSize="sm" color="gray.600">{member.name}</Text>
                <Text fontSize="xs" color="gray.400">{member.role}</Text>
              </Box>
              <Box width="8px" height="8px" borderRadius="full" bg="gray.300" />
            </HStack>
          ))}
        </VStack>
      </Flex>
    </Flex>
  );
}
