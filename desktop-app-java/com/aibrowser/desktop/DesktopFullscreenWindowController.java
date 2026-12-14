package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\002\n\000\n\002\020\013\n\002\b\007\n\002\030\002\n\000\b\001\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\016\020\b\032\0020\t2\006\020\n\032\0020\013J\006\020\f\032\0020\tJ\r\020\r\032\0020\tH\000¢\006\002\b\016J\b\020\017\032\0020\tH\002J\022\020\020\032\0020\t2\b\b\002\020\021\032\0020\013H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\020\020\006\032\004\030\0010\007X\016¢\006\002\n\000Ê\001\f\b\023\022\b\b\024\022\004\b\003\020\000¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/DesktopFullscreenWindowController;", "", "window", "Lcom/aibrowser/desktop/FullscreenWindow;", "<init>", "(Lcom/aibrowser/desktop/FullscreenWindow;)V", "snapshot", "Lcom/aibrowser/desktop/NativeWindowSnapshot;", "setFullscreen", "", "enabled", "", "restore", "restoreForPrivacy", "restoreForPrivacy$AI_Browser_desktop_app", "enter", "exit", "activate", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopFullscreenWindowController {
  private final FullscreenWindow window;
  
  private NativeWindowSnapshot snapshot;
  
  @JvmField
  public static final int $stable = 8;
  
  public DesktopFullscreenWindowController(FullscreenWindow paramFullscreenWindow) {
    this.window = paramFullscreenWindow;
  }
  
  public final void setFullscreen(boolean paramBoolean) {
    // Byte code:
    //   0: iload_1
    //   1: aload_0
    //   2: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/DesktopFullscreenWindowController;)Lkotlin/jvm/functions/Function0;
    //   7: invokestatic access$onEventDispatchThread : (Lkotlin/jvm/functions/Function0;)V
    //   10: return
  }
  
  public final void restoreForPrivacy$AI_Browser_desktop_app() {
    DesktopFullscreenWindowControllerKt.access$onEventDispatchThread(this::restoreForPrivacy$lambda$0);
  }
  
  private static final Unit setFullscreen$lambda$0(boolean paramBoolean, DesktopFullscreenWindowController paramDesktopFullscreenWindowController) {
    if (paramBoolean) {
      DesktopFullscreenWindowController desktopFullscreenWindowController;
      if ((desktopFullscreenWindowController = paramDesktopFullscreenWindowController).snapshot == null) {
        desktopFullscreenWindowController.snapshot = desktopFullscreenWindowController.window.captureSnapshot();
        desktopFullscreenWindowController.window.applyBorderlessFullscreen();
        desktopFullscreenWindowController.window.showAndFocus();
      } 
    } else {
      paramBoolean = true;
      paramBoolean = false;
      boolean bool = true;
      DesktopFullscreenWindowController desktopFullscreenWindowController;
      if ((desktopFullscreenWindowController = desktopFullscreenWindowController = paramDesktopFullscreenWindowController).snapshot == null) {
      
      } else {
        NativeWindowSnapshot nativeWindowSnapshot;
        desktopFullscreenWindowController.window.restore(nativeWindowSnapshot);
        desktopFullscreenWindowController.snapshot = null;
        if (bool)
          desktopFullscreenWindowController.window.showAndFocus(); 
      } 
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit restoreForPrivacy$lambda$0(DesktopFullscreenWindowController paramDesktopFullscreenWindowController) {
    if (paramDesktopFullscreenWindowController.snapshot != null) {
      NativeWindowSnapshot nativeWindowSnapshot = paramDesktopFullscreenWindowController.snapshot;
      if (paramDesktopFullscreenWindowController.window.restoreWithoutActivation(nativeWindowSnapshot))
        paramDesktopFullscreenWindowController.snapshot = null; 
    } else {
    
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopFullscreenWindowController.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */