package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\005\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;", "", "<init>", "(Ljava/lang/String;I)V", "REOPEN_REQUIRED", "FAILED", "AI Browser:desktop-app"})
public enum DesktopBrowserResetResult {
  REOPEN_REQUIRED, FAILED;
  
  static {
    DesktopBrowserResetResult[] arrayOfDesktopBrowserResetResult;
    (arrayOfDesktopBrowserResetResult = new DesktopBrowserResetResult[2])[0] = REOPEN_REQUIRED;
    arrayOfDesktopBrowserResetResult[1] = FAILED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopBrowserResetResult));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserResetResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */