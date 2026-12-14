package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ChannelIterator;

@DebugMetadata(f = "AI", l = {151, 152, 154}, nl = {152, 153, 155}, i = {2}, s = {"L$1"}, n = {"operation"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$commandWorker$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserSession$commandWorker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private ChannelIterator L$0$5f790d9c;
  
  private Object L$1;
  
  private int label;
  
  WebView2BrowserSession$commandWorker$1(WebView2BrowserSession paramWebView2BrowserSession, Continuation<? super WebView2BrowserSession$commandWorker$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_3
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 228, 0 -> 40, 1 -> 68, 2 -> 117, 3 -> 180
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: aload_0
    //   45: getfield $dependencies : Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;
    //   48: invokevirtual getBeforeCommands : ()Lkotlin/jvm/functions/Function1;
    //   51: aload_0
    //   52: dup
    //   53: iconst_1
    //   54: putfield label : I
    //   57: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: aload_3
    //   63: if_acmpne -> 72
    //   66: aload_3
    //   67: areturn
    //   68: aload_1
    //   69: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   72: aload_0
    //   73: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   76: invokestatic access$getOperations$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lkotlinx/coroutines/channels/Channel;
    //   79: invokeinterface iterator : ()Lkotlinx/coroutines/channels/ChannelIterator;
    //   84: astore_2
    //   85: aload_2
    //   86: aload_0
    //   87: checkcast kotlin/coroutines/Continuation
    //   90: aload_0
    //   91: aload_2
    //   92: putfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
    //   95: aload_0
    //   96: aconst_null
    //   97: putfield L$1 : Ljava/lang/Object;
    //   100: aload_0
    //   101: iconst_2
    //   102: putfield label : I
    //   105: invokeinterface hasNext : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   110: dup
    //   111: aload_3
    //   112: if_acmpne -> 130
    //   115: aload_3
    //   116: areturn
    //   117: aload_0
    //   118: getfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
    //   121: checkcast kotlinx/coroutines/channels/ChannelIterator
    //   124: astore_2
    //   125: aload_1
    //   126: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   129: aload_1
    //   130: checkcast java/lang/Boolean
    //   133: invokevirtual booleanValue : ()Z
    //   136: ifeq -> 224
    //   139: aload_2
    //   140: invokeinterface next : ()Ljava/lang/Object;
    //   145: checkcast kotlin/jvm/functions/Function1
    //   148: astore_1
    //   149: aload_1
    //   150: aload_0
    //   151: dup
    //   152: aload_2
    //   153: putfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
    //   156: aload_0
    //   157: aload_1
    //   158: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   161: putfield L$1 : Ljava/lang/Object;
    //   164: aload_0
    //   165: iconst_3
    //   166: putfield label : I
    //   169: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   174: aload_3
    //   175: if_acmpne -> 200
    //   178: aload_3
    //   179: areturn
    //   180: aload_0
    //   181: getfield L$1 : Ljava/lang/Object;
    //   184: checkcast kotlin/jvm/functions/Function1
    //   187: pop
    //   188: aload_0
    //   189: getfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
    //   192: checkcast kotlinx/coroutines/channels/ChannelIterator
    //   195: astore_2
    //   196: aload_1
    //   197: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   200: goto -> 85
    //   203: dup
    //   204: astore_1
    //   205: athrow
    //   206: astore_1
    //   207: aload_0
    //   208: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   211: invokestatic access$getOnCommandFailure$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lkotlin/jvm/functions/Function1;
    //   214: aload_1
    //   215: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   220: pop
    //   221: goto -> 85
    //   224: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   227: areturn
    //   228: new java/lang/IllegalStateException
    //   231: dup
    //   232: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   234: invokespecial <init> : (Ljava/lang/String;)V
    //   237: athrow
    // Exception table:
    //   from	to	target	type
    //   149	174	203	java/util/concurrent/CancellationException
    //   149	174	206	java/lang/Exception
    //   196	200	203	java/util/concurrent/CancellationException
    //   196	200	206	java/lang/Exception
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$commandWorker$1(WebView2BrowserSession.this, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$commandWorker$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */