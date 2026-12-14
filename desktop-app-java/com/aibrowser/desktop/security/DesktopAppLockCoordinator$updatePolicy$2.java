package com.aibrowser.desktop.security;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {768, 772}, nl = {770, -1}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"current", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$updatePolicy$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "<unused var>", "", ""})
final class DesktopAppLockCoordinator$updatePolicy$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$0;
  
  private int label;
  
  DesktopAppLockCoordinator$updatePolicy$2(boolean paramBoolean, DesktopAppLockTimeout paramDesktopAppLockTimeout, Continuation<? super DesktopAppLockCoordinator$updatePolicy$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #4
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 233, 0 -> 36, 1 -> 146, 2 -> 219
    //   36: aload_1
    //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   40: aload_0
    //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   44: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   47: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   50: dup
    //   51: ifnonnull -> 65
    //   54: pop
    //   55: aload_0
    //   56: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   59: aconst_null
    //   60: iconst_1
    //   61: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   64: areturn
    //   65: astore_2
    //   66: aload_0
    //   67: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   70: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   73: astore_1
    //   74: aload_0
    //   75: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   78: astore_3
    //   79: aload_1
    //   80: dup
    //   81: astore_1
    //   82: monitorenter
    //   83: aload_3
    //   84: invokestatic access$getAuthorized$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   87: istore_3
    //   88: aload_1
    //   89: monitorexit
    //   90: iload_3
    //   91: goto -> 99
    //   94: astore_2
    //   95: aload_1
    //   96: monitorexit
    //   97: aload_2
    //   98: athrow
    //   99: ifne -> 106
    //   102: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   105: areturn
    //   106: aload_0
    //   107: getfield $quickUnlockEnabled : Z
    //   110: ifeq -> 172
    //   113: aload_0
    //   114: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   117: invokestatic access$getPlatformAuthenticator$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;
    //   120: aload_0
    //   121: checkcast kotlin/coroutines/Continuation
    //   124: aload_0
    //   125: aload_2
    //   126: putfield L$0 : Ljava/lang/Object;
    //   129: aload_0
    //   130: iconst_1
    //   131: putfield label : I
    //   134: invokevirtual available : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   137: dup
    //   138: aload #4
    //   140: if_acmpne -> 159
    //   143: aload #4
    //   145: areturn
    //   146: aload_0
    //   147: getfield L$0 : Ljava/lang/Object;
    //   150: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   153: astore_2
    //   154: aload_1
    //   155: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   158: aload_1
    //   159: checkcast java/lang/Boolean
    //   162: invokevirtual booleanValue : ()Z
    //   165: ifne -> 172
    //   168: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   171: areturn
    //   172: aload_0
    //   173: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   176: aload_2
    //   177: aload_0
    //   178: getfield $quickUnlockEnabled : Z
    //   181: aload_0
    //   182: getfield $timeout : Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
    //   185: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;)Lkotlin/jvm/functions/Function1;
    //   190: aload_0
    //   191: checkcast kotlin/coroutines/Continuation
    //   194: aload_0
    //   195: aload_2
    //   196: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   199: putfield L$0 : Ljava/lang/Object;
    //   202: aload_0
    //   203: iconst_2
    //   204: putfield label : I
    //   207: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   210: dup
    //   211: aload #4
    //   213: if_acmpne -> 232
    //   216: aload #4
    //   218: areturn
    //   219: aload_0
    //   220: getfield L$0 : Ljava/lang/Object;
    //   223: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   226: pop
    //   227: aload_1
    //   228: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   231: aload_1
    //   232: areturn
    //   233: new java/lang/IllegalStateException
    //   236: dup
    //   237: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   239: invokespecial <init> : (Ljava/lang/String;)V
    //   242: athrow
    // Exception table:
    //   from	to	target	type
    //   83	88	94	finally
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$updatePolicy$2(this.$quickUnlockEnabled, this.$timeout, (Continuation)paramContinuation);
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$1(boolean paramBoolean, DesktopAppLockTimeout paramDesktopAppLockTimeout, DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    return DesktopAppLockAggregate.copy$default$5eaee76d(paramDesktopAppLockAggregate, 0, null, null, paramBoolean, paramDesktopAppLockTimeout, 0, 0L, 103);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$updatePolicy$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */