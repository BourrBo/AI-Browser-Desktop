package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@DebugMetadata(f = "AI", l = {591}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$close$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$close$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2BrowserSession$close$1(Continuation<? super WebView2BrowserSession$close$1> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    WebView2CommandTransport webView2CommandTransport;
    String str1;
    String str2;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = new JsonObjectBuilder();
        str2 = WebView2BrowserSession.access$getSessionId$p(WebView2BrowserSession.this);
        str1 = "destroy-session";
        webView2CommandTransport = WebView2BrowserSession.access$getTransport$p(WebView2BrowserSession.this);
        this.label = 1;
        return (webView2CommandTransport.request(str1, str2, paramObject.build(), (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$close$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$close$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */