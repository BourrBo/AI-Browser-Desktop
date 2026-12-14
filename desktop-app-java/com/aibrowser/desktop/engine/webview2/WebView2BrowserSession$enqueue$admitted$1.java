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

@DebugMetadata(f = "AI", l = {613}, nl = {614}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueue$admitted$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$enqueue$admitted$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2BrowserSession$enqueue$admitted$1(String paramString, JsonObject paramJsonObject, Continuation<? super WebView2BrowserSession$enqueue$admitted$1> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (!WebView2BrowserSession.access$getPrivacyRetired$p(WebView2BrowserSession.this) && WebView2BrowserSession.access$getTransport$p(WebView2BrowserSession.this).request(this.$type, WebView2BrowserSession.access$getSessionId$p(WebView2BrowserSession.this), this.$payload, (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$enqueue$admitted$1(this.$type, this.$payload, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$enqueue$admitted$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */