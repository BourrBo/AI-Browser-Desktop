package com.aibrowser.desktop.engine.webview2;

import java.io.OutputStream;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\b\n\000\n\002\020\002\n\002\b\002\n\002\020\022\n\002\b\004\b\002\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\020\020\b\032\0020\t2\006\020\n\032\0020\007H\026J \020\b\032\0020\t2\006\020\013\032\0020\f2\006\020\r\032\0020\0072\006\020\016\032\0020\007H\026J\b\020\017\032\0020\tH\026R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\006\032\0020\007X\016¢\006\002\n\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererInput;", "Ljava/io/OutputStream;", "handle", "Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;)V", "bytesWritten", "", "write", "", "value", "bytes", "", "offset", "length", "close", "AI Browser:desktop-app"})
final class WindowsRendererInput extends OutputStream {
  private final RendererNativeHandle handle;
  
  private int bytesWritten;
  
  public WindowsRendererInput(RendererNativeHandle paramRendererNativeHandle) {
    this.handle = paramRendererNativeHandle;
  }
  
  public final synchronized void write(int paramInt) {
    byte[] arrayOfByte;
    (arrayOfByte = new byte[1])[0] = (byte)paramInt;
    write(arrayOfByte, 0, 1);
  }
  
  public final synchronized void write(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'bytes'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getfield handle : Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;
    //   10: invokevirtual getClosed : ()Z
    //   13: ifne -> 55
    //   16: iload_3
    //   17: iflt -> 35
    //   20: iload_3
    //   21: sipush #4097
    //   24: if_icmpge -> 31
    //   27: iconst_1
    //   28: goto -> 36
    //   31: iconst_0
    //   32: goto -> 36
    //   35: iconst_0
    //   36: ifeq -> 55
    //   39: aload_0
    //   40: getfield bytesWritten : I
    //   43: sipush #4096
    //   46: iload_3
    //   47: isub
    //   48: if_icmpgt -> 55
    //   51: iconst_1
    //   52: goto -> 56
    //   55: iconst_0
    //   56: ifne -> 69
    //   59: new java/lang/IllegalStateException
    //   62: dup
    //   63: ldc 'Check failed.'
    //   65: invokespecial <init> : (Ljava/lang/String;)V
    //   68: athrow
    //   69: aload_1
    //   70: iload_2
    //   71: dup
    //   72: iload_3
    //   73: iadd
    //   74: invokestatic copyOfRange : ([BII)[B
    //   77: astore_1
    //   78: new com/sun/jna/ptr/IntByReference
    //   81: dup
    //   82: invokespecial <init> : ()V
    //   85: astore_2
    //   86: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   89: aload_0
    //   90: getfield handle : Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;
    //   93: invokevirtual getValue : ()Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   96: aload_1
    //   97: dup
    //   98: arraylength
    //   99: aload_2
    //   100: aconst_null
    //   101: invokeinterface WriteFile : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;[BILcom/sun/jna/ptr/IntByReference;Lcom/sun/jna/platform/win32/WinBase$OVERLAPPED;)Z
    //   106: ifne -> 119
    //   109: new java/lang/IllegalStateException
    //   112: dup
    //   113: ldc 'Check failed.'
    //   115: invokespecial <init> : (Ljava/lang/String;)V
    //   118: athrow
    //   119: aload_2
    //   120: invokevirtual getValue : ()I
    //   123: aload_1
    //   124: arraylength
    //   125: if_icmpne -> 132
    //   128: iconst_1
    //   129: goto -> 133
    //   132: iconst_0
    //   133: ifne -> 146
    //   136: new java/lang/IllegalStateException
    //   139: dup
    //   140: ldc 'Check failed.'
    //   142: invokespecial <init> : (Ljava/lang/String;)V
    //   145: athrow
    //   146: aload_0
    //   147: dup
    //   148: getfield bytesWritten : I
    //   151: aload_1
    //   152: arraylength
    //   153: iadd
    //   154: putfield bytesWritten : I
    //   157: aload_1
    //   158: iconst_0
    //   159: iconst_0
    //   160: iconst_0
    //   161: bipush #6
    //   163: aconst_null
    //   164: invokestatic fill$default : ([BBIIILjava/lang/Object;)V
    //   167: return
    //   168: astore_2
    //   169: aload_1
    //   170: iconst_0
    //   171: iconst_0
    //   172: iconst_0
    //   173: bipush #6
    //   175: aconst_null
    //   176: invokestatic fill$default : ([BBIIILjava/lang/Object;)V
    //   179: aload_2
    //   180: athrow
    // Exception table:
    //   from	to	target	type
    //   78	157	168	finally
  }
  
  public final void close() {
    this.handle.close();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererInput.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */