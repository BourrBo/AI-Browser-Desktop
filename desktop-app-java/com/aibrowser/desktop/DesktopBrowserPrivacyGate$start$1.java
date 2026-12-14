package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {540}, nl = {541}, i = {}, s = {}, n = {}, m = "start", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserPrivacyGate$start$1 extends ContinuationImpl {
  int label;
  
  DesktopBrowserPrivacyGate$start$1(Continuation<? super DesktopBrowserPrivacyGate$start$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserPrivacyGate.this.start((Continuation<? super Unit>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$start$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */