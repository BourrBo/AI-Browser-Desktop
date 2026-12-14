package com.aibrowser.desktop;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {106}, nl = {107}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$refreshAvailability$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class CoordinatorDesktopAppLockActions$refreshAvailability$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private MutableStateFlow L$0$5f790d9c;
  
  private MutableStateFlow L$1$5f790d9c;
  
  private int label;
  
  CoordinatorDesktopAppLockActions$refreshAvailability$1(Continuation<? super CoordinatorDesktopAppLockActions$refreshAvailability$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    boolean bool;
    MutableStateFlow mutableStateFlow1;
    MutableStateFlow mutableStateFlow2;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        mutableStateFlow1 = CoordinatorDesktopAppLockActions.access$getAvailable$p(CoordinatorDesktopAppLockActions.this);
        try {
          MutableStateFlow mutableStateFlow = mutableStateFlow1;
          this.L$0$5f790d9c = mutableStateFlow1;
          this.L$1$5f790d9c = mutableStateFlow;
          this.label = 1;
          if (TimeoutKt.withTimeoutOrNull(60000L, new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                    case 0:
                      ResultKt.throwOnFailure(param1Object);
                      this.label = 1;
                      return (CoordinatorDesktopAppLockActions.access$getPlatform$p(CoordinatorDesktopAppLockActions.this).isAvailable((Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.access$getPlatform$p(CoordinatorDesktopAppLockActions.this).isAvailable((Continuation)this);
                    case 1:
                      ResultKt.throwOnFailure(param1Object);
                      return param1Object;
                  } 
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                
                public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                  return (Continuation)new Function2<>(CoordinatorDesktopAppLockActions.this, (Continuation)param1Continuation);
                }
              }(Continuation)this) == object)
            return object; 
          bool = Intrinsics.areEqual(TimeoutKt.withTimeoutOrNull(60000L, new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(null) {
                  private int label;
                  
                  public final Object invokeSuspend(Object param1Object) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                      case 0:
                        ResultKt.throwOnFailure(param1Object);
                        this.label = 1;
                        return (CoordinatorDesktopAppLockActions.access$getPlatform$p(CoordinatorDesktopAppLockActions.this).isAvailable((Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.access$getPlatform$p(CoordinatorDesktopAppLockActions.this).isAvailable((Continuation)this);
                      case 1:
                        ResultKt.throwOnFailure(param1Object);
                        return param1Object;
                    } 
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
                  
                  public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                    return (Continuation)new Function2<>(CoordinatorDesktopAppLockActions.this, (Continuation)param1Continuation);
                  }
                }(Continuation)this), Boxing.boxBoolean(true));
        } catch (CancellationException cancellationException) {
          throw paramObject = null;
        } catch (Exception exception) {
          bool = false;
        } 
        mutableStateFlow1.setValue(Boxing.boxBoolean(bool));
        return Unit.INSTANCE;
      case 1:
        mutableStateFlow2 = this.L$1$5f790d9c;
        mutableStateFlow1 = this.L$0$5f790d9c;
        ResultKt.throwOnFailure(bool);
        bool = Intrinsics.areEqual(bool, Boxing.boxBoolean(true));
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$refreshAvailability$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\CoordinatorDesktopAppLockActions$refreshAvailability$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */