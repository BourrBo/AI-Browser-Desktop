package com.aibrowser.desktop;

import androidx.compose.runtime.State;
import com.aibrowser.desktop.diagnostics.LocalDesktopCrashReporter;
import com.aibrowser.desktop.model.DesktopBrowserState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$7$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class MainKt$main$1$5$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  MainKt$main$1$5$7$1(DesktopBrowserController paramDesktopBrowserController, DesktopFullscreenWindowController paramDesktopFullscreenWindowController, State<DesktopBrowserState> paramState, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, Continuation<? super MainKt$main$1$5$7$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = this.$controller;
    paramObject = this.$fullscreenController;
    State<DesktopBrowserState> state = this.$browserState$delegate;
    try {
      if (desktopBrowserController.getBrowserCommandsAllowed()) {
        paramObject.setFullscreen(MainKt.access$main$lambda$0$12(state).getWindowFullscreen());
      } else {
        paramObject.restoreForPrivacy$AI_Browser_desktop_app();
      } 
      paramObject = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    LocalDesktopCrashReporter localDesktopCrashReporter = this.$crashReporter;
    if (Result.exceptionOrNull-impl(object) != null) {
      Object object1 = object = Result.exceptionOrNull-impl(object);
      localDesktopCrashReporter.record("fullscreen_transition", (Throwable)object1);
    } else {
      Result.exceptionOrNull-impl(object);
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    MainKt$main$1$5$7$1 mainKt$main$1$5$7$1;
    (mainKt$main$1$5$7$1 = new MainKt$main$1$5$7$1(this.$controller, this.$fullscreenController, this.$browserState$delegate, this.$crashReporter, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)mainKt$main$1$5$7$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$7$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */