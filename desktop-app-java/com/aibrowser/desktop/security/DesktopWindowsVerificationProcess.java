package com.aibrowser.desktop.security;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\0002\0020\001BC\022\024\b\002\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003\022\016\b\002\020\006\032\b\022\004\022\0020\b0\007\022\024\020\t\032\020\022\004\022\0020\n\022\006\022\004\030\0010\0130\003¢\006\004\b\f\020\rJ(\020\016\032\0060\017j\002`\0202\006\020\021\032\0020\n2\022\020\022\032\016\022\004\022\0020\023\022\004\022\0020\0050\003H\026J(\020\024\032\0020\0232\006\020\021\032\0020\n2\006\020\025\032\0020\0262\016\020\027\032\n\022\006\022\004\030\0010\0130\030H\002J\020\020\031\032\0020\0232\006\020\027\032\0020\013H\002J\030\020\032\032\0020\0052\016\020\027\032\n\022\006\022\004\030\0010\0130\030H\002R\032\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003X\004¢\006\002\n\000R\024\020\006\032\b\022\004\022\0020\b0\007X\004¢\006\002\n\000R\034\020\t\032\020\022\004\022\0020\n\022\006\022\004\030\0010\0130\003X\004¢\006\002\n\000Ê\001\f\b\034\022\b\b\035\022\004\b\003\020\002¨\006\033"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsVerificationProcess;", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;", "startWorker", "Lkotlin/Function1;", "Ljava/lang/Thread;", "", "canLaunch", "Lkotlin/Function0;", "", "launch", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "Ljava/lang/Process;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "start", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "purpose", "complete", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "verify", "canceled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "process", "Ljava/util/concurrent/atomic/AtomicReference;", "readResult", "releaseProcess", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWindowsVerificationProcess implements DesktopWindowsVerificationHelper {
  private final Function1<Thread, Unit> startWorker;
  
  private final Function0<Boolean> canLaunch;
  
  private final Function1<DesktopWindowsVerificationPurpose, Process> launch;
  
  private DesktopWindowsVerificationProcess(Function1<? super Thread, Unit> paramFunction1, Function0<Boolean> paramFunction0, Function1<? super DesktopWindowsVerificationPurpose, ? extends Process> paramFunction11) {
    this.startWorker = (Function1)paramFunction1;
    this.canLaunch = paramFunction0;
    this.launch = (Function1)paramFunction11;
  }
  
  public final AutoCloseable start(DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, Function1<? super WindowsVerificationResult, Unit> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'purpose'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'complete'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: new java/util/concurrent/atomic/AtomicBoolean
    //   15: dup
    //   16: iconst_0
    //   17: invokespecial <init> : (Z)V
    //   20: astore_3
    //   21: new java/util/concurrent/atomic/AtomicReference
    //   24: dup
    //   25: invokespecial <init> : ()V
    //   28: astore #4
    //   30: new java/lang/Thread
    //   33: dup
    //   34: aload_0
    //   35: aload_1
    //   36: aload_3
    //   37: aload #4
    //   39: aload_2
    //   40: <illegal opcode> run : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationProcess;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;)Ljava/lang/Runnable;
    //   45: ldc 'AI-Browser-verification'
    //   47: invokespecial <init> : (Ljava/lang/Runnable;Ljava/lang/String;)V
    //   50: dup
    //   51: astore_1
    //   52: dup
    //   53: astore_2
    //   54: iconst_1
    //   55: invokevirtual setDaemon : (Z)V
    //   58: aload_1
    //   59: astore_1
    //   60: aload_0
    //   61: getfield startWorker : Lkotlin/jvm/functions/Function1;
    //   64: aload_1
    //   65: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   70: pop
    //   71: aload_3
    //   72: aload_0
    //   73: aload #4
    //   75: aload_1
    //   76: <illegal opcode> close : (Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationProcess;Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Thread;)Ljava/lang/AutoCloseable;
    //   81: areturn
  }
  
  private final WindowsVerificationResult verify(DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, AtomicBoolean paramAtomicBoolean, AtomicReference<Process> paramAtomicReference) {
    WindowsVerificationResult windowsVerificationResult = WindowsVerificationResult.FAILED;
    try {
      if (!paramAtomicBoolean.get()) {
        Process process = ((Boolean)this.canLaunch.invoke()).booleanValue() ? (Process)this.launch.invoke(paramDesktopWindowsVerificationPurpose) : null;
        paramAtomicReference.set(process);
        windowsVerificationResult = (process == null) ? WindowsVerificationResult.UNAVAILABLE : (paramAtomicBoolean.get() ? windowsVerificationResult : readResult(process));
      } 
    } catch (InterruptedException interruptedException) {
      Thread.currentThread().interrupt();
    } catch (Exception exception) {
    
    } finally {
      releaseProcess(paramAtomicReference);
    } 
    return windowsVerificationResult;
  }
  
  private static WindowsVerificationResult readResult(Process paramProcess) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual getOutputStream : ()Ljava/io/OutputStream;
    //   4: invokevirtual close : ()V
    //   7: aload_0
    //   8: ldc2_w 60000
    //   11: getstatic java/util/concurrent/TimeUnit.MILLISECONDS : Ljava/util/concurrent/TimeUnit;
    //   14: invokevirtual waitFor : (JLjava/util/concurrent/TimeUnit;)Z
    //   17: ifeq -> 27
    //   20: aload_0
    //   21: invokevirtual exitValue : ()I
    //   24: ifeq -> 31
    //   27: getstatic com/aibrowser/desktop/security/WindowsVerificationResult.FAILED : Lcom/aibrowser/desktop/security/WindowsVerificationResult;
    //   30: areturn
    //   31: aload_0
    //   32: invokevirtual getInputStream : ()Ljava/io/InputStream;
    //   35: sipush #4097
    //   38: invokevirtual readNBytes : (I)[B
    //   41: astore_0
    //   42: aload_0
    //   43: arraylength
    //   44: sipush #4096
    //   47: if_icmpgt -> 121
    //   50: aload_0
    //   51: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   54: aload_0
    //   55: astore_1
    //   56: iconst_0
    //   57: istore_2
    //   58: aload_1
    //   59: arraylength
    //   60: istore_3
    //   61: iload_2
    //   62: iload_3
    //   63: if_icmpge -> 96
    //   66: aload_1
    //   67: iload_2
    //   68: baload
    //   69: dup
    //   70: istore #4
    //   72: dup
    //   73: istore #4
    //   75: iflt -> 82
    //   78: iconst_1
    //   79: goto -> 83
    //   82: iconst_0
    //   83: ifne -> 90
    //   86: iconst_0
    //   87: goto -> 97
    //   90: iinc #2, 1
    //   93: goto -> 61
    //   96: iconst_1
    //   97: ifeq -> 121
    //   100: getstatic com/aibrowser/desktop/security/WindowsUserVerification.Companion : Lcom/aibrowser/desktop/security/WindowsUserVerification$Companion;
    //   103: pop
    //   104: new java/lang/String
    //   107: dup
    //   108: aload_0
    //   109: getstatic kotlin/text/Charsets.US_ASCII : Ljava/nio/charset/Charset;
    //   112: invokespecial <init> : ([BLjava/nio/charset/Charset;)V
    //   115: invokestatic parseResult$AI_Browser_desktop_app : (Ljava/lang/String;)Lcom/aibrowser/desktop/security/WindowsVerificationResult;
    //   118: goto -> 124
    //   121: getstatic com/aibrowser/desktop/security/WindowsVerificationResult.FAILED : Lcom/aibrowser/desktop/security/WindowsVerificationResult;
    //   124: astore_1
    //   125: aload_0
    //   126: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   129: aload_0
    //   130: iconst_0
    //   131: iconst_0
    //   132: iconst_0
    //   133: bipush #6
    //   135: aconst_null
    //   136: invokestatic fill$default : ([BBIIILjava/lang/Object;)V
    //   139: goto -> 159
    //   142: astore_1
    //   143: aload_0
    //   144: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   147: aload_0
    //   148: iconst_0
    //   149: iconst_0
    //   150: iconst_0
    //   151: bipush #6
    //   153: aconst_null
    //   154: invokestatic fill$default : ([BBIIILjava/lang/Object;)V
    //   157: aload_1
    //   158: athrow
    //   159: aload_1
    //   160: areturn
    // Exception table:
    //   from	to	target	type
    //   42	125	142	finally
  }
  
  private static void releaseProcess(AtomicReference<Process> paramAtomicReference) {
    Process process;
    if ((Process)paramAtomicReference.getAndSet(null) == null) {
      (Process)paramAtomicReference.getAndSet(null);
      return;
    } 
    try {
      process.destroyForcibly();
    } catch (Exception exception) {}
    try {
      process.getOutputStream().close();
    } catch (Exception exception) {}
    try {
      process.getInputStream().close();
    } catch (Exception exception) {}
    try {
      process.getErrorStream().close();
      return;
    } catch (Exception exception) {
      return;
    } 
  }
  
  private static final Unit _init_$lambda$0(Thread paramThread) {
    Intrinsics.checkNotNullParameter(paramThread, "it");
    paramThread.start();
    return Unit.INSTANCE;
  }
  
  private static final void start$lambda$0(DesktopWindowsVerificationProcess paramDesktopWindowsVerificationProcess, DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, AtomicBoolean paramAtomicBoolean, AtomicReference<Process> paramAtomicReference, Function1 paramFunction1) {
    WindowsVerificationResult windowsVerificationResult = paramDesktopWindowsVerificationProcess.verify(paramDesktopWindowsVerificationPurpose, paramAtomicBoolean, paramAtomicReference);
    if (!paramAtomicBoolean.get())
      paramFunction1.invoke(windowsVerificationResult); 
  }
  
  private static final void start$lambda$2(AtomicBoolean paramAtomicBoolean, DesktopWindowsVerificationProcess paramDesktopWindowsVerificationProcess, AtomicReference<Process> paramAtomicReference, Thread paramThread) {
    if (paramAtomicBoolean.compareAndSet(false, true)) {
      releaseProcess(paramAtomicReference);
      paramThread.interrupt();
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsVerificationProcess.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */