package com.aibrowser.desktop.engine.webview2.protocol;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000d\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\t\n\002\b\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\030\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 92\0020\001:\00289BC\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\n\b\002\020\b\032\004\030\0010\007\022\006\020\t\032\0020\n\022\006\020\013\032\0020\007\022\006\020\f\032\0020\r¢\006\004\b\016\020\017B]\b\020\022\006\020\020\032\0020\003\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\b\020\006\032\004\030\0010\007\022\b\020\b\032\004\030\0010\007\022\006\020\t\032\0020\n\022\b\020\013\032\004\030\0010\007\022\b\020\f\032\004\030\0010\r\022\b\020\021\032\004\030\0010\022¢\006\004\b\016\020\023J\020\020 \032\0020\0002\b\b\002\020!\032\0020\003J\t\020\"\032\0020\003HÆ\003J\t\020#\032\0020\005HÆ\003J\t\020$\032\0020\007HÆ\003J\013\020%\032\004\030\0010\007HÆ\003J\t\020&\032\0020\nHÆ\003J\t\020'\032\0020\007HÆ\003J\t\020(\032\0020\rHÆ\003JQ\020)\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\n\b\002\020\b\032\004\030\0010\0072\b\b\002\020\t\032\0020\n2\b\b\002\020\013\032\0020\0072\b\b\002\020\f\032\0020\rHÆ\001J\024\020*\032\0020+2\b\020,\032\004\030\0010\001HÖ\004J\n\020-\032\0020\003HÖ\004J\n\020.\032\0020\007HÖ\004J)\020/\032\002002\006\0201\032\0020\0002\006\0202\032\002032\006\0204\032\00205H\001b\002\b7¢\006\002\b6R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\024\020\025R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\026\020\027R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\030\020\031R\023\020\b\032\004\030\0010\007¢\006\b\n\000\032\004\b\032\020\031R\021\020\t\032\0020\n¢\006\b\n\000\032\004\b\033\020\034R\021\020\013\032\0020\007¢\006\b\n\000\032\004\b\035\020\031R\021\020\f\032\0020\r¢\006\b\n\000\032\004\b\036\020\037Ê\001\002\b;Ê\001\f\b<\022\b\b=\022\004\b\003\020\000¨\006:"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "", "version", "", "kind", "Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;", "id", "", "sessionId", "sequence", "", "type", "payload", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(ILcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getVersion", "()I", "getKind", "()Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;", "getId", "()Ljava/lang/String;", "getSessionId", "getSequence", "()J", "getType", "getPayload", "()Lkotlinx/serialization/json/JsonObject;", "requireCompatible", "supportedMajor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class ProtocolEnvelope {
  public static final Companion Companion = new Companion((byte)0);
  
  private final int version = 1;
  
  private final MessageKind kind;
  
  private final String id;
  
  private final String sessionId;
  
  private final long sequence;
  
  private final String type;
  
  private final JsonObject payload;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  public ProtocolEnvelope(int paramInt, MessageKind paramMessageKind, String paramString1, String paramString2, long paramLong, String paramString3, JsonObject paramJsonObject) {
    this.kind = paramMessageKind;
    this.id = paramString1;
    this.sessionId = paramString2;
    this.sequence = paramLong;
    this.type = paramString3;
    this.payload = paramJsonObject;
  }
  
  public final MessageKind getKind() {
    return this.kind;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getSessionId() {
    return this.sessionId;
  }
  
  public final long getSequence() {
    return this.sequence;
  }
  
  public final String getType() {
    return this.type;
  }
  
  public final JsonObject getPayload() {
    return this.payload;
  }
  
  public final String toString() {
    return "ProtocolEnvelope(version=" + this.version + ", kind=" + this.kind + ", id=" + this.id + ", sessionId=" + this.sessionId + ", sequence=" + this.sequence + ", type=" + this.type + ", payload=" + this.payload + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = Integer.hashCode(this.version)) * 31 + this.kind.hashCode()) * 31 + this.id.hashCode()) * 31 + ((this.sessionId == null) ? 0 : this.sessionId.hashCode())) * 31 + Long.hashCode(this.sequence)) * 31 + this.type.hashCode()) * 31 + this.payload.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof ProtocolEnvelope))
      return false; 
    paramObject = paramObject;
    return (this.version != ((ProtocolEnvelope)paramObject).version) ? false : ((this.kind != ((ProtocolEnvelope)paramObject).kind) ? false : (!Intrinsics.areEqual(this.id, ((ProtocolEnvelope)paramObject).id) ? false : (!Intrinsics.areEqual(this.sessionId, ((ProtocolEnvelope)paramObject).sessionId) ? false : ((this.sequence != ((ProtocolEnvelope)paramObject).sequence) ? false : (!Intrinsics.areEqual(this.type, ((ProtocolEnvelope)paramObject).type) ? false : (!!Intrinsics.areEqual(this.payload, ((ProtocolEnvelope)paramObject).payload)))))));
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[7])[0] = null;
    arrayOfLazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> MessageKind.Companion.serializer());
    arrayOfLazy[2] = null;
    arrayOfLazy[3] = null;
    arrayOfLazy[4] = null;
    arrayOfLazy[5] = null;
    arrayOfLazy[6] = null;
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<ProtocolEnvelope> serializer() {
      return (KSerializer<ProtocolEnvelope>)ProtocolEnvelope.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\protocol\ProtocolEnvelope.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */