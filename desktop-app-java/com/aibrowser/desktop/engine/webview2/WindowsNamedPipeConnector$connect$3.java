package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {20, 22}, nl = {21, 23}, i = {1}, s = {"L$0"}, n = {"commands"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector$connect$3", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "Lkotlinx/coroutines/CoroutineScope;"})
final class WindowsNamedPipeConnector$connect$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object> {
  private Object L$0;
  
  private int label;
  
  WindowsNamedPipeConnector$connect$3(String paramString, Continuation<? super WindowsNamedPipeConnector$connect$3> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_3
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 160, 0 -> 36, 1 -> 72, 2 -> 118
    //   36: aload_1
    //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   40: aload_0
    //   41: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;
    //   44: aload_0
    //   45: getfield $pipeName : Ljava/lang/String;
    //   48: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   53: aload_0
    //   54: checkcast kotlin/coroutines/Continuation
    //   57: aload_0
    //   58: iconst_1
    //   59: putfield label : I
    //   62: invokestatic access$connectOutput : (Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   65: dup
    //   66: aload_3
    //   67: if_acmpne -> 77
    //   70: aload_3
    //   71: areturn
    //   72: aload_1
    //   73: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   76: aload_1
    //   77: checkcast java/io/OutputStream
    //   80: astore_2
    //   81: aload_0
    //   82: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;
    //   85: aload_0
    //   86: getfield $pipeName : Ljava/lang/String;
    //   89: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   94: aload_0
    //   95: checkcast kotlin/coroutines/Continuation
    //   98: aload_0
    //   99: aload_2
    //   100: putfield L$0 : Ljava/lang/Object;
    //   103: aload_0
    //   104: iconst_2
    //   105: putfield label : I
    //   108: invokestatic access$connectInput : (Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   111: dup
    //   112: aload_3
    //   113: if_acmpne -> 131
    //   116: aload_3
    //   117: areturn
    //   118: aload_0
    //   119: getfield L$0 : Ljava/lang/Object;
    //   122: checkcast java/io/OutputStream
    //   125: astore_2
    //   126: aload_1
    //   127: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   130: aload_1
    //   131: checkcast java/io/InputStream
    //   134: astore_1
    //   135: new com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex
    //   138: dup
    //   139: aload_2
    //   140: aload_1
    //   141: invokespecial <init> : (Ljava/io/OutputStream;Ljava/io/InputStream;)V
    //   144: invokevirtual asDuplex : ()Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;
    //   147: astore_1
    //   148: goto -> 158
    //   151: astore_1
    //   152: aload_2
    //   153: invokevirtual close : ()V
    //   156: aload_1
    //   157: athrow
    //   158: aload_1
    //   159: areturn
    //   160: new java/lang/IllegalStateException
    //   163: dup
    //   164: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   166: invokespecial <init> : (Ljava/lang/String;)V
    //   169: athrow
    // Exception table:
    //   from	to	target	type
    //   81	111	151	java/util/concurrent/CancellationException
    //   126	148	151	java/util/concurrent/CancellationException
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WindowsNamedPipeConnector$connect$3(this.$pipeName, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsNamedPipeConnector$connect$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */