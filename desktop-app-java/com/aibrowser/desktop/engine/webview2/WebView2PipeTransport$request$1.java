package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.serialization.json.JsonObject;

@DebugMetadata(f = "AI", l = {238, 99, 107, 111}, nl = {239, 106, 108, 120}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, n = {"type", "sessionId", "payload", "$this$withPermit$iv", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "cancelled", "$this$request_u24lambda_u240_u242"}, m = "request", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2PipeTransport$request$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Semaphore L$3$5f790d9c;
  
  Object L$4;
  
  CompletableDeferred L$5$5f790d9c;
  
  Object L$6;
  
  Object L$7;
  
  int label;
  
  WebView2PipeTransport$request$1(Continuation<? super WebView2PipeTransport$request$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2PipeTransport.this.request(null, null, null, (Continuation<? super JsonObject>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PipeTransport$request$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */