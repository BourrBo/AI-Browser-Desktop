package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.model.DesktopSettings;
import java.net.URI;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000f\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\003\n\002\020\b\n\002\b\005\n\002\030\002\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J>\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\0072\006\020\t\032\0020\n2\006\020\013\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\022J\026\020\004\032\0020\0052\006\020\023\032\0020\0242\006\020\025\032\0020\026J\026\020\027\032\0020\0052\006\020\023\032\0020\0242\006\020\025\032\0020\026J(\020\030\032\0020\0312\006\020\032\032\0020\0072\006\020\t\032\0020\n2\006\020\013\032\0020\f2\006\020\033\032\0020\034H\002J\020\020\035\032\0020\0072\006\020\036\032\0020\007H\002R\016\020\037\032\0020 XT¢\006\002\n\000R\016\020!\032\0020 XT¢\006\002\n\000R\016\020\"\032\0020 XT¢\006\002\n\000R\016\020#\032\0020 XT¢\006\002\n\000R\016\020$\032\0020\034XT¢\006\002\n\000R\016\020%\032\0020&X\004¢\006\002\n\000R\016\020'\032\0020&X\004¢\006\002\n\000R\016\020(\032\0020&X\004¢\006\002\n\000R\016\020)\032\0020 XT¢\006\002\n\000R\016\020*\032\0020 XT¢\006\002\n\000¨\006+"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "sessionId", "", "initialUrl", "private", "", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "configuration", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;", "dependencies", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;", "adopt", "createPayload", "Lkotlinx/serialization/json/JsonObject;", "url", "generation", "", "requireWebUrl", "value", "MAX_FIND_CHARACTERS", "", "MAX_SCRIPT_CHARACTERS", "MAX_PAGE_TEXT_BYTES", "MAX_PAGE_TITLE_CHARACTERS", "MAX_ARTIFACT_BYTES", "OPAQUE_DOWNLOAD_ID", "Lkotlin/text/Regex;", "ARTIFACT_TOKEN", "SHA256", "MIN_ZOOM_PERCENT", "MAX_ZOOM_PERCENT", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public static WebView2BrowserSession create(WebView2SessionConfiguration paramWebView2SessionConfiguration, WebView2SessionDependencies paramWebView2SessionDependencies) {
    String str;
    Intrinsics.checkNotNullParameter(paramWebView2SessionConfiguration, "configuration");
    Intrinsics.checkNotNullParameter(paramWebView2SessionDependencies, "dependencies");
    if (!(((!StringsKt.isBlank(paramWebView2SessionConfiguration.getSessionId())) && paramWebView2SessionConfiguration.getSessionId().length() <= 128) ? 1 : 0)) {
      str = "Session identifier is invalid.";
      throw new IllegalArgumentException(str.toString());
    } 
    return new WebView2BrowserSession((WebView2SessionConfiguration)str, paramWebView2SessionDependencies, (byte)0);
  }
  
  private final String requireWebUrl(String paramString) {
    Companion companion = this;
    try {
      object1 = Result.constructor-impl(new URI(paramString));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    Object object1 = Result.isFailure-impl(object2 = object1) ? null : (URI)object2;
    (object2 = new String[2])[0] = "http";
    object2[1] = "https";
    Intrinsics.checkNotNullExpressionValue(object1.getScheme(), "getScheme(...)");
    Intrinsics.checkNotNullExpressionValue(object1.getScheme().toLowerCase(Locale.ROOT), "toLowerCase(...)");
    if (!(((((object1 = Result.isFailure-impl(object2 = object1) ? null : (URI)object2) != null) ? (((object1 = Result.isFailure-impl(object2 = object1) ? null : (URI)object2).isAbsolute() == true)) : false) && SetsKt.setOf((Object[])object2).contains(object1.getScheme().toLowerCase(Locale.ROOT)) && object1.getHost() != null) ? 1 : 0)) {
      object1 = "WebView2 navigation requires an absolute HTTP(S) URL.";
      throw new IllegalArgumentException(object1.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(object1.toASCIIString(), "toASCIIString(...)");
    return object1.toASCIIString();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */