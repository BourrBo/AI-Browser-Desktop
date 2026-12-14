package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {45}, nl = {86}, i = {0}, s = {"L$0"}, n = {"purpose"}, m = "exchange$AI_Browser_desktop_app", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopWindowsQuickUnlock$exchange$1 extends ContinuationImpl {
  Object L$0;
  
  int label;
  
  DesktopWindowsQuickUnlock$exchange$1(Continuation<? super DesktopWindowsQuickUnlock$exchange$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopWindowsQuickUnlock.this.exchange$AI_Browser_desktop_app(null, (Continuation<? super WindowsVerificationResult>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsQuickUnlock$exchange$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */