package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\\\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\b\n\002\020\t\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\001\030\0002\0020\001B\007¢\006\004\b\002\020\003J\b\020\020\032\0020\021H\026J\020\020\022\032\0020\0232\006\020\024\032\0020\025H\026J\020\020\026\032\0020\0212\006\020\024\032\0020\025H\026J\b\020\027\032\0020\021H\026J\b\020\030\032\0020\021H\026J\b\020\031\032\0020\021H\026J\b\020\032\032\0020\021H\026J\b\020\033\032\0020\021H\026J\020\020\034\032\0020\0172\006\020\035\032\0020\036H\026J\b\020\037\032\0020 H\026J\025\020!\032\0020\0172\006\020\"\032\0020#H\000¢\006\002\b$J\b\020%\032\0020\021H\026J\024\020&\032\004\030\0010\0052\b\020'\032\004\030\0010#H\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\020\020\b\032\004\030\0010\tX\016¢\006\002\n\000R\020\020\n\032\004\030\0010\013X\016¢\006\002\n\000R\020\020\f\032\004\030\0010\005X\016¢\006\002\n\000R\020\020\r\032\004\030\0010\005X\016¢\006\002\n\000R\016\020\016\032\0020\017X\016¢\006\002\n\000Ê\001\f\b)\022\b\b*\022\004\b\003\020\000¨\006("}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/NativeWindowsRendererJob;", "Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;", "<init>", "()V", "job", "Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "info", "Lcom/sun/jna/platform/win32/WinBase$PROCESS_INFORMATION;", "streams", "Lcom/aibrowser/desktop/engine/webview2/WindowsRendererStartup;", "process", "Lcom/aibrowser/desktop/engine/webview2/WindowsPinnedRendererProcess;", "rootHandle", "threadHandle", "assigned", "", "configureKillOnClose", "", "createSuspended", "Ljava/lang/Process;", "executable", "Ljava/nio/file/Path;", "validateRootIdentity", "assign", "validateAssigned", "closeLaunchHandles", "resume", "terminate", "waitForRoot", "timeoutMillis", "", "activeProcessCount", "", "containsProcess", "handle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "containsProcess$AI_Browser_desktop_app", "close", "validReturnedHandle", "value", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class NativeWindowsRendererJob implements WindowsRendererJob {
  private final RendererNativeHandle job = WindowsRendererNativeApi.INSTANCE.createJob();
  
  private final WinBase.PROCESS_INFORMATION info = new WinBase.PROCESS_INFORMATION();
  
  private WindowsRendererStartup streams;
  
  private WindowsPinnedRendererProcess process;
  
  private RendererNativeHandle rootHandle;
  
  private RendererNativeHandle threadHandle;
  
  private boolean assigned;
  
  public final void configureKillOnClose() {
    WindowsRendererNativeApi.configureJob(this.job.getValue());
  }
  
  public final Process createSuspended(Path paramPath) {
    Intrinsics.checkNotNullParameter(paramPath, "executable");
    if (!((this.streams == null && this.process == null) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    WindowsRendererStartup windowsRendererStartup = new WindowsRendererStartup();
    this.streams = windowsRendererStartup;
    windowsRendererStartup.prepare();
    try {
      WindowsRendererNativeApi.INSTANCE.createSuspended(paramPath, windowsRendererStartup.pointer(), this.info);
    } finally {
      this.rootHandle = validReturnedHandle(this.info.hProcess);
      this.threadHandle = validReturnedHandle(this.info.hThread);
    } 
    if (this.rootHandle == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    super(this.rootHandle, this.info.dwProcessId.longValue(), windowsRendererStartup.getInput());
    WindowsPinnedRendererProcess windowsPinnedRendererProcess;
    this.process = windowsPinnedRendererProcess;
    return windowsPinnedRendererProcess;
  }
  
  public final void validateRootIdentity(Path paramPath) {
    Intrinsics.checkNotNullParameter(paramPath, "executable");
    WindowsRendererNativeApi.INSTANCE.validateIdentity(this.info, paramPath);
  }
  
  public final void assign() {
    if (this.rootHandle == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    this.job.getValue().assign((WinNT.HANDLE)this.rootHandle, this.rootHandle.getValue());
    this.assigned = true;
  }
  
  public final void validateAssigned() {
    // Byte code:
    //   0: aload_0
    //   1: getfield assigned : Z
    //   4: ifeq -> 65
    //   7: aload_0
    //   8: dup
    //   9: getfield rootHandle : Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;
    //   12: dup
    //   13: ifnonnull -> 32
    //   16: pop
    //   17: ldc 'Required value was null.'
    //   19: astore_1
    //   20: new java/lang/IllegalArgumentException
    //   23: dup
    //   24: aload_1
    //   25: invokevirtual toString : ()Ljava/lang/String;
    //   28: invokespecial <init> : (Ljava/lang/String;)V
    //   31: athrow
    //   32: invokevirtual getValue : ()Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   35: astore_2
    //   36: astore_1
    //   37: aload_2
    //   38: ldc 'handle'
    //   40: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   43: getstatic com/aibrowser/desktop/engine/webview2/WindowsRendererNativeApi.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WindowsRendererNativeApi;
    //   46: pop
    //   47: aload_2
    //   48: aload_1
    //   49: getfield job : Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;
    //   52: invokevirtual getValue : ()Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   55: invokestatic inJob : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z
    //   58: ifeq -> 65
    //   61: iconst_1
    //   62: goto -> 66
    //   65: iconst_0
    //   66: ifne -> 79
    //   69: new java/lang/IllegalStateException
    //   72: dup
    //   73: ldc 'Check failed.'
    //   75: invokespecial <init> : (Ljava/lang/String;)V
    //   78: athrow
    //   79: aload_0
    //   80: invokevirtual activeProcessCount : ()I
    //   83: iconst_1
    //   84: if_icmpne -> 91
    //   87: iconst_1
    //   88: goto -> 92
    //   91: iconst_0
    //   92: ifne -> 105
    //   95: new java/lang/IllegalStateException
    //   98: dup
    //   99: ldc 'Check failed.'
    //   101: invokespecial <init> : (Ljava/lang/String;)V
    //   104: athrow
    //   105: getstatic com/aibrowser/desktop/engine/webview2/WindowsRendererNativeApi.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WindowsRendererNativeApi;
    //   108: pop
    //   109: aload_0
    //   110: getfield job : Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;
    //   113: invokevirtual getValue : ()Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   116: invokestatic configureJob : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)V
    //   119: return
  }
  
  public final void closeLaunchHandles() {
    if (this.streams == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    this.streams.closeLaunchHandles();
  }
  
  public final void resume() {
    if (this.threadHandle == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    this.threadHandle.resume(this.threadHandle.getValue());
  }
  
  public final void terminate() {
    Object object2 = this;
    try {
      object2 = object2;
      WindowsRendererNativeApi.INSTANCE.terminateJob(((NativeWindowsRendererJob)object2).job.getValue());
      Object object = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    object2 = this;
    try {
      if (!((NativeWindowsRendererJob)(object2 = object2)).assigned)
        if (((NativeWindowsRendererJob)object2).rootHandle != null) {
          object2 = ((NativeWindowsRendererJob)object2).rootHandle;
          if (!Kernel32.INSTANCE.TerminateProcess(object2.getValue(), 1))
            throw new IllegalStateException("Check failed."); 
        } else {
        
        }  
      object2 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    object2 = object2;
    if (!((Result.isSuccess-impl(object1) && Result.isSuccess-impl(object2)) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
  }
  
  public final boolean waitForRoot(long paramLong) {
    RendererNativeHandle rendererNativeHandle;
    if (this.rootHandle == null)
      return true; 
    int i;
    if (!(((i = Kernel32.INSTANCE.WaitForSingleObject(rendererNativeHandle.getValue(), (int)RangesKt.coerceIn(paramLong, 0L, 1000L))) == 0 || i == 258) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    return (i == 0);
  }
  
  public final int activeProcessCount() {
    return WindowsRendererNativeApi.activeProcesses(this.job.getValue());
  }
  
  public final void close() {
    AutoCloseable[] arrayOfAutoCloseable;
    (arrayOfAutoCloseable = new AutoCloseable[4])[0] = this.job;
    arrayOfAutoCloseable[1] = this.streams;
    arrayOfAutoCloseable[2] = this.threadHandle;
    arrayOfAutoCloseable[3] = this.rootHandle;
    WindowsRendererNativeApiKt.closeRendererResources(arrayOfAutoCloseable);
  }
  
  private static RendererNativeHandle validReturnedHandle(WinNT.HANDLE paramHANDLE) {
    if (paramHANDLE != null) {
      WinNT.HANDLE hANDLE;
      if (((((hANDLE = paramHANDLE = paramHANDLE).getPointer() != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE))) ? paramHANDLE : null) != null) {
        Object object = (((hANDLE = paramHANDLE = paramHANDLE).getPointer() != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE))) ? paramHANDLE : null;
        return new RendererNativeHandle((WinNT.HANDLE)object, null, 2);
      } 
    } 
    (((hANDLE = paramHANDLE = paramHANDLE).getPointer() != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE))) ? paramHANDLE : null;
    return null;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\NativeWindowsRendererJob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */