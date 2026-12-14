package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector$connectStream$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\002\b\002\n\002\030\002\n\002\030\002\n\002\030\002\020\000\032\004\030\001H\001\"\f\b\000\020\001*\0060\002j\002`\003*\0020\004H\n"}, d2 = {"<anonymous>", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lkotlinx/coroutines/CoroutineScope;"})
final class WindowsNamedPipeConnector$connectStream$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
  private int label;
  
  WindowsNamedPipeConnector$connectStream$2(Function0<? extends T> paramFunction0, Continuation<? super WindowsNamedPipeConnector$connectStream$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<T> paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    paramObject = (Object<T>)this.$open;
    try {
      paramObject = (Object<T>)Result.constructor-impl(paramObject.invoke());
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    return Result.isFailure-impl(object = object) ? null : object;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WindowsNamedPipeConnector$connectStream$2(this.$open, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsNamedPipeConnector$connectStream$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */