package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {101}, nl = {102}, i = {0}, s = {"L$1"}, n = {"opened"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopBrowserDataResetter$reset$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserDataResetter$reset$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private int label;
  
  DesktopBrowserDataResetter$reset$2(Continuation<? super DesktopBrowserDataResetter$reset$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    DesktopResetNode desktopResetNode;
    AutoCloseable autoCloseable;
    Object object1;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        DesktopBrowserDataResetter.access$validateLocation(DesktopBrowserDataResetter.this);
        desktopResetNode = DesktopBrowserDataResetter.access$getFiles$p(DesktopBrowserDataResetter.this).openRoot(DesktopBrowserDataResetter.access$getRoot$p(DesktopBrowserDataResetter.this));
        paramObject = DesktopBrowserDataResetter.this;
        object1 = null;
        try {
          DesktopResetNode desktopResetNode1;
          if (!((Intrinsics.areEqual((desktopResetNode1 = desktopResetNode).getPath(), DesktopBrowserDataResetter.access$getRoot$p((DesktopBrowserDataResetter)paramObject)) && desktopResetNode1.getDirectory()) ? 1 : 0)) {
            paramObject = "Failed requirement.";
            throw new IllegalArgumentException(paramObject.toString());
          } 
          this.L$0 = desktopResetNode;
          this.L$1 = SpillingKt.nullOutSpilledVariable(desktopResetNode1);
          this.label = 1;
          if (DesktopBrowserDataResetter.access$deletePinnedTree((DesktopBrowserDataResetter)paramObject, desktopResetNode1, (Continuation)this) == object2)
            return object2; 
        } catch (Throwable throwable) {
          object1 = paramObject = null;
          throw paramObject;
        } finally {
          AutoCloseableKt.closeFinally(desktopResetNode, (Throwable)object1);
        } 
        return Unit.INSTANCE;
      case 1:
        (DesktopResetNode)this.L$1;
        object1 = null;
        autoCloseable = (AutoCloseable)this.L$0;
        ResultKt.throwOnFailure(paramObject);
        AutoCloseableKt.closeFinally(autoCloseable, null);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserDataResetter$reset$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserDataResetter$reset$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */