package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$searchPrivately$3", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$searchPrivately$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$searchPrivately$3(String paramString1, DesktopBrowserController paramDesktopBrowserController, String paramString2, int paramInt, long paramLong, Continuation<? super DesktopBrowserController$searchPrivately$3> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast kotlinx/coroutines/CoroutineScope
    //   7: pop
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: pop
    //   12: aload_0
    //   13: getfield label : I
    //   16: pop
    //   17: aload_1
    //   18: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   21: aload_0
    //   22: getfield $snapshot : Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   25: dup
    //   26: astore_1
    //   27: invokevirtual getPrivateSearchDomain : ()Ljava/lang/String;
    //   30: dup
    //   31: ifnull -> 57
    //   34: astore #6
    //   36: aload_0
    //   37: getfield $normalized : Ljava/lang/String;
    //   40: astore #7
    //   42: aload #6
    //   44: dup
    //   45: astore_2
    //   46: aload #7
    //   48: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   53: dup
    //   54: ifnonnull -> 62
    //   57: pop
    //   58: aload_0
    //   59: getfield $normalized : Ljava/lang/String;
    //   62: astore_2
    //   63: aload_0
    //   64: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   67: astore_3
    //   68: aload_0
    //   69: getfield $endpoint : Ljava/lang/String;
    //   72: astore #6
    //   74: aload_0
    //   75: getfield $page : I
    //   78: istore #7
    //   80: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   83: pop
    //   84: aload_3
    //   85: invokestatic access$getPrivateSearch$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;
    //   88: aload #6
    //   90: aload_2
    //   91: iload #7
    //   93: aload_1
    //   94: invokevirtual getPrivateSearchCategory : ()Lcom/aibrowser/desktop/search/DesktopSearchCategory;
    //   97: aload_1
    //   98: invokevirtual getPrivateSearchTimeRange : ()Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;
    //   101: aload_1
    //   102: invokevirtual getPrivateSearchLanguage : ()Lcom/aibrowser/desktop/search/DesktopSearchLanguage;
    //   105: aload_1
    //   106: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   109: invokevirtual getSafeSearch : ()Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;
    //   112: invokevirtual search : (Ljava/lang/String;Ljava/lang/String;ILcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;)Lcom/aibrowser/desktop/search/DesktopSearchPage;
    //   115: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   118: astore_2
    //   119: goto -> 137
    //   122: astore #4
    //   124: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   127: pop
    //   128: aload #4
    //   130: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   133: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   136: astore_2
    //   137: aload_2
    //   138: astore_1
    //   139: aload_0
    //   140: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   143: astore_3
    //   144: aload_0
    //   145: getfield $requestRevision : J
    //   148: lstore #6
    //   150: aload_0
    //   151: getfield $normalized : Ljava/lang/String;
    //   154: astore_2
    //   155: aload_1
    //   156: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   159: ifeq -> 374
    //   162: aload_1
    //   163: checkcast com/aibrowser/desktop/search/DesktopSearchPage
    //   166: astore #4
    //   168: aload_3
    //   169: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   172: astore_3
    //   173: aload_3
    //   174: invokeinterface getValue : ()Ljava/lang/Object;
    //   179: dup
    //   180: astore #5
    //   182: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   185: dup
    //   186: astore #8
    //   188: lload #6
    //   190: aload_2
    //   191: aload #4
    //   193: astore #10
    //   195: astore #9
    //   197: lstore #15
    //   199: dup
    //   200: astore #8
    //   202: ldc '<this>'
    //   204: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   207: aload #9
    //   209: ldc 'query'
    //   211: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   214: aload #10
    //   216: ldc 'page'
    //   218: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   221: aload #8
    //   223: invokevirtual getPrivateSearchRequestRevision : ()J
    //   226: lload #15
    //   228: lcmp
    //   229: ifeq -> 237
    //   232: aload #8
    //   234: goto -> 359
    //   237: aload #10
    //   239: invokevirtual getResults : ()Ljava/util/List;
    //   242: astore #11
    //   244: aload #10
    //   246: invokevirtual getRelatedQueries : ()Ljava/util/List;
    //   249: astore #12
    //   251: aload #10
    //   253: invokevirtual getUnavailableEngineCount : ()I
    //   256: istore #13
    //   258: getstatic com/aibrowser/desktop/search/DesktopSearchResearchComposer.INSTANCE : Lcom/aibrowser/desktop/search/DesktopSearchResearchComposer;
    //   261: aload #9
    //   263: aload #10
    //   265: invokevirtual getResults : ()Ljava/util/List;
    //   268: invokevirtual compose : (Ljava/lang/String;Ljava/util/List;)Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;
    //   271: astore #9
    //   273: aload #10
    //   275: invokevirtual getResults : ()Ljava/util/List;
    //   278: invokeinterface isEmpty : ()Z
    //   283: ifeq -> 291
    //   286: ldc 'No results were returned.'
    //   288: goto -> 292
    //   291: aconst_null
    //   292: astore #10
    //   294: aload #8
    //   296: iconst_0
    //   297: aconst_null
    //   298: aconst_null
    //   299: aconst_null
    //   300: lconst_0
    //   301: aconst_null
    //   302: aconst_null
    //   303: aconst_null
    //   304: aconst_null
    //   305: aconst_null
    //   306: aconst_null
    //   307: aconst_null
    //   308: aconst_null
    //   309: aconst_null
    //   310: aconst_null
    //   311: aconst_null
    //   312: aconst_null
    //   313: aconst_null
    //   314: iconst_0
    //   315: aconst_null
    //   316: aconst_null
    //   317: aconst_null
    //   318: aconst_null
    //   319: iconst_0
    //   320: aconst_null
    //   321: aconst_null
    //   322: iconst_0
    //   323: iconst_0
    //   324: aconst_null
    //   325: aconst_null
    //   326: lconst_0
    //   327: aload #11
    //   329: aconst_null
    //   330: aload #12
    //   332: aconst_null
    //   333: aconst_null
    //   334: aconst_null
    //   335: aconst_null
    //   336: iconst_0
    //   337: iload #13
    //   339: aload #9
    //   341: iconst_0
    //   342: aload #10
    //   344: aconst_null
    //   345: iconst_0
    //   346: iconst_0
    //   347: iconst_0
    //   348: aconst_null
    //   349: aconst_null
    //   350: iconst_0
    //   351: aconst_null
    //   352: ldc 2147483647
    //   354: ldc 522365
    //   356: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   359: astore #8
    //   361: aload_3
    //   362: aload #5
    //   364: aload #8
    //   366: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   371: ifeq -> 173
    //   374: aload_0
    //   375: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   378: astore_3
    //   379: aload_0
    //   380: getfield $requestRevision : J
    //   383: lstore #6
    //   385: aload_1
    //   386: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   389: dup
    //   390: ifnull -> 529
    //   393: dup
    //   394: astore_2
    //   395: astore #4
    //   397: aload_3
    //   398: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   401: astore_3
    //   402: aload_3
    //   403: invokeinterface getValue : ()Ljava/lang/Object;
    //   408: dup
    //   409: astore #5
    //   411: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   414: dup
    //   415: astore #8
    //   417: invokevirtual getPrivateSearchRequestRevision : ()J
    //   420: lload #6
    //   422: lcmp
    //   423: ifne -> 509
    //   426: aload #8
    //   428: iconst_0
    //   429: aconst_null
    //   430: aconst_null
    //   431: aconst_null
    //   432: lconst_0
    //   433: aconst_null
    //   434: aconst_null
    //   435: aconst_null
    //   436: aconst_null
    //   437: aconst_null
    //   438: aconst_null
    //   439: aconst_null
    //   440: aconst_null
    //   441: aconst_null
    //   442: aconst_null
    //   443: aconst_null
    //   444: aconst_null
    //   445: aconst_null
    //   446: iconst_0
    //   447: aconst_null
    //   448: aconst_null
    //   449: aconst_null
    //   450: aconst_null
    //   451: iconst_0
    //   452: aconst_null
    //   453: aconst_null
    //   454: iconst_0
    //   455: iconst_0
    //   456: aconst_null
    //   457: aconst_null
    //   458: lconst_0
    //   459: aconst_null
    //   460: aconst_null
    //   461: aconst_null
    //   462: aconst_null
    //   463: aconst_null
    //   464: aconst_null
    //   465: aconst_null
    //   466: iconst_0
    //   467: iconst_0
    //   468: aconst_null
    //   469: iconst_0
    //   470: aload #4
    //   472: invokevirtual getMessage : ()Ljava/lang/String;
    //   475: dup
    //   476: ifnull -> 489
    //   479: sipush #240
    //   482: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   485: dup
    //   486: ifnonnull -> 492
    //   489: pop
    //   490: ldc 'Private search failed.'
    //   492: aconst_null
    //   493: iconst_0
    //   494: iconst_0
    //   495: iconst_0
    //   496: aconst_null
    //   497: aconst_null
    //   498: iconst_0
    //   499: aconst_null
    //   500: iconst_m1
    //   501: ldc 522751
    //   503: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   506: goto -> 511
    //   509: aload #8
    //   511: astore #8
    //   513: aload_3
    //   514: aload #5
    //   516: aload #8
    //   518: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   523: ifeq -> 402
    //   526: goto -> 530
    //   529: pop
    //   530: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   533: areturn
    // Exception table:
    //   from	to	target	type
    //   80	119	122	java/lang/Throwable
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$searchPrivately$3 desktopBrowserController$searchPrivately$3;
    (desktopBrowserController$searchPrivately$3 = new DesktopBrowserController$searchPrivately$3(this.$normalized, DesktopBrowserController.this, this.$endpoint, this.$page, this.$requestRevision, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$searchPrivately$3;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$searchPrivately$3.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */