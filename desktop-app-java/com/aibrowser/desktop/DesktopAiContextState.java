package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopAiContextKind;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.model.DesktopPdfContextStage;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\003\n\002\020\b\n\000\n\002\020\016\n\002\b\b\n\002\030\002\n\002\b\007\n\002\020\"\n\000\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\005J\036\020\007\032\0020\0052\006\020\006\032\0020\0052\006\020\b\032\0020\t2\006\020\n\032\0020\013J.\020\f\032\0020\0052\006\020\006\032\0020\0052\006\020\r\032\0020\0132\006\020\016\032\0020\0132\006\020\017\032\0020\0132\006\020\020\032\0020\013J\026\020\021\032\0020\0052\006\020\006\032\0020\0052\006\020\016\032\0020\013J>\020\022\032\0020\0052\006\020\006\032\0020\0052\006\020\r\032\0020\0132\006\020\016\032\0020\0132\006\020\017\032\0020\0132\006\020\023\032\0020\0242\006\020\025\032\0020\t2\006\020\020\032\0020\013J\030\020\026\032\0020\0052\006\020\006\032\0020\0052\b\020\027\032\004\030\0010\013J\026\020\030\032\0020\0052\006\020\006\032\0020\0052\006\020\031\032\0020\013J\016\020\032\032\0020\0052\006\020\006\032\0020\005R\024\020\033\032\b\022\004\022\0020\0240\034X\004¢\006\002\n\000Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\002¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/DesktopAiContextState;", "", "<init>", "()V", "clearConversation", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "state", "shareTabs", "tabCount", "", "content", "", "shareWebPage", "title", "url", "text", "ownerTabId", "beginPdf", "sharePdf", "contextKind", "Lcom/aibrowser/desktop/model/DesktopAiContextKind;", "pageCount", "retainForSelectedTab", "selectedTabId", "invalidateOwnedContext", "tabId", "clearContext", "PDF_CONTEXT_KINDS", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiContextState {
  public static final DesktopAiContextState INSTANCE = new DesktopAiContextState();
  
  private static final Set<DesktopAiContextKind> PDF_CONTEXT_KINDS;
  
  public static DesktopBrowserState clearConversation(DesktopBrowserState paramDesktopBrowserState) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt.emptyList(), false, "", "", "", DesktopAiContextKind.NONE, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -268042241, 524287);
  }
  
  public static DesktopBrowserState shareTabs(DesktopBrowserState paramDesktopBrowserState, int paramInt, String paramString) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    Intrinsics.checkNotNullParameter(paramString, "content");
    String str2 = "" + paramInt + " open tabs";
    DesktopAiContextKind desktopAiContextKind = DesktopAiContextKind.WEB_PAGE;
    DesktopPanel desktopPanel = DesktopPanel.AI;
    String str1 = "" + paramInt + " standard tabs shared locally";
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, str2, "", paramString, desktopAiContextKind, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, str1, desktopPanel, false, null, -267911169, 425983);
  }
  
  public static DesktopBrowserState shareWebPage(DesktopBrowserState paramDesktopBrowserState, String paramString1, String paramString2, String paramString3, String paramString4) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    Intrinsics.checkNotNullParameter(paramString1, "title");
    Intrinsics.checkNotNullParameter(paramString2, "url");
    Intrinsics.checkNotNullParameter(paramString3, "text");
    Intrinsics.checkNotNullParameter(paramString4, "ownerTabId");
    boolean bool;
    List list = (bool = (!Intrinsics.areEqual(paramDesktopBrowserState.getAiPageContextUrl(), paramString2) || paramDesktopBrowserState.getAiPageContextKind() != DesktopAiContextKind.WEB_PAGE || !Intrinsics.areEqual(paramDesktopBrowserState.getAiPageContextOwnerTabId(), paramString4)) ? true : false) ? CollectionsKt.emptyList() : paramDesktopBrowserState.getAiMessages();
    DesktopAiContextKind desktopAiContextKind = DesktopAiContextKind.WEB_PAGE;
    DesktopPanel desktopPanel = DesktopPanel.AI;
    String str = StringsKt.isBlank(paramString3) ? "No readable page text was found." : "Page shared locally";
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, list, false, paramString1, paramString2, paramString3, desktopAiContextKind, 0, paramString4, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, str, desktopPanel, false, null, -268042241, 425983);
  }
  
  public final DesktopBrowserState beginPdf(DesktopBrowserState paramDesktopBrowserState, String paramString) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    Intrinsics.checkNotNullParameter(paramString, "url");
    boolean bool;
    paramDesktopBrowserState = (bool = (!Intrinsics.areEqual(paramDesktopBrowserState.getAiPageContextUrl(), paramString) || !PDF_CONTEXT_KINDS.contains(paramDesktopBrowserState.getAiPageContextKind())) ? true : false) ? clearConversation(paramDesktopBrowserState) : paramDesktopBrowserState;
    DesktopPanel desktopPanel = DesktopPanel.AI;
    DesktopPdfContextStage desktopPdfContextStage = DesktopPdfContextStage.DOWNLOADING;
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, desktopPdfContextStage, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, "Downloading PDF…", desktopPanel, false, null, -234881025, 425983);
  }
  
  public static DesktopBrowserState sharePdf(DesktopBrowserState paramDesktopBrowserState, String paramString1, String paramString2, String paramString3, DesktopAiContextKind paramDesktopAiContextKind, int paramInt, String paramString4) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    Intrinsics.checkNotNullParameter(paramString1, "title");
    Intrinsics.checkNotNullParameter(paramString2, "url");
    Intrinsics.checkNotNullParameter(paramString3, "text");
    Intrinsics.checkNotNullParameter(paramDesktopAiContextKind, "contextKind");
    Intrinsics.checkNotNullParameter(paramString4, "ownerTabId");
    boolean bool;
    List list = (bool = (!Intrinsics.areEqual(paramDesktopBrowserState.getAiPageContextUrl(), paramString2) || !PDF_CONTEXT_KINDS.contains(paramDesktopBrowserState.getAiPageContextKind())) ? true : false) ? CollectionsKt.emptyList() : paramDesktopBrowserState.getAiMessages();
    DesktopPanel desktopPanel = DesktopPanel.AI;
    String str = "PDF shared locally · " + paramInt + " pages";
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, list, false, paramString1, paramString2, paramString3, paramDesktopAiContextKind, paramInt, paramString4, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, str, desktopPanel, false, null, -268042241, 425983);
  }
  
  public final DesktopBrowserState retainForSelectedTab(DesktopBrowserState paramDesktopBrowserState, String paramString) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    return (paramDesktopBrowserState.getAiPageContextOwnerTabId() != null && !Intrinsics.areEqual(paramDesktopBrowserState.getAiPageContextOwnerTabId(), paramString)) ? clearContext(paramDesktopBrowserState) : paramDesktopBrowserState;
  }
  
  public static DesktopBrowserState clearContext(DesktopBrowserState paramDesktopBrowserState) {
    Intrinsics.checkNotNullParameter(paramDesktopBrowserState, "state");
    return DesktopBrowserState.copy$default$3f3e82bd(paramDesktopBrowserState, false, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, "", "", "", DesktopAiContextKind.NONE, 0, null, null, 0, 0, null, null, 0L, null, null, null, null, null, null, null, 0, 0, null, false, null, null, false, false, false, null, null, false, null, -267911169, 524287);
  }
  
  static {
    DesktopAiContextKind[] arrayOfDesktopAiContextKind;
    (arrayOfDesktopAiContextKind = new DesktopAiContextKind[2])[0] = DesktopAiContextKind.PDF_TEXT;
    arrayOfDesktopAiContextKind[1] = DesktopAiContextKind.PDF_OCR;
    PDF_CONTEXT_KINDS = SetsKt.setOf((Object[])arrayOfDesktopAiContextKind);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAiContextState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */