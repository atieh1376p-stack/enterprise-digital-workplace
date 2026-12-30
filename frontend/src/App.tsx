import {
  Button,
  ChakraProvider,
  extendTheme,
  Modal,
  ModalBody,
  ModalCloseButton,
  ModalContent,
  ModalFooter,
  ModalHeader,
  ModalOverlay,
  useDisclosure,
} from "@chakra-ui/react";
import AppRouteProvider from "./routes/AppRouteProvider";
import React, { useEffect } from "react";
import "./index.css";
import "./App.css";
import "@fontsource/sora";

const config = {
  initialColorMode: "dark" as const,
  useSystemColorMode: false,
};

const theme = extendTheme({
  config,
  fonts: {
    heading: `"NumClean", "NazninLike", "Ossem", "Vazirmatn", "B Naznin", Sora, Roboto, "Helvetica Neue", Helvetica, Arial, sans-serif`,
    body: `"NumClean", "NazninLike", "Ossem", "Vazirmatn", "B Naznin", Sora, Roboto, "Helvetica Neue", Helvetica, Arial, sans-serif`,
  },
  colors: {
    light: {
      bg: "#ffffff",
      text: "#000000",
      border: "#e0e0e0",
      hover: "#f5f5f5",
    },
    dark: {
      bg: "#1a1a1a",
      text: "#ffffff",
      border: "#333333",
      hover: "#2a2a2a",
    },
  },
  semanticTokens: {
    colors: {
      "bg-primary": {
        light: "#ffffff",
        dark: "#1a1a1a",
      },
      "bg-secondary": {
        light: "#f5f5f5",
        dark: "#2a2a2a",
      },
      "text-primary": {
        light: "#000000",
        dark: "#ffffff",
      },
      "border-color": {
        light: "#e0e0e0",
        dark: "#333333",
      },
    },
  },
  styles: {
    global: (props: { colorMode: "light" | "dark" }) => ({
      "html, body": {
        fontFamily: "body",
        fontVariantNumeric: "tabular-nums lining-nums",
        fontFeatureSettings: '"tnum" 1, "lnum" 1, "ss01" 1',
        bg: props.colorMode === "dark" ? "#1a1a1a" : "#ffffff",
        color: props.colorMode === "dark" ? "#ffffff" : "#000000",
      },
    }),
  },
});

function App() {
  return (
    <ChakraProvider theme={theme}>
      <AppRouteProvider />
      {/* <BasicUsage /> */}
    </ChakraProvider>
  );
}

export default App;

function BasicUsage() {
  const { isOpen, onOpen, onClose } = useDisclosure();

  useEffect(() => {
    onOpen();
  }, [onOpen]);

  return (
    <>
      <Button onClick={onOpen}>Open Modal</Button>

      <Modal isOpen={isOpen} onClose={onClose}>
        <ModalOverlay />
        <ModalContent>
          <ModalHeader>Modal Title</ModalHeader>
          <ModalCloseButton />
          <ModalBody>Body</ModalBody>

          <ModalFooter>
            <Button colorScheme="blue" mr={3} onClick={onClose}>
              Close
            </Button>
            <Button variant="ghost">Secondary Action</Button>
          </ModalFooter>
        </ModalContent>
      </Modal>
    </>
  );
}