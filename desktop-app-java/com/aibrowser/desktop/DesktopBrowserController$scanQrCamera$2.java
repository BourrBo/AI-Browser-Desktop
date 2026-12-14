package com.aibrowser.desktop;

import com.aibrowser.desktop.device.DesktopCameraQrScanner;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$scanQrCamera$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$scanQrCamera$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$scanQrCamera$2(Continuation<? super DesktopBrowserController$scanQrCamera$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object;
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    try {
      object = Result.constructor-impl(DesktopCameraQrScanner.scan$default$2302fef2(DesktopBrowserController.access$getCameraQrScanner$p(desktopBrowserController), null, 1));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = object;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      object = paramObject;
      desktopBrowserController.navigate((String)object);
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      paramObject = object = Result.exceptionOrNull-impl(paramObject);
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        if (paramObject.getMessage() == null || StringsKt.take(paramObject.getMessage(), 180) == null)
          StringsKt.take(paramObject.getMessage(), 180); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(paramObject.getMessage(), 180), "The camera QR scan failed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$scanQrCamera$2 desktopBrowserController$scanQrCamera$2;
    (desktopBrowserController$scanQrCamera$2 = new DesktopBrowserController$scanQrCamera$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$scanQrCamera$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$scanQrCamera$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */