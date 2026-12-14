package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.model.DesktopBrowserState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$createOwnedEngine$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$createOwnedEngine$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$createOwnedEngine$2(DesktopBrowserController.RendererOperation paramRendererOperation, Ref.BooleanRef paramBooleanRef, Ref.ObjectRef<DesktopBrowserEngine> paramObjectRef, Continuation<? super DesktopBrowserController$createOwnedEngine$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    DesktopBrowserController.access$requireRendererAuthority(DesktopBrowserController.this, this.$operation);
    this.$constructionStarted.element = true;
    this.$created.element = DesktopBrowserController.access$getRendererFactory$p(DesktopBrowserController.this).create(((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this).getValue()).getSettings(), DesktopBrowserController.access$getRendererLaunchPolicy$p(DesktopBrowserController.this));
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$createOwnedEngine$2(this.$operation, this.$constructionStarted, this.$created, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$createOwnedEngine$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */