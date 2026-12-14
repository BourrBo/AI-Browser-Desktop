package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.win32.StdCallLibrary;

public interface WebView2PrivacyMessages extends StdCallLibrary {
  int RegisterWindowMessage(String paramString);
  
  boolean ShowWindowAsync(WinDef.HWND paramHWND, int paramInt);
  
  Pointer SendMessageTimeout(WinDef.HWND paramHWND, int paramInt1, long paramLong1, long paramLong2, int paramInt2, int paramInt3, LongByReference paramLongByReference);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PrivacyMessages.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */