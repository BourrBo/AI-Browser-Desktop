package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\002\n\002\b\004\n\002\020\013\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B#\022\f\020\002\032\b\022\004\022\0020\0040\003\022\f\020\005\032\b\022\004\022\0020\0040\003¢\006\004\b\006\020\007J\006\020\b\032\0020\tR\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\024\020\005\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000Ê\001\f\b\013\022\b\b\f\022\004\b\003\020\002¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefResetQuiescence;", "", "retireSessions", "Lkotlin/Function0;", "", "dispose", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "closeForReset", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class JcefResetQuiescence {
  private final Function0<Unit> retireSessions;
  
  private final Function0<Unit> dispose;
  
  public JcefResetQuiescence(Function0<Unit> paramFunction01, Function0<Unit> paramFunction02) {
    this.retireSessions = paramFunction01;
    this.dispose = paramFunction02;
  }
  
  public final boolean closeForReset() {
    try {
      this.retireSessions.invoke();
    } catch (Exception exception) {
    
    } finally {
      Function0<Unit> function0 = this.dispose;
      try {
        Result.constructor-impl(function0.invoke());
      } catch (Throwable throwable) {
        Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
    } 
    return false;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefResetQuiescence.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */