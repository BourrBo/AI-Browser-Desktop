package com.aibrowser.desktop.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_LOADED", "LOADING", "READY", "FAILED", "AI Browser:desktop-app"})
public enum DesktopAiRuntimeState {
  NOT_LOADED, LOADING, READY, FAILED;
  
  static {
    DesktopAiRuntimeState[] arrayOfDesktopAiRuntimeState;
    (arrayOfDesktopAiRuntimeState = new DesktopAiRuntimeState[4])[0] = NOT_LOADED;
    arrayOfDesktopAiRuntimeState[1] = LOADING;
    arrayOfDesktopAiRuntimeState[2] = READY;
    arrayOfDesktopAiRuntimeState[3] = FAILED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAiRuntimeState));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopAiRuntimeState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */