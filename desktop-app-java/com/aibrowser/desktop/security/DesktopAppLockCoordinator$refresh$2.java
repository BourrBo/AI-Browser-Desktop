package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {1176, 675}, nl = {1177, 676}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$refresh$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class DesktopAppLockCoordinator$refresh$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Mutex L$0$5f790d9c;
  
  private DesktopAppLockCoordinator L$1$5f790d9c;
  
  private int label;
  
  DesktopAppLockCoordinator$refresh$2(Continuation<? super DesktopAppLockCoordinator$refresh$2> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #5
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 240, 0 -> 36, 1 -> 87, 2 -> 163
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
    //   79: aload #5
    //   81: if_acmpne -> 107
    //   84: aload #5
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
    //   118: istore #4
    //   120: aload_1
    //   121: monitorexit
    //   122: iload #4
    //   124: goto -> 132
    //   127: astore_3
    //   128: aload_1
    //   129: monitorexit
    //   130: aload_3
    //   131: athrow
    //   132: ifne -> 212
    //   135: aload_3
    //   136: aload_0
    //   137: dup
    //   138: aload_2
    //   139: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   142: aload_0
    //   143: aload_3
    //   144: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   147: aload_0
    //   148: iconst_2
    //   149: putfield label : I
    //   152: invokestatic access$readCurrent$10edd8bd : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$refresh$2;)Ljava/lang/Object;
    //   155: aload #5
    //   157: if_acmpne -> 183
    //   160: aload #5
    //   162: areturn
    //   163: aload_0
    //   164: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   167: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   170: astore_3
    //   171: aload_0
    //   172: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   175: checkcast kotlinx/coroutines/sync/Mutex
    //   178: astore_2
    //   179: aload_1
    //   180: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   183: aload_3
    //   184: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   187: dup
    //   188: astore_1
    //   189: monitorenter
    //   190: aload_3
    //   191: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   194: aload_3
    //   195: invokestatic access$publish : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   198: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   201: pop
    //   202: aload_1
    //   203: monitorexit
    //   204: goto -> 212
    //   207: astore_3
    //   208: aload_1
    //   209: monitorexit
    //   210: aload_3
    //   211: athrow
    //   212: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   215: pop
    //   216: aload_2
    //   217: aconst_null
    //   218: invokeinterface unlock : (Ljava/lang/Object;)V
    //   223: goto -> 236
    //   226: astore_1
    //   227: aload_2
    //   228: aconst_null
    //   229: invokeinterface unlock : (Ljava/lang/Object;)V
    //   234: aload_1
    //   235: athrow
    //   236: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   239: areturn
    //   240: new java/lang/IllegalStateException
    //   243: dup
    //   244: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   246: invokespecial <init> : (Ljava/lang/String;)V
    //   249: athrow
    // Exception table:
    //   from	to	target	type
    //   107	155	226	finally
    //   114	120	127	finally
    //   179	216	226	finally
    //   190	202	207	finally
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$refresh$2((Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$refresh$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */