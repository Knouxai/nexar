import { Tabs } from "expo-router";
import { useSafeAreaInsets } from "react-native-safe-area-context";

import { HapticTab } from "@/components/haptic-tab";
import { IconSymbol } from "@/components/ui/icon-symbol";
import { Platform } from "react-native";
import { useColors } from "@/hooks/use-colors";

export default function TabLayout() {
  const colors = useColors();
  const insets = useSafeAreaInsets();
  const bottomPadding = Platform.OS === "web" ? 12 : Math.max(insets.bottom, 8);
  const tabBarHeight = 56 + bottomPadding;

  return (
    <Tabs
      screenOptions={{
        tabBarActiveTintColor: colors.tint,
        headerShown: false,
        tabBarButton: HapticTab,
        tabBarStyle: {
          paddingTop: 8,
          paddingBottom: bottomPadding,
          height: tabBarHeight,
          backgroundColor: colors.background,
          borderTopColor: colors.border,
          borderTopWidth: 0.5,
        },
      }}
    >
      <Tabs.Screen
        name="index"
        options={{
          title: "Home",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="house.fill" color={color} />,
        }}
      />
      <Tabs.Screen
        name="screen-recording"
        options={{
          title: "Recording",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="videocam" color={color} />,
        }}
      />
      <Tabs.Screen
        name="audio-recording"
        options={{
          title: "Audio",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="mic" color={color} />,
        }}
      />
      <Tabs.Screen
        name="video-editing"
        options={{
          title: "Edit",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="edit" color={color} />,
        }}
      />
      <Tabs.Screen
        name="cloud-sync"
        options={{
          title: "Cloud",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="cloud-upload" color={color} />,
        }}
      />
      <Tabs.Screen
        name="settings"
        options={{
          title: "Settings",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="settings" color={color} />,
        }}
      />
      <Tabs.Screen
        name="developer"
        options={{
          title: "Developer",
          tabBarIcon: ({ color }) => <IconSymbol size={28} name="person" color={color} />,
        }}
      />
    </Tabs>
  );
}
