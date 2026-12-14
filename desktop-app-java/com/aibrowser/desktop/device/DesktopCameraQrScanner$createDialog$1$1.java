package com.aibrowser.desktop.device;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\027\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026¨\006\006"}, d2 = {"com/aibrowser/desktop/device/DesktopCameraQrScanner$createDialog$1$1", "Ljava/awt/event/WindowAdapter;", "windowClosing", "", "event", "Ljava/awt/event/WindowEvent;", "AI Browser:desktop-app"})
public final class DesktopCameraQrScanner$createDialog$1$1 extends WindowAdapter {
  DesktopCameraQrScanner$createDialog$1$1(AtomicBoolean paramAtomicBoolean) {}
  
  public final void windowClosing(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    this.$canceled.set(true);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\DesktopCameraQrScanner$createDialog$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */