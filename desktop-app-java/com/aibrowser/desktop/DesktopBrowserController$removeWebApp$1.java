package com.aibrowser.desktop;

import com.aibrowser.desktop.device.WindowsWebAppShortcutPublisher;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopWebApp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$removeWebApp$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$removeWebApp$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$removeWebApp$1(DesktopWebApp paramDesktopWebApp, String paramString, Continuation<? super DesktopBrowserController$removeWebApp$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    DesktopWebApp desktopWebApp = this.$app;
    try {
      DesktopBrowserController.access$getWebAppShortcuts$p(desktopBrowserController);
      WindowsWebAppShortcutPublisher.remove(desktopWebApp.getShortcutFileName());
      paramObject = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    desktopBrowserController = DesktopBrowserController.this;
    String str = this.$id;
    if (Result.isSuccess-impl(object)) {
      (Unit)object;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      while (true) {
        List list = desktopBrowserState2.getWebApps();
        Object object1;
        DesktopBrowserState desktopBrowserState2 = (DesktopBrowserState)(object1 = mutableStateFlow.getValue());
        DesktopBrowserState desktopBrowserState3 = desktopBrowserState2;
        list = list;
        ArrayList<DesktopWebApp> arrayList2 = new ArrayList();
        Iterator<Object> iterator = list.iterator();
        while (iterator.hasNext()) {
          DesktopWebApp desktopWebApp1;
          DesktopWebApp desktopWebApp2;
          if (!Intrinsics.areEqual((desktopWebApp2 = (DesktopWebApp)(desktopWebApp1 = (DesktopWebApp)iterator.next())).getId(), str))
            arrayList2.add(desktopWebApp1); 
        } 
        ArrayList<DesktopWebApp> arrayList1 = arrayList2;
        DesktopBrowserState desktopBrowserState1 = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState3, false, null, null, null, 0L, null, null, null, null, arrayList1, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Web app removed", null, false, null, -513, 491519);
        if (mutableStateFlow.compareAndSet(object1, desktopBrowserState1)) {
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
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object1 = mutableStateFlow.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "The web-app shortcut could not be removed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object1, desktopBrowserState));
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$removeWebApp$1 desktopBrowserController$removeWebApp$1;
    (desktopBrowserController$removeWebApp$1 = new DesktopBrowserController$removeWebApp$1(this.$app, this.$id, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$removeWebApp$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$removeWebApp$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */