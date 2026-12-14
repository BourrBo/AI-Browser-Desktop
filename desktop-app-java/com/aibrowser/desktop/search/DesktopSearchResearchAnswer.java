package com.aibrowser.desktop.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020 \n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\035\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005¢\006\004\b\007\020\bJ\t\020\r\032\0020\003HÆ\003J\017\020\016\032\b\022\004\022\0020\0060\005HÆ\003J#\020\017\032\0020\0002\b\b\002\020\002\032\0020\0032\016\b\002\020\004\032\b\022\004\022\0020\0060\005HÆ\001J\024\020\020\032\0020\0212\b\020\022\032\004\030\0010\001HÖ\004J\n\020\023\032\0020\024HÖ\004J\n\020\025\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\013\020\fÊ\001\f\b\027\022\b\b\030\022\004\b\003\020\000¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;", "", "text", "", "citations", "", "Lcom/aibrowser/desktop/search/DesktopSearchCitation;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getCitations", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchResearchAnswer {
  private final String text;
  
  private final List<DesktopSearchCitation> citations;
  
  @JvmField
  public static final int $stable = 8;
  
  public DesktopSearchResearchAnswer(String paramString, List<DesktopSearchCitation> paramList) {
    this.text = paramString;
    this.citations = paramList;
  }
  
  public final String getText() {
    return this.text;
  }
  
  public final List<DesktopSearchCitation> getCitations() {
    return this.citations;
  }
  
  public final String toString() {
    return "DesktopSearchResearchAnswer(text=" + this.text + ", citations=" + this.citations + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.text.hashCode()) * 31 + this.citations.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSearchResearchAnswer))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.text, ((DesktopSearchResearchAnswer)paramObject).text) ? false : (!!Intrinsics.areEqual(this.citations, ((DesktopSearchResearchAnswer)paramObject).citations));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchResearchAnswer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */