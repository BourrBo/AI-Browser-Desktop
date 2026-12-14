package com.aibrowser.desktop.document;

import com.aibrowser.desktop.model.DesktopTab;
import java.net.IDN;
import java.net.InetAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\020\016\n\002\b\026\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\000 '2\0020\001:\001'B\021\022\b\b\002\020\002\032\0020\003¢\006\004\b\004\020\005J\020\020\006\032\004\030\0010\0072\006\020\b\032\0020\tJ\032\020\n\032\0020\0132\006\020\b\032\0020\t2\b\020\f\032\004\030\0010\007H\002J\022\020\r\032\004\030\0010\0162\006\020\017\032\0020\016H\002J\020\020\020\032\0020\0132\006\020\021\032\0020\007H\002J\020\020\022\032\0020\0132\006\020\021\032\0020\007H\002J\020\020\023\032\0020\0132\006\020\021\032\0020\007H\002J\020\020\024\032\0020\0132\006\020\025\032\0020\016H\002J\022\020\026\032\004\030\0010\0162\006\020\027\032\0020\016H\002J\022\020\030\032\004\030\0010\0072\006\020\017\032\0020\016H\002J\022\020\031\032\004\030\0010\0072\006\020\017\032\0020\016H\002J\020\020\032\032\0020\0132\006\020\033\032\0020\007H\002J\020\020\034\032\0020\0132\006\020\033\032\0020\007H\002J\020\020\035\032\0020\0132\006\020\033\032\0020\007H\002J\020\020\036\032\0020\0132\006\020\033\032\0020\007H\002J\022\020\037\032\004\030\0010\0162\006\020\033\032\0020\007H\002J\020\020 \032\0020\0132\006\020!\032\0020\016H\002J\032\020\"\032\004\030\0010\0072\006\020\033\032\0020\0072\006\020!\032\0020\016H\002J\020\020#\032\0020\0132\006\020$\032\0020%H\002J\020\020&\032\0020\0132\006\020$\032\0020%H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000Ê\001\f\b)\022\b\b*\022\004\b\003\020\000¨\006("}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfSourceResolver;", "", "hostResolver", "Lcom/aibrowser/desktop/document/HostResolver;", "<init>", "(Lcom/aibrowser/desktop/document/HostResolver;)V", "resolve", "Ljava/net/URI;", "tab", "Lcom/aibrowser/desktop/model/DesktopTab;", "isPdfCandidate", "", "direct", "bundledViewerSource", "", "value", "isBundledPdfViewer", "viewer", "hasExpectedViewerLocation", "hasCleanViewerAuthority", "isSingleFileQuery", "query", "decodeViewerSource", "encoded", "safePublicHttps", "parseUri", "hasSafeHttpsShape", "uri", "hasHttpsHost", "hasNoSensitiveUriComponents", "hasValidPort", "normalizedAsciiHost", "resolvesOnlyPublicAddresses", "host", "rebuildHttpsUri", "isUnsafeAddress", "address", "Ljava/net/InetAddress;", "isUniqueLocalIpv6", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfSourceResolver {
  private final HostResolver hostResolver;
  
  @JvmField
  public static final int $stable = 8;
  
  private DesktopPdfSourceResolver(HostResolver paramHostResolver) {
    this.hostResolver = paramHostResolver;
  }
  
  public final URI resolve(DesktopTab paramDesktopTab) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'tab'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: aload_1
    //   8: invokevirtual getMainDocumentUrl : ()Ljava/lang/String;
    //   11: invokespecial safePublicHttps : (Ljava/lang/String;)Ljava/net/URI;
    //   14: astore_2
    //   15: aload_1
    //   16: aload_2
    //   17: astore #4
    //   19: dup
    //   20: astore_3
    //   21: invokevirtual getMainDocumentMimeType : ()Ljava/lang/String;
    //   24: ldc 'application/pdf'
    //   26: iconst_1
    //   27: invokestatic equals : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   30: ifne -> 63
    //   33: aload #4
    //   35: dup
    //   36: ifnull -> 45
    //   39: invokevirtual getPath : ()Ljava/lang/String;
    //   42: goto -> 47
    //   45: pop
    //   46: aconst_null
    //   47: dup
    //   48: ifnonnull -> 54
    //   51: pop
    //   52: ldc ''
    //   54: ldc '.pdf'
    //   56: iconst_1
    //   57: invokestatic endsWith : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   60: ifeq -> 67
    //   63: iconst_1
    //   64: goto -> 68
    //   67: iconst_0
    //   68: ifeq -> 73
    //   71: aload_2
    //   72: areturn
    //   73: aload_0
    //   74: aload_1
    //   75: invokevirtual getUrl : ()Ljava/lang/String;
    //   78: astore #4
    //   80: dup
    //   81: astore_3
    //   82: aload #4
    //   84: invokespecial parseUri : (Ljava/lang/String;)Ljava/net/URI;
    //   87: dup
    //   88: astore_1
    //   89: ifnull -> 292
    //   92: aload_1
    //   93: dup
    //   94: astore_1
    //   95: astore_2
    //   96: aload_3
    //   97: aload_2
    //   98: astore #4
    //   100: astore_2
    //   101: aload #4
    //   103: dup
    //   104: astore_2
    //   105: invokevirtual getScheme : ()Ljava/lang/String;
    //   108: ldc 'chrome-extension'
    //   110: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   113: ifeq -> 145
    //   116: aload_2
    //   117: invokevirtual getHost : ()Ljava/lang/String;
    //   120: ldc 'mhjfbmdgcfjbbpaeojofohoefgiehjai'
    //   122: iconst_1
    //   123: invokestatic equals : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   126: ifeq -> 145
    //   129: aload_2
    //   130: invokevirtual getPath : ()Ljava/lang/String;
    //   133: ldc '/index.html'
    //   135: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   138: ifeq -> 145
    //   141: iconst_1
    //   142: goto -> 146
    //   145: iconst_0
    //   146: ifeq -> 186
    //   149: aload #4
    //   151: dup
    //   152: astore_2
    //   153: invokevirtual getUserInfo : ()Ljava/lang/String;
    //   156: ifnonnull -> 178
    //   159: aload_2
    //   160: invokevirtual getPort : ()I
    //   163: iconst_m1
    //   164: if_icmpne -> 178
    //   167: aload_2
    //   168: invokevirtual getFragment : ()Ljava/lang/String;
    //   171: ifnonnull -> 178
    //   174: iconst_1
    //   175: goto -> 179
    //   178: iconst_0
    //   179: ifeq -> 186
    //   182: iconst_1
    //   183: goto -> 187
    //   186: iconst_0
    //   187: ifeq -> 194
    //   190: aload_1
    //   191: goto -> 195
    //   194: aconst_null
    //   195: dup
    //   196: astore_1
    //   197: ifnull -> 292
    //   200: aload_1
    //   201: invokevirtual getRawQuery : ()Ljava/lang/String;
    //   204: dup
    //   205: astore_1
    //   206: ifnull -> 292
    //   209: aload_1
    //   210: dup
    //   211: astore_1
    //   212: dup
    //   213: astore_2
    //   214: dup
    //   215: astore_2
    //   216: checkcast java/lang/CharSequence
    //   219: bipush #38
    //   221: iconst_0
    //   222: iconst_2
    //   223: aconst_null
    //   224: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   227: ifne -> 254
    //   230: aload_2
    //   231: ldc 'file='
    //   233: iconst_0
    //   234: iconst_2
    //   235: aconst_null
    //   236: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   239: ifeq -> 254
    //   242: aload_2
    //   243: invokevirtual length : ()I
    //   246: iconst_5
    //   247: if_icmple -> 254
    //   250: iconst_1
    //   251: goto -> 255
    //   254: iconst_0
    //   255: ifeq -> 262
    //   258: aload_1
    //   259: goto -> 263
    //   262: aconst_null
    //   263: dup
    //   264: astore_2
    //   265: ifnull -> 292
    //   268: aload_2
    //   269: ldc 'file='
    //   271: aconst_null
    //   272: iconst_2
    //   273: aconst_null
    //   274: invokestatic substringAfter$default : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    //   277: dup
    //   278: astore_1
    //   279: ifnull -> 292
    //   282: aload_1
    //   283: astore_1
    //   284: aload_3
    //   285: aload_1
    //   286: invokespecial decodeViewerSource : (Ljava/lang/String;)Ljava/lang/String;
    //   289: goto -> 293
    //   292: aconst_null
    //   293: dup
    //   294: ifnull -> 304
    //   297: astore_1
    //   298: aload_0
    //   299: aload_1
    //   300: invokespecial safePublicHttps : (Ljava/lang/String;)Ljava/net/URI;
    //   303: areturn
    //   304: pop
    //   305: aconst_null
    //   306: areturn
  }
  
  private final String decodeViewerSource(String paramString) {
    Object object1;
    DesktopPdfSourceResolver desktopPdfSourceResolver = this;
    try {
      object1 = Result.constructor-impl(URLDecoder.decode(paramString, StandardCharsets.UTF_8));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    return Result.isFailure-impl(object2 = object1) ? null : (String)object2;
  }
  
  private final URI safePublicHttps(String paramString) {
    URI uRI;
    if ((uRI = parseUri(paramString)) != null && (uRI = uRI.normalize()) != null) {
      URI uRI1 = uRI = uRI;
      if ((uRI = (URI)(hasSafeHttpsShape(uRI1) ? uRI : null)) != null) {
        uRI = uRI;
        String str = normalizedAsciiHost(uRI);
        normalizedAsciiHost(uRI);
        Pair pair;
        if ((pair = (Pair)((normalizedAsciiHost(uRI) != null) ? TuplesKt.to(uRI, str) : null)) != null) {
          Pair pair1;
          String str1 = (String)(pair1 = pair = pair).component2();
          if ((pair1 = (Pair)(resolvesOnlyPublicAddresses(str1) ? pair : null)) != null) {
            URI uRI2 = (URI)(pair1 = pair1).component1();
            String str2 = (String)pair1.component2();
            return rebuildHttpsUri(uRI2, str2);
          } 
        } 
      } 
    } 
    return null;
  }
  
  private final URI parseUri(String paramString) {
    Object object1;
    DesktopPdfSourceResolver desktopPdfSourceResolver = this;
    try {
      object1 = Result.constructor-impl(new URI(paramString));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    return Result.isFailure-impl(object2 = object1) ? null : (URI)object2;
  }
  
  private final boolean hasSafeHttpsShape(URI paramURI) {
    return (hasHttpsHost(paramURI) && hasNoSensitiveUriComponents(paramURI) && hasValidPort(paramURI));
  }
  
  private static boolean hasHttpsHost(URI paramURI) {
    String str;
    return (Intrinsics.areEqual(paramURI.getScheme(), "https") && !(((str = paramURI.getHost()) == null || StringsKt.isBlank(str)) ? 1 : 0));
  }
  
  private static boolean hasNoSensitiveUriComponents(URI paramURI) {
    return (paramURI.getUserInfo() == null && paramURI.getFragment() == null);
  }
  
  private static boolean hasValidPort(URI paramURI) {
    if (paramURI.getPort() != -1) {
      int i = paramURI.getPort();
      if (!((i > 0) ? ((i < 65536) ? 1 : 0) : 0))
        return false; 
    } 
    return true;
  }
  
  private final String normalizedAsciiHost(URI paramURI) {
    DesktopPdfSourceResolver desktopPdfSourceResolver = this;
    try {
      Intrinsics.checkNotNullExpressionValue(IDN.toASCII(paramURI.getHost(), 2), "toASCII(...)");
      Intrinsics.checkNotNullExpressionValue(IDN.toASCII(paramURI.getHost(), 2).toLowerCase(Locale.ROOT), "toLowerCase(...)");
      object1 = Result.constructor-impl(IDN.toASCII(paramURI.getHost(), 2).toLowerCase(Locale.ROOT));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1;
    Object object2;
    return (String)(((object1 = Result.isFailure-impl(object2 = object1) ? null : (String)object2) != null) ? ((!StringsKt.isBlank((CharSequence)(object1 = object2 = object1))) ? object2 : null) : null);
  }
  
  private final boolean resolvesOnlyPublicAddresses(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: astore_2
    //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   5: pop
    //   6: aload_2
    //   7: checkcast com/aibrowser/desktop/document/DesktopPdfSourceResolver
    //   10: dup
    //   11: astore_2
    //   12: getfield hostResolver : Lcom/aibrowser/desktop/document/HostResolver;
    //   15: aload_1
    //   16: invokeinterface resolve : (Ljava/lang/String;)Ljava/util/List;
    //   21: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   24: astore_2
    //   25: goto -> 41
    //   28: astore_1
    //   29: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   32: pop
    //   33: aload_1
    //   34: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   37: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: astore_2
    //   41: aload_2
    //   42: dup
    //   43: astore_2
    //   44: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   47: ifeq -> 54
    //   50: aconst_null
    //   51: goto -> 55
    //   54: aload_2
    //   55: checkcast java/util/List
    //   58: dup
    //   59: ifnonnull -> 66
    //   62: pop
    //   63: invokestatic emptyList : ()Ljava/util/List;
    //   66: dup
    //   67: astore_2
    //   68: checkcast java/util/Collection
    //   71: invokeinterface isEmpty : ()Z
    //   76: ifne -> 83
    //   79: iconst_1
    //   80: goto -> 84
    //   83: iconst_0
    //   84: ifeq -> 259
    //   87: aload_2
    //   88: checkcast java/lang/Iterable
    //   91: dup
    //   92: astore_1
    //   93: instanceof java/util/Collection
    //   96: ifeq -> 111
    //   99: aload_1
    //   100: checkcast java/util/Collection
    //   103: invokeinterface isEmpty : ()Z
    //   108: ifne -> 253
    //   111: aload_1
    //   112: invokeinterface iterator : ()Ljava/util/Iterator;
    //   117: astore_1
    //   118: aload_1
    //   119: invokeinterface hasNext : ()Z
    //   124: ifeq -> 253
    //   127: aload_1
    //   128: invokeinterface next : ()Ljava/lang/Object;
    //   133: dup
    //   134: astore_2
    //   135: checkcast java/net/InetAddress
    //   138: astore_2
    //   139: aload_0
    //   140: aload_2
    //   141: astore_3
    //   142: astore_2
    //   143: aload_3
    //   144: invokevirtual isAnyLocalAddress : ()Z
    //   147: ifne -> 241
    //   150: aload_3
    //   151: invokevirtual isLoopbackAddress : ()Z
    //   154: ifne -> 241
    //   157: aload_3
    //   158: invokevirtual isLinkLocalAddress : ()Z
    //   161: ifne -> 241
    //   164: aload_3
    //   165: invokevirtual isSiteLocalAddress : ()Z
    //   168: ifne -> 241
    //   171: aload_3
    //   172: invokevirtual isMulticastAddress : ()Z
    //   175: ifne -> 241
    //   178: aload_3
    //   179: dup
    //   180: astore_2
    //   181: instanceof java/net/Inet6Address
    //   184: ifeq -> 237
    //   187: aload_2
    //   188: checkcast java/net/Inet6Address
    //   191: invokevirtual getAddress : ()[B
    //   194: dup
    //   195: ldc 'getAddress(...)'
    //   197: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   200: invokestatic firstOrNull : ([B)Ljava/lang/Byte;
    //   203: dup
    //   204: ifnull -> 228
    //   207: invokevirtual byteValue : ()B
    //   210: sipush #254
    //   213: iand
    //   214: sipush #252
    //   217: if_icmpne -> 224
    //   220: iconst_1
    //   221: goto -> 230
    //   224: iconst_0
    //   225: goto -> 230
    //   228: pop
    //   229: iconst_0
    //   230: ifeq -> 237
    //   233: iconst_1
    //   234: goto -> 238
    //   237: iconst_0
    //   238: ifeq -> 245
    //   241: iconst_1
    //   242: goto -> 246
    //   245: iconst_0
    //   246: ifeq -> 118
    //   249: iconst_0
    //   250: goto -> 254
    //   253: iconst_1
    //   254: ifeq -> 259
    //   257: iconst_1
    //   258: ireturn
    //   259: iconst_0
    //   260: ireturn
    // Exception table:
    //   from	to	target	type
    //   2	25	28	java/lang/Throwable
  }
  
  private final URI rebuildHttpsUri(URI paramURI, String paramString) {
    Object object1;
    DesktopPdfSourceResolver desktopPdfSourceResolver = this;
    try {
      int i = paramURI.getPort();
      String str3 = paramString;
      String str4 = "https";
      String str5 = "/";
      String str1 = paramURI.getQuery();
      String str2 = (((paramString = paramURI.getPath()).length() == 0)) ? str5 : i;
      int j = i;
      str4 = str3;
      str5 = str4;
      object1 = Result.constructor-impl(new URI(str5, null, str4, j, str2, str1, null));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    return Result.isFailure-impl(object2 = object1) ? null : (URI)object2;
  }
  
  public DesktopPdfSourceResolver() {
    this(null, 1);
  }
  
  private static final List _init_$lambda$0(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    Intrinsics.checkNotNullExpressionValue(InetAddress.getAllByName(paramString), "getAllByName(...)");
    return ArraysKt.toList((Object[])InetAddress.getAllByName(paramString));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\005\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\005XT¢\006\002\n\000R\016\020\t\032\0020\005XT¢\006\002\n\000¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfSourceResolver$Companion;", "", "<init>", "()V", "PDF_MIME_TYPE", "", "PDF_EXTENSION", "CHROMIUM_EXTENSION_SCHEME", "PDF_VIEWER_EXTENSION_ID", "PDF_VIEWER_PATH", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfSourceResolver.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */