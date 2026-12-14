package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\024\n\000\n\002\020\013\n\000\n\002\020\t\n\000\n\002\030\002\n\000\032\030\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\000¨\006\006"}, d2 = {"validWindowsVerificationOwner", "", "hwnd", "", "facts", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;", "AI Browser:desktop-app"})
public final class DesktopWindowsVerificationOwnerKt {
  public static final boolean validWindowsVerificationOwner(long paramLong, DesktopWindowsVerificationWindowFacts paramDesktopWindowsVerificationWindowFacts) {
    Intrinsics.checkNotNullParameter(paramDesktopWindowsVerificationWindowFacts, "facts");
    if (paramLong > 0L && paramDesktopWindowsVerificationWindowFacts.buildNumber() >= 22000 && paramDesktopWindowsVerificationWindowFacts.isWindow(paramLong) && paramDesktopWindowsVerificationWindowFacts.rootOwner(paramLong) == paramLong) {
      long l;
      if (((l = paramDesktopWindowsVerificationWindowFacts.currentProcessId()) > 0L && paramDesktopWindowsVerificationWindowFacts.windowProcessId(paramLong) == l))
        return true; 
    } 
    return false;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsVerificationOwnerKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */