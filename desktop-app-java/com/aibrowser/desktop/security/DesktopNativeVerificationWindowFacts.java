package com.aibrowser.desktop.security;

import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.ptr.IntByReference;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\b\n\000\n\002\020\013\n\000\n\002\020\t\n\002\b\004\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\b\020\004\032\0020\005H\026J\020\020\006\032\0020\0072\006\020\b\032\0020\tH\026J\020\020\n\032\0020\t2\006\020\b\032\0020\tH\026J\020\020\013\032\0020\t2\006\020\b\032\0020\tH\026J\b\020\f\032\0020\tH\026Ê\001\f\b\016\022\b\b\017\022\004\b\003\020\002¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopNativeVerificationWindowFacts;", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;", "<init>", "()V", "buildNumber", "", "isWindow", "", "hwnd", "", "rootOwner", "windowProcessId", "currentProcessId", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopNativeVerificationWindowFacts implements DesktopWindowsVerificationWindowFacts {
  public static final DesktopNativeVerificationWindowFacts INSTANCE = new DesktopNativeVerificationWindowFacts();
  
  public final int buildNumber() {
    Intrinsics.checkNotNullExpressionValue(System.getProperty("os.name"), "getProperty(...)");
    if (!StringsKt.startsWith(System.getProperty("os.name"), "Windows", true))
      return 0; 
    Closeable closeable = (Closeable)new Memory(284L);
    Throwable throwable = null;
    try {
      Memory memory;
      (memory = (Memory)closeable).clear();
      memory.setInt(0L, 284);
      Memory[] arrayOfMemory;
      (arrayOfMemory = new Memory[1])[0] = memory;
      int i;
      return ((i = NativeLibrary.getInstance("ntdll").getFunction("RtlGetVersion", 63).invokeInt((Object[])arrayOfMemory)) == 0) ? memory.getInt(12L) : 0;
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      CloseableKt.closeFinally(closeable, throwable);
    } 
  }
  
  public final boolean isWindow(long paramLong) {
    return User32.INSTANCE.IsWindow(new WinDef.HWND(new Pointer(paramLong)));
  }
  
  public final long rootOwner(long paramLong) {
    User32.INSTANCE.GetAncestor(new WinDef.HWND(new Pointer(paramLong)), 3);
    return Pointer.nativeValue((User32.INSTANCE.GetAncestor(new WinDef.HWND(new Pointer(paramLong)), 3) != null) ? User32.INSTANCE.GetAncestor(new WinDef.HWND(new Pointer(paramLong)), 3).getPointer() : null);
  }
  
  public final long windowProcessId(long paramLong) {
    IntByReference intByReference = new IntByReference();
    return (User32.INSTANCE.GetWindowThreadProcessId(new WinDef.HWND(new Pointer(paramLong)), intByReference) == 0) ? 0L : Integer.toUnsignedLong(intByReference.getValue());
  }
  
  public final long currentProcessId() {
    return Integer.toUnsignedLong(Kernel32.INSTANCE.GetCurrentProcessId());
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopNativeVerificationWindowFacts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */