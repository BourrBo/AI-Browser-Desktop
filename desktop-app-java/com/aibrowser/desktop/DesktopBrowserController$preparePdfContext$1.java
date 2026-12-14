package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {2087}, nl = {2088}, i = {0, 0, 0}, s = {"L$0", "L$1", "J$0"}, n = {"tab", "source", "revision"}, m = "preparePdfContext", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$preparePdfContext$1 extends ContinuationImpl {
  DesktopTab L$0$5f790d9c;
  
  Object L$1;
  
  long J$0;
  
  int label;
  
  DesktopBrowserController$preparePdfContext$1(Continuation<? super DesktopBrowserController$preparePdfContext$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$preparePdfContext(DesktopBrowserController.this, null, null, 0L, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$preparePdfContext$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */