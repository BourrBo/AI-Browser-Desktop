package com.aibrowser.desktop.search;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\007\n\002\020\t\n\002\b\036\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001Bo\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\n\b\002\020\007\032\004\030\0010\003\022\n\b\002\020\b\032\004\030\0010\003\022\n\b\002\020\t\032\004\030\0010\003\022\n\b\002\020\n\032\004\030\0010\013\022\n\b\002\020\f\032\004\030\0010\003\022\n\b\002\020\r\032\004\030\0010\003¢\006\004\b\016\020\017J\t\020\035\032\0020\003HÆ\003J\t\020\036\032\0020\003HÆ\003J\t\020\037\032\0020\003HÆ\003J\t\020 \032\0020\003HÆ\003J\013\020!\032\004\030\0010\003HÆ\003J\013\020\"\032\004\030\0010\003HÆ\003J\013\020#\032\004\030\0010\003HÆ\003J\020\020$\032\004\030\0010\013HÆ\003¢\006\002\020\031J\013\020%\032\004\030\0010\003HÆ\003J\013\020&\032\004\030\0010\003HÆ\003J~\020'\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\n\b\002\020\007\032\004\030\0010\0032\n\b\002\020\b\032\004\030\0010\0032\n\b\002\020\t\032\004\030\0010\0032\n\b\002\020\n\032\004\030\0010\0132\n\b\002\020\f\032\004\030\0010\0032\n\b\002\020\r\032\004\030\0010\003HÆ\001¢\006\002\020(J\024\020)\032\0020*2\b\020+\032\004\030\0010\001HÖ\004J\n\020,\032\0020-HÖ\004J\n\020.\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\020\020\021R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\022\020\021R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\023\020\021R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\024\020\021R\023\020\007\032\004\030\0010\003¢\006\b\n\000\032\004\b\025\020\021R\023\020\b\032\004\030\0010\003¢\006\b\n\000\032\004\b\026\020\021R\023\020\t\032\004\030\0010\003¢\006\b\n\000\032\004\b\027\020\021R\025\020\n\032\004\030\0010\013¢\006\n\n\002\020\032\032\004\b\030\020\031R\023\020\f\032\004\030\0010\003¢\006\b\n\000\032\004\b\033\020\021R\023\020\r\032\004\030\0010\003¢\006\b\n\000\032\004\b\034\020\021Ê\001\f\b0\022\b\b1\022\004\b\003\020\002¨\006/"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchResult;", "", "title", "", "url", "excerpt", "engines", "thumbnailUrl", "publishedDate", "author", "durationSeconds", "", "resolution", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getUrl", "getExcerpt", "getEngines", "getThumbnailUrl", "getPublishedDate", "getAuthor", "getDurationSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResolution", "getSource", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/aibrowser/desktop/search/DesktopSearchResult;", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchResult {
  private final String title;
  
  private final String url;
  
  private final String excerpt;
  
  private final String engines;
  
  private final String thumbnailUrl;
  
  private final String publishedDate;
  
  private final String author;
  
  private final Long durationSeconds;
  
  private final String resolution;
  
  private final String source;
  
  public DesktopSearchResult(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7, Long paramLong, String paramString8, String paramString9) {
    this.title = paramString1;
    this.url = paramString2;
    this.excerpt = paramString3;
    this.engines = paramString4;
    this.thumbnailUrl = paramString5;
    this.publishedDate = paramString6;
    this.author = paramString7;
    this.durationSeconds = paramLong;
    this.resolution = paramString8;
    this.source = paramString9;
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
  
  public final String getEngines() {
    return this.engines;
  }
  
  public final String getThumbnailUrl() {
    return this.thumbnailUrl;
  }
  
  public final String getPublishedDate() {
    return this.publishedDate;
  }
  
  public final String getAuthor() {
    return this.author;
  }
  
  public final Long getDurationSeconds() {
    return this.durationSeconds;
  }
  
  public final String getResolution() {
    return this.resolution;
  }
  
  public final String getSource() {
    return this.source;
  }
  
  public final String toString() {
    return "DesktopSearchResult(title=" + this.title + ", url=" + this.url + ", excerpt=" + this.excerpt + ", engines=" + this.engines + ", thumbnailUrl=" + this.thumbnailUrl + ", publishedDate=" + this.publishedDate + ", author=" + this.author + ", durationSeconds=" + this.durationSeconds + ", resolution=" + this.resolution + ", source=" + this.source + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.title.hashCode()) * 31 + this.url.hashCode()) * 31 + this.excerpt.hashCode()) * 31 + this.engines.hashCode()) * 31 + ((this.thumbnailUrl == null) ? 0 : this.thumbnailUrl.hashCode())) * 31 + ((this.publishedDate == null) ? 0 : this.publishedDate.hashCode())) * 31 + ((this.author == null) ? 0 : this.author.hashCode())) * 31 + ((this.durationSeconds == null) ? 0 : this.durationSeconds.hashCode())) * 31 + ((this.resolution == null) ? 0 : this.resolution.hashCode())) * 31 + ((this.source == null) ? 0 : this.source.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSearchResult))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.title, ((DesktopSearchResult)paramObject).title) ? false : (!Intrinsics.areEqual(this.url, ((DesktopSearchResult)paramObject).url) ? false : (!Intrinsics.areEqual(this.excerpt, ((DesktopSearchResult)paramObject).excerpt) ? false : (!Intrinsics.areEqual(this.engines, ((DesktopSearchResult)paramObject).engines) ? false : (!Intrinsics.areEqual(this.thumbnailUrl, ((DesktopSearchResult)paramObject).thumbnailUrl) ? false : (!Intrinsics.areEqual(this.publishedDate, ((DesktopSearchResult)paramObject).publishedDate) ? false : (!Intrinsics.areEqual(this.author, ((DesktopSearchResult)paramObject).author) ? false : (!Intrinsics.areEqual(this.durationSeconds, ((DesktopSearchResult)paramObject).durationSeconds) ? false : (!Intrinsics.areEqual(this.resolution, ((DesktopSearchResult)paramObject).resolution) ? false : (!!Intrinsics.areEqual(this.source, ((DesktopSearchResult)paramObject).source))))))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchResult.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */