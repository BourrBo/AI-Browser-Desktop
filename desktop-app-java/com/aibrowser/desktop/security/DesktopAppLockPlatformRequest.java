package com.aibrowser.desktop.security;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\b\007\030\0002\0020\001B\031\b\000\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\006\020\f\032\0020\rJ\035\020\016\032\0020\0172\006\020\020\032\0020\r2\006\020\021\032\0020\005H\000¢\006\002\b\022J\r\020\023\032\0020\024H\000¢\006\002\b\025R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\n\032\0020\013X\004¢\006\002\n\000Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\000¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "", "operation", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;", "issued", "", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;J)V", "getOperation", "()Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "authorized", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "consume", "", "result", "now", "consume$AI_Browser_desktop_app", "close", "", "close$AI_Browser_desktop_app", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockPlatformRequest {
  private final DesktopAppLockPlatformOperation operation;
  
  private final long issued;
  
  private final AtomicBoolean closed;
  
  public DesktopAppLockPlatformRequest(DesktopAppLockPlatformOperation paramDesktopAppLockPlatformOperation, long paramLong) {
    this.operation = paramDesktopAppLockPlatformOperation;
    this.issued = paramLong;
    this.closed = new AtomicBoolean(false);
  }
  
  public final DesktopAppLockPlatformOperation getOperation() {
    return this.operation;
  }
  
  public final boolean consume$AI_Browser_desktop_app(DesktopPlatformAuthentication paramDesktopPlatformAuthentication, long paramLong) {
    Intrinsics.checkNotNullParameter(paramDesktopPlatformAuthentication, "result");
    return (this.closed.compareAndSet(false, true) && paramDesktopPlatformAuthentication instanceof DesktopPlatformAuthentication.Authorized && ((DesktopPlatformAuthentication.Authorized)paramDesktopPlatformAuthentication).getRequest$AI_Browser_desktop_app() == this && paramLong >= this.issued && paramLong - this.issued < 60000L);
  }
  
  public final void close$AI_Browser_desktop_app() {
    this.closed.set(true);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformRequest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */