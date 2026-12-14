package com.aibrowser.desktop.device;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\007\030\000 \0132\0020\001:\001\013B\007¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\b\020\b\032\0020\007H\002J\020\020\t\032\0020\0052\006\020\n\032\0020\007H\002Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopOcrService;", "", "<init>", "()V", "recognize", "", "image", "Ljava/nio/file/Path;", "installLanguageData", "sha256", "path", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopOcrService {
  public final String recognize(Path paramPath) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'image'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: iconst_0
    //   8: anewarray java/nio/file/LinkOption
    //   11: invokestatic isRegularFile : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   14: ifeq -> 52
    //   17: aload_1
    //   18: invokestatic size : (Ljava/nio/file/Path;)J
    //   21: lstore_2
    //   22: lconst_1
    //   23: lload_2
    //   24: lcmp
    //   25: ifgt -> 44
    //   28: lload_2
    //   29: ldc2_w 52428801
    //   32: lcmp
    //   33: ifge -> 40
    //   36: iconst_1
    //   37: goto -> 45
    //   40: iconst_0
    //   41: goto -> 45
    //   44: iconst_0
    //   45: ifeq -> 52
    //   48: iconst_1
    //   49: goto -> 53
    //   52: iconst_0
    //   53: ifne -> 71
    //   56: ldc 'Failed requirement.'
    //   58: astore_3
    //   59: new java/lang/IllegalArgumentException
    //   62: dup
    //   63: aload_3
    //   64: invokevirtual toString : ()Ljava/lang/String;
    //   67: invokespecial <init> : (Ljava/lang/String;)V
    //   70: athrow
    //   71: aload_0
    //   72: invokespecial installLanguageData : ()Ljava/nio/file/Path;
    //   75: astore_2
    //   76: aload_1
    //   77: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   82: invokevirtual toString : ()Ljava/lang/String;
    //   85: invokestatic pixRead : (Ljava/lang/String;)Lorg/bytedeco/leptonica/PIX;
    //   88: dup
    //   89: ifnonnull -> 108
    //   92: pop
    //   93: ldc 'The image could not be decoded.'
    //   95: astore_2
    //   96: new java/lang/IllegalArgumentException
    //   99: dup
    //   100: aload_2
    //   101: invokevirtual toString : ()Ljava/lang/String;
    //   104: invokespecial <init> : (Ljava/lang/String;)V
    //   107: athrow
    //   108: astore_3
    //   109: new org/bytedeco/tesseract/TessBaseAPI
    //   112: dup
    //   113: invokespecial <init> : ()V
    //   116: astore_1
    //   117: aload_1
    //   118: aload_2
    //   119: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   124: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   129: invokevirtual toString : ()Ljava/lang/String;
    //   132: ldc 'eng'
    //   134: invokevirtual Init : (Ljava/lang/String;Ljava/lang/String;)I
    //   137: ifne -> 144
    //   140: iconst_1
    //   141: goto -> 145
    //   144: iconst_0
    //   145: ifne -> 165
    //   148: ldc 'The offline OCR engine could not initialize.'
    //   150: astore #4
    //   152: new java/lang/IllegalStateException
    //   155: dup
    //   156: aload #4
    //   158: invokevirtual toString : ()Ljava/lang/String;
    //   161: invokespecial <init> : (Ljava/lang/String;)V
    //   164: athrow
    //   165: aload_1
    //   166: aload_3
    //   167: invokevirtual SetImage : (Lorg/bytedeco/leptonica/PIX;)V
    //   170: aload_1
    //   171: invokevirtual GetUTF8Text : ()Lorg/bytedeco/javacpp/BytePointer;
    //   174: dup
    //   175: ifnonnull -> 196
    //   178: pop
    //   179: ldc 'OCR did not return text.'
    //   181: astore #4
    //   183: new java/lang/IllegalArgumentException
    //   186: dup
    //   187: aload #4
    //   189: invokevirtual toString : ()Ljava/lang/String;
    //   192: invokespecial <init> : (Ljava/lang/String;)V
    //   195: athrow
    //   196: astore_2
    //   197: aload_2
    //   198: astore #4
    //   200: new java/lang/String
    //   203: dup
    //   204: aload #4
    //   206: invokevirtual getStringBytes : ()[B
    //   209: invokespecial <init> : ([B)V
    //   212: checkcast java/lang/CharSequence
    //   215: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   218: invokevirtual toString : ()Ljava/lang/String;
    //   221: ldc 250000
    //   223: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   226: astore #4
    //   228: aload_2
    //   229: invokevirtual deallocate : ()V
    //   232: goto -> 244
    //   235: astore #4
    //   237: aload_2
    //   238: invokevirtual deallocate : ()V
    //   241: aload #4
    //   243: athrow
    //   244: aload_1
    //   245: invokevirtual End : ()V
    //   248: aload_1
    //   249: invokevirtual deallocate : ()V
    //   252: aload_3
    //   253: invokevirtual deallocate : ()V
    //   256: aload #4
    //   258: areturn
    //   259: astore #4
    //   261: aload_1
    //   262: invokevirtual End : ()V
    //   265: aload_1
    //   266: invokevirtual deallocate : ()V
    //   269: aload_3
    //   270: invokevirtual deallocate : ()V
    //   273: aload #4
    //   275: athrow
    // Exception table:
    //   from	to	target	type
    //   117	244	259	finally
    //   197	228	235	finally
  }
  
  private final Path installLanguageData() {
    // Byte code:
    //   0: getstatic com/aibrowser/desktop/storage/DesktopDirectories.INSTANCE : Lcom/aibrowser/desktop/storage/DesktopDirectories;
    //   3: invokevirtual ocrData : ()Ljava/nio/file/Path;
    //   6: ldc 'tessdata'
    //   8: invokeinterface resolve : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   13: ldc 'eng.traineddata'
    //   15: invokeinterface resolve : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   20: dup
    //   21: astore_1
    //   22: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   27: iconst_0
    //   28: anewarray java/nio/file/attribute/FileAttribute
    //   31: invokestatic createDirectories : (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    //   34: pop
    //   35: aload_1
    //   36: iconst_0
    //   37: anewarray java/nio/file/LinkOption
    //   40: invokestatic isRegularFile : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   43: ifeq -> 75
    //   46: aload_1
    //   47: invokestatic size : (Ljava/nio/file/Path;)J
    //   50: ldc2_w 4113088
    //   53: lcmp
    //   54: ifne -> 75
    //   57: aload_1
    //   58: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   61: aload_1
    //   62: invokestatic sha256 : (Ljava/nio/file/Path;)Ljava/lang/String;
    //   65: ldc '7D4322BD2A7749724879683FC3912CB542F19906C83BCC1A52132556427170B2'
    //   67: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   70: ifeq -> 75
    //   73: aload_1
    //   74: areturn
    //   75: aload_1
    //   76: ldc 'eng.traineddata.part'
    //   78: invokeinterface resolveSibling : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   83: dup
    //   84: astore_2
    //   85: invokestatic deleteIfExists : (Ljava/nio/file/Path;)Z
    //   88: pop
    //   89: aload_0
    //   90: invokevirtual getClass : ()Ljava/lang/Class;
    //   93: ldc '/tessdata/eng.traineddata'
    //   95: invokevirtual getResourceAsStream : (Ljava/lang/String;)Ljava/io/InputStream;
    //   98: dup
    //   99: ifnonnull -> 120
    //   102: pop
    //   103: ldc 'The bundled OCR language data is missing.'
    //   105: astore #4
    //   107: new java/lang/IllegalArgumentException
    //   110: dup
    //   111: aload #4
    //   113: invokevirtual toString : ()Ljava/lang/String;
    //   116: invokespecial <init> : (Ljava/lang/String;)V
    //   119: athrow
    //   120: dup
    //   121: astore_3
    //   122: checkcast java/io/Closeable
    //   125: astore_3
    //   126: aconst_null
    //   127: astore #4
    //   129: aload_3
    //   130: checkcast java/io/InputStream
    //   133: dup
    //   134: astore #5
    //   136: aload_2
    //   137: iconst_1
    //   138: anewarray java/nio/file/CopyOption
    //   141: dup
    //   142: astore #5
    //   144: iconst_0
    //   145: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING : Ljava/nio/file/StandardCopyOption;
    //   148: aastore
    //   149: aload #5
    //   151: invokestatic copy : (Ljava/io/InputStream;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)J
    //   154: pop2
    //   155: aload_3
    //   156: aconst_null
    //   157: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   160: goto -> 178
    //   163: dup
    //   164: astore_1
    //   165: astore #4
    //   167: aload_1
    //   168: athrow
    //   169: astore_1
    //   170: aload_3
    //   171: aload #4
    //   173: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   176: aload_1
    //   177: athrow
    //   178: aload_2
    //   179: invokestatic size : (Ljava/nio/file/Path;)J
    //   182: ldc2_w 4113088
    //   185: lcmp
    //   186: ifne -> 209
    //   189: aload_2
    //   190: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   193: aload_2
    //   194: invokestatic sha256 : (Ljava/nio/file/Path;)Ljava/lang/String;
    //   197: ldc '7D4322BD2A7749724879683FC3912CB542F19906C83BCC1A52132556427170B2'
    //   199: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   202: ifeq -> 209
    //   205: iconst_1
    //   206: goto -> 210
    //   209: iconst_0
    //   210: ifne -> 230
    //   213: ldc 'Bundled OCR language-data verification failed.'
    //   215: astore #4
    //   217: new java/lang/IllegalArgumentException
    //   220: dup
    //   221: aload #4
    //   223: invokevirtual toString : ()Ljava/lang/String;
    //   226: invokespecial <init> : (Ljava/lang/String;)V
    //   229: athrow
    //   230: aload_2
    //   231: aload_1
    //   232: iconst_2
    //   233: anewarray java/nio/file/CopyOption
    //   236: dup
    //   237: astore_3
    //   238: iconst_0
    //   239: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING : Ljava/nio/file/StandardCopyOption;
    //   242: aastore
    //   243: aload_3
    //   244: iconst_1
    //   245: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE : Ljava/nio/file/StandardCopyOption;
    //   248: aastore
    //   249: aload_3
    //   250: invokestatic move : (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    //   253: pop
    //   254: aload_1
    //   255: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   258: aload_1
    //   259: areturn
    // Exception table:
    //   from	to	target	type
    //   129	155	163	java/lang/Throwable
    //   129	155	169	finally
    //   163	169	169	finally
  }
  
  private static String sha256(Path paramPath) {
    null = MessageDigest.getInstance("SHA-256");
    InputStream inputStream = Files.newInputStream(paramPath, new java.nio.file.OpenOption[0]);
    MessageDigest messageDigest = null;
    try {
      InputStream inputStream1 = inputStream;
      inputStream1 = new DigestInputStream(new BufferedInputStream(inputStream1), null);
      MessageDigest messageDigest1 = null;
      try {
        Intrinsics.checkNotNullExpressionValue(OutputStream.nullOutputStream(), "nullOutputStream(...)");
        DigestInputStream digestInputStream;
        ByteStreamsKt.copyTo$default(digestInputStream = (DigestInputStream)inputStream1, OutputStream.nullOutputStream(), 0, 2, null);
      } catch (Throwable throwable) {
        messageDigest1 = null = null;
        throw null;
      } finally {
        CloseableKt.closeFinally(inputStream1, (Throwable)messageDigest1);
      } 
    } catch (Throwable throwable) {
      messageDigest = null = null;
      throw null;
    } finally {
      CloseableKt.closeFinally(inputStream, (Throwable)messageDigest);
    } 
    Intrinsics.checkNotNullExpressionValue(SYNTHETIC_LOCAL_VARIABLE_1.digest(), "digest(...)");
    return ArraysKt.joinToString$default(SYNTHETIC_LOCAL_VARIABLE_1.digest(), "", null, null, 0, null, DesktopOcrService::sha256$lambda$1, 30, null);
  }
  
  private static final CharSequence sha256$lambda$1(byte paramByte) {
    String str = "%02X";
    Object[] arrayOfObject;
    (arrayOfObject = new Object[1])[0] = Byte.valueOf(paramByte);
    Intrinsics.checkNotNullExpressionValue(String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length)), "format(...)");
    return String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length));
  }
  
  static {
  
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\020\t\n\002\b\003\n\002\020\b\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\bXT¢\006\002\n\000R\016\020\t\032\0020\005XT¢\006\002\n\000R\016\020\n\032\0020\bXT¢\006\002\n\000R\016\020\013\032\0020\fXT¢\006\002\n\000¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopOcrService$Companion;", "", "<init>", "()V", "LANGUAGE", "", "DATA_FILE_NAME", "DATA_SIZE_BYTES", "", "DATA_SHA256", "MAX_IMAGE_BYTES", "MAX_OUTPUT_CHARACTERS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\DesktopOcrService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */