package com.aibrowser.desktop.security;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 816)
public final class DesktopBrowserDataResetter$deletePinnedTree$$inlined$sortedByDescending$1<T> implements Comparator {
  public final int compare(T paramT1, T paramT2) {
    DesktopResetNode desktopResetNode = (DesktopResetNode)paramT1;
    Integer integer = Integer.valueOf((desktopResetNode = (DesktopResetNode)paramT2).getPath().getNameCount());
    return ComparisonsKt.compareValues(integer, Integer.valueOf(desktopResetNode.getPath().getNameCount()));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserDataResetter$deletePinnedTree$$inlined$sortedByDescending$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */