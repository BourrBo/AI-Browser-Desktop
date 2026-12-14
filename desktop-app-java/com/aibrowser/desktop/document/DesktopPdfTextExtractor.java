package com.aibrowser.desktop.document;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.pdfbox.pdmodel.PDDocument;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000H\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\020\002\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\003\n\002\030\002\n\002\030\002\n\002\b\b\n\002\030\002\n\000\b\001\030\000 \0362\0020\001:\001\036B\007¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\007H@¢\006\002\020\bJ\026\020\t\032\0020\0052\006\020\n\032\0020\013H@¢\006\002\020\fJ\020\020\r\032\0020\0162\006\020\n\032\0020\013H\002J\036\020\017\032\0020\0202\006\020\n\032\0020\0132\006\020\021\032\0020\022H@¢\006\002\020\023J$\020\024\032\0020\0162\n\020\025\032\0060\026j\002`\0272\006\020\030\032\0020\0202\006\020\031\032\0020\022H\002J\020\020\032\032\0020\0202\006\020\033\032\0020\020H\002J\034\020\034\032\0020\0162\n\020\035\032\0060\026j\002`\0272\006\020\033\032\0020\020H\002Ê\001\f\b \022\b\b!\022\004\b\003\020\002¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfTextExtractor;", "", "<init>", "()V", "extract", "Lcom/aibrowser/desktop/document/PdfEmbeddedText;", "pdf", "Ljava/nio/file/Path;", "(Ljava/nio/file/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractDocument", "document", "Lorg/apache/pdfbox/pdmodel/PDDocument;", "(Lorg/apache/pdfbox/pdmodel/PDDocument;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateDocument", "", "extractPages", "", "pageCount", "", "(Lorg/apache/pdfbox/pdmodel/PDDocument;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "appendPage", "output", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "pageText", "pageNumber", "normalize", "value", "appendBounded", "destination", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfTextExtractor {
  public final Object extract(Path paramPath, Continuation<? super PdfEmbeddedText> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/document/DesktopPdfTextExtractor$extract$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/document/DesktopPdfTextExtractor$extract$1
    //   11: dup
    //   12: astore #5
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #5
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/document/DesktopPdfTextExtractor$extract$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/document/DesktopPdfTextExtractor;Lkotlin/coroutines/Continuation;)V
    //   47: astore #5
    //   49: aload #5
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #4
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #6
    //   61: aload #5
    //   63: getfield label : I
    //   66: tableswitch default -> 268, 0 -> 88, 1 -> 169
    //   88: aload #4
    //   90: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   93: aload_1
    //   94: invokeinterface toFile : ()Ljava/io/File;
    //   99: invokestatic createTempFileOnlyStreamCache : ()Lorg/apache/pdfbox/io/RandomAccessStreamCache$StreamCacheCreateFunction;
    //   102: invokestatic loadPDF : (Ljava/io/File;Lorg/apache/pdfbox/io/RandomAccessStreamCache$StreamCacheCreateFunction;)Lorg/apache/pdfbox/pdmodel/PDDocument;
    //   105: checkcast java/io/Closeable
    //   108: astore_2
    //   109: aconst_null
    //   110: astore_3
    //   111: aload_2
    //   112: checkcast org/apache/pdfbox/pdmodel/PDDocument
    //   115: astore #4
    //   117: aload_0
    //   118: aload #4
    //   120: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   123: aload #4
    //   125: aload #5
    //   127: dup
    //   128: aload_1
    //   129: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   132: putfield L$0 : Ljava/lang/Object;
    //   135: aload #5
    //   137: aload_2
    //   138: putfield L$1 : Ljava/lang/Object;
    //   141: aload #5
    //   143: aload #4
    //   145: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   148: putfield L$2 : Ljava/lang/Object;
    //   151: aload #5
    //   153: iconst_1
    //   154: putfield label : I
    //   157: invokespecial extractDocument : (Lorg/apache/pdfbox/pdmodel/PDDocument;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   160: dup
    //   161: aload #6
    //   163: if_acmpne -> 205
    //   166: aload #6
    //   168: areturn
    //   169: aload #5
    //   171: getfield L$2 : Ljava/lang/Object;
    //   174: checkcast org/apache/pdfbox/pdmodel/PDDocument
    //   177: pop
    //   178: aconst_null
    //   179: astore_3
    //   180: aload #5
    //   182: getfield L$1 : Ljava/lang/Object;
    //   185: checkcast java/io/Closeable
    //   188: astore_2
    //   189: aload #5
    //   191: getfield L$0 : Ljava/lang/Object;
    //   194: checkcast java/nio/file/Path
    //   197: pop
    //   198: aload #4
    //   200: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   203: aload #4
    //   205: checkcast com/aibrowser/desktop/document/PdfEmbeddedText
    //   208: astore #4
    //   210: aload_2
    //   211: aconst_null
    //   212: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   215: aload #4
    //   217: goto -> 233
    //   220: dup
    //   221: astore_1
    //   222: astore_3
    //   223: aload_1
    //   224: athrow
    //   225: astore_1
    //   226: aload_2
    //   227: aload_3
    //   228: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   231: aload_1
    //   232: athrow
    //   233: astore_2
    //   234: goto -> 266
    //   237: astore_3
    //   238: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   241: dup
    //   242: ldc 'Password-protected PDFs are not supported.'
    //   244: invokespecial <init> : (Ljava/lang/String;)V
    //   247: dup
    //   248: astore #4
    //   250: dup
    //   251: astore_1
    //   252: aload_3
    //   253: checkcast java/lang/Throwable
    //   256: invokevirtual initCause : (Ljava/lang/Throwable;)Ljava/lang/Throwable;
    //   259: pop
    //   260: aload #4
    //   262: checkcast java/lang/Throwable
    //   265: athrow
    //   266: aload_2
    //   267: areturn
    //   268: new java/lang/IllegalStateException
    //   271: dup
    //   272: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   274: invokespecial <init> : (Ljava/lang/String;)V
    //   277: athrow
    // Exception table:
    //   from	to	target	type
    //   93	160	237	org/apache/pdfbox/pdmodel/encryption/InvalidPasswordException
    //   111	160	220	java/lang/Throwable
    //   111	160	225	finally
    //   198	210	220	java/lang/Throwable
    //   198	210	225	finally
    //   198	234	237	org/apache/pdfbox/pdmodel/encryption/InvalidPasswordException
    //   220	225	225	finally
  }
  
  private final Object extractDocument(PDDocument paramPDDocument, Continuation<? super PdfEmbeddedText> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/document/DesktopPdfTextExtractor$extractDocument$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/document/DesktopPdfTextExtractor$extractDocument$1
    //   11: dup
    //   12: astore #4
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #4
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/document/DesktopPdfTextExtractor$extractDocument$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/document/DesktopPdfTextExtractor;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 619, 0 -> 88, 1 -> 501
    //   88: aload_3
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: aload_1
    //   93: dup
    //   94: astore_3
    //   95: invokevirtual isEncrypted : ()Z
    //   98: ifeq -> 111
    //   101: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   104: dup
    //   105: ldc 'Password-protected PDFs are not supported.'
    //   107: invokespecial <init> : (Ljava/lang/String;)V
    //   110: athrow
    //   111: aload_3
    //   112: invokevirtual getNumberOfPages : ()I
    //   115: istore #6
    //   117: iload #6
    //   119: ifle -> 138
    //   122: iload #6
    //   124: sipush #2001
    //   127: if_icmpge -> 134
    //   130: iconst_1
    //   131: goto -> 139
    //   134: iconst_0
    //   135: goto -> 139
    //   138: iconst_0
    //   139: ifne -> 152
    //   142: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   145: dup
    //   146: ldc 'PDF page count is outside the supported range.'
    //   148: invokespecial <init> : (Ljava/lang/String;)V
    //   151: athrow
    //   152: aload_1
    //   153: invokevirtual getNumberOfPages : ()I
    //   156: istore_2
    //   157: aload_0
    //   158: aload_1
    //   159: iload_2
    //   160: aload #4
    //   162: dup
    //   163: aload_1
    //   164: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: putfield L$0 : Ljava/lang/Object;
    //   170: aload #4
    //   172: iload_2
    //   173: putfield I$0 : I
    //   176: aload #4
    //   178: iconst_1
    //   179: putfield label : I
    //   182: astore #4
    //   184: istore #6
    //   186: astore_1
    //   187: astore_3
    //   188: new java/lang/StringBuilder
    //   191: dup
    //   192: invokespecial <init> : ()V
    //   195: astore #7
    //   197: new org/apache/pdfbox/text/PDFTextStripper
    //   200: dup
    //   201: invokespecial <init> : ()V
    //   204: astore #8
    //   206: iconst_1
    //   207: istore #9
    //   209: iload #6
    //   211: ifle -> 472
    //   214: aload #4
    //   216: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   221: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   224: aload #8
    //   226: iload #9
    //   228: invokevirtual setStartPage : (I)V
    //   231: aload #8
    //   233: iload #9
    //   235: invokevirtual setEndPage : (I)V
    //   238: aload_3
    //   239: aload #7
    //   241: aload #8
    //   243: aload_1
    //   244: astore #11
    //   246: astore #10
    //   248: new java/io/StringWriter
    //   251: dup
    //   252: invokespecial <init> : ()V
    //   255: astore #12
    //   257: aload #10
    //   259: aload #11
    //   261: aload #12
    //   263: invokevirtual writeText : (Lorg/apache/pdfbox/pdmodel/PDDocument;Ljava/io/Writer;)V
    //   266: aload #12
    //   268: invokevirtual toString : ()Ljava/lang/String;
    //   271: dup
    //   272: ldc 'getText(...)'
    //   274: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   277: dup
    //   278: astore #10
    //   280: ldc ' '
    //   282: ldc ''
    //   284: iconst_0
    //   285: iconst_4
    //   286: aconst_null
    //   287: invokestatic replace$default : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
    //   290: ldc '\\r\\n'
    //   292: ldc '\\n'
    //   294: iconst_0
    //   295: iconst_4
    //   296: aconst_null
    //   297: invokestatic replace$default : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
    //   300: bipush #13
    //   302: bipush #10
    //   304: iconst_0
    //   305: iconst_4
    //   306: aconst_null
    //   307: invokestatic replace$default : (Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
    //   310: checkcast java/lang/CharSequence
    //   313: invokestatic lineSequence : (Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;
    //   316: getstatic com/aibrowser/desktop/document/DesktopPdfTextExtractor$normalize$1.INSTANCE : Lcom/aibrowser/desktop/document/DesktopPdfTextExtractor$normalize$1;
    //   319: checkcast kotlin/jvm/functions/Function1
    //   322: invokestatic map : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   325: ldc '\\n'
    //   327: checkcast java/lang/CharSequence
    //   330: aconst_null
    //   331: aconst_null
    //   332: iconst_0
    //   333: aconst_null
    //   334: aconst_null
    //   335: bipush #62
    //   337: aconst_null
    //   338: invokestatic joinToString$default : (Lkotlin/sequences/Sequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   341: checkcast java/lang/CharSequence
    //   344: astore #12
    //   346: new kotlin/text/Regex
    //   349: dup
    //   350: ldc '\\n{4,}'
    //   352: invokespecial <init> : (Ljava/lang/String;)V
    //   355: astore #13
    //   357: ldc '\\n\\n\\n'
    //   359: astore #10
    //   361: aload #13
    //   363: aload #12
    //   365: aload #10
    //   367: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;
    //   370: checkcast java/lang/CharSequence
    //   373: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   376: invokevirtual toString : ()Ljava/lang/String;
    //   379: iload #9
    //   381: istore #13
    //   383: astore #12
    //   385: astore #11
    //   387: astore #10
    //   389: aload #12
    //   391: checkcast java/lang/CharSequence
    //   394: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   397: ifne -> 449
    //   400: aload #11
    //   402: checkcast java/lang/CharSequence
    //   405: invokeinterface length : ()I
    //   410: ifne -> 417
    //   413: iconst_1
    //   414: goto -> 418
    //   417: iconst_0
    //   418: ifeq -> 426
    //   421: ldc ''
    //   423: goto -> 433
    //   426: iload #13
    //   428: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   433: astore #10
    //   435: aload #11
    //   437: aload #10
    //   439: invokestatic appendBounded : (Ljava/lang/StringBuilder;Ljava/lang/String;)V
    //   442: aload #11
    //   444: aload #12
    //   446: invokestatic appendBounded : (Ljava/lang/StringBuilder;Ljava/lang/String;)V
    //   449: aload #7
    //   451: invokevirtual length : ()I
    //   454: ldc 80000
    //   456: if_icmpge -> 472
    //   459: iload #9
    //   461: iload #6
    //   463: if_icmpeq -> 472
    //   466: iinc #9, 1
    //   469: goto -> 214
    //   472: aload #7
    //   474: invokevirtual toString : ()Ljava/lang/String;
    //   477: dup
    //   478: ldc 'toString(...)'
    //   480: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   483: checkcast java/lang/CharSequence
    //   486: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   489: invokevirtual toString : ()Ljava/lang/String;
    //   492: dup
    //   493: aload #5
    //   495: if_acmpne -> 521
    //   498: aload #5
    //   500: areturn
    //   501: aload #4
    //   503: getfield I$0 : I
    //   506: istore_2
    //   507: aload #4
    //   509: getfield L$0 : Ljava/lang/Object;
    //   512: checkcast org/apache/pdfbox/pdmodel/PDDocument
    //   515: pop
    //   516: aload_3
    //   517: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   520: aload_3
    //   521: checkcast java/lang/String
    //   524: dup
    //   525: astore_1
    //   526: checkcast java/lang/CharSequence
    //   529: astore_3
    //   530: iconst_0
    //   531: istore #4
    //   533: iconst_0
    //   534: istore #5
    //   536: iload #5
    //   538: aload_3
    //   539: invokeinterface length : ()I
    //   544: if_icmpge -> 586
    //   547: aload_3
    //   548: iload #5
    //   550: invokeinterface charAt : (I)C
    //   555: dup
    //   556: istore #6
    //   558: i2c
    //   559: dup
    //   560: istore #6
    //   562: i2c
    //   563: invokestatic isWhitespace : (C)Z
    //   566: ifne -> 573
    //   569: iconst_1
    //   570: goto -> 574
    //   573: iconst_0
    //   574: ifeq -> 580
    //   577: iinc #4, 1
    //   580: iinc #5, 1
    //   583: goto -> 536
    //   586: iload #4
    //   588: istore_3
    //   589: new com/aibrowser/desktop/document/PdfEmbeddedText
    //   592: dup
    //   593: aload_1
    //   594: iload_2
    //   595: iload_3
    //   596: sipush #200
    //   599: if_icmplt -> 610
    //   602: iload_3
    //   603: iload_2
    //   604: bipush #20
    //   606: imul
    //   607: if_icmpge -> 614
    //   610: iconst_1
    //   611: goto -> 615
    //   614: iconst_0
    //   615: invokespecial <init> : (Ljava/lang/String;IZ)V
    //   618: areturn
    //   619: new java/lang/IllegalStateException
    //   622: dup
    //   623: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   625: invokespecial <init> : (Ljava/lang/String;)V
    //   628: athrow
  }
  
  private static void appendBounded(StringBuilder paramStringBuilder, String paramString) {
    int i;
    if ((i = 80000 - paramStringBuilder.length()) <= 0 || ((paramString.length() == 0)))
      return; 
    if ((i = Math.min(paramString.length(), i)) < paramString.length() && i > 0 && Character.isHighSurrogate(paramString.charAt(i - 1)))
      i--; 
    paramStringBuilder.append(paramString, 0, i);
  }
  
  static {
  
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\004\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\005XT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfTextExtractor$Companion;", "", "<init>", "()V", "MAX_PDF_PAGES", "", "MAX_CONTEXT_CHARACTERS", "MIN_EMBEDDED_CHARACTERS", "MIN_CHARACTERS_PER_PAGE", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @DebugMetadata(f = "AI", l = {20}, nl = {19}, i = {0, 0}, s = {"L$0", "L$2"}, n = {"pdf", "document"}, m = "extract", c = "com.aibrowser.desktop.document.DesktopPdfTextExtractor", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfTextExtractor$extract$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    int label;
    
    DesktopPdfTextExtractor$extract$1(Continuation<? super DesktopPdfTextExtractor$extract$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfTextExtractor.this.extract(null, (Continuation<? super PdfEmbeddedText>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {31}, nl = {32}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"document", "pageCount"}, m = "extractDocument", c = "com.aibrowser.desktop.document.DesktopPdfTextExtractor", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfTextExtractor$extractDocument$1 extends ContinuationImpl {
    Object L$0;
    
    int I$0;
    
    int label;
    
    DesktopPdfTextExtractor$extractDocument$1(Continuation<? super DesktopPdfTextExtractor$extractDocument$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfTextExtractor.access$extractDocument(DesktopPdfTextExtractor.this, null, (Continuation)this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfTextExtractor.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */