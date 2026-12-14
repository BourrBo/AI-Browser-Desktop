package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopSearchProvider;
import com.aibrowser.desktop.model.DesktopSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$forgetPrivateSearch$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$forgetPrivateSearch$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$forgetPrivateSearch$1(Continuation<? super DesktopBrowserController$forgetPrivateSearch$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    try {
      DesktopBrowserController.access$getPrivateSearch$p(desktopBrowserController).forgetLocalProfile();
      paramObject = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(object)) {
      (Unit)object;
      DesktopSettings desktopSettings = DesktopSettings.copy$default$50b124c7(((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(desktopBrowserController).getValue()).getSettings(), null, false, false, DesktopSearchProvider.BRAVE, null, "", false, null, false, false, false, false, false, null, null, null, 65495);
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      while (true) {
        Object object1;
        DesktopBrowserState desktopBrowserState = (DesktopBrowserState)(object1 = mutableStateFlow.getValue());
        List list = CollectionsKt.emptyList();
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, desktopSettings, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, list, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Local pairing removed. Revoke this device in the server dashboard if needed.", null, false, null, 2147475455, 489471);
        if (mutableStateFlow.compareAndSet(object1, desktopBrowserState)) {
          DesktopBrowserController.access$persistProfile(desktopBrowserController);
          break;
        } 
      } 
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(object) != null) {
      Object object1;
      DesktopBrowserState desktopBrowserState;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object1 = mutableStateFlow.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Local pairing could not be removed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object1, desktopBrowserState));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$forgetPrivateSearch$1 desktopBrowserController$forgetPrivateSearch$1;
    (desktopBrowserController$forgetPrivateSearch$1 = new DesktopBrowserController$forgetPrivateSearch$1((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$forgetPrivateSearch$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$forgetPrivateSearch$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */