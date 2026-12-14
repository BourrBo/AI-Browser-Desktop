package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopSensitiveScriptSession;
import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {1950, 1955, 1956, 1958}, nl = {1952, 1956, 1957, 1959}, i = {1, 2, 2, 3, 3}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"}, n = {"target", "target", "verified", "target", "verified"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$runPasswordVerification$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$runPasswordVerification$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private int label;
  
  DesktopBrowserController$runPasswordVerification$2(boolean paramBoolean, DesktopSensitiveScriptSession paramDesktopSensitiveScriptSession, DesktopBrowserController paramDesktopBrowserController, Function3<? super DesktopBrowserController.PasswordAccess, ? super DesktopSensitiveTarget, ? super Continuation<? super Unit>, ? extends Object> paramFunction3, Continuation<? super DesktopBrowserController$runPasswordVerification$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #4
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 363, 0 -> 44, 1 -> 126, 2 -> 195, 3 -> 251, 4 -> 339
    //   44: aload_1
    //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   48: aload_0
    //   49: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   52: aload_0
    //   53: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   58: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
    //   61: checkcast kotlin/coroutines/CoroutineContext$Key
    //   64: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    //   69: checkcast kotlinx/coroutines/Job
    //   72: invokevirtual setJob : (Lkotlinx/coroutines/Job;)V
    //   75: aload_0
    //   76: getfield $requireSensitiveTarget : Z
    //   79: ifeq -> 143
    //   82: aload_0
    //   83: getfield $sensitive : Lcom/aibrowser/desktop/engine/DesktopSensitiveScriptSession;
    //   86: dup
    //   87: ifnull -> 138
    //   90: aload_0
    //   91: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   94: aload_0
    //   95: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   98: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Lkotlin/jvm/functions/Function0;
    //   103: aload_0
    //   104: checkcast kotlin/coroutines/Continuation
    //   107: aload_0
    //   108: iconst_1
    //   109: putfield label : I
    //   112: invokeinterface captureSensitiveTarget : (Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   117: dup
    //   118: aload #4
    //   120: if_acmpne -> 131
    //   123: aload #4
    //   125: areturn
    //   126: aload_1
    //   127: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   130: aload_1
    //   131: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   134: dup
    //   135: ifnonnull -> 144
    //   138: pop
    //   139: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   142: areturn
    //   143: aconst_null
    //   144: astore_2
    //   145: aload_0
    //   146: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   149: aload_0
    //   150: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   153: invokestatic access$isCurrentPasswordAccess : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Z
    //   156: ifne -> 163
    //   159: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   162: areturn
    //   163: aload_0
    //   164: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   167: invokestatic access$getVerifyPasswordAccess$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   170: aload_0
    //   171: dup
    //   172: aload_2
    //   173: putfield L$0 : Ljava/lang/Object;
    //   176: aload_0
    //   177: iconst_2
    //   178: putfield label : I
    //   181: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   186: dup
    //   187: aload #4
    //   189: if_acmpne -> 208
    //   192: aload #4
    //   194: areturn
    //   195: aload_0
    //   196: getfield L$0 : Ljava/lang/Object;
    //   199: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   202: astore_2
    //   203: aload_1
    //   204: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   207: aload_1
    //   208: checkcast com/aibrowser/desktop/security/WindowsVerificationResult
    //   211: astore_3
    //   212: aload_0
    //   213: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   216: aload_0
    //   217: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   220: aload_3
    //   221: aload_0
    //   222: checkcast kotlin/coroutines/Continuation
    //   225: aload_0
    //   226: aload_2
    //   227: putfield L$0 : Ljava/lang/Object;
    //   230: aload_0
    //   231: aload_3
    //   232: putfield L$1 : Ljava/lang/Object;
    //   235: aload_0
    //   236: iconst_3
    //   237: putfield label : I
    //   240: invokestatic access$awaitPasswordPromptResume : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;Lcom/aibrowser/desktop/security/WindowsVerificationResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   243: aload #4
    //   245: if_acmpne -> 271
    //   248: aload #4
    //   250: areturn
    //   251: aload_0
    //   252: getfield L$1 : Ljava/lang/Object;
    //   255: checkcast com/aibrowser/desktop/security/WindowsVerificationResult
    //   258: astore_3
    //   259: aload_0
    //   260: getfield L$0 : Ljava/lang/Object;
    //   263: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   266: astore_2
    //   267: aload_1
    //   268: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   271: aload_0
    //   272: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   275: aload_0
    //   276: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   279: invokestatic access$isCurrentPasswordAccess : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Z
    //   282: ifne -> 289
    //   285: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   288: areturn
    //   289: aload_0
    //   290: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   293: aload_0
    //   294: getfield $access : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   297: aload_2
    //   298: aload_3
    //   299: aload_0
    //   300: getfield $action : Lkotlin/jvm/functions/Function3;
    //   303: aload_0
    //   304: checkcast kotlin/coroutines/Continuation
    //   307: aload_0
    //   308: aload_2
    //   309: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   312: putfield L$0 : Ljava/lang/Object;
    //   315: aload_0
    //   316: aload_3
    //   317: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   320: putfield L$1 : Ljava/lang/Object;
    //   323: aload_0
    //   324: iconst_4
    //   325: putfield label : I
    //   328: invokestatic access$publishPasswordVerificationResult : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;Lcom/aibrowser/desktop/security/WindowsVerificationResult;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   331: aload #4
    //   333: if_acmpne -> 359
    //   336: aload #4
    //   338: areturn
    //   339: aload_0
    //   340: getfield L$1 : Ljava/lang/Object;
    //   343: checkcast com/aibrowser/desktop/security/WindowsVerificationResult
    //   346: pop
    //   347: aload_0
    //   348: getfield L$0 : Ljava/lang/Object;
    //   351: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   354: pop
    //   355: aload_1
    //   356: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   359: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   362: areturn
    //   363: new java/lang/IllegalStateException
    //   366: dup
    //   367: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   369: invokespecial <init> : (Ljava/lang/String;)V
    //   372: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$runPasswordVerification$2(this.$requireSensitiveTarget, this.$sensitive, DesktopBrowserController.this, this.$action, (Continuation)paramContinuation);
  }
  
  private static final boolean invokeSuspend$lambda$0(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserController.PasswordAccess paramPasswordAccess) {
    return DesktopBrowserController.access$isCurrentPasswordAccess(paramDesktopBrowserController, paramPasswordAccess);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$runPasswordVerification$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */