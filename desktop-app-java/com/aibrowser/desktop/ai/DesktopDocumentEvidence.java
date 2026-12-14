package com.aibrowser.desktop.ai;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.GroupingKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000L\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020 \n\002\030\002\n\000\n\002\020\016\n\002\b\005\n\002\020\b\n\000\n\002\030\002\n\002\b\004\n\002\020\013\n\002\b\t\n\002\020\"\n\002\020\f\n\000\n\002\030\002\n\002\b\013\n\002\030\002\n\000\bÁ\002\030\0002\0020\001:\001,B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\b\022\004\022\0020\0060\0052\006\020\007\032\0020\bJ\032\020\t\032\b\022\004\022\0020\0060\0052\f\020\004\032\b\022\004\022\0020\0060\005J(\020\n\032\b\022\004\022\002H\0130\005\"\004\b\000\020\0132\f\020\f\032\b\022\004\022\002H\0130\0052\006\020\r\032\0020\016J\"\020\017\032\024\022\020\022\016\022\004\022\0020\016\022\004\022\0020\b0\0200\0052\006\020\021\032\0020\bH\002J\034\020\022\032\b\022\004\022\0020\b0\0052\f\020\023\032\b\022\004\022\0020\b0\005H\002J\020\020\024\032\0020\0252\006\020\026\032\0020\bH\002J\020\020\027\032\0020\0252\006\020\030\032\0020\bH\002J\020\020\031\032\0020\b2\006\020\030\032\0020\bH\002J\020\020\032\032\0020\0252\006\020\030\032\0020\bH\002R\016\020\033\032\0020\016XT¢\006\002\n\000R\016\020\034\032\0020\016XT¢\006\002\n\000R\016\020\035\032\0020\016XT¢\006\002\n\000R\024\020\036\032\b\022\004\022\0020 0\037X\004¢\006\002\n\000R\016\020!\032\0020\"X\004¢\006\002\n\000R\016\020#\032\0020\"X\004¢\006\002\n\000R\016\020$\032\0020\"X\004¢\006\002\n\000R\016\020%\032\0020\"X\004¢\006\002\n\000R\016\020&\032\0020\"X\004¢\006\002\n\000R\016\020'\032\0020\"X\004¢\006\002\n\000R\016\020(\032\0020\"X\004¢\006\002\n\000R\016\020)\032\0020\"X\004¢\006\002\n\000R\016\020*\032\0020\"X\004¢\006\002\n\000R\024\020+\032\b\022\004\022\0020\b0\037X\004¢\006\002\n\000Ê\001\f\b.\022\b\b/\022\004\b\003\020\002¨\006-"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;", "", "<init>", "()V", "pages", "", "Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence$Page;", "documentText", "", "bodyPages", "distributed", "T", "values", "limit", "", "parsePages", "Lkotlin/Pair;", "text", "passages", "lines", "isSubstantive", "", "value", "isFurniture", "line", "headerKey", "isHeader", "MIN_PASSAGE_CHARACTERS", "MIN_FRAGMENT_WORDS", "MAX_HEADER_CHARACTERS", "SENTENCE_ENDINGS", "", "", "PAGE_MARKER", "Lkotlin/text/Regex;", "WHITESPACE", "WORD", "SENTENCE_BOUNDARY", "COPYRIGHT_FOOTER", "PAGE_NUMBER", "WEB_ADDRESS", "CONTACT_ADDRESS", "EDGE_PAGE_NUMBERS", "BOILERPLATE", "Page", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDocumentEvidence {
  public static final DesktopDocumentEvidence INSTANCE = new DesktopDocumentEvidence();
  
  private static final Set<Character> SENTENCE_ENDINGS;
  
  private static final Regex PAGE_MARKER = new Regex("(?m)^--- Page (\\d+) ---$");
  
  private static final Regex WHITESPACE = new Regex("\\s+");
  
  private static final Regex WORD = new Regex("[\\p{L}\\p{N}]+");
  
  private static final Regex SENTENCE_BOUNDARY = new Regex("(?<=[.!?])\\s+(?=[\\p{Lu}\\p{N}•])");
  
  private static final Regex COPYRIGHT_FOOTER = new Regex("^[\\d\\s]*(?:©|copyright)\\s*\\d{4}\\b", RegexOption.IGNORE_CASE);
  
  private static final Regex PAGE_NUMBER = new Regex("^page\\s+\\d+(?:\\s+of\\s+\\d+)?$", RegexOption.IGNORE_CASE);
  
  private static final Regex WEB_ADDRESS = new Regex("^(?:https?://|www\\.|(?:facebook|instagram|twitter|youtube)\\.com/).*", RegexOption.IGNORE_CASE);
  
  private static final Regex CONTACT_ADDRESS = new Regex("^\\d{1,6}\\s+.{0,180}\\bwww\\.[^\\s]+.*", RegexOption.IGNORE_CASE);
  
  private static final Regex EDGE_PAGE_NUMBERS = new Regex("^\\d+\\s+|\\s+\\d+$");
  
  private static final Set<String> BOILERPLATE;
  
  public final List<Page> pages(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "documentText");
    paramString = StringsKt.trim(paramString).toString();
    ArrayList<Pair> arrayList = new ArrayList();
    Intrinsics.checkNotNullExpressionValue(paramString.substring(0, ((MatchResult)CollectionsKt.first(list7)).getRange().getFirst()), "substring(...)");
    String str1;
    String str2;
    if (((!StringsKt.isBlank(str2 = str1 = paramString.substring(0, ((MatchResult)CollectionsKt.first(list7)).getRange().getFirst()))) ? str1 : null) != null) {
      Object object = (!StringsKt.isBlank(str2 = str1 = paramString.substring(0, ((MatchResult)CollectionsKt.first(list7)).getRange().getFirst()))) ? str1 : null;
      arrayList.add(TuplesKt.to(Integer.valueOf(1), object));
    } else {
      (!StringsKt.isBlank(str2 = str1 = paramString.substring(0, ((MatchResult)CollectionsKt.first(list7)).getRange().getFirst()))) ? str1 : null;
    } 
    list8 = list7;
    byte b = 0;
    for (List<?> list8 : list8) {
      byte b1;
      if ((b1 = b++) < 0)
        CollectionsKt.throwIndexOverflow(); 
      MatchResult matchResult = (MatchResult)list8;
      int i = b1;
      ((MatchResult)CollectionsKt.getOrNull(list7, i + 1)).getRange();
      i = ((MatchResult)CollectionsKt.getOrNull(list7, i + 1) != null && ((MatchResult)CollectionsKt.getOrNull(list7, i + 1)).getRange() != null) ? ((MatchResult)CollectionsKt.getOrNull(list7, i + 1)).getRange().getFirst() : paramString.length();
      Intrinsics.checkNotNullExpressionValue(paramString.substring(matchResult.getRange().getLast() + 1, i), "substring(...)");
      String str = paramString.substring(matchResult.getRange().getLast() + 1, i);
      if (StringsKt.toIntOrNull(matchResult.getGroupValues().get(1)) != null) {
        int j = StringsKt.toIntOrNull(matchResult.getGroupValues().get(1)).intValue();
        arrayList.add(TuplesKt.to(Integer.valueOf(j), str));
        continue;
      } 
      StringsKt.toIntOrNull(matchResult.getGroupValues().get(1));
    } 
    List<?> list7;
    List<?> list1 = (list7 = SequencesKt.toList(Regex.findAll$default(PAGE_MARKER, paramString, 0, 2, null))).isEmpty() ? CollectionsKt.listOf(TuplesKt.to(Integer.valueOf(1), paramString)) : arrayList;
    List list3 = list1;
    List list5 = list3;
    list3 = new ArrayList();
    Iterator<String> iterator2 = list5.iterator();
    while (iterator2.hasNext()) {
      Pair pair;
      String str;
      List list = SequencesKt.toList(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(str = (String)(pair = (Pair)(str1 = iterator2.next())).component2()), new DesktopDocumentEvidence$pages$repeatedHeaders$1$1(INSTANCE)), new DesktopDocumentEvidence$pages$repeatedHeaders$1$2(INSTANCE))));
      CollectionsKt.addAll(list3, list);
    } 
    list3 = list3;
    Map map = GroupingKt.eachCount(new DesktopDocumentEvidence$pages$$inlined$groupingBy$1(list3));
    LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<>();
    Iterator<Map.Entry> iterator = map.entrySet().iterator();
    while (iterator.hasNext()) {
      Map.Entry<?, Number> entry;
      int i;
      if (((i = ((Number)(entry = iterator.next()).getValue()).intValue()) > 1))
        linkedHashMap.put(entry.getKey(), entry.getValue()); 
    } 
    Set set = linkedHashMap.keySet();
    List<?> list2 = list1;
    List<?> list4 = list2;
    list2 = new ArrayList();
    List<?> list6;
    Iterator<?> iterator1 = (list6 = list4).iterator();
    while (iterator1.hasNext()) {
      Pair pair;
      int i = ((Number)(pair = (Pair)(list7 = list1 = (List<?>)iterator1.next())).component1()).intValue();
      String str;
      List<?> list = SequencesKt.toList(SequencesKt.filterNot(SequencesKt.map(StringsKt.lineSequence(str = (String)pair.component2()), DesktopDocumentEvidence$pages$1$lines$1.INSTANCE), set::pages$lambda$3$0));
      List<?> list = list;
      list7 = new ArrayList();
      StringBuilder stringBuilder = new StringBuilder();
      Iterator<?> iterator4 = (list8 = list).iterator();
      while (iterator4.hasNext()) {
        String str3;
        Object object;
        if ((((CharSequence)(str3 = (String)(object = iterator4.next()))).length() == 0)) {
          passages$flush(stringBuilder, (List)list7);
          continue;
        } 
        if (StringsKt.startsWith$default(str3, '•', false, 2, null) && ((stringBuilder.length() > 0)))
          passages$flush(stringBuilder, (List)list7); 
        if ((stringBuilder.length() > 0))
          stringBuilder.append(' '); 
        stringBuilder.append(str3);
        if (SENTENCE_ENDINGS.contains(Character.valueOf(StringsKt.last(str3))))
          passages$flush(stringBuilder, (List)list7); 
      } 
      passages$flush(stringBuilder, (List)list7);
      list8 = list7;
      HashSet<String> hashSet = new HashSet();
      ArrayList<Object> arrayList1 = new ArrayList();
      Iterator<?> iterator3 = list8.iterator();
      while (iterator3.hasNext()) {
        Object object;
        String str4 = (String)(object = iterator3.next());
        String str3 = str4;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        Intrinsics.checkNotNullExpressionValue(str3.toLowerCase(Locale.ROOT), "toLowerCase(...)");
        str4 = str3.toLowerCase(Locale.ROOT);
        if (hashSet.add(str4))
          arrayList1.add(object); 
      } 
      if (((!(list7 = list = arrayList1).isEmpty()) ? list : null) != null) {
        Object object = (!(list7 = list = arrayList1).isEmpty()) ? list : null;
      } else {
        new Page(i, (List<String>)object);
      } 
      if (null != null) {
        list = null;
        list2.add(list);
        continue;
      } 
      null;
    } 
    return (List)list2;
  }
  
  public static List<Page> bodyPages(List<Page> paramList) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'pages'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: checkcast java/lang/Iterable
    //   10: dup
    //   11: astore_1
    //   12: astore_1
    //   13: new java/util/ArrayList
    //   16: dup
    //   17: invokespecial <init> : ()V
    //   20: checkcast java/util/Collection
    //   23: astore_2
    //   24: aload_1
    //   25: dup
    //   26: astore_1
    //   27: invokeinterface iterator : ()Ljava/util/Iterator;
    //   32: astore_1
    //   33: aload_1
    //   34: invokeinterface hasNext : ()Z
    //   39: ifeq -> 407
    //   42: aload_1
    //   43: invokeinterface next : ()Ljava/lang/Object;
    //   48: dup
    //   49: astore_3
    //   50: dup
    //   51: astore_3
    //   52: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   55: dup
    //   56: astore_3
    //   57: invokevirtual getPassages : ()Ljava/util/List;
    //   60: checkcast java/lang/Iterable
    //   63: dup
    //   64: astore #4
    //   66: astore #4
    //   68: new java/util/ArrayList
    //   71: dup
    //   72: invokespecial <init> : ()V
    //   75: checkcast java/util/Collection
    //   78: astore #5
    //   80: aload #4
    //   82: invokeinterface iterator : ()Ljava/util/Iterator;
    //   87: astore #4
    //   89: aload #4
    //   91: invokeinterface hasNext : ()Z
    //   96: ifeq -> 324
    //   99: aload #4
    //   101: invokeinterface next : ()Ljava/lang/Object;
    //   106: dup
    //   107: astore #6
    //   109: checkcast java/lang/String
    //   112: dup
    //   113: astore #7
    //   115: astore #7
    //   117: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.WORD : Lkotlin/text/Regex;
    //   120: aload #7
    //   122: checkcast java/lang/CharSequence
    //   125: iconst_0
    //   126: iconst_2
    //   127: aconst_null
    //   128: invokestatic findAll$default : (Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/sequences/Sequence;
    //   131: invokestatic count : (Lkotlin/sequences/Sequence;)I
    //   134: istore #8
    //   136: aload #7
    //   138: invokevirtual length : ()I
    //   141: bipush #6
    //   143: if_icmplt -> 307
    //   146: aload #7
    //   148: checkcast java/lang/CharSequence
    //   151: astore #9
    //   153: iconst_0
    //   154: istore #10
    //   156: iload #10
    //   158: aload #9
    //   160: invokeinterface length : ()I
    //   165: if_icmpge -> 199
    //   168: aload #9
    //   170: iload #10
    //   172: invokeinterface charAt : (I)C
    //   177: dup
    //   178: istore #11
    //   180: dup
    //   181: istore #11
    //   183: invokestatic isLetter : (C)Z
    //   186: ifeq -> 193
    //   189: iconst_1
    //   190: goto -> 200
    //   193: iinc #10, 1
    //   196: goto -> 156
    //   199: iconst_0
    //   200: ifeq -> 307
    //   203: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.SENTENCE_ENDINGS : Ljava/util/Set;
    //   206: checkcast java/lang/Iterable
    //   209: aload #7
    //   211: checkcast java/lang/CharSequence
    //   214: invokestatic lastOrNull : (Ljava/lang/CharSequence;)Ljava/lang/Character;
    //   217: invokestatic contains : (Ljava/lang/Iterable;Ljava/lang/Object;)Z
    //   220: ifne -> 303
    //   223: aload #7
    //   225: checkcast java/lang/CharSequence
    //   228: bipush #58
    //   230: iconst_0
    //   231: iconst_2
    //   232: aconst_null
    //   233: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   236: ifne -> 303
    //   239: aload #7
    //   241: checkcast java/lang/CharSequence
    //   244: astore #9
    //   246: iconst_0
    //   247: istore #10
    //   249: iload #10
    //   251: aload #9
    //   253: invokeinterface length : ()I
    //   258: if_icmpge -> 292
    //   261: aload #9
    //   263: iload #10
    //   265: invokeinterface charAt : (I)C
    //   270: dup
    //   271: istore #11
    //   273: dup
    //   274: istore #11
    //   276: invokestatic isDigit : (C)Z
    //   279: ifeq -> 286
    //   282: iconst_1
    //   283: goto -> 293
    //   286: iinc #10, 1
    //   289: goto -> 249
    //   292: iconst_0
    //   293: ifne -> 303
    //   296: iload #8
    //   298: bipush #10
    //   300: if_icmplt -> 307
    //   303: iconst_1
    //   304: goto -> 308
    //   307: iconst_0
    //   308: ifeq -> 89
    //   311: aload #5
    //   313: aload #6
    //   315: invokeinterface add : (Ljava/lang/Object;)Z
    //   320: pop
    //   321: goto -> 89
    //   324: aload #5
    //   326: checkcast java/util/List
    //   329: dup
    //   330: astore #4
    //   332: dup
    //   333: astore #5
    //   335: checkcast java/util/Collection
    //   338: invokeinterface isEmpty : ()Z
    //   343: ifne -> 350
    //   346: iconst_1
    //   347: goto -> 351
    //   350: iconst_0
    //   351: ifeq -> 359
    //   354: aload #4
    //   356: goto -> 360
    //   359: aconst_null
    //   360: dup
    //   361: astore #4
    //   363: ifnull -> 386
    //   366: aload #4
    //   368: astore #5
    //   370: new com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   373: dup
    //   374: aload_3
    //   375: invokevirtual getPageNumber : ()I
    //   378: aload #5
    //   380: invokespecial <init> : (ILjava/util/List;)V
    //   383: goto -> 387
    //   386: aconst_null
    //   387: dup
    //   388: ifnull -> 403
    //   391: astore_3
    //   392: aload_2
    //   393: aload_3
    //   394: invokeinterface add : (Ljava/lang/Object;)Z
    //   399: pop
    //   400: goto -> 33
    //   403: pop
    //   404: goto -> 33
    //   407: aload_2
    //   408: checkcast java/util/List
    //   411: checkcast java/util/Collection
    //   414: dup
    //   415: astore_1
    //   416: invokeinterface isEmpty : ()Z
    //   421: ifeq -> 428
    //   424: aload_0
    //   425: goto -> 429
    //   428: aload_1
    //   429: checkcast java/util/List
    //   432: areturn
  }
  
  public static <T> List<T> distributed(List<? extends T> paramList, int paramInt) {
    Intrinsics.checkNotNullParameter(paramList, "values");
    if (paramInt <= 0)
      return CollectionsKt.emptyList(); 
    if (paramList.size() <= paramInt)
      return (List)paramList; 
    if (paramInt == 1)
      return CollectionsKt.take(paramList, 1); 
    Iterable iterable1 = (Iterable)RangesKt.until(0, paramInt);
    Iterable iterable2 = iterable1;
    iterable1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, 10));
    Iterator iterator = iterable2.iterator();
    while (iterator.hasNext()) {
      int i = ((IntIterator)iterator).nextInt();
      i = i;
      Iterable iterable = iterable1;
      iterable.add(paramList.get(i * CollectionsKt.getLastIndex(paramList) / (paramInt - 1)));
    } 
    return (List<T>)iterable1;
  }
  
  private static String headerKey(String paramString) {
    CharSequence charSequence = StringsKt.trim(paramString).toString();
    Regex regex = EDGE_PAGE_NUMBERS;
    String str = "";
    return StringsKt.trim(regex.replace(charSequence, str)).toString();
  }
  
  private static final void passages$flush(StringBuilder paramStringBuilder, List<String> paramList) {
    Intrinsics.checkNotNullExpressionValue(paramStringBuilder.toString(), "toString(...)");
    List<String> list1 = Regex.split$default(SENTENCE_BOUNDARY, paramStringBuilder.toString(), 0, 2, null);
    List<String> list2 = list1;
    list1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1, 10));
    for (String str1 : list2) {
      String str2 = str1;
      List<String> list = list1;
      list.add(StringsKt.trim(WHITESPACE.replace(str2, " ")).toString());
    } 
    list2 = list1 = list1;
    list1 = new ArrayList<>();
    Iterator<String> iterator = list2.iterator();
    while (iterator.hasNext()) {
      String str1;
      String str2;
      if (!StringsKt.isBlank(str2 = (String)(str1 = (String)iterator.next())))
        list1.add(str1); 
    } 
    iterator = (list1 = list1).iterator();
    while (iterator.hasNext()) {
      String str = (String)(list1 = (List<String>)iterator.next());
      paramList.add(str);
    } 
    paramStringBuilder.setLength(0);
  }
  
  private static final boolean pages$lambda$3$0(Set paramSet, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    String str = paramString;
    str = str;
    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
    Intrinsics.checkNotNullExpressionValue(str.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    char[] arrayOfChar;
    (arrayOfChar = new char[2])[0] = '.';
    arrayOfChar[1] = '!';
    return (((COPYRIGHT_FOOTER.containsMatchIn(str) || PAGE_NUMBER.matches(str) || WEB_ADDRESS.matches(str) || CONTACT_ADDRESS.matches(str) || BOILERPLATE.contains(StringsKt.trimEnd(str.toLowerCase(Locale.ROOT), arrayOfChar)))) || paramSet.contains(headerKey(paramString)));
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[11])[0] = "all rights reserved";
    arrayOfString[1] = "connect with us online";
    arrayOfString[2] = "follow us online";
    arrayOfString[3] = "back";
    arrayOfString[4] = "forward";
    arrayOfString[5] = "home";
    arrayOfString[6] = "menu";
    arrayOfString[7] = "reload";
    arrayOfString[8] = "search";
    arrayOfString[9] = "sign in";
    arrayOfString[10] = "did you know?";
    BOILERPLATE = SetsKt.setOf((Object[])arrayOfString);
  }
  
  static {
    Character[] arrayOfCharacter;
    (arrayOfCharacter = new Character[6])[0] = Character.valueOf('.');
    arrayOfCharacter[1] = Character.valueOf('!');
    arrayOfCharacter[2] = Character.valueOf('?');
    arrayOfCharacter[3] = Character.valueOf('。');
    arrayOfCharacter[4] = Character.valueOf('！');
    arrayOfCharacter[5] = Character.valueOf('？');
    SENTENCE_ENDINGS = SetsKt.setOf((Object[])arrayOfCharacter);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020 \n\002\020\016\n\002\b\r\n\002\020\013\n\002\b\004\n\002\030\002\n\000\b\b\030\0002\0020\001B\035\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005¢\006\004\b\007\020\bJ\t\020\020\032\0020\003HÆ\003J\017\020\021\032\b\022\004\022\0020\0060\005HÆ\003J#\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\016\b\002\020\004\032\b\022\004\022\0020\0060\005HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\003HÖ\004J\n\020\027\032\0020\006HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\013\020\fR\021\020\r\032\0020\0068F¢\006\006\032\004\b\016\020\017Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence$Page;", "", "pageNumber", "", "passages", "", "", "<init>", "(ILjava/util/List;)V", "getPageNumber", "()I", "getPassages", "()Ljava/util/List;", "text", "getText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Page {
    private final int pageNumber;
    
    private final List<String> passages;
    
    public Page(int param1Int, List<String> param1List) {
      this.pageNumber = param1Int;
      this.passages = param1List;
    }
    
    public final int getPageNumber() {
      return this.pageNumber;
    }
    
    public final List<String> getPassages() {
      return this.passages;
    }
    
    public final String getText() {
      return CollectionsKt.joinToString$default(this.passages, "\n", null, null, 0, null, null, 62, null);
    }
    
    public final String toString() {
      return "Page(pageNumber=" + this.pageNumber + ", passages=" + this.passages + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = Integer.hashCode(this.pageNumber)) * 31 + this.passages.hashCode();
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Page))
        return false; 
      param1Object = param1Object;
      return (this.pageNumber != ((Page)param1Object).pageNumber) ? false : (!!Intrinsics.areEqual(this.passages, ((Page)param1Object).passages));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopDocumentEvidence.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */