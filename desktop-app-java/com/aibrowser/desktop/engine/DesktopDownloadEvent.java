package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\004\n\002\020\t\n\002\b\002\n\002\020\b\n\000\n\002\020\013\n\002\b\"\n\002\030\002\n\000\b\b\030\0002\0020\001BW\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\b\022\006\020\t\032\0020\b\022\006\020\n\032\0020\013\022\006\020\f\032\0020\r\022\006\020\016\032\0020\r\022\006\020\017\032\0020\r¢\006\004\b\020\020\021J\t\020 \032\0020\003HÆ\003J\t\020!\032\0020\003HÆ\003J\t\020\"\032\0020\003HÆ\003J\t\020#\032\0020\003HÆ\003J\t\020$\032\0020\bHÆ\003J\t\020%\032\0020\bHÆ\003J\t\020&\032\0020\013HÆ\003J\t\020'\032\0020\rHÆ\003J\t\020(\032\0020\rHÆ\003J\t\020)\032\0020\rHÆ\003Jm\020*\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\b2\b\b\002\020\t\032\0020\b2\b\b\002\020\n\032\0020\0132\b\b\002\020\f\032\0020\r2\b\b\002\020\016\032\0020\r2\b\b\002\020\017\032\0020\rHÆ\001J\024\020+\032\0020\r2\b\020,\032\004\030\0010\001HÖ\004J\n\020-\032\0020\013HÖ\004J\n\020.\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\022\020\023R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\024\020\023R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\025\020\023R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\026\020\023R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\027\020\030R\021\020\t\032\0020\b¢\006\b\n\000\032\004\b\031\020\030R\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\032\020\033R\021\020\f\032\0020\r¢\006\b\n\000\032\004\b\034\020\035R\021\020\016\032\0020\r¢\006\b\n\000\032\004\b\036\020\035R\021\020\017\032\0020\r¢\006\b\n\000\032\004\b\037\020\035Ê\001\f\b0\022\b\b1\022\004\b\003\020\002¨\006/"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopDownloadEvent;", "", "nativeId", "", "fileName", "sourceUrl", "destination", "receivedBytes", "", "totalBytes", "percent", "", "inProgress", "", "complete", "cancelled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZZZ)V", "getNativeId", "()Ljava/lang/String;", "getFileName", "getSourceUrl", "getDestination", "getReceivedBytes", "()J", "getTotalBytes", "getPercent", "()I", "getInProgress", "()Z", "getComplete", "getCancelled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDownloadEvent {
  private final String nativeId;
  
  private final String fileName;
  
  private final String sourceUrl;
  
  private final String destination;
  
  private final long receivedBytes;
  
  private final long totalBytes;
  
  private final int percent;
  
  private final boolean inProgress;
  
  private final boolean complete;
  
  private final boolean cancelled;
  
  public DesktopDownloadEvent(String paramString1, String paramString2, String paramString3, String paramString4, long paramLong1, long paramLong2, int paramInt, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3) {
    this.nativeId = paramString1;
    this.fileName = paramString2;
    this.sourceUrl = paramString3;
    this.destination = paramString4;
    this.receivedBytes = paramLong1;
    this.totalBytes = paramLong2;
    this.percent = paramInt;
    this.inProgress = paramBoolean1;
    this.complete = paramBoolean2;
    this.cancelled = paramBoolean3;
  }
  
  public final String getNativeId() {
    return this.nativeId;
  }
  
  public final String getFileName() {
    return this.fileName;
  }
  
  public final String getSourceUrl() {
    return this.sourceUrl;
  }
  
  public final String getDestination() {
    return this.destination;
  }
  
  public final long getReceivedBytes() {
    return this.receivedBytes;
  }
  
  public final long getTotalBytes() {
    return this.totalBytes;
  }
  
  public final int getPercent() {
    return this.percent;
  }
  
  public final boolean getInProgress() {
    return this.inProgress;
  }
  
  public final boolean getComplete() {
    return this.complete;
  }
  
  public final boolean getCancelled() {
    return this.cancelled;
  }
  
  public final String toString() {
    return "DesktopDownloadEvent(nativeId=" + this.nativeId + ", fileName=" + this.fileName + ", sourceUrl=" + this.sourceUrl + ", destination=" + this.destination + ", receivedBytes=" + this.receivedBytes + ", totalBytes=" + this.totalBytes + ", percent=" + this.percent + ", inProgress=" + this.inProgress + ", complete=" + this.complete + ", cancelled=" + this.cancelled + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.nativeId.hashCode()) * 31 + this.fileName.hashCode()) * 31 + this.sourceUrl.hashCode()) * 31 + this.destination.hashCode()) * 31 + Long.hashCode(this.receivedBytes)) * 31 + Long.hashCode(this.totalBytes)) * 31 + Integer.hashCode(this.percent)) * 31 + Boolean.hashCode(this.inProgress)) * 31 + Boolean.hashCode(this.complete)) * 31 + Boolean.hashCode(this.cancelled);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopDownloadEvent))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.nativeId, ((DesktopDownloadEvent)paramObject).nativeId) ? false : (!Intrinsics.areEqual(this.fileName, ((DesktopDownloadEvent)paramObject).fileName) ? false : (!Intrinsics.areEqual(this.sourceUrl, ((DesktopDownloadEvent)paramObject).sourceUrl) ? false : (!Intrinsics.areEqual(this.destination, ((DesktopDownloadEvent)paramObject).destination) ? false : ((this.receivedBytes != ((DesktopDownloadEvent)paramObject).receivedBytes) ? false : ((this.totalBytes != ((DesktopDownloadEvent)paramObject).totalBytes) ? false : ((this.percent != ((DesktopDownloadEvent)paramObject).percent) ? false : ((this.inProgress != ((DesktopDownloadEvent)paramObject).inProgress) ? false : ((this.complete != ((DesktopDownloadEvent)paramObject).complete) ? false : (!(this.cancelled != ((DesktopDownloadEvent)paramObject).cancelled))))))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopDownloadEvent.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */