package com.aibrowser.desktop.security;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {687, 688}, nl = {1172, 689}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"copies", "current", "copies", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$verifyPassword$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
final class DesktopAppLockCoordinator$verifyPassword$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$1;
  
  private int label;
  
  DesktopAppLockCoordinator$verifyPassword$2(Continuation<? super DesktopAppLockCoordinator$verifyPassword$2> paramContinuation) {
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
    //   17: tableswitch default -> 241, 0 -> 44, 1 -> 137, 2 -> 208
    //   44: aload_1
    //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   48: aload_0
    //   49: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   52: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   55: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   58: dup
    //   59: ifnonnull -> 73
    //   62: pop
    //   63: aload_0
    //   64: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   67: aconst_null
    //   68: iconst_1
    //   69: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   72: areturn
    //   73: astore_3
    //   74: aload_0
    //   75: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   78: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   81: ifeq -> 88
    //   84: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   87: areturn
    //   88: aload_0
    //   89: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   92: aload_2
    //   93: iconst_0
    //   94: invokeinterface get : (I)Ljava/lang/Object;
    //   99: checkcast [C
    //   102: aload_3
    //   103: aload_0
    //   104: checkcast kotlin/coroutines/Continuation
    //   107: aload_0
    //   108: aload_2
    //   109: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   112: putfield L$0 : Ljava/lang/Object;
    //   115: aload_0
    //   116: aload_3
    //   117: putfield L$1 : Ljava/lang/Object;
    //   120: aload_0
    //   121: iconst_1
    //   122: putfield label : I
    //   125: invokestatic access$checkPassword : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;[CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   128: dup
    //   129: aload #4
    //   131: if_acmpne -> 150
    //   134: aload #4
    //   136: areturn
    //   137: aload_0
    //   138: getfield L$1 : Ljava/lang/Object;
    //   141: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   144: astore_3
    //   145: aload_1
    //   146: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   149: aload_1
    //   150: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   153: dup
    //   154: ifnull -> 160
    //   157: dup
    //   158: astore_1
    //   159: areturn
    //   160: pop
    //   161: aload_0
    //   162: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   165: aload_3
    //   166: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   171: aload_0
    //   172: checkcast kotlin/coroutines/Continuation
    //   175: aload_0
    //   176: aload_2
    //   177: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   180: putfield L$0 : Ljava/lang/Object;
    //   183: aload_0
    //   184: aload_3
    //   185: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   188: putfield L$1 : Ljava/lang/Object;
    //   191: aload_0
    //   192: iconst_2
    //   193: putfield label : I
    //   196: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   199: dup
    //   200: aload #4
    //   202: if_acmpne -> 221
    //   205: aload #4
    //   207: areturn
    //   208: aload_0
    //   209: getfield L$1 : Ljava/lang/Object;
    //   212: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   215: pop
    //   216: aload_1
    //   217: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   220: aload_1
    //   221: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   224: dup
    //   225: astore_1
    //   226: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   229: if_acmpne -> 239
    //   232: aload_0
    //   233: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   236: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   239: aload_1
    //   240: areturn
    //   241: new java/lang/IllegalStateException
    //   244: dup
    //   245: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   247: invokespecial <init> : (Ljava/lang/String;)V
    //   250: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$verifyPassword$2 desktopAppLockCoordinator$verifyPassword$2;
    (desktopAppLockCoordinator$verifyPassword$2 = new DesktopAppLockCoordinator$verifyPassword$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$verifyPassword$2;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    return DesktopAppLockAggregate.copy$default$5eaee76d(paramDesktopAppLockAggregate, 0, null, null, false, null, 0, 0L, 31);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$verifyPassword$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */