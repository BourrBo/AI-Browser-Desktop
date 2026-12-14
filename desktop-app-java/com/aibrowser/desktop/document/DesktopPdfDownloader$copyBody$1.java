package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {127}, nl = {126}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$3", "L$5"}, n = {"body", "temporary", "input", "output"}, m = "copyBody", c = "com.aibrowser.desktop.document.DesktopPdfDownloader", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfDownloader$copyBody$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  Object L$5;
  
  int label;
  
  DesktopPdfDownloader$copyBody$1(Continuation<? super DesktopPdfDownloader$copyBody$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfDownloader.access$copyBody(DesktopPdfDownloader.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader$copyBody$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */