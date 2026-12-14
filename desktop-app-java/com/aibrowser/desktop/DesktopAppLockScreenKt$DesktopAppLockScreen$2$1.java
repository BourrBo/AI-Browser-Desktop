package com.aibrowser.desktop;

import androidx.compose.runtime.State;
import com.aibrowser.desktop.security.DesktopAppLockState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(f = "AI", l = {265}, nl = {266}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopAppLockScreen$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockScreenKt$DesktopAppLockScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopAppLockScreenKt$DesktopAppLockScreen$2$1(CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, State<? extends DesktopAppLockState> paramState, Continuation<? super DesktopAppLockScreenKt$DesktopAppLockScreen$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        if (DesktopAppLockScreenKt.access$DesktopAppLockScreen$lambda$0(this.$state$delegate) instanceof DesktopAppLockState.Cooldown) {
          this.label = 1;
          if (DelayKt.delay(1000L, (Continuation)this) == object)
            return object; 
        } else {
          return Unit.INSTANCE;
        } 
        this.$actions.refreshCooldown();
        return Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        this.$actions.refreshCooldown();
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopAppLockScreen$2$1(this.$actions, this.$state$delegate, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockScreenKt$DesktopAppLockScreen$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */