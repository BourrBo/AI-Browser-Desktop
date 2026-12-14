package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {1076}, nl = {1090}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"expected", "transform", "desired", "cancellation", "failed"}, m = "mutate", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$mutate$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Ref.ObjectRef L$2$5f790d9c;
  
  Ref.ObjectRef L$3$5f790d9c;
  
  Ref.BooleanRef L$4$5f790d9c;
  
  int label;
  
  DesktopAppLockCoordinator$mutate$1(Continuation<? super DesktopAppLockCoordinator$mutate$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.access$mutate(DesktopAppLockCoordinator.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$mutate$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */