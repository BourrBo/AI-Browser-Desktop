package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020\b\n\000\n\002\020\013\n\002\b\024\n\002\030\002\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\003¢\006\004\b\t\020\nJ\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\005HÆ\003J\t\020\024\032\0020\007HÆ\003J\t\020\025\032\0020\003HÆ\003J1\020\026\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\b\b\002\020\b\032\0020\003HÆ\001J\024\020\027\032\0020\0072\b\020\030\032\004\030\0010\001HÖ\004J\n\020\031\032\0020\005HÖ\004J\n\020\032\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\017\020\020R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\021\020\fÊ\001\f\b\034\022\b\b\035\022\004\b\003\020\002¨\006\033"}, d2 = {"Lcom/aibrowser/desktop/document/PdfDocumentContext;", "", "text", "", "pageCount", "", "usedOcr", "", "sourceUrl", "<init>", "(Ljava/lang/String;IZLjava/lang/String;)V", "getText", "()Ljava/lang/String;", "getPageCount", "()I", "getUsedOcr", "()Z", "getSourceUrl", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PdfDocumentContext {
  private final String text;
  
  private final int pageCount;
  
  private final boolean usedOcr;
  
  private final String sourceUrl;
  
  public PdfDocumentContext(String paramString1, int paramInt, boolean paramBoolean, String paramString2) {
    this.text = paramString1;
    this.pageCount = paramInt;
    this.usedOcr = paramBoolean;
    this.sourceUrl = paramString2;
  }
  
  public final String getText() {
    return this.text;
  }
  
  public final int getPageCount() {
    return this.pageCount;
  }
  
  public final boolean getUsedOcr() {
    return this.usedOcr;
  }
  
  public final String getSourceUrl() {
    return this.sourceUrl;
  }
  
  public final String toString() {
    return "PdfDocumentContext(text=" + this.text + ", pageCount=" + this.pageCount + ", usedOcr=" + this.usedOcr + ", sourceUrl=" + this.sourceUrl + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.text.hashCode()) * 31 + Integer.hashCode(this.pageCount)) * 31 + Boolean.hashCode(this.usedOcr)) * 31 + this.sourceUrl.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PdfDocumentContext))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.text, ((PdfDocumentContext)paramObject).text) ? false : ((this.pageCount != ((PdfDocumentContext)paramObject).pageCount) ? false : ((this.usedOcr != ((PdfDocumentContext)paramObject).usedOcr) ? false : (!!Intrinsics.areEqual(this.sourceUrl, ((PdfDocumentContext)paramObject).sourceUrl))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\PdfDocumentContext.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */