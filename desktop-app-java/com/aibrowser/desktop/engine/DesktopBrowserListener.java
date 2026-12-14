package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\020\000\n\000\n\002\020\002\n\000\n\002\020\016\n\000\n\002\020\013\n\002\b\022\n\002\020\007\n\002\b\002\n\002\030\002\n\000\n\002\020\003\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\005\bf\030\0002\0020\001J\030\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\007H&J\030\020\b\032\0020\0032\006\020\004\032\0020\0052\006\020\t\032\0020\007H&J\030\020\n\032\0020\0032\006\020\004\032\0020\0052\006\020\013\032\0020\007H&J\030\020\f\032\0020\0032\006\020\004\032\0020\0052\006\020\r\032\0020\007H&J\020\020\016\032\0020\0032\006\020\004\032\0020\005H\026J \020\017\032\0020\0032\006\020\004\032\0020\0052\006\020\020\032\0020\0052\006\020\021\032\0020\005H&J\030\020\022\032\0020\0032\006\020\004\032\0020\0052\006\020\020\032\0020\005H&J\030\020\023\032\0020\0032\006\020\004\032\0020\0052\006\020\024\032\0020\005H&J0\020\025\032\0020\0032\006\020\004\032\0020\0052\006\020\026\032\0020\0072\006\020\027\032\0020\0072\006\020\030\032\0020\0072\006\020\031\032\0020\032H&J\030\020\033\032\0020\0032\006\020\004\032\0020\0052\006\020\034\032\0020\035H&J\030\020\036\032\0020\0032\006\020\004\032\0020\0052\006\020\034\032\0020\037H\026J\030\020 \032\0020\0032\006\020!\032\0020\0052\006\020\"\032\0020#H&J\030\020$\032\0020\0032\006\020\004\032\0020\0052\006\020%\032\0020&H&J\030\020'\032\0020\0032\006\020\004\032\0020\0052\006\020(\032\0020\005H&J\020\020)\032\0020\0032\006\020\004\032\0020\005H&J\030\020*\032\0020\0032\006\020\004\032\0020\0052\006\020\020\032\0020\005H&¨\006+À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "", "onWebContentFocusChanged", "", "sessionId", "", "focused", "", "onPointerLockChanged", "locked", "onGameInputError", "supported", "onFullscreenChanged", "fullscreen", "onBrowserFullscreenToggleRequested", "onMainDocumentMetadata", "url", "mimeType", "onAddressChanged", "onTitleChanged", "title", "onLoadingChanged", "loading", "canGoBack", "canGoForward", "progress", "", "onRendererFailure", "failure", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "onRendererCommandFailure", "", "onPopupRequested", "openerSessionId", "popup", "Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "onDownloadChanged", "download", "Lcom/aibrowser/desktop/engine/DesktopDownloadEvent;", "onDownloadBlocked", "fileName", "onTrackerBlocked", "onNavigationBlocked", "AI Browser:desktop-app"})
public interface DesktopBrowserListener {
  void onWebContentFocusChanged(String paramString, boolean paramBoolean);
  
  void onPointerLockChanged(String paramString, boolean paramBoolean);
  
  void onGameInputError(String paramString, boolean paramBoolean);
  
  void onFullscreenChanged(String paramString, boolean paramBoolean);
  
  default void onBrowserFullscreenToggleRequested(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
  }
  
  void onMainDocumentMetadata(String paramString1, String paramString2, String paramString3);
  
  void onAddressChanged(String paramString1, String paramString2);
  
  void onTitleChanged(String paramString1, String paramString2);
  
  void onLoadingChanged(String paramString, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, float paramFloat);
  
  void onRendererFailure(String paramString, DesktopRendererFailure paramDesktopRendererFailure);
  
  default void onRendererCommandFailure(String paramString, Throwable paramThrowable) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    Intrinsics.checkNotNullParameter(paramThrowable, "failure");
  }
  
  void onPopupRequested(String paramString, DesktopPopupRequest paramDesktopPopupRequest);
  
  void onDownloadChanged(String paramString, DesktopDownloadEvent paramDesktopDownloadEvent);
  
  void onDownloadBlocked(String paramString1, String paramString2);
  
  void onTrackerBlocked(String paramString);
  
  void onNavigationBlocked(String paramString1, String paramString2);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopBrowserListener.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */