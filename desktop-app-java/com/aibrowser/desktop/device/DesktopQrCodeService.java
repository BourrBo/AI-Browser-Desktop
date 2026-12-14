package com.aibrowser.desktop.device;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\004\n\002\030\002\n\000\n\002\020\b\n\002\b\002\n\002\020\t\n\002\b\002\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\005J\016\020\t\032\0020\0072\006\020\n\032\0020\005J\016\020\t\032\0020\0072\006\020\013\032\0020\fR\016\020\r\032\0020\016XT¢\006\002\n\000R\016\020\017\032\0020\016XT¢\006\002\n\000R\016\020\020\032\0020\021XT¢\006\002\n\000R\016\020\022\032\0020\016XT¢\006\002\n\000Ê\001\f\b\024\022\b\b\025\022\004\b\003\020\002¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopQrCodeService;", "", "<init>", "()V", "generate", "Ljava/nio/file/Path;", "value", "", "output", "decode", "input", "image", "Ljava/awt/image/BufferedImage;", "QR_SIZE", "", "MAX_QR_CHARACTERS", "MAX_IMAGE_BYTES", "", "MAX_IMAGE_DIMENSION", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopQrCodeService {
  public static final DesktopQrCodeService INSTANCE = new DesktopQrCodeService();
  
  public static Path generate(String paramString, Path paramPath) {
    Intrinsics.checkNotNullParameter(paramString, "value");
    Intrinsics.checkNotNullParameter(paramPath, "output");
    if (!(((!StringsKt.isBlank(paramString)) && paramString.length() <= 4096) ? 1 : 0)) {
      paramString = "Failed requirement.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    Files.createDirectories(paramPath.toAbsolutePath().getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    char c = 'Ѐ';
    c = 'Ѐ';
    BarcodeFormat barcodeFormat = BarcodeFormat.QR_CODE;
    String str = paramString;
    MultiFormatWriter multiFormatWriter;
    BitMatrix bitMatrix;
    MatrixToImageWriter.writeToPath(bitMatrix = (multiFormatWriter = new MultiFormatWriter()).encode(str, barcodeFormat, 1024, 1024, null), "PNG", paramPath);
    return paramPath;
  }
  
  public final String decode(Path paramPath) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'input'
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
    //   29: ldc2_w 41943041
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
    //   71: aload_1
    //   72: invokeinterface toFile : ()Ljava/io/File;
    //   77: invokestatic read : (Ljava/io/File;)Ljava/awt/image/BufferedImage;
    //   80: dup
    //   81: ifnonnull -> 100
    //   84: pop
    //   85: ldc 'The selected file is not a supported image.'
    //   87: astore_1
    //   88: new java/lang/IllegalArgumentException
    //   91: dup
    //   92: aload_1
    //   93: invokevirtual toString : ()Ljava/lang/String;
    //   96: invokespecial <init> : (Ljava/lang/String;)V
    //   99: athrow
    //   100: dup
    //   101: astore_2
    //   102: invokestatic decode : (Ljava/awt/image/BufferedImage;)Ljava/lang/String;
    //   105: areturn
  }
  
  public static String decode(BufferedImage paramBufferedImage) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'image'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: invokevirtual getWidth : ()I
    //   10: istore_1
    //   11: iload_1
    //   12: ifle -> 30
    //   15: iload_1
    //   16: sipush #8193
    //   19: if_icmpge -> 26
    //   22: iconst_1
    //   23: goto -> 31
    //   26: iconst_0
    //   27: goto -> 31
    //   30: iconst_0
    //   31: ifeq -> 66
    //   34: aload_0
    //   35: invokevirtual getHeight : ()I
    //   38: istore_1
    //   39: iload_1
    //   40: ifle -> 58
    //   43: iload_1
    //   44: sipush #8193
    //   47: if_icmpge -> 54
    //   50: iconst_1
    //   51: goto -> 59
    //   54: iconst_0
    //   55: goto -> 59
    //   58: iconst_0
    //   59: ifeq -> 66
    //   62: iconst_1
    //   63: goto -> 67
    //   66: iconst_0
    //   67: ifne -> 85
    //   70: ldc 'Failed requirement.'
    //   72: astore_0
    //   73: new java/lang/IllegalArgumentException
    //   76: dup
    //   77: aload_0
    //   78: invokevirtual toString : ()Ljava/lang/String;
    //   81: invokespecial <init> : (Ljava/lang/String;)V
    //   84: athrow
    //   85: new com/google/zxing/BinaryBitmap
    //   88: dup
    //   89: new com/google/zxing/common/HybridBinarizer
    //   92: dup
    //   93: new com/google/zxing/client/j2se/BufferedImageLuminanceSource
    //   96: dup
    //   97: aload_0
    //   98: invokespecial <init> : (Ljava/awt/image/BufferedImage;)V
    //   101: checkcast com/google/zxing/LuminanceSource
    //   104: invokespecial <init> : (Lcom/google/zxing/LuminanceSource;)V
    //   107: checkcast com/google/zxing/Binarizer
    //   110: invokespecial <init> : (Lcom/google/zxing/Binarizer;)V
    //   113: astore_1
    //   114: new com/google/zxing/MultiFormatReader
    //   117: dup
    //   118: invokespecial <init> : ()V
    //   121: aload_1
    //   122: invokevirtual decode : (Lcom/google/zxing/BinaryBitmap;)Lcom/google/zxing/Result;
    //   125: invokevirtual getText : ()Ljava/lang/String;
    //   128: dup
    //   129: ldc 'getText(...)'
    //   131: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   134: sipush #4096
    //   137: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   140: areturn
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\DesktopQrCodeService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */