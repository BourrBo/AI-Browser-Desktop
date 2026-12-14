package com.aibrowser.desktop.security;

import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\003\b\002\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\037\020\002\032\020\022\f\022\n \007*\004\030\0010\0030\0030\006¢\006\b\n\000\032\004\b\b\020\tR\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\f\020\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;", "", "boundary", "Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getBoundary", "()Ljava/lang/ref/WeakReference;", "attached", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getAttached", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "AI Browser:desktop-app"})
final class SensitiveRegistration {
  private final WeakReference<DesktopSensitiveAccessRevocation> boundary;
  
  private final AtomicBoolean attached;
  
  public SensitiveRegistration(DesktopSensitiveAccessRevocation paramDesktopSensitiveAccessRevocation) {
    this.boundary = new WeakReference<>(paramDesktopSensitiveAccessRevocation);
    this.attached = new AtomicBoolean(true);
  }
  
  public final WeakReference<DesktopSensitiveAccessRevocation> getBoundary() {
    return this.boundary;
  }
  
  public final AtomicBoolean getAttached() {
    return this.attached;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$SensitiveRegistration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */