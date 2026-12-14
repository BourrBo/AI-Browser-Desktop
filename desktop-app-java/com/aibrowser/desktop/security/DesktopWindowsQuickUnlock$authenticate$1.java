package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {30}, nl = {29}, i = {0}, s = {"L$0"}, n = {"request"}, m = "authenticate", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopWindowsQuickUnlock$authenticate$1 extends ContinuationImpl {
  DesktopAppLockPlatformRequest L$0$5f790d9c;
  
  int label;
  
  DesktopWindowsQuickUnlock$authenticate$1(Continuation<? super DesktopWindowsQuickUnlock$authenticate$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopWindowsQuickUnlock.this.authenticate(null, (Continuation<? super DesktopPlatformAuthentication>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsQuickUnlock$authenticate$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */