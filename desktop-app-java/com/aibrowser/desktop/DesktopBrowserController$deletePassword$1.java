package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$deletePassword$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$deletePassword$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$deletePassword$1(String paramString, Continuation<? super DesktopBrowserController$deletePassword$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController.access$getPasswordVault$p(DesktopBrowserController.this).delete(this.$id);
    paramObject = DesktopBrowserController.access$getPasswordVault$p(DesktopBrowserController.this).summaries();
    MutableStateFlow mutableStateFlow = DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this);
    while (true) {
      Object object;
      DesktopBrowserState desktopBrowserState = DesktopBrowserState.copy$default$3f3e82bd(desktopBrowserState = (DesktopBrowserState)(object = mutableStateFlow.getValue()), false, null, null, null, 0L, null, null, null, null, null, (List)paramObject, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Saved login removed", null, false, null, -1025, 491519);
      if (mutableStateFlow.compareAndSet(object, desktopBrowserState))
        return Unit.INSTANCE; 
    } 
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$deletePassword$1(this.$id, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$deletePassword$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */