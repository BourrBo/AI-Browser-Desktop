package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER_LAUNCHED", "LIVE", "ACKNOWLEDGED_RELEASED", "UNCERTAIN", "AI Browser:desktop-app"})
enum ReleaseState {
  NEVER_LAUNCHED, LIVE, ACKNOWLEDGED_RELEASED, UNCERTAIN;
  
  static {
    ReleaseState[] arrayOfReleaseState;
    (arrayOfReleaseState = new ReleaseState[4])[0] = NEVER_LAUNCHED;
    arrayOfReleaseState[1] = LIVE;
    arrayOfReleaseState[2] = ACKNOWLEDGED_RELEASED;
    arrayOfReleaseState[3] = UNCERTAIN;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfReleaseState));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2HostProcess$ReleaseState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */