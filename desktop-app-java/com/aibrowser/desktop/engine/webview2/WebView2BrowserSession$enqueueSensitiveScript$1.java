package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableDeferred;

@DebugMetadata(f = "AI", l = {420}, nl = {420}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueSensitiveScript$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$enqueueSensitiveScript$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private int label;
  
  WebView2BrowserSession$enqueueSensitiveScript$1(WebView2BrowserSession.SensitiveScriptOperation paramSensitiveScriptOperation, Continuation<? super WebView2BrowserSession$enqueueSensitiveScript$1> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<Boolean> paramObject) {
    WebView2BrowserSession.SensitiveScriptOperation sensitiveScriptOperation;
    CompletableDeferred<Boolean> completableDeferred;
    Object<Boolean> object;
    Object object1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = (Object<Boolean>)WebView2BrowserSession.this;
        sensitiveScriptOperation = this.$operation;
        try {
          this.L$0 = SpillingKt.nullOutSpilledVariable(object);
          this.label = 1;
          if (WebView2BrowserSession.access$performSensitiveScript((WebView2BrowserSession)(object = paramObject), sensitiveScriptOperation, (Continuation)this) == object1)
            return object1; 
          object = (Object<Boolean>)Result.constructor-impl(Boxing.boxBoolean(((Boolean)WebView2BrowserSession.access$performSensitiveScript((WebView2BrowserSession)(object = paramObject), sensitiveScriptOperation, (Continuation)this)).booleanValue()));
        } catch (Throwable throwable) {
          object = (Object<Boolean>)Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        paramObject = (Object<Boolean>)(paramObject = object);
        completableDeferred = this.$operation.getCompletion();
        object = (Object<Boolean>)this.$operation.getCompletion();
        if (Result.exceptionOrNull-impl(paramObject) == null) {
          Result.exceptionOrNull-impl(paramObject);
          boolean bool = ((Boolean)paramObject).booleanValue();
          completableDeferred.complete(Boxing.boxBoolean(bool));
        } else {
          object.completeExceptionally((Throwable)paramObject);
        } 
        return Unit.INSTANCE;
      case 1:
        (WebView2BrowserSession)this.L$0;
        ResultKt.throwOnFailure(paramObject);
        object = (Object<Boolean>)Result.constructor-impl(Boxing.boxBoolean(((Boolean)paramObject).booleanValue()));
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$enqueueSensitiveScript$1(this.$operation, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$enqueueSensitiveScript$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */