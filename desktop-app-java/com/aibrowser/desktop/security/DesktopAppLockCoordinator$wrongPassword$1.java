package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {1054}, nl = {1057}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"current", "duration"}, m = "wrongPassword", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$wrongPassword$1 extends ContinuationImpl {
  Object L$0;
  
  Ref.LongRef L$1$5f790d9c;
  
  int label;
  
  DesktopAppLockCoordinator$wrongPassword$1(Continuation<? super DesktopAppLockCoordinator$wrongPassword$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.access$wrongPassword(DesktopAppLockCoordinator.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$wrongPassword$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */