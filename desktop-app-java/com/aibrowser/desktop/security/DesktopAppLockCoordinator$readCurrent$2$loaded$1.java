package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$readCurrent$2$loaded$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockCoordinator$readCurrent$2$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
  private int label;
  
  DesktopAppLockCoordinator$readCurrent$2$loaded$1(Continuation<? super DesktopAppLockCoordinator$readCurrent$2$loaded$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    return DesktopAppLockCoordinator.access$safeLoad(DesktopAppLockCoordinator.this);
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$readCurrent$2$loaded$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$readCurrent$2$loaded$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */