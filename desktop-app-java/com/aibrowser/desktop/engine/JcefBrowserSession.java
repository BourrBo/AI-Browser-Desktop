package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.security.DesktopTrackerBlocker;
import java.awt.Component;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.cef.CefApp;
import org.cef.CefBrowserSettings;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefDevToolsClient;
import org.cef.browser.CefMessageRouter;
import org.cef.browser.CefRequestContext;
import org.cef.callback.CefDownloadItemCallback;
import org.cef.handler.CefDisplayHandler;
import org.cef.handler.CefDisplayHandlerAdapter;
import org.cef.handler.CefDownloadHandler;
import org.cef.handler.CefDownloadHandlerAdapter;
import org.cef.handler.CefFocusHandler;
import org.cef.handler.CefFocusHandlerAdapter;
import org.cef.handler.CefLifeSpanHandler;
import org.cef.handler.CefLifeSpanHandlerAdapter;
import org.cef.handler.CefLoadHandler;
import org.cef.handler.CefLoadHandlerAdapter;
import org.cef.handler.CefMessageRouterHandler;
import org.cef.handler.CefMessageRouterHandlerAdapter;
import org.cef.handler.CefRequestHandler;
import org.cef.handler.CefRequestHandlerAdapter;
import org.cef.handler.CefResourceRequestHandlerAdapter;
import org.cef.misc.CefPdfPrintSettings;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000Ð\001\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\020\b\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\b\005\n\002\030\002\n\002\b\020\n\002\020\007\n\000\n\002\b\003\n\002\030\002\n\002\b\032\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\f\n\002\030\002\n\002\b\002*\002/G\b\002\030\000 }2\0020\0012\0020\0022\0020\0032\0020\004:\001}B7\022\006\020\005\032\0020\006\022\006\020\007\032\0020\b\022\006\020\t\032\0020\b\022\006\020\n\032\0020\013\022\006\020\f\032\0020\r\022\006\020\016\032\0020\017¢\006\004\b\020\020\021J\r\020<\032\0020\030H\000¢\006\002\b=J\020\020>\032\0020\0302\006\020?\032\0020\013H\026J\020\020M\032\0020\0302\006\020N\032\0020\bH\026J\b\020O\032\0020\030H\026J\b\020P\032\0020\030H\026J\b\020Q\032\0020\030H\026J\b\020R\032\0020\030H\026J\020\020S\032\0020\0302\006\020T\032\0020\013H\026J\b\020U\032\0020\030H\026J\020\020V\032\0020\0302\006\020W\032\0020\013H\026J\b\020X\032\0020\030H\026J\b\020Y\032\0020\030H\026J\020\020Z\032\0020\0302\006\020\037\032\0020\rH\026J \020[\032\0020\0302\006\020\\\032\0020\b2\006\020]\032\0020\0132\006\020^\032\0020\013H\026J\b\020_\032\0020\030H\026J\020\020`\032\0020\0302\006\020a\032\0020&H\026J\b\020b\032\0020\030H\026J$\020c\032\0020\0302\006\020d\032\0020e2\022\020f\032\016\022\004\022\0020\013\022\004\022\0020\0300\027H\026J*\020g\032\0020\0302\006\020d\032\0020e2\030\020f\032\024\022\n\022\b\022\004\022\0020e0h\022\004\022\0020\0300\027H\026J\030\020i\032\0020e2\006\020d\032\0020e2\006\020j\032\0020\bH\002J\b\020k\032\0020\030H\026J\b\020l\032\0020\030H\026J\034\020m\032\0020\0302\022\020f\032\016\022\004\022\0020\b\022\004\022\0020\0300\027H\026J\"\020n\032\0020\0302\030\020f\032\024\022\n\022\b\022\004\022\0020o0h\022\004\022\0020\0300\027H\026J\020\020p\032\0020\0302\006\020q\032\0020\bH\026J\020\020r\032\0020\0302\006\020s\032\0020\bH\026J\b\020t\032\0020\030H\026J\b\020u\032\0020\030H\002J\b\020v\032\0020\030H\002J\032\020w\032\0020\0132\b\020x\032\004\030\0010\b2\006\020y\032\0020\bH\002J\032\020z\032\0020\0132\b\020x\032\004\030\0010\b2\006\020\037\032\0020\rH\002J\034\020{\032\004\030\0010|2\b\020x\032\004\030\0010\b2\006\020\037\032\0020\rH\002R\016\020\007\032\0020\bX\004¢\006\002\n\000R\016\020\n\032\0020\013X\004¢\006\002\n\000R\016\020\022\032\0020\023X\004¢\006\002\n\000R\016\020\024\032\0020\025X\004¢\006\002\n\000R\032\020\026\032\016\022\004\022\0020\000\022\004\022\0020\0300\027X\004¢\006\002\n\000R\016\020\031\032\0020\032X\004¢\006\002\n\000R\020\020\033\032\004\030\0010\034X\004¢\006\002\n\000R\016\020\035\032\0020\036X\004¢\006\002\n\000R\034\020\037\032\020\022\f\022\n !*\004\030\0010\r0\r0 X\004¢\006\002\n\000R\016\020\"\032\0020#X\004¢\006\002\n\000R\032\020$\032\016\022\004\022\0020&\022\004\022\0020'0%X\004¢\006\002\n\000R\016\020(\032\0020)X\004¢\006\002\n\000R\016\020*\032\0020+X\004¢\006\002\n\000R\026\020,\032\n !*\004\030\0010-0-X\004¢\006\002\n\000R\020\020.\032\0020/X\004¢\006\004\n\002\0200R\016\0201\032\0020#X\004¢\006\002\n\000R\016\0202\032\0020#X\004¢\006\002\n\000R\033\0203\032\002048BX\002¢\006\f\n\004\b7\0208\032\004\b5\0206R\024\0209\032\0020\0138VX\004¢\006\006\032\004\b:\020;R\016\020@\032\0020\013X\016¢\006\002\n\000R\016\020A\032\0020\013X\016¢\006\002\n\000R\016\020B\032\0020\013X\016¢\006\002\n\000R\016\020C\032\0020\013X\016¢\006\002\n\000R\016\020D\032\0020EX\016¢\006\002\n\000R\020\020F\032\0020GX\004¢\006\004\n\002\020HR\024\020I\032\0020J8VX\004¢\006\006\032\004\bK\020L¨\006~"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefBrowserSession;", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "Lcom/aibrowser/desktop/engine/DesktopPrivacySession;", "Lcom/aibrowser/desktop/engine/DesktopGameInputSession;", "Lcom/aibrowser/desktop/engine/DesktopDownloadSession;", "cefApp", "Lorg/cef/CefApp;", "sessionId", "", "initialUrl", "privateSession", "", "initialSettings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "dependencies", "Lcom/aibrowser/desktop/engine/JcefSessionDependencies;", "<init>", "(Lorg/cef/CefApp;Ljava/lang/String;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/engine/JcefSessionDependencies;)V", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "popups", "Lcom/aibrowser/desktop/engine/JcefPopupRegistry;", "onClosed", "Lkotlin/Function1;", "", "client", "Lorg/cef/CefClient;", "requestContext", "Lorg/cef/browser/CefRequestContext;", "browser", "Lorg/cef/browser/CefBrowser;", "settings", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "gameModeEnabled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "downloadCallbacks", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lorg/cef/callback/CefDownloadItemCallback;", "trackerBlocker", "Lcom/aibrowser/desktop/security/DesktopTrackerBlocker;", "gameInputCoordinator", "Lcom/aibrowser/desktop/engine/DesktopGameInputCoordinator;", "pointerLockRouter", "Lorg/cef/browser/CefMessageRouter;", "pointerLockHandler", "com/aibrowser/desktop/engine/JcefBrowserSession$pointerLockHandler$1", "Lcom/aibrowser/desktop/engine/JcefBrowserSession$pointerLockHandler$1;", "closed", "nativeCloseRequested", "privacyRetirement", "Lcom/aibrowser/desktop/engine/JcefPrivacyRetirement;", "getPrivacyRetirement", "()Lcom/aibrowser/desktop/engine/JcefPrivacyRetirement;", "privacyRetirement$delegate", "Lkotlin/Lazy;", "retiredForPrivacy", "getRetiredForPrivacy", "()Z", "acknowledgeResetClose", "acknowledgeResetClose$AI_Browser_desktop_app", "setPrivacyShielded", "shielded", "browserFocused", "loading", "canGoBack", "canGoForward", "progress", "", "resourceRequestHandler", "com/aibrowser/desktop/engine/JcefBrowserSession$resourceRequestHandler$1", "Lcom/aibrowser/desktop/engine/JcefBrowserSession$resourceRequestHandler$1;", "component", "Ljava/awt/Component;", "getComponent", "()Ljava/awt/Component;", "load", "url", "goBack", "goForward", "reload", "stop", "setVisible", "visible", "requestFocus", "setGameMode", "enabled", "exitPointerLock", "exitFullscreen", "updateSettings", "find", "query", "forward", "findNext", "stopFinding", "setZoomPercent", "percent", "print", "printToPdf", "destination", "Ljava/nio/file/Path;", "completion", "captureMhtml", "Lkotlin/Result;", "writeMhtml", "content", "openDeveloperTools", "viewSource", "requestPageText", "discoverWebAppManifest", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "executeScript", "script", "cancelDownload", "nativeId", "close", "requestNativeClose", "emitLoadingState", "cookiesAllowed", "topLevelUrl", "requestUrl", "effectiveTrackerBlocking", "siteProtection", "Lcom/aibrowser/desktop/model/DesktopSiteProtection;", "Companion", "AI Browser:desktop-app"})
final class JcefBrowserSession implements DesktopBrowserSession, DesktopDownloadSession, DesktopGameInputSession, DesktopPrivacySession {
  private static final Companion Companion = new Companion((byte)0);
  
  private final String sessionId;
  
  private final boolean privateSession;
  
  private final DesktopBrowserListener listener;
  
  private final JcefPopupRegistry popups;
  
  private final Function1<JcefBrowserSession, Unit> onClosed;
  
  private final CefClient client;
  
  private final CefRequestContext requestContext;
  
  private final CefBrowser browser;
  
  private final AtomicReference<DesktopSettings> settings;
  
  private final AtomicBoolean gameModeEnabled;
  
  private final ConcurrentHashMap<Integer, CefDownloadItemCallback> downloadCallbacks;
  
  private final DesktopTrackerBlocker trackerBlocker;
  
  private final DesktopGameInputCoordinator gameInputCoordinator;
  
  private final CefMessageRouter pointerLockRouter;
  
  private final JcefBrowserSession$pointerLockHandler$1 pointerLockHandler;
  
  private final AtomicBoolean closed;
  
  private final AtomicBoolean nativeCloseRequested;
  
  private final Lazy privacyRetirement$delegate;
  
  private boolean browserFocused;
  
  private final JcefBrowserSession$resourceRequestHandler$1 resourceRequestHandler;
  
  public JcefBrowserSession(CefApp paramCefApp, String paramString1, String paramString2, boolean paramBoolean, DesktopSettings paramDesktopSettings, JcefSessionDependencies paramJcefSessionDependencies) {
    this.sessionId = paramString1;
    this.privateSession = paramBoolean;
    this.listener = paramJcefSessionDependencies.getListener();
    this.popups = paramJcefSessionDependencies.getPopups();
    this.onClosed = paramJcefSessionDependencies.getOnClosed();
    Intrinsics.checkNotNullExpressionValue(paramCefApp.createClient(), "createClient(...)");
    this.client = paramCefApp.createClient();
    this.requestContext = this.privateSession ? CefRequestContext.createContext(null) : null;
    this.settings = new AtomicReference<>(paramDesktopSettings);
    this.gameModeEnabled = new AtomicBoolean(false);
    this.downloadCallbacks = new ConcurrentHashMap<>();
    this.trackerBlocker = DesktopTrackerBlocker.Companion.bundled();
    this.gameInputCoordinator = new DesktopGameInputCoordinator(this.sessionId, this::gameInputCoordinator$lambda$0, this::gameInputCoordinator$lambda$1);
    CefMessageRouter.CefMessageRouterConfig cefMessageRouterConfig;
    this.pointerLockRouter = CefMessageRouter.create(cefMessageRouterConfig = new CefMessageRouter.CefMessageRouterConfig("aiBrowserPointerLockQuery", "aiBrowserPointerLockCancel"), null);
    this.pointerLockHandler = new JcefBrowserSession$pointerLockHandler$1();
    this.closed = new AtomicBoolean();
    this.nativeCloseRequested = new AtomicBoolean();
    this.privacyRetirement$delegate = LazyKt.lazy(this::privacyRetirement_delegate$lambda$0);
    this.pointerLockRouter.addHandler((CefMessageRouterHandler)this.pointerLockHandler, true);
    this.client.addMessageRouter(this.pointerLockRouter);
    this.client.addDisplayHandler((CefDisplayHandler)new CefDisplayHandlerAdapter() {
        
        });
    this.client.addFocusHandler((CefFocusHandler)new CefFocusHandlerAdapter() {
        
        });
    this.client.addLoadHandler((CefLoadHandler)new CefLoadHandlerAdapter() {
        
        });
    this.client.addLifeSpanHandler((CefLifeSpanHandler)new CefLifeSpanHandlerAdapter() {
        
        });
    this.client.addRequestHandler((CefRequestHandler)new CefRequestHandlerAdapter() {
        
        });
    this.client.addDownloadHandler((CefDownloadHandler)new CefDownloadHandlerAdapter() {
        
        });
    Intrinsics.checkNotNullExpressionValue(this.client.createBrowser(paramString2, false, false, this.requestContext, new CefBrowserSettings()), "createBrowser(...)");
    this.browser = this.client.createBrowser(paramString2, false, false, this.requestContext, new CefBrowserSettings());
    this.resourceRequestHandler = new JcefBrowserSession$resourceRequestHandler$1();
  }
  
  private final JcefPrivacyRetirement getPrivacyRetirement() {
    Lazy lazy;
    return (JcefPrivacyRetirement)(lazy = this.privacyRetirement$delegate).getValue();
  }
  
  public final boolean getRetiredForPrivacy() {
    return getPrivacyRetirement().getRetired();
  }
  
  public final void acknowledgeResetClose$AI_Browser_desktop_app() {
    getPrivacyRetirement().retire();
    close();
  }
  
  public final void setPrivacyShielded(boolean paramBoolean) {
    if (!paramBoolean || this.closed.get())
      return; 
    try {
      getPrivacyRetirement().retire();
      return;
    } finally {
      close();
    } 
  }
  
  public final Component getComponent() {
    Intrinsics.checkNotNullExpressionValue(this.browser.getUIComponent(), "getUIComponent(...)");
    return this.browser.getUIComponent();
  }
  
  public final void load(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "url");
    this.browser.loadURL(paramString);
  }
  
  public final void goBack() {
    if (this.browser.canGoBack())
      this.browser.goBack(); 
  }
  
  public final void goForward() {
    if (this.browser.canGoForward())
      this.browser.goForward(); 
  }
  
  public final void reload() {
    this.browser.reload();
  }
  
  public final void stop() {
    this.browser.stopLoad();
  }
  
  public final void setVisible(boolean paramBoolean) {
    getComponent().setVisible(paramBoolean);
    if (!paramBoolean) {
      this.browserFocused = false;
      this.browser.setFocus(false);
      this.listener.onWebContentFocusChanged(this.sessionId, false);
    } 
  }
  
  public final void requestFocus() {
    this.browserFocused = true;
    getComponent().requestFocusInWindow();
    getComponent().requestFocus();
    this.browser.setFocus(true);
    this.listener.onWebContentFocusChanged(this.sessionId, true);
  }
  
  public final void setGameMode(boolean paramBoolean) {
    this.gameModeEnabled.set(paramBoolean);
    this.browser.executeJavaScript("\n        (() => {\n          if (window.__aiBrowserGameInputInstalled === true) return;\n          window.__aiBrowserGameInputInstalled = true;\n          const report = (message) => {\n            if (typeof window.aiBrowserPointerLockQuery !== 'function') return;\n            window.aiBrowserPointerLockQuery({\n              request: message,\n              persistent: false\n            });\n          };\n          window.__aiBrowserSetGameMode = (enabled) => {\n            if (enabled !== true) document.exitPointerLock?.();\n          };\n          document.addEventListener('pointerlockchange', () => {\n            report(document.pointerLockElement ? 'entered' : 'exited');\n          }, {passive: true});\n          document.addEventListener('pointerlockerror', () => {\n            report('pointer-failed');\n          }, {passive: true});\n          report(document.pointerLockElement ? 'entered' : 'exited');\n        })();\n    \nwindow.__aiBrowserSetGameMode?.(" + paramBoolean + ");", this.browser.getURL(), 1);
    if (!paramBoolean)
      this.gameInputCoordinator.reset(); 
  }
  
  public final void exitPointerLock() {
    this.browser.executeJavaScript("document.exitPointerLock?.();", this.browser.getURL(), 1);
    this.gameInputCoordinator.reset();
  }
  
  public final void exitFullscreen() {
    this.browser.executeJavaScript("document.exitFullscreen?.();", this.browser.getURL(), 1);
  }
  
  public final void updateSettings(DesktopSettings paramDesktopSettings) {
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    this.settings.set(paramDesktopSettings);
  }
  
  public final void find(String paramString, boolean paramBoolean1, boolean paramBoolean2) {
    Intrinsics.checkNotNullParameter(paramString, "query");
    if (!StringsKt.isBlank(paramString))
      this.browser.find(paramString, paramBoolean1, false, paramBoolean2); 
  }
  
  public final void stopFinding() {
    this.browser.stopFinding(true);
  }
  
  public final void setZoomPercent(int paramInt) {
    double d = Math.log((paramInt = RangesKt.coerceIn(paramInt, 50, 300)) / 100.0D) / Math.log(1.2D);
    this.browser.setZoomLevel(d);
  }
  
  public final void print() {
    this.browser.print();
  }
  
  public final void printToPdf(Path paramPath, Function1<? super Boolean, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramPath, "destination");
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    Files.createDirectories(paramPath.toAbsolutePath().getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    CefPdfPrintSettings cefPdfPrintSettings1;
    CefPdfPrintSettings cefPdfPrintSettings2;
    (cefPdfPrintSettings2 = cefPdfPrintSettings1 = new CefPdfPrintSettings()).print_background = true;
    cefPdfPrintSettings2.generate_tagged_pdf = true;
    cefPdfPrintSettings2.generate_document_outline = true;
    cefPdfPrintSettings1 = cefPdfPrintSettings1;
    this.browser.printToPDF(paramPath.toAbsolutePath().toString(), cefPdfPrintSettings1, paramFunction1::printToPdf$lambda$1);
  }
  
  public final void captureMhtml(Path paramPath, Function1<? super Result<? extends Path>, Unit> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'destination'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'completion'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: astore_3
    //   14: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   17: pop
    //   18: aload_3
    //   19: checkcast com/aibrowser/desktop/engine/JcefBrowserSession
    //   22: dup
    //   23: astore #4
    //   25: getfield browser : Lorg/cef/browser/CefBrowser;
    //   28: invokeinterface getDevToolsClient : ()Lorg/cef/browser/CefDevToolsClient;
    //   33: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   36: astore #4
    //   38: goto -> 55
    //   41: astore_3
    //   42: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   45: pop
    //   46: aload_3
    //   47: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   50: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   53: astore #4
    //   55: aload #4
    //   57: dup
    //   58: astore_3
    //   59: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   62: ifeq -> 98
    //   65: aload_3
    //   66: checkcast org/cef/browser/CefDevToolsClient
    //   69: dup
    //   70: astore #4
    //   72: ldc 'Page.captureSnapshot'
    //   74: ldc '{"format":"mhtml"}'
    //   76: invokevirtual executeDevToolsMethod : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
    //   79: aload #4
    //   81: aload_2
    //   82: aload_0
    //   83: aload_1
    //   84: <illegal opcode> invoke : (Lorg/cef/browser/CefDevToolsClient;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/engine/JcefBrowserSession;Ljava/nio/file/Path;)Lkotlin/jvm/functions/Function2;
    //   89: <illegal opcode> accept : (Lkotlin/jvm/functions/Function2;)Ljava/util/function/BiConsumer;
    //   94: invokevirtual whenComplete : (Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletableFuture;
    //   97: pop
    //   98: aload_3
    //   99: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   102: dup
    //   103: ifnull -> 132
    //   106: dup
    //   107: astore #4
    //   109: astore_3
    //   110: aload_2
    //   111: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   114: pop
    //   115: aload_3
    //   116: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   119: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   122: invokestatic box-impl : (Ljava/lang/Object;)Lkotlin/Result;
    //   125: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   130: pop
    //   131: return
    //   132: pop
    //   133: return
    // Exception table:
    //   from	to	target	type
    //   14	38	41	java/lang/Throwable
  }
  
  private static Path writeMhtml(Path paramPath, String paramString) {
    if ((paramPath = paramPath.toAbsolutePath().normalize()).getParent() == null) {
      (paramPath = paramPath.toAbsolutePath().normalize()).getParent();
      paramString = "Required value was null.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    Path path;
    Files.createDirectories(path = (paramPath = paramPath.toAbsolutePath().normalize()).getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    path = Files.createTempFile(path, "mhtml-", ".part", (FileAttribute<?>[])new FileAttribute[0]);
    try {
      Files.writeString(path, paramString, Charsets.UTF_8, new java.nio.file.OpenOption[0]);
      try {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.ATOMIC_MOVE;
        arrayOfCopyOption[1] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, paramPath, arrayOfCopyOption);
      } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, paramPath, arrayOfCopyOption);
      } 
      Intrinsics.checkNotNull(paramPath);
      return paramPath;
    } finally {
      Files.deleteIfExists(path);
    } 
  }
  
  public final void openDeveloperTools() {
    this.browser.openDevTools();
  }
  
  public final void viewSource() {
    this.browser.viewSource();
  }
  
  public final void requestPageText(Function1<? super String, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    this.browser.getText(paramFunction1::requestPageText$lambda$0);
  }
  
  public final void discoverWebAppManifest(Function1<? super Result<DesktopWebAppManifest>, Unit> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'completion'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: astore_2
    //   8: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   11: pop
    //   12: aload_2
    //   13: checkcast com/aibrowser/desktop/engine/JcefBrowserSession
    //   16: dup
    //   17: astore_3
    //   18: getfield browser : Lorg/cef/browser/CefBrowser;
    //   21: invokeinterface getDevToolsClient : ()Lorg/cef/browser/CefDevToolsClient;
    //   26: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   29: astore_3
    //   30: goto -> 46
    //   33: astore_2
    //   34: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   37: pop
    //   38: aload_2
    //   39: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   42: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   45: astore_3
    //   46: aload_3
    //   47: dup
    //   48: astore_2
    //   49: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   52: ifeq -> 138
    //   55: aload_2
    //   56: checkcast org/cef/browser/CefDevToolsClient
    //   59: astore_3
    //   60: new kotlinx/serialization/json/JsonObjectBuilder
    //   63: dup
    //   64: invokespecial <init> : ()V
    //   67: dup
    //   68: astore #4
    //   70: dup
    //   71: astore #5
    //   73: ldc 'expression'
    //   75: ldc '\\n            (async () => {\\n              const link = document.querySelector('link[rel~="manifest"]');\\n              if (!link) return '';\\n              const manifestUrl = new URL(link.href, location.href);\\n              if (location.protocol !== 'https:' || manifestUrl.origin !== location.origin) return '';\\n              const response = await fetch(manifestUrl.href, {\\n                credentials: 'include', redirect: 'error',\\n                headers: { Accept: 'application/manifest+json, application/json' }\\n              });\\n              if (!response.ok) return '';\\n              const text = await response.text();\\n              if (!text || text.length > 262144) return '';\\n              return JSON.stringify({ pageUrl: location.href, manifestUrl: manifestUrl.href, manifest: JSON.parse(text) });\\n            })()\\n        '
    //   77: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   80: pop
    //   81: aload #5
    //   83: ldc 'awaitPromise'
    //   85: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   88: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;
    //   91: pop
    //   92: aload #5
    //   94: ldc 'returnByValue'
    //   96: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   99: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;
    //   102: pop
    //   103: aload #4
    //   105: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   108: invokevirtual toString : ()Ljava/lang/String;
    //   111: astore #4
    //   113: aload_3
    //   114: ldc 'Runtime.evaluate'
    //   116: aload #4
    //   118: invokevirtual executeDevToolsMethod : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/concurrent/CompletableFuture;
    //   121: aload_3
    //   122: aload_1
    //   123: aload_0
    //   124: <illegal opcode> invoke : (Lorg/cef/browser/CefDevToolsClient;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/engine/JcefBrowserSession;)Lkotlin/jvm/functions/Function2;
    //   129: <illegal opcode> accept : (Lkotlin/jvm/functions/Function2;)Ljava/util/function/BiConsumer;
    //   134: invokevirtual whenComplete : (Ljava/util/function/BiConsumer;)Ljava/util/concurrent/CompletableFuture;
    //   137: pop
    //   138: aload_2
    //   139: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   142: dup
    //   143: ifnull -> 171
    //   146: dup
    //   147: astore_3
    //   148: astore_2
    //   149: aload_1
    //   150: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   153: pop
    //   154: aload_2
    //   155: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   158: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   161: invokestatic box-impl : (Ljava/lang/Object;)Lkotlin/Result;
    //   164: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   169: pop
    //   170: return
    //   171: pop
    //   172: return
    // Exception table:
    //   from	to	target	type
    //   8	30	33	java/lang/Throwable
  }
  
  public final void cancelDownload(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "nativeId");
    if (StringsKt.toIntOrNull(paramString) != null) {
      Integer integer = StringsKt.toIntOrNull(paramString);
      ConcurrentHashMap<Integer, CefDownloadItemCallback> concurrentHashMap = this.downloadCallbacks;
      integer = integer;
      (CefDownloadItemCallback)concurrentHashMap.remove(integer);
    } 
    null;
  }
  
  public final void close() {
    if (!this.closed.compareAndSet(false, true))
      return; 
    this.gameInputCoordinator.reset();
    Intrinsics.checkNotNullExpressionValue(this.downloadCallbacks.values(), "<get-values>(...)");
    Collection<CefDownloadItemCallback> collection;
    Iterator<CefDownloadItemCallback> iterator = (collection = this.downloadCallbacks.values()).iterator();
    while (iterator.hasNext()) {
      CefDownloadItemCallback cefDownloadItemCallback;
      (CefDownloadItemCallback)(cefDownloadItemCallback = (CefDownloadItemCallback)iterator.next());
    } 
    this.downloadCallbacks.clear();
    this.browserFocused = false;
    requestNativeClose();
    this.pointerLockRouter.removeHandler((CefMessageRouterHandler)this.pointerLockHandler);
    this.client.removeMessageRouter(this.pointerLockRouter);
    this.pointerLockRouter.dispose();
    this.client.dispose();
    if (this.requestContext != null)
      throw null; 
    this.onClosed.invoke(this);
  }
  
  private final void requestNativeClose() {
    if (this.nativeCloseRequested.compareAndSet(false, true))
      this.browser.close(true); 
  }
  
  private static final String gameInputCoordinator$lambda$0(JcefBrowserSession paramJcefBrowserSession) {
    if (paramJcefBrowserSession.browser.getURL() == null)
      paramJcefBrowserSession.browser.getURL(); 
    return "";
  }
  
  private static final Unit gameInputCoordinator$lambda$1(JcefBrowserSession paramJcefBrowserSession, DesktopGameInputEvent paramDesktopGameInputEvent) {
    Intrinsics.checkNotNullParameter(paramDesktopGameInputEvent, "event");
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopGameInputEvent.ordinal()]) {
      case 1:
        paramJcefBrowserSession.listener.onPointerLockChanged(paramJcefBrowserSession.sessionId, true);
        return Unit.INSTANCE;
      case 2:
        paramJcefBrowserSession.listener.onPointerLockChanged(paramJcefBrowserSession.sessionId, false);
        return Unit.INSTANCE;
      case 3:
        paramJcefBrowserSession.listener.onGameInputError(paramJcefBrowserSession.sessionId, false);
        return Unit.INSTANCE;
      case 4:
        paramJcefBrowserSession.listener.onGameInputError(paramJcefBrowserSession.sessionId, true);
        return Unit.INSTANCE;
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  private static final Unit privacyRetirement_delegate$lambda$0$0(JcefBrowserSession paramJcefBrowserSession) {
    try {
      paramJcefBrowserSession.browser.closeDevTools();
    } finally {
      paramJcefBrowserSession.requestNativeClose();
    } 
    return Unit.INSTANCE;
  }
  
  private static final JcefPrivacyRetirement privacyRetirement_delegate$lambda$0(JcefBrowserSession paramJcefBrowserSession) {
    return new JcefPrivacyRetirement(paramJcefBrowserSession.browser, paramJcefBrowserSession::privacyRetirement_delegate$lambda$0$0, null, 4);
  }
  
  private static final void printToPdf$lambda$1(Function1 paramFunction1, String paramString, boolean paramBoolean) {
    paramFunction1.invoke(Boolean.valueOf(paramBoolean));
  }
  
  private static final Unit captureMhtml$lambda$1$0(CefDevToolsClient paramCefDevToolsClient, Function1 paramFunction1, JcefBrowserSession paramJcefBrowserSession, Path paramPath, String paramString, Throwable paramThrowable) {
    paramCefDevToolsClient.close();
    if (paramThrowable != null) {
      paramFunction1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(paramThrowable))));
    } else {
      Object object;
      paramFunction1 = paramFunction1;
      try {
        Intrinsics.checkNotNull(paramString);
        String str;
        Intrinsics.checkNotNullParameter(str = paramString, "response");
        JsonObject jsonObject;
        if ((JsonElement)(jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str))).get("result") == null || JsonElementKt.getJsonObject((JsonElement)(jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str))).get("result")) == null)
          JsonElementKt.getJsonObject((JsonElement)(jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str))).get("result")); 
        JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data"));
        if ((((JsonElement)(jsonObject = jsonObject).get("data") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")) != null) ? (Path)JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")).getContent() : null) == null) {
          ((JsonElement)(jsonObject = jsonObject).get("data") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")) != null) ? (Path)JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")).getContent() : null;
          String str1 = "Required value was null.";
          throw new IllegalArgumentException(str1.toString());
        } 
        Object object1;
        if (!(((!StringsKt.isBlank((CharSequence)(object1 = object = ((JsonElement)(jsonObject = jsonObject).get("data") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")) != null) ? (Path)JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")).getContent() : null))) && object1.length() <= 104857600) ? 1 : 0)) {
          object = "Failed requirement.";
          throw new IllegalArgumentException(object.toString());
        } 
        object = Result.constructor-impl(writeMhtml(((JsonElement)(jsonObject = jsonObject).get("data") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")) != null) ? (Path)JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = jsonObject).get("data")).getContent() : null, (String)object));
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      paramFunction1.invoke(Result.box-impl(object));
    } 
    return Unit.INSTANCE;
  }
  
  private static final void captureMhtml$lambda$1$1(Function2 paramFunction2, Object paramObject1, Object paramObject2) {
    paramFunction2.invoke(paramObject1, paramObject2);
  }
  
  private static final void requestPageText$lambda$0(Function1 paramFunction1, String paramString) {
    if (paramString == null);
    paramString.invoke("");
  }
  
  private static final Unit discoverWebAppManifest$lambda$1$1(CefDevToolsClient paramCefDevToolsClient, Function1 paramFunction1, JcefBrowserSession paramJcefBrowserSession, String paramString, Throwable paramThrowable) {
    paramCefDevToolsClient.close();
    if (paramThrowable != null) {
      paramFunction1.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(paramThrowable))));
    } else {
      Object object;
      paramFunction1 = paramFunction1;
      try {
        Intrinsics.checkNotNull(paramString);
        String str3;
        Intrinsics.checkNotNullParameter(str3 = paramString, "response");
        JsonElement jsonElement1;
        JsonObject jsonObject3;
        JsonObject jsonObject2;
        JsonElement jsonElement2;
        JsonPrimitive jsonPrimitive;
        JsonObject jsonObject4;
        JsonElement jsonElement3;
        if ((((jsonElement2 = (JsonElement)(jsonObject3 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str3))).get("result")) != null && (jsonObject4 = JsonElementKt.getJsonObject(jsonElement2)) != null && (jsonElement3 = (JsonElement)jsonObject4.get("result")) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement3)) != null && (jsonElement1 = (JsonElement)jsonObject2.get("value")) != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement1)) != null) ? JsonElementKt.getContentOrNull(jsonPrimitive) : null) == null)
          ((jsonElement2 = (JsonElement)(jsonObject3 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str3))).get("result")) != null && (jsonObject4 = JsonElementKt.getJsonObject(jsonElement2)) != null && (jsonElement3 = (JsonElement)jsonObject4.get("result")) != null && (jsonObject2 = JsonElementKt.getJsonObject(jsonElement3)) != null && (jsonElement1 = (JsonElement)jsonObject2.get("value")) != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement1)) != null) ? JsonElementKt.getContentOrNull(jsonPrimitive) : null; 
        String str2;
        if (!(((!StringsKt.isBlank(str2 = "")) && str2.length() <= 307200) ? 1 : 0)) {
          String str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        JsonObject jsonObject1;
        JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl"));
        if ((((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl")) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl"))) : null) == null)
          ((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl")) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject1 = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(str2))).get("pageUrl"))) : null; 
        String str4 = "";
        JsonElementKt.getJsonPrimitive((JsonElement)jsonObject1.get("manifestUrl"));
        if ((((JsonElement)jsonObject1.get("manifestUrl") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject1.get("manifestUrl")) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)jsonObject1.get("manifestUrl"))) : null) == null)
          ((JsonElement)jsonObject1.get("manifestUrl") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject1.get("manifestUrl")) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)jsonObject1.get("manifestUrl"))) : null; 
        String str5 = "";
        if (jsonObject1.get("manifest") == null) {
          jsonObject1.get("manifest");
          String str = "Required value was null.";
          throw new IllegalArgumentException(str.toString());
        } 
        String str1 = ((JsonElement)jsonObject1.get("manifest")).toString();
        if (DesktopWebAppManifestParser.INSTANCE.parse(str4, str5, str1) == null) {
          DesktopWebAppManifestParser.INSTANCE.parse(str4, str5, str1);
          str1 = "This page does not expose a valid same-origin HTTPS web app.";
          throw new IllegalArgumentException(str1.toString());
        } 
        object = Result.constructor-impl(DesktopWebAppManifestParser.INSTANCE.parse(str4, str5, str1));
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      paramFunction1.invoke(Result.box-impl(object));
    } 
    return Unit.INSTANCE;
  }
  
  private static final void discoverWebAppManifest$lambda$1$2(Function2 paramFunction2, Object paramObject1, Object paramObject2) {
    paramFunction2.invoke(paramObject1, paramObject2);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0001\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\000*\001\000\b\n\030\0002\0020\001J8\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\0032\006\020\r\032\0020\016H\026¨\006\017"}, d2 = {"com/aibrowser/desktop/engine/JcefBrowserSession$pointerLockHandler$1", "Lorg/cef/handler/CefMessageRouterHandlerAdapter;", "onQuery", "", "browser", "Lorg/cef/browser/CefBrowser;", "frame", "Lorg/cef/browser/CefFrame;", "queryId", "", "request", "", "persistent", "callback", "Lorg/cef/callback/CefQueryCallback;", "AI Browser:desktop-app"})
  public static final class JcefBrowserSession$pointerLockHandler$1 extends CefMessageRouterHandlerAdapter {}
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\b\004\n\002\030\002\n\000*\002\000\013\b\n\030\0002\0020\001J \020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\tH\026J%\020\n\032\0020\0132\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\tH\026¢\006\002\020\fJ(\020\r\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\006\020\016\032\0020\017H\026¨\006\020"}, d2 = {"com/aibrowser/desktop/engine/JcefBrowserSession$resourceRequestHandler$1", "Lorg/cef/handler/CefResourceRequestHandlerAdapter;", "onBeforeResourceLoad", "", "browser", "Lorg/cef/browser/CefBrowser;", "frame", "Lorg/cef/browser/CefFrame;", "request", "Lorg/cef/network/CefRequest;", "getCookieAccessFilter", "com/aibrowser/desktop/engine/JcefBrowserSession$resourceRequestHandler$1$getCookieAccessFilter$1", "(Lorg/cef/browser/CefBrowser;Lorg/cef/browser/CefFrame;Lorg/cef/network/CefRequest;)Lcom/aibrowser/desktop/engine/JcefBrowserSession$resourceRequestHandler$1$getCookieAccessFilter$1;", "onResourceResponse", "response", "Lorg/cef/network/CefResponse;", "AI Browser:desktop-app"})
  public static final class JcefBrowserSession$resourceRequestHandler$1 extends CefResourceRequestHandlerAdapter {}
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\030\002\n\000\n\002\020\b\n\002\b\006\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\005J\016\020\007\032\0020\b2\006\020\006\032\0020\005R\016\020\t\032\0020\nXT¢\006\002\n\000R\016\020\013\032\0020\nXT¢\006\002\n\000R\016\020\f\032\0020\005XT¢\006\002\n\000R\016\020\r\032\0020\005XT¢\006\002\n\000R\016\020\016\032\0020\005XT¢\006\002\n\000R\016\020\017\032\0020\005XT¢\006\002\n\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefBrowserSession$Companion;", "", "<init>", "()V", "extractMhtml", "", "response", "extractWebAppManifest", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "MAX_MHTML_CHARACTERS", "", "MAX_MANIFEST_ENVELOPE_CHARACTERS", "POINTER_LOCK_QUERY_FUNCTION", "POINTER_LOCK_CANCEL_FUNCTION", "WEB_APP_DISCOVERY_SCRIPT", "FINGERPRINTING_NORMALIZATION_SCRIPT", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefBrowserSession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */