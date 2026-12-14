package com.aibrowser.desktop.document;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {61}, nl = {62}, i = {0, 0}, s = {"L$0", "I$0"}, n = {"temporary", "completed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.document.DesktopPdfDownloader$download$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/document/DownloadedPdf;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopPdfDownloader$download$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadedPdf>, Object> {
  private Object L$0;
  
  private int I$0;
  
  private int label;
  
  DesktopPdfDownloader$download$2(URI paramURI, Continuation<? super DesktopPdfDownloader$download$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Path path;
    int i;
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        DesktopPdfDownloader.access$validateSource(DesktopPdfDownloader.this, this.$source);
        Files.createDirectories(DesktopPdfDownloader.access$getTemporaryDirectory$p(DesktopPdfDownloader.this), (FileAttribute<?>[])new FileAttribute[0]);
        path = Files.createTempFile(DesktopPdfDownloader.access$getTemporaryDirectory$p(DesktopPdfDownloader.this), "ai-pdf-", ".pdf", (FileAttribute<?>[])new FileAttribute[0]);
        i = 0;
        try {
          Intrinsics.checkNotNull(path);
          this.L$0 = path;
          this.I$0 = 0;
          this.label = 1;
          if (DesktopPdfDownloader.access$executeDownload(DesktopPdfDownloader.this, this.$source, path, (Continuation)this) == object)
            return object; 
          paramObject = DesktopPdfDownloader.access$executeDownload(DesktopPdfDownloader.this, this.$source, path, (Continuation)this);
        } finally {
          if (!i)
            Files.deleteIfExists(path); 
        } 
        return paramObject;
      case 1:
        i = this.I$0;
        path = (Path)this.L$0;
        ResultKt.throwOnFailure(paramObject);
        paramObject = paramObject;
        i = 1;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopPdfDownloader$download$2(this.$source, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader$download$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */