package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\t\n\000\n\002\020\b\n\002\b\026\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\030\002\n\000\b\b\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\007\022\006\020\t\032\0020\007\022\006\020\n\032\0020\007¢\006\004\b\013\020\fJ\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\005HÆ\003J\t\020\030\032\0020\007HÆ\003J\t\020\031\032\0020\007HÆ\003J\t\020\032\032\0020\007HÆ\003J\t\020\033\032\0020\007HÆ\003JE\020\034\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\0072\b\b\002\020\t\032\0020\0072\b\b\002\020\n\032\0020\007HÆ\001J\024\020\035\032\0020\0362\b\020\037\032\004\030\0010 HÖ\004J\n\020!\032\0020\007HÖ\004J\n\020\"\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\017\020\020R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\021\020\022R\021\020\b\032\0020\007¢\006\b\n\000\032\004\b\023\020\022R\021\020\t\032\0020\007¢\006\b\n\000\032\004\b\024\020\022R\021\020\n\032\0020\007¢\006\b\n\000\032\004\b\025\020\022Ê\001\f\b$\022\b\b%\022\004\b\003\020\002¨\006#"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "hwnd", "", "x", "", "y", "width", "height", "<init>", "(Ljava/lang/String;JIIII)V", "getSessionId", "()Ljava/lang/String;", "getHwnd", "()J", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Attach implements SurfaceCommand {
  private final String sessionId;
  
  private final long hwnd;
  
  private final int x;
  
  private final int y;
  
  private final int width;
  
  private final int height;
  
  public Attach(String paramString, long paramLong, int paramInt1, int paramInt2, int paramInt3, int paramInt4) {
    this.sessionId = paramString;
    this.hwnd = paramLong;
    this.x = paramInt1;
    this.y = paramInt2;
    this.width = paramInt3;
    this.height = paramInt4;
  }
  
  public final String getSessionId() {
    return this.sessionId;
  }
  
  public final long getHwnd() {
    return this.hwnd;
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
    return "Attach(sessionId=" + this.sessionId + ", hwnd=" + this.hwnd + ", x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = this.sessionId.hashCode()) * 31 + Long.hashCode(this.hwnd)) * 31 + Integer.hashCode(this.x)) * 31 + Integer.hashCode(this.y)) * 31 + Integer.hashCode(this.width)) * 31 + Integer.hashCode(this.height);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Attach))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.sessionId, ((Attach)paramObject).sessionId) ? false : ((this.hwnd != ((Attach)paramObject).hwnd) ? false : ((this.x != ((Attach)paramObject).x) ? false : ((this.y != ((Attach)paramObject).y) ? false : ((this.width != ((Attach)paramObject).width) ? false : (!(this.height != ((Attach)paramObject).height))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceCommand$Attach.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */