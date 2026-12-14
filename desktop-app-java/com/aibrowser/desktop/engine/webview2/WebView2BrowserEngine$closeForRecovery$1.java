package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {140, 146}, nl = {203, 151}, i = {}, s = {}, n = {}, m = "closeForRecovery$AI_Browser_desktop_app", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2BrowserEngine$closeForRecovery$1 extends ContinuationImpl {
  int label;
  
  WebView2BrowserEngine$closeForRecovery$1(Continuation<? super WebView2BrowserEngine$closeForRecovery$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2BrowserEngine.this.closeForRecovery$AI_Browser_desktop_app((Continuation<? super Unit>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$closeForRecovery$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */