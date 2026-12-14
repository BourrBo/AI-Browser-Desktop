package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\b\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\b¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRecoveryAction;", "", "<init>", "(Ljava/lang/String;I)V", "RECREATE_SESSION", "RESTART_HELPER", "OFFER_REPAIR", "SHOW_ERROR", "IGNORE", "AI Browser:desktop-app"})
public enum DesktopRecoveryAction {
  RECREATE_SESSION, RESTART_HELPER, OFFER_REPAIR, SHOW_ERROR, IGNORE;
  
  static {
    DesktopRecoveryAction[] arrayOfDesktopRecoveryAction;
    (arrayOfDesktopRecoveryAction = new DesktopRecoveryAction[5])[0] = RECREATE_SESSION;
    arrayOfDesktopRecoveryAction[1] = RESTART_HELPER;
    arrayOfDesktopRecoveryAction[2] = OFFER_REPAIR;
    arrayOfDesktopRecoveryAction[3] = SHOW_ERROR;
    arrayOfDesktopRecoveryAction[4] = IGNORE;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopRecoveryAction));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRecoveryAction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */