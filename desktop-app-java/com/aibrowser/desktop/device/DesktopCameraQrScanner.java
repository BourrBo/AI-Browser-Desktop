package com.aibrowser.desktop.device;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bytedeco.opencv.opencv_videoio.VideoCapture;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\\\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\030\002\n\000\b\007\030\000 \0342\0020\001:\001\034B\007¢\006\004\b\002\020\003J\020\020\004\032\0020\0052\b\b\002\020\006\032\0020\007J0\020\b\032\004\030\0010\0052\006\020\t\032\0020\n2\006\020\013\032\0020\f2\f\020\r\032\b\022\004\022\0020\0170\0162\006\020\020\032\0020\021H\002J\036\020\022\032\0020\0232\f\020\r\032\b\022\004\022\0020\0170\0162\006\020\024\032\0020\025H\002J\036\020\026\032\0020\0272\006\020\013\032\0020\f2\f\020\r\032\b\022\004\022\0020\0170\016H\002J\016\020\030\032\004\030\0010\025*\0020\031H\002J\f\020\032\032\0020\033*\0020\031H\002Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\002¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopCameraQrScanner;", "", "<init>", "()V", "scan", "", "timeout", "Ljava/time/Duration;", "scanFrames", "camera", "Lorg/bytedeco/opencv/opencv_videoio/VideoCapture;", "canceled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "preview", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljavax/swing/JLabel;", "deadline", "", "updatePreview", "", "image", "Ljava/awt/image/BufferedImage;", "createDialog", "Ljavax/swing/JDialog;", "toBufferedImage", "Lorg/bytedeco/opencv/opencv_core/Mat;", "isSupportedFrame", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopCameraQrScanner {
  private String scan(Duration paramDuration) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'timeout'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: invokestatic isHeadless : ()Z
    //   9: ifne -> 16
    //   12: iconst_1
    //   13: goto -> 17
    //   16: iconst_0
    //   17: ifne -> 35
    //   20: ldc 'Failed requirement.'
    //   22: astore_3
    //   23: new java/lang/IllegalArgumentException
    //   26: dup
    //   27: aload_3
    //   28: invokevirtual toString : ()Ljava/lang/String;
    //   31: invokespecial <init> : (Ljava/lang/String;)V
    //   34: athrow
    //   35: new java/util/concurrent/atomic/AtomicBoolean
    //   38: dup
    //   39: iconst_0
    //   40: invokespecial <init> : (Z)V
    //   43: astore_2
    //   44: new java/util/concurrent/atomic/AtomicReference
    //   47: dup
    //   48: invokespecial <init> : ()V
    //   51: astore_3
    //   52: new java/util/concurrent/atomic/AtomicReference
    //   55: dup
    //   56: invokespecial <init> : ()V
    //   59: dup
    //   60: astore #4
    //   62: aload_0
    //   63: aload_2
    //   64: aload_3
    //   65: <illegal opcode> run : (Ljava/util/concurrent/atomic/AtomicReference;Lcom/aibrowser/desktop/device/DesktopCameraQrScanner;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Runnable;
    //   70: invokestatic invokeAndWait : (Ljava/lang/Runnable;)V
    //   73: new org/bytedeco/opencv/opencv_videoio/VideoCapture
    //   76: dup
    //   77: invokespecial <init> : ()V
    //   80: astore #5
    //   82: aload #5
    //   84: iconst_0
    //   85: sipush #700
    //   88: invokevirtual open : (II)Z
    //   91: ifne -> 103
    //   94: aload #5
    //   96: iconst_0
    //   97: invokevirtual open : (I)Z
    //   100: ifeq -> 107
    //   103: iconst_1
    //   104: goto -> 108
    //   107: iconst_0
    //   108: ifne -> 128
    //   111: ldc 'Windows did not provide access to a camera.'
    //   113: astore #7
    //   115: new java/lang/IllegalStateException
    //   118: dup
    //   119: aload #7
    //   121: invokevirtual toString : ()Ljava/lang/String;
    //   124: invokespecial <init> : (Ljava/lang/String;)V
    //   127: athrow
    //   128: aload #5
    //   130: iconst_3
    //   131: ldc2_w 1280.0
    //   134: invokevirtual set : (ID)Z
    //   137: pop
    //   138: aload #5
    //   140: iconst_4
    //   141: ldc2_w 720.0
    //   144: invokevirtual set : (ID)Z
    //   147: pop
    //   148: invokestatic nanoTime : ()J
    //   151: aload_1
    //   152: invokevirtual toNanos : ()J
    //   155: ladd
    //   156: lstore #6
    //   158: aload_0
    //   159: aload #5
    //   161: aload_2
    //   162: aload_3
    //   163: lload #6
    //   165: invokespecial scanFrames : (Lorg/bytedeco/opencv/opencv_videoio/VideoCapture;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicReference;J)Ljava/lang/String;
    //   168: dup
    //   169: ifnonnull -> 198
    //   172: pop
    //   173: new java/lang/IllegalStateException
    //   176: dup
    //   177: aload_2
    //   178: invokevirtual get : ()Z
    //   181: ifeq -> 189
    //   184: ldc 'Camera scan canceled.'
    //   186: goto -> 191
    //   189: ldc 'No QR code was found before timeout.'
    //   191: invokevirtual toString : ()Ljava/lang/String;
    //   194: invokespecial <init> : (Ljava/lang/String;)V
    //   197: athrow
    //   198: astore_1
    //   199: aload #5
    //   201: invokevirtual release : ()V
    //   204: aload #4
    //   206: <illegal opcode> run : (Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Runnable;
    //   211: invokestatic invokeLater : (Ljava/lang/Runnable;)V
    //   214: aload_1
    //   215: areturn
    //   216: astore #7
    //   218: aload #5
    //   220: invokevirtual release : ()V
    //   223: aload #4
    //   225: <illegal opcode> run : (Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Runnable;
    //   230: invokestatic invokeLater : (Ljava/lang/Runnable;)V
    //   233: aload #7
    //   235: athrow
    // Exception table:
    //   from	to	target	type
    //   82	199	216	finally
  }
  
  private final String scanFrames(VideoCapture paramVideoCapture, AtomicBoolean paramAtomicBoolean, AtomicReference<JLabel> paramAtomicReference, long paramLong) {
    // Byte code:
    //   0: new org/bytedeco/opencv/opencv_core/Mat
    //   3: dup
    //   4: invokespecial <init> : ()V
    //   7: checkcast java/lang/AutoCloseable
    //   10: astore #6
    //   12: aconst_null
    //   13: astore #7
    //   15: aload #6
    //   17: checkcast org/bytedeco/opencv/opencv_core/Mat
    //   20: astore #8
    //   22: new kotlin/jvm/internal/Ref$ObjectRef
    //   25: dup
    //   26: invokespecial <init> : ()V
    //   29: astore #9
    //   31: aload #9
    //   33: getfield element : Ljava/lang/Object;
    //   36: ifnonnull -> 387
    //   39: aload_2
    //   40: invokevirtual get : ()Z
    //   43: ifne -> 387
    //   46: invokestatic nanoTime : ()J
    //   49: lload #4
    //   51: lcmp
    //   52: ifge -> 387
    //   55: aload_1
    //   56: aload #8
    //   58: invokevirtual read : (Lorg/bytedeco/opencv/opencv_core/Mat;)Z
    //   61: ifeq -> 265
    //   64: aload #8
    //   66: invokevirtual empty : ()Z
    //   69: ifne -> 265
    //   72: aload_0
    //   73: aload #8
    //   75: astore #12
    //   77: astore #11
    //   79: aload #12
    //   81: dup
    //   82: astore #10
    //   84: invokevirtual rows : ()I
    //   87: ifle -> 119
    //   90: aload #10
    //   92: invokevirtual cols : ()I
    //   95: ifle -> 119
    //   98: aload #10
    //   100: invokevirtual channels : ()I
    //   103: iconst_3
    //   104: if_icmpne -> 119
    //   107: aload #10
    //   109: invokevirtual isContinuous : ()Z
    //   112: ifeq -> 119
    //   115: iconst_1
    //   116: goto -> 120
    //   119: iconst_0
    //   120: ifne -> 127
    //   123: aconst_null
    //   124: goto -> 266
    //   127: aload #12
    //   129: invokevirtual rows : ()I
    //   132: aload #12
    //   134: invokevirtual cols : ()I
    //   137: invokestatic multiplyExact : (II)I
    //   140: aload #12
    //   142: invokevirtual channels : ()I
    //   145: invokestatic multiplyExact : (II)I
    //   148: istore #10
    //   150: iload #10
    //   152: ifle -> 170
    //   155: iload #10
    //   157: ldc 33554433
    //   159: if_icmpge -> 166
    //   162: iconst_1
    //   163: goto -> 171
    //   166: iconst_0
    //   167: goto -> 171
    //   170: iconst_0
    //   171: ifne -> 178
    //   174: aconst_null
    //   175: goto -> 266
    //   178: iload #10
    //   180: newarray byte
    //   182: astore #10
    //   184: aload #12
    //   186: invokevirtual data : ()Lorg/bytedeco/javacpp/BytePointer;
    //   189: lconst_0
    //   190: invokevirtual position : (J)Lorg/bytedeco/javacpp/BytePointer;
    //   193: aload #10
    //   195: invokevirtual get : ([B)Lorg/bytedeco/javacpp/BytePointer;
    //   198: pop
    //   199: new java/awt/image/BufferedImage
    //   202: dup
    //   203: aload #12
    //   205: invokevirtual cols : ()I
    //   208: aload #12
    //   210: invokevirtual rows : ()I
    //   213: iconst_5
    //   214: invokespecial <init> : (III)V
    //   217: dup
    //   218: astore #11
    //   220: astore #12
    //   222: aload #10
    //   224: aload #12
    //   226: invokevirtual getRaster : ()Ljava/awt/image/WritableRaster;
    //   229: invokevirtual getDataBuffer : ()Ljava/awt/image/DataBuffer;
    //   232: dup
    //   233: ldc 'null cannot be cast to non-null type java.awt.image.DataBufferByte'
    //   235: invokestatic checkNotNull : (Ljava/lang/Object;Ljava/lang/String;)V
    //   238: checkcast java/awt/image/DataBufferByte
    //   241: invokevirtual getData : ()[B
    //   244: dup
    //   245: ldc 'getData(...)'
    //   247: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   250: iconst_0
    //   251: iconst_0
    //   252: iconst_0
    //   253: bipush #14
    //   255: aconst_null
    //   256: invokestatic copyInto$default : ([B[BIIIILjava/lang/Object;)[B
    //   259: pop
    //   260: aload #11
    //   262: goto -> 266
    //   265: aconst_null
    //   266: dup
    //   267: astore #10
    //   269: dup
    //   270: ifnull -> 369
    //   273: astore #10
    //   275: aload_3
    //   276: aload #10
    //   278: astore #12
    //   280: dup
    //   281: astore #11
    //   283: aload #12
    //   285: <illegal opcode> run : (Ljava/util/concurrent/atomic/AtomicReference;Ljava/awt/image/BufferedImage;)Ljava/lang/Runnable;
    //   290: invokestatic invokeLater : (Ljava/lang/Runnable;)V
    //   293: aload #9
    //   295: aload_0
    //   296: astore #11
    //   298: astore #12
    //   300: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   303: pop
    //   304: aload #11
    //   306: checkcast com/aibrowser/desktop/device/DesktopCameraQrScanner
    //   309: pop
    //   310: getstatic com/aibrowser/desktop/device/DesktopQrCodeService.INSTANCE : Lcom/aibrowser/desktop/device/DesktopQrCodeService;
    //   313: pop
    //   314: aload #10
    //   316: invokestatic decode : (Ljava/awt/image/BufferedImage;)Ljava/lang/String;
    //   319: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   322: astore #10
    //   324: goto -> 343
    //   327: astore #10
    //   329: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   332: pop
    //   333: aload #10
    //   335: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   338: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   341: astore #10
    //   343: aload #10
    //   345: aload #12
    //   347: swap
    //   348: dup
    //   349: astore #11
    //   351: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   354: ifeq -> 361
    //   357: aconst_null
    //   358: goto -> 363
    //   361: aload #11
    //   363: putfield element : Ljava/lang/Object;
    //   366: goto -> 370
    //   369: pop
    //   370: aload #9
    //   372: getfield element : Ljava/lang/Object;
    //   375: ifnonnull -> 31
    //   378: ldc2_w 60
    //   381: invokestatic sleep : (J)V
    //   384: goto -> 31
    //   387: aload #9
    //   389: getfield element : Ljava/lang/Object;
    //   392: checkcast java/lang/String
    //   395: astore #8
    //   397: aload #6
    //   399: aconst_null
    //   400: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   403: aload #8
    //   405: areturn
    //   406: dup
    //   407: astore_1
    //   408: astore #7
    //   410: aload_1
    //   411: athrow
    //   412: astore_1
    //   413: aload #6
    //   415: aload #7
    //   417: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   420: aload_1
    //   421: athrow
    // Exception table:
    //   from	to	target	type
    //   15	397	406	java/lang/Throwable
    //   15	397	412	finally
    //   300	324	327	java/lang/Throwable
    //   406	412	412	finally
  }
  
  private static final void scan$lambda$0(AtomicReference<JDialog> paramAtomicReference1, DesktopCameraQrScanner paramDesktopCameraQrScanner, AtomicBoolean paramAtomicBoolean, AtomicReference<JLabel> paramAtomicReference2) {
    AtomicReference<JLabel> atomicReference = paramAtomicReference2;
    AtomicBoolean atomicBoolean = paramAtomicBoolean;
    JLabel jLabel2;
    JLabel jLabel3;
    (jLabel3 = jLabel2 = new JLabel("Point the camera at a QR code", 0)).setPreferredSize(new Dimension(720, 405));
    JLabel jLabel1 = jLabel2;
    atomicReference.set(jLabel1);
    JButton jButton1;
    JButton jButton3;
    (jButton1 = jButton3 = new JButton("Cancel")).addActionListener(atomicBoolean::createDialog$lambda$1$0);
    JButton jButton2 = jButton3;
    JDialog jDialog2;
    JDialog jDialog3;
    (jDialog2 = jDialog3 = new JDialog(null, "Scan QR code", false)).setDefaultCloseOperation(2);
    jDialog2.addWindowListener(new DesktopCameraQrScanner$createDialog$1$1(atomicBoolean));
    jDialog2.setLayout(new BorderLayout(8, 8));
    jDialog2.add(jLabel1, "Center");
    JPanel jPanel1 = new JPanel();
    JPanel jPanel2 = jPanel1;
    JDialog jDialog4 = jDialog2;
    jPanel2.add(jButton2);
    jDialog4.add(jPanel1, "South");
    jDialog2.pack();
    jDialog2.setLocationRelativeTo((Component)null);
    JDialog jDialog1 = jDialog3;
    AtomicReference<JDialog> atomicReference1 = paramAtomicReference1;
    jDialog2.setVisible(true);
    atomicReference1.set(jDialog1);
  }
  
  private static final void scan$lambda$2(AtomicReference<JDialog> paramAtomicReference) {
    if ((JDialog)paramAtomicReference.get() != null) {
      ((JDialog)paramAtomicReference.get()).dispose();
      return;
    } 
    (JDialog)paramAtomicReference.get();
  }
  
  private static final void updatePreview$lambda$0(AtomicReference<JLabel> paramAtomicReference, BufferedImage paramBufferedImage) {
    if ((JLabel)paramAtomicReference.get() != null) {
      ((JLabel)paramAtomicReference.get()).setIcon(new ImageIcon(paramBufferedImage.getScaledInstance(720, 405, 4)));
      return;
    } 
    (JLabel)paramAtomicReference.get();
  }
  
  private static final void createDialog$lambda$1$0(AtomicBoolean paramAtomicBoolean, ActionEvent paramActionEvent) {
    paramAtomicBoolean.set(true);
  }
  
  static {
  
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\n\002\020\006\n\002\b\006\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\007XT¢\006\002\n\000R\016\020\b\032\0020\007XT¢\006\002\n\000R\016\020\t\032\0020\005XT¢\006\002\n\000R\016\020\n\032\0020\005XT¢\006\002\n\000R\016\020\013\032\0020\005XT¢\006\002\n\000R\016\020\f\032\0020\005XT¢\006\002\n\000R\016\020\r\032\0020\016XT¢\006\002\n\000¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopCameraQrScanner$Companion;", "", "<init>", "()V", "DEFAULT_CAMERA", "", "CAPTURE_WIDTH", "", "CAPTURE_HEIGHT", "PREVIEW_WIDTH", "PREVIEW_HEIGHT", "BGR_CHANNELS", "MAX_FRAME_BYTES", "FRAME_DELAY_MILLIS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\027\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026¨\006\006"}, d2 = {"com/aibrowser/desktop/device/DesktopCameraQrScanner$createDialog$1$1", "Ljava/awt/event/WindowAdapter;", "windowClosing", "", "event", "Ljava/awt/event/WindowEvent;", "AI Browser:desktop-app"})
  public static final class DesktopCameraQrScanner$createDialog$1$1 extends WindowAdapter {
    DesktopCameraQrScanner$createDialog$1$1(AtomicBoolean param1AtomicBoolean) {}
    
    public final void windowClosing(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      this.$canceled.set(true);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\DesktopCameraQrScanner.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */