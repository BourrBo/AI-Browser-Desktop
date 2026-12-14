package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {3654, 2544, 2546}, nl = {3655, 2545, 3657}, i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6"}, n = {"operation", "$this$withLock_u24default$iv", "operation", "$this$withLock_u24default$iv", "operation", "$this$withLock_u24default$iv", "$this$forEach$iv", "renderer", "element$iv", "id"}, m = "recoverPending", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$recoverPending$1 extends ContinuationImpl {
  DesktopBrowserController.RendererOperation L$0$5f790d9c;
  
  Mutex L$1$5f790d9c;
  
  Object L$2;
  
  DesktopBrowserEngine L$3$5f790d9c;
  
  Object L$4;
  
  Object L$5;
  
  Object L$6;
  
  int label;
  
  DesktopBrowserController$recoverPending$1(Continuation<? super DesktopBrowserController$recoverPending$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$recoverPending(DesktopBrowserController.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$recoverPending$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */