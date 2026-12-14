package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {147, 148, 149}, nl = {148, 149, -1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$closeForRecovery$3", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\004\030\0010\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserEngine$closeForRecovery$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2BrowserEngine$closeForRecovery$3(Continuation<? super WebView2BrowserEngine$closeForRecovery$3> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_2
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 175, 0 -> 40, 1 -> 71, 2 -> 102, 3 -> 164
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: aload_0
    //   45: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   48: invokestatic access$getFailureWorker$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Job;
    //   51: aload_0
    //   52: checkcast kotlin/coroutines/Continuation
    //   55: aload_0
    //   56: iconst_1
    //   57: putfield label : I
    //   60: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   65: aload_2
    //   66: if_acmpne -> 75
    //   69: aload_2
    //   70: areturn
    //   71: aload_1
    //   72: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   75: aload_0
    //   76: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   79: invokestatic access$getTrackerRulesReady$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Deferred;
    //   82: aload_0
    //   83: checkcast kotlin/coroutines/Continuation
    //   86: aload_0
    //   87: iconst_2
    //   88: putfield label : I
    //   91: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   96: aload_2
    //   97: if_acmpne -> 106
    //   100: aload_2
    //   101: areturn
    //   102: aload_1
    //   103: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   106: aload_0
    //   107: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
    //   110: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
    //   113: dup
    //   114: ifnull -> 172
    //   117: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
    //   122: dup
    //   123: ifnull -> 172
    //   126: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
    //   129: checkcast kotlin/coroutines/CoroutineContext$Key
    //   132: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    //   137: checkcast kotlinx/coroutines/Job
    //   140: dup
    //   141: ifnull -> 172
    //   144: aload_0
    //   145: checkcast kotlin/coroutines/Continuation
    //   148: aload_0
    //   149: iconst_3
    //   150: putfield label : I
    //   153: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   158: aload_2
    //   159: if_acmpne -> 168
    //   162: aload_2
    //   163: areturn
    //   164: aload_1
    //   165: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   168: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   171: areturn
    //   172: pop
    //   173: aconst_null
    //   174: areturn
    //   175: new java/lang/IllegalStateException
    //   178: dup
    //   179: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   181: invokespecial <init> : (Ljava/lang/String;)V
    //   184: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserEngine$closeForRecovery$3((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$closeForRecovery$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */