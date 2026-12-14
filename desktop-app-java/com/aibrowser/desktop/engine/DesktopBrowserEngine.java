package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\002\n\000\bf\030\0002\0060\001j\002`\002J0\020\003\032\0020\0042\006\020\005\032\0020\0062\006\020\007\032\0020\0062\006\020\b\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\rH&J0\020\016\032\0020\0042\006\020\005\032\0020\0062\006\020\017\032\0020\0202\006\020\b\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\rH&J\b\020\021\032\0020\022H&¨\006\023À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "createSession", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "sessionId", "", "initialUrl", "private", "", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "adoptPopup", "popup", "Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "clearCookies", "", "AI Browser:desktop-app"})
public interface DesktopBrowserEngine extends AutoCloseable {
  DesktopBrowserSession createSession(String paramString1, String paramString2, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener);
  
  DesktopBrowserSession adoptPopup(String paramString, DesktopPopupRequest paramDesktopPopupRequest, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener);
  
  void clearCookies();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopBrowserEngine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */