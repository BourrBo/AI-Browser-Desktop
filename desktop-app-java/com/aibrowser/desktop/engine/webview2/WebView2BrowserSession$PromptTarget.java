package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\r\b\002\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\006\020\b\032\0020\005¢\006\004\b\t\020\nR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\017\020\016R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\020\020\016R\021\020\b\032\0020\005¢\006\b\n\000\032\004\b\021\020\016¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;", "owner", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "generation", "", "revision", "nativeSessionId", "documentId", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;JJJJ)V", "getOwner", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "getGeneration", "()J", "getRevision", "getNativeSessionId", "getDocumentId", "AI Browser:desktop-app"})
final class PromptTarget implements DesktopSensitiveTarget {
  private final WebView2BrowserSession owner;
  
  private final long generation;
  
  private final long revision;
  
  private final long nativeSessionId;
  
  private final long documentId;
  
  public PromptTarget(WebView2BrowserSession paramWebView2BrowserSession, long paramLong1, long paramLong2, long paramLong3, long paramLong4) {
    this.owner = paramWebView2BrowserSession;
    this.generation = paramLong1;
    this.revision = paramLong2;
    this.nativeSessionId = paramLong3;
    this.documentId = paramLong4;
  }
  
  public final WebView2BrowserSession getOwner() {
    return this.owner;
  }
  
  public final long getGeneration() {
    return this.generation;
  }
  
  public final long getRevision() {
    return this.revision;
  }
  
  public final long getNativeSessionId() {
    return this.nativeSessionId;
  }
  
  public final long getDocumentId() {
    return this.documentId;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$PromptTarget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */