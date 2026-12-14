package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {658, 659, 660}, nl = {659, 660, 661}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$closeAndJoin$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserPrivacyGate$closeAndJoin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private int label;
  
  DesktopBrowserPrivacyGate$closeAndJoin$2(Continuation<? super DesktopBrowserPrivacyGate$closeAndJoin$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_2
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 166, 0 -> 40, 1 -> 75, 2 -> 114, 3 -> 153
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: aload_0
    //   45: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   48: invokestatic access$getInitialization$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
    //   51: dup
    //   52: ifnull -> 82
    //   55: aload_0
    //   56: checkcast kotlin/coroutines/Continuation
    //   59: aload_0
    //   60: iconst_1
    //   61: putfield label : I
    //   64: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   69: aload_2
    //   70: if_acmpne -> 79
    //   73: aload_2
    //   74: areturn
    //   75: aload_1
    //   76: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   79: goto -> 83
    //   82: pop
    //   83: aload_0
    //   84: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   87: invokestatic access$getRecovery$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
    //   90: dup
    //   91: ifnull -> 121
    //   94: aload_0
    //   95: checkcast kotlin/coroutines/Continuation
    //   98: aload_0
    //   99: iconst_2
    //   100: putfield label : I
    //   103: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   108: aload_2
    //   109: if_acmpne -> 118
    //   112: aload_2
    //   113: areturn
    //   114: aload_1
    //   115: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   118: goto -> 122
    //   121: pop
    //   122: aload_0
    //   123: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   126: invokestatic access$getObservation$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
    //   129: dup
    //   130: ifnull -> 160
    //   133: aload_0
    //   134: checkcast kotlin/coroutines/Continuation
    //   137: aload_0
    //   138: iconst_3
    //   139: putfield label : I
    //   142: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   147: aload_2
    //   148: if_acmpne -> 157
    //   151: aload_2
    //   152: areturn
    //   153: aload_1
    //   154: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   157: goto -> 161
    //   160: pop
    //   161: iconst_1
    //   162: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   165: areturn
    //   166: new java/lang/IllegalStateException
    //   169: dup
    //   170: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   172: invokespecial <init> : (Ljava/lang/String;)V
    //   175: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserPrivacyGate$closeAndJoin$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$closeAndJoin$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */