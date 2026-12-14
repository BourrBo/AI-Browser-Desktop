package com.aibrowser.desktop.engine.webview2;

import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\020\013\n\002\b\007\b\002\030\0002\0020\001B\025\022\f\020\002\032\b\022\004\022\0020\0040\003¢\006\004\b\005\020\006J\006\020\020\032\0020\004J\006\020\021\032\0020\004R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\034\020\t\032\020\022\f\022\n \f*\004\030\0010\0130\0130\nX\004¢\006\002\n\000R\021\020\r\032\0020\0138F¢\006\006\032\004\b\016\020\017¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "", "revoke", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "acknowledgement", "Ljava/util/concurrent/FutureTask;", "", "kotlin.jvm.PlatformType", "invalidating", "getInvalidating", "()Z", "requestInvalidation", "invalidate", "AI Browser:desktop-app"})
final class SensitiveHandoff {
  private final Function0<Unit> revoke;
  
  private final AtomicBoolean started;
  
  private final FutureTask<Boolean> acknowledgement;
  
  public SensitiveHandoff(Function0<Unit> paramFunction0) {
    this.revoke = paramFunction0;
    this.started = new AtomicBoolean();
    this.acknowledgement = new FutureTask<>(this::acknowledgement$lambda$0);
  }
  
  public final boolean getInvalidating() {
    return (this.started.get() && !this.acknowledgement.isDone());
  }
  
  public final void requestInvalidation() {
    this.started.set(true);
  }
  
  public final void invalidate() {
    requestInvalidation();
    this.acknowledgement.run();
    Intrinsics.checkNotNullExpressionValue(this.acknowledgement.get(2L, TimeUnit.SECONDS), "get(...)");
    if (!this.acknowledgement.get(2L, TimeUnit.SECONDS).booleanValue())
      throw new IllegalStateException("Check failed."); 
  }
  
  private static final Boolean acknowledgement$lambda$0(SensitiveHandoff paramSensitiveHandoff) {
    paramSensitiveHandoff.revoke.invoke();
    return Boolean.TRUE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$SensitiveHandoff.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */