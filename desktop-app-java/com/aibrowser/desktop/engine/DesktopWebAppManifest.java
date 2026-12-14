package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\006\n\002\020\t\n\002\b\026\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001BA\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\003\022\b\020\t\032\004\030\0010\n¢\006\004\b\013\020\fJ\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\003HÆ\003J\t\020\034\032\0020\003HÆ\003J\020\020\035\032\004\030\0010\nHÆ\003¢\006\002\020\025JV\020\036\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\0032\n\b\002\020\t\032\004\030\0010\nHÆ\001¢\006\002\020\037J\024\020 \032\0020!2\b\020\"\032\004\030\0010\001HÖ\004J\n\020#\032\0020$HÖ\004J\n\020%\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\017\020\016R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\020\020\016R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\021\020\016R\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\022\020\016R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\023\020\016R\025\020\t\032\004\030\0010\n¢\006\n\n\002\020\026\032\004\b\024\020\025Ê\001\f\b'\022\b\b(\022\004\b\003\020\002¨\006&"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "", "manifestUrl", "", "startUrl", "scopeUrl", "name", "shortName", "displayMode", "themeColorArgb", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getManifestUrl", "()Ljava/lang/String;", "getStartUrl", "getScopeUrl", "getName", "getShortName", "getDisplayMode", "getThemeColorArgb", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWebAppManifest {
  private final String manifestUrl;
  
  private final String startUrl;
  
  private final String scopeUrl;
  
  private final String name;
  
  private final String shortName;
  
  private final String displayMode;
  
  private final Long themeColorArgb;
  
  public DesktopWebAppManifest(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, Long paramLong) {
    this.manifestUrl = paramString1;
    this.startUrl = paramString2;
    this.scopeUrl = paramString3;
    this.name = paramString4;
    this.shortName = paramString5;
    this.displayMode = paramString6;
    this.themeColorArgb = paramLong;
  }
  
  public final String getManifestUrl() {
    return this.manifestUrl;
  }
  
  public final String getStartUrl() {
    return this.startUrl;
  }
  
  public final String getScopeUrl() {
    return this.scopeUrl;
  }
  
  public final String getName() {
    return this.name;
  }
  
  public final String getShortName() {
    return this.shortName;
  }
  
  public final String getDisplayMode() {
    return this.displayMode;
  }
  
  public final Long getThemeColorArgb() {
    return this.themeColorArgb;
  }
  
  public final String toString() {
    return "DesktopWebAppManifest(manifestUrl=" + this.manifestUrl + ", startUrl=" + this.startUrl + ", scopeUrl=" + this.scopeUrl + ", name=" + this.name + ", shortName=" + this.shortName + ", displayMode=" + this.displayMode + ", themeColorArgb=" + this.themeColorArgb + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = this.manifestUrl.hashCode()) * 31 + this.startUrl.hashCode()) * 31 + this.scopeUrl.hashCode()) * 31 + this.name.hashCode()) * 31 + this.shortName.hashCode()) * 31 + this.displayMode.hashCode()) * 31 + ((this.themeColorArgb == null) ? 0 : this.themeColorArgb.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopWebAppManifest))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.manifestUrl, ((DesktopWebAppManifest)paramObject).manifestUrl) ? false : (!Intrinsics.areEqual(this.startUrl, ((DesktopWebAppManifest)paramObject).startUrl) ? false : (!Intrinsics.areEqual(this.scopeUrl, ((DesktopWebAppManifest)paramObject).scopeUrl) ? false : (!Intrinsics.areEqual(this.name, ((DesktopWebAppManifest)paramObject).name) ? false : (!Intrinsics.areEqual(this.shortName, ((DesktopWebAppManifest)paramObject).shortName) ? false : (!Intrinsics.areEqual(this.displayMode, ((DesktopWebAppManifest)paramObject).displayMode) ? false : (!!Intrinsics.areEqual(this.themeColorArgb, ((DesktopWebAppManifest)paramObject).themeColorArgb)))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopWebAppManifest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */