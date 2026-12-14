package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\002\b\020\n\002\020\013\n\002\b\003\n\002\020\016\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J1\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\003HÖ\004J\n\020\027\032\0020\030HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$PhysicalBounds;", "", "x", "", "y", "width", "height", "<init>", "(IIII)V", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app"})
final class PhysicalBounds {
  private final int x;
  
  private final int y;
  
  private final int width;
  
  private final int height;
  
  public PhysicalBounds(int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.x = paramInt1;
    this.y = paramInt2;
    this.width = paramInt3;
    this.height = paramInt4;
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
    return "PhysicalBounds(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = Integer.hashCode(this.x)) * 31 + Integer.hashCode(this.y)) * 31 + Integer.hashCode(this.width)) * 31 + Integer.hashCode(this.height);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PhysicalBounds))
      return false; 
    paramObject = paramObject;
    return (this.x != ((PhysicalBounds)paramObject).x) ? false : ((this.y != ((PhysicalBounds)paramObject).y) ? false : ((this.width != ((PhysicalBounds)paramObject).width) ? false : (!(this.height != ((PhysicalBounds)paramObject).height))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SurfacePeer$PhysicalBounds.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */