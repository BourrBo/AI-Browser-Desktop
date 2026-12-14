package com.aibrowser.desktop.storage;

import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.core.branding.EditionIdentity;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b$\n\002\030\002\n\000\b\001\030\0002\0020\001B+\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\n\b\002\020\007\032\004\030\0010\005¢\006\004\b\b\020\tR\016\020\n\032\0020\013X\004¢\006\002\n\000R\021\020\f\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\017\032\0020\005¢\006\b\n\000\032\004\b\020\020\016R\021\020\021\032\0020\005¢\006\b\n\000\032\004\b\022\020\016R\021\020\023\032\0020\005¢\006\b\n\000\032\004\b\024\020\016R\021\020\025\032\0020\005¢\006\b\n\000\032\004\b\026\020\016R\021\020\027\032\0020\005¢\006\b\n\000\032\004\b\030\020\016R\021\020\031\032\0020\005¢\006\b\n\000\032\004\b\032\020\016R\021\020\033\032\0020\005¢\006\b\n\000\032\004\b\034\020\016R\021\020\035\032\0020\005¢\006\b\n\000\032\004\b\036\020\016R\021\020\037\032\0020\005¢\006\b\n\000\032\004\b \020\016R\021\020!\032\0020\005¢\006\b\n\000\032\004\b\"\020\016R\021\020#\032\0020\005¢\006\b\n\000\032\004\b$\020\016R\021\020%\032\0020\005¢\006\b\n\000\032\004\b&\020\016R\021\020'\032\0020\005¢\006\b\n\000\032\004\b(\020\016R\021\020)\032\0020\005¢\006\b\n\000\032\004\b*\020\016R\021\020+\032\0020\005¢\006\b\n\000\032\004\b,\020\016R\021\020-\032\0020\005¢\006\b\n\000\032\004\b.\020\016Ê\001\f\b0\022\b\b1\022\004\b\003\020\000¨\006/"}, d2 = {"Lcom/aibrowser/desktop/storage/DesktopEditionPaths;", "", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "localAppData", "Ljava/nio/file/Path;", "userHome", "roamingAppData", "<init>", "(Lcom/aibrowser/core/branding/BrowserEdition;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "identity", "Lcom/aibrowser/core/branding/EditionIdentity;", "applicationData", "getApplicationData", "()Ljava/nio/file/Path;", "profileFile", "getProfileFile", "chromiumRuntime", "getChromiumRuntime", "chromiumProfile", "getChromiumProfile", "webView2Profile", "getWebView2Profile", "downloads", "getDownloads", "aiModels", "getAiModels", "aiCache", "getAiCache", "passwordVault", "getPasswordVault", "appLock", "getAppLock", "aiConversation", "getAiConversation", "privateSearchProfile", "getPrivateSearchProfile", "ocrData", "getOcrData", "temporary", "getTemporary", "offlinePages", "getOfflinePages", "webAppShortcuts", "getWebAppShortcuts", "diagnosticLog", "getDiagnosticLog", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopEditionPaths {
  private final EditionIdentity identity;
  
  private final Path applicationData;
  
  private final Path profileFile;
  
  private final Path chromiumRuntime;
  
  private final Path chromiumProfile;
  
  private final Path webView2Profile;
  
  private final Path downloads;
  
  private final Path aiModels;
  
  private final Path aiCache;
  
  private final Path passwordVault;
  
  private final Path appLock;
  
  private final Path aiConversation;
  
  private final Path privateSearchProfile;
  
  private final Path ocrData;
  
  private final Path temporary;
  
  private final Path offlinePages;
  
  private final Path webAppShortcuts;
  
  private final Path diagnosticLog;
  
  public DesktopEditionPaths(BrowserEdition paramBrowserEdition, Path paramPath1, Path paramPath2, Path paramPath3) {
    String str;
    Path[] arrayOfPath;
    (arrayOfPath = new Path[3])[0] = paramPath1;
    arrayOfPath[1] = paramPath2;
    arrayOfPath[2] = paramPath3;
    List<?> list;
    Iterator<?> iterator = (list = CollectionsKt.listOfNotNull((Object[])arrayOfPath)).iterator();
    while (iterator.hasNext()) {
      Object object;
      if (!(((object = object = iterator.next()).isAbsolute() && Intrinsics.areEqual(object, object.normalize())) ? 1 : 0)) {
        str = "Edition storage requires canonical absolute roots.";
        throw new IllegalArgumentException(str.toString());
      } 
    } 
    this.identity = str.getIdentity();
    Intrinsics.checkNotNullExpressionValue(paramPath1.resolve(this.identity.getProfileDirectory()), "resolve(...)");
    this.applicationData = paramPath1.resolve(this.identity.getProfileDirectory());
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("profile.json"), "resolve(...)");
    this.profileFile = this.applicationData.resolve("profile.json");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("chromium"), "resolve(...)");
    this.chromiumRuntime = this.applicationData.resolve("chromium");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("chromium-profile"), "resolve(...)");
    this.chromiumProfile = this.applicationData.resolve("chromium-profile");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("webview2-profile"), "resolve(...)");
    this.webView2Profile = this.applicationData.resolve("webview2-profile");
    Intrinsics.checkNotNullExpressionValue(paramPath2.resolve("Downloads").resolve(this.identity.getManagedDownloadsDirectory()), "resolve(...)");
    this.downloads = paramPath2.resolve("Downloads").resolve(this.identity.getManagedDownloadsDirectory());
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("ai-models"), "resolve(...)");
    this.aiModels = this.applicationData.resolve("ai-models");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("ai-cache"), "resolve(...)");
    this.aiCache = this.applicationData.resolve("ai-cache");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("secrets/passwords.dpapi"), "resolve(...)");
    this.passwordVault = this.applicationData.resolve("secrets/passwords.dpapi");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("secrets/app-lock.dpapi"), "resolve(...)");
    this.appLock = this.applicationData.resolve("secrets/app-lock.dpapi");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("secrets/ai-conversation.dpapi"), "resolve(...)");
    this.aiConversation = this.applicationData.resolve("secrets/ai-conversation.dpapi");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("secrets/private-search.dpapi"), "resolve(...)");
    this.privateSearchProfile = this.applicationData.resolve("secrets/private-search.dpapi");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("ocr"), "resolve(...)");
    this.ocrData = this.applicationData.resolve("ocr");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("temporary"), "resolve(...)");
    this.temporary = this.applicationData.resolve("temporary");
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("offline-pages"), "resolve(...)");
    this.offlinePages = this.applicationData.resolve("offline-pages");
    if (paramPath3 == null);
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("Microsoft/Windows/Start Menu/Programs").resolve(this.identity.getWebAppShortcutsDirectory()), "resolve(...)");
    ((DesktopEditionPaths)paramPath3).webAppShortcuts = this.applicationData.resolve("Microsoft/Windows/Start Menu/Programs").resolve(this.identity.getWebAppShortcutsDirectory());
    Intrinsics.checkNotNullExpressionValue(this.applicationData.resolve("logs/diagnostics.log"), "resolve(...)");
    this.diagnosticLog = this.applicationData.resolve("logs/diagnostics.log");
  }
  
  public final Path getApplicationData() {
    return this.applicationData;
  }
  
  public final Path getProfileFile() {
    return this.profileFile;
  }
  
  public final Path getChromiumRuntime() {
    return this.chromiumRuntime;
  }
  
  public final Path getChromiumProfile() {
    return this.chromiumProfile;
  }
  
  public final Path getDownloads() {
    return this.downloads;
  }
  
  public final Path getAiModels() {
    return this.aiModels;
  }
  
  public final Path getAiCache() {
    return this.aiCache;
  }
  
  public final Path getPasswordVault() {
    return this.passwordVault;
  }
  
  public final Path getAiConversation() {
    return this.aiConversation;
  }
  
  public final Path getPrivateSearchProfile() {
    return this.privateSearchProfile;
  }
  
  public final Path getOcrData() {
    return this.ocrData;
  }
  
  public final Path getTemporary() {
    return this.temporary;
  }
  
  public final Path getOfflinePages() {
    return this.offlinePages;
  }
  
  public final Path getWebAppShortcuts() {
    return this.webAppShortcuts;
  }
  
  public final Path getDiagnosticLog() {
    return this.diagnosticLog;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopEditionPaths.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */