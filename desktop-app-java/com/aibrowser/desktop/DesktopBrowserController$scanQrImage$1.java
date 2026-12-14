package com.aibrowser.desktop;

import com.aibrowser.desktop.device.DesktopQrCodeService;
import com.aibrowser.desktop.model.DesktopBrowserState;
import java.nio.file.Path;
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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$scanQrImage$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$scanQrImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$scanQrImage$1(DesktopBrowserController paramDesktopBrowserController, Continuation<? super DesktopBrowserController$scanQrImage$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object;
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    Path path = this.$selected;
    try {
      object = Result.constructor-impl(DesktopQrCodeService.INSTANCE.decode(path));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = object;
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      object = paramObject;
      desktopBrowserController.navigate((String)object);
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      Object object1;
      paramObject = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        object = DesktopBrowserState.copy$default$3f3e82bd((DesktopBrowserState)(object = object1 = paramObject.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "No readable QR code was found.", null, false, null, -1, 491519);
      } while (!paramObject.compareAndSet(object1, object));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$scanQrImage$1 desktopBrowserController$scanQrImage$1;
    (desktopBrowserController$scanQrImage$1 = new DesktopBrowserController$scanQrImage$1(DesktopBrowserController.this, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$scanQrImage$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$scanQrImage$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */