package com.aibrowser.desktop.document;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Authenticator;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\003\n\002\020\002\n\002\b\004\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\022\n\002\b\003\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\001\030\000 32\0020\001:\0013B1\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\024\b\002\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007¢\006\004\b\n\020\013J\026\020\f\032\0020\r2\006\020\016\032\0020\bH@¢\006\002\020\017J\020\020\020\032\0020\0212\006\020\016\032\0020\bH\002J\036\020\022\032\0020\r2\006\020\016\032\0020\b2\006\020\023\032\0020\005H@¢\006\002\020\024J\026\020\025\032\0020\0262\006\020\027\032\0020\030H@¢\006\002\020\031J\020\020\032\032\0020\0332\006\020\016\032\0020\bH\002J\020\020\034\032\0020\0212\006\020\035\032\0020\026H\002J\020\020\036\032\0020\0212\006\020\035\032\0020\026H\002J\020\020\037\032\0020\0212\006\020 \032\0020!H\002J\020\020\"\032\0020\0212\006\020 \032\0020!H\002J\036\020#\032\0020$2\006\020 \032\0020!2\006\020\023\032\0020\005H@¢\006\002\020%J\036\020&\032\0020$2\006\020'\032\0020(2\006\020)\032\0020*H@¢\006\002\020+J\020\020,\032\0020\0212\006\020-\032\0020.H\002J\030\020/\032\0020$2\006\0200\032\0020$2\006\0201\032\00202H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007X\004¢\006\002\n\000Ê\001\f\b5\022\b\b6\022\004\b\003\020\000¨\0064"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfDownloader;", "", "client", "Lokhttp3/OkHttpClient;", "temporaryDirectory", "Ljava/nio/file/Path;", "sourceAllowed", "Lkotlin/Function1;", "Ljava/net/URI;", "", "<init>", "(Lokhttp3/OkHttpClient;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function1;)V", "download", "Lcom/aibrowser/desktop/document/DownloadedPdf;", "source", "(Ljava/net/URI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSource", "", "executeDownload", "temporary", "(Ljava/net/URI;Ljava/nio/file/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRequest", "Lokhttp3/Response;", "call", "Lokhttp3/Call;", "(Lokhttp3/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildRequest", "Lokhttp3/Request;", "validateResponse", "response", "validateStatus", "validateDeclaredLength", "body", "Lokhttp3/ResponseBody;", "validateMediaType", "copyBody", "", "(Lokhttp3/ResponseBody;Ljava/nio/file/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyStream", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateSignature", "signature", "", "checkedTotal", "total", "count", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfDownloader {
  private static final Companion Companion = new Companion((byte)0);
  
  private final OkHttpClient client;
  
  private final Path temporaryDirectory;
  
  private final Function1<URI, Boolean> sourceAllowed;
  
  private static final byte[] PDF_SIGNATURE = StringsKt.encodeToByteArray("%PDF-");
  
  private static final Set<String> ACCEPTED_MEDIA_TYPES;
  
  private DesktopPdfDownloader(OkHttpClient paramOkHttpClient, Path paramPath, Function1<? super URI, Boolean> paramFunction1) {
    this.client = paramOkHttpClient;
    this.temporaryDirectory = paramPath;
    this.sourceAllowed = (Function1)paramFunction1;
  }
  
  private final Object executeDownload(URI paramURI, Path paramPath, Continuation<? super DownloadedPdf> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/document/DesktopPdfDownloader$executeDownload$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/document/DesktopPdfDownloader$executeDownload$1
    //   11: dup
    //   12: astore #7
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #7
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/document/DesktopPdfDownloader$executeDownload$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/document/DesktopPdfDownloader;Lkotlin/coroutines/Continuation;)V
    //   47: astore #7
    //   49: aload #7
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #5
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #8
    //   61: aload #7
    //   63: getfield label : I
    //   66: tableswitch default -> 628, 0 -> 92, 1 -> 288, 2 -> 525
    //   92: aload #5
    //   94: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   97: aload_0
    //   98: getfield client : Lokhttp3/OkHttpClient;
    //   101: aload_1
    //   102: astore #6
    //   104: new okhttp3/Request$Builder
    //   107: dup
    //   108: invokespecial <init> : ()V
    //   111: aload #6
    //   113: invokevirtual toURL : ()Ljava/net/URL;
    //   116: dup
    //   117: ldc 'toURL(...)'
    //   119: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   122: astore #6
    //   124: astore #9
    //   126: aload #6
    //   128: ldc 'url'
    //   130: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   133: aload #9
    //   135: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   138: pop
    //   139: aload #6
    //   141: invokevirtual toString : ()Ljava/lang/String;
    //   144: dup
    //   145: ldc 'toString(...)'
    //   147: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   150: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   153: invokevirtual url : (Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;
    //   156: invokevirtual get : ()Lokhttp3/Request$Builder;
    //   159: ldc 'Accept'
    //   161: ldc 'application/pdf'
    //   163: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   166: invokevirtual build : ()Lokhttp3/Request;
    //   169: invokevirtual newCall : (Lokhttp3/Request;)Lokhttp3/Call;
    //   172: aload #7
    //   174: dup
    //   175: aload_1
    //   176: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   179: putfield L$0 : Ljava/lang/Object;
    //   182: aload #7
    //   184: aload_2
    //   185: putfield L$1 : Ljava/lang/Object;
    //   188: aload #7
    //   190: iconst_1
    //   191: putfield label : I
    //   194: astore #9
    //   196: astore #6
    //   198: aload #9
    //   200: astore #10
    //   202: new kotlinx/coroutines/CancellableContinuationImpl
    //   205: dup
    //   206: aload #10
    //   208: invokestatic intercepted : (Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    //   211: iconst_1
    //   212: invokespecial <init> : (Lkotlin/coroutines/Continuation;I)V
    //   215: dup
    //   216: astore_3
    //   217: invokevirtual initCancellability : ()V
    //   220: aload_3
    //   221: checkcast kotlinx/coroutines/CancellableContinuation
    //   224: dup
    //   225: astore #4
    //   227: new com/aibrowser/desktop/document/DesktopPdfDownloader$executeRequest$2$1
    //   230: dup
    //   231: aload #6
    //   233: invokespecial <init> : (Lokhttp3/Call;)V
    //   236: checkcast kotlin/jvm/functions/Function1
    //   239: invokeinterface invokeOnCancellation : (Lkotlin/jvm/functions/Function1;)V
    //   244: aload #6
    //   246: new com/aibrowser/desktop/document/DesktopPdfDownloader$executeRequest$2$2
    //   249: dup
    //   250: aload #4
    //   252: invokespecial <init> : (Lkotlinx/coroutines/CancellableContinuation;)V
    //   255: checkcast okhttp3/Callback
    //   258: invokeinterface enqueue : (Lokhttp3/Callback;)V
    //   263: aload_3
    //   264: invokevirtual getResult : ()Ljava/lang/Object;
    //   267: dup
    //   268: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   271: if_acmpne -> 279
    //   274: aload #9
    //   276: invokestatic probeCoroutineSuspended : (Lkotlin/coroutines/Continuation;)V
    //   279: dup
    //   280: aload #8
    //   282: if_acmpne -> 313
    //   285: aload #8
    //   287: areturn
    //   288: aload #7
    //   290: getfield L$1 : Ljava/lang/Object;
    //   293: checkcast java/nio/file/Path
    //   296: astore_2
    //   297: aload #7
    //   299: getfield L$0 : Ljava/lang/Object;
    //   302: checkcast java/net/URI
    //   305: astore_1
    //   306: aload #5
    //   308: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   311: aload #5
    //   313: checkcast java/io/Closeable
    //   316: astore_3
    //   317: aconst_null
    //   318: astore #4
    //   320: aload_3
    //   321: checkcast okhttp3/Response
    //   324: astore #5
    //   326: aload_0
    //   327: aload #5
    //   329: astore #9
    //   331: astore #6
    //   333: aload #9
    //   335: dup
    //   336: astore #6
    //   338: invokevirtual isRedirect : ()Z
    //   341: ifne -> 352
    //   344: aload #6
    //   346: invokevirtual isSuccessful : ()Z
    //   349: ifne -> 362
    //   352: new com/aibrowser/desktop/document/PdfContextException$DownloadRejected
    //   355: dup
    //   356: ldc 'The PDF server rejected the private download.'
    //   358: invokespecial <init> : (Ljava/lang/String;)V
    //   361: athrow
    //   362: aload #9
    //   364: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   367: dup
    //   368: astore #6
    //   370: invokevirtual contentLength : ()J
    //   373: ldc2_w 83886080
    //   376: lcmp
    //   377: ifle -> 390
    //   380: new com/aibrowser/desktop/document/PdfContextException$DownloadRejected
    //   383: dup
    //   384: ldc 'The PDF exceeds the 80 MB limit.'
    //   386: invokespecial <init> : (Ljava/lang/String;)V
    //   389: athrow
    //   390: aload #9
    //   392: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   395: dup
    //   396: astore #6
    //   398: invokevirtual contentType : ()Lokhttp3/MediaType;
    //   401: dup
    //   402: ifnull -> 424
    //   405: dup
    //   406: astore #6
    //   408: invokevirtual type : ()Ljava/lang/String;
    //   411: aload #6
    //   413: invokevirtual subtype : ()Ljava/lang/String;
    //   416: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   421: goto -> 426
    //   424: pop
    //   425: aconst_null
    //   426: dup
    //   427: astore #10
    //   429: ifnull -> 455
    //   432: getstatic com/aibrowser/desktop/document/DesktopPdfDownloader.ACCEPTED_MEDIA_TYPES : Ljava/util/Set;
    //   435: aload #10
    //   437: invokeinterface contains : (Ljava/lang/Object;)Z
    //   442: ifne -> 455
    //   445: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   448: dup
    //   449: ldc 'The server did not return a PDF document.'
    //   451: invokespecial <init> : (Ljava/lang/String;)V
    //   454: athrow
    //   455: aload_2
    //   456: astore #6
    //   458: aload_0
    //   459: aload #5
    //   461: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   464: aload_2
    //   465: aload #7
    //   467: dup
    //   468: aload_1
    //   469: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   472: putfield L$0 : Ljava/lang/Object;
    //   475: aload #7
    //   477: aload_2
    //   478: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   481: putfield L$1 : Ljava/lang/Object;
    //   484: aload #7
    //   486: aload_3
    //   487: putfield L$2 : Ljava/lang/Object;
    //   490: aload #7
    //   492: aload #5
    //   494: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   497: putfield L$3 : Ljava/lang/Object;
    //   500: aload #7
    //   502: aload #6
    //   504: putfield L$4 : Ljava/lang/Object;
    //   507: aload #7
    //   509: iconst_2
    //   510: putfield label : I
    //   513: invokespecial copyBody : (Lokhttp3/ResponseBody;Ljava/nio/file/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   516: dup
    //   517: aload #8
    //   519: if_acmpne -> 581
    //   522: aload #8
    //   524: areturn
    //   525: aload #7
    //   527: getfield L$4 : Ljava/lang/Object;
    //   530: checkcast java/nio/file/Path
    //   533: astore #6
    //   535: aload #7
    //   537: getfield L$3 : Ljava/lang/Object;
    //   540: checkcast okhttp3/Response
    //   543: pop
    //   544: aconst_null
    //   545: astore #4
    //   547: aload #7
    //   549: getfield L$2 : Ljava/lang/Object;
    //   552: checkcast java/io/Closeable
    //   555: astore_3
    //   556: aload #7
    //   558: getfield L$1 : Ljava/lang/Object;
    //   561: checkcast java/nio/file/Path
    //   564: pop
    //   565: aload #7
    //   567: getfield L$0 : Ljava/lang/Object;
    //   570: checkcast java/net/URI
    //   573: pop
    //   574: aload #5
    //   576: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   579: aload #5
    //   581: aload #6
    //   583: swap
    //   584: checkcast java/lang/Number
    //   587: invokevirtual longValue : ()J
    //   590: lstore #11
    //   592: astore_1
    //   593: new com/aibrowser/desktop/document/DownloadedPdf
    //   596: dup
    //   597: aload_1
    //   598: lload #11
    //   600: invokespecial <init> : (Ljava/nio/file/Path;J)V
    //   603: astore #5
    //   605: aload_3
    //   606: aconst_null
    //   607: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   610: aload #5
    //   612: areturn
    //   613: dup
    //   614: astore_1
    //   615: astore #4
    //   617: aload_1
    //   618: athrow
    //   619: astore_1
    //   620: aload_3
    //   621: aload #4
    //   623: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   626: aload_1
    //   627: athrow
    //   628: new java/lang/IllegalStateException
    //   631: dup
    //   632: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   634: invokespecial <init> : (Ljava/lang/String;)V
    //   637: athrow
    // Exception table:
    //   from	to	target	type
    //   320	516	613	java/lang/Throwable
    //   320	516	619	finally
    //   574	605	613	java/lang/Throwable
    //   574	605	619	finally
    //   613	619	619	finally
  }
  
  private final Object copyBody(ResponseBody paramResponseBody, Path paramPath, Continuation<? super Long> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/document/DesktopPdfDownloader$copyBody$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/document/DesktopPdfDownloader$copyBody$1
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
    //   38: new com/aibrowser/desktop/document/DesktopPdfDownloader$copyBody$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/document/DesktopPdfDownloader;Lkotlin/coroutines/Continuation;)V
    //   47: astore #8
    //   49: aload #8
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #5
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #9
    //   61: aload #8
    //   63: getfield label : I
    //   66: tableswitch default -> 488, 0 -> 88, 1 -> 357
    //   88: aload #5
    //   90: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   93: aload_1
    //   94: dup
    //   95: astore #5
    //   97: invokevirtual source : ()Lokio/BufferedSource;
    //   100: invokeinterface inputStream : ()Ljava/io/InputStream;
    //   105: checkcast java/io/Closeable
    //   108: astore_3
    //   109: aconst_null
    //   110: astore #4
    //   112: aload_3
    //   113: checkcast java/io/InputStream
    //   116: astore #5
    //   118: aload_2
    //   119: iconst_0
    //   120: anewarray java/nio/file/OpenOption
    //   123: invokestatic newOutputStream : (Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStream;
    //   126: checkcast java/io/Closeable
    //   129: astore #6
    //   131: aconst_null
    //   132: astore #7
    //   134: aload #6
    //   136: checkcast java/io/OutputStream
    //   139: astore #10
    //   141: aload_0
    //   142: aload #5
    //   144: aload #10
    //   146: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   149: aload #10
    //   151: aload #8
    //   153: dup
    //   154: aload_1
    //   155: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: putfield L$0 : Ljava/lang/Object;
    //   161: aload #8
    //   163: aload_2
    //   164: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: putfield L$1 : Ljava/lang/Object;
    //   170: aload #8
    //   172: aload_3
    //   173: putfield L$2 : Ljava/lang/Object;
    //   176: aload #8
    //   178: aload #5
    //   180: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   183: putfield L$3 : Ljava/lang/Object;
    //   186: aload #8
    //   188: aload #6
    //   190: putfield L$4 : Ljava/lang/Object;
    //   193: aload #8
    //   195: aload #10
    //   197: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   200: putfield L$5 : Ljava/lang/Object;
    //   203: aload #8
    //   205: iconst_1
    //   206: putfield label : I
    //   209: astore #8
    //   211: astore_2
    //   212: astore_1
    //   213: astore #5
    //   215: aload_1
    //   216: getstatic com/aibrowser/desktop/document/DesktopPdfDownloader.PDF_SIGNATURE : [B
    //   219: arraylength
    //   220: invokevirtual readNBytes : (I)[B
    //   223: dup
    //   224: astore #5
    //   226: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   229: aload #5
    //   231: dup
    //   232: astore #25
    //   234: getstatic com/aibrowser/desktop/document/DesktopPdfDownloader.PDF_SIGNATURE : [B
    //   237: invokestatic equals : ([B[B)Z
    //   240: ifne -> 253
    //   243: new com/aibrowser/desktop/document/PdfContextException$InvalidDocument
    //   246: dup
    //   247: ldc 'The downloaded file is not a valid PDF.'
    //   249: invokespecial <init> : (Ljava/lang/String;)V
    //   252: athrow
    //   253: aload_2
    //   254: aload #5
    //   256: invokevirtual write : ([B)V
    //   259: aload #5
    //   261: arraylength
    //   262: i2l
    //   263: lstore #21
    //   265: ldc 32768
    //   267: newarray byte
    //   269: astore #5
    //   271: aload #8
    //   273: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   278: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   281: aload_1
    //   282: aload #5
    //   284: invokevirtual read : ([B)I
    //   287: dup
    //   288: istore #10
    //   290: iflt -> 343
    //   293: lload #21
    //   295: iload #10
    //   297: istore #11
    //   299: dup2
    //   300: lstore #25
    //   302: iload #11
    //   304: i2l
    //   305: ladd
    //   306: ldc2_w 83886080
    //   309: lcmp
    //   310: ifle -> 323
    //   313: new com/aibrowser/desktop/document/PdfContextException$DownloadRejected
    //   316: dup
    //   317: ldc 'The PDF exceeds the 80 MB limit.'
    //   319: invokespecial <init> : (Ljava/lang/String;)V
    //   322: athrow
    //   323: lload #25
    //   325: iload #11
    //   327: i2l
    //   328: ladd
    //   329: lstore #21
    //   331: aload_2
    //   332: aload #5
    //   334: iconst_0
    //   335: iload #10
    //   337: invokevirtual write : ([BII)V
    //   340: goto -> 271
    //   343: lload #21
    //   345: invokestatic boxLong : (J)Ljava/lang/Long;
    //   348: dup
    //   349: aload #9
    //   351: if_acmpne -> 425
    //   354: aload #9
    //   356: areturn
    //   357: aload #8
    //   359: getfield L$5 : Ljava/lang/Object;
    //   362: checkcast java/io/OutputStream
    //   365: pop
    //   366: aconst_null
    //   367: astore #7
    //   369: aload #8
    //   371: getfield L$4 : Ljava/lang/Object;
    //   374: checkcast java/io/Closeable
    //   377: astore #6
    //   379: aload #8
    //   381: getfield L$3 : Ljava/lang/Object;
    //   384: checkcast java/io/InputStream
    //   387: pop
    //   388: aconst_null
    //   389: astore #4
    //   391: aload #8
    //   393: getfield L$2 : Ljava/lang/Object;
    //   396: checkcast java/io/Closeable
    //   399: astore_3
    //   400: aload #8
    //   402: getfield L$1 : Ljava/lang/Object;
    //   405: checkcast java/nio/file/Path
    //   408: pop
    //   409: aload #8
    //   411: getfield L$0 : Ljava/lang/Object;
    //   414: checkcast okhttp3/ResponseBody
    //   417: pop
    //   418: aload #5
    //   420: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   423: aload #5
    //   425: checkcast java/lang/Number
    //   428: invokevirtual longValue : ()J
    //   431: lstore #10
    //   433: aload #6
    //   435: aconst_null
    //   436: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   439: lload #10
    //   441: goto -> 460
    //   444: dup
    //   445: astore_1
    //   446: astore #7
    //   448: aload_1
    //   449: athrow
    //   450: astore_1
    //   451: aload #6
    //   453: aload #7
    //   455: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   458: aload_1
    //   459: athrow
    //   460: invokestatic boxLong : (J)Ljava/lang/Long;
    //   463: astore #5
    //   465: aload_3
    //   466: aconst_null
    //   467: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   470: aload #5
    //   472: areturn
    //   473: dup
    //   474: astore_1
    //   475: astore #4
    //   477: aload_1
    //   478: athrow
    //   479: astore_1
    //   480: aload_3
    //   481: aload #4
    //   483: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   486: aload_1
    //   487: athrow
    //   488: new java/lang/IllegalStateException
    //   491: dup
    //   492: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   494: invokespecial <init> : (Ljava/lang/String;)V
    //   497: athrow
    // Exception table:
    //   from	to	target	type
    //   112	348	473	java/lang/Throwable
    //   112	348	479	finally
    //   134	348	444	java/lang/Throwable
    //   134	348	450	finally
    //   418	433	444	java/lang/Throwable
    //   418	433	450	finally
    //   418	465	473	java/lang/Throwable
    //   418	465	479	finally
    //   444	450	450	finally
    //   473	479	479	finally
  }
  
  public DesktopPdfDownloader() {
    this(null, null, null, 7);
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[2])[0] = "application/pdf";
    arrayOfString[1] = "application/octet-stream";
    ACCEPTED_MEDIA_TYPES = SetsKt.setOf((Object[])arrayOfString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\022\n\002\b\003\n\002\020\"\n\002\020\016\n\002\b\003\n\002\020\t\n\000\n\002\020\b\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\021\032\0020\0222\006\020\023\032\0020\024J\006\020\025\032\0020\026R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R\027\020\b\032\b\022\004\022\0020\n0\t¢\006\b\n\000\032\004\b\013\020\fR\016\020\r\032\0020\016XT¢\006\002\n\000R\016\020\017\032\0020\020XT¢\006\002\n\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfDownloader$Companion;", "", "<init>", "()V", "PDF_SIGNATURE", "", "getPDF_SIGNATURE", "()[B", "ACCEPTED_MEDIA_TYPES", "", "", "getACCEPTED_MEDIA_TYPES", "()Ljava/util/Set;", "MAX_PDF_BYTES", "", "BUFFER_SIZE", "", "isSyntacticallySafeSource", "", "source", "Ljava/net/URI;", "secureClient", "Lokhttp3/OkHttpClient;", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
    
    public static boolean isSyntacticallySafeSource(URI param1URI) {
      Intrinsics.checkNotNullParameter(param1URI, "source");
      CharSequence charSequence;
      return (Intrinsics.areEqual(param1URI.getScheme(), "https") && !(((charSequence = param1URI.getHost()) == null || StringsKt.isBlank(charSequence)) ? 1 : 0) && param1URI.getUserInfo() == null && param1URI.getFragment() == null);
    }
    
    public static OkHttpClient secureClient() {
      return (new OkHttpClient.Builder()).followRedirects(false).followSslRedirects(false).cookieJar(CookieJar.NO_COOKIES).authenticator(Authenticator.NONE).proxyAuthenticator(Authenticator.NONE).callTimeout(60L, TimeUnit.SECONDS).build();
    }
  }
  
  @DebugMetadata(f = "AI", l = {127}, nl = {126}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$3", "L$5"}, n = {"body", "temporary", "input", "output"}, m = "copyBody", c = "com.aibrowser.desktop.document.DesktopPdfDownloader", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfDownloader$copyBody$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    Object L$5;
    
    int label;
    
    DesktopPdfDownloader$copyBody$1(Continuation<? super DesktopPdfDownloader$copyBody$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfDownloader.access$copyBody(DesktopPdfDownloader.this, null, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {61}, nl = {62}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"temporary", "completed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.document.DesktopPdfDownloader$download$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/document/DownloadedPdf;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopPdfDownloader$download$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadedPdf>, Object> {
    private Object L$0;
    
    private int I$0;
    
    private int label;
    
    DesktopPdfDownloader$download$2(URI param1URI, Continuation<? super DesktopPdfDownloader$download$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Path path;
      int i;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          DesktopPdfDownloader.access$validateSource(DesktopPdfDownloader.this, this.$source);
          Files.createDirectories(DesktopPdfDownloader.this.temporaryDirectory, (FileAttribute<?>[])new FileAttribute[0]);
          path = Files.createTempFile(DesktopPdfDownloader.this.temporaryDirectory, "ai-pdf-", ".pdf", (FileAttribute<?>[])new FileAttribute[0]);
          i = 0;
          try {
            Intrinsics.checkNotNull(path);
            this.L$0 = path;
            this.I$0 = 0;
            this.label = 1;
            if (DesktopPdfDownloader.this.executeDownload(this.$source, path, (Continuation)this) == object)
              return object; 
            param1Object = DesktopPdfDownloader.this.executeDownload(this.$source, path, (Continuation)this);
          } finally {
            if (!i)
              Files.deleteIfExists(path); 
          } 
          return param1Object;
        case 1:
          i = this.I$0;
          path = (Path)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          param1Object = param1Object;
          i = 1;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopPdfDownloader$download$2(this.$source, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {76, 78}, nl = {77, 76}, i = {0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1", "L$3"}, n = {"source", "temporary", "source", "temporary", "response"}, m = "executeDownload", c = "com.aibrowser.desktop.document.DesktopPdfDownloader", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopPdfDownloader$executeDownload$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    int label;
    
    DesktopPdfDownloader$executeDownload$1(Continuation<? super DesktopPdfDownloader$executeDownload$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopPdfDownloader.this.executeDownload(null, null, (Continuation)this);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPdfDownloader$executeRequest$2$1 implements Function1<Throwable, Unit> {
    DesktopPdfDownloader$executeRequest$2$1(Call param1Call) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000%\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J\030\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\007H\026J\030\020\b\032\0020\0032\006\020\004\032\0020\0052\006\020\t\032\0020\nH\026¨\006\013"}, d2 = {"com/aibrowser/desktop/document/DesktopPdfDownloader$executeRequest$2$2", "Lokhttp3/Callback;", "onFailure", "", "call", "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "AI Browser:desktop-app"})
  public static final class DesktopPdfDownloader$executeRequest$2$2 implements Callback {
    DesktopPdfDownloader$executeRequest$2$2(CancellableContinuation<? super Response> param1CancellableContinuation) {}
    
    public final void onFailure(Call param1Call, IOException param1IOException) {
      Intrinsics.checkNotNullParameter(param1Call, "call");
      Intrinsics.checkNotNullParameter(param1IOException, "e");
      this.$continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(param1IOException)));
    }
    
    public final void onResponse(Call param1Call, Response param1Response) {
      Intrinsics.checkNotNullParameter(param1Call, "call");
      Intrinsics.checkNotNullParameter(param1Response, "response");
      this.$continuation.resume(param1Response, DesktopPdfDownloader$executeRequest$2$2$onResponse$1.INSTANCE);
    }
    
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final class DesktopPdfDownloader$executeRequest$2$2$onResponse$1 implements Function3<Throwable, Response, CoroutineContext, Unit> {
      public static final DesktopPdfDownloader$executeRequest$2$2$onResponse$1 INSTANCE = new DesktopPdfDownloader$executeRequest$2$2$onResponse$1();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */