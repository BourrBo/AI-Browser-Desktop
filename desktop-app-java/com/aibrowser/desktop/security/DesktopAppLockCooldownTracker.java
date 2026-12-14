package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\002\b\007\n\002\020\002\n\002\b\005\b\002\030\0002\0020\001B\035\022\f\020\002\032\b\022\004\022\0020\0040\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\016\020\r\032\0020\0162\006\020\017\032\0020\004J\006\020\020\032\0020\004J\016\020\021\032\0020\0162\006\020\022\032\0020\004R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\016\020\005\032\0020\006X\004¢\006\002\n\000R\022\020\t\032\004\030\0010\004X\016¢\006\004\n\002\020\nR\016\020\013\032\0020\004X\016¢\006\002\n\000R\016\020\f\032\0020\004X\016¢\006\002\n\000¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCooldownTracker;", "", "wallClock", "Lkotlin/Function0;", "", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;)V", "observedDeadline", "Ljava/lang/Long;", "started", "duration", "observe", "", "deadline", "remaining", "begin", "newDuration", "AI Browser:desktop-app"})
final class DesktopAppLockCooldownTracker {
  private final Function0<Long> wallClock;
  
  private final DesktopAppLockMonotonicClock monotonicClock;
  
  private Long observedDeadline;
  
  private long started;
  
  private long duration;
  
  public DesktopAppLockCooldownTracker(Function0<Long> paramFunction0, DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock) {
    this.wallClock = paramFunction0;
    this.monotonicClock = paramDesktopAppLockMonotonicClock;
  }
  
  public final void observe(long paramLong) {
    if (this.observedDeadline == null) {
    
    } else if (this.observedDeadline == this.observedDeadline.longValue()) {
      return;
    } 
    this.observedDeadline = Long.valueOf(paramLong);
    this.started = this.monotonicClock.nowMillis();
    this.duration = RangesKt.coerceIn(paramLong - RangesKt.coerceAtLeast(((Number)this.wallClock.invoke()).longValue(), 0L), 0L, 900000L);
  }
  
  public final long remaining() {
    long l;
    return ((l = this.monotonicClock.nowMillis()) < this.started) ? this.duration : RangesKt.coerceAtLeast(this.duration - l - this.started, 0L);
  }
  
  public final void begin(long paramLong) {
    this.started = this.monotonicClock.nowMillis();
    this.duration = paramLong;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCooldownTracker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */