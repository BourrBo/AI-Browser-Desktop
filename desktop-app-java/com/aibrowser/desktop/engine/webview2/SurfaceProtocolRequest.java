package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\f\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\006HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\006HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\026HÖ\004J\n\020\027\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\f\020\rÊ\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;", "", "type", "", "sessionId", "payload", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getType", "()Ljava/lang/String;", "getSessionId", "getPayload", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class SurfaceProtocolRequest {
  private final String type;
  
  private final String sessionId;
  
  private final JsonObject payload;
  
  public SurfaceProtocolRequest(String paramString1, String paramString2, JsonObject paramJsonObject) {
    this.type = paramString1;
    this.sessionId = paramString2;
    this.payload = paramJsonObject;
  }
  
  public final String getType() {
    return this.type;
  }
  
  public final String getSessionId() {
    return this.sessionId;
  }
  
  public final JsonObject getPayload() {
    return this.payload;
  }
  
  public final String toString() {
    return "SurfaceProtocolRequest(type=" + this.type + ", sessionId=" + this.sessionId + ", payload=" + this.payload + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.type.hashCode()) * 31 + this.sessionId.hashCode()) * 31 + this.payload.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof SurfaceProtocolRequest))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.type, ((SurfaceProtocolRequest)paramObject).type) ? false : (!Intrinsics.areEqual(this.sessionId, ((SurfaceProtocolRequest)paramObject).sessionId) ? false : (!!Intrinsics.areEqual(this.payload, ((SurfaceProtocolRequest)paramObject).payload)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\SurfaceProtocolRequest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */