package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\t\020\b\032\0020\003HÆ\003J\023\020\t\032\0020\0002\b\b\002\020\002\032\0020\003HÆ\001J\024\020\n\032\0020\0132\b\020\f\032\004\030\0010\rHÖ\004J\n\020\016\032\0020\017HÖ\004J\n\020\020\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\022\022\b\b\023\022\004\b\003\020\002¨\006\021"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand$Destroy;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Destroy implements SurfaceCommand {
  private final String sessionId;
  
  public Destroy(String paramString) {
    this.sessionId = paramString;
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
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Destroy))
      return false; 
    paramObject = paramObject;
    return !!Intrinsics.areEqual(this.sessionId, ((Destroy)paramObject).sessionId);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceCommand$Destroy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */