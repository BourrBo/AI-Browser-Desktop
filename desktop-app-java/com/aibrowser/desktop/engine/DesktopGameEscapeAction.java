package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopGameEscapeAction;", "", "<init>", "(Ljava/lang/String;I)V", "RELEASE_POINTER", "EXIT_GAME_MODE", "EXIT_PAGE_FULLSCREEN", "NONE", "AI Browser:desktop-app"})
public enum DesktopGameEscapeAction {
  RELEASE_POINTER, EXIT_GAME_MODE, EXIT_PAGE_FULLSCREEN, NONE;
  
  static {
    DesktopGameEscapeAction[] arrayOfDesktopGameEscapeAction;
    (arrayOfDesktopGameEscapeAction = new DesktopGameEscapeAction[4])[0] = RELEASE_POINTER;
    arrayOfDesktopGameEscapeAction[1] = EXIT_GAME_MODE;
    arrayOfDesktopGameEscapeAction[2] = EXIT_PAGE_FULLSCREEN;
    arrayOfDesktopGameEscapeAction[3] = NONE;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopGameEscapeAction));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopGameEscapeAction.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */