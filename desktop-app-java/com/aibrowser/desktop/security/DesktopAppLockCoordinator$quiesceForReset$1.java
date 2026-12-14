package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {1176}, nl = {1177}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "quiesceForReset$AI_Browser_desktop_app", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockCoordinator$quiesceForReset$1 extends ContinuationImpl {
  Mutex L$0$5f790d9c;
  
  int label;
  
  DesktopAppLockCoordinator$quiesceForReset$1(Continuation<? super DesktopAppLockCoordinator$quiesceForReset$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockCoordinator.this.quiesceForReset$AI_Browser_desktop_app((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$quiesceForReset$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */