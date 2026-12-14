package com.aibrowser.desktop;

import java.awt.Window;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\006*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\007\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\b\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\t\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\n\032\0020\0032\006\020\004\032\0020\005H\026¨\006\013"}, d2 = {"com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$listener$1", "Ljava/awt/event/WindowAdapter;", "windowActivated", "", "event", "Ljava/awt/event/WindowEvent;", "windowDeactivated", "windowIconified", "windowDeiconified", "windowOpened", "windowClosing", "AI Browser:desktop-app"})
public final class MainKt$InstallWindowLifecycle$1$1$listener$1 extends WindowAdapter {
  MainKt$InstallWindowLifecycle$1$1$listener$1(DesktopPrivacyForeground paramDesktopPrivacyForeground, AtomicLong paramAtomicLong, Ref.BooleanRef paramBooleanRef1, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, Ref.BooleanRef paramBooleanRef2, Ref.LongRef paramLongRef, Window paramWindow) {}
  
  public final void windowActivated(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    MainKt.access$InstallWindowLifecycle$lambda$0$0$refreshForeground(this.$foreground, this.$foregroundOrder);
  }
  
  public final void windowDeactivated(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    MainKt.access$InstallWindowLifecycle$lambda$0$0$refreshForeground(this.$foreground, this.$foregroundOrder);
  }
  
  public final void windowIconified(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    this.$visible.element = false;
    MainKt.access$InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
  }
  
  public final void windowDeiconified(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    this.$visible.element = true;
    this.$active.element = this.$window.isActive();
    MainKt.access$InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
  }
  
  public final void windowOpened(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    this.$visible.element = true;
    this.$active.element = this.$window.isActive();
    MainKt.access$InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
  }
  
  public final void windowClosing(WindowEvent paramWindowEvent) {
    Intrinsics.checkNotNullParameter(paramWindowEvent, "event");
    this.$visible.element = false;
    MainKt.access$InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$InstallWindowLifecycle$1$1$listener$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */