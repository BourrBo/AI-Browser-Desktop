package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {28}, nl = {-1}, i = {}, s = {}, n = {}, m = "isAvailable", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopWindowsQuickUnlock$isAvailable$1 extends ContinuationImpl {
  int label;
  
  DesktopWindowsQuickUnlock$isAvailable$1(Continuation<? super DesktopWindowsQuickUnlock$isAvailable$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopWindowsQuickUnlock.this.isAvailable((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsQuickUnlock$isAvailable$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */