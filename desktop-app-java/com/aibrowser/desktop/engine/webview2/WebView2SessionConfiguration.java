package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.model.DesktopSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\002\b\024\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B3\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006\022\006\020\007\032\0020\b\022\n\b\002\020\t\032\004\030\0010\003¢\006\004\b\n\020\013J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\006HÆ\003J\t\020\027\032\0020\bHÆ\003J\013\020\030\032\004\030\0010\003HÆ\003J=\020\031\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0062\b\b\002\020\007\032\0020\b2\n\b\002\020\t\032\004\030\0010\003HÆ\001J\024\020\032\032\0020\0062\b\020\033\032\004\030\0010\001HÖ\004J\n\020\034\032\0020\035HÖ\004J\n\020\036\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\016\020\rR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\017\020\020R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\021\020\022R\023\020\t\032\004\030\0010\003¢\006\b\n\000\032\004\b\023\020\rÊ\001\f\b \022\b\b!\022\004\b\003\020\000¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;", "", "sessionId", "", "initialUrl", "private", "", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "popupToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getInitialUrl", "getPrivate", "()Z", "getSettings", "()Lcom/aibrowser/desktop/model/DesktopSettings;", "getPopupToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2SessionConfiguration {
  private final String sessionId;
  
  private final String initialUrl;
  
  private final boolean private;
  
  private final DesktopSettings settings;
  
  private final String popupToken;
  
  public WebView2SessionConfiguration(String paramString1, String paramString2, boolean paramBoolean, DesktopSettings paramDesktopSettings, String paramString3) {
    this.sessionId = paramString1;
    this.initialUrl = paramString2;
    this.private = paramBoolean;
    this.settings = paramDesktopSettings;
    this.popupToken = paramString3;
  }
  
  public final String getSessionId() {
    return this.sessionId;
  }
  
  public final String getInitialUrl() {
    return this.initialUrl;
  }
  
  public final boolean getPrivate() {
    return this.private;
  }
  
  public final DesktopSettings getSettings() {
    return this.settings;
  }
  
  public final String getPopupToken() {
    return this.popupToken;
  }
  
  public final String toString() {
    return "WebView2SessionConfiguration(sessionId=" + this.sessionId + ", initialUrl=" + this.initialUrl + ", private=" + this.private + ", settings=" + this.settings + ", popupToken=" + this.popupToken + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.sessionId.hashCode()) * 31 + this.initialUrl.hashCode()) * 31 + Boolean.hashCode(this.private)) * 31 + this.settings.hashCode()) * 31 + ((this.popupToken == null) ? 0 : this.popupToken.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof WebView2SessionConfiguration))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.sessionId, ((WebView2SessionConfiguration)paramObject).sessionId) ? false : (!Intrinsics.areEqual(this.initialUrl, ((WebView2SessionConfiguration)paramObject).initialUrl) ? false : ((this.private != ((WebView2SessionConfiguration)paramObject).private) ? false : (!Intrinsics.areEqual(this.settings, ((WebView2SessionConfiguration)paramObject).settings) ? false : (!!Intrinsics.areEqual(this.popupToken, ((WebView2SessionConfiguration)paramObject).popupToken)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SessionConfiguration.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */