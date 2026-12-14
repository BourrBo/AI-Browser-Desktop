package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\000\n\002\020\022\n\002\b\004\bf\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\003H&J\020\020\005\032\0020\0032\006\020\006\032\0020\003H&¨\006\007À\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopDataProtector;", "", "protect", "", "plaintext", "unprotect", "protected", "AI Browser:desktop-app"})
public interface DesktopDataProtector {
  byte[] protect(byte[] paramArrayOfbyte);
  
  byte[] unprotect(byte[] paramArrayOfbyte);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopDataProtector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */