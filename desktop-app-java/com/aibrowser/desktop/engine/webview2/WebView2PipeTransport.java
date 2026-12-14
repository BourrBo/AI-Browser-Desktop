package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopRendererFailure;
import com.aibrowser.desktop.engine.webview2.protocol.MessageKind;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\016\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\004\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\020\002\n\002\b\006\n\002\020\003\n\002\b\006\n\002\020\001\n\002\b\002\n\002\030\002\n\000\b\001\030\000 @2\0020\0012\0060\002j\002`\003:\001@BM\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\t\022\016\b\002\020\n\032\b\022\004\022\0020\f0\013\022\b\b\002\020\r\032\0020\016\022\b\b\002\020\017\032\0020\020\022\b\b\002\020\021\032\0020\020¢\006\004\b\022\020\023J(\020*\032\0020+2\006\020,\032\0020\f2\b\020-\032\004\030\0010\f2\006\020.\032\0020+H@¢\006\002\020/J\b\0200\032\00201H\026J\r\0202\032\00201H\000¢\006\002\b3J\016\0204\032\00201H@¢\006\002\0205J\020\0206\032\0020!2\006\0207\032\00208H\002J\030\0209\032\002012\006\020:\032\0020\0202\006\020;\032\0020\020H\002J\020\020<\032\002012\006\020=\032\0020\027H\002J\b\020>\032\0020?H\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\024\020\n\032\b\022\004\022\0020\f0\013X\004¢\006\002\n\000R\016\020\r\032\0020\016X\004¢\006\002\n\000R\016\020\021\032\0020\020X\004¢\006\002\n\000R \020\024\032\024\022\004\022\0020\f\022\n\022\b\022\004\022\0020\0270\0260\025X\004¢\006\002\n\000R\016\020\030\032\0020\031X\004¢\006\002\n\000R\016\020\032\032\0020\033X\004¢\006\002\n\000R\016\020\034\032\0020\035X\004¢\006\002\n\000R\024\020\036\032\b\022\004\022\0020\0270\037X\004¢\006\002\n\000R\024\020 \032\b\022\004\022\0020!0\037X\004¢\006\002\n\000R\032\020\"\032\b\022\004\022\0020\0270#X\004¢\006\b\n\000\032\004\b$\020%R\032\020&\032\b\022\004\022\0020!0#X\004¢\006\b\n\000\032\004\b'\020%R\016\020(\032\0020)X\004¢\006\002\n\000Ê\001\f\bB\022\b\bC\022\004\b\003\020\000¨\006A"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "readerOwner", "Lcom/aibrowser/desktop/engine/webview2/WebView2PipeReaderOwner;", "requestId", "Lkotlin/Function0;", "", "json", "Lkotlinx/serialization/json/Json;", "initialOutboundSequence", "", "initialInboundSequence", "<init>", "(Ljava/io/InputStream;Ljava/io/OutputStream;Lcom/aibrowser/desktop/engine/webview2/WebView2PipeReaderOwner;Lkotlin/jvm/functions/Function0;Lkotlinx/serialization/json/Json;JJ)V", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "pendingPermits", "Lkotlinx/coroutines/sync/Semaphore;", "envelopeWriter", "Lcom/aibrowser/desktop/engine/webview2/SequencedEnvelopeWriter;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mutableEvents", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "mutableFailures", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "events", "Lkotlinx/coroutines/flow/Flow;", "getEvents", "()Lkotlinx/coroutines/flow/Flow;", "failures", "getFailures", "reader", "Lkotlinx/coroutines/Job;", "request", "Lkotlinx/serialization/json/JsonObject;", "type", "sessionId", "payload", "(Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "reportHelperFailure", "reportHelperFailure$AI_Browser_desktop_app", "readLoop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "classifyFailure", "failure", "", "requireIncreasingSequence", "sequence", "previous", "completeResponse", "envelope", "rejectInboundKind", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2PipeTransport implements WebView2CommandTransport, AutoCloseable {
  private final InputStream input;
  
  private final OutputStream output;
  
  private final Function0<String> requestId;
  
  private final Json json;
  
  private final long initialInboundSequence;
  
  private final ConcurrentHashMap<String, CompletableDeferred<ProtocolEnvelope>> pending;
  
  private final Semaphore pendingPermits;
  
  private final SequencedEnvelopeWriter envelopeWriter;
  
  private final AtomicBoolean closed;
  
  private final MutableSharedFlow<ProtocolEnvelope> mutableEvents;
  
  private final MutableSharedFlow<DesktopRendererFailure> mutableFailures;
  
  private final Flow<ProtocolEnvelope> events;
  
  private final Flow<DesktopRendererFailure> failures;
  
  private final Job reader;
  
  private WebView2PipeTransport(InputStream paramInputStream, OutputStream paramOutputStream, WebView2PipeReaderOwner paramWebView2PipeReaderOwner, Function0<String> paramFunction0, Json paramJson, long paramLong1, long paramLong2) {
    this.input = paramInputStream;
    this.output = paramOutputStream;
    this.requestId = paramFunction0;
    this.json = paramJson;
    this.initialInboundSequence = paramLong2;
    this.pending = new ConcurrentHashMap<>();
    this.pendingPermits = SemaphoreKt.Semaphore$default$495a65ef(128, 0, 2);
    this.envelopeWriter = new SequencedEnvelopeWriter(this.output, this.json, paramLong1);
    this.closed = new AtomicBoolean();
    this.mutableEvents = SharedFlowKt.MutableSharedFlow$default$15f5e743(0, 64, BufferOverflow.DROP_OLDEST, 1);
    this.mutableFailures = SharedFlowKt.MutableSharedFlow$default$15f5e743(1, 1, null, 4);
    this.events = (Flow<ProtocolEnvelope>)this.mutableEvents;
    this.failures = (Flow<DesktopRendererFailure>)this.mutableFailures;
    this.reader = BuildersKt.launch(paramWebView2PipeReaderOwner.getScope(), (CoroutineContext)paramWebView2PipeReaderOwner.getDispatcher(), CoroutineStart.LAZY, new WebView2PipeTransport$reader$1(null));
    this.reader.start();
  }
  
  public final Flow<ProtocolEnvelope> getEvents() {
    return this.events;
  }
  
  public final Flow<DesktopRendererFailure> getFailures() {
    return this.failures;
  }
  
  public final Object request(String paramString1, String paramString2, JsonObject paramJsonObject, Continuation<? super JsonObject> paramContinuation) {
    // Byte code:
    //   0: aload #4
    //   2: instanceof com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$request$1
    //   5: ifeq -> 40
    //   8: aload #4
    //   10: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$request$1
    //   13: dup
    //   14: astore #9
    //   16: getfield label : I
    //   19: ldc -2147483648
    //   21: iand
    //   22: ifeq -> 40
    //   25: aload #9
    //   27: dup
    //   28: getfield label : I
    //   31: ldc -2147483648
    //   33: isub
    //   34: putfield label : I
    //   37: goto -> 52
    //   40: new com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$request$1
    //   43: dup
    //   44: aload_0
    //   45: aload #4
    //   47: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;Lkotlin/coroutines/Continuation;)V
    //   50: astore #9
    //   52: aload #9
    //   54: getfield result : Ljava/lang/Object;
    //   57: astore #8
    //   59: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   62: astore #10
    //   64: aload #9
    //   66: getfield label : I
    //   69: tableswitch default -> 887, 0 -> 104, 1 -> 161, 2 -> 392, 3 -> 519, 4 -> 723
    //   104: aload #8
    //   106: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: getfield pendingPermits : Lkotlinx/coroutines/sync/Semaphore;
    //   113: dup
    //   114: astore #4
    //   116: aload #9
    //   118: dup
    //   119: aload_1
    //   120: putfield L$0 : Ljava/lang/Object;
    //   123: aload #9
    //   125: aload_2
    //   126: putfield L$1 : Ljava/lang/Object;
    //   129: aload #9
    //   131: aload_3
    //   132: putfield L$2 : Ljava/lang/Object;
    //   135: aload #9
    //   137: aload #4
    //   139: putfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   142: aload #9
    //   144: iconst_1
    //   145: putfield label : I
    //   148: invokeinterface acquire$72b156b5 : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport$request$1;)Ljava/lang/Object;
    //   153: aload #10
    //   155: if_acmpne -> 203
    //   158: aload #10
    //   160: areturn
    //   161: aload #9
    //   163: getfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   166: checkcast kotlinx/coroutines/sync/Semaphore
    //   169: astore #4
    //   171: aload #9
    //   173: getfield L$2 : Ljava/lang/Object;
    //   176: checkcast kotlinx/serialization/json/JsonObject
    //   179: astore_3
    //   180: aload #9
    //   182: getfield L$1 : Ljava/lang/Object;
    //   185: checkcast java/lang/String
    //   188: astore_2
    //   189: aload #9
    //   191: getfield L$0 : Ljava/lang/Object;
    //   194: checkcast java/lang/String
    //   197: astore_1
    //   198: aload #8
    //   200: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   203: aload_0
    //   204: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   207: invokevirtual get : ()Z
    //   210: ifne -> 217
    //   213: iconst_1
    //   214: goto -> 218
    //   217: iconst_0
    //   218: ifne -> 238
    //   221: ldc 'Renderer transport is closed.'
    //   223: astore #6
    //   225: new java/lang/IllegalStateException
    //   228: dup
    //   229: aload #6
    //   231: invokevirtual toString : ()Ljava/lang/String;
    //   234: invokespecial <init> : (Ljava/lang/String;)V
    //   237: athrow
    //   238: aload_1
    //   239: checkcast java/lang/CharSequence
    //   242: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   245: ifne -> 252
    //   248: iconst_1
    //   249: goto -> 253
    //   252: iconst_0
    //   253: ifne -> 273
    //   256: ldc 'Renderer command type must not be blank.'
    //   258: astore #6
    //   260: new java/lang/IllegalArgumentException
    //   263: dup
    //   264: aload #6
    //   266: invokevirtual toString : ()Ljava/lang/String;
    //   269: invokespecial <init> : (Ljava/lang/String;)V
    //   272: athrow
    //   273: aload_0
    //   274: getfield requestId : Lkotlin/jvm/functions/Function0;
    //   277: invokeinterface invoke : ()Ljava/lang/Object;
    //   282: checkcast java/lang/String
    //   285: astore #5
    //   287: aconst_null
    //   288: iconst_1
    //   289: invokestatic CompletableDeferred$default$17173d20 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableDeferred;
    //   292: astore #6
    //   294: aload_0
    //   295: getfield pending : Ljava/util/concurrent/ConcurrentHashMap;
    //   298: aload #5
    //   300: aload #6
    //   302: invokevirtual putIfAbsent : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   305: ifnull -> 320
    //   308: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   311: dup
    //   312: ldc 'Duplicate request identifier'
    //   314: aconst_null
    //   315: iconst_2
    //   316: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   319: athrow
    //   320: aload_0
    //   321: getfield envelopeWriter : Lcom/aibrowser/desktop/engine/webview2/SequencedEnvelopeWriter;
    //   324: getstatic com/aibrowser/desktop/engine/webview2/protocol/MessageKind.REQUEST : Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   327: aload #5
    //   329: aload_2
    //   330: aload_1
    //   331: aload_3
    //   332: aload #9
    //   334: dup
    //   335: aload_1
    //   336: putfield L$0 : Ljava/lang/Object;
    //   339: aload #9
    //   341: aload_2
    //   342: putfield L$1 : Ljava/lang/Object;
    //   345: aload #9
    //   347: aload_3
    //   348: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   351: putfield L$2 : Ljava/lang/Object;
    //   354: aload #9
    //   356: aload #4
    //   358: putfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   361: aload #9
    //   363: aload #5
    //   365: putfield L$4 : Ljava/lang/Object;
    //   368: aload #9
    //   370: aload #6
    //   372: putfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   375: aload #9
    //   377: iconst_2
    //   378: putfield label : I
    //   381: invokevirtual write : (Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   384: aload #10
    //   386: if_acmpne -> 454
    //   389: aload #10
    //   391: areturn
    //   392: aload #9
    //   394: getfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   397: checkcast kotlinx/coroutines/CompletableDeferred
    //   400: astore #6
    //   402: aload #9
    //   404: getfield L$4 : Ljava/lang/Object;
    //   407: checkcast java/lang/String
    //   410: astore #5
    //   412: aload #9
    //   414: getfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   417: checkcast kotlinx/coroutines/sync/Semaphore
    //   420: astore #4
    //   422: aload #9
    //   424: getfield L$2 : Ljava/lang/Object;
    //   427: checkcast kotlinx/serialization/json/JsonObject
    //   430: astore_3
    //   431: aload #9
    //   433: getfield L$1 : Ljava/lang/Object;
    //   436: checkcast java/lang/String
    //   439: astore_2
    //   440: aload #9
    //   442: getfield L$0 : Ljava/lang/Object;
    //   445: checkcast java/lang/String
    //   448: astore_1
    //   449: aload #8
    //   451: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   454: aload #6
    //   456: aload #9
    //   458: dup
    //   459: aload_1
    //   460: putfield L$0 : Ljava/lang/Object;
    //   463: aload #9
    //   465: aload_2
    //   466: putfield L$1 : Ljava/lang/Object;
    //   469: aload #9
    //   471: aload_3
    //   472: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   475: putfield L$2 : Ljava/lang/Object;
    //   478: aload #9
    //   480: aload #4
    //   482: putfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   485: aload #9
    //   487: aload #5
    //   489: putfield L$4 : Ljava/lang/Object;
    //   492: aload #9
    //   494: aload #6
    //   496: putfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   499: aload #9
    //   501: iconst_3
    //   502: putfield label : I
    //   505: invokeinterface await : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   510: dup
    //   511: aload #10
    //   513: if_acmpne -> 583
    //   516: aload #10
    //   518: areturn
    //   519: aload #9
    //   521: getfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   524: checkcast kotlinx/coroutines/CompletableDeferred
    //   527: astore #6
    //   529: aload #9
    //   531: getfield L$4 : Ljava/lang/Object;
    //   534: checkcast java/lang/String
    //   537: astore #5
    //   539: aload #9
    //   541: getfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   544: checkcast kotlinx/coroutines/sync/Semaphore
    //   547: astore #4
    //   549: aload #9
    //   551: getfield L$2 : Ljava/lang/Object;
    //   554: checkcast kotlinx/serialization/json/JsonObject
    //   557: astore_3
    //   558: aload #9
    //   560: getfield L$1 : Ljava/lang/Object;
    //   563: checkcast java/lang/String
    //   566: astore_2
    //   567: aload #9
    //   569: getfield L$0 : Ljava/lang/Object;
    //   572: checkcast java/lang/String
    //   575: astore_1
    //   576: aload #8
    //   578: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   581: aload #8
    //   583: checkcast com/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope
    //   586: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
    //   589: astore #7
    //   591: goto -> 830
    //   594: astore #7
    //   596: aload_0
    //   597: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   600: invokevirtual get : ()Z
    //   603: ifne -> 827
    //   606: aload_0
    //   607: astore #8
    //   609: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   612: pop
    //   613: aload #8
    //   615: astore #8
    //   617: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
    //   620: checkcast kotlin/coroutines/CoroutineContext
    //   623: new com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$request$2$3$1
    //   626: dup
    //   627: aload #8
    //   629: aload #5
    //   631: aload_2
    //   632: aload_1
    //   633: aconst_null
    //   634: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    //   637: checkcast kotlin/jvm/functions/Function2
    //   640: aload #9
    //   642: dup
    //   643: aload_1
    //   644: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   647: putfield L$0 : Ljava/lang/Object;
    //   650: aload #9
    //   652: aload_2
    //   653: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   656: putfield L$1 : Ljava/lang/Object;
    //   659: aload #9
    //   661: aload_3
    //   662: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   665: putfield L$2 : Ljava/lang/Object;
    //   668: aload #9
    //   670: aload #4
    //   672: putfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   675: aload #9
    //   677: aload #5
    //   679: putfield L$4 : Ljava/lang/Object;
    //   682: aload #9
    //   684: aload #6
    //   686: putfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   689: aload #9
    //   691: aload #7
    //   693: putfield L$6 : Ljava/lang/Object;
    //   696: aload #9
    //   698: aload #8
    //   700: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   703: putfield L$7 : Ljava/lang/Object;
    //   706: aload #9
    //   708: iconst_4
    //   709: putfield label : I
    //   712: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   715: aload #10
    //   717: if_acmpne -> 804
    //   720: aload #10
    //   722: areturn
    //   723: aload #9
    //   725: getfield L$7 : Ljava/lang/Object;
    //   728: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport
    //   731: pop
    //   732: aload #9
    //   734: getfield L$6 : Ljava/lang/Object;
    //   737: checkcast java/util/concurrent/CancellationException
    //   740: astore #7
    //   742: aload #9
    //   744: getfield L$5$5f790d9c : Lkotlinx/coroutines/CompletableDeferred;
    //   747: checkcast kotlinx/coroutines/CompletableDeferred
    //   750: astore #6
    //   752: aload #9
    //   754: getfield L$4 : Ljava/lang/Object;
    //   757: checkcast java/lang/String
    //   760: astore #5
    //   762: aload #9
    //   764: getfield L$3$5f790d9c : Lkotlinx/coroutines/sync/Semaphore;
    //   767: checkcast kotlinx/coroutines/sync/Semaphore
    //   770: astore #4
    //   772: aload #9
    //   774: getfield L$2 : Ljava/lang/Object;
    //   777: checkcast kotlinx/serialization/json/JsonObject
    //   780: pop
    //   781: aload #9
    //   783: getfield L$1 : Ljava/lang/Object;
    //   786: checkcast java/lang/String
    //   789: pop
    //   790: aload #9
    //   792: getfield L$0 : Ljava/lang/Object;
    //   795: checkcast java/lang/String
    //   798: pop
    //   799: aload #8
    //   801: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   804: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   807: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   810: pop
    //   811: goto -> 827
    //   814: astore_1
    //   815: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   818: pop
    //   819: aload_1
    //   820: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   823: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   826: pop
    //   827: aload #7
    //   829: athrow
    //   830: aload_0
    //   831: getfield pending : Ljava/util/concurrent/ConcurrentHashMap;
    //   834: aload #5
    //   836: aload #6
    //   838: invokevirtual remove : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   841: pop
    //   842: goto -> 862
    //   845: astore #7
    //   847: aload_0
    //   848: getfield pending : Ljava/util/concurrent/ConcurrentHashMap;
    //   851: aload #5
    //   853: aload #6
    //   855: invokevirtual remove : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   858: pop
    //   859: aload #7
    //   861: athrow
    //   862: aload #7
    //   864: astore_1
    //   865: aload #4
    //   867: invokeinterface release : ()V
    //   872: goto -> 885
    //   875: astore_1
    //   876: aload #4
    //   878: invokeinterface release : ()V
    //   883: aload_1
    //   884: athrow
    //   885: aload_1
    //   886: areturn
    //   887: new java/lang/IllegalStateException
    //   890: dup
    //   891: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   893: invokespecial <init> : (Ljava/lang/String;)V
    //   896: athrow
    // Exception table:
    //   from	to	target	type
    //   203	384	875	finally
    //   320	384	845	finally
    //   449	510	845	finally
    //   449	510	875	finally
    //   454	510	594	java/util/concurrent/CancellationException
    //   576	591	594	java/util/concurrent/CancellationException
    //   576	715	845	finally
    //   576	715	875	finally
    //   609	715	814	java/lang/Throwable
    //   799	811	814	java/lang/Throwable
    //   799	830	845	finally
    //   799	865	875	finally
  }
  
  public final void close() {
    if (!this.closed.compareAndSet(false, true))
      return; 
    Job.cancel$default(this.reader, null, 1, null);
    WebView2PipeTransport webView2PipeTransport = this;
    try {
      WebView2PipeTransport webView2PipeTransport1;
      (webView2PipeTransport1 = webView2PipeTransport).input.close();
      Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    webView2PipeTransport = this;
    try {
      WebView2PipeTransport webView2PipeTransport1;
      (webView2PipeTransport1 = webView2PipeTransport).output.close();
      Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    IllegalStateException illegalStateException = new IllegalStateException("Renderer transport closed before a response arrived.");
    Intrinsics.checkNotNullExpressionValue(this.pending.values(), "<get-values>(...)");
    Collection<CompletableDeferred<ProtocolEnvelope>> collection;
    Iterator<CompletableDeferred<ProtocolEnvelope>> iterator = (collection = this.pending.values()).iterator();
    while (iterator.hasNext()) {
      CompletableDeferred completableDeferred;
      (completableDeferred = (CompletableDeferred)(completableDeferred = (CompletableDeferred)iterator.next())).completeExceptionally(illegalStateException);
    } 
    this.pending.clear();
  }
  
  public final void reportHelperFailure$AI_Browser_desktop_app() {
    if (this.closed.get())
      return; 
    this.mutableFailures.tryEmit(new DesktopRendererFailure(DesktopRendererFailure.Category.HELPER_EXITED, true));
    close();
  }
  
  private final Object readLoop(Continuation<? super Unit> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$readLoop$1
    //   4: ifeq -> 38
    //   7: aload_1
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$readLoop$1
    //   11: dup
    //   12: astore #6
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #6
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$readLoop$1
    //   41: dup
    //   42: aload_0
    //   43: aload_1
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;Lkotlin/coroutines/Continuation;)V
    //   47: astore #6
    //   49: aload #6
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #7
    //   60: aload #6
    //   62: getfield label : I
    //   65: tableswitch default -> 679, 0 -> 88, 1 -> 433
    //   88: aload_3
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: new kotlin/jvm/internal/Ref$LongRef
    //   95: dup
    //   96: invokespecial <init> : ()V
    //   99: dup
    //   100: astore_1
    //   101: aload_0
    //   102: getfield initialInboundSequence : J
    //   105: putfield element : J
    //   108: aload_0
    //   109: astore_2
    //   110: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   113: pop
    //   114: aload_2
    //   115: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport
    //   118: astore_2
    //   119: aload_2
    //   120: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   123: invokevirtual get : ()Z
    //   126: ifne -> 502
    //   129: getstatic com/aibrowser/desktop/engine/webview2/protocol/PipeFrameCodec.INSTANCE : Lcom/aibrowser/desktop/engine/webview2/protocol/PipeFrameCodec;
    //   132: aload_2
    //   133: getfield input : Ljava/io/InputStream;
    //   136: ldc 16777216
    //   138: invokevirtual read : (Ljava/io/InputStream;I)Ljava/lang/String;
    //   141: astore_3
    //   142: aload_2
    //   143: getfield json : Lkotlinx/serialization/json/Json;
    //   146: astore #4
    //   148: aload_3
    //   149: astore #5
    //   151: aload #4
    //   153: dup
    //   154: invokevirtual getSerializersModule : ()Lkotlinx/serialization/modules/SerializersModule;
    //   157: pop
    //   158: getstatic com/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope.Companion : Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope$Companion;
    //   161: invokevirtual serializer : ()Lkotlinx/serialization/KSerializer;
    //   164: checkcast kotlinx/serialization/DeserializationStrategy
    //   167: aload #5
    //   169: invokevirtual decodeFromString : (Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/String;)Ljava/lang/Object;
    //   172: checkcast com/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope
    //   175: iconst_0
    //   176: iconst_1
    //   177: invokestatic requireCompatible$default$3d057e73 : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;II)Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;
    //   180: astore #5
    //   182: aload_3
    //   183: invokestatic encodeToByteArray : (Ljava/lang/String;)[B
    //   186: arraylength
    //   187: dup
    //   188: istore #4
    //   190: ldc 1048576
    //   192: if_icmple -> 231
    //   195: aload #5
    //   197: invokevirtual getKind : ()Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   200: getstatic com/aibrowser/desktop/engine/webview2/protocol/MessageKind.RESPONSE : Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   203: if_acmpne -> 219
    //   206: aload #5
    //   208: invokevirtual getType : ()Ljava/lang/String;
    //   211: ldc 'page-text'
    //   213: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   216: ifne -> 231
    //   219: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   222: dup
    //   223: ldc 'Renderer control frame exceeded its limit'
    //   225: aconst_null
    //   226: iconst_2
    //   227: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   230: athrow
    //   231: aload #5
    //   233: invokevirtual getSequence : ()J
    //   236: aload_1
    //   237: getfield element : J
    //   240: lstore #17
    //   242: dup2
    //   243: lstore #15
    //   245: lload #17
    //   247: lcmp
    //   248: ifgt -> 263
    //   251: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   254: dup
    //   255: ldc 'Inbound sequence did not increase'
    //   257: aconst_null
    //   258: iconst_2
    //   259: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   262: athrow
    //   263: aload_1
    //   264: aload #5
    //   266: invokevirtual getSequence : ()J
    //   269: putfield element : J
    //   272: aload #5
    //   274: invokevirtual getKind : ()Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   277: getstatic com/aibrowser/desktop/engine/webview2/WebView2PipeTransport$WhenMappings.$EnumSwitchMapping$0 : [I
    //   280: swap
    //   281: invokevirtual ordinal : ()I
    //   284: iaload
    //   285: tableswitch default -> 494, 1 -> 316, 2 -> 369, 3 -> 482, 4 -> 482
    //   316: aload_2
    //   317: aload #5
    //   319: astore #16
    //   321: dup
    //   322: astore #15
    //   324: getfield pending : Ljava/util/concurrent/ConcurrentHashMap;
    //   327: aload #16
    //   329: invokevirtual getId : ()Ljava/lang/String;
    //   332: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   335: checkcast kotlinx/coroutines/CompletableDeferred
    //   338: dup
    //   339: ifnonnull -> 355
    //   342: pop
    //   343: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   346: dup
    //   347: ldc 'Response did not match a pending request'
    //   349: aconst_null
    //   350: iconst_2
    //   351: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   354: athrow
    //   355: dup
    //   356: astore #17
    //   358: aload #16
    //   360: invokeinterface complete : (Ljava/lang/Object;)Z
    //   365: pop
    //   366: goto -> 119
    //   369: aload_2
    //   370: getfield mutableEvents : Lkotlinx/coroutines/flow/MutableSharedFlow;
    //   373: aload #5
    //   375: aload #6
    //   377: dup
    //   378: aload_1
    //   379: putfield L$0$5f790d9c : Lkotlin/jvm/internal/Ref$LongRef;
    //   382: aload #6
    //   384: aload_2
    //   385: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;
    //   388: aload #6
    //   390: aload_3
    //   391: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   394: putfield L$2 : Ljava/lang/Object;
    //   397: aload #6
    //   399: aload #5
    //   401: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   404: putfield L$3 : Ljava/lang/Object;
    //   407: aload #6
    //   409: iload #4
    //   411: putfield I$0 : I
    //   414: aload #6
    //   416: iconst_1
    //   417: putfield label : I
    //   420: invokeinterface emit : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   425: aload #7
    //   427: if_acmpne -> 479
    //   430: aload #7
    //   432: areturn
    //   433: aload #6
    //   435: getfield I$0 : I
    //   438: pop
    //   439: aload #6
    //   441: getfield L$3 : Ljava/lang/Object;
    //   444: checkcast com/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope
    //   447: pop
    //   448: aload #6
    //   450: getfield L$2 : Ljava/lang/Object;
    //   453: checkcast java/lang/String
    //   456: pop
    //   457: aload #6
    //   459: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;
    //   462: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport
    //   465: astore_2
    //   466: aload #6
    //   468: getfield L$0$5f790d9c : Lkotlin/jvm/internal/Ref$LongRef;
    //   471: checkcast kotlin/jvm/internal/Ref$LongRef
    //   474: astore_1
    //   475: aload_3
    //   476: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   479: goto -> 119
    //   482: new com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   485: dup
    //   486: ldc 'Helper sent a disallowed message kind'
    //   488: aconst_null
    //   489: iconst_2
    //   490: invokespecial <init> : (Ljava/lang/String;Ljava/lang/Throwable;I)V
    //   493: athrow
    //   494: new kotlin/NoWhenBranchMatchedException
    //   497: dup
    //   498: invokespecial <init> : ()V
    //   501: athrow
    //   502: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   505: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   508: astore_2
    //   509: goto -> 525
    //   512: astore_1
    //   513: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   516: pop
    //   517: aload_1
    //   518: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   521: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   524: astore_2
    //   525: aload_2
    //   526: dup
    //   527: astore_2
    //   528: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   531: dup
    //   532: ifnull -> 674
    //   535: dup
    //   536: astore_2
    //   537: astore_1
    //   538: aload_0
    //   539: getfield closed : Ljava/util/concurrent/atomic/AtomicBoolean;
    //   542: invokevirtual get : ()Z
    //   545: ifne -> 671
    //   548: aload_0
    //   549: getfield mutableFailures : Lkotlinx/coroutines/flow/MutableSharedFlow;
    //   552: aload_1
    //   553: dup
    //   554: astore #15
    //   556: instanceof com/aibrowser/desktop/engine/webview2/protocol/ProtocolViolation
    //   559: ifne -> 578
    //   562: aload #15
    //   564: instanceof kotlinx/serialization/SerializationException
    //   567: ifne -> 578
    //   570: aload #15
    //   572: instanceof java/lang/IllegalArgumentException
    //   575: ifeq -> 592
    //   578: new com/aibrowser/desktop/engine/DesktopRendererFailure
    //   581: dup
    //   582: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.PROTOCOL_MISMATCH : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   585: iconst_0
    //   586: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;Z)V
    //   589: goto -> 603
    //   592: new com/aibrowser/desktop/engine/DesktopRendererFailure
    //   595: dup
    //   596: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.HELPER_EXITED : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   599: iconst_1
    //   600: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;Z)V
    //   603: invokeinterface tryEmit : (Ljava/lang/Object;)Z
    //   608: pop
    //   609: aload_0
    //   610: getfield pending : Ljava/util/concurrent/ConcurrentHashMap;
    //   613: invokevirtual values : ()Ljava/util/Collection;
    //   616: dup
    //   617: ldc '<get-values>(...)'
    //   619: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   622: checkcast java/lang/Iterable
    //   625: dup
    //   626: astore #4
    //   628: invokeinterface iterator : ()Ljava/util/Iterator;
    //   633: astore_2
    //   634: aload_2
    //   635: invokeinterface hasNext : ()Z
    //   640: ifeq -> 667
    //   643: aload_2
    //   644: invokeinterface next : ()Ljava/lang/Object;
    //   649: dup
    //   650: astore #5
    //   652: checkcast kotlinx/coroutines/CompletableDeferred
    //   655: dup
    //   656: astore_3
    //   657: aload_1
    //   658: invokeinterface completeExceptionally : (Ljava/lang/Throwable;)Z
    //   663: pop
    //   664: goto -> 634
    //   667: aload_0
    //   668: invokevirtual close : ()V
    //   671: goto -> 675
    //   674: pop
    //   675: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   678: areturn
    //   679: new java/lang/IllegalStateException
    //   682: dup
    //   683: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   685: invokespecial <init> : (Ljava/lang/String;)V
    //   688: athrow
    // Exception table:
    //   from	to	target	type
    //   110	425	512	java/lang/Throwable
    //   475	509	512	java/lang/Throwable
  }
  
  private static final String _init_$lambda$0() {
    Intrinsics.checkNotNullExpressionValue(UUID.randomUUID().toString(), "toString(...)");
    return UUID.randomUUID().toString();
  }
  
  private static final Unit _init_$lambda$1(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setIgnoreUnknownKeys(false);
    paramJsonBuilder.setExplicitNulls(false);
    return Unit.INSTANCE;
  }
  
  @DebugMetadata(f = "AI", l = {84}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport$reader$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2PipeTransport$reader$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2PipeTransport$reader$1(Continuation<? super WebView2PipeTransport$reader$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (WebView2PipeTransport.this.readLoop((Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2PipeTransport$reader$1((Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport$Companion;", "", "<init>", "()V", "MAX_PENDING_REQUESTS", "", "EVENT_BUFFER", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @DebugMetadata(f = "AI", l = {167}, nl = {170}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, n = {"inboundSequence", "$this$readLoop_u24lambda_u240", "frame", "envelope", "frameBytes"}, m = "readLoop", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2PipeTransport$readLoop$1 extends ContinuationImpl {
    Ref.LongRef L$0$5f790d9c;
    
    WebView2PipeTransport L$1$5f790d9c;
    
    Object L$2;
    
    Object L$3;
    
    int I$0;
    
    int label;
    
    WebView2PipeTransport$readLoop$1(Continuation<? super WebView2PipeTransport$readLoop$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2PipeTransport.this.readLoop((Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {238, 99, 107, 111}, nl = {239, 106, 108, 120}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"}, n = {"type", "sessionId", "payload", "$this$withPermit$iv", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "type", "sessionId", "payload", "$this$withPermit$iv", "id", "response", "cancelled", "$this$request_u24lambda_u240_u242"}, m = "request", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WebView2PipeTransport$request$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Semaphore L$3$5f790d9c;
    
    Object L$4;
    
    CompletableDeferred L$5$5f790d9c;
    
    Object L$6;
    
    Object L$7;
    
    int label;
    
    WebView2PipeTransport$request$1(Continuation<? super WebView2PipeTransport$request$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WebView2PipeTransport.this.request(null, null, null, (Continuation<? super JsonObject>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {112}, nl = {119}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2PipeTransport$request$2$3$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2PipeTransport$request$2$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    WebView2PipeTransport$request$2$3$1(WebView2PipeTransport param1WebView2PipeTransport, String param1String1, String param1String2, String param1String3, Continuation<? super WebView2PipeTransport$request$2$3$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (this.$this_runCatching.envelopeWriter.write(MessageKind.CANCEL, this.$id, this.$sessionId, this.$type, new JsonObject(MapsKt.emptyMap()), (Continuation<? super Unit>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WebView2PipeTransport$request$2$3$1(this.$this_runCatching, this.$id, this.$sessionId, this.$type, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PipeTransport.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */