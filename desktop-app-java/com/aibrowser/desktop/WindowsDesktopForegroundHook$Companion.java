package com.aibrowser.desktop;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\004\032\0020\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/WindowsDesktopForegroundHook$Companion;", "", "<init>", "()V", "foregroundWindow", "", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public static long foregroundWindow() {
    User32.INSTANCE.GetForegroundWindow();
    return Pointer.nativeValue((User32.INSTANCE.GetForegroundWindow() != null) ? User32.INSTANCE.GetForegroundWindow().getPointer() : null);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\WindowsDesktopForegroundHook$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */