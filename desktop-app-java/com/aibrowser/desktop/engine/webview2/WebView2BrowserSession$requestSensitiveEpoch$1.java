package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {435}, nl = {439}, i = {0}, s = {"J$0"}, n = {"documentGeneration"}, m = "requestSensitiveEpoch", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserSession$requestSensitiveEpoch$1 extends ContinuationImpl {
  long J$0;
  
  int label;
  
  WebView2BrowserSession$requestSensitiveEpoch$1(Continuation<? super WebView2BrowserSession$requestSensitiveEpoch$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserSession.access$requestSensitiveEpoch(WebView2BrowserSession.this, 0L, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$requestSensitiveEpoch$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */