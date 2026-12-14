package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonObject;

@DebugMetadata(f = "AI", l = {628}, nl = {628}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueResult$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$enqueueResult$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Function1 L$1$5f790d9c;
  
  private Function1 L$2$5f790d9c;
  
  private int label;
  
  WebView2BrowserSession$enqueueResult$2(WebView2BrowserSession paramWebView2BrowserSession, Function1<? super JsonObject, ? extends T> paramFunction11, String paramString, JsonObject paramJsonObject, Continuation<? super WebView2BrowserSession$enqueueResult$2> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object1;
    Function1<JsonObject, T> function1;
    String str;
    JsonObject jsonObject;
    Function1<Result<? extends T>, Unit> function11;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = WebView2BrowserSession.this;
        function1 = this.$transform;
        str = this.$type;
        jsonObject = this.$payload;
        function11 = this.$completion;
        try {
          paramObject = paramObject;
          function1 = function1;
          this.L$0 = SpillingKt.nullOutSpilledVariable(paramObject);
          this.L$1$5f790d9c = function1;
          this.L$2$5f790d9c = function11;
          this.label = 1;
          if (WebView2BrowserSession.access$getTransport$p((WebView2BrowserSession)paramObject).request(str, WebView2BrowserSession.access$getSessionId$p((WebView2BrowserSession)paramObject), jsonObject, (Continuation<? super JsonObject>)this) == object2)
            return object2; 
          paramObject = Result.constructor-impl(function1.invoke(WebView2BrowserSession.access$getTransport$p((WebView2BrowserSession)paramObject).request(str, WebView2BrowserSession.access$getSessionId$p((WebView2BrowserSession)paramObject), jsonObject, (Continuation<? super JsonObject>)this)));
        } catch (Throwable throwable) {
          object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        function11.invoke(Result.box-impl(object1));
        return Unit.INSTANCE;
      case 1:
        function11 = this.L$2$5f790d9c;
        function1 = this.L$1$5f790d9c;
        (WebView2BrowserSession)this.L$0;
        ResultKt.throwOnFailure(object1);
        object1 = Result.constructor-impl(function1.invoke(object1));
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$enqueueResult$2(WebView2BrowserSession.this, this.$transform, this.$type, this.$payload, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$enqueueResult$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */