package com.aibrowser.desktop;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\002\b\004\n\002\030\002\n\002\b\002\b\002\030\0002\0060\001j\002`\002B!\022\f\020\003\032\b\022\004\022\0020\0050\004\022\n\020\006\032\0060\001j\002`\002¢\006\004\b\007\020\bJ\b\020\013\032\0020\005H\026R\024\020\003\032\b\022\004\022\0020\0050\004X\004¢\006\002\n\000R\022\020\006\032\0060\001j\002`\002X\004¢\006\002\n\000R\016\020\t\032\0020\nX\004¢\006\002\n\000¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/DesktopOwnedFileDialogs$Operation;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "dispose", "Lkotlin/Function0;", "", "lease", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/AutoCloseable;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "close", "AI Browser:desktop-app"})
final class Operation implements AutoCloseable {
  private final Function0<Unit> dispose;
  
  private final AutoCloseable lease;
  
  private final AtomicBoolean closed;
  
  public Operation(Function0<Unit> paramFunction0, AutoCloseable paramAutoCloseable) {
    this.dispose = paramFunction0;
    this.lease = paramAutoCloseable;
    this.closed = new AtomicBoolean();
  }
  
  public final void close() {
    if (this.closed.compareAndSet(false, true))
      try {
        this.dispose.invoke();
        return;
      } finally {
        this.lease.close();
      }  
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopOwnedFileDialogs$Operation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */