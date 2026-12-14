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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000T\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\004\n\002\020\013\n\000\n\002\020\t\n\002\b\004\n\002\020\b\n\000\n\002\030\002\n\002\b\030\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 32\0020\001:\00223BE\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\n\b\002\020\006\032\004\030\0010\003\022\b\b\002\020\007\032\0020\b\022\006\020\t\032\0020\n\022\006\020\013\032\0020\n¢\006\004\b\f\020\rB[\b\020\022\006\020\016\032\0020\017\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b\022\006\020\t\032\0020\n\022\006\020\013\032\0020\n\022\b\020\020\032\004\030\0010\021¢\006\004\b\f\020\022J\t\020\035\032\0020\003HÆ\003J\t\020\036\032\0020\003HÆ\003J\t\020\037\032\0020\003HÆ\003J\013\020 \032\004\030\0010\003HÆ\003J\t\020!\032\0020\bHÆ\003J\t\020\"\032\0020\nHÆ\003J\t\020#\032\0020\nHÆ\003JQ\020$\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\n\b\002\020\006\032\004\030\0010\0032\b\b\002\020\007\032\0020\b2\b\b\002\020\t\032\0020\n2\b\b\002\020\013\032\0020\nHÆ\001J\024\020%\032\0020\b2\b\020&\032\004\030\0010\001HÖ\004J\n\020'\032\0020\017HÖ\004J\n\020(\032\0020\003HÖ\004J)\020)\032\0020*2\006\020+\032\0020\0002\006\020,\032\0020-2\006\020.\032\0020/H\001b\002\b1¢\006\002\b0R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\023\020\024R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\025\020\024R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\026\020\024R\023\020\006\032\004\030\0010\003¢\006\b\n\000\032\004\b\027\020\024R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\030\020\031R\021\020\t\032\0020\n¢\006\b\n\000\032\004\b\032\020\033R\021\020\013\032\0020\n¢\006\b\n\000\032\004\b\034\020\033Ê\001\002\b5Ê\001\f\b6\022\b\b7\022\004\b\003\020\002¨\0064"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSavedTab;", "", "id", "", "title", "url", "groupId", "pinned", "", "createdAtEpochMillis", "", "lastAccessedAtEpochMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getGroupId", "getPinned", "()Z", "getCreatedAtEpochMillis", "()J", "getLastAccessedAtEpochMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSavedTab {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String title;
  
  private final String url;
  
  private final String groupId;
  
  private final boolean pinned;
  
  private final long createdAtEpochMillis;
  
  private final long lastAccessedAtEpochMillis;
  
  public DesktopSavedTab(String paramString1, String paramString2, String paramString3, String paramString4, boolean paramBoolean, long paramLong1, long paramLong2) {
    this.id = paramString1;
    this.title = paramString2;
    this.url = paramString3;
    this.groupId = paramString4;
    this.pinned = paramBoolean;
    this.createdAtEpochMillis = paramLong1;
    this.lastAccessedAtEpochMillis = paramLong2;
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
  
  public final boolean getPinned() {
    return this.pinned;
  }
  
  public final long getCreatedAtEpochMillis() {
    return this.createdAtEpochMillis;
  }
  
  public final long getLastAccessedAtEpochMillis() {
    return this.lastAccessedAtEpochMillis;
  }
  
  public final String toString() {
    return "DesktopSavedTab(id=" + this.id + ", title=" + this.title + ", url=" + this.url + ", groupId=" + this.groupId + ", pinned=" + this.pinned + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ", lastAccessedAtEpochMillis=" + this.lastAccessedAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.title.hashCode()) * 31 + this.url.hashCode()) * 31 + ((this.groupId == null) ? 0 : this.groupId.hashCode())) * 31 + Boolean.hashCode(this.pinned)) * 31 + Long.hashCode(this.createdAtEpochMillis)) * 31 + Long.hashCode(this.lastAccessedAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSavedTab))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopSavedTab)paramObject).id) ? false : (!Intrinsics.areEqual(this.title, ((DesktopSavedTab)paramObject).title) ? false : (!Intrinsics.areEqual(this.url, ((DesktopSavedTab)paramObject).url) ? false : (!Intrinsics.areEqual(this.groupId, ((DesktopSavedTab)paramObject).groupId) ? false : ((this.pinned != ((DesktopSavedTab)paramObject).pinned) ? false : ((this.createdAtEpochMillis != ((DesktopSavedTab)paramObject).createdAtEpochMillis) ? false : (!(this.lastAccessedAtEpochMillis != ((DesktopSavedTab)paramObject).lastAccessedAtEpochMillis)))))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSavedTab$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopSavedTab;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopSavedTab> serializer() {
      return (KSerializer<DesktopSavedTab>)DesktopSavedTab.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopSavedTab.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */