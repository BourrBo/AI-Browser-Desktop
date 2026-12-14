package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020\b\n\000\n\002\020\013\n\002\b\021\n\002\030\002\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\005HÆ\003J\t\020\022\032\0020\007HÆ\003J'\020\023\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\007HÆ\001J\024\020\024\032\0020\0072\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\005HÖ\004J\n\020\027\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\002¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/document/PdfEmbeddedText;", "", "text", "", "pageCount", "", "requiresOcr", "", "<init>", "(Ljava/lang/String;IZ)V", "getText", "()Ljava/lang/String;", "getPageCount", "()I", "getRequiresOcr", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PdfEmbeddedText {
  private final String text;
  
  private final int pageCount;
  
  private final boolean requiresOcr;
  
  public PdfEmbeddedText(String paramString, int paramInt, boolean paramBoolean) {
    this.text = paramString;
    this.pageCount = paramInt;
    this.requiresOcr = paramBoolean;
  }
  
  public final String getText() {
    return this.text;
  }
  
  public final int getPageCount() {
    return this.pageCount;
  }
  
  public final boolean getRequiresOcr() {
    return this.requiresOcr;
  }
  
  public final String toString() {
    return "PdfEmbeddedText(text=" + this.text + ", pageCount=" + this.pageCount + ", requiresOcr=" + this.requiresOcr + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.text.hashCode()) * 31 + Integer.hashCode(this.pageCount)) * 31 + Boolean.hashCode(this.requiresOcr);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PdfEmbeddedText))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.text, ((PdfEmbeddedText)paramObject).text) ? false : ((this.pageCount != ((PdfEmbeddedText)paramObject).pageCount) ? false : (!(this.requiresOcr != ((PdfEmbeddedText)paramObject).requiresOcr)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\PdfEmbeddedText.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */