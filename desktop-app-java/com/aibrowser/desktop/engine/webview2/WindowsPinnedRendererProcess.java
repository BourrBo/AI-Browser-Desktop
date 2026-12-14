package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.ptr.IntByReference;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000H\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\002\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\b\020\n\032\0020\007H\026J\b\020\013\032\0020\fH\026J\b\020\r\032\0020\fH\026J\b\020\016\032\0020\005H\026J\b\020\017\032\0020\020H\026J\b\020\021\032\0020\022H\026J\b\020\023\032\0020\024H\026J\030\020\023\032\0020\0202\006\020\025\032\0020\0052\006\020\026\032\0020\027H\026J\b\020\030\032\0020\024H\026R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000Ê\001\f\b\032\022\b\b\033\022\004\b\003\020\000¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsPinnedRendererProcess;", "Ljava/lang/Process;", "handle", "Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "id", "", "standardInput", "Ljava/io/OutputStream;", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;JLjava/io/OutputStream;)V", "getOutputStream", "getInputStream", "Ljava/io/InputStream;", "getErrorStream", "pid", "isAlive", "", "destroy", "", "waitFor", "", "timeout", "unit", "Ljava/util/concurrent/TimeUnit;", "exitValue", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsPinnedRendererProcess extends Process {
  private final RendererNativeHandle handle;
  
  private final long id;
  
  private final OutputStream standardInput;
  
  public WindowsPinnedRendererProcess(RendererNativeHandle paramRendererNativeHandle, long paramLong, OutputStream paramOutputStream) {
    this.handle = paramRendererNativeHandle;
    this.id = paramLong;
    this.standardInput = paramOutputStream;
  }
  
  public final OutputStream getOutputStream() {
    return this.standardInput;
  }
  
  public final InputStream getInputStream() {
    Intrinsics.checkNotNullExpressionValue(InputStream.nullInputStream(), "nullInputStream(...)");
    return InputStream.nullInputStream();
  }
  
  public final InputStream getErrorStream() {
    Intrinsics.checkNotNullExpressionValue(InputStream.nullInputStream(), "nullInputStream(...)");
    return InputStream.nullInputStream();
  }
  
  public final long pid() {
    return this.id;
  }
  
  public final boolean isAlive() {
    return (!this.handle.getClosed() && !waitFor(0L, TimeUnit.MILLISECONDS));
  }
  
  public final void destroy() {
    throw new IllegalStateException("Release the complete renderer job, not only its root.".toString());
  }
  
  public final int waitFor() {
    if (!((Kernel32.INSTANCE.WaitForSingleObject(this.handle.getValue(), -1) == 0) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    return exitValue();
  }
  
  public final boolean waitFor(long paramLong, TimeUnit paramTimeUnit) {
    Intrinsics.checkNotNullParameter(paramTimeUnit, "unit");
    if (this.handle.getClosed())
      return true; 
    int i;
    if (!(((i = Kernel32.INSTANCE.WaitForSingleObject(this.handle.getValue(), (int)RangesKt.coerceIn(paramTimeUnit.toMillis(paramLong), 0L, 2147483647L))) == 0 || i == 258) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    return (i == 0);
  }
  
  public final int exitValue() {
    if (isAlive())
      throw new IllegalThreadStateException("Renderer root remains active."); 
    IntByReference intByReference = new IntByReference();
    if (!((!this.handle.getClosed() && Kernel32.INSTANCE.GetExitCodeProcess(this.handle.getValue(), intByReference)) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    return intByReference.getValue();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsPinnedRendererProcess.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */