package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\003\n\002\020\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\b\032\0020\t2\006\020\n\032\0020\013H\026J\020\020\f\032\0020\t2\006\020\n\032\0020\013H\026R\024\020\004\032\0020\005XD¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\016\022\b\b\017\022\004\b\003\020\002¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/SystemDesktopPasswordClipboard;", "Lcom/aibrowser/desktop/DesktopPasswordClipboard;", "<init>", "()V", "available", "", "getAvailable", "()Z", "write", "", "value", "", "clearIfMatching", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SystemDesktopPasswordClipboard implements DesktopPasswordClipboard {
  public static final SystemDesktopPasswordClipboard INSTANCE = new SystemDesktopPasswordClipboard();
  
  public final boolean getAvailable() {
    return false;
  }
  
  public final void write(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "value");
    throw new IllegalStateException("Bounded password clipboard is unavailable".toString());
  }
  
  public final void clearIfMatching(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "value");
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\SystemDesktopPasswordClipboard.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */