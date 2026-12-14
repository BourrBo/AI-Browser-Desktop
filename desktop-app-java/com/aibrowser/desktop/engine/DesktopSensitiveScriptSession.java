package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\013\n\002\b\005\n\002\020\016\n\002\b\002\n\002\020\002\n\002\b\002\bf\030\0002\0020\001J\036\020\002\032\004\030\0010\0032\f\020\004\032\b\022\004\022\0020\0060\005H@¢\006\002\020\007J\b\020\b\032\0020\006H\026JB\020\t\032\0020\0062\006\020\n\032\0020\0032\006\020\013\032\0020\f2\006\020\r\032\0020\f2\f\020\016\032\b\022\004\022\0020\0170\0052\f\020\004\032\b\022\004\022\0020\0060\005H¦@¢\006\002\020\020¨\006\021À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopSensitiveScriptSession;", "", "captureSensitiveTarget", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;", "isCurrent", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateSensitiveScript", "executeSensitiveScript", "target", "script", "", "origin", "onCancellation", "", "(Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public interface DesktopSensitiveScriptSession {
  default Object captureSensitiveTarget(Function0<Boolean> paramFunction0, Continuation<? super DesktopSensitiveTarget> paramContinuation) {
    return null;
  }
  
  default boolean invalidateSensitiveScript() {
    return false;
  }
  
  Object executeSensitiveScript(DesktopSensitiveTarget paramDesktopSensitiveTarget, String paramString1, String paramString2, Function0<Unit> paramFunction0, Function0<Boolean> paramFunction01, Continuation<? super Boolean> paramContinuation);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopSensitiveScriptSession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */