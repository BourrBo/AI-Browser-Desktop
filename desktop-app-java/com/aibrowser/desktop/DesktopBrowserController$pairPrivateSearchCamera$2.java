package com.aibrowser.desktop;

import com.aibrowser.desktop.device.DesktopCameraQrScanner;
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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$pairPrivateSearchCamera$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$pairPrivateSearchCamera$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$pairPrivateSearchCamera$2(Continuation<? super DesktopBrowserController$pairPrivateSearchCamera$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    try {
      DesktopBrowserController.access$pairPrivateSearchPayload(desktopBrowserController, DesktopCameraQrScanner.scan$default$2302fef2(DesktopBrowserController.access$getCameraQrScanner$p(desktopBrowserController), null, 1));
      paramObject = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(object) != null) {
      object = object = Result.exceptionOrNull-impl(object);
      DesktopBrowserController.access$reportPrivateSearchPairingFailure(desktopBrowserController, (Throwable)object);
    } else {
      Result.exceptionOrNull-impl(object);
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$pairPrivateSearchCamera$2 desktopBrowserController$pairPrivateSearchCamera$2;
    (desktopBrowserController$pairPrivateSearchCamera$2 = new DesktopBrowserController$pairPrivateSearchCamera$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$pairPrivateSearchCamera$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$pairPrivateSearchCamera$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */