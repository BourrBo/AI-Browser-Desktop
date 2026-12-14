package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\006\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;", "", "<init>", "(Ljava/lang/String;I)V", "LIVE", "RELEASED", "UNCERTAIN", "AI Browser:desktop-app"})
enum State {
  LIVE, RELEASED, UNCERTAIN;
  
  static {
    State[] arrayOfState;
    (arrayOfState = new State[3])[0] = LIVE;
    arrayOfState[1] = RELEASED;
    arrayOfState[2] = UNCERTAIN;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfState));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\JobContainedProcess$State.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */