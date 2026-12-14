package com.aibrowser.desktop;

import androidx.compose.runtime.DisposableEffectResult;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\021\n\000\n\002\030\002\n\000\n\002\020\002\n\000*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026¨\006\004¸\006\000"}, d2 = {"androidx/compose/runtime/DisposableEffectScope$onDispose$1", "Landroidx/compose/runtime/DisposableEffectResult;", "dispose", "", "runtime"})
public final class MainKt$main$lambda$0$11$0$$inlined$onDispose$1 implements DisposableEffectResult {
  public MainKt$main$lambda$0$11$0$$inlined$onDispose$1(AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, DesktopBrowserController paramDesktopBrowserController) {}
  
  public final void dispose() {
    this.$sensitiveRegistration$inlined.close();
    this.$owners$inlined.close();
    this.$controller$inlined.close();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$lambda$0$11$0$$inlined$onDispose$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */