package com.aibrowser.desktop.security;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {1176, 645}, nl = {1177, 655}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$2"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "cancellation"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$start$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class DesktopAppLockCoordinator$start$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Mutex L$0$5f790d9c;
  
  private DesktopAppLockCoordinator L$1$5f790d9c;
  
  private Ref.ObjectRef L$2$5f790d9c;
  
  private int label;
  
  DesktopAppLockCoordinator$start$2(Continuation<? super DesktopAppLockCoordinator$start$2> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #6
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 362, 0 -> 36, 1 -> 87, 2 -> 205
    //   36: aload_1
    //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   40: aload_0
    //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   44: invokestatic access$getMutex$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/sync/Mutex;
    //   47: astore_2
    //   48: aload_0
    //   49: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   52: astore_3
    //   53: aload_2
    //   54: aconst_null
    //   55: aload_0
    //   56: checkcast kotlin/coroutines/Continuation
    //   59: aload_0
    //   60: aload_2
    //   61: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   64: aload_0
    //   65: aload_3
    //   66: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   69: aload_0
    //   70: iconst_1
    //   71: putfield label : I
    //   74: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   79: aload #6
    //   81: if_acmpne -> 107
    //   84: aload #6
    //   86: areturn
    //   87: aload_0
    //   88: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   91: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   94: astore_3
    //   95: aload_0
    //   96: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   99: checkcast kotlinx/coroutines/sync/Mutex
    //   102: astore_2
    //   103: aload_1
    //   104: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   107: aload_3
    //   108: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   111: dup
    //   112: astore_1
    //   113: monitorenter
    //   114: aload_3
    //   115: invokestatic access$getResetFinalized$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   118: istore #5
    //   120: aload_1
    //   121: monitorexit
    //   122: iload #5
    //   124: goto -> 132
    //   127: astore_3
    //   128: aload_1
    //   129: monitorexit
    //   130: aload_3
    //   131: athrow
    //   132: ifne -> 334
    //   135: new kotlin/jvm/internal/Ref$ObjectRef
    //   138: dup
    //   139: invokespecial <init> : ()V
    //   142: astore #4
    //   144: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
    //   147: aload_3
    //   148: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
    //   151: checkcast kotlin/coroutines/CoroutineContext
    //   154: invokevirtual plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    //   157: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$start$2$1$loaded$1
    //   160: dup
    //   161: aload_3
    //   162: aload #4
    //   164: aconst_null
    //   165: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    //   168: checkcast kotlin/jvm/functions/Function2
    //   171: aload_0
    //   172: dup
    //   173: aload_2
    //   174: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   177: aload_0
    //   178: aload_3
    //   179: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   182: aload_0
    //   183: aload #4
    //   185: putfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   188: aload_0
    //   189: iconst_2
    //   190: putfield label : I
    //   193: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   196: dup
    //   197: aload #6
    //   199: if_acmpne -> 235
    //   202: aload #6
    //   204: areturn
    //   205: aload_0
    //   206: getfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   209: checkcast kotlin/jvm/internal/Ref$ObjectRef
    //   212: astore #4
    //   214: aload_0
    //   215: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   218: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   221: astore_3
    //   222: aload_0
    //   223: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   226: checkcast kotlinx/coroutines/sync/Mutex
    //   229: astore_2
    //   230: aload_1
    //   231: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   234: aload_1
    //   235: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
    //   238: astore_1
    //   239: aload_0
    //   240: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   245: invokestatic isActive : (Lkotlin/coroutines/CoroutineContext;)Z
    //   248: istore #5
    //   250: aload_3
    //   251: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   254: dup
    //   255: astore #6
    //   257: monitorenter
    //   258: aload_3
    //   259: iconst_1
    //   260: invokestatic access$setStarted$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Z)V
    //   263: aload_3
    //   264: aload_1
    //   265: invokestatic access$install : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;)V
    //   268: aload_3
    //   269: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   272: aload #4
    //   274: getfield element : Ljava/lang/Object;
    //   277: ifnonnull -> 285
    //   280: iload #5
    //   282: ifne -> 289
    //   285: aload_3
    //   286: invokestatic access$revoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   289: aload_3
    //   290: invokestatic access$publish : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   293: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   296: pop
    //   297: aload #6
    //   299: monitorexit
    //   300: goto -> 309
    //   303: astore_1
    //   304: aload #6
    //   306: monitorexit
    //   307: aload_1
    //   308: athrow
    //   309: aload #4
    //   311: getfield element : Ljava/lang/Object;
    //   314: checkcast java/util/concurrent/CancellationException
    //   317: dup
    //   318: ifnull -> 324
    //   321: dup
    //   322: astore_1
    //   323: athrow
    //   324: pop
    //   325: aload_0
    //   326: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   331: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   334: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   337: pop
    //   338: aload_2
    //   339: aconst_null
    //   340: invokeinterface unlock : (Ljava/lang/Object;)V
    //   345: goto -> 358
    //   348: astore_1
    //   349: aload_2
    //   350: aconst_null
    //   351: invokeinterface unlock : (Ljava/lang/Object;)V
    //   356: aload_1
    //   357: athrow
    //   358: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   361: areturn
    //   362: new java/lang/IllegalStateException
    //   365: dup
    //   366: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   368: invokespecial <init> : (Ljava/lang/String;)V
    //   371: athrow
    // Exception table:
    //   from	to	target	type
    //   107	196	348	finally
    //   114	120	127	finally
    //   230	338	348	finally
    //   258	297	303	finally
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$start$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$start$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */