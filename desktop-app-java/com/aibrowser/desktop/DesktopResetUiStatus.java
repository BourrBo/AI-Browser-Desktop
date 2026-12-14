package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/DesktopResetUiStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CONFIRMING", "WORKING", "FAILED", "REOPEN_REQUIRED", "AI Browser:desktop-app"})
public enum DesktopResetUiStatus {
  CONFIRMING, WORKING, FAILED, REOPEN_REQUIRED;
  
  static {
    DesktopResetUiStatus[] arrayOfDesktopResetUiStatus;
    (arrayOfDesktopResetUiStatus = new DesktopResetUiStatus[4])[0] = CONFIRMING;
    arrayOfDesktopResetUiStatus[1] = WORKING;
    arrayOfDesktopResetUiStatus[2] = FAILED;
    arrayOfDesktopResetUiStatus[3] = REOPEN_REQUIRED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopResetUiStatus));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopResetUiStatus.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */