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
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@DebugMetadata(f = "AI", l = {109}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$clearCookies$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserEngine$clearCookies$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2BrowserEngine$clearCookies$2(Continuation<? super WebView2BrowserEngine$clearCookies$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    WebView2CommandTransport webView2CommandTransport;
    String str;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = new JsonObjectBuilder();
        str = "clear-cookies";
        webView2CommandTransport = WebView2BrowserEngine.access$getTransport$p(WebView2BrowserEngine.this);
        this.label = 1;
        return (webView2CommandTransport.request(str, null, paramObject.build(), (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserEngine$clearCookies$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$clearCookies$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */