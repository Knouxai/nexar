import { ScrollView, Text, View, Pressable } from "react-native";
import { useRouter } from "expo-router";
import { ScreenContainer } from "@/components/screen-container";
import { useColors } from "@/hooks/use-colors";
import { MaterialIcons } from "@expo/vector-icons";

interface ServiceCard {
  title: string;
  description: string;
  icon: string;
  route: string;
  color: string;
}

export default function HomeScreen() {
  const router = useRouter();
  const colors = useColors();

  const services: ServiceCard[] = [
    {
      title: "Screen Recording",
      description: "Record your screen with audio in multiple resolutions",
      icon: "videocam",
      route: "/(tabs)/screen-recording",
      color: "#FF6B6B",
    },
    {
      title: "Audio Recording",
      description: "Record high-quality audio with noise reduction",
      icon: "mic",
      route: "/(tabs)/audio-recording",
      color: "#4ECDC4",
    },
    {
      title: "Video Editing",
      description: "Edit, trim, merge, and enhance your videos",
      icon: "edit",
      route: "/(tabs)/video-editing",
      color: "#45B7D1",
    },
    {
      title: "Cloud Sync",
      description: "Automatic backup with encryption and compression",
      icon: "cloud-upload",
      route: "/(tabs)/cloud-sync",
      color: "#96CEB4",
    },
    {
      title: "Settings",
      description: "Configure app preferences and options",
      icon: "settings",
      route: "/(tabs)/settings",
      color: "#FFEAA7",
    },
    {
      title: "Developer",
      description: "Meet the developer and connect on social media",
      icon: "person",
      route: "/(tabs)/developer",
      color: "#DDA15E",
    },
  ];

  return (
    <ScreenContainer className="p-4">
      <ScrollView contentContainerStyle={{ flexGrow: 1 }}>
        <View className="gap-6 pb-6">
          {/* Header */}
          <View className="gap-2">
            <Text className="text-4xl font-bold text-foreground">Knoux Nexar</Text>
            <Text className="text-base text-muted">Professional Media Suite</Text>
          </View>

          {/* Quick Stats */}
          <View className="flex-row gap-3">
            <View className="flex-1 bg-surface rounded-xl p-4 border border-border">
              <Text className="text-xs text-muted mb-1">Recordings</Text>
              <Text className="text-2xl font-bold text-primary">0</Text>
            </View>
            <View className="flex-1 bg-surface rounded-xl p-4 border border-border">
              <Text className="text-xs text-muted mb-1">Storage</Text>
              <Text className="text-2xl font-bold text-primary">0 MB</Text>
            </View>
          </View>

          {/* Services Grid */}
          <View className="gap-3">
            <Text className="text-lg font-semibold text-foreground">Services</Text>
            <View className="gap-3">
              {services.map((service, index) => (
                <Pressable
                  key={index}
                  onPress={() => router.push(service.route as any)}
                  className="bg-surface rounded-2xl p-4 border border-border active:opacity-70 flex-row items-center gap-4"
                >
                  <View
                    className="w-12 h-12 rounded-full items-center justify-center"
                    style={{ backgroundColor: service.color + "20" }}
                  >
                    <MaterialIcons name={service.icon as any} size={24} color={service.color} />
                  </View>
                  <View className="flex-1">
                    <Text className="text-base font-semibold text-foreground">{service.title}</Text>
                    <Text className="text-xs text-muted mt-1">{service.description}</Text>
                  </View>
                  <MaterialIcons name="chevron-right" size={24} color={colors.muted} />
                </Pressable>
              ))}
            </View>
          </View>
        </View>
      </ScrollView>
    </ScreenContainer>
  );
}
