package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {29, 31}, nl = {30, 32}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"$this$launch", "$this$launch", "$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.RendererHeartbeat$3", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class null extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$1;
  
  private int label;
  
  null(Continuation<? super null> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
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
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    Object object;
    (object = new Object(RendererHeartbeat.this, paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)object;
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
          return (RendererHeartbeat.access$getRequest$p(RendererHeartbeat.this).invoke(this) == object) ? object : Unit.INSTANCE;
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
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererHeartbeat$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */