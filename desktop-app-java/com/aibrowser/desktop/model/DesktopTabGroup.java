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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\020\t\n\002\b\004\n\002\020\b\n\000\n\002\030\002\n\002\b\r\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 )2\0020\001:\002()B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006\022\006\020\007\032\0020\006¢\006\004\b\b\020\tB?\b\020\022\006\020\n\032\0020\013\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\006\020\005\032\0020\006\022\006\020\007\032\0020\006\022\b\020\f\032\004\030\0010\r¢\006\004\b\b\020\016J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\006HÆ\003J\t\020\030\032\0020\006HÆ\003J1\020\031\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0062\b\b\002\020\007\032\0020\006HÆ\001J\024\020\032\032\0020\0332\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\013HÖ\004J\n\020\036\032\0020\003HÖ\004J)\020\037\032\0020 2\006\020!\032\0020\0002\006\020\"\032\0020#2\006\020$\032\0020%H\001b\002\b'¢\006\002\b&R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\017\020\020R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\021\020\020R\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\022\020\023R\021\020\007\032\0020\006¢\006\b\n\000\032\004\b\024\020\023Ê\001\002\b+Ê\001\f\b,\022\b\b-\022\004\b\003\020\002¨\006*"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopTabGroup;", "", "id", "", "name", "colorArgb", "", "createdAtEpochMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getColorArgb", "()J", "getCreatedAtEpochMillis", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopTabGroup {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String name;
  
  private final long colorArgb;
  
  private final long createdAtEpochMillis;
  
  public DesktopTabGroup(String paramString1, String paramString2, long paramLong1, long paramLong2) {
    this.id = paramString1;
    this.name = paramString2;
    this.colorArgb = paramLong1;
    this.createdAtEpochMillis = paramLong2;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getName() {
    return this.name;
  }
  
  public final String toString() {
    return "DesktopTabGroup(id=" + this.id + ", name=" + this.name + ", colorArgb=" + this.colorArgb + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.id.hashCode()) * 31 + this.name.hashCode()) * 31 + Long.hashCode(this.colorArgb)) * 31 + Long.hashCode(this.createdAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopTabGroup))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopTabGroup)paramObject).id) ? false : (!Intrinsics.areEqual(this.name, ((DesktopTabGroup)paramObject).name) ? false : ((this.colorArgb != ((DesktopTabGroup)paramObject).colorArgb) ? false : (!(this.createdAtEpochMillis != ((DesktopTabGroup)paramObject).createdAtEpochMillis))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopTabGroup$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopTabGroup;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopTabGroup> serializer() {
      return (KSerializer<DesktopTabGroup>)DesktopTabGroup.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopTabGroup.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */