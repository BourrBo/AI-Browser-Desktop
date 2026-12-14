package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopGameInputEvent;", "", "<init>", "(Ljava/lang/String;I)V", "POINTER_ENTERED", "POINTER_EXITED", "POINTER_NOT_SUPPORTED", "POINTER_FAILED", "AI Browser:desktop-app"})
public enum DesktopGameInputEvent {
  POINTER_ENTERED, POINTER_EXITED, POINTER_NOT_SUPPORTED, POINTER_FAILED;
  
  static {
    DesktopGameInputEvent[] arrayOfDesktopGameInputEvent;
    (arrayOfDesktopGameInputEvent = new DesktopGameInputEvent[4])[0] = POINTER_ENTERED;
    arrayOfDesktopGameInputEvent[1] = POINTER_EXITED;
    arrayOfDesktopGameInputEvent[2] = POINTER_NOT_SUPPORTED;
    arrayOfDesktopGameInputEvent[3] = POINTER_FAILED;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopGameInputEvent));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopGameInputEvent.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */