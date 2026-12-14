package com.aibrowser.desktop.security;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {698, 704}, nl = {702, 708}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"current", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$quickUnlock$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "<unused var>", "", ""})
final class DesktopAppLockCoordinator$quickUnlock$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$0;
  
  private int label;
  
  DesktopAppLockCoordinator$quickUnlock$2(Continuation<? super DesktopAppLockCoordinator$quickUnlock$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_3
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 218, 0 -> 36, 1 -> 122, 2 -> 185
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
    //   65: dup
    //   66: astore_2
    //   67: invokevirtual getQuickUnlockEnabled : ()Z
    //   70: ifne -> 77
    //   73: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   76: areturn
    //   77: aload_0
    //   78: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   81: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   84: ifeq -> 91
    //   87: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   90: areturn
    //   91: aload_0
    //   92: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   95: getstatic com/aibrowser/desktop/security/DesktopAppLockPlatformOperation.QUICK_UNLOCK : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;
    //   98: aload_0
    //   99: checkcast kotlin/coroutines/Continuation
    //   102: aload_0
    //   103: aload_2
    //   104: putfield L$0 : Ljava/lang/Object;
    //   107: aload_0
    //   108: iconst_1
    //   109: putfield label : I
    //   112: invokestatic access$authenticate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   115: dup
    //   116: aload_3
    //   117: if_acmpne -> 135
    //   120: aload_3
    //   121: areturn
    //   122: aload_0
    //   123: getfield L$0 : Ljava/lang/Object;
    //   126: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   129: astore_2
    //   130: aload_1
    //   131: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   134: aload_1
    //   135: checkcast java/lang/Boolean
    //   138: invokevirtual booleanValue : ()Z
    //   141: ifne -> 148
    //   144: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   147: areturn
    //   148: aload_0
    //   149: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   152: aload_2
    //   153: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   158: aload_0
    //   159: checkcast kotlin/coroutines/Continuation
    //   162: aload_0
    //   163: aload_2
    //   164: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: putfield L$0 : Ljava/lang/Object;
    //   170: aload_0
    //   171: iconst_2
    //   172: putfield label : I
    //   175: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   178: dup
    //   179: aload_3
    //   180: if_acmpne -> 198
    //   183: aload_3
    //   184: areturn
    //   185: aload_0
    //   186: getfield L$0 : Ljava/lang/Object;
    //   189: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   192: pop
    //   193: aload_1
    //   194: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   197: aload_1
    //   198: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   201: dup
    //   202: astore_1
    //   203: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   206: if_acmpne -> 216
    //   209: aload_0
    //   210: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   213: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   216: aload_1
    //   217: areturn
    //   218: new java/lang/IllegalStateException
    //   221: dup
    //   222: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   224: invokespecial <init> : (Ljava/lang/String;)V
    //   227: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopAppLockCoordinator$quickUnlock$2((Continuation)paramContinuation);
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$0(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    if (!paramDesktopAppLockAggregate.getQuickUnlockEnabled())
      throw new IllegalStateException("Check failed."); 
    return DesktopAppLockAggregate.copy$default$5eaee76d(paramDesktopAppLockAggregate, 0, null, null, false, null, 0, 0L, 31);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$quickUnlock$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */