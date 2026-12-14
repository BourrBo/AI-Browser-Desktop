package com.aibrowser.desktop.engine.webview2;

import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\037\n\000\n\002\030\002\n\000\n\002\020\b\n\000\n\002\020\022\n\002\b\003\n\002\020\002\n\000*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026J \020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0032\006\020\007\032\0020\003H\026J\b\020\b\032\0020\tH\026¨\006\n"}, d2 = {"com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex$input$1", "Ljava/io/InputStream;", "read", "", "bytes", "", "offset", "length", "close", "", "AI Browser:desktop-app"})
public final class DirectionalPipeDuplex$input$1 extends InputStream {
  public final int read() {
    return DirectionalPipeDuplex.access$getEvents$p(DirectionalPipeDuplex.this).read();
  }
  
  public final int read(byte[] paramArrayOfbyte, int paramInt1, int paramInt2) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "bytes");
    return DirectionalPipeDuplex.access$getEvents$p(DirectionalPipeDuplex.this).read(paramArrayOfbyte, paramInt1, paramInt2);
  }
  
  public final void close() {
    DirectionalPipeDuplex.access$closeFiles(DirectionalPipeDuplex.this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\DirectionalPipeDuplex$input$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */