package com.aibrowser.desktop.engine.webview2.protocol;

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

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\020\t\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\013\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 &2\0020\001:\002%&B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bB7\b\020\022\006\020\t\032\0020\n\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\006\020\005\032\0020\006\022\b\020\013\032\004\030\0010\f¢\006\004\b\007\020\rJ\t\020\023\032\0020\003HÆ\003J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\006HÆ\003J'\020\026\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\006HÆ\001J\024\020\027\032\0020\0302\b\020\031\032\004\030\0010\001HÖ\004J\n\020\032\032\0020\nHÖ\004J\n\020\033\032\0020\003HÖ\004J)\020\034\032\0020\0352\006\020\036\032\0020\0002\006\020\037\032\0020 2\006\020!\032\0020\"H\001b\002\b$¢\006\002\b#R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\016\020\017R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\020\020\017R\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\021\020\022Ê\001\002\b(Ê\001\f\b)\022\b\b*\022\004\b\003\020\002¨\006'"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;", "", "pipeName", "", "credential", "parentPid", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPipeName", "()Ljava/lang/String;", "getCredential", "getParentPid", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class RendererBootstrap {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String pipeName;
  
  private final String credential;
  
  private final long parentPid;
  
  public RendererBootstrap(String paramString1, String paramString2, long paramLong) {
    this.pipeName = paramString1;
    this.credential = paramString2;
    this.parentPid = paramLong;
  }
  
  public final String getPipeName() {
    return this.pipeName;
  }
  
  public final String getCredential() {
    return this.credential;
  }
  
  public final String toString() {
    return "RendererBootstrap(pipeName=" + this.pipeName + ", credential=" + this.credential + ", parentPid=" + this.parentPid + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.pipeName.hashCode()) * 31 + this.credential.hashCode()) * 31 + Long.hashCode(this.parentPid);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof RendererBootstrap))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.pipeName, ((RendererBootstrap)paramObject).pipeName) ? false : (!Intrinsics.areEqual(this.credential, ((RendererBootstrap)paramObject).credential) ? false : (!(this.parentPid != ((RendererBootstrap)paramObject).parentPid)));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<RendererBootstrap> serializer() {
      return (KSerializer<RendererBootstrap>)RendererBootstrap.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\protocol\RendererBootstrap.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */