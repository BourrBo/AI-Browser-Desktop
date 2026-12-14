package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\005\n\002\030\002\n\002\b\026\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\t¢\006\004\b\n\020\013J\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\tHÆ\003JE\020\034\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\tHÆ\001J\024\020\035\032\0020\0032\b\020\036\032\004\030\0010\001HÖ\004J\n\020\037\032\0020 HÖ\004J\n\020!\032\0020\"HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\016\020\rR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\017\020\rR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\020\020\rR\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\021\020\rR\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\022\020\023R\021\020\024\032\0020\0038F¢\006\006\032\004\b\025\020\r¨\006#"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserLifecycleAdmission;", "", "scopeActive", "", "started", "stopped", "corrupt", "resetting", "cleanup", "Lcom/aibrowser/desktop/security/DesktopBrowserCleanupAdmission;", "<init>", "(ZZZZZLcom/aibrowser/desktop/security/DesktopBrowserCleanupAdmission;)V", "getScopeActive", "()Z", "getStarted", "getStopped", "getCorrupt", "getResetting", "getCleanup", "()Lcom/aibrowser/desktop/security/DesktopBrowserCleanupAdmission;", "ready", "getReady", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopBrowserLifecycleAdmission {
  private final boolean scopeActive;
  
  private final boolean started;
  
  private final boolean stopped;
  
  private final boolean corrupt;
  
  private final boolean resetting;
  
  private final DesktopBrowserCleanupAdmission cleanup;
  
  public DesktopBrowserLifecycleAdmission(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, DesktopBrowserCleanupAdmission paramDesktopBrowserCleanupAdmission) {
    this.scopeActive = paramBoolean1;
    this.started = paramBoolean2;
    this.stopped = paramBoolean3;
    this.corrupt = paramBoolean4;
    this.resetting = paramBoolean5;
    this.cleanup = paramDesktopBrowserCleanupAdmission;
  }
  
  public final boolean getReady() {
    return (this.scopeActive && this.started && !this.stopped && !this.corrupt && !this.resetting && this.cleanup.getReady());
  }
  
  public final String toString() {
    return "DesktopBrowserLifecycleAdmission(scopeActive=" + this.scopeActive + ", started=" + this.started + ", stopped=" + this.stopped + ", corrupt=" + this.corrupt + ", resetting=" + this.resetting + ", cleanup=" + this.cleanup + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = Boolean.hashCode(this.scopeActive)) * 31 + Boolean.hashCode(this.started)) * 31 + Boolean.hashCode(this.stopped)) * 31 + Boolean.hashCode(this.corrupt)) * 31 + Boolean.hashCode(this.resetting)) * 31 + this.cleanup.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserLifecycleAdmission))
      return false; 
    paramObject = paramObject;
    return (this.scopeActive != ((DesktopBrowserLifecycleAdmission)paramObject).scopeActive) ? false : ((this.started != ((DesktopBrowserLifecycleAdmission)paramObject).started) ? false : ((this.stopped != ((DesktopBrowserLifecycleAdmission)paramObject).stopped) ? false : ((this.corrupt != ((DesktopBrowserLifecycleAdmission)paramObject).corrupt) ? false : ((this.resetting != ((DesktopBrowserLifecycleAdmission)paramObject).resetting) ? false : (!!Intrinsics.areEqual(this.cleanup, ((DesktopBrowserLifecycleAdmission)paramObject).cleanup))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserLifecycleAdmission.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */