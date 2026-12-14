package com.aibrowser.desktop;

import com.aibrowser.desktop.diagnostics.DesktopCrashReporter;
import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.engine.DesktopRendererFactory;
import com.aibrowser.desktop.engine.DesktopRendererLaunchPolicy;
import com.aibrowser.desktop.engine.JcefBrowserEngine;
import com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine;
import com.aibrowser.desktop.model.DesktopSettings;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\013\n\002\030\002\n\000\b\001\030\0002\0020\001B/\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007\022\b\b\002\020\b\032\0020\t¢\006\004\b\n\020\013R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\016\020\017R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\020\020\021R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\022\020\023Ê\001\f\b\025\022\b\b\026\022\004\b\003\020\000¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/DesktopRendererPorts;", "", "launchPolicy", "Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "factory", "Lcom/aibrowser/desktop/engine/DesktopRendererFactory;", "crashReporter", "Lcom/aibrowser/desktop/diagnostics/DesktopCrashReporter;", "initializationDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;Lcom/aibrowser/desktop/engine/DesktopRendererFactory;Lcom/aibrowser/desktop/diagnostics/DesktopCrashReporter;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getLaunchPolicy", "()Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "getFactory", "()Lcom/aibrowser/desktop/engine/DesktopRendererFactory;", "getCrashReporter", "()Lcom/aibrowser/desktop/diagnostics/DesktopCrashReporter;", "getInitializationDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRendererPorts {
  private final DesktopRendererLaunchPolicy launchPolicy;
  
  private final DesktopRendererFactory factory;
  
  private final DesktopCrashReporter crashReporter;
  
  private final CoroutineDispatcher initializationDispatcher;
  
  private DesktopRendererPorts(DesktopRendererLaunchPolicy paramDesktopRendererLaunchPolicy, DesktopRendererFactory paramDesktopRendererFactory, DesktopCrashReporter paramDesktopCrashReporter, CoroutineDispatcher paramCoroutineDispatcher) {
    this.launchPolicy = paramDesktopRendererLaunchPolicy;
    this.factory = paramDesktopRendererFactory;
    this.crashReporter = paramDesktopCrashReporter;
    this.initializationDispatcher = paramCoroutineDispatcher;
  }
  
  public final DesktopRendererLaunchPolicy getLaunchPolicy() {
    return this.launchPolicy;
  }
  
  public final DesktopRendererFactory getFactory() {
    return this.factory;
  }
  
  public final DesktopCrashReporter getCrashReporter() {
    return this.crashReporter;
  }
  
  public final CoroutineDispatcher getInitializationDispatcher() {
    return this.initializationDispatcher;
  }
  
  public DesktopRendererPorts() {
    this(null, null, null, null, 15);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopRendererPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */