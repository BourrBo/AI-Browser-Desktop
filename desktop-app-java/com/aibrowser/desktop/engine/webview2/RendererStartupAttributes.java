package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.WinNT;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\002\n\002\020\013\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002\b\002\030\0002\0060\001j\002`\002B\027\022\006\020\003\032\0020\004\022\006\020\005\032\0020\004¢\006\004\b\006\020\007J\006\020\r\032\0020\016J\006\020\017\032\0020\020J\b\020\021\032\0020\016H\026R\016\020\003\032\0020\004X\004¢\006\002\n\000R\016\020\005\032\0020\004X\004¢\006\002\n\000R\020\020\b\032\004\030\0010\tX\016¢\006\002\n\000R\020\020\n\032\004\030\0010\tX\016¢\006\002\n\000R\016\020\013\032\0020\fX\016¢\006\002\n\000¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererStartupAttributes;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "input", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "output", "<init>", "(Lcom/sun/jna/platform/win32/WinNT$HANDLE;Lcom/sun/jna/platform/win32/WinNT$HANDLE;)V", "attributes", "Lcom/sun/jna/Memory;", "handles", "closed", "", "prepare", "", "pointer", "Lcom/sun/jna/Pointer;", "close", "AI Browser:desktop-app"})
final class RendererStartupAttributes implements AutoCloseable {
  private final WinNT.HANDLE input;
  
  private final WinNT.HANDLE output;
  
  private Memory attributes;
  
  private Memory handles;
  
  private boolean closed;
  
  public RendererStartupAttributes(WinNT.HANDLE paramHANDLE1, WinNT.HANDLE paramHANDLE2) {
    this.input = paramHANDLE1;
    this.output = paramHANDLE2;
  }
  
  public final void prepare() {
    this.attributes = WindowsRendererNativeApi.INSTANCE.initializeAttributes();
    Memory memory1 = new Memory(16L);
    Memory memory2 = memory1;
    RendererStartupAttributes rendererStartupAttributes = this;
    memory2.setPointer(0L, this.input.getPointer());
    memory2.setPointer(8L, this.output.getPointer());
    rendererStartupAttributes.handles = memory1;
    if (this.attributes == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (this.handles == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    this.attributes.inheritOnly(this.handles, this.handles);
  }
  
  public final Pointer pointer() {
    if (this.attributes == null) {
      String str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    return (Pointer)this.attributes;
  }
  
  public final void close() {
    if (this.closed)
      return; 
    this.closed = true;
    try {
      if (this.attributes != null) {
        Memory memory = this.attributes;
        WindowsRendererNativeApi windowsRendererNativeApi = WindowsRendererNativeApi.INSTANCE;
        memory = memory;
        windowsRendererNativeApi.deleteAttributes(memory);
      } else {
      
      } 
      return;
    } finally {
      AutoCloseable[] arrayOfAutoCloseable;
      (arrayOfAutoCloseable = new AutoCloseable[2])[0] = (AutoCloseable)this.attributes;
      arrayOfAutoCloseable[1] = (AutoCloseable)this.handles;
      WindowsRendererNativeApiKt.closeRendererResources(arrayOfAutoCloseable);
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererStartupAttributes.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */