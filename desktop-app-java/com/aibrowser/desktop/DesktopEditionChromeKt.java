package com.aibrowser.desktop;

import com.aibrowser.core.branding.BrowserEdition;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\036\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\002\b\002\n\002\020\013\n\002\b\003\032\032\020\000\032\0020\0012\006\020\002\032\0020\0032\b\b\002\020\004\032\0020\005H\000\0321\020\006\032\0020\0052\006\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\007\032\0020\b2\n\b\002\020\t\032\004\030\0010\005H\000¢\006\002\020\n¨\006\013"}, d2 = {"desktopEditionChrome", "Lcom/aibrowser/desktop/DesktopEditionChromePolicy;", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "windowWidthDp", "", "desktopEditionPanelWidth", "aiPanel", "", "requestedWidthDp", "(Lcom/aibrowser/core/branding/BrowserEdition;IZLjava/lang/Integer;)I", "AI Browser:desktop-app"})
public final class DesktopEditionChromeKt {
  public static final DesktopEditionChromePolicy desktopEditionChrome(BrowserEdition paramBrowserEdition, int paramInt) {
    Intrinsics.checkNotNullParameter(paramBrowserEdition, "edition");
    switch (WhenMappings.$EnumSwitchMapping$0[paramBrowserEdition.ordinal()]) {
      case 1:
        return new DesktopEditionChromePolicy(true, false, true, false, 54, 36, 50, 40, 30, 36);
      case 2:
        return new DesktopEditionChromePolicy(true, false, true, true, 48, 32, 46, 36, 26, 34);
      case 3:
        return new DesktopEditionChromePolicy(true, false, false, true, 0, 36, 50, 40, 30, 36);
      case 4:
        return new DesktopEditionChromePolicy(false, true, false, true, (paramInt < 960) ? 72 : 224, 0, 46, 36, 40, 34);
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  public static final int desktopEditionPanelWidth(BrowserEdition paramBrowserEdition, int paramInt, boolean paramBoolean, Integer paramInteger) {
    Intrinsics.checkNotNullParameter(paramBrowserEdition, "edition");
    char c = paramBoolean ? 'Ȱ' : 'ż';
    if (paramBrowserEdition == BrowserEdition.ORIGINAL)
      return c; 
    int i = RangesKt.coerceAtLeast(paramInt - desktopEditionChrome(paramBrowserEdition, paramInt).getSidebarWidthDp(), 0);
    paramInt = Math.min(800, RangesKt.coerceAtLeast(i - 200, 0));
    int j = Math.min(320, paramInt);
    return RangesKt.coerceIn((paramInteger != null) ? paramInteger.intValue() : Math.min(c, i * 3 / 5), j, paramInt);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionChromeKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */