package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\001\030\000  2\0060\001j\002`\002:\001 B\007¢\006\004\b\003\020\004J\006\020\023\032\0020\024J\020\020\025\032\0020\0242\006\020\026\032\0020\027H\002J\024\020\030\032\004\030\0010\0062\b\020\031\032\004\030\0010\032H\002J\006\020\033\032\0020\034J\006\020\035\032\0020\024J\b\020\036\032\0020\024H\026J\020\020\037\032\0020\0062\006\020\031\032\0020\032H\002R\020\020\005\032\004\030\0010\006X\016¢\006\002\n\000R\020\020\007\032\004\030\0010\006X\016¢\006\002\n\000R\020\020\b\032\004\030\0010\006X\016¢\006\002\n\000R\020\020\t\032\004\030\0010\nX\016¢\006\002\n\000R\020\020\013\032\004\030\0010\fX\016¢\006\002\n\000R\020\020\r\032\004\030\0010\016X\016¢\006\002\n\000R\021\020\017\032\0020\0208F¢\006\006\032\004\b\021\020\022Ê\001\f\b\"\022\b\b#\022\004\b\003\020\000¨\006!"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererStartup;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "read", "Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "write", "sink", "attributes", "Lcom/aibrowser/desktop/engine/webview2/RendererStartupAttributes;", "startup", "Lcom/sun/jna/Memory;", "pipeInput", "Lcom/aibrowser/desktop/engine/webview2/WindowsRendererInput;", "input", "Ljava/io/OutputStream;", "getInput", "()Ljava/io/OutputStream;", "prepare", "", "createInputPipe", "security", "Lcom/sun/jna/platform/win32/WinBase$SECURITY_ATTRIBUTES;", "returnedPipeHandle", "handle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "pointer", "Lcom/sun/jna/Pointer;", "closeLaunchHandles", "close", "own", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsRendererStartup implements AutoCloseable {
  private RendererNativeHandle read;
  
  private RendererNativeHandle write;
  
  private RendererNativeHandle sink;
  
  private RendererStartupAttributes attributes;
  
  private Memory startup;
  
  private WindowsRendererInput pipeInput;
  
  public final OutputStream getInput() {
    if (this.pipeInput == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    return this.pipeInput;
  }
  
  public final void prepare() {
    WinBase.SECURITY_ATTRIBUTES sECURITY_ATTRIBUTES1;
    (sECURITY_ATTRIBUTES1 = null = new WinBase.SECURITY_ATTRIBUTES()).bInheritHandle = true;
    null = null;
    WinBase.SECURITY_ATTRIBUTES sECURITY_ATTRIBUTES2 = null;
    WindowsRendererStartup windowsRendererStartup1 = this;
    WinNT.HANDLEByReference hANDLEByReference1 = new WinNT.HANDLEByReference();
    WinNT.HANDLEByReference hANDLEByReference2 = new WinNT.HANDLEByReference();
    try {
      bool = Kernel32.INSTANCE.CreatePipe(hANDLEByReference1, hANDLEByReference2, sECURITY_ATTRIBUTES2, 4096);
    } finally {
      windowsRendererStartup1.read = returnedPipeHandle(hANDLEByReference1.getValue());
      windowsRendererStartup1.write = returnedPipeHandle(hANDLEByReference2.getValue());
    } 
    boolean bool;
    if (!(((bool = bool) && windowsRendererStartup1.read != null && windowsRendererStartup1.write != null) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    if (this.write == null) {
      String str1 = "Required value was null.";
      throw new IllegalArgumentException(str1.toString());
    } 
    if (!this.write.SetHandleInformation(this.write.getValue(), 1, 0))
      throw new IllegalStateException("Check failed."); 
    Intrinsics.checkNotNullExpressionValue(Kernel32.INSTANCE.CreateFile("NUL", 1073741824, 3, (WinBase.SECURITY_ATTRIBUTES)SYNTHETIC_LOCAL_VARIABLE_1, 3, 0, null), "CreateFile(...)");
    WinNT.HANDLE hANDLE;
    if (!(((hANDLE = Kernel32.INSTANCE.CreateFile("NUL", 1073741824, 3, (WinBase.SECURITY_ATTRIBUTES)SYNTHETIC_LOCAL_VARIABLE_1, 3, 0, null)).getPointer() != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE)) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    this.sink = new RendererNativeHandle(hANDLE, null, 2);
    if (this.read == null) {
      String str1 = "Required value was null.";
      throw new IllegalArgumentException(str1.toString());
    } 
    if (this.sink == null) {
      String str1 = "Required value was null.";
      throw new IllegalArgumentException(str1.toString());
    } 
    super((WinNT.HANDLE)this.sink, this.sink.getValue());
    String str;
    RendererNativeHandle rendererNativeHandle = this.read;
    this.attributes = (RendererStartupAttributes)rendererNativeHandle;
    rendererNativeHandle.prepare();
    WinBase.STARTUPINFO sTARTUPINFO2;
    WinBase.STARTUPINFO sTARTUPINFO3;
    (sTARTUPINFO3 = sTARTUPINFO2 = new WinBase.STARTUPINFO()).cb = new WinDef.DWORD(112L);
    sTARTUPINFO3.dwFlags = 256;
    if (this.read == null) {
      str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    ((WinBase.STARTUPINFO)this.read).hStdInput = this.read.getValue();
    if (this.sink == null) {
      str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    ((WinBase.STARTUPINFO)this.sink).hStdOutput = this.sink.getValue();
    sTARTUPINFO3.hStdError = sTARTUPINFO3.hStdOutput;
    WinBase.STARTUPINFO sTARTUPINFO1;
    if (!(((sTARTUPINFO1 = sTARTUPINFO2).size() == 104L) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    sTARTUPINFO1.write();
    Memory memory1 = new Memory(112L);
    Memory memory2 = memory1;
    WindowsRendererStartup windowsRendererStartup2 = this;
    memory2.clear();
    memory2.write(0L, sTARTUPINFO1.getPointer().getByteArray(0L, sTARTUPINFO1.size()), 0, sTARTUPINFO1.size());
    memory2.setPointer(104L, str.pointer());
    windowsRendererStartup2.startup = memory1;
    if (this.write == null) {
      String str1 = "Required value was null.";
      throw new IllegalArgumentException(str1.toString());
    } 
    super(this.write);
    ((WindowsRendererStartup)new WindowsRendererInput()).pipeInput = new WindowsRendererInput();
  }
  
  private static RendererNativeHandle returnedPipeHandle(WinNT.HANDLE paramHANDLE) {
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
  
  public final Pointer pointer() {
    if (this.startup == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    return (Pointer)this.startup;
  }
  
  public final void closeLaunchHandles() {
    AutoCloseable[] arrayOfAutoCloseable;
    (arrayOfAutoCloseable = new AutoCloseable[4])[0] = this.attributes;
    arrayOfAutoCloseable[1] = (AutoCloseable)this.startup;
    arrayOfAutoCloseable[2] = this.read;
    arrayOfAutoCloseable[3] = this.sink;
    WindowsRendererNativeApiKt.closeRendererResources(arrayOfAutoCloseable);
  }
  
  public final void close() {
    AutoCloseable[] arrayOfAutoCloseable;
    (arrayOfAutoCloseable = new AutoCloseable[5])[0] = this.attributes;
    arrayOfAutoCloseable[1] = (AutoCloseable)this.startup;
    arrayOfAutoCloseable[2] = this.read;
    arrayOfAutoCloseable[3] = this.sink;
    arrayOfAutoCloseable[4] = this.write;
    WindowsRendererNativeApiKt.closeRendererResources(arrayOfAutoCloseable);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererStartup$Companion;", "", "<init>", "()V", "STARTUP_BYTES", "", "STARTUP_EX_BYTES", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererStartup.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */