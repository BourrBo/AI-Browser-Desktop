package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\r\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\003HÆ\003J\t\020\016\032\0020\003HÆ\003J'\020\017\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\003HÆ\001J\024\020\020\032\0020\0212\b\020\022\032\004\030\0010\001HÖ\004J\n\020\023\032\0020\024HÖ\004J\n\020\025\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\n\020\tR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\013\020\tÊ\001\f\b\027\022\b\b\030\022\004\b\003\020\002¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/QuickSite;", "", "label", "", "monogram", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getMonogram", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class QuickSite {
  private final String label;
  
  private final String monogram;
  
  private final String url;
  
  public QuickSite(String paramString1, String paramString2, String paramString3) {
    this.label = paramString1;
    this.monogram = paramString2;
    this.url = paramString3;
  }
  
  public final String getLabel() {
    return this.label;
  }
  
  public final String getMonogram() {
    return this.monogram;
  }
  
  public final String getUrl() {
    return this.url;
  }
  
  public final String toString() {
    return "QuickSite(label=" + this.label + ", monogram=" + this.monogram + ", url=" + this.url + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.label.hashCode()) * 31 + this.monogram.hashCode()) * 31 + this.url.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof QuickSite))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.label, ((QuickSite)paramObject).label) ? false : (!Intrinsics.areEqual(this.monogram, ((QuickSite)paramObject).monogram) ? false : (!!Intrinsics.areEqual(this.url, ((QuickSite)paramObject).url)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\QuickSite.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */