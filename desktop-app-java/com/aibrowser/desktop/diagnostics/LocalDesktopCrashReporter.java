package com.aibrowser.desktop.diagnostics;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000T\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\t\n\002\b\002\n\002\020\002\n\000\n\002\020\016\n\000\n\002\020\003\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\007\030\000 \0342\0020\001:\002\033\034B\021\022\b\b\002\020\002\032\0020\003¢\006\004\b\004\020\005J\027\020\n\032\0020\0132\b\b\002\020\f\032\0020\rH\000¢\006\002\b\016J\030\020\017\032\0020\0202\006\020\021\032\0020\0222\006\020\023\032\0020\024H\026J\f\020\025\032\0020\022*\0020\022H\002J\024\020\026\032\0020\022*\0020\0222\006\020\027\032\0020\030H\002J\024\020\031\032\0020\032*\0020\0242\006\020\021\032\0020\022H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\b\032\0020\tX\004¢\006\002\n\000Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\000¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;", "Lcom/aibrowser/desktop/diagnostics/DesktopCrashReporter;", "file", "Ljava/nio/file/Path;", "<init>", "(Ljava/nio/file/Path;)V", "resetClosed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "writeLock", "Ljava/util/concurrent/locks/ReentrantLock;", "closeForReset", "", "timeoutMillis", "", "closeForReset$AI_Browser_desktop_app", "record", "", "operation", "", "failure", "", "redacted", "sanitized", "limit", "", "safeDiagnostic", "Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter$SafeDiagnostic;", "SafeDiagnostic", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class LocalDesktopCrashReporter implements DesktopCrashReporter {
  private final Path file;
  
  private final AtomicBoolean resetClosed;
  
  private final ReentrantLock writeLock;
  
  @JvmField
  public static final int $stable = 8;
  
  private static final Regex URL_PATTERN = new Regex("(?i)https?://\\S+");
  
  private LocalDesktopCrashReporter(Path paramPath) {
    this.file = paramPath;
    this.resetClosed = new AtomicBoolean();
    this.writeLock = new ReentrantLock();
  }
  
  private boolean closeForReset$AI_Browser_desktop_app(long paramLong) {
    boolean bool;
    this.resetClosed.set(true);
    try {
      this.writeLock.unlock();
      bool = !this.writeLock.tryLock(paramLong, TimeUnit.MILLISECONDS) ? false : true;
    } catch (InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
      bool = false;
    } 
    return bool;
  }
  
  public final void record(String paramString, Throwable paramThrowable) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'operation'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'failure'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: getfield resetClosed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   16: invokevirtual get : ()Z
    //   19: ifeq -> 23
    //   22: return
    //   23: aload_0
    //   24: getfield writeLock : Ljava/util/concurrent/locks/ReentrantLock;
    //   27: invokevirtual lock : ()V
    //   30: aload_0
    //   31: getfield resetClosed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   34: invokevirtual get : ()Z
    //   37: ifeq -> 48
    //   40: aload_0
    //   41: getfield writeLock : Ljava/util/concurrent/locks/ReentrantLock;
    //   44: invokevirtual unlock : ()V
    //   47: return
    //   48: aload_0
    //   49: astore_3
    //   50: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   53: pop
    //   54: aload_3
    //   55: checkcast com/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter
    //   58: dup
    //   59: astore_3
    //   60: getfield file : Ljava/nio/file/Path;
    //   63: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   68: iconst_0
    //   69: anewarray java/nio/file/attribute/FileAttribute
    //   72: invokestatic createDirectories : (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    //   75: pop
    //   76: aload_3
    //   77: getfield file : Ljava/nio/file/Path;
    //   80: iconst_0
    //   81: anewarray java/nio/file/LinkOption
    //   84: invokestatic isRegularFile : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   87: ifeq -> 137
    //   90: aload_3
    //   91: getfield file : Ljava/nio/file/Path;
    //   94: invokestatic size : (Ljava/nio/file/Path;)J
    //   97: ldc2_w 524288
    //   100: lcmp
    //   101: iflt -> 137
    //   104: aload_3
    //   105: getfield file : Ljava/nio/file/Path;
    //   108: aload_3
    //   109: getfield file : Ljava/nio/file/Path;
    //   112: ldc 'diagnostics.previous.log'
    //   114: invokeinterface resolveSibling : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   119: iconst_1
    //   120: anewarray java/nio/file/CopyOption
    //   123: dup
    //   124: astore #4
    //   126: iconst_0
    //   127: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING : Ljava/nio/file/StandardCopyOption;
    //   130: aastore
    //   131: aload #4
    //   133: invokestatic move : (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    //   136: pop
    //   137: aload_3
    //   138: aload_2
    //   139: aload_1
    //   140: astore #4
    //   142: astore_2
    //   143: astore_1
    //   144: aload_2
    //   145: dup
    //   146: astore #5
    //   148: instanceof java/util/concurrent/CancellationException
    //   151: ifeq -> 159
    //   154: ldc 'cancellation'
    //   156: goto -> 213
    //   159: aload #5
    //   161: instanceof java/lang/SecurityException
    //   164: ifeq -> 172
    //   167: ldc 'security'
    //   169: goto -> 213
    //   172: aload #5
    //   174: instanceof java/io/IOException
    //   177: ifeq -> 185
    //   180: ldc 'io'
    //   182: goto -> 213
    //   185: aload #5
    //   187: instanceof java/lang/IllegalArgumentException
    //   190: ifeq -> 198
    //   193: ldc 'argument'
    //   195: goto -> 213
    //   198: aload #5
    //   200: instanceof java/lang/IllegalStateException
    //   203: ifeq -> 211
    //   206: ldc 'state'
    //   208: goto -> 213
    //   211: ldc 'failure'
    //   213: astore_1
    //   214: aload_2
    //   215: invokevirtual getStackTrace : ()[Ljava/lang/StackTraceElement;
    //   218: dup
    //   219: ldc 'getStackTrace(...)'
    //   221: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   224: checkcast [Ljava/lang/Object;
    //   227: astore_2
    //   228: iconst_0
    //   229: istore #5
    //   231: aload_2
    //   232: arraylength
    //   233: istore #6
    //   235: iload #5
    //   237: iload #6
    //   239: if_icmpge -> 286
    //   242: aload_2
    //   243: iload #5
    //   245: aaload
    //   246: dup
    //   247: astore #7
    //   249: checkcast java/lang/StackTraceElement
    //   252: dup
    //   253: astore #8
    //   255: invokevirtual getClassName : ()Ljava/lang/String;
    //   258: dup
    //   259: ldc 'getClassName(...)'
    //   261: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   264: ldc 'com.aibrowser.'
    //   266: iconst_0
    //   267: iconst_2
    //   268: aconst_null
    //   269: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   272: ifeq -> 280
    //   275: aload #7
    //   277: goto -> 287
    //   280: iinc #5, 1
    //   283: goto -> 235
    //   286: aconst_null
    //   287: dup
    //   288: astore_2
    //   289: checkcast java/lang/StackTraceElement
    //   292: dup
    //   293: ifnull -> 330
    //   296: dup
    //   297: astore_2
    //   298: invokevirtual getClassName : ()Ljava/lang/String;
    //   301: aload_2
    //   302: invokevirtual getMethodName : ()Ljava/lang/String;
    //   305: aload_2
    //   306: invokevirtual getFileName : ()Ljava/lang/String;
    //   309: dup
    //   310: ifnonnull -> 316
    //   313: pop
    //   314: ldc ''
    //   316: aload_2
    //   317: invokevirtual getLineNumber : ()I
    //   320: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;
    //   325: dup
    //   326: astore_2
    //   327: goto -> 332
    //   330: pop
    //   331: aconst_null
    //   332: dup
    //   333: ifnonnull -> 339
    //   336: pop
    //   337: ldc ''
    //   339: checkcast java/lang/CharSequence
    //   342: dup
    //   343: astore_2
    //   344: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   347: ifeq -> 357
    //   350: ldc 'unavailable'
    //   352: dup
    //   353: astore_2
    //   354: goto -> 358
    //   357: aload_2
    //   358: checkcast java/lang/String
    //   361: invokestatic redacted : (Ljava/lang/String;)Ljava/lang/String;
    //   364: sipush #240
    //   367: invokestatic sanitized : (Ljava/lang/String;I)Ljava/lang/String;
    //   370: astore #5
    //   372: ldc 'SHA-256'
    //   374: invokestatic getInstance : (Ljava/lang/String;)Ljava/security/MessageDigest;
    //   377: aload_1
    //   378: aload #5
    //   380: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   385: getstatic kotlin/text/Charsets.UTF_8 : Ljava/nio/charset/Charset;
    //   388: invokevirtual getBytes : (Ljava/nio/charset/Charset;)[B
    //   391: dup
    //   392: ldc 'getBytes(...)'
    //   394: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   397: invokevirtual digest : ([B)[B
    //   400: dup
    //   401: ldc 'digest(...)'
    //   403: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   406: bipush #8
    //   408: invokestatic take : ([BI)Ljava/util/List;
    //   411: checkcast java/lang/Iterable
    //   414: ldc ''
    //   416: checkcast java/lang/CharSequence
    //   419: aconst_null
    //   420: aconst_null
    //   421: iconst_0
    //   422: aconst_null
    //   423: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   428: bipush #30
    //   430: aconst_null
    //   431: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   434: astore_2
    //   435: new com/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter$SafeDiagnostic
    //   438: dup
    //   439: aload #4
    //   441: invokestatic redacted : (Ljava/lang/String;)Ljava/lang/String;
    //   444: bipush #80
    //   446: invokestatic sanitized : (Ljava/lang/String;I)Ljava/lang/String;
    //   449: aload_1
    //   450: aload #5
    //   452: aload_2
    //   453: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    //   456: astore #4
    //   458: new java/lang/StringBuilder
    //   461: dup
    //   462: invokespecial <init> : ()V
    //   465: dup
    //   466: astore_1
    //   467: dup
    //   468: astore_2
    //   469: invokestatic now : ()Ljava/time/Instant;
    //   472: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   475: bipush #32
    //   477: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   480: pop
    //   481: aload_2
    //   482: ldc 'operation='
    //   484: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   487: aload #4
    //   489: invokevirtual getOperation : ()Ljava/lang/String;
    //   492: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   495: bipush #32
    //   497: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   500: pop
    //   501: aload_2
    //   502: ldc 'category='
    //   504: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   507: aload #4
    //   509: invokevirtual getCategory : ()Ljava/lang/String;
    //   512: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   515: bipush #32
    //   517: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   520: pop
    //   521: aload_2
    //   522: ldc 'frame='
    //   524: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   527: aload #4
    //   529: invokevirtual getFrame : ()Ljava/lang/String;
    //   532: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   535: bipush #32
    //   537: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   540: pop
    //   541: aload_2
    //   542: ldc 'fingerprint='
    //   544: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   547: aload #4
    //   549: invokevirtual getFingerprint : ()Ljava/lang/String;
    //   552: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   555: dup
    //   556: ldc 'append(...)'
    //   558: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   561: bipush #10
    //   563: invokevirtual append : (C)Ljava/lang/StringBuilder;
    //   566: pop
    //   567: aload_1
    //   568: invokevirtual toString : ()Ljava/lang/String;
    //   571: astore_1
    //   572: aload_3
    //   573: getfield file : Ljava/nio/file/Path;
    //   576: aload_1
    //   577: checkcast java/lang/CharSequence
    //   580: iconst_2
    //   581: anewarray java/nio/file/OpenOption
    //   584: dup
    //   585: astore_1
    //   586: iconst_0
    //   587: getstatic java/nio/file/StandardOpenOption.CREATE : Ljava/nio/file/StandardOpenOption;
    //   590: aastore
    //   591: aload_1
    //   592: iconst_1
    //   593: getstatic java/nio/file/StandardOpenOption.APPEND : Ljava/nio/file/StandardOpenOption;
    //   596: aastore
    //   597: aload_1
    //   598: invokestatic writeString : (Ljava/nio/file/Path;Ljava/lang/CharSequence;[Ljava/nio/file/OpenOption;)Ljava/nio/file/Path;
    //   601: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   604: pop
    //   605: goto -> 621
    //   608: astore_1
    //   609: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   612: pop
    //   613: aload_1
    //   614: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   617: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   620: pop
    //   621: aload_0
    //   622: getfield writeLock : Ljava/util/concurrent/locks/ReentrantLock;
    //   625: invokevirtual unlock : ()V
    //   628: return
    //   629: astore_3
    //   630: aload_0
    //   631: getfield writeLock : Ljava/util/concurrent/locks/ReentrantLock;
    //   634: invokevirtual unlock : ()V
    //   637: aload_3
    //   638: athrow
    // Exception table:
    //   from	to	target	type
    //   30	40	629	finally
    //   48	621	629	finally
    //   50	605	608	java/lang/Throwable
  }
  
  private static String redacted(String paramString) {
    paramString = paramString;
    Regex regex = URL_PATTERN;
    String str = "<url>";
    return regex.replace(paramString, str);
  }
  
  private static String sanitized(String paramString, int paramInt) {
    paramString = paramString;
    Regex regex = new Regex("[\\r\\n\\t]+");
    String str = " ";
    return StringsKt.take(regex.replace(paramString, str), paramInt);
  }
  
  public LocalDesktopCrashReporter() {
    this(null, 1);
  }
  
  private static final CharSequence safeDiagnostic$lambda$3(byte paramByte) {
    String str = "%02x";
    Object[] arrayOfObject;
    (arrayOfObject = new Object[1])[0] = Byte.valueOf(paramByte);
    Intrinsics.checkNotNullExpressionValue(String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length)), "format(...)");
    return String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\n\002\020\b\n\002\b\003\n\002\030\002\n\002\b\003\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\007XT¢\006\002\n\000R\016\020\b\032\0020\007XT¢\006\002\n\000R\016\020\t\032\0020\007XT¢\006\002\n\000R\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\f\020\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter$Companion;", "", "<init>", "()V", "MAX_LOG_BYTES", "", "MAX_OPERATION_CHARACTERS", "", "MAX_FRAME_CHARACTERS", "FINGERPRINT_BYTES", "URL_PATTERN", "Lkotlin/text/Regex;", "getURL_PATTERN", "()Lkotlin/text/Regex;", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\020\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J1\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter$SafeDiagnostic;", "", "operation", "", "category", "frame", "fingerprint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOperation", "()Ljava/lang/String;", "getCategory", "getFrame", "getFingerprint", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
  private static final class SafeDiagnostic {
    private final String operation;
    
    private final String category;
    
    private final String frame;
    
    private final String fingerprint;
    
    public SafeDiagnostic(String param1String1, String param1String2, String param1String3, String param1String4) {
      this.operation = param1String1;
      this.category = param1String2;
      this.frame = param1String3;
      this.fingerprint = param1String4;
    }
    
    public final String getOperation() {
      return this.operation;
    }
    
    public final String getCategory() {
      return this.category;
    }
    
    public final String getFrame() {
      return this.frame;
    }
    
    public final String getFingerprint() {
      return this.fingerprint;
    }
    
    public final String toString() {
      return "SafeDiagnostic(operation=" + this.operation + ", category=" + this.category + ", frame=" + this.frame + ", fingerprint=" + this.fingerprint + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = (i = (i = this.operation.hashCode()) * 31 + this.category.hashCode()) * 31 + this.frame.hashCode()) * 31 + this.fingerprint.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof SafeDiagnostic))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.operation, ((SafeDiagnostic)param1Object).operation) ? false : (!Intrinsics.areEqual(this.category, ((SafeDiagnostic)param1Object).category) ? false : (!Intrinsics.areEqual(this.frame, ((SafeDiagnostic)param1Object).frame) ? false : (!!Intrinsics.areEqual(this.fingerprint, ((SafeDiagnostic)param1Object).fingerprint))));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\diagnostics\LocalDesktopCrashReporter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */