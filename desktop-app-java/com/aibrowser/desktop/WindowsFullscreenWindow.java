package com.aibrowser.desktop;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import java.awt.Frame;
import java.awt.Rectangle;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\030\002\n\000\n\002\020\002\n\002\b\003\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\002\b\b\n\002\030\002\n\000\b\001\030\000 #2\0020\001:\001#B\031\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005¢\006\004\b\006\020\007J\b\020\016\032\0020\017H\026J\b\020\020\032\0020\021H\026J\020\020\022\032\0020\0212\006\020\023\032\0020\017H\026J\020\020\024\032\0020\0252\006\020\023\032\0020\017H\026J\b\020\026\032\0020\021H\026J\b\020\027\032\0020\030H\002J\b\020\031\032\0020\032H\002J\020\020\033\032\0020\0342\006\020\035\032\0020\034H\002J\030\020\036\032\0020\0212\006\020\035\032\0020\0342\006\020\037\032\0020\034H\002J\b\020 \032\0020\021H\002J\020\020!\032\0020\0212\006\020\"\032\0020\025H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\b\032\0020\tX\004¢\006\002\n\000R\024\020\n\032\0020\013X\004¢\006\b\n\000\032\004\b\f\020\rÊ\001\f\b%\022\b\b&\022\004\b\003\020\000¨\006$"}, d2 = {"Lcom/aibrowser/desktop/WindowsFullscreenWindow;", "Lcom/aibrowser/desktop/FullscreenWindow;", "frame", "Ljava/awt/Frame;", "user32", "Lcom/sun/jna/platform/win32/User32;", "<init>", "(Ljava/awt/Frame;Lcom/sun/jna/platform/win32/User32;)V", "nativeWindow", "Lcom/sun/jna/platform/win32/WinDef$HWND;", "hwnd", "", "getHwnd", "()J", "captureSnapshot", "Lcom/aibrowser/desktop/NativeWindowSnapshot;", "applyBorderlessFullscreen", "", "restore", "snapshot", "restoreWithoutActivation", "", "showAndFocus", "activeMonitorBounds", "Ljava/awt/Rectangle;", "readPlacement", "Lcom/aibrowser/desktop/NativeWindowPlacement;", "getWindowLong", "", "index", "setWindowLong", "value", "requireValidWindow", "requireNativeCall", "success", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsFullscreenWindow implements FullscreenWindow {
  private final Frame frame;
  
  private final User32 user32;
  
  private final WinDef.HWND nativeWindow;
  
  private final long hwnd;
  
  private WindowsFullscreenWindow(Frame paramFrame, User32 paramUser32) {
    this.frame = paramFrame;
    this.user32 = paramUser32;
    this.nativeWindow = new WinDef.HWND(Native.getWindowPointer(this.frame));
    this.hwnd = Pointer.nativeValue(this.nativeWindow.getPointer());
    WindowsFullscreenWindow windowsFullscreenWindow;
    if (!(((windowsFullscreenWindow = this).hwnd != 0L && this.user32.IsWindow(this.nativeWindow)) ? 1 : 0)) {
      String str = "Desktop window does not expose a valid HWND.";
      throw new IllegalArgumentException(str.toString());
    } 
  }
  
  public final NativeWindowSnapshot captureSnapshot() {
    requireValidWindow();
    Intrinsics.checkNotNullExpressionValue(this.frame.getBounds(), "getBounds(...)");
    return new NativeWindowSnapshot(getWindowLong(-16), getWindowLong(-20), readPlacement(), this.frame.getBounds());
  }
  
  public final void applyBorderlessFullscreen() {
    String str;
    requireValidWindow();
    WindowsFullscreenWindow windowsFullscreenWindow;
    WinUser.HMONITOR hMONITOR = (windowsFullscreenWindow = this).user32.MonitorFromWindow(windowsFullscreenWindow.nativeWindow, 2);
    if (!((Pointer.nativeValue(((hMONITOR = (windowsFullscreenWindow = this).user32.MonitorFromWindow(windowsFullscreenWindow.nativeWindow, 2)) != null) ? (hMONITOR = (windowsFullscreenWindow = this).user32.MonitorFromWindow(windowsFullscreenWindow.nativeWindow, 2)).getPointer() : null) != 0L) ? 1 : 0)) {
      str = "Desktop window is not associated with a monitor.";
      throw new IllegalArgumentException(str.toString());
    } 
    WinUser.MONITORINFO mONITORINFO = new WinUser.MONITORINFO();
    requireNativeCall(((WindowsFullscreenWindow)str).user32.GetMonitorInfo(hMONITOR, mONITORINFO).booleanValue());
    Intrinsics.checkNotNullExpressionValue(mONITORINFO.rcMonitor.toRectangle(), "toRectangle(...)");
    Rectangle rectangle = mONITORINFO.rcMonitor.toRectangle();
    setWindowLong(-16, getWindowLong(-16) & 0xFF30FFFF);
    setWindowLong(-20, getWindowLong(-20) & 0xFFFDFCFE);
    requireNativeCall(this.user32.SetWindowPos(this.nativeWindow, null, rectangle.x, rectangle.y, rectangle.width, rectangle.height, 548));
  }
  
  public final void restore(NativeWindowSnapshot paramNativeWindowSnapshot) {
    Intrinsics.checkNotNullParameter(paramNativeWindowSnapshot, "snapshot");
    requireValidWindow();
    setWindowLong(-16, paramNativeWindowSnapshot.getStyle());
    setWindowLong(-20, paramNativeWindowSnapshot.getExtendedStyle());
    requireNativeCall(this.user32.SetWindowPos(this.nativeWindow, null, 0, 0, 0, 0, 551));
    requireNativeCall(this.user32.SetWindowPlacement(this.nativeWindow, DesktopFullscreenWindowControllerKt.access$toNative(paramNativeWindowSnapshot.getPlacement())).booleanValue());
    this.frame.setBounds(paramNativeWindowSnapshot.getAwtBounds());
    this.frame.invalidate();
    this.frame.validate();
    requireNativeCall(this.user32.SetWindowPlacement(this.nativeWindow, DesktopFullscreenWindowControllerKt.access$toNative(paramNativeWindowSnapshot.getPlacement())).booleanValue());
  }
  
  public final boolean restoreWithoutActivation(NativeWindowSnapshot paramNativeWindowSnapshot) {
    Intrinsics.checkNotNullParameter(paramNativeWindowSnapshot, "snapshot");
    requireValidWindow();
    NativeWindowPlacement nativeWindowPlacement2 = readPlacement();
    NativeWindowPlacement nativeWindowPlacement1;
    Intrinsics.checkNotNullParameter(nativeWindowPlacement1 = paramNativeWindowSnapshot.getPlacement(), "saved");
    Intrinsics.checkNotNullParameter(nativeWindowPlacement2, "current");
    Integer[] arrayOfInteger;
    (arrayOfInteger = new Integer[4])[0] = Integer.valueOf(2);
    arrayOfInteger[1] = Integer.valueOf(6);
    arrayOfInteger[2] = Integer.valueOf(7);
    arrayOfInteger[3] = Integer.valueOf(11);
    boolean bool = ((nativeWindowPlacement1 = (NativeWindowPlacement)(SetsKt.setOf((Object[])arrayOfInteger).contains(Integer.valueOf(nativeWindowPlacement2.getShowCommand())) ? null : NativeWindowPlacement.copy$default$6158598c(nativeWindowPlacement1, 0, (nativeWindowPlacement1.getShowCommand() == 3) ? 8 : 4, null, null, null, 29))) == null) ? true : false;
    setWindowLong(-16, paramNativeWindowSnapshot.getStyle() | bool);
    setWindowLong(-20, paramNativeWindowSnapshot.getExtendedStyle());
    requireNativeCall(this.user32.SetWindowPos(this.nativeWindow, null, 0, 0, 0, 0, 567));
    if (nativeWindowPlacement1 == null)
      return false; 
    requireNativeCall(this.user32.SetWindowPlacement(this.nativeWindow, DesktopFullscreenWindowControllerKt.access$toNative(nativeWindowPlacement1)).booleanValue());
    this.frame.invalidate();
    this.frame.repaint();
    return true;
  }
  
  public final void showAndFocus() {
    requireValidWindow();
    this.frame.toFront();
    this.frame.requestFocus();
    this.user32.SetForegroundWindow(this.nativeWindow);
  }
  
  private final NativeWindowPlacement readPlacement() {
    WinUser.WINDOWPLACEMENT wINDOWPLACEMENT1;
    WinUser.WINDOWPLACEMENT wINDOWPLACEMENT2;
    (wINDOWPLACEMENT2 = wINDOWPLACEMENT1 = new WinUser.WINDOWPLACEMENT()).length = wINDOWPLACEMENT2.size();
    wINDOWPLACEMENT1 = wINDOWPLACEMENT1;
    requireNativeCall(this.user32.GetWindowPlacement(this.nativeWindow, wINDOWPLACEMENT1).booleanValue());
    Intrinsics.checkNotNullExpressionValue(wINDOWPLACEMENT1.ptMinPosition, "ptMinPosition");
    Intrinsics.checkNotNullExpressionValue(wINDOWPLACEMENT1.ptMaxPosition, "ptMaxPosition");
    Intrinsics.checkNotNullExpressionValue(wINDOWPLACEMENT1.rcNormalPosition.toRectangle(), "toRectangle(...)");
    return new NativeWindowPlacement(wINDOWPLACEMENT1.flags, wINDOWPLACEMENT1.showCmd, DesktopFullscreenWindowControllerKt.access$toPoint(wINDOWPLACEMENT1.ptMinPosition), DesktopFullscreenWindowControllerKt.access$toPoint(wINDOWPLACEMENT1.ptMaxPosition), wINDOWPLACEMENT1.rcNormalPosition.toRectangle());
  }
  
  private final int getWindowLong(int paramInt) {
    Native.setLastError(0);
    paramInt = this.user32.GetWindowLong(this.nativeWindow, paramInt);
    int i = Native.getLastError();
    if (paramInt == 0 && i != 0)
      throw new Win32Exception(i); 
    return paramInt;
  }
  
  private final void setWindowLong(int paramInt1, int paramInt2) {
    Native.setLastError(0);
    paramInt1 = this.user32.SetWindowLong(this.nativeWindow, paramInt1, paramInt2);
    paramInt2 = Native.getLastError();
    if (paramInt1 == 0 && paramInt2 != 0)
      throw new Win32Exception(paramInt2); 
  }
  
  private final void requireValidWindow() {
    if (!this.user32.IsWindow(this.nativeWindow)) {
      String str = "Desktop fullscreen HWND is no longer valid.";
      throw new IllegalArgumentException(str.toString());
    } 
  }
  
  private static void requireNativeCall(boolean paramBoolean) {
    if (!paramBoolean)
      throw new Win32Exception(Native.getLastError()); 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\005XT¢\006\002\n\000R\016\020\t\032\0020\005XT¢\006\002\n\000¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/WindowsFullscreenWindow$Companion;", "", "<init>", "()V", "WINDOW_EDGE", "", "CLIENT_EDGE", "DIALOG_MODAL_FRAME", "STATIC_EDGE", "BORDER_EXTENDED_STYLE_MASK", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\WindowsFullscreenWindow.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */