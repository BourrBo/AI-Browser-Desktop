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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\007\n\002\020\t\n\002\b\005\n\002\020\b\n\000\n\002\030\002\n\002\b\034\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 >2\0020\001:\002=>BY\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\003\022\006\020\t\032\0020\003\022\b\020\n\032\004\030\0010\013\022\006\020\f\032\0020\003\022\006\020\r\032\0020\013¢\006\004\b\016\020\017B}\b\020\022\006\020\020\032\0020\021\022\b\020\002\032\004\030\0010\003\022\b\020\004\032\004\030\0010\003\022\b\020\005\032\004\030\0010\003\022\b\020\006\032\004\030\0010\003\022\b\020\007\032\004\030\0010\003\022\b\020\b\032\004\030\0010\003\022\b\020\t\032\004\030\0010\003\022\b\020\n\032\004\030\0010\013\022\b\020\f\032\004\030\0010\003\022\006\020\r\032\0020\013\022\b\020\022\032\004\030\0010\023¢\006\004\b\016\020\024J\t\020#\032\0020\003HÆ\003J\t\020$\032\0020\003HÆ\003J\t\020%\032\0020\003HÆ\003J\t\020&\032\0020\003HÆ\003J\t\020'\032\0020\003HÆ\003J\t\020(\032\0020\003HÆ\003J\t\020)\032\0020\003HÆ\003J\020\020*\032\004\030\0010\013HÆ\003¢\006\002\020\036J\t\020+\032\0020\003HÆ\003J\t\020,\032\0020\013HÆ\003Jt\020-\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\0032\b\b\002\020\t\032\0020\0032\n\b\002\020\n\032\004\030\0010\0132\b\b\002\020\f\032\0020\0032\b\b\002\020\r\032\0020\013HÆ\001¢\006\002\020.J\024\020/\032\002002\b\0201\032\004\030\0010\001HÖ\004J\n\0202\032\0020\021HÖ\004J\n\0203\032\0020\003HÖ\004J)\0204\032\002052\006\0206\032\0020\0002\006\0207\032\002082\006\0209\032\0020:H\001b\002\b<¢\006\002\b;R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\025\020\026R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\027\020\026R\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\030\020\026R\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\031\020\026R\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\032\020\026R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\033\020\026R\021\020\t\032\0020\003¢\006\b\n\000\032\004\b\034\020\026R\025\020\n\032\004\030\0010\013¢\006\n\n\002\020\037\032\004\b\035\020\036R\021\020\f\032\0020\003¢\006\b\n\000\032\004\b \020\026R\021\020\r\032\0020\013¢\006\b\n\000\032\004\b!\020\"Ê\001\002\b@Ê\001\f\bA\022\b\bB\022\004\b\003\020\002¨\006?"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopWebApp;", "", "id", "", "manifestUrl", "startUrl", "scopeUrl", "name", "shortName", "displayMode", "themeColorArgb", "", "shortcutFileName", "installedAtEpochMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;J)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;JLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getManifestUrl", "getStartUrl", "getScopeUrl", "getName", "getShortName", "getDisplayMode", "getThemeColorArgb", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getShortcutFileName", "getInstalledAtEpochMillis", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;J)Lcom/aibrowser/desktop/model/DesktopWebApp;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWebApp {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String id;
  
  private final String manifestUrl;
  
  private final String startUrl;
  
  private final String scopeUrl;
  
  private final String name;
  
  private final String shortName;
  
  private final String displayMode;
  
  private final Long themeColorArgb;
  
  private final String shortcutFileName;
  
  private final long installedAtEpochMillis;
  
  public DesktopWebApp(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7, Long paramLong, String paramString8, long paramLong1) {
    this.id = paramString1;
    this.manifestUrl = paramString2;
    this.startUrl = paramString3;
    this.scopeUrl = paramString4;
    this.name = paramString5;
    this.shortName = paramString6;
    this.displayMode = paramString7;
    this.themeColorArgb = paramLong;
    this.shortcutFileName = paramString8;
    this.installedAtEpochMillis = paramLong1;
  }
  
  public final String getId() {
    return this.id;
  }
  
  public final String getManifestUrl() {
    return this.manifestUrl;
  }
  
  public final String getStartUrl() {
    return this.startUrl;
  }
  
  public final String getName() {
    return this.name;
  }
  
  public final String getShortName() {
    return this.shortName;
  }
  
  public final String getDisplayMode() {
    return this.displayMode;
  }
  
  public final String getShortcutFileName() {
    return this.shortcutFileName;
  }
  
  public final String toString() {
    return "DesktopWebApp(id=" + this.id + ", manifestUrl=" + this.manifestUrl + ", startUrl=" + this.startUrl + ", scopeUrl=" + this.scopeUrl + ", name=" + this.name + ", shortName=" + this.shortName + ", displayMode=" + this.displayMode + ", themeColorArgb=" + this.themeColorArgb + ", shortcutFileName=" + this.shortcutFileName + ", installedAtEpochMillis=" + this.installedAtEpochMillis + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.id.hashCode()) * 31 + this.manifestUrl.hashCode()) * 31 + this.startUrl.hashCode()) * 31 + this.scopeUrl.hashCode()) * 31 + this.name.hashCode()) * 31 + this.shortName.hashCode()) * 31 + this.displayMode.hashCode()) * 31 + ((this.themeColorArgb == null) ? 0 : this.themeColorArgb.hashCode())) * 31 + this.shortcutFileName.hashCode()) * 31 + Long.hashCode(this.installedAtEpochMillis);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopWebApp))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.id, ((DesktopWebApp)paramObject).id) ? false : (!Intrinsics.areEqual(this.manifestUrl, ((DesktopWebApp)paramObject).manifestUrl) ? false : (!Intrinsics.areEqual(this.startUrl, ((DesktopWebApp)paramObject).startUrl) ? false : (!Intrinsics.areEqual(this.scopeUrl, ((DesktopWebApp)paramObject).scopeUrl) ? false : (!Intrinsics.areEqual(this.name, ((DesktopWebApp)paramObject).name) ? false : (!Intrinsics.areEqual(this.shortName, ((DesktopWebApp)paramObject).shortName) ? false : (!Intrinsics.areEqual(this.displayMode, ((DesktopWebApp)paramObject).displayMode) ? false : (!Intrinsics.areEqual(this.themeColorArgb, ((DesktopWebApp)paramObject).themeColorArgb) ? false : (!Intrinsics.areEqual(this.shortcutFileName, ((DesktopWebApp)paramObject).shortcutFileName) ? false : (!(this.installedAtEpochMillis != ((DesktopWebApp)paramObject).installedAtEpochMillis))))))))));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopWebApp$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopWebApp;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopWebApp> serializer() {
      return (KSerializer<DesktopWebApp>)DesktopWebApp.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopWebApp.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */