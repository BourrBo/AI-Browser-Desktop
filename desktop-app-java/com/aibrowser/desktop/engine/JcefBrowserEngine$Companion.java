package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.storage.DesktopDirectories;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.friwi.jcefmaven.CefAppBuilder;
import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;
import org.cef.CefApp;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\0020\0052\b\b\002\020\006\032\0020\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefBrowserEngine$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/JcefBrowserEngine;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public static JcefBrowserEngine create(DesktopSettings paramDesktopSettings) {
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    Path path1 = DesktopDirectories.INSTANCE.chromiumRuntime();
    Path path2 = DesktopDirectories.INSTANCE.chromiumProfile();
    Files.createDirectories(path1, (FileAttribute<?>[])new FileAttribute[0]);
    Files.createDirectories(path2, (FileAttribute<?>[])new FileAttribute[0]);
    CefAppBuilder cefAppBuilder;
    (cefAppBuilder = new CefAppBuilder()).setInstallDir(path1.toFile());
    (cefAppBuilder.getCefSettings()).windowless_rendering_enabled = false;
    (cefAppBuilder.getCefSettings()).root_cache_path = path2.toAbsolutePath().toString();
    (cefAppBuilder.getCefSettings()).cache_path = path2.toAbsolutePath().toString();
    (cefAppBuilder.getCefSettings()).persist_session_cookies = true;
    String str1;
    String str2;
    if (((!StringsKt.isBlank(str2 = str1 = paramDesktopSettings.getCustomUserAgent())) ? str1 : null) != null) {
      Object object = (!StringsKt.isBlank(str2 = str1 = paramDesktopSettings.getCustomUserAgent())) ? str1 : null;
      (cefAppBuilder.getCefSettings()).user_agent = (String)object;
    } else {
      (!StringsKt.isBlank(str2 = str1 = paramDesktopSettings.getCustomUserAgent())) ? str1 : null;
    } 
    CefAppBuilder.setAppHandler(new JcefBrowserEngine$Companion$create$3());
    Intrinsics.checkNotNullExpressionValue(cefAppBuilder.build(), "build(...)");
    return new JcefBrowserEngine(cefAppBuilder.build(), (byte)0);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\027\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026¨\006\006"}, d2 = {"com/aibrowser/desktop/engine/JcefBrowserEngine$Companion$create$3", "Lme/friwi/jcefmaven/MavenCefAppHandlerAdapter;", "stateHasChanged", "", "state", "Lorg/cef/CefApp$CefAppState;", "AI Browser:desktop-app"})
  public static final class JcefBrowserEngine$Companion$create$3 extends MavenCefAppHandlerAdapter {
    public final void stateHasChanged(CefApp.CefAppState param2CefAppState) {
      Intrinsics.checkNotNullParameter(param2CefAppState, "state");
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefBrowserEngine$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */