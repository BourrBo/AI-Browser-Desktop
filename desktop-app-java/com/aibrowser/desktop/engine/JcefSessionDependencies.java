package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\002\b\r\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B+\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\022\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007¢\006\004\b\n\020\013J\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\005HÆ\003J\025\020\024\032\016\022\004\022\0020\b\022\004\022\0020\t0\007HÆ\003J3\020\025\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\024\b\002\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007HÆ\001J\024\020\026\032\0020\0272\b\020\030\032\004\030\0010\001HÖ\004J\n\020\031\032\0020\032HÖ\004J\n\020\033\032\0020\034HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\016\020\017R\035\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007¢\006\b\n\000\032\004\b\020\020\021¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefSessionDependencies;", "", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "popups", "Lcom/aibrowser/desktop/engine/JcefPopupRegistry;", "onClosed", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/engine/JcefBrowserSession;", "", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Lcom/aibrowser/desktop/engine/JcefPopupRegistry;Lkotlin/jvm/functions/Function1;)V", "getListener", "()Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "getPopups", "()Lcom/aibrowser/desktop/engine/JcefPopupRegistry;", "getOnClosed", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class JcefSessionDependencies {
  private final DesktopBrowserListener listener;
  
  private final JcefPopupRegistry popups;
  
  private final Function1<JcefBrowserSession, Unit> onClosed;
  
  public JcefSessionDependencies(DesktopBrowserListener paramDesktopBrowserListener, JcefPopupRegistry paramJcefPopupRegistry, Function1<? super JcefBrowserSession, Unit> paramFunction1) {
    this.listener = paramDesktopBrowserListener;
    this.popups = paramJcefPopupRegistry;
    this.onClosed = (Function1)paramFunction1;
  }
  
  public final DesktopBrowserListener getListener() {
    return this.listener;
  }
  
  public final JcefPopupRegistry getPopups() {
    return this.popups;
  }
  
  public final Function1<JcefBrowserSession, Unit> getOnClosed() {
    return this.onClosed;
  }
  
  public final String toString() {
    return "JcefSessionDependencies(listener=" + this.listener + ", popups=" + this.popups + ", onClosed=" + this.onClosed + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.listener.hashCode()) * 31 + this.popups.hashCode()) * 31 + this.onClosed.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof JcefSessionDependencies))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.listener, ((JcefSessionDependencies)paramObject).listener) ? false : (!Intrinsics.areEqual(this.popups, ((JcefSessionDependencies)paramObject).popups) ? false : (!!Intrinsics.areEqual(this.onClosed, ((JcefSessionDependencies)paramObject).onClosed)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefSessionDependencies.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */