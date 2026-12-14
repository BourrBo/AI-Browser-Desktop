package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\006\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopLegacyRequirement;", "", "<init>", "(Ljava/lang/String;I)V", "REQUIRED", "ABSENT", "UNTRUSTED", "AI Browser:desktop-app"})
enum DesktopLegacyRequirement {
  REQUIRED, ABSENT, UNTRUSTED;
  
  static {
    DesktopLegacyRequirement[] arrayOfDesktopLegacyRequirement;
    (arrayOfDesktopLegacyRequirement = new DesktopLegacyRequirement[3])[0] = REQUIRED;
    arrayOfDesktopLegacyRequirement[1] = ABSENT;
    arrayOfDesktopLegacyRequirement[2] = UNTRUSTED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopLegacyRequirement));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopLegacyRequirement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */