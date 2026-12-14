package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {20}, nl = {19}, i = {0, 0}, s = {"L$0", "L$2"}, n = {"pdf", "document"}, m = "extract", c = "com.aibrowser.desktop.document.DesktopPdfTextExtractor", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfTextExtractor$extract$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  int label;
  
  DesktopPdfTextExtractor$extract$1(Continuation<? super DesktopPdfTextExtractor$extract$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfTextExtractor.this.extract(null, (Continuation<? super PdfEmbeddedText>)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfTextExtractor$extract$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */