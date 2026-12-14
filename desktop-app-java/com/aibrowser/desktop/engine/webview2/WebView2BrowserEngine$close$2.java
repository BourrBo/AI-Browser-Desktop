package com.aibrowser.desktop.engine.webview2;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {130}, nl = {203}, i = {0, 0, 0}, s = {"L$0", "L$2", "L$3"}, n = {"$this$forEach$iv", "element$iv", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$close$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserEngine$close$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private Object L$2;
  
  private Object L$3;
  
  private int label;
  
  WebView2BrowserEngine$close$2(WebView2BrowserEngine paramWebView2BrowserEngine, Continuation<? super WebView2BrowserEngine$close$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #5
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 234, 0 -> 32, 1 -> 121
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: getfield $snapshot : Ljava/util/List;
    //   40: checkcast java/lang/Iterable
    //   43: dup
    //   44: astore_2
    //   45: invokeinterface iterator : ()Ljava/util/Iterator;
    //   50: astore_3
    //   51: aload_3
    //   52: invokeinterface hasNext : ()Z
    //   57: ifeq -> 157
    //   60: aload_3
    //   61: invokeinterface next : ()Ljava/lang/Object;
    //   66: dup
    //   67: astore_1
    //   68: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   71: dup
    //   72: astore #4
    //   74: aload_0
    //   75: dup
    //   76: aload_2
    //   77: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   80: putfield L$0 : Ljava/lang/Object;
    //   83: aload_0
    //   84: aload_3
    //   85: putfield L$1 : Ljava/lang/Object;
    //   88: aload_0
    //   89: aload_1
    //   90: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   93: putfield L$2 : Ljava/lang/Object;
    //   96: aload_0
    //   97: aload #4
    //   99: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   102: putfield L$3 : Ljava/lang/Object;
    //   105: aload_0
    //   106: iconst_1
    //   107: putfield label : I
    //   110: invokevirtual awaitClosed$72b156b5 : (Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    //   113: aload #5
    //   115: if_acmpne -> 154
    //   118: aload #5
    //   120: areturn
    //   121: aload_0
    //   122: getfield L$3 : Ljava/lang/Object;
    //   125: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   128: pop
    //   129: aload_0
    //   130: getfield L$2 : Ljava/lang/Object;
    //   133: pop
    //   134: aload_0
    //   135: getfield L$1 : Ljava/lang/Object;
    //   138: checkcast java/util/Iterator
    //   141: astore_3
    //   142: aload_0
    //   143: getfield L$0 : Ljava/lang/Object;
    //   146: checkcast java/lang/Iterable
    //   149: astore_2
    //   150: aload_1
    //   151: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   154: goto -> 51
    //   157: aload_0
    //   158: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   161: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   164: dup
    //   165: astore_1
    //   166: instanceof java/lang/AutoCloseable
    //   169: ifeq -> 179
    //   172: aload_1
    //   173: checkcast java/lang/AutoCloseable
    //   176: goto -> 180
    //   179: aconst_null
    //   180: dup
    //   181: ifnull -> 192
    //   184: invokeinterface close : ()V
    //   189: goto -> 193
    //   192: pop
    //   193: aload_0
    //   194: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   197: invokestatic access$getHost$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Ljava/lang/AutoCloseable;
    //   200: invokeinterface close : ()V
    //   205: aload_0
    //   206: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   209: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
    //   212: dup
    //   213: ifnull -> 229
    //   216: aconst_null
    //   217: iconst_1
    //   218: istore_1
    //   219: astore_1
    //   220: dup
    //   221: astore_1
    //   222: aconst_null
    //   223: invokestatic cancel : (Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;)V
    //   226: goto -> 230
    //   229: pop
    //   230: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   233: areturn
    //   234: new java/lang/IllegalStateException
    //   237: dup
    //   238: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   240: invokespecial <init> : (Ljava/lang/String;)V
    //   243: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserEngine$close$2(WebView2BrowserEngine.this, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$close$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */