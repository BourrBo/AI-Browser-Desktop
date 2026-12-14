package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopOfflinePage;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.model.DesktopTab;
import com.aibrowser.desktop.storage.DesktopDirectories;
import java.nio.file.Files;
import java.nio.file.Path;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$persistOfflinePage$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$persistOfflinePage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$persistOfflinePage$1(Path paramPath, String paramString2, DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, Continuation<? super DesktopBrowserController$persistOfflinePage$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    Path path1 = (paramObject = DesktopDirectories.INSTANCE.offlinePages().toAbsolutePath().normalize()).resolve(this.$fileName).normalize();
    Path path2 = this.$archive;
    String str1 = this.$id;
    DesktopTab desktopTab = this.$tab;
    String str2 = this.$fileName;
    try {
      if (!Intrinsics.areEqual(path1.getParent(), paramObject)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((Intrinsics.areEqual(path2.toAbsolutePath().normalize(), path1) && Files.isRegularFile(path1, new java.nio.file.LinkOption[0])) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      paramObject = Result.constructor-impl(new DesktopOfflinePage(str1, StringsKt.take(desktopTab.getTitle(), 200), desktopTab.getUrl(), str2, System.currentTimeMillis()));
    } catch (Throwable throwable) {
      paramObject = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = paramObject;
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      DesktopOfflinePage desktopOfflinePage = (DesktopOfflinePage)paramObject;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      while (true) {
        Object object;
        DesktopBrowserState desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue());
        List list = CollectionsKt.plus(CollectionsKt.listOf(desktopOfflinePage), desktopBrowserState.getOfflinePages());
        DesktopPanel desktopPanel = DesktopPanel.OFFLINE_PAGES;
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState, false, null, null, null, 0L, null, null, null, list, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Page saved for offline reading", desktopPanel, false, null, -257, 425983);
        if (mutableStateFlow.compareAndSet(object, desktopBrowserState)) {
          DesktopBrowserController.access$persistProfile(desktopBrowserController);
          break;
        } 
      } 
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      Object object;
      Throwable throwable1 = Result.exceptionOrNull-impl(paramObject);
      Throwable throwable2 = throwable1;
      paramObject = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        if (throwable2.getMessage() == null || StringsKt.take(throwable2.getMessage(), 180) == null)
          StringsKt.take(throwable2.getMessage(), 180); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(throwable2.getMessage(), 180), "Offline-page storage failed.", null, false, null, -1, 491519);
      } while (!paramObject.compareAndSet(object, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object = paramObject.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$persistOfflinePage$1 desktopBrowserController$persistOfflinePage$1;
    (desktopBrowserController$persistOfflinePage$1 = new DesktopBrowserController$persistOfflinePage$1(this.$archive, this.$id, this.$tab, DesktopBrowserController.this, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$persistOfflinePage$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$persistOfflinePage$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */