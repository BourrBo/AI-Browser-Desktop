package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {58, 60, 62}, nl = {59, 61, 72}, i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$4"}, n = {"source", "onProgress", "source", "onProgress", "downloaded", "source", "onProgress", "downloaded", "embedded"}, m = "buildWithinDeadline", c = "com.aibrowser.desktop.document.DesktopPdfContextService", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfContextService$buildWithinDeadline$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  PdfEmbeddedText L$4$5f790d9c;
  
  int label;
  
  DesktopPdfContextService$buildWithinDeadline$1(Continuation<? super DesktopPdfContextService$buildWithinDeadline$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfContextService.access$buildWithinDeadline(DesktopPdfContextService.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextService$buildWithinDeadline$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */