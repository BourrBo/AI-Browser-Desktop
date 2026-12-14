package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {1969}, nl = {1971}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"access", "verified"}, m = "awaitPasswordPromptResume", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$awaitPasswordPromptResume$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  int label;
  
  DesktopBrowserController$awaitPasswordPromptResume$1(Continuation<? super DesktopBrowserController$awaitPasswordPromptResume$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.access$awaitPasswordPromptResume(DesktopBrowserController.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$awaitPasswordPromptResume$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */