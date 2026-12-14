package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\bà\001\030\0002\0020\001J\026\020\002\032\0020\0032\006\020\004\032\0020\005H¦@¢\006\002\020\006¨\006\007À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;", "", "connect", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "pipeName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public interface RendererPipeConnector {
  Object connect(String paramString, Continuation<? super RendererDuplex> paramContinuation);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererPipeConnector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */