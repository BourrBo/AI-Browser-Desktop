package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\t\n\000\n\002\020\002\n\000\bÂ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\b\020\004\032\0020\005H\026J\b\020\006\032\0020\007H\026¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SystemRendererReleaseClock;", "Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;", "<init>", "()V", "nowNanos", "", "pause", "", "AI Browser:desktop-app"})
final class SystemRendererReleaseClock implements RendererReleaseClock {
  public static final SystemRendererReleaseClock INSTANCE = new SystemRendererReleaseClock();
  
  public final long nowNanos() {
    return System.nanoTime();
  }
  
  public final void pause() {
    Thread.sleep(5L);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SystemRendererReleaseClock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */