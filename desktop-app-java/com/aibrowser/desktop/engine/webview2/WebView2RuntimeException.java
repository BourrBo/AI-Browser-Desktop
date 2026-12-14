package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopRendererFailure;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\003\n\002\b\006\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002B#\022\006\020\003\032\0020\004\022\006\020\005\032\0020\006\022\n\b\002\020\007\032\004\030\0010\b¢\006\004\b\t\020\nB\035\b\026\022\006\020\005\032\0020\006\022\n\b\002\020\007\032\004\030\0010\b¢\006\004\b\t\020\013R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\f\020\rÊ\001\f\b\017\022\b\b\020\022\004\b\003\020\000¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "failure", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "message", "", "cause", "", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopRendererFailure;Ljava/lang/String;Ljava/lang/Throwable;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getFailure", "()Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2RuntimeException extends IllegalStateException {
  private final DesktopRendererFailure failure;
  
  public WebView2RuntimeException(DesktopRendererFailure paramDesktopRendererFailure, String paramString, Throwable paramThrowable) {
    super(paramString, paramThrowable);
    this.failure = paramDesktopRendererFailure;
  }
  
  public final DesktopRendererFailure getFailure() {
    return this.failure;
  }
  
  public WebView2RuntimeException(String paramString, Throwable paramThrowable) {
    this(new DesktopRendererFailure(DesktopRendererFailure.Category.RUNTIME_DAMAGED, false), paramString, paramThrowable);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2RuntimeException.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */