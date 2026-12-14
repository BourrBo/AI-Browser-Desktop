package com.aibrowser.desktop.search;

import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\020\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\003\n\002\030\002\n\000\b\b\030\000 \0312\0020\001:\001\031B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J1\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\nÊ\001\f\b\033\022\b\b\034\022\004\b\003\020\002¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchPairing;", "", "endpoint", "", "certificatePin", "oneTimeCode", "certificateDer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEndpoint", "()Ljava/lang/String;", "getCertificatePin", "getOneTimeCode", "getCertificateDer", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchPairing {
  public static final Companion Companion = new Companion((byte)0);
  
  private final String endpoint;
  
  private final String certificatePin;
  
  private final String oneTimeCode;
  
  private final String certificateDer;
  
  private static final Set<String> LEGACY_KEYS;
  
  public DesktopSearchPairing(String paramString1, String paramString2, String paramString3, String paramString4) {
    this.endpoint = paramString1;
    this.certificatePin = paramString2;
    this.oneTimeCode = paramString3;
    this.certificateDer = paramString4;
  }
  
  public final String getEndpoint() {
    return this.endpoint;
  }
  
  public final String getCertificatePin() {
    return this.certificatePin;
  }
  
  public final String getOneTimeCode() {
    return this.oneTimeCode;
  }
  
  public final String getCertificateDer() {
    return this.certificateDer;
  }
  
  public final String toString() {
    return "DesktopSearchPairing(endpoint=" + this.endpoint + ", certificatePin=" + this.certificatePin + ", oneTimeCode=" + this.oneTimeCode + ", certificateDer=" + this.certificateDer + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.endpoint.hashCode()) * 31 + this.certificatePin.hashCode()) * 31 + this.oneTimeCode.hashCode()) * 31 + this.certificateDer.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopSearchPairing))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.endpoint, ((DesktopSearchPairing)paramObject).endpoint) ? false : (!Intrinsics.areEqual(this.certificatePin, ((DesktopSearchPairing)paramObject).certificatePin) ? false : (!Intrinsics.areEqual(this.oneTimeCode, ((DesktopSearchPairing)paramObject).oneTimeCode) ? false : (!!Intrinsics.areEqual(this.certificateDer, ((DesktopSearchPairing)paramObject).certificateDer))));
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[5])[0] = "v";
    arrayOfString[1] = "e";
    arrayOfString[2] = "p";
    arrayOfString[3] = "c";
    arrayOfString[4] = "t";
    LEGACY_KEYS = SetsKt.setOf((Object[])arrayOfString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\006\n\002\020\022\n\002\b\002\n\002\020\013\n\000\n\002\030\002\n\002\b\003\n\002\020\b\n\002\b\003\n\002\020\"\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\004\030\0010\0052\006\020\006\032\0020\007J\020\020\b\032\0020\0052\006\020\t\032\0020\nH\002J\020\020\013\032\0020\0052\006\020\t\032\0020\nH\002J(\020\f\032\0020\0052\006\020\r\032\0020\0072\006\020\016\032\0020\0072\006\020\017\032\0020\0072\006\020\020\032\0020\021H\002J\020\020\022\032\0020\0072\006\020\006\032\0020\007H\002J\020\020\023\032\0020\0242\006\020\006\032\0020\007H\002J\025\020\025\032\0020\0262\006\020\006\032\0020\021H\000¢\006\002\b\027R\016\020\030\032\0020\007XT¢\006\002\n\000R\016\020\031\032\0020\032XT¢\006\002\n\000R\016\020\033\032\0020\032XT¢\006\002\n\000R\016\020\034\032\0020\032XT¢\006\002\n\000R\024\020\035\032\b\022\004\022\0020\0070\036X\004¢\006\002\n\000¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchPairing$Companion;", "", "<init>", "()V", "parse", "Lcom/aibrowser/desktop/search/DesktopSearchPairing;", "value", "", "parseCompact", "uri", "Ljava/net/URI;", "parseLegacy", "validated", "endpoint", "pin", "code", "certificateBytes", "", "normalizeEndpoint", "isPrivateIpv4", "", "parseCertificate", "Ljava/security/cert/X509Certificate;", "parseCertificate$AI_Browser_desktop_app", "PATH_PREFIX", "MAX_TOKEN_CHARACTERS", "", "MAX_COMPRESSED_BYTES", "MAX_LEGACY_FIELD_CHARACTERS", "LEGACY_KEYS", "", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final DesktopSearchPairing parse(String param1String) {
      // Byte code:
      //   0: aload_1
      //   1: ldc 'value'
      //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
      //   6: aload_0
      //   7: astore_2
      //   8: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   11: pop
      //   12: aload_2
      //   13: checkcast com/aibrowser/desktop/search/DesktopSearchPairing$Companion
      //   16: astore_2
      //   17: new java/net/URI
      //   20: dup
      //   21: aload_1
      //   22: checkcast java/lang/CharSequence
      //   25: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
      //   28: invokevirtual toString : ()Ljava/lang/String;
      //   31: invokespecial <init> : (Ljava/lang/String;)V
      //   34: dup
      //   35: astore_1
      //   36: invokevirtual getScheme : ()Ljava/lang/String;
      //   39: ldc 'aibrowser-search'
      //   41: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   44: ifeq -> 78
      //   47: aload_1
      //   48: invokevirtual getHost : ()Ljava/lang/String;
      //   51: ldc 'pair'
      //   53: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   56: ifeq -> 78
      //   59: aload_1
      //   60: invokevirtual getUserInfo : ()Ljava/lang/String;
      //   63: ifnonnull -> 78
      //   66: aload_1
      //   67: invokevirtual getPort : ()I
      //   70: iconst_m1
      //   71: if_icmpne -> 78
      //   74: iconst_1
      //   75: goto -> 79
      //   78: iconst_0
      //   79: ifne -> 97
      //   82: ldc 'Failed requirement.'
      //   84: astore_1
      //   85: new java/lang/IllegalArgumentException
      //   88: dup
      //   89: aload_1
      //   90: invokevirtual toString : ()Ljava/lang/String;
      //   93: invokespecial <init> : (Ljava/lang/String;)V
      //   96: athrow
      //   97: aload_1
      //   98: invokevirtual getRawFragment : ()Ljava/lang/String;
      //   101: ifnonnull -> 108
      //   104: iconst_1
      //   105: goto -> 109
      //   108: iconst_0
      //   109: ifne -> 127
      //   112: ldc 'Failed requirement.'
      //   114: astore_1
      //   115: new java/lang/IllegalArgumentException
      //   118: dup
      //   119: aload_1
      //   120: invokevirtual toString : ()Ljava/lang/String;
      //   123: invokespecial <init> : (Ljava/lang/String;)V
      //   126: athrow
      //   127: aload_1
      //   128: invokevirtual getRawPath : ()Ljava/lang/String;
      //   131: dup
      //   132: ldc 'getRawPath(...)'
      //   134: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   137: ldc '/v2/'
      //   139: iconst_0
      //   140: iconst_2
      //   141: aconst_null
      //   142: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
      //   145: ifeq -> 528
      //   148: aload_2
      //   149: aload_1
      //   150: astore_2
      //   151: astore_1
      //   152: aload_2
      //   153: invokevirtual getRawQuery : ()Ljava/lang/String;
      //   156: ifnonnull -> 163
      //   159: iconst_1
      //   160: goto -> 164
      //   163: iconst_0
      //   164: ifne -> 182
      //   167: ldc 'Failed requirement.'
      //   169: astore_2
      //   170: new java/lang/IllegalArgumentException
      //   173: dup
      //   174: aload_2
      //   175: invokevirtual toString : ()Ljava/lang/String;
      //   178: invokespecial <init> : (Ljava/lang/String;)V
      //   181: athrow
      //   182: aload_2
      //   183: invokevirtual getRawPath : ()Ljava/lang/String;
      //   186: dup
      //   187: ldc 'getRawPath(...)'
      //   189: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   192: ldc '/v2/'
      //   194: checkcast java/lang/CharSequence
      //   197: invokestatic removePrefix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
      //   200: dup
      //   201: astore_3
      //   202: invokevirtual length : ()I
      //   205: istore_2
      //   206: iload_2
      //   207: ifle -> 225
      //   210: iload_2
      //   211: sipush #3073
      //   214: if_icmpge -> 221
      //   217: iconst_1
      //   218: goto -> 226
      //   221: iconst_0
      //   222: goto -> 226
      //   225: iconst_0
      //   226: ifne -> 244
      //   229: ldc 'Failed requirement.'
      //   231: astore_3
      //   232: new java/lang/IllegalArgumentException
      //   235: dup
      //   236: aload_3
      //   237: invokevirtual toString : ()Ljava/lang/String;
      //   240: invokespecial <init> : (Ljava/lang/String;)V
      //   243: athrow
      //   244: invokestatic getUrlDecoder : ()Ljava/util/Base64$Decoder;
      //   247: aload_3
      //   248: invokevirtual decode : (Ljava/lang/String;)[B
      //   251: dup
      //   252: astore_2
      //   253: arraylength
      //   254: istore_3
      //   255: iload_3
      //   256: ifle -> 274
      //   259: iload_3
      //   260: sipush #2049
      //   263: if_icmpge -> 270
      //   266: iconst_1
      //   267: goto -> 275
      //   270: iconst_0
      //   271: goto -> 275
      //   274: iconst_0
      //   275: ifne -> 295
      //   278: ldc 'Failed requirement.'
      //   280: astore #4
      //   282: new java/lang/IllegalArgumentException
      //   285: dup
      //   286: aload #4
      //   288: invokevirtual toString : ()Ljava/lang/String;
      //   291: invokespecial <init> : (Ljava/lang/String;)V
      //   294: athrow
      //   295: new java/io/DataInputStream
      //   298: dup
      //   299: new java/util/zip/InflaterInputStream
      //   302: dup
      //   303: new java/io/ByteArrayInputStream
      //   306: dup
      //   307: aload_2
      //   308: invokespecial <init> : ([B)V
      //   311: checkcast java/io/InputStream
      //   314: invokespecial <init> : (Ljava/io/InputStream;)V
      //   317: checkcast java/io/InputStream
      //   320: invokespecial <init> : (Ljava/io/InputStream;)V
      //   323: dup
      //   324: astore_3
      //   325: invokevirtual readUnsignedByte : ()I
      //   328: newarray byte
      //   330: dup
      //   331: astore_2
      //   332: astore #5
      //   334: aload_3
      //   335: aload #5
      //   337: invokevirtual readFully : ([B)V
      //   340: aload_2
      //   341: invokestatic decodeToString : ([B)Ljava/lang/String;
      //   344: astore #4
      //   346: bipush #32
      //   348: newarray byte
      //   350: dup
      //   351: astore #5
      //   353: astore #6
      //   355: aload_3
      //   356: aload #6
      //   358: invokevirtual readFully : ([B)V
      //   361: aload #5
      //   363: astore_2
      //   364: bipush #32
      //   366: newarray byte
      //   368: dup
      //   369: astore #6
      //   371: astore #7
      //   373: aload_3
      //   374: aload #7
      //   376: invokevirtual readFully : ([B)V
      //   379: aload #6
      //   381: astore #5
      //   383: aload_3
      //   384: invokevirtual readUnsignedShort : ()I
      //   387: dup
      //   388: istore #7
      //   390: istore #8
      //   392: iload #8
      //   394: ifle -> 413
      //   397: iload #8
      //   399: sipush #2049
      //   402: if_icmpge -> 409
      //   405: iconst_1
      //   406: goto -> 414
      //   409: iconst_0
      //   410: goto -> 414
      //   413: iconst_0
      //   414: ifne -> 432
      //   417: ldc 'Failed requirement.'
      //   419: astore_3
      //   420: new java/lang/IllegalArgumentException
      //   423: dup
      //   424: aload_3
      //   425: invokevirtual toString : ()Ljava/lang/String;
      //   428: invokespecial <init> : (Ljava/lang/String;)V
      //   431: athrow
      //   432: iload #7
      //   434: newarray byte
      //   436: dup
      //   437: astore #7
      //   439: astore #8
      //   441: aload_3
      //   442: aload #8
      //   444: invokevirtual readFully : ([B)V
      //   447: aload #7
      //   449: astore #6
      //   451: aload_3
      //   452: invokevirtual read : ()I
      //   455: iconst_m1
      //   456: if_icmpne -> 463
      //   459: iconst_1
      //   460: goto -> 464
      //   463: iconst_0
      //   464: ifne -> 484
      //   467: ldc 'Failed requirement.'
      //   469: astore #8
      //   471: new java/lang/IllegalArgumentException
      //   474: dup
      //   475: aload #8
      //   477: invokevirtual toString : ()Ljava/lang/String;
      //   480: invokespecial <init> : (Ljava/lang/String;)V
      //   483: athrow
      //   484: invokestatic getEncoder : ()Ljava/util/Base64$Encoder;
      //   487: aload_2
      //   488: invokevirtual encodeToString : ([B)Ljava/lang/String;
      //   491: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
      //   496: astore #7
      //   498: aload_1
      //   499: aload #4
      //   501: aload #7
      //   503: invokestatic getUrlEncoder : ()Ljava/util/Base64$Encoder;
      //   506: invokevirtual withoutPadding : ()Ljava/util/Base64$Encoder;
      //   509: aload #5
      //   511: invokevirtual encodeToString : ([B)Ljava/lang/String;
      //   514: dup
      //   515: ldc 'encodeToString(...)'
      //   517: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   520: aload #6
      //   522: invokespecial validated : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)Lcom/aibrowser/desktop/search/DesktopSearchPairing;
      //   525: goto -> 1030
      //   528: aload_2
      //   529: aload_1
      //   530: astore_2
      //   531: astore_1
      //   532: iconst_2
      //   533: anewarray java/lang/String
      //   536: dup
      //   537: astore_3
      //   538: iconst_0
      //   539: ldc ''
      //   541: aastore
      //   542: aload_3
      //   543: iconst_1
      //   544: ldc '/'
      //   546: aastore
      //   547: aload_3
      //   548: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
      //   551: aload_2
      //   552: invokevirtual getPath : ()Ljava/lang/String;
      //   555: invokeinterface contains : (Ljava/lang/Object;)Z
      //   560: ifne -> 578
      //   563: ldc 'Failed requirement.'
      //   565: astore_2
      //   566: new java/lang/IllegalArgumentException
      //   569: dup
      //   570: aload_2
      //   571: invokevirtual toString : ()Ljava/lang/String;
      //   574: invokespecial <init> : (Ljava/lang/String;)V
      //   577: athrow
      //   578: aload_2
      //   579: invokevirtual getRawQuery : ()Ljava/lang/String;
      //   582: dup
      //   583: ifnonnull -> 589
      //   586: pop
      //   587: ldc ''
      //   589: checkcast java/lang/CharSequence
      //   592: iconst_1
      //   593: newarray char
      //   595: dup
      //   596: astore_2
      //   597: iconst_0
      //   598: bipush #38
      //   600: castore
      //   601: aload_2
      //   602: iconst_0
      //   603: iconst_0
      //   604: bipush #6
      //   606: aconst_null
      //   607: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
      //   610: checkcast java/lang/Iterable
      //   613: dup
      //   614: astore_2
      //   615: astore #4
      //   617: new java/util/ArrayList
      //   620: dup
      //   621: aload_2
      //   622: bipush #10
      //   624: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
      //   627: invokespecial <init> : (I)V
      //   630: checkcast java/util/Collection
      //   633: astore_2
      //   634: aload #4
      //   636: invokeinterface iterator : ()Ljava/util/Iterator;
      //   641: astore #6
      //   643: aload #6
      //   645: invokeinterface hasNext : ()Z
      //   650: ifeq -> 706
      //   653: aload #6
      //   655: invokeinterface next : ()Ljava/lang/Object;
      //   660: astore #7
      //   662: aload_2
      //   663: aload #7
      //   665: checkcast java/lang/String
      //   668: astore #8
      //   670: astore #4
      //   672: aload #8
      //   674: checkcast java/lang/CharSequence
      //   677: iconst_1
      //   678: newarray char
      //   680: dup
      //   681: astore_3
      //   682: iconst_0
      //   683: bipush #61
      //   685: castore
      //   686: aload_3
      //   687: iconst_0
      //   688: iconst_2
      //   689: iconst_2
      //   690: aconst_null
      //   691: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
      //   694: aload #4
      //   696: swap
      //   697: invokeinterface add : (Ljava/lang/Object;)Z
      //   702: pop
      //   703: goto -> 643
      //   706: aload_2
      //   707: checkcast java/util/List
      //   710: dup
      //   711: astore_3
      //   712: invokeinterface size : ()I
      //   717: invokestatic access$getLEGACY_KEYS$cp : ()Ljava/util/Set;
      //   720: invokeinterface size : ()I
      //   725: if_icmpne -> 807
      //   728: aload_3
      //   729: checkcast java/lang/Iterable
      //   732: dup
      //   733: astore_2
      //   734: checkcast java/util/Collection
      //   737: invokeinterface isEmpty : ()Z
      //   742: ifne -> 799
      //   745: aload_2
      //   746: invokeinterface iterator : ()Ljava/util/Iterator;
      //   751: astore #4
      //   753: aload #4
      //   755: invokeinterface hasNext : ()Z
      //   760: ifeq -> 799
      //   763: aload #4
      //   765: invokeinterface next : ()Ljava/lang/Object;
      //   770: dup
      //   771: astore_2
      //   772: checkcast java/util/List
      //   775: dup
      //   776: astore #5
      //   778: invokeinterface size : ()I
      //   783: iconst_2
      //   784: if_icmpne -> 791
      //   787: iconst_1
      //   788: goto -> 792
      //   791: iconst_0
      //   792: ifne -> 753
      //   795: iconst_0
      //   796: goto -> 800
      //   799: iconst_1
      //   800: ifeq -> 807
      //   803: iconst_1
      //   804: goto -> 808
      //   807: iconst_0
      //   808: ifne -> 826
      //   811: ldc 'Failed requirement.'
      //   813: astore_3
      //   814: new java/lang/IllegalArgumentException
      //   817: dup
      //   818: aload_3
      //   819: invokevirtual toString : ()Ljava/lang/String;
      //   822: invokespecial <init> : (Ljava/lang/String;)V
      //   825: athrow
      //   826: aload_3
      //   827: checkcast java/lang/Iterable
      //   830: dup
      //   831: astore_3
      //   832: bipush #10
      //   834: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
      //   837: invokestatic mapCapacity : (I)I
      //   840: bipush #16
      //   842: invokestatic coerceAtLeast : (II)I
      //   845: istore_2
      //   846: aload_3
      //   847: astore #5
      //   849: new java/util/LinkedHashMap
      //   852: dup
      //   853: iload_2
      //   854: invokespecial <init> : (I)V
      //   857: checkcast java/util/Map
      //   860: astore #6
      //   862: aload #5
      //   864: invokeinterface iterator : ()Ljava/util/Iterator;
      //   869: astore #8
      //   871: aload #8
      //   873: invokeinterface hasNext : ()Z
      //   878: ifeq -> 933
      //   881: aload #8
      //   883: invokeinterface next : ()Ljava/lang/Object;
      //   888: astore_2
      //   889: aload #6
      //   891: astore_3
      //   892: aload_2
      //   893: checkcast java/util/List
      //   896: dup
      //   897: astore_2
      //   898: iconst_0
      //   899: invokeinterface get : (I)Ljava/lang/Object;
      //   904: aload_2
      //   905: iconst_1
      //   906: invokeinterface get : (I)Ljava/lang/Object;
      //   911: invokestatic to : (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
      //   914: astore_2
      //   915: aload_3
      //   916: aload_2
      //   917: invokevirtual getFirst : ()Ljava/lang/Object;
      //   920: aload_2
      //   921: invokevirtual getSecond : ()Ljava/lang/Object;
      //   924: invokeinterface put : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      //   929: pop
      //   930: goto -> 871
      //   933: aload #6
      //   935: dup
      //   936: astore_2
      //   937: invokeinterface keySet : ()Ljava/util/Set;
      //   942: invokestatic access$getLEGACY_KEYS$cp : ()Ljava/util/Set;
      //   945: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   948: ifeq -> 969
      //   951: aload_2
      //   952: ldc 'v'
      //   954: invokestatic getValue : (Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;
      //   957: ldc '1'
      //   959: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   962: ifeq -> 969
      //   965: iconst_1
      //   966: goto -> 970
      //   969: iconst_0
      //   970: ifne -> 990
      //   973: ldc 'Failed requirement.'
      //   975: astore #4
      //   977: new java/lang/IllegalArgumentException
      //   980: dup
      //   981: aload #4
      //   983: invokevirtual toString : ()Ljava/lang/String;
      //   986: invokespecial <init> : (Ljava/lang/String;)V
      //   989: athrow
      //   990: aload_1
      //   991: aload_2
      //   992: ldc 'e'
      //   994: invokestatic parseLegacy$decode : (Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
      //   997: aload_2
      //   998: ldc 'p'
      //   1000: invokestatic parseLegacy$decode : (Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
      //   1003: aload_2
      //   1004: ldc 'c'
      //   1006: invokestatic parseLegacy$decode : (Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
      //   1009: invokestatic getUrlDecoder : ()Ljava/util/Base64$Decoder;
      //   1012: aload_2
      //   1013: ldc 't'
      //   1015: invokestatic parseLegacy$decode : (Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;
      //   1018: invokevirtual decode : (Ljava/lang/String;)[B
      //   1021: dup
      //   1022: ldc 'decode(...)'
      //   1024: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   1027: invokespecial validated : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)Lcom/aibrowser/desktop/search/DesktopSearchPairing;
      //   1030: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   1033: astore_2
      //   1034: goto -> 1050
      //   1037: astore_1
      //   1038: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   1041: pop
      //   1042: aload_1
      //   1043: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
      //   1046: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   1049: astore_2
      //   1050: aload_2
      //   1051: dup
      //   1052: astore_2
      //   1053: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
      //   1056: ifeq -> 1063
      //   1059: aconst_null
      //   1060: goto -> 1064
      //   1063: aload_2
      //   1064: checkcast com/aibrowser/desktop/search/DesktopSearchPairing
      //   1067: areturn
      // Exception table:
      //   from	to	target	type
      //   8	1034	1037	java/lang/Throwable
    }
    
    private final DesktopSearchPairing validated(String param1String1, String param1String2, String param1String3, byte[] param1ArrayOfbyte) {
      param1String1 = normalizeEndpoint(param1String1);
      HttpUrl httpUrl;
      int i = (httpUrl = HttpUrl.Companion.get(param1String1)).port();
      if (!((((1024 <= i) ? ((i < 65536)) : false) && isPrivateIpv4(httpUrl.host())) ? 1 : 0)) {
        param1String1 = "Failed requirement.";
        throw new IllegalArgumentException(param1String1.toString());
      } 
      if (!(((Base64.getUrlDecoder().decode(param1String3)).length == 32) ? 1 : 0)) {
        param1String1 = "Failed requirement.";
        throw new IllegalArgumentException(param1String1.toString());
      } 
      i = param1ArrayOfbyte.length;
      if (!((i > 0) ? ((i < 2049) ? 1 : 0) : 0)) {
        param1String1 = "Failed requirement.";
        throw new IllegalArgumentException(param1String1.toString());
      } 
      X509Certificate x509Certificate = parseCertificate$AI_Browser_desktop_app(param1ArrayOfbyte);
      if (!Intrinsics.areEqual(CertificatePinner.Companion.pin(x509Certificate), param1String2)) {
        param1String1 = "Failed requirement.";
        throw new IllegalArgumentException(param1String1.toString());
      } 
      Intrinsics.checkNotNullExpressionValue(Base64.getUrlEncoder().withoutPadding().encodeToString(param1ArrayOfbyte), "encodeToString(...)");
      return new DesktopSearchPairing(param1String1, param1String2, param1String3, Base64.getUrlEncoder().withoutPadding().encodeToString(param1ArrayOfbyte));
    }
    
    private static String normalizeEndpoint(String param1String) {
      // Byte code:
      //   0: new java/net/URI
      //   3: dup
      //   4: aload_0
      //   5: invokespecial <init> : (Ljava/lang/String;)V
      //   8: dup
      //   9: astore_0
      //   10: invokevirtual getScheme : ()Ljava/lang/String;
      //   13: ldc 'https'
      //   15: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
      //   18: ifeq -> 52
      //   21: aload_0
      //   22: invokevirtual getHost : ()Ljava/lang/String;
      //   25: checkcast java/lang/CharSequence
      //   28: dup
      //   29: astore_1
      //   30: ifnull -> 40
      //   33: aload_1
      //   34: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
      //   37: ifeq -> 44
      //   40: iconst_1
      //   41: goto -> 45
      //   44: iconst_0
      //   45: ifne -> 52
      //   48: iconst_1
      //   49: goto -> 53
      //   52: iconst_0
      //   53: ifne -> 71
      //   56: ldc 'Failed requirement.'
      //   58: astore_0
      //   59: new java/lang/IllegalArgumentException
      //   62: dup
      //   63: aload_0
      //   64: invokevirtual toString : ()Ljava/lang/String;
      //   67: invokespecial <init> : (Ljava/lang/String;)V
      //   70: athrow
      //   71: aload_0
      //   72: invokevirtual getUserInfo : ()Ljava/lang/String;
      //   75: ifnonnull -> 127
      //   78: aload_0
      //   79: invokevirtual getQuery : ()Ljava/lang/String;
      //   82: ifnonnull -> 127
      //   85: aload_0
      //   86: invokevirtual getFragment : ()Ljava/lang/String;
      //   89: ifnonnull -> 127
      //   92: iconst_2
      //   93: anewarray java/lang/String
      //   96: dup
      //   97: astore_1
      //   98: iconst_0
      //   99: ldc ''
      //   101: aastore
      //   102: aload_1
      //   103: iconst_1
      //   104: ldc '/'
      //   106: aastore
      //   107: aload_1
      //   108: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
      //   111: aload_0
      //   112: invokevirtual getPath : ()Ljava/lang/String;
      //   115: invokeinterface contains : (Ljava/lang/Object;)Z
      //   120: ifeq -> 127
      //   123: iconst_1
      //   124: goto -> 128
      //   127: iconst_0
      //   128: ifne -> 146
      //   131: ldc 'Failed requirement.'
      //   133: astore_0
      //   134: new java/lang/IllegalArgumentException
      //   137: dup
      //   138: aload_0
      //   139: invokevirtual toString : ()Ljava/lang/String;
      //   142: invokespecial <init> : (Ljava/lang/String;)V
      //   145: athrow
      //   146: new java/net/URI
      //   149: dup
      //   150: ldc 'https'
      //   152: aconst_null
      //   153: aload_0
      //   154: invokevirtual getHost : ()Ljava/lang/String;
      //   157: aload_0
      //   158: invokevirtual getPort : ()I
      //   161: aconst_null
      //   162: aconst_null
      //   163: aconst_null
      //   164: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      //   167: invokevirtual toASCIIString : ()Ljava/lang/String;
      //   170: dup
      //   171: ldc 'toASCIIString(...)'
      //   173: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   176: areturn
    }
    
    private static boolean isPrivateIpv4(String param1String) {
      // Byte code:
      //   0: aload_0
      //   1: checkcast java/lang/CharSequence
      //   4: iconst_1
      //   5: newarray char
      //   7: dup
      //   8: astore_1
      //   9: iconst_0
      //   10: bipush #46
      //   12: castore
      //   13: aload_1
      //   14: iconst_0
      //   15: iconst_0
      //   16: bipush #6
      //   18: aconst_null
      //   19: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
      //   22: checkcast java/lang/Iterable
      //   25: dup
      //   26: astore_1
      //   27: astore_1
      //   28: new java/util/ArrayList
      //   31: dup
      //   32: invokespecial <init> : ()V
      //   35: checkcast java/util/Collection
      //   38: astore_2
      //   39: aload_1
      //   40: dup
      //   41: astore_0
      //   42: invokeinterface iterator : ()Ljava/util/Iterator;
      //   47: astore_0
      //   48: aload_0
      //   49: invokeinterface hasNext : ()Z
      //   54: ifeq -> 95
      //   57: aload_0
      //   58: invokeinterface next : ()Ljava/lang/Object;
      //   63: dup
      //   64: astore_1
      //   65: dup
      //   66: astore_1
      //   67: checkcast java/lang/String
      //   70: dup
      //   71: astore_1
      //   72: invokestatic toIntOrNull : (Ljava/lang/String;)Ljava/lang/Integer;
      //   75: dup
      //   76: ifnull -> 91
      //   79: astore_1
      //   80: aload_2
      //   81: aload_1
      //   82: invokeinterface add : (Ljava/lang/Object;)Z
      //   87: pop
      //   88: goto -> 48
      //   91: pop
      //   92: goto -> 48
      //   95: aload_2
      //   96: checkcast java/util/List
      //   99: dup
      //   100: astore_0
      //   101: invokeinterface size : ()I
      //   106: iconst_4
      //   107: if_icmpne -> 304
      //   110: aload_0
      //   111: checkcast java/lang/Iterable
      //   114: dup
      //   115: astore_1
      //   116: checkcast java/util/Collection
      //   119: invokeinterface isEmpty : ()Z
      //   124: ifne -> 185
      //   127: aload_1
      //   128: invokeinterface iterator : ()Ljava/util/Iterator;
      //   133: astore_1
      //   134: aload_1
      //   135: invokeinterface hasNext : ()Z
      //   140: ifeq -> 185
      //   143: aload_1
      //   144: invokeinterface next : ()Ljava/lang/Object;
      //   149: dup
      //   150: astore_2
      //   151: checkcast java/lang/Number
      //   154: invokevirtual intValue : ()I
      //   157: istore_2
      //   158: iload_2
      //   159: iflt -> 177
      //   162: iload_2
      //   163: sipush #256
      //   166: if_icmpge -> 173
      //   169: iconst_1
      //   170: goto -> 178
      //   173: iconst_0
      //   174: goto -> 178
      //   177: iconst_0
      //   178: ifne -> 134
      //   181: iconst_0
      //   182: goto -> 186
      //   185: iconst_1
      //   186: ifeq -> 304
      //   189: aload_0
      //   190: iconst_0
      //   191: invokeinterface get : (I)Ljava/lang/Object;
      //   196: checkcast java/lang/Number
      //   199: invokevirtual intValue : ()I
      //   202: bipush #10
      //   204: if_icmpeq -> 302
      //   207: aload_0
      //   208: iconst_0
      //   209: invokeinterface get : (I)Ljava/lang/Object;
      //   214: checkcast java/lang/Number
      //   217: invokevirtual intValue : ()I
      //   220: sipush #172
      //   223: if_icmpne -> 264
      //   226: aload_0
      //   227: iconst_1
      //   228: invokeinterface get : (I)Ljava/lang/Object;
      //   233: checkcast java/lang/Number
      //   236: invokevirtual intValue : ()I
      //   239: istore_1
      //   240: bipush #16
      //   242: iload_1
      //   243: if_icmpgt -> 260
      //   246: iload_1
      //   247: bipush #32
      //   249: if_icmpge -> 256
      //   252: iconst_1
      //   253: goto -> 261
      //   256: iconst_0
      //   257: goto -> 261
      //   260: iconst_0
      //   261: ifne -> 302
      //   264: aload_0
      //   265: iconst_0
      //   266: invokeinterface get : (I)Ljava/lang/Object;
      //   271: checkcast java/lang/Number
      //   274: invokevirtual intValue : ()I
      //   277: sipush #192
      //   280: if_icmpne -> 304
      //   283: aload_0
      //   284: iconst_1
      //   285: invokeinterface get : (I)Ljava/lang/Object;
      //   290: checkcast java/lang/Number
      //   293: invokevirtual intValue : ()I
      //   296: sipush #168
      //   299: if_icmpne -> 304
      //   302: iconst_1
      //   303: ireturn
      //   304: iconst_0
      //   305: ireturn
    }
    
    public static X509Certificate parseCertificate$AI_Browser_desktop_app(byte[] param1ArrayOfbyte) {
      Intrinsics.checkNotNullParameter(param1ArrayOfbyte, "value");
      Certificate certificate1;
      Intrinsics.checkNotNull(certificate1 = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(param1ArrayOfbyte)), "null cannot be cast to non-null type java.security.cert.X509Certificate");
      Certificate certificate2;
      (certificate2 = certificate1 = certificate1).checkValidity();
      return (X509Certificate)certificate1;
    }
    
    private static final String parseLegacy$decode(Map<String, String> param1Map, String param1String) {
      Intrinsics.checkNotNullExpressionValue(Base64.getUrlDecoder().decode((String)MapsKt.getValue(param1Map, param1String)), "decode(...)");
      String str;
      if (!(((param1String = str = StringsKt.decodeToString(Base64.getUrlDecoder().decode((String)MapsKt.getValue(param1Map, param1String)))).length() <= 4096) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      return str;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchPairing.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */