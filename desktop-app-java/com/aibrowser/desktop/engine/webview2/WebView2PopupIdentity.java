package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006J\t\020\n\032\0020\003HÆ\003J\t\020\013\032\0020\003HÆ\003J\035\020\f\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\003HÆ\001J\024\020\r\032\0020\0162\b\020\017\032\004\030\0010\001HÖ\004J\n\020\020\032\0020\021HÖ\004J\n\020\022\032\0020\023HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bÊ\001\f\b\025\022\b\b\026\022\004\b\003\020\002¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;", "", "hwnd", "", "processId", "<init>", "(JJ)V", "getHwnd", "()J", "getProcessId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2PopupIdentity {
  private final long hwnd;
  
  private final long processId;
  
  public WebView2PopupIdentity(long paramLong1, long paramLong2) {
    this.hwnd = paramLong1;
    this.processId = paramLong2;
  }
  
  public final long getHwnd() {
    return this.hwnd;
  }
  
  public final long getProcessId() {
    return this.processId;
  }
  
  public final String toString() {
    return "WebView2PopupIdentity(hwnd=" + this.hwnd + ", processId=" + this.processId + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Long.hashCode(this.hwnd)) * 31 + Long.hashCode(this.processId);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof WebView2PopupIdentity))
      return false; 
    paramObject = paramObject;
    return (this.hwnd != ((WebView2PopupIdentity)paramObject).hwnd) ? false : (!(this.processId != ((WebView2PopupIdentity)paramObject).processId));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PopupIdentity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */