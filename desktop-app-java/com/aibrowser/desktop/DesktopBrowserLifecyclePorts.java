package com.aibrowser.desktop;

import com.aibrowser.desktop.storage.DesktopDirectories;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\b\007\n\002\030\002\n\000\b\001\030\0002\0020\001B!\022\016\b\002\020\002\032\b\022\004\022\0020\0040\003\022\b\b\002\020\005\032\0020\006¢\006\004\b\007\020\bR\027\020\002\032\b\022\004\022\0020\0040\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\013\020\fÊ\001\f\b\016\022\b\b\017\022\004\b\003\020\000¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserLifecyclePorts;", "", "clearSiteDataOnExit", "Lkotlin/Function0;", "", "controllerScope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/CoroutineScope;)V", "getClearSiteDataOnExit", "()Lkotlin/jvm/functions/Function0;", "getControllerScope", "()Lkotlinx/coroutines/CoroutineScope;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserLifecyclePorts {
  private final Function0<Unit> clearSiteDataOnExit;
  
  private final CoroutineScope controllerScope;
  
  private DesktopBrowserLifecyclePorts(Function0<Unit> paramFunction0, CoroutineScope paramCoroutineScope) {
    this.clearSiteDataOnExit = paramFunction0;
    this.controllerScope = paramCoroutineScope;
  }
  
  public final Function0<Unit> getClearSiteDataOnExit() {
    return this.clearSiteDataOnExit;
  }
  
  public final CoroutineScope getControllerScope() {
    return this.controllerScope;
  }
  
  public DesktopBrowserLifecyclePorts() {
    this(null, null, 3);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserLifecyclePorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */