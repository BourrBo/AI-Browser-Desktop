package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;

@DebugMetadata(f = "AI", l = {3168, 3178, 3188, 3194, 3202}, nl = {3171, 3179, 3180, 3197, 3211}, i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "Z$1"}, n = {"success", "success", "oldSessions", "joined", "success", "oldSessions", "renderer", "resettable", "joined", "success", "oldSessions", "renderer", "joined", "rendererReleased", "success", "oldSessions", "renderer", "joined", "rendererReleased", "sessionsReleased"}, m = "closeForReset$AI_Browser_desktop_app", c = "com.aibrowser.desktop.DesktopBrowserController", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopBrowserController$closeForReset$1 extends ContinuationImpl {
  Ref.BooleanRef L$0$5f790d9c;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  boolean Z$0;
  
  boolean Z$1;
  
  int I$0;
  
  int label;
  
  DesktopBrowserController$closeForReset$1(Continuation<? super DesktopBrowserController$closeForReset$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopBrowserController.this.closeForReset$AI_Browser_desktop_app((Continuation<? super Boolean>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$closeForReset$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */