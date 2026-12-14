package com.aibrowser.desktop.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\013\b\002\030\0002\b\022\004\022\0020\0000\001B\031\b\002\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bj\002\b\nj\002\b\013j\002\b\fj\002\b\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchCategory;", "", "apiValue", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "getDisplayName", "WEB", "IMAGES", "NEWS", "VIDEOS", "AI Browser:desktop-app"})
public enum DesktopSearchCategory {
  WEB("general", "Web"),
  IMAGES("images", "Images"),
  NEWS("news", "News"),
  VIDEOS("videos", "Videos");
  
  private final String apiValue;
  
  private final String displayName;
  
  DesktopSearchCategory(String paramString1, String paramString2) {
    this.apiValue = paramString1;
    this.displayName = paramString2;
  }
  
  public final String getApiValue() {
    return this.apiValue;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public static EnumEntries<DesktopSearchCategory> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopSearchCategory[] arrayOfDesktopSearchCategory;
    (arrayOfDesktopSearchCategory = new DesktopSearchCategory[4])[0] = WEB;
    arrayOfDesktopSearchCategory[1] = IMAGES;
    arrayOfDesktopSearchCategory[2] = NEWS;
    arrayOfDesktopSearchCategory[3] = VIDEOS;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopSearchCategory));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchCategory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */