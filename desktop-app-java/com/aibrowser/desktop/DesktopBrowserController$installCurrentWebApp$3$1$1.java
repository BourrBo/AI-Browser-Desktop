package com.aibrowser.desktop;

import com.aibrowser.desktop.device.WindowsWebAppShortcutPublisher;
import com.aibrowser.desktop.engine.DesktopWebAppManifest;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopWebApp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$installCurrentWebApp$3$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$installCurrentWebApp$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$installCurrentWebApp$3$1$1(DesktopWebAppManifest paramDesktopWebAppManifest, Continuation<? super DesktopBrowserController$installCurrentWebApp$3$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    DesktopWebAppManifest desktopWebAppManifest = this.$manifest;
    try {
      Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
      String str1 = UUID.randomUUID().toString();
      DesktopBrowserController.access$getWebAppShortcuts$p(desktopBrowserController);
      String str2 = WindowsWebAppShortcutPublisher.publish(str1, desktopWebAppManifest.getShortName(), desktopWebAppManifest.getStartUrl());
      paramObject = Result.constructor-impl(new DesktopWebApp(str1, desktopWebAppManifest.getManifestUrl(), desktopWebAppManifest.getStartUrl(), desktopWebAppManifest.getScopeUrl(), desktopWebAppManifest.getName(), desktopWebAppManifest.getShortName(), desktopWebAppManifest.getDisplayMode(), desktopWebAppManifest.getThemeColorArgb(), str2, System.currentTimeMillis()));
    } catch (Throwable throwable) {
      paramObject = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = paramObject;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      DesktopWebApp desktopWebApp = (DesktopWebApp)paramObject;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      while (true) {
        List list1 = desktopBrowserState2.getWebApps();
        List list2 = CollectionsKt.listOf(desktopWebApp);
        Object object;
        DesktopBrowserState desktopBrowserState2 = (DesktopBrowserState)(object = mutableStateFlow.getValue());
        DesktopBrowserState desktopBrowserState3 = desktopBrowserState2;
        list1 = list1;
        ArrayList<DesktopWebApp> arrayList2 = new ArrayList();
        Iterator<Object> iterator = list1.iterator();
        while (iterator.hasNext()) {
          DesktopWebApp desktopWebApp1;
          DesktopWebApp desktopWebApp2;
          if (!Intrinsics.areEqual((desktopWebApp2 = (DesktopWebApp)(desktopWebApp1 = (DesktopWebApp)iterator.next())).getManifestUrl(), desktopWebApp.getManifestUrl()))
            arrayList2.add(desktopWebApp1); 
        } 
        ArrayList<DesktopWebApp> arrayList1 = arrayList2;
        DesktopBrowserState desktopBrowserState1 = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState3, false, null, null, null, 0L, null, null, null, null, CollectionsKt.plus(list2, arrayList1), null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, desktopWebApp.getShortName() + " installed in the Windows Start menu.", null, false, null, -513, 491519);
        if (mutableStateFlow.compareAndSet(object, desktopBrowserState1)) {
          DesktopBrowserController.access$persistProfile(desktopBrowserController);
          break;
        } 
      } 
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      Object object;
      Throwable throwable = Result.exceptionOrNull-impl(paramObject);
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        if (paramObject.getMessage() == null || StringsKt.take(paramObject.getMessage(), 220) == null)
          StringsKt.take(paramObject.getMessage(), 220); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(paramObject.getMessage(), 220), "Web-app installation failed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$installCurrentWebApp$3$1$1 desktopBrowserController$installCurrentWebApp$3$1$1;
    (desktopBrowserController$installCurrentWebApp$3$1$1 = new DesktopBrowserController$installCurrentWebApp$3$1$1(this.$manifest, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$installCurrentWebApp$3$1$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$installCurrentWebApp$3$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */