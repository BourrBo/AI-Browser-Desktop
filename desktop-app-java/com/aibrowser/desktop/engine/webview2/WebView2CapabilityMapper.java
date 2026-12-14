package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopBrowserListener;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\002\b\b\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\001\030\000 \0332\0020\001:\001\033B%\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005\022\006\020\007\032\0020\b¢\006\004\b\t\020\nJ\016\020\013\032\0020\f2\006\020\r\032\0020\016J\020\020\017\032\0020\f2\006\020\r\032\0020\016H\002J\020\020\020\032\0020\f2\006\020\r\032\0020\016H\002J\020\020\021\032\0020\f2\006\020\r\032\0020\016H\002J\020\020\022\032\0020\f2\006\020\r\032\0020\016H\002J\020\020\023\032\0020\f2\006\020\r\032\0020\016H\002J\024\020\024\032\0020\003*\0020\0162\006\020\025\032\0020\003H\002J\024\020\026\032\0020\027*\0020\0162\006\020\025\032\0020\003H\002J\024\020\030\032\0020\006*\0020\0162\006\020\025\032\0020\003H\002J\024\020\031\032\0020\032*\0020\0162\006\020\025\032\0020\003H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\024\020\004\032\b\022\004\022\0020\0060\005X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000Ê\001\f\b\035\022\b\b\036\022\004\b\003\020\000¨\006\034"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper;", "", "sessionId", "", "currentGeneration", "Lkotlin/Function0;", "", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/DesktopBrowserListener;)V", "map", "", "envelope", "Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "mapRendererFailure", "mapPageEvent", "mapGameEvent", "mapTransferEvent", "mapPolicyEvent", "string", "name", "boolean", "", "long", "int", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2CapabilityMapper {
  private final String sessionId;
  
  private final Function0<Long> currentGeneration;
  
  private final DesktopBrowserListener listener;
  
  private static final Set<String> PAGE_EVENTS;
  
  private static final Set<String> GAME_EVENTS;
  
  private static final Set<String> TRANSFER_EVENTS;
  
  private static final Set<String> POLICY_EVENTS;
  
  public WebView2CapabilityMapper(String paramString, Function0<Long> paramFunction0, DesktopBrowserListener paramDesktopBrowserListener) {
    this.sessionId = paramString;
    this.currentGeneration = paramFunction0;
    this.listener = paramDesktopBrowserListener;
  }
  
  public final void map(ProtocolEnvelope paramProtocolEnvelope) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'envelope'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: invokevirtual getKind : ()Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   10: getstatic com/aibrowser/desktop/engine/webview2/protocol/MessageKind.EVENT : Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;
    //   13: if_acmpne -> 30
    //   16: aload_1
    //   17: invokevirtual getSessionId : ()Ljava/lang/String;
    //   20: aload_0
    //   21: getfield sessionId : Ljava/lang/String;
    //   24: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   27: ifne -> 31
    //   30: return
    //   31: aload_1
    //   32: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
    //   35: ldc 'generation'
    //   37: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: checkcast kotlinx/serialization/json/JsonElement
    //   43: dup
    //   44: ifnull -> 60
    //   47: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   50: dup
    //   51: ifnull -> 60
    //   54: invokestatic getLong : (Lkotlinx/serialization/json/JsonPrimitive;)J
    //   57: goto -> 62
    //   60: pop
    //   61: return
    //   62: dup2
    //   63: lstore_2
    //   64: aload_0
    //   65: getfield currentGeneration : Lkotlin/jvm/functions/Function0;
    //   68: invokeinterface invoke : ()Ljava/lang/Object;
    //   73: checkcast java/lang/Number
    //   76: invokevirtual longValue : ()J
    //   79: lcmp
    //   80: ifeq -> 84
    //   83: return
    //   84: aload_1
    //   85: invokevirtual getType : ()Ljava/lang/String;
    //   88: astore_2
    //   89: getstatic com/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper.PAGE_EVENTS : Ljava/util/Set;
    //   92: aload_2
    //   93: invokeinterface contains : (Ljava/lang/Object;)Z
    //   98: ifeq -> 334
    //   101: aload_0
    //   102: aload_1
    //   103: astore_2
    //   104: astore_1
    //   105: aload_2
    //   106: invokevirtual getType : ()Ljava/lang/String;
    //   109: dup
    //   110: astore_3
    //   111: invokevirtual hashCode : ()I
    //   114: lookupswitch default -> 333, -1351053249 -> 156, 1481255715 -> 168, 1671867867 -> 180, 2106811533 -> 192
    //   156: aload_3
    //   157: ldc 'title-changed'
    //   159: invokevirtual equals : (Ljava/lang/Object;)Z
    //   162: ifne -> 226
    //   165: goto -> 1055
    //   168: aload_3
    //   169: ldc 'loading-changed'
    //   171: invokevirtual equals : (Ljava/lang/Object;)Z
    //   174: ifne -> 248
    //   177: goto -> 1055
    //   180: aload_3
    //   181: ldc 'address-changed'
    //   183: invokevirtual equals : (Ljava/lang/Object;)Z
    //   186: ifne -> 204
    //   189: goto -> 1055
    //   192: aload_3
    //   193: ldc 'main-document-metadata'
    //   195: invokevirtual equals : (Ljava/lang/Object;)Z
    //   198: ifne -> 308
    //   201: goto -> 1055
    //   204: aload_1
    //   205: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   208: aload_1
    //   209: getfield sessionId : Ljava/lang/String;
    //   212: aload_2
    //   213: ldc 'url'
    //   215: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   218: invokeinterface onAddressChanged : (Ljava/lang/String;Ljava/lang/String;)V
    //   223: goto -> 1055
    //   226: aload_1
    //   227: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   230: aload_1
    //   231: getfield sessionId : Ljava/lang/String;
    //   234: aload_2
    //   235: ldc 'title'
    //   237: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   240: invokeinterface onTitleChanged : (Ljava/lang/String;Ljava/lang/String;)V
    //   245: goto -> 1055
    //   248: aload_1
    //   249: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   252: aload_1
    //   253: getfield sessionId : Ljava/lang/String;
    //   256: aload_2
    //   257: ldc 'loading'
    //   259: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   262: aload_2
    //   263: ldc 'canGoBack'
    //   265: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   268: aload_2
    //   269: ldc 'canGoForward'
    //   271: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   274: aload_2
    //   275: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
    //   278: checkcast java/util/Map
    //   281: ldc 'progress'
    //   283: invokestatic getValue : (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
    //   286: checkcast kotlinx/serialization/json/JsonElement
    //   289: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   292: invokestatic getFloat : (Lkotlinx/serialization/json/JsonPrimitive;)F
    //   295: fconst_0
    //   296: fconst_1
    //   297: invokestatic coerceIn : (FFF)F
    //   300: invokeinterface onLoadingChanged : (Ljava/lang/String;ZZZF)V
    //   305: goto -> 1055
    //   308: aload_1
    //   309: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   312: aload_1
    //   313: getfield sessionId : Ljava/lang/String;
    //   316: aload_2
    //   317: ldc 'url'
    //   319: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   322: aload_2
    //   323: ldc 'mimeType'
    //   325: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   328: invokeinterface onMainDocumentMetadata : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    //   333: return
    //   334: getstatic com/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper.GAME_EVENTS : Ljava/util/Set;
    //   337: aload_2
    //   338: invokeinterface contains : (Ljava/lang/Object;)Z
    //   343: ifeq -> 528
    //   346: aload_0
    //   347: aload_1
    //   348: astore_2
    //   349: astore_1
    //   350: aload_2
    //   351: invokevirtual getType : ()Ljava/lang/String;
    //   354: dup
    //   355: astore_3
    //   356: invokevirtual hashCode : ()I
    //   359: lookupswitch default -> 527, -1518217566 -> 412, -1514970718 -> 400, -652353822 -> 436, 429634678 -> 424
    //   400: aload_3
    //   401: ldc 'pointer-lock-changed'
    //   403: invokevirtual equals : (Ljava/lang/Object;)Z
    //   406: ifne -> 448
    //   409: goto -> 1055
    //   412: aload_3
    //   413: ldc 'fullscreen-changed'
    //   415: invokevirtual equals : (Ljava/lang/Object;)Z
    //   418: ifne -> 492
    //   421: goto -> 1055
    //   424: aload_3
    //   425: ldc 'pointer-lock-error'
    //   427: invokevirtual equals : (Ljava/lang/Object;)Z
    //   430: ifne -> 470
    //   433: goto -> 1055
    //   436: aload_3
    //   437: ldc 'browser-fullscreen-toggle-requested'
    //   439: invokevirtual equals : (Ljava/lang/Object;)Z
    //   442: ifne -> 514
    //   445: goto -> 1055
    //   448: aload_1
    //   449: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   452: aload_1
    //   453: getfield sessionId : Ljava/lang/String;
    //   456: aload_2
    //   457: ldc 'locked'
    //   459: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   462: invokeinterface onPointerLockChanged : (Ljava/lang/String;Z)V
    //   467: goto -> 1055
    //   470: aload_1
    //   471: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   474: aload_1
    //   475: getfield sessionId : Ljava/lang/String;
    //   478: aload_2
    //   479: ldc 'supported'
    //   481: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   484: invokeinterface onGameInputError : (Ljava/lang/String;Z)V
    //   489: goto -> 1055
    //   492: aload_1
    //   493: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   496: aload_1
    //   497: getfield sessionId : Ljava/lang/String;
    //   500: aload_2
    //   501: ldc 'fullscreen'
    //   503: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   506: invokeinterface onFullscreenChanged : (Ljava/lang/String;Z)V
    //   511: goto -> 1055
    //   514: aload_1
    //   515: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   518: aload_1
    //   519: getfield sessionId : Ljava/lang/String;
    //   522: invokeinterface onBrowserFullscreenToggleRequested : (Ljava/lang/String;)V
    //   527: return
    //   528: getstatic com/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper.TRANSFER_EVENTS : Ljava/util/Set;
    //   531: aload_2
    //   532: invokeinterface contains : (Ljava/lang/Object;)Z
    //   537: ifeq -> 787
    //   540: aload_0
    //   541: aload_1
    //   542: astore_2
    //   543: astore_1
    //   544: aload_2
    //   545: invokevirtual getType : ()Ljava/lang/String;
    //   548: dup
    //   549: astore_3
    //   550: invokevirtual hashCode : ()I
    //   553: lookupswitch default -> 786, 393971111 -> 600, 1154352751 -> 588, 1526727565 -> 612
    //   588: aload_3
    //   589: ldc 'download-changed'
    //   591: invokevirtual equals : (Ljava/lang/Object;)Z
    //   594: ifne -> 678
    //   597: goto -> 1055
    //   600: aload_3
    //   601: ldc 'download-blocked'
    //   603: invokevirtual equals : (Ljava/lang/Object;)Z
    //   606: ifne -> 656
    //   609: goto -> 1055
    //   612: aload_3
    //   613: ldc 'popup-requested'
    //   615: invokevirtual equals : (Ljava/lang/Object;)Z
    //   618: ifeq -> 786
    //   621: aload_1
    //   622: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   625: aload_1
    //   626: getfield sessionId : Ljava/lang/String;
    //   629: new com/aibrowser/desktop/engine/DesktopPopupRequest
    //   632: dup
    //   633: aload_2
    //   634: ldc 'token'
    //   636: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   639: aload_2
    //   640: ldc 'targetUrl'
    //   642: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   645: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;)V
    //   648: invokeinterface onPopupRequested : (Ljava/lang/String;Lcom/aibrowser/desktop/engine/DesktopPopupRequest;)V
    //   653: goto -> 1055
    //   656: aload_1
    //   657: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   660: aload_1
    //   661: getfield sessionId : Ljava/lang/String;
    //   664: aload_2
    //   665: ldc 'fileName'
    //   667: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   670: invokeinterface onDownloadBlocked : (Ljava/lang/String;Ljava/lang/String;)V
    //   675: goto -> 1055
    //   678: aload_1
    //   679: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   682: aload_1
    //   683: getfield sessionId : Ljava/lang/String;
    //   686: new com/aibrowser/desktop/engine/DesktopDownloadEvent
    //   689: dup
    //   690: aload_2
    //   691: ldc 'nativeId'
    //   693: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   696: aload_2
    //   697: ldc 'fileName'
    //   699: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   702: aload_2
    //   703: ldc 'sourceUrl'
    //   705: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   708: aload_2
    //   709: ldc 'destination'
    //   711: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   714: aload_2
    //   715: ldc 'receivedBytes'
    //   717: invokestatic long : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)J
    //   720: aload_2
    //   721: ldc 'totalBytes'
    //   723: invokestatic long : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)J
    //   726: aload_2
    //   727: ldc 'percent'
    //   729: astore_1
    //   730: dup
    //   731: astore_3
    //   732: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
    //   735: checkcast java/util/Map
    //   738: aload_1
    //   739: invokestatic getValue : (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
    //   742: checkcast kotlinx/serialization/json/JsonElement
    //   745: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   748: invokevirtual getContent : ()Ljava/lang/String;
    //   751: invokestatic parseInt : (Ljava/lang/String;)I
    //   754: iconst_m1
    //   755: bipush #100
    //   757: invokestatic coerceIn : (III)I
    //   760: aload_2
    //   761: ldc 'inProgress'
    //   763: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   766: aload_2
    //   767: ldc 'complete'
    //   769: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   772: aload_2
    //   773: ldc 'cancelled'
    //   775: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   778: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJIZZZ)V
    //   781: invokeinterface onDownloadChanged : (Ljava/lang/String;Lcom/aibrowser/desktop/engine/DesktopDownloadEvent;)V
    //   786: return
    //   787: getstatic com/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper.POLICY_EVENTS : Ljava/util/Set;
    //   790: aload_2
    //   791: invokeinterface contains : (Ljava/lang/Object;)Z
    //   796: ifeq -> 862
    //   799: aload_0
    //   800: aload_1
    //   801: astore_2
    //   802: astore_1
    //   803: aload_2
    //   804: invokevirtual getType : ()Ljava/lang/String;
    //   807: dup
    //   808: astore_3
    //   809: ldc 'tracker-blocked'
    //   811: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   814: ifeq -> 833
    //   817: aload_1
    //   818: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   821: aload_1
    //   822: getfield sessionId : Ljava/lang/String;
    //   825: invokeinterface onTrackerBlocked : (Ljava/lang/String;)V
    //   830: goto -> 1055
    //   833: aload_3
    //   834: ldc 'navigation-blocked'
    //   836: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   839: ifeq -> 861
    //   842: aload_1
    //   843: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   846: aload_1
    //   847: getfield sessionId : Ljava/lang/String;
    //   850: aload_2
    //   851: ldc 'url'
    //   853: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   856: invokeinterface onNavigationBlocked : (Ljava/lang/String;Ljava/lang/String;)V
    //   861: return
    //   862: aload_2
    //   863: ldc 'renderer-failure'
    //   865: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   868: ifeq -> 1055
    //   871: aload_0
    //   872: aload_1
    //   873: astore_2
    //   874: astore_1
    //   875: aload_2
    //   876: ldc 'category'
    //   878: invokestatic string : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Ljava/lang/String;
    //   881: dup
    //   882: astore_3
    //   883: invokevirtual hashCode : ()I
    //   886: lookupswitch default -> 1026, -699305629 -> 948, -440775033 -> 972, 1296292977 -> 936, 1607594300 -> 984, 1663581664 -> 960
    //   936: aload_3
    //   937: ldc 'runtime-missing'
    //   939: invokevirtual equals : (Ljava/lang/Object;)Z
    //   942: ifne -> 1008
    //   945: goto -> 1055
    //   948: aload_3
    //   949: ldc 'protocol-mismatch'
    //   951: invokevirtual equals : (Ljava/lang/Object;)Z
    //   954: ifne -> 1020
    //   957: goto -> 1055
    //   960: aload_3
    //   961: ldc 'runtime-damaged'
    //   963: invokevirtual equals : (Ljava/lang/Object;)Z
    //   966: ifne -> 1014
    //   969: goto -> 1055
    //   972: aload_3
    //   973: ldc 'renderer-exited'
    //   975: invokevirtual equals : (Ljava/lang/Object;)Z
    //   978: ifne -> 996
    //   981: goto -> 1055
    //   984: aload_3
    //   985: ldc 'helper-exited'
    //   987: invokevirtual equals : (Ljava/lang/Object;)Z
    //   990: ifne -> 1002
    //   993: goto -> 1055
    //   996: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.RENDERER_EXITED : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   999: goto -> 1027
    //   1002: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.HELPER_EXITED : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   1005: goto -> 1027
    //   1008: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.RUNTIME_MISSING : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   1011: goto -> 1027
    //   1014: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.RUNTIME_DAMAGED : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   1017: goto -> 1027
    //   1020: getstatic com/aibrowser/desktop/engine/DesktopRendererFailure$Category.PROTOCOL_MISMATCH : Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;
    //   1023: goto -> 1027
    //   1026: return
    //   1027: astore_3
    //   1028: aload_1
    //   1029: getfield listener : Lcom/aibrowser/desktop/engine/DesktopBrowserListener;
    //   1032: aload_1
    //   1033: getfield sessionId : Ljava/lang/String;
    //   1036: new com/aibrowser/desktop/engine/DesktopRendererFailure
    //   1039: dup
    //   1040: aload_3
    //   1041: aload_2
    //   1042: ldc 'recoverable'
    //   1044: invokestatic boolean : (Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;Ljava/lang/String;)Z
    //   1047: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;Z)V
    //   1050: invokeinterface onRendererFailure : (Ljava/lang/String;Lcom/aibrowser/desktop/engine/DesktopRendererFailure;)V
    //   1055: return
  }
  
  private static String string(ProtocolEnvelope paramProtocolEnvelope, String paramString) {
    return JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramProtocolEnvelope.getPayload(), paramString)).getContent();
  }
  
  private static boolean boolean(ProtocolEnvelope paramProtocolEnvelope, String paramString) {
    return JsonElementKt.getBoolean(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramProtocolEnvelope.getPayload(), paramString)));
  }
  
  private static long long(ProtocolEnvelope paramProtocolEnvelope, String paramString) {
    return Long.parseLong(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramProtocolEnvelope.getPayload(), paramString)).getContent());
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[4])[0] = "address-changed";
    arrayOfString[1] = "title-changed";
    arrayOfString[2] = "loading-changed";
    arrayOfString[3] = "main-document-metadata";
    PAGE_EVENTS = SetsKt.setOf((Object[])arrayOfString);
    (arrayOfString = new String[4])[0] = "pointer-lock-changed";
    arrayOfString[1] = "pointer-lock-error";
    arrayOfString[2] = "fullscreen-changed";
    arrayOfString[3] = "browser-fullscreen-toggle-requested";
    GAME_EVENTS = SetsKt.setOf((Object[])arrayOfString);
    (arrayOfString = new String[3])[0] = "popup-requested";
    arrayOfString[1] = "download-blocked";
    arrayOfString[2] = "download-changed";
    TRANSFER_EVENTS = SetsKt.setOf((Object[])arrayOfString);
    (arrayOfString = new String[2])[0] = "tracker-blocked";
    arrayOfString[1] = "navigation-blocked";
    POLICY_EVENTS = SetsKt.setOf((Object[])arrayOfString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\"\n\002\020\016\n\002\b\t\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\007\020\bR\027\020\t\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\n\020\bR\027\020\013\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\f\020\bR\027\020\r\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\016\020\b¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2CapabilityMapper$Companion;", "", "<init>", "()V", "PAGE_EVENTS", "", "", "getPAGE_EVENTS", "()Ljava/util/Set;", "GAME_EVENTS", "getGAME_EVENTS", "TRANSFER_EVENTS", "getTRANSFER_EVENTS", "POLICY_EVENTS", "getPOLICY_EVENTS", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2CapabilityMapper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */