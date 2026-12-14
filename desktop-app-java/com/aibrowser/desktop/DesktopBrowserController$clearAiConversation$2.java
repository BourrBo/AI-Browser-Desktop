package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {3654}, nl = {3655}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$clearAiConversation$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$clearAiConversation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Mutex L$0$5f790d9c;
  
  private DesktopBrowserController L$1$5f790d9c;
  
  private long J$0;
  
  private int label;
  
  DesktopBrowserController$clearAiConversation$2(long paramLong, Continuation<? super DesktopBrowserController$clearAiConversation$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Mutex mutex;
    DesktopBrowserController desktopBrowserController;
    long l;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        mutex = DesktopBrowserController.access$getAiPersistenceMutex$p(DesktopBrowserController.this);
        desktopBrowserController = DesktopBrowserController.this;
        l = this.$revision;
        this.L$0$5f790d9c = mutex;
        this.L$1$5f790d9c = desktopBrowserController;
        this.J$0 = l;
        this.label = 1;
        if (mutex.lock(null, (Continuation)this) == object)
          return object; 
        try {
          if (DesktopBrowserController.access$getAiPersistenceRevision$p(desktopBrowserController).get() == l)
            DesktopBrowserController.access$getAiConversationStore$p(desktopBrowserController).clear(); 
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
      case 1:
        l = this.J$0;
        desktopBrowserController = this.L$1$5f790d9c;
        mutex = this.L$0$5f790d9c;
        ResultKt.throwOnFailure(paramObject);
        try {
          if (DesktopBrowserController.access$getAiPersistenceRevision$p(desktopBrowserController).get() == l)
            DesktopBrowserController.access$getAiConversationStore$p(desktopBrowserController).clear(); 
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$clearAiConversation$2(this.$revision, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$clearAiConversation$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */