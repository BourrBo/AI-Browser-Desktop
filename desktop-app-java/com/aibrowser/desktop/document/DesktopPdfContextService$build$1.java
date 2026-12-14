package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {46}, nl = {49}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"source", "onProgress"}, m = "build", c = "com.aibrowser.desktop.document.DesktopPdfContextService", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfContextService$build$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  int label;
  
  DesktopPdfContextService$build$1(Continuation<? super DesktopPdfContextService$build$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfContextService.this.build(null, null, (Continuation<? super PdfDocumentContext>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextService$build$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */