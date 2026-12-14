package com.aibrowser.desktop.document;

import java.io.IOException;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\006\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\b1\030\0002\0020\001:\004\006\007\b\tB\021\b\004\022\006\020\002\032\0020\003¢\006\004\b\004\020\005\001\004\n\013\f\rÊ\001\f\b\017\022\b\b\020\022\004\b\003\020\000¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextException;", "Ljava/io/IOException;", "message", "", "<init>", "(Ljava/lang/String;)V", "UnsupportedSource", "DownloadRejected", "InvalidDocument", "TimedOut", "Lcom/aibrowser/desktop/document/PdfContextException$DownloadRejected;", "Lcom/aibrowser/desktop/document/PdfContextException$InvalidDocument;", "Lcom/aibrowser/desktop/document/PdfContextException$TimedOut;", "Lcom/aibrowser/desktop/document/PdfContextException$UnsupportedSource;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public abstract class PdfContextException extends IOException {
  private PdfContextException(String paramString) {
    super(paramString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\000\b\007\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005Ê\001\f\b\007\022\b\b\b\022\004\b\003\020\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextException$DownloadRejected;", "Lcom/aibrowser/desktop/document/PdfContextException;", "message", "", "<init>", "(Ljava/lang/String;)V", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class DownloadRejected extends PdfContextException {
    public DownloadRejected(String param1String) {
      super(param1String, (byte)0);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\000\b\007\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005Ê\001\f\b\007\022\b\b\b\022\004\b\003\020\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextException$InvalidDocument;", "Lcom/aibrowser/desktop/document/PdfContextException;", "message", "", "<init>", "(Ljava/lang/String;)V", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class InvalidDocument extends PdfContextException {
    public InvalidDocument(String param1String) {
      super(param1String, (byte)0);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\000\b\007\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005Ê\001\f\b\007\022\b\b\b\022\004\b\003\020\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextException$TimedOut;", "Lcom/aibrowser/desktop/document/PdfContextException;", "message", "", "<init>", "(Ljava/lang/String;)V", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class TimedOut extends PdfContextException {
    public TimedOut(String param1String) {
      super(param1String, (byte)0);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\000\b\007\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005Ê\001\f\b\007\022\b\b\b\022\004\b\003\020\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/document/PdfContextException$UnsupportedSource;", "Lcom/aibrowser/desktop/document/PdfContextException;", "message", "", "<init>", "(Ljava/lang/String;)V", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class UnsupportedSource extends PdfContextException {
    public UnsupportedSource(String param1String) {
      super(param1String, (byte)0);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\PdfContextException.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */