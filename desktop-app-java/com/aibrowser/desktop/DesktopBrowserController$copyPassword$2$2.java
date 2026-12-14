package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {1691}, nl = {1692}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$copyPassword$2$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class null extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  null(String paramString, Continuation<? super null> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast kotlinx/coroutines/CoroutineScope
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore_3
    //   12: aload_0
    //   13: getfield label : I
    //   16: tableswitch default -> 125, 0 -> 40, 1 -> 70
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: ldc2_w 60000
    //   47: aload_0
    //   48: checkcast kotlin/coroutines/Continuation
    //   51: aload_0
    //   52: aload_2
    //   53: putfield L$0 : Ljava/lang/Object;
    //   56: aload_0
    //   57: iconst_1
    //   58: putfield label : I
    //   61: invokestatic delay : (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   64: aload_3
    //   65: if_acmpne -> 74
    //   68: aload_3
    //   69: areturn
    //   70: aload_1
    //   71: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   74: aload_0
    //   75: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   78: astore_1
    //   79: aload_0
    //   80: getfield $copiedPassword : Ljava/lang/String;
    //   83: astore_2
    //   84: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   87: pop
    //   88: aload_1
    //   89: invokestatic access$getPasswordClipboard$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lcom/aibrowser/desktop/DesktopPasswordClipboard;
    //   92: aload_2
    //   93: invokeinterface clearIfMatching : (Ljava/lang/String;)V
    //   98: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   101: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   104: pop
    //   105: goto -> 121
    //   108: astore_1
    //   109: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   112: pop
    //   113: aload_1
    //   114: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   117: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   120: pop
    //   121: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   124: areturn
    //   125: new java/lang/IllegalStateException
    //   128: dup
    //   129: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   131: invokespecial <init> : (Ljava/lang/String;)V
    //   134: athrow
    // Exception table:
    //   from	to	target	type
    //   84	105	108	java/lang/Throwable
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    Object object;
    (object = new Object(DesktopBrowserController.this, this.$copiedPassword, paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)object;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$copyPassword$2$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */