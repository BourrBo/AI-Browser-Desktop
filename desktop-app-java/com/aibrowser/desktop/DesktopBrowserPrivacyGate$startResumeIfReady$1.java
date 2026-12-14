package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {601}, nl = {602}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$startResumeIfReady$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserPrivacyGate$startResumeIfReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserPrivacyGate$startResumeIfReady$1(long paramLong, Continuation<? super DesktopBrowserPrivacyGate$startResumeIfReady$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_2
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 269, 0 -> 32, 1 -> 102
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   40: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
    //   43: ifeq -> 65
    //   46: aload_0
    //   47: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   50: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
    //   53: aload_0
    //   54: getfield $issuedEpoch : J
    //   57: invokeinterface authorizePrivacyEpoch : (J)Z
    //   62: ifne -> 75
    //   65: new java/util/concurrent/CancellationException
    //   68: dup
    //   69: ldc 'Browser resume authority was revoked.'
    //   71: invokespecial <init> : (Ljava/lang/String;)V
    //   74: athrow
    //   75: aload_0
    //   76: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   79: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
    //   82: aload_0
    //   83: checkcast kotlin/coroutines/Continuation
    //   86: aload_0
    //   87: iconst_1
    //   88: putfield label : I
    //   91: invokeinterface resumeAfterPrivacy : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   96: aload_2
    //   97: if_acmpne -> 106
    //   100: aload_2
    //   101: areturn
    //   102: aload_1
    //   103: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   106: aload_0
    //   107: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   110: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
    //   113: ifeq -> 186
    //   116: aload_0
    //   117: getfield $issuedEpoch : J
    //   120: aload_0
    //   121: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   124: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
    //   127: invokeinterface getPrivacyEpoch : ()J
    //   132: lcmp
    //   133: ifne -> 186
    //   136: aload_0
    //   137: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   140: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
    //   143: invokeinterface getReadyToReveal : ()Z
    //   148: ifeq -> 186
    //   151: aload_0
    //   152: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   155: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
    //   158: iconst_0
    //   159: invokeinterface setPrivacyShielded : (Z)V
    //   164: aload_0
    //   165: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   168: invokestatic access$getMutableRevealed$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   171: aload_0
    //   172: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   175: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
    //   178: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   181: invokeinterface setValue : (Ljava/lang/Object;)V
    //   186: aload_0
    //   187: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   190: invokestatic access$getMutableRevealed$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   193: invokeinterface getValue : ()Ljava/lang/Object;
    //   198: checkcast java/lang/Boolean
    //   201: invokevirtual booleanValue : ()Z
    //   204: ifne -> 214
    //   207: aload_0
    //   208: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   211: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
    //   214: aload_0
    //   215: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   218: iconst_0
    //   219: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
    //   222: goto -> 265
    //   225: astore_1
    //   226: aload_0
    //   227: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   230: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
    //   233: aload_1
    //   234: athrow
    //   235: pop
    //   236: aload_0
    //   237: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   240: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
    //   243: aload_0
    //   244: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   247: iconst_0
    //   248: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
    //   251: goto -> 265
    //   254: astore_1
    //   255: aload_0
    //   256: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   259: iconst_0
    //   260: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
    //   263: aload_1
    //   264: athrow
    //   265: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   268: areturn
    //   269: new java/lang/IllegalStateException
    //   272: dup
    //   273: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   275: invokespecial <init> : (Ljava/lang/String;)V
    //   278: athrow
    // Exception table:
    //   from	to	target	type
    //   36	96	225	java/util/concurrent/CancellationException
    //   36	96	235	java/lang/Exception
    //   36	96	254	finally
    //   102	214	225	java/util/concurrent/CancellationException
    //   102	214	235	java/lang/Exception
    //   102	214	254	finally
    //   225	235	254	finally
    //   235	243	254	finally
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserPrivacyGate$startResumeIfReady$1(this.$issuedEpoch, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$startResumeIfReady$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */