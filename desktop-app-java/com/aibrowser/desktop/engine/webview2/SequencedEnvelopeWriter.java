package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.webview2.protocol.MessageKind;
import com.aibrowser.desktop.engine.webview2.protocol.PipeFrameCodec;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000L\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B#\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007¢\006\004\b\b\020\tJ8\020\016\032\0020\0172\006\020\020\032\0020\0212\006\020\022\032\0020\0232\b\020\024\032\004\030\0010\0232\006\020\025\032\0020\0232\006\020\026\032\0020\027H@¢\006\002\020\030R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\n\032\0020\013X\004¢\006\002\n\000R\016\020\f\032\0020\rX\004¢\006\002\n\000Ê\001\f\b\032\022\b\b\033\022\004\b\003\020\000¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SequencedEnvelopeWriter;", "", "output", "Ljava/io/OutputStream;", "json", "Lkotlinx/serialization/json/Json;", "initialSequence", "", "<init>", "(Ljava/io/OutputStream;Lkotlinx/serialization/json/Json;J)V", "sequence", "Ljava/util/concurrent/atomic/AtomicLong;", "writeMutex", "Lkotlinx/coroutines/sync/Mutex;", "write", "", "kind", "Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;", "id", "", "sessionId", "type", "payload", "Lkotlinx/serialization/json/JsonObject;", "(Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SequencedEnvelopeWriter {
  private final OutputStream output;
  
  private final Json json;
  
  private final AtomicLong sequence;
  
  private final Mutex writeMutex;
  
  public SequencedEnvelopeWriter(OutputStream paramOutputStream, Json paramJson, long paramLong) {
    this.output = paramOutputStream;
    this.json = paramJson;
    this.sequence = new AtomicLong(paramLong);
    this.writeMutex = MutexKt.Mutex$default$6246f416(false, 1);
  }
  
  public final Object write(MessageKind paramMessageKind, String paramString1, String paramString2, String paramString3, JsonObject paramJsonObject, Continuation<? super Unit> paramContinuation) {
    Mutex mutex;
    SequencedEnvelopeWriter$write$1 sequencedEnvelopeWriter$write$1;
    if (paramContinuation instanceof SequencedEnvelopeWriter$write$1 && ((sequencedEnvelopeWriter$write$1 = (SequencedEnvelopeWriter$write$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      sequencedEnvelopeWriter$write$1.label -= Integer.MIN_VALUE;
    } else {
      sequencedEnvelopeWriter$write$1 = new SequencedEnvelopeWriter$write$1((Continuation)paramContinuation);
    } 
    Object object1 = sequencedEnvelopeWriter$write$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (sequencedEnvelopeWriter$write$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        sequencedEnvelopeWriter$write$1.L$0 = paramMessageKind;
        sequencedEnvelopeWriter$write$1.L$1 = paramString1;
        sequencedEnvelopeWriter$write$1.L$2 = paramString2;
        sequencedEnvelopeWriter$write$1.L$3 = paramString3;
        sequencedEnvelopeWriter$write$1.L$4 = paramJsonObject;
        sequencedEnvelopeWriter$write$1.L$5$5f790d9c = mutex;
        sequencedEnvelopeWriter$write$1.label = 1;
        if ((mutex = this.writeMutex).lock(null, (Continuation)sequencedEnvelopeWriter$write$1) == object2)
          return object2; 
        try {
          object1 = new ProtocolEnvelope(1, paramMessageKind, paramString1, paramString2, this.sequence.incrementAndGet(), paramString3, paramJsonObject);
          sequencedEnvelopeWriter$write$1.L$0 = SpillingKt.nullOutSpilledVariable(paramMessageKind);
          sequencedEnvelopeWriter$write$1.L$1 = SpillingKt.nullOutSpilledVariable(paramString1);
          sequencedEnvelopeWriter$write$1.L$2 = SpillingKt.nullOutSpilledVariable(paramString2);
          sequencedEnvelopeWriter$write$1.L$3 = SpillingKt.nullOutSpilledVariable(paramString3);
          sequencedEnvelopeWriter$write$1.L$4 = SpillingKt.nullOutSpilledVariable(paramJsonObject);
          sequencedEnvelopeWriter$write$1.L$5$5f790d9c = mutex;
          sequencedEnvelopeWriter$write$1.L$6 = SpillingKt.nullOutSpilledVariable(object1);
          sequencedEnvelopeWriter$write$1.label = 2;
          if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new SequencedEnvelopeWriter$write$2$1((ProtocolEnvelope)object1, null), (Continuation)sequencedEnvelopeWriter$write$1) == object2)
            return object2; 
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
      case 1:
        mutex = sequencedEnvelopeWriter$write$1.L$5$5f790d9c;
        paramJsonObject = (JsonObject)sequencedEnvelopeWriter$write$1.L$4;
        paramString3 = (String)sequencedEnvelopeWriter$write$1.L$3;
        paramString2 = (String)sequencedEnvelopeWriter$write$1.L$2;
        paramString1 = (String)sequencedEnvelopeWriter$write$1.L$1;
        paramMessageKind = (MessageKind)sequencedEnvelopeWriter$write$1.L$0;
        ResultKt.throwOnFailure(object1);
        try {
          object1 = new ProtocolEnvelope(1, paramMessageKind, paramString1, paramString2, this.sequence.incrementAndGet(), paramString3, paramJsonObject);
          sequencedEnvelopeWriter$write$1.L$0 = SpillingKt.nullOutSpilledVariable(paramMessageKind);
          sequencedEnvelopeWriter$write$1.L$1 = SpillingKt.nullOutSpilledVariable(paramString1);
          sequencedEnvelopeWriter$write$1.L$2 = SpillingKt.nullOutSpilledVariable(paramString2);
          sequencedEnvelopeWriter$write$1.L$3 = SpillingKt.nullOutSpilledVariable(paramString3);
          sequencedEnvelopeWriter$write$1.L$4 = SpillingKt.nullOutSpilledVariable(paramJsonObject);
          sequencedEnvelopeWriter$write$1.L$5$5f790d9c = mutex;
          sequencedEnvelopeWriter$write$1.L$6 = SpillingKt.nullOutSpilledVariable(object1);
          sequencedEnvelopeWriter$write$1.label = 2;
          if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new SequencedEnvelopeWriter$write$2$1((ProtocolEnvelope)object1, null), (Continuation)sequencedEnvelopeWriter$write$1) == object2)
            return object2; 
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
      case 2:
        (ProtocolEnvelope)sequencedEnvelopeWriter$write$1.L$6;
        mutex = sequencedEnvelopeWriter$write$1.L$5$5f790d9c;
        (JsonObject)sequencedEnvelopeWriter$write$1.L$4;
        (String)sequencedEnvelopeWriter$write$1.L$3;
        (String)sequencedEnvelopeWriter$write$1.L$2;
        (String)sequencedEnvelopeWriter$write$1.L$1;
        (MessageKind)sequencedEnvelopeWriter$write$1.L$0;
        ResultKt.throwOnFailure(object1);
        mutex.unlock(null);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  @DebugMetadata(f = "AI", l = {242, 230}, nl = {243, 234}, i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"kind", "id", "sessionId", "type", "payload", "$this$withLock_u24default$iv", "kind", "id", "sessionId", "type", "payload", "$this$withLock_u24default$iv", "envelope"}, m = "write", c = "com.aibrowser.desktop.engine.webview2.SequencedEnvelopeWriter", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class SequencedEnvelopeWriter$write$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    Mutex L$5$5f790d9c;
    
    Object L$6;
    
    int label;
    
    SequencedEnvelopeWriter$write$1(Continuation<? super SequencedEnvelopeWriter$write$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return SequencedEnvelopeWriter.this.write(null, null, null, null, null, (Continuation<? super Unit>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.SequencedEnvelopeWriter$write$2$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class SequencedEnvelopeWriter$write$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    SequencedEnvelopeWriter$write$2$1(ProtocolEnvelope param1ProtocolEnvelope, Continuation<? super SequencedEnvelopeWriter$write$2$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      param1Object = SequencedEnvelopeWriter.this.json;
      ProtocolEnvelope protocolEnvelope = this.$envelope;
      param1Object.getSerializersModule();
      PipeFrameCodec.INSTANCE.write(SequencedEnvelopeWriter.this.output, param1Object.encodeToString((SerializationStrategy)ProtocolEnvelope.Companion.serializer(), protocolEnvelope), 1048576);
      SequencedEnvelopeWriter.this.output.flush();
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new SequencedEnvelopeWriter$write$2$1(this.$envelope, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SequencedEnvelopeWriter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */