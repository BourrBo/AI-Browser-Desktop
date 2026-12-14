package com.aibrowser.desktop.model;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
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

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\\\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\016\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 +2\0020\001:\002*+B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\003\022\006\020\007\032\0020\b¢\006\004\b\t\020\nBA\b\020\022\006\020\013\032\0020\f\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\005\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b\022\b\020\r\032\004\030\0010\016¢\006\004\b\t\020\017J\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\005HÆ\003J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\bHÆ\003J1\020\033\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\bHÆ\001J\024\020\034\032\0020\0352\b\020\036\032\004\030\0010\001HÖ\004J\n\020\037\032\0020\fHÖ\004J\n\020 \032\0020\003HÖ\004J)\020!\032\0020\"2\006\020#\032\0020\0002\006\020$\032\0020%2\006\020&\032\0020'H\001b\002\b)¢\006\002\b(R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\020\020\021R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\022\020\023R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\024\020\021R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\025\020\026Ê\001\002\b-Ê\001\f\b.\022\b\b/\022\004\b\003\020\002¨\006,"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopAiMessage;", "", "id", "", "role", "Lcom/aibrowser/desktop/model/DesktopAiRole;", "content", "createdAtEpochMillis", "", "<init>", "(Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRole;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRole;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getRole", "()Lcom/aibrowser/desktop/model/DesktopAiRole;", "getContent", "getCreatedAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiMessage {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final DesktopAiRole role;
  
  private final String content;
  
  private final long createdAtEpochMillis;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  public DesktopAiMessage(String paramString1, DesktopAiRole paramDesktopAiRole, String paramString2, long paramLong) {
    this.id = paramString1;
    this.role = paramDesktopAiRole;
    this.content = paramString2;
    this.createdAtEpochMillis = paramLong;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final DesktopAiRole getRole() {
    return this.role;
  }
  
  public final String getContent() {
    return this.content;
  }
  
  public final String toString() {
    return "DesktopAiMessage(id=" + this.id + ", role=" + this.role + ", content=" + this.content + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.id.hashCode()) * 31 + this.role.hashCode()) * 31 + this.content.hashCode()) * 31 + Long.hashCode(this.createdAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAiMessage))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopAiMessage)paramObject).id) ? false : ((this.role != ((DesktopAiMessage)paramObject).role) ? false : (!Intrinsics.areEqual(this.content, ((DesktopAiMessage)paramObject).content) ? false : (!(this.createdAtEpochMillis != ((DesktopAiMessage)paramObject).createdAtEpochMillis))));
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[4])[0] = null;
    arrayOfLazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopAiRole.Companion.serializer());
    arrayOfLazy[2] = null;
    arrayOfLazy[3] = null;
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopAiMessage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopAiMessage> serializer() {
      return (KSerializer<DesktopAiMessage>)DesktopAiMessage.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopAiMessage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */