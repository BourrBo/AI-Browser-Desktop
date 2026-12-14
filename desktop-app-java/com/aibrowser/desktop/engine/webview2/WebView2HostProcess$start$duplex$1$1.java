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
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(f = "AI", l = {80}, nl = {95}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2HostProcess$start$duplex$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2HostProcess$start$duplex$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object> {
  private int label;
  
  WebView2HostProcess$start$duplex$1$1(WebView2HostProcess paramWebView2HostProcess, LaunchedRenderer paramLaunchedRenderer, byte[] paramArrayOfbyte, Continuation<? super WebView2HostProcess$start$duplex$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (TimeoutKt.withTimeout(WebView2HostProcess.access$getStartupTimeoutMillis$p(this.$this_runCatching), new Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object>(this.$this_runCatching, this.$launched, this.$credential, null) {
              private int label;
              
              public final Object invokeSuspend(Object param1Object) {
                // Byte code:
                //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
                //   3: astore_2
                //   4: aload_0
                //   5: getfield label : I
                //   8: tableswitch default -> 137, 0 -> 32, 1 -> 74
                //   32: aload_1
                //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                //   36: aload_0
                //   37: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                //   40: invokestatic access$getPipeConnector$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;
                //   43: aload_0
                //   44: getfield $launched : Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;
                //   47: invokevirtual getBootstrap : ()Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;
                //   50: invokevirtual getPipeName : ()Ljava/lang/String;
                //   53: aload_0
                //   54: checkcast kotlin/coroutines/Continuation
                //   57: aload_0
                //   58: iconst_1
                //   59: putfield label : I
                //   62: invokeinterface connect : (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                //   67: dup
                //   68: aload_2
                //   69: if_acmpne -> 79
                //   72: aload_2
                //   73: areturn
                //   74: aload_1
                //   75: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                //   78: aload_1
                //   79: checkcast com/aibrowser/desktop/engine/webview2/RendererDuplex
                //   82: astore_1
                //   83: getstatic com/aibrowser/desktop/engine/webview2/WebView2Authenticator.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;
                //   86: aload_1
                //   87: invokevirtual getInput : ()Ljava/io/InputStream;
                //   90: aload_1
                //   91: invokevirtual getOutput : ()Ljava/io/OutputStream;
                //   94: aload_0
                //   95: getfield $credential : [B
                //   98: dup
                //   99: astore_2
                //   100: invokestatic checkNotNull : (Ljava/lang/Object;)V
                //   103: aload_2
                //   104: aload_0
                //   105: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                //   108: invokestatic access$getHandshakeRequestId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lkotlin/jvm/functions/Function0;
                //   111: invokeinterface invoke : ()Ljava/lang/Object;
                //   116: checkcast java/lang/String
                //   119: aconst_null
                //   120: bipush #16
                //   122: invokestatic authenticate$default$538cbee1 : (Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;Ljava/io/InputStream;Ljava/io/OutputStream;[BLjava/lang/String;Lkotlinx/serialization/json/Json;I)V
                //   125: goto -> 135
                //   128: astore_2
                //   129: aload_1
                //   130: invokevirtual close : ()V
                //   133: aload_2
                //   134: athrow
                //   135: aload_1
                //   136: areturn
                //   137: new java/lang/IllegalStateException
                //   140: dup
                //   141: ldc 'call to 'resume' before 'invoke' with coroutine'
                //   143: invokespecial <init> : (Ljava/lang/String;)V
                //   146: athrow
                // Exception table:
                //   from	to	target	type
                //   83	125	128	finally
              }
              
              public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                return (Continuation)new Function2<>(this.$this_runCatching, this.$launched, this.$credential, (Continuation)param1Continuation);
              }
            }(Continuation)this) == object) ? object : TimeoutKt.withTimeout(WebView2HostProcess.access$getStartupTimeoutMillis$p(this.$this_runCatching), new Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object>(this.$this_runCatching, this.$launched, this.$credential, null) {
              private int label;
              
              public final Object invokeSuspend(Object param1Object) {
                // Byte code:
                //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
                //   3: astore_2
                //   4: aload_0
                //   5: getfield label : I
                //   8: tableswitch default -> 137, 0 -> 32, 1 -> 74
                //   32: aload_1
                //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                //   36: aload_0
                //   37: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                //   40: invokestatic access$getPipeConnector$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;
                //   43: aload_0
                //   44: getfield $launched : Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;
                //   47: invokevirtual getBootstrap : ()Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;
                //   50: invokevirtual getPipeName : ()Ljava/lang/String;
                //   53: aload_0
                //   54: checkcast kotlin/coroutines/Continuation
                //   57: aload_0
                //   58: iconst_1
                //   59: putfield label : I
                //   62: invokeinterface connect : (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                //   67: dup
                //   68: aload_2
                //   69: if_acmpne -> 79
                //   72: aload_2
                //   73: areturn
                //   74: aload_1
                //   75: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                //   78: aload_1
                //   79: checkcast com/aibrowser/desktop/engine/webview2/RendererDuplex
                //   82: astore_1
                //   83: getstatic com/aibrowser/desktop/engine/webview2/WebView2Authenticator.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;
                //   86: aload_1
                //   87: invokevirtual getInput : ()Ljava/io/InputStream;
                //   90: aload_1
                //   91: invokevirtual getOutput : ()Ljava/io/OutputStream;
                //   94: aload_0
                //   95: getfield $credential : [B
                //   98: dup
                //   99: astore_2
                //   100: invokestatic checkNotNull : (Ljava/lang/Object;)V
                //   103: aload_2
                //   104: aload_0
                //   105: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                //   108: invokestatic access$getHandshakeRequestId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lkotlin/jvm/functions/Function0;
                //   111: invokeinterface invoke : ()Ljava/lang/Object;
                //   116: checkcast java/lang/String
                //   119: aconst_null
                //   120: bipush #16
                //   122: invokestatic authenticate$default$538cbee1 : (Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;Ljava/io/InputStream;Ljava/io/OutputStream;[BLjava/lang/String;Lkotlinx/serialization/json/Json;I)V
                //   125: goto -> 135
                //   128: astore_2
                //   129: aload_1
                //   130: invokevirtual close : ()V
                //   133: aload_2
                //   134: athrow
                //   135: aload_1
                //   136: areturn
                //   137: new java/lang/IllegalStateException
                //   140: dup
                //   141: ldc 'call to 'resume' before 'invoke' with coroutine'
                //   143: invokespecial <init> : (Ljava/lang/String;)V
                //   146: athrow
                // Exception table:
                //   from	to	target	type
                //   83	125	128	finally
              }
              
              public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                return (Continuation)new Function2<>(this.$this_runCatching, this.$launched, this.$credential, (Continuation)param1Continuation);
              }
            }(Continuation)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2HostProcess$start$duplex$1$1(this.$this_runCatching, this.$launched, this.$credential, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2HostProcess$start$duplex$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */