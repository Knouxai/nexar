import { en } from "./en";
import { ar } from "./ar";

export type Language = "en" | "ar";

export const translations = {
  en,
  ar,
};

export const getTranslation = (language: Language) => {
  return translations[language] || translations.en;
};

export const isArabic = (language: Language) => language === "ar";
export const isEnglish = (language: Language) => language === "en";
