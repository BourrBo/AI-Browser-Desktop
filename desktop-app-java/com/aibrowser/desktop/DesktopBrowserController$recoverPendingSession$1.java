package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.engine.DesktopBrowserSession;
import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {2600}, nl = {2601}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"renderer", "operation", "id", "tab", "previous"}, m = "recoverPendingSession", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$recoverPendingSession$1 extends ContinuationImpl {
  DesktopBrowserEngine L$0$5f790d9c;
  
  DesktopBrowserController.RendererOperation L$1$5f790d9c;
  
  Object L$2;
  
  DesktopTab L$3$5f790d9c;
  
  DesktopBrowserSession L$4$5f790d9c;
  
  int label;
  
  DesktopBrowserController$recoverPendingSession$1(Continuation<? super DesktopBrowserController$recoverPendingSession$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$recoverPendingSession(DesktopBrowserController.this, null, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$recoverPendingSession$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */