package com.aibrowser.desktop.search;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\002\b\020\n\002\020\013\n\002\b\004\n\002\030\002\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005¢\006\004\b\b\020\tJ\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\005HÆ\003J\t\020\022\032\0020\005HÆ\003J\t\020\023\032\0020\005HÆ\003J1\020\024\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\b\b\002\020\007\032\0020\005HÆ\001J\024\020\025\032\0020\0262\b\020\027\032\004\030\0010\001HÖ\004J\n\020\030\032\0020\003HÖ\004J\n\020\031\032\0020\005HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\016\020\rR\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\017\020\rÊ\001\f\b\033\022\b\b\034\022\004\b\003\020\002¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchCitation;", "", "number", "", "title", "", "url", "excerpt", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getNumber", "()I", "getTitle", "()Ljava/lang/String;", "getUrl", "getExcerpt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchCitation {
  private final int number;
  
  private final String title;
  
  private final String url;
  
  private final String excerpt;
  
  public DesktopSearchCitation(int paramInt, String paramString1, String paramString2, String paramString3) {
    this.number = paramInt;
    this.title = paramString1;
    this.url = paramString2;
    this.excerpt = paramString3;
  }
  
  public final int getNumber() {
    return this.number;
  }
  
  public final String getTitle() {
    return this.title;
  }
  
  public final String getUrl() {
    return this.url;
  }
  
  public final String getExcerpt() {
    return this.excerpt;
  }
  
  public final String toString() {
    return "DesktopSearchCitation(number=" + this.number + ", title=" + this.title + ", url=" + this.url + ", excerpt=" + this.excerpt + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = Integer.hashCode(this.number)) * 31 + this.title.hashCode()) * 31 + this.url.hashCode()) * 31 + this.excerpt.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSearchCitation))
      return false; 
    paramObject = paramObject;
    return (this.number != ((DesktopSearchCitation)paramObject).number) ? false : (!Intrinsics.areEqual(this.title, ((DesktopSearchCitation)paramObject).title) ? false : (!Intrinsics.areEqual(this.url, ((DesktopSearchCitation)paramObject).url) ? false : (!!Intrinsics.areEqual(this.excerpt, ((DesktopSearchCitation)paramObject).excerpt))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchCitation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */