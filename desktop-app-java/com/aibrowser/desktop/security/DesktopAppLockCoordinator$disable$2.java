package com.aibrowser.desktop.security;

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

@DebugMetadata(f = "AI", l = {758, 759}, nl = {1172, -1}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"copies", "current", "copies", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$disable$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
final class DesktopAppLockCoordinator$disable$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$1;
  
  private int label;
  
  DesktopAppLockCoordinator$disable$2(Continuation<? super DesktopAppLockCoordinator$disable$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    DesktopAppLockAggregate desktopAppLockAggregate;
    List<char[]> list = (List)this.L$0;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        if (DesktopAppLockCoordinator.access$ready(DesktopAppLockCoordinator.this, DesktopAppLockMode.MASTER_PASSWORD) == null) {
          DesktopAppLockCoordinator.access$ready(DesktopAppLockCoordinator.this, DesktopAppLockMode.MASTER_PASSWORD);
          return DesktopAppLockCoordinator.denied$default$46855d32(DesktopAppLockCoordinator.this, null, 1);
        } 
        if (DesktopAppLockCoordinator.access$cooling(DesktopAppLockCoordinator.this))
          return DesktopAppLockResult.COOLDOWN; 
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = desktopAppLockAggregate;
        this.label = 1;
        if (DesktopAppLockCoordinator.access$checkPassword(DesktopAppLockCoordinator.this, list.get(0), desktopAppLockAggregate, (Continuation)this) == object)
          return object; 
        if ((DesktopAppLockResult)DesktopAppLockCoordinator.access$checkPassword(DesktopAppLockCoordinator.this, list.get(0), desktopAppLockAggregate, (Continuation)this) != null)
          return paramObject = DesktopAppLockCoordinator.access$checkPassword(DesktopAppLockCoordinator.this, list.get(0), desktopAppLockAggregate, (Continuation)this); 
        (DesktopAppLockResult)DesktopAppLockCoordinator.access$checkPassword(DesktopAppLockCoordinator.this, list.get(0), desktopAppLockAggregate, (Continuation)this);
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = SpillingKt.nullOutSpilledVariable(desktopAppLockAggregate);
        this.label = 2;
        return (DesktopAppLockCoordinator.access$mutate(DesktopAppLockCoordinator.this, desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this) == object) ? object : DesktopAppLockCoordinator.access$mutate(DesktopAppLockCoordinator.this, desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this);
      case 1:
        desktopAppLockAggregate = (DesktopAppLockAggregate)this.L$1;
        ResultKt.throwOnFailure(paramObject);
        if ((DesktopAppLockResult)paramObject != null)
          return paramObject = paramObject; 
        (DesktopAppLockResult)paramObject;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = SpillingKt.nullOutSpilledVariable(desktopAppLockAggregate);
        this.label = 2;
        return (DesktopAppLockCoordinator.access$mutate(DesktopAppLockCoordinator.this, desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this) == object) ? object : DesktopAppLockCoordinator.access$mutate(DesktopAppLockCoordinator.this, desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this);
      case 2:
        (DesktopAppLockAggregate)this.L$1;
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$disable$2 desktopAppLockCoordinator$disable$2;
    (desktopAppLockCoordinator$disable$2 = new DesktopAppLockCoordinator$disable$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$disable$2;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    return new DesktopAppLockAggregate(0, null, null, false, null, 0, 0L, 127);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$disable$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */