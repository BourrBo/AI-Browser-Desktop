package com.aibrowser.desktop;

import com.aibrowser.desktop.security.WindowsUserVerification;
import com.aibrowser.desktop.security.WindowsVerificationResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(f = "AI", l = {188}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopPasswordPorts$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\030\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;"})
final class null extends SuspendLambda implements Function1<Continuation<? super WindowsVerificationResult>, Object> {
  private int label;
  
  null(WindowsUserVerification paramWindowsUserVerification, Continuation<? super null> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super WindowsVerificationResult>, Object>(this.$userVerification, null) {
              private int label;
              
              public final Object invokeSuspend(Object param2Object) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                  case 0:
                    ResultKt.throwOnFailure(param2Object);
                    this.label = 1;
                    return (this.$userVerification.verifySavedPassword$AI_Browser_desktop_app((Continuation)this) == object) ? object : this.$userVerification.verifySavedPassword$AI_Browser_desktop_app((Continuation)this);
                  case 1:
                    ResultKt.throwOnFailure(param2Object);
                    return param2Object;
                } 
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
              }
              
              public final Continuation<Unit> create(Object param2Object, Continuation<?> param2Continuation) {
                return (Continuation)new Function2<>(this.$userVerification, (Continuation)param2Continuation);
              }
            }(Continuation)this) == object) ? object : BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super WindowsVerificationResult>, Object>(this.$userVerification, null) {
              private int label;
              
              public final Object invokeSuspend(Object param2Object) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                  case 0:
                    ResultKt.throwOnFailure(param2Object);
                    this.label = 1;
                    return (this.$userVerification.verifySavedPassword$AI_Browser_desktop_app((Continuation)this) == object) ? object : this.$userVerification.verifySavedPassword$AI_Browser_desktop_app((Continuation)this);
                  case 1:
                    ResultKt.throwOnFailure(param2Object);
                    return param2Object;
                } 
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
              }
              
              public final Continuation<Unit> create(Object param2Object, Continuation<?> param2Continuation) {
                return (Continuation)new Function2<>(this.$userVerification, (Continuation)param2Continuation);
              }
            }(Continuation)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new Object(this.$userVerification, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPasswordPorts$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */