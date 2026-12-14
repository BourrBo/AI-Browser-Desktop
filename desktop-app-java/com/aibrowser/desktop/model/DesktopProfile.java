package com.aibrowser.desktop.model;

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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020 \n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\035\n\002\020\013\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\b\030\000 H2\0020\001:\002HIB§\001\022\b\b\002\020\002\032\0020\003\022\016\b\002\020\004\032\b\022\004\022\0020\0060\005\022\016\b\002\020\007\032\b\022\004\022\0020\b0\005\022\016\b\002\020\t\032\b\022\004\022\0020\n0\005\022\n\b\002\020\013\032\004\030\0010\f\022\016\b\002\020\r\032\b\022\004\022\0020\0160\005\022\016\b\002\020\017\032\b\022\004\022\0020\0200\005\022\016\b\002\020\021\032\b\022\004\022\0020\0220\005\022\016\b\002\020\023\032\b\022\004\022\0020\0240\005\022\016\b\002\020\025\032\b\022\004\022\0020\0260\005\022\b\b\002\020\027\032\0020\030¢\006\004\b\031\020\032B·\001\b\020\022\006\020\033\032\0020\003\022\006\020\002\032\0020\003\022\016\020\004\032\n\022\004\022\0020\006\030\0010\005\022\016\020\007\032\n\022\004\022\0020\b\030\0010\005\022\016\020\t\032\n\022\004\022\0020\n\030\0010\005\022\b\020\013\032\004\030\0010\f\022\016\020\r\032\n\022\004\022\0020\016\030\0010\005\022\016\020\017\032\n\022\004\022\0020\020\030\0010\005\022\016\020\021\032\n\022\004\022\0020\022\030\0010\005\022\016\020\023\032\n\022\004\022\0020\024\030\0010\005\022\016\020\025\032\n\022\004\022\0020\026\030\0010\005\022\b\020\027\032\004\030\0010\030\022\b\020\034\032\004\030\0010\035¢\006\004\b\031\020\036J\t\020.\032\0020\003HÆ\003J\017\020/\032\b\022\004\022\0020\0060\005HÆ\003J\017\0200\032\b\022\004\022\0020\b0\005HÆ\003J\017\0201\032\b\022\004\022\0020\n0\005HÆ\003J\013\0202\032\004\030\0010\fHÆ\003J\017\0203\032\b\022\004\022\0020\0160\005HÆ\003J\017\0204\032\b\022\004\022\0020\0200\005HÆ\003J\017\0205\032\b\022\004\022\0020\0220\005HÆ\003J\017\0206\032\b\022\004\022\0020\0240\005HÆ\003J\017\0207\032\b\022\004\022\0020\0260\005HÆ\003J\t\0208\032\0020\030HÆ\003J©\001\0209\032\0020\0002\b\b\002\020\002\032\0020\0032\016\b\002\020\004\032\b\022\004\022\0020\0060\0052\016\b\002\020\007\032\b\022\004\022\0020\b0\0052\016\b\002\020\t\032\b\022\004\022\0020\n0\0052\n\b\002\020\013\032\004\030\0010\f2\016\b\002\020\r\032\b\022\004\022\0020\0160\0052\016\b\002\020\017\032\b\022\004\022\0020\0200\0052\016\b\002\020\021\032\b\022\004\022\0020\0220\0052\016\b\002\020\023\032\b\022\004\022\0020\0240\0052\016\b\002\020\025\032\b\022\004\022\0020\0260\0052\b\b\002\020\027\032\0020\030HÆ\001J\024\020:\032\0020;2\b\020<\032\004\030\0010\001HÖ\004J\n\020=\032\0020\003HÖ\004J\n\020>\032\0020\fHÖ\004J)\020?\032\0020@2\006\020A\032\0020\0002\006\020B\032\0020C2\006\020D\032\0020EH\001b\002\bG¢\006\002\bFR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\037\020 R\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b!\020\"R\027\020\007\032\b\022\004\022\0020\b0\005¢\006\b\n\000\032\004\b#\020\"R\027\020\t\032\b\022\004\022\0020\n0\005¢\006\b\n\000\032\004\b$\020\"R\023\020\013\032\004\030\0010\f¢\006\b\n\000\032\004\b%\020&R\027\020\r\032\b\022\004\022\0020\0160\005¢\006\b\n\000\032\004\b'\020\"R\027\020\017\032\b\022\004\022\0020\0200\005¢\006\b\n\000\032\004\b(\020\"R\027\020\021\032\b\022\004\022\0020\0220\005¢\006\b\n\000\032\004\b)\020\"R\027\020\023\032\b\022\004\022\0020\0240\005¢\006\b\n\000\032\004\b*\020\"R\027\020\025\032\b\022\004\022\0020\0260\005¢\006\b\n\000\032\004\b+\020\"R\021\020\027\032\0020\030¢\006\b\n\000\032\004\b,\020-Ê\001\002\bKÊ\001\f\bL\022\b\bM\022\004\b\003\020\002¨\006J"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopProfile;", "", "schemaVersion", "", "bookmarks", "", "Lcom/aibrowser/desktop/model/DesktopBookmark;", "history", "Lcom/aibrowser/desktop/model/DesktopHistoryEntry;", "tabs", "Lcom/aibrowser/desktop/model/DesktopSavedTab;", "selectedTabId", "", "groups", "Lcom/aibrowser/desktop/model/DesktopTabGroup;", "recentlyClosed", "Lcom/aibrowser/desktop/model/DesktopRecentlyClosedTab;", "downloads", "Lcom/aibrowser/desktop/model/DesktopDownload;", "offlinePages", "Lcom/aibrowser/desktop/model/DesktopOfflinePage;", "webApps", "Lcom/aibrowser/desktop/model/DesktopWebApp;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchemaVersion", "()I", "getBookmarks", "()Ljava/util/List;", "getHistory", "getTabs", "getSelectedTabId", "()Ljava/lang/String;", "getGroups", "getRecentlyClosed", "getDownloads", "getOfflinePages", "getWebApps", "getSettings", "()Lcom/aibrowser/desktop/model/DesktopSettings;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$AI_Browser_desktop_app", "Lkotlin/jvm/JvmStatic;", "Companion", "$serializer", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopProfile {
  public static final Companion Companion = new Companion((byte)0);
  
  private final int schemaVersion;
  
  private final List<DesktopBookmark> bookmarks;
  
  private final List<DesktopHistoryEntry> history;
  
  private final List<DesktopSavedTab> tabs;
  
  private final String selectedTabId;
  
  private final List<DesktopTabGroup> groups;
  
  private final List<DesktopRecentlyClosedTab> recentlyClosed;
  
  private final List<DesktopDownload> downloads;
  
  private final List<DesktopOfflinePage> offlinePages;
  
  private final List<DesktopWebApp> webApps;
  
  private final DesktopSettings settings;
  
  @JvmField
  private static final Lazy<KSerializer<Object>>[] $childSerializers;
  
  private DesktopProfile(int paramInt, List<DesktopBookmark> paramList, List<DesktopHistoryEntry> paramList1, List<DesktopSavedTab> paramList2, String paramString, List<DesktopTabGroup> paramList3, List<DesktopRecentlyClosedTab> paramList4, List<DesktopDownload> paramList5, List<DesktopOfflinePage> paramList6, List<DesktopWebApp> paramList7, DesktopSettings paramDesktopSettings) {
    this.schemaVersion = paramInt;
    this.bookmarks = paramList;
    this.history = paramList1;
    this.tabs = paramList2;
    this.selectedTabId = paramString;
    this.groups = paramList3;
    this.recentlyClosed = paramList4;
    this.downloads = paramList5;
    this.offlinePages = paramList6;
    this.webApps = paramList7;
    this.settings = paramDesktopSettings;
  }
  
  public final int getSchemaVersion() {
    return this.schemaVersion;
  }
  
  public final List<DesktopBookmark> getBookmarks() {
    return this.bookmarks;
  }
  
  public final List<DesktopHistoryEntry> getHistory() {
    return this.history;
  }
  
  public final List<DesktopSavedTab> getTabs() {
    return this.tabs;
  }
  
  public final String getSelectedTabId() {
    return this.selectedTabId;
  }
  
  public final List<DesktopTabGroup> getGroups() {
    return this.groups;
  }
  
  public final List<DesktopRecentlyClosedTab> getRecentlyClosed() {
    return this.recentlyClosed;
  }
  
  public final List<DesktopDownload> getDownloads() {
    return this.downloads;
  }
  
  public final List<DesktopOfflinePage> getOfflinePages() {
    return this.offlinePages;
  }
  
  public final List<DesktopWebApp> getWebApps() {
    return this.webApps;
  }
  
  public final DesktopSettings getSettings() {
    return this.settings;
  }
  
  public final String toString() {
    return "DesktopProfile(schemaVersion=" + this.schemaVersion + ", bookmarks=" + this.bookmarks + ", history=" + this.history + ", tabs=" + this.tabs + ", selectedTabId=" + this.selectedTabId + ", groups=" + this.groups + ", recentlyClosed=" + this.recentlyClosed + ", downloads=" + this.downloads + ", offlinePages=" + this.offlinePages + ", webApps=" + this.webApps + ", settings=" + this.settings + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = Integer.hashCode(this.schemaVersion)) * 31 + this.bookmarks.hashCode()) * 31 + this.history.hashCode()) * 31 + this.tabs.hashCode()) * 31 + ((this.selectedTabId == null) ? 0 : this.selectedTabId.hashCode())) * 31 + this.groups.hashCode()) * 31 + this.recentlyClosed.hashCode()) * 31 + this.downloads.hashCode()) * 31 + this.offlinePages.hashCode()) * 31 + this.webApps.hashCode()) * 31 + this.settings.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopProfile))
      return false; 
    paramObject = paramObject;
    return (this.schemaVersion != ((DesktopProfile)paramObject).schemaVersion) ? false : (!Intrinsics.areEqual(this.bookmarks, ((DesktopProfile)paramObject).bookmarks) ? false : (!Intrinsics.areEqual(this.history, ((DesktopProfile)paramObject).history) ? false : (!Intrinsics.areEqual(this.tabs, ((DesktopProfile)paramObject).tabs) ? false : (!Intrinsics.areEqual(this.selectedTabId, ((DesktopProfile)paramObject).selectedTabId) ? false : (!Intrinsics.areEqual(this.groups, ((DesktopProfile)paramObject).groups) ? false : (!Intrinsics.areEqual(this.recentlyClosed, ((DesktopProfile)paramObject).recentlyClosed) ? false : (!Intrinsics.areEqual(this.downloads, ((DesktopProfile)paramObject).downloads) ? false : (!Intrinsics.areEqual(this.offlinePages, ((DesktopProfile)paramObject).offlinePages) ? false : (!Intrinsics.areEqual(this.webApps, ((DesktopProfile)paramObject).webApps) ? false : (!!Intrinsics.areEqual(this.settings, ((DesktopProfile)paramObject).settings)))))))))));
  }
  
  public DesktopProfile() {
    this(0, (List)null, (List)null, (List)null, (String)null, (List)null, (List)null, (List)null, (List)null, (List)null, (DesktopSettings)null, 2047);
  }
  
  static {
    Lazy[] arrayOfLazy;
    (arrayOfLazy = new Lazy[11])[0] = null;
    arrayOfLazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopBookmark.$serializer.INSTANCE));
    arrayOfLazy[2] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopHistoryEntry.$serializer.INSTANCE));
    arrayOfLazy[3] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopSavedTab.$serializer.INSTANCE));
    arrayOfLazy[4] = null;
    arrayOfLazy[5] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopTabGroup.$serializer.INSTANCE));
    arrayOfLazy[6] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopRecentlyClosedTab.$serializer.INSTANCE));
    arrayOfLazy[7] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopDownload.$serializer.INSTANCE));
    arrayOfLazy[8] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopOfflinePage.$serializer.INSTANCE));
    arrayOfLazy[9] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> (KSerializer)new ArrayListSerializer((KSerializer)DesktopWebApp.$serializer.INSTANCE));
    arrayOfLazy[10] = null;
    $childSerializers = (Lazy<KSerializer<Object>>[])arrayOfLazy;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\006\032\b\022\004\022\0020\b0\007R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopProfile$Companion;", "", "<init>", "()V", "CURRENT_SCHEMA_VERSION", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopProfile;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopProfile> serializer() {
      return (KSerializer<DesktopProfile>)DesktopProfile.$serializer.INSTANCE;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopProfile.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */