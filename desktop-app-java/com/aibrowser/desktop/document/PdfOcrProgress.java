package com.aibrowser.desktop.document;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\002\b\n\n\002\020\013\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006J\t\020\n\032\0020\003HÆ\003J\t\020\013\032\0020\003HÆ\003J\035\020\f\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\003HÆ\001J\024\020\r\032\0020\0162\b\020\017\032\004\030\0010\001HÖ\004J\n\020\020\032\0020\003HÖ\004J\n\020\021\032\0020\022HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bÊ\001\f\b\024\022\b\b\025\022\004\b\003\020\002¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/document/PdfOcrProgress;", "", "completedPages", "", "totalPages", "<init>", "(II)V", "getCompletedPages", "()I", "getTotalPages", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PdfOcrProgress {
  private final int completedPages;
  
  private final int totalPages;
  
  public PdfOcrProgress(int paramInt1, int paramInt2) {
    this.completedPages = paramInt1;
    this.totalPages = paramInt2;
  }
  
  public final int getCompletedPages() {
    return this.completedPages;
  }
  
  public final int getTotalPages() {
    return this.totalPages;
  }
  
  public final String toString() {
    return "PdfOcrProgress(completedPages=" + this.completedPages + ", totalPages=" + this.totalPages + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Integer.hashCode(this.completedPages)) * 31 + Integer.hashCode(this.totalPages);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PdfOcrProgress))
      return false; 
    paramObject = paramObject;
    return (this.completedPages != ((PdfOcrProgress)paramObject).completedPages) ? false : (!(this.totalPages != ((PdfOcrProgress)paramObject).totalPages));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\PdfOcrProgress.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */