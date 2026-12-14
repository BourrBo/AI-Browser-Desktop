package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import com.aibrowser.desktop.security.DesktopPasswordRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$copyPassword$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\022\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\020\000\032\0020\0012\006\020\002\032\0020\0032\b\020\004\032\004\030\0010\005H\n"}, d2 = {"<anonymous>", "", "access", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;", "<unused var>", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;"})
final class DesktopBrowserController$copyPassword$2 extends SuspendLambda implements Function3<DesktopBrowserController.PasswordAccess, DesktopSensitiveTarget, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$copyPassword$2(String paramString, Continuation<? super DesktopBrowserController$copyPassword$2> paramContinuation) {
    super(3, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   4: checkcast com/aibrowser/desktop/DesktopBrowserController$PasswordAccess
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: pop
    //   12: aload_0
    //   13: getfield label : I
    //   16: pop
    //   17: aload_1
    //   18: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   21: aload_0
    //   22: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   25: invokestatic access$getPasswordLookup$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   28: aload_0
    //   29: getfield $id : Ljava/lang/String;
    //   32: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   37: checkcast com/aibrowser/desktop/security/DesktopPasswordRecord
    //   40: dup
    //   41: ifnonnull -> 49
    //   44: pop
    //   45: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   48: areturn
    //   49: astore_1
    //   50: aload_0
    //   51: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   54: invokestatic access$getPasswordAuthorizationCommit$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function2;
    //   57: aload_2
    //   58: invokevirtual getAuthorizationGeneration : ()J
    //   61: invokestatic boxLong : (J)Ljava/lang/Long;
    //   64: aload_0
    //   65: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   68: aload_2
    //   69: aload_1
    //   70: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;Lcom/aibrowser/desktop/security/DesktopPasswordRecord;)Lkotlin/jvm/functions/Function1;
    //   75: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   80: checkcast java/lang/Boolean
    //   83: invokevirtual booleanValue : ()Z
    //   86: istore_2
    //   87: goto -> 187
    //   90: pop
    //   91: aload_0
    //   92: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   95: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   98: astore_3
    //   99: aload_3
    //   100: invokeinterface getValue : ()Ljava/lang/Object;
    //   105: dup
    //   106: astore_2
    //   107: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   110: dup
    //   111: astore #4
    //   113: iconst_0
    //   114: aconst_null
    //   115: aconst_null
    //   116: aconst_null
    //   117: lconst_0
    //   118: aconst_null
    //   119: aconst_null
    //   120: aconst_null
    //   121: aconst_null
    //   122: aconst_null
    //   123: aconst_null
    //   124: aconst_null
    //   125: aconst_null
    //   126: aconst_null
    //   127: aconst_null
    //   128: aconst_null
    //   129: aconst_null
    //   130: aconst_null
    //   131: iconst_0
    //   132: aconst_null
    //   133: aconst_null
    //   134: aconst_null
    //   135: aconst_null
    //   136: iconst_0
    //   137: aconst_null
    //   138: aconst_null
    //   139: iconst_0
    //   140: iconst_0
    //   141: aconst_null
    //   142: aconst_null
    //   143: lconst_0
    //   144: aconst_null
    //   145: aconst_null
    //   146: aconst_null
    //   147: aconst_null
    //   148: aconst_null
    //   149: aconst_null
    //   150: aconst_null
    //   151: iconst_0
    //   152: iconst_0
    //   153: aconst_null
    //   154: iconst_0
    //   155: aconst_null
    //   156: aconst_null
    //   157: iconst_0
    //   158: iconst_0
    //   159: iconst_0
    //   160: ldc 'Password copy is unavailable: clipboard commit failed.'
    //   162: aconst_null
    //   163: iconst_0
    //   164: aconst_null
    //   165: iconst_m1
    //   166: ldc 491519
    //   168: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   171: astore #4
    //   173: aload_3
    //   174: aload_2
    //   175: aload #4
    //   177: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   182: ifeq -> 99
    //   185: iconst_0
    //   186: istore_2
    //   187: iload_2
    //   188: dup
    //   189: istore_2
    //   190: ifne -> 197
    //   193: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   196: areturn
    //   197: aload_0
    //   198: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   201: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   204: astore_2
    //   205: aload_2
    //   206: invokeinterface getValue : ()Ljava/lang/Object;
    //   211: dup
    //   212: astore_3
    //   213: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   216: dup
    //   217: astore #4
    //   219: iconst_0
    //   220: aconst_null
    //   221: aconst_null
    //   222: aconst_null
    //   223: lconst_0
    //   224: aconst_null
    //   225: aconst_null
    //   226: aconst_null
    //   227: aconst_null
    //   228: aconst_null
    //   229: aconst_null
    //   230: aconst_null
    //   231: aconst_null
    //   232: aconst_null
    //   233: aconst_null
    //   234: aconst_null
    //   235: aconst_null
    //   236: aconst_null
    //   237: iconst_0
    //   238: aconst_null
    //   239: aconst_null
    //   240: aconst_null
    //   241: aconst_null
    //   242: iconst_0
    //   243: aconst_null
    //   244: aconst_null
    //   245: iconst_0
    //   246: iconst_0
    //   247: aconst_null
    //   248: aconst_null
    //   249: lconst_0
    //   250: aconst_null
    //   251: aconst_null
    //   252: aconst_null
    //   253: aconst_null
    //   254: aconst_null
    //   255: aconst_null
    //   256: aconst_null
    //   257: iconst_0
    //   258: iconst_0
    //   259: aconst_null
    //   260: iconst_0
    //   261: aconst_null
    //   262: aconst_null
    //   263: iconst_0
    //   264: iconst_0
    //   265: iconst_0
    //   266: ldc 'Password copied; clipboard clears in 60 seconds.'
    //   268: aconst_null
    //   269: iconst_0
    //   270: aconst_null
    //   271: iconst_m1
    //   272: ldc 491519
    //   274: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   277: astore #4
    //   279: aload_2
    //   280: aload_3
    //   281: aload #4
    //   283: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   288: ifeq -> 205
    //   291: aload_1
    //   292: invokevirtual getPassword : ()Ljava/lang/String;
    //   295: astore_2
    //   296: aload_0
    //   297: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   300: invokestatic access$getControllerScope$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/CoroutineScope;
    //   303: aconst_null
    //   304: aconst_null
    //   305: new com/aibrowser/desktop/DesktopBrowserController$copyPassword$2$2
    //   308: dup
    //   309: aload_0
    //   310: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   313: aload_2
    //   314: aconst_null
    //   315: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    //   318: checkcast kotlin/jvm/functions/Function2
    //   321: iconst_3
    //   322: aconst_null
    //   323: invokestatic launch$default : (Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
    //   326: pop
    //   327: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   330: areturn
    // Exception table:
    //   from	to	target	type
    //   50	87	90	java/lang/Exception
  }
  
  private static final boolean invokeSuspend$lambda$0(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserController.PasswordAccess paramPasswordAccess, DesktopPasswordRecord paramDesktopPasswordRecord, long paramLong) {
    synchronized (DesktopBrowserController.access$getResourceOwnership$p(paramDesktopBrowserController)) {
      DesktopBrowserController.access$getPasswordClipboard$p(paramDesktopBrowserController).write(paramDesktopPasswordRecord.getPassword());
      return !!DesktopBrowserController.access$isCurrentPasswordAccessLocked(paramDesktopBrowserController, paramPasswordAccess, paramLong);
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$copyPassword$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */