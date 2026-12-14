package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\017\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B!\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\t\020\020\032\0020\003HÆ\003J\013\020\021\032\004\030\0010\005HÆ\003J\t\020\022\032\0020\007HÆ\003J)\020\023\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\0052\b\b\002\020\006\032\0020\007HÆ\001J\024\020\024\032\0020\0072\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\031HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPublication;", "", "phase", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "policy", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "reveal", "", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockState;Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;Z)V", "getPhase", "()Lcom/aibrowser/desktop/security/DesktopAppLockState;", "getPolicy", "()Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "getReveal", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopAppLockPublication {
  private final DesktopAppLockState phase;
  
  private final DesktopAppLockPolicy policy;
  
  private final boolean reveal;
  
  public DesktopAppLockPublication(DesktopAppLockState paramDesktopAppLockState, DesktopAppLockPolicy paramDesktopAppLockPolicy, boolean paramBoolean) {
    this.phase = paramDesktopAppLockState;
    this.policy = paramDesktopAppLockPolicy;
    this.reveal = paramBoolean;
  }
  
  public final DesktopAppLockState getPhase() {
    return this.phase;
  }
  
  public final DesktopAppLockPolicy getPolicy() {
    return this.policy;
  }
  
  public final boolean getReveal() {
    return this.reveal;
  }
  
  public final String toString() {
    return "DesktopAppLockPublication(phase=" + this.phase + ", policy=" + this.policy + ", reveal=" + this.reveal + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.phase.hashCode()) * 31 + ((this.policy == null) ? 0 : this.policy.hashCode())) * 31 + Boolean.hashCode(this.reveal);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockPublication))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.phase, ((DesktopAppLockPublication)paramObject).phase) ? false : (!Intrinsics.areEqual(this.policy, ((DesktopAppLockPublication)paramObject).policy) ? false : (!(this.reveal != ((DesktopAppLockPublication)paramObject).reveal)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPublication.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */