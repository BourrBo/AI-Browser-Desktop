package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.engine.DesktopBrowserSession;
import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0008\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\020\013\n\002\b\027\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B9\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\b\020\b\032\004\030\0010\t\022\006\020\n\032\0020\t\022\006\020\013\032\0020\f¢\006\004\b\r\020\016J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\005HÆ\003J\t\020\034\032\0020\007HÆ\003J\013\020\035\032\004\030\0010\tHÆ\003J\t\020\036\032\0020\tHÆ\003J\t\020\037\032\0020\fHÆ\003JG\020 \032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\n\b\002\020\b\032\004\030\0010\t2\b\b\002\020\n\032\0020\t2\b\b\002\020\013\032\0020\fHÆ\001J\024\020!\032\0020\f2\b\020\"\032\004\030\0010\001HÖ\004J\n\020#\032\0020$HÖ\004J\n\020%\032\0020&HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\017\020\020R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\021\020\022R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\023\020\024R\023\020\b\032\004\030\0010\t¢\006\b\n\000\032\004\b\025\020\026R\021\020\n\032\0020\t¢\006\b\n\000\032\004\b\027\020\026R\021\020\013\032\0020\f¢\006\b\n\000\032\004\b\030\020\031¨\006'"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$SessionAdoption;", "", "renderer", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "tab", "Lcom/aibrowser/desktop/model/DesktopTab;", "operation", "Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "previous", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "created", "authorized", "", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;Lcom/aibrowser/desktop/engine/DesktopBrowserSession;Lcom/aibrowser/desktop/engine/DesktopBrowserSession;Z)V", "getRenderer", "()Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "getTab", "()Lcom/aibrowser/desktop/model/DesktopTab;", "getOperation", "()Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "getPrevious", "()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "getCreated", "getAuthorized", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class SessionAdoption {
  private final DesktopBrowserEngine renderer;
  
  private final DesktopTab tab;
  
  private final DesktopBrowserController.RendererOperation operation;
  
  private final DesktopBrowserSession previous;
  
  private final DesktopBrowserSession created;
  
  private final boolean authorized;
  
  public SessionAdoption(DesktopBrowserEngine paramDesktopBrowserEngine, DesktopTab paramDesktopTab, DesktopBrowserController.RendererOperation paramRendererOperation, DesktopBrowserSession paramDesktopBrowserSession1, DesktopBrowserSession paramDesktopBrowserSession2, boolean paramBoolean) {
    this.renderer = paramDesktopBrowserEngine;
    this.tab = paramDesktopTab;
    this.operation = paramRendererOperation;
    this.previous = paramDesktopBrowserSession1;
    this.created = paramDesktopBrowserSession2;
    this.authorized = paramBoolean;
  }
  
  public final DesktopBrowserEngine getRenderer() {
    return this.renderer;
  }
  
  public final DesktopTab getTab() {
    return this.tab;
  }
  
  public final DesktopBrowserController.RendererOperation getOperation() {
    return this.operation;
  }
  
  public final DesktopBrowserSession getPrevious() {
    return this.previous;
  }
  
  public final DesktopBrowserSession getCreated() {
    return this.created;
  }
  
  public final boolean getAuthorized() {
    return this.authorized;
  }
  
  public final String toString() {
    return "SessionAdoption(renderer=" + this.renderer + ", tab=" + this.tab + ", operation=" + this.operation + ", previous=" + this.previous + ", created=" + this.created + ", authorized=" + this.authorized + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = this.renderer.hashCode()) * 31 + this.tab.hashCode()) * 31 + this.operation.hashCode()) * 31 + ((this.previous == null) ? 0 : this.previous.hashCode())) * 31 + this.created.hashCode()) * 31 + Boolean.hashCode(this.authorized);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof SessionAdoption))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.renderer, ((SessionAdoption)paramObject).renderer) ? false : (!Intrinsics.areEqual(this.tab, ((SessionAdoption)paramObject).tab) ? false : (!Intrinsics.areEqual(this.operation, ((SessionAdoption)paramObject).operation) ? false : (!Intrinsics.areEqual(this.previous, ((SessionAdoption)paramObject).previous) ? false : (!Intrinsics.areEqual(this.created, ((SessionAdoption)paramObject).created) ? false : (!(this.authorized != ((SessionAdoption)paramObject).authorized))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$SessionAdoption.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */