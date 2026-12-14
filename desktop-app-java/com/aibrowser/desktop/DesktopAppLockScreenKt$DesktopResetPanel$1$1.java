package com.aibrowser.desktop;

import androidx.compose.ui.focus.FocusRequester;
import com.aibrowser.desktop.security.DesktopResetConfirmation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopResetPanel$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockScreenKt$DesktopResetPanel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopAppLockScreenKt$DesktopResetPanel$1$1(DesktopResetUiStatus paramDesktopResetUiStatus, DesktopResetConfirmation paramDesktopResetConfirmation, FocusRequester paramFocusRequester1, FocusRequester paramFocusRequester2, Continuation<? super DesktopAppLockScreenKt$DesktopResetPanel$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (this.$status == DesktopResetUiStatus.CONFIRMING)
      if (this.$input.getSecond()) {
        FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$finalFocus, 0, 1);
      } else {
        FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$phraseFocus, 0, 1);
      }  
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopResetPanel$1$1(this.$status, this.$input, this.$finalFocus, this.$phraseFocus, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockScreenKt$DesktopResetPanel$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */