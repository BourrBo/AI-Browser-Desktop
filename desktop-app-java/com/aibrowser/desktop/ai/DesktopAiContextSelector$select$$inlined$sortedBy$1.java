package com.aibrowser.desktop.ai;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
public final class DesktopAiContextSelector$select$$inlined$sortedBy$1<T> implements Comparator {
  public final int compare(T paramT1, T paramT2) {
    DesktopDocumentEvidence.Page page = (DesktopDocumentEvidence.Page)paramT2;
    Integer integer = Integer.valueOf((page = (DesktopDocumentEvidence.Page)paramT1).getPageNumber());
    return ComparisonsKt.compareValues(integer, Integer.valueOf(page.getPageNumber()));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiContextSelector$select$$inlined$sortedBy$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */