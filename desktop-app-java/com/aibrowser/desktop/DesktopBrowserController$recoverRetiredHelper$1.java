package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {2565, 2574, 2581}, nl = {3678, 2575, 2582}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"}, n = {"operation", "oldSessions", "$this$forEach$iv", "element$iv", "it", "operation", "oldSessions", "previous", "it", "operation", "oldSessions", "previous"}, m = "recoverRetiredHelper", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$recoverRetiredHelper$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  Object L$5;
  
  int label;
  
  DesktopBrowserController$recoverRetiredHelper$1(Continuation<? super DesktopBrowserController$recoverRetiredHelper$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$recoverRetiredHelper(DesktopBrowserController.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$recoverRetiredHelper$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */