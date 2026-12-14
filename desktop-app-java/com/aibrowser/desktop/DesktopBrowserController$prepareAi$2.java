package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopAiRuntimeState;
import com.aibrowser.desktop.model.DesktopBrowserState;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {2036}, nl = {2036}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$prepareAi$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$prepareAi$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$1;
  
  private int label;
  
  DesktopBrowserController$prepareAi$2(Continuation<? super DesktopBrowserController$prepareAi$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object1;
    DesktopBrowserController desktopBrowserController;
    CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        paramObject = coroutineScope;
        desktopBrowserController = DesktopBrowserController.this;
        try {
          paramObject = paramObject;
          this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
          this.L$1 = SpillingKt.nullOutSpilledVariable(paramObject);
          this.label = 1;
          if (DesktopBrowserController.access$getAiRuntime$p(desktopBrowserController).prepare((Continuation)this) == object2)
            return object2; 
          paramObject = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
          object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        object1 = object1;
        desktopBrowserController = DesktopBrowserController.this;
        if (Result.isSuccess-impl(object1)) {
          Object object;
          (Unit)object1;
          MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
          do {
            object2 = DesktopBrowserState.copy$default$3f3e82bd((DesktopBrowserState)(object2 = object = mutableStateFlow.getValue()), false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, DesktopAiRuntimeState.READY, "Ready offline", null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -98305, 524287);
          } while (!mutableStateFlow.compareAndSet(object, object2));
        } 
        desktopBrowserController = DesktopBrowserController.this;
        if (Result.exceptionOrNull-impl(object1) != null) {
          DesktopBrowserState desktopBrowserState;
          object1 = object1 = Result.exceptionOrNull-impl(object1);
          MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(desktopBrowserController);
          do {
            if (object1.getMessage() == null || StringsKt.take(object1.getMessage(), 300) == null)
              StringsKt.take(object1.getMessage(), 300); 
            desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, (String)DesktopAiRuntimeState.FAILED, (DesktopAiRuntimeState)StringsKt.take(object1.getMessage(), 300), "Offline model initialization failed.", null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -98305, 524287);
          } while (!mutableStateFlow.compareAndSet(object2, desktopBrowserState));
        } else {
          desktopBrowserState = (DesktopBrowserState)(object2 = mutableStateFlow.getValue());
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
    DesktopBrowserController$prepareAi$2 desktopBrowserController$prepareAi$2;
    (desktopBrowserController$prepareAi$2 = new DesktopBrowserController$prepareAi$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$prepareAi$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$prepareAi$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */