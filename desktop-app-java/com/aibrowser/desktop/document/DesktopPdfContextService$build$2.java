package com.aibrowser.desktop.document;

import java.net.URI;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {47}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.document.DesktopPdfContextService$build$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/document/PdfDocumentContext;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopPdfContextService$build$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object> {
  private int label;
  
  DesktopPdfContextService$build$2(URI paramURI, Function1<? super PdfContextProgress, Unit> paramFunction1, Continuation<? super DesktopPdfContextService$build$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        return (BuildersKt.withContext((CoroutineContext)DesktopPdfContextService.access$getWorkerDispatcher$p(DesktopPdfContextService.this), new Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object>(this.$source, this.$onProgress, null) {
              private int label;
              
              public final Object invokeSuspend(Object param1Object) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                  case 0:
                    ResultKt.throwOnFailure(param1Object);
                    this.label = 1;
                    return (DesktopPdfContextService.access$buildWithinDeadline(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)this) == object) ? object : DesktopPdfContextService.access$buildWithinDeadline(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)this);
                  case 1:
                    ResultKt.throwOnFailure(param1Object);
                    return param1Object;
                } 
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
              }
              
              public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                return (Continuation)new Function2<>(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)param1Continuation);
              }
            }(Continuation)this) == object) ? object : BuildersKt.withContext((CoroutineContext)DesktopPdfContextService.access$getWorkerDispatcher$p(DesktopPdfContextService.this), new Function2<CoroutineScope, Continuation<? super PdfDocumentContext>, Object>(this.$source, this.$onProgress, null) {
              private int label;
              
              public final Object invokeSuspend(Object param1Object) {
                Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                  case 0:
                    ResultKt.throwOnFailure(param1Object);
                    this.label = 1;
                    return (DesktopPdfContextService.access$buildWithinDeadline(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)this) == object) ? object : DesktopPdfContextService.access$buildWithinDeadline(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)this);
                  case 1:
                    ResultKt.throwOnFailure(param1Object);
                    return param1Object;
                } 
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
              }
              
              public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                return (Continuation)new Function2<>(DesktopPdfContextService.this, this.$source, this.$onProgress, (Continuation)param1Continuation);
              }
            }(Continuation)this);
      case 1:
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopPdfContextService$build$2(this.$source, this.$onProgress, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextService$build$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */