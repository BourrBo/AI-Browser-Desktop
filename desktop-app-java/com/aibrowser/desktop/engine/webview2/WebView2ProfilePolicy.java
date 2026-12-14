package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\020\013\n\002\b\005\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\016\020\b\032\0020\0072\006\020\t\032\0020\005R\016\020\n\032\0020\005XT¢\006\002\n\000R\016\020\013\032\0020\005XT¢\006\002\n\000Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2ProfilePolicy;", "", "<init>", "()V", "wireMode", "", "privateSession", "", "requireKnown", "mode", "PERSISTENT_NORMAL", "ISOLATED_PRIVATE", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2ProfilePolicy {
  public static final WebView2ProfilePolicy INSTANCE = new WebView2ProfilePolicy();
  
  public static String wireMode(boolean paramBoolean) {
    return paramBoolean ? "isolated-private" : "persistent-normal";
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2ProfilePolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */