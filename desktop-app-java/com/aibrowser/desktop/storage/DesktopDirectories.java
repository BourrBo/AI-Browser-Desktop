package com.aibrowser.desktop.storage;

import com.aibrowser.core.branding.BrowserEdition;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\002\b\022\n\002\020\002\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\n\032\0020\013J\026\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\016\032\0020\013J\006\020\017\032\0020\013J\006\020\020\032\0020\013J\006\020\021\032\0020\013J\006\020\022\032\0020\013J\006\020\023\032\0020\013J\006\020\024\032\0020\013J\006\020\025\032\0020\013J\006\020\026\032\0020\013J\006\020\027\032\0020\013J\006\020\030\032\0020\013J\006\020\031\032\0020\013J\006\020\032\032\0020\013J\006\020\033\032\0020\013J\006\020\034\032\0020\013J\006\020\035\032\0020\013J\006\020\036\032\0020\013J\006\020\037\032\0020 R\033\020\004\032\0020\0058BX\002¢\006\f\n\004\b\b\020\t\032\004\b\006\020\007Ê\001\f\b\"\022\b\b#\022\004\b\003\020\002¨\006!"}, d2 = {"Lcom/aibrowser/desktop/storage/DesktopDirectories;", "", "<init>", "()V", "paths", "Lcom/aibrowser/desktop/storage/DesktopEditionPaths;", "getPaths", "()Lcom/aibrowser/desktop/storage/DesktopEditionPaths;", "paths$delegate", "Lkotlin/Lazy;", "applicationData", "Ljava/nio/file/Path;", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "base", "profileFile", "chromiumRuntime", "chromiumProfile", "webView2Profile", "downloads", "aiModels", "aiCache", "passwordVault", "appLock", "aiConversation", "privateSearchProfile", "ocrData", "temporary", "offlinePages", "webAppShortcuts", "diagnosticLog", "clearChromiumProfile", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDirectories {
  public static final DesktopDirectories INSTANCE = new DesktopDirectories();
  
  private static final Lazy paths$delegate = LazyKt.lazy(DesktopDirectories::paths_delegate$lambda$0);
  
  private static DesktopEditionPaths getPaths() {
    Lazy lazy;
    return (DesktopEditionPaths)(lazy = paths$delegate).getValue();
  }
  
  public final Path applicationData() {
    return getPaths().getApplicationData();
  }
  
  public static Path applicationData(BrowserEdition paramBrowserEdition, Path paramPath) {
    String str;
    Intrinsics.checkNotNullParameter(paramBrowserEdition, "edition");
    Intrinsics.checkNotNullParameter(paramPath, "base");
    if (!((paramPath.isAbsolute() && Intrinsics.areEqual(paramPath, paramPath.normalize())) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(paramPath.resolve(str.getIdentity().getProfileDirectory()), "resolve(...)");
    return paramPath.resolve(str.getIdentity().getProfileDirectory());
  }
  
  public final Path profileFile() {
    return getPaths().getProfileFile();
  }
  
  public final Path chromiumRuntime() {
    return getPaths().getChromiumRuntime();
  }
  
  public final Path chromiumProfile() {
    return getPaths().getChromiumProfile();
  }
  
  public final Path downloads() {
    return getPaths().getDownloads();
  }
  
  public final Path aiModels() {
    return getPaths().getAiModels();
  }
  
  public final Path aiCache() {
    return getPaths().getAiCache();
  }
  
  public final Path passwordVault() {
    return getPaths().getPasswordVault();
  }
  
  public final Path aiConversation() {
    return getPaths().getAiConversation();
  }
  
  public final Path privateSearchProfile() {
    return getPaths().getPrivateSearchProfile();
  }
  
  public final Path ocrData() {
    return getPaths().getOcrData();
  }
  
  public final Path temporary() {
    return getPaths().getTemporary();
  }
  
  public final Path offlinePages() {
    return getPaths().getOfflinePages();
  }
  
  public final Path webAppShortcuts() {
    return getPaths().getWebAppShortcuts();
  }
  
  public final Path diagnosticLog() {
    return getPaths().getDiagnosticLog();
  }
  
  public final void clearChromiumProfile() {
    Throwable throwable;
    DesktopDirectories desktopDirectories = this;
    Path path1 = getPaths().getApplicationData().toAbsolutePath().normalize();
    desktopDirectories = this;
    Path path2;
    if (!((Intrinsics.areEqual((path2 = getPaths().getChromiumProfile().toAbsolutePath().normalize()).getParent(), path1) && Intrinsics.areEqual(path2.getFileName().toString(), "chromium-profile")) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!Files.exists((Path)str, new java.nio.file.LinkOption[0]))
      return; 
    Stream<Path> stream = Files.walk((Path)str, new java.nio.file.FileVisitOption[0]);
    String str = null;
    try {
      Stream<Path> stream1;
      (stream1 = stream).sorted(Comparator.reverseOrder()).forEach(DesktopDirectories$clearChromiumProfile$1$1.INSTANCE::clearChromiumProfile$lambda$0$0);
      return;
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      AutoCloseableKt.closeFinally(stream, throwable);
    } 
  }
  
  private static final DesktopEditionPaths paths_delegate$lambda$0() {
    // Byte code:
    //   0: ldc 'user.home'
    //   2: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   5: iconst_0
    //   6: anewarray java/lang/String
    //   9: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   12: astore_0
    //   13: ldc 'LOCALAPPDATA'
    //   15: invokestatic getenv : (Ljava/lang/String;)Ljava/lang/String;
    //   18: dup
    //   19: ifnull -> 65
    //   22: dup
    //   23: astore_1
    //   24: dup
    //   25: astore_2
    //   26: checkcast java/lang/CharSequence
    //   29: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   32: ifne -> 39
    //   35: iconst_1
    //   36: goto -> 40
    //   39: iconst_0
    //   40: ifeq -> 47
    //   43: aload_1
    //   44: goto -> 48
    //   47: aconst_null
    //   48: dup
    //   49: ifnull -> 65
    //   52: dup
    //   53: astore_3
    //   54: iconst_0
    //   55: anewarray java/lang/String
    //   58: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   61: dup
    //   62: ifnonnull -> 74
    //   65: pop
    //   66: aload_0
    //   67: ldc '.local/share'
    //   69: invokeinterface resolve : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   74: astore_1
    //   75: ldc 'APPDATA'
    //   77: invokestatic getenv : (Ljava/lang/String;)Ljava/lang/String;
    //   80: dup
    //   81: ifnull -> 126
    //   84: dup
    //   85: astore_2
    //   86: dup
    //   87: astore_3
    //   88: checkcast java/lang/CharSequence
    //   91: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   94: ifne -> 101
    //   97: iconst_1
    //   98: goto -> 102
    //   101: iconst_0
    //   102: ifeq -> 109
    //   105: aload_2
    //   106: goto -> 110
    //   109: aconst_null
    //   110: dup
    //   111: ifnull -> 126
    //   114: dup
    //   115: astore_3
    //   116: iconst_0
    //   117: anewarray java/lang/String
    //   120: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   123: goto -> 128
    //   126: pop
    //   127: aconst_null
    //   128: astore_2
    //   129: new com/aibrowser/desktop/storage/DesktopEditionPaths
    //   132: dup
    //   133: getstatic com/aibrowser/desktop/DesktopEdition.INSTANCE : Lcom/aibrowser/desktop/DesktopEdition;
    //   136: pop
    //   137: invokestatic getCurrent : ()Lcom/aibrowser/core/branding/BrowserEdition;
    //   140: aload_1
    //   141: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   144: aload_1
    //   145: aload_0
    //   146: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   149: aload_0
    //   150: aload_2
    //   151: invokespecial <init> : (Lcom/aibrowser/core/branding/BrowserEdition;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;)V
    //   154: areturn
  }
  
  private static final void clearChromiumProfile$lambda$0$0(Function1 paramFunction1, Object paramObject) {
    paramFunction1.invoke(paramObject);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopDirectories.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */