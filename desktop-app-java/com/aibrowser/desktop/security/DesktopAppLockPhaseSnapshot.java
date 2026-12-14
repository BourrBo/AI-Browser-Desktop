package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\006\n\002\030\002\n\002\b\f\n\002\030\002\n\002\b\013\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001BA\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\003\022\b\020\t\032\004\030\0010\n¢\006\004\b\013\020\fJ\b\020\026\032\004\030\0010\027J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\003HÆ\003J\t\020\034\032\0020\003HÆ\003J\t\020\035\032\0020\003HÆ\003J\013\020\036\032\004\030\0010\nHÆ\003JQ\020\037\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\0032\n\b\002\020\t\032\004\030\0010\nHÆ\001J\024\020 \032\0020\0032\b\020!\032\004\030\0010\001HÖ\004J\n\020\"\032\0020#HÖ\004J\n\020$\032\0020%HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\017\020\016R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\020\020\016R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\021\020\016R\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\022\020\016R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\023\020\016R\023\020\t\032\004\030\0010\n¢\006\b\n\000\032\004\b\024\020\025¨\006&"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPhaseSnapshot;", "", "resetting", "", "corrupt", "started", "hasAggregate", "stopped", "verifying", "mode", "Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "<init>", "(ZZZZZZLcom/aibrowser/desktop/security/DesktopAppLockMode;)V", "getResetting", "()Z", "getCorrupt", "getStarted", "getHasAggregate", "getStopped", "getVerifying", "getMode", "()Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "fixedPhase", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopAppLockPhaseSnapshot {
  private final boolean resetting;
  
  private final boolean corrupt;
  
  private final boolean started;
  
  private final boolean hasAggregate;
  
  private final boolean stopped;
  
  private final boolean verifying;
  
  private final DesktopAppLockMode mode;
  
  public DesktopAppLockPhaseSnapshot(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6, DesktopAppLockMode paramDesktopAppLockMode) {
    this.resetting = paramBoolean1;
    this.corrupt = paramBoolean2;
    this.started = paramBoolean3;
    this.hasAggregate = paramBoolean4;
    this.stopped = paramBoolean5;
    this.verifying = paramBoolean6;
    this.mode = paramDesktopAppLockMode;
  }
  
  public final DesktopAppLockState fixedPhase() {
    return (DesktopAppLockState)(this.resetting ? DesktopAppLockState.ResetConfirmation.INSTANCE : (this.corrupt ? DesktopAppLockState.Corrupt.INSTANCE : ((!this.started || !this.hasAggregate) ? DesktopAppLockState.Loading.INSTANCE : (this.stopped ? DesktopAppLockState.Locked.INSTANCE : (this.verifying ? DesktopAppLockState.Verifying.INSTANCE : ((this.mode == DesktopAppLockMode.DISABLED) ? DesktopAppLockState.Disabled.INSTANCE : null))))));
  }
  
  public final String toString() {
    return "DesktopAppLockPhaseSnapshot(resetting=" + this.resetting + ", corrupt=" + this.corrupt + ", started=" + this.started + ", hasAggregate=" + this.hasAggregate + ", stopped=" + this.stopped + ", verifying=" + this.verifying + ", mode=" + this.mode + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = Boolean.hashCode(this.resetting)) * 31 + Boolean.hashCode(this.corrupt)) * 31 + Boolean.hashCode(this.started)) * 31 + Boolean.hashCode(this.hasAggregate)) * 31 + Boolean.hashCode(this.stopped)) * 31 + Boolean.hashCode(this.verifying)) * 31 + ((this.mode == null) ? 0 : this.mode.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockPhaseSnapshot))
      return false; 
    paramObject = paramObject;
    return (this.resetting != ((DesktopAppLockPhaseSnapshot)paramObject).resetting) ? false : ((this.corrupt != ((DesktopAppLockPhaseSnapshot)paramObject).corrupt) ? false : ((this.started != ((DesktopAppLockPhaseSnapshot)paramObject).started) ? false : ((this.hasAggregate != ((DesktopAppLockPhaseSnapshot)paramObject).hasAggregate) ? false : ((this.stopped != ((DesktopAppLockPhaseSnapshot)paramObject).stopped) ? false : ((this.verifying != ((DesktopAppLockPhaseSnapshot)paramObject).verifying) ? false : (!(this.mode != ((DesktopAppLockPhaseSnapshot)paramObject).mode)))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPhaseSnapshot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */