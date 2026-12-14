package com.aibrowser.desktop;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {576}, nl = {577}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$startInitializationIfReady$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserPrivacyGate$startInitializationIfReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserPrivacyGate$startInitializationIfReady$1(long paramLong, Continuation<? super DesktopBrowserPrivacyGate$startInitializationIfReady$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        try {
          if (!DesktopBrowserPrivacyGate.access$authorized(DesktopBrowserPrivacyGate.this) || !DesktopBrowserPrivacyGate.access$getBrowser$p(DesktopBrowserPrivacyGate.this).authorizePrivacyEpoch(this.$issuedEpoch))
            throw new CancellationException("Browser initialization authority was revoked."); 
          this.label = 1;
          if (DesktopBrowserPrivacyGate.access$getBrowser$p(DesktopBrowserPrivacyGate.this).initialize((Continuation<? super Unit>)this) == object)
            return object; 
          DesktopBrowserPrivacyGate.access$setReady$p(DesktopBrowserPrivacyGate.this, true);
          DesktopBrowserPrivacyGate.this.reconcile();
        } catch (CancellationException cancellationException) {
          DesktopBrowserPrivacyGate.access$setReady$p(DesktopBrowserPrivacyGate.this, false);
          DesktopBrowserPrivacyGate.access$setAttempted$p(DesktopBrowserPrivacyGate.this, false);
          DesktopBrowserPrivacyGate.access$setRetryRequiresSignal$p(DesktopBrowserPrivacyGate.this, DesktopBrowserPrivacyGate.access$hasShellAuthority(DesktopBrowserPrivacyGate.this));
          DesktopBrowserPrivacyGate.access$shield(DesktopBrowserPrivacyGate.this);
          throw cancellationException;
        } catch (Exception exception) {
          DesktopBrowserPrivacyGate.access$shield(DesktopBrowserPrivacyGate.this);
        } 
        return Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(cancellationException);
        DesktopBrowserPrivacyGate.access$setReady$p(DesktopBrowserPrivacyGate.this, true);
        DesktopBrowserPrivacyGate.this.reconcile();
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserPrivacyGate$startInitializationIfReady$1(this.$issuedEpoch, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$startInitializationIfReady$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */