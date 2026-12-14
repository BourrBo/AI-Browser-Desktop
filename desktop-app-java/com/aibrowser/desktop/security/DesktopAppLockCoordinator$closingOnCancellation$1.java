package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {995}, nl = {996}, i = {0}, s = {"L$0"}, n = {"action"}, m = "closingOnCancellation", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$closingOnCancellation$1<T> extends ContinuationImpl {
  Object L$0;
  
  int label;
  
  DesktopAppLockCoordinator$closingOnCancellation$1(Continuation<? super DesktopAppLockCoordinator$closingOnCancellation$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.access$closingOnCancellation(DesktopAppLockCoordinator.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$closingOnCancellation$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */