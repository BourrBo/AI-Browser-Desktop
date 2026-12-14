package com.aibrowser.desktop.ai;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
public final class DesktopAiContextSelector$select$$inlined$thenBy$1<T> implements Comparator {
  public DesktopAiContextSelector$select$$inlined$thenBy$1(Comparator paramComparator) {}
  
  public final int compare(T paramT1, T paramT2) {
    int i;
    if ((i = this.$this_thenBy.compare(paramT1, paramT2)) != 0)
      return i; 
    Pair pair = (Pair)paramT2;
    Integer integer = Integer.valueOf(((DesktopDocumentEvidence.Page)(pair = (Pair)paramT1).getFirst()).getPageNumber());
    return ComparisonsKt.compareValues(integer, Integer.valueOf(((DesktopDocumentEvidence.Page)pair.getFirst()).getPageNumber()));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiContextSelector$select$$inlined$thenBy$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */