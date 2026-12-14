package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(f = "AI", l = {536}, nl = {537}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$start$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserPrivacyGate$start$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserPrivacyGate$start$2(Continuation<? super DesktopBrowserPrivacyGate$start$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (FlowKt.combine((Flow)DesktopBrowserPrivacyGate.access$getCoordinator$p(DesktopBrowserPrivacyGate.this).getState(), (Flow)DesktopBrowserPrivacyGate.access$getCoordinator$p(DesktopBrowserPrivacyGate.this).getPrivacyShield(), new Function3<DesktopAppLockState, Boolean, Continuation<? super Unit>, Object>(null) {
              private int label;
              
              public final Object invokeSuspend(Object param1Object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                ResultKt.throwOnFailure(param1Object);
                return Unit.INSTANCE;
              }
            }).collect(new FlowCollector() {
            
            },  (Continuation)this) == object) ? object : Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserPrivacyGate$start$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$start$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */