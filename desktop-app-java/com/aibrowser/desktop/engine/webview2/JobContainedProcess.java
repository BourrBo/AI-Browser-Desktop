package com.aibrowser.desktop.engine.webview2;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000`\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\002\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\007\b\002\030\0002\0020\001:\001&B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\b\020\f\032\0020\rH\026J\020\020\016\032\0020\0172\006\020\020\032\0020\021H\002J\026\020\022\032\0020\r2\f\020\023\032\b\022\004\022\0020\0170\024H\002J\020\020\025\032\0020\0212\006\020\020\032\0020\021H\002J\020\020\026\032\n \030*\004\030\0010\0270\027H\026J\020\020\031\032\n \030*\004\030\0010\0320\032H\026J\020\020\033\032\n \030*\004\030\0010\0320\032H\026J\b\020\034\032\0020\035H\026J\030\020\034\032\0020\r2\006\020\036\032\0020\0212\006\020\037\032\0020 H\026J\b\020!\032\0020\035H\026J\b\020\"\032\0020\rH\026J\b\020#\032\0020\021H\026J\b\020$\032\0020\017H\026J\b\020%\032\0020\003H\026R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\n\032\0020\013X\016¢\006\002\n\000¨\006'"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess;", "Lcom/aibrowser/desktop/engine/webview2/ContainedRendererProcess;", "root", "Ljava/lang/Process;", "job", "Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;", "clock", "Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;", "<init>", "(Ljava/lang/Process;Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;)V", "state", "Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;", "releaseContainment", "", "awaitEmpty", "", "deadline", "", "attempt", "action", "Lkotlin/Function0;", "remainingMillis", "getOutputStream", "Ljava/io/OutputStream;", "kotlin.jvm.PlatformType", "getInputStream", "Ljava/io/InputStream;", "getErrorStream", "waitFor", "", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "exitValue", "isAlive", "pid", "destroy", "destroyForcibly", "State", "AI Browser:desktop-app"})
final class JobContainedProcess extends ContainedRendererProcess {
  private final Process root;
  
  private final WindowsRendererJob job;
  
  private final RendererReleaseClock clock;
  
  private State state;
  
  public JobContainedProcess(Process paramProcess, WindowsRendererJob paramWindowsRendererJob, RendererReleaseClock paramRendererReleaseClock) {
    this.root = paramProcess;
    this.job = paramWindowsRendererJob;
    this.clock = paramRendererReleaseClock;
    this.state = State.LIVE;
  }
  
  public final synchronized boolean releaseContainment() {
    // Byte code:
    //   0: aload_0
    //   1: getfield state : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   4: getstatic com/aibrowser/desktop/engine/webview2/JobContainedProcess$State.LIVE : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   7: if_acmpeq -> 24
    //   10: aload_0
    //   11: getfield state : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   14: getstatic com/aibrowser/desktop/engine/webview2/JobContainedProcess$State.RELEASED : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   17: if_acmpne -> 22
    //   20: iconst_1
    //   21: ireturn
    //   22: iconst_0
    //   23: ireturn
    //   24: aload_0
    //   25: getstatic com/aibrowser/desktop/engine/webview2/JobContainedProcess$State.UNCERTAIN : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   28: putfield state : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   31: aload_0
    //   32: getfield clock : Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;
    //   35: invokeinterface nowNanos : ()J
    //   40: getstatic java/util/concurrent/TimeUnit.SECONDS : Ljava/util/concurrent/TimeUnit;
    //   43: lconst_1
    //   44: invokevirtual toNanos : (J)J
    //   47: ladd
    //   48: lstore_1
    //   49: new com/aibrowser/desktop/engine/webview2/JobContainedProcess$releaseContainment$terminated$1
    //   52: dup
    //   53: aload_0
    //   54: getfield job : Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;
    //   57: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;)V
    //   60: checkcast kotlin/jvm/functions/Function0
    //   63: invokestatic attempt : (Lkotlin/jvm/functions/Function0;)Z
    //   66: istore_3
    //   67: aload_0
    //   68: lload_1
    //   69: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess;J)Lkotlin/jvm/functions/Function0;
    //   74: invokestatic attempt : (Lkotlin/jvm/functions/Function0;)Z
    //   77: istore #4
    //   79: aload_0
    //   80: lload_1
    //   81: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess;J)Lkotlin/jvm/functions/Function0;
    //   86: invokestatic attempt : (Lkotlin/jvm/functions/Function0;)Z
    //   89: istore_1
    //   90: new com/aibrowser/desktop/engine/webview2/JobContainedProcess$releaseContainment$closed$1
    //   93: dup
    //   94: aload_0
    //   95: getfield job : Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;
    //   98: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;)V
    //   101: checkcast kotlin/jvm/functions/Function0
    //   104: invokestatic attempt : (Lkotlin/jvm/functions/Function0;)Z
    //   107: istore_2
    //   108: iload_3
    //   109: ifeq -> 129
    //   112: iload #4
    //   114: ifeq -> 129
    //   117: iload_1
    //   118: ifeq -> 129
    //   121: iload_2
    //   122: ifeq -> 129
    //   125: iconst_1
    //   126: goto -> 130
    //   129: iconst_0
    //   130: dup
    //   131: istore_1
    //   132: ifeq -> 142
    //   135: aload_0
    //   136: getstatic com/aibrowser/desktop/engine/webview2/JobContainedProcess$State.RELEASED : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   139: putfield state : Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;
    //   142: iload_1
    //   143: ireturn
  }
  
  private static boolean attempt(Function0<Unit> paramFunction0) {
    try {
      object = Result.constructor-impl(paramFunction0.invoke());
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    if (Result.exceptionOrNull-impl(object = object) instanceof InterruptedException)
      Thread.currentThread().interrupt(); 
    return Result.isSuccess-impl(object);
  }
  
  public final OutputStream getOutputStream() {
    return this.root.getOutputStream();
  }
  
  public final InputStream getInputStream() {
    return this.root.getInputStream();
  }
  
  public final InputStream getErrorStream() {
    return this.root.getErrorStream();
  }
  
  public final int waitFor() {
    return this.root.waitFor();
  }
  
  public final boolean waitFor(long paramLong, TimeUnit paramTimeUnit) {
    Intrinsics.checkNotNullParameter(paramTimeUnit, "unit");
    return this.root.waitFor(paramLong, paramTimeUnit);
  }
  
  public final int exitValue() {
    return this.root.exitValue();
  }
  
  public final boolean isAlive() {
    return this.root.isAlive();
  }
  
  public final long pid() {
    return this.root.pid();
  }
  
  public final void destroy() {
    super.releaseContainment();
  }
  
  public final Process destroyForcibly() {
    JobContainedProcess jobContainedProcess1;
    JobContainedProcess jobContainedProcess2;
    (jobContainedProcess2 = jobContainedProcess1 = this).releaseContainment();
    return jobContainedProcess1;
  }
  
  private static final Unit releaseContainment$lambda$0(JobContainedProcess paramJobContainedProcess, long paramLong) {
    long l = paramLong;
    paramJobContainedProcess = paramJobContainedProcess;
    if (!paramJobContainedProcess.job.waitForRoot(TimeUnit.NANOSECONDS.toMillis(RangesKt.coerceAtLeast(l - paramJobContainedProcess.clock.nowNanos(), 0L))))
      throw new IllegalStateException("Check failed."); 
    return Unit.INSTANCE;
  }
  
  private static final Unit releaseContainment$lambda$1(JobContainedProcess paramJobContainedProcess, long paramLong) {
    long l = paramLong;
    paramJobContainedProcess = paramJobContainedProcess;
    while (true) {
      if (!(!Thread.currentThread().isInterrupted() ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
      int i;
      if (!(((i = paramJobContainedProcess.job.activeProcessCount()) >= 0) ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
      if (i != 0) {
        String str;
        if (!((paramJobContainedProcess.clock.nowNanos() < l) ? 1 : 0)) {
          str = "Renderer job remains active.";
          throw new IllegalStateException(str.toString());
        } 
        ((JobContainedProcess)str).clock.pause();
        continue;
      } 
      return Unit.INSTANCE;
    } 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\006\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/JobContainedProcess$State;", "", "<init>", "(Ljava/lang/String;I)V", "LIVE", "RELEASED", "UNCERTAIN", "AI Browser:desktop-app"})
  private enum State {
    LIVE, RELEASED, UNCERTAIN;
    
    static {
      State[] arrayOfState;
      (arrayOfState = new State[3])[0] = LIVE;
      arrayOfState[1] = RELEASED;
      arrayOfState[2] = UNCERTAIN;
      EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfState));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\JobContainedProcess.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */