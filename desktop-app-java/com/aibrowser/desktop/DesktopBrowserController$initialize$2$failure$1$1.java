package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$initialize$2$failure$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/model/DesktopProfile;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$initialize$2$failure$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopProfile>, Object> {
  private int label;
  
  DesktopBrowserController$initialize$2$failure$1$1(DesktopBrowserController paramDesktopBrowserController, Continuation<? super DesktopBrowserController$initialize$2$failure$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    return DesktopBrowserController.access$getProfileStore$p(this.$this_runCatching).load();
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$initialize$2$failure$1$1(this.$this_runCatching, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$initialize$2$failure$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */