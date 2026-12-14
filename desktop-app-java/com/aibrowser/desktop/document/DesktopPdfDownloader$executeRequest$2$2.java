package com.aibrowser.desktop.document;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000%\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J\030\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\007H\026J\030\020\b\032\0020\0032\006\020\004\032\0020\0052\006\020\t\032\0020\nH\026¨\006\013"}, d2 = {"com/aibrowser/desktop/document/DesktopPdfDownloader$executeRequest$2$2", "Lokhttp3/Callback;", "onFailure", "", "call", "Lokhttp3/Call;", "e", "Ljava/io/IOException;", "onResponse", "response", "Lokhttp3/Response;", "AI Browser:desktop-app"})
public final class DesktopPdfDownloader$executeRequest$2$2 implements Callback {
  DesktopPdfDownloader$executeRequest$2$2(CancellableContinuation<? super Response> paramCancellableContinuation) {}
  
  public final void onFailure(Call paramCall, IOException paramIOException) {
    Intrinsics.checkNotNullParameter(paramCall, "call");
    Intrinsics.checkNotNullParameter(paramIOException, "e");
    this.$continuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(paramIOException)));
  }
  
  public final void onResponse(Call paramCall, Response paramResponse) {
    Intrinsics.checkNotNullParameter(paramCall, "call");
    Intrinsics.checkNotNullParameter(paramResponse, "response");
    this.$continuation.resume(paramResponse, DesktopPdfDownloader$executeRequest$2$2$onResponse$1.INSTANCE);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPdfDownloader$executeRequest$2$2$onResponse$1 implements Function3<Throwable, Response, CoroutineContext, Unit> {
    public static final DesktopPdfDownloader$executeRequest$2$2$onResponse$1 INSTANCE = new DesktopPdfDownloader$executeRequest$2$2$onResponse$1();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader$executeRequest$2$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */