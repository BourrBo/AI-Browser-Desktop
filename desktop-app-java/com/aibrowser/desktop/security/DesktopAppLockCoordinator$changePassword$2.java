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

@DebugMetadata(f = "AI", l = {743, 745, 747}, nl = {1172, 747, 746}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$changePassword$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
final class DesktopAppLockCoordinator$changePassword$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$1;
  
  private Object L$2;
  
  private int label;
  
  DesktopAppLockCoordinator$changePassword$2(Continuation<? super DesktopAppLockCoordinator$changePassword$2> paramContinuation) {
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
    //   17: tableswitch default -> 367, 0 -> 48, 1 -> 138, 2 -> 253, 3 -> 326
    //   48: aload_1
    //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   52: aload_0
    //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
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
    //   78: aload_0
    //   79: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   82: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   85: ifeq -> 92
    //   88: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   91: areturn
    //   92: aload_0
    //   93: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   96: aload_2
    //   97: iconst_0
    //   98: invokeinterface get : (I)Ljava/lang/Object;
    //   103: checkcast [C
    //   106: aload_3
    //   107: aload_0
    //   108: checkcast kotlin/coroutines/Continuation
    //   111: aload_0
    //   112: aload_2
    //   113: putfield L$0 : Ljava/lang/Object;
    //   116: aload_0
    //   117: aload_3
    //   118: putfield L$1 : Ljava/lang/Object;
    //   121: aload_0
    //   122: iconst_1
    //   123: putfield label : I
    //   126: invokestatic access$checkPassword : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;[CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   129: dup
    //   130: aload #4
    //   132: if_acmpne -> 151
    //   135: aload #4
    //   137: areturn
    //   138: aload_0
    //   139: getfield L$1 : Ljava/lang/Object;
    //   142: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   145: astore_3
    //   146: aload_1
    //   147: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   150: aload_1
    //   151: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   154: dup
    //   155: ifnull -> 161
    //   158: dup
    //   159: astore_1
    //   160: areturn
    //   161: pop
    //   162: aload_2
    //   163: iconst_1
    //   164: invokeinterface get : (I)Ljava/lang/Object;
    //   169: checkcast [C
    //   172: aload_2
    //   173: iconst_2
    //   174: invokeinterface get : (I)Ljava/lang/Object;
    //   179: checkcast [C
    //   182: invokestatic access$validateDesktopPassword : ([C[C)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   185: dup
    //   186: ifnull -> 192
    //   189: dup
    //   190: astore_1
    //   191: areturn
    //   192: pop
    //   193: aload_0
    //   194: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   197: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
    //   200: checkcast kotlin/coroutines/CoroutineContext
    //   203: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$changePassword$2$credential$1
    //   206: dup
    //   207: aload_0
    //   208: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   211: aload_2
    //   212: aconst_null
    //   213: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    //   216: checkcast kotlin/jvm/functions/Function2
    //   219: aload_0
    //   220: checkcast kotlin/coroutines/Continuation
    //   223: aload_0
    //   224: aload_2
    //   225: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   228: putfield L$0 : Ljava/lang/Object;
    //   231: aload_0
    //   232: aload_3
    //   233: putfield L$1 : Ljava/lang/Object;
    //   236: aload_0
    //   237: iconst_2
    //   238: putfield label : I
    //   241: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   244: dup
    //   245: aload #4
    //   247: if_acmpne -> 266
    //   250: aload #4
    //   252: areturn
    //   253: aload_0
    //   254: getfield L$1 : Ljava/lang/Object;
    //   257: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   260: astore_3
    //   261: aload_1
    //   262: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   265: aload_1
    //   266: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   269: astore_1
    //   270: aload_0
    //   271: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   274: aload_3
    //   275: aload_1
    //   276: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;)Lkotlin/jvm/functions/Function1;
    //   281: aload_0
    //   282: checkcast kotlin/coroutines/Continuation
    //   285: aload_0
    //   286: aload_2
    //   287: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   290: putfield L$0 : Ljava/lang/Object;
    //   293: aload_0
    //   294: aload_3
    //   295: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   298: putfield L$1 : Ljava/lang/Object;
    //   301: aload_0
    //   302: aload_1
    //   303: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   306: putfield L$2 : Ljava/lang/Object;
    //   309: aload_0
    //   310: iconst_3
    //   311: putfield label : I
    //   314: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   317: dup
    //   318: aload #4
    //   320: if_acmpne -> 347
    //   323: aload #4
    //   325: areturn
    //   326: aload_0
    //   327: getfield L$2 : Ljava/lang/Object;
    //   330: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   333: pop
    //   334: aload_0
    //   335: getfield L$1 : Ljava/lang/Object;
    //   338: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   341: pop
    //   342: aload_1
    //   343: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   346: aload_1
    //   347: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   350: dup
    //   351: astore_1
    //   352: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   355: if_acmpne -> 365
    //   358: aload_0
    //   359: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   362: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   365: aload_1
    //   366: areturn
    //   367: new java/lang/IllegalStateException
    //   370: dup
    //   371: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   373: invokespecial <init> : (Ljava/lang/String;)V
    //   376: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$changePassword$2 desktopAppLockCoordinator$changePassword$2;
    (desktopAppLockCoordinator$changePassword$2 = new DesktopAppLockCoordinator$changePassword$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$changePassword$2;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$2(DesktopAppLockCredential paramDesktopAppLockCredential, DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    return DesktopAppLockAggregate.copy$default$5eaee76d(paramDesktopAppLockAggregate, 0, null, paramDesktopAppLockCredential, false, null, 0, 0L, 27);
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$changePassword$2$credential$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$changePassword$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$changePassword$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$changePassword$2$credential$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      return DesktopAppLockCoordinator.access$getVerifier$p(DesktopAppLockCoordinator.this).create(this.$copies.get(1), this.$copies.get(2));
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$changePassword$2$credential$1(this.$copies, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$changePassword$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */