import { ScrollView, Text, View, Pressable, Switch } from "react-native";
import { ScreenContainer } from "@/components/screen-container";
import { useState } from "react";
import { useColorScheme } from "@/hooks/use-color-scheme";
import { useColors } from "@/hooks/use-colors";
import { MaterialIcons } from "@expo/vector-icons";

export default function SettingsScreen() {
  const colorScheme = useColorScheme();
  const colors = useColors();
  const [darkMode, setDarkMode] = useState(colorScheme === "dark");
  const [notifications, setNotifications] = useState(true);
  const [autoBackup, setAutoBackup] = useState(true);
  const [highQuality, setHighQuality] = useState(true);

  const settingsSections = [
    {
      title: "Display",
      items: [
        {
          label: "Dark Mode",
          value: darkMode,
          onChange: setDarkMode,
          icon: "dark-mode",
        },
      ],
    },
    {
      title: "Notifications",
      items: [
        {
          label: "Enable Notifications",
          value: notifications,
          onChange: setNotifications,
          icon: "notifications",
        },
      ],
    },
    {
      title: "Recording",
      items: [
        {
          label: "Auto Backup",
          value: autoBackup,
          onChange: setAutoBackup,
          icon: "backup",
        },
        {
          label: "High Quality Default",
          value: highQuality,
          onChange: setHighQuality,
          icon: "hd",
        },
      ],
    },
  ];

  return (
    <ScreenContainer className="p-4">
      <ScrollView contentContainerStyle={{ flexGrow: 1 }}>
        <View className="gap-6">
          {/* Header */}
          <View className="gap-2">
            <Text className="text-3xl font-bold text-foreground">Settings</Text>
            <Text className="text-base text-muted">Customize your app experience</Text>
          </View>

          {/* Settings Sections */}
          {settingsSections.map((section, sectionIndex) => (
            <View key={sectionIndex} className="gap-3">
              <Text className="text-lg font-semibold text-foreground">{section.title}</Text>
              <View className="bg-surface rounded-2xl border border-border overflow-hidden">
                {section.items.map((item, itemIndex) => (
                  <View
                    key={itemIndex}
                    className={`flex-row items-center justify-between p-4 ${
                      itemIndex < section.items.length - 1 ? "border-b border-border" : ""
                    }`}
                  >
                    <View className="flex-row items-center gap-3 flex-1">
                      <MaterialIcons name={item.icon as any} size={24} color={colors.primary} />
                      <Text className="text-base text-foreground">{item.label}</Text>
                    </View>
                    <Switch value={item.value} onValueChange={item.onChange} />
                  </View>
                ))}
              </View>
            </View>
          ))}

          {/* Storage Info */}
          <View className="bg-surface rounded-2xl p-6 border border-border gap-4">
            <Text className="text-lg font-semibold text-foreground">Storage</Text>
            <View className="gap-3">
              <View className="flex-row items-center justify-between">
                <Text className="text-sm text-muted">Used Space</Text>
                <Text className="text-sm font-semibold text-foreground">0 MB</Text>
              </View>
              <View className="bg-background rounded-full h-2 overflow-hidden">
                <View className="bg-primary h-full" style={{ width: "0%" }} />
              </View>
              <View className="flex-row items-center justify-between">
                <Text className="text-sm text-muted">Available</Text>
                <Text className="text-sm font-semibold text-foreground">Unlimited</Text>
              </View>
            </View>
          </View>

          {/* App Info */}
          <View className="bg-surface rounded-2xl p-6 border border-border gap-4">
            <Text className="text-lg font-semibold text-foreground">About</Text>
            <View className="gap-3">
              <View className="flex-row items-center justify-between">
                <Text className="text-sm text-muted">App Name</Text>
                <Text className="text-sm font-semibold text-foreground">Knoux Nexar Pro</Text>
              </View>
              <View className="flex-row items-center justify-between">
                <Text className="text-sm text-muted">Version</Text>
                <Text className="text-sm font-semibold text-foreground">1.0.0</Text>
              </View>
              <View className="flex-row items-center justify-between">
                <Text className="text-sm text-muted">Developer</Text>
                <Text className="text-sm font-semibold text-foreground">Eng. Sadek Elgazar</Text>
              </View>
            </View>
          </View>

          {/* Action Buttons */}
          <View className="gap-2">
            <Pressable className="bg-surface border border-border py-3 px-6 rounded-full active:opacity-70">
              <Text className="text-center text-base font-semibold text-foreground">
                Clear Cache
              </Text>
            </Pressable>

            <Pressable className="bg-surface border border-border py-3 px-6 rounded-full active:opacity-70">
              <Text className="text-center text-base font-semibold text-foreground">
                Reset Settings
              </Text>
            </Pressable>
          </View>

          {/* Footer */}
          <View className="items-center gap-2 py-4">
            <Text className="text-xs text-muted">Made with</Text>
            <Text className="text-xs text-muted">by Knoux Development</Text>
          </View>
        </View>
      </ScrollView>
    </ScreenContainer>
  );
}
