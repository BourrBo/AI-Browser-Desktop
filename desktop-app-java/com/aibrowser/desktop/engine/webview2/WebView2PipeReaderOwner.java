package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\030\002\n\000\b\001\030\0002\0020\001B\031\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005¢\006\004\b\006\020\007R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\000¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PipeReaderOwner;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "getDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2PipeReaderOwner {
  private final CoroutineScope scope;
  
  private final CoroutineDispatcher dispatcher;
  
  private WebView2PipeReaderOwner(CoroutineScope paramCoroutineScope, CoroutineDispatcher paramCoroutineDispatcher) {
    this.scope = paramCoroutineScope;
    this.dispatcher = paramCoroutineDispatcher;
  }
  
  public final CoroutineScope getScope() {
    return this.scope;
  }
  
  public final CoroutineDispatcher getDispatcher() {
    return this.dispatcher;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PipeReaderOwner.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */