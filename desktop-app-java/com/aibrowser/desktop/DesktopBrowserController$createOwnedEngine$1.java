package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {452}, nl = {457}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"operation", "created", "adopted", "constructionStarted"}, m = "createOwnedEngine", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$createOwnedEngine$1 extends ContinuationImpl {
  DesktopBrowserController.RendererOperation L$0$5f790d9c;
  
  Ref.ObjectRef L$1$5f790d9c;
  
  Ref.BooleanRef L$2$5f790d9c;
  
  Ref.BooleanRef L$3$5f790d9c;
  
  int label;
  
  DesktopBrowserController$createOwnedEngine$1(Continuation<? super DesktopBrowserController$createOwnedEngine$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$createOwnedEngine(DesktopBrowserController.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$createOwnedEngine$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */