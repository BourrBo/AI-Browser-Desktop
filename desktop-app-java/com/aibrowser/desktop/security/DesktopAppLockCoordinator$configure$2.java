package com.aibrowser.desktop.security;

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

@DebugMetadata(f = "AI", l = {721, 722, 723}, nl = {722, 723, 731}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configure$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
final class DesktopAppLockCoordinator$configure$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$1;
  
  private Object L$2;
  
  private int label;
  
  DesktopAppLockCoordinator$configure$2(boolean paramBoolean, DesktopAppLockTimeout paramDesktopAppLockTimeout, Continuation<? super DesktopAppLockCoordinator$configure$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast java/util/List
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore #4
    //   13: aload_0
    //   14: getfield label : I
    //   17: tableswitch default -> 362, 0 -> 48, 1 -> 154, 2 -> 240, 3 -> 321
    //   48: aload_1
    //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   52: aload_0
    //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.DISABLED : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   59: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   62: dup
    //   63: ifnonnull -> 77
    //   66: pop
    //   67: aload_0
    //   68: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   71: aconst_null
    //   72: iconst_1
    //   73: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   76: areturn
    //   77: astore_3
    //   78: aload_2
    //   79: iconst_0
    //   80: invokeinterface get : (I)Ljava/lang/Object;
    //   85: checkcast [C
    //   88: aload_2
    //   89: iconst_1
    //   90: invokeinterface get : (I)Ljava/lang/Object;
    //   95: checkcast [C
    //   98: invokestatic access$validateDesktopPassword : ([C[C)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   101: dup
    //   102: ifnull -> 108
    //   105: dup
    //   106: astore_1
    //   107: areturn
    //   108: pop
    //   109: aload_0
    //   110: getfield $quickUnlockEnabled : Z
    //   113: ifeq -> 180
    //   116: aload_0
    //   117: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   120: invokestatic access$getPlatformAuthenticator$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;
    //   123: aload_0
    //   124: checkcast kotlin/coroutines/Continuation
    //   127: aload_0
    //   128: aload_2
    //   129: putfield L$0 : Ljava/lang/Object;
    //   132: aload_0
    //   133: aload_3
    //   134: putfield L$1 : Ljava/lang/Object;
    //   137: aload_0
    //   138: iconst_1
    //   139: putfield label : I
    //   142: invokevirtual available : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   145: dup
    //   146: aload #4
    //   148: if_acmpne -> 167
    //   151: aload #4
    //   153: areturn
    //   154: aload_0
    //   155: getfield L$1 : Ljava/lang/Object;
    //   158: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   161: astore_3
    //   162: aload_1
    //   163: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   166: aload_1
    //   167: checkcast java/lang/Boolean
    //   170: invokevirtual booleanValue : ()Z
    //   173: ifne -> 180
    //   176: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   179: areturn
    //   180: aload_0
    //   181: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   184: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
    //   187: checkcast kotlin/coroutines/CoroutineContext
    //   190: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$configure$2$credential$1
    //   193: dup
    //   194: aload_0
    //   195: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   198: aload_2
    //   199: aconst_null
    //   200: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    //   203: checkcast kotlin/jvm/functions/Function2
    //   206: aload_0
    //   207: checkcast kotlin/coroutines/Continuation
    //   210: aload_0
    //   211: aload_2
    //   212: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   215: putfield L$0 : Ljava/lang/Object;
    //   218: aload_0
    //   219: aload_3
    //   220: putfield L$1 : Ljava/lang/Object;
    //   223: aload_0
    //   224: iconst_2
    //   225: putfield label : I
    //   228: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   231: dup
    //   232: aload #4
    //   234: if_acmpne -> 253
    //   237: aload #4
    //   239: areturn
    //   240: aload_0
    //   241: getfield L$1 : Ljava/lang/Object;
    //   244: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   247: astore_3
    //   248: aload_1
    //   249: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   252: aload_1
    //   253: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   256: astore_1
    //   257: aload_0
    //   258: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   261: aload_3
    //   262: aload_1
    //   263: aload_0
    //   264: getfield $quickUnlockEnabled : Z
    //   267: aload_0
    //   268: getfield $timeout : Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
    //   271: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;)Lkotlin/jvm/functions/Function1;
    //   276: aload_0
    //   277: checkcast kotlin/coroutines/Continuation
    //   280: aload_0
    //   281: aload_2
    //   282: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   285: putfield L$0 : Ljava/lang/Object;
    //   288: aload_0
    //   289: aload_3
    //   290: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   293: putfield L$1 : Ljava/lang/Object;
    //   296: aload_0
    //   297: aload_1
    //   298: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   301: putfield L$2 : Ljava/lang/Object;
    //   304: aload_0
    //   305: iconst_3
    //   306: putfield label : I
    //   309: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   312: dup
    //   313: aload #4
    //   315: if_acmpne -> 342
    //   318: aload #4
    //   320: areturn
    //   321: aload_0
    //   322: getfield L$2 : Ljava/lang/Object;
    //   325: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   328: pop
    //   329: aload_0
    //   330: getfield L$1 : Ljava/lang/Object;
    //   333: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   336: pop
    //   337: aload_1
    //   338: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   341: aload_1
    //   342: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   345: dup
    //   346: astore_1
    //   347: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   350: if_acmpne -> 360
    //   353: aload_0
    //   354: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   357: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   360: aload_1
    //   361: areturn
    //   362: new java/lang/IllegalStateException
    //   365: dup
    //   366: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   368: invokespecial <init> : (Ljava/lang/String;)V
    //   371: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$configure$2 desktopAppLockCoordinator$configure$2;
    (desktopAppLockCoordinator$configure$2 = new DesktopAppLockCoordinator$configure$2(this.$quickUnlockEnabled, this.$timeout, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$configure$2;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockCredential paramDesktopAppLockCredential, boolean paramBoolean, DesktopAppLockTimeout paramDesktopAppLockTimeout, DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    DesktopAppLockMode desktopAppLockMode = DesktopAppLockMode.MASTER_PASSWORD;
    return new DesktopAppLockAggregate(0, desktopAppLockMode, paramDesktopAppLockCredential, paramBoolean, paramDesktopAppLockTimeout, 0, 0L, 97);
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configure$2$credential$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$configure$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$configure$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$configure$2$credential$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      return DesktopAppLockCoordinator.access$getVerifier$p(DesktopAppLockCoordinator.this).create(this.$copies.get(0), this.$copies.get(1));
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$configure$2$credential$1(this.$copies, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$configure$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */