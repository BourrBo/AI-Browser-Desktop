package com.aibrowser.desktop;

import com.aibrowser.desktop.search.DesktopPrivateSearchClient;
import com.aibrowser.desktop.security.DesktopAiConversationStore;
import com.aibrowser.desktop.storage.DesktopProfileStore;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\t\n\002\030\002\n\000\b\001\030\0002\0020\001B%\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007¢\006\004\b\b\020\tR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserDataPorts;", "", "profileStore", "Lcom/aibrowser/desktop/storage/DesktopProfileStore;", "aiConversationStore", "Lcom/aibrowser/desktop/security/DesktopAiConversationStore;", "privateSearch", "Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;", "<init>", "(Lcom/aibrowser/desktop/storage/DesktopProfileStore;Lcom/aibrowser/desktop/security/DesktopAiConversationStore;Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;)V", "getProfileStore", "()Lcom/aibrowser/desktop/storage/DesktopProfileStore;", "getAiConversationStore", "()Lcom/aibrowser/desktop/security/DesktopAiConversationStore;", "getPrivateSearch", "()Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserDataPorts {
  private final DesktopProfileStore profileStore;
  
  private final DesktopAiConversationStore aiConversationStore;
  
  private final DesktopPrivateSearchClient privateSearch;
  
  private DesktopBrowserDataPorts(DesktopProfileStore paramDesktopProfileStore, DesktopAiConversationStore paramDesktopAiConversationStore, DesktopPrivateSearchClient paramDesktopPrivateSearchClient) {
    this.profileStore = paramDesktopProfileStore;
    this.aiConversationStore = paramDesktopAiConversationStore;
    this.privateSearch = paramDesktopPrivateSearchClient;
  }
  
  public final DesktopProfileStore getProfileStore() {
    return this.profileStore;
  }
  
  public final DesktopAiConversationStore getAiConversationStore() {
    return this.aiConversationStore;
  }
  
  public final DesktopPrivateSearchClient getPrivateSearch() {
    return this.privateSearch;
  }
  
  public DesktopBrowserDataPorts() {
    this(null, null, null, 7);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserDataPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */