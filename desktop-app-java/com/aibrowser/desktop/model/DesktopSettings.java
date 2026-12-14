package com.aibrowser.desktop.model;

import com.aibrowser.desktop.search.DesktopSafeSearchLevel;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000z\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\007\n\002\020\"\n\000\n\002\020$\n\002\030\002\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b/\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 Y2\0020\001:\002XYB¹\001\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\005\022\b\b\002\020\007\032\0020\b\022\b\b\002\020\t\032\0020\n\022\b\b\002\020\013\032\0020\f\022\b\b\002\020\r\032\0020\005\022\b\b\002\020\016\032\0020\017\022\b\b\002\020\020\032\0020\005\022\b\b\002\020\021\032\0020\005\022\b\b\002\020\022\032\0020\005\022\b\b\002\020\023\032\0020\005\022\b\b\002\020\024\032\0020\005\022\b\b\002\020\025\032\0020\f\022\016\b\002\020\026\032\b\022\004\022\0020\f0\027\022\024\b\002\020\030\032\016\022\004\022\0020\f\022\004\022\0020\0320\031¢\006\004\b\033\020\034B½\001\b\020\022\006\020\035\032\0020\036\022\b\020\002\032\004\030\0010\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\b\020\007\032\004\030\0010\b\022\b\020\t\032\004\030\0010\n\022\b\020\013\032\004\030\0010\f\022\006\020\r\032\0020\005\022\b\020\016\032\004\030\0010\017\022\006\020\020\032\0020\005\022\006\020\021\032\0020\005\022\006\020\022\032\0020\005\022\006\020\023\032\0020\005\022\006\020\024\032\0020\005\022\b\020\025\032\004\030\0010\f\022\016\020\026\032\n\022\004\022\0020\f\030\0010\027\022\024\020\030\032\020\022\004\022\0020\f\022\004\022\0020\032\030\0010\031\022\b\020\037\032\004\030\0010 ¢\006\004\b\033\020!J\t\020:\032\0020\003HÆ\003J\t\020;\032\0020\005HÆ\003J\t\020<\032\0020\005HÆ\003J\t\020=\032\0020\bHÆ\003J\t\020>\032\0020\nHÆ\003J\t\020?\032\0020\fHÆ\003J\t\020@\032\0020\005HÆ\003J\t\020A\032\0020\017HÆ\003J\t\020B\032\0020\005HÆ\003J\t\020C\032\0020\005HÆ\003J\t\020D\032\0020\005HÆ\003J\t\020E\032\0020\005HÆ\003J\t\020F\032\0020\005HÆ\003J\t\020G\032\0020\fHÆ\003J\017\020H\032\b\022\004\022\0020\f0\027HÆ\003J\025\020I\032\016\022\004\022\0020\f\022\004\022\0020\0320\031HÆ\003J»\001\020J\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\b\b\002\020\007\032\0020\b2\b\b\002\020\t\032\0020\n2\b\b\002\020\013\032\0020\f2\b\b\002\020\r\032\0020\0052\b\b\002\020\016\032\0020\0172\b\b\002\020\020\032\0020\0052\b\b\002\020\021\032\0020\0052\b\b\002\020\022\032\0020\0052\b\b\002\020\023\032\0020\0052\b\b\002\020\024\032\0020\0052\b\b\002\020\025\032\0020\f2\016\b\002\020\026\032\b\022\004\022\0020\f0\0272\024\b\002\020\030\032\016\022\004\022\0020\f\022\004\022\0020\0320\031HÆ\001J\024\020K\032\0020\0052\b\020L\032\004\030\0010\001HÖ\004J\n\020M\032\0020\036HÖ\004J\n\020N\032\0020\fHÖ\004J)\020O\032\0020P2\006\020Q\032\0020\0002\006\020R\032\0020S2\006\020T\032\0020UH\001b\002\bW¢\006\002\bVR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\"\020#R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b$\020%R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b&\020%R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b'\020(R\021\020\t\032\0020\n¢\006\b\n\000\032\004\b)\020*R\021\020\013\032\0020\f¢\006\b\n\000\032\004\b+\020,R\021\020\r\032\0020\005¢\006\b\n\000\032\004\b-\020%R\021\020\016\032\0020\017¢\006\b\n\000\032\004\b.\020/R\021\020\020\032\0020\005¢\006\b\n\000\032\004\b0\020%R\021\020\021\032\0020\005¢\006\b\n\000\032\004\b1\020%R\021\020\022\032\0020\005¢\006\b\n\000\032\004\b2\020%R\021\020\023\032\0020\005¢\006\b\n\000\032\004\b3\020%R\021\020\024\032\0020\005¢\006\b\n\000\032\004\b4\020%R\021\020\025\032\0020\f¢\006\b\n\000\032\004\b5\020,R\027\020\026\032\b\022\004\022\0020\f0\027¢\006\b\n\000\032\004\b6\0207R\035\020\030\032\016\022\004\022\0020\f\022\004\022\0020\0320\031¢\006\b\n\000\032\004\b8\0209Ê\001\002\b[Ê\001\f\b\\\022\b\b]\022\004\b\003\020\002¨\006Z"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSettings;", "", "theme", "Lcom/aibrowser/desktop/model/DesktopThemePreference;", "highContrast", "", "requireAppVerification", "searchProvider", "Lcom/aibrowser/desktop/model/DesktopSearchProvider;", "safeSearch", "Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;", "aiBrowserBaseUrl", "", "httpsOnly", "cookiePolicy", "Lcom/aibrowser/desktop/model/DesktopCookiePolicy;", "blockTrackers", "fingerprintingProtection", "blockSuspiciousNavigation", "blockRiskyDownloads", "clearSiteDataOnExit", "customUserAgent", "enabledExtensionIds", "", "siteProtections", "", "Lcom/aibrowser/desktop/model/DesktopSiteProtection;", "<init>", "(Lcom/aibrowser/desktop/model/DesktopThemePreference;ZZLcom/aibrowser/desktop/model/DesktopSearchProvider;Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopCookiePolicy;ZZZZZLjava/lang/String;Ljava/util/Set;Ljava/util/Map;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILcom/aibrowser/desktop/model/DesktopThemePreference;ZZLcom/aibrowser/desktop/model/DesktopSearchProvider;Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopCookiePolicy;ZZZZZLjava/lang/String;Ljava/util/Set;Ljava/util/Map;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTheme", "()Lcom/aibrowser/desktop/model/DesktopThemePreference;", "getHighContrast", "()Z", "getRequireAppVerification", "getSearchProvider", "()Lcom/aibrowser/desktop/model/DesktopSearchProvider;", "getSafeSearch", "()Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;", "getAiBrowserBaseUrl", "()Ljava/lang/String;", "getHttpsOnly", "getCookiePolicy", "()Lcom/aibrowser/desktop/model/DesktopCookiePolicy;", "getBlockTrackers", "getFingerprintingProtection", "getBlockSuspiciousNavigation", "getBlockRiskyDownloads", "getClearSiteDataOnExit", "getCustomUserAgent", "getEnabledExtensionIds", "()Ljava/util/Set;", "getSiteProtections", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "$serializer", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSettings {
  public static final Companion Companion = new Companion((byte)0);
  
  private final DesktopThemePreference theme;
  
  private final boolean highContrast;
  
  private final boolean requireAppVerification;
  
  private final DesktopSearchProvider searchProvider;
  
  private final DesktopSafeSearchLevel safeSearch;
  
  private final String aiBrowserBaseUrl;
  
  private final boolean httpsOnly;
  
  private final DesktopCookiePolicy cookiePolicy;
  
  private final boolean blockTrackers;
  
  private final boolean fingerprintingProtection;
  
  private final boolean blockSuspiciousNavigation;
  
  private final boolean blockRiskyDownloads;
  
  private final boolean clearSiteDataOnExit;
  
  private final String customUserAgent;
  
  private final Set<String> enabledExtensionIds;
  
  private final Map<String, DesktopSiteProtection> siteProtections;
  
  @JvmField
  public static final int $stable;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  private DesktopSettings(DesktopThemePreference paramDesktopThemePreference, boolean paramBoolean1, boolean paramBoolean2, DesktopSearchProvider paramDesktopSearchProvider, DesktopSafeSearchLevel paramDesktopSafeSearchLevel, String paramString1, boolean paramBoolean3, DesktopCookiePolicy paramDesktopCookiePolicy, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6, boolean paramBoolean7, boolean paramBoolean8, String paramString2, Set<String> paramSet, Map<String, DesktopSiteProtection> paramMap) {
    this.theme = paramDesktopThemePreference;
    this.highContrast = paramBoolean1;
    this.requireAppVerification = paramBoolean2;
    this.searchProvider = paramDesktopSearchProvider;
    this.safeSearch = paramDesktopSafeSearchLevel;
    this.aiBrowserBaseUrl = paramString1;
    this.httpsOnly = paramBoolean3;
    this.cookiePolicy = paramDesktopCookiePolicy;
    this.blockTrackers = paramBoolean4;
    this.fingerprintingProtection = paramBoolean5;
    this.blockSuspiciousNavigation = paramBoolean6;
    this.blockRiskyDownloads = paramBoolean7;
    this.clearSiteDataOnExit = paramBoolean8;
    this.customUserAgent = paramString2;
    this.enabledExtensionIds = paramSet;
    this.siteProtections = paramMap;
  }
  
  public final DesktopThemePreference getTheme() {
    return this.theme;
  }
  
  public final boolean getHighContrast() {
    return this.highContrast;
  }
  
  public final boolean getRequireAppVerification() {
    return this.requireAppVerification;
  }
  
  public final DesktopSearchProvider getSearchProvider() {
    return this.searchProvider;
  }
  
  public final DesktopSafeSearchLevel getSafeSearch() {
    return this.safeSearch;
  }
  
  public final String getAiBrowserBaseUrl() {
    return this.aiBrowserBaseUrl;
  }
  
  public final boolean getHttpsOnly() {
    return this.httpsOnly;
  }
  
  public final DesktopCookiePolicy getCookiePolicy() {
    return this.cookiePolicy;
  }
  
  public final boolean getBlockTrackers() {
    return this.blockTrackers;
  }
  
  public final boolean getFingerprintingProtection() {
    return this.fingerprintingProtection;
  }
  
  public final boolean getBlockSuspiciousNavigation() {
    return this.blockSuspiciousNavigation;
  }
  
  public final boolean getClearSiteDataOnExit() {
    return this.clearSiteDataOnExit;
  }
  
  public final String getCustomUserAgent() {
    return this.customUserAgent;
  }
  
  public final Set<String> getEnabledExtensionIds() {
    return this.enabledExtensionIds;
  }
  
  public final Map<String, DesktopSiteProtection> getSiteProtections() {
    return this.siteProtections;
  }
  
  public final String toString() {
    return "DesktopSettings(theme=" + this.theme + ", highContrast=" + this.highContrast + ", requireAppVerification=" + this.requireAppVerification + ", searchProvider=" + this.searchProvider + ", safeSearch=" + this.safeSearch + ", aiBrowserBaseUrl=" + this.aiBrowserBaseUrl + ", httpsOnly=" + this.httpsOnly + ", cookiePolicy=" + this.cookiePolicy + ", blockTrackers=" + this.blockTrackers + ", fingerprintingProtection=" + this.fingerprintingProtection + ", blockSuspiciousNavigation=" + this.blockSuspiciousNavigation + ", blockRiskyDownloads=" + this.blockRiskyDownloads + ", clearSiteDataOnExit=" + this.clearSiteDataOnExit + ", customUserAgent=" + this.customUserAgent + ", enabledExtensionIds=" + this.enabledExtensionIds + ", siteProtections=" + this.siteProtections + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.theme.hashCode()) * 31 + Boolean.hashCode(this.highContrast)) * 31 + Boolean.hashCode(this.requireAppVerification)) * 31 + this.searchProvider.hashCode()) * 31 + this.safeSearch.hashCode()) * 31 + this.aiBrowserBaseUrl.hashCode()) * 31 + Boolean.hashCode(this.httpsOnly)) * 31 + this.cookiePolicy.hashCode()) * 31 + Boolean.hashCode(this.blockTrackers)) * 31 + Boolean.hashCode(this.fingerprintingProtection)) * 31 + Boolean.hashCode(this.blockSuspiciousNavigation)) * 31 + Boolean.hashCode(this.blockRiskyDownloads)) * 31 + Boolean.hashCode(this.clearSiteDataOnExit)) * 31 + this.customUserAgent.hashCode()) * 31 + this.enabledExtensionIds.hashCode()) * 31 + this.siteProtections.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSettings))
      return false; 
    paramObject = paramObject;
    return (this.theme != ((DesktopSettings)paramObject).theme) ? false : ((this.highContrast != ((DesktopSettings)paramObject).highContrast) ? false : ((this.requireAppVerification != ((DesktopSettings)paramObject).requireAppVerification) ? false : ((this.searchProvider != ((DesktopSettings)paramObject).searchProvider) ? false : ((this.safeSearch != ((DesktopSettings)paramObject).safeSearch) ? false : (!Intrinsics.areEqual(this.aiBrowserBaseUrl, ((DesktopSettings)paramObject).aiBrowserBaseUrl) ? false : ((this.httpsOnly != ((DesktopSettings)paramObject).httpsOnly) ? false : ((this.cookiePolicy != ((DesktopSettings)paramObject).cookiePolicy) ? false : ((this.blockTrackers != ((DesktopSettings)paramObject).blockTrackers) ? false : ((this.fingerprintingProtection != ((DesktopSettings)paramObject).fingerprintingProtection) ? false : ((this.blockSuspiciousNavigation != ((DesktopSettings)paramObject).blockSuspiciousNavigation) ? false : ((this.blockRiskyDownloads != ((DesktopSettings)paramObject).blockRiskyDownloads) ? false : ((this.clearSiteDataOnExit != ((DesktopSettings)paramObject).clearSiteDataOnExit) ? false : (!Intrinsics.areEqual(this.customUserAgent, ((DesktopSettings)paramObject).customUserAgent) ? false : (!Intrinsics.areEqual(this.enabledExtensionIds, ((DesktopSettings)paramObject).enabledExtensionIds) ? false : (!!Intrinsics.areEqual(this.siteProtections, ((DesktopSettings)paramObject).siteProtections))))))))))))))));
  }
  
  public DesktopSettings() {
    this((DesktopThemePreference)null, false, false, (DesktopSearchProvider)null, (DesktopSafeSearchLevel)null, (String)null, false, (DesktopCookiePolicy)null, false, false, false, false, false, (String)null, (Set)null, (Map)null, 65535);
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[16])[0] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopThemePreference.Companion.serializer());
    arrayOfLazy[1] = null;
    arrayOfLazy[2] = null;
    arrayOfLazy[3] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopSearchProvider.Companion.serializer());
    arrayOfLazy[4] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopSafeSearchLevel.Companion.serializer());
    arrayOfLazy[5] = null;
    arrayOfLazy[6] = null;
    arrayOfLazy[7] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> DesktopCookiePolicy.Companion.serializer());
    arrayOfLazy[8] = null;
    arrayOfLazy[9] = null;
    arrayOfLazy[10] = null;
    arrayOfLazy[11] = null;
    arrayOfLazy[12] = null;
    arrayOfLazy[13] = null;
    arrayOfLazy[14] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new LinkedHashSetSerializer((KSerializer)StringSerializer.INSTANCE));
    arrayOfLazy[15] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new LinkedHashMapSerializer((KSerializer)StringSerializer.INSTANCE, (KSerializer)DesktopSiteProtection.$serializer.INSTANCE));
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSettings$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopSettings;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopSettings> serializer() {
      return (KSerializer<DesktopSettings>)DesktopSettings.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopSettings.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */