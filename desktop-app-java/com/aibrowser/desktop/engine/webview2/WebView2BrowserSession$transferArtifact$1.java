package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {648, 658}, nl = {656, 659}, i = {0, 0, 0, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"type", "extension", "destination", "type", "extension", "destination", "descriptor", "token"}, m = "transferArtifact", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserSession$transferArtifact$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  int label;
  
  WebView2BrowserSession$transferArtifact$1(Continuation<? super WebView2BrowserSession$transferArtifact$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserSession.access$transferArtifact(WebView2BrowserSession.this, null, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$transferArtifact$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */