package com.aibrowser.desktop.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\027\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\003¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\003HÆ\003J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\003HÆ\003J\016\020\027\032\0020\003HÀ\003¢\006\002\b\030JE\020\031\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\003HÆ\001J\024\020\032\032\0020\0332\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\036HÖ\004J\n\020\037\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\r\020\fR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\016\020\fR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\017\020\fR\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\020\020\fR\024\020\b\032\0020\003X\004¢\006\b\n\000\032\004\b\021\020\fÊ\001\f\b!\022\b\b\"\022\004\b\003\020\002¨\006 "}, d2 = {"Lcom/aibrowser/desktop/extensions/DesktopBrowserExtension;", "", "id", "", "name", "description", "version", "hostAccess", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getVersion", "getHostAccess", "getSource$AI_Browser_desktop_app", "component1", "component2", "component3", "component4", "component5", "component6", "component6$AI_Browser_desktop_app", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserExtension {
  private final String id;
  
  private final String name;
  
  private final String description;
  
  private final String version;
  
  private final String hostAccess;
  
  private final String source;
  
  public DesktopBrowserExtension(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) {
    this.id = paramString1;
    this.name = paramString2;
    this.description = paramString3;
    this.version = paramString4;
    this.hostAccess = paramString5;
    this.source = paramString6;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getName() {
    return this.name;
  }
  
  public final String getDescription() {
    return this.description;
  }
  
  public final String getVersion() {
    return this.version;
  }
  
  public final String getHostAccess() {
    return this.hostAccess;
  }
  
  public final String toString() {
    return "DesktopBrowserExtension(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", hostAccess=" + this.hostAccess + ", source=" + this.source + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.name.hashCode()) * 31 + this.description.hashCode()) * 31 + this.version.hashCode()) * 31 + this.hostAccess.hashCode()) * 31 + this.source.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserExtension))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopBrowserExtension)paramObject).id) ? false : (!Intrinsics.areEqual(this.name, ((DesktopBrowserExtension)paramObject).name) ? false : (!Intrinsics.areEqual(this.description, ((DesktopBrowserExtension)paramObject).description) ? false : (!Intrinsics.areEqual(this.version, ((DesktopBrowserExtension)paramObject).version) ? false : (!Intrinsics.areEqual(this.hostAccess, ((DesktopBrowserExtension)paramObject).hostAccess) ? false : (!!Intrinsics.areEqual(this.source, ((DesktopBrowserExtension)paramObject).source))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\extensions\DesktopBrowserExtension.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */