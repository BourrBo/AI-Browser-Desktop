package com.aibrowser.desktop;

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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$exportBackup$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$exportBackup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$exportBackup$1(Path paramPath, String paramString, Continuation<? super DesktopBrowserController$exportBackup$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    Object object = DesktopBrowserController.this;
    paramObject = this.$destination;
    String str = this.$passphrase;
    try {
      Intrinsics.checkNotNullExpressionValue(str.toCharArray(), "toCharArray(...)");
      DesktopBrowserController.access$getEncryptedBackup$p((DesktopBrowserController)object).export(DesktopBrowserController.access$profileSnapshot((DesktopBrowserController)object), (Path)paramObject, str.toCharArray());
      Object object1 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = object;
    object = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      Object object1;
      DesktopBrowserState desktopBrowserState;
      (Unit)paramObject;
      object = DesktopBrowserController.access$getMutableState$p((DesktopBrowserController)object);
      do {
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object1 = object.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Encrypted backup exported", null, false, null, -1, 491519);
      } while (!object.compareAndSet(object1, desktopBrowserState));
    } 
    object = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      Object object1;
      paramObject = DesktopBrowserController.access$getMutableState$p((DesktopBrowserController)object);
      do {
        object = DesktopBrowserState.copy$default$3f3e82bd((DesktopBrowserState)(object = object1 = paramObject.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Backup export failed", null, false, null, -1, 491519);
      } while (!paramObject.compareAndSet(object1, object));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$exportBackup$1 desktopBrowserController$exportBackup$1;
    (desktopBrowserController$exportBackup$1 = new DesktopBrowserController$exportBackup$1(this.$destination, this.$passphrase, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$exportBackup$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$exportBackup$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */