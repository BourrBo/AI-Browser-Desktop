package com.aibrowser.desktop;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.platform.win32.WinUser;
import java.lang.ref.Reference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0008\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\002\020\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\000\b\001\030\000 \0212\0060\001j\002`\002:\001\021B\033\022\022\020\003\032\016\022\004\022\0020\005\022\004\022\0020\0060\004¢\006\004\b\007\020\bJ\b\020\020\032\0020\006H\026R\032\020\003\032\016\022\004\022\0020\005\022\004\022\0020\0060\004X\004¢\006\002\n\000R\016\020\t\032\0020\nX\004¢\006\002\n\000R\016\020\013\032\0020\fX\004¢\006\002\n\000R\026\020\r\032\n \017*\004\030\0010\0160\016X\004¢\006\002\n\000Ê\001\f\b\023\022\b\b\024\022\004\b\003\020\000¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/WindowsDesktopForegroundHook;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "changed", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "callback", "Lcom/sun/jna/platform/win32/WinUser$WinEventProc;", "hook", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "kotlin.jvm.PlatformType", "close", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsDesktopForegroundHook implements AutoCloseable {
  public static final Companion Companion = new Companion((byte)0);
  
  private final Function1<Long, Unit> changed;
  
  private final AtomicBoolean closed;
  
  private final WinUser.WinEventProc callback;
  
  private final WinNT.HANDLE hook;
  
  public WindowsDesktopForegroundHook(Function1<? super Long, Unit> paramFunction1) {
    this.changed = (Function1)paramFunction1;
    this.closed = new AtomicBoolean();
    this.callback = this::callback$lambda$0;
    this.hook = User32.INSTANCE.SetWinEventHook(3, 3, null, this.callback, 0, 0, 0);
    if (!((Pointer.nativeValue((this.hook != null) ? this.hook.getPointer() : null) != 0L) ? 1 : 0)) {
      String str = "Foreground observation is unavailable.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  public final void close() {
    if (!this.closed.compareAndSet(false, true))
      return; 
    User32.INSTANCE.UnhookWinEvent(this.hook);
    Reference.reachabilityFence(this.callback);
  }
  
  private static final void callback$lambda$0(WindowsDesktopForegroundHook paramWindowsDesktopForegroundHook, WinNT.HANDLE paramHANDLE, WinDef.DWORD paramDWORD1, WinDef.HWND paramHWND, WinDef.LONG paramLONG1, WinDef.LONG paramLONG2, WinDef.DWORD paramDWORD2, WinDef.DWORD paramDWORD3) {
    if (!paramWindowsDesktopForegroundHook.closed.get()) {
      long l;
      if ((l = Pointer.nativeValue((paramHWND != null) ? paramHWND.getPointer() : null)) == Companion.foregroundWindow())
        paramWindowsDesktopForegroundHook.changed.invoke(Long.valueOf(l)); 
    } 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\004\032\0020\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/WindowsDesktopForegroundHook$Companion;", "", "<init>", "()V", "foregroundWindow", "", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static long foregroundWindow() {
      User32.INSTANCE.GetForegroundWindow();
      return Pointer.nativeValue((User32.INSTANCE.GetForegroundWindow() != null) ? User32.INSTANCE.GetForegroundWindow().getPointer() : null);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\WindowsDesktopForegroundHook.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */