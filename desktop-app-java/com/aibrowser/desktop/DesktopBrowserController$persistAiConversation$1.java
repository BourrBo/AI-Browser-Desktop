package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopAiMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {3654}, nl = {3655}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$launch", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$persistAiConversation$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$persistAiConversation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Mutex L$1$5f790d9c;
  
  private DesktopBrowserController L$2$5f790d9c;
  
  private Object L$3;
  
  private long J$0;
  
  private int label;
  
  DesktopBrowserController$persistAiConversation$1(long paramLong, List<DesktopAiMessage> paramList, Continuation<? super DesktopBrowserController$persistAiConversation$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Mutex mutex;
    DesktopBrowserController desktopBrowserController;
    long l;
    List<DesktopAiMessage> list;
    CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        mutex = DesktopBrowserController.access$getAiPersistenceMutex$p(DesktopBrowserController.this);
        desktopBrowserController = DesktopBrowserController.this;
        l = this.$revision;
        list = this.$messages;
        this.L$0 = coroutineScope;
        this.L$1$5f790d9c = mutex;
        this.L$2$5f790d9c = desktopBrowserController;
        this.L$3 = list;
        this.J$0 = l;
        this.label = 1;
        if (mutex.lock(null, (Continuation)this) == object)
          return object; 
        try {
          if (DesktopBrowserController.access$getAiPersistenceRevision$p(desktopBrowserController).get() == l)
            try {
              DesktopBrowserController.access$getAiConversationStore$p(desktopBrowserController).save(list);
              Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
              Result.constructor-impl(ResultKt.createFailure(throwable));
            }  
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
      case 1:
        l = this.J$0;
        list = (List<DesktopAiMessage>)this.L$3;
        desktopBrowserController = this.L$2$5f790d9c;
        mutex = this.L$1$5f790d9c;
        ResultKt.throwOnFailure(paramObject);
        try {
          if (DesktopBrowserController.access$getAiPersistenceRevision$p(desktopBrowserController).get() == l)
            try {
              DesktopBrowserController.access$getAiConversationStore$p(desktopBrowserController).save(list);
              Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
              Result.constructor-impl(ResultKt.createFailure(throwable));
            }  
        } finally {
          mutex.unlock(null);
        } 
        return Unit.INSTANCE;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$persistAiConversation$1 desktopBrowserController$persistAiConversation$1;
    (desktopBrowserController$persistAiConversation$1 = new DesktopBrowserController$persistAiConversation$1(this.$revision, this.$messages, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$persistAiConversation$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$persistAiConversation$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */