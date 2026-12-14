package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopRendererFailure;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000@\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\006\n\002\020\002\n\002\b\b\n\002\020\013\n\000\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\003\n\002\b\003\n\002\030\002\n\000\b\001\030\000 \0352\0020\001:\002\034\035B#\022\006\020\002\032\0020\003\022\b\b\002\020\004\032\0020\003\022\b\b\002\020\005\032\0020\003¢\006\004\b\006\020\007J\006\020\b\032\0020\003J\030\020\t\032\0020\n2\006\020\013\032\0020\0032\006\020\f\032\0020\003H\002J\b\020\r\032\0020\003H\002J\020\020\016\032\0020\0032\006\020\017\032\0020\003H\002J\030\020\020\032\0020\n2\006\020\013\032\0020\0032\006\020\017\032\0020\003H\002J\030\020\021\032\0020\n2\006\020\022\032\0020\0232\006\020\024\032\0020\025H\002J$\020\026\032\0020\0272\006\020\030\032\0020\0312\006\020\024\032\0020\0252\n\b\002\020\032\032\004\030\0010\033H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\003X\004¢\006\002\n\000R\016\020\005\032\0020\003X\004¢\006\002\n\000Ê\001\f\b\037\022\b\b \022\004\b\003\020\000¨\006\036"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator;", "", "installationDirectory", "Ljava/nio/file/Path;", "helperRelativePath", "manifestRelativePath", "<init>", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "requirePackagedHelper", "verifyIntegrity", "", "install", "helper", "resolveInstallation", "resolveExisting", "candidate", "rejectSymbolicPath", "requireTrusted", "condition", "", "message", "", "runtimeFailure", "Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeException;", "category", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;", "cause", "", "RendererIntegrityManifest", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2RuntimeLocator {
  private final Path installationDirectory;
  
  private final Path helperRelativePath;
  
  private final Path manifestRelativePath;
  
  private static final Regex PACKAGE_VERSION = new Regex("[0-9]+\\.[0-9]+\\.[0-9]+(?:[-+][A-Za-z0-9.-]+)?");
  
  private static final Regex SHA256 = new Regex("[0-9a-f]{64}");
  
  private WebView2RuntimeLocator(Path paramPath1, Path paramPath2, Path paramPath3) {
    this.installationDirectory = paramPath1;
    this.helperRelativePath = paramPath2;
    this.manifestRelativePath = paramPath3;
  }
  
  public final Path requirePackagedHelper() {
    DesktopRendererFailure.Category category;
    String str;
    Path path1 = resolveInstallation();
    Path path2 = this.installationDirectory.resolve(this.helperRelativePath).toAbsolutePath().normalize();
    requireTrusted(path2.startsWith(this.installationDirectory.toAbsolutePath().normalize()), "Renderer helper path escapes the application installation.");
    Intrinsics.checkNotNull(path2);
    Path path3 = resolveExisting(path2);
    requireTrusted(path3.startsWith(path1), "The packaged renderer helper escaped its installation.");
    LinkOption[] arrayOfLinkOption;
    (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
    requireTrusted(Files.isRegularFile(path3, arrayOfLinkOption), "The packaged renderer helper is not a trusted regular file.");
    Path path5 = path2;
    Path path4 = path1;
    WebView2RuntimeLocator webView2RuntimeLocator2 = this;
    Path path6 = path4;
    Intrinsics.checkNotNullExpressionValue(path4.relativize(path5), "relativize(...)");
    Iterator<?> iterator = (path4 = path4.relativize(path5)).iterator();
    while (iterator.hasNext()) {
      Object object;
      Path path = (Path)(object = iterator.next());
      Intrinsics.checkNotNullExpressionValue(path6.resolve(path), "resolve(...)");
      path6 = path6.resolve(path);
      webView2RuntimeLocator2.requireTrusted(!Files.isSymbolicLink(path6), "The packaged renderer helper path contains a symbolic link.");
    } 
    path5 = path3;
    Object object1 = path1;
    path6 = (webView2RuntimeLocator2 = this).installationDirectory.resolve(webView2RuntimeLocator2.manifestRelativePath).toAbsolutePath().normalize();
    webView2RuntimeLocator2.requireTrusted(path6.startsWith(webView2RuntimeLocator2.installationDirectory.toAbsolutePath().normalize()), "Renderer integrity manifest escaped the application installation.");
    WebView2RuntimeLocator webView2RuntimeLocator1 = webView2RuntimeLocator2;
    try {
      long l = Files.size(path6);
      if (!((1L <= l) ? ((l < 4097L) ? 1 : 0) : 0)) {
        String str1 = "Failed requirement.";
        throw new IllegalArgumentException(str1.toString());
      } 
      Path path;
      if (!(((path = path6.toRealPath(new LinkOption[0])).startsWith((Path)object1) && !Files.isSymbolicLink(path6)) ? 1 : 0)) {
        String str1 = "Failed requirement.";
        throw new IllegalArgumentException(str1.toString());
      } 
      Intrinsics.checkNotNullExpressionValue(Files.readString(path), "readString(...)");
      JsonObject jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(Files.readString(path)));
      Intrinsics.checkNotNullExpressionValue(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)jsonObject, "sha256")).getContent().toLowerCase(Locale.ROOT), "toLowerCase(...)");
      Object object = Result.constructor-impl(new RendererIntegrityManifest(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)jsonObject, "packageVersion")).getContent(), Integer.parseInt(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)jsonObject, "protocolMajor")).getContent()), JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)jsonObject, "sha256")).getContent().toLowerCase(Locale.ROOT)));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (Result.exceptionOrNull-impl(null = object1) == null) {
      Result.exceptionOrNull-impl(null = object1);
    } else {
      object1 = null;
      throw runtimeFailure(DesktopRendererFailure.Category.RUNTIME_DAMAGED, "Renderer integrity metadata is missing or damaged.", object1);
    } 
    object1 = Result.exceptionOrNull-impl(null = object1);
    if (!PACKAGE_VERSION.matches(object1.getPackageVersion()) || !SHA256.matches(object1.getSha256())) {
      byte b = 4;
      WebView2RuntimeLocator webView2RuntimeLocator = null;
      str = "Renderer integrity metadata is invalid.";
      category = DesktopRendererFailure.Category.RUNTIME_DAMAGED;
      webView2RuntimeLocator = webView2RuntimeLocator2;
      throw runtimeFailure(category, str, null);
    } 
    if (object1.getProtocolMajor() != 1) {
      byte b = 4;
      DesktopRendererFailure.Category category1 = null;
      str = "Renderer protocol metadata is incompatible.";
      category = DesktopRendererFailure.Category.PROTOCOL_MISMATCH;
      category1 = category;
      throw runtimeFailure(category, str, null);
    } 
    null = HexFormat.of().parseHex(object1.getSha256());
    InputStream inputStream = Files.newInputStream(path5, new java.nio.file.OpenOption[0]);
    Object object2 = null;
    try {
      InputStream inputStream1 = inputStream;
      MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
      object1 = new byte[8192];
      int i;
      while ((i = inputStream1.read((byte[])object1)) >= 0)
        messageDigest.update((byte[])object1, 0, i); 
      byte[] arrayOfByte = messageDigest.digest();
    } catch (Throwable throwable) {
      object2 = null = null;
      throw null;
    } finally {
      CloseableKt.closeFinally(inputStream, (Throwable)object2);
    } 
    object1 = arrayOfByte;
    if (!MessageDigest.isEqual((byte[])webView2RuntimeLocator1, (byte[])object1)) {
      byte b = 4;
      DesktopRendererFailure.Category category1 = null;
      str = "Renderer helper integrity verification failed.";
      category = DesktopRendererFailure.Category.RUNTIME_DAMAGED;
      category1 = category;
      throw runtimeFailure(category, str, null);
    } 
    return (Path)str;
  }
  
  private final Path resolveInstallation() {
    try {
      Path path;
      Intrinsics.checkNotNull(path = this.installationDirectory.toRealPath(new LinkOption[0]));
    } catch (IOException iOException) {
      throw runtimeFailure(DesktopRendererFailure.Category.RUNTIME_MISSING, "The application installation is unavailable.", (Throwable)iOException);
    } 
    return (Path)iOException;
  }
  
  private final Path resolveExisting(Path paramPath) {
    try {
      Intrinsics.checkNotNull(paramPath = paramPath.toRealPath(new LinkOption[0]));
    } catch (IOException iOException) {
      throw runtimeFailure(DesktopRendererFailure.Category.RUNTIME_MISSING, "The packaged renderer helper is missing.", (Throwable)iOException);
    } 
    return (Path)iOException;
  }
  
  private final void requireTrusted(boolean paramBoolean, String paramString) {
    if (!paramBoolean) {
      byte b = 4;
      WebView2RuntimeLocator webView2RuntimeLocator = null;
      String str = paramString;
      DesktopRendererFailure.Category category = DesktopRendererFailure.Category.RUNTIME_DAMAGED;
      webView2RuntimeLocator = this;
      throw runtimeFailure(category, str, null);
    } 
  }
  
  private static WebView2RuntimeException runtimeFailure(DesktopRendererFailure.Category paramCategory, String paramString, Throwable paramThrowable) {
    return new WebView2RuntimeException(new DesktopRendererFailure(paramCategory, false), paramString, paramThrowable);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\n\002\030\002\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\b\020\tR\021\020\n\032\0020\007¢\006\b\n\000\032\004\b\013\020\t¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator$Companion;", "", "<init>", "()V", "MAX_MANIFEST_BYTES", "", "PACKAGE_VERSION", "Lkotlin/text/Regex;", "getPACKAGE_VERSION", "()Lkotlin/text/Regex;", "SHA256", "getSHA256", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020\b\n\002\b\r\n\002\020\013\n\002\b\004\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\005HÆ\003J\t\020\020\032\0020\003HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\003HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\005HÖ\004J\n\020\026\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator$RendererIntegrityManifest;", "", "packageVersion", "", "protocolMajor", "", "sha256", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPackageVersion", "()Ljava/lang/String;", "getProtocolMajor", "()I", "getSha256", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app"})
  private static final class RendererIntegrityManifest {
    private final String packageVersion;
    
    private final int protocolMajor;
    
    private final String sha256;
    
    public RendererIntegrityManifest(String param1String1, int param1Int, String param1String2) {
      this.packageVersion = param1String1;
      this.protocolMajor = param1Int;
      this.sha256 = param1String2;
    }
    
    public final String getPackageVersion() {
      return this.packageVersion;
    }
    
    public final int getProtocolMajor() {
      return this.protocolMajor;
    }
    
    public final String getSha256() {
      return this.sha256;
    }
    
    public final String toString() {
      return "RendererIntegrityManifest(packageVersion=" + this.packageVersion + ", protocolMajor=" + this.protocolMajor + ", sha256=" + this.sha256 + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = (i = this.packageVersion.hashCode()) * 31 + Integer.hashCode(this.protocolMajor)) * 31 + this.sha256.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof RendererIntegrityManifest))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.packageVersion, ((RendererIntegrityManifest)param1Object).packageVersion) ? false : ((this.protocolMajor != ((RendererIntegrityManifest)param1Object).protocolMajor) ? false : (!!Intrinsics.areEqual(this.sha256, ((RendererIntegrityManifest)param1Object).sha256)));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2RuntimeLocator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */