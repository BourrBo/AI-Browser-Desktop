package com.aibrowser.desktop.security;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B\t\b\000¢\006\004\b\002\020\003J\r\020\006\032\0020\007H\000¢\006\002\b\bR\016\020\004\032\0020\005X\004¢\006\002\n\000Ê\001\f\b\n\022\b\b\013\022\004\b\003\020\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopResetPermit;", "", "<init>", "()V", "consumed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "consume", "", "consume$AI_Browser_desktop_app", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopResetPermit {
  private final AtomicBoolean consumed = new AtomicBoolean();
  
  public final boolean consume$AI_Browser_desktop_app() {
    return this.consumed.compareAndSet(false, true);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopResetPermit.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */