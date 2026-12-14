package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {167}, nl = {170}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, n = {"inboundSequence", "$this$readLoop_u24lambda_u240", "frame", "envelope", "frameBytes"}, m = "readLoop", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WebView2PipeTransport$readLoop$1 extends ContinuationImpl {
  Ref.LongRef L$0$5f790d9c;
  
  WebView2PipeTransport L$1$5f790d9c;
  
  Object L$2;
  
  Object L$3;
  
  int I$0;
  
  int label;
  
  WebView2PipeTransport$readLoop$1(Continuation<? super WebView2PipeTransport$readLoop$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WebView2PipeTransport.access$readLoop(WebView2PipeTransport.this, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PipeTransport$readLoop$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */