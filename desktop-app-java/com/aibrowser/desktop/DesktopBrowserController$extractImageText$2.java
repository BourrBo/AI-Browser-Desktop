package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$extractImageText$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$extractImageText$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$extractImageText$2(Path paramPath, Continuation<? super DesktopBrowserController$extractImageText$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    Path path = this.$selected;
    try {
      paramObject = Result.constructor-impl(DesktopBrowserController.access$getOcr$p(desktopBrowserController).recognize(path));
    } catch (Throwable throwable) {
      paramObject = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = paramObject;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      Object object;
      DesktopBrowserState desktopBrowserState;
      String str = (String)paramObject;
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue());
        DesktopPanel desktopPanel = DesktopPanel.PAGE_TOOLS;
        String str1 = StringsKt.isBlank(str) ? "No readable English text was found in the image." : "Image text extracted locally";
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, str, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, str1, desktopPanel, false, null, -16385, 425983);
      } while (!mutableStateFlow.compareAndSet(object, desktopBrowserState));
    } 
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      Object object;
      Throwable throwable = Result.exceptionOrNull-impl(paramObject);
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        if (paramObject.getMessage() == null || StringsKt.take(paramObject.getMessage(), 180) == null)
          StringsKt.take(paramObject.getMessage(), 180); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(paramObject.getMessage(), 180), "Offline image text extraction failed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$extractImageText$2 desktopBrowserController$extractImageText$2;
    (desktopBrowserController$extractImageText$2 = new DesktopBrowserController$extractImageText$2(this.$selected, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$extractImageText$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$extractImageText$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */