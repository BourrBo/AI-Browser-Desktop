package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.webview2.protocol.PipeFrameCodec;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.SerializationStrategy;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.SequencedEnvelopeWriter$write$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class SequencedEnvelopeWriter$write$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  SequencedEnvelopeWriter$write$2$1(ProtocolEnvelope paramProtocolEnvelope, Continuation<? super SequencedEnvelopeWriter$write$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    paramObject = SequencedEnvelopeWriter.access$getJson$p(SequencedEnvelopeWriter.this);
    ProtocolEnvelope protocolEnvelope = this.$envelope;
    paramObject.getSerializersModule();
    PipeFrameCodec.INSTANCE.write(SequencedEnvelopeWriter.access$getOutput$p(SequencedEnvelopeWriter.this), paramObject.encodeToString((SerializationStrategy)ProtocolEnvelope.Companion.serializer(), protocolEnvelope), 1048576);
    SequencedEnvelopeWriter.access$getOutput$p(SequencedEnvelopeWriter.this).flush();
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new SequencedEnvelopeWriter$write$2$1(this.$envelope, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SequencedEnvelopeWriter$write$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */