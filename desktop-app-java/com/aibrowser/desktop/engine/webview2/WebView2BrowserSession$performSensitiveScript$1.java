package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {426, 431}, nl = {427, 433}, i = {0, 1, 1, 1}, s = {"L$0", "L$0", "L$1", "J$0"}, n = {"operation", "operation", "payload", "nativeEpoch"}, m = "performSensitiveScript", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserSession$performSensitiveScript$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  long J$0;
  
  int label;
  
  WebView2BrowserSession$performSensitiveScript$1(Continuation<? super WebView2BrowserSession$performSensitiveScript$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserSession.access$performSensitiveScript(WebView2BrowserSession.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$performSensitiveScript$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */