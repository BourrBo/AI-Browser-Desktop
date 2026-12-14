package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\t\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\bj\002\b\t¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABILITY", "BROWSER_UNLOCK", "LEGACY_SETUP", "SAVED_PASSWORD", "ENABLE_LOCK", "DISABLE_LOCK", "AI Browser:desktop-app"})
public enum DesktopWindowsVerificationPurpose {
  AVAILABILITY, BROWSER_UNLOCK, LEGACY_SETUP, SAVED_PASSWORD, ENABLE_LOCK, DISABLE_LOCK;
  
  static {
    DesktopWindowsVerificationPurpose[] arrayOfDesktopWindowsVerificationPurpose;
    (arrayOfDesktopWindowsVerificationPurpose = new DesktopWindowsVerificationPurpose[6])[0] = AVAILABILITY;
    arrayOfDesktopWindowsVerificationPurpose[1] = BROWSER_UNLOCK;
    arrayOfDesktopWindowsVerificationPurpose[2] = LEGACY_SETUP;
    arrayOfDesktopWindowsVerificationPurpose[3] = SAVED_PASSWORD;
    arrayOfDesktopWindowsVerificationPurpose[4] = ENABLE_LOCK;
    arrayOfDesktopWindowsVerificationPurpose[5] = DISABLE_LOCK;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopWindowsVerificationPurpose));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsVerificationPurpose.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */