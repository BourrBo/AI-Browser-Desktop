package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\t\n\002\b\004\b`\030\0002\0020\001J\b\020\002\032\0020\003H&J\020\020\004\032\0020\0052\006\020\006\032\0020\007H&J\020\020\b\032\0020\0072\006\020\006\032\0020\007H&J\020\020\t\032\0020\0072\006\020\006\032\0020\007H&J\b\020\n\032\0020\007H&¨\006\013À\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;", "", "buildNumber", "", "isWindow", "", "hwnd", "", "rootOwner", "windowProcessId", "currentProcessId", "AI Browser:desktop-app"})
public interface DesktopWindowsVerificationWindowFacts {
  int buildNumber();
  
  boolean isWindow(long paramLong);
  
  long rootOwner(long paramLong);
  
  long windowProcessId(long paramLong);
  
  long currentProcessId();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsVerificationWindowFacts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */