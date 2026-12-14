package com.aibrowser.desktop.security;

import com.aibrowser.desktop.model.DesktopAiMessage;
import com.aibrowser.desktop.model.DesktopAiMessage$;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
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
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000R\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020 \n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\t\n\002\020\013\n\002\b\003\n\002\020\016\n\000\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\b\b\030\000 $2\0020\001:\002#$B!\022\b\b\002\020\002\032\0020\003\022\016\b\002\020\004\032\b\022\004\022\0020\0060\005¢\006\004\b\007\020\bB3\b\020\022\006\020\t\032\0020\003\022\006\020\002\032\0020\003\022\016\020\004\032\n\022\004\022\0020\006\030\0010\005\022\b\020\n\032\004\030\0010\013¢\006\004\b\007\020\fJ\t\020\021\032\0020\003HÆ\003J\017\020\022\032\b\022\004\022\0020\0060\005HÆ\003J#\020\023\032\0020\0002\b\b\002\020\002\032\0020\0032\016\b\002\020\004\032\b\022\004\022\0020\0060\005HÆ\001J\024\020\024\032\0020\0252\b\020\026\032\004\030\0010\001HÖ\004J\n\020\027\032\0020\003HÖ\004J\n\020\030\032\0020\031HÖ\004J)\020\032\032\0020\0332\006\020\034\032\0020\0002\006\020\035\032\0020\0362\006\020\037\032\0020 H\001b\002\b\"¢\006\002\b!R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\r\020\016R\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\017\020\020Ê\001\002\b&¨\006%"}, d2 = {"Lcom/aibrowser/desktop/security/ConversationEnvelope;", "", "schemaVersion", "", "messages", "", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "<init>", "(ILjava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchemaVersion", "()I", "getMessages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
final class ConversationEnvelope {
  public static final Companion Companion = new Companion((byte)0);
  
  private final int schemaVersion;
  
  private final List<DesktopAiMessage> messages;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  private ConversationEnvelope(int paramInt, List<DesktopAiMessage> paramList) {
    this.schemaVersion = paramInt;
    this.messages = paramList;
  }
  
  public final List<DesktopAiMessage> getMessages() {
    return this.messages;
  }
  
  public final String toString() {
    return "ConversationEnvelope(schemaVersion=" + this.schemaVersion + ", messages=" + this.messages + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Integer.hashCode(this.schemaVersion)) * 31 + this.messages.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof ConversationEnvelope))
      return false; 
    paramObject = paramObject;
    return (this.schemaVersion != ((ConversationEnvelope)paramObject).schemaVersion) ? false : (!!Intrinsics.areEqual(this.messages, ((ConversationEnvelope)paramObject).messages));
  }
  
  public ConversationEnvelope() {
    this(0, (List)null, 3);
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[2])[0] = null;
    arrayOfLazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopAiMessage$.serializer.INSTANCE));
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/ConversationEnvelope$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/ConversationEnvelope;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<ConversationEnvelope> serializer() {
      return (KSerializer<ConversationEnvelope>)ConversationEnvelope.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\ConversationEnvelope.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */