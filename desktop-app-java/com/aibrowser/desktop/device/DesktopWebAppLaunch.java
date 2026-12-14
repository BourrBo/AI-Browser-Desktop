package com.aibrowser.desktop.device;

import java.net.URI;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\004\n\002\020\b\n\002\b\002\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\005J\020\020\007\032\004\030\0010\0052\006\020\b\032\0020\005R\016\020\t\032\0020\nXT¢\006\002\n\000R\016\020\013\032\0020\nXT¢\006\002\n\000Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/device/DesktopWebAppLaunch;", "", "<init>", "()V", "encode", "", "startUrl", "decode", "value", "MAX_PAYLOAD_CHARACTERS", "", "MAX_URL_CHARACTERS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWebAppLaunch {
  public static final DesktopWebAppLaunch INSTANCE = new DesktopWebAppLaunch();
  
  public static String encode(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "startUrl");
    if (!StringsKt.equals((new URI(paramString)).getScheme(), "https", true)) {
      paramString = "Failed requirement.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    paramString = paramString;
    Intrinsics.checkNotNullExpressionValue(paramString.getBytes(Charsets.UTF_8), "getBytes(...)");
    Intrinsics.checkNotNullExpressionValue(Base64.getUrlEncoder().withoutPadding().encodeToString(paramString.getBytes(Charsets.UTF_8)), "encodeToString(...)");
    return Base64.getUrlEncoder().withoutPadding().encodeToString(paramString.getBytes(Charsets.UTF_8));
  }
  
  public final String decode(String paramString) {
    Object object1;
    Intrinsics.checkNotNullParameter(paramString, "value");
    DesktopWebAppLaunch desktopWebAppLaunch = this;
    try {
      int i = paramString.length();
      if (!((i > 0) ? ((i < 12001) ? 1 : 0) : 0)) {
        paramString = "Failed requirement.";
        throw new IllegalArgumentException(paramString.toString());
      } 
      Intrinsics.checkNotNullExpressionValue(Base64.getUrlDecoder().decode(paramString), "decode(...)");
      String str = StringsKt.decodeToString(Base64.getUrlDecoder().decode(paramString));
      URI uRI;
      if (!((StringsKt.equals((uRI = new URI(str)).getScheme(), "https", true) && uRI.getHost() != null && uRI.getUserInfo() == null) ? 1 : 0)) {
        String str1 = "Failed requirement.";
        throw new IllegalArgumentException(str1.toString());
      } 
      object1 = Result.constructor-impl(StringsKt.take(str, 8192));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    return Result.isFailure-impl(object2 = object1) ? null : (String)object2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\DesktopWebAppLaunch.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */