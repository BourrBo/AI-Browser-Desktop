package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\020\b\n\002\b\f\n\002\020\013\n\002\b\004\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\006HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\006HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\006HÖ\004J\n\020\026\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\f\020\r¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopWebAppManifestParser$WebOrigin;", "", "scheme", "", "host", "port", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getScheme", "()Ljava/lang/String;", "getHost", "getPort", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app"})
final class WebOrigin {
  private final String scheme;
  
  private final String host;
  
  private final int port;
  
  public WebOrigin(String paramString1, String paramString2, int paramInt) {
    this.scheme = paramString1;
    this.host = paramString2;
    this.port = paramInt;
  }
  
  public final String getScheme() {
    return this.scheme;
  }
  
  public final String toString() {
    return "WebOrigin(scheme=" + this.scheme + ", host=" + this.host + ", port=" + this.port + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.scheme.hashCode()) * 31 + this.host.hashCode()) * 31 + Integer.hashCode(this.port);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof WebOrigin))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.scheme, ((WebOrigin)paramObject).scheme) ? false : (!Intrinsics.areEqual(this.host, ((WebOrigin)paramObject).host) ? false : (!(this.port != ((WebOrigin)paramObject).port)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopWebAppManifestParser$WebOrigin.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */