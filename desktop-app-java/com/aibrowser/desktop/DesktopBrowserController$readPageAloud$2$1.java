package com.aibrowser.desktop;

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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$readPageAloud$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$readPageAloud$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$readPageAloud$2$1(long paramLong, String paramString, Continuation<? super DesktopBrowserController$readPageAloud$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (!DesktopBrowserController.this.getBrowserCommandsAllowed() || DesktopBrowserController.access$getPrivacyGeneration$p(DesktopBrowserController.this).get() != this.$generation)
      return Unit.INSTANCE; 
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    paramObject = this.$text;
    try {
      DesktopBrowserController.access$getSpeech$p(desktopBrowserController).speak((String)paramObject);
      paramObject = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object = object;
    desktopBrowserController = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(object) != null) {
      Object object1;
      DesktopBrowserState desktopBrowserState;
      object = object = Result.exceptionOrNull-impl(object);
      MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
      do {
        if (object.getMessage() == null || StringsKt.take(object.getMessage(), 180) == null)
          StringsKt.take(object.getMessage(), 180); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(object.getMessage(), 180), "Text-to-speech failed.", null, false, null, -1, 491519);
      } while (!mutableStateFlow.compareAndSet(object1, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object1 = mutableStateFlow.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$readPageAloud$2$1 desktopBrowserController$readPageAloud$2$1;
    (desktopBrowserController$readPageAloud$2$1 = new DesktopBrowserController$readPageAloud$2$1(this.$generation, this.$text, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$readPageAloud$2$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$readPageAloud$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */