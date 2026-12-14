package com.aibrowser.desktop.document;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\b\n\002\b\r\n\002\020\013\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B#\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\005¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\005HÆ\003J\t\020\020\032\0020\005HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\005HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\005HÖ\004J\n\020\026\032\0020\027HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\r\020\fÊ\001\f\b\031\022\b\b\032\022\004\b\003\020\002¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextProgress;", "", "stage", "Lcom/aibrowser/desktop/document/PdfContextStage;", "completed", "", "total", "<init>", "(Lcom/aibrowser/desktop/document/PdfContextStage;II)V", "getStage", "()Lcom/aibrowser/desktop/document/PdfContextStage;", "getCompleted", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PdfContextProgress {
  private final PdfContextStage stage;
  
  private final int completed;
  
  private final int total;
  
  public PdfContextProgress(PdfContextStage paramPdfContextStage, int paramInt1, int paramInt2) {
    this.stage = paramPdfContextStage;
    this.completed = paramInt1;
    this.total = paramInt2;
  }
  
  public final PdfContextStage getStage() {
    return this.stage;
  }
  
  public final int getCompleted() {
    return this.completed;
  }
  
  public final int getTotal() {
    return this.total;
  }
  
  public final String toString() {
    return "PdfContextProgress(stage=" + this.stage + ", completed=" + this.completed + ", total=" + this.total + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.stage.hashCode()) * 31 + Integer.hashCode(this.completed)) * 31 + Integer.hashCode(this.total);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PdfContextProgress))
      return false; 
    paramObject = paramObject;
    return (this.stage != ((PdfContextProgress)paramObject).stage) ? false : ((this.completed != ((PdfContextProgress)paramObject).completed) ? false : (!(this.total != ((PdfContextProgress)paramObject).total)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\PdfContextProgress.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */