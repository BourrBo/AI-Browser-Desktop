package com.aibrowser.desktop.document;

import java.net.URI;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Authenticator;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\022\n\002\b\003\n\002\020\"\n\002\020\016\n\002\b\003\n\002\020\t\n\000\n\002\020\b\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\021\032\0020\0222\006\020\023\032\0020\024J\006\020\025\032\0020\026R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R\027\020\b\032\b\022\004\022\0020\n0\t¢\006\b\n\000\032\004\b\013\020\fR\016\020\r\032\0020\016XT¢\006\002\n\000R\016\020\017\032\0020\020XT¢\006\002\n\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfDownloader$Companion;", "", "<init>", "()V", "PDF_SIGNATURE", "", "getPDF_SIGNATURE", "()[B", "ACCEPTED_MEDIA_TYPES", "", "", "getACCEPTED_MEDIA_TYPES", "()Ljava/util/Set;", "MAX_PDF_BYTES", "", "BUFFER_SIZE", "", "isSyntacticallySafeSource", "", "source", "Ljava/net/URI;", "secureClient", "Lokhttp3/OkHttpClient;", "AI Browser:desktop-app"})
final class Companion {
  private Companion() {}
  
  public static boolean isSyntacticallySafeSource(URI paramURI) {
    Intrinsics.checkNotNullParameter(paramURI, "source");
    CharSequence charSequence;
    return (Intrinsics.areEqual(paramURI.getScheme(), "https") && !(((charSequence = paramURI.getHost()) == null || StringsKt.isBlank(charSequence)) ? 1 : 0) && paramURI.getUserInfo() == null && paramURI.getFragment() == null);
  }
  
  public static OkHttpClient secureClient() {
    return (new OkHttpClient.Builder()).followRedirects(false).followSslRedirects(false).cookieJar(CookieJar.NO_COOKIES).authenticator(Authenticator.NONE).proxyAuthenticator(Authenticator.NONE).callTimeout(60L, TimeUnit.SECONDS).build();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfDownloader$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */