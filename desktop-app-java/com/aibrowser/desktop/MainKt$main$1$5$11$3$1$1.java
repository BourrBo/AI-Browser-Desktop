package com.aibrowser.desktop;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.window.ApplicationScope;
import com.aibrowser.desktop.diagnostics.LocalDesktopCrashReporter;
import com.aibrowser.desktop.security.DesktopAppLockCoordinator;
import com.aibrowser.desktop.security.DesktopResetPermit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(f = "AI", l = {320}, nl = {321}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class MainKt$main$1$5$11$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  MainKt$main$1$5$11$3$1$1(DesktopResetPermit paramDesktopResetPermit, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DesktopAppLockCoordinator paramDesktopAppLockCoordinator, AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, DesktopBrowserController paramDesktopBrowserController, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, CompletableJob paramCompletableJob, ApplicationScope paramApplicationScope, MutableState<DesktopResetUiStatus> paramMutableState, Continuation<? super MainKt$main$1$5$11$3$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_2
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 158, 0 -> 32, 1 -> 118
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: getstatic com/aibrowser/desktop/security/DesktopBrowserDataResetter.Companion : Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$Companion;
    //   39: pop
    //   40: new com/aibrowser/desktop/MainKt$main$1$5$11$3$1$1$result$1
    //   43: dup
    //   44: aload_0
    //   45: getfield $gate : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
    //   48: aload_0
    //   49: getfield $coordinator : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
    //   52: aload_0
    //   53: getfield $sensitiveRegistration : Ljava/lang/AutoCloseable;
    //   56: aload_0
    //   57: getfield $owners : Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;
    //   60: aload_0
    //   61: getfield $controller : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   64: aload_0
    //   65: getfield $crashReporter : Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;
    //   68: aload_0
    //   69: getfield $lockOperationJob : Lkotlinx/coroutines/CompletableJob;
    //   72: aconst_null
    //   73: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Lkotlinx/coroutines/CompletableJob;Lkotlin/coroutines/Continuation;)V
    //   76: checkcast kotlin/jvm/functions/Function1
    //   79: aload_0
    //   80: getfield $this_application : Landroidx/compose/ui/window/ApplicationScope;
    //   83: aload_0
    //   84: getfield $resetStatus$delegate : Landroidx/compose/runtime/MutableState;
    //   87: <illegal opcode> invoke : (Landroidx/compose/ui/window/ApplicationScope;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   92: invokestatic windows : (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;
    //   95: aload_0
    //   96: getfield $permit : Lcom/aibrowser/desktop/security/DesktopResetPermit;
    //   99: aload_0
    //   100: checkcast kotlin/coroutines/Continuation
    //   103: aload_0
    //   104: iconst_1
    //   105: putfield label : I
    //   108: invokevirtual reset : (Lcom/aibrowser/desktop/security/DesktopResetPermit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   111: dup
    //   112: aload_2
    //   113: if_acmpne -> 123
    //   116: aload_2
    //   117: areturn
    //   118: aload_1
    //   119: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   122: aload_1
    //   123: checkcast com/aibrowser/desktop/security/DesktopBrowserResetResult
    //   126: astore_1
    //   127: goto -> 135
    //   130: pop
    //   131: getstatic com/aibrowser/desktop/security/DesktopBrowserResetResult.FAILED : Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;
    //   134: astore_1
    //   135: aload_1
    //   136: dup
    //   137: astore_1
    //   138: getstatic com/aibrowser/desktop/security/DesktopBrowserResetResult.FAILED : Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;
    //   141: if_acmpne -> 154
    //   144: aload_0
    //   145: getfield $resetStatus$delegate : Landroidx/compose/runtime/MutableState;
    //   148: getstatic com/aibrowser/desktop/DesktopResetUiStatus.FAILED : Lcom/aibrowser/desktop/DesktopResetUiStatus;
    //   151: invokestatic access$main$lambda$0$16$17 : (Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/DesktopResetUiStatus;)V
    //   154: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   157: areturn
    //   158: new java/lang/IllegalStateException
    //   161: dup
    //   162: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   164: invokespecial <init> : (Ljava/lang/String;)V
    //   167: athrow
    // Exception table:
    //   from	to	target	type
    //   36	111	130	java/lang/Exception
    //   118	127	130	java/lang/Exception
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1(this.$permit, this.$gate, this.$coordinator, this.$sensitiveRegistration, this.$owners, this.$controller, this.$crashReporter, this.$lockOperationJob, this.$this_application, this.$resetStatus$delegate, (Continuation)paramContinuation);
  }
  
  private static final Unit invokeSuspend$lambda$0(ApplicationScope paramApplicationScope, MutableState paramMutableState) {
    MainKt.access$main$lambda$0$16$17(paramMutableState, DesktopResetUiStatus.REOPEN_REQUIRED);
    paramApplicationScope.exitApplication();
    return Unit.INSTANCE;
  }
  
  @DebugMetadata(f = "AI", l = {304, 306, 310, 313}, nl = {306, 309, 311, 314}, i = {1, 2, 2, 3, 3, 3}, s = {"Z$0", "Z$0", "Z$1", "Z$0", "Z$1", "I$0"}, n = {"gateClosed", "gateClosed", "operationsClosed", "gateClosed", "operationsClosed", "storageClosed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1$result$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\013\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class MainKt$main$1$5$11$3$1$1$result$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    private boolean Z$0;
    
    private boolean Z$1;
    
    private int I$0;
    
    private int label;
    
    MainKt$main$1$5$11$3$1$1$result$1(DesktopBrowserPrivacyGate param1DesktopBrowserPrivacyGate, DesktopAppLockCoordinator param1DesktopAppLockCoordinator, AutoCloseable param1AutoCloseable, DesktopPrivacyWindowOwner param1DesktopPrivacyWindowOwner, DesktopBrowserController param1DesktopBrowserController, LocalDesktopCrashReporter param1LocalDesktopCrashReporter, CompletableJob param1CompletableJob, Continuation<? super MainKt$main$1$5$11$3$1$1$result$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #5
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 344, 0 -> 44, 1 -> 73, 2 -> 129, 3 -> 186, 4 -> 274
      //   44: aload_1
      //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   48: aload_0
      //   49: getfield $gate : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   52: aload_0
      //   53: checkcast kotlin/coroutines/Continuation
      //   56: aload_0
      //   57: iconst_1
      //   58: putfield label : I
      //   61: invokevirtual closeAndJoin : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   64: dup
      //   65: aload #5
      //   67: if_acmpne -> 78
      //   70: aload #5
      //   72: areturn
      //   73: aload_1
      //   74: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   77: aload_1
      //   78: checkcast java/lang/Boolean
      //   81: invokevirtual booleanValue : ()Z
      //   84: istore_2
      //   85: ldc2_w 10000
      //   88: new com/aibrowser/desktop/MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1
      //   91: dup
      //   92: aload_0
      //   93: getfield $lockOperationJob : Lkotlinx/coroutines/CompletableJob;
      //   96: aconst_null
      //   97: invokespecial <init> : (Lkotlinx/coroutines/CompletableJob;Lkotlin/coroutines/Continuation;)V
      //   100: checkcast kotlin/jvm/functions/Function2
      //   103: aload_0
      //   104: checkcast kotlin/coroutines/Continuation
      //   107: aload_0
      //   108: iload_2
      //   109: putfield Z$0 : Z
      //   112: aload_0
      //   113: iconst_2
      //   114: putfield label : I
      //   117: invokestatic withTimeoutOrNull : (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   120: dup
      //   121: aload #5
      //   123: if_acmpne -> 139
      //   126: aload #5
      //   128: areturn
      //   129: aload_0
      //   130: getfield Z$0 : Z
      //   133: istore_2
      //   134: aload_1
      //   135: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   138: aload_1
      //   139: iconst_1
      //   140: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   143: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   146: dup
      //   147: istore_3
      //   148: ifeq -> 214
      //   151: aload_0
      //   152: getfield $coordinator : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   155: aload_0
      //   156: checkcast kotlin/coroutines/Continuation
      //   159: aload_0
      //   160: iload_2
      //   161: putfield Z$0 : Z
      //   164: aload_0
      //   165: iload_3
      //   166: putfield Z$1 : Z
      //   169: aload_0
      //   170: iconst_3
      //   171: putfield label : I
      //   174: invokevirtual quiesceForReset$AI_Browser_desktop_app : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   177: dup
      //   178: aload #5
      //   180: if_acmpne -> 201
      //   183: aload #5
      //   185: areturn
      //   186: aload_0
      //   187: getfield Z$1 : Z
      //   190: istore_3
      //   191: aload_0
      //   192: getfield Z$0 : Z
      //   195: istore_2
      //   196: aload_1
      //   197: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   200: aload_1
      //   201: checkcast java/lang/Boolean
      //   204: invokevirtual booleanValue : ()Z
      //   207: ifeq -> 214
      //   210: iconst_1
      //   211: goto -> 215
      //   214: iconst_0
      //   215: istore #4
      //   217: aload_0
      //   218: getfield $sensitiveRegistration : Ljava/lang/AutoCloseable;
      //   221: invokeinterface close : ()V
      //   226: aload_0
      //   227: getfield $owners : Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;
      //   230: invokevirtual close : ()V
      //   233: aload_0
      //   234: getfield $controller : Lcom/aibrowser/desktop/DesktopBrowserController;
      //   237: aload_0
      //   238: checkcast kotlin/coroutines/Continuation
      //   241: aload_0
      //   242: iload_2
      //   243: putfield Z$0 : Z
      //   246: aload_0
      //   247: iload_3
      //   248: putfield Z$1 : Z
      //   251: aload_0
      //   252: iload #4
      //   254: putfield I$0 : I
      //   257: aload_0
      //   258: iconst_4
      //   259: putfield label : I
      //   262: invokevirtual closeForReset$AI_Browser_desktop_app : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   265: dup
      //   266: aload #5
      //   268: if_acmpne -> 295
      //   271: aload #5
      //   273: areturn
      //   274: aload_0
      //   275: getfield I$0 : I
      //   278: istore #4
      //   280: aload_0
      //   281: getfield Z$1 : Z
      //   284: istore_3
      //   285: aload_0
      //   286: getfield Z$0 : Z
      //   289: istore_2
      //   290: aload_1
      //   291: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   294: aload_1
      //   295: checkcast java/lang/Boolean
      //   298: invokevirtual booleanValue : ()Z
      //   301: istore_1
      //   302: aload_0
      //   303: getfield $crashReporter : Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;
      //   306: lconst_0
      //   307: iconst_1
      //   308: invokestatic closeForReset$AI_Browser_desktop_app$default$5c2512d9 : (Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;JI)Z
      //   311: istore #5
      //   313: iload_2
      //   314: ifeq -> 339
      //   317: iload_3
      //   318: ifeq -> 339
      //   321: iload #4
      //   323: ifeq -> 339
      //   326: iload_1
      //   327: ifeq -> 339
      //   330: iload #5
      //   332: ifeq -> 339
      //   335: iconst_1
      //   336: goto -> 340
      //   339: iconst_0
      //   340: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   343: areturn
      //   344: new java/lang/IllegalStateException
      //   347: dup
      //   348: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   350: invokespecial <init> : (Ljava/lang/String;)V
      //   353: athrow
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1$result$1(this.$gate, this.$coordinator, this.$sensitiveRegistration, this.$owners, this.$controller, this.$crashReporter, this.$lockOperationJob, (Continuation)param1Continuation);
    }
    
    @DebugMetadata(f = "AI", l = {307}, nl = {308}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
      private int label;
      
      MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(CompletableJob param1CompletableJob, Continuation<? super MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1> param1Continuation) {
        super(2, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
          case 0:
            ResultKt.throwOnFailure(param1Object);
            this.label = 1;
            return (JobKt.cancelAndJoin((Job)this.$lockOperationJob, (Continuation)this) == object) ? object : Boxing.boxBoolean(true);
          case 1:
            ResultKt.throwOnFailure(param1Object);
            return Boxing.boxBoolean(true);
        } 
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
      
      public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(this.$lockOperationJob, (Continuation)param1Continuation);
      }
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$11$3$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */