package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopCredentialSummary;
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

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$finishInitialization$passwords$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\016\n\000\n\002\020 \n\002\030\002\n\002\030\002\020\000\032\b\022\004\022\0020\0020\001*\0020\003H\n"}, d2 = {"<anonymous>", "", "Lcom/aibrowser/desktop/model/DesktopCredentialSummary;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$finishInitialization$passwords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends DesktopCredentialSummary>>, Object> {
  private int label;
  
  DesktopBrowserController$finishInitialization$passwords$1(Continuation<? super DesktopBrowserController$finishInitialization$passwords$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    return DesktopBrowserController.access$getPasswordVault$p(DesktopBrowserController.this).summaries();
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$finishInitialization$passwords$1((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$finishInitialization$passwords$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */