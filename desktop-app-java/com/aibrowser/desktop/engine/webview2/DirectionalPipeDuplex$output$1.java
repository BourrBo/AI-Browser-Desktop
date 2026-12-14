package com.aibrowser.desktop.engine.webview2;

import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\037\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\020\b\n\000\n\002\020\022\n\002\b\004*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J \020\002\032\0020\0032\006\020\006\032\0020\0072\006\020\b\032\0020\0052\006\020\t\032\0020\005H\026J\b\020\n\032\0020\003H\026¨\006\013"}, d2 = {"com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex$output$1", "Ljava/io/OutputStream;", "write", "", "value", "", "bytes", "", "offset", "length", "close", "AI Browser:desktop-app"})
public final class DirectionalPipeDuplex$output$1 extends OutputStream {
  public final void write(int paramInt) {
    DirectionalPipeDuplex.access$getCommands$p(DirectionalPipeDuplex.this).write(paramInt);
  }
  
  public final void write(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "bytes");
    DirectionalPipeDuplex.access$getCommands$p(DirectionalPipeDuplex.this).write(paramArrayOfbyte, paramInt1, paramInt2);
  }
  
  public final void close() {
    DirectionalPipeDuplex.access$closeFiles(DirectionalPipeDuplex.this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\DirectionalPipeDuplex$output$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */