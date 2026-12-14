package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$start$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\020\002\n\000\n\002\030\002\n\002\020\013\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\002\032\0020\004H\n"}, d2 = {"<anonymous>", "", "<unused var>", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", ""})
final class null extends SuspendLambda implements Function3<DesktopAppLockState, Boolean, Continuation<? super Unit>, Object> {
  private int label;
  
  null(Continuation<? super null> paramContinuation) {
    super(3, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate$start$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */