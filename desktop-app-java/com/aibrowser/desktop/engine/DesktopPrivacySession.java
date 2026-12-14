package com.aibrowser.desktop.engine;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\000\n\002\020\t\n\002\b\004\n\002\020\002\n\002\b\002\bf\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\t\032\0020\n2\006\020\013\032\0020\003H&R\022\020\006\032\0020\003X¦\004¢\006\006\032\004\b\007\020\b¨\006\fÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopPrivacySession;", "", "ownsForeground", "", "hwnd", "", "retiredForPrivacy", "getRetiredForPrivacy", "()Z", "setPrivacyShielded", "", "shielded", "AI Browser:desktop-app"})
public interface DesktopPrivacySession {
  default boolean ownsForeground(long paramLong) {
    return false;
  }
  
  boolean getRetiredForPrivacy();
  
  void setPrivacyShielded(boolean paramBoolean);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopPrivacySession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */