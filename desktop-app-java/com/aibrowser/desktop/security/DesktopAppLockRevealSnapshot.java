package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\016\n\002\030\002\n\002\b\t\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003¢\006\004\b\b\020\tJ\016\020\020\032\0020\0032\006\020\021\032\0020\022J\t\020\023\032\0020\003HÆ\003J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\003HÆ\003J;\020\030\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\003HÆ\001J\024\020\031\032\0020\0032\b\020\032\032\004\030\0010\001HÖ\004J\n\020\033\032\0020\034HÖ\004J\n\020\035\032\0020\036HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\f\020\013R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\r\020\013R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\016\020\013R\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\017\020\013¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockRevealSnapshot;", "", "active", "", "blockedReveal", "resetCleanupPending", "sensitiveCleanupFailed", "sensitiveDetached", "<init>", "(ZZZZZ)V", "getActive", "()Z", "getBlockedReveal", "getResetCleanupPending", "getSensitiveCleanupFailed", "getSensitiveDetached", "permits", "phase", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopAppLockRevealSnapshot {
  private final boolean active;
  
  private final boolean blockedReveal;
  
  private final boolean resetCleanupPending;
  
  private final boolean sensitiveCleanupFailed;
  
  private final boolean sensitiveDetached;
  
  public DesktopAppLockRevealSnapshot(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5) {
    this.active = paramBoolean1;
    this.blockedReveal = paramBoolean2;
    this.resetCleanupPending = paramBoolean3;
    this.sensitiveCleanupFailed = paramBoolean4;
    this.sensitiveDetached = paramBoolean5;
  }
  
  public final boolean permits(DesktopAppLockState paramDesktopAppLockState) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockState, "phase");
    boolean bool2 = (this.active && !this.blockedReveal) ? true : false;
    boolean bool3 = (!this.resetCleanupPending && !this.sensitiveCleanupFailed && !this.sensitiveDetached) ? true : false;
    boolean bool1 = (Intrinsics.areEqual(paramDesktopAppLockState, DesktopAppLockState.Disabled.INSTANCE) || Intrinsics.areEqual(paramDesktopAppLockState, DesktopAppLockState.Unlocked.INSTANCE)) ? true : false;
    return (bool2 && bool3 && bool1);
  }
  
  public final String toString() {
    return "DesktopAppLockRevealSnapshot(active=" + this.active + ", blockedReveal=" + this.blockedReveal + ", resetCleanupPending=" + this.resetCleanupPending + ", sensitiveCleanupFailed=" + this.sensitiveCleanupFailed + ", sensitiveDetached=" + this.sensitiveDetached + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = Boolean.hashCode(this.active)) * 31 + Boolean.hashCode(this.blockedReveal)) * 31 + Boolean.hashCode(this.resetCleanupPending)) * 31 + Boolean.hashCode(this.sensitiveCleanupFailed)) * 31 + Boolean.hashCode(this.sensitiveDetached);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockRevealSnapshot))
      return false; 
    paramObject = paramObject;
    return (this.active != ((DesktopAppLockRevealSnapshot)paramObject).active) ? false : ((this.blockedReveal != ((DesktopAppLockRevealSnapshot)paramObject).blockedReveal) ? false : ((this.resetCleanupPending != ((DesktopAppLockRevealSnapshot)paramObject).resetCleanupPending) ? false : ((this.sensitiveCleanupFailed != ((DesktopAppLockRevealSnapshot)paramObject).sensitiveCleanupFailed) ? false : (!(this.sensitiveDetached != ((DesktopAppLockRevealSnapshot)paramObject).sensitiveDetached)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockRevealSnapshot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */