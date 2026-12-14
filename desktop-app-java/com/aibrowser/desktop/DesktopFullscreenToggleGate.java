package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\030\002\n\002\020\002\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B\021\022\b\b\002\020\002\032\0020\003¢\006\004\b\004\020\005J\024\020\006\032\0020\0072\f\020\b\032\b\022\004\022\0020\n0\tJ\006\020\013\032\0020\nR\016\020\002\032\0020\003X\004¢\006\002\n\000Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\000¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/DesktopFullscreenToggleGate;", "", "latch", "Lcom/aibrowser/desktop/DesktopKeyPressLatch;", "<init>", "(Lcom/aibrowser/desktop/DesktopKeyPressLatch;)V", "request", "", "toggle", "Lkotlin/Function0;", "", "release", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopFullscreenToggleGate {
  private final DesktopKeyPressLatch latch;
  
  private DesktopFullscreenToggleGate(DesktopKeyPressLatch paramDesktopKeyPressLatch) {
    this.latch = paramDesktopKeyPressLatch;
  }
  
  public final synchronized boolean request(Function0<Unit> paramFunction0) {
    Intrinsics.checkNotNullParameter(paramFunction0, "toggle");
    if (!this.latch.tryPress())
      return false; 
    paramFunction0.invoke();
    return true;
  }
  
  public final synchronized void release() {
    this.latch.updatePhysicalState(false);
  }
  
  public DesktopFullscreenToggleGate() {
    this(null, 1);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopFullscreenToggleGate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */