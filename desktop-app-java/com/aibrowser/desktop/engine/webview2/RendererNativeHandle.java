package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinNT;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\013\n\002\b\n\n\002\020\002\n\000\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002B%\022\006\020\003\032\0020\004\022\024\b\002\020\005\032\016\022\004\022\0020\004\022\004\022\0020\0070\006¢\006\004\b\b\020\tJ\b\020\021\032\0020\022H\026R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\n\020\013R\032\020\005\032\016\022\004\022\0020\004\022\004\022\0020\0070\006X\004¢\006\002\n\000R\016\020\f\032\0020\007X\016¢\006\002\n\000R\016\020\r\032\0020\007X\016¢\006\002\n\000R\021\020\016\032\0020\0078F¢\006\006\032\004\b\017\020\020Ê\001\f\b\024\022\b\b\025\022\004\b\003\020\000¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "value", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "closeHandle", "Lkotlin/Function1;", "", "<init>", "(Lcom/sun/jna/platform/win32/WinNT$HANDLE;Lkotlin/jvm/functions/Function1;)V", "getValue", "()Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "attempted", "acknowledged", "closed", "getClosed", "()Z", "close", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class RendererNativeHandle implements AutoCloseable {
  private final WinNT.HANDLE value;
  
  private final Function1<WinNT.HANDLE, Boolean> closeHandle;
  
  private boolean attempted;
  
  private boolean acknowledged;
  
  private RendererNativeHandle(WinNT.HANDLE paramHANDLE, Function1<? super WinNT.HANDLE, Boolean> paramFunction1) {
    this.value = paramHANDLE;
    this.closeHandle = (Function1)paramFunction1;
  }
  
  public final WinNT.HANDLE getValue() {
    return this.value;
  }
  
  public final boolean getClosed() {
    return this.acknowledged;
  }
  
  public final synchronized void close() {
    if (!this.attempted) {
      this.attempted = true;
      this.acknowledged = ((Boolean)this.closeHandle.invoke(this.value)).booleanValue();
    } 
    if (!this.acknowledged) {
      String str = "Renderer native handle closure was not acknowledged.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  private static final boolean _init_$lambda$0(WinNT.HANDLE paramHANDLE) {
    Intrinsics.checkNotNullParameter(paramHANDLE, "it");
    return Kernel32.INSTANCE.CloseHandle(paramHANDLE);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererNativeHandle.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */