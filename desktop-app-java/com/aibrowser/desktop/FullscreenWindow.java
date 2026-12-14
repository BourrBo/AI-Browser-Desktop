package com.aibrowser.desktop;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\003\n\002\030\002\n\000\n\002\020\002\n\002\b\003\n\002\020\013\n\002\b\002\b`\030\0002\0020\001J\b\020\006\032\0020\007H&J\b\020\b\032\0020\tH&J\020\020\n\032\0020\t2\006\020\013\032\0020\007H&J\020\020\f\032\0020\r2\006\020\013\032\0020\007H&J\b\020\016\032\0020\tH&R\022\020\002\032\0020\003X¦\004¢\006\006\032\004\b\004\020\005¨\006\017À\006\003"}, d2 = {"Lcom/aibrowser/desktop/FullscreenWindow;", "", "hwnd", "", "getHwnd", "()J", "captureSnapshot", "Lcom/aibrowser/desktop/NativeWindowSnapshot;", "applyBorderlessFullscreen", "", "restore", "snapshot", "restoreWithoutActivation", "", "showAndFocus", "AI Browser:desktop-app"})
public interface FullscreenWindow {
  NativeWindowSnapshot captureSnapshot();
  
  void applyBorderlessFullscreen();
  
  void restore(NativeWindowSnapshot paramNativeWindowSnapshot);
  
  boolean restoreWithoutActivation(NativeWindowSnapshot paramNativeWindowSnapshot);
  
  void showAndFocus();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\FullscreenWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */