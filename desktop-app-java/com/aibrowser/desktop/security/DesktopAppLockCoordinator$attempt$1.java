package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {940, 941, 954}, nl = {941, 939, 955}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"inputs", "action", "copies", "canceled", "$this$attempt_u24lambda_u243", "inputs", "action", "copies", "canceled", "$this$attempt_u24lambda_u243", "inputs", "action", "copies", "canceled", "outcome", "failure"}, m = "attempt", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$attempt$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Ref.BooleanRef L$3$5f790d9c;
  
  Object L$4;
  
  Object L$5;
  
  int label;
  
  DesktopAppLockCoordinator$attempt$1(Continuation<? super DesktopAppLockCoordinator$attempt$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.access$attempt(DesktopAppLockCoordinator.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$attempt$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */