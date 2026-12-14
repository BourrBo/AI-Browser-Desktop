package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {95, 97}, nl = {96, 104}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"permit", "permit"}, m = "reset", c = "com.aibrowser.desktop.security.DesktopBrowserDataResetter", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserDataResetter$reset$1 extends ContinuationImpl {
  Object L$0;
  
  int label;
  
  DesktopBrowserDataResetter$reset$1(Continuation<? super DesktopBrowserDataResetter$reset$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserDataResetter.this.reset(null, (Continuation<? super DesktopBrowserResetResult>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserDataResetter$reset$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */