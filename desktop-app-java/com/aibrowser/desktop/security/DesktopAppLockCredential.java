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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\002\b\004\n\002\020\t\n\002\b\005\n\002\030\002\n\002\b\025\n\002\020\013\n\002\b\003\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 32\0020\001:\00223B?\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\003\022\006\020\007\032\0020\005\022\006\020\b\032\0020\005\022\006\020\t\032\0020\n\022\006\020\013\032\0020\003¢\006\004\b\f\020\rBY\b\020\022\006\020\016\032\0020\003\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\006\020\006\032\0020\003\022\b\020\007\032\004\030\0010\005\022\b\020\b\032\004\030\0010\005\022\006\020\t\032\0020\n\022\006\020\013\032\0020\003\022\b\020\017\032\004\030\0010\020¢\006\004\b\f\020\021J\n\020\034\032\0020\005H\004J\t\020\035\032\0020\003HÆ\003J\t\020\036\032\0020\005HÆ\003J\t\020\037\032\0020\003HÆ\003J\t\020 \032\0020\005HÆ\003J\t\020!\032\0020\005HÆ\003J\t\020\"\032\0020\nHÆ\003J\t\020#\032\0020\003HÆ\003JO\020$\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0052\b\b\002\020\b\032\0020\0052\b\b\002\020\t\032\0020\n2\b\b\002\020\013\032\0020\003HÆ\001J\024\020%\032\0020&2\b\020'\032\004\030\0010\001HÖ\004J\n\020(\032\0020\003HÖ\004J)\020)\032\0020*2\006\020+\032\0020\0002\006\020,\032\0020-2\006\020.\032\0020/H\001b\002\b1¢\006\002\b0R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\022\020\023R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\024\020\025R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\026\020\023R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\027\020\025R\021\020\b\032\0020\005¢\006\b\n\000\032\004\b\030\020\025R\021\020\t\032\0020\n¢\006\b\n\000\032\004\b\031\020\032R\021\020\013\032\0020\003¢\006\b\n\000\032\004\b\033\020\023Ê\001\002\b5Ê\001\f\b6\022\b\b7\022\004\b\003\020\002¨\0064"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "", "schemaVersion", "", "algorithm", "", "iterations", "saltBase64", "verifierBase64", "createdAtEpochMillis", "", "integrityVersion", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JI)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/lang/String;ILjava/lang/String;Ljava/lang/String;JILkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchemaVersion", "()I", "getAlgorithm", "()Ljava/lang/String;", "getIterations", "getSaltBase64", "getVerifierBase64", "getCreatedAtEpochMillis", "()J", "getIntegrityVersion", "toString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockCredential {
  public static final Companion Companion = new Companion((byte)0);
  
  private final int schemaVersion = 1;
  
  private final String algorithm;
  
  private final int iterations;
  
  private final String saltBase64;
  
  private final String verifierBase64;
  
  private final long createdAtEpochMillis;
  
  private final int integrityVersion;
  
  public DesktopAppLockCredential(int paramInt1, String paramString1, int paramInt2, String paramString2, String paramString3, long paramLong, int paramInt3) {
    this.algorithm = paramString1;
    this.iterations = 600000;
    this.saltBase64 = paramString2;
    this.verifierBase64 = paramString3;
    this.createdAtEpochMillis = paramLong;
    this.integrityVersion = 1;
  }
  
  public final int getSchemaVersion() {
    return this.schemaVersion;
  }
  
  public final String getAlgorithm() {
    return this.algorithm;
  }
  
  public final int getIterations() {
    return this.iterations;
  }
  
  public final String getSaltBase64() {
    return this.saltBase64;
  }
  
  public final String getVerifierBase64() {
    return this.verifierBase64;
  }
  
  public final long getCreatedAtEpochMillis() {
    return this.createdAtEpochMillis;
  }
  
  public final int getIntegrityVersion() {
    return this.integrityVersion;
  }
  
  public final String toString() {
    return "DesktopAppLockCredential(redacted)";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = Integer.hashCode(this.schemaVersion)) * 31 + this.algorithm.hashCode()) * 31 + Integer.hashCode(this.iterations)) * 31 + this.saltBase64.hashCode()) * 31 + this.verifierBase64.hashCode()) * 31 + Long.hashCode(this.createdAtEpochMillis)) * 31 + Integer.hashCode(this.integrityVersion);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockCredential))
      return false; 
    paramObject = paramObject;
    return (this.schemaVersion != ((DesktopAppLockCredential)paramObject).schemaVersion) ? false : (!Intrinsics.areEqual(this.algorithm, ((DesktopAppLockCredential)paramObject).algorithm) ? false : ((this.iterations != ((DesktopAppLockCredential)paramObject).iterations) ? false : (!Intrinsics.areEqual(this.saltBase64, ((DesktopAppLockCredential)paramObject).saltBase64) ? false : (!Intrinsics.areEqual(this.verifierBase64, ((DesktopAppLockCredential)paramObject).verifierBase64) ? false : ((this.createdAtEpochMillis != ((DesktopAppLockCredential)paramObject).createdAtEpochMillis) ? false : (!(this.integrityVersion != ((DesktopAppLockCredential)paramObject).integrityVersion)))))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCredential$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopAppLockCredential> serializer() {
      return (KSerializer<DesktopAppLockCredential>)DesktopAppLockCredential.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCredential.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */