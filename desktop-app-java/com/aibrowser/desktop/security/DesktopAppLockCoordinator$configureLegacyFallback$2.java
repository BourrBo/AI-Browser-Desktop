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

@DebugMetadata(f = "AI", l = {780, 786, 794}, nl = {784, 788, 795}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configureLegacyFallback$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
final class DesktopAppLockCoordinator$configureLegacyFallback$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
  private Object L$1;
  
  private Object L$2;
  
  private int label;
  
  DesktopAppLockCoordinator$configureLegacyFallback$2(Continuation<? super DesktopAppLockCoordinator$configureLegacyFallback$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast java/util/List
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore #6
    //   13: aload_0
    //   14: getfield label : I
    //   17: tableswitch default -> 421, 0 -> 48, 1 -> 148, 2 -> 234, 3 -> 378
    //   48: aload_1
    //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   52: aload_0
    //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.LEGACY_PLATFORM_ONLY : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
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
    //   102: ifnull -> 109
    //   105: dup
    //   106: astore #5
    //   108: areturn
    //   109: pop
    //   110: aload_0
    //   111: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   114: getstatic com/aibrowser/desktop/security/DesktopAppLockPlatformOperation.LEGACY_SETUP : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;
    //   117: aload_0
    //   118: checkcast kotlin/coroutines/Continuation
    //   121: aload_0
    //   122: aload_2
    //   123: putfield L$0 : Ljava/lang/Object;
    //   126: aload_0
    //   127: aload_3
    //   128: putfield L$1 : Ljava/lang/Object;
    //   131: aload_0
    //   132: iconst_1
    //   133: putfield label : I
    //   136: invokestatic access$authenticate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   139: dup
    //   140: aload #6
    //   142: if_acmpne -> 161
    //   145: aload #6
    //   147: areturn
    //   148: aload_0
    //   149: getfield L$1 : Ljava/lang/Object;
    //   152: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   155: astore_3
    //   156: aload_1
    //   157: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   160: aload_1
    //   161: checkcast java/lang/Boolean
    //   164: invokevirtual booleanValue : ()Z
    //   167: ifne -> 174
    //   170: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   173: areturn
    //   174: aload_0
    //   175: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   178: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
    //   181: checkcast kotlin/coroutines/CoroutineContext
    //   184: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1
    //   187: dup
    //   188: aload_0
    //   189: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   192: aload_2
    //   193: aconst_null
    //   194: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
    //   197: checkcast kotlin/jvm/functions/Function2
    //   200: aload_0
    //   201: checkcast kotlin/coroutines/Continuation
    //   204: aload_0
    //   205: aload_2
    //   206: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   209: putfield L$0 : Ljava/lang/Object;
    //   212: aload_0
    //   213: aload_3
    //   214: putfield L$1 : Ljava/lang/Object;
    //   217: aload_0
    //   218: iconst_2
    //   219: putfield label : I
    //   222: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   225: dup
    //   226: aload #6
    //   228: if_acmpne -> 247
    //   231: aload #6
    //   233: areturn
    //   234: aload_0
    //   235: getfield L$1 : Ljava/lang/Object;
    //   238: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   241: astore_3
    //   242: aload_1
    //   243: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   246: aload_1
    //   247: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   250: astore_1
    //   251: aload_0
    //   252: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   255: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
    //   258: astore #4
    //   260: aload_0
    //   261: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   264: astore #5
    //   266: aload #4
    //   268: dup
    //   269: astore #4
    //   271: monitorenter
    //   272: aload #5
    //   274: invokestatic access$getOperationGeneration$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)J
    //   277: aload #5
    //   279: invokestatic access$getRevocation$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)J
    //   282: lcmp
    //   283: ifne -> 298
    //   286: aload #5
    //   288: invokestatic access$getResetting$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
    //   291: ifne -> 298
    //   294: iconst_1
    //   295: goto -> 299
    //   298: iconst_0
    //   299: istore #5
    //   301: aload #4
    //   303: monitorexit
    //   304: iload #5
    //   306: goto -> 315
    //   309: astore_1
    //   310: aload #4
    //   312: monitorexit
    //   313: aload_1
    //   314: athrow
    //   315: ifne -> 322
    //   318: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   321: areturn
    //   322: aload_0
    //   323: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   326: aload_3
    //   327: aload_1
    //   328: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;)Lkotlin/jvm/functions/Function1;
    //   333: aload_0
    //   334: checkcast kotlin/coroutines/Continuation
    //   337: aload_0
    //   338: aload_2
    //   339: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   342: putfield L$0 : Ljava/lang/Object;
    //   345: aload_0
    //   346: aload_3
    //   347: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   350: putfield L$1 : Ljava/lang/Object;
    //   353: aload_0
    //   354: aload_1
    //   355: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   358: putfield L$2 : Ljava/lang/Object;
    //   361: aload_0
    //   362: iconst_3
    //   363: putfield label : I
    //   366: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   369: dup
    //   370: aload #6
    //   372: if_acmpne -> 399
    //   375: aload #6
    //   377: areturn
    //   378: aload_0
    //   379: getfield L$2 : Ljava/lang/Object;
    //   382: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
    //   385: pop
    //   386: aload_0
    //   387: getfield L$1 : Ljava/lang/Object;
    //   390: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   393: pop
    //   394: aload_1
    //   395: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   398: aload_1
    //   399: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   402: dup
    //   403: astore #4
    //   405: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   408: if_acmpne -> 418
    //   411: aload_0
    //   412: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   415: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   418: aload #4
    //   420: areturn
    //   421: new java/lang/IllegalStateException
    //   424: dup
    //   425: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   427: invokespecial <init> : (Ljava/lang/String;)V
    //   430: athrow
    // Exception table:
    //   from	to	target	type
    //   272	301	309	finally
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopAppLockCoordinator$configureLegacyFallback$2 desktopAppLockCoordinator$configureLegacyFallback$2;
    (desktopAppLockCoordinator$configureLegacyFallback$2 = new DesktopAppLockCoordinator$configureLegacyFallback$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopAppLockCoordinator$configureLegacyFallback$2;
  }
  
  private static final DesktopAppLockAggregate invokeSuspend$lambda$2(DesktopAppLockCredential paramDesktopAppLockCredential, DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    return DesktopAppLockAggregate.copy$default$5eaee76d(paramDesktopAppLockAggregate, 0, DesktopAppLockMode.MASTER_PASSWORD, paramDesktopAppLockCredential, false, null, 0, 0L, 121);
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      return DesktopAppLockCoordinator.access$getVerifier$p(DesktopAppLockCoordinator.this).create(this.$copies.get(0), this.$copies.get(1));
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1(this.$copies, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator$configureLegacyFallback$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */