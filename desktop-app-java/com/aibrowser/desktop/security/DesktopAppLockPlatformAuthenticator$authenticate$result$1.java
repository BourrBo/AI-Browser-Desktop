package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {368}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator$authenticate$result$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockPlatformAuthenticator$authenticate$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopPlatformAuthentication>, Object> {
  private int label;
  
  DesktopAppLockPlatformAuthenticator$authenticate$result$1(DesktopAppLockPlatformRequest paramDesktopAppLockPlatformRequest, Continuation<? super DesktopAppLockPlatformAuthenticator$authenticate$result$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (DesktopAppLockPlatformAuthenticator.access$getPlatform$p(DesktopAppLockPlatformAuthenticator.this).authenticate(this.$request, (Continuation<? super DesktopPlatformAuthentication>)this) == object) ? object : DesktopAppLockPlatformAuthenticator.access$getPlatform$p(DesktopAppLockPlatformAuthenticator.this).authenticate(this.$request, (Continuation<? super DesktopPlatformAuthentication>)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockPlatformAuthenticator$authenticate$result$1(this.$request, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformAuthenticator$authenticate$result$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */