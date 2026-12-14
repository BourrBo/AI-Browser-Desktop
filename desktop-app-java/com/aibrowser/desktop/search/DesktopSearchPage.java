package com.aibrowser.desktop.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020 \n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\f\n\002\020\013\n\002\b\004\n\002\030\002\n\000\b\b\030\0002\0020\001B+\022\f\020\002\032\b\022\004\022\0020\0040\003\022\f\020\005\032\b\022\004\022\0020\0060\003\022\006\020\007\032\0020\b¢\006\004\b\t\020\nJ\017\020\020\032\b\022\004\022\0020\0040\003HÆ\003J\017\020\021\032\b\022\004\022\0020\0060\003HÆ\003J\t\020\022\032\0020\bHÆ\003J3\020\023\032\0020\0002\016\b\002\020\002\032\b\022\004\022\0020\0040\0032\016\b\002\020\005\032\b\022\004\022\0020\0060\0032\b\b\002\020\007\032\0020\bHÆ\001J\024\020\024\032\0020\0252\b\020\026\032\004\030\0010\001HÖ\004J\n\020\027\032\0020\bHÖ\004J\n\020\030\032\0020\006HÖ\004R\027\020\002\032\b\022\004\022\0020\0040\003¢\006\b\n\000\032\004\b\013\020\fR\027\020\005\032\b\022\004\022\0020\0060\003¢\006\b\n\000\032\004\b\r\020\fR\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\016\020\017Ê\001\f\b\032\022\b\b\033\022\004\b\003\020\002¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchPage;", "", "results", "", "Lcom/aibrowser/desktop/search/DesktopSearchResult;", "relatedQueries", "", "unavailableEngineCount", "", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getResults", "()Ljava/util/List;", "getRelatedQueries", "getUnavailableEngineCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchPage {
  private final List<DesktopSearchResult> results;
  
  private final List<String> relatedQueries;
  
  private final int unavailableEngineCount;
  
  public DesktopSearchPage(List<DesktopSearchResult> paramList, List<String> paramList1, int paramInt) {
    this.results = paramList;
    this.relatedQueries = paramList1;
    this.unavailableEngineCount = paramInt;
  }
  
  public final List<DesktopSearchResult> getResults() {
    return this.results;
  }
  
  public final List<String> getRelatedQueries() {
    return this.relatedQueries;
  }
  
  public final int getUnavailableEngineCount() {
    return this.unavailableEngineCount;
  }
  
  public final String toString() {
    return "DesktopSearchPage(results=" + this.results + ", relatedQueries=" + this.relatedQueries + ", unavailableEngineCount=" + this.unavailableEngineCount + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.results.hashCode()) * 31 + this.relatedQueries.hashCode()) * 31 + Integer.hashCode(this.unavailableEngineCount);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSearchPage))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.results, ((DesktopSearchPage)paramObject).results) ? false : (!Intrinsics.areEqual(this.relatedQueries, ((DesktopSearchPage)paramObject).relatedQueries) ? false : (!(this.unavailableEngineCount != ((DesktopSearchPage)paramObject).unavailableEngineCount)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchPage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */