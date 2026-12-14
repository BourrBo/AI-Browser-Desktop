package com.aibrowser.desktop.engine.webview2;

import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\000 \r2\0020\001:\001\rB!\022\016\b\002\020\002\032\b\022\004\022\0020\0040\003\022\b\b\002\020\005\032\0020\006¢\006\004\b\007\020\bJ\020\020\t\032\0020\n2\006\020\013\032\0020\fH\026R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\016\020\005\032\0020\006X\004¢\006\002\n\000Ê\001\f\b\017\022\b\b\020\022\004\b\003\020\000¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererProcessLauncher;", "Lcom/aibrowser/desktop/engine/webview2/RendererProcessStarter;", "createJob", "Lkotlin/Function0;", "Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;", "clock", "Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;", "<init>", "(Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/webview2/RendererReleaseClock;)V", "start", "Lcom/aibrowser/desktop/engine/webview2/ContainedRendererProcess;", "executable", "Ljava/nio/file/Path;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsRendererProcessLauncher implements RendererProcessStarter {
  private final Function0<WindowsRendererJob> createJob;
  
  private final RendererReleaseClock clock;
  
  private WindowsRendererProcessLauncher(Function0<? extends WindowsRendererJob> paramFunction0, RendererReleaseClock paramRendererReleaseClock) {
    this.createJob = (Function0)paramFunction0;
    this.clock = paramRendererReleaseClock;
  }
  
  public final ContainedRendererProcess start(Path paramPath) {
    Intrinsics.checkNotNullParameter(paramPath, "executable");
    WindowsRendererJob windowsRendererJob = (WindowsRendererJob)this.createJob.invoke();
    boolean bool = false;
    try {
      windowsRendererJob.configureKillOnClose();
      Process process = windowsRendererJob.createSuspended(paramPath);
      windowsRendererJob.validateRootIdentity(paramPath);
      windowsRendererJob.assign();
      windowsRendererJob.validateAssigned();
      windowsRendererJob.closeLaunchHandles();
      null = new JobContainedProcess(process, windowsRendererJob, this.clock);
      windowsRendererJob.resume();
      return null;
    } finally {
      if (!bool) {
        try {
          windowsRendererJob.terminate();
          Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
          Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        try {
          Result.constructor-impl(Boolean.valueOf(windowsRendererJob.waitForRoot(1000L)));
        } catch (Throwable throwable) {
          Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
        try {
          windowsRendererJob.close();
          Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
          Result.constructor-impl(ResultKt.createFailure(throwable));
        } 
      } 
    } 
  }
  
  public WindowsRendererProcessLauncher() {
    this(null, null, 3);
  }
  
  private static final WindowsRendererJob _init_$lambda$0() {
    return new NativeWindowsRendererJob();
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererProcessLauncher$Companion;", "", "<init>", "()V", "RELEASE_MILLIS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererProcessLauncher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */