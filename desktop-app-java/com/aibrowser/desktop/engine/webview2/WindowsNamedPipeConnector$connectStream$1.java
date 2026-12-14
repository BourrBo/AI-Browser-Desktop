package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;

@DebugMetadata(f = "AI", l = {38, 41}, nl = {41, 43}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"open", "connected", "open", "connected"}, m = "connectStream", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class WindowsNamedPipeConnector$connectStream$1<T extends AutoCloseable> extends ContinuationImpl {
  Function0 L$0$5f790d9c;
  
  Object L$1;
  
  int label;
  
  WindowsNamedPipeConnector$connectStream$1(Continuation<? super WindowsNamedPipeConnector$connectStream$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return WindowsNamedPipeConnector.access$connectStream(WindowsNamedPipeConnector.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsNamedPipeConnector$connectStream$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */