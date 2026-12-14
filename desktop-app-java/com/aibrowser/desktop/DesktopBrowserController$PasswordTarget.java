package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\017\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B+\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\013\020\023\032\004\030\0010\005HÆ\003J\013\020\024\032\004\030\0010\003HÆ\003J\t\020\025\032\0020\bHÆ\003J5\020\026\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\0052\n\b\002\020\006\032\004\030\0010\0032\b\b\002\020\007\032\0020\bHÆ\001J\024\020\027\032\0020\0302\b\020\031\032\004\030\0010\001HÖ\004J\n\020\032\032\0020\033HÖ\004J\n\020\034\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\r\020\016R\023\020\006\032\004\030\0010\003¢\006\b\n\000\032\004\b\017\020\fR\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\020\020\021¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordTarget;", "", "tabId", "", "session", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "origin", "revision", "", "<init>", "(Ljava/lang/String;Lcom/aibrowser/desktop/engine/DesktopBrowserSession;Ljava/lang/String;J)V", "getTabId", "()Ljava/lang/String;", "getSession", "()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "getOrigin", "getRevision", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
final class PasswordTarget {
  private final String tabId;
  
  private final DesktopBrowserSession session;
  
  private final String origin;
  
  private final long revision;
  
  public PasswordTarget(String paramString1, DesktopBrowserSession paramDesktopBrowserSession, String paramString2, long paramLong) {
    this.tabId = paramString1;
    this.session = paramDesktopBrowserSession;
    this.origin = paramString2;
    this.revision = paramLong;
  }
  
  public final String getTabId() {
    return this.tabId;
  }
  
  public final DesktopBrowserSession getSession() {
    return this.session;
  }
  
  public final String getOrigin() {
    return this.origin;
  }
  
  public final long getRevision() {
    return this.revision;
  }
  
  public final String toString() {
    return "PasswordTarget(tabId=" + this.tabId + ", session=" + this.session + ", origin=" + this.origin + ", revision=" + this.revision + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.tabId.hashCode()) * 31 + ((this.session == null) ? 0 : this.session.hashCode())) * 31 + ((this.origin == null) ? 0 : this.origin.hashCode())) * 31 + Long.hashCode(this.revision);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PasswordTarget))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.tabId, ((PasswordTarget)paramObject).tabId) ? false : (!Intrinsics.areEqual(this.session, ((PasswordTarget)paramObject).session) ? false : (!Intrinsics.areEqual(this.origin, ((PasswordTarget)paramObject).origin) ? false : (!(this.revision != ((PasswordTarget)paramObject).revision))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PasswordTarget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */