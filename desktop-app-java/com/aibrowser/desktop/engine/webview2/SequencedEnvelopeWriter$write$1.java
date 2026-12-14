package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {242, 230}, nl = {243, 234}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"kind", "id", "sessionId", "type", "payload", "$this$withLock_u24default$iv", "kind", "id", "sessionId", "type", "payload", "$this$withLock_u24default$iv", "envelope"}, m = "write", c = "com.aibrowser.desktop.engine.webview2.SequencedEnvelopeWriter", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class SequencedEnvelopeWriter$write$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  Mutex L$5$5f790d9c;
  
  Object L$6;
  
  int label;
  
  SequencedEnvelopeWriter$write$1(Continuation<? super SequencedEnvelopeWriter$write$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return SequencedEnvelopeWriter.this.write(null, null, null, null, null, (Continuation<? super Unit>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SequencedEnvelopeWriter$write$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */