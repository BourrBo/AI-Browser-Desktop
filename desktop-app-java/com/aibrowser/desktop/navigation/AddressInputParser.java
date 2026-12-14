package com.aibrowser.desktop.navigation;

import java.net.IDN;
import java.net.URI;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\000\n\002\020\016\n\002\b\n\n\002\020\"\n\000\n\002\030\002\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\"\020\b\032\0020\0072\006\020\006\032\0020\0072\b\b\002\020\t\032\0020\0072\b\b\002\020\n\032\0020\005J\020\020\013\032\0020\0052\006\020\f\032\0020\007H\002J\020\020\r\032\0020\0072\006\020\f\032\0020\007H\002J\020\020\016\032\0020\0072\006\020\f\032\0020\007H\002R\016\020\017\032\0020\007XT¢\006\002\n\000R\016\020\020\032\0020\007XT¢\006\002\n\000R\024\020\021\032\b\022\004\022\0020\0070\022X\004¢\006\002\n\000R\016\020\023\032\0020\024X\004¢\006\002\n\000Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\002¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/navigation/AddressInputParser;", "", "<init>", "()V", "isSearchQuery", "", "input", "", "resolve", "searchTemplate", "httpsOnly", "looksLikeHost", "value", "normalizeHostUrl", "encodeQuery", "HOME_URL", "DEFAULT_SEARCH_TEMPLATE", "ALLOWED_SCHEMES", "", "IPV4", "Lkotlin/text/Regex;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class AddressInputParser {
  public static final AddressInputParser INSTANCE = new AddressInputParser();
  
  private static final Set<String> ALLOWED_SCHEMES;
  
  private static final Regex IPV4 = new Regex("(?:[0-9]{1,3}\\.){3}[0-9]{1,3}");
  
  public final boolean isSearchQuery(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'input'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: checkcast java/lang/CharSequence
    //   10: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   13: invokevirtual toString : ()Ljava/lang/String;
    //   16: dup
    //   17: astore_1
    //   18: checkcast java/lang/CharSequence
    //   21: invokeinterface length : ()I
    //   26: ifne -> 33
    //   29: iconst_1
    //   30: goto -> 34
    //   33: iconst_0
    //   34: ifeq -> 39
    //   37: iconst_0
    //   38: ireturn
    //   39: aload_1
    //   40: ldc 'aibrowser://home'
    //   42: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   45: ifeq -> 50
    //   48: iconst_0
    //   49: ireturn
    //   50: aload_0
    //   51: astore_2
    //   52: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   55: pop
    //   56: aload_2
    //   57: checkcast com/aibrowser/desktop/navigation/AddressInputParser
    //   60: pop
    //   61: new java/net/URI
    //   64: dup
    //   65: aload_1
    //   66: invokespecial <init> : (Ljava/lang/String;)V
    //   69: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   72: astore_2
    //   73: goto -> 89
    //   76: astore_2
    //   77: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   80: pop
    //   81: aload_2
    //   82: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   85: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   88: astore_2
    //   89: aload_2
    //   90: dup
    //   91: astore_2
    //   92: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   95: ifeq -> 102
    //   98: aconst_null
    //   99: goto -> 103
    //   102: aload_2
    //   103: checkcast java/net/URI
    //   106: dup
    //   107: astore_2
    //   108: ifnull -> 179
    //   111: getstatic com/aibrowser/desktop/navigation/AddressInputParser.ALLOWED_SCHEMES : Ljava/util/Set;
    //   114: checkcast java/lang/Iterable
    //   117: aload_2
    //   118: invokevirtual getScheme : ()Ljava/lang/String;
    //   121: dup
    //   122: ifnull -> 140
    //   125: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   128: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   131: dup
    //   132: ldc 'toLowerCase(...)'
    //   134: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   137: goto -> 142
    //   140: pop
    //   141: aconst_null
    //   142: invokestatic contains : (Ljava/lang/Iterable;Ljava/lang/Object;)Z
    //   145: ifeq -> 179
    //   148: aload_2
    //   149: invokevirtual getHost : ()Ljava/lang/String;
    //   152: checkcast java/lang/CharSequence
    //   155: dup
    //   156: astore_2
    //   157: ifnull -> 167
    //   160: aload_2
    //   161: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   164: ifeq -> 171
    //   167: iconst_1
    //   168: goto -> 172
    //   171: iconst_0
    //   172: ifne -> 179
    //   175: iconst_1
    //   176: goto -> 180
    //   179: iconst_0
    //   180: dup
    //   181: istore_2
    //   182: ifne -> 194
    //   185: aload_1
    //   186: invokestatic looksLikeHost : (Ljava/lang/String;)Z
    //   189: ifne -> 194
    //   192: iconst_1
    //   193: ireturn
    //   194: iconst_0
    //   195: ireturn
    // Exception table:
    //   from	to	target	type
    //   52	73	76	java/lang/Throwable
  }
  
  public final String resolve(String paramString1, String paramString2, boolean paramBoolean) {
    CharSequence charSequence;
    Intrinsics.checkNotNullParameter(paramString1, "input");
    Intrinsics.checkNotNullParameter(paramString2, "searchTemplate");
    paramString1 = StringsKt.trim(paramString1).toString();
    AddressInputParser addressInputParser = this;
    try {
      object1 = Result.constructor-impl(new URI(paramString1));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    Object object1 = Result.isFailure-impl(object2 = object1) ? null : (URI)object2;
    if ((((CharSequence)paramString1).length() == 0))
      return "aibrowser://home"; 
    if (Intrinsics.areEqual(paramString1, "aibrowser://home"))
      return "aibrowser://home"; 
    if (object1 != null) {
      if (object1.getScheme() != null) {
        Intrinsics.checkNotNullExpressionValue(object1.getScheme().toLowerCase(Locale.ROOT), "toLowerCase(...)");
      } else {
        object1.getScheme().toLowerCase(Locale.ROOT);
      } 
      if (CollectionsKt.contains(ALLOWED_SCHEMES, null) && !(((object2 = object1.getHost()) == null || StringsKt.isBlank((CharSequence)object2)) ? 1 : 0)) {
        object2 = object1.normalize().toASCIIString();
        if (paramBoolean) {
          Intrinsics.checkNotNull(object2);
          if (StringsKt.startsWith((String)object2, "http://", true))
            return "https://" + StringsKt.substringAfter$default((String)object2, "://", null, 2, null); 
        } 
        Intrinsics.checkNotNull(object1 = object2);
        return (String)object1;
      } 
    } 
    if (looksLikeHost(paramString1)) {
      paramString1 = "https://" + (paramString1 = paramString1);
      URI uRI;
      if ((uRI = new URI(paramString1)).getHost() == null) {
        (uRI = new URI(paramString1)).getHost();
        paramString2 = "Required value was null.";
        throw new IllegalArgumentException(paramString2.toString());
      } 
      paramString2 = IDN.toASCII((uRI = new URI(paramString1)).getHost());
      int j = uRI.getPort();
      object1 = paramString2;
      String str1 = uRI.getUserInfo();
      str = uRI.getFragment();
      charSequence = uRI.getQuery();
      str1 = (((charSequence = uRI.getPath()).length() == 0)) ? null : (String)charSequence;
      int i = j;
      Object object = object1;
      String str2 = str1;
      CharSequence charSequence1 = charSequence = uRI.getScheme();
      Intrinsics.checkNotNullExpressionValue((new URI((String)charSequence1, str2, (String)object, i, str1, (String)charSequence, str)).normalize().toASCIIString(), "toASCIIString(...)");
      return (new URI((String)charSequence1, str2, (String)object, i, str1, (String)charSequence, str)).normalize().toASCIIString();
    } 
    String str;
    Intrinsics.checkNotNullExpressionValue(URLEncoder.encode(str = str, Charsets.UTF_8), "encode(...)");
    return StringsKt.replace$default((String)charSequence, "%s", StringsKt.replace$default(URLEncoder.encode(str = str, Charsets.UTF_8), "+", "%20", false, 4, null), false, 4, null);
  }
  
  private static boolean looksLikeHost(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: checkcast java/lang/CharSequence
    //   4: astore_1
    //   5: iconst_0
    //   6: istore_2
    //   7: iload_2
    //   8: aload_1
    //   9: invokeinterface length : ()I
    //   14: if_icmpge -> 44
    //   17: aload_1
    //   18: iload_2
    //   19: invokeinterface charAt : (I)C
    //   24: dup
    //   25: istore_3
    //   26: dup
    //   27: istore_3
    //   28: invokestatic isWhitespace : (C)Z
    //   31: ifeq -> 38
    //   34: iconst_1
    //   35: goto -> 45
    //   38: iinc #2, 1
    //   41: goto -> 7
    //   44: iconst_0
    //   45: ifne -> 96
    //   48: aload_0
    //   49: ldc 'localhost'
    //   51: iconst_1
    //   52: invokestatic equals : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   55: ifne -> 94
    //   58: aload_0
    //   59: checkcast java/lang/CharSequence
    //   62: bipush #46
    //   64: iconst_0
    //   65: iconst_2
    //   66: aconst_null
    //   67: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   70: ifne -> 94
    //   73: getstatic com/aibrowser/desktop/navigation/AddressInputParser.IPV4 : Lkotlin/text/Regex;
    //   76: aload_0
    //   77: bipush #47
    //   79: aconst_null
    //   80: iconst_2
    //   81: aconst_null
    //   82: invokestatic substringBefore$default : (Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    //   85: checkcast java/lang/CharSequence
    //   88: invokevirtual matches : (Ljava/lang/CharSequence;)Z
    //   91: ifeq -> 96
    //   94: iconst_1
    //   95: ireturn
    //   96: iconst_0
    //   97: ireturn
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[2])[0] = "http";
    arrayOfString[1] = "https";
    ALLOWED_SCHEMES = SetsKt.setOf((Object[])arrayOfString);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\navigation\AddressInputParser.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */