package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {3654, 343, 343}, nl = {3655, 343, 344}, i = {0, 1, 1, 1, 2, 2, 2}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "operation", "$this$initialize_u24lambda_u240_u240", "$this$withLock_u24default$iv", "operation", "$this$initialize_u24lambda_u240_u240"}, m = "initialize", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$initialize$1 extends ContinuationImpl {
  Mutex L$0$5f790d9c;
  
  Object L$1;
  
  Object L$2;
  
  DesktopBrowserController L$3$5f790d9c;
  
  int label;
  
  DesktopBrowserController$initialize$1(Continuation<? super DesktopBrowserController$initialize$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.this.initialize((Continuation<? super Unit>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$initialize$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */