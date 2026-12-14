package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\r\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\bj\002\b\tj\002\b\nj\002\b\013j\002\b\fj\002\b\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "WRONG_PASSWORD", "INVALID_PASSWORD", "CONFIRMATION_MISMATCH", "COOLDOWN", "NOT_ALLOWED", "NOT_AUTHENTICATED", "BUSY", "CORRUPT", "STORAGE_FAILURE", "AI Browser:desktop-app"})
public enum DesktopAppLockResult {
  SUCCESS, WRONG_PASSWORD, INVALID_PASSWORD, CONFIRMATION_MISMATCH, COOLDOWN, NOT_ALLOWED, NOT_AUTHENTICATED, BUSY, CORRUPT, STORAGE_FAILURE;
  
  static {
    DesktopAppLockResult[] arrayOfDesktopAppLockResult;
    (arrayOfDesktopAppLockResult = new DesktopAppLockResult[10])[0] = SUCCESS;
    arrayOfDesktopAppLockResult[1] = WRONG_PASSWORD;
    arrayOfDesktopAppLockResult[2] = INVALID_PASSWORD;
    arrayOfDesktopAppLockResult[3] = CONFIRMATION_MISMATCH;
    arrayOfDesktopAppLockResult[4] = COOLDOWN;
    arrayOfDesktopAppLockResult[5] = NOT_ALLOWED;
    arrayOfDesktopAppLockResult[6] = NOT_AUTHENTICATED;
    arrayOfDesktopAppLockResult[7] = BUSY;
    arrayOfDesktopAppLockResult[8] = CORRUPT;
    arrayOfDesktopAppLockResult[9] = STORAGE_FAILURE;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAppLockResult));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */