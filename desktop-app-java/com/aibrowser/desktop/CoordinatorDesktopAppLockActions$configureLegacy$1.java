package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {74}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$configureLegacy$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
final class CoordinatorDesktopAppLockActions$configureLegacy$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private int label;
  
  CoordinatorDesktopAppLockActions$configureLegacy$1(Continuation<? super CoordinatorDesktopAppLockActions$configureLegacy$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    List<char[]> list = (List)this.L$0;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.label = 1;
        return (CoordinatorDesktopAppLockActions.access$getCoordinator$p(CoordinatorDesktopAppLockActions.this).configureLegacyFallback(list.get(0), list.get(1), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.access$getCoordinator$p(CoordinatorDesktopAppLockActions.this).configureLegacyFallback(list.get(0), list.get(1), (Continuation)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    CoordinatorDesktopAppLockActions$configureLegacy$1 coordinatorDesktopAppLockActions$configureLegacy$1;
    (coordinatorDesktopAppLockActions$configureLegacy$1 = new CoordinatorDesktopAppLockActions$configureLegacy$1((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)coordinatorDesktopAppLockActions$configureLegacy$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\CoordinatorDesktopAppLockActions$configureLegacy$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */