package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {1947}, nl = {1961}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "Z$0"}, n = {"access", "sensitive", "action", "requireSensitiveTarget"}, m = "runPasswordVerification", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$runPasswordVerification$1 extends ContinuationImpl {
  DesktopBrowserController.PasswordAccess L$0$5f790d9c;
  
  Object L$1;
  
  Object L$2;
  
  boolean Z$0;
  
  int label;
  
  DesktopBrowserController$runPasswordVerification$1(Continuation<? super DesktopBrowserController$runPasswordVerification$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$runPasswordVerification(DesktopBrowserController.this, null, null, false, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$runPasswordVerification$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */