package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {657}, nl = {662}, i = {}, s = {}, n = {}, m = "closeAndJoin", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserPrivacyGate$closeAndJoin$1 extends ContinuationImpl {
  int label;
  
  DesktopBrowserPrivacyGate$closeAndJoin$1(Continuation<? super DesktopBrowserPrivacyGate$closeAndJoin$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserPrivacyGate.this.closeAndJoin((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$closeAndJoin$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */