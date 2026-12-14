package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\005\b`\030\0002\0020\001J \020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\007H&J\020\020\t\032\0020\0032\006\020\004\032\0020\005H&J\030\020\n\032\0020\0032\006\020\004\032\0020\0052\006\020\013\032\0020\003H&¨\006\fÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;", "", "valid", "", "identity", "Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;", "canvasHwnd", "", "helperPid", "hideAndMute", "mute", "muted", "AI Browser:desktop-app"})
public interface WebView2PrivacyNative {
  boolean valid(WebView2PopupIdentity paramWebView2PopupIdentity, long paramLong1, long paramLong2);
  
  boolean hideAndMute(WebView2PopupIdentity paramWebView2PopupIdentity);
  
  boolean mute(WebView2PopupIdentity paramWebView2PopupIdentity, boolean paramBoolean);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PrivacyNative.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */