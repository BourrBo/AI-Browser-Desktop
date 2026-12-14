package com.aibrowser.desktop.ai;

import com.google.ai.edge.litertlm.Engine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {159, 49, 58}, nl = {160, 50, 58}, i = {0, 1, 2, 2, 2, 2}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "model", "candidate", "$this$prepare_u24lambda_u240_u240"}, m = "prepare", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopOfflineAiRuntime$prepare$1 extends ContinuationImpl {
  Mutex L$0$5f790d9c;
  
  Object L$1;
  
  Engine L$2$5f790d9c;
  
  Object L$3;
  
  int label;
  
  DesktopOfflineAiRuntime$prepare$1(Continuation<? super DesktopOfflineAiRuntime$prepare$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopOfflineAiRuntime.this.prepare((Continuation<? super Unit>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopOfflineAiRuntime$prepare$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */