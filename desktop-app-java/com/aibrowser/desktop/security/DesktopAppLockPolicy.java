package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\017\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\005HÆ\003J\t\020\022\032\0020\007HÆ\003J'\020\023\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\007HÆ\001J\024\020\024\032\0020\0072\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\031HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017Ê\001\f\b\033\022\b\b\034\022\004\b\003\020\002¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "", "mode", "Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "timeout", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "quickUnlockEnabled", "", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockMode;Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;Z)V", "getMode", "()Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "getTimeout", "()Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "getQuickUnlockEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockPolicy {
  private final DesktopAppLockMode mode;
  
  private final DesktopAppLockTimeout timeout;
  
  private final boolean quickUnlockEnabled;
  
  public DesktopAppLockPolicy(DesktopAppLockMode paramDesktopAppLockMode, DesktopAppLockTimeout paramDesktopAppLockTimeout, boolean paramBoolean) {
    this.mode = paramDesktopAppLockMode;
    this.timeout = paramDesktopAppLockTimeout;
    this.quickUnlockEnabled = paramBoolean;
  }
  
  public final DesktopAppLockMode getMode() {
    return this.mode;
  }
  
  public final DesktopAppLockTimeout getTimeout() {
    return this.timeout;
  }
  
  public final boolean getQuickUnlockEnabled() {
    return this.quickUnlockEnabled;
  }
  
  public final String toString() {
    return "DesktopAppLockPolicy(mode=" + this.mode + ", timeout=" + this.timeout + ", quickUnlockEnabled=" + this.quickUnlockEnabled + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.mode.hashCode()) * 31 + this.timeout.hashCode()) * 31 + Boolean.hashCode(this.quickUnlockEnabled);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockPolicy))
      return false; 
    paramObject = paramObject;
    return (this.mode != ((DesktopAppLockPolicy)paramObject).mode) ? false : ((this.timeout != ((DesktopAppLockPolicy)paramObject).timeout) ? false : (!(this.quickUnlockEnabled != ((DesktopAppLockPolicy)paramObject).quickUnlockEnabled)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */