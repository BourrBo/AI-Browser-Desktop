package com.aibrowser.desktop.document;

import java.net.URI;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000d\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\002\020\002\n\002\020\016\n\000\n\002\020\t\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\004\n\002\030\002\n\000\b\001\030\000  2\0020\001:\001 B\001\022$\b\002\020\002\032\036\b\001\022\004\022\0020\004\022\n\022\b\022\004\022\0020\0060\005\022\006\022\004\030\0010\0070\003\022$\b\002\020\b\032\036\b\001\022\004\022\0020\t\022\n\022\b\022\004\022\0020\n0\005\022\006\022\004\030\0010\0070\003\0226\b\002\020\013\0320\b\001\022\004\022\0020\t\022\020\022\016\022\004\022\0020\016\022\004\022\0020\0170\r\022\n\022\b\022\004\022\0020\0200\005\022\006\022\004\030\0010\0070\f\022\b\b\002\020\021\032\0020\022\022\b\b\002\020\023\032\0020\024¢\006\004\b\025\020\026J*\020\031\032\0020\0322\006\020\033\032\0020\0042\022\020\034\032\016\022\004\022\0020\035\022\004\022\0020\0170\rH@¢\006\002\020\036J*\020\037\032\0020\0322\006\020\033\032\0020\0042\022\020\034\032\016\022\004\022\0020\035\022\004\022\0020\0170\rH@¢\006\002\020\036R,\020\002\032\036\b\001\022\004\022\0020\004\022\n\022\b\022\004\022\0020\0060\005\022\006\022\004\030\0010\0070\003X\004¢\006\004\n\002\020\027R,\020\b\032\036\b\001\022\004\022\0020\t\022\n\022\b\022\004\022\0020\n0\005\022\006\022\004\030\0010\0070\003X\004¢\006\004\n\002\020\027R>\020\013\0320\b\001\022\004\022\0020\t\022\020\022\016\022\004\022\0020\016\022\004\022\0020\0170\r\022\n\022\b\022\004\022\0020\0200\005\022\006\022\004\030\0010\0070\fX\004¢\006\004\n\002\020\030R\016\020\021\032\0020\022X\004¢\006\002\n\000R\016\020\023\032\0020\024X\004¢\006\002\n\000Ê\001\f\b\"\022\b\b#\022\004\b\003\020\000¨\006!"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfContextService;", "Lcom/aibrowser/desktop/document/DesktopPdfContextProvider;", "downloadPdf", "Lkotlin/Function2;", "Ljava/net/URI;", "Lkotlin/coroutines/Continuation;", "Lcom/aibrowser/desktop/document/DownloadedPdf;", "", "extractText", "Ljava/nio/file/Path;", "Lcom/aibrowser/desktop/document/PdfEmbeddedText;", "extractOcr", "Lkotlin/Function3;", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/document/PdfOcrProgress;", "", "", "contextTimeoutMillis", "", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JLkotlinx/coroutines/CoroutineDispatcher;)V", "Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function3;", "build", "Lcom/aibrowser/desktop/document/PdfDocumentContext;", "source", "onProgress", "Lcom/aibrowser/desktop/document/PdfContextProgress;", "(Ljava/net/URI;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildWithinDeadline", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfContextService implements DesktopPdfContextProvider {
  private final Function2<URI, Continuation<? super DownloadedPdf>, Object> downloadPdf;
  
  private final Function2<Path, Continuation<? super PdfEmbeddedText>, Object> extractText;
  
  private final Function3<Path, Function1<? super PdfOcrProgress, Unit>, Continuation<? super String>, Object> extractOcr;
  
  private final long contextTimeoutMillis;
  
  private final CoroutineDispatcher workerDispatcher;
  
  private DesktopPdfContextService(Function2<? super URI, ? super Continuation<? super DownloadedPdf>, ? extends Object> paramFunction2, Function2<? super Path, ? super Continuation<? super PdfEmbeddedText>, ? extends Object> paramFunction21, Function3<? super Path, ? super Function1<? super PdfOcrProgress, Unit>, ? super Continuation<? super String>, ? extends Object> paramFunction3, long paramLong, CoroutineDispatcher paramCoroutineDispatcher) {
    this.downloadPdf = (Function2)paramFunction2;
    this.extractText = (Function2)paramFunction21;
    this.extractOcr = (Function3)paramFunction3;
    this.contextTimeoutMillis = paramLong;
    this.workerDispatcher = paramCoroutineDispatcher;
    if (!((this.contextTimeoutMillis > 0L) ? 1 : 0)) {
      String str = "PDF context timeout must be positive.";
      throw new IllegalArgumentException(str.toString());
    } 
  }
  
  public final Object build(URI paramURI, Function1<? super PdfContextProgress, Unit> paramFunction1, Continuation<? super PdfDocumentContext> paramContinuation) {
    PdfDocumentContext pdfDocumentContext;
    DesktopPdfContextService$build$1 desktopPdfContextService$build$1;
    if (paramContinuation instanceof DesktopPdfContextService$build$1 && ((desktopPdfContextService$build$1 = (DesktopPdfContextService$build$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopPdfContextService$build$1.label -= Integer.MIN_VALUE;
    } else {
      desktopPdfContextService$build$1 = new DesktopPdfContextService$build$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopPdfContextService$build$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopPdfContextService$build$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        try {
          desktopPdfContextService$build$1.L$0 = SpillingKt.nullOutSpilledVariable(paramURI);
          desktopPdfContextService$build$1.L$1 = SpillingKt.nullOutSpilledVariable(paramFunction1);
          desktopPdfContextService$build$1.label = 1;
          if (TimeoutKt.withTimeout(this.contextTimeoutMillis, new DesktopPdfContextService$build$2(paramURI, paramFunction1, null), (Continuation)desktopPdfContextService$build$1) == object2)
            return object2; 
          PdfDocumentContext pdfDocumentContext1 = (PdfDocumentContext)TimeoutKt.withTimeout(this.contextTimeoutMillis, new DesktopPdfContextService$build$2(paramURI, paramFunction1, null), (Continuation)desktopPdfContextService$build$1);
        } catch (TimeoutCancellationException timeoutCancellationException) {
          long l = (this.contextTimeoutMillis + 999L) / 1000L;
          PdfContextException.TimedOut timedOut;
          (object1 = timedOut = new PdfContextException.TimedOut("PDF reading timed out after " + l + " " + ((l == 1L) ? "second" : "seconds") + ".")).initCause((Throwable)timeoutCancellationException);
          throw timedOut;
        } 
        return timeoutCancellationException;
      case 1:
        (Function1)desktopPdfContextService$build$1.L$1;
        (URI)desktopPdfContextService$build$1.L$0;
        ResultKt.throwOnFailure(object1);
        pdfDocumentContext = (PdfDocumentContext)object1;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private final Object buildWithinDeadline(URI paramURI, Function1<? super PdfContextProgress, Unit> paramFunction1, Continuation<? super PdfDocumentContext> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/document/DesktopPdfContextService$buildWithinDeadline$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/document/DesktopPdfContextService$buildWithinDeadline$1
    //   11: dup
    //   12: astore #8
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #8
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/document/DesktopPdfContextService$buildWithinDeadline$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/document/DesktopPdfContextService;Lkotlin/coroutines/Continuation;)V
    //   47: astore #8
    //   49: aload #8
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #7
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #9
    //   61: aload #8
    //   63: getfield label : I
    //   66: tableswitch default -> 720, 0 -> 96, 1 -> 160, 2 -> 274, 3 -> 407
    //   96: aload #7
    //   98: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   101: aload_2
    //   102: new com/aibrowser/desktop/document/PdfContextProgress
    //   105: dup
    //   106: getstatic com/aibrowser/desktop/document/PdfContextStage.DOWNLOADING : Lcom/aibrowser/desktop/document/PdfContextStage;
    //   109: iconst_0
    //   110: iconst_0
    //   111: bipush #6
    //   113: invokespecial <init> : (Lcom/aibrowser/desktop/document/PdfContextStage;III)V
    //   116: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   121: pop
    //   122: aload_0
    //   123: getfield downloadPdf : Lkotlin/jvm/functions/Function2;
    //   126: aload_1
    //   127: aload #8
    //   129: dup
    //   130: aload_1
    //   131: putfield L$0 : Ljava/lang/Object;
    //   134: aload #8
    //   136: aload_2
    //   137: putfield L$1 : Ljava/lang/Object;
    //   140: aload #8
    //   142: iconst_1
    //   143: putfield label : I
    //   146: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   151: dup
    //   152: aload #9
    //   154: if_acmpne -> 185
    //   157: aload #9
    //   159: areturn
    //   160: aload #8
    //   162: getfield L$1 : Ljava/lang/Object;
    //   165: checkcast kotlin/jvm/functions/Function1
    //   168: astore_2
    //   169: aload #8
    //   171: getfield L$0 : Ljava/lang/Object;
    //   174: checkcast java/net/URI
    //   177: astore_1
    //   178: aload #7
    //   180: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   183: aload #7
    //   185: checkcast java/lang/AutoCloseable
    //   188: astore_3
    //   189: aconst_null
    //   190: astore #4
    //   192: aload_3
    //   193: checkcast com/aibrowser/desktop/document/DownloadedPdf
    //   196: astore #5
    //   198: aload_2
    //   199: new com/aibrowser/desktop/document/PdfContextProgress
    //   202: dup
    //   203: getstatic com/aibrowser/desktop/document/PdfContextStage.EXTRACTING_TEXT : Lcom/aibrowser/desktop/document/PdfContextStage;
    //   206: iconst_0
    //   207: iconst_0
    //   208: bipush #6
    //   210: invokespecial <init> : (Lcom/aibrowser/desktop/document/PdfContextStage;III)V
    //   213: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   218: pop
    //   219: aload_0
    //   220: getfield extractText : Lkotlin/jvm/functions/Function2;
    //   223: aload #5
    //   225: invokevirtual getPath : ()Ljava/nio/file/Path;
    //   228: aload #8
    //   230: dup
    //   231: aload_1
    //   232: putfield L$0 : Ljava/lang/Object;
    //   235: aload #8
    //   237: aload_2
    //   238: putfield L$1 : Ljava/lang/Object;
    //   241: aload #8
    //   243: aload_3
    //   244: putfield L$2 : Ljava/lang/Object;
    //   247: aload #8
    //   249: aload #5
    //   251: putfield L$3 : Ljava/lang/Object;
    //   254: aload #8
    //   256: iconst_2
    //   257: putfield label : I
    //   260: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   265: dup
    //   266: aload #9
    //   268: if_acmpne -> 321
    //   271: aload #9
    //   273: areturn
    //   274: aload #8
    //   276: getfield L$3 : Ljava/lang/Object;
    //   279: checkcast com/aibrowser/desktop/document/DownloadedPdf
    //   282: astore #5
    //   284: aconst_null
    //   285: astore #4
    //   287: aload #8
    //   289: getfield L$2 : Ljava/lang/Object;
    //   292: checkcast java/lang/AutoCloseable
    //   295: astore_3
    //   296: aload #8
    //   298: getfield L$1 : Ljava/lang/Object;
    //   301: checkcast kotlin/jvm/functions/Function1
    //   304: astore_2
    //   305: aload #8
    //   307: getfield L$0 : Ljava/lang/Object;
    //   310: checkcast java/net/URI
    //   313: astore_1
    //   314: aload #7
    //   316: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   319: aload #7
    //   321: checkcast com/aibrowser/desktop/document/PdfEmbeddedText
    //   324: dup
    //   325: astore #6
    //   327: invokevirtual getRequiresOcr : ()Z
    //   330: ifeq -> 469
    //   333: aload_0
    //   334: getfield extractOcr : Lkotlin/jvm/functions/Function3;
    //   337: aload #5
    //   339: invokevirtual getPath : ()Ljava/nio/file/Path;
    //   342: aload_2
    //   343: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    //   348: aload #8
    //   350: dup
    //   351: aload_1
    //   352: putfield L$0 : Ljava/lang/Object;
    //   355: aload #8
    //   357: aload_2
    //   358: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   361: putfield L$1 : Ljava/lang/Object;
    //   364: aload #8
    //   366: aload_3
    //   367: putfield L$2 : Ljava/lang/Object;
    //   370: aload #8
    //   372: aload #5
    //   374: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   377: putfield L$3 : Ljava/lang/Object;
    //   380: aload #8
    //   382: aload #6
    //   384: putfield L$4$5f790d9c : Lcom/aibrowser/desktop/document/PdfEmbeddedText;
    //   387: aload #8
    //   389: iconst_3
    //   390: putfield label : I
    //   393: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   398: dup
    //   399: aload #9
    //   401: if_acmpne -> 463
    //   404: aload #9
    //   406: areturn
    //   407: aload #8
    //   409: getfield L$4$5f790d9c : Lcom/aibrowser/desktop/document/PdfEmbeddedText;
    //   412: checkcast com/aibrowser/desktop/document/PdfEmbeddedText
    //   415: astore #6
    //   417: aload #8
    //   419: getfield L$3 : Ljava/lang/Object;
    //   422: checkcast com/aibrowser/desktop/document/DownloadedPdf
    //   425: pop
    //   426: aconst_null
    //   427: astore #4
    //   429: aload #8
    //   431: getfield L$2 : Ljava/lang/Object;
    //   434: checkcast java/lang/AutoCloseable
    //   437: astore_3
    //   438: aload #8
    //   440: getfield L$1 : Ljava/lang/Object;
    //   443: checkcast kotlin/jvm/functions/Function1
    //   446: pop
    //   447: aload #8
    //   449: getfield L$0 : Ljava/lang/Object;
    //   452: checkcast java/net/URI
    //   455: astore_1
    //   456: aload #7
    //   458: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   461: aload #7
    //   463: checkcast java/lang/String
    //   466: goto -> 471
    //   469: ldc ''
    //   471: dup
    //   472: astore_2
    //   473: checkcast java/lang/CharSequence
    //   476: astore #5
    //   478: iconst_0
    //   479: istore #7
    //   481: iconst_0
    //   482: istore #8
    //   484: iload #8
    //   486: aload #5
    //   488: invokeinterface length : ()I
    //   493: if_icmpge -> 536
    //   496: aload #5
    //   498: iload #8
    //   500: invokeinterface charAt : (I)C
    //   505: dup
    //   506: istore #9
    //   508: i2c
    //   509: dup
    //   510: istore #9
    //   512: i2c
    //   513: invokestatic isWhitespace : (C)Z
    //   516: ifne -> 523
    //   519: iconst_1
    //   520: goto -> 524
    //   523: iconst_0
    //   524: ifeq -> 530
    //   527: iinc #7, 1
    //   530: iinc #8, 1
    //   533: goto -> 484
    //   536: iload #7
    //   538: aload #6
    //   540: invokevirtual getText : ()Ljava/lang/String;
    //   543: checkcast java/lang/CharSequence
    //   546: astore #5
    //   548: istore #10
    //   550: iconst_0
    //   551: istore #7
    //   553: iconst_0
    //   554: istore #8
    //   556: iload #8
    //   558: aload #5
    //   560: invokeinterface length : ()I
    //   565: if_icmpge -> 608
    //   568: aload #5
    //   570: iload #8
    //   572: invokeinterface charAt : (I)C
    //   577: dup
    //   578: istore #9
    //   580: i2c
    //   581: dup
    //   582: istore #9
    //   584: i2c
    //   585: invokestatic isWhitespace : (C)Z
    //   588: ifne -> 595
    //   591: iconst_1
    //   592: goto -> 596
    //   595: iconst_0
    //   596: ifeq -> 602
    //   599: iinc #7, 1
    //   602: iinc #8, 1
    //   605: goto -> 556
    //   608: iload #7
    //   610: istore #5
    //   612: iload #10
    //   614: iload #5
    //   616: if_icmple -> 623
    //   619: iconst_1
    //   620: goto -> 624
    //   623: iconst_0
    //   624: dup
    //   625: istore #7
    //   627: ifeq -> 634
    //   630: aload_2
    //   631: goto -> 639
    //   634: aload #6
    //   636: invokevirtual getText : ()Ljava/lang/String;
    //   639: dup
    //   640: astore #5
    //   642: checkcast java/lang/CharSequence
    //   645: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   648: ifeq -> 661
    //   651: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   654: dup
    //   655: ldc 'No readable text was found in this PDF.'
    //   657: invokespecial <init> : (Ljava/lang/String;)V
    //   660: athrow
    //   661: new com/aibrowser/desktop/document/PdfDocumentContext
    //   664: dup
    //   665: aload #5
    //   667: aload #6
    //   669: invokevirtual getPageCount : ()I
    //   672: iload #7
    //   674: ifeq -> 681
    //   677: iconst_1
    //   678: goto -> 682
    //   681: iconst_0
    //   682: aload_1
    //   683: invokevirtual toString : ()Ljava/lang/String;
    //   686: dup
    //   687: ldc 'toString(...)'
    //   689: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   692: invokespecial <init> : (Ljava/lang/String;IZLjava/lang/String;)V
    //   695: astore #5
    //   697: aload_3
    //   698: aconst_null
    //   699: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   702: aload #5
    //   704: areturn
    //   705: dup
    //   706: astore_1
    //   707: astore #4
    //   709: aload_1
    //   710: athrow
    //   711: astore_1
    //   712: aload_3
    //   713: aload #4
    //   715: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   718: aload_1
    //   719: athrow
    //   720: new java/lang/IllegalStateException
    //   723: dup
    //   724: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   726: invokespecial <init> : (Ljava/lang/String;)V
    //   729: athrow
    // Exception table:
    //   from	to	target	type
    //   192	265	705	java/lang/Throwable
    //   192	265	711	finally
    //   314	398	705	java/lang/Throwable
    //   314	398	711	finally
    //   456	697	705	java/lang/Throwable
    //   456	697	711	finally
    //   705	711	711	finally
  }
  
  public DesktopPdfContextService() {
    this(null, null, null, 0L, null, 31);
  }
  
  private static final Unit buildWithinDeadline$lambda$0$0(Function1 paramFunction1, PdfOcrProgress paramPdfOcrProgress) {
    Intrinsics.checkNotNullParameter(paramPdfOcrProgress, "progress");
    paramFunction1.invoke(new PdfContextProgress(PdfContextStage.OCR, paramPdfOcrProgress.getCompletedPages(), paramPdfOcrProgress.getTotalPages()));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfContextService$Companion;", "", "<init>", "()V", "DEFAULT_CONTEXT_TIMEOUT_MILLIS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @DebugMetadata(f = "AI", l = {46}, nl = {49}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"source", "onProgress"}, m = "build", c = "com.aibrowser.desktop.document.DesktopPdfContextService", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfContextService$build$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    int label;
    
    DesktopPdfContextService$build$1(Continuation<? super DesktopPdfContextService$build$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfContextService.this.build(null, null, (Continuation<? super PdfDocumentContext>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {47}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.document.DesktopPdfContextService$build$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/document/PdfDocumentContext;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopPdfContextService$build$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object> {
    private int label;
    
    DesktopPdfContextService$build$2(URI param1URI, Function1<? super PdfContextProgress, Unit> param1Function1, Continuation<? super DesktopPdfContextService$build$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (BuildersKt.withContext((CoroutineContext)DesktopPdfContextService.this.workerDispatcher, new Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object>(this.$source, this.$onProgress, null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                    case 0:
                      ResultKt.throwOnFailure(param1Object);
                      this.label = 1;
                      return (DesktopPdfContextService.this.buildWithinDeadline(this.$source, this.$onProgress, (Continuation)this) == object) ? object : DesktopPdfContextService.this.buildWithinDeadline(this.$source, this.$onProgress, (Continuation)this);
                    case 1:
                      ResultKt.throwOnFailure(param1Object);
                      return param1Object;
                  } 
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                
                public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                  return (Continuation)new Function2<>(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)param1Continuation);
                }
              }(Continuation)this) == object) ? object : BuildersKt.withContext((CoroutineContext)DesktopPdfContextService.this.workerDispatcher, new Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object>(this.$source, this.$onProgress, null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch (this.label) {
                    case 0:
                      ResultKt.throwOnFailure(param1Object);
                      this.label = 1;
                      return (DesktopPdfContextService.this.buildWithinDeadline(this.$source, this.$onProgress, (Continuation)this) == object) ? object : DesktopPdfContextService.this.buildWithinDeadline(this.$source, this.$onProgress, (Continuation)this);
                    case 1:
                      ResultKt.throwOnFailure(param1Object);
                      return param1Object;
                  } 
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                
                public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                  return (Continuation)new Function2<>(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)param1Continuation);
                }
              }(Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopPdfContextService$build$2(this.$source, this.$onProgress, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {58, 60, 62}, nl = {59, 61, 72}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$4"}, n = {"source", "onProgress", "source", "onProgress", "downloaded", "source", "onProgress", "downloaded", "embedded"}, m = "buildWithinDeadline", c = "com.aibrowser.desktop.document.DesktopPdfContextService", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfContextService$buildWithinDeadline$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    PdfEmbeddedText L$4$5f790d9c;
    
    int label;
    
    DesktopPdfContextService$buildWithinDeadline$1(Continuation<? super DesktopPdfContextService$buildWithinDeadline$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfContextService.this.buildWithinDeadline(null, null, (Continuation)this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */