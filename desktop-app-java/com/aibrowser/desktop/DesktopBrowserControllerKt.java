package com.aibrowser.desktop;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\030\n\000\n\002\020\013\n\000\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\000\032\036\020\000\032\0020\0012\n\020\002\032\0060\003j\002`\0042\b\b\002\020\005\032\0020\006H\000¨\006\007"}, d2 = {"closeDesktopResetResource", "", "resource", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "timeoutMillis", "", "AI Browser:desktop-app"})
public final class DesktopBrowserControllerKt {
  public static final boolean closeDesktopResetResource(AutoCloseable paramAutoCloseable, long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'resource'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: new java/util/concurrent/CountDownLatch
    //   9: dup
    //   10: iconst_1
    //   11: invokespecial <init> : (I)V
    //   14: astore_3
    //   15: new java/util/concurrent/atomic/AtomicBoolean
    //   18: dup
    //   19: invokespecial <init> : ()V
    //   22: astore #4
    //   24: new java/lang/Thread
    //   27: dup
    //   28: aload_0
    //   29: aload #4
    //   31: aload_3
    //   32: <illegal opcode> run : (Ljava/lang/AutoCloseable;Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/concurrent/CountDownLatch;)Ljava/lang/Runnable;
    //   37: ldc 'desktop-reset-resource-close'
    //   39: invokespecial <init> : (Ljava/lang/Runnable;Ljava/lang/String;)V
    //   42: dup
    //   43: astore #5
    //   45: dup
    //   46: astore #6
    //   48: iconst_1
    //   49: invokevirtual setDaemon : (Z)V
    //   52: aload #5
    //   54: astore_0
    //   55: aload_0
    //   56: invokevirtual start : ()V
    //   59: aload_3
    //   60: lload_1
    //   61: getstatic java/util/concurrent/TimeUnit.MILLISECONDS : Ljava/util/concurrent/TimeUnit;
    //   64: invokevirtual await : (JLjava/util/concurrent/TimeUnit;)Z
    //   67: ifeq -> 82
    //   70: aload #4
    //   72: invokevirtual get : ()Z
    //   75: ifeq -> 82
    //   78: iconst_1
    //   79: goto -> 83
    //   82: iconst_0
    //   83: istore #5
    //   85: aload_3
    //   86: invokevirtual getCount : ()J
    //   89: lconst_0
    //   90: lcmp
    //   91: ifle -> 98
    //   94: aload_0
    //   95: invokevirtual interrupt : ()V
    //   98: goto -> 145
    //   101: pop
    //   102: invokestatic currentThread : ()Ljava/lang/Thread;
    //   105: invokevirtual interrupt : ()V
    //   108: iconst_0
    //   109: istore #5
    //   111: aload_3
    //   112: invokevirtual getCount : ()J
    //   115: lconst_0
    //   116: lcmp
    //   117: ifle -> 124
    //   120: aload_0
    //   121: invokevirtual interrupt : ()V
    //   124: goto -> 145
    //   127: astore #6
    //   129: aload_3
    //   130: invokevirtual getCount : ()J
    //   133: lconst_0
    //   134: lcmp
    //   135: ifle -> 142
    //   138: aload_0
    //   139: invokevirtual interrupt : ()V
    //   142: aload #6
    //   144: athrow
    //   145: iload #5
    //   147: ireturn
    // Exception table:
    //   from	to	target	type
    //   55	85	101	java/lang/InterruptedException
    //   55	85	127	finally
    //   101	111	127	finally
  }
  
  private static final void closeDesktopResetResource$lambda$0(AutoCloseable paramAutoCloseable, AtomicBoolean paramAtomicBoolean, CountDownLatch paramCountDownLatch) {
    try {
      paramAutoCloseable.close();
      paramAtomicBoolean.set(true);
      return;
    } catch (Exception exception) {
      return;
    } finally {
      paramCountDownLatch.countDown();
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserControllerKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */