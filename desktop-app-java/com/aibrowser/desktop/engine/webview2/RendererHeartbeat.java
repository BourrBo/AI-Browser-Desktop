package com.aibrowser.desktop.engine.webview2;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000H\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\002\020\000\n\000\n\002\020\003\n\000\n\002\020\t\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\000 \0272\0060\001j\002`\002:\001\027BU\022\006\020\003\032\0020\004\022\034\020\005\032\030\b\001\022\n\022\b\022\004\022\0020\b0\007\022\006\022\004\030\0010\t0\006\022\022\020\n\032\016\022\004\022\0020\013\022\004\022\0020\b0\006\022\b\b\002\020\f\032\0020\r\022\b\b\002\020\016\032\0020\r¢\006\004\b\017\020\020J\b\020\026\032\0020\bH\026R&\020\005\032\030\b\001\022\n\022\b\022\004\022\0020\b0\007\022\006\022\004\030\0010\t0\006X\004¢\006\004\n\002\020\021R\032\020\n\032\016\022\004\022\0020\013\022\004\022\0020\b0\006X\004¢\006\002\n\000R\016\020\f\032\0020\rX\004¢\006\002\n\000R\016\020\016\032\0020\rX\004¢\006\002\n\000R\016\020\022\032\0020\023X\004¢\006\002\n\000R\016\020\024\032\0020\025X\004¢\006\002\n\000Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "request", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onFailure", "", "intervalMillis", "", "failureThresholdMillis", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJ)V", "Lkotlin/jvm/functions/Function1;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "job", "Lkotlinx/coroutines/Job;", "close", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class RendererHeartbeat implements AutoCloseable {
  private final Function1<Continuation<? super Unit>, Object> request;
  
  private final Function1<Throwable, Unit> onFailure;
  
  private final long intervalMillis;
  
  private final long failureThresholdMillis;
  
  private final AtomicBoolean closed;
  
  private final Job job;
  
  private RendererHeartbeat(CoroutineScope paramCoroutineScope, Function1<? super Continuation<? super Unit>, ? extends Object> paramFunction1, Function1<? super Throwable, Unit> paramFunction11, long paramLong1, long paramLong2) {
    String str;
    this.request = (Function1)paramFunction1;
    this.onFailure = (Function1)paramFunction11;
    this.intervalMillis = paramLong1;
    this.failureThresholdMillis = paramLong2;
    this.closed = new AtomicBoolean();
    if (!((this.intervalMillis > 0L) ? 1 : 0)) {
      str = "Heartbeat interval must be positive.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!((this.failureThresholdMillis > this.intervalMillis) ? 1 : 0)) {
      str = "Heartbeat failure threshold must exceed its interval.";
      throw new IllegalArgumentException(str.toString());
    } 
    this.job = BuildersKt.launch$default((CoroutineScope)str, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
          private Object L$1;
          
          private int label;
          
          public final Object invokeSuspend(Object param1Object) {
            // Byte code:
            //   0: aload_0
            //   1: getfield L$0 : Ljava/lang/Object;
            //   4: checkcast kotlinx/coroutines/CoroutineScope
            //   7: astore_2
            //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
            //   11: astore #4
            //   13: aload_0
            //   14: getfield label : I
            //   17: tableswitch default -> 255, 0 -> 44, 1 -> 105, 2 -> 173
            //   44: aload_1
            //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
            //   48: aload_2
            //   49: invokestatic isActive : (Lkotlinx/coroutines/CoroutineScope;)Z
            //   52: ifeq -> 251
            //   55: aload_0
            //   56: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
            //   59: invokestatic access$getClosed$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)Ljava/util/concurrent/atomic/AtomicBoolean;
            //   62: invokevirtual get : ()Z
            //   65: ifne -> 251
            //   68: aload_0
            //   69: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
            //   72: invokestatic access$getIntervalMillis$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)J
            //   75: aload_0
            //   76: checkcast kotlin/coroutines/Continuation
            //   79: aload_0
            //   80: aload_2
            //   81: putfield L$0 : Ljava/lang/Object;
            //   84: aload_0
            //   85: aconst_null
            //   86: putfield L$1 : Ljava/lang/Object;
            //   89: aload_0
            //   90: iconst_1
            //   91: putfield label : I
            //   94: invokestatic delay : (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
            //   97: aload #4
            //   99: if_acmpne -> 109
            //   102: aload #4
            //   104: areturn
            //   105: aload_1
            //   106: invokestatic throwOnFailure : (Ljava/lang/Object;)V
            //   109: aload_2
            //   110: astore_1
            //   111: aload_0
            //   112: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
            //   115: astore_3
            //   116: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
            //   119: pop
            //   120: aload_1
            //   121: astore_1
            //   122: aload_3
            //   123: invokestatic access$getFailureThresholdMillis$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)J
            //   126: aload_3
            //   127: invokestatic access$getIntervalMillis$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)J
            //   130: lsub
            //   131: new com/aibrowser/desktop/engine/webview2/RendererHeartbeat$3$failure$1$1
            //   134: dup
            //   135: aload_3
            //   136: aconst_null
            //   137: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;Lkotlin/coroutines/Continuation;)V
            //   140: checkcast kotlin/jvm/functions/Function2
            //   143: aload_0
            //   144: dup
            //   145: aload_2
            //   146: putfield L$0 : Ljava/lang/Object;
            //   149: aload_0
            //   150: aload_1
            //   151: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
            //   154: putfield L$1 : Ljava/lang/Object;
            //   157: aload_0
            //   158: iconst_2
            //   159: putfield label : I
            //   162: invokestatic withTimeout : (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
            //   165: aload #4
            //   167: if_acmpne -> 185
            //   170: aload #4
            //   172: areturn
            //   173: aload_0
            //   174: getfield L$1 : Ljava/lang/Object;
            //   177: checkcast kotlinx/coroutines/CoroutineScope
            //   180: pop
            //   181: aload_1
            //   182: invokestatic throwOnFailure : (Ljava/lang/Object;)V
            //   185: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
            //   188: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
            //   191: astore_1
            //   192: goto -> 208
            //   195: astore_1
            //   196: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
            //   199: pop
            //   200: aload_1
            //   201: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
            //   204: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
            //   207: astore_1
            //   208: aload_1
            //   209: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
            //   212: dup
            //   213: astore_1
            //   214: ifnull -> 48
            //   217: aload_2
            //   218: invokestatic isActive : (Lkotlinx/coroutines/CoroutineScope;)Z
            //   221: ifeq -> 251
            //   224: aload_0
            //   225: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
            //   228: invokestatic access$getClosed$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)Ljava/util/concurrent/atomic/AtomicBoolean;
            //   231: invokevirtual get : ()Z
            //   234: ifne -> 251
            //   237: aload_0
            //   238: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
            //   241: invokestatic access$getOnFailure$p : (Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;)Lkotlin/jvm/functions/Function1;
            //   244: aload_1
            //   245: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
            //   250: pop
            //   251: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
            //   254: areturn
            //   255: new java/lang/IllegalStateException
            //   258: dup
            //   259: ldc 'call to 'resume' before 'invoke' with coroutine'
            //   261: invokespecial <init> : (Ljava/lang/String;)V
            //   264: athrow
            // Exception table:
            //   from	to	target	type
            //   116	165	195	java/lang/Throwable
            //   181	192	195	java/lang/Throwable
          }
          
          public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
            Function2<CoroutineScope, Continuation<? super Unit>, Object> function2;
            (function2 = new Function2<>(RendererHeartbeat.this, param1Continuation)).L$0 = param1Object;
            return (Continuation)function2;
          }
          
          @DebugMetadata(f = "AI", l = {31}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.RendererHeartbeat$3$failure$1$1", v = 2)
          @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
          static final class RendererHeartbeat$3$failure$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private int label;
            
            RendererHeartbeat$3$failure$1$1(Continuation<? super RendererHeartbeat$3$failure$1$1> param2Continuation) {
              super(2, param2Continuation);
            }
            
            public final Object invokeSuspend(Object param2Object) {
              Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
              switch (this.label) {
                case 0:
                  ResultKt.throwOnFailure(param2Object);
                  this.label = 1;
                  return (RendererHeartbeat.this.request.invoke(this) == object) ? object : Unit.INSTANCE;
                case 1:
                  ResultKt.throwOnFailure(param2Object);
                  return Unit.INSTANCE;
              } 
              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            
            public final Continuation<Unit> create(Object param2Object, Continuation<?> param2Continuation) {
              return (Continuation<Unit>)new RendererHeartbeat$3$failure$1$1((Continuation)param2Continuation);
            }
          }
        }3, null);
  }
  
  public final void close() {
    if (this.closed.compareAndSet(false, true))
      Job.cancel$default(this.job, null, 1, null); 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat$Companion;", "", "<init>", "()V", "HEARTBEAT_INTERVAL_MILLIS", "", "FAILURE_THRESHOLD_MILLIS", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererHeartbeat.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */