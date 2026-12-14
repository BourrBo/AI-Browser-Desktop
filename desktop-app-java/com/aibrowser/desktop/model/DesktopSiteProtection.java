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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000L\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\004\n\002\020\b\n\000\n\002\030\002\n\002\b\r\n\002\020\016\n\000\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 #2\0020\001:\002\"#B\037\022\n\b\002\020\002\032\004\030\0010\003\022\n\b\002\020\004\032\004\030\0010\003¢\006\004\b\005\020\006B/\b\020\022\006\020\007\032\0020\b\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\t\032\004\030\0010\n¢\006\004\b\005\020\013J\020\020\020\032\004\030\0010\003HÆ\003¢\006\002\020\rJ\020\020\021\032\004\030\0010\003HÆ\003¢\006\002\020\rJ&\020\022\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\n\b\002\020\004\032\004\030\0010\003HÆ\001¢\006\002\020\023J\024\020\024\032\0020\0032\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\bHÖ\004J\n\020\027\032\0020\030HÖ\004J)\020\031\032\0020\0322\006\020\033\032\0020\0002\006\020\034\032\0020\0352\006\020\036\032\0020\037H\001b\002\b!¢\006\002\b R\025\020\002\032\004\030\0010\003¢\006\n\n\002\020\016\032\004\b\f\020\rR\025\020\004\032\004\030\0010\003¢\006\n\n\002\020\016\032\004\b\017\020\rÊ\001\002\b%Ê\001\f\b&\022\b\b'\022\004\b\003\020\002¨\006$"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSiteProtection;", "", "blockTrackers", "", "blockThirdPartyCookies", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Boolean;Ljava/lang/Boolean;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBlockTrackers", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBlockThirdPartyCookies", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/aibrowser/desktop/model/DesktopSiteProtection;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSiteProtection {
  public static final Companion Companion = new Companion((byte)0);
  
  private final Boolean blockTrackers;
  
  private final Boolean blockThirdPartyCookies;
  
  private DesktopSiteProtection(Boolean paramBoolean1, Boolean paramBoolean2) {
    this.blockTrackers = paramBoolean1;
    this.blockThirdPartyCookies = paramBoolean2;
  }
  
  public final Boolean getBlockTrackers() {
    return this.blockTrackers;
  }
  
  public final Boolean getBlockThirdPartyCookies() {
    return this.blockThirdPartyCookies;
  }
  
  public final String toString() {
    return "DesktopSiteProtection(blockTrackers=" + this.blockTrackers + ", blockThirdPartyCookies=" + this.blockThirdPartyCookies + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (this.blockTrackers == null) ? 0 : this.blockTrackers.hashCode()) * 31 + ((this.blockThirdPartyCookies == null) ? 0 : this.blockThirdPartyCookies.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSiteProtection))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.blockTrackers, ((DesktopSiteProtection)paramObject).blockTrackers) ? false : (!!Intrinsics.areEqual(this.blockThirdPartyCookies, ((DesktopSiteProtection)paramObject).blockThirdPartyCookies));
  }
  
  public DesktopSiteProtection() {
    this((Boolean)null, (Boolean)null, 3);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSiteProtection$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopSiteProtection;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopSiteProtection> serializer() {
      return (KSerializer<DesktopSiteProtection>)DesktopSiteProtection.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopSiteProtection.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */