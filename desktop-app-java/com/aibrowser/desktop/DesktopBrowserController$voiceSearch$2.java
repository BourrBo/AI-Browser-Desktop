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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$voiceSearch$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$voiceSearch$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$voiceSearch$2(Continuation<? super DesktopBrowserController$voiceSearch$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (!DesktopBrowserController.this.getBrowserCommandsAllowed())
      return Unit.INSTANCE; 
    paramObject = DesktopBrowserController.access$getSpeech$p(DesktopBrowserController.this);
    try {
      object = Result.constructor-impl(paramObject.recognize());
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    paramObject = object;
    Object object = DesktopBrowserController.this;
    if (Result.isSuccess-impl(paramObject)) {
      Object object1;
      if (StringsKt.isBlank(object1 = paramObject)) {
        DesktopBrowserState desktopBrowserState;
        object = DesktopBrowserController.access$getMutableState$p((DesktopBrowserController)object);
        do {
          desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object1 = object.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "No speech was recognized.", null, false, null, -1, 491519);
        } while (!object.compareAndSet(object1, desktopBrowserState));
      } else {
        object.navigate((String)object1);
      } 
    } 
    object = DesktopBrowserController.this;
    if (Result.exceptionOrNull-impl(paramObject) != null) {
      DesktopBrowserState desktopBrowserState;
      Object object1;
      Throwable throwable = Result.exceptionOrNull-impl(paramObject);
      object = DesktopBrowserController.access$getMutableState$p((DesktopBrowserController)object);
      do {
        if (paramObject.getMessage() == null || StringsKt.take(paramObject.getMessage(), 180) == null)
          StringsKt.take(paramObject.getMessage(), 180); 
        desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, false, 0, null, null, 0L, null, null, null, null, null, null, null, false, 0, null, false, null, null, false, false, false, StringsKt.take(paramObject.getMessage(), 180), "Windows speech recognition failed.", null, false, null, -1, 491519);
      } while (!object.compareAndSet(object1, desktopBrowserState));
    } else {
      desktopBrowserState = (DesktopBrowserState)(object1 = object.getValue());
    } 
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$voiceSearch$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$voiceSearch$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */