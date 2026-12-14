package com.aibrowser.desktop.model;

import com.aibrowser.desktop.search.DesktopSearchCategory;
import com.aibrowser.desktop.search.DesktopSearchLanguage;
import com.aibrowser.desktop.search.DesktopSearchResearchAnswer;
import com.aibrowser.desktop.search.DesktopSearchResult;
import com.aibrowser.desktop.search.DesktopSearchTimeRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000Á\001\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\000\n\002\020\016\n\000\n\002\020 \n\002\030\002\n\002\b\002\n\002\020\t\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\005\n\002\030\002\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\b\n\002\030\002\n\003\b\001\n\002\030\002\n\000\b\b\030\0002\0020\001Bå\004\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\016\b\002\020\006\032\b\022\004\022\0020\b0\007\022\n\b\002\020\t\032\004\030\0010\005\022\b\b\002\020\n\032\0020\013\022\016\b\002\020\f\032\b\022\004\022\0020\r0\007\022\016\b\002\020\016\032\b\022\004\022\0020\0170\007\022\016\b\002\020\020\032\b\022\004\022\0020\0210\007\022\016\b\002\020\022\032\b\022\004\022\0020\0230\007\022\016\b\002\020\024\032\b\022\004\022\0020\0250\007\022\016\b\002\020\026\032\b\022\004\022\0020\0270\007\022\016\b\002\020\030\032\b\022\004\022\0020\0310\007\022\016\b\002\020\032\032\b\022\004\022\0020\0330\007\022\b\b\002\020\034\032\0020\035\022\b\b\002\020\036\032\0020\005\022\b\b\002\020\037\032\0020 \022\b\b\002\020!\032\0020\005\022\016\b\002\020\"\032\b\022\004\022\0020#0\007\022\b\b\002\020$\032\0020\003\022\b\b\002\020%\032\0020\005\022\b\b\002\020&\032\0020\005\022\b\b\002\020'\032\0020\005\022\b\b\002\020(\032\0020)\022\b\b\002\020*\032\0020+\022\n\b\002\020,\032\004\030\0010\005\022\n\b\002\020-\032\004\030\0010.\022\b\b\002\020/\032\0020+\022\b\b\002\0200\032\0020+\022\b\b\002\0201\032\00202\022\b\b\002\0203\032\0020\005\022\b\b\002\0204\032\0020\013\022\016\b\002\0205\032\b\022\004\022\002060\007\022\016\b\002\0207\032\b\022\004\022\0020\0050\007\022\016\b\002\0208\032\b\022\004\022\0020\0050\007\022\b\b\002\0209\032\0020:\022\b\b\002\020;\032\0020<\022\b\b\002\020=\032\0020>\022\n\b\002\020?\032\004\030\0010\005\022\b\b\002\020@\032\0020+\022\b\b\002\020A\032\0020+\022\n\b\002\020B\032\004\030\0010C\022\b\b\002\020D\032\0020\003\022\n\b\002\020E\032\004\030\0010\005\022\n\b\002\020F\032\004\030\0010\005\022\b\b\002\020G\032\0020\003\022\b\b\002\020H\032\0020\003\022\b\b\002\020I\032\0020\003\022\n\b\002\020J\032\004\030\0010\005\022\b\b\002\020K\032\0020L\022\b\b\002\020M\032\0020\003\022\n\b\002\020N\032\004\030\0010\005¢\006\004\bO\020PJ\n\020\001\032\0020\003HÆ\003J\n\020\001\032\0020\005HÆ\003J\020\020\001\032\b\022\004\022\0020\b0\007HÆ\003J\f\020\001\032\004\030\0010\005HÆ\003J\n\020\001\032\0020\013HÆ\003J\020\020\001\032\b\022\004\022\0020\r0\007HÆ\003J\020\020\001\032\b\022\004\022\0020\0170\007HÆ\003J\020\020\001\032\b\022\004\022\0020\0210\007HÆ\003J\020\020 \001\032\b\022\004\022\0020\0230\007HÆ\003J\020\020¡\001\032\b\022\004\022\0020\0250\007HÆ\003J\020\020¢\001\032\b\022\004\022\0020\0270\007HÆ\003J\020\020£\001\032\b\022\004\022\0020\0310\007HÆ\003J\020\020¤\001\032\b\022\004\022\0020\0330\007HÆ\003J\n\020¥\001\032\0020\035HÆ\003J\n\020¦\001\032\0020\005HÆ\003J\n\020§\001\032\0020 HÆ\003J\n\020¨\001\032\0020\005HÆ\003J\020\020©\001\032\b\022\004\022\0020#0\007HÆ\003J\n\020ª\001\032\0020\003HÆ\003J\n\020«\001\032\0020\005HÆ\003J\n\020¬\001\032\0020\005HÆ\003J\n\020­\001\032\0020\005HÆ\003J\n\020®\001\032\0020)HÆ\003J\n\020¯\001\032\0020+HÆ\003J\f\020°\001\032\004\030\0010\005HÆ\003J\f\020±\001\032\004\030\0010.HÆ\003J\n\020²\001\032\0020+HÆ\003J\n\020³\001\032\0020+HÆ\003J\n\020´\001\032\00202HÆ\003J\n\020µ\001\032\0020\005HÆ\003J\n\020¶\001\032\0020\013HÆ\003J\020\020·\001\032\b\022\004\022\002060\007HÆ\003J\020\020¸\001\032\b\022\004\022\0020\0050\007HÆ\003J\020\020¹\001\032\b\022\004\022\0020\0050\007HÆ\003J\n\020º\001\032\0020:HÆ\003J\n\020»\001\032\0020<HÆ\003J\n\020¼\001\032\0020>HÆ\003J\f\020½\001\032\004\030\0010\005HÆ\003J\n\020¾\001\032\0020+HÆ\003J\n\020¿\001\032\0020+HÆ\003J\f\020À\001\032\004\030\0010CHÆ\003J\n\020Á\001\032\0020\003HÆ\003J\f\020Â\001\032\004\030\0010\005HÆ\003J\f\020Ã\001\032\004\030\0010\005HÆ\003J\n\020Ä\001\032\0020\003HÆ\003J\n\020Å\001\032\0020\003HÆ\003J\n\020Æ\001\032\0020\003HÆ\003J\f\020Ç\001\032\004\030\0010\005HÆ\003J\n\020È\001\032\0020LHÆ\003J\n\020É\001\032\0020\003HÆ\003J\f\020Ê\001\032\004\030\0010\005HÆ\003Jè\004\020Ë\001\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\016\b\002\020\006\032\b\022\004\022\0020\b0\0072\n\b\002\020\t\032\004\030\0010\0052\b\b\002\020\n\032\0020\0132\016\b\002\020\f\032\b\022\004\022\0020\r0\0072\016\b\002\020\016\032\b\022\004\022\0020\0170\0072\016\b\002\020\020\032\b\022\004\022\0020\0210\0072\016\b\002\020\022\032\b\022\004\022\0020\0230\0072\016\b\002\020\024\032\b\022\004\022\0020\0250\0072\016\b\002\020\026\032\b\022\004\022\0020\0270\0072\016\b\002\020\030\032\b\022\004\022\0020\0310\0072\016\b\002\020\032\032\b\022\004\022\0020\0330\0072\b\b\002\020\034\032\0020\0352\b\b\002\020\036\032\0020\0052\b\b\002\020\037\032\0020 2\b\b\002\020!\032\0020\0052\016\b\002\020\"\032\b\022\004\022\0020#0\0072\b\b\002\020$\032\0020\0032\b\b\002\020%\032\0020\0052\b\b\002\020&\032\0020\0052\b\b\002\020'\032\0020\0052\b\b\002\020(\032\0020)2\b\b\002\020*\032\0020+2\n\b\002\020,\032\004\030\0010\0052\n\b\002\020-\032\004\030\0010.2\b\b\002\020/\032\0020+2\b\b\002\0200\032\0020+2\b\b\002\0201\032\002022\b\b\002\0203\032\0020\0052\b\b\002\0204\032\0020\0132\016\b\002\0205\032\b\022\004\022\002060\0072\016\b\002\0207\032\b\022\004\022\0020\0050\0072\016\b\002\0208\032\b\022\004\022\0020\0050\0072\b\b\002\0209\032\0020:2\b\b\002\020;\032\0020<2\b\b\002\020=\032\0020>2\n\b\002\020?\032\004\030\0010\0052\b\b\002\020@\032\0020+2\b\b\002\020A\032\0020+2\n\b\002\020B\032\004\030\0010C2\b\b\002\020D\032\0020\0032\n\b\002\020E\032\004\030\0010\0052\n\b\002\020F\032\004\030\0010\0052\b\b\002\020G\032\0020\0032\b\b\002\020H\032\0020\0032\b\b\002\020I\032\0020\0032\n\b\002\020J\032\004\030\0010\0052\b\b\002\020K\032\0020L2\b\b\002\020M\032\0020\0032\n\b\002\020N\032\004\030\0010\005HÆ\001J\026\020Ì\001\032\0020\0032\t\020Í\001\032\004\030\0010\001HÖ\004J\013\020Î\001\032\0020+HÖ\004J\013\020Ï\001\032\0020\005HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\bQ\020RR\021\020\004\032\0020\005¢\006\b\n\000\032\004\bS\020TR\027\020\006\032\b\022\004\022\0020\b0\007¢\006\b\n\000\032\004\bU\020VR\023\020\t\032\004\030\0010\005¢\006\b\n\000\032\004\bW\020TR\021\020\n\032\0020\013¢\006\b\n\000\032\004\bX\020YR\027\020\f\032\b\022\004\022\0020\r0\007¢\006\b\n\000\032\004\bZ\020VR\027\020\016\032\b\022\004\022\0020\0170\007¢\006\b\n\000\032\004\b[\020VR\027\020\020\032\b\022\004\022\0020\0210\007¢\006\b\n\000\032\004\b\\\020VR\027\020\022\032\b\022\004\022\0020\0230\007¢\006\b\n\000\032\004\b]\020VR\027\020\024\032\b\022\004\022\0020\0250\007¢\006\b\n\000\032\004\b^\020VR\027\020\026\032\b\022\004\022\0020\0270\007¢\006\b\n\000\032\004\b_\020VR\027\020\030\032\b\022\004\022\0020\0310\007¢\006\b\n\000\032\004\b`\020VR\027\020\032\032\b\022\004\022\0020\0330\007¢\006\b\n\000\032\004\ba\020VR\021\020\034\032\0020\035¢\006\b\n\000\032\004\bb\020cR\021\020\036\032\0020\005¢\006\b\n\000\032\004\bd\020TR\021\020\037\032\0020 ¢\006\b\n\000\032\004\be\020fR\021\020!\032\0020\005¢\006\b\n\000\032\004\bg\020TR\027\020\"\032\b\022\004\022\0020#0\007¢\006\b\n\000\032\004\bh\020VR\021\020$\032\0020\003¢\006\b\n\000\032\004\bi\020RR\021\020%\032\0020\005¢\006\b\n\000\032\004\bj\020TR\021\020&\032\0020\005¢\006\b\n\000\032\004\bk\020TR\021\020'\032\0020\005¢\006\b\n\000\032\004\bl\020TR\021\020(\032\0020)¢\006\b\n\000\032\004\bm\020nR\021\020*\032\0020+¢\006\b\n\000\032\004\bo\020pR\023\020,\032\004\030\0010\005¢\006\b\n\000\032\004\bq\020TR\023\020-\032\004\030\0010.¢\006\b\n\000\032\004\br\020sR\021\020/\032\0020+¢\006\b\n\000\032\004\bt\020pR\021\0200\032\0020+¢\006\b\n\000\032\004\bu\020pR\021\0201\032\00202¢\006\b\n\000\032\004\bv\020wR\021\0203\032\0020\005¢\006\b\n\000\032\004\bx\020TR\021\0204\032\0020\013¢\006\b\n\000\032\004\by\020YR\027\0205\032\b\022\004\022\002060\007¢\006\b\n\000\032\004\bz\020VR\027\0207\032\b\022\004\022\0020\0050\007¢\006\b\n\000\032\004\b{\020VR\027\0208\032\b\022\004\022\0020\0050\007¢\006\b\n\000\032\004\b|\020VR\021\0209\032\0020:¢\006\b\n\000\032\004\b}\020~R\022\020;\032\0020<¢\006\t\n\000\032\005\b\020\001R\023\020=\032\0020>¢\006\n\n\000\032\006\b\001\020\001R\024\020?\032\004\030\0010\005¢\006\t\n\000\032\005\b\001\020TR\022\020@\032\0020+¢\006\t\n\000\032\005\b\001\020pR\022\020A\032\0020+¢\006\t\n\000\032\005\b\001\020pR\025\020B\032\004\030\0010C¢\006\n\n\000\032\006\b\001\020\001R\022\020D\032\0020\003¢\006\t\n\000\032\005\b\001\020RR\024\020E\032\004\030\0010\005¢\006\t\n\000\032\005\b\001\020TR\024\020F\032\004\030\0010\005¢\006\t\n\000\032\005\b\001\020TR\022\020G\032\0020\003¢\006\t\n\000\032\005\b\001\020RR\022\020H\032\0020\003¢\006\t\n\000\032\005\b\001\020RR\022\020I\032\0020\003¢\006\t\n\000\032\005\b\001\020RR\024\020J\032\004\030\0010\005¢\006\t\n\000\032\005\b\001\020TR\023\020K\032\0020L¢\006\n\n\000\032\006\b\001\020\001R\022\020M\032\0020\003¢\006\t\n\000\032\005\b\001\020RR\024\020N\032\004\030\0010\005¢\006\t\n\000\032\005\b\001\020TR\026\020\001\032\004\030\0010\b8F¢\006\b\032\006\b\001\020\001R\023\020\001\032\0020\0038F¢\006\007\032\005\b\001\020RÊ\001\016\bÑ\001\022\t\bÒ\001\022\004\b\003\020\000¨\006Ð\001"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopBrowserState;", "", "initializing", "", "initializationMessage", "", "tabs", "", "Lcom/aibrowser/desktop/model/DesktopTab;", "selectedTabId", "rendererRevision", "", "bookmarks", "Lcom/aibrowser/desktop/model/DesktopBookmark;", "history", "Lcom/aibrowser/desktop/model/DesktopHistoryEntry;", "downloads", "Lcom/aibrowser/desktop/model/DesktopDownload;", "offlinePages", "Lcom/aibrowser/desktop/model/DesktopOfflinePage;", "webApps", "Lcom/aibrowser/desktop/model/DesktopWebApp;", "passwords", "Lcom/aibrowser/desktop/model/DesktopCredentialSummary;", "groups", "Lcom/aibrowser/desktop/model/DesktopTabGroup;", "recentlyClosed", "Lcom/aibrowser/desktop/model/DesktopRecentlyClosedTab;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "readerContent", "aiRuntime", "Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;", "aiRuntimeMessage", "aiMessages", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "aiGenerating", "aiPageContextTitle", "aiPageContextUrl", "aiPageContextText", "aiPageContextKind", "Lcom/aibrowser/desktop/model/DesktopAiContextKind;", "aiPageContextPageCount", "", "aiPageContextOwnerTabId", "pdfContextStage", "Lcom/aibrowser/desktop/model/DesktopPdfContextStage;", "pdfContextCompleted", "pdfContextTotal", "aiOperation", "Lcom/aibrowser/desktop/model/DesktopAiOperation;", "privateSearchQuery", "privateSearchRequestRevision", "privateSearchResults", "Lcom/aibrowser/desktop/search/DesktopSearchResult;", "privateSearchSuggestions", "privateSearchRelatedQueries", "privateSearchCategory", "Lcom/aibrowser/desktop/search/DesktopSearchCategory;", "privateSearchTimeRange", "Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;", "privateSearchLanguage", "Lcom/aibrowser/desktop/search/DesktopSearchLanguage;", "privateSearchDomain", "privateSearchPage", "privateSearchUnavailableEngines", "privateSearchResearchAnswer", "Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;", "privateSearchLoading", "privateSearchError", "pairedSearchEndpoint", "webAppMode", "gameModeEnabled", "pageFullscreen", "statusMessage", "panel", "Lcom/aibrowser/desktop/model/DesktopPanel;", "runtimeRepairAvailable", "fatalError", "<init>", "(ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiContextKind;ILjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPdfContextStage;IILcom/aibrowser/desktop/model/DesktopAiOperation;Ljava/lang/String;JLjava/util/List;Ljava/util/List;Ljava/util/List;Lcom/aibrowser/desktop/search/DesktopSearchCategory;Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;Lcom/aibrowser/desktop/search/DesktopSearchLanguage;Ljava/lang/String;IILcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;ZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Lcom/aibrowser/desktop/model/DesktopPanel;ZLjava/lang/String;)V", "getInitializing", "()Z", "getInitializationMessage", "()Ljava/lang/String;", "getTabs", "()Ljava/util/List;", "getSelectedTabId", "getRendererRevision", "()J", "getBookmarks", "getHistory", "getDownloads", "getOfflinePages", "getWebApps", "getPasswords", "getGroups", "getRecentlyClosed", "getSettings", "()Lcom/aibrowser/desktop/model/DesktopSettings;", "getReaderContent", "getAiRuntime", "()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;", "getAiRuntimeMessage", "getAiMessages", "getAiGenerating", "getAiPageContextTitle", "getAiPageContextUrl", "getAiPageContextText", "getAiPageContextKind", "()Lcom/aibrowser/desktop/model/DesktopAiContextKind;", "getAiPageContextPageCount", "()I", "getAiPageContextOwnerTabId", "getPdfContextStage", "()Lcom/aibrowser/desktop/model/DesktopPdfContextStage;", "getPdfContextCompleted", "getPdfContextTotal", "getAiOperation", "()Lcom/aibrowser/desktop/model/DesktopAiOperation;", "getPrivateSearchQuery", "getPrivateSearchRequestRevision", "getPrivateSearchResults", "getPrivateSearchSuggestions", "getPrivateSearchRelatedQueries", "getPrivateSearchCategory", "()Lcom/aibrowser/desktop/search/DesktopSearchCategory;", "getPrivateSearchTimeRange", "()Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;", "getPrivateSearchLanguage", "()Lcom/aibrowser/desktop/search/DesktopSearchLanguage;", "getPrivateSearchDomain", "getPrivateSearchPage", "getPrivateSearchUnavailableEngines", "getPrivateSearchResearchAnswer", "()Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;", "getPrivateSearchLoading", "getPrivateSearchError", "getPairedSearchEndpoint", "getWebAppMode", "getGameModeEnabled", "getPageFullscreen", "getStatusMessage", "getPanel", "()Lcom/aibrowser/desktop/model/DesktopPanel;", "getRuntimeRepairAvailable", "getFatalError", "selectedTab", "getSelectedTab", "()Lcom/aibrowser/desktop/model/DesktopTab;", "windowFullscreen", "getWindowFullscreen", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "copy", "equals", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserState {
  private final boolean initializing;
  
  private final String initializationMessage;
  
  private final List<DesktopTab> tabs;
  
  private final String selectedTabId;
  
  private final long rendererRevision;
  
  private final List<DesktopBookmark> bookmarks;
  
  private final List<DesktopHistoryEntry> history;
  
  private final List<DesktopDownload> downloads;
  
  private final List<DesktopOfflinePage> offlinePages;
  
  private final List<DesktopWebApp> webApps;
  
  private final List<DesktopCredentialSummary> passwords;
  
  private final List<DesktopTabGroup> groups;
  
  private final List<DesktopRecentlyClosedTab> recentlyClosed;
  
  private final DesktopSettings settings;
  
  private final String readerContent;
  
  private final DesktopAiRuntimeState aiRuntime;
  
  private final String aiRuntimeMessage;
  
  private final List<DesktopAiMessage> aiMessages;
  
  private final boolean aiGenerating;
  
  private final String aiPageContextTitle;
  
  private final String aiPageContextUrl;
  
  private final String aiPageContextText;
  
  private final DesktopAiContextKind aiPageContextKind;
  
  private final int aiPageContextPageCount;
  
  private final String aiPageContextOwnerTabId;
  
  private final DesktopPdfContextStage pdfContextStage;
  
  private final int pdfContextCompleted;
  
  private final int pdfContextTotal;
  
  private final DesktopAiOperation aiOperation;
  
  private final String privateSearchQuery;
  
  private final long privateSearchRequestRevision;
  
  private final List<DesktopSearchResult> privateSearchResults;
  
  private final List<String> privateSearchSuggestions;
  
  private final List<String> privateSearchRelatedQueries;
  
  private final DesktopSearchCategory privateSearchCategory;
  
  private final DesktopSearchTimeRange privateSearchTimeRange;
  
  private final DesktopSearchLanguage privateSearchLanguage;
  
  private final String privateSearchDomain;
  
  private final int privateSearchPage;
  
  private final int privateSearchUnavailableEngines;
  
  private final DesktopSearchResearchAnswer privateSearchResearchAnswer;
  
  private final boolean privateSearchLoading;
  
  private final String privateSearchError;
  
  private final String pairedSearchEndpoint;
  
  private final boolean webAppMode;
  
  private final boolean gameModeEnabled;
  
  private final boolean pageFullscreen;
  
  private final String statusMessage;
  
  private final DesktopPanel panel;
  
  private final boolean runtimeRepairAvailable;
  
  private final String fatalError;
  
  @JvmField
  public static final int $stable = DesktopSearchResearchAnswer.$stable;
  
  private DesktopBrowserState(boolean paramBoolean1, String paramString1, List<DesktopTab> paramList, String paramString2, long paramLong1, List<DesktopBookmark> paramList1, List<DesktopHistoryEntry> paramList2, List<DesktopDownload> paramList3, List<DesktopOfflinePage> paramList4, List<DesktopWebApp> paramList5, List<DesktopCredentialSummary> paramList6, List<DesktopTabGroup> paramList7, List<DesktopRecentlyClosedTab> paramList8, DesktopSettings paramDesktopSettings, String paramString3, DesktopAiRuntimeState paramDesktopAiRuntimeState, String paramString4, List<DesktopAiMessage> paramList9, boolean paramBoolean2, String paramString5, String paramString6, String paramString7, DesktopAiContextKind paramDesktopAiContextKind, int paramInt1, String paramString8, DesktopPdfContextStage paramDesktopPdfContextStage, int paramInt2, int paramInt3, DesktopAiOperation paramDesktopAiOperation, String paramString9, long paramLong2, List<DesktopSearchResult> paramList10, List<String> paramList11, List<String> paramList12, DesktopSearchCategory paramDesktopSearchCategory, DesktopSearchTimeRange paramDesktopSearchTimeRange, DesktopSearchLanguage paramDesktopSearchLanguage, String paramString10, int paramInt4, int paramInt5, DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, boolean paramBoolean3, String paramString11, String paramString12, boolean paramBoolean4, boolean paramBoolean5, boolean paramBoolean6, String paramString13, DesktopPanel paramDesktopPanel, boolean paramBoolean7, String paramString14) {
    this.initializing = paramBoolean1;
    this.initializationMessage = paramString1;
    this.tabs = paramList;
    this.selectedTabId = paramString2;
    this.rendererRevision = paramLong1;
    this.bookmarks = paramList1;
    this.history = paramList2;
    this.downloads = paramList3;
    this.offlinePages = paramList4;
    this.webApps = paramList5;
    this.passwords = paramList6;
    this.groups = paramList7;
    this.recentlyClosed = paramList8;
    this.settings = paramDesktopSettings;
    this.readerContent = paramString3;
    this.aiRuntime = paramDesktopAiRuntimeState;
    this.aiRuntimeMessage = paramString4;
    this.aiMessages = paramList9;
    this.aiGenerating = paramBoolean2;
    this.aiPageContextTitle = paramString5;
    this.aiPageContextUrl = paramString6;
    this.aiPageContextText = paramString7;
    this.aiPageContextKind = paramDesktopAiContextKind;
    this.aiPageContextPageCount = paramInt1;
    this.aiPageContextOwnerTabId = paramString8;
    this.pdfContextStage = paramDesktopPdfContextStage;
    this.pdfContextCompleted = paramInt2;
    this.pdfContextTotal = paramInt3;
    this.aiOperation = paramDesktopAiOperation;
    this.privateSearchQuery = paramString9;
    this.privateSearchRequestRevision = paramLong2;
    this.privateSearchResults = paramList10;
    this.privateSearchSuggestions = paramList11;
    this.privateSearchRelatedQueries = paramList12;
    this.privateSearchCategory = paramDesktopSearchCategory;
    this.privateSearchTimeRange = paramDesktopSearchTimeRange;
    this.privateSearchLanguage = paramDesktopSearchLanguage;
    this.privateSearchDomain = paramString10;
    this.privateSearchPage = paramInt4;
    this.privateSearchUnavailableEngines = paramInt5;
    this.privateSearchResearchAnswer = paramDesktopSearchResearchAnswer;
    this.privateSearchLoading = paramBoolean3;
    this.privateSearchError = paramString11;
    this.pairedSearchEndpoint = paramString12;
    this.webAppMode = paramBoolean4;
    this.gameModeEnabled = paramBoolean5;
    this.pageFullscreen = paramBoolean6;
    this.statusMessage = paramString13;
    this.panel = paramDesktopPanel;
    this.runtimeRepairAvailable = paramBoolean7;
    this.fatalError = paramString14;
  }
  
  public final boolean getInitializing() {
    return this.initializing;
  }
  
  public final String getInitializationMessage() {
    return this.initializationMessage;
  }
  
  public final List<DesktopTab> getTabs() {
    return this.tabs;
  }
  
  public final String getSelectedTabId() {
    return this.selectedTabId;
  }
  
  public final long getRendererRevision() {
    return this.rendererRevision;
  }
  
  public final List<DesktopBookmark> getBookmarks() {
    return this.bookmarks;
  }
  
  public final List<DesktopHistoryEntry> getHistory() {
    return this.history;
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
  
  public final List<DesktopCredentialSummary> getPasswords() {
    return this.passwords;
  }
  
  public final List<DesktopTabGroup> getGroups() {
    return this.groups;
  }
  
  public final List<DesktopRecentlyClosedTab> getRecentlyClosed() {
    return this.recentlyClosed;
  }
  
  public final DesktopSettings getSettings() {
    return this.settings;
  }
  
  public final String getReaderContent() {
    return this.readerContent;
  }
  
  public final DesktopAiRuntimeState getAiRuntime() {
    return this.aiRuntime;
  }
  
  public final String getAiRuntimeMessage() {
    return this.aiRuntimeMessage;
  }
  
  public final List<DesktopAiMessage> getAiMessages() {
    return this.aiMessages;
  }
  
  public final boolean getAiGenerating() {
    return this.aiGenerating;
  }
  
  public final String getAiPageContextTitle() {
    return this.aiPageContextTitle;
  }
  
  public final String getAiPageContextUrl() {
    return this.aiPageContextUrl;
  }
  
  public final String getAiPageContextText() {
    return this.aiPageContextText;
  }
  
  public final DesktopAiContextKind getAiPageContextKind() {
    return this.aiPageContextKind;
  }
  
  public final int getAiPageContextPageCount() {
    return this.aiPageContextPageCount;
  }
  
  public final String getAiPageContextOwnerTabId() {
    return this.aiPageContextOwnerTabId;
  }
  
  public final DesktopPdfContextStage getPdfContextStage() {
    return this.pdfContextStage;
  }
  
  public final int getPdfContextCompleted() {
    return this.pdfContextCompleted;
  }
  
  public final int getPdfContextTotal() {
    return this.pdfContextTotal;
  }
  
  public final DesktopAiOperation getAiOperation() {
    return this.aiOperation;
  }
  
  public final String getPrivateSearchQuery() {
    return this.privateSearchQuery;
  }
  
  public final long getPrivateSearchRequestRevision() {
    return this.privateSearchRequestRevision;
  }
  
  public final List<DesktopSearchResult> getPrivateSearchResults() {
    return this.privateSearchResults;
  }
  
  public final List<String> getPrivateSearchSuggestions() {
    return this.privateSearchSuggestions;
  }
  
  public final List<String> getPrivateSearchRelatedQueries() {
    return this.privateSearchRelatedQueries;
  }
  
  public final DesktopSearchCategory getPrivateSearchCategory() {
    return this.privateSearchCategory;
  }
  
  public final DesktopSearchTimeRange getPrivateSearchTimeRange() {
    return this.privateSearchTimeRange;
  }
  
  public final DesktopSearchLanguage getPrivateSearchLanguage() {
    return this.privateSearchLanguage;
  }
  
  public final String getPrivateSearchDomain() {
    return this.privateSearchDomain;
  }
  
  public final int getPrivateSearchPage() {
    return this.privateSearchPage;
  }
  
  public final int getPrivateSearchUnavailableEngines() {
    return this.privateSearchUnavailableEngines;
  }
  
  public final DesktopSearchResearchAnswer getPrivateSearchResearchAnswer() {
    return this.privateSearchResearchAnswer;
  }
  
  public final boolean getPrivateSearchLoading() {
    return this.privateSearchLoading;
  }
  
  public final String getPrivateSearchError() {
    return this.privateSearchError;
  }
  
  public final String getPairedSearchEndpoint() {
    return this.pairedSearchEndpoint;
  }
  
  public final boolean getWebAppMode() {
    return this.webAppMode;
  }
  
  public final boolean getGameModeEnabled() {
    return this.gameModeEnabled;
  }
  
  public final boolean getPageFullscreen() {
    return this.pageFullscreen;
  }
  
  public final String getStatusMessage() {
    return this.statusMessage;
  }
  
  public final DesktopPanel getPanel() {
    return this.panel;
  }
  
  public final boolean getRuntimeRepairAvailable() {
    return this.runtimeRepairAvailable;
  }
  
  public final String getFatalError() {
    return this.fatalError;
  }
  
  public final DesktopTab getSelectedTab() {
    // Byte code:
    //   0: aload_0
    //   1: getfield tabs : Ljava/util/List;
    //   4: checkcast java/lang/Iterable
    //   7: dup
    //   8: astore_1
    //   9: invokeinterface iterator : ()Ljava/util/Iterator;
    //   14: astore_1
    //   15: aload_1
    //   16: invokeinterface hasNext : ()Z
    //   21: ifeq -> 54
    //   24: aload_1
    //   25: invokeinterface next : ()Ljava/lang/Object;
    //   30: dup
    //   31: astore_2
    //   32: checkcast com/aibrowser/desktop/model/DesktopTab
    //   35: dup
    //   36: astore_3
    //   37: invokevirtual getId : ()Ljava/lang/String;
    //   40: aload_0
    //   41: getfield selectedTabId : Ljava/lang/String;
    //   44: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   47: ifeq -> 15
    //   50: aload_2
    //   51: goto -> 55
    //   54: aconst_null
    //   55: checkcast com/aibrowser/desktop/model/DesktopTab
    //   58: areturn
  }
  
  public final boolean getWindowFullscreen() {
    return (this.gameModeEnabled || this.pageFullscreen);
  }
  
  public final String toString() {
    return "DesktopBrowserState(initializing=" + this.initializing + ", initializationMessage=" + this.initializationMessage + ", tabs=" + this.tabs + ", selectedTabId=" + this.selectedTabId + ", rendererRevision=" + this.rendererRevision + ", bookmarks=" + this.bookmarks + ", history=" + this.history + ", downloads=" + this.downloads + ", offlinePages=" + this.offlinePages + ", webApps=" + this.webApps + ", passwords=" + this.passwords + ", groups=" + this.groups + ", recentlyClosed=" + this.recentlyClosed + ", settings=" + this.settings + ", readerContent=" + this.readerContent + ", aiRuntime=" + this.aiRuntime + ", aiRuntimeMessage=" + this.aiRuntimeMessage + ", aiMessages=" + this.aiMessages + ", aiGenerating=" + this.aiGenerating + ", aiPageContextTitle=" + this.aiPageContextTitle + ", aiPageContextUrl=" + this.aiPageContextUrl + ", aiPageContextText=" + this.aiPageContextText + ", aiPageContextKind=" + this.aiPageContextKind + ", aiPageContextPageCount=" + this.aiPageContextPageCount + ", aiPageContextOwnerTabId=" + this.aiPageContextOwnerTabId + ", pdfContextStage=" + this.pdfContextStage + ", pdfContextCompleted=" + this.pdfContextCompleted + ", pdfContextTotal=" + this.pdfContextTotal + ", aiOperation=" + this.aiOperation + ", privateSearchQuery=" + this.privateSearchQuery + ", privateSearchRequestRevision=" + this.privateSearchRequestRevision + ", privateSearchResults=" + this.privateSearchResults + ", privateSearchSuggestions=" + this.privateSearchSuggestions + ", privateSearchRelatedQueries=" + this.privateSearchRelatedQueries + ", privateSearchCategory=" + this.privateSearchCategory + ", privateSearchTimeRange=" + this.privateSearchTimeRange + ", privateSearchLanguage=" + this.privateSearchLanguage + ", privateSearchDomain=" + this.privateSearchDomain + ", privateSearchPage=" + this.privateSearchPage + ", privateSearchUnavailableEngines=" + this.privateSearchUnavailableEngines + ", privateSearchResearchAnswer=" + this.privateSearchResearchAnswer + ", privateSearchLoading=" + this.privateSearchLoading + ", privateSearchError=" + this.privateSearchError + ", pairedSearchEndpoint=" + this.pairedSearchEndpoint + ", webAppMode=" + this.webAppMode + ", gameModeEnabled=" + this.gameModeEnabled + ", pageFullscreen=" + this.pageFullscreen + ", statusMessage=" + this.statusMessage + ", panel=" + this.panel + ", runtimeRepairAvailable=" + this.runtimeRepairAvailable + ", fatalError=" + this.fatalError + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = (i = Boolean.hashCode(this.initializing)) * 31 + this.initializationMessage.hashCode()) * 31 + this.tabs.hashCode()) * 31 + ((this.selectedTabId == null) ? 0 : this.selectedTabId.hashCode())) * 31 + Long.hashCode(this.rendererRevision)) * 31 + this.bookmarks.hashCode()) * 31 + this.history.hashCode()) * 31 + this.downloads.hashCode()) * 31 + this.offlinePages.hashCode()) * 31 + this.webApps.hashCode()) * 31 + this.passwords.hashCode()) * 31 + this.groups.hashCode()) * 31 + this.recentlyClosed.hashCode()) * 31 + this.settings.hashCode()) * 31 + this.readerContent.hashCode()) * 31 + this.aiRuntime.hashCode()) * 31 + this.aiRuntimeMessage.hashCode()) * 31 + this.aiMessages.hashCode()) * 31 + Boolean.hashCode(this.aiGenerating)) * 31 + this.aiPageContextTitle.hashCode()) * 31 + this.aiPageContextUrl.hashCode()) * 31 + this.aiPageContextText.hashCode()) * 31 + this.aiPageContextKind.hashCode()) * 31 + Integer.hashCode(this.aiPageContextPageCount)) * 31 + ((this.aiPageContextOwnerTabId == null) ? 0 : this.aiPageContextOwnerTabId.hashCode())) * 31 + ((this.pdfContextStage == null) ? 0 : this.pdfContextStage.hashCode())) * 31 + Integer.hashCode(this.pdfContextCompleted)) * 31 + Integer.hashCode(this.pdfContextTotal)) * 31 + this.aiOperation.hashCode()) * 31 + this.privateSearchQuery.hashCode()) * 31 + Long.hashCode(this.privateSearchRequestRevision)) * 31 + this.privateSearchResults.hashCode()) * 31 + this.privateSearchSuggestions.hashCode()) * 31 + this.privateSearchRelatedQueries.hashCode()) * 31 + this.privateSearchCategory.hashCode()) * 31 + this.privateSearchTimeRange.hashCode()) * 31 + this.privateSearchLanguage.hashCode()) * 31 + ((this.privateSearchDomain == null) ? 0 : this.privateSearchDomain.hashCode())) * 31 + Integer.hashCode(this.privateSearchPage)) * 31 + Integer.hashCode(this.privateSearchUnavailableEngines)) * 31 + ((this.privateSearchResearchAnswer == null) ? 0 : this.privateSearchResearchAnswer.hashCode())) * 31 + Boolean.hashCode(this.privateSearchLoading)) * 31 + ((this.privateSearchError == null) ? 0 : this.privateSearchError.hashCode())) * 31 + ((this.pairedSearchEndpoint == null) ? 0 : this.pairedSearchEndpoint.hashCode())) * 31 + Boolean.hashCode(this.webAppMode)) * 31 + Boolean.hashCode(this.gameModeEnabled)) * 31 + Boolean.hashCode(this.pageFullscreen)) * 31 + ((this.statusMessage == null) ? 0 : this.statusMessage.hashCode())) * 31 + this.panel.hashCode()) * 31 + Boolean.hashCode(this.runtimeRepairAvailable)) * 31 + ((this.fatalError == null) ? 0 : this.fatalError.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserState))
      return false; 
    paramObject = paramObject;
    return (this.initializing != ((DesktopBrowserState)paramObject).initializing) ? false : (!Intrinsics.areEqual(this.initializationMessage, ((DesktopBrowserState)paramObject).initializationMessage) ? false : (!Intrinsics.areEqual(this.tabs, ((DesktopBrowserState)paramObject).tabs) ? false : (!Intrinsics.areEqual(this.selectedTabId, ((DesktopBrowserState)paramObject).selectedTabId) ? false : ((this.rendererRevision != ((DesktopBrowserState)paramObject).rendererRevision) ? false : (!Intrinsics.areEqual(this.bookmarks, ((DesktopBrowserState)paramObject).bookmarks) ? false : (!Intrinsics.areEqual(this.history, ((DesktopBrowserState)paramObject).history) ? false : (!Intrinsics.areEqual(this.downloads, ((DesktopBrowserState)paramObject).downloads) ? false : (!Intrinsics.areEqual(this.offlinePages, ((DesktopBrowserState)paramObject).offlinePages) ? false : (!Intrinsics.areEqual(this.webApps, ((DesktopBrowserState)paramObject).webApps) ? false : (!Intrinsics.areEqual(this.passwords, ((DesktopBrowserState)paramObject).passwords) ? false : (!Intrinsics.areEqual(this.groups, ((DesktopBrowserState)paramObject).groups) ? false : (!Intrinsics.areEqual(this.recentlyClosed, ((DesktopBrowserState)paramObject).recentlyClosed) ? false : (!Intrinsics.areEqual(this.settings, ((DesktopBrowserState)paramObject).settings) ? false : (!Intrinsics.areEqual(this.readerContent, ((DesktopBrowserState)paramObject).readerContent) ? false : ((this.aiRuntime != ((DesktopBrowserState)paramObject).aiRuntime) ? false : (!Intrinsics.areEqual(this.aiRuntimeMessage, ((DesktopBrowserState)paramObject).aiRuntimeMessage) ? false : (!Intrinsics.areEqual(this.aiMessages, ((DesktopBrowserState)paramObject).aiMessages) ? false : ((this.aiGenerating != ((DesktopBrowserState)paramObject).aiGenerating) ? false : (!Intrinsics.areEqual(this.aiPageContextTitle, ((DesktopBrowserState)paramObject).aiPageContextTitle) ? false : (!Intrinsics.areEqual(this.aiPageContextUrl, ((DesktopBrowserState)paramObject).aiPageContextUrl) ? false : (!Intrinsics.areEqual(this.aiPageContextText, ((DesktopBrowserState)paramObject).aiPageContextText) ? false : ((this.aiPageContextKind != ((DesktopBrowserState)paramObject).aiPageContextKind) ? false : ((this.aiPageContextPageCount != ((DesktopBrowserState)paramObject).aiPageContextPageCount) ? false : (!Intrinsics.areEqual(this.aiPageContextOwnerTabId, ((DesktopBrowserState)paramObject).aiPageContextOwnerTabId) ? false : ((this.pdfContextStage != ((DesktopBrowserState)paramObject).pdfContextStage) ? false : ((this.pdfContextCompleted != ((DesktopBrowserState)paramObject).pdfContextCompleted) ? false : ((this.pdfContextTotal != ((DesktopBrowserState)paramObject).pdfContextTotal) ? false : ((this.aiOperation != ((DesktopBrowserState)paramObject).aiOperation) ? false : (!Intrinsics.areEqual(this.privateSearchQuery, ((DesktopBrowserState)paramObject).privateSearchQuery) ? false : ((this.privateSearchRequestRevision != ((DesktopBrowserState)paramObject).privateSearchRequestRevision) ? false : (!Intrinsics.areEqual(this.privateSearchResults, ((DesktopBrowserState)paramObject).privateSearchResults) ? false : (!Intrinsics.areEqual(this.privateSearchSuggestions, ((DesktopBrowserState)paramObject).privateSearchSuggestions) ? false : (!Intrinsics.areEqual(this.privateSearchRelatedQueries, ((DesktopBrowserState)paramObject).privateSearchRelatedQueries) ? false : ((this.privateSearchCategory != ((DesktopBrowserState)paramObject).privateSearchCategory) ? false : ((this.privateSearchTimeRange != ((DesktopBrowserState)paramObject).privateSearchTimeRange) ? false : ((this.privateSearchLanguage != ((DesktopBrowserState)paramObject).privateSearchLanguage) ? false : (!Intrinsics.areEqual(this.privateSearchDomain, ((DesktopBrowserState)paramObject).privateSearchDomain) ? false : ((this.privateSearchPage != ((DesktopBrowserState)paramObject).privateSearchPage) ? false : ((this.privateSearchUnavailableEngines != ((DesktopBrowserState)paramObject).privateSearchUnavailableEngines) ? false : (!Intrinsics.areEqual(this.privateSearchResearchAnswer, ((DesktopBrowserState)paramObject).privateSearchResearchAnswer) ? false : ((this.privateSearchLoading != ((DesktopBrowserState)paramObject).privateSearchLoading) ? false : (!Intrinsics.areEqual(this.privateSearchError, ((DesktopBrowserState)paramObject).privateSearchError) ? false : (!Intrinsics.areEqual(this.pairedSearchEndpoint, ((DesktopBrowserState)paramObject).pairedSearchEndpoint) ? false : ((this.webAppMode != ((DesktopBrowserState)paramObject).webAppMode) ? false : ((this.gameModeEnabled != ((DesktopBrowserState)paramObject).gameModeEnabled) ? false : ((this.pageFullscreen != ((DesktopBrowserState)paramObject).pageFullscreen) ? false : (!Intrinsics.areEqual(this.statusMessage, ((DesktopBrowserState)paramObject).statusMessage) ? false : ((this.panel != ((DesktopBrowserState)paramObject).panel) ? false : ((this.runtimeRepairAvailable != ((DesktopBrowserState)paramObject).runtimeRepairAvailable) ? false : (!!Intrinsics.areEqual(this.fatalError, ((DesktopBrowserState)paramObject).fatalError)))))))))))))))))))))))))))))))))))))))))))))))))));
  }
  
  public DesktopBrowserState() {
    this(false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -1, 524287);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopBrowserState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */