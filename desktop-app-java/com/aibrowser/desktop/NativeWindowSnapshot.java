package com.aibrowser.desktop;

import java.awt.Rectangle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\017\n\002\020\013\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006\022\006\020\007\032\0020\b¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\003HÆ\003J\t\020\024\032\0020\006HÆ\003J\t\020\025\032\0020\bHÆ\003J1\020\026\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0062\b\b\002\020\007\032\0020\bHÆ\001J\024\020\027\032\0020\0302\b\020\031\032\004\030\0010\001HÖ\004J\n\020\032\032\0020\003HÖ\004J\n\020\033\032\0020\034HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\r\020\fR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\016\020\017R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\020\020\021Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\000¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/NativeWindowSnapshot;", "", "style", "", "extendedStyle", "placement", "Lcom/aibrowser/desktop/NativeWindowPlacement;", "awtBounds", "Ljava/awt/Rectangle;", "<init>", "(IILcom/aibrowser/desktop/NativeWindowPlacement;Ljava/awt/Rectangle;)V", "getStyle", "()I", "getExtendedStyle", "getPlacement", "()Lcom/aibrowser/desktop/NativeWindowPlacement;", "getAwtBounds", "()Ljava/awt/Rectangle;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class NativeWindowSnapshot {
  private final int style;
  
  private final int extendedStyle;
  
  private final NativeWindowPlacement placement;
  
  private final Rectangle awtBounds;
  
  public NativeWindowSnapshot(int paramInt1, int paramInt2, NativeWindowPlacement paramNativeWindowPlacement, Rectangle paramRectangle) {
    this.style = paramInt1;
    this.extendedStyle = paramInt2;
    this.placement = paramNativeWindowPlacement;
    this.awtBounds = paramRectangle;
  }
  
  public final int getStyle() {
    return this.style;
  }
  
  public final int getExtendedStyle() {
    return this.extendedStyle;
  }
  
  public final NativeWindowPlacement getPlacement() {
    return this.placement;
  }
  
  public final Rectangle getAwtBounds() {
    return this.awtBounds;
  }
  
  public final String toString() {
    return "NativeWindowSnapshot(style=" + this.style + ", extendedStyle=" + this.extendedStyle + ", placement=" + this.placement + ", awtBounds=" + this.awtBounds + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = Integer.hashCode(this.style)) * 31 + Integer.hashCode(this.extendedStyle)) * 31 + this.placement.hashCode()) * 31 + this.awtBounds.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof NativeWindowSnapshot))
      return false; 
    paramObject = paramObject;
    return (this.style != ((NativeWindowSnapshot)paramObject).style) ? false : ((this.extendedStyle != ((NativeWindowSnapshot)paramObject).extendedStyle) ? false : (!Intrinsics.areEqual(this.placement, ((NativeWindowSnapshot)paramObject).placement) ? false : (!!Intrinsics.areEqual(this.awtBounds, ((NativeWindowSnapshot)paramObject).awtBounds))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\NativeWindowSnapshot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */