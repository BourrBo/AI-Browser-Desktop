package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {870}, nl = {871}, i = {0}, s = {"L$0"}, n = {"$this$launch"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$requestPrivateSearchSuggestions$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$requestPrivateSearchSuggestions$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserController$requestPrivateSearchSuggestions$2(long paramLong, String paramString1, String paramString2, Continuation<? super DesktopBrowserController$requestPrivateSearchSuggestions$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast kotlinx/coroutines/CoroutineScope
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore_3
    //   12: aload_0
    //   13: getfield label : I
    //   16: tableswitch default -> 261, 0 -> 40, 1 -> 70
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: ldc2_w 250
    //   47: aload_0
    //   48: checkcast kotlin/coroutines/Continuation
    //   51: aload_0
    //   52: aload_2
    //   53: putfield L$0 : Ljava/lang/Object;
    //   56: aload_0
    //   57: iconst_1
    //   58: putfield label : I
    //   61: invokestatic delay : (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   64: aload_3
    //   65: if_acmpne -> 74
    //   68: aload_3
    //   69: areturn
    //   70: aload_1
    //   71: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   74: aload_0
    //   75: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   78: astore_1
    //   79: aload_0
    //   80: getfield $endpoint : Ljava/lang/String;
    //   83: astore_3
    //   84: aload_0
    //   85: getfield $normalized : Ljava/lang/String;
    //   88: astore #4
    //   90: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   93: pop
    //   94: aload_1
    //   95: invokestatic access$getPrivateSearch$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;
    //   98: aload_3
    //   99: aload #4
    //   101: invokevirtual suggestions : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    //   104: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   107: astore_1
    //   108: goto -> 124
    //   111: astore_1
    //   112: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   115: pop
    //   116: aload_1
    //   117: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   120: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   123: astore_1
    //   124: aload_1
    //   125: astore_2
    //   126: invokestatic emptyList : ()Ljava/util/List;
    //   129: astore_1
    //   130: aload_2
    //   131: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   134: ifeq -> 141
    //   137: aload_1
    //   138: goto -> 142
    //   141: aload_2
    //   142: checkcast java/util/List
    //   145: astore_1
    //   146: aload_0
    //   147: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   150: invokestatic access$getPrivateSearchSuggestionRevision$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Ljava/util/concurrent/atomic/AtomicLong;
    //   153: invokevirtual get : ()J
    //   156: aload_0
    //   157: getfield $requestRevision : J
    //   160: lcmp
    //   161: ifne -> 257
    //   164: aload_0
    //   165: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserController;
    //   168: invokestatic access$getMutableState$p : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   171: astore_2
    //   172: aload_2
    //   173: invokeinterface getValue : ()Ljava/lang/Object;
    //   178: dup
    //   179: astore_3
    //   180: checkcast com/aibrowser/desktop/model/DesktopBrowserState
    //   183: dup
    //   184: astore #4
    //   186: iconst_0
    //   187: aconst_null
    //   188: aconst_null
    //   189: aconst_null
    //   190: lconst_0
    //   191: aconst_null
    //   192: aconst_null
    //   193: aconst_null
    //   194: aconst_null
    //   195: aconst_null
    //   196: aconst_null
    //   197: aconst_null
    //   198: aconst_null
    //   199: aconst_null
    //   200: aconst_null
    //   201: aconst_null
    //   202: aconst_null
    //   203: aconst_null
    //   204: iconst_0
    //   205: aconst_null
    //   206: aconst_null
    //   207: aconst_null
    //   208: aconst_null
    //   209: iconst_0
    //   210: aconst_null
    //   211: aconst_null
    //   212: iconst_0
    //   213: iconst_0
    //   214: aconst_null
    //   215: aconst_null
    //   216: lconst_0
    //   217: aconst_null
    //   218: aload_1
    //   219: aconst_null
    //   220: aconst_null
    //   221: aconst_null
    //   222: aconst_null
    //   223: aconst_null
    //   224: iconst_0
    //   225: iconst_0
    //   226: aconst_null
    //   227: iconst_0
    //   228: aconst_null
    //   229: aconst_null
    //   230: iconst_0
    //   231: iconst_0
    //   232: iconst_0
    //   233: aconst_null
    //   234: aconst_null
    //   235: iconst_0
    //   236: aconst_null
    //   237: iconst_m1
    //   238: ldc 524286
    //   240: invokestatic copy$default$3f3e82bd : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;II)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   243: astore #4
    //   245: aload_2
    //   246: aload_3
    //   247: aload #4
    //   249: invokeinterface compareAndSet : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   254: ifeq -> 172
    //   257: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   260: areturn
    //   261: new java/lang/IllegalStateException
    //   264: dup
    //   265: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   267: invokespecial <init> : (Ljava/lang/String;)V
    //   270: athrow
    // Exception table:
    //   from	to	target	type
    //   90	108	111	java/lang/Throwable
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$requestPrivateSearchSuggestions$2 desktopBrowserController$requestPrivateSearchSuggestions$2;
    (desktopBrowserController$requestPrivateSearchSuggestions$2 = new DesktopBrowserController$requestPrivateSearchSuggestions$2(this.$requestRevision, this.$endpoint, this.$normalized, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$requestPrivateSearchSuggestions$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$requestPrivateSearchSuggestions$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */