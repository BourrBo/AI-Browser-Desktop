package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopSensitiveScriptSession;
import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {1931}, nl = {1932}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$launchPasswordVerification$pending$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$launchPasswordVerification$pending$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$launchPasswordVerification$pending$1(DesktopBrowserController.PasswordAccess paramPasswordAccess, DesktopSensitiveScriptSession paramDesktopSensitiveScriptSession, boolean paramBoolean, Function3<? super DesktopBrowserController.PasswordAccess, ? super DesktopSensitiveTarget, ? super Continuation<? super Unit>, ? extends Object> paramFunction3, Continuation<? super DesktopBrowserController$launchPasswordVerification$pending$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (DesktopBrowserController.access$runPasswordVerification(DesktopBrowserController.this, this.$access, this.$sensitive, this.$requireSensitiveTarget, this.$action, (Continuation)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$launchPasswordVerification$pending$1(this.$access, this.$sensitive, this.$requireSensitiveTarget, this.$action, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$launchPasswordVerification$pending$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */