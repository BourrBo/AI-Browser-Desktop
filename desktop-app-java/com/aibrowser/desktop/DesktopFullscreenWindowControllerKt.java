package com.aibrowser.desktop;

import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import java.awt.EventQueue;
import java.awt.Point;
import java.awt.Rectangle;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000.\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\002\n\002\020\002\n\000\n\002\030\002\n\000\032\032\020\000\032\004\030\0010\0012\006\020\002\032\0020\0012\006\020\003\032\0020\001H\000\032\f\020\004\032\0020\005*\0020\001H\002\032\f\020\004\032\0020\006*\0020\007H\002\032\f\020\004\032\0020\b*\0020\tH\002\032\f\020\n\032\0020\007*\0020\006H\002\032\026\020\013\032\0020\f2\f\020\r\032\b\022\004\022\0020\f0\016H\002¨\006\017"}, d2 = {"privacyWindowPlacement", "Lcom/aibrowser/desktop/NativeWindowPlacement;", "saved", "current", "toNative", "Lcom/sun/jna/platform/win32/WinUser$WINDOWPLACEMENT;", "Lcom/sun/jna/platform/win32/WinDef$POINT;", "Ljava/awt/Point;", "Lcom/sun/jna/platform/win32/WinDef$RECT;", "Ljava/awt/Rectangle;", "toPoint", "onEventDispatchThread", "", "action", "Lkotlin/Function0;", "AI Browser:desktop-app"})
public final class DesktopFullscreenWindowControllerKt {
  private static final WinDef.POINT toNative(Point paramPoint) {
    return new WinDef.POINT(paramPoint.x, paramPoint.y);
  }
  
  private static final void onEventDispatchThread$lambda$0(Function0 paramFunction0) {
    paramFunction0.invoke();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopFullscreenWindowControllerKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */