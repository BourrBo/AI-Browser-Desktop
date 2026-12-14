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
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(f = "AI", l = {307}, nl = {308}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private int label;
  
  MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(CompletableJob paramCompletableJob, Continuation<? super MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (JobKt.cancelAndJoin((Job)this.$lockOperationJob, (Continuation)this) == object) ? object : Boxing.boxBoolean(true);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Boxing.boxBoolean(true);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(this.$lockOperationJob, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */