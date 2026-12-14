package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopTab;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000@\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\030\002\n\000\n\002\020\b\n\002\b\003\n\002\020\013\n\000\n\002\020 \n\002\030\002\n\000\n\002\020\"\n\002\b\004\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\"\020\004\032\004\030\0010\0052\006\020\006\032\0020\0052\b\020\007\032\004\030\0010\b2\006\020\t\032\0020\nJ\022\020\013\032\004\030\0010\0052\006\020\f\032\0020\005H\002J\032\020\r\032\0020\016*\0020\0052\f\020\017\032\b\022\004\022\0020\0210\020H\002R\024\020\022\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\024\020\024\032\b\022\004\022\0020\0210\020X\004¢\006\002\n\000R\024\020\025\032\b\022\004\022\0020\0210\020X\004¢\006\002\n\000R\024\020\026\032\b\022\004\022\0020\0210\020X\004¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\002¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopBrowserMetadataAnswer;", "", "<init>", "()V", "answer", "", "question", "currentTab", "Lcom/aibrowser/desktop/model/DesktopTab;", "tabCount", "", "searchQuery", "value", "matchesAny", "", "patterns", "", "Lkotlin/text/Regex;", "QUERY_KEYS", "", "SEARCH_PATTERNS", "PAGE_PATTERNS", "TAB_PATTERNS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserMetadataAnswer {
  public static final DesktopBrowserMetadataAnswer INSTANCE = new DesktopBrowserMetadataAnswer();
  
  private static final Set<String> QUERY_KEYS;
  
  private static final List<Regex> SEARCH_PATTERNS;
  
  private static final List<Regex> PAGE_PATTERNS;
  
  private static final List<Regex> TAB_PATTERNS;
  
  public final String answer(String paramString, DesktopTab paramDesktopTab, int paramInt) {
    Intrinsics.checkNotNullParameter(paramString, "question");
    Intrinsics.checkNotNullExpressionValue(paramString.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    paramString = paramString.toLowerCase(Locale.ROOT);
    Regex regex = new Regex("[^a-z0-9 ]");
    String str = " ";
    paramString = regex.replace(paramString, str);
    regex = new Regex("\\s+");
    str = " ";
    if (matchesAny(paramString = StringsKt.trim(regex.replace(paramString, str)).toString(), SEARCH_PATTERNS)) {
      paramString = paramString;
      String str1;
      return (paramDesktopTab != null && (paramString = paramDesktopTab.getUrl()) != null && (str1 = searchQuery(paramString)) != null && (str = "You searched for: " + (paramString = str1)) != null) ? str : "I cannot find a search query in the current page address.";
    } 
    if (matchesAny(paramString, PAGE_PATTERNS)) {
      if (paramDesktopTab != null) {
        DesktopTab desktopTab;
        if ((paramString = "The current page is " + (StringsKt.isBlank(paramString = (desktopTab = paramDesktopTab).getTitle()) ? "Untitled page" : paramString) + " (" + desktopTab.getUrl() + ").") != null)
          return paramString; 
      } 
      return "No page is currently open.";
    } 
    return matchesAny(paramString, TAB_PATTERNS) ? ("You currently have " + paramInt + " open tab" + ((paramInt == 1) ? "" : "s") + ".") : null;
  }
  
  private final String searchQuery(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: astore_2
    //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   5: pop
    //   6: aload_2
    //   7: checkcast com/aibrowser/desktop/ai/DesktopBrowserMetadataAnswer
    //   10: pop
    //   11: new java/net/URI
    //   14: dup
    //   15: aload_1
    //   16: invokespecial <init> : (Ljava/lang/String;)V
    //   19: invokevirtual getRawQuery : ()Ljava/lang/String;
    //   22: dup
    //   23: ifnonnull -> 29
    //   26: pop
    //   27: aconst_null
    //   28: areturn
    //   29: dup
    //   30: astore_1
    //   31: checkcast java/lang/CharSequence
    //   34: iconst_1
    //   35: newarray char
    //   37: dup
    //   38: astore_1
    //   39: iconst_0
    //   40: bipush #38
    //   42: castore
    //   43: aload_1
    //   44: iconst_0
    //   45: iconst_0
    //   46: bipush #6
    //   48: aconst_null
    //   49: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
    //   52: checkcast java/lang/Iterable
    //   55: invokeinterface iterator : ()Ljava/util/Iterator;
    //   60: astore_1
    //   61: aload_1
    //   62: invokeinterface hasNext : ()Z
    //   67: ifeq -> 245
    //   70: aload_1
    //   71: invokeinterface next : ()Ljava/lang/Object;
    //   76: checkcast java/lang/String
    //   79: dup
    //   80: astore_2
    //   81: checkcast java/lang/CharSequence
    //   84: iconst_1
    //   85: newarray char
    //   87: dup
    //   88: astore_2
    //   89: iconst_0
    //   90: bipush #61
    //   92: castore
    //   93: aload_2
    //   94: iconst_0
    //   95: iconst_2
    //   96: iconst_2
    //   97: aconst_null
    //   98: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
    //   101: dup
    //   102: astore_2
    //   103: dup
    //   104: astore_2
    //   105: dup
    //   106: astore_3
    //   107: invokeinterface size : ()I
    //   112: iconst_2
    //   113: if_icmpne -> 147
    //   116: getstatic com/aibrowser/desktop/ai/DesktopBrowserMetadataAnswer.QUERY_KEYS : Ljava/util/Set;
    //   119: aload_3
    //   120: iconst_0
    //   121: invokeinterface get : (I)Ljava/lang/Object;
    //   126: checkcast java/lang/String
    //   129: getstatic kotlin/text/Charsets.UTF_8 : Ljava/nio/charset/Charset;
    //   132: invokestatic decode : (Ljava/lang/String;Ljava/nio/charset/Charset;)Ljava/lang/String;
    //   135: invokeinterface contains : (Ljava/lang/Object;)Z
    //   140: ifeq -> 147
    //   143: iconst_1
    //   144: goto -> 148
    //   147: iconst_0
    //   148: ifeq -> 155
    //   151: aload_2
    //   152: goto -> 156
    //   155: aconst_null
    //   156: dup
    //   157: astore_2
    //   158: ifnull -> 235
    //   161: aload_2
    //   162: dup
    //   163: astore_2
    //   164: iconst_1
    //   165: invokeinterface get : (I)Ljava/lang/Object;
    //   170: checkcast java/lang/String
    //   173: getstatic kotlin/text/Charsets.UTF_8 : Ljava/nio/charset/Charset;
    //   176: invokestatic decode : (Ljava/lang/String;Ljava/nio/charset/Charset;)Ljava/lang/String;
    //   179: dup
    //   180: ldc 'decode(...)'
    //   182: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   185: checkcast java/lang/CharSequence
    //   188: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   191: invokevirtual toString : ()Ljava/lang/String;
    //   194: sipush #500
    //   197: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   200: dup
    //   201: astore_2
    //   202: ifnull -> 235
    //   205: aload_2
    //   206: dup
    //   207: astore_3
    //   208: dup
    //   209: astore_2
    //   210: checkcast java/lang/CharSequence
    //   213: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   216: ifne -> 223
    //   219: iconst_1
    //   220: goto -> 224
    //   223: iconst_0
    //   224: ifeq -> 231
    //   227: aload_3
    //   228: goto -> 236
    //   231: aconst_null
    //   232: goto -> 236
    //   235: aconst_null
    //   236: dup
    //   237: astore_2
    //   238: ifnull -> 61
    //   241: aload_2
    //   242: goto -> 246
    //   245: aconst_null
    //   246: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   249: astore_1
    //   250: goto -> 266
    //   253: astore_1
    //   254: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   257: pop
    //   258: aload_1
    //   259: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   262: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   265: astore_1
    //   266: aload_1
    //   267: dup
    //   268: astore_2
    //   269: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   272: ifeq -> 279
    //   275: aconst_null
    //   276: goto -> 280
    //   279: aload_2
    //   280: checkcast java/lang/String
    //   283: areturn
    // Exception table:
    //   from	to	target	type
    //   2	250	253	java/lang/Throwable
  }
  
  private static boolean matchesAny(String paramString, List<Regex> paramList) {
    if (!(paramList = paramList instanceof java.util.Collection) || !paramList.isEmpty()) {
      Iterator<Regex> iterator = paramList.iterator();
      while (iterator.hasNext()) {
        Regex regex;
        if ((regex = (Regex)(regex = (Regex)iterator.next())).containsMatchIn(paramString))
          return true; 
      } 
    } 
    return false;
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[4])[0] = "q";
    arrayOfString[1] = "query";
    arrayOfString[2] = "search";
    arrayOfString[3] = "text";
    QUERY_KEYS = SetsKt.setOf((Object[])arrayOfString);
    Regex[] arrayOfRegex;
    (arrayOfRegex = new Regex[3])[0] = new Regex("\\bwhat (did|have) i search");
    arrayOfRegex[1] = new Regex("\\bwhat is the search");
    arrayOfRegex[2] = new Regex("\\b(my|current) search (query|term)");
    SEARCH_PATTERNS = CollectionsKt.listOf((Object[])arrayOfRegex);
    (arrayOfRegex = new Regex[3])[0] = new Regex("^what (page|site|website) (am i on|is this)$");
    arrayOfRegex[1] = new Regex("^which (page|site|website) am i on$");
    arrayOfRegex[2] = new Regex("^what is the (current )?(page|site|website)( name| title| url)?$");
    PAGE_PATTERNS = CollectionsKt.listOf((Object[])arrayOfRegex);
    (arrayOfRegex = new Regex[2])[0] = new Regex("\\bhow many tabs");
    arrayOfRegex[1] = new Regex("\\btab count");
    TAB_PATTERNS = CollectionsKt.listOf((Object[])arrayOfRegex);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopBrowserMetadataAnswer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */