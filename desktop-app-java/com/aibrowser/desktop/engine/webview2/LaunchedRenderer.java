package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.webview2.protocol.RendererBootstrap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0202\b\020\021\032\004\030\0010\001HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\025HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\000¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;", "", "process", "Ljava/lang/Process;", "bootstrap", "Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;", "<init>", "(Ljava/lang/Process;Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;)V", "getProcess", "()Ljava/lang/Process;", "getBootstrap", "()Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class LaunchedRenderer {
  private final Process process;
  
  private final RendererBootstrap bootstrap;
  
  public LaunchedRenderer(Process paramProcess, RendererBootstrap paramRendererBootstrap) {
    this.process = paramProcess;
    this.bootstrap = paramRendererBootstrap;
  }
  
  public final Process getProcess() {
    return this.process;
  }
  
  public final RendererBootstrap getBootstrap() {
    return this.bootstrap;
  }
  
  public final String toString() {
    return "LaunchedRenderer(process=" + this.process + ", bootstrap=" + this.bootstrap + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.process.hashCode()) * 31 + this.bootstrap.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof LaunchedRenderer))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.process, ((LaunchedRenderer)paramObject).process) ? false : (!!Intrinsics.areEqual(this.bootstrap, ((LaunchedRenderer)paramObject).bootstrap));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\LaunchedRenderer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */