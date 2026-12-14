package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$closeForReset$5", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$closeForReset$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private int label;
  
  DesktopBrowserController$closeForReset$5(Continuation<? super DesktopBrowserController$closeForReset$5> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    byte b = 2;
    long l = 0L;
    AutoCloseable autoCloseable;
    return Boxing.boxBoolean(DesktopBrowserControllerKt.closeDesktopResetResource(autoCloseable = (AutoCloseable)DesktopBrowserController.access$getAiRuntime$p(DesktopBrowserController.this), 10000L));
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$closeForReset$5((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$closeForReset$5.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */