package com.aibrowser.desktop.document;

import java.net.URI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\002\b\002\bà\001\030\0002\0020\001J*\020\002\032\0020\0032\006\020\004\032\0020\0052\022\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007H¦@¢\006\002\020\n¨\006\013À\006\003"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfContextProvider;", "", "build", "Lcom/aibrowser/desktop/document/PdfDocumentContext;", "source", "Ljava/net/URI;", "onProgress", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/document/PdfContextProgress;", "", "(Ljava/net/URI;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public interface DesktopPdfContextProvider {
  Object build(URI paramURI, Function1<? super PdfContextProgress, Unit> paramFunction1, Continuation<? super PdfDocumentContext> paramContinuation);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */