package com.aibrowser.desktop.search;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\f\b\002\030\0002\b\022\004\022\0020\0000\001B\033\b\002\022\b\020\002\032\004\030\0010\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006R\023\020\002\032\004\030\0010\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bj\002\b\nj\002\b\013j\002\b\fj\002\b\rj\002\b\016¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;", "", "apiValue", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "getDisplayName", "ANY", "DAY", "WEEK", "MONTH", "YEAR", "AI Browser:desktop-app"})
public enum DesktopSearchTimeRange {
  ANY(null, "Any time"),
  DAY("day", "Day"),
  WEEK("week", "Week"),
  MONTH("month", "Month"),
  YEAR("year", "Year");
  
  private final String apiValue;
  
  private final String displayName;
  
  DesktopSearchTimeRange(String paramString1, String paramString2) {
    this.apiValue = paramString1;
    this.displayName = paramString2;
  }
  
  public final String getApiValue() {
    return this.apiValue;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public static EnumEntries<DesktopSearchTimeRange> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopSearchTimeRange[] arrayOfDesktopSearchTimeRange;
    (arrayOfDesktopSearchTimeRange = new DesktopSearchTimeRange[5])[0] = ANY;
    arrayOfDesktopSearchTimeRange[1] = DAY;
    arrayOfDesktopSearchTimeRange[2] = WEEK;
    arrayOfDesktopSearchTimeRange[3] = MONTH;
    arrayOfDesktopSearchTimeRange[4] = YEAR;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopSearchTimeRange));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchTimeRange.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */