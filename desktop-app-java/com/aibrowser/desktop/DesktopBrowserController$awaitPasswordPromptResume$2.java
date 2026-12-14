package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$awaitPasswordPromptResume$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\f\n\000\n\002\020\013\n\000\n\002\020\t\020\000\032\0020\0012\006\020\002\032\0020\003H\n"}, d2 = {"<anonymous>", "", "it", ""})
final class DesktopBrowserController$awaitPasswordPromptResume$2 extends SuspendLambda implements Function2<Long, Continuation<? super Boolean>, Object> {
  private int label;
  
  DesktopBrowserController$awaitPasswordPromptResume$2(DesktopBrowserController.PasswordAccess paramPasswordAccess, Continuation<? super DesktopBrowserController$awaitPasswordPromptResume$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    return Boxing.boxBoolean((!DesktopBrowserController.access$samePasswordTarget(DesktopBrowserController.this, this.$access) || DesktopBrowserController.access$isCurrentPasswordAccess(DesktopBrowserController.this, this.$access)));
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$awaitPasswordPromptResume$2(this.$access, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$awaitPasswordPromptResume$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */