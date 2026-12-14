package com.aibrowser.desktop;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\003\n\002\020\002\n\000\n\002\020\016\n\002\b\002\b`\030\0002\0020\001J\020\020\006\032\0020\0072\006\020\b\032\0020\tH&J\020\020\n\032\0020\0072\006\020\b\032\0020\tH&R\022\020\002\032\0020\003X¦\004¢\006\006\032\004\b\004\020\005¨\006\013À\006\003"}, d2 = {"Lcom/aibrowser/desktop/DesktopPasswordClipboard;", "", "available", "", "getAvailable", "()Z", "write", "", "value", "", "clearIfMatching", "AI Browser:desktop-app"})
public interface DesktopPasswordClipboard {
  boolean getAvailable();
  
  void write(String paramString);
  
  void clearIfMatching(String paramString);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPasswordClipboard.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */