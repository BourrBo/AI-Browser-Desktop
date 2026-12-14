package com.aibrowser.desktop.search;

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

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\005\n\002\020\t\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\021\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 /2\0020\001:\002./B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\t¢\006\004\b\n\020\013BU\b\020\022\006\020\f\032\0020\r\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\b\020\007\032\004\030\0010\003\022\006\020\b\032\0020\t\022\b\020\016\032\004\030\0010\017¢\006\004\b\n\020\020J\t\020\031\032\0020\003HÆ\003J\t\020\032\032\0020\003HÆ\003J\t\020\033\032\0020\003HÆ\003J\t\020\034\032\0020\003HÆ\003J\t\020\035\032\0020\003HÆ\003J\t\020\036\032\0020\tHÆ\003JE\020\037\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\tHÆ\001J\024\020 \032\0020!2\b\020\"\032\004\030\0010\001HÖ\004J\n\020#\032\0020\rHÖ\004J\n\020$\032\0020\003HÖ\004J)\020%\032\0020&2\006\020'\032\0020\0002\006\020(\032\0020)2\006\020*\032\0020+H\001b\002\b-¢\006\002\b,R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\021\020\022R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\023\020\022R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\024\020\022R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\025\020\022R\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\026\020\022R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\027\020\030Ê\001\002\b1Ê\001\f\b2\022\b\b3\022\004\b\003\020\002¨\0060"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;", "", "endpoint", "", "certificatePin", "certificateDer", "accessToken", "serverName", "pairedAtEpochMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEndpoint", "()Ljava/lang/String;", "getCertificatePin", "getCertificateDer", "getAccessToken", "getServerName", "getPairedAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivateSearchProfile {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String endpoint;
  
  private final String certificatePin;
  
  private final String certificateDer;
  
  private final String accessToken;
  
  private final String serverName;
  
  private final long pairedAtEpochMillis;
  
  public DesktopPrivateSearchProfile(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, long paramLong) {
    this.endpoint = paramString1;
    this.certificatePin = paramString2;
    this.certificateDer = paramString3;
    this.accessToken = paramString4;
    this.serverName = paramString5;
    this.pairedAtEpochMillis = paramLong;
  }
  
  public final String getEndpoint() {
    return this.endpoint;
  }
  
  public final String getCertificatePin() {
    return this.certificatePin;
  }
  
  public final String getCertificateDer() {
    return this.certificateDer;
  }
  
  public final String getAccessToken() {
    return this.accessToken;
  }
  
  public final String getServerName() {
    return this.serverName;
  }
  
  public final String toString() {
    return "DesktopPrivateSearchProfile(endpoint=" + this.endpoint + ", certificatePin=" + this.certificatePin + ", certificateDer=" + this.certificateDer + ", accessToken=" + this.accessToken + ", serverName=" + this.serverName + ", pairedAtEpochMillis=" + this.pairedAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = this.endpoint.hashCode()) * 31 + this.certificatePin.hashCode()) * 31 + this.certificateDer.hashCode()) * 31 + this.accessToken.hashCode()) * 31 + this.serverName.hashCode()) * 31 + Long.hashCode(this.pairedAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopPrivateSearchProfile))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.endpoint, ((DesktopPrivateSearchProfile)paramObject).endpoint) ? false : (!Intrinsics.areEqual(this.certificatePin, ((DesktopPrivateSearchProfile)paramObject).certificatePin) ? false : (!Intrinsics.areEqual(this.certificateDer, ((DesktopPrivateSearchProfile)paramObject).certificateDer) ? false : (!Intrinsics.areEqual(this.accessToken, ((DesktopPrivateSearchProfile)paramObject).accessToken) ? false : (!Intrinsics.areEqual(this.serverName, ((DesktopPrivateSearchProfile)paramObject).serverName) ? false : (!(this.pairedAtEpochMillis != ((DesktopPrivateSearchProfile)paramObject).pairedAtEpochMillis))))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopPrivateSearchProfile> serializer() {
      return (KSerializer<DesktopPrivateSearchProfile>)DesktopPrivateSearchProfile.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopPrivateSearchProfile.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */