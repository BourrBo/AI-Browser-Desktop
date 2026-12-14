package com.aibrowser.desktop.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\017\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\bj\002\b\tj\002\b\nj\002\b\013j\002\b\fj\002\b\rj\002\b\016j\002\b\017¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopPanel;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BOOKMARKS", "HISTORY", "DOWNLOADS", "OFFLINE_PAGES", "WEB_APPS", "SEARCH", "PASSWORDS", "TABS", "SETTINGS", "PAGE_TOOLS", "AI", "AI Browser:desktop-app"})
public enum DesktopPanel {
  NONE, BOOKMARKS, HISTORY, DOWNLOADS, OFFLINE_PAGES, WEB_APPS, SEARCH, PASSWORDS, TABS, SETTINGS, PAGE_TOOLS, AI;
  
  static {
    DesktopPanel[] arrayOfDesktopPanel;
    (arrayOfDesktopPanel = new DesktopPanel[12])[0] = NONE;
    arrayOfDesktopPanel[1] = BOOKMARKS;
    arrayOfDesktopPanel[2] = HISTORY;
    arrayOfDesktopPanel[3] = DOWNLOADS;
    arrayOfDesktopPanel[4] = OFFLINE_PAGES;
    arrayOfDesktopPanel[5] = WEB_APPS;
    arrayOfDesktopPanel[6] = SEARCH;
    arrayOfDesktopPanel[7] = PASSWORDS;
    arrayOfDesktopPanel[8] = TABS;
    arrayOfDesktopPanel[9] = SETTINGS;
    arrayOfDesktopPanel[10] = PAGE_TOOLS;
    arrayOfDesktopPanel[11] = AI;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopPanel));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopPanel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */