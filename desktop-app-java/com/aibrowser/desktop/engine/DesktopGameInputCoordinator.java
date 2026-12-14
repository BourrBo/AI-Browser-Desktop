package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\002\b\003\n\002\020\013\n\002\b\n\n\002\030\002\n\000\b\001\030\000 \0262\0020\001:\001\026B1\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0030\005\022\022\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007¢\006\004\b\n\020\013J.\020\016\032\0020\r2\006\020\017\032\0020\0032\006\020\020\032\0020\r2\006\020\021\032\0020\0032\006\020\022\032\0020\0032\006\020\023\032\0020\rJ \020\024\032\0020\r2\006\020\017\032\0020\0032\006\020\020\032\0020\r2\006\020\021\032\0020\003H\002J\006\020\025\032\0020\tR\016\020\002\032\0020\003X\004¢\006\002\n\000R\024\020\004\032\b\022\004\022\0020\0030\005X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007X\004¢\006\002\n\000R\016\020\f\032\0020\rX\016¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopGameInputCoordinator;", "", "sessionId", "", "currentUrl", "Lkotlin/Function0;", "onChanged", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/engine/DesktopGameInputEvent;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "locked", "", "onQuery", "eventSessionId", "mainFrame", "frameUrl", "message", "persistent", "matchesCurrentFrame", "reset", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopGameInputCoordinator {
  private final String sessionId;
  
  private final Function0<String> currentUrl;
  
  private final Function1<DesktopGameInputEvent, Unit> onChanged;
  
  private boolean locked;
  
  public DesktopGameInputCoordinator(String paramString, Function0<String> paramFunction0, Function1<? super DesktopGameInputEvent, Unit> paramFunction1) {
    this.sessionId = paramString;
    this.currentUrl = paramFunction0;
    this.onChanged = (Function1)paramFunction1;
  }
  
  public final synchronized void reset() {}
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\004\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\005XT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopGameInputCoordinator$Companion;", "", "<init>", "()V", "ENTERED", "", "EXITED", "NOT_SUPPORTED", "FAILED", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopGameInputCoordinator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */