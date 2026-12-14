package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopProfile;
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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$restoreBackup$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$restoreBackup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$restoreBackup$1(Path paramPath, String paramString, DesktopBrowserController.RendererOperation paramRendererOperation, Continuation<? super DesktopBrowserController$restoreBackup$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    Path path = this.$source;
    String str = this.$passphrase;
    try {
      Intrinsics.checkNotNullExpressionValue(str.toCharArray(), "toCharArray(...)");
      paramObject = Result.constructor-impl(DesktopBrowserController.access$getEncryptedBackup$p(desktopBrowserController).restore(path, str.toCharArray()));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    desktopBrowserController = DesktopBrowserController.this;
    DesktopBrowserController.RendererOperation rendererOperation = this.$operation;
    if (Result.isSuccess-impl(object)) {
      DesktopProfile desktopProfile = (DesktopProfile)object;
      if (DesktopBrowserController.access$isCurrent(desktopBrowserController, rendererOperation) && desktopBrowserController.getBrowserCommandsAllowed())
        DesktopBrowserController.access$applyRestoredProfile(desktopBrowserController, desktopProfile, rendererOperation); 
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(object) != null) {
      Object object1;
      DesktopBrowserState desktopBrowserState;
      object = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object1 = object.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Backup authentication or restore failed", null, false, null, -1, 491519);
      } while (!object.compareAndSet(object1, desktopBrowserState));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$restoreBackup$1 desktopBrowserController$restoreBackup$1;
    (desktopBrowserController$restoreBackup$1 = new DesktopBrowserController$restoreBackup$1(this.$source, this.$passphrase, this.$operation, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$restoreBackup$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$restoreBackup$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */