package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import com.aibrowser.desktop.security.DesktopPasswordRecord;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

@DebugMetadata(f = "AI", l = {1629}, nl = {1651}, i = {0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"access", "target", "record", "user", "password", "origin", "sensitive"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$fillPassword$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\022\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\020\000\032\0020\0012\006\020\002\032\0020\0032\b\020\004\032\004\030\0010\005H\n"}, d2 = {"<anonymous>", "", "access", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;", "target", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;"})
final class DesktopBrowserController$fillPassword$1 extends SuspendLambda implements Function3<DesktopBrowserController.PasswordAccess, DesktopSensitiveTarget, Continuation<? super Unit>, Object> {
  private DesktopPasswordRecord L$2$5f790d9c;
  
  private Object L$3;
  
  private Object L$4;
  
  private Object L$5;
  
  private Object L$6;
  
  private int label;
  
  DesktopBrowserController$fillPassword$1(String paramString, Continuation<? super DesktopBrowserController$fillPassword$1> paramContinuation) {
    super(3, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   4: checkcast com/aibrowser/desktop/DesktopBrowserController$PasswordAccess
    //   7: astore_2
    //   8: aload_0
    //   9: getfield L$1 : Ljava/lang/Object;
    //   12: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   15: astore_3
    //   16: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   19: astore #8
    //   21: aload_0
    //   22: getfield label : I
    //   25: tableswitch default -> 662, 0 -> 48, 1 -> 487
    //   48: aload_1
    //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   52: aload_0
    //   53: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   56: invokestatic access$getPasswordLookup$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   59: aload_0
    //   60: getfield $id : Ljava/lang/String;
    //   63: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   68: checkcast com/aibrowser/desktop/security/DesktopPasswordRecord
    //   71: dup
    //   72: ifnonnull -> 80
    //   75: pop
    //   76: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   79: areturn
    //   80: astore #4
    //   82: aload_2
    //   83: invokevirtual getOrigin : ()Ljava/lang/String;
    //   86: aload #4
    //   88: invokevirtual getOrigin : ()Ljava/lang/String;
    //   91: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   94: ifne -> 205
    //   97: aload_0
    //   98: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   101: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   104: astore_1
    //   105: aload_1
    //   106: invokeinterface getValue : ()Ljava/lang/Object;
    //   111: dup
    //   112: astore #6
    //   114: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   117: dup
    //   118: astore #7
    //   120: iconst_0
    //   121: aconst_null
    //   122: aconst_null
    //   123: aconst_null
    //   124: lconst_0
    //   125: aconst_null
    //   126: aconst_null
    //   127: aconst_null
    //   128: aconst_null
    //   129: aconst_null
    //   130: aconst_null
    //   131: aconst_null
    //   132: aconst_null
    //   133: aconst_null
    //   134: aconst_null
    //   135: aconst_null
    //   136: aconst_null
    //   137: aconst_null
    //   138: iconst_0
    //   139: aconst_null
    //   140: aconst_null
    //   141: aconst_null
    //   142: aconst_null
    //   143: iconst_0
    //   144: aconst_null
    //   145: aconst_null
    //   146: iconst_0
    //   147: iconst_0
    //   148: aconst_null
    //   149: aconst_null
    //   150: lconst_0
    //   151: aconst_null
    //   152: aconst_null
    //   153: aconst_null
    //   154: aconst_null
    //   155: aconst_null
    //   156: aconst_null
    //   157: aconst_null
    //   158: iconst_0
    //   159: iconst_0
    //   160: aconst_null
    //   161: iconst_0
    //   162: aconst_null
    //   163: aconst_null
    //   164: iconst_0
    //   165: iconst_0
    //   166: iconst_0
    //   167: aload #4
    //   169: invokevirtual getOrigin : ()Ljava/lang/String;
    //   172: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   177: aconst_null
    //   178: iconst_0
    //   179: aconst_null
    //   180: iconst_m1
    //   181: ldc 491519
    //   183: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   186: astore #7
    //   188: aload_1
    //   189: aload #6
    //   191: aload #7
    //   193: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   198: ifeq -> 105
    //   201: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   204: areturn
    //   205: getstatic kotlinx/serialization/json/Json.Default : Lkotlinx/serialization/json/Json$Default;
    //   208: checkcast kotlinx/serialization/json/Json
    //   211: astore #5
    //   213: aload #4
    //   215: invokevirtual getUsername : ()Ljava/lang/String;
    //   218: astore #6
    //   220: aload #5
    //   222: dup
    //   223: invokevirtual getSerializersModule : ()Lkotlinx/serialization/modules/SerializersModule;
    //   226: pop
    //   227: getstatic kotlinx/serialization/internal/StringSerializer.INSTANCE : Lkotlinx/serialization/internal/StringSerializer;
    //   230: checkcast kotlinx/serialization/SerializationStrategy
    //   233: aload #6
    //   235: invokevirtual encodeToString : (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
    //   238: astore_1
    //   239: getstatic kotlinx/serialization/json/Json.Default : Lkotlinx/serialization/json/Json$Default;
    //   242: checkcast kotlinx/serialization/json/Json
    //   245: astore #6
    //   247: aload #4
    //   249: invokevirtual getPassword : ()Ljava/lang/String;
    //   252: astore #7
    //   254: aload #6
    //   256: dup
    //   257: invokevirtual getSerializersModule : ()Lkotlinx/serialization/modules/SerializersModule;
    //   260: pop
    //   261: getstatic kotlinx/serialization/internal/StringSerializer.INSTANCE : Lkotlinx/serialization/internal/StringSerializer;
    //   264: checkcast kotlinx/serialization/SerializationStrategy
    //   267: aload #7
    //   269: invokevirtual encodeToString : (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
    //   272: astore #5
    //   274: getstatic kotlinx/serialization/json/Json.Default : Lkotlinx/serialization/json/Json$Default;
    //   277: checkcast kotlinx/serialization/json/Json
    //   280: astore #7
    //   282: aload #4
    //   284: invokevirtual getOrigin : ()Ljava/lang/String;
    //   287: astore #6
    //   289: aload #7
    //   291: dup
    //   292: invokevirtual getSerializersModule : ()Lkotlinx/serialization/modules/SerializersModule;
    //   295: pop
    //   296: getstatic kotlinx/serialization/internal/StringSerializer.INSTANCE : Lkotlinx/serialization/internal/StringSerializer;
    //   299: checkcast kotlinx/serialization/SerializationStrategy
    //   302: aload #6
    //   304: invokevirtual encodeToString : (Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)Ljava/lang/String;
    //   307: astore #6
    //   309: aload_0
    //   310: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   313: aload_2
    //   314: invokestatic access$isCurrentPasswordAccess : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Z
    //   317: ifne -> 324
    //   320: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   323: areturn
    //   324: aload_2
    //   325: invokevirtual getSession : ()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;
    //   328: dup
    //   329: astore #7
    //   331: instanceof com/aibrowser/desktop/engine/DesktopSensitiveScriptSession
    //   334: ifeq -> 345
    //   337: aload #7
    //   339: checkcast com/aibrowser/desktop/engine/DesktopSensitiveScriptSession
    //   342: goto -> 346
    //   345: aconst_null
    //   346: dup
    //   347: ifnonnull -> 355
    //   350: pop
    //   351: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   354: areturn
    //   355: dup
    //   356: astore #7
    //   358: aload_3
    //   359: dup
    //   360: ifnonnull -> 368
    //   363: pop
    //   364: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   367: areturn
    //   368: aload #6
    //   370: aload_1
    //   371: aload #5
    //   373: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   378: invokestatic trimIndent : (Ljava/lang/String;)Ljava/lang/String;
    //   381: aload #4
    //   383: invokevirtual getOrigin : ()Ljava/lang/String;
    //   386: new com/aibrowser/desktop/DesktopBrowserController$fillPassword$1$filled$1
    //   389: dup
    //   390: aload_0
    //   391: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   394: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   397: checkcast kotlin/jvm/functions/Function0
    //   400: aload_0
    //   401: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   404: aload_2
    //   405: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Lkotlin/jvm/functions/Function0;
    //   410: aload_0
    //   411: checkcast kotlin/coroutines/Continuation
    //   414: aload_0
    //   415: aload_2
    //   416: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;
    //   419: aload_0
    //   420: aload_3
    //   421: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   424: putfield L$1 : Ljava/lang/Object;
    //   427: aload_0
    //   428: aload #4
    //   430: putfield L$2$5f790d9c : Lcom/aibrowser/desktop/security/DesktopPasswordRecord;
    //   433: aload_0
    //   434: aload_1
    //   435: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   438: putfield L$3 : Ljava/lang/Object;
    //   441: aload_0
    //   442: aload #5
    //   444: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   447: putfield L$4 : Ljava/lang/Object;
    //   450: aload_0
    //   451: aload #6
    //   453: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   456: putfield L$5 : Ljava/lang/Object;
    //   459: aload_0
    //   460: aload #7
    //   462: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   465: putfield L$6 : Ljava/lang/Object;
    //   468: aload_0
    //   469: iconst_1
    //   470: putfield label : I
    //   473: invokeinterface executeSensitiveScript : (Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   478: dup
    //   479: aload #8
    //   481: if_acmpne -> 533
    //   484: aload #8
    //   486: areturn
    //   487: aload_0
    //   488: getfield L$6 : Ljava/lang/Object;
    //   491: checkcast com/aibrowser/desktop/engine/DesktopSensitiveScriptSession
    //   494: pop
    //   495: aload_0
    //   496: getfield L$5 : Ljava/lang/Object;
    //   499: checkcast java/lang/String
    //   502: pop
    //   503: aload_0
    //   504: getfield L$4 : Ljava/lang/Object;
    //   507: checkcast java/lang/String
    //   510: pop
    //   511: aload_0
    //   512: getfield L$3 : Ljava/lang/Object;
    //   515: checkcast java/lang/String
    //   518: pop
    //   519: aload_0
    //   520: getfield L$2$5f790d9c : Lcom/aibrowser/desktop/security/DesktopPasswordRecord;
    //   523: checkcast com/aibrowser/desktop/security/DesktopPasswordRecord
    //   526: astore #4
    //   528: aload_1
    //   529: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   532: aload_1
    //   533: checkcast java/lang/Boolean
    //   536: invokevirtual booleanValue : ()Z
    //   539: dup
    //   540: istore #6
    //   542: ifeq -> 658
    //   545: aload_0
    //   546: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   549: aload_2
    //   550: invokestatic access$isCurrentPasswordAccess : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;)Z
    //   553: ifeq -> 658
    //   556: aload_0
    //   557: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   560: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   563: astore #7
    //   565: aload #7
    //   567: invokeinterface getValue : ()Ljava/lang/Object;
    //   572: dup
    //   573: astore_1
    //   574: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   577: dup
    //   578: astore_2
    //   579: iconst_0
    //   580: aconst_null
    //   581: aconst_null
    //   582: aconst_null
    //   583: lconst_0
    //   584: aconst_null
    //   585: aconst_null
    //   586: aconst_null
    //   587: aconst_null
    //   588: aconst_null
    //   589: aconst_null
    //   590: aconst_null
    //   591: aconst_null
    //   592: aconst_null
    //   593: aconst_null
    //   594: aconst_null
    //   595: aconst_null
    //   596: aconst_null
    //   597: iconst_0
    //   598: aconst_null
    //   599: aconst_null
    //   600: aconst_null
    //   601: aconst_null
    //   602: iconst_0
    //   603: aconst_null
    //   604: aconst_null
    //   605: iconst_0
    //   606: iconst_0
    //   607: aconst_null
    //   608: aconst_null
    //   609: lconst_0
    //   610: aconst_null
    //   611: aconst_null
    //   612: aconst_null
    //   613: aconst_null
    //   614: aconst_null
    //   615: aconst_null
    //   616: aconst_null
    //   617: iconst_0
    //   618: iconst_0
    //   619: aconst_null
    //   620: iconst_0
    //   621: aconst_null
    //   622: aconst_null
    //   623: iconst_0
    //   624: iconst_0
    //   625: iconst_0
    //   626: aload #4
    //   628: invokevirtual getOrigin : ()Ljava/lang/String;
    //   631: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   636: aconst_null
    //   637: iconst_0
    //   638: aconst_null
    //   639: iconst_m1
    //   640: ldc 491519
    //   642: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   645: astore_2
    //   646: aload #7
    //   648: aload_1
    //   649: aload_2
    //   650: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   655: ifeq -> 565
    //   658: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   661: areturn
    //   662: new java/lang/IllegalStateException
    //   665: dup
    //   666: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   668: invokespecial <init> : (Ljava/lang/String;)V
    //   671: athrow
  }
  
  private static final boolean invokeSuspend$lambda$1(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserController.PasswordAccess paramPasswordAccess) {
    return DesktopBrowserController.access$isCurrentPasswordAccess(paramDesktopBrowserController, paramPasswordAccess);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$fillPassword$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */