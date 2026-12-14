package com.aibrowser.desktop.document;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(f = "AI", l = {76, 78}, nl = {77, 76}, i = {0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1", "L$3"}, n = {"source", "temporary", "source", "temporary", "response"}, m = "executeDownload", c = "com.aibrowser.desktop.document.DesktopPdfDownloader", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
final class DesktopPdfDownloader$executeDownload$1 extends ContinuationImpl {
  Object L$0;
  
  Object L$1;
  
  Object L$2;
  
  Object L$3;
  
  Object L$4;
  
  int label;
  
  DesktopPdfDownloader$executeDownload$1(Continuation<? super DesktopPdfDownloader$executeDownload$1> paramContinuation) {
    super(paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    this.result = paramObject;
    this.label |= Integer.MIN_VALUE;
    return DesktopPdfDownloader.access$executeDownload(DesktopPdfDownloader.this, null, null, (Continuation)this);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader$executeDownload$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */