package com.aibrowser.desktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.aibrowser.desktop.model.DesktopPanel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class MainKt$main$1$5$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  MainKt$main$1$5$2$1(DesktopBrowserController paramDesktopBrowserController, State<Boolean> paramState, MutableState<Boolean> paramMutableState, Continuation<? super MainKt$main$1$5$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (MainKt.access$main$lambda$0$16$4(this.$revealed$delegate) && MainKt.access$main$lambda$0$16$8(this.$restoreLockSettings$delegate) && this.$controller.getBrowserCommandsAllowed()) {
      MainKt.access$main$lambda$0$16$9(this.$restoreLockSettings$delegate, false);
      this.$controller.togglePanel(DesktopPanel.SETTINGS);
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new MainKt$main$1$5$2$1(this.$controller, this.$revealed$delegate, this.$restoreLockSettings$delegate, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */