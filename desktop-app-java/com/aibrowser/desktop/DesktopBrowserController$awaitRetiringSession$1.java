package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {2630}, nl = {2629}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"session", "$this$awaitRetiringSession_u24lambda_u240"}, m = "awaitRetiringSession", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$awaitRetiringSession$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  int label;
  
  DesktopBrowserController$awaitRetiringSession$1(Continuation<? super DesktopBrowserController$awaitRetiringSession$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$awaitRetiringSession(DesktopBrowserController.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$awaitRetiringSession$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */