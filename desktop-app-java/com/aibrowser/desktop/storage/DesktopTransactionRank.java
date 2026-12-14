package com.aibrowser.desktop.storage;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\005\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/storage/DesktopTransactionRank;", "", "<init>", "(Ljava/lang/String;I)V", "APP_LOCK", "PROFILE", "AI Browser:desktop-app"})
public enum DesktopTransactionRank {
  APP_LOCK, PROFILE;
  
  static {
    DesktopTransactionRank[] arrayOfDesktopTransactionRank;
    (arrayOfDesktopTransactionRank = new DesktopTransactionRank[2])[0] = APP_LOCK;
    arrayOfDesktopTransactionRank[1] = PROFILE;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopTransactionRank));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopTransactionRank.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */