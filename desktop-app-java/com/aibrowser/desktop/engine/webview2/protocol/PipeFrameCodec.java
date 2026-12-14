package com.aibrowser.desktop.engine.webview2.protocol;

import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\004\n\002\020\022\n\000\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J \020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\b\b\002\020\n\032\0020\013J\030\020\f\032\0020\t2\006\020\r\032\0020\0162\b\b\002\020\n\032\0020\013J\030\020\017\032\0020\0052\006\020\020\032\0020\0132\006\020\n\032\0020\013H\002J\024\020\021\032\0020\005*\0020\0162\006\020\022\032\0020\023H\002Ê\001\f\b\025\022\b\b\026\022\004\b\003\020\002¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/PipeFrameCodec;", "", "<init>", "()V", "write", "", "output", "Ljava/io/OutputStream;", "value", "", "limit", "", "read", "input", "Ljava/io/InputStream;", "requireLength", "length", "readExactly", "destination", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PipeFrameCodec {
  public static final PipeFrameCodec INSTANCE = new PipeFrameCodec();
  
  public final void write(OutputStream paramOutputStream, String paramString, int paramInt) {
    Intrinsics.checkNotNullParameter(paramOutputStream, "output");
    Intrinsics.checkNotNullParameter(paramString, "value");
    Intrinsics.checkNotNullExpressionValue(paramString.getBytes(Charsets.UTF_8), "getBytes(...)");
    byte[] arrayOfByte1;
    requireLength((arrayOfByte1 = paramString.getBytes(Charsets.UTF_8)).length, 1048576);
    byte[] arrayOfByte2 = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(arrayOfByte1.length).array();
    paramOutputStream.write(arrayOfByte2);
    paramOutputStream.write(arrayOfByte1);
  }
  
  public final String read(InputStream paramInputStream, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'input'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: iconst_4
    //   7: newarray byte
    //   9: astore_3
    //   10: aload_1
    //   11: aload_3
    //   12: invokestatic readExactly : (Ljava/io/InputStream;[B)V
    //   15: aload_3
    //   16: invokestatic wrap : ([B)Ljava/nio/ByteBuffer;
    //   19: getstatic java/nio/ByteOrder.LITTLE_ENDIAN : Ljava/nio/ByteOrder;
    //   22: invokevirtual order : (Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;
    //   25: invokevirtual getInt : ()I
    //   28: dup
    //   29: istore_3
    //   30: iload_2
    //   31: invokestatic requireLength : (II)V
    //   34: iload_3
    //   35: newarray byte
    //   37: astore_2
    //   38: aload_1
    //   39: aload_2
    //   40: invokestatic readExactly : (Ljava/io/InputStream;[B)V
    //   43: aload_0
    //   44: astore_1
    //   45: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   48: pop
    //   49: aload_1
    //   50: checkcast com/aibrowser/desktop/engine/webview2/protocol/PipeFrameCodec
    //   53: pop
    //   54: getstatic kotlin/text/Charsets.UTF_8 : Ljava/nio/charset/Charset;
    //   57: invokevirtual newDecoder : ()Ljava/nio/charset/CharsetDecoder;
    //   60: getstatic java/nio/charset/CodingErrorAction.REPORT : Ljava/nio/charset/CodingErrorAction;
    //   63: invokevirtual onMalformedInput : (Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;
    //   66: getstatic java/nio/charset/CodingErrorAction.REPORT : Ljava/nio/charset/CodingErrorAction;
    //   69: invokevirtual onUnmappableCharacter : (Ljava/nio/charset/CodingErrorAction;)Ljava/nio/charset/CharsetDecoder;
    //   72: aload_2
    //   73: invokestatic wrap : ([B)Ljava/nio/ByteBuffer;
    //   76: invokevirtual decode : (Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;
    //   79: invokevirtual toString : ()Ljava/lang/String;
    //   82: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   85: astore_1
    //   86: goto -> 102
    //   89: astore_1
    //   90: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   93: pop
    //   94: aload_1
    //   95: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   98: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   101: astore_1
    //   102: aload_1
    //   103: dup
    //   104: astore_1
    //   105: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   108: ifnonnull -> 115
    //   111: aload_1
    //   112: goto -> 127
    //   115: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   118: dup
    //   119: ldc 'Frame payload is not valid UTF-8'
    //   121: aconst_null
    //   122: iconst_2
    //   123: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   126: athrow
    //   127: dup
    //   128: ldc 'getOrElse(...)'
    //   130: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   133: checkcast java/lang/String
    //   136: areturn
    // Exception table:
    //   from	to	target	type
    //   45	86	89	java/lang/Throwable
  }
  
  private static void requireLength(int paramInt1, int paramInt2) {
    if (paramInt2 > 0)
      if ((paramInt1 > 0) ? ((paramInt1 <= paramInt2)) : false)
        return;  
    throw new ProtocolViolation("Frame length " + paramInt1 + " is outside the allowed range 1.." + paramInt2, null, 2);
  }
  
  private static void readExactly(InputStream paramInputStream, byte[] paramArrayOfbyte) {
    int i = 0;
    while (i < paramArrayOfbyte.length) {
      int j;
      if ((j = paramInputStream.read(paramArrayOfbyte, i, paramArrayOfbyte.length - i)) < 0)
        throw new EOFException("Renderer frame ended before its declared length"); 
      if (j != 0)
        i += j; 
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\protocol\PipeFrameCodec.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */