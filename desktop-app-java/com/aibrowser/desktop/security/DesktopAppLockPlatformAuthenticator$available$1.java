package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {356}, nl = {357}, i = {}, s = {}, n = {}, m = "available", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopAppLockPlatformAuthenticator$available$1 extends ContinuationImpl {
  int label;
  
  DesktopAppLockPlatformAuthenticator$available$1(Continuation<? super DesktopAppLockPlatformAuthenticator$available$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopAppLockPlatformAuthenticator.this.available((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformAuthenticator$available$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */