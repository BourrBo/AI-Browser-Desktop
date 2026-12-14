package com.aibrowser.desktop.engine.webview2;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\007\n\002\030\002\n\000\n\002\020\002\n\000\b\002\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\006\020\020\032\0020\021J\b\020\022\032\0020\023H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\b\032\0020\tX\004¢\006\002\n\000R\021\020\n\032\0020\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\r\032\0020\003¢\006\b\n\000\032\004\b\016\020\017¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex;", "", "commands", "Ljava/io/OutputStream;", "events", "Ljava/io/InputStream;", "<init>", "(Ljava/io/OutputStream;Ljava/io/InputStream;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "input", "getInput", "()Ljava/io/InputStream;", "output", "getOutput", "()Ljava/io/OutputStream;", "asDuplex", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "closeFiles", "", "AI Browser:desktop-app"})
final class DirectionalPipeDuplex {
  private final OutputStream commands;
  
  private final InputStream events;
  
  private final AtomicBoolean closed;
  
  private final InputStream input;
  
  private final OutputStream output;
  
  public DirectionalPipeDuplex(OutputStream paramOutputStream, InputStream paramInputStream) {
    this.commands = paramOutputStream;
    this.events = paramInputStream;
    this.closed = new AtomicBoolean();
    this.input = new DirectionalPipeDuplex$input$1();
    this.output = new DirectionalPipeDuplex$output$1();
  }
  
  public final RendererDuplex asDuplex() {
    return new RendererDuplex(this.input, this.output, new DirectionalPipeDuplex$asDuplex$1(this));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\037\n\000\n\002\030\002\n\000\n\002\020\b\n\000\n\002\020\022\n\002\b\003\n\002\020\002\n\000*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026J \020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0032\006\020\007\032\0020\003H\026J\b\020\b\032\0020\tH\026¨\006\n"}, d2 = {"com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex$input$1", "Ljava/io/InputStream;", "read", "", "bytes", "", "offset", "length", "close", "", "AI Browser:desktop-app"})
  public static final class DirectionalPipeDuplex$input$1 extends InputStream {
    public final int read() {
      return DirectionalPipeDuplex.this.events.read();
    }
    
    public final int read(byte[] param1ArrayOfbyte, int param1Int1, int param1Int2) {
      Intrinsics.checkNotNullParameter(param1ArrayOfbyte, "bytes");
      return DirectionalPipeDuplex.this.events.read(param1ArrayOfbyte, param1Int1, param1Int2);
    }
    
    public final void close() {
      DirectionalPipeDuplex.access$closeFiles(DirectionalPipeDuplex.this);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\037\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\020\b\n\000\n\002\020\022\n\002\b\004*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J \020\002\032\0020\0032\006\020\006\032\0020\0072\006\020\b\032\0020\0052\006\020\t\032\0020\005H\026J\b\020\n\032\0020\003H\026¨\006\013"}, d2 = {"com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex$output$1", "Ljava/io/OutputStream;", "write", "", "value", "", "bytes", "", "offset", "length", "close", "AI Browser:desktop-app"})
  public static final class DirectionalPipeDuplex$output$1 extends OutputStream {
    public final void write(int param1Int) {
      DirectionalPipeDuplex.this.commands.write(param1Int);
    }
    
    public final void write(byte[] param1ArrayOfbyte, int param1Int1, int param1Int2) {
      Intrinsics.checkNotNullParameter(param1ArrayOfbyte, "bytes");
      DirectionalPipeDuplex.this.commands.write(param1ArrayOfbyte, param1Int1, param1Int2);
    }
    
    public final void close() {
      DirectionalPipeDuplex.access$closeFiles(DirectionalPipeDuplex.this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\DirectionalPipeDuplex.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */