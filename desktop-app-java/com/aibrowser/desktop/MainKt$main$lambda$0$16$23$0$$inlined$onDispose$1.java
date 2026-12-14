package com.aibrowser.desktop;

import androidx.compose.runtime.DisposableEffectResult;
import com.aibrowser.desktop.diagnostics.LocalDesktopCrashReporter;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\021\n\000\n\002\030\002\n\000\n\002\020\002\n\000*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026¨\006\004¸\006\000"}, d2 = {"androidx/compose/runtime/DisposableEffectScope$onDispose$1", "Landroidx/compose/runtime/DisposableEffectResult;", "dispose", "", "runtime"})
public final class MainKt$main$lambda$0$16$23$0$$inlined$onDispose$1 implements DisposableEffectResult {
  public MainKt$main$lambda$0$16$23$0$$inlined$onDispose$1(DesktopFullscreenWindowController paramDesktopFullscreenWindowController, LocalDesktopCrashReporter paramLocalDesktopCrashReporter) {}
  
  public final void dispose() {
    Object object;
    try {
      this.$fullscreenController$inlined.restoreForPrivacy$AI_Browser_desktop_app();
      object = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (Result.exceptionOrNull-impl(object) != null) {
      object = object = Result.exceptionOrNull-impl(object);
      this.$crashReporter$inlined.record("fullscreen_restore", (Throwable)object);
      return;
    } 
    Result.exceptionOrNull-impl(object);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$lambda$0$16$23$0$$inlined$onDispose$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */