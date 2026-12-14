package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {164}, nl = {170}, i = {0}, s = {"L$0"}, n = {"snapshot"}, m = "closeForReset", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserEngine$closeForReset$1 extends ContinuationImpl {
  Object L$0;
  
  int label;
  
  WebView2BrowserEngine$closeForReset$1(Continuation<? super WebView2BrowserEngine$closeForReset$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserEngine.this.closeForReset((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$closeForReset$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */