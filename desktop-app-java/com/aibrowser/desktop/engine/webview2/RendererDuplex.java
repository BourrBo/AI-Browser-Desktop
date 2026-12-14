package com.aibrowser.desktop.engine.webview2;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\002\b\007\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002B'\022\006\020\003\032\0020\004\022\006\020\005\032\0020\006\022\016\b\002\020\007\032\b\022\004\022\0020\t0\b¢\006\004\b\n\020\013J\b\020\022\032\0020\tH\026R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\f\020\rR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\016\020\017R\024\020\007\032\b\022\004\022\0020\t0\bX\004¢\006\002\n\000R\016\020\020\032\0020\021X\004¢\006\002\n\000Ê\001\f\b\024\022\b\b\025\022\004\b\003\020\000¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "closeAction", "Lkotlin/Function0;", "", "<init>", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lkotlin/jvm/functions/Function0;)V", "getInput", "()Ljava/io/InputStream;", "getOutput", "()Ljava/io/OutputStream;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "close", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class RendererDuplex implements AutoCloseable {
  private final InputStream input;
  
  private final OutputStream output;
  
  private final Function0<Unit> closeAction;
  
  private final AtomicBoolean closed;
  
  public RendererDuplex(InputStream paramInputStream, OutputStream paramOutputStream, Function0<Unit> paramFunction0) {
    this.input = paramInputStream;
    this.output = paramOutputStream;
    this.closeAction = paramFunction0;
    this.closed = new AtomicBoolean();
  }
  
  public final InputStream getInput() {
    return this.input;
  }
  
  public final OutputStream getOutput() {
    return this.output;
  }
  
  public final void close() {
    if (this.closed.compareAndSet(false, true))
      this.closeAction.invoke(); 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\RendererDuplex.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */