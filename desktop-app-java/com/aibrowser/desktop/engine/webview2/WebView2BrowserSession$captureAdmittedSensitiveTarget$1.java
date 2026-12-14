package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {553}, nl = {865}, i = {0, 0, 0}, s = {"L$0", "L$1", "Z$0"}, n = {"admission", "completion", "enqueued"}, m = "captureAdmittedSensitiveTarget", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserSession$captureAdmittedSensitiveTarget$1 extends ContinuationImpl {
  WebView2BrowserSession.SensitiveTargetAdmission L$0$5f790d9c;
  
  Object L$1;
  
  boolean Z$0;
  
  int label;
  
  WebView2BrowserSession$captureAdmittedSensitiveTarget$1(Continuation<? super WebView2BrowserSession$captureAdmittedSensitiveTarget$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserSession.access$captureAdmittedSensitiveTarget(WebView2BrowserSession.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$captureAdmittedSensitiveTarget$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */