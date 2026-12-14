package com.aibrowser.desktop;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\000\n\000\n\002\020\013\n\000\n\002\020#\n\002\030\002\n\002\b\003\n\002\020\002\n\002\b\005\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002:\001\025B\031\022\020\020\003\032\f\022\b\022\0060\001j\002`\0020\004¢\006\004\b\005\020\006J-\020\016\032\002H\017\"\004\b\000\020\0172\f\020\020\032\b\022\004\022\0020\0210\0042\f\020\022\032\b\022\004\022\002H\0170\004¢\006\002\020\023J\b\020\024\032\0020\021H\026R\030\020\003\032\f\022\b\022\0060\001j\002`\0020\004X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\016\020\t\032\0020\nX\016¢\006\002\n\000R\024\020\013\032\b\022\004\022\0020\r0\fX\004¢\006\002\n\000Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\000¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/DesktopOwnedFileDialogs;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "acquire", "Lkotlin/Function0;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "monitor", "", "closed", "", "operations", "", "Lcom/aibrowser/desktop/DesktopOwnedFileDialogs$Operation;", "show", "T", "dispose", "", "action", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "close", "Operation", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopOwnedFileDialogs implements AutoCloseable {
  private final Function0<AutoCloseable> acquire;
  
  private final Object monitor;
  
  private boolean closed;
  
  private final Set<Operation> operations;
  
  public DesktopOwnedFileDialogs(Function0<? extends AutoCloseable> paramFunction0) {
    this.acquire = (Function0)paramFunction0;
    this.monitor = new Object();
    this.operations = new LinkedHashSet<>();
  }
  
  public final <T> T show(Function0<Unit> paramFunction0, Function0<? extends T> paramFunction01) {
    Intrinsics.checkNotNullParameter(paramFunction0, "dispose");
    Intrinsics.checkNotNullParameter(paramFunction01, "action");
    Operation operation = null;
    try {
      synchronized (this.monitor) {
        if (!(!this.closed ? 1 : 0))
          throw new IllegalStateException("Check failed."); 
      } 
      AutoCloseable autoCloseable = (AutoCloseable)this.acquire.invoke();
      operation = new Operation(paramFunction0, autoCloseable);
      synchronized (this.monitor) {
        if (!(!this.closed ? 1 : 0))
          throw new IllegalStateException("Check failed."); 
        this.operations.add(operation);
      } 
      Object object = paramFunction01.invoke();
      Operation operation1 = operation;
      return (T)object;
    } finally {
      Operation operation1;
      if ((operation1 = operation) == null) {
        paramFunction0.invoke();
      } else {
        try {
          operation1.close();
        } finally {
          synchronized (this.monitor) {
            this.operations.remove(operation1);
          } 
        } 
      } 
    } 
  }
  
  public final void close() {
    synchronized (this.monitor) {
      this.closed = true;
      List<?> list2 = CollectionsKt.toList(this.operations);
      this.operations.clear();
      List<?> list1 = list2;
    } 
    List<?> list = list1;
    boolean bool = false;
    Iterator<?> iterator = (list = list).iterator();
    while (iterator.hasNext()) {
      Object object = list = (List<?>)iterator.next();
      DesktopOwnedFileDialogs desktopOwnedFileDialogs = this;
      try {
        object.close();
        Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.isFailure-impl(object))
        bool = true; 
    } 
    if (!(!bool ? 1 : 0)) {
      String str = "Owned dialog disposal failed.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\002\b\004\n\002\030\002\n\002\b\002\b\002\030\0002\0060\001j\002`\002B!\022\f\020\003\032\b\022\004\022\0020\0050\004\022\n\020\006\032\0060\001j\002`\002¢\006\004\b\007\020\bJ\b\020\013\032\0020\005H\026R\024\020\003\032\b\022\004\022\0020\0050\004X\004¢\006\002\n\000R\022\020\006\032\0060\001j\002`\002X\004¢\006\002\n\000R\016\020\t\032\0020\nX\004¢\006\002\n\000¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/DesktopOwnedFileDialogs$Operation;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "dispose", "Lkotlin/Function0;", "", "lease", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/AutoCloseable;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "close", "AI Browser:desktop-app"})
  private static final class Operation implements AutoCloseable {
    private final Function0<Unit> dispose;
    
    private final AutoCloseable lease;
    
    private final AtomicBoolean closed;
    
    public Operation(Function0<Unit> param1Function0, AutoCloseable param1AutoCloseable) {
      this.dispose = param1Function0;
      this.lease = param1AutoCloseable;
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
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopOwnedFileDialogs.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */