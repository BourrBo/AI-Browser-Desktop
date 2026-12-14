package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\005\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\bp\030\0002\0020\001:\005\002\003\004\005\006\001\005\007\b\t\n\013¨\006\fÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "", "Attach", "Bounds", "Visible", "Focus", "Destroy", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Bounds;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Destroy;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Focus;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible;", "AI Browser:desktop-app"})
public interface SurfaceCommand {
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\t\n\000\n\002\020\b\n\002\b\026\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\030\002\n\000\b\b\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\007\022\006\020\t\032\0020\007\022\006\020\n\032\0020\007¢\006\004\b\013\020\fJ\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\005HÆ\003J\t\020\030\032\0020\007HÆ\003J\t\020\031\032\0020\007HÆ\003J\t\020\032\032\0020\007HÆ\003J\t\020\033\032\0020\007HÆ\003JE\020\034\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\0072\b\b\002\020\t\032\0020\0072\b\b\002\020\n\032\0020\007HÆ\001J\024\020\035\032\0020\0362\b\020\037\032\004\030\0010 HÖ\004J\n\020!\032\0020\007HÖ\004J\n\020\"\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\017\020\020R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\021\020\022R\021\020\b\032\0020\007¢\006\b\n\000\032\004\b\023\020\022R\021\020\t\032\0020\007¢\006\b\n\000\032\004\b\024\020\022R\021\020\n\032\0020\007¢\006\b\n\000\032\004\b\025\020\022Ê\001\f\b$\022\b\b%\022\004\b\003\020\002¨\006#"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "hwnd", "", "x", "", "y", "width", "height", "<init>", "(Ljava/lang/String;JIIII)V", "getSessionId", "()Ljava/lang/String;", "getHwnd", "()J", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Attach implements SurfaceCommand {
    private final String sessionId;
    
    private final long hwnd;
    
    private final int x;
    
    private final int y;
    
    private final int width;
    
    private final int height;
    
    public Attach(String param1String, long param1Long, int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
      this.sessionId = param1String;
      this.hwnd = param1Long;
      this.x = param1Int1;
      this.y = param1Int2;
      this.width = param1Int3;
      this.height = param1Int4;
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
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Attach))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.sessionId, ((Attach)param1Object).sessionId) ? false : ((this.hwnd != ((Attach)param1Object).hwnd) ? false : ((this.x != ((Attach)param1Object).x) ? false : ((this.y != ((Attach)param1Object).y) ? false : ((this.width != ((Attach)param1Object).width) ? false : (!(this.height != ((Attach)param1Object).height))))));
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\023\n\002\020\013\n\000\n\002\020\000\n\002\b\003\n\002\030\002\n\000\b\b\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\006\020\b\032\0020\005¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\005HÆ\003J\t\020\024\032\0020\005HÆ\003J\t\020\025\032\0020\005HÆ\003J\t\020\026\032\0020\005HÆ\003J;\020\027\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\b\b\002\020\007\032\0020\0052\b\b\002\020\b\032\0020\005HÆ\001J\024\020\030\032\0020\0312\b\020\032\032\004\030\0010\033HÖ\004J\n\020\034\032\0020\005HÖ\004J\n\020\035\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\017\020\016R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\020\020\016R\021\020\b\032\0020\005¢\006\b\n\000\032\004\b\021\020\016Ê\001\f\b\037\022\b\b \022\004\b\003\020\002¨\006\036"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Bounds;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "x", "", "y", "width", "height", "<init>", "(Ljava/lang/String;IIII)V", "getSessionId", "()Ljava/lang/String;", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Bounds implements SurfaceCommand {
    private final String sessionId;
    
    private final int x;
    
    private final int y;
    
    private final int width;
    
    private final int height;
    
    public Bounds(String param1String, int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
      this.sessionId = param1String;
      this.x = param1Int1;
      this.y = param1Int2;
      this.width = param1Int3;
      this.height = param1Int4;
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
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Bounds))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.sessionId, ((Bounds)param1Object).sessionId) ? false : ((this.x != ((Bounds)param1Object).x) ? false : ((this.y != ((Bounds)param1Object).y) ? false : ((this.width != ((Bounds)param1Object).width) ? false : (!(this.height != ((Bounds)param1Object).height)))));
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\t\020\b\032\0020\003HÆ\003J\023\020\t\032\0020\0002\b\b\002\020\002\032\0020\003HÆ\001J\024\020\n\032\0020\0132\b\020\f\032\004\030\0010\rHÖ\004J\n\020\016\032\0020\017HÖ\004J\n\020\020\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\022\022\b\b\023\022\004\b\003\020\002¨\006\021"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Destroy;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Destroy implements SurfaceCommand {
    private final String sessionId;
    
    public Destroy(String param1String) {
      this.sessionId = param1String;
    }
    
    public final String getSessionId() {
      return this.sessionId;
    }
    
    public final String toString() {
      return "Destroy(sessionId=" + this.sessionId + ")";
    }
    
    public final int hashCode() {
      return this.sessionId.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Destroy))
        return false; 
      param1Object = param1Object;
      return !!Intrinsics.areEqual(this.sessionId, ((Destroy)param1Object).sessionId);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\t\020\b\032\0020\003HÆ\003J\023\020\t\032\0020\0002\b\b\002\020\002\032\0020\003HÆ\001J\024\020\n\032\0020\0132\b\020\f\032\004\030\0010\rHÖ\004J\n\020\016\032\0020\017HÖ\004J\n\020\020\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\022\022\b\b\023\022\004\b\003\020\002¨\006\021"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Focus;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Focus implements SurfaceCommand {
    private final String sessionId;
    
    public Focus(String param1String) {
      this.sessionId = param1String;
    }
    
    public final String getSessionId() {
      return this.sessionId;
    }
    
    public final String toString() {
      return "Focus(sessionId=" + this.sessionId + ")";
    }
    
    public final int hashCode() {
      return this.sessionId.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Focus))
        return false; 
      param1Object = param1Object;
      return !!Intrinsics.areEqual(this.sessionId, ((Focus)param1Object).sessionId);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\013\n\002\b\013\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0052\b\020\020\032\004\030\0010\021HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\002¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "visible", "", "<init>", "(Ljava/lang/String;Z)V", "getSessionId", "()Ljava/lang/String;", "getVisible", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Visible implements SurfaceCommand {
    private final String sessionId;
    
    private final boolean visible;
    
    public Visible(String param1String, boolean param1Boolean) {
      this.sessionId = param1String;
      this.visible = param1Boolean;
    }
    
    public final String getSessionId() {
      return this.sessionId;
    }
    
    public final boolean getVisible() {
      return this.visible;
    }
    
    public final String toString() {
      return "Visible(sessionId=" + this.sessionId + ", visible=" + this.visible + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = this.sessionId.hashCode()) * 31 + Boolean.hashCode(this.visible);
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Visible))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.sessionId, ((Visible)param1Object).sessionId) ? false : (!(this.visible != ((Visible)param1Object).visible));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceCommand.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */