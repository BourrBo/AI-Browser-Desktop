package com.aibrowser.desktop.security;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$start$2$1$loaded$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockCoordinator$start$2$1$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
  private int label;
  
  DesktopAppLockCoordinator$start$2$1$loaded$1(Ref.ObjectRef<CancellationException> paramObjectRef, Continuation<? super DesktopAppLockCoordinator$start$2$1$loaded$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopAppLockCoordinator desktopAppLockCoordinator = DesktopAppLockCoordinator.this;
    try {
      object = Result.constructor-impl(Intrinsics.areEqual(paramObject = DesktopAppLockCoordinator.access$getStore$p(desktopAppLockCoordinator).migrateLegacy(DesktopAppLockCoordinator.access$getLegacy$p(desktopAppLockCoordinator)), DesktopAppLockLoadState.Missing.INSTANCE) ? DesktopAppLockStore.initializeIfMissing$default$5a3c1f85(DesktopAppLockCoordinator.access$getStore$p(desktopAppLockCoordinator), null, 1) : paramObject);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = object;
    Ref.ObjectRef<CancellationException> objectRef = this.$cancellation;
    Object object = DesktopAppLockCoordinator.this;
    if (Result.exceptionOrNull-impl(paramObject) == null) {
      Result.exceptionOrNull-impl(paramObject);
      return paramObject;
    } 
    paramObject = DesktopAppLockCoordinatorKt.access$operationalExceptionOrThrow((Throwable)(paramObject = Result.exceptionOrNull-impl(paramObject)));
    objectRef.element = (paramObject instanceof CancellationException) ? paramObject : null;
    return DesktopAppLockCoordinator.access$safeLoad((DesktopAppLockCoordinator)object);
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$start$2$1$loaded$1 desktopAppLockCoordinator$start$2$1$loaded$1;
    (desktopAppLockCoordinator$start$2$1$loaded$1 = new DesktopAppLockCoordinator$start$2$1$loaded$1(this.$cancellation, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$start$2$1$loaded$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$start$2$1$loaded$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */