package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.webview2.protocol.MessageKind;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonObject;

@DebugMetadata(f = "AI", l = {112}, nl = {119}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport$request$2$3$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class WebView2PipeTransport$request$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  WebView2PipeTransport$request$2$3$1(WebView2PipeTransport paramWebView2PipeTransport, String paramString1, String paramString2, String paramString3, Continuation<? super WebView2PipeTransport$request$2$3$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (WebView2PipeTransport.access$getEnvelopeWriter$p(this.$this_runCatching).write(MessageKind.CANCEL, this.$id, this.$sessionId, this.$type, new JsonObject(MapsKt.emptyMap()), (Continuation<? super Unit>)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2PipeTransport$request$2$3$1(this.$this_runCatching, this.$id, this.$sessionId, this.$type, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PipeTransport$request$2$3$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */