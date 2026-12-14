package com.aibrowser.desktop;

import java.awt.Point;
import java.awt.Rectangle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\021\n\002\020\013\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006\022\006\020\007\032\0020\006\022\006\020\b\032\0020\t¢\006\004\b\n\020\013J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\006HÆ\003J\t\020\027\032\0020\006HÆ\003J\t\020\030\032\0020\tHÆ\003J;\020\031\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0062\b\b\002\020\007\032\0020\0062\b\b\002\020\b\032\0020\tHÆ\001J\024\020\032\032\0020\0332\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\003HÖ\004J\n\020\036\032\0020\037HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\016\020\rR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\017\020\020R\021\020\007\032\0020\006¢\006\b\n\000\032\004\b\021\020\020R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\022\020\023Ê\001\f\b!\022\b\b\"\022\004\b\003\020\000¨\006 "}, d2 = {"Lcom/aibrowser/desktop/NativeWindowPlacement;", "", "flags", "", "showCommand", "minimumPosition", "Ljava/awt/Point;", "maximumPosition", "normalBounds", "Ljava/awt/Rectangle;", "<init>", "(IILjava/awt/Point;Ljava/awt/Point;Ljava/awt/Rectangle;)V", "getFlags", "()I", "getShowCommand", "getMinimumPosition", "()Ljava/awt/Point;", "getMaximumPosition", "getNormalBounds", "()Ljava/awt/Rectangle;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class NativeWindowPlacement {
  private final int flags;
  
  private final int showCommand;
  
  private final Point minimumPosition;
  
  private final Point maximumPosition;
  
  private final Rectangle normalBounds;
  
  public NativeWindowPlacement(int paramInt1, int paramInt2, Point paramPoint1, Point paramPoint2, Rectangle paramRectangle) {
    this.flags = paramInt1;
    this.showCommand = paramInt2;
    this.minimumPosition = paramPoint1;
    this.maximumPosition = paramPoint2;
    this.normalBounds = paramRectangle;
  }
  
  public final int getFlags() {
    return this.flags;
  }
  
  public final int getShowCommand() {
    return this.showCommand;
  }
  
  public final Point getMinimumPosition() {
    return this.minimumPosition;
  }
  
  public final Point getMaximumPosition() {
    return this.maximumPosition;
  }
  
  public final Rectangle getNormalBounds() {
    return this.normalBounds;
  }
  
  public final String toString() {
    return "NativeWindowPlacement(flags=" + this.flags + ", showCommand=" + this.showCommand + ", minimumPosition=" + this.minimumPosition + ", maximumPosition=" + this.maximumPosition + ", normalBounds=" + this.normalBounds + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = Integer.hashCode(this.flags)) * 31 + Integer.hashCode(this.showCommand)) * 31 + this.minimumPosition.hashCode()) * 31 + this.maximumPosition.hashCode()) * 31 + this.normalBounds.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof NativeWindowPlacement))
      return false; 
    paramObject = paramObject;
    return (this.flags != ((NativeWindowPlacement)paramObject).flags) ? false : ((this.showCommand != ((NativeWindowPlacement)paramObject).showCommand) ? false : (!Intrinsics.areEqual(this.minimumPosition, ((NativeWindowPlacement)paramObject).minimumPosition) ? false : (!Intrinsics.areEqual(this.maximumPosition, ((NativeWindowPlacement)paramObject).maximumPosition) ? false : (!!Intrinsics.areEqual(this.normalBounds, ((NativeWindowPlacement)paramObject).normalBounds)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\NativeWindowPlacement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */