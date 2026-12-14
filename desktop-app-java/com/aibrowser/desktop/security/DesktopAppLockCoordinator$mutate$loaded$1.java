package com.aibrowser.desktop.security;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$mutate$loaded$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopAppLockCoordinator$mutate$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
  private int label;
  
  DesktopAppLockCoordinator$mutate$loaded$1(DesktopAppLockAggregate paramDesktopAppLockAggregate, Function1<? super DesktopAppLockAggregate, DesktopAppLockAggregate> paramFunction1, Ref.ObjectRef<DesktopAppLockAggregate> paramObjectRef, Ref.BooleanRef paramBooleanRef, Ref.ObjectRef<CancellationException> paramObjectRef1, Continuation<? super DesktopAppLockCoordinator$mutate$loaded$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<DesktopAppLockAggregate> paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast kotlinx/coroutines/CoroutineScope
    //   7: pop
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: pop
    //   12: aload_0
    //   13: getfield label : I
    //   16: pop
    //   17: aload_1
    //   18: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   21: aload_0
    //   22: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   25: astore_2
    //   26: aload_0
    //   27: getfield $expected : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   30: astore_3
    //   31: aload_0
    //   32: getfield $transform : Lkotlin/jvm/functions/Function1;
    //   35: astore #4
    //   37: aload_0
    //   38: getfield $desired : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   41: astore_1
    //   42: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   45: pop
    //   46: aload_2
    //   47: invokestatic access$getStore$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockStore;
    //   50: aload_3
    //   51: aload #4
    //   53: aload_1
    //   54: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function1;
    //   59: invokevirtual update : (Lkotlin/jvm/functions/Function1;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   62: astore_1
    //   63: new com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   66: dup
    //   67: aload_1
    //   68: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;)V
    //   71: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   74: astore_1
    //   75: goto -> 91
    //   78: astore_1
    //   79: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   82: pop
    //   83: aload_1
    //   84: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   87: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   90: astore_1
    //   91: aload_1
    //   92: astore_1
    //   93: aload_0
    //   94: getfield $failed : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   97: astore_2
    //   98: aload_0
    //   99: getfield $cancellation : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   102: astore_3
    //   103: aload_0
    //   104: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   107: astore #4
    //   109: aload_1
    //   110: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   113: dup
    //   114: ifnonnull -> 120
    //   117: pop
    //   118: aload_1
    //   119: areturn
    //   120: dup
    //   121: astore_1
    //   122: invokestatic access$operationalExceptionOrThrow : (Ljava/lang/Throwable;)Ljava/lang/Exception;
    //   125: astore_1
    //   126: aload_2
    //   127: iconst_1
    //   128: putfield element : Z
    //   131: aload_3
    //   132: aload_1
    //   133: instanceof java/util/concurrent/CancellationException
    //   136: ifeq -> 146
    //   139: aload_1
    //   140: checkcast java/util/concurrent/CancellationException
    //   143: goto -> 147
    //   146: aconst_null
    //   147: putfield element : Ljava/lang/Object;
    //   150: aload #4
    //   152: invokestatic access$safeLoad : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;
    //   155: areturn
    // Exception table:
    //   from	to	target	type
    //   42	75	78	java/lang/Throwable
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$mutate$loaded$1 desktopAppLockCoordinator$mutate$loaded$1;
    (desktopAppLockCoordinator$mutate$loaded$1 = new DesktopAppLockCoordinator$mutate$loaded$1(this.$expected, this.$transform, this.$desired, this.$failed, this.$cancellation, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$mutate$loaded$1;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$0$0(DesktopAppLockAggregate paramDesktopAppLockAggregate1, Function1 paramFunction1, Ref.ObjectRef paramObjectRef, DesktopAppLockAggregate paramDesktopAppLockAggregate2) {
    if (!((paramDesktopAppLockAggregate2.getMode() == paramDesktopAppLockAggregate1.getMode() && Intrinsics.areEqual(paramDesktopAppLockAggregate2.getCredential(), paramDesktopAppLockAggregate1.getCredential())) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    Object object;
    DesktopAppLockAggregate desktopAppLockAggregate = (DesktopAppLockAggregate)(object = paramFunction1.invoke(paramDesktopAppLockAggregate2));
    paramObjectRef.element = desktopAppLockAggregate;
    return (DesktopAppLockAggregate)object;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$mutate$loaded$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */