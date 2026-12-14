package com.aibrowser.desktop.search;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\017\b\002\030\0002\b\022\004\022\0020\0000\001B\031\b\002\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bj\002\b\nj\002\b\013j\002\b\fj\002\b\rj\002\b\016j\002\b\017j\002\b\020j\002\b\021¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchLanguage;", "", "apiValue", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "getDisplayName", "AUTO", "ALL", "ENGLISH", "HINDI", "SPANISH", "FRENCH", "GERMAN", "PORTUGUESE", "AI Browser:desktop-app"})
public enum DesktopSearchLanguage {
  AUTO,
  ALL("all", "All"),
  ENGLISH("en", "English"),
  HINDI("hi", "Hindi"),
  SPANISH("es", "Spanish"),
  FRENCH("fr", "French"),
  GERMAN("de", "German"),
  PORTUGUESE("pt", "Portuguese");
  
  private final String apiValue;
  
  private final String displayName;
  
  DesktopSearchLanguage(String paramString1, String paramString2) {
    this.apiValue = paramString1;
    this.displayName = paramString2;
  }
  
  public final String getApiValue() {
    return this.apiValue;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public static EnumEntries<DesktopSearchLanguage> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopSearchLanguage[] arrayOfDesktopSearchLanguage;
    (arrayOfDesktopSearchLanguage = new DesktopSearchLanguage[8])[0] = AUTO;
    arrayOfDesktopSearchLanguage[1] = ALL;
    arrayOfDesktopSearchLanguage[2] = ENGLISH;
    arrayOfDesktopSearchLanguage[3] = HINDI;
    arrayOfDesktopSearchLanguage[4] = SPANISH;
    arrayOfDesktopSearchLanguage[5] = FRENCH;
    arrayOfDesktopSearchLanguage[6] = GERMAN;
    arrayOfDesktopSearchLanguage[7] = PORTUGUESE;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopSearchLanguage));
  }
  
  static {
    CharSequence charSequence1 = "AUTO";
    String str = "all";
    Intrinsics.checkNotNullExpressionValue(StringsKt.isBlank(charSequence1 = Locale.getDefault().toLanguageTag()) ? str : (String)charSequence1, "ifBlank(...)");
    charSequence1 = "Auto";
    str = StringsKt.isBlank(charSequence1 = Locale.getDefault().toLanguageTag()) ? str : (String)charSequence1;
    CharSequence charSequence2 = charSequence1;
    AUTO = new DesktopSearchLanguage((String)charSequence2, 0, str, (String)charSequence1);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchLanguage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */