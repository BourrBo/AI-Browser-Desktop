package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\022\n\000\n\002\020\031\n\002\b\002\n\002\020\b\n\000\bà\001\030\0002\0020\001J \020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0032\006\020\007\032\0020\bH&¨\006\tÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockKeyDeriver;", "", "derive", "", "password", "", "salt", "iterations", "", "AI Browser:desktop-app"})
public interface DesktopAppLockKeyDeriver {
  byte[] derive(char[] paramArrayOfchar, byte[] paramArrayOfbyte, int paramInt);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockKeyDeriver.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */