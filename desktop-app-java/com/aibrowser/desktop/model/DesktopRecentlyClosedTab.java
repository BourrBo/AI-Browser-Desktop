package com.aibrowser.desktop.model;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\004\n\002\020\t\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\017\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 ,2\0020\001:\002+,B3\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\n\b\002\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b¢\006\004\b\t\020\nBK\b\020\022\006\020\013\032\0020\f\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b\022\b\020\r\032\004\030\0010\016¢\006\004\b\t\020\017J\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\003HÆ\003J\013\020\032\032\004\030\0010\003HÆ\003J\t\020\033\032\0020\bHÆ\003J=\020\034\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\n\b\002\020\006\032\004\030\0010\0032\b\b\002\020\007\032\0020\bHÆ\001J\024\020\035\032\0020\0362\b\020\037\032\004\030\0010\001HÖ\004J\n\020 \032\0020\fHÖ\004J\n\020!\032\0020\003HÖ\004J)\020\"\032\0020#2\006\020$\032\0020\0002\006\020%\032\0020&2\006\020'\032\0020(H\001b\002\b*¢\006\002\b)R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\020\020\021R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\022\020\021R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\023\020\021R\023\020\006\032\004\030\0010\003¢\006\b\n\000\032\004\b\024\020\021R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\025\020\026Ê\001\002\b.Ê\001\f\b/\022\b\b0\022\004\b\003\020\002¨\006-"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopRecentlyClosedTab;", "", "id", "", "title", "url", "groupId", "closedAtEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getGroupId", "getClosedAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRecentlyClosedTab {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String title;
  
  private final String url;
  
  private final String groupId;
  
  private final long closedAtEpochMillis;
  
  public DesktopRecentlyClosedTab(String paramString1, String paramString2, String paramString3, String paramString4, long paramLong) {
    this.id = paramString1;
    this.title = paramString2;
    this.url = paramString3;
    this.groupId = paramString4;
    this.closedAtEpochMillis = paramLong;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getTitle() {
    return this.title;
  }
  
  public final String getUrl() {
    return this.url;
  }
  
  public final String getGroupId() {
    return this.groupId;
  }
  
  public final String toString() {
    return "DesktopRecentlyClosedTab(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", groupId=" + this.groupId + ", closedAtEpochMillis=" + this.closedAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.title.hashCode()) * 31 + this.url.hashCode()) * 31 + ((this.groupId == null) ? 0 : this.groupId.hashCode())) * 31 + Long.hashCode(this.closedAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopRecentlyClosedTab))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopRecentlyClosedTab)paramObject).id) ? false : (!Intrinsics.areEqual(this.title, ((DesktopRecentlyClosedTab)paramObject).title) ? false : (!Intrinsics.areEqual(this.url, ((DesktopRecentlyClosedTab)paramObject).url) ? false : (!Intrinsics.areEqual(this.groupId, ((DesktopRecentlyClosedTab)paramObject).groupId) ? false : (!(this.closedAtEpochMillis != ((DesktopRecentlyClosedTab)paramObject).closedAtEpochMillis)))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopRecentlyClosedTab$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopRecentlyClosedTab;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopRecentlyClosedTab> serializer() {
      return (KSerializer<DesktopRecentlyClosedTab>)DesktopRecentlyClosedTab.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopRecentlyClosedTab.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */