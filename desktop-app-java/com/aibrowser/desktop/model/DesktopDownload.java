package com.aibrowser.desktop.model;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\004\n\002\020\t\n\002\b\002\n\002\020\b\n\000\n\002\020\013\n\002\b\006\n\002\030\002\n\002\b\037\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 =2\0020\001:\002<=BW\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\b\022\006\020\t\032\0020\b\022\006\020\n\032\0020\013\022\006\020\f\032\0020\r\022\006\020\016\032\0020\r\022\006\020\017\032\0020\r¢\006\004\b\020\020\021Bs\b\020\022\006\020\022\032\0020\013\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b\022\006\020\t\032\0020\b\022\006\020\n\032\0020\013\022\006\020\f\032\0020\r\022\006\020\016\032\0020\r\022\006\020\017\032\0020\r\022\b\020\023\032\004\030\0010\024¢\006\004\b\020\020\025J\t\020$\032\0020\003HÆ\003J\t\020%\032\0020\003HÆ\003J\t\020&\032\0020\003HÆ\003J\t\020'\032\0020\003HÆ\003J\t\020(\032\0020\bHÆ\003J\t\020)\032\0020\bHÆ\003J\t\020*\032\0020\013HÆ\003J\t\020+\032\0020\rHÆ\003J\t\020,\032\0020\rHÆ\003J\t\020-\032\0020\rHÆ\003Jm\020.\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\b2\b\b\002\020\t\032\0020\b2\b\b\002\020\n\032\0020\0132\b\b\002\020\f\032\0020\r2\b\b\002\020\016\032\0020\r2\b\b\002\020\017\032\0020\rHÆ\001J\024\020/\032\0020\r2\b\0200\032\004\030\0010\001HÖ\004J\n\0201\032\0020\013HÖ\004J\n\0202\032\0020\003HÖ\004J)\0203\032\002042\006\0205\032\0020\0002\006\0206\032\002072\006\0208\032\00209H\001b\002\b;¢\006\002\b:R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\026\020\027R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\030\020\027R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\031\020\027R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\032\020\027R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\033\020\034R\021\020\t\032\0020\b¢\006\b\n\000\032\004\b\035\020\034R\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\036\020\037R\021\020\f\032\0020\r¢\006\b\n\000\032\004\b \020!R\021\020\016\032\0020\r¢\006\b\n\000\032\004\b\"\020!R\021\020\017\032\0020\r¢\006\b\n\000\032\004\b#\020!Ê\001\002\b?Ê\001\f\b@\022\b\bA\022\004\b\003\020\002¨\006>"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopDownload;", "", "id", "", "fileName", "sourceUrl", "destination", "receivedBytes", "", "totalBytes", "percent", "", "inProgress", "", "complete", "cancelled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZZZ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getFileName", "getSourceUrl", "getDestination", "getReceivedBytes", "()J", "getTotalBytes", "getPercent", "()I", "getInProgress", "()Z", "getComplete", "getCancelled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDownload {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String fileName;
  
  private final String sourceUrl;
  
  private final String destination;
  
  private final long receivedBytes;
  
  private final long totalBytes;
  
  private final int percent;
  
  private final boolean inProgress;
  
  private final boolean complete;
  
  private final boolean cancelled;
  
  public DesktopDownload(String paramString1, String paramString2, String paramString3, String paramString4, long paramLong1, long paramLong2, int paramInt, boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3) {
    this.id = paramString1;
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
  
  public final String getId() {
    return this.id;
  }
  
  public final String getFileName() {
    return this.fileName;
  }
  
  public final String getDestination() {
    return this.destination;
  }
  
  public final long getReceivedBytes() {
    return this.receivedBytes;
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
    return "DesktopDownload(id=" + this.id + ", fileName=" + this.fileName + ", sourceUrl=" + this.sourceUrl + ", destination=" + this.destination + ", receivedBytes=" + this.receivedBytes + ", totalBytes=" + this.totalBytes + ", percent=" + this.percent + ", inProgress=" + this.inProgress + ", complete=" + this.complete + ", cancelled=" + this.cancelled + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.fileName.hashCode()) * 31 + this.sourceUrl.hashCode()) * 31 + this.destination.hashCode()) * 31 + Long.hashCode(this.receivedBytes)) * 31 + Long.hashCode(this.totalBytes)) * 31 + Integer.hashCode(this.percent)) * 31 + Boolean.hashCode(this.inProgress)) * 31 + Boolean.hashCode(this.complete)) * 31 + Boolean.hashCode(this.cancelled);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopDownload))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopDownload)paramObject).id) ? false : (!Intrinsics.areEqual(this.fileName, ((DesktopDownload)paramObject).fileName) ? false : (!Intrinsics.areEqual(this.sourceUrl, ((DesktopDownload)paramObject).sourceUrl) ? false : (!Intrinsics.areEqual(this.destination, ((DesktopDownload)paramObject).destination) ? false : ((this.receivedBytes != ((DesktopDownload)paramObject).receivedBytes) ? false : ((this.totalBytes != ((DesktopDownload)paramObject).totalBytes) ? false : ((this.percent != ((DesktopDownload)paramObject).percent) ? false : ((this.inProgress != ((DesktopDownload)paramObject).inProgress) ? false : ((this.complete != ((DesktopDownload)paramObject).complete) ? false : (!(this.cancelled != ((DesktopDownload)paramObject).cancelled))))))))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopDownload$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopDownload;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopDownload> serializer() {
      return (KSerializer<DesktopDownload>)DesktopDownload.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopDownload.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */