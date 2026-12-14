package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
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
import kotlinx.coroutines.CompletableDeferred;

@DebugMetadata(f = "AI", l = {550}, nl = {550}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private int label;
  
  WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1(CompletableDeferred<DesktopSensitiveTarget> paramCompletableDeferred, WebView2BrowserSession.SensitiveTargetAdmission paramSensitiveTargetAdmission, Continuation<? super WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<DesktopSensitiveTarget> paramObject) {
    WebView2BrowserSession.SensitiveTargetAdmission sensitiveTargetAdmission;
    CompletableDeferred<DesktopSensitiveTarget> completableDeferred;
    Object<DesktopSensitiveTarget> object;
    Object object1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = (Object<DesktopSensitiveTarget>)WebView2BrowserSession.this;
        sensitiveTargetAdmission = this.$admission;
        try {
          this.L$0 = SpillingKt.nullOutSpilledVariable(object);
          this.label = 1;
          if (WebView2BrowserSession.access$requestSensitiveTarget((WebView2BrowserSession)(object = paramObject), sensitiveTargetAdmission, (Continuation)this) == object1)
            return object1; 
          object = (Object<DesktopSensitiveTarget>)Result.constructor-impl(WebView2BrowserSession.access$requestSensitiveTarget((WebView2BrowserSession)(object = paramObject), sensitiveTargetAdmission, (Continuation)this));
        } catch (Throwable throwable) {
          object = (Object<DesktopSensitiveTarget>)Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        paramObject = (Object<DesktopSensitiveTarget>)(paramObject = object);
        completableDeferred = this.$completion;
        object = (Object<DesktopSensitiveTarget>)this.$completion;
        if (Result.exceptionOrNull-impl(paramObject) == null) {
          Result.exceptionOrNull-impl(paramObject);
          DesktopSensitiveTarget desktopSensitiveTarget = (DesktopSensitiveTarget)paramObject;
          completableDeferred.complete(desktopSensitiveTarget);
        } else {
          object.completeExceptionally((Throwable)paramObject);
        } 
        return Unit.INSTANCE;
      case 1:
        (WebView2BrowserSession)this.L$0;
        ResultKt.throwOnFailure(paramObject);
        object = (Object<DesktopSensitiveTarget>)Result.constructor-impl(paramObject);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1(this.$completion, this.$admission, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */