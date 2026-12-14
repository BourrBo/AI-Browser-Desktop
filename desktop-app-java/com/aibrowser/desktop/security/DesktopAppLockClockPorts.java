package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\035\022\f\020\002\032\b\022\004\022\0020\0040\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\017\020\r\032\b\022\004\022\0020\0040\003HÆ\003J\t\020\016\032\0020\006HÆ\003J#\020\017\032\0020\0002\016\b\002\020\002\032\b\022\004\022\0020\0040\0032\b\b\002\020\005\032\0020\006HÆ\001J\024\020\020\032\0020\0212\b\020\022\032\004\030\0010\001HÖ\004J\n\020\023\032\0020\024HÖ\004J\n\020\025\032\0020\026HÖ\004R\027\020\002\032\b\022\004\022\0020\0040\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\013\020\fÊ\001\f\b\030\022\b\b\031\022\004\b\003\020\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockClockPorts;", "", "wallClock", "Lkotlin/Function0;", "", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;)V", "getWallClock", "()Lkotlin/jvm/functions/Function0;", "getMonotonicClock", "()Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockClockPorts {
  private final Function0<Long> wallClock;
  
  private final DesktopAppLockMonotonicClock monotonicClock;
  
  public DesktopAppLockClockPorts(Function0<Long> paramFunction0, DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock) {
    this.wallClock = paramFunction0;
    this.monotonicClock = paramDesktopAppLockMonotonicClock;
  }
  
  public final Function0<Long> getWallClock() {
    return this.wallClock;
  }
  
  public final DesktopAppLockMonotonicClock getMonotonicClock() {
    return this.monotonicClock;
  }
  
  public final String toString() {
    return "DesktopAppLockClockPorts(wallClock=" + this.wallClock + ", monotonicClock=" + this.monotonicClock + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.wallClock.hashCode()) * 31 + this.monotonicClock.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockClockPorts))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.wallClock, ((DesktopAppLockClockPorts)paramObject).wallClock) ? false : (!!Intrinsics.areEqual(this.monotonicClock, ((DesktopAppLockClockPorts)paramObject).monotonicClock));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockClockPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */