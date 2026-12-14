package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(f = "AI", l = {39}, nl = {40}, i = {0}, s = {"J$0"}, n = {"elapsed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopOwnedDialogGuard$acquire$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopOwnedDialogGuard$acquire$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private long J$0;
  
  private int label;
  
  DesktopOwnedDialogGuard$acquire$1(DesktopOwnedDialogGuard.Lease paramLease, Continuation<? super DesktopOwnedDialogGuard$acquire$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    long l;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.J$0 = l;
        this.label = 1;
        if (DelayKt.delay(((l = DesktopOwnedDialogGuard.access$getClock$p(DesktopOwnedDialogGuard.this).nowMillis() - this.$lease.getStarted()) < 0L) ? 0L : RangesKt.coerceAtLeast(900000L - l, 0L), (Continuation)this) == object)
          return object; 
        DesktopOwnedDialogGuard.access$retire(DesktopOwnedDialogGuard.this, this.$lease);
        return Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        DesktopOwnedDialogGuard.access$retire(DesktopOwnedDialogGuard.this, this.$lease);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopOwnedDialogGuard$acquire$1(this.$lease, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopOwnedDialogGuard$acquire$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */