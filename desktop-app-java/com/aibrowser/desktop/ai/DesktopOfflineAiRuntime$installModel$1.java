package com.aibrowser.desktop.ai;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {104}, nl = {129}, i = {}, s = {}, n = {}, m = "installModel", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopOfflineAiRuntime$installModel$1 extends ContinuationImpl {
  int label;
  
  DesktopOfflineAiRuntime$installModel$1(Continuation<? super DesktopOfflineAiRuntime$installModel$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopOfflineAiRuntime.access$installModel(DesktopOfflineAiRuntime.this, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopOfflineAiRuntime$installModel$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */