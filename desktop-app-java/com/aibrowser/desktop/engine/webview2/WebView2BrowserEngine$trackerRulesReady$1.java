package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.security.DesktopTrackerBlocker;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@DebugMetadata(f = "AI", l = {39}, nl = {44}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$trackerRulesReady$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2BrowserEngine$trackerRulesReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2BrowserEngine$trackerRulesReady$1(Continuation<? super WebView2BrowserEngine$trackerRulesReady$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object1;
    WebView2CommandTransport webView2CommandTransport;
    String str;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        object1 = paramObject = new JsonObjectBuilder();
        str = "update-tracker-rules";
        webView2CommandTransport = WebView2BrowserEngine.access$getTransport$p(WebView2BrowserEngine.this);
        JsonElementBuildersKt.put((JsonObjectBuilder)object1, "rules", DesktopTrackerBlocker.Companion.bundled().rendererRulesJson());
        this.label = 1;
        return (webView2CommandTransport.request(str, null, paramObject.build(), (Continuation<? super JsonObject>)this) == object2) ? object2 : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserEngine$trackerRulesReady$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$trackerRulesReady$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */