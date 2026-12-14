package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserSession;
import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0202\b\020\021\032\004\030\0010\001HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\025HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$OfflineCapture;", "", "tab", "Lcom/aibrowser/desktop/model/DesktopTab;", "session", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "<init>", "(Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/engine/DesktopBrowserSession;)V", "getTab", "()Lcom/aibrowser/desktop/model/DesktopTab;", "getSession", "()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class OfflineCapture {
  private final DesktopTab tab;
  
  private final DesktopBrowserSession session;
  
  public OfflineCapture(DesktopTab paramDesktopTab, DesktopBrowserSession paramDesktopBrowserSession) {
    this.tab = paramDesktopTab;
    this.session = paramDesktopBrowserSession;
  }
  
  public final DesktopTab getTab() {
    return this.tab;
  }
  
  public final DesktopBrowserSession getSession() {
    return this.session;
  }
  
  public final String toString() {
    return "OfflineCapture(tab=" + this.tab + ", session=" + this.session + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.tab.hashCode()) * 31 + this.session.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof OfflineCapture))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.tab, ((OfflineCapture)paramObject).tab) ? false : (!!Intrinsics.areEqual(this.session, ((OfflineCapture)paramObject).session));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$OfflineCapture.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */