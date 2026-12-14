package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {364, 368}, nl = {365, 369}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"operation", "operation", "request"}, m = "authenticate", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockPlatformAuthenticator$authenticate$1 extends ContinuationImpl {
  Object L$0;
  
  DesktopAppLockPlatformRequest L$1$5f790d9c;
  
  int label;
  
  DesktopAppLockPlatformAuthenticator$authenticate$1(Continuation<? super DesktopAppLockPlatformAuthenticator$authenticate$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockPlatformAuthenticator.this.authenticate(null, (Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformAuthenticator$authenticate$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */