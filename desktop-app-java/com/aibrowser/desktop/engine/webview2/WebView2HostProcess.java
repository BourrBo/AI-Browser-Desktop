package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopRendererFailure;
import com.aibrowser.desktop.engine.webview2.protocol.RendererBootstrap;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\000\n\002\020\016\n\002\b\004\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\020\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\003\n\002\b\002\n\002\020\013\n\002\b\002\n\002\020\022\n\002\b\003\n\002\030\002\n\000\b\001\030\000 62\0060\001j\002`\002:\00256BW\022\006\020\003\032\0020\004\022\b\b\002\020\005\032\0020\006\022\b\b\002\020\007\032\0020\b\022\b\b\002\020\t\032\0020\n\022\016\b\002\020\013\032\b\022\004\022\0020\r0\f\022\016\b\002\020\016\032\b\022\004\022\0020\0170\f\022\b\b\002\020\020\032\0020\r¢\006\004\b\021\020\022J\r\020\036\032\0020\037H\000¢\006\002\b J\006\020!\032\0020\"J\026\020#\032\0020\0262\006\020$\032\0020%H@¢\006\002\020&J \020'\032\0020\0372\006\020(\032\0020)2\006\020*\032\0020\0262\006\020$\032\0020%H\002J\032\020+\032\004\030\0010,2\006\020(\032\0020)2\006\020-\032\0020.H\002J\b\020/\032\0020\037H\026J\b\0200\032\00201H\002J\b\0202\032\00201H\002J\f\0203\032\0020\017*\00204H\002R\016\020\003\032\0020\004X\004¢\006\002\n\000R\016\020\005\032\0020\006X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\016\020\t\032\0020\nX\004¢\006\002\n\000R\024\020\013\032\b\022\004\022\0020\r0\fX\004¢\006\002\n\000R\024\020\016\032\b\022\004\022\0020\0170\fX\004¢\006\002\n\000R\016\020\020\032\0020\rX\004¢\006\002\n\000R\020\020\023\032\004\030\0010\024X\016¢\006\002\n\000R\020\020\025\032\004\030\0010\026X\016¢\006\002\n\000R\020\020\027\032\004\030\0010\030X\016¢\006\002\n\000R\016\020\031\032\0020\032X\016¢\006\002\n\000R\024\020\033\032\0020\r8@X\004¢\006\006\032\004\b\034\020\035Ê\001\f\b8\022\b\b9\022\004\b\003\020\000¨\0067"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "runtimeLocator", "Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator;", "processStarter", "Lcom/aibrowser/desktop/engine/webview2/RendererProcessStarter;", "pipeConnector", "Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;", "random", "Ljava/security/SecureRandom;", "parentPid", "Lkotlin/Function0;", "", "handshakeRequestId", "", "startupTimeoutMillis", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator;Lcom/aibrowser/desktop/engine/webview2/RendererProcessStarter;Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "child", "Lcom/aibrowser/desktop/engine/webview2/ContainedRendererProcess;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;", "heartbeat", "Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;", "releaseState", "Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState;", "processId", "getProcessId$AI_Browser_desktop_app", "()J", "terminateForPrivacy", "", "terminateForPrivacy$AI_Browser_desktop_app", "launch", "Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;", "start", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adoptConnection", "process", "Ljava/lang/Process;", "connected", "startupFailureForChildExit", "Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeException;", "cause", "", "close", "releaseExactly", "", "closeConnections", "toHex", "", "ReleaseState", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2HostProcess implements AutoCloseable {
  private final WebView2RuntimeLocator runtimeLocator;
  
  private final RendererProcessStarter processStarter;
  
  private final RendererPipeConnector pipeConnector;
  
  private final SecureRandom random;
  
  private final Function0<Long> parentPid;
  
  private final Function0<String> handshakeRequestId;
  
  private final long startupTimeoutMillis;
  
  private ContainedRendererProcess child;
  
  private WebView2PipeTransport transport;
  
  private RendererHeartbeat heartbeat;
  
  private ReleaseState releaseState;
  
  private WebView2HostProcess(WebView2RuntimeLocator paramWebView2RuntimeLocator, RendererProcessStarter paramRendererProcessStarter, RendererPipeConnector paramRendererPipeConnector, SecureRandom paramSecureRandom, Function0<Long> paramFunction0, Function0<String> paramFunction01, long paramLong) {
    this.runtimeLocator = paramWebView2RuntimeLocator;
    this.processStarter = paramRendererProcessStarter;
    this.pipeConnector = paramRendererPipeConnector;
    this.random = paramSecureRandom;
    this.parentPid = paramFunction0;
    this.handshakeRequestId = paramFunction01;
    this.startupTimeoutMillis = paramLong;
    this.releaseState = ReleaseState.NEVER_LAUNCHED;
  }
  
  public final synchronized long getProcessId$AI_Browser_desktop_app() {
    return (this.child != null) ? this.child.pid() : 0L;
  }
  
  public final synchronized void terminateForPrivacy$AI_Browser_desktop_app() {
    if (!releaseExactly()) {
      String str = "Renderer privacy retirement was not acknowledged; exit and reopen to retry.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  private synchronized LaunchedRenderer launch() {
    if (!((this.releaseState == ReleaseState.NEVER_LAUNCHED) ? 1 : 0)) {
      String str = "Renderer helper has already been launched.";
      throw new IllegalStateException(str.toString());
    } 
    byte[] arrayOfByte2 = new byte[32];
    SecureRandom secureRandom1 = this.random;
    byte[] arrayOfByte4 = arrayOfByte2;
    secureRandom1.nextBytes(arrayOfByte4);
    byte[] arrayOfByte1 = arrayOfByte2;
    byte[] arrayOfByte3 = new byte[16];
    SecureRandom secureRandom2 = this.random;
    null = arrayOfByte3;
    secureRandom2.nextBytes(null);
    arrayOfByte2 = arrayOfByte3;
    Intrinsics.checkNotNullExpressionValue(Base64.getEncoder().encodeToString(arrayOfByte1), "encodeToString(...)");
    RendererBootstrap rendererBootstrap = new RendererBootstrap("ai-browser-" + ArraysKt.joinToString$default(arrayOfByte3 = arrayOfByte2, "", null, null, 0, null, WebView2HostProcess::toHex$lambda$0, 30, null), Base64.getEncoder().encodeToString(arrayOfByte1), ((Number)this.parentPid.invoke()).longValue());
    try {
      Path path = this.runtimeLocator.requirePackagedHelper();
      this.releaseState = ReleaseState.UNCERTAIN;
      ContainedRendererProcess containedRendererProcess = this.processStarter.start(path);
      this.child = containedRendererProcess;
      this.releaseState = ReleaseState.LIVE;
      Object object = this;
      try {
        OutputStreamWriter outputStreamWriter;
        Intrinsics.checkNotNullExpressionValue(containedRendererProcess.getOutputStream(), "getOutputStream(...)");
        OutputStream outputStream = containedRendererProcess.getOutputStream();
        Charset charset = Charsets.UTF_8;
        null = new OutputStreamWriter(outputStream, charset);
        BufferedWriter bufferedWriter = new BufferedWriter(null, 8192);
        charset = null;
        try {
          Json json = (Json)Json.Default;
          RendererBootstrap rendererBootstrap1 = rendererBootstrap;
          json.getSerializersModule();
          BufferedWriter bufferedWriter1;
          (bufferedWriter1 = bufferedWriter).write(json.encodeToString((SerializationStrategy)RendererBootstrap.Companion.serializer(), rendererBootstrap1));
          bufferedWriter1.newLine();
        } catch (Throwable throwable) {
          outputStreamWriter = null = null;
          throw null;
        } finally {
          CloseableKt.closeFinally(bufferedWriter, (Throwable)outputStreamWriter);
        } 
        Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.exceptionOrNull-impl(object = object) != null) {
        object = object = Result.exceptionOrNull-impl(object = object);
        releaseExactly();
        throw new WebView2RuntimeException("Renderer helper rejected its local bootstrap.", object);
      } 
      Result.exceptionOrNull-impl(object = object);
      object = new LaunchedRenderer(containedRendererProcess, rendererBootstrap);
      return (LaunchedRenderer)object;
    } finally {
      ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
    } 
  }
  
  public final Object start(CoroutineScope paramCoroutineScope, Continuation<? super WebView2PipeTransport> paramContinuation) {
    LaunchedRenderer launchedRenderer;
    byte[] arrayOfByte;
    int i;
    Object object1;
    WebView2HostProcess$start$1 webView2HostProcess$start$1;
    if (paramContinuation instanceof WebView2HostProcess$start$1 && ((webView2HostProcess$start$1 = (WebView2HostProcess$start$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      webView2HostProcess$start$1.label -= Integer.MIN_VALUE;
    } else {
      webView2HostProcess$start$1 = new WebView2HostProcess$start$1((Continuation)paramContinuation);
    } 
    null = webView2HostProcess$start$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (webView2HostProcess$start$1.label) {
      case 0:
        ResultKt.throwOnFailure(null);
        launchedRenderer = launch();
        arrayOfByte = Base64.getDecoder().decode(launchedRenderer.getBootstrap().getCredential());
        i = 0;
        try {
          null = this;
          try {
            null = null;
            webView2HostProcess$start$1.L$0$5f790d9c = paramCoroutineScope;
            webView2HostProcess$start$1.L$1$5f790d9c = launchedRenderer;
            webView2HostProcess$start$1.L$2 = arrayOfByte;
            webView2HostProcess$start$1.L$3 = SpillingKt.nullOutSpilledVariable(null);
            webView2HostProcess$start$1.I$0 = 0;
            webView2HostProcess$start$1.label = 1;
            if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new WebView2HostProcess$start$duplex$1$1((WebView2HostProcess)null, launchedRenderer, arrayOfByte, null), (Continuation)webView2HostProcess$start$1) == object2)
              return object2; 
            null = Result.constructor-impl(BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new WebView2HostProcess$start$duplex$1$1((WebView2HostProcess)null, launchedRenderer, arrayOfByte, null), (Continuation)webView2HostProcess$start$1));
          } catch (Throwable throwable) {
            object = Result.constructor-impl(ResultKt.createFailure(throwable));
          } 
          Object object;
          if (Result.exceptionOrNull-impl(object = object) == null) {
            Result.exceptionOrNull-impl(object = object);
          } else {
            object = object;
            startupFailureForChildExit(launchedRenderer.getProcess(), (Throwable)object);
            throw (startupFailureForChildExit(launchedRenderer.getProcess(), (Throwable)object) != null) ? startupFailureForChildExit(launchedRenderer.getProcess(), (Throwable)object) : object;
          } 
          object = Result.exceptionOrNull-impl(object = object);
          object = new WebView2PipeTransport(object.getInput(), object.getOutput(), new WebView2PipeReaderOwner(paramCoroutineScope, null, 2), null, null, 1L, 2L, 24);
          adoptConnection(launchedRenderer.getProcess(), (WebView2PipeTransport)object, paramCoroutineScope);
          i = 1;
          return object;
        } finally {
          Intrinsics.checkNotNull(arrayOfByte);
          ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
          if (!i)
            close(); 
        } 
      case 1:
        i = webView2HostProcess$start$1.I$0;
        (WebView2HostProcess)webView2HostProcess$start$1.L$3;
        arrayOfByte = (byte[])webView2HostProcess$start$1.L$2;
        launchedRenderer = webView2HostProcess$start$1.L$1$5f790d9c;
        paramCoroutineScope = webView2HostProcess$start$1.L$0$5f790d9c;
        ResultKt.throwOnFailure(SYNTHETIC_LOCAL_VARIABLE_5);
        object1 = Result.constructor-impl(SYNTHETIC_LOCAL_VARIABLE_5);
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private final synchronized void adoptConnection(Process paramProcess, WebView2PipeTransport paramWebView2PipeTransport, CoroutineScope paramCoroutineScope) {
    // Byte code:
    //   0: aload_0
    //   1: getfield releaseState : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState;
    //   4: getstatic com/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState.LIVE : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState;
    //   7: if_acmpne -> 18
    //   10: aload_0
    //   11: getfield child : Lcom/aibrowser/desktop/engine/webview2/ContainedRendererProcess;
    //   14: aload_1
    //   15: if_acmpeq -> 35
    //   18: aload_2
    //   19: invokevirtual close : ()V
    //   22: new java/lang/IllegalStateException
    //   25: dup
    //   26: ldc 'Renderer helper closed during startup.'
    //   28: invokevirtual toString : ()Ljava/lang/String;
    //   31: invokespecial <init> : (Ljava/lang/String;)V
    //   34: athrow
    //   35: aload_0
    //   36: aload_2
    //   37: putfield transport : Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;
    //   40: aload_0
    //   41: new com/aibrowser/desktop/engine/webview2/RendererHeartbeat
    //   44: dup
    //   45: aload_3
    //   46: new com/aibrowser/desktop/engine/webview2/WebView2HostProcess$adoptConnection$1
    //   49: dup
    //   50: aload_2
    //   51: aconst_null
    //   52: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;Lkotlin/coroutines/Continuation;)V
    //   55: checkcast kotlin/jvm/functions/Function1
    //   58: aload_2
    //   59: aload_0
    //   60: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lkotlin/jvm/functions/Function1;
    //   65: lconst_0
    //   66: lconst_0
    //   67: bipush #24
    //   69: invokespecial <init> : (Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;JJI)V
    //   72: putfield heartbeat : Lcom/aibrowser/desktop/engine/webview2/RendererHeartbeat;
    //   75: return
  }
  
  private static WebView2RuntimeException startupFailureForChildExit(Process paramProcess, Throwable paramThrowable) {
    try {
      object = Result.constructor-impl(Integer.valueOf(paramProcess.exitValue()));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    if ((object = Result.isFailure-impl(object) ? null : (Integer)object) == null) {
      object = Result.isFailure-impl(object) ? null : (Integer)object;
    } else if ((object = Result.isFailure-impl(object) ? null : (Integer)object).intValue() == 5) {
      return new WebView2RuntimeException(new DesktopRendererFailure(DesktopRendererFailure.Category.RUNTIME_MISSING, false), "Microsoft Edge WebView2 Runtime is unavailable.", paramThrowable);
    } 
    if (object == null) {
    
    } else if (object.intValue() == 2) {
      return new WebView2RuntimeException(new DesktopRendererFailure(DesktopRendererFailure.Category.PROTOCOL_MISMATCH, false), "Renderer components could not authenticate.", paramThrowable);
    } 
    if (object == null) {
    
    } else if (object.intValue() == 3) {
      return new WebView2RuntimeException(new DesktopRendererFailure(DesktopRendererFailure.Category.PROTOCOL_MISMATCH, false), "Renderer components could not authenticate.", paramThrowable);
    } 
    if (object == null) {
    
    } else if (object.intValue() == 4) {
      return new WebView2RuntimeException(new DesktopRendererFailure(DesktopRendererFailure.Category.HELPER_EXITED, true), "Renderer helper stopped during startup.", paramThrowable);
    } 
    return null;
  }
  
  public final synchronized void close() {
    releaseExactly();
  }
  
  private final boolean releaseExactly() {
    if (this.releaseState == ReleaseState.NEVER_LAUNCHED || this.releaseState == ReleaseState.ACKNOWLEDGED_RELEASED) {
      boolean bool3;
      if (!(bool3 = closeConnections()))
        this.releaseState = ReleaseState.UNCERTAIN; 
      return bool3;
    } 
    boolean bool = (this.releaseState == ReleaseState.LIVE) ? true : false;
    this.releaseState = ReleaseState.UNCERTAIN;
    boolean bool1 = closeConnections();
    WebView2HostProcess webView2HostProcess = this;
    try {
      WebView2HostProcess webView2HostProcess1;
      object2 = Result.constructor-impl(Boolean.valueOf(((webView2HostProcess1 = webView2HostProcess).child != null) ? (((webView2HostProcess1 = webView2HostProcess).child.releaseContainment() == true)) : false));
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = Boolean.FALSE;
    boolean bool2 = ((Boolean)(Result.isFailure-impl(object1) ? (Boolean)object2 : (Boolean)object1)).booleanValue();
    if (bool2 = (bool && bool1 && bool2)) {
      this.child = null;
      this.releaseState = ReleaseState.ACKNOWLEDGED_RELEASED;
    } 
    return bool2;
  }
  
  private final boolean closeConnections() {
    Object object = this;
    try {
      if ((object = object).heartbeat != null) {
        (object = object).heartbeat.close();
      } else {
      
      } 
      ((WebView2HostProcess)object).heartbeat = null;
      Object object1 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    boolean bool1 = Result.isSuccess-impl(object);
    object = this;
    try {
      if (((WebView2HostProcess)(object = object)).transport != null) {
        ((WebView2HostProcess)(object = object)).transport.close();
      } else {
      
      } 
      ((WebView2HostProcess)object).transport = null;
      object = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    boolean bool2 = Result.isSuccess-impl(object);
    return (bool1 && bool2);
  }
  
  private static final long _init_$lambda$0() {
    return ProcessHandle.current().pid();
  }
  
  private static final String _init_$lambda$1() {
    Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
    return UUID.randomUUID().toString();
  }
  
  private static final Unit adoptConnection$lambda$0(WebView2PipeTransport paramWebView2PipeTransport, WebView2HostProcess paramWebView2HostProcess, Throwable paramThrowable) {
    Intrinsics.checkNotNullParameter(paramThrowable, "it");
    paramWebView2PipeTransport.reportHelperFailure$AI_Browser_desktop_app();
    paramWebView2HostProcess.close();
    return Unit.INSTANCE;
  }
  
  private static final CharSequence toHex$lambda$0(byte paramByte) {
    String str = "%02x";
    Object[] arrayOfObject;
    (arrayOfObject = new Object[1])[0] = Integer.valueOf(paramByte & 0xFF);
    Intrinsics.checkNotNullExpressionValue(String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length)), "format(...)");
    return String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\002\n\002\020\016\n\000\n\002\020\t\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\bXT¢\006\002\n\000R\016\020\t\032\0020\nXT¢\006\002\n\000R\016\020\013\032\0020\005XT¢\006\002\n\000R\016\020\f\032\0020\005XT¢\006\002\n\000R\016\020\r\032\0020\005XT¢\006\002\n\000R\016\020\016\032\0020\005XT¢\006\002\n\000¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$Companion;", "", "<init>", "()V", "CREDENTIAL_BYTES", "", "PIPE_ENTROPY_BYTES", "PIPE_PREFIX", "", "STARTUP_TIMEOUT_MILLIS", "", "CONFIGURATION_EXIT_CODE", "AUTHENTICATION_EXIT_CODE", "HELPER_FAILURE_EXIT_CODE", "RUNTIME_UNAVAILABLE_EXIT_CODE", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\007\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess$ReleaseState;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER_LAUNCHED", "LIVE", "ACKNOWLEDGED_RELEASED", "UNCERTAIN", "AI Browser:desktop-app"})
  private enum ReleaseState {
    NEVER_LAUNCHED, LIVE, ACKNOWLEDGED_RELEASED, UNCERTAIN;
    
    static {
      ReleaseState[] arrayOfReleaseState;
      (arrayOfReleaseState = new ReleaseState[4])[0] = NEVER_LAUNCHED;
      arrayOfReleaseState[1] = LIVE;
      arrayOfReleaseState[2] = ACKNOWLEDGED_RELEASED;
      arrayOfReleaseState[3] = UNCERTAIN;
      EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfReleaseState));
    }
  }
  
  @DebugMetadata(f = "AI", l = {125}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2HostProcess$adoptConnection$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class WebView2HostProcess$adoptConnection$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2HostProcess$adoptConnection$1(WebView2PipeTransport param1WebView2PipeTransport, Continuation<? super WebView2HostProcess$adoptConnection$1> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      WebView2PipeTransport webView2PipeTransport;
      String str;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = new JsonObjectBuilder();
          str = "heartbeat";
          webView2PipeTransport = this.$connected;
          this.label = 1;
          return (webView2PipeTransport.request(str, null, param1Object.build(), (Continuation<? super JsonObject>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2HostProcess$adoptConnection$1(this.$connected, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {79}, nl = {96}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, n = {"scope", "launched", "credential", "$this$start_u24lambda_u240", "started"}, m = "start", c = "com.aibrowser.desktop.engine.webview2.WebView2HostProcess", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2HostProcess$start$1 extends ContinuationImpl {
    CoroutineScope L$0$5f790d9c;
    
    LaunchedRenderer L$1$5f790d9c;
    
    Object L$2;
    
    Object L$3;
    
    int I$0;
    
    int label;
    
    WebView2HostProcess$start$1(Continuation<? super WebView2HostProcess$start$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2HostProcess.this.start(null, (Continuation<? super WebView2PipeTransport>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {80}, nl = {95}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2HostProcess$start$duplex$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2HostProcess$start$duplex$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object> {
    private int label;
    
    WebView2HostProcess$start$duplex$1$1(WebView2HostProcess param1WebView2HostProcess, LaunchedRenderer param1LaunchedRenderer, byte[] param1ArrayOfbyte, Continuation<? super WebView2HostProcess$start$duplex$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (TimeoutKt.withTimeout(this.$this_runCatching.startupTimeoutMillis, new Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object>(this.$this_runCatching, this.$launched, this.$credential, null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  // Byte code:
                  //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
                  //   3: astore_2
                  //   4: aload_0
                  //   5: getfield label : I
                  //   8: tableswitch default -> 137, 0 -> 32, 1 -> 74
                  //   32: aload_1
                  //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                  //   36: aload_0
                  //   37: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                  //   40: invokestatic access$getPipeConnector$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;
                  //   43: aload_0
                  //   44: getfield $launched : Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;
                  //   47: invokevirtual getBootstrap : ()Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;
                  //   50: invokevirtual getPipeName : ()Ljava/lang/String;
                  //   53: aload_0
                  //   54: checkcast kotlin/coroutines/Continuation
                  //   57: aload_0
                  //   58: iconst_1
                  //   59: putfield label : I
                  //   62: invokeinterface connect : (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                  //   67: dup
                  //   68: aload_2
                  //   69: if_acmpne -> 79
                  //   72: aload_2
                  //   73: areturn
                  //   74: aload_1
                  //   75: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                  //   78: aload_1
                  //   79: checkcast com/aibrowser/desktop/engine/webview2/RendererDuplex
                  //   82: astore_1
                  //   83: getstatic com/aibrowser/desktop/engine/webview2/WebView2Authenticator.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;
                  //   86: aload_1
                  //   87: invokevirtual getInput : ()Ljava/io/InputStream;
                  //   90: aload_1
                  //   91: invokevirtual getOutput : ()Ljava/io/OutputStream;
                  //   94: aload_0
                  //   95: getfield $credential : [B
                  //   98: dup
                  //   99: astore_2
                  //   100: invokestatic checkNotNull : (Ljava/lang/Object;)V
                  //   103: aload_2
                  //   104: aload_0
                  //   105: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                  //   108: invokestatic access$getHandshakeRequestId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lkotlin/jvm/functions/Function0;
                  //   111: invokeinterface invoke : ()Ljava/lang/Object;
                  //   116: checkcast java/lang/String
                  //   119: aconst_null
                  //   120: bipush #16
                  //   122: invokestatic authenticate$default$538cbee1 : (Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;Ljava/io/InputStream;Ljava/io/OutputStream;[BLjava/lang/String;Lkotlinx/serialization/json/Json;I)V
                  //   125: goto -> 135
                  //   128: astore_2
                  //   129: aload_1
                  //   130: invokevirtual close : ()V
                  //   133: aload_2
                  //   134: athrow
                  //   135: aload_1
                  //   136: areturn
                  //   137: new java/lang/IllegalStateException
                  //   140: dup
                  //   141: ldc 'call to 'resume' before 'invoke' with coroutine'
                  //   143: invokespecial <init> : (Ljava/lang/String;)V
                  //   146: athrow
                  // Exception table:
                  //   from	to	target	type
                  //   83	125	128	finally
                }
                
                public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                  return (Continuation)new Function2<>(this.$this_runCatching, this.$launched, this.$credential, (Continuation)param1Continuation);
                }
              }(Continuation)this) == object) ? object : TimeoutKt.withTimeout(this.$this_runCatching.startupTimeoutMillis, new Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object>(this.$this_runCatching, this.$launched, this.$credential, null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  // Byte code:
                  //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
                  //   3: astore_2
                  //   4: aload_0
                  //   5: getfield label : I
                  //   8: tableswitch default -> 137, 0 -> 32, 1 -> 74
                  //   32: aload_1
                  //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                  //   36: aload_0
                  //   37: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                  //   40: invokestatic access$getPipeConnector$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;
                  //   43: aload_0
                  //   44: getfield $launched : Lcom/aibrowser/desktop/engine/webview2/LaunchedRenderer;
                  //   47: invokevirtual getBootstrap : ()Lcom/aibrowser/desktop/engine/webview2/protocol/RendererBootstrap;
                  //   50: invokevirtual getPipeName : ()Ljava/lang/String;
                  //   53: aload_0
                  //   54: checkcast kotlin/coroutines/Continuation
                  //   57: aload_0
                  //   58: iconst_1
                  //   59: putfield label : I
                  //   62: invokeinterface connect : (Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
                  //   67: dup
                  //   68: aload_2
                  //   69: if_acmpne -> 79
                  //   72: aload_2
                  //   73: areturn
                  //   74: aload_1
                  //   75: invokestatic throwOnFailure : (Ljava/lang/Object;)V
                  //   78: aload_1
                  //   79: checkcast com/aibrowser/desktop/engine/webview2/RendererDuplex
                  //   82: astore_1
                  //   83: getstatic com/aibrowser/desktop/engine/webview2/WebView2Authenticator.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;
                  //   86: aload_1
                  //   87: invokevirtual getInput : ()Ljava/io/InputStream;
                  //   90: aload_1
                  //   91: invokevirtual getOutput : ()Ljava/io/OutputStream;
                  //   94: aload_0
                  //   95: getfield $credential : [B
                  //   98: dup
                  //   99: astore_2
                  //   100: invokestatic checkNotNull : (Ljava/lang/Object;)V
                  //   103: aload_2
                  //   104: aload_0
                  //   105: getfield $this_runCatching : Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;
                  //   108: invokestatic access$getHandshakeRequestId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;)Lkotlin/jvm/functions/Function0;
                  //   111: invokeinterface invoke : ()Ljava/lang/Object;
                  //   116: checkcast java/lang/String
                  //   119: aconst_null
                  //   120: bipush #16
                  //   122: invokestatic authenticate$default$538cbee1 : (Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;Ljava/io/InputStream;Ljava/io/OutputStream;[BLjava/lang/String;Lkotlinx/serialization/json/Json;I)V
                  //   125: goto -> 135
                  //   128: astore_2
                  //   129: aload_1
                  //   130: invokevirtual close : ()V
                  //   133: aload_2
                  //   134: athrow
                  //   135: aload_1
                  //   136: areturn
                  //   137: new java/lang/IllegalStateException
                  //   140: dup
                  //   141: ldc 'call to 'resume' before 'invoke' with coroutine'
                  //   143: invokespecial <init> : (Ljava/lang/String;)V
                  //   146: athrow
                  // Exception table:
                  //   from	to	target	type
                  //   83	125	128	finally
                }
                
                public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                  return (Continuation)new Function2<>(this.$this_runCatching, this.$launched, this.$credential, (Continuation)param1Continuation);
                }
              }(Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2HostProcess$start$duplex$1$1(this.$this_runCatching, this.$launched, this.$credential, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2HostProcess.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */