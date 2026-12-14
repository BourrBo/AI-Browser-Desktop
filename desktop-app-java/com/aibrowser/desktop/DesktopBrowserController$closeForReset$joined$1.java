package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(f = "AI", l = {3169}, nl = {3170}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$closeForReset$joined$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$closeForReset$joined$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private int label;
  
  DesktopBrowserController$closeForReset$joined$1(Continuation<? super DesktopBrowserController$closeForReset$joined$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        if ((Job)DesktopBrowserController.access$getControllerScope$p(DesktopBrowserController.this).getCoroutineContext().get((CoroutineContext.Key)Job.Key) != null) {
          this.label = 1;
          if (((Job)DesktopBrowserController.access$getControllerScope$p(DesktopBrowserController.this).getCoroutineContext().get((CoroutineContext.Key)Job.Key)).join((Continuation)this) == object)
            return object; 
        } else {
          (Job)DesktopBrowserController.access$getControllerScope$p(DesktopBrowserController.this).getCoroutineContext().get((CoroutineContext.Key)Job.Key);
        } 
        return Boxing.boxBoolean(true);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Boxing.boxBoolean(true);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$closeForReset$joined$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$closeForReset$joined$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */