package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.security.DesktopPasswordRecord;
import java.util.List;
import java.util.UUID;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$saveValidatedPassword$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$saveValidatedPassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$saveValidatedPassword$1(String paramString1, String paramString2, String paramString3, Continuation<? super DesktopBrowserController$saveValidatedPassword$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    String str1 = this.$origin;
    paramObject = this.$username;
    String str2 = this.$password;
    try {
      Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
      DesktopBrowserController.access$getPasswordVault$p(desktopBrowserController).save(new DesktopPasswordRecord(UUID.randomUUID().toString(), str1, (String)paramObject, str2, System.currentTimeMillis()));
      paramObject = Result.constructor-impl(DesktopBrowserController.access$getPasswordVault$p(desktopBrowserController).summaries());
    } catch (Throwable throwable) {
      paramObject = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = paramObject;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      Object object;
      DesktopBrowserState desktopBrowserState;
      List list = (List)paramObject;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue()), false, null, null, null, 0L, null, null, null, null, null, list, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Login protected with Windows DPAPI", null, false, null, -1025, 491519);
      } while (!mutableStateFlow.compareAndSet(object, desktopBrowserState));
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      Object object;
      paramObject = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object = paramObject.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "The encrypted password vault could not be updated.", null, false, null, -1, 491519);
      } while (!paramObject.compareAndSet(object, desktopBrowserState));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$saveValidatedPassword$1 desktopBrowserController$saveValidatedPassword$1;
    (desktopBrowserController$saveValidatedPassword$1 = new DesktopBrowserController$saveValidatedPassword$1(this.$origin, this.$username, this.$password, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$saveValidatedPassword$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$saveValidatedPassword$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */