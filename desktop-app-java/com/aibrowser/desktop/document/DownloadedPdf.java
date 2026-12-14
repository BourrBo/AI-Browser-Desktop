package com.aibrowser.desktop.document;

import java.nio.file.Files;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\007\n\002\020\002\n\002\b\004\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0060\001j\002`\002B\027\022\006\020\003\032\0020\004\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\b\020\r\032\0020\016H\026J\t\020\017\032\0020\004HÆ\003J\t\020\020\032\0020\006HÆ\003J\035\020\021\032\0020\0002\b\b\002\020\003\032\0020\0042\b\b\002\020\005\032\0020\006HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\025HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\031HÖ\004R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\t\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\013\020\fÊ\001\f\b\033\022\b\b\034\022\004\b\003\020\000¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/document/DownloadedPdf;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "path", "Ljava/nio/file/Path;", "byteCount", "", "<init>", "(Ljava/nio/file/Path;J)V", "getPath", "()Ljava/nio/file/Path;", "getByteCount", "()J", "close", "", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadedPdf implements AutoCloseable {
  private final Path path;
  
  private final long byteCount;
  
  public DownloadedPdf(Path paramPath, long paramLong) {
    this.path = paramPath;
    this.byteCount = paramLong;
  }
  
  public final Path getPath() {
    return this.path;
  }
  
  public final void close() {
    Files.deleteIfExists(this.path);
  }
  
  public final String toString() {
    return "DownloadedPdf(path=" + this.path + ", byteCount=" + this.byteCount + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.path.hashCode()) * 31 + Long.hashCode(this.byteCount);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DownloadedPdf))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.path, ((DownloadedPdf)paramObject).path) ? false : (!(this.byteCount != ((DownloadedPdf)paramObject).byteCount));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DownloadedPdf.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */