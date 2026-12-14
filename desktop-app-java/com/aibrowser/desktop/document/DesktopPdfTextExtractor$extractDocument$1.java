package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {31}, nl = {32}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"document", "pageCount"}, m = "extractDocument", c = "com.aibrowser.desktop.document.DesktopPdfTextExtractor", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfTextExtractor$extractDocument$1 extends ContinuationImpl {
  Object L$0;
  
  int I$0;
  
  int label;
  
  DesktopPdfTextExtractor$extractDocument$1(Continuation<? super DesktopPdfTextExtractor$extractDocument$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfTextExtractor.access$extractDocument(DesktopPdfTextExtractor.this, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfTextExtractor$extractDocument$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */