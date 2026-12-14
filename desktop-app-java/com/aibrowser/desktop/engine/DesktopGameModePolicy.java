package com.aibrowser.desktop.engine;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\002\b\b\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\0052\006\020\007\032\0020\005J&\020\b\032\0020\0052\006\020\t\032\0020\0052\006\020\n\032\0020\0052\006\020\013\032\0020\0052\006\020\f\032\0020\005J\036\020\r\032\0020\0162\006\020\017\032\0020\0052\006\020\006\032\0020\0052\006\020\007\032\0020\005Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\002¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopGameModePolicy;", "", "<init>", "()V", "windowFullscreen", "", "gameModeEnabled", "pageFullscreen", "keepWebSurfaceMounted", "webPageSelected", "crashed", "searchPanelVisible", "fullscreen", "escapeAction", "Lcom/aibrowser/desktop/engine/DesktopGameEscapeAction;", "pointerLocked", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopGameModePolicy {
  public static final DesktopGameModePolicy INSTANCE = new DesktopGameModePolicy();
  
  public static boolean keepWebSurfaceMounted(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
    return (paramBoolean1 && !paramBoolean2 && (paramBoolean4 || !paramBoolean3));
  }
  
  public static DesktopGameEscapeAction escapeAction(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3) {
    return paramBoolean1 ? DesktopGameEscapeAction.RELEASE_POINTER : (paramBoolean2 ? DesktopGameEscapeAction.EXIT_GAME_MODE : (paramBoolean3 ? DesktopGameEscapeAction.EXIT_PAGE_FULLSCREEN : DesktopGameEscapeAction.NONE));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopGameModePolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */