package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\016\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\003HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\003HÆ\001J\024\020\017\032\0020\0032\b\020\020\032\004\030\0010\001HÖ\004J\n\020\021\032\0020\022HÖ\004J\n\020\023\032\0020\024HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bR\021\020\n\032\0020\0038F¢\006\006\032\004\b\013\020\b¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockResetCleanupSnapshot;", "", "cleanupUnavailable", "", "lifecycleUnavailable", "<init>", "(ZZ)V", "getCleanupUnavailable", "()Z", "getLifecycleUnavailable", "blocksStart", "getBlocksStart", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopAppLockResetCleanupSnapshot {
  private final boolean cleanupUnavailable;
  
  private final boolean lifecycleUnavailable;
  
  public DesktopAppLockResetCleanupSnapshot(boolean paramBoolean1, boolean paramBoolean2) {
    this.cleanupUnavailable = paramBoolean1;
    this.lifecycleUnavailable = paramBoolean2;
  }
  
  public final boolean getBlocksStart() {
    return (this.cleanupUnavailable || this.lifecycleUnavailable);
  }
  
  public final String toString() {
    return "DesktopAppLockResetCleanupSnapshot(cleanupUnavailable=" + this.cleanupUnavailable + ", lifecycleUnavailable=" + this.lifecycleUnavailable + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Boolean.hashCode(this.cleanupUnavailable)) * 31 + Boolean.hashCode(this.lifecycleUnavailable);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockResetCleanupSnapshot))
      return false; 
    paramObject = paramObject;
    return (this.cleanupUnavailable != ((DesktopAppLockResetCleanupSnapshot)paramObject).cleanupUnavailable) ? false : (!(this.lifecycleUnavailable != ((DesktopAppLockResetCleanupSnapshot)paramObject).lifecycleUnavailable));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockResetCleanupSnapshot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */