package com.aibrowser.desktop;

import androidx.compose.runtime.DisposableEffectResult;
import javax.swing.SwingUtilities;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\021\n\000\n\002\030\002\n\000\n\002\020\002\n\000*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026¨\006\004¸\006\000"}, d2 = {"androidx/compose/runtime/DisposableEffectScope$onDispose$1", "Landroidx/compose/runtime/DisposableEffectResult;", "dispose", "", "runtime"})
public final class DesktopBrowserAppKt$ChromiumSurface$lambda$6$0$$inlined$onDispose$1 implements DisposableEffectResult {
  public DesktopBrowserAppKt$ChromiumSurface$lambda$6$0$$inlined$onDispose$1(Function0 paramFunction0, DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost) {}
  
  public final void dispose() {
    this.$onDetached$inlined.invoke();
    SwingUtilities.invokeLater(new DesktopBrowserAppKt$ChromiumSurface$5$1$1$1(this.$host$inlined));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserAppKt$ChromiumSurface$lambda$6$0$$inlined$onDispose$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */