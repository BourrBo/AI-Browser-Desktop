package com.aibrowser.desktop;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\004\n\002\020\b\n\002\b\"\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001BW\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\b\022\006\020\t\032\0020\b\022\006\020\n\032\0020\b\022\006\020\013\032\0020\b\022\006\020\f\032\0020\b\022\006\020\r\032\0020\b¢\006\004\b\016\020\017J\t\020\034\032\0020\003HÆ\003J\t\020\035\032\0020\003HÆ\003J\t\020\036\032\0020\003HÆ\003J\t\020\037\032\0020\003HÆ\003J\t\020 \032\0020\bHÆ\003J\t\020!\032\0020\bHÆ\003J\t\020\"\032\0020\bHÆ\003J\t\020#\032\0020\bHÆ\003J\t\020$\032\0020\bHÆ\003J\t\020%\032\0020\bHÆ\003Jm\020&\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\b2\b\b\002\020\t\032\0020\b2\b\b\002\020\n\032\0020\b2\b\b\002\020\013\032\0020\b2\b\b\002\020\f\032\0020\b2\b\b\002\020\r\032\0020\bHÆ\001J\024\020'\032\0020\0032\b\020(\032\004\030\0010\001HÖ\004J\n\020)\032\0020\bHÖ\004J\n\020*\032\0020+HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\020\020\021R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\022\020\021R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\023\020\021R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\024\020\021R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\025\020\026R\021\020\t\032\0020\b¢\006\b\n\000\032\004\b\027\020\026R\021\020\n\032\0020\b¢\006\b\n\000\032\004\b\030\020\026R\021\020\013\032\0020\b¢\006\b\n\000\032\004\b\031\020\026R\021\020\f\032\0020\b¢\006\b\n\000\032\004\b\032\020\026R\021\020\r\032\0020\b¢\006\b\n\000\032\004\b\033\020\026Ê\001\f\b-\022\b\b.\022\004\b\003\020\002¨\006,"}, d2 = {"Lcom/aibrowser/desktop/DesktopEditionChromePolicy;", "", "horizontalTabs", "", "verticalTabs", "navigationRail", "rightAiPanel", "sidebarWidthDp", "", "tabStripHeightDp", "toolbarHeightDp", "addressHeightDp", "tabHeightDp", "toolbarButtonSizeDp", "<init>", "(ZZZZIIIIII)V", "getHorizontalTabs", "()Z", "getVerticalTabs", "getNavigationRail", "getRightAiPanel", "getSidebarWidthDp", "()I", "getTabStripHeightDp", "getToolbarHeightDp", "getAddressHeightDp", "getTabHeightDp", "getToolbarButtonSizeDp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopEditionChromePolicy {
  private final boolean horizontalTabs;
  
  private final boolean verticalTabs;
  
  private final boolean navigationRail;
  
  private final boolean rightAiPanel;
  
  private final int sidebarWidthDp;
  
  private final int tabStripHeightDp;
  
  private final int toolbarHeightDp;
  
  private final int addressHeightDp;
  
  private final int tabHeightDp;
  
  private final int toolbarButtonSizeDp;
  
  public DesktopEditionChromePolicy(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, int paramInt1, int paramInt2, int paramInt3, int paramInt4, int paramInt5, int paramInt6) {
    this.horizontalTabs = paramBoolean1;
    this.verticalTabs = paramBoolean2;
    this.navigationRail = paramBoolean3;
    this.rightAiPanel = paramBoolean4;
    this.sidebarWidthDp = paramInt1;
    this.tabStripHeightDp = paramInt2;
    this.toolbarHeightDp = paramInt3;
    this.addressHeightDp = paramInt4;
    this.tabHeightDp = paramInt5;
    this.toolbarButtonSizeDp = paramInt6;
  }
  
  public final boolean getHorizontalTabs() {
    return this.horizontalTabs;
  }
  
  public final boolean getVerticalTabs() {
    return this.verticalTabs;
  }
  
  public final boolean getNavigationRail() {
    return this.navigationRail;
  }
  
  public final boolean getRightAiPanel() {
    return this.rightAiPanel;
  }
  
  public final int getSidebarWidthDp() {
    return this.sidebarWidthDp;
  }
  
  public final int getTabStripHeightDp() {
    return this.tabStripHeightDp;
  }
  
  public final int getToolbarHeightDp() {
    return this.toolbarHeightDp;
  }
  
  public final int getAddressHeightDp() {
    return this.addressHeightDp;
  }
  
  public final int getTabHeightDp() {
    return this.tabHeightDp;
  }
  
  public final int getToolbarButtonSizeDp() {
    return this.toolbarButtonSizeDp;
  }
  
  public final String toString() {
    return "DesktopEditionChromePolicy(horizontalTabs=" + this.horizontalTabs + ", verticalTabs=" + this.verticalTabs + ", navigationRail=" + this.navigationRail + ", rightAiPanel=" + this.rightAiPanel + ", sidebarWidthDp=" + this.sidebarWidthDp + ", tabStripHeightDp=" + this.tabStripHeightDp + ", toolbarHeightDp=" + this.toolbarHeightDp + ", addressHeightDp=" + this.addressHeightDp + ", tabHeightDp=" + this.tabHeightDp + ", toolbarButtonSizeDp=" + this.toolbarButtonSizeDp + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = Boolean.hashCode(this.horizontalTabs)) * 31 + Boolean.hashCode(this.verticalTabs)) * 31 + Boolean.hashCode(this.navigationRail)) * 31 + Boolean.hashCode(this.rightAiPanel)) * 31 + Integer.hashCode(this.sidebarWidthDp)) * 31 + Integer.hashCode(this.tabStripHeightDp)) * 31 + Integer.hashCode(this.toolbarHeightDp)) * 31 + Integer.hashCode(this.addressHeightDp)) * 31 + Integer.hashCode(this.tabHeightDp)) * 31 + Integer.hashCode(this.toolbarButtonSizeDp);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopEditionChromePolicy))
      return false; 
    paramObject = paramObject;
    return (this.horizontalTabs != ((DesktopEditionChromePolicy)paramObject).horizontalTabs) ? false : ((this.verticalTabs != ((DesktopEditionChromePolicy)paramObject).verticalTabs) ? false : ((this.navigationRail != ((DesktopEditionChromePolicy)paramObject).navigationRail) ? false : ((this.rightAiPanel != ((DesktopEditionChromePolicy)paramObject).rightAiPanel) ? false : ((this.sidebarWidthDp != ((DesktopEditionChromePolicy)paramObject).sidebarWidthDp) ? false : ((this.tabStripHeightDp != ((DesktopEditionChromePolicy)paramObject).tabStripHeightDp) ? false : ((this.toolbarHeightDp != ((DesktopEditionChromePolicy)paramObject).toolbarHeightDp) ? false : ((this.addressHeightDp != ((DesktopEditionChromePolicy)paramObject).addressHeightDp) ? false : ((this.tabHeightDp != ((DesktopEditionChromePolicy)paramObject).tabHeightDp) ? false : (!(this.toolbarButtonSizeDp != ((DesktopEditionChromePolicy)paramObject).toolbarButtonSizeDp))))))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionChromePolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */