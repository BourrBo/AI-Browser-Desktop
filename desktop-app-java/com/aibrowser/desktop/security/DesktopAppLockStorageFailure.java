package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\b\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\b¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;", "", "<init>", "(Ljava/lang/String;I)V", "CORRUPT_DATA", "MISSING_DATA", "WRITE_FAILED", "INVALID_STATE", "LEGACY_PROFILE_UNTRUSTED", "AI Browser:desktop-app"})
public enum DesktopAppLockStorageFailure {
  CORRUPT_DATA, MISSING_DATA, WRITE_FAILED, INVALID_STATE, LEGACY_PROFILE_UNTRUSTED;
  
  static {
    DesktopAppLockStorageFailure[] arrayOfDesktopAppLockStorageFailure;
    (arrayOfDesktopAppLockStorageFailure = new DesktopAppLockStorageFailure[5])[0] = CORRUPT_DATA;
    arrayOfDesktopAppLockStorageFailure[1] = MISSING_DATA;
    arrayOfDesktopAppLockStorageFailure[2] = WRITE_FAILED;
    arrayOfDesktopAppLockStorageFailure[3] = INVALID_STATE;
    arrayOfDesktopAppLockStorageFailure[4] = LEGACY_PROFILE_UNTRUSTED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAppLockStorageFailure));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockStorageFailure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */