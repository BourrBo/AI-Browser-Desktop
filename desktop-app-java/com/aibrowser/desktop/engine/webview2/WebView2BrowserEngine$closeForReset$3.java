package com.aibrowser.desktop.engine.webview2;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {165, 166, 167, 168}, nl = {203, 167, 168, 169}, i = {0, 0, 0}, s = {"L$0", "L$2", "L$3"}, n = {"$this$forEach$iv", "element$iv", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$closeForReset$3", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserEngine$closeForReset$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private Object L$2;
  
  private Object L$3;
  
  private int label;
  
  WebView2BrowserEngine$closeForReset$3(WebView2BrowserEngine paramWebView2BrowserEngine, Continuation<? super WebView2BrowserEngine$closeForReset$3> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #5
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 328, 0 -> 44, 1 -> 133, 2 -> 218, 3 -> 251, 4 -> 315
    //   44: aload_1
    //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   48: aload_0
    //   49: getfield $snapshot : Ljava/util/List;
    //   52: checkcast java/lang/Iterable
    //   55: dup
    //   56: astore_2
    //   57: invokeinterface iterator : ()Ljava/util/Iterator;
    //   62: astore_3
    //   63: aload_3
    //   64: invokeinterface hasNext : ()Z
    //   69: ifeq -> 169
    //   72: aload_3
    //   73: invokeinterface next : ()Ljava/lang/Object;
    //   78: dup
    //   79: astore_1
    //   80: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   83: dup
    //   84: astore #4
    //   86: aload_0
    //   87: dup
    //   88: aload_2
    //   89: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   92: putfield L$0 : Ljava/lang/Object;
    //   95: aload_0
    //   96: aload_3
    //   97: putfield L$1 : Ljava/lang/Object;
    //   100: aload_0
    //   101: aload_1
    //   102: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   105: putfield L$2 : Ljava/lang/Object;
    //   108: aload_0
    //   109: aload #4
    //   111: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   114: putfield L$3 : Ljava/lang/Object;
    //   117: aload_0
    //   118: iconst_1
    //   119: putfield label : I
    //   122: invokevirtual awaitClosed$72b156b5 : (Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    //   125: aload #5
    //   127: if_acmpne -> 166
    //   130: aload #5
    //   132: areturn
    //   133: aload_0
    //   134: getfield L$3 : Ljava/lang/Object;
    //   137: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   140: pop
    //   141: aload_0
    //   142: getfield L$2 : Ljava/lang/Object;
    //   145: pop
    //   146: aload_0
    //   147: getfield L$1 : Ljava/lang/Object;
    //   150: checkcast java/util/Iterator
    //   153: astore_3
    //   154: aload_0
    //   155: getfield L$0 : Ljava/lang/Object;
    //   158: checkcast java/lang/Iterable
    //   161: astore_2
    //   162: aload_1
    //   163: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   166: goto -> 63
    //   169: aload_0
    //   170: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   173: invokestatic access$getFailureWorker$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Job;
    //   176: aload_0
    //   177: checkcast kotlin/coroutines/Continuation
    //   180: aload_0
    //   181: aconst_null
    //   182: putfield L$0 : Ljava/lang/Object;
    //   185: aload_0
    //   186: aconst_null
    //   187: putfield L$1 : Ljava/lang/Object;
    //   190: aload_0
    //   191: aconst_null
    //   192: putfield L$2 : Ljava/lang/Object;
    //   195: aload_0
    //   196: aconst_null
    //   197: putfield L$3 : Ljava/lang/Object;
    //   200: aload_0
    //   201: iconst_2
    //   202: putfield label : I
    //   205: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   210: aload #5
    //   212: if_acmpne -> 222
    //   215: aload #5
    //   217: areturn
    //   218: aload_1
    //   219: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   222: aload_0
    //   223: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   226: invokestatic access$getTrackerRulesReady$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Deferred;
    //   229: aload_0
    //   230: checkcast kotlin/coroutines/Continuation
    //   233: aload_0
    //   234: iconst_3
    //   235: putfield label : I
    //   238: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   243: aload #5
    //   245: if_acmpne -> 255
    //   248: aload #5
    //   250: areturn
    //   251: aload_1
    //   252: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   255: aload_0
    //   256: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   259: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
    //   262: dup
    //   263: ifnull -> 322
    //   266: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
    //   271: dup
    //   272: ifnull -> 322
    //   275: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
    //   278: checkcast kotlin/coroutines/CoroutineContext$Key
    //   281: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    //   286: checkcast kotlinx/coroutines/Job
    //   289: dup
    //   290: ifnull -> 322
    //   293: aload_0
    //   294: checkcast kotlin/coroutines/Continuation
    //   297: aload_0
    //   298: iconst_4
    //   299: putfield label : I
    //   302: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   307: aload #5
    //   309: if_acmpne -> 319
    //   312: aload #5
    //   314: areturn
    //   315: aload_1
    //   316: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   319: goto -> 323
    //   322: pop
    //   323: iconst_1
    //   324: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   327: areturn
    //   328: new java/lang/IllegalStateException
    //   331: dup
    //   332: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   334: invokespecial <init> : (Ljava/lang/String;)V
    //   337: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserEngine$closeForReset$3(WebView2BrowserEngine.this, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$closeForReset$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */