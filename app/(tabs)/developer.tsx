import { ScrollView, Text, View, Pressable, Image, Linking } from "react-native";
import { ScreenContainer } from "@/components/screen-container";
import { MaterialIcons } from "@expo/vector-icons";
import { useColors } from "@/hooks/use-colors";

export default function DeveloperScreen() {
  const colors = useColors();

  const socialLinks = [
    {
      name: "Twitter",
      url: "https://twitter.com/knoux7",
      icon: "twitter",
      color: "#1DA1F2",
    },
    {
      name: "Facebook",
      url: "https://www.facebook.com/share/1bXebP7S7D/",
      icon: "facebook",
      color: "#1877F2",
    },
    {
      name: "Pinterest",
      url: "https://www.pinterest.com/knoux7",
      icon: "pinterest",
      color: "#E60023",
    },
    {
      name: "TikTok",
      url: "https://www.tiktok.com/@knoux_7",
      icon: "music-note",
      color: "#000000",
    },
    {
      name: "Snapchat",
      url: "https://www.snapchat.com/add/knooux7",
      icon: "camera",
      color: "#FFFC00",
    },
    {
      name: "WhatsApp",
      url: "https://wa.me/971503281920",
      icon: "chat",
      color: "#25D366",
    },
  ];

  const skills = [
    "PowerShell Automation",
    "GUI Development",
    "AI Integration",
    "Cybersecurity",
    "System Optimization",
    "Performance Tuning",
    "Adaptive Coding",
    "UX/UI Design",
  ];

  const handleOpenLink = (url: string) => {
    Linking.openURL(url).catch((err) => console.error("Failed to open URL:", err));
  };

  const handleEmail = () => {
    Linking.openURL("mailto:contact@knoux.io").catch((err) =>
      console.error("Failed to open email:", err)
    );
  };

  return (
    <ScreenContainer className="p-4">
      <ScrollView contentContainerStyle={{ flexGrow: 1 }}>
        <View className="gap-6">
          {/* Profile Header */}
          <View className="items-center gap-4">
            <Image
              source={require("@/assets/images/developer-profile.jpg")}
              className="w-32 h-32 rounded-full border-4"
              style={{ borderColor: colors.primary }}
            />
            <View className="items-center gap-2">
              <Text className="text-3xl font-bold text-foreground">Eng. Sadek Elgazar</Text>
              <Text className="text-base font-semibold text-primary">Founder & Lead Developer</Text>
              <View className="flex-row items-center gap-2">
                <MaterialIcons name="location-on" size={16} color={colors.muted} />
                <Text className="text-sm text-muted">Abu Dhabi, UAE</Text>
              </View>
            </View>
          </View>

          {/* Professional Info */}
          <View className="bg-surface rounded-2xl p-6 border border-border gap-3">
            <Text className="text-lg font-semibold text-foreground">Professional Profile</Text>
            <Text className="text-sm text-muted leading-relaxed">
              Smart Developer with artistic flavor. Combines programming, automation, AI,
              cybersecurity, and modern UX/UI design with creative expression.
            </Text>
            <View className="flex-row items-center gap-2 mt-2">
              <MaterialIcons name="devices" size={16} color={colors.primary} />
              <Text className="text-sm font-semibold text-foreground">Device: Knoux7-Core</Text>
            </View>
          </View>

          {/* Skills */}
          <View className="gap-3">
            <Text className="text-lg font-semibold text-foreground">Core Skills</Text>
            <View className="flex-row flex-wrap gap-2">
              {skills.map((skill, index) => (
                <View
                  key={index}
                  className="bg-primary bg-opacity-10 px-4 py-2 rounded-full border border-primary"
                >
                  <Text className="text-xs font-semibold text-primary">{skill}</Text>
                </View>
              ))}
            </View>
          </View>

          {/* Social Links */}
          <View className="gap-3">
            <Text className="text-lg font-semibold text-foreground">Connect With Me</Text>
            <View className="flex-row flex-wrap gap-2">
              {socialLinks.map((link, index) => (
                <Pressable
                  key={index}
                  onPress={() => handleOpenLink(link.url)}
                  className="flex-1 min-w-[45%] bg-surface border border-border rounded-xl p-3 active:opacity-70"
                >
                  <View className="items-center gap-2">
                    <View
                      className="w-10 h-10 rounded-full items-center justify-center"
                      style={{ backgroundColor: link.color + "20" }}
                    >
                      <MaterialIcons
                        name={link.icon as any}
                        size={20}
                        color={link.color}
                      />
                    </View>
                    <Text className="text-xs font-semibold text-foreground text-center">
                      {link.name}
                    </Text>
                  </View>
                </Pressable>
              ))}
            </View>
          </View>

          {/* Contact Button */}
          <Pressable
            onPress={handleEmail}
            className="bg-primary py-4 px-6 rounded-full active:opacity-80 flex-row items-center justify-center gap-2"
          >
            <MaterialIcons name="email" size={20} color={colors.background} />
            <Text className="text-center text-base font-semibold text-background">
              contact@knoux.io
            </Text>
          </Pressable>

          {/* Signature Style */}
          <View className="bg-surface rounded-2xl p-4 border border-border items-center gap-2">
            <Text className="text-xs text-muted">Signature Style</Text>
            <View className="flex-row gap-2 flex-wrap justify-center">
              {["Premium", "Organized", "Performance-aware", "Clean", "Creative"].map(
                (style, index) => (
                  <Text key={index} className="text-xs font-semibold text-primary">
                    {style}
                    {index < 4 && <Text className="text-primary">.</Text>}
                  </Text>
                )
              )}
            </View>
          </View>
        </View>
      </ScrollView>
    </ScreenContainer>
  );
}
