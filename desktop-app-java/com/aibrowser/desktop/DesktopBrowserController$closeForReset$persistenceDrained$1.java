package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.InterruptibleKt;

@DebugMetadata(f = "AI", l = {3203}, nl = {3210}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$closeForReset$persistenceDrained$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$closeForReset$persistenceDrained$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private int label;
  
  DesktopBrowserController$closeForReset$persistenceDrained$1(Continuation<? super DesktopBrowserController$closeForReset$persistenceDrained$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (InterruptibleKt.runInterruptible((CoroutineContext)DesktopBrowserController.access$getInitializationDispatcher$p(DesktopBrowserController.this), DesktopBrowserController.this::invokeSuspend$lambda$0, (Continuation)this) == object) ? object : InterruptibleKt.runInterruptible((CoroutineContext)DesktopBrowserController.access$getInitializationDispatcher$p(DesktopBrowserController.this), DesktopBrowserController.this::invokeSuspend$lambda$0, (Continuation)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$closeForReset$persistenceDrained$1((Continuation)paramContinuation);
  }
  
  private static final boolean invokeSuspend$lambda$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.access$getProfilePersistence$p(paramDesktopBrowserController).lockInterruptibly();
    DesktopBrowserController.access$getProfilePersistence$p(paramDesktopBrowserController).unlock();
    return true;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$closeForReset$persistenceDrained$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */