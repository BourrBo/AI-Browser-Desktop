package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.engine.DesktopBrowserSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\025\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\t\022\006\020\n\032\0020\013¢\006\004\b\f\020\rJ\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\005HÆ\003J\t\020\032\032\0020\007HÆ\003J\t\020\033\032\0020\tHÆ\003J\t\020\034\032\0020\013HÆ\003J;\020\035\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\t2\b\b\002\020\n\032\0020\013HÆ\001J\024\020\036\032\0020\0132\b\020\037\032\004\030\0010\001HÖ\004J\n\020 \032\0020!HÖ\004J\n\020\"\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\016\020\017R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\020\020\021R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\022\020\023R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\024\020\025R\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\026\020\027¨\006#"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PopupAdmission;", "", "openerId", "", "opener", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "renderer", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "operation", "Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "private", "", "<init>", "(Ljava/lang/String;Lcom/aibrowser/desktop/engine/DesktopBrowserSession;Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;Z)V", "getOpenerId", "()Ljava/lang/String;", "getOpener", "()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "getRenderer", "()Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "getOperation", "()Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "getPrivate", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
final class PopupAdmission {
  private final String openerId;
  
  private final DesktopBrowserSession opener;
  
  private final DesktopBrowserEngine renderer;
  
  private final DesktopBrowserController.RendererOperation operation;
  
  private final boolean private;
  
  public PopupAdmission(String paramString, DesktopBrowserSession paramDesktopBrowserSession, DesktopBrowserEngine paramDesktopBrowserEngine, DesktopBrowserController.RendererOperation paramRendererOperation, boolean paramBoolean) {
    this.openerId = paramString;
    this.opener = paramDesktopBrowserSession;
    this.renderer = paramDesktopBrowserEngine;
    this.operation = paramRendererOperation;
    this.private = paramBoolean;
  }
  
  public final String getOpenerId() {
    return this.openerId;
  }
  
  public final DesktopBrowserSession getOpener() {
    return this.opener;
  }
  
  public final DesktopBrowserEngine getRenderer() {
    return this.renderer;
  }
  
  public final DesktopBrowserController.RendererOperation getOperation() {
    return this.operation;
  }
  
  public final boolean getPrivate() {
    return this.private;
  }
  
  public final String toString() {
    return "PopupAdmission(openerId=" + this.openerId + ", opener=" + this.opener + ", renderer=" + this.renderer + ", operation=" + this.operation + ", private=" + this.private + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.openerId.hashCode()) * 31 + this.opener.hashCode()) * 31 + this.renderer.hashCode()) * 31 + this.operation.hashCode()) * 31 + Boolean.hashCode(this.private);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PopupAdmission))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.openerId, ((PopupAdmission)paramObject).openerId) ? false : (!Intrinsics.areEqual(this.opener, ((PopupAdmission)paramObject).opener) ? false : (!Intrinsics.areEqual(this.renderer, ((PopupAdmission)paramObject).renderer) ? false : (!Intrinsics.areEqual(this.operation, ((PopupAdmission)paramObject).operation) ? false : (!(this.private != ((PopupAdmission)paramObject).private)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PopupAdmission.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */