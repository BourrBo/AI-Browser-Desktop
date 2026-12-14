package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\005\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;", "", "<init>", "(Ljava/lang/String;I)V", "QUICK_UNLOCK", "LEGACY_SETUP", "AI Browser:desktop-app"})
public enum DesktopAppLockPlatformOperation {
  QUICK_UNLOCK, LEGACY_SETUP;
  
  static {
    DesktopAppLockPlatformOperation[] arrayOfDesktopAppLockPlatformOperation;
    (arrayOfDesktopAppLockPlatformOperation = new DesktopAppLockPlatformOperation[2])[0] = QUICK_UNLOCK;
    arrayOfDesktopAppLockPlatformOperation[1] = LEGACY_SETUP;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAppLockPlatformOperation));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */