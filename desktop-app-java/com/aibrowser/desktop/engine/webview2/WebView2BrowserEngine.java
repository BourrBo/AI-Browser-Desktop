package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.engine.DesktopBrowserListener;
import com.aibrowser.desktop.engine.DesktopBrowserSession;
import com.aibrowser.desktop.engine.DesktopPopupRequest;
import com.aibrowser.desktop.engine.DesktopRendererFailure;
import com.aibrowser.desktop.engine.DesktopResettableEngine;
import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.security.DesktopTrackerBlocker;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000v\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\020\016\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\004\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\n\n\002\030\002\n\000\b\001\030\000 12\0020\0012\0020\002:\0011B/\022\n\020\003\032\0060\004j\002`\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\t\022\n\b\002\020\n\032\004\030\0010\t¢\006\004\b\013\020\fJ0\020\035\032\0020\0362\006\020\037\032\0020\0172\006\020 \032\0020\0172\006\020!\032\0020\0242\006\020\"\032\0020#2\006\020$\032\0020%H\026J0\020&\032\0020\0362\006\020\037\032\0020\0172\006\020'\032\0020(2\006\020!\032\0020\0242\006\020\"\032\0020#2\006\020$\032\0020%H\026J\b\020)\032\0020\032H\026J\r\020*\032\0020\032H\000¢\006\002\b+J\b\020,\032\0020\032H\026J\020\020-\032\0020\032H@¢\006\004\b.\020/J\016\0200\032\0020\024H@¢\006\002\020/R\022\020\003\032\0060\004j\002`\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\b\032\0020\tX\004¢\006\002\n\000R\020\020\n\032\004\030\0010\tX\004¢\006\002\n\000R\032\020\r\032\016\022\004\022\0020\017\022\004\022\0020\0200\016X\004¢\006\002\n\000R\016\020\021\032\0020\022X\004¢\006\002\n\000R\036\020\025\032\0020\0242\006\020\023\032\0020\024@BX\016¢\006\b\n\000\032\004\b\026\020\027R\024\020\030\032\b\022\004\022\0020\0320\031X\004¢\006\002\n\000R\016\020\033\032\0020\034X\004¢\006\002\n\000Ê\001\f\b3\022\b\b4\022\004\b\003\020\000¨\0062"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "Lcom/aibrowser/desktop/engine/DesktopResettableEngine;", "host", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "ownedScope", "<init>", "(Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;)V", "sessions", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "value", "", "retiredForPrivacy", "getRetiredForPrivacy$AI_Browser_desktop_app", "()Z", "trackerRulesReady", "Lkotlinx/coroutines/Deferred;", "", "failureWorker", "Lkotlinx/coroutines/Job;", "createSession", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "sessionId", "initialUrl", "private", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "adoptPopup", "popup", "Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "clearCookies", "retireForPrivacy", "retireForPrivacy$AI_Browser_desktop_app", "close", "closeForRecovery", "closeForRecovery$AI_Browser_desktop_app", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeForReset", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2BrowserEngine implements DesktopBrowserEngine, DesktopResettableEngine {
  public static final Companion Companion = new Companion((byte)0);
  
  private final AutoCloseable host;
  
  private final WebView2CommandTransport transport;
  
  private final CoroutineScope scope;
  
  private final CoroutineScope ownedScope;
  
  private final ConcurrentHashMap<String, WebView2BrowserSession> sessions;
  
  private final AtomicBoolean closed;
  
  private volatile boolean retiredForPrivacy;
  
  private final Deferred<Unit> trackerRulesReady;
  
  private final Job failureWorker;
  
  public WebView2BrowserEngine(AutoCloseable paramAutoCloseable, WebView2CommandTransport paramWebView2CommandTransport, CoroutineScope paramCoroutineScope1, CoroutineScope paramCoroutineScope2) {
    this.host = paramAutoCloseable;
    this.transport = paramWebView2CommandTransport;
    this.scope = paramCoroutineScope1;
    this.ownedScope = paramCoroutineScope2;
    this.sessions = new ConcurrentHashMap<>();
    this.closed = new AtomicBoolean();
    this.trackerRulesReady = BuildersKt.async$default(this.scope, null, CoroutineStart.UNDISPATCHED, new WebView2BrowserEngine$trackerRulesReady$1(null), 1, null);
    this.failureWorker = BuildersKt.launch$default(this.scope, null, null, new WebView2BrowserEngine$failureWorker$1(null), 3, null);
  }
  
  public final boolean getRetiredForPrivacy$AI_Browser_desktop_app() {
    return this.retiredForPrivacy;
  }
  
  public final DesktopBrowserSession createSession(String paramString1, String paramString2, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'sessionId'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'initialUrl'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload #4
    //   14: ldc 'settings'
    //   16: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   19: aload #5
    //   21: ldc 'listener'
    //   23: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   26: aload_0
    //   27: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   30: invokevirtual get : ()Z
    //   33: ifne -> 40
    //   36: iconst_1
    //   37: goto -> 41
    //   40: iconst_0
    //   41: ifne -> 59
    //   44: ldc 'WebView2 engine is closed.'
    //   46: astore_1
    //   47: new java/lang/IllegalStateException
    //   50: dup
    //   51: aload_1
    //   52: invokevirtual toString : ()Ljava/lang/String;
    //   55: invokespecial <init> : (Ljava/lang/String;)V
    //   58: athrow
    //   59: aload_0
    //   60: getfield sessions : Ljava/util/concurrent/ConcurrentHashMap;
    //   63: aload_1
    //   64: invokevirtual containsKey : (Ljava/lang/Object;)Z
    //   67: ifne -> 74
    //   70: iconst_1
    //   71: goto -> 75
    //   74: iconst_0
    //   75: ifne -> 93
    //   78: ldc 'Renderer session already exists.'
    //   80: astore_1
    //   81: new java/lang/IllegalArgumentException
    //   84: dup
    //   85: aload_1
    //   86: invokevirtual toString : ()Ljava/lang/String;
    //   89: invokespecial <init> : (Ljava/lang/String;)V
    //   92: athrow
    //   93: getstatic com/aibrowser/desktop/engine/webview2/WebView2BrowserSession.Companion : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$Companion;
    //   96: pop
    //   97: new com/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration
    //   100: dup
    //   101: aload_1
    //   102: aload_2
    //   103: iload_3
    //   104: aload #4
    //   106: aconst_null
    //   107: bipush #16
    //   109: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;I)V
    //   112: new com/aibrowser/desktop/engine/webview2/WebView2SessionDependencies
    //   115: dup
    //   116: aload #5
    //   118: aload_0
    //   119: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   122: aload_0
    //   123: getfield scope : Lkotlinx/coroutines/CoroutineScope;
    //   126: aload_0
    //   127: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlin/jvm/functions/Function1;
    //   132: aload #5
    //   134: aload_1
    //   135: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
    //   140: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$createSession$session$3
    //   143: dup
    //   144: aload_0
    //   145: aconst_null
    //   146: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;Lkotlin/coroutines/Continuation;)V
    //   149: checkcast kotlin/jvm/functions/Function1
    //   152: aconst_null
    //   153: aload_0
    //   154: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlin/jvm/functions/Function0;
    //   159: aconst_null
    //   160: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$createSession$session$5
    //   163: dup
    //   164: aload_0
    //   165: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)V
    //   168: checkcast kotlin/jvm/functions/Function0
    //   171: sipush #320
    //   174: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;Lkotlin/jvm/functions/Function0;I)V
    //   177: invokestatic create : (Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;)Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   180: astore_2
    //   181: aload_0
    //   182: getfield sessions : Ljava/util/concurrent/ConcurrentHashMap;
    //   185: aload_1
    //   186: aload_2
    //   187: invokevirtual putIfAbsent : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   190: ifnonnull -> 197
    //   193: iconst_1
    //   194: goto -> 198
    //   197: iconst_0
    //   198: ifne -> 216
    //   201: ldc 'Renderer session already exists.'
    //   203: astore_1
    //   204: new java/lang/IllegalArgumentException
    //   207: dup
    //   208: aload_1
    //   209: invokevirtual toString : ()Ljava/lang/String;
    //   212: invokespecial <init> : (Ljava/lang/String;)V
    //   215: athrow
    //   216: aload_2
    //   217: checkcast com/aibrowser/desktop/engine/DesktopBrowserSession
    //   220: areturn
  }
  
  public final DesktopBrowserSession adoptPopup(String paramString, DesktopPopupRequest paramDesktopPopupRequest, boolean paramBoolean, DesktopSettings paramDesktopSettings, DesktopBrowserListener paramDesktopBrowserListener) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'sessionId'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'popup'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload #4
    //   14: ldc 'settings'
    //   16: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   19: aload #5
    //   21: ldc 'listener'
    //   23: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   26: aload_0
    //   27: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   30: invokevirtual get : ()Z
    //   33: ifne -> 40
    //   36: iconst_1
    //   37: goto -> 41
    //   40: iconst_0
    //   41: ifne -> 59
    //   44: ldc 'WebView2 engine is closed.'
    //   46: astore_1
    //   47: new java/lang/IllegalStateException
    //   50: dup
    //   51: aload_1
    //   52: invokevirtual toString : ()Ljava/lang/String;
    //   55: invokespecial <init> : (Ljava/lang/String;)V
    //   58: athrow
    //   59: aload_0
    //   60: getfield sessions : Ljava/util/concurrent/ConcurrentHashMap;
    //   63: aload_1
    //   64: invokevirtual containsKey : (Ljava/lang/Object;)Z
    //   67: ifne -> 74
    //   70: iconst_1
    //   71: goto -> 75
    //   74: iconst_0
    //   75: ifne -> 93
    //   78: ldc 'Renderer session already exists.'
    //   80: astore_1
    //   81: new java/lang/IllegalArgumentException
    //   84: dup
    //   85: aload_1
    //   86: invokevirtual toString : ()Ljava/lang/String;
    //   89: invokespecial <init> : (Ljava/lang/String;)V
    //   92: athrow
    //   93: getstatic com/aibrowser/desktop/engine/webview2/WebView2BrowserSession.Companion : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$Companion;
    //   96: new com/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration
    //   99: dup
    //   100: aload_1
    //   101: aload_2
    //   102: invokevirtual getTargetUrl : ()Ljava/lang/String;
    //   105: iload_3
    //   106: aload #4
    //   108: aload_2
    //   109: invokevirtual getToken : ()Ljava/lang/String;
    //   112: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;ZLcom/aibrowser/desktop/model/DesktopSettings;Ljava/lang/String;)V
    //   115: new com/aibrowser/desktop/engine/webview2/WebView2SessionDependencies
    //   118: dup
    //   119: aload #5
    //   121: aload_0
    //   122: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   125: aload_0
    //   126: getfield scope : Lkotlinx/coroutines/CoroutineScope;
    //   129: aload_0
    //   130: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlin/jvm/functions/Function1;
    //   135: aload #5
    //   137: aload_1
    //   138: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
    //   143: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$adoptPopup$session$3
    //   146: dup
    //   147: aload_0
    //   148: aconst_null
    //   149: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;Lkotlin/coroutines/Continuation;)V
    //   152: checkcast kotlin/jvm/functions/Function1
    //   155: aconst_null
    //   156: aload_0
    //   157: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlin/jvm/functions/Function0;
    //   162: aconst_null
    //   163: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$adoptPopup$session$5
    //   166: dup
    //   167: aload_0
    //   168: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)V
    //   171: checkcast kotlin/jvm/functions/Function0
    //   174: sipush #320
    //   177: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;Lkotlin/jvm/functions/Function0;I)V
    //   180: astore #4
    //   182: astore_3
    //   183: astore_2
    //   184: aload_3
    //   185: ldc 'configuration'
    //   187: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   190: aload #4
    //   192: ldc 'dependencies'
    //   194: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   197: aload_3
    //   198: invokevirtual getPopupToken : ()Ljava/lang/String;
    //   201: checkcast java/lang/CharSequence
    //   204: dup
    //   205: astore_2
    //   206: ifnull -> 216
    //   209: aload_2
    //   210: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   213: ifeq -> 220
    //   216: iconst_1
    //   217: goto -> 221
    //   220: iconst_0
    //   221: ifne -> 228
    //   224: iconst_1
    //   225: goto -> 229
    //   228: iconst_0
    //   229: ifne -> 247
    //   232: ldc 'Popup token is required.'
    //   234: astore_1
    //   235: new java/lang/IllegalArgumentException
    //   238: dup
    //   239: aload_1
    //   240: invokevirtual toString : ()Ljava/lang/String;
    //   243: invokespecial <init> : (Ljava/lang/String;)V
    //   246: athrow
    //   247: aload_3
    //   248: aload #4
    //   250: invokestatic create : (Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;)Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   253: astore_2
    //   254: aload_0
    //   255: getfield sessions : Ljava/util/concurrent/ConcurrentHashMap;
    //   258: aload_1
    //   259: aload_2
    //   260: invokevirtual putIfAbsent : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   263: ifnonnull -> 270
    //   266: iconst_1
    //   267: goto -> 271
    //   270: iconst_0
    //   271: ifne -> 289
    //   274: ldc 'Renderer session already exists.'
    //   276: astore_1
    //   277: new java/lang/IllegalArgumentException
    //   280: dup
    //   281: aload_1
    //   282: invokevirtual toString : ()Ljava/lang/String;
    //   285: invokespecial <init> : (Ljava/lang/String;)V
    //   288: athrow
    //   289: aload_2
    //   290: checkcast com/aibrowser/desktop/engine/DesktopBrowserSession
    //   293: areturn
  }
  
  public final void clearCookies() {
    if (!(!this.closed.get() ? 1 : 0)) {
      String str = "WebView2 engine is closed.";
      throw new IllegalStateException(str.toString());
    } 
    BuildersKt.launch$default(this.scope, null, null, new WebView2BrowserEngine$clearCookies$2(null), 3, null);
  }
  
  public final void retireForPrivacy$AI_Browser_desktop_app() {
    if (!this.closed.compareAndSet(false, true))
      return; 
    this.retiredForPrivacy = true;
    Job.cancel$default(this.failureWorker, null, 1, null);
    Intrinsics.checkNotNullExpressionValue(this.sessions.values(), "<get-values>(...)");
    List<?> list;
    Iterator<?> iterator = (list = CollectionsKt.toList(this.sessions.values())).iterator();
    while (iterator.hasNext()) {
      Object object;
      (object = object = iterator.next()).retireForPrivacy$AI_Browser_desktop_app();
    } 
    if (this.host instanceof WebView2HostProcess) {
      ((WebView2HostProcess)this.host).terminateForPrivacy$AI_Browser_desktop_app();
    } else {
      this.host.close();
    } 
    WebView2CommandTransport webView2CommandTransport;
    if (((webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null) != null) {
      ((webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null).close();
    } else {
      (webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null;
    } 
    if (this.ownedScope != null) {
      boolean bool = true;
      CoroutineScope coroutineScope = null;
      CoroutineScopeKt.cancel(coroutineScope = this.ownedScope, null);
      return;
    } 
  }
  
  public final void close() {
    if (!this.closed.compareAndSet(false, true))
      return; 
    Job.cancel$default(this.failureWorker, null, 1, null);
    Intrinsics.checkNotNullExpressionValue(this.sessions.values(), "<get-values>(...)");
    List<?> list1;
    List<?> list2;
    Iterator<?> iterator = (list2 = list1 = CollectionsKt.toList(this.sessions.values())).iterator();
    while (iterator.hasNext()) {
      Object object;
      (object = object = iterator.next()).close();
    } 
    BuildersKt.launch$default(this.scope, null, null, new WebView2BrowserEngine$close$2(this, null), 3, null);
  }
  
  public final Object closeForRecovery$AI_Browser_desktop_app(Continuation<? super Unit> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$closeForRecovery$1
    //   4: ifeq -> 36
    //   7: aload_1
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$closeForRecovery$1
    //   11: dup
    //   12: astore_2
    //   13: getfield label : I
    //   16: ldc -2147483648
    //   18: iand
    //   19: ifeq -> 36
    //   22: aload_2
    //   23: dup
    //   24: getfield label : I
    //   27: ldc -2147483648
    //   29: isub
    //   30: putfield label : I
    //   33: goto -> 46
    //   36: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$closeForRecovery$1
    //   39: dup
    //   40: aload_0
    //   41: aload_1
    //   42: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;Lkotlin/coroutines/Continuation;)V
    //   45: astore_2
    //   46: aload_2
    //   47: getfield result : Ljava/lang/Object;
    //   50: astore_1
    //   51: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   54: astore_3
    //   55: aload_2
    //   56: getfield label : I
    //   59: tableswitch default -> 237, 0 -> 84, 1 -> 112, 2 -> 229
    //   84: aload_1
    //   85: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   88: aload_0
    //   89: getfield retiredForPrivacy : Z
    //   92: ifne -> 145
    //   95: aload_0
    //   96: aload_2
    //   97: dup
    //   98: iconst_1
    //   99: putfield label : I
    //   102: invokevirtual closeForReset : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   105: dup
    //   106: aload_3
    //   107: if_acmpne -> 117
    //   110: aload_3
    //   111: areturn
    //   112: aload_1
    //   113: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   116: aload_1
    //   117: checkcast java/lang/Boolean
    //   120: invokevirtual booleanValue : ()Z
    //   123: ifne -> 141
    //   126: ldc 'Renderer shutdown could not be confirmed. Exit and reopen to retry.'
    //   128: astore_1
    //   129: new java/lang/IllegalStateException
    //   132: dup
    //   133: aload_1
    //   134: invokevirtual toString : ()Ljava/lang/String;
    //   137: invokespecial <init> : (Ljava/lang/String;)V
    //   140: athrow
    //   141: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   144: areturn
    //   145: aload_0
    //   146: getfield host : Ljava/lang/AutoCloseable;
    //   149: dup
    //   150: astore_1
    //   151: instanceof com/aibrowser/desktop/engine/webview2/WebView2HostProcess
    //   154: ifeq -> 164
    //   157: aload_1
    //   158: checkcast com/aibrowser/desktop/engine/webview2/WebView2HostProcess
    //   161: goto -> 165
    //   164: aconst_null
    //   165: dup
    //   166: ifnull -> 175
    //   169: invokevirtual terminateForPrivacy$AI_Browser_desktop_app : ()V
    //   172: goto -> 176
    //   175: pop
    //   176: aload_0
    //   177: getfield failureWorker : Lkotlinx/coroutines/Job;
    //   180: aconst_null
    //   181: iconst_1
    //   182: aconst_null
    //   183: invokestatic cancel$default : (Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    //   186: aload_0
    //   187: getfield trackerRulesReady : Lkotlinx/coroutines/Deferred;
    //   190: checkcast kotlinx/coroutines/Job
    //   193: aconst_null
    //   194: iconst_1
    //   195: aconst_null
    //   196: invokestatic cancel$default : (Lkotlinx/coroutines/Job;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V
    //   199: ldc2_w 10000
    //   202: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$closeForRecovery$3
    //   205: dup
    //   206: aload_0
    //   207: aconst_null
    //   208: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;Lkotlin/coroutines/Continuation;)V
    //   211: checkcast kotlin/jvm/functions/Function2
    //   214: aload_2
    //   215: dup
    //   216: iconst_2
    //   217: putfield label : I
    //   220: invokestatic withTimeout : (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   223: aload_3
    //   224: if_acmpne -> 233
    //   227: aload_3
    //   228: areturn
    //   229: aload_1
    //   230: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   233: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   236: areturn
    //   237: new java/lang/IllegalStateException
    //   240: dup
    //   241: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   243: invokespecial <init> : (Ljava/lang/String;)V
    //   246: athrow
  }
  
  public final Object closeForReset(Continuation<? super Boolean> paramContinuation) {
    boolean bool;
    WebView2BrowserEngine$closeForReset$1 webView2BrowserEngine$closeForReset$1;
    if (paramContinuation instanceof WebView2BrowserEngine$closeForReset$1 && ((webView2BrowserEngine$closeForReset$1 = (WebView2BrowserEngine$closeForReset$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      webView2BrowserEngine$closeForReset$1.label -= Integer.MIN_VALUE;
    } else {
      webView2BrowserEngine$closeForReset$1 = new WebView2BrowserEngine$closeForReset$1((Continuation)paramContinuation);
    } 
    Object object1 = webView2BrowserEngine$closeForReset$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (webView2BrowserEngine$closeForReset$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        if (!this.closed.compareAndSet(false, true))
          return Boxing.boxBoolean(false); 
        Intrinsics.checkNotNullExpressionValue(this.sessions.values(), "<get-values>(...)");
        object1 = CollectionsKt.toList(this.sessions.values());
        try {
          Job.cancel$default(this.failureWorker, null, 1, null);
          Job.cancel$default((Job)this.trackerRulesReady, null, 1, null);
          Iterable<?> iterable;
          Iterator<?> iterator = (iterable = (Iterable)object1).iterator();
          while (iterator.hasNext()) {
            Object object;
            (object = object = iterator.next()).retireForPrivacy$AI_Browser_desktop_app();
          } 
          if (this.host instanceof WebView2HostProcess) {
            ((WebView2HostProcess)this.host).terminateForPrivacy$AI_Browser_desktop_app();
          } else {
            this.host.close();
          } 
          WebView2CommandTransport webView2CommandTransport;
          if (((webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null) != null) {
            ((webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null).close();
          } else {
            (webView2CommandTransport = this.transport instanceof AutoCloseable) ? webView2CommandTransport : null;
          } 
          if (this.ownedScope != null) {
            boolean bool1 = true;
            CoroutineScope coroutineScope = null;
            CoroutineScopeKt.cancel(coroutineScope = this.ownedScope, null);
          } else {
          
          } 
          webView2BrowserEngine$closeForReset$1.L$0 = SpillingKt.nullOutSpilledVariable(object1);
          webView2BrowserEngine$closeForReset$1.label = 1;
          if (TimeoutKt.withTimeoutOrNull(10000L, new WebView2BrowserEngine$closeForReset$3(this, null), (Continuation)webView2BrowserEngine$closeForReset$1) == object2)
            return object2; 
          bool = Intrinsics.areEqual(TimeoutKt.withTimeoutOrNull(10000L, new WebView2BrowserEngine$closeForReset$3(this, null), (Continuation)webView2BrowserEngine$closeForReset$1), Boxing.boxBoolean(true));
        } catch (Exception exception) {
          if (this.ownedScope != null) {
            boolean bool1 = true;
            CoroutineScope coroutineScope = null;
            CoroutineScopeKt.cancel(coroutineScope = this.ownedScope, null);
          } else {
          
          } 
          bool = false;
        } 
        return Boxing.boxBoolean(bool);
      case 1:
        (List)webView2BrowserEngine$closeForReset$1.L$0;
        ResultKt.throwOnFailure(object1);
        bool = Intrinsics.areEqual(object1, Boxing.boxBoolean(true));
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private static final Unit createSession$lambda$2(WebView2BrowserEngine paramWebView2BrowserEngine, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "closedSessionId");
    paramWebView2BrowserEngine.sessions.remove(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit createSession$lambda$3(DesktopBrowserListener paramDesktopBrowserListener, String paramString, Throwable paramThrowable) {
    Intrinsics.checkNotNullParameter(paramThrowable, "failure");
    paramDesktopBrowserListener.onRendererCommandFailure(paramString, paramThrowable);
    return Unit.INSTANCE;
  }
  
  private static final long createSession$lambda$4(WebView2BrowserEngine paramWebView2BrowserEngine) {
    AutoCloseable autoCloseable;
    if (((autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null) != null)
      return ((autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null).getProcessId$AI_Browser_desktop_app(); 
    (autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null;
    return 0L;
  }
  
  private static final Unit adoptPopup$lambda$2(WebView2BrowserEngine paramWebView2BrowserEngine, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "closedSessionId");
    paramWebView2BrowserEngine.sessions.remove(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit adoptPopup$lambda$3(DesktopBrowserListener paramDesktopBrowserListener, String paramString, Throwable paramThrowable) {
    Intrinsics.checkNotNullParameter(paramThrowable, "failure");
    paramDesktopBrowserListener.onRendererCommandFailure(paramString, paramThrowable);
    return Unit.INSTANCE;
  }
  
  private static final long adoptPopup$lambda$4(WebView2BrowserEngine paramWebView2BrowserEngine) {
    AutoCloseable autoCloseable;
    if (((autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null) != null)
      return ((autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null).getProcessId$AI_Browser_desktop_app(); 
    (autoCloseable = paramWebView2BrowserEngine.host instanceof WebView2HostProcess) ? autoCloseable : null;
    return 0L;
  }
  
  @DebugMetadata(f = "AI", l = {39}, nl = {44}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$trackerRulesReady$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$trackerRulesReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$trackerRulesReady$1(Continuation<? super WebView2BrowserEngine$trackerRulesReady$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object1;
      WebView2CommandTransport webView2CommandTransport;
      String str;
      Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          object1 = param1Object = new JsonObjectBuilder();
          str = "update-tracker-rules";
          webView2CommandTransport = WebView2BrowserEngine.this.transport;
          JsonElementBuildersKt.put((JsonObjectBuilder)object1, "rules", DesktopTrackerBlocker.Companion.bundled().rendererRulesJson());
          this.label = 1;
          return (webView2CommandTransport.request(str, null, param1Object.build(), (Continuation<? super JsonObject>)this) == object2) ? object2 : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$trackerRulesReady$1((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {47}, nl = {50}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$failureWorker$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$failureWorker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$failureWorker$1(Continuation<? super WebView2BrowserEngine$failureWorker$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (WebView2BrowserEngine.this.transport.getFailures().collect(new FlowCollector() {
              
              },  (Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$failureWorker$1((Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\b\020\b\032\0020\tH\002¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "installationDirectory", "Ljava/nio/file/Path;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final DesktopBrowserEngine create(DesktopSettings param1DesktopSettings) {
      // Byte code:
      //   0: aload_1
      //   1: ldc 'settings'
      //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
      //   6: aconst_null
      //   7: iconst_1
      //   8: invokestatic SupervisorJob$default$11598906 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableJob;
      //   11: invokestatic getDefault : ()Lkotlinx/coroutines/CoroutineDispatcher;
      //   14: checkcast kotlin/coroutines/CoroutineContext
      //   17: invokeinterface plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
      //   22: invokestatic CoroutineScope : (Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;
      //   25: astore_1
      //   26: new com/aibrowser/desktop/engine/webview2/WebView2HostProcess
      //   29: dup
      //   30: new com/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator
      //   33: dup
      //   34: ldc 'compose.application.resources.dir'
      //   36: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
      //   39: dup
      //   40: ifnull -> 72
      //   43: dup
      //   44: astore_2
      //   45: dup
      //   46: astore_3
      //   47: checkcast java/lang/CharSequence
      //   50: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
      //   53: ifne -> 60
      //   56: iconst_1
      //   57: goto -> 61
      //   60: iconst_0
      //   61: ifeq -> 68
      //   64: aload_2
      //   65: goto -> 74
      //   68: aconst_null
      //   69: goto -> 74
      //   72: pop
      //   73: aconst_null
      //   74: dup
      //   75: astore_2
      //   76: dup
      //   77: ifnull -> 106
      //   80: iconst_0
      //   81: anewarray java/lang/String
      //   84: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      //   87: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
      //   92: invokeinterface normalize : ()Ljava/nio/file/Path;
      //   97: dup
      //   98: ldc 'normalize(...)'
      //   100: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   103: goto -> 222
      //   106: pop
      //   107: ldc 'jpackage.app-path'
      //   109: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
      //   112: dup
      //   113: ifnull -> 145
      //   116: dup
      //   117: astore_3
      //   118: dup
      //   119: astore_2
      //   120: checkcast java/lang/CharSequence
      //   123: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
      //   126: ifne -> 133
      //   129: iconst_1
      //   130: goto -> 134
      //   133: iconst_0
      //   134: ifeq -> 141
      //   137: aload_3
      //   138: goto -> 147
      //   141: aconst_null
      //   142: goto -> 147
      //   145: pop
      //   146: aconst_null
      //   147: dup
      //   148: astore_2
      //   149: dup
      //   150: ifnull -> 193
      //   153: dup
      //   154: astore_2
      //   155: iconst_0
      //   156: anewarray java/lang/String
      //   159: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      //   162: dup
      //   163: ifnull -> 193
      //   166: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
      //   171: dup
      //   172: ifnull -> 193
      //   175: invokeinterface normalize : ()Ljava/nio/file/Path;
      //   180: dup
      //   181: ifnull -> 193
      //   184: invokeinterface getParent : ()Ljava/nio/file/Path;
      //   189: dup
      //   190: ifnonnull -> 222
      //   193: pop
      //   194: ldc 'user.dir'
      //   196: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
      //   199: iconst_0
      //   200: anewarray java/lang/String
      //   203: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      //   206: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
      //   211: invokeinterface normalize : ()Ljava/nio/file/Path;
      //   216: dup
      //   217: ldc 'normalize(...)'
      //   219: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   222: aconst_null
      //   223: aconst_null
      //   224: bipush #6
      //   226: invokespecial <init> : (Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;I)V
      //   229: aconst_null
      //   230: aconst_null
      //   231: aconst_null
      //   232: aconst_null
      //   233: aconst_null
      //   234: lconst_0
      //   235: bipush #126
      //   237: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator;Lcom/aibrowser/desktop/engine/webview2/RendererProcessStarter;Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JI)V
      //   240: astore_2
      //   241: aload_0
      //   242: astore_3
      //   243: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   246: pop
      //   247: aload_3
      //   248: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion
      //   251: pop
      //   252: invokestatic getIO : ()Lkotlinx/coroutines/CoroutineDispatcher;
      //   255: checkcast kotlin/coroutines/CoroutineContext
      //   258: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion$create$1$transport$1
      //   261: dup
      //   262: aload_2
      //   263: aload_1
      //   264: aconst_null
      //   265: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)V
      //   268: checkcast kotlin/jvm/functions/Function2
      //   271: invokestatic runBlockingK : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
      //   274: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport
      //   277: astore_3
      //   278: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine
      //   281: dup
      //   282: aload_2
      //   283: checkcast java/lang/AutoCloseable
      //   286: aload_3
      //   287: checkcast com/aibrowser/desktop/engine/webview2/WebView2CommandTransport
      //   290: aload_1
      //   291: dup
      //   292: invokespecial <init> : (Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;)V
      //   295: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   298: astore_3
      //   299: goto -> 315
      //   302: astore_3
      //   303: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   306: pop
      //   307: aload_3
      //   308: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
      //   311: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   314: astore_3
      //   315: aload_3
      //   316: dup
      //   317: astore_3
      //   318: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
      //   321: dup
      //   322: ifnonnull -> 330
      //   325: pop
      //   326: aload_3
      //   327: goto -> 348
      //   330: astore_3
      //   331: aload_2
      //   332: invokevirtual close : ()V
      //   335: aload_1
      //   336: aconst_null
      //   337: iconst_1
      //   338: istore_1
      //   339: astore_1
      //   340: dup
      //   341: astore_1
      //   342: aconst_null
      //   343: invokestatic cancel : (Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;)V
      //   346: aload_3
      //   347: athrow
      //   348: checkcast com/aibrowser/desktop/engine/DesktopBrowserEngine
      //   351: areturn
      // Exception table:
      //   from	to	target	type
      //   243	299	302	java/lang/Throwable
    }
    
    @DebugMetadata(f = "AI", l = {184}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$Companion$create$1$transport$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class WebView2BrowserEngine$Companion$create$1$transport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebView2PipeTransport>, Object> {
      private int label;
      
      WebView2BrowserEngine$Companion$create$1$transport$1(WebView2HostProcess param2WebView2HostProcess, CoroutineScope param2CoroutineScope, Continuation<? super WebView2BrowserEngine$Companion$create$1$transport$1> param2Continuation) {
        super(2, param2Continuation);
      }
      
      public final Object invokeSuspend(Object param2Object) {
        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
          case 0:
            ResultKt.throwOnFailure(param2Object);
            this.label = 1;
            return (this.$host.start(this.$scope, (Continuation<? super WebView2PipeTransport>)this) == object) ? object : this.$host.start(this.$scope, (Continuation<? super WebView2PipeTransport>)this);
          case 1:
            ResultKt.throwOnFailure(param2Object);
            return param2Object;
        } 
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }
      
      public final Continuation<Unit> create(Object param2Object, Continuation<?> param2Continuation) {
        return (Continuation<Unit>)new WebView2BrowserEngine$Companion$create$1$transport$1(this.$host, this.$scope, (Continuation)param2Continuation);
      }
    }
  }
  
  @DebugMetadata(f = "AI", l = {97}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$adoptPopup$session$3", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserEngine$adoptPopup$session$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$adoptPopup$session$3(Continuation<? super WebView2BrowserEngine$adoptPopup$session$3> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (WebView2BrowserEngine.this.trackerRulesReady.await((Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$adoptPopup$session$3((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {109}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$clearCookies$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$clearCookies$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$clearCookies$2(Continuation<? super WebView2BrowserEngine$clearCookies$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      WebView2CommandTransport webView2CommandTransport;
      String str;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = new JsonObjectBuilder();
          str = "clear-cookies";
          webView2CommandTransport = WebView2BrowserEngine.this.transport;
          this.label = 1;
          return (webView2CommandTransport.request(str, null, param1Object.build(), (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$clearCookies$2((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {130}, nl = {203}, i = {0, 0, 0}, s = {"L$0", "L$2", "L$3"}, n = {"$this$forEach$iv", "element$iv", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$close$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$close$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private Object L$1;
    
    private Object L$2;
    
    private Object L$3;
    
    private int label;
    
    WebView2BrowserEngine$close$2(WebView2BrowserEngine param1WebView2BrowserEngine, Continuation<? super WebView2BrowserEngine$close$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #5
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 234, 0 -> 32, 1 -> 121
      //   32: aload_1
      //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   36: aload_0
      //   37: getfield $snapshot : Ljava/util/List;
      //   40: checkcast java/lang/Iterable
      //   43: dup
      //   44: astore_2
      //   45: invokeinterface iterator : ()Ljava/util/Iterator;
      //   50: astore_3
      //   51: aload_3
      //   52: invokeinterface hasNext : ()Z
      //   57: ifeq -> 157
      //   60: aload_3
      //   61: invokeinterface next : ()Ljava/lang/Object;
      //   66: dup
      //   67: astore_1
      //   68: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
      //   71: dup
      //   72: astore #4
      //   74: aload_0
      //   75: dup
      //   76: aload_2
      //   77: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   80: putfield L$0 : Ljava/lang/Object;
      //   83: aload_0
      //   84: aload_3
      //   85: putfield L$1 : Ljava/lang/Object;
      //   88: aload_0
      //   89: aload_1
      //   90: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   93: putfield L$2 : Ljava/lang/Object;
      //   96: aload_0
      //   97: aload #4
      //   99: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   102: putfield L$3 : Ljava/lang/Object;
      //   105: aload_0
      //   106: iconst_1
      //   107: putfield label : I
      //   110: invokevirtual awaitClosed$72b156b5 : (Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
      //   113: aload #5
      //   115: if_acmpne -> 154
      //   118: aload #5
      //   120: areturn
      //   121: aload_0
      //   122: getfield L$3 : Ljava/lang/Object;
      //   125: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
      //   128: pop
      //   129: aload_0
      //   130: getfield L$2 : Ljava/lang/Object;
      //   133: pop
      //   134: aload_0
      //   135: getfield L$1 : Ljava/lang/Object;
      //   138: checkcast java/util/Iterator
      //   141: astore_3
      //   142: aload_0
      //   143: getfield L$0 : Ljava/lang/Object;
      //   146: checkcast java/lang/Iterable
      //   149: astore_2
      //   150: aload_1
      //   151: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   154: goto -> 51
      //   157: aload_0
      //   158: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   161: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
      //   164: dup
      //   165: astore_1
      //   166: instanceof java/lang/AutoCloseable
      //   169: ifeq -> 179
      //   172: aload_1
      //   173: checkcast java/lang/AutoCloseable
      //   176: goto -> 180
      //   179: aconst_null
      //   180: dup
      //   181: ifnull -> 192
      //   184: invokeinterface close : ()V
      //   189: goto -> 193
      //   192: pop
      //   193: aload_0
      //   194: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   197: invokestatic access$getHost$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Ljava/lang/AutoCloseable;
      //   200: invokeinterface close : ()V
      //   205: aload_0
      //   206: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   209: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
      //   212: dup
      //   213: ifnull -> 229
      //   216: aconst_null
      //   217: iconst_1
      //   218: istore_1
      //   219: astore_1
      //   220: dup
      //   221: astore_1
      //   222: aconst_null
      //   223: invokestatic cancel : (Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;)V
      //   226: goto -> 230
      //   229: pop
      //   230: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   233: areturn
      //   234: new java/lang/IllegalStateException
      //   237: dup
      //   238: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   240: invokespecial <init> : (Ljava/lang/String;)V
      //   243: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$close$2(WebView2BrowserEngine.this, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {140, 146}, nl = {203, 151}, i = {}, s = {}, n = {}, m = "closeForRecovery$AI_Browser_desktop_app", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserEngine$closeForRecovery$1 extends ContinuationImpl {
    int label;
    
    WebView2BrowserEngine$closeForRecovery$1(Continuation<? super WebView2BrowserEngine$closeForRecovery$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserEngine.this.closeForRecovery$AI_Browser_desktop_app((Continuation<? super Unit>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {147, 148, 149}, nl = {148, 149, -1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$closeForRecovery$3", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\004\030\0010\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$closeForRecovery$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$closeForRecovery$3(Continuation<? super WebView2BrowserEngine$closeForRecovery$3> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_2
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 175, 0 -> 40, 1 -> 71, 2 -> 102, 3 -> 164
      //   40: aload_1
      //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   44: aload_0
      //   45: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   48: invokestatic access$getFailureWorker$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Job;
      //   51: aload_0
      //   52: checkcast kotlin/coroutines/Continuation
      //   55: aload_0
      //   56: iconst_1
      //   57: putfield label : I
      //   60: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   65: aload_2
      //   66: if_acmpne -> 75
      //   69: aload_2
      //   70: areturn
      //   71: aload_1
      //   72: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   75: aload_0
      //   76: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   79: invokestatic access$getTrackerRulesReady$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Deferred;
      //   82: aload_0
      //   83: checkcast kotlin/coroutines/Continuation
      //   86: aload_0
      //   87: iconst_2
      //   88: putfield label : I
      //   91: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   96: aload_2
      //   97: if_acmpne -> 106
      //   100: aload_2
      //   101: areturn
      //   102: aload_1
      //   103: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   106: aload_0
      //   107: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   110: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
      //   113: dup
      //   114: ifnull -> 172
      //   117: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
      //   122: dup
      //   123: ifnull -> 172
      //   126: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
      //   129: checkcast kotlin/coroutines/CoroutineContext$Key
      //   132: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
      //   137: checkcast kotlinx/coroutines/Job
      //   140: dup
      //   141: ifnull -> 172
      //   144: aload_0
      //   145: checkcast kotlin/coroutines/Continuation
      //   148: aload_0
      //   149: iconst_3
      //   150: putfield label : I
      //   153: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   158: aload_2
      //   159: if_acmpne -> 168
      //   162: aload_2
      //   163: areturn
      //   164: aload_1
      //   165: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   168: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   171: areturn
      //   172: pop
      //   173: aconst_null
      //   174: areturn
      //   175: new java/lang/IllegalStateException
      //   178: dup
      //   179: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   181: invokespecial <init> : (Ljava/lang/String;)V
      //   184: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$closeForRecovery$3((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {164}, nl = {170}, i = {0}, s = {"L$0"}, n = {"snapshot"}, m = "closeForReset", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserEngine$closeForReset$1 extends ContinuationImpl {
    Object L$0;
    
    int label;
    
    WebView2BrowserEngine$closeForReset$1(Continuation<? super WebView2BrowserEngine$closeForReset$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserEngine.this.closeForReset((Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {165, 166, 167, 168}, nl = {203, 167, 168, 169}, i = {0, 0, 0}, s = {"L$0", "L$2", "L$3"}, n = {"$this$forEach$iv", "element$iv", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$closeForReset$3", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$closeForReset$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private Object L$0;
    
    private Object L$1;
    
    private Object L$2;
    
    private Object L$3;
    
    private int label;
    
    WebView2BrowserEngine$closeForReset$3(WebView2BrowserEngine param1WebView2BrowserEngine, Continuation<? super WebView2BrowserEngine$closeForReset$3> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #5
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 328, 0 -> 44, 1 -> 133, 2 -> 218, 3 -> 251, 4 -> 315
      //   44: aload_1
      //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   48: aload_0
      //   49: getfield $snapshot : Ljava/util/List;
      //   52: checkcast java/lang/Iterable
      //   55: dup
      //   56: astore_2
      //   57: invokeinterface iterator : ()Ljava/util/Iterator;
      //   62: astore_3
      //   63: aload_3
      //   64: invokeinterface hasNext : ()Z
      //   69: ifeq -> 169
      //   72: aload_3
      //   73: invokeinterface next : ()Ljava/lang/Object;
      //   78: dup
      //   79: astore_1
      //   80: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
      //   83: dup
      //   84: astore #4
      //   86: aload_0
      //   87: dup
      //   88: aload_2
      //   89: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   92: putfield L$0 : Ljava/lang/Object;
      //   95: aload_0
      //   96: aload_3
      //   97: putfield L$1 : Ljava/lang/Object;
      //   100: aload_0
      //   101: aload_1
      //   102: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   105: putfield L$2 : Ljava/lang/Object;
      //   108: aload_0
      //   109: aload #4
      //   111: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   114: putfield L$3 : Ljava/lang/Object;
      //   117: aload_0
      //   118: iconst_1
      //   119: putfield label : I
      //   122: invokevirtual awaitClosed$72b156b5 : (Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
      //   125: aload #5
      //   127: if_acmpne -> 166
      //   130: aload #5
      //   132: areturn
      //   133: aload_0
      //   134: getfield L$3 : Ljava/lang/Object;
      //   137: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
      //   140: pop
      //   141: aload_0
      //   142: getfield L$2 : Ljava/lang/Object;
      //   145: pop
      //   146: aload_0
      //   147: getfield L$1 : Ljava/lang/Object;
      //   150: checkcast java/util/Iterator
      //   153: astore_3
      //   154: aload_0
      //   155: getfield L$0 : Ljava/lang/Object;
      //   158: checkcast java/lang/Iterable
      //   161: astore_2
      //   162: aload_1
      //   163: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   166: goto -> 63
      //   169: aload_0
      //   170: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   173: invokestatic access$getFailureWorker$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Job;
      //   176: aload_0
      //   177: checkcast kotlin/coroutines/Continuation
      //   180: aload_0
      //   181: aconst_null
      //   182: putfield L$0 : Ljava/lang/Object;
      //   185: aload_0
      //   186: aconst_null
      //   187: putfield L$1 : Ljava/lang/Object;
      //   190: aload_0
      //   191: aconst_null
      //   192: putfield L$2 : Ljava/lang/Object;
      //   195: aload_0
      //   196: aconst_null
      //   197: putfield L$3 : Ljava/lang/Object;
      //   200: aload_0
      //   201: iconst_2
      //   202: putfield label : I
      //   205: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   210: aload #5
      //   212: if_acmpne -> 222
      //   215: aload #5
      //   217: areturn
      //   218: aload_1
      //   219: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   222: aload_0
      //   223: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   226: invokestatic access$getTrackerRulesReady$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/Deferred;
      //   229: aload_0
      //   230: checkcast kotlin/coroutines/Continuation
      //   233: aload_0
      //   234: iconst_3
      //   235: putfield label : I
      //   238: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   243: aload #5
      //   245: if_acmpne -> 255
      //   248: aload #5
      //   250: areturn
      //   251: aload_1
      //   252: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   255: aload_0
      //   256: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;
      //   259: invokestatic access$getOwnedScope$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine;)Lkotlinx/coroutines/CoroutineScope;
      //   262: dup
      //   263: ifnull -> 322
      //   266: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
      //   271: dup
      //   272: ifnull -> 322
      //   275: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
      //   278: checkcast kotlin/coroutines/CoroutineContext$Key
      //   281: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
      //   286: checkcast kotlinx/coroutines/Job
      //   289: dup
      //   290: ifnull -> 322
      //   293: aload_0
      //   294: checkcast kotlin/coroutines/Continuation
      //   297: aload_0
      //   298: iconst_4
      //   299: putfield label : I
      //   302: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   307: aload #5
      //   309: if_acmpne -> 319
      //   312: aload #5
      //   314: areturn
      //   315: aload_1
      //   316: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   319: goto -> 323
      //   322: pop
      //   323: iconst_1
      //   324: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   327: areturn
      //   328: new java/lang/IllegalStateException
      //   331: dup
      //   332: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   334: invokespecial <init> : (Ljava/lang/String;)V
      //   337: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$closeForReset$3(WebView2BrowserEngine.this, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {70}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$createSession$session$3", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserEngine$createSession$session$3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserEngine$createSession$session$3(Continuation<? super WebView2BrowserEngine$createSession$session$3> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (WebView2BrowserEngine.this.trackerRulesReady.await((Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$createSession$session$3((Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */