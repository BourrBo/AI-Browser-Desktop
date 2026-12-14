package com.aibrowser.desktop.engine.webview2;

import java.nio.file.Path;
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

@DebugMetadata(f = "AI", l = {642}, nl = {642}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueArtifact$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$enqueueArtifact$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Function1 L$1$5f790d9c;
  
  private int label;
  
  WebView2BrowserSession$enqueueArtifact$2(WebView2BrowserSession paramWebView2BrowserSession, String paramString1, String paramString2, Path paramPath, Continuation<? super WebView2BrowserSession$enqueueArtifact$2> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object1;
    String str1;
    String str2;
    Path path;
    Function1<Result<? extends Path>, Unit> function1;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = WebView2BrowserSession.this;
        str1 = this.$type;
        str2 = this.$extension;
        path = this.$destination;
        function1 = this.$completion;
        try {
          this.L$0 = SpillingKt.nullOutSpilledVariable(paramObject);
          this.L$1$5f790d9c = function1;
          this.label = 1;
          if (WebView2BrowserSession.access$transferArtifact((WebView2BrowserSession)(paramObject = paramObject), str1, str2, path, (Continuation)this) == object2)
            return object2; 
          paramObject = Result.constructor-impl(WebView2BrowserSession.access$transferArtifact((WebView2BrowserSession)(paramObject = paramObject), str1, str2, path, (Continuation)this));
        } catch (Throwable throwable) {
          object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        function1.invoke(Result.box-impl(object1));
        return Unit.INSTANCE;
      case 1:
        function1 = this.L$1$5f790d9c;
        (WebView2BrowserSession)this.L$0;
        ResultKt.throwOnFailure(object1);
        object1 = Result.constructor-impl(object1);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$enqueueArtifact$2(WebView2BrowserSession.this, this.$type, this.$extension, this.$destination, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$enqueueArtifact$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */