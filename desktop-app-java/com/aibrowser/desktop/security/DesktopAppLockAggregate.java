package com.aibrowser.desktop.security;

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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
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

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000p\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\004\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\022\n\002\020\016\n\002\b\f\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 A2\0020\001:\002ABBO\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\n\b\002\020\006\032\004\030\0010\007\022\b\b\002\020\b\032\0020\t\022\b\b\002\020\n\032\0020\013\022\b\b\002\020\f\032\0020\003\022\b\b\002\020\r\032\0020\016¢\006\004\b\017\020\020BY\b\020\022\006\020\021\032\0020\003\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\b\020\006\032\004\030\0010\007\022\006\020\b\032\0020\t\022\b\020\n\032\004\030\0010\013\022\006\020\f\032\0020\003\022\006\020\r\032\0020\016\022\b\020\022\032\004\030\0010\023¢\006\004\b\017\020\024J\n\020+\032\0020,H\004J\t\020-\032\0020\003HÆ\003J\t\020.\032\0020\005HÆ\003J\013\020/\032\004\030\0010\007HÆ\003J\t\0200\032\0020\tHÆ\003J\t\0201\032\0020\013HÆ\003J\t\0202\032\0020\003HÆ\003J\t\0203\032\0020\016HÆ\003JQ\0204\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\n\b\002\020\006\032\004\030\0010\0072\b\b\002\020\b\032\0020\t2\b\b\002\020\n\032\0020\0132\b\b\002\020\f\032\0020\0032\b\b\002\020\r\032\0020\016HÆ\001J\024\0205\032\0020\t2\b\0206\032\004\030\0010\001HÖ\004J\n\0207\032\0020\003HÖ\004J)\0208\032\002092\006\020:\032\0020\0002\006\020;\032\0020<2\006\020=\032\0020>H\001b\002\b@¢\006\002\b?R \020\002\032\0020\0038\006X\004r\002\b\031¢\006\016\n\000\022\004\b\025\020\026\032\004\b\027\020\030R \020\004\032\0020\0058\006X\004r\002\b\031¢\006\016\n\000\022\004\b\032\020\026\032\004\b\033\020\034R\"\020\006\032\004\030\0010\0078\006X\004r\002\b\031¢\006\016\n\000\022\004\b\035\020\026\032\004\b\036\020\037R \020\b\032\0020\t8\006X\004r\002\b\031¢\006\016\n\000\022\004\b \020\026\032\004\b!\020\"R \020\n\032\0020\0138\006X\004r\002\b\031¢\006\016\n\000\022\004\b#\020\026\032\004\b$\020%R \020\f\032\0020\0038\006X\004r\002\b\031¢\006\016\n\000\022\004\b&\020\026\032\004\b'\020\030R \020\r\032\0020\0168\006X\004r\002\b\031¢\006\016\n\000\022\004\b(\020\026\032\004\b)\020*Ê\001\002\bDÊ\001\f\bE\022\b\bF\022\004\b\003\020\002¨\006C"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;", "", "schemaVersion", "", "mode", "Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "credential", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "quickUnlockEnabled", "", "timeout", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "failedPasswordAttempts", "cooldownUntilEpochMillis", "", "<init>", "(ILcom/aibrowser/desktop/security/DesktopAppLockMode;Lcom/aibrowser/desktop/security/DesktopAppLockCredential;ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;IJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/aibrowser/desktop/security/DesktopAppLockMode;Lcom/aibrowser/desktop/security/DesktopAppLockCredential;ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;IJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchemaVersion$annotations", "()V", "getSchemaVersion", "()I", "Lkotlinx/serialization/Required;", "getMode$annotations", "getMode", "()Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "getCredential$annotations", "getCredential", "()Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "getQuickUnlockEnabled$annotations", "getQuickUnlockEnabled", "()Z", "getTimeout$annotations", "getTimeout", "()Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "getFailedPasswordAttempts$annotations", "getFailedPasswordAttempts", "getCooldownUntilEpochMillis$annotations", "getCooldownUntilEpochMillis", "()J", "toString", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "Companion", "$serializer", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockAggregate {
  public static final Companion Companion = new Companion((byte)0);
  
  private final int schemaVersion;
  
  private final DesktopAppLockMode mode;
  
  private final DesktopAppLockCredential credential;
  
  private final boolean quickUnlockEnabled;
  
  private final DesktopAppLockTimeout timeout;
  
  private final int failedPasswordAttempts;
  
  private final long cooldownUntilEpochMillis;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  private DesktopAppLockAggregate(int paramInt1, DesktopAppLockMode paramDesktopAppLockMode, DesktopAppLockCredential paramDesktopAppLockCredential, boolean paramBoolean, DesktopAppLockTimeout paramDesktopAppLockTimeout, int paramInt2, long paramLong) {
    this.schemaVersion = paramInt1;
    this.mode = paramDesktopAppLockMode;
    this.credential = paramDesktopAppLockCredential;
    this.quickUnlockEnabled = paramBoolean;
    this.timeout = paramDesktopAppLockTimeout;
    this.failedPasswordAttempts = paramInt2;
    this.cooldownUntilEpochMillis = paramLong;
  }
  
  public final int getSchemaVersion() {
    return this.schemaVersion;
  }
  
  public final DesktopAppLockMode getMode() {
    return this.mode;
  }
  
  public final DesktopAppLockCredential getCredential() {
    return this.credential;
  }
  
  public final boolean getQuickUnlockEnabled() {
    return this.quickUnlockEnabled;
  }
  
  public final DesktopAppLockTimeout getTimeout() {
    return this.timeout;
  }
  
  public final int getFailedPasswordAttempts() {
    return this.failedPasswordAttempts;
  }
  
  public final long getCooldownUntilEpochMillis() {
    return this.cooldownUntilEpochMillis;
  }
  
  public final String toString() {
    return "DesktopAppLockAggregate(mode=" + this.mode + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = Integer.hashCode(this.schemaVersion)) * 31 + this.mode.hashCode()) * 31 + ((this.credential == null) ? 0 : this.credential.hashCode())) * 31 + Boolean.hashCode(this.quickUnlockEnabled)) * 31 + this.timeout.hashCode()) * 31 + Integer.hashCode(this.failedPasswordAttempts)) * 31 + Long.hashCode(this.cooldownUntilEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockAggregate))
      return false; 
    paramObject = paramObject;
    return (this.schemaVersion != ((DesktopAppLockAggregate)paramObject).schemaVersion) ? false : ((this.mode != ((DesktopAppLockAggregate)paramObject).mode) ? false : (!Intrinsics.areEqual(this.credential, ((DesktopAppLockAggregate)paramObject).credential) ? false : ((this.quickUnlockEnabled != ((DesktopAppLockAggregate)paramObject).quickUnlockEnabled) ? false : ((this.timeout != ((DesktopAppLockAggregate)paramObject).timeout) ? false : ((this.failedPasswordAttempts != ((DesktopAppLockAggregate)paramObject).failedPasswordAttempts) ? false : (!(this.cooldownUntilEpochMillis != ((DesktopAppLockAggregate)paramObject).cooldownUntilEpochMillis)))))));
  }
  
  public DesktopAppLockAggregate() {
    this(0, (DesktopAppLockMode)null, (DesktopAppLockCredential)null, false, (DesktopAppLockTimeout)null, 0, 0L, 127);
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[7])[0] = null;
    arrayOfLazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopAppLockMode.Companion.serializer());
    arrayOfLazy[2] = null;
    arrayOfLazy[3] = null;
    arrayOfLazy[4] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopAppLockTimeout.Companion.serializer());
    arrayOfLazy[5] = null;
    arrayOfLazy[6] = null;
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\006\032\b\022\004\022\0020\b0\007R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockAggregate$Companion;", "", "<init>", "()V", "CURRENT_SCHEMA_VERSION", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopAppLockAggregate> serializer() {
      return (KSerializer<DesktopAppLockAggregate>)DesktopAppLockAggregate.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockAggregate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */