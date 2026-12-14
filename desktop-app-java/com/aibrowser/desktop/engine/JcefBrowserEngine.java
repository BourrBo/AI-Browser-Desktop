package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.storage.DesktopDirectories;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import me.friwi.jcefmaven.CefAppBuilder;
import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;
import org.cef.CefApp;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\\\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\002\n\002\b\005\n\002\030\002\n\000\b\007\030\000  2\0020\0012\0020\002:\001 B\021\b\002\022\006\020\003\032\0020\004¢\006\004\b\005\020\006J0\020\016\032\0020\0172\006\020\020\032\0020\0212\006\020\022\032\0020\0212\006\020\023\032\0020\0132\006\020\024\032\0020\0252\006\020\026\032\0020\027H\026J0\020\030\032\0020\0172\006\020\020\032\0020\0212\006\020\031\032\0020\0322\006\020\023\032\0020\0132\006\020\024\032\0020\0252\006\020\026\032\0020\027H\026J\b\020\033\032\0020\034H\026J\b\020\035\032\0020\034H\026J\016\020\036\032\0020\013H@¢\006\002\020\037R\016\020\003\032\0020\004X\004¢\006\002\n\000RN\020\007\032B\022\f\022\n \n*\004\030\0010\t0\t\022\f\022\n \n*\004\030\0010\0130\013 \n* \022\f\022\n \n*\004\030\0010\t0\t\022\f\022\n \n*\004\030\0010\0130\013\030\0010\b0\bX\004¢\006\002\n\000R\016\020\f\032\0020\rX\004¢\006\002\n\000Ê\001\f\b\"\022\b\b#\022\004\b\003\020\000¨\006!"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefBrowserEngine;", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "Lcom/aibrowser/desktop/engine/DesktopResettableEngine;", "cefApp", "Lorg/cef/CefApp;", "<init>", "(Lorg/cef/CefApp;)V", "sessions", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "Lcom/aibrowser/desktop/engine/JcefBrowserSession;", "kotlin.jvm.PlatformType", "", "popups", "Lcom/aibrowser/desktop/engine/JcefPopupRegistry;", "createSession", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "sessionId", "", "initialUrl", "private", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "adoptPopup", "popup", "Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "clearCookies", "", "close", "closeForReset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class JcefBrowserEngine implements DesktopBrowserEngine, DesktopResettableEngine {
  public static final Companion Companion = new Companion((byte)0);
  
  private final CefApp cefApp;
  
  private final ConcurrentHashMap.KeySetView<JcefBrowserSession, Boolean> sessions;
  
  private final JcefPopupRegistry popups;
  
  private JcefBrowserEngine(CefApp paramCefApp) {
    this.cefApp = paramCefApp;
    this.sessions = ConcurrentHashMap.newKeySet();
    this.popups = new JcefPopupRegistry(null, 1);
  }
  
  public final DesktopBrowserSession createSession(String paramString1, String paramString2, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener) {
    Intrinsics.checkNotNullParameter(paramString1, "sessionId");
    Intrinsics.checkNotNullParameter(paramString2, "initialUrl");
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    Intrinsics.checkNotNullParameter(paramDesktopBrowserListener, "listener");
    JcefBrowserSession jcefBrowserSession = new JcefBrowserSession(this.cefApp, paramString1, paramString2, paramBoolean, paramDesktopSettings, new JcefSessionDependencies(paramDesktopBrowserListener, this.popups, this::createSession$lambda$0));
    Intrinsics.checkNotNullExpressionValue(this.sessions, "sessions");
    this.sessions.add(jcefBrowserSession);
    return jcefBrowserSession;
  }
  
  public final DesktopBrowserSession adoptPopup(String paramString, DesktopPopupRequest paramDesktopPopupRequest, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    Intrinsics.checkNotNullParameter(paramDesktopPopupRequest, "popup");
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    Intrinsics.checkNotNullParameter(paramDesktopBrowserListener, "listener");
    return createSession(paramString, this.popups.consume(paramDesktopPopupRequest), paramBoolean, paramDesktopSettings, paramDesktopBrowserListener);
  }
  
  public final void clearCookies() {
    throw null;
  }
  
  public final void close() {
    Intrinsics.checkNotNullExpressionValue(this.sessions, "sessions");
    List<?> list;
    Iterator<?> iterator = (list = CollectionsKt.toList(this.sessions)).iterator();
    while (iterator.hasNext()) {
      Object object;
      (object = object = iterator.next()).close();
    } 
    this.sessions.clear();
    this.popups.clear();
    this.cefApp.dispose();
  }
  
  public final Object closeForReset(Continuation<? super Boolean> paramContinuation) {
    return Boxing.boxBoolean((new JcefResetQuiescence(this::closeForReset$lambda$0, new JcefBrowserEngine$closeForReset$3(this))).closeForReset());
  }
  
  private static final Unit createSession$lambda$0(JcefBrowserEngine paramJcefBrowserEngine, JcefBrowserSession paramJcefBrowserSession) {
    Intrinsics.checkNotNullParameter(paramJcefBrowserSession, "it");
    paramJcefBrowserEngine.sessions.remove(paramJcefBrowserSession);
    return Unit.INSTANCE;
  }
  
  private static final Unit closeForReset$lambda$0(JcefBrowserEngine paramJcefBrowserEngine) {
    Intrinsics.checkNotNullExpressionValue(paramJcefBrowserEngine.sessions, "sessions");
    List<?> list;
    Iterator<?> iterator = (list = CollectionsKt.toList(paramJcefBrowserEngine.sessions)).iterator();
    while (iterator.hasNext()) {
      Object object;
      (object = object = iterator.next()).acknowledgeResetClose$AI_Browser_desktop_app();
    } 
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\0020\0052\b\b\002\020\006\032\0020\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefBrowserEngine$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/JcefBrowserEngine;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static JcefBrowserEngine create(DesktopSettings param1DesktopSettings) {
      Intrinsics.checkNotNullParameter(param1DesktopSettings, "settings");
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
      if (((!StringsKt.isBlank(str2 = str1 = param1DesktopSettings.getCustomUserAgent())) ? str1 : null) != null) {
        Object object = (!StringsKt.isBlank(str2 = str1 = param1DesktopSettings.getCustomUserAgent())) ? str1 : null;
        (cefAppBuilder.getCefSettings()).user_agent = (String)object;
      } else {
        (!StringsKt.isBlank(str2 = str1 = param1DesktopSettings.getCustomUserAgent())) ? str1 : null;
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
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefBrowserEngine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */