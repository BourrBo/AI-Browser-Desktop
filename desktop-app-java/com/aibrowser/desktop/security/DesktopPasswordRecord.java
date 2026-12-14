package com.aibrowser.desktop.security;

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

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\004\n\002\020\t\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\017\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 ,2\0020\001:\002+,B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\b¢\006\004\b\t\020\nBK\b\020\022\006\020\013\032\0020\f\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\006\020\007\032\0020\b\022\b\020\r\032\004\030\0010\016¢\006\004\b\t\020\017J\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\bHÆ\003J;\020\034\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\bHÆ\001J\024\020\035\032\0020\0362\b\020\037\032\004\030\0010\001HÖ\004J\n\020 \032\0020\fHÖ\004J\n\020!\032\0020\003HÖ\004J)\020\"\032\0020#2\006\020$\032\0020\0002\006\020%\032\0020&2\006\020'\032\0020(H\001b\002\b*¢\006\002\b)R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\020\020\021R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\022\020\021R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\023\020\021R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\024\020\021R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\025\020\026Ê\001\002\b.Ê\001\f\b/\022\b\b0\022\004\b\003\020\002¨\006-"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPasswordRecord;", "", "id", "", "origin", "username", "password", "createdAtEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getOrigin", "getUsername", "getPassword", "getCreatedAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPasswordRecord {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String origin;
  
  private final String username;
  
  private final String password;
  
  private final long createdAtEpochMillis;
  
  public DesktopPasswordRecord(String paramString1, String paramString2, String paramString3, String paramString4, long paramLong) {
    this.id = paramString1;
    this.origin = paramString2;
    this.username = paramString3;
    this.password = paramString4;
    this.createdAtEpochMillis = paramLong;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getOrigin() {
    return this.origin;
  }
  
  public final String getUsername() {
    return this.username;
  }
  
  public final String getPassword() {
    return this.password;
  }
  
  public final String toString() {
    return "DesktopPasswordRecord(id=" + this.id + ", origin=" + this.origin + ", username=" + this.username + ", password=" + this.password + ", createdAtEpochMillis=" + this.createdAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.origin.hashCode()) * 31 + this.username.hashCode()) * 31 + this.password.hashCode()) * 31 + Long.hashCode(this.createdAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopPasswordRecord))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopPasswordRecord)paramObject).id) ? false : (!Intrinsics.areEqual(this.origin, ((DesktopPasswordRecord)paramObject).origin) ? false : (!Intrinsics.areEqual(this.username, ((DesktopPasswordRecord)paramObject).username) ? false : (!Intrinsics.areEqual(this.password, ((DesktopPasswordRecord)paramObject).password) ? false : (!(this.createdAtEpochMillis != ((DesktopPasswordRecord)paramObject).createdAtEpochMillis)))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPasswordRecord$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/DesktopPasswordRecord;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopPasswordRecord> serializer() {
      return (KSerializer<DesktopPasswordRecord>)DesktopPasswordRecord.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopPasswordRecord.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */