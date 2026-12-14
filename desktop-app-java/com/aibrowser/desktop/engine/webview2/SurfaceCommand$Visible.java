package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\013\n\002\b\013\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0052\b\020\020\032\004\030\0010\021HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\002¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "visible", "", "<init>", "(Ljava/lang/String;Z)V", "getSessionId", "()Ljava/lang/String;", "getVisible", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Visible implements SurfaceCommand {
  private final String sessionId;
  
  private final boolean visible;
  
  public Visible(String paramString, boolean paramBoolean) {
    this.sessionId = paramString;
    this.visible = paramBoolean;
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
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Visible))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.sessionId, ((Visible)paramObject).sessionId) ? false : (!(this.visible != ((Visible)paramObject).visible));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceCommand$Visible.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */