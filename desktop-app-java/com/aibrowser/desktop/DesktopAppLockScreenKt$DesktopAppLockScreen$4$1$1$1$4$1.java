package com.aibrowser.desktop;

import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1(DesktopAppLockPresentation paramDesktopAppLockPresentation, FocusRequester paramFocusRequester, State<Boolean> paramState, Continuation<? super DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (this.$presentation.getCanSubmit() && !DesktopAppLockScreenKt.access$DesktopAppLockScreen$lambda$4(this.$busy$delegate))
      FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$focus, 0, 1); 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1(this.$presentation, this.$focus, this.$busy$delegate, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */