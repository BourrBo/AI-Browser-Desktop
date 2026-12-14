package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {1034, 1037}, nl = {1035, 1040}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"password", "current", "password", "current"}, m = "checkPassword", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$checkPassword$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  int label;
  
  DesktopAppLockCoordinator$checkPassword$1(Continuation<? super DesktopAppLockCoordinator$checkPassword$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.access$checkPassword(DesktopAppLockCoordinator.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$checkPassword$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */