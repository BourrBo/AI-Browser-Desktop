package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(f = "AI", l = {2929}, nl = {2930}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$schedulePendingRecovery$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$schedulePendingRecovery$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$1;
  
  private int label;
  
  DesktopBrowserController$schedulePendingRecovery$1(DesktopBrowserController.RendererOperation paramRendererOperation, Continuation<? super DesktopBrowserController$schedulePendingRecovery$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object1;
    DesktopBrowserController desktopBrowserController;
    DesktopBrowserController.RendererOperation rendererOperation;
    CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = coroutineScope;
        desktopBrowserController = DesktopBrowserController.this;
        rendererOperation = this.$issued;
        try {
          paramObject = paramObject;
          this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
          this.L$1 = SpillingKt.nullOutSpilledVariable(paramObject);
          this.label = 1;
          if (DesktopBrowserController.access$recoverPending(desktopBrowserController, DesktopBrowserController.RendererOperation.copy$default$63158354(rendererOperation, 0L, (Job)getContext().get((CoroutineContext.Key)Job.Key), 1), (Continuation)this) == object2)
            return object2; 
          paramObject = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
          object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        object1 = Result.exceptionOrNull-impl(object1);
        DesktopBrowserController.access$getHelperRecoveryInProgress$p(DesktopBrowserController.this).set(false);
        if (object1 != null) {
          object1 = object1;
          desktopBrowserController = DesktopBrowserController.this;
          Object object = object1;
          DesktopBrowserController.access$handleRendererRecoveryFailure(desktopBrowserController, (Throwable)object);
        } else {
        
        } 
        return Unit.INSTANCE;
      case 1:
        (CoroutineScope)this.L$1;
        ResultKt.throwOnFailure(object1);
        object1 = Result.constructor-impl(Unit.INSTANCE);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$schedulePendingRecovery$1 desktopBrowserController$schedulePendingRecovery$1;
    (desktopBrowserController$schedulePendingRecovery$1 = new DesktopBrowserController$schedulePendingRecovery$1(this.$issued, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$schedulePendingRecovery$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$schedulePendingRecovery$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */