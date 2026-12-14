package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopRendererFailure;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\016\n\002\b\004\b`\030\0002\0020\001J(\020\n\032\0020\0132\006\020\f\032\0020\r2\b\020\016\032\004\030\0010\r2\006\020\017\032\0020\013H¦@¢\006\002\020\020R\030\020\002\032\b\022\004\022\0020\0040\003X¦\004¢\006\006\032\004\b\005\020\006R\032\020\007\032\b\022\004\022\0020\b0\0038VX\004¢\006\006\032\004\b\t\020\006¨\006\021À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "", "events", "Lkotlinx/coroutines/flow/Flow;", "Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "failures", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "getFailures", "request", "Lkotlinx/serialization/json/JsonObject;", "type", "", "sessionId", "payload", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public interface WebView2CommandTransport {
  Flow<ProtocolEnvelope> getEvents();
  
  default Flow<DesktopRendererFailure> getFailures() {
    return FlowKt.emptyFlow();
  }
  
  Object request(String paramString1, String paramString2, JsonObject paramJsonObject, Continuation<? super JsonObject> paramContinuation);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2CommandTransport.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */