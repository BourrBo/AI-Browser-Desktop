package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\023\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\030\002\n\000\b\b\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\006\020\b\032\0020\005¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\005HÆ\003J\t\020\024\032\0020\005HÆ\003J\t\020\025\032\0020\005HÆ\003J\t\020\026\032\0020\005HÆ\003J;\020\027\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\b\b\002\020\007\032\0020\0052\b\b\002\020\b\032\0020\005HÆ\001J\024\020\030\032\0020\0312\b\020\032\032\004\030\0010\033HÖ\004J\n\020\034\032\0020\005HÖ\004J\n\020\035\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\017\020\016R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\020\020\016R\021\020\b\032\0020\005¢\006\b\n\000\032\004\b\021\020\016Ê\001\f\b\037\022\b\b \022\004\b\003\020\002¨\006\036"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Bounds;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "x", "", "y", "width", "height", "<init>", "(Ljava/lang/String;IIII)V", "getSessionId", "()Ljava/lang/String;", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Bounds implements SurfaceCommand {
  private final String sessionId;
  
  private final int x;
  
  private final int y;
  
  private final int width;
  
  private final int height;
  
  public Bounds(String paramString, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.sessionId = paramString;
    this.x = paramInt1;
    this.y = paramInt2;
    this.width = paramInt3;
    this.height = paramInt4;
  }
  
  public final String getSessionId() {
    return this.sessionId;
  }
  
  public final int getX() {
    return this.x;
  }
  
  public final int getY() {
    return this.y;
  }
  
  public final int getWidth() {
    return this.width;
  }
  
  public final int getHeight() {
    return this.height;
  }
  
  public final String toString() {
    return "Bounds(sessionId=" + this.sessionId + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.sessionId.hashCode()) * 31 + Integer.hashCode(this.x)) * 31 + Integer.hashCode(this.y)) * 31 + Integer.hashCode(this.width)) * 31 + Integer.hashCode(this.height);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Bounds))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.sessionId, ((Bounds)paramObject).sessionId) ? false : ((this.x != ((Bounds)paramObject).x) ? false : ((this.y != ((Bounds)paramObject).y) ? false : ((this.width != ((Bounds)paramObject).width) ? false : (!(this.height != ((Bounds)paramObject).height)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceCommand$Bounds.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */