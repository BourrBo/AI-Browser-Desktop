package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {975}, nl = {976}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$readCurrent$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class DesktopAppLockCoordinator$readCurrent$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopAppLockCoordinator$readCurrent$2(Continuation<? super DesktopAppLockCoordinator$readCurrent$2> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #4
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 190, 0 -> 32, 1 -> 128
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   40: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   43: astore_1
    //   44: aload_0
    //   45: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   48: astore_2
    //   49: aload_1
    //   50: dup
    //   51: astore_3
    //   52: monitorenter
    //   53: aload_2
    //   54: invokestatic access$getStarted$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   57: istore_2
    //   58: aload_3
    //   59: monitorexit
    //   60: iload_2
    //   61: goto -> 69
    //   64: astore_1
    //   65: aload_3
    //   66: monitorexit
    //   67: aload_1
    //   68: athrow
    //   69: ifne -> 76
    //   72: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   75: areturn
    //   76: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
    //   79: aload_0
    //   80: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   83: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
    //   86: checkcast kotlin/coroutines/CoroutineContext
    //   89: invokevirtual plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    //   92: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$readCurrent$2$loaded$1
    //   95: dup
    //   96: aload_0
    //   97: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   100: aconst_null
    //   101: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   104: checkcast kotlin/jvm/functions/Function2
    //   107: aload_0
    //   108: checkcast kotlin/coroutines/Continuation
    //   111: aload_0
    //   112: iconst_1
    //   113: putfield label : I
    //   116: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   119: dup
    //   120: aload #4
    //   122: if_acmpne -> 133
    //   125: aload #4
    //   127: areturn
    //   128: aload_1
    //   129: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   132: aload_1
    //   133: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
    //   136: astore_1
    //   137: aload_0
    //   138: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   141: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   144: astore_2
    //   145: aload_0
    //   146: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   149: astore_3
    //   150: aload_2
    //   151: dup
    //   152: astore_2
    //   153: monitorenter
    //   154: aload_3
    //   155: aload_1
    //   156: invokestatic access$install : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;)V
    //   159: aload_3
    //   160: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   163: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   166: pop
    //   167: aload_2
    //   168: monitorexit
    //   169: goto -> 177
    //   172: astore_1
    //   173: aload_2
    //   174: monitorexit
    //   175: aload_1
    //   176: athrow
    //   177: aload_0
    //   178: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   183: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   186: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   189: areturn
    //   190: new java/lang/IllegalStateException
    //   193: dup
    //   194: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   196: invokespecial <init> : (Ljava/lang/String;)V
    //   199: athrow
    // Exception table:
    //   from	to	target	type
    //   53	58	64	finally
    //   154	167	172	finally
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$readCurrent$2((Continuation)paramContinuation);
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$readCurrent$2$loaded$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$readCurrent$2$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$readCurrent$2$loaded$1(Continuation<? super DesktopAppLockCoordinator$readCurrent$2$loaded$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      return DesktopAppLockCoordinator.access$safeLoad(DesktopAppLockCoordinator.this);
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$readCurrent$2$loaded$1((Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$readCurrent$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */