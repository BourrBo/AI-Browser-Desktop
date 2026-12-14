package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopAwaitableSession;
import com.aibrowser.desktop.engine.DesktopBrowserListener;
import com.aibrowser.desktop.engine.DesktopBrowserSession;
import com.aibrowser.desktop.engine.DesktopDownloadSession;
import com.aibrowser.desktop.engine.DesktopGameInputSession;
import com.aibrowser.desktop.engine.DesktopPrivacySession;
import com.aibrowser.desktop.engine.DesktopRendererFailure;
import com.aibrowser.desktop.engine.DesktopSensitiveScriptSession;
import com.aibrowser.desktop.engine.DesktopSensitiveTarget;
import com.aibrowser.desktop.engine.DesktopWebAppManifest;
import com.aibrowser.desktop.engine.DesktopWebAppManifestParser;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import com.aibrowser.desktop.model.DesktopSettings;
import java.awt.Component;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\000\n\002\020\003\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\000\n\002\b\006\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\001\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\020\t\n\002\b\006\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\027\n\002\020\b\n\002\b\005\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\020\n\002\030\002\n\002\b\013\n\002\030\002\n\002\b\024\n\002\030\002\n\002\b\n\n\002\030\002\n\000\b\001\030\000 Á\0012\0020\0012\0020\0022\0020\0032\0020\0042\0020\0052\0020\006:\f¼\001½\001¾\001¿\001À\001Á\001B\031\b\002\022\006\020\007\032\0020\b\022\006\020\t\032\0020\n¢\006\004\b\013\020\fJ\b\020'\032\0020\025H\002J\b\020*\032\0020+H\026J\020\020,\032\0020-2\006\020.\032\0020\027H\002J\020\0208\032\0020+2\006\0209\032\0020:H\026J\020\020<\032\0020\0252\006\020=\032\0020+H\026J\r\020>\032\0020\025H\000¢\006\002\b?J\020\020K\032\0020\0252\006\020L\032\0020\016H\026J\b\020M\032\0020\025H\026J\b\020N\032\0020\025H\026J\b\020O\032\0020\025H\026J\b\020P\032\0020\025H\026J\020\020Q\032\0020\0252\006\020R\032\0020+H\026J\b\020S\032\0020\025H\026J\b\020T\032\0020\025H\026J\020\020U\032\0020\0252\006\020V\032\0020+H\026J\b\020W\032\0020\025H\026J\020\020X\032\0020\0252\006\020/\032\00200H\026J \020Y\032\0020\0252\006\020Z\032\0020\0162\006\020[\032\0020+2\006\020\\\032\0020+H\026J\b\020]\032\0020\025H\026J\020\020^\032\0020\0252\006\020_\032\0020`H\026J\b\020a\032\0020\025H\026J$\020b\032\0020\0252\006\020c\032\0020\0312\022\020d\032\016\022\004\022\0020+\022\004\022\0020\0250\024H\026J*\020e\032\0020\0252\006\020c\032\0020\0312\030\020d\032\024\022\n\022\b\022\004\022\0020\0310f\022\004\022\0020\0250\024H\026J\b\020g\032\0020\025H\026J\b\020h\032\0020\025H\026J\034\020i\032\0020\0252\022\020d\032\016\022\004\022\0020\016\022\004\022\0020\0250\024H\026J\"\020j\032\0020\0252\030\020d\032\024\022\n\022\b\022\004\022\0020\0160f\022\004\022\0020\0250\024H\026J\"\020k\032\0020\0252\030\020d\032\024\022\n\022\b\022\004\022\0020l0f\022\004\022\0020\0250\024H\026J\020\020m\032\0020\0252\006\020n\032\0020\016H\026JB\020o\032\0020+2\006\020p\032\0020q2\006\020n\032\0020\0162\006\020r\032\0020\0162\f\020s\032\b\022\004\022\0020\0250t2\f\020u\032\b\022\004\022\0020+0tH@¢\006\002\020vJ\022\020w\032\004\030\0010x2\006\020p\032\0020qH\002J\026\020y\032\0020+2\006\020z\032\0020{H@¢\006\002\020|J\024\020}\032\0020+2\n\020~\032\0060R\0020\000H\002J\034\020\001\032\0020+2\n\020~\032\0060R\0020\000H@¢\006\003\020\001J\031\020\001\032\0020:2\007\020\001\032\0020:H@¢\006\003\020\001J$\020\001\032\0030\0012\006\020z\032\0020{2\007\020\001\032\0020:2\007\020\001\032\0020:H\002J\036\020\001\032\0020+2\n\020~\032\0060R\0020\0002\007\020\001\032\0020:H\002J#\020\001\032\0020+2\007\020\001\032\0020\0162\b\020\001\032\0030\001H@¢\006\003\020\001J\034\020\001\032\0020+2\n\020~\032\0060R\0020\000H@¢\006\003\020\001J\025\020\001\032\0020\0252\n\020~\032\0060R\0020\000H\002J\027\020\001\032\0020\0252\f\020s\032\b\022\004\022\0020\0250tH\002J\022\020\001\032\0020\0252\007\020\001\032\0020)H\002J\025\020\001\032\0020\0252\n\020~\032\0060R\0020\000H\002J \020\001\032\004\030\0010q2\f\020u\032\b\022\004\022\0020+0tH@¢\006\003\020\001J \020\001\032\004\030\0010q2\f\020\001\032\0070\001R\0020\000H@¢\006\003\020\001J \020\001\032\004\030\0010q2\f\020\001\032\0070\001R\0020\000H@¢\006\003\020\001J\037\020\001\032\004\030\0010:*\0030\0012\007\020\001\032\0020\016H\002¢\006\003\020\001J\022\020\001\032\0020\0252\007\020\001\032\0020\016H\026J\t\020\001\032\0020\025H\026J\020\020 \001\032\0020\025H@¢\006\003\020¡\001J\030\020¢\001\032\0020\0252\007\020.\032\0030£\001H\000¢\006\003\b¤\001J\036\020¥\001\032\0020\0252\007\020\001\032\0020\0162\n\b\002\020\001\032\0030\001H\002JW\020¦\001\032\0020\025\"\005\b\000\020§\0012\007\020\001\032\0020\0162\031\020d\032\025\022\013\022\t\022\005\022\003H§\0010f\022\004\022\0020\0250\0242\n\b\002\020\001\032\0030\0012\025\020¨\001\032\020\022\005\022\0030\001\022\005\022\003H§\0010\024H\002J=\020©\001\032\0020\0252\007\020\001\032\0020\0162\007\020ª\001\032\0020\0162\006\020c\032\0020\0312\030\020d\032\024\022\n\022\b\022\004\022\0020\0310f\022\004\022\0020\0250\024H\002J*\020«\001\032\0020\0312\007\020\001\032\0020\0162\007\020ª\001\032\0020\0162\006\020c\032\0020\031H@¢\006\003\020¬\001J\022\020­\001\032\0020\0162\007\020®\001\032\0020\031H\002J?\020¯\001\032\0020+2\007\020°\001\032\0020\0162\007\020±\001\032\0020:2\007\020²\001\032\0020:2\007\020³\001\032\0020\0162\007\020´\001\032\0020\0162\007\020µ\001\032\0020\016H\002J\023\020¶\001\032\0020\0252\b\020·\001\032\0030¸\001H\002J\023\020¹\001\032\0020+2\b\020º\001\032\0030\001H\002J\027\020»\001\032\0020\016*\0030\0012\007\020\001\032\0020\016H\002R\016\020\r\032\0020\016X\004¢\006\002\n\000R\016\020\017\032\0020\020X\004¢\006\002\n\000R\016\020\021\032\0020\022X\004¢\006\002\n\000R\032\020\023\032\016\022\004\022\0020\016\022\004\022\0020\0250\024X\004¢\006\002\n\000R\032\020\026\032\016\022\004\022\0020\027\022\004\022\0020\0250\024X\004¢\006\002\n\000R\026\020\030\032\n \032*\004\030\0010\0310\031X\004¢\006\002\n\000R\016\020\033\032\0020\034X\004¢\006\002\n\000R\016\020\035\032\0020\036X\004¢\006\002\n\000R*\020\037\032\036\022\032\022\030\b\001\022\n\022\b\022\004\022\0020\0250!\022\006\022\004\030\0010\"0\0240 X\004¢\006\002\n\000R\016\020#\032\0020\"X\004¢\006\002\n\000R\016\020$\032\0020\034X\004¢\006\002\n\000R\016\020%\032\0020\036X\004¢\006\002\n\000R\016\020&\032\0020\034X\004¢\006\002\n\000R\020\020(\032\004\030\0010)X\016¢\006\002\n\000R\016\020/\032\00200X\016¢\006\002\n\000R\016\0201\032\00202X\004¢\006\002\n\000R\016\0203\032\00204X\004¢\006\002\n\000R\024\0205\032\0020+8VX\004¢\006\006\032\004\b6\0207R\016\020;\032\0020+X\016¢\006\002\n\000R\016\020@\032\0020AX\004¢\006\002\n\000R\024\020B\032\0020CX\004¢\006\b\n\000\022\004\bD\020ER\016\020F\032\0020CX\004¢\006\002\n\000R\024\020G\032\0020HX\004¢\006\b\n\000\032\004\bI\020JÊ\001\016\bÃ\001\022\t\bÄ\001\022\004\b\003\020\000¨\006Â\001"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "Lcom/aibrowser/desktop/engine/DesktopAwaitableSession;", "Lcom/aibrowser/desktop/engine/DesktopGameInputSession;", "Lcom/aibrowser/desktop/engine/DesktopSensitiveScriptSession;", "Lcom/aibrowser/desktop/engine/DesktopPrivacySession;", "Lcom/aibrowser/desktop/engine/DesktopDownloadSession;", "configuration", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;", "dependencies", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;)V", "sessionId", "", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "onClosed", "Lkotlin/Function1;", "", "onCommandFailure", "", "artifactRoot", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "generation", "Ljava/util/concurrent/atomic/AtomicLong;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "operations", "Lkotlinx/coroutines/channels/Channel;", "Lkotlin/coroutines/Continuation;", "", "sensitiveLock", "sensitiveTarget", "sensitiveRevocationFailed", "promptTargetRevision", "invalidatePromptTarget", "sensitiveHandoff", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "invalidateSensitiveScript", "", "latchOperationalRevocationFailure", "", "failure", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "surfacePeer", "Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;", "privacy", "Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;", "retiredForPrivacy", "getRetiredForPrivacy", "()Z", "ownsForeground", "hwnd", "", "privacyRetired", "setPrivacyShielded", "shielded", "retireForPrivacy", "retireForPrivacy$AI_Browser_desktop_app", "mapper", "Lcom/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper;", "commandWorker", "Lkotlinx/coroutines/Job;", "getCommandWorker$annotations", "()V", "eventWorker", "component", "Ljava/awt/Component;", "getComponent", "()Ljava/awt/Component;", "load", "url", "goBack", "goForward", "reload", "stop", "setGameMode", "enabled", "exitPointerLock", "exitFullscreen", "setVisible", "visible", "requestFocus", "updateSettings", "find", "query", "forward", "findNext", "stopFinding", "setZoomPercent", "percent", "", "print", "printToPdf", "destination", "completion", "captureMhtml", "Lkotlin/Result;", "openDeveloperTools", "viewSource", "requestPageText", "requestPageTextResult", "discoverWebAppManifest", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "executeScript", "script", "executeSensitiveScript", "target", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;", "origin", "onCancellation", "Lkotlin/Function0;", "isCurrent", "(Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "admittedPromptTarget", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "executeAdmittedSensitiveScript", "request", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueSensitiveScript", "operation", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;", "performSensitiveScript", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSensitiveEpoch", "documentGeneration", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sensitiveScriptPayload", "Lkotlinx/serialization/json/JsonObject;", "nativeEpoch", "publishSensitiveHandoff", "requestAccepted", "type", "payload", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSensitiveScript", "cancelSensitiveOperation", "revokeSensitiveAccess", "revokeFailedSensitiveHandoff", "handoff", "clearSensitiveHandoff", "captureSensitiveTarget", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureAdmittedSensitiveTarget", "admission", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestSensitiveTarget", "positiveIdentity", "name", "(Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;", "cancelDownload", "nativeId", "close", "awaitClosed", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "notifyFailure", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "notifyFailure$AI_Browser_desktop_app", "enqueue", "enqueueResult", "T", "transform", "enqueueArtifact", "extension", "transferArtifact", "(Ljava/lang/String;Ljava/lang/String;Ljava/nio/file/Path;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sha256", "path", "isValidPageTextResponse", "responseSessionId", "responseGeneration", "requestedGeneration", "sourceUrl", "title", "text", "enqueueSurfaceCommand", "command", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "reportAttachmentRejection", "response", "string", "PromptTarget", "SensitiveHandoff", "SensitiveScriptRequest", "SensitiveScriptOperation", "SensitiveTargetAdmission", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2BrowserSession implements DesktopAwaitableSession, DesktopBrowserSession, DesktopDownloadSession, DesktopGameInputSession, DesktopPrivacySession, DesktopSensitiveScriptSession {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String sessionId;
  
  private final DesktopBrowserListener listener;
  
  private final WebView2CommandTransport transport;
  
  private final Function1<String, Unit> onClosed;
  
  private final Function1<Throwable, Unit> onCommandFailure;
  
  private final Path artifactRoot;
  
  private final AtomicLong generation;
  
  private final AtomicBoolean closed;
  
  private final Channel<Function1<Continuation<? super Unit>, Object>> operations;
  
  private final Object sensitiveLock;
  
  private final AtomicLong sensitiveTarget;
  
  private final AtomicBoolean sensitiveRevocationFailed;
  
  private final AtomicLong promptTargetRevision;
  
  private SensitiveHandoff sensitiveHandoff;
  
  private DesktopSettings settings;
  
  private final WebView2SurfacePeer surfacePeer;
  
  private final WebView2PrivacySurface privacy;
  
  private volatile boolean privacyRetired;
  
  private final WebView2CapabilityMapper mapper;
  
  private final Job commandWorker;
  
  private final Job eventWorker;
  
  private final Component component;
  
  private static final Regex OPAQUE_DOWNLOAD_ID = new Regex("[A-Za-z0-9_-]{1,128}");
  
  private static final Regex ARTIFACT_TOKEN = new Regex("[A-Za-z0-9_-]{32,128}");
  
  private static final Regex SHA256 = new Regex("[0-9a-f]{64}");
  
  private WebView2BrowserSession(WebView2SessionConfiguration paramWebView2SessionConfiguration, WebView2SessionDependencies paramWebView2SessionDependencies) {
    this.sessionId = paramWebView2SessionConfiguration.getSessionId();
    this.listener = paramWebView2SessionDependencies.getListener();
    this.transport = paramWebView2SessionDependencies.getTransport();
    this.onClosed = paramWebView2SessionDependencies.getOnClosed();
    this.onCommandFailure = paramWebView2SessionDependencies.getOnCommandFailure();
    this.artifactRoot = paramWebView2SessionDependencies.getArtifactRoot().toAbsolutePath().normalize();
    this.generation = new AtomicLong(1L);
    this.closed = new AtomicBoolean();
    this.operations = ChannelKt.Channel$default$46bdd92(2147483647, null, null, 6);
    this.sensitiveLock = new Object();
    this.sensitiveTarget = new AtomicLong();
    this.sensitiveRevocationFailed = new AtomicBoolean();
    this.promptTargetRevision = new AtomicLong(1L);
    this.settings = paramWebView2SessionConfiguration.getSettings();
    this.surfacePeer = new WebView2SurfacePeer(this.sessionId, new WebView2BrowserSession$surfacePeer$1(this), null, null, null, null, 60);
    this.privacy = new WebView2PrivacySurface(paramWebView2SessionDependencies.getPrivacyNative(), paramWebView2SessionDependencies.getHelperPid(), this::privacy$lambda$0, paramWebView2SessionDependencies.getRetireForPrivacy());
    this.mapper = new WebView2CapabilityMapper(this.sessionId, new WebView2BrowserSession$mapper$1(this.generation), this.listener);
    this.commandWorker = BuildersKt.launch$default(paramWebView2SessionDependencies.getScope(), null, null, new WebView2BrowserSession$commandWorker$1(this, null), 3, null);
    this.eventWorker = BuildersKt.launch$default(paramWebView2SessionDependencies.getScope(), null, null, new WebView2BrowserSession$eventWorker$1(null), 3, null);
    String str;
    if ((str = paramWebView2SessionConfiguration.getPopupToken()) == null) {
      enqueue("create-session", Companion.access$createPayload(Companion, Companion.requireWebUrl(paramWebView2SessionConfiguration.getInitialUrl()), paramWebView2SessionConfiguration.getPrivate(), paramWebView2SessionConfiguration.getSettings(), this.generation.get()));
    } else {
      JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
      JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
      String str1 = "adopt-popup";
      WebView2BrowserSession webView2BrowserSession = this;
      JsonElementBuildersKt.put(jsonObjectBuilder2, "token", str);
      JsonElementBuildersKt.put(jsonObjectBuilder2, "profileMode", WebView2ProfilePolicy.wireMode(paramWebView2SessionConfiguration.getPrivate()));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "generation", Long.valueOf(this.generation.get()));
      Json json = (Json)Json.Default;
      DesktopSettings desktopSettings = paramWebView2SessionConfiguration.getSettings();
      json.getSerializersModule();
      JsonElementBuildersKt.put(jsonObjectBuilder2, "settings", json.encodeToString((SerializationStrategy)DesktopSettings.Companion.serializer(), desktopSettings));
      webView2BrowserSession.enqueue(str1, jsonObjectBuilder1.build());
    } 
    this.component = this.surfacePeer.getCanvas();
  }
  
  private final void invalidatePromptTarget() {
    this.promptTargetRevision.updateAndGet(WebView2BrowserSession::invalidatePromptTarget$lambda$0);
  }
  
  public final boolean invalidateSensitiveScript() {
    synchronized (this.sensitiveLock) {
      this.sensitiveTarget.incrementAndGet();
      SensitiveHandoff sensitiveHandoff;
      (sensitiveHandoff = null = this.sensitiveHandoff).requestInvalidation();
      null = (this.sensitiveHandoff != null) ? (SensitiveHandoff)null : null;
    } 
    null = (SensitiveHandoff)null;
    WebView2BrowserSession webView2BrowserSession = this;
    try {
      null.invalidate();
      null = Result.constructor-impl((null != null) ? Unit.INSTANCE : null);
    } catch (Throwable throwable1) {
      null = Result.constructor-impl(ResultKt.createFailure(throwable1));
    } 
    Throwable throwable;
    if ((throwable = Result.exceptionOrNull-impl(null)) != null) {
      null = throwable = Result.exceptionOrNull-impl(null);
      latchOperationalRevocationFailure((Throwable)null);
      throw new KotlinNothingValueException();
    } 
    throwable = Result.exceptionOrNull-impl(null);
    synchronized (this.sensitiveLock) {
      if (null != null && this.sensitiveHandoff == null)
        this.sensitiveHandoff = null; 
    } 
    return (SYNTHETIC_LOCAL_VARIABLE_1 != null);
  }
  
  private final Void latchOperationalRevocationFailure(Throwable paramThrowable) {
    Object object;
    if (((paramThrowable instanceof Exception) ? paramThrowable : null) == null) {
      (paramThrowable instanceof Exception) ? paramThrowable : null;
      throw paramThrowable;
    } 
    this.sensitiveRevocationFailed.set(true);
    throw object;
  }
  
  public final boolean getRetiredForPrivacy() {
    return this.privacyRetired;
  }
  
  public final boolean ownsForeground(long paramLong) {
    return (!this.closed.get() && this.privacy.ownsForeground(paramLong));
  }
  
  public final void setPrivacyShielded(boolean paramBoolean) {
    if (this.closed.get())
      return; 
    this.surfacePeer.setPrivacyShielded(paramBoolean);
    this.privacy.shield(paramBoolean);
  }
  
  public final void retireForPrivacy$AI_Browser_desktop_app() {
    this.privacyRetired = true;
    if (!this.closed.compareAndSet(false, true))
      return; 
    this.surfacePeer.close();
    Job.cancel$default(this.commandWorker, null, 1, null);
    Job.cancel$default(this.eventWorker, null, 1, null);
    ReceiveChannel.cancel$default((ReceiveChannel)this.operations, null, 1, null);
    this.onClosed.invoke(this.sessionId);
  }
  
  public final Component getComponent() {
    return this.component;
  }
  
  public final void load(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "url");
    invalidatePromptTarget();
    invalidateSensitiveScript();
    long l = this.generation.incrementAndGet();
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "navigate";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "url", Companion.requireWebUrl(paramString));
    JsonElementBuildersKt.put(jsonObjectBuilder2, "generation", Long.valueOf(l));
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void goBack() {
    invalidatePromptTarget();
    invalidateSensitiveScript();
    enqueue$default$33a6cfbd(this, "go-back", null, 2);
  }
  
  public final void goForward() {
    invalidatePromptTarget();
    invalidateSensitiveScript();
    enqueue$default$33a6cfbd(this, "go-forward", null, 2);
  }
  
  public final void reload() {
    invalidatePromptTarget();
    invalidateSensitiveScript();
    enqueue$default$33a6cfbd(this, "reload", null, 2);
  }
  
  public final void stop() {
    enqueue$default$33a6cfbd(this, "stop", null, 2);
  }
  
  public final void setGameMode(boolean paramBoolean) {
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "set-game-mode";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "enabled", Boolean.valueOf(paramBoolean));
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void exitPointerLock() {
    enqueue$default$33a6cfbd(this, "exit-pointer-lock", null, 2);
  }
  
  public final void exitFullscreen() {
    enqueue$default$33a6cfbd(this, "exit-fullscreen", null, 2);
  }
  
  public final void setVisible(boolean paramBoolean) {
    if (!paramBoolean)
      invalidateSensitiveScript(); 
    this.surfacePeer.setVisible(paramBoolean);
  }
  
  public final void requestFocus() {
    if (this.privacy.getPermitsAttachment())
      this.surfacePeer.requestFocus(); 
  }
  
  public final void updateSettings(DesktopSettings paramDesktopSettings) {
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    this.settings = paramDesktopSettings;
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "update-settings";
    WebView2BrowserSession webView2BrowserSession = this;
    Json json = (Json)Json.Default;
    paramDesktopSettings = paramDesktopSettings;
    json.getSerializersModule();
    JsonElementBuildersKt.put(jsonObjectBuilder2, "settings", json.encodeToString((SerializationStrategy)DesktopSettings.Companion.serializer(), paramDesktopSettings));
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void find(String paramString, boolean paramBoolean1, boolean paramBoolean2) {
    Intrinsics.checkNotNullParameter(paramString, "query");
    if (!((paramString.length() <= 4096) ? 1 : 0)) {
      String str1 = "Find query is too long.";
      throw new IllegalArgumentException(str1.toString());
    } 
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "find";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "query", paramString);
    JsonElementBuildersKt.put(jsonObjectBuilder2, "forward", Boolean.valueOf(paramBoolean1));
    JsonElementBuildersKt.put(jsonObjectBuilder2, "findNext", Boolean.valueOf(paramBoolean2));
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void stopFinding() {
    enqueue$default$33a6cfbd(this, "stop-find", null, 2);
  }
  
  public final void setZoomPercent(int paramInt) {
    if (!((25 <= paramInt) ? ((paramInt < 501) ? 1 : 0) : 0)) {
      String str1 = "Zoom is outside the supported range.";
      throw new IllegalArgumentException(str1.toString());
    } 
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "set-zoom";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "percent", Integer.valueOf(paramInt));
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void print() {
    enqueue$default$33a6cfbd(this, "print", null, 2);
  }
  
  public final void printToPdf(Path paramPath, Function1<? super Boolean, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramPath, "destination");
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    enqueueArtifact("print-to-pdf", ".pdf", paramPath, paramFunction1::printToPdf$lambda$0);
  }
  
  public final void captureMhtml(Path paramPath, Function1<? super Result<? extends Path>, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramPath, "destination");
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    enqueueArtifact("capture-mhtml", ".mhtml", paramPath, paramFunction1);
  }
  
  public final void openDeveloperTools() {
    enqueue$default$33a6cfbd(this, "open-devtools", null, 2);
  }
  
  public final void viewSource() {
    enqueue$default$33a6cfbd(this, "view-source", null, 2);
  }
  
  public final void requestPageText(Function1<? super String, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    requestPageTextResult(paramFunction1::requestPageText$lambda$0);
  }
  
  public final void requestPageTextResult(Function1<? super Result<String>, Unit> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'completion'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getfield generation : Ljava/util/concurrent/atomic/AtomicLong;
    //   10: invokevirtual get : ()J
    //   13: lstore_2
    //   14: aload_0
    //   15: ldc 'page-text'
    //   17: aload_1
    //   18: new kotlinx/serialization/json/JsonObjectBuilder
    //   21: dup
    //   22: invokespecial <init> : ()V
    //   25: dup
    //   26: astore_1
    //   27: astore #4
    //   29: astore #7
    //   31: astore #6
    //   33: astore #5
    //   35: aload #4
    //   37: ldc 'generation'
    //   39: lload_2
    //   40: invokestatic valueOf : (J)Ljava/lang/Long;
    //   43: checkcast java/lang/Number
    //   46: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   49: pop
    //   50: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   53: pop
    //   54: aload #5
    //   56: aload #6
    //   58: aload #7
    //   60: aload_1
    //   61: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   64: aload_0
    //   65: lload_2
    //   66: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;J)Lkotlin/jvm/functions/Function1;
    //   71: invokespecial enqueueResult : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlinx/serialization/json/JsonObject;Lkotlin/jvm/functions/Function1;)V
    //   74: return
  }
  
  public final void discoverWebAppManifest(Function1<? super Result<DesktopWebAppManifest>, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    byte b = 4;
    Function1<? super JsonObject, ? extends DesktopWebAppManifest> function11 = this::discoverWebAppManifest$lambda$0;
    JsonObjectBuilder jsonObjectBuilder = null;
    Function1<? super Result<DesktopWebAppManifest>, Unit> function1 = paramFunction1;
    String str = "discover-manifest";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonObject jsonObject = (jsonObjectBuilder = new JsonObjectBuilder()).build();
    webView2BrowserSession.enqueueResult(str, function1, jsonObject, function11);
  }
  
  public final Object executeSensitiveScript(DesktopSensitiveTarget paramDesktopSensitiveTarget, String paramString1, String paramString2, Function0<Unit> paramFunction0, Function0<Boolean> paramFunction01, Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload #6
    //   2: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$executeSensitiveScript$1
    //   5: ifeq -> 40
    //   8: aload #6
    //   10: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$executeSensitiveScript$1
    //   13: dup
    //   14: astore #8
    //   16: getfield label : I
    //   19: ldc -2147483648
    //   21: iand
    //   22: ifeq -> 40
    //   25: aload #8
    //   27: dup
    //   28: getfield label : I
    //   31: ldc -2147483648
    //   33: isub
    //   34: putfield label : I
    //   37: goto -> 52
    //   40: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$executeSensitiveScript$1
    //   43: dup
    //   44: aload_0
    //   45: aload #6
    //   47: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   50: astore #8
    //   52: aload #8
    //   54: getfield result : Ljava/lang/Object;
    //   57: astore #6
    //   59: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   62: astore #9
    //   64: aload #8
    //   66: getfield label : I
    //   69: tableswitch default -> 536, 0 -> 92, 1 -> 451
    //   92: aload #6
    //   94: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   97: aload_2
    //   98: checkcast java/lang/CharSequence
    //   101: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   104: ifne -> 111
    //   107: iconst_1
    //   108: goto -> 112
    //   111: iconst_0
    //   112: ifeq -> 128
    //   115: aload_2
    //   116: invokevirtual length : ()I
    //   119: ldc 1048576
    //   121: if_icmpgt -> 128
    //   124: iconst_1
    //   125: goto -> 129
    //   128: iconst_0
    //   129: ifne -> 147
    //   132: ldc 'Application script is invalid.'
    //   134: astore_1
    //   135: new java/lang/IllegalArgumentException
    //   138: dup
    //   139: aload_1
    //   140: invokevirtual toString : ()Ljava/lang/String;
    //   143: invokespecial <init> : (Ljava/lang/String;)V
    //   146: athrow
    //   147: aload_0
    //   148: aload_1
    //   149: astore #7
    //   151: astore #6
    //   153: aload #7
    //   155: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget
    //   158: ifeq -> 169
    //   161: aload #7
    //   163: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget
    //   166: goto -> 170
    //   169: aconst_null
    //   170: dup
    //   171: astore #10
    //   173: dup
    //   174: ifnull -> 218
    //   177: dup
    //   178: astore #7
    //   180: dup
    //   181: astore #11
    //   183: invokevirtual getOwner : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   186: aload #6
    //   188: if_acmpne -> 205
    //   191: aload #11
    //   193: invokevirtual getRevision : ()J
    //   196: lconst_0
    //   197: lcmp
    //   198: ifle -> 205
    //   201: iconst_1
    //   202: goto -> 206
    //   205: iconst_0
    //   206: ifeq -> 214
    //   209: aload #7
    //   211: goto -> 220
    //   214: aconst_null
    //   215: goto -> 220
    //   218: pop
    //   219: aconst_null
    //   220: dup
    //   221: astore #6
    //   223: dup
    //   224: ifnull -> 530
    //   227: astore #7
    //   229: aload_0
    //   230: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest
    //   233: dup
    //   234: aload #7
    //   236: aload_2
    //   237: aload_3
    //   238: aload #4
    //   240: aload #5
    //   242: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    //   245: aload #8
    //   247: dup
    //   248: aload_1
    //   249: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   252: putfield L$0 : Ljava/lang/Object;
    //   255: aload #8
    //   257: aload_2
    //   258: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   261: putfield L$1 : Ljava/lang/Object;
    //   264: aload #8
    //   266: aload_3
    //   267: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   270: putfield L$2 : Ljava/lang/Object;
    //   273: aload #8
    //   275: aload #4
    //   277: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   280: putfield L$3 : Ljava/lang/Object;
    //   283: aload #8
    //   285: aload #5
    //   287: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   290: putfield L$4 : Ljava/lang/Object;
    //   293: aload #8
    //   295: aload #6
    //   297: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   300: putfield L$5 : Ljava/lang/Object;
    //   303: aload #8
    //   305: aload #7
    //   307: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   310: putfield L$6 : Ljava/lang/Object;
    //   313: aload #8
    //   315: iconst_1
    //   316: putfield label : I
    //   319: astore #10
    //   321: astore #7
    //   323: astore #6
    //   325: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation
    //   328: dup
    //   329: aload #6
    //   331: aload #7
    //   333: aload #10
    //   335: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   340: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
    //   343: checkcast kotlin/coroutines/CoroutineContext$Key
    //   346: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    //   351: checkcast kotlinx/coroutines/Job
    //   354: aload #6
    //   356: getfield privacy : Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   359: invokevirtual getEpoch : ()J
    //   362: aload #7
    //   364: invokevirtual getPrompt : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;
    //   367: invokevirtual getGeneration : ()J
    //   370: aload #6
    //   372: getfield sensitiveTarget : Ljava/util/concurrent/atomic/AtomicLong;
    //   375: invokevirtual get : ()J
    //   378: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;Lkotlinx/coroutines/Job;JJJ)V
    //   381: dup
    //   382: astore #7
    //   384: invokevirtual current : ()Z
    //   387: ifeq -> 423
    //   390: aload #6
    //   392: aload #7
    //   394: astore_1
    //   395: dup
    //   396: astore #11
    //   398: getfield operations : Lkotlinx/coroutines/channels/Channel;
    //   401: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$enqueueSensitiveScript$1
    //   404: dup
    //   405: aload #11
    //   407: aload_1
    //   408: aconst_null
    //   409: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;Lkotlin/coroutines/Continuation;)V
    //   412: invokeinterface trySend-JP2dKIU : (Ljava/lang/Object;)Ljava/lang/Object;
    //   417: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   420: ifne -> 427
    //   423: iconst_0
    //   424: goto -> 439
    //   427: aload #6
    //   429: aload #7
    //   431: aload #10
    //   433: invokespecial awaitSensitiveScript : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   436: goto -> 442
    //   439: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   442: dup
    //   443: aload #9
    //   445: if_acmpne -> 521
    //   448: aload #9
    //   450: areturn
    //   451: aload #8
    //   453: getfield L$6 : Ljava/lang/Object;
    //   456: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget
    //   459: pop
    //   460: aload #8
    //   462: getfield L$5 : Ljava/lang/Object;
    //   465: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget
    //   468: pop
    //   469: aload #8
    //   471: getfield L$4 : Ljava/lang/Object;
    //   474: checkcast kotlin/jvm/functions/Function0
    //   477: pop
    //   478: aload #8
    //   480: getfield L$3 : Ljava/lang/Object;
    //   483: checkcast kotlin/jvm/functions/Function0
    //   486: pop
    //   487: aload #8
    //   489: getfield L$2 : Ljava/lang/Object;
    //   492: checkcast java/lang/String
    //   495: pop
    //   496: aload #8
    //   498: getfield L$1 : Ljava/lang/Object;
    //   501: checkcast java/lang/String
    //   504: pop
    //   505: aload #8
    //   507: getfield L$0 : Ljava/lang/Object;
    //   510: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   513: pop
    //   514: aload #6
    //   516: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   519: aload #6
    //   521: checkcast java/lang/Boolean
    //   524: invokevirtual booleanValue : ()Z
    //   527: goto -> 532
    //   530: pop
    //   531: iconst_0
    //   532: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   535: areturn
    //   536: new java/lang/IllegalStateException
    //   539: dup
    //   540: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   542: invokespecial <init> : (Ljava/lang/String;)V
    //   545: athrow
  }
  
  private final Object performSensitiveScript(SensitiveScriptOperation paramSensitiveScriptOperation, Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$performSensitiveScript$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$performSensitiveScript$1
    //   11: dup
    //   12: astore #5
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #5
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$performSensitiveScript$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   47: astore #5
    //   49: aload #5
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_2
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #6
    //   60: aload #5
    //   62: getfield label : I
    //   65: tableswitch default -> 389, 0 -> 92, 1 -> 138, 2 -> 355
    //   92: aload_2
    //   93: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   96: aload_1
    //   97: invokevirtual current : ()Z
    //   100: ifne -> 108
    //   103: iconst_0
    //   104: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   107: areturn
    //   108: aload_0
    //   109: aload_1
    //   110: invokevirtual getDocumentGeneration : ()J
    //   113: aload #5
    //   115: dup
    //   116: aload_1
    //   117: putfield L$0 : Ljava/lang/Object;
    //   120: aload #5
    //   122: iconst_1
    //   123: putfield label : I
    //   126: invokespecial requestSensitiveEpoch : (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   129: dup
    //   130: aload #6
    //   132: if_acmpne -> 152
    //   135: aload #6
    //   137: areturn
    //   138: aload #5
    //   140: getfield L$0 : Ljava/lang/Object;
    //   143: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation
    //   146: astore_1
    //   147: aload_2
    //   148: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   151: aload_2
    //   152: checkcast java/lang/Number
    //   155: invokevirtual longValue : ()J
    //   158: lstore_3
    //   159: aload_1
    //   160: invokevirtual getRequest : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;
    //   163: lload_3
    //   164: aload_1
    //   165: invokevirtual getDocumentGeneration : ()J
    //   168: lstore #12
    //   170: lstore #10
    //   172: astore_2
    //   173: new kotlinx/serialization/json/JsonObjectBuilder
    //   176: dup
    //   177: invokespecial <init> : ()V
    //   180: dup
    //   181: astore #7
    //   183: dup
    //   184: astore #8
    //   186: ldc 'nativeSessionId'
    //   188: aload_2
    //   189: invokevirtual getPrompt : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;
    //   192: invokevirtual getNativeSessionId : ()J
    //   195: invokestatic valueOf : (J)Ljava/lang/Long;
    //   198: checkcast java/lang/Number
    //   201: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   204: pop
    //   205: aload #8
    //   207: ldc 'documentId'
    //   209: aload_2
    //   210: invokevirtual getPrompt : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;
    //   213: invokevirtual getDocumentId : ()J
    //   216: invokestatic valueOf : (J)Ljava/lang/Long;
    //   219: checkcast java/lang/Number
    //   222: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   225: pop
    //   226: aload #8
    //   228: ldc 'privacyEpoch'
    //   230: lload #10
    //   232: invokestatic valueOf : (J)Ljava/lang/Long;
    //   235: checkcast java/lang/Number
    //   238: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   241: pop
    //   242: aload #8
    //   244: ldc 'generation'
    //   246: lload #12
    //   248: invokestatic valueOf : (J)Ljava/lang/Long;
    //   251: checkcast java/lang/Number
    //   254: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   257: pop
    //   258: aload #8
    //   260: ldc 'origin'
    //   262: aload_2
    //   263: invokevirtual getOrigin : ()Ljava/lang/String;
    //   266: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   269: pop
    //   270: aload #8
    //   272: ldc 'script'
    //   274: aload_2
    //   275: invokevirtual getScript : ()Ljava/lang/String;
    //   278: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   281: pop
    //   282: aload #7
    //   284: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   287: astore_2
    //   288: aload_1
    //   289: invokevirtual current : ()Z
    //   292: ifeq -> 304
    //   295: aload_0
    //   296: aload_1
    //   297: lload_3
    //   298: invokespecial publishSensitiveHandoff : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;J)Z
    //   301: ifne -> 308
    //   304: iconst_0
    //   305: goto -> 385
    //   308: aload_0
    //   309: ldc 'execute-sensitive-script'
    //   311: aload_2
    //   312: aload #5
    //   314: dup
    //   315: aload_1
    //   316: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   319: putfield L$0 : Ljava/lang/Object;
    //   322: aload #5
    //   324: aload_2
    //   325: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   328: putfield L$1 : Ljava/lang/Object;
    //   331: aload #5
    //   333: lload_3
    //   334: putfield J$0 : J
    //   337: aload #5
    //   339: iconst_2
    //   340: putfield label : I
    //   343: invokespecial requestAccepted : (Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   346: dup
    //   347: aload #6
    //   349: if_acmpne -> 384
    //   352: aload #6
    //   354: areturn
    //   355: aload #5
    //   357: getfield J$0 : J
    //   360: pop2
    //   361: aload #5
    //   363: getfield L$1 : Ljava/lang/Object;
    //   366: checkcast kotlinx/serialization/json/JsonObject
    //   369: pop
    //   370: aload #5
    //   372: getfield L$0 : Ljava/lang/Object;
    //   375: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation
    //   378: pop
    //   379: aload_2
    //   380: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   383: aload_2
    //   384: areturn
    //   385: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   388: areturn
    //   389: new java/lang/IllegalStateException
    //   392: dup
    //   393: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   395: invokespecial <init> : (Ljava/lang/String;)V
    //   398: athrow
  }
  
  private final Object requestSensitiveEpoch(long paramLong, Continuation<? super Long> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveEpoch$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveEpoch$1
    //   11: dup
    //   12: astore #8
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #8
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveEpoch$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   47: astore #8
    //   49: aload #8
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #9
    //   60: aload #8
    //   62: getfield label : I
    //   65: tableswitch default -> 243, 0 -> 88, 1 -> 175
    //   88: aload_3
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: aload_0
    //   93: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   96: ldc 'sensitive-script-epoch'
    //   98: aload_0
    //   99: getfield sessionId : Ljava/lang/String;
    //   102: new kotlinx/serialization/json/JsonObjectBuilder
    //   105: dup
    //   106: invokespecial <init> : ()V
    //   109: dup
    //   110: astore_3
    //   111: astore #4
    //   113: astore #7
    //   115: astore #6
    //   117: astore #5
    //   119: aload #4
    //   121: ldc 'generation'
    //   123: lload_1
    //   124: invokestatic boxLong : (J)Ljava/lang/Long;
    //   127: checkcast java/lang/Number
    //   130: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   133: pop
    //   134: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   137: pop
    //   138: aload #5
    //   140: aload #6
    //   142: aload #7
    //   144: aload_3
    //   145: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   148: aload #8
    //   150: dup
    //   151: lload_1
    //   152: putfield J$0 : J
    //   155: aload #8
    //   157: iconst_1
    //   158: putfield label : I
    //   161: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   166: dup
    //   167: aload #9
    //   169: if_acmpne -> 186
    //   172: aload #9
    //   174: areturn
    //   175: aload #8
    //   177: getfield J$0 : J
    //   180: pop2
    //   181: aload_3
    //   182: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   185: aload_3
    //   186: checkcast kotlinx/serialization/json/JsonObject
    //   189: ldc 'privacyEpoch'
    //   191: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   194: checkcast kotlinx/serialization/json/JsonElement
    //   197: dup
    //   198: astore_1
    //   199: ifnull -> 238
    //   202: aload_1
    //   203: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   206: dup
    //   207: astore_1
    //   208: ifnull -> 238
    //   211: aload_1
    //   212: invokevirtual getContent : ()Ljava/lang/String;
    //   215: dup
    //   216: astore_3
    //   217: ifnull -> 238
    //   220: aload_3
    //   221: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
    //   224: dup
    //   225: astore #4
    //   227: ifnull -> 238
    //   230: aload #4
    //   232: invokevirtual longValue : ()J
    //   235: goto -> 239
    //   238: lconst_0
    //   239: invokestatic boxLong : (J)Ljava/lang/Long;
    //   242: areturn
    //   243: new java/lang/IllegalStateException
    //   246: dup
    //   247: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   249: invokespecial <init> : (Ljava/lang/String;)V
    //   252: athrow
  }
  
  private final boolean publishSensitiveHandoff(SensitiveScriptOperation paramSensitiveScriptOperation, long paramLong) {
    synchronized (this.sensitiveLock) {
      paramSensitiveScriptOperation.setHandedOff(true);
      this.sensitiveHandoff = paramSensitiveScriptOperation.getHandoff();
      return !(paramSensitiveScriptOperation.getCancelled() || paramLong <= 0L || !paramSensitiveScriptOperation.locallyCurrent());
    } 
  }
  
  private final Object requestAccepted(String paramString, JsonObject paramJsonObject, Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestAccepted$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestAccepted$1
    //   11: dup
    //   12: astore #4
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #4
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestAccepted$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 207, 0 -> 88, 1 -> 141
    //   88: aload_3
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: aload_0
    //   93: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   96: aload_1
    //   97: aload_0
    //   98: getfield sessionId : Ljava/lang/String;
    //   101: aload_2
    //   102: aload #4
    //   104: dup
    //   105: aload_1
    //   106: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   109: putfield L$0 : Ljava/lang/Object;
    //   112: aload #4
    //   114: aload_2
    //   115: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   118: putfield L$1 : Ljava/lang/Object;
    //   121: aload #4
    //   123: iconst_1
    //   124: putfield label : I
    //   127: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   132: dup
    //   133: aload #5
    //   135: if_acmpne -> 164
    //   138: aload #5
    //   140: areturn
    //   141: aload #4
    //   143: getfield L$1 : Ljava/lang/Object;
    //   146: checkcast kotlinx/serialization/json/JsonObject
    //   149: pop
    //   150: aload #4
    //   152: getfield L$0 : Ljava/lang/Object;
    //   155: checkcast java/lang/String
    //   158: pop
    //   159: aload_3
    //   160: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   163: aload_3
    //   164: checkcast kotlinx/serialization/json/JsonObject
    //   167: ldc 'accepted'
    //   169: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   172: checkcast kotlinx/serialization/json/JsonElement
    //   175: dup
    //   176: ifnull -> 201
    //   179: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   182: dup
    //   183: ifnull -> 201
    //   186: invokestatic getBoolean : (Lkotlinx/serialization/json/JsonPrimitive;)Z
    //   189: iconst_1
    //   190: if_icmpne -> 197
    //   193: iconst_1
    //   194: goto -> 203
    //   197: iconst_0
    //   198: goto -> 203
    //   201: pop
    //   202: iconst_0
    //   203: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   206: areturn
    //   207: new java/lang/IllegalStateException
    //   210: dup
    //   211: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   213: invokespecial <init> : (Ljava/lang/String;)V
    //   216: athrow
  }
  
  private final Object awaitSensitiveScript(SensitiveScriptOperation paramSensitiveScriptOperation, Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$awaitSensitiveScript$1
    //   4: ifeq -> 36
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$awaitSensitiveScript$1
    //   11: dup
    //   12: astore_3
    //   13: getfield label : I
    //   16: ldc -2147483648
    //   18: iand
    //   19: ifeq -> 36
    //   22: aload_3
    //   23: dup
    //   24: getfield label : I
    //   27: ldc -2147483648
    //   29: isub
    //   30: putfield label : I
    //   33: goto -> 46
    //   36: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$awaitSensitiveScript$1
    //   39: dup
    //   40: aload_0
    //   41: aload_2
    //   42: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   45: astore_3
    //   46: aload_3
    //   47: getfield result : Ljava/lang/Object;
    //   50: astore_2
    //   51: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   54: astore #4
    //   56: aload_3
    //   57: getfield label : I
    //   60: tableswitch default -> 307, 0 -> 84, 1 -> 136
    //   84: aload_2
    //   85: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   88: aload_0
    //   89: astore_2
    //   90: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   93: pop
    //   94: aload_2
    //   95: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   98: astore_2
    //   99: aload_1
    //   100: invokevirtual getCompletion : ()Lkotlinx/coroutines/CompletableDeferred;
    //   103: aload_3
    //   104: dup
    //   105: aload_1
    //   106: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;
    //   109: aload_3
    //   110: aload_2
    //   111: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   114: putfield L$1 : Ljava/lang/Object;
    //   117: aload_3
    //   118: iconst_1
    //   119: putfield label : I
    //   122: invokeinterface await : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   127: dup
    //   128: aload #4
    //   130: if_acmpne -> 157
    //   133: aload #4
    //   135: areturn
    //   136: aload_3
    //   137: getfield L$1 : Ljava/lang/Object;
    //   140: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession
    //   143: pop
    //   144: aload_3
    //   145: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;
    //   148: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation
    //   151: astore_1
    //   152: aload_2
    //   153: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   156: aload_2
    //   157: checkcast java/lang/Boolean
    //   160: invokevirtual booleanValue : ()Z
    //   163: ifeq -> 177
    //   166: aload_1
    //   167: invokevirtual current : ()Z
    //   170: ifeq -> 177
    //   173: iconst_1
    //   174: goto -> 178
    //   177: iconst_0
    //   178: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   181: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   184: astore_2
    //   185: goto -> 201
    //   188: astore_2
    //   189: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   192: pop
    //   193: aload_2
    //   194: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   197: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   200: astore_2
    //   201: aload_2
    //   202: dup
    //   203: astore_2
    //   204: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   207: dup
    //   208: ifnull -> 285
    //   211: astore_2
    //   212: aload_0
    //   213: aload_1
    //   214: astore #4
    //   216: dup
    //   217: astore_3
    //   218: getfield sensitiveLock : Ljava/lang/Object;
    //   221: dup
    //   222: astore #5
    //   224: monitorenter
    //   225: aload #4
    //   227: iconst_1
    //   228: invokevirtual setCancelled : (Z)V
    //   231: aload #4
    //   233: invokevirtual getHandedOff : ()Z
    //   236: ifeq -> 247
    //   239: aload #4
    //   241: invokevirtual getHandoff : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;
    //   244: invokevirtual requestInvalidation : ()V
    //   247: aload #4
    //   249: invokevirtual getHandedOff : ()Z
    //   252: istore #6
    //   254: aload #5
    //   256: monitorexit
    //   257: iload #6
    //   259: goto -> 268
    //   262: astore_2
    //   263: aload #5
    //   265: monitorexit
    //   266: aload_2
    //   267: athrow
    //   268: dup
    //   269: istore #5
    //   271: ifeq -> 283
    //   274: aload_3
    //   275: aload #4
    //   277: invokevirtual getHandoff : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;
    //   280: invokespecial revokeFailedSensitiveHandoff : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;)V
    //   283: aload_2
    //   284: athrow
    //   285: pop
    //   286: aload_2
    //   287: dup
    //   288: astore_2
    //   289: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   292: aload_0
    //   293: aload_1
    //   294: invokespecial clearSensitiveHandoff : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;)V
    //   297: aload_2
    //   298: areturn
    //   299: astore_2
    //   300: aload_0
    //   301: aload_1
    //   302: invokespecial clearSensitiveHandoff : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;)V
    //   305: aload_2
    //   306: athrow
    //   307: new java/lang/IllegalStateException
    //   310: dup
    //   311: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   313: invokespecial <init> : (Ljava/lang/String;)V
    //   316: athrow
    // Exception table:
    //   from	to	target	type
    //   88	127	299	finally
    //   90	127	188	java/lang/Throwable
    //   152	185	188	java/lang/Throwable
    //   152	292	299	finally
    //   225	254	262	finally
  }
  
  private final void revokeFailedSensitiveHandoff(SensitiveHandoff paramSensitiveHandoff) {
    try {
      paramSensitiveHandoff.invalidate();
      object = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (Result.exceptionOrNull-impl(object) == null) {
      Result.exceptionOrNull-impl(object);
      return;
    } 
    Object object;
    if (((object = Result.exceptionOrNull-impl(object) instanceof Exception) ? object : null) == null)
      throw object; 
    this.sensitiveRevocationFailed.set(true);
  }
  
  private final void clearSensitiveHandoff(SensitiveScriptOperation paramSensitiveScriptOperation) {
    synchronized (this.sensitiveLock) {
      if (this.sensitiveHandoff == paramSensitiveScriptOperation.getHandoff() && !paramSensitiveScriptOperation.getHandoff().getInvalidating())
        this.sensitiveHandoff = null; 
      return;
    } 
  }
  
  public final Object captureSensitiveTarget(Function0<Boolean> paramFunction0, Continuation<? super DesktopSensitiveTarget> paramContinuation) {
    SensitiveTargetAdmission sensitiveTargetAdmission;
    return (sensitiveTargetAdmission = new SensitiveTargetAdmission((Job)paramContinuation.getContext().get((CoroutineContext.Key)Job.Key), this.privacy.getEpoch(), this.generation.get(), this.promptTargetRevision.get(), paramFunction0)).current() ? captureAdmittedSensitiveTarget(sensitiveTargetAdmission, paramContinuation) : null;
  }
  
  private final Object captureAdmittedSensitiveTarget(SensitiveTargetAdmission paramSensitiveTargetAdmission, Continuation<? super DesktopSensitiveTarget> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$captureAdmittedSensitiveTarget$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$captureAdmittedSensitiveTarget$1
    //   11: dup
    //   12: astore #4
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #4
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$captureAdmittedSensitiveTarget$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_2
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 222, 0 -> 88, 1 -> 169
    //   88: aload_2
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: aconst_null
    //   93: iconst_1
    //   94: invokestatic CompletableDeferred$default$17173d20 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableDeferred;
    //   97: astore_2
    //   98: aload_0
    //   99: getfield operations : Lkotlinx/coroutines/channels/Channel;
    //   102: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1
    //   105: dup
    //   106: aload_0
    //   107: aload_2
    //   108: aload_1
    //   109: aconst_null
    //   110: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlinx/coroutines/CompletableDeferred;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;Lkotlin/coroutines/Continuation;)V
    //   113: invokeinterface trySend-JP2dKIU : (Ljava/lang/Object;)Ljava/lang/Object;
    //   118: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   121: dup
    //   122: istore_3
    //   123: ifeq -> 220
    //   126: aload_2
    //   127: aload #4
    //   129: dup
    //   130: aload_1
    //   131: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;
    //   134: aload #4
    //   136: aload_2
    //   137: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   140: putfield L$1 : Ljava/lang/Object;
    //   143: aload #4
    //   145: iload_3
    //   146: putfield Z$0 : Z
    //   149: aload #4
    //   151: iconst_1
    //   152: putfield label : I
    //   155: invokeinterface await : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   160: dup
    //   161: aload #5
    //   163: if_acmpne -> 198
    //   166: aload #5
    //   168: areturn
    //   169: aload #4
    //   171: getfield Z$0 : Z
    //   174: pop
    //   175: aload #4
    //   177: getfield L$1 : Ljava/lang/Object;
    //   180: checkcast kotlinx/coroutines/CompletableDeferred
    //   183: pop
    //   184: aload #4
    //   186: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;
    //   189: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission
    //   192: astore_1
    //   193: aload_2
    //   194: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   197: aload_2
    //   198: dup
    //   199: astore_2
    //   200: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   203: pop
    //   204: aload_1
    //   205: invokevirtual current : ()Z
    //   208: ifeq -> 215
    //   211: aload_2
    //   212: goto -> 216
    //   215: aconst_null
    //   216: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   219: areturn
    //   220: aconst_null
    //   221: areturn
    //   222: new java/lang/IllegalStateException
    //   225: dup
    //   226: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   228: invokespecial <init> : (Ljava/lang/String;)V
    //   231: athrow
  }
  
  private final Object requestSensitiveTarget(SensitiveTargetAdmission paramSensitiveTargetAdmission, Continuation<? super DesktopSensitiveTarget> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveTarget$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveTarget$1
    //   11: dup
    //   12: astore #7
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #7
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$requestSensitiveTarget$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   47: astore #7
    //   49: aload #7
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_2
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #8
    //   60: aload #7
    //   62: getfield label : I
    //   65: tableswitch default -> 262, 0 -> 88, 1 -> 185
    //   88: aload_2
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: aload_1
    //   93: invokevirtual current : ()Z
    //   96: ifne -> 101
    //   99: aconst_null
    //   100: areturn
    //   101: aload_0
    //   102: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   105: ldc 'sensitive-target-snapshot'
    //   107: aload_0
    //   108: getfield sessionId : Ljava/lang/String;
    //   111: new kotlinx/serialization/json/JsonObjectBuilder
    //   114: dup
    //   115: invokespecial <init> : ()V
    //   118: dup
    //   119: astore_2
    //   120: astore_3
    //   121: astore #6
    //   123: astore #5
    //   125: astore #4
    //   127: aload_3
    //   128: ldc 'generation'
    //   130: aload_1
    //   131: invokevirtual getDocumentGeneration : ()J
    //   134: invokestatic boxLong : (J)Ljava/lang/Long;
    //   137: checkcast java/lang/Number
    //   140: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   143: pop
    //   144: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   147: pop
    //   148: aload #4
    //   150: aload #5
    //   152: aload #6
    //   154: aload_2
    //   155: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   158: aload #7
    //   160: dup
    //   161: aload_1
    //   162: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;
    //   165: aload #7
    //   167: iconst_1
    //   168: putfield label : I
    //   171: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   176: dup
    //   177: aload #8
    //   179: if_acmpne -> 199
    //   182: aload #8
    //   184: areturn
    //   185: aload #7
    //   187: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;
    //   190: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission
    //   193: astore_1
    //   194: aload_2
    //   195: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   198: aload_2
    //   199: checkcast kotlinx/serialization/json/JsonObject
    //   202: dup
    //   203: astore_2
    //   204: ldc 'nativeSessionId'
    //   206: invokestatic positiveIdentity : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;
    //   209: astore_3
    //   210: aload_2
    //   211: ldc 'documentId'
    //   213: invokestatic positiveIdentity : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/Long;
    //   216: astore_2
    //   217: aload_3
    //   218: ifnull -> 260
    //   221: aload_2
    //   222: ifnull -> 260
    //   225: aload_1
    //   226: invokevirtual current : ()Z
    //   229: ifeq -> 260
    //   232: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget
    //   235: dup
    //   236: aload_0
    //   237: aload_1
    //   238: invokevirtual getDocumentGeneration : ()J
    //   241: aload_1
    //   242: invokevirtual getTargetRevision : ()J
    //   245: aload_3
    //   246: invokevirtual longValue : ()J
    //   249: aload_2
    //   250: invokevirtual longValue : ()J
    //   253: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;JJJJ)V
    //   256: checkcast com/aibrowser/desktop/engine/DesktopSensitiveTarget
    //   259: areturn
    //   260: aconst_null
    //   261: areturn
    //   262: new java/lang/IllegalStateException
    //   265: dup
    //   266: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   268: invokespecial <init> : (Ljava/lang/String;)V
    //   271: athrow
  }
  
  private static Long positiveIdentity(JsonObject paramJsonObject, String paramString) {
    if ((JsonElement)paramJsonObject.get(paramString) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)).getContent() != null && StringsKt.toLongOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)).getContent()) != null) {
      Long long_;
      long l;
      return (((l = (long_ = StringsKt.toLongOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)).getContent())).longValue()) > 0L)) ? long_ : null;
    } 
    StringsKt.toLongOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)).getContent());
    return null;
  }
  
  public final void cancelDownload(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "nativeId");
    if (!OPAQUE_DOWNLOAD_ID.matches(paramString)) {
      String str1 = "Download identifier is invalid.";
      throw new IllegalArgumentException(str1.toString());
    } 
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    String str = "cancel-download";
    WebView2BrowserSession webView2BrowserSession = this;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "nativeId", paramString);
    webView2BrowserSession.enqueue(str, jsonObjectBuilder1.build());
  }
  
  public final void close() {
    invalidatePromptTarget();
    synchronized (this.sensitiveLock) {
      if (!this.closed.compareAndSet(false, true))
        return; 
      this.sensitiveTarget.incrementAndGet();
      SensitiveHandoff sensitiveHandoff1;
      SensitiveHandoff sensitiveHandoff2;
      (sensitiveHandoff2 = sensitiveHandoff1 = this.sensitiveHandoff).requestInvalidation();
      sensitiveHandoff1 = (this.sensitiveHandoff != null) ? sensitiveHandoff1 : null;
    } 
    SensitiveHandoff sensitiveHandoff;
    if ((sensitiveHandoff = sensitiveHandoff1) != null) {
      (sensitiveHandoff = sensitiveHandoff1).invalidate();
    } else {
      sensitiveHandoff = sensitiveHandoff1;
    } 
    this.surfacePeer.close();
    this.operations.trySend-JP2dKIU(new WebView2BrowserSession$close$1(null));
    SendChannel.close$default((SendChannel)this.operations, null, 1, null);
    Job.cancel$default(this.eventWorker, null, 1, null);
    this.onClosed.invoke(this.sessionId);
  }
  
  public final Object awaitClosed$72b156b5(Continuation<? super Unit> paramContinuation) {
    Job[] arrayOfJob;
    (arrayOfJob = new Job[2])[0] = this.commandWorker;
    arrayOfJob[1] = this.eventWorker;
    if (AwaitKt.joinAll(CollectionsKt.listOf((Object[])arrayOfJob), paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return AwaitKt.joinAll(CollectionsKt.listOf((Object[])arrayOfJob), paramContinuation); 
    AwaitKt.joinAll(CollectionsKt.listOf((Object[])arrayOfJob), paramContinuation);
    return Unit.INSTANCE;
  }
  
  public final void notifyFailure$AI_Browser_desktop_app(DesktopRendererFailure paramDesktopRendererFailure) {
    Intrinsics.checkNotNullParameter(paramDesktopRendererFailure, "failure");
    if (!this.closed.get())
      this.listener.onRendererFailure(this.sessionId, paramDesktopRendererFailure); 
  }
  
  private final void enqueue(String paramString, JsonObject paramJsonObject) {
    if (this.closed.get()) {
      if (!this.privacyRetired) {
        paramString = "WebView2 session is closed.";
        throw new IllegalStateException(paramString.toString());
      } 
      return;
    } 
    boolean bool;
    if (!(((bool = ChannelResult.isSuccess-impl(this.operations.trySend-JP2dKIU(new WebView2BrowserSession$enqueue$admitted$1(paramString, paramJsonObject, null)))) || this.privacyRetired) ? 1 : 0)) {
      String str = "WebView2 command queue is closed.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  private final <T> void enqueueResult(String paramString, Function1<? super Result<? extends T>, Unit> paramFunction1, JsonObject paramJsonObject, Function1<? super JsonObject, ? extends T> paramFunction11) {
    if (!ChannelResult.isSuccess-impl(this.operations.trySend-JP2dKIU(new WebView2BrowserSession$enqueueResult$2(this, paramFunction11, paramString, paramJsonObject, null)))) {
      paramString = "WebView2 command queue is closed.";
      throw new IllegalStateException(paramString.toString());
    } 
  }
  
  private final void enqueueArtifact(String paramString1, String paramString2, Path paramPath, Function1<? super Result<? extends Path>, Unit> paramFunction1) {
    if (!(!this.closed.get() ? 1 : 0)) {
      paramString1 = "WebView2 session is closed.";
      throw new IllegalStateException(paramString1.toString());
    } 
    if (!ChannelResult.isSuccess-impl(this.operations.trySend-JP2dKIU(new WebView2BrowserSession$enqueueArtifact$2(this, paramString1, paramString2, paramPath, null)))) {
      paramString1 = "WebView2 command queue is closed.";
      throw new IllegalStateException(paramString1.toString());
    } 
  }
  
  private final Object transferArtifact(String paramString1, String paramString2, Path paramPath, Continuation<? super Path> paramContinuation) {
    // Byte code:
    //   0: aload #4
    //   2: instanceof com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$transferArtifact$1
    //   5: ifeq -> 40
    //   8: aload #4
    //   10: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$transferArtifact$1
    //   13: dup
    //   14: astore #11
    //   16: getfield label : I
    //   19: ldc -2147483648
    //   21: iand
    //   22: ifeq -> 40
    //   25: aload #11
    //   27: dup
    //   28: getfield label : I
    //   31: ldc -2147483648
    //   33: isub
    //   34: putfield label : I
    //   37: goto -> 52
    //   40: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$transferArtifact$1
    //   43: dup
    //   44: aload_0
    //   45: aload #4
    //   47: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlin/coroutines/Continuation;)V
    //   50: astore #11
    //   52: aload #11
    //   54: getfield result : Ljava/lang/Object;
    //   57: astore #4
    //   59: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   62: astore #12
    //   64: aload #11
    //   66: getfield label : I
    //   69: tableswitch default -> 986, 0 -> 96, 1 -> 202, 2 -> 406
    //   96: aload #4
    //   98: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   101: aload_0
    //   102: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   105: ldc 'issue-artifact'
    //   107: new kotlinx/serialization/json/JsonObjectBuilder
    //   110: dup
    //   111: invokespecial <init> : ()V
    //   114: dup
    //   115: astore #4
    //   117: astore #5
    //   119: astore #9
    //   121: astore #8
    //   123: aload #5
    //   125: ldc 'extension'
    //   127: aload_2
    //   128: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   131: pop
    //   132: aload #5
    //   134: ldc 'maximumBytes'
    //   136: ldc2_w 104857600
    //   139: invokestatic boxLong : (J)Ljava/lang/Long;
    //   142: checkcast java/lang/Number
    //   145: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Number;)Lkotlinx/serialization/json/JsonElement;
    //   148: pop
    //   149: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   152: pop
    //   153: aload #8
    //   155: aload #9
    //   157: aconst_null
    //   158: aload #4
    //   160: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   163: aload #11
    //   165: dup
    //   166: aload_1
    //   167: putfield L$0 : Ljava/lang/Object;
    //   170: aload #11
    //   172: aload_2
    //   173: putfield L$1 : Ljava/lang/Object;
    //   176: aload #11
    //   178: aload_3
    //   179: putfield L$2 : Ljava/lang/Object;
    //   182: aload #11
    //   184: iconst_1
    //   185: putfield label : I
    //   188: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   193: dup
    //   194: aload #12
    //   196: if_acmpne -> 236
    //   199: aload #12
    //   201: areturn
    //   202: aload #11
    //   204: getfield L$2 : Ljava/lang/Object;
    //   207: checkcast java/nio/file/Path
    //   210: astore_3
    //   211: aload #11
    //   213: getfield L$1 : Ljava/lang/Object;
    //   216: checkcast java/lang/String
    //   219: astore_2
    //   220: aload #11
    //   222: getfield L$0 : Ljava/lang/Object;
    //   225: checkcast java/lang/String
    //   228: astore_1
    //   229: aload #4
    //   231: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   234: aload #4
    //   236: checkcast kotlinx/serialization/json/JsonObject
    //   239: dup
    //   240: astore #4
    //   242: checkcast java/util/Map
    //   245: ldc 'token'
    //   247: invokestatic getValue : (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
    //   250: checkcast kotlinx/serialization/json/JsonElement
    //   253: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   256: invokevirtual getContent : ()Ljava/lang/String;
    //   259: astore #5
    //   261: getstatic com/aibrowser/desktop/engine/webview2/WebView2BrowserSession.ARTIFACT_TOKEN : Lkotlin/text/Regex;
    //   264: aload #5
    //   266: checkcast java/lang/CharSequence
    //   269: invokevirtual matches : (Ljava/lang/CharSequence;)Z
    //   272: ifne -> 292
    //   275: ldc 'Renderer artifact token is invalid.'
    //   277: astore #5
    //   279: new java/lang/IllegalArgumentException
    //   282: dup
    //   283: aload #5
    //   285: invokevirtual toString : ()Ljava/lang/String;
    //   288: invokespecial <init> : (Ljava/lang/String;)V
    //   291: athrow
    //   292: aload_0
    //   293: getfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   296: aload_1
    //   297: aload_0
    //   298: getfield sessionId : Ljava/lang/String;
    //   301: new kotlinx/serialization/json/JsonObjectBuilder
    //   304: dup
    //   305: invokespecial <init> : ()V
    //   308: dup
    //   309: astore #6
    //   311: astore #7
    //   313: astore #10
    //   315: astore #9
    //   317: astore #8
    //   319: aload #7
    //   321: ldc 'token'
    //   323: aload #5
    //   325: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   328: pop
    //   329: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   332: pop
    //   333: aload #8
    //   335: aload #9
    //   337: aload #10
    //   339: aload #6
    //   341: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   344: aload #11
    //   346: dup
    //   347: aload_1
    //   348: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   351: putfield L$0 : Ljava/lang/Object;
    //   354: aload #11
    //   356: aload_2
    //   357: putfield L$1 : Ljava/lang/Object;
    //   360: aload #11
    //   362: aload_3
    //   363: putfield L$2 : Ljava/lang/Object;
    //   366: aload #11
    //   368: aload #4
    //   370: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   373: putfield L$3 : Ljava/lang/Object;
    //   376: aload #11
    //   378: aload #5
    //   380: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   383: putfield L$4 : Ljava/lang/Object;
    //   386: aload #11
    //   388: iconst_2
    //   389: putfield label : I
    //   392: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   397: dup
    //   398: aload #12
    //   400: if_acmpne -> 458
    //   403: aload #12
    //   405: areturn
    //   406: aload #11
    //   408: getfield L$4 : Ljava/lang/Object;
    //   411: checkcast java/lang/String
    //   414: pop
    //   415: aload #11
    //   417: getfield L$3 : Ljava/lang/Object;
    //   420: checkcast kotlinx/serialization/json/JsonObject
    //   423: pop
    //   424: aload #11
    //   426: getfield L$2 : Ljava/lang/Object;
    //   429: checkcast java/nio/file/Path
    //   432: astore_3
    //   433: aload #11
    //   435: getfield L$1 : Ljava/lang/Object;
    //   438: checkcast java/lang/String
    //   441: astore_2
    //   442: aload #11
    //   444: getfield L$0 : Ljava/lang/Object;
    //   447: checkcast java/lang/String
    //   450: pop
    //   451: aload #4
    //   453: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   456: aload #4
    //   458: checkcast kotlinx/serialization/json/JsonObject
    //   461: dup
    //   462: astore #4
    //   464: ldc 'path'
    //   466: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   469: iconst_0
    //   470: anewarray java/lang/String
    //   473: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   476: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   481: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   486: dup
    //   487: astore #5
    //   489: aload_0
    //   490: getfield artifactRoot : Ljava/nio/file/Path;
    //   493: invokeinterface startsWith : (Ljava/nio/file/Path;)Z
    //   498: ifeq -> 537
    //   501: aload #5
    //   503: aload_0
    //   504: getfield artifactRoot : Ljava/nio/file/Path;
    //   507: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   510: ifne -> 537
    //   513: aload #5
    //   515: invokeinterface getFileName : ()Ljava/nio/file/Path;
    //   520: invokevirtual toString : ()Ljava/lang/String;
    //   523: aload_2
    //   524: iconst_0
    //   525: iconst_2
    //   526: aconst_null
    //   527: invokestatic endsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   530: ifeq -> 537
    //   533: iconst_1
    //   534: goto -> 538
    //   537: iconst_0
    //   538: ifne -> 558
    //   541: ldc 'Renderer artifact path escaped private storage.'
    //   543: astore #7
    //   545: new java/lang/IllegalArgumentException
    //   548: dup
    //   549: aload #7
    //   551: invokevirtual toString : ()Ljava/lang/String;
    //   554: invokespecial <init> : (Ljava/lang/String;)V
    //   557: athrow
    //   558: aload #5
    //   560: iconst_0
    //   561: anewarray java/nio/file/LinkOption
    //   564: invokestatic isRegularFile : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   567: ifeq -> 582
    //   570: aload #5
    //   572: invokestatic isSymbolicLink : (Ljava/nio/file/Path;)Z
    //   575: ifne -> 582
    //   578: iconst_1
    //   579: goto -> 583
    //   582: iconst_0
    //   583: ifne -> 603
    //   586: ldc 'Renderer artifact is unavailable.'
    //   588: astore #7
    //   590: new java/lang/IllegalArgumentException
    //   593: dup
    //   594: aload #7
    //   596: invokevirtual toString : ()Ljava/lang/String;
    //   599: invokespecial <init> : (Ljava/lang/String;)V
    //   602: athrow
    //   603: aconst_null
    //   604: astore #6
    //   606: aload_0
    //   607: getfield artifactRoot : Ljava/nio/file/Path;
    //   610: iconst_0
    //   611: anewarray java/nio/file/LinkOption
    //   614: invokeinterface toRealPath : ([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;
    //   619: astore #7
    //   621: aload #5
    //   623: iconst_0
    //   624: anewarray java/nio/file/LinkOption
    //   627: invokeinterface toRealPath : ([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;
    //   632: dup
    //   633: astore_1
    //   634: aload #7
    //   636: invokeinterface startsWith : (Ljava/nio/file/Path;)Z
    //   641: ifne -> 661
    //   644: ldc 'Renderer artifact resolved outside private storage.'
    //   646: astore #13
    //   648: new java/lang/IllegalArgumentException
    //   651: dup
    //   652: aload #13
    //   654: invokevirtual toString : ()Ljava/lang/String;
    //   657: invokespecial <init> : (Ljava/lang/String;)V
    //   660: athrow
    //   661: aload_1
    //   662: astore #6
    //   664: aload #4
    //   666: checkcast java/util/Map
    //   669: ldc 'byteCount'
    //   671: invokestatic getValue : (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
    //   674: checkcast kotlinx/serialization/json/JsonElement
    //   677: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   680: invokevirtual getContent : ()Ljava/lang/String;
    //   683: invokestatic parseLong : (Ljava/lang/String;)J
    //   686: lstore #12
    //   688: lconst_1
    //   689: lload #12
    //   691: lcmp
    //   692: ifgt -> 712
    //   695: lload #12
    //   697: ldc2_w 104857601
    //   700: lcmp
    //   701: ifge -> 708
    //   704: iconst_1
    //   705: goto -> 713
    //   708: iconst_0
    //   709: goto -> 713
    //   712: iconst_0
    //   713: ifeq -> 730
    //   716: aload_1
    //   717: invokestatic size : (Ljava/nio/file/Path;)J
    //   720: lload #12
    //   722: lcmp
    //   723: ifne -> 730
    //   726: iconst_1
    //   727: goto -> 731
    //   730: iconst_0
    //   731: ifne -> 749
    //   734: ldc 'Renderer artifact size does not match.'
    //   736: astore_3
    //   737: new java/lang/IllegalArgumentException
    //   740: dup
    //   741: aload_3
    //   742: invokevirtual toString : ()Ljava/lang/String;
    //   745: invokespecial <init> : (Ljava/lang/String;)V
    //   748: athrow
    //   749: aload #4
    //   751: ldc 'sha256'
    //   753: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   756: astore #4
    //   758: getstatic com/aibrowser/desktop/engine/webview2/WebView2BrowserSession.SHA256 : Lkotlin/text/Regex;
    //   761: aload #4
    //   763: checkcast java/lang/CharSequence
    //   766: invokevirtual matches : (Ljava/lang/CharSequence;)Z
    //   769: ifeq -> 792
    //   772: aload_1
    //   773: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   776: aload_1
    //   777: invokestatic sha256 : (Ljava/nio/file/Path;)Ljava/lang/String;
    //   780: aload #4
    //   782: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   785: ifeq -> 792
    //   788: iconst_1
    //   789: goto -> 793
    //   792: iconst_0
    //   793: ifne -> 811
    //   796: ldc 'Renderer artifact digest does not match.'
    //   798: astore_2
    //   799: new java/lang/IllegalArgumentException
    //   802: dup
    //   803: aload_2
    //   804: invokevirtual toString : ()Ljava/lang/String;
    //   807: invokespecial <init> : (Ljava/lang/String;)V
    //   810: athrow
    //   811: aload_3
    //   812: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   817: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   822: dup
    //   823: astore_3
    //   824: invokeinterface getFileName : ()Ljava/nio/file/Path;
    //   829: invokevirtual toString : ()Ljava/lang/String;
    //   832: aload_2
    //   833: iconst_0
    //   834: iconst_2
    //   835: aconst_null
    //   836: invokestatic endsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   839: ifeq -> 853
    //   842: aload_3
    //   843: invokestatic isSymbolicLink : (Ljava/nio/file/Path;)Z
    //   846: ifne -> 853
    //   849: iconst_1
    //   850: goto -> 854
    //   853: iconst_0
    //   854: ifne -> 872
    //   857: ldc 'Artifact destination is invalid.'
    //   859: astore_1
    //   860: new java/lang/IllegalArgumentException
    //   863: dup
    //   864: aload_1
    //   865: invokevirtual toString : ()Ljava/lang/String;
    //   868: invokespecial <init> : (Ljava/lang/String;)V
    //   871: athrow
    //   872: aload_3
    //   873: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   878: dup
    //   879: ifnonnull -> 898
    //   882: pop
    //   883: ldc 'Required value was null.'
    //   885: astore_1
    //   886: new java/lang/IllegalArgumentException
    //   889: dup
    //   890: aload_1
    //   891: invokevirtual toString : ()Ljava/lang/String;
    //   894: invokespecial <init> : (Ljava/lang/String;)V
    //   897: athrow
    //   898: iconst_0
    //   899: anewarray java/nio/file/attribute/FileAttribute
    //   902: invokestatic createDirectories : (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    //   905: pop
    //   906: aload_1
    //   907: aload_3
    //   908: iconst_2
    //   909: anewarray java/nio/file/CopyOption
    //   912: dup
    //   913: astore_2
    //   914: iconst_0
    //   915: getstatic java/nio/file/StandardCopyOption.ATOMIC_MOVE : Ljava/nio/file/StandardCopyOption;
    //   918: aastore
    //   919: aload_2
    //   920: iconst_1
    //   921: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING : Ljava/nio/file/StandardCopyOption;
    //   924: aastore
    //   925: aload_2
    //   926: invokestatic move : (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    //   929: pop
    //   930: goto -> 952
    //   933: pop
    //   934: aload_1
    //   935: aload_3
    //   936: iconst_1
    //   937: anewarray java/nio/file/CopyOption
    //   940: dup
    //   941: astore_1
    //   942: iconst_0
    //   943: getstatic java/nio/file/StandardCopyOption.REPLACE_EXISTING : Ljava/nio/file/StandardCopyOption;
    //   946: aastore
    //   947: aload_1
    //   948: invokestatic move : (Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;
    //   951: pop
    //   952: aconst_null
    //   953: astore #6
    //   955: aload_3
    //   956: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   959: aload_3
    //   960: astore_2
    //   961: aload_2
    //   962: areturn
    //   963: astore_1
    //   964: aload #6
    //   966: dup
    //   967: ifnull -> 983
    //   970: dup
    //   971: astore #4
    //   973: invokestatic deleteIfExists : (Ljava/nio/file/Path;)Z
    //   976: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   979: pop
    //   980: goto -> 984
    //   983: pop
    //   984: aload_1
    //   985: athrow
    //   986: new java/lang/IllegalStateException
    //   989: dup
    //   990: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   992: invokespecial <init> : (Ljava/lang/String;)V
    //   995: athrow
    // Exception table:
    //   from	to	target	type
    //   606	961	963	finally
    //   906	930	933	java/nio/file/AtomicMoveNotSupportedException
  }
  
  private static String sha256(Path paramPath) {
    InputStream inputStream = Files.newInputStream(paramPath, new java.nio.file.OpenOption[0]);
    Throwable throwable = null;
    try {
      InputStream inputStream1 = inputStream;
      MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
      byte[] arrayOfByte = new byte[8192];
      int i;
      while ((i = inputStream1.read(arrayOfByte)) >= 0)
        messageDigest.update(arrayOfByte, 0, i); 
      Intrinsics.checkNotNullExpressionValue(messageDigest.digest(), "digest(...)");
      return ArraysKt.joinToString$default(messageDigest.digest(), "", null, null, 0, null, WebView2BrowserSession::sha256$lambda$0$0, 30, null);
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      CloseableKt.closeFinally(inputStream, throwable);
    } 
  }
  
  private final boolean isValidPageTextResponse(String paramString1, long paramLong1, long paramLong2, String paramString2, String paramString3, String paramString4) {
    Boolean[] arrayOfBoolean2;
    (arrayOfBoolean2 = new Boolean[6])[0] = Boolean.valueOf(Intrinsics.areEqual(paramString1, this.sessionId));
    arrayOfBoolean2[1] = Boolean.valueOf((paramLong1 == paramLong2));
    arrayOfBoolean2[2] = Boolean.valueOf((this.generation.get() == paramLong2));
    arrayOfBoolean2[3] = Boolean.valueOf((paramString3.length() <= 4096));
    arrayOfBoolean2[4] = Boolean.valueOf(((StringsKt.encodeToByteArray(paramString4)).length <= 16777216));
    Object object = this;
    Boolean[] arrayOfBoolean1 = arrayOfBoolean2;
    try {
      Object object1 = Result.constructor-impl(Companion.requireWebUrl(paramString2));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    object = object;
    arrayOfBoolean1[5] = Boolean.valueOf(Result.isSuccess-impl(object));
    List list;
    if (!(list = CollectionsKt.listOf((Object[])arrayOfBoolean2) instanceof java.util.Collection) || !list.isEmpty()) {
      object = list.iterator();
      while (object.hasNext()) {
        boolean bool;
        if (!(bool = ((Boolean)(paramLong1 = object.next())).booleanValue()))
          return false; 
      } 
    } 
    return true;
  }
  
  private static String string(JsonObject paramJsonObject, String paramString) {
    return JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, paramString)).getContent();
  }
  
  private static final long invalidatePromptTarget$lambda$0(long paramLong) {
    return (paramLong <= 0L || paramLong == Long.MAX_VALUE) ? 0L : (paramLong + 1L);
  }
  
  private static final boolean privacy$lambda$0(WebView2BrowserSession paramWebView2BrowserSession) {
    return paramWebView2BrowserSession.surfacePeer.getCanvas().isShowing();
  }
  
  private static final Unit printToPdf$lambda$0(Function1 paramFunction1, Result paramResult) {
    paramFunction1.invoke(Boolean.valueOf(Result.isSuccess-impl(paramResult.unbox-impl())));
    return Unit.INSTANCE;
  }
  
  private static final Unit requestPageText$lambda$0(Function1 paramFunction1, Result paramResult) {
    Object object;
    if (Result.isSuccess-impl(object = paramResult.unbox-impl()))
      paramFunction1.invoke(object); 
    return Unit.INSTANCE;
  }
  
  private static final String requestPageTextResult$lambda$1(WebView2BrowserSession paramWebView2BrowserSession, long paramLong, JsonObject paramJsonObject) {
    Intrinsics.checkNotNullParameter(paramJsonObject, "payload");
    long l = Long.parseLong(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "generation")).getContent());
    String str2 = JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "sessionId")).getContent();
    String str3 = JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "sourceUrl")).getContent();
    String str4 = JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "title")).getContent();
    JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "truncated")));
    String str1 = JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramJsonObject, "text")).getContent();
    if (!paramWebView2BrowserSession.isValidPageTextResponse(str2, l, paramLong, str3, str4, str1)) {
      String str = "Renderer page text response is stale or invalid.";
      throw new IllegalArgumentException(str.toString());
    } 
    return str1;
  }
  
  private static final DesktopWebAppManifest discoverWebAppManifest$lambda$0(WebView2BrowserSession paramWebView2BrowserSession, JsonObject paramJsonObject) {
    Intrinsics.checkNotNullParameter(paramJsonObject, "payload");
    if (DesktopWebAppManifestParser.INSTANCE.parse(string(paramJsonObject, "pageUrl"), string(paramJsonObject, "manifestUrl"), string(paramJsonObject, "manifest")) == null) {
      DesktopWebAppManifestParser.INSTANCE.parse(string(paramJsonObject, "pageUrl"), string(paramJsonObject, "manifestUrl"), string(paramJsonObject, "manifest"));
      String str = "This page does not expose a valid same-origin HTTPS web app.";
      throw new IllegalArgumentException(str.toString());
    } 
    return DesktopWebAppManifestParser.INSTANCE.parse(string(paramJsonObject, "pageUrl"), string(paramJsonObject, "manifestUrl"), string(paramJsonObject, "manifest"));
  }
  
  private static final CharSequence sha256$lambda$0$0(byte paramByte) {
    String str = "%02x";
    Object[] arrayOfObject;
    (arrayOfObject = new Object[1])[0] = Byte.valueOf(paramByte);
    Intrinsics.checkNotNullExpressionValue(String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length)), "format(...)");
    return String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length));
  }
  
  @DebugMetadata(f = "AI", l = {151, 152, 154}, nl = {152, 153, 155}, i = {2}, s = {"L$1"}, n = {"operation"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$commandWorker$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserSession$commandWorker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private ChannelIterator L$0$5f790d9c;
    
    private Object L$1;
    
    private int label;
    
    WebView2BrowserSession$commandWorker$1(WebView2BrowserSession param1WebView2BrowserSession, Continuation<? super WebView2BrowserSession$commandWorker$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_3
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 228, 0 -> 40, 1 -> 68, 2 -> 117, 3 -> 180
      //   40: aload_1
      //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   44: aload_0
      //   45: getfield $dependencies : Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;
      //   48: invokevirtual getBeforeCommands : ()Lkotlin/jvm/functions/Function1;
      //   51: aload_0
      //   52: dup
      //   53: iconst_1
      //   54: putfield label : I
      //   57: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
      //   62: aload_3
      //   63: if_acmpne -> 72
      //   66: aload_3
      //   67: areturn
      //   68: aload_1
      //   69: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   72: aload_0
      //   73: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   76: invokestatic access$getOperations$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lkotlinx/coroutines/channels/Channel;
      //   79: invokeinterface iterator : ()Lkotlinx/coroutines/channels/ChannelIterator;
      //   84: astore_2
      //   85: aload_2
      //   86: aload_0
      //   87: checkcast kotlin/coroutines/Continuation
      //   90: aload_0
      //   91: aload_2
      //   92: putfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
      //   95: aload_0
      //   96: aconst_null
      //   97: putfield L$1 : Ljava/lang/Object;
      //   100: aload_0
      //   101: iconst_2
      //   102: putfield label : I
      //   105: invokeinterface hasNext : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   110: dup
      //   111: aload_3
      //   112: if_acmpne -> 130
      //   115: aload_3
      //   116: areturn
      //   117: aload_0
      //   118: getfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
      //   121: checkcast kotlinx/coroutines/channels/ChannelIterator
      //   124: astore_2
      //   125: aload_1
      //   126: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   129: aload_1
      //   130: checkcast java/lang/Boolean
      //   133: invokevirtual booleanValue : ()Z
      //   136: ifeq -> 224
      //   139: aload_2
      //   140: invokeinterface next : ()Ljava/lang/Object;
      //   145: checkcast kotlin/jvm/functions/Function1
      //   148: astore_1
      //   149: aload_1
      //   150: aload_0
      //   151: dup
      //   152: aload_2
      //   153: putfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
      //   156: aload_0
      //   157: aload_1
      //   158: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   161: putfield L$1 : Ljava/lang/Object;
      //   164: aload_0
      //   165: iconst_3
      //   166: putfield label : I
      //   169: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
      //   174: aload_3
      //   175: if_acmpne -> 200
      //   178: aload_3
      //   179: areturn
      //   180: aload_0
      //   181: getfield L$1 : Ljava/lang/Object;
      //   184: checkcast kotlin/jvm/functions/Function1
      //   187: pop
      //   188: aload_0
      //   189: getfield L$0$5f790d9c : Lkotlinx/coroutines/channels/ChannelIterator;
      //   192: checkcast kotlinx/coroutines/channels/ChannelIterator
      //   195: astore_2
      //   196: aload_1
      //   197: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   200: goto -> 85
      //   203: dup
      //   204: astore_1
      //   205: athrow
      //   206: astore_1
      //   207: aload_0
      //   208: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   211: invokestatic access$getOnCommandFailure$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lkotlin/jvm/functions/Function1;
      //   214: aload_1
      //   215: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
      //   220: pop
      //   221: goto -> 85
      //   224: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   227: areturn
      //   228: new java/lang/IllegalStateException
      //   231: dup
      //   232: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   234: invokespecial <init> : (Ljava/lang/String;)V
      //   237: athrow
      // Exception table:
      //   from	to	target	type
      //   149	174	203	java/util/concurrent/CancellationException
      //   149	174	206	java/lang/Exception
      //   196	200	203	java/util/concurrent/CancellationException
      //   196	200	206	java/lang/Exception
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$commandWorker$1(WebView2BrowserSession.this, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {163}, nl = {164}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$eventWorker$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserSession$eventWorker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserSession$eventWorker$1(Continuation<? super WebView2BrowserSession$eventWorker$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (WebView2BrowserSession.this.transport.getEvents().collect(new FlowCollector() {
              
              },  (Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$eventWorker$1((Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000f\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\003\n\002\020\b\n\002\b\005\n\002\030\002\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J>\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\0072\006\020\t\032\0020\n2\006\020\013\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\022J\026\020\004\032\0020\0052\006\020\023\032\0020\0242\006\020\025\032\0020\026J\026\020\027\032\0020\0052\006\020\023\032\0020\0242\006\020\025\032\0020\026J(\020\030\032\0020\0312\006\020\032\032\0020\0072\006\020\t\032\0020\n2\006\020\013\032\0020\f2\006\020\033\032\0020\034H\002J\020\020\035\032\0020\0072\006\020\036\032\0020\007H\002R\016\020\037\032\0020 XT¢\006\002\n\000R\016\020!\032\0020 XT¢\006\002\n\000R\016\020\"\032\0020 XT¢\006\002\n\000R\016\020#\032\0020 XT¢\006\002\n\000R\016\020$\032\0020\034XT¢\006\002\n\000R\016\020%\032\0020&X\004¢\006\002\n\000R\016\020'\032\0020&X\004¢\006\002\n\000R\016\020(\032\0020&X\004¢\006\002\n\000R\016\020)\032\0020 XT¢\006\002\n\000R\016\020*\032\0020 XT¢\006\002\n\000¨\006+"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "sessionId", "", "initialUrl", "private", "", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "configuration", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionConfiguration;", "dependencies", "Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;", "adopt", "createPayload", "Lkotlinx/serialization/json/JsonObject;", "url", "generation", "", "requireWebUrl", "value", "MAX_FIND_CHARACTERS", "", "MAX_SCRIPT_CHARACTERS", "MAX_PAGE_TEXT_BYTES", "MAX_PAGE_TITLE_CHARACTERS", "MAX_ARTIFACT_BYTES", "OPAQUE_DOWNLOAD_ID", "Lkotlin/text/Regex;", "ARTIFACT_TOKEN", "SHA256", "MIN_ZOOM_PERCENT", "MAX_ZOOM_PERCENT", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static WebView2BrowserSession create(WebView2SessionConfiguration param1WebView2SessionConfiguration, WebView2SessionDependencies param1WebView2SessionDependencies) {
      String str;
      Intrinsics.checkNotNullParameter(param1WebView2SessionConfiguration, "configuration");
      Intrinsics.checkNotNullParameter(param1WebView2SessionDependencies, "dependencies");
      if (!(((!StringsKt.isBlank(param1WebView2SessionConfiguration.getSessionId())) && param1WebView2SessionConfiguration.getSessionId().length() <= 128) ? 1 : 0)) {
        str = "Session identifier is invalid.";
        throw new IllegalArgumentException(str.toString());
      } 
      return new WebView2BrowserSession((WebView2SessionConfiguration)str, param1WebView2SessionDependencies, (byte)0);
    }
    
    private final String requireWebUrl(String param1String) {
      Companion companion = this;
      try {
        object1 = Result.constructor-impl(new URI(param1String));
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
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\r\b\002\030\0002\0020\001B/\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\006\020\b\032\0020\005¢\006\004\b\t\020\nR\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\017\020\016R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\020\020\016R\021\020\b\032\0020\005¢\006\b\n\000\032\004\b\021\020\016¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "Lcom/aibrowser/desktop/engine/DesktopSensitiveTarget;", "owner", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "generation", "", "revision", "nativeSessionId", "documentId", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;JJJJ)V", "getOwner", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;", "getGeneration", "()J", "getRevision", "getNativeSessionId", "getDocumentId", "AI Browser:desktop-app"})
  private static final class PromptTarget implements DesktopSensitiveTarget {
    private final WebView2BrowserSession owner;
    
    private final long generation;
    
    private final long revision;
    
    private final long nativeSessionId;
    
    private final long documentId;
    
    public PromptTarget(WebView2BrowserSession param1WebView2BrowserSession, long param1Long1, long param1Long2, long param1Long3, long param1Long4) {
      this.owner = param1WebView2BrowserSession;
      this.generation = param1Long1;
      this.revision = param1Long2;
      this.nativeSessionId = param1Long3;
      this.documentId = param1Long4;
    }
    
    public final WebView2BrowserSession getOwner() {
      return this.owner;
    }
    
    public final long getGeneration() {
      return this.generation;
    }
    
    public final long getRevision() {
      return this.revision;
    }
    
    public final long getNativeSessionId() {
      return this.nativeSessionId;
    }
    
    public final long getDocumentId() {
      return this.documentId;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\020\013\n\002\b\007\b\002\030\0002\0020\001B\025\022\f\020\002\032\b\022\004\022\0020\0040\003¢\006\004\b\005\020\006J\006\020\020\032\0020\004J\006\020\021\032\0020\004R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\034\020\t\032\020\022\f\022\n \f*\004\030\0010\0130\0130\nX\004¢\006\002\n\000R\021\020\r\032\0020\0138F¢\006\006\032\004\b\016\020\017¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "", "revoke", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "acknowledgement", "Ljava/util/concurrent/FutureTask;", "", "kotlin.jvm.PlatformType", "invalidating", "getInvalidating", "()Z", "requestInvalidation", "invalidate", "AI Browser:desktop-app"})
  private static final class SensitiveHandoff {
    private final Function0<Unit> revoke;
    
    private final AtomicBoolean started;
    
    private final FutureTask<Boolean> acknowledgement;
    
    public SensitiveHandoff(Function0<Unit> param1Function0) {
      this.revoke = param1Function0;
      this.started = new AtomicBoolean();
      this.acknowledgement = new FutureTask<>(this::acknowledgement$lambda$0);
    }
    
    public final boolean getInvalidating() {
      return (this.started.get() && !this.acknowledgement.isDone());
    }
    
    public final void requestInvalidation() {
      this.started.set(true);
    }
    
    public final void invalidate() {
      requestInvalidation();
      this.acknowledgement.run();
      Intrinsics.checkNotNullExpressionValue(this.acknowledgement.get(2L, TimeUnit.SECONDS), "get(...)");
      if (!this.acknowledgement.get(2L, TimeUnit.SECONDS).booleanValue())
        throw new IllegalStateException("Check failed."); 
    }
    
    private static final Boolean acknowledgement$lambda$0(SensitiveHandoff param1SensitiveHandoff) {
      param1SensitiveHandoff.revoke.invoke();
      return Boolean.TRUE;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\r\n\002\030\002\n\002\020\013\n\002\b\013\n\002\030\002\n\002\b\005\b\004\030\0002\0020\001B1\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\007\022\006\020\t\032\0020\007¢\006\004\b\n\020\013J\006\020%\032\0020\026J\006\020&\032\0020\026R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\016\020\017R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\020\020\021R\021\020\b\032\0020\007¢\006\b\n\000\032\004\b\022\020\021R\021\020\t\032\0020\007¢\006\b\n\000\032\004\b\023\020\021R\027\020\024\032\b\022\004\022\0020\0260\025¢\006\b\n\000\032\004\b\027\020\030R\032\020\031\032\0020\026X\016¢\006\016\n\000\032\004\b\032\020\033\"\004\b\034\020\035R\032\020\036\032\0020\026X\016¢\006\016\n\000\032\004\b\037\020\033\"\004\b \020\035R\021\020!\032\0020\"¢\006\b\n\000\032\004\b#\020$¨\006'"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;", "", "request", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "job", "Lkotlinx/coroutines/Job;", "privacyEpoch", "", "documentGeneration", "targetGeneration", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;Lkotlinx/coroutines/Job;JJJ)V", "getRequest", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "getJob", "()Lkotlinx/coroutines/Job;", "getPrivacyEpoch", "()J", "getDocumentGeneration", "getTargetGeneration", "completion", "Lkotlinx/coroutines/CompletableDeferred;", "", "getCompletion", "()Lkotlinx/coroutines/CompletableDeferred;", "cancelled", "getCancelled", "()Z", "setCancelled", "(Z)V", "handedOff", "getHandedOff", "setHandedOff", "handoff", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "getHandoff", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "locallyCurrent", "current", "AI Browser:desktop-app"})
  private final class SensitiveScriptOperation {
    private final WebView2BrowserSession.SensitiveScriptRequest request;
    
    private final Job job;
    
    private final long privacyEpoch;
    
    private final long documentGeneration;
    
    private final long targetGeneration;
    
    private final CompletableDeferred<Boolean> completion;
    
    private boolean cancelled;
    
    private boolean handedOff;
    
    private final WebView2BrowserSession.SensitiveHandoff handoff;
    
    public SensitiveScriptOperation(WebView2BrowserSession this$0, WebView2BrowserSession.SensitiveScriptRequest param1SensitiveScriptRequest, Job param1Job, long param1Long1, long param1Long2, long param1Long3) {
      // Byte code:
      //   0: aload_2
      //   1: ldc 'request'
      //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
      //   6: aload_0
      //   7: aload_1
      //   8: putfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   11: aload_0
      //   12: invokespecial <init> : ()V
      //   15: aload_0
      //   16: aload_2
      //   17: putfield request : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;
      //   20: aload_0
      //   21: aload_3
      //   22: putfield job : Lkotlinx/coroutines/Job;
      //   25: aload_0
      //   26: lload #4
      //   28: putfield privacyEpoch : J
      //   31: aload_0
      //   32: lload #6
      //   34: putfield documentGeneration : J
      //   37: aload_0
      //   38: lload #8
      //   40: putfield targetGeneration : J
      //   43: aload_0
      //   44: aconst_null
      //   45: iconst_1
      //   46: invokestatic CompletableDeferred$default$17173d20 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableDeferred;
      //   49: putfield completion : Lkotlinx/coroutines/CompletableDeferred;
      //   52: aload_0
      //   53: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff
      //   56: dup
      //   57: aload_0
      //   58: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   61: aload_0
      //   62: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;)Lkotlin/jvm/functions/Function0;
      //   67: invokespecial <init> : (Lkotlin/jvm/functions/Function0;)V
      //   70: putfield handoff : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;
      //   73: return
    }
    
    public final WebView2BrowserSession.SensitiveScriptRequest getRequest() {
      return this.request;
    }
    
    public final long getDocumentGeneration() {
      return this.documentGeneration;
    }
    
    public final CompletableDeferred<Boolean> getCompletion() {
      return this.completion;
    }
    
    public final boolean getCancelled() {
      return this.cancelled;
    }
    
    public final void setCancelled(boolean param1Boolean) {
      this.cancelled = true;
    }
    
    public final boolean getHandedOff() {
      return this.handedOff;
    }
    
    public final void setHandedOff(boolean param1Boolean) {
      this.handedOff = true;
    }
    
    public final WebView2BrowserSession.SensitiveHandoff getHandoff() {
      return this.handoff;
    }
    
    public final boolean locallyCurrent() {
      // Byte code:
      //   0: aload_0
      //   1: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   4: invokestatic access$getClosed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
      //   7: invokevirtual get : ()Z
      //   10: ifne -> 59
      //   13: aload_0
      //   14: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   17: invokestatic access$getSensitiveRevocationFailed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
      //   20: invokevirtual get : ()Z
      //   23: ifne -> 59
      //   26: aload_0
      //   27: getfield job : Lkotlinx/coroutines/Job;
      //   30: dup
      //   31: ifnull -> 50
      //   34: invokeinterface isActive : ()Z
      //   39: ifne -> 46
      //   42: iconst_1
      //   43: goto -> 52
      //   46: iconst_0
      //   47: goto -> 52
      //   50: pop
      //   51: iconst_0
      //   52: ifne -> 59
      //   55: iconst_1
      //   56: goto -> 60
      //   59: iconst_0
      //   60: istore_1
      //   61: aload_0
      //   62: getfield privacyEpoch : J
      //   65: aload_0
      //   66: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   69: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   72: invokevirtual getEpoch : ()J
      //   75: lcmp
      //   76: ifne -> 101
      //   79: aload_0
      //   80: getfield documentGeneration : J
      //   83: aload_0
      //   84: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   87: invokestatic access$getGeneration$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
      //   90: invokevirtual get : ()J
      //   93: lcmp
      //   94: ifne -> 101
      //   97: iconst_1
      //   98: goto -> 102
      //   101: iconst_0
      //   102: istore_2
      //   103: aload_0
      //   104: getfield request : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;
      //   107: invokevirtual getPrompt : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;
      //   110: invokevirtual getRevision : ()J
      //   113: aload_0
      //   114: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   117: invokestatic access$getPromptTargetRevision$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
      //   120: invokevirtual get : ()J
      //   123: lcmp
      //   124: ifne -> 149
      //   127: aload_0
      //   128: getfield targetGeneration : J
      //   131: aload_0
      //   132: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   135: invokestatic access$getSensitiveTarget$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
      //   138: invokevirtual get : ()J
      //   141: lcmp
      //   142: ifne -> 149
      //   145: iconst_1
      //   146: goto -> 150
      //   149: iconst_0
      //   150: istore_3
      //   151: iload_1
      //   152: ifeq -> 165
      //   155: iload_2
      //   156: ifeq -> 165
      //   159: iload_3
      //   160: ifeq -> 165
      //   163: iconst_1
      //   164: ireturn
      //   165: iconst_0
      //   166: ireturn
    }
    
    public final boolean current() {
      return (!this.this$0.privacy.getPermitsAttachment() || !locallyCurrent()) ? false : (!((Boolean)this.request.isCurrent().invoke()).booleanValue() ? false : ((locallyCurrent() && this.this$0.privacy.getPermitsAttachment())));
    }
    
    private static final Unit handoff$lambda$0(WebView2BrowserSession param1WebView2BrowserSession, SensitiveScriptOperation param1SensitiveScriptOperation) {
      WebView2BrowserSession.access$revokeSensitiveAccess(param1WebView2BrowserSession, param1SensitiveScriptOperation.request.getOnCancellation());
      return Unit.INSTANCE;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\020\002\n\000\n\002\020\013\n\002\b\022\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B;\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\f\020\007\032\b\022\004\022\0020\t0\b\022\f\020\n\032\b\022\004\022\0020\0130\b¢\006\004\b\f\020\rJ\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\005HÆ\003J\t\020\027\032\0020\005HÆ\003J\017\020\030\032\b\022\004\022\0020\t0\bHÆ\003J\017\020\031\032\b\022\004\022\0020\0130\bHÆ\003JG\020\032\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\016\b\002\020\007\032\b\022\004\022\0020\t0\b2\016\b\002\020\n\032\b\022\004\022\0020\0130\bHÆ\001J\024\020\033\032\0020\0132\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\036HÖ\004J\n\020\037\032\0020\005HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\016\020\017R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\020\020\021R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\022\020\021R\027\020\007\032\b\022\004\022\0020\t0\b¢\006\b\n\000\032\004\b\023\020\024R\027\020\n\032\b\022\004\022\0020\0130\b¢\006\b\n\000\032\004\b\n\020\024¨\006 "}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "", "prompt", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "script", "", "origin", "onCancellation", "Lkotlin/Function0;", "", "isCurrent", "", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getPrompt", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "getScript", "()Ljava/lang/String;", "getOrigin", "getOnCancellation", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
  private static final class SensitiveScriptRequest {
    private final WebView2BrowserSession.PromptTarget prompt;
    
    private final String script;
    
    private final String origin;
    
    private final Function0<Unit> onCancellation;
    
    private final Function0<Boolean> isCurrent;
    
    public SensitiveScriptRequest(WebView2BrowserSession.PromptTarget param1PromptTarget, String param1String1, String param1String2, Function0<Unit> param1Function0, Function0<Boolean> param1Function01) {
      this.prompt = param1PromptTarget;
      this.script = param1String1;
      this.origin = param1String2;
      this.onCancellation = param1Function0;
      this.isCurrent = param1Function01;
    }
    
    public final WebView2BrowserSession.PromptTarget getPrompt() {
      return this.prompt;
    }
    
    public final String getScript() {
      return this.script;
    }
    
    public final String getOrigin() {
      return this.origin;
    }
    
    public final Function0<Unit> getOnCancellation() {
      return this.onCancellation;
    }
    
    public final Function0<Boolean> isCurrent() {
      return this.isCurrent;
    }
    
    public final String toString() {
      return "SensitiveScriptRequest(prompt=" + this.prompt + ", script=" + this.script + ", origin=" + this.origin + ", onCancellation=" + this.onCancellation + ", isCurrent=" + this.isCurrent + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = (i = (i = (i = this.prompt.hashCode()) * 31 + this.script.hashCode()) * 31 + this.origin.hashCode()) * 31 + this.onCancellation.hashCode()) * 31 + this.isCurrent.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof SensitiveScriptRequest))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.prompt, ((SensitiveScriptRequest)param1Object).prompt) ? false : (!Intrinsics.areEqual(this.script, ((SensitiveScriptRequest)param1Object).script) ? false : (!Intrinsics.areEqual(this.origin, ((SensitiveScriptRequest)param1Object).origin) ? false : (!Intrinsics.areEqual(this.onCancellation, ((SensitiveScriptRequest)param1Object).onCancellation) ? false : (!!Intrinsics.areEqual(this.isCurrent, ((SensitiveScriptRequest)param1Object).isCurrent)))));
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\030\002\n\002\020\013\n\002\b\013\b\004\030\0002\0020\001B7\022\b\020\002\032\004\030\0010\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\f\020\b\032\b\022\004\022\0020\n0\t¢\006\004\b\013\020\fJ\006\020\024\032\0020\nR\023\020\002\032\004\030\0010\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\017\020\020R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\021\020\020R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\022\020\020R\027\020\b\032\b\022\004\022\0020\n0\t¢\006\b\n\000\032\004\b\b\020\023¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;", "", "job", "Lkotlinx/coroutines/Job;", "privacyEpoch", "", "documentGeneration", "targetRevision", "isCurrent", "Lkotlin/Function0;", "", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlinx/coroutines/Job;JJJLkotlin/jvm/functions/Function0;)V", "getJob", "()Lkotlinx/coroutines/Job;", "getPrivacyEpoch", "()J", "getDocumentGeneration", "getTargetRevision", "()Lkotlin/jvm/functions/Function0;", "current", "AI Browser:desktop-app"})
  private final class SensitiveTargetAdmission {
    private final Job job;
    
    private final long privacyEpoch;
    
    private final long documentGeneration;
    
    private final long targetRevision;
    
    private final Function0<Boolean> isCurrent;
    
    public SensitiveTargetAdmission(Job param1Job, long param1Long1, long param1Long2, long param1Long3, Function0<Boolean> param1Function0) {
      this.job = param1Job;
      this.privacyEpoch = param1Long1;
      this.documentGeneration = param1Long2;
      this.targetRevision = param1Long3;
      this.isCurrent = param1Function0;
    }
    
    public final long getDocumentGeneration() {
      return this.documentGeneration;
    }
    
    public final long getTargetRevision() {
      return this.targetRevision;
    }
    
    public final boolean current() {
      // Byte code:
      //   0: aload_0
      //   1: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   4: invokestatic access$getClosed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
      //   7: invokevirtual get : ()Z
      //   10: ifne -> 59
      //   13: aload_0
      //   14: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   17: invokestatic access$getSensitiveRevocationFailed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
      //   20: invokevirtual get : ()Z
      //   23: ifne -> 59
      //   26: aload_0
      //   27: getfield job : Lkotlinx/coroutines/Job;
      //   30: dup
      //   31: ifnull -> 50
      //   34: invokeinterface isActive : ()Z
      //   39: ifne -> 46
      //   42: iconst_1
      //   43: goto -> 52
      //   46: iconst_0
      //   47: goto -> 52
      //   50: pop
      //   51: iconst_0
      //   52: ifne -> 59
      //   55: iconst_1
      //   56: goto -> 60
      //   59: iconst_0
      //   60: istore_1
      //   61: aload_0
      //   62: getfield targetRevision : J
      //   65: lconst_0
      //   66: lcmp
      //   67: ifle -> 105
      //   70: aload_0
      //   71: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   74: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   77: invokevirtual getPermitsAttachment : ()Z
      //   80: ifeq -> 105
      //   83: aload_0
      //   84: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   87: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   90: invokevirtual getEpoch : ()J
      //   93: aload_0
      //   94: getfield privacyEpoch : J
      //   97: lcmp
      //   98: ifne -> 105
      //   101: iconst_1
      //   102: goto -> 106
      //   105: iconst_0
      //   106: istore_2
      //   107: iload_1
      //   108: ifeq -> 115
      //   111: iload_2
      //   112: ifne -> 117
      //   115: iconst_0
      //   116: ireturn
      //   117: aload_0
      //   118: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   121: invokestatic access$getGeneration$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
      //   124: invokevirtual get : ()J
      //   127: aload_0
      //   128: getfield documentGeneration : J
      //   131: lcmp
      //   132: ifne -> 157
      //   135: aload_0
      //   136: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   139: invokestatic access$getPromptTargetRevision$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
      //   142: invokevirtual get : ()J
      //   145: aload_0
      //   146: getfield targetRevision : J
      //   149: lcmp
      //   150: ifne -> 157
      //   153: iconst_1
      //   154: goto -> 158
      //   157: iconst_0
      //   158: dup
      //   159: istore_1
      //   160: ifeq -> 183
      //   163: aload_0
      //   164: getfield isCurrent : Lkotlin/jvm/functions/Function0;
      //   167: invokeinterface invoke : ()Ljava/lang/Object;
      //   172: checkcast java/lang/Boolean
      //   175: invokevirtual booleanValue : ()Z
      //   178: ifeq -> 183
      //   181: iconst_1
      //   182: ireturn
      //   183: iconst_0
      //   184: ireturn
    }
  }
  
  @DebugMetadata(f = "AI", l = {470}, nl = {470}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"operation", "$this$awaitSensitiveScript_u24lambda_u240"}, m = "awaitSensitiveScript", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$awaitSensitiveScript$1 extends ContinuationImpl {
    WebView2BrowserSession.SensitiveScriptOperation L$0$5f790d9c;
    
    Object L$1;
    
    int label;
    
    WebView2BrowserSession$awaitSensitiveScript$1(Continuation<? super WebView2BrowserSession$awaitSensitiveScript$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.access$awaitSensitiveScript(WebView2BrowserSession.this, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {553}, nl = {865}, i = {0, 0, 0}, s = {"L$0", "L$1", "Z$0"}, n = {"admission", "completion", "enqueued"}, m = "captureAdmittedSensitiveTarget", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$captureAdmittedSensitiveTarget$1 extends ContinuationImpl {
    WebView2BrowserSession.SensitiveTargetAdmission L$0$5f790d9c;
    
    Object L$1;
    
    boolean Z$0;
    
    int label;
    
    WebView2BrowserSession$captureAdmittedSensitiveTarget$1(Continuation<? super WebView2BrowserSession$captureAdmittedSensitiveTarget$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.access$captureAdmittedSensitiveTarget(WebView2BrowserSession.this, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {550}, nl = {550}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private int label;
    
    WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1(CompletableDeferred<DesktopSensitiveTarget> param1CompletableDeferred, WebView2BrowserSession.SensitiveTargetAdmission param1SensitiveTargetAdmission, Continuation<? super WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<DesktopSensitiveTarget> param1Object) {
      WebView2BrowserSession.SensitiveTargetAdmission sensitiveTargetAdmission;
      CompletableDeferred<DesktopSensitiveTarget> completableDeferred;
      Object<DesktopSensitiveTarget> object;
      Object object1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = (Object<DesktopSensitiveTarget>)WebView2BrowserSession.this;
          sensitiveTargetAdmission = this.$admission;
          try {
            this.L$0 = SpillingKt.nullOutSpilledVariable(object);
            this.label = 1;
            if ((object = param1Object).requestSensitiveTarget(sensitiveTargetAdmission, (Continuation<? super DesktopSensitiveTarget>)this) == object1)
              return object1; 
            object = (Object<DesktopSensitiveTarget>)Result.constructor-impl((object = param1Object).requestSensitiveTarget(sensitiveTargetAdmission, (Continuation<? super DesktopSensitiveTarget>)this));
          } catch (Throwable throwable) {
            object = (Object<DesktopSensitiveTarget>)Result.constructor-impl(ResultKt.createFailure(throwable));
          } 
          param1Object = (Object<DesktopSensitiveTarget>)(param1Object = object);
          completableDeferred = this.$completion;
          object = (Object<DesktopSensitiveTarget>)this.$completion;
          if (Result.exceptionOrNull-impl(param1Object) == null) {
            Result.exceptionOrNull-impl(param1Object);
            DesktopSensitiveTarget desktopSensitiveTarget = (DesktopSensitiveTarget)param1Object;
            completableDeferred.complete(desktopSensitiveTarget);
          } else {
            object.completeExceptionally((Throwable)param1Object);
          } 
          return Unit.INSTANCE;
        case 1:
          (WebView2BrowserSession)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          object = (Object<DesktopSensitiveTarget>)Result.constructor-impl(param1Object);
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$captureAdmittedSensitiveTarget$enqueued$1(this.$completion, this.$admission, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {591}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$close$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$close$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserSession$close$1(Continuation<? super WebView2BrowserSession$close$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      WebView2CommandTransport webView2CommandTransport;
      String str1;
      String str2;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = new JsonObjectBuilder();
          str2 = WebView2BrowserSession.this.sessionId;
          str1 = "destroy-session";
          webView2CommandTransport = WebView2BrowserSession.this.transport;
          this.label = 1;
          return (webView2CommandTransport.request(str1, str2, param1Object.build(), (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$close$1((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {613}, nl = {614}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueue$admitted$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$enqueue$admitted$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2BrowserSession$enqueue$admitted$1(String param1String, JsonObject param1JsonObject, Continuation<? super WebView2BrowserSession$enqueue$admitted$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (!WebView2BrowserSession.this.privacyRetired && WebView2BrowserSession.this.transport.request(this.$type, WebView2BrowserSession.this.sessionId, this.$payload, (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$enqueue$admitted$1(this.$type, this.$payload, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {642}, nl = {642}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueArtifact$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$enqueueArtifact$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private Function1 L$1$5f790d9c;
    
    private int label;
    
    WebView2BrowserSession$enqueueArtifact$2(WebView2BrowserSession param1WebView2BrowserSession, String param1String1, String param1String2, Path param1Path, Continuation<? super WebView2BrowserSession$enqueueArtifact$2> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object1;
      String str1;
      String str2;
      Path path;
      Function1<Result<? extends Path>, Unit> function1;
      Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = WebView2BrowserSession.this;
          str1 = this.$type;
          str2 = this.$extension;
          path = this.$destination;
          function1 = this.$completion;
          try {
            this.L$0 = SpillingKt.nullOutSpilledVariable(param1Object);
            this.L$1$5f790d9c = function1;
            this.label = 1;
            if ((param1Object = param1Object).transferArtifact(str1, str2, path, (Continuation<? super Path>)this) == object2)
              return object2; 
            param1Object = Result.constructor-impl((param1Object = param1Object).transferArtifact(str1, str2, path, (Continuation<? super Path>)this));
          } catch (Throwable throwable) {
            object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
          } 
          function1.invoke(Result.box-impl(object1));
          return Unit.INSTANCE;
        case 1:
          function1 = this.L$1$5f790d9c;
          (WebView2BrowserSession)this.L$0;
          ResultKt.throwOnFailure(object1);
          object1 = Result.constructor-impl(object1);
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$enqueueArtifact$2(WebView2BrowserSession.this, this.$type, this.$extension, this.$destination, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {628}, nl = {628}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueResult$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$enqueueResult$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private Function1 L$1$5f790d9c;
    
    private Function1 L$2$5f790d9c;
    
    private int label;
    
    WebView2BrowserSession$enqueueResult$2(WebView2BrowserSession param1WebView2BrowserSession, Function1<? super JsonObject, ? extends T> param1Function11, String param1String, JsonObject param1JsonObject, Continuation<? super WebView2BrowserSession$enqueueResult$2> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object1;
      Function1<JsonObject, T> function1;
      String str;
      JsonObject jsonObject;
      Function1<Result<? extends T>, Unit> function11;
      Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = WebView2BrowserSession.this;
          function1 = this.$transform;
          str = this.$type;
          jsonObject = this.$payload;
          function11 = this.$completion;
          try {
            param1Object = param1Object;
            function1 = function1;
            this.L$0 = SpillingKt.nullOutSpilledVariable(param1Object);
            this.L$1$5f790d9c = function1;
            this.L$2$5f790d9c = function11;
            this.label = 1;
            if (((WebView2BrowserSession)param1Object).transport.request(str, ((WebView2BrowserSession)param1Object).sessionId, jsonObject, (Continuation<? super JsonObject>)this) == object2)
              return object2; 
            param1Object = Result.constructor-impl(function1.invoke(((WebView2BrowserSession)param1Object).transport.request(str, ((WebView2BrowserSession)param1Object).sessionId, jsonObject, (Continuation<? super JsonObject>)this)));
          } catch (Throwable throwable) {
            object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
          } 
          function11.invoke(Result.box-impl(object1));
          return Unit.INSTANCE;
        case 1:
          function11 = this.L$2$5f790d9c;
          function1 = this.L$1$5f790d9c;
          (WebView2BrowserSession)this.L$0;
          ResultKt.throwOnFailure(object1);
          object1 = Result.constructor-impl(function1.invoke(object1));
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$enqueueResult$2(WebView2BrowserSession.this, this.$transform, this.$type, this.$payload, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {420}, nl = {420}, i = {0}, s = {"L$0"}, n = {"$this$invokeSuspend_u24lambda_u240"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueSensitiveScript$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$enqueueSensitiveScript$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private int label;
    
    WebView2BrowserSession$enqueueSensitiveScript$1(WebView2BrowserSession.SensitiveScriptOperation param1SensitiveScriptOperation, Continuation<? super WebView2BrowserSession$enqueueSensitiveScript$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<Boolean> param1Object) {
      WebView2BrowserSession.SensitiveScriptOperation sensitiveScriptOperation;
      CompletableDeferred<Boolean> completableDeferred;
      Object<Boolean> object;
      Object object1 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = (Object<Boolean>)WebView2BrowserSession.this;
          sensitiveScriptOperation = this.$operation;
          try {
            this.L$0 = SpillingKt.nullOutSpilledVariable(object);
            this.label = 1;
            if ((object = param1Object).performSensitiveScript(sensitiveScriptOperation, (Continuation<? super Boolean>)this) == object1)
              return object1; 
            object = (Object<Boolean>)Result.constructor-impl(Boxing.boxBoolean(((Boolean)(object = param1Object).performSensitiveScript(sensitiveScriptOperation, (Continuation<? super Boolean>)this)).booleanValue()));
          } catch (Throwable throwable) {
            object = (Object<Boolean>)Result.constructor-impl(ResultKt.createFailure(throwable));
          } 
          param1Object = (Object<Boolean>)(param1Object = object);
          completableDeferred = this.$operation.getCompletion();
          object = (Object<Boolean>)this.$operation.getCompletion();
          if (Result.exceptionOrNull-impl(param1Object) == null) {
            Result.exceptionOrNull-impl(param1Object);
            boolean bool = ((Boolean)param1Object).booleanValue();
            completableDeferred.complete(Boxing.boxBoolean(bool));
          } else {
            object.completeExceptionally((Throwable)param1Object);
          } 
          return Unit.INSTANCE;
        case 1:
          (WebView2BrowserSession)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          object = (Object<Boolean>)Result.constructor-impl(Boxing.boxBoolean(((Boolean)param1Object).booleanValue()));
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$enqueueSensitiveScript$1(this.$operation, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {738, 746}, nl = {739, 749}, i = {1, 1}, s = {"L$0", "L$1"}, n = {"response", "identity"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueSurfaceCommand$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2BrowserSession$enqueueSurfaceCommand$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private Object L$1;
    
    private int label;
    
    WebView2BrowserSession$enqueueSurfaceCommand$1(WebView2BrowserSession param1WebView2BrowserSession, long param1Long, SurfaceProtocolRequest param1SurfaceProtocolRequest, Continuation<? super WebView2BrowserSession$enqueueSurfaceCommand$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #8
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 465, 0 -> 36, 1 -> 190, 2 -> 441
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   44: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
      //   47: ifeq -> 85
      //   50: aload_0
      //   51: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   54: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   57: invokevirtual getPermitsAttachment : ()Z
      //   60: ifeq -> 81
      //   63: aload_0
      //   64: getfield $issued : J
      //   67: aload_0
      //   68: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   71: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   74: invokevirtual getEpoch : ()J
      //   77: lcmp
      //   78: ifeq -> 85
      //   81: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   84: areturn
      //   85: aload_0
      //   86: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   89: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Focus
      //   92: ifne -> 118
      //   95: aload_0
      //   96: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   99: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible
      //   102: ifeq -> 139
      //   105: aload_0
      //   106: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   109: checkcast com/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible
      //   112: invokevirtual getVisible : ()Z
      //   115: ifeq -> 139
      //   118: aload_0
      //   119: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   122: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   125: aload_0
      //   126: getfield $issued : J
      //   129: invokevirtual canShow : (J)Z
      //   132: ifne -> 139
      //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   138: areturn
      //   139: aload_0
      //   140: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   143: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
      //   146: aload_0
      //   147: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
      //   150: invokevirtual getType : ()Ljava/lang/String;
      //   153: aload_0
      //   154: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
      //   157: invokevirtual getSessionId : ()Ljava/lang/String;
      //   160: aload_0
      //   161: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
      //   164: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
      //   167: aload_0
      //   168: checkcast kotlin/coroutines/Continuation
      //   171: aload_0
      //   172: iconst_1
      //   173: putfield label : I
      //   176: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   181: dup
      //   182: aload #8
      //   184: if_acmpne -> 195
      //   187: aload #8
      //   189: areturn
      //   190: aload_1
      //   191: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   194: aload_1
      //   195: checkcast kotlinx/serialization/json/JsonObject
      //   198: astore_1
      //   199: aload_0
      //   200: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   203: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
      //   206: ifeq -> 461
      //   209: aload_0
      //   210: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   213: aload_1
      //   214: invokestatic access$reportAttachmentRejection : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlinx/serialization/json/JsonObject;)Z
      //   217: ifeq -> 224
      //   220: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   223: areturn
      //   224: new com/aibrowser/desktop/engine/webview2/WebView2PopupIdentity
      //   227: dup
      //   228: aload_1
      //   229: ldc 'hwnd'
      //   231: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
      //   234: checkcast kotlinx/serialization/json/JsonElement
      //   237: dup
      //   238: ifnull -> 268
      //   241: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
      //   244: dup
      //   245: ifnull -> 268
      //   248: invokevirtual getContent : ()Ljava/lang/String;
      //   251: dup
      //   252: ifnull -> 268
      //   255: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
      //   258: dup
      //   259: ifnull -> 268
      //   262: invokevirtual longValue : ()J
      //   265: goto -> 270
      //   268: pop
      //   269: lconst_0
      //   270: aload_1
      //   271: ldc 'processId'
      //   273: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
      //   276: checkcast kotlinx/serialization/json/JsonElement
      //   279: dup
      //   280: ifnull -> 310
      //   283: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
      //   286: dup
      //   287: ifnull -> 310
      //   290: invokevirtual getContent : ()Ljava/lang/String;
      //   293: dup
      //   294: ifnull -> 310
      //   297: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
      //   300: dup
      //   301: ifnull -> 310
      //   304: invokevirtual longValue : ()J
      //   307: goto -> 312
      //   310: pop
      //   311: lconst_0
      //   312: invokespecial <init> : (JJ)V
      //   315: astore_2
      //   316: aload_0
      //   317: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   320: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
      //   323: aload_2
      //   324: aload_0
      //   325: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
      //   328: checkcast com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
      //   331: invokevirtual getHwnd : ()J
      //   334: aload_0
      //   335: getfield $issued : J
      //   338: invokevirtual attached : (Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;JJ)Z
      //   341: ifeq -> 461
      //   344: aload_0
      //   345: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   348: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
      //   351: ldc 'surface-visible'
      //   353: aload_0
      //   354: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
      //   357: invokestatic access$getSessionId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/lang/String;
      //   360: new kotlinx/serialization/json/JsonObjectBuilder
      //   363: dup
      //   364: invokespecial <init> : ()V
      //   367: dup
      //   368: astore_3
      //   369: astore #4
      //   371: astore #7
      //   373: astore #6
      //   375: astore #5
      //   377: aload #4
      //   379: ldc 'visible'
      //   381: iconst_1
      //   382: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   385: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;
      //   388: pop
      //   389: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   392: pop
      //   393: aload #5
      //   395: aload #6
      //   397: aload #7
      //   399: aload_3
      //   400: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
      //   403: aload_0
      //   404: checkcast kotlin/coroutines/Continuation
      //   407: aload_0
      //   408: aload_1
      //   409: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   412: putfield L$0 : Ljava/lang/Object;
      //   415: aload_0
      //   416: aload_2
      //   417: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   420: putfield L$1 : Ljava/lang/Object;
      //   423: aload_0
      //   424: iconst_2
      //   425: putfield label : I
      //   428: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   433: aload #8
      //   435: if_acmpne -> 461
      //   438: aload #8
      //   440: areturn
      //   441: aload_0
      //   442: getfield L$1 : Ljava/lang/Object;
      //   445: checkcast com/aibrowser/desktop/engine/webview2/WebView2PopupIdentity
      //   448: pop
      //   449: aload_0
      //   450: getfield L$0 : Ljava/lang/Object;
      //   453: checkcast kotlinx/serialization/json/JsonObject
      //   456: pop
      //   457: aload_1
      //   458: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   461: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   464: areturn
      //   465: new java/lang/IllegalStateException
      //   468: dup
      //   469: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   471: invokespecial <init> : (Ljava/lang/String;)V
      //   474: athrow
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2BrowserSession$enqueueSurfaceCommand$1(WebView2BrowserSession.this, this.$issued, this.$request, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {360}, nl = {359}, i = {0, 0, 0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, n = {"target", "script", "origin", "onCancellation", "isCurrent", "prompt", "it"}, m = "executeSensitiveScript", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$executeSensitiveScript$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    Object L$5;
    
    Object L$6;
    
    int label;
    
    WebView2BrowserSession$executeSensitiveScript$1(Continuation<? super WebView2BrowserSession$executeSensitiveScript$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.this.executeSensitiveScript(null, null, null, null, null, (Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {426, 431}, nl = {427, 433}, i = {0, 1, 1, 1}, s = {"L$0", "L$0", "L$1", "J$0"}, n = {"operation", "operation", "payload", "nativeEpoch"}, m = "performSensitiveScript", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$performSensitiveScript$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    long J$0;
    
    int label;
    
    WebView2BrowserSession$performSensitiveScript$1(Continuation<? super WebView2BrowserSession$performSensitiveScript$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.this.performSensitiveScript(null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {466}, nl = {-1}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"type", "payload"}, m = "requestAccepted", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$requestAccepted$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    int label;
    
    WebView2BrowserSession$requestAccepted$1(Continuation<? super WebView2BrowserSession$requestAccepted$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.access$requestAccepted(WebView2BrowserSession.this, null, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {435}, nl = {439}, i = {0}, s = {"J$0"}, n = {"documentGeneration"}, m = "requestSensitiveEpoch", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$requestSensitiveEpoch$1 extends ContinuationImpl {
    long J$0;
    
    int label;
    
    WebView2BrowserSession$requestSensitiveEpoch$1(Continuation<? super WebView2BrowserSession$requestSensitiveEpoch$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.access$requestSensitiveEpoch(WebView2BrowserSession.this, 0L, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {558}, nl = {563}, i = {0}, s = {"L$0"}, n = {"admission"}, m = "requestSensitiveTarget", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$requestSensitiveTarget$1 extends ContinuationImpl {
    WebView2BrowserSession.SensitiveTargetAdmission L$0$5f790d9c;
    
    int label;
    
    WebView2BrowserSession$requestSensitiveTarget$1(Continuation<? super WebView2BrowserSession$requestSensitiveTarget$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.this.requestSensitiveTarget(null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {648, 658}, nl = {656, 659}, i = {0, 0, 0, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"type", "extension", "destination", "type", "extension", "destination", "descriptor", "token"}, m = "transferArtifact", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2BrowserSession$transferArtifact$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    int label;
    
    WebView2BrowserSession$transferArtifact$1(Continuation<? super WebView2BrowserSession$transferArtifact$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2BrowserSession.this.transferArtifact(null, null, null, (Continuation)this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */