package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\r\n\002\020\013\n\002\b\004\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\005HÆ\003J\t\020\020\032\0020\003HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\003HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\005HÖ\004J\n\020\026\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator$RendererIntegrityManifest;", "", "packageVersion", "", "protocolMajor", "", "sha256", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPackageVersion", "()Ljava/lang/String;", "getProtocolMajor", "()I", "getSha256", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app"})
final class RendererIntegrityManifest {
  private final String packageVersion;
  
  private final int protocolMajor;
  
  private final String sha256;
  
  public RendererIntegrityManifest(String paramString1, int paramInt, String paramString2) {
    this.packageVersion = paramString1;
    this.protocolMajor = paramInt;
    this.sha256 = paramString2;
  }
  
  public final String getPackageVersion() {
    return this.packageVersion;
  }
  
  public final int getProtocolMajor() {
    return this.protocolMajor;
  }
  
  public final String getSha256() {
    return this.sha256;
  }
  
  public final String toString() {
    return "RendererIntegrityManifest(packageVersion=" + this.packageVersion + ", protocolMajor=" + this.protocolMajor + ", sha256=" + this.sha256 + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.packageVersion.hashCode()) * 31 + Integer.hashCode(this.protocolMajor)) * 31 + this.sha256.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof RendererIntegrityManifest))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.packageVersion, ((RendererIntegrityManifest)paramObject).packageVersion) ? false : ((this.protocolMajor != ((RendererIntegrityManifest)paramObject).protocolMajor) ? false : (!!Intrinsics.areEqual(this.sha256, ((RendererIntegrityManifest)paramObject).sha256)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2RuntimeLocator$RendererIntegrityManifest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */