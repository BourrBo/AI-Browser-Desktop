package com.aibrowser.desktop.ai;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
public final class DesktopAiContextSelector$relevantWebPassages$$inlined$sortedByDescending$1<T> implements Comparator {
  public final int compare(T paramT1, T paramT2) {
    Pair pair = (Pair)paramT1;
    Integer integer = (Integer)(pair = (Pair)paramT2).getSecond();
    return ComparisonsKt.compareValues(integer, (Integer)pair.getSecond());
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiContextSelector$relevantWebPassages$$inlined$sortedByDescending$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */