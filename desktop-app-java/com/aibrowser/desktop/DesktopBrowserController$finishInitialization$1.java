package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopProfile;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {377, 379, 381, 400}, nl = {378, 380, 382, 402}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"profile", "operation", "profile", "operation", "passwords", "profile", "operation", "passwords", "aiMessages", "profile", "operation", "passwords", "aiMessages", "pairedSearchEndpoint"}, m = "finishInitialization", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$finishInitialization$1 extends ContinuationImpl {
  DesktopProfile L$0$5f790d9c;
  
  DesktopBrowserController.RendererOperation L$1$5f790d9c;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  int label;
  
  DesktopBrowserController$finishInitialization$1(Continuation<? super DesktopBrowserController$finishInitialization$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$finishInitialization(DesktopBrowserController.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$finishInitialization$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */