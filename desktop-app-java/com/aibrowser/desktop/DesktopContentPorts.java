package com.aibrowser.desktop;

import com.aibrowser.desktop.ai.DesktopAiRuntime;
import com.aibrowser.desktop.document.DesktopPdfContextProvider;
import com.aibrowser.desktop.document.DesktopPdfSourceResolver;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\t\n\002\030\002\n\000\b\001\030\0002\0020\001B%\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007¢\006\004\b\b\020\tR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/DesktopContentPorts;", "", "pdfSourceResolver", "Lcom/aibrowser/desktop/document/DesktopPdfSourceResolver;", "pdfContextProvider", "Lcom/aibrowser/desktop/document/DesktopPdfContextProvider;", "aiRuntime", "Lcom/aibrowser/desktop/ai/DesktopAiRuntime;", "<init>", "(Lcom/aibrowser/desktop/document/DesktopPdfSourceResolver;Lcom/aibrowser/desktop/document/DesktopPdfContextProvider;Lcom/aibrowser/desktop/ai/DesktopAiRuntime;)V", "getPdfSourceResolver", "()Lcom/aibrowser/desktop/document/DesktopPdfSourceResolver;", "getPdfContextProvider", "()Lcom/aibrowser/desktop/document/DesktopPdfContextProvider;", "getAiRuntime", "()Lcom/aibrowser/desktop/ai/DesktopAiRuntime;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopContentPorts {
  private final DesktopPdfSourceResolver pdfSourceResolver;
  
  private final DesktopPdfContextProvider pdfContextProvider;
  
  private final DesktopAiRuntime aiRuntime;
  
  private DesktopContentPorts(DesktopPdfSourceResolver paramDesktopPdfSourceResolver, DesktopPdfContextProvider paramDesktopPdfContextProvider, DesktopAiRuntime paramDesktopAiRuntime) {
    this.pdfSourceResolver = paramDesktopPdfSourceResolver;
    this.pdfContextProvider = paramDesktopPdfContextProvider;
    this.aiRuntime = paramDesktopAiRuntime;
  }
  
  public final DesktopPdfSourceResolver getPdfSourceResolver() {
    return this.pdfSourceResolver;
  }
  
  public final DesktopPdfContextProvider getPdfContextProvider() {
    return this.pdfContextProvider;
  }
  
  public final DesktopAiRuntime getAiRuntime() {
    return this.aiRuntime;
  }
  
  public DesktopContentPorts() {
    this(null, null, null, 7);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopContentPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */