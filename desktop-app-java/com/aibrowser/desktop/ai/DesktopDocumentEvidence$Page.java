package com.aibrowser.desktop.ai;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020 \n\002\020\016\n\002\b\r\n\002\020\013\n\002\b\004\n\002\030\002\n\000\b\b\030\0002\0020\001B\035\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005¢\006\004\b\007\020\bJ\t\020\020\032\0020\003HÆ\003J\017\020\021\032\b\022\004\022\0020\0060\005HÆ\003J#\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\016\b\002\020\004\032\b\022\004\022\0020\0060\005HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\003HÖ\004J\n\020\027\032\0020\006HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\r\032\0020\0068F¢\006\006\032\004\b\016\020\017Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence$Page;", "", "pageNumber", "", "passages", "", "", "<init>", "(ILjava/util/List;)V", "getPageNumber", "()I", "getPassages", "()Ljava/util/List;", "text", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Page {
  private final int pageNumber;
  
  private final List<String> passages;
  
  public Page(int paramInt, List<String> paramList) {
    this.pageNumber = paramInt;
    this.passages = paramList;
  }
  
  public final int getPageNumber() {
    return this.pageNumber;
  }
  
  public final List<String> getPassages() {
    return this.passages;
  }
  
  public final String getText() {
    return CollectionsKt.joinToString$default(this.passages, "\n", null, null, 0, null, null, 62, null);
  }
  
  public final String toString() {
    return "Page(pageNumber=" + this.pageNumber + ", passages=" + this.passages + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Integer.hashCode(this.pageNumber)) * 31 + this.passages.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Page))
      return false; 
    paramObject = paramObject;
    return (this.pageNumber != ((Page)paramObject).pageNumber) ? false : (!!Intrinsics.areEqual(this.passages, ((Page)paramObject).passages));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopDocumentEvidence$Page.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */