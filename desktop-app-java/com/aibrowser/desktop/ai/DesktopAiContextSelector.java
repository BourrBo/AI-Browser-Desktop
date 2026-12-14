package com.aibrowser.desktop.ai;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000H\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\003\n\002\020\b\n\000\n\002\020 \n\002\b\004\n\002\020\013\n\002\b\002\n\002\020\"\n\002\b\f\n\002\030\002\n\002\b\007\n\002\030\002\n\002\b\b\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\036\020\004\032\0020\0052\006\020\006\032\0020\0052\006\020\007\032\0020\0052\006\020\b\032\0020\tJ\024\020\n\032\b\022\004\022\0020\0050\0132\006\020\006\032\0020\005J\036\020\f\032\0020\0052\006\020\r\032\0020\0052\006\020\007\032\0020\0052\006\020\016\032\0020\tJ\016\020\017\032\0020\0202\006\020\007\032\0020\005J\034\020\021\032\b\022\004\022\0020\0050\0132\006\020\006\032\0020\0052\006\020\007\032\0020\005J\026\020\022\032\b\022\004\022\0020\0050\0232\006\020\007\032\0020\005H\002J\020\020\024\032\0020\0052\006\020\025\032\0020\005H\002J\036\020\026\032\0020\0052\006\020\027\032\0020\0052\006\020\007\032\0020\0052\006\020\b\032\0020\tJ\026\020\030\032\b\022\004\022\0020\0050\0232\006\020\007\032\0020\005H\002J\036\020\031\032\0020\t2\006\020\032\032\0020\0052\f\020\033\032\b\022\004\022\0020\0050\023H\002J\030\020\034\032\0020\t2\006\020\032\032\0020\0052\006\020\035\032\0020\005H\002J,\020\036\032\0020\0052\f\020\037\032\b\022\004\022\0020 0\0132\f\020\033\032\b\022\004\022\0020\0050\0232\006\020\b\032\0020\tH\002J&\020!\032\0020\0052\006\020\032\032\0020\0052\f\020\033\032\b\022\004\022\0020\0050\0232\006\020\016\032\0020\tH\002J \020\"\032\0020\0052\006\020\032\032\0020\0052\006\020#\032\0020\t2\006\020\016\032\0020\tH\002R\016\020$\032\0020\tXT¢\006\002\n\000R\016\020%\032\0020\tXT¢\006\002\n\000R\016\020&\032\0020\tXT¢\006\002\n\000R\016\020'\032\0020(X\004¢\006\002\n\000R\024\020)\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\016\020*\032\0020(X\004¢\006\002\n\000R\024\020+\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\016\020,\032\0020\tXT¢\006\002\n\000R\016\020-\032\0020\tXT¢\006\002\n\000R\016\020.\032\0020(X\004¢\006\002\n\000R\024\020/\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000Ê\001\f\b1\022\b\b2\022\004\b\003\020\002¨\0060"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopAiContextSelector;", "", "<init>", "()V", "selectWebPage", "", "pageText", "query", "maxCharacters", "", "webOverviewPassages", "", "excerptForQuestion", "passage", "limit", "hasWebQuestionTerms", "", "relevantWebPassages", "webTerms", "", "stem", "word", "select", "documentText", "queryTerms", "score", "text", "terms", "occurrences", "term", "render", "pages", "Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence$Page;", "excerpt", "window", "matchIndex", "MAX_SELECTED_PAGES", "MAX_WEB_PASSAGES", "LEAD_PASSAGES", "REFERENCE_HEADING", "Lkotlin/text/Regex;", "GENERIC_REFERENTS", "COUNT_QUESTION", "COUNT_QUESTION_WORDS", "MIN_TERM_LENGTH", "PAGE_LABEL_BUDGET", "WORD", "STOP_WORDS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiContextSelector {
  public static final DesktopAiContextSelector INSTANCE = new DesktopAiContextSelector();
  
  private static final Regex REFERENCE_HEADING;
  
  private static final Set<String> GENERIC_REFERENTS;
  
  private static final Regex COUNT_QUESTION = new Regex("\\b(?:how many|number of|count of)\\b", RegexOption.IGNORE_CASE);
  
  private static final Set<String> COUNT_QUESTION_WORDS;
  
  private static final Regex WORD = new Regex("[\\p{L}\\p{N}]+");
  
  private static final Set<String> STOP_WORDS;
  
  public final String selectWebPage(String paramString1, String paramString2, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'pageText'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'query'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: aload_1
    //   14: aload_2
    //   15: invokevirtual relevantWebPassages : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    //   18: checkcast java/util/Collection
    //   21: dup
    //   22: astore_3
    //   23: invokeinterface isEmpty : ()Z
    //   28: ifeq -> 38
    //   31: aload_1
    //   32: invokestatic webOverviewPassages : (Ljava/lang/String;)Ljava/util/List;
    //   35: goto -> 39
    //   38: aload_3
    //   39: checkcast java/util/List
    //   42: astore_1
    //   43: sipush #1600
    //   46: aload_1
    //   47: invokeinterface size : ()I
    //   52: iconst_1
    //   53: invokestatic coerceAtLeast : (II)I
    //   56: idiv
    //   57: iconst_2
    //   58: isub
    //   59: iconst_0
    //   60: invokestatic coerceAtLeast : (II)I
    //   63: istore_3
    //   64: aload_1
    //   65: checkcast java/lang/Iterable
    //   68: ldc '\\n\\n'
    //   70: checkcast java/lang/CharSequence
    //   73: aconst_null
    //   74: aconst_null
    //   75: iconst_0
    //   76: aconst_null
    //   77: aload_2
    //   78: iload_3
    //   79: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function1;
    //   84: bipush #30
    //   86: aconst_null
    //   87: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   90: sipush #1600
    //   93: iconst_0
    //   94: invokestatic coerceAtLeast : (II)I
    //   97: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   100: areturn
  }
  
  public static List<String> webOverviewPassages(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'pageText'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.REFERENCE_HEADING : Lkotlin/text/Regex;
    //   9: aload_0
    //   10: checkcast java/lang/CharSequence
    //   13: iconst_0
    //   14: iconst_2
    //   15: aconst_null
    //   16: invokestatic findAll$default : (Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/sequences/Sequence;
    //   19: invokestatic toList : (Lkotlin/sequences/Sequence;)Ljava/util/List;
    //   22: dup
    //   23: astore_1
    //   24: checkcast java/lang/Iterable
    //   27: dup
    //   28: astore_2
    //   29: invokeinterface iterator : ()Ljava/util/Iterator;
    //   34: astore_2
    //   35: aload_2
    //   36: invokeinterface hasNext : ()Z
    //   41: ifeq -> 435
    //   44: aload_2
    //   45: invokeinterface next : ()Ljava/lang/Object;
    //   50: dup
    //   51: astore_3
    //   52: checkcast kotlin/text/MatchResult
    //   55: astore #4
    //   57: aload_1
    //   58: checkcast java/lang/Iterable
    //   61: dup
    //   62: astore #5
    //   64: instanceof java/util/Collection
    //   67: ifeq -> 83
    //   70: aload #5
    //   72: checkcast java/util/Collection
    //   75: invokeinterface isEmpty : ()Z
    //   80: ifne -> 190
    //   83: aload #5
    //   85: invokeinterface iterator : ()Ljava/util/Iterator;
    //   90: astore #5
    //   92: aload #5
    //   94: invokeinterface hasNext : ()Z
    //   99: ifeq -> 190
    //   102: aload #5
    //   104: invokeinterface next : ()Ljava/lang/Object;
    //   109: dup
    //   110: astore #6
    //   112: checkcast kotlin/text/MatchResult
    //   115: dup
    //   116: astore #6
    //   118: invokeinterface getRange : ()Lkotlin/ranges/IntRange;
    //   123: invokevirtual getFirst : ()I
    //   126: aload #4
    //   128: invokeinterface getRange : ()Lkotlin/ranges/IntRange;
    //   133: invokevirtual getFirst : ()I
    //   136: if_icmple -> 182
    //   139: aload #6
    //   141: invokeinterface getGroupValues : ()Ljava/util/List;
    //   146: iconst_1
    //   147: invokeinterface get : (I)Ljava/lang/Object;
    //   152: checkcast java/lang/String
    //   155: aload #4
    //   157: invokeinterface getGroupValues : ()Ljava/util/List;
    //   162: iconst_1
    //   163: invokeinterface get : (I)Ljava/lang/Object;
    //   168: checkcast java/lang/String
    //   171: iconst_1
    //   172: invokestatic equals : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   175: ifeq -> 182
    //   178: iconst_1
    //   179: goto -> 183
    //   182: iconst_0
    //   183: ifeq -> 92
    //   186: iconst_0
    //   187: goto -> 191
    //   190: iconst_1
    //   191: ifeq -> 427
    //   194: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   197: pop
    //   198: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   201: aload_0
    //   202: aload #4
    //   204: invokeinterface getRange : ()Lkotlin/ranges/IntRange;
    //   209: invokevirtual getFirst : ()I
    //   212: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   215: invokevirtual pages : (Ljava/lang/String;)Ljava/util/List;
    //   218: invokestatic bodyPages : (Ljava/util/List;)Ljava/util/List;
    //   221: checkcast java/lang/Iterable
    //   224: dup
    //   225: astore #5
    //   227: instanceof java/util/Collection
    //   230: ifeq -> 246
    //   233: aload #5
    //   235: checkcast java/util/Collection
    //   238: invokeinterface isEmpty : ()Z
    //   243: ifne -> 419
    //   246: aload #5
    //   248: invokeinterface iterator : ()Ljava/util/Iterator;
    //   253: astore #5
    //   255: aload #5
    //   257: invokeinterface hasNext : ()Z
    //   262: ifeq -> 419
    //   265: aload #5
    //   267: invokeinterface next : ()Ljava/lang/Object;
    //   272: dup
    //   273: astore #6
    //   275: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   278: dup
    //   279: astore #6
    //   281: invokevirtual getPassages : ()Ljava/util/List;
    //   284: checkcast java/lang/Iterable
    //   287: dup
    //   288: astore #4
    //   290: instanceof java/util/Collection
    //   293: ifeq -> 309
    //   296: aload #4
    //   298: checkcast java/util/Collection
    //   301: invokeinterface isEmpty : ()Z
    //   306: ifne -> 411
    //   309: aload #4
    //   311: invokeinterface iterator : ()Ljava/util/Iterator;
    //   316: astore #4
    //   318: aload #4
    //   320: invokeinterface hasNext : ()Z
    //   325: ifeq -> 411
    //   328: aload #4
    //   330: invokeinterface next : ()Ljava/lang/Object;
    //   335: dup
    //   336: astore #6
    //   338: checkcast java/lang/String
    //   341: astore #6
    //   343: iconst_4
    //   344: anewarray java/lang/Character
    //   347: dup
    //   348: astore #7
    //   350: iconst_0
    //   351: bipush #46
    //   353: invokestatic valueOf : (C)Ljava/lang/Character;
    //   356: aastore
    //   357: aload #7
    //   359: iconst_1
    //   360: bipush #33
    //   362: invokestatic valueOf : (C)Ljava/lang/Character;
    //   365: aastore
    //   366: aload #7
    //   368: iconst_2
    //   369: bipush #63
    //   371: invokestatic valueOf : (C)Ljava/lang/Character;
    //   374: aastore
    //   375: aload #7
    //   377: iconst_3
    //   378: sipush #12290
    //   381: invokestatic valueOf : (C)Ljava/lang/Character;
    //   384: aastore
    //   385: aload #7
    //   387: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   390: checkcast java/lang/Iterable
    //   393: aload #6
    //   395: checkcast java/lang/CharSequence
    //   398: invokestatic lastOrNull : (Ljava/lang/CharSequence;)Ljava/lang/Character;
    //   401: invokestatic contains : (Ljava/lang/Iterable;Ljava/lang/Object;)Z
    //   404: ifeq -> 318
    //   407: iconst_1
    //   408: goto -> 412
    //   411: iconst_0
    //   412: ifeq -> 255
    //   415: iconst_1
    //   416: goto -> 420
    //   419: iconst_0
    //   420: ifeq -> 427
    //   423: iconst_1
    //   424: goto -> 428
    //   427: iconst_0
    //   428: ifeq -> 35
    //   431: aload_3
    //   432: goto -> 436
    //   435: aconst_null
    //   436: checkcast kotlin/text/MatchResult
    //   439: dup
    //   440: astore_1
    //   441: dup
    //   442: ifnull -> 463
    //   445: astore_3
    //   446: aload_0
    //   447: aload_3
    //   448: invokeinterface getRange : ()Lkotlin/ranges/IntRange;
    //   453: invokevirtual getFirst : ()I
    //   456: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   459: dup
    //   460: ifnonnull -> 465
    //   463: pop
    //   464: aload_0
    //   465: astore_2
    //   466: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   469: pop
    //   470: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   473: aload_2
    //   474: invokevirtual pages : (Ljava/lang/String;)Ljava/util/List;
    //   477: invokestatic bodyPages : (Ljava/util/List;)Ljava/util/List;
    //   480: checkcast java/lang/Iterable
    //   483: dup
    //   484: astore_2
    //   485: astore #4
    //   487: new java/util/ArrayList
    //   490: dup
    //   491: invokespecial <init> : ()V
    //   494: checkcast java/util/Collection
    //   497: astore_0
    //   498: aload #4
    //   500: invokeinterface iterator : ()Ljava/util/Iterator;
    //   505: astore_1
    //   506: aload_1
    //   507: invokeinterface hasNext : ()Z
    //   512: ifeq -> 548
    //   515: aload_1
    //   516: invokeinterface next : ()Ljava/lang/Object;
    //   521: dup
    //   522: astore #5
    //   524: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   527: dup
    //   528: astore #6
    //   530: invokevirtual getPassages : ()Ljava/util/List;
    //   533: checkcast java/lang/Iterable
    //   536: astore #6
    //   538: aload_0
    //   539: aload #6
    //   541: invokestatic addAll : (Ljava/util/Collection;Ljava/lang/Iterable;)Z
    //   544: pop
    //   545: goto -> 506
    //   548: aload_0
    //   549: checkcast java/util/List
    //   552: dup
    //   553: astore_0
    //   554: invokeinterface size : ()I
    //   559: bipush #6
    //   561: if_icmpgt -> 566
    //   564: aload_0
    //   565: areturn
    //   566: aload_0
    //   567: checkcast java/lang/Iterable
    //   570: iconst_2
    //   571: invokestatic take : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   574: checkcast java/util/Collection
    //   577: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   580: pop
    //   581: aload_0
    //   582: checkcast java/lang/Iterable
    //   585: iconst_2
    //   586: invokestatic drop : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   589: iconst_4
    //   590: invokestatic distributed : (Ljava/util/List;I)Ljava/util/List;
    //   593: checkcast java/lang/Iterable
    //   596: invokestatic plus : (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
    //   599: areturn
  }
  
  public final String excerptForQuestion(String paramString1, String paramString2, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'passage'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'query'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: iload_3
    //   13: ifgt -> 19
    //   16: ldc ''
    //   18: areturn
    //   19: aload_1
    //   20: invokevirtual length : ()I
    //   23: iload_3
    //   24: if_icmpgt -> 29
    //   27: aload_1
    //   28: areturn
    //   29: aload_0
    //   30: aload_2
    //   31: invokespecial webTerms : (Ljava/lang/String;)Ljava/util/Set;
    //   34: astore_2
    //   35: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.WORD : Lkotlin/text/Regex;
    //   38: aload_1
    //   39: checkcast java/lang/CharSequence
    //   42: iconst_0
    //   43: iconst_2
    //   44: aconst_null
    //   45: invokestatic findAll$default : (Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/sequences/Sequence;
    //   48: dup
    //   49: astore #4
    //   51: invokeinterface iterator : ()Ljava/util/Iterator;
    //   56: astore #4
    //   58: aload #4
    //   60: invokeinterface hasNext : ()Z
    //   65: ifeq -> 130
    //   68: aload #4
    //   70: invokeinterface next : ()Ljava/lang/Object;
    //   75: dup
    //   76: astore #5
    //   78: checkcast kotlin/text/MatchResult
    //   81: astore #6
    //   83: aload_2
    //   84: aload #6
    //   86: invokeinterface getValue : ()Ljava/lang/String;
    //   91: astore #6
    //   93: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   96: dup
    //   97: ldc 'ROOT'
    //   99: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   102: aload #6
    //   104: swap
    //   105: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   108: dup
    //   109: ldc 'toLowerCase(...)'
    //   111: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   114: invokestatic stem : (Ljava/lang/String;)Ljava/lang/String;
    //   117: invokeinterface contains : (Ljava/lang/Object;)Z
    //   122: ifeq -> 58
    //   125: aload #5
    //   127: goto -> 131
    //   130: aconst_null
    //   131: checkcast kotlin/text/MatchResult
    //   134: dup
    //   135: astore_2
    //   136: ifnull -> 159
    //   139: aload_2
    //   140: invokeinterface getRange : ()Lkotlin/ranges/IntRange;
    //   145: dup
    //   146: astore #4
    //   148: ifnull -> 159
    //   151: aload #4
    //   153: invokevirtual getFirst : ()I
    //   156: goto -> 160
    //   159: iconst_0
    //   160: istore_2
    //   161: aload_1
    //   162: iload_2
    //   163: iload_3
    //   164: invokestatic window : (Ljava/lang/String;II)Ljava/lang/String;
    //   167: areturn
  }
  
  public final boolean hasWebQuestionTerms(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "query");
    return !webTerms(paramString).isEmpty();
  }
  
  public final List<String> relevantWebPassages(String paramString1, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString1, "pageText");
    Intrinsics.checkNotNullParameter(paramString2, "query");
    Set<String> set;
    if ((set = webTerms(paramString2)).isEmpty())
      return CollectionsKt.emptyList(); 
    List<DesktopDocumentEvidence.Page> list1 = DesktopDocumentEvidence.INSTANCE.pages(paramString1);
    List<DesktopDocumentEvidence.Page> list4 = list1;
    list1 = new ArrayList<>();
    Iterator<DesktopDocumentEvidence.Page> iterator2 = list4.iterator();
    while (iterator2.hasNext()) {
      DesktopDocumentEvidence.Page page1;
      DesktopDocumentEvidence.Page page2;
      List<String> list = (page2 = (DesktopDocumentEvidence.Page)(page1 = (DesktopDocumentEvidence.Page)iterator2.next())).getPassages();
      CollectionsKt.addAll(list1, list);
    } 
    List<DesktopDocumentEvidence.Page> list3 = list1 = list1;
    list1 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list1, 10));
    for (String str1 : list3) {
      String str2 = str1;
      List<DesktopDocumentEvidence.Page> list = list1;
      str1 = str2;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      Intrinsics.checkNotNullExpressionValue(str1.toLowerCase(Locale.ROOT), "toLowerCase(...)");
      Set set2 = SequencesKt.toSet(SequencesKt.map(Regex.findAll$default(WORD, str1.toLowerCase(Locale.ROOT), 0, 2, null), DesktopAiContextSelector::relevantWebPassages$lambda$1$0));
      Set<String> set1 = set;
      str2 = str2;
      byte b = 0;
      Iterator<String> iterator = set1.iterator();
      while (iterator.hasNext()) {
        String str = (String)(str = (String)iterator.next());
        if (set2.contains(str) && ++b < 0)
          CollectionsKt.throwCountOverflow(); 
      } 
      boolean bool = (set1 instanceof java.util.Collection && set1.isEmpty()) ? false : b;
      list.add(TuplesKt.to(str2, Integer.valueOf(bool)));
    } 
    list3 = list1 = list1;
    list1 = new ArrayList<>();
    Iterator<DesktopDocumentEvidence.Page> iterator1 = list3.iterator();
    while (iterator1.hasNext()) {
      Pair pair1;
      Pair pair2;
      if ((((Number)(pair2 = (Pair)(pair1 = (Pair)iterator1.next())).getSecond()).intValue() > 0))
        list1.add(pair1); 
    } 
    List<DesktopDocumentEvidence.Page> list2 = list1 = CollectionsKt.take(CollectionsKt.sortedWith(list1 = list1, new DesktopAiContextSelector$relevantWebPassages$$inlined$sortedByDescending$1()), 6);
    list1 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list1, 10));
    for (Pair pair1 : list2) {
      Pair pair2 = pair1;
      List<DesktopDocumentEvidence.Page> list = list1;
      list.add(pair2.getFirst());
    } 
    return (List)list1;
  }
  
  private final Set<String> webTerms(String paramString) {
    Set<String> set3 = queryTerms(paramString);
    Set<String> set1 = set3;
    ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set3, 10));
    for (String str : set1) {
      str = str;
      ArrayList<String> arrayList1 = arrayList;
      arrayList1.add(stem(str));
    } 
    set1 = CollectionsKt.toSet(arrayList);
    Set set2 = SetsKt.plus(GENERIC_REFERENTS, COUNT_QUESTION.containsMatchIn(paramString) ? COUNT_QUESTION_WORDS : SetsKt.emptySet());
    Set<?> set;
    return (set = SetsKt.minus(set1, set2)).isEmpty() ? set1 : (Set)set;
  }
  
  private static String stem(String paramString) {
    String str;
    switch ((str = paramString).hashCode()) {
      case 111582340:
        if (!str.equals("using"))
          break; 
        return "use";
      case -220463842:
        if (!str.equals("purpose"))
          break; 
        return "use";
      case 1755555605:
        if (!str.equals("purposes"))
          break; 
        return "use";
      case 3599308:
        if (!str.equals("uses"))
          break; 
        return "use";
      case 3599293:
        if (str.equals("used"))
          return "use"; 
        break;
    } 
    return (paramString.length() > 4 && StringsKt.endsWith$default(paramString, 's', false, 2, null)) ? StringsKt.dropLast(paramString, 1) : paramString;
  }
  
  public final String select(String paramString1, String paramString2, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'documentText'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'query'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   15: aload_1
    //   16: invokevirtual pages : (Ljava/lang/String;)Ljava/util/List;
    //   19: astore_1
    //   20: aload_2
    //   21: invokestatic queryTerms : (Ljava/lang/String;)Ljava/util/Set;
    //   24: astore_2
    //   25: aload_1
    //   26: checkcast java/lang/Iterable
    //   29: dup
    //   30: astore_3
    //   31: astore #4
    //   33: new java/util/ArrayList
    //   36: dup
    //   37: aload_3
    //   38: bipush #10
    //   40: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   43: invokespecial <init> : (I)V
    //   46: checkcast java/util/Collection
    //   49: astore_3
    //   50: aload #4
    //   52: invokeinterface iterator : ()Ljava/util/Iterator;
    //   57: astore #4
    //   59: aload #4
    //   61: invokeinterface hasNext : ()Z
    //   66: ifeq -> 277
    //   69: aload #4
    //   71: invokeinterface next : ()Ljava/lang/Object;
    //   76: astore #5
    //   78: aload_3
    //   79: aload #5
    //   81: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   84: astore #6
    //   86: astore #5
    //   88: aload #6
    //   90: dup
    //   91: invokevirtual getText : ()Ljava/lang/String;
    //   94: aload_2
    //   95: astore #7
    //   97: astore #6
    //   99: aload #7
    //   101: invokeinterface isEmpty : ()Z
    //   106: ifeq -> 113
    //   109: iconst_0
    //   110: goto -> 259
    //   113: aload #6
    //   115: astore #8
    //   117: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   120: dup
    //   121: ldc 'ROOT'
    //   123: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   126: aload #8
    //   128: swap
    //   129: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   132: dup
    //   133: ldc 'toLowerCase(...)'
    //   135: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   138: astore #6
    //   140: aload #7
    //   142: checkcast java/lang/Iterable
    //   145: astore #8
    //   147: iconst_0
    //   148: istore #7
    //   150: aload #8
    //   152: invokeinterface iterator : ()Ljava/util/Iterator;
    //   157: astore #9
    //   159: aload #9
    //   161: invokeinterface hasNext : ()Z
    //   166: ifeq -> 257
    //   169: aload #9
    //   171: invokeinterface next : ()Ljava/lang/Object;
    //   176: astore #8
    //   178: iload #7
    //   180: aload #8
    //   182: checkcast java/lang/String
    //   185: astore #10
    //   187: istore #7
    //   189: aload #6
    //   191: aload #10
    //   193: astore #12
    //   195: astore #11
    //   197: iconst_0
    //   198: istore #13
    //   200: iconst_0
    //   201: istore #14
    //   203: aload #11
    //   205: checkcast java/lang/CharSequence
    //   208: aload #12
    //   210: iload #14
    //   212: iconst_0
    //   213: iconst_4
    //   214: aconst_null
    //   215: invokestatic indexOf$default : (Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I
    //   218: dup
    //   219: istore #15
    //   221: ifge -> 229
    //   224: iload #13
    //   226: goto -> 245
    //   229: iinc #13, 1
    //   232: iload #15
    //   234: aload #12
    //   236: invokevirtual length : ()I
    //   239: iadd
    //   240: istore #14
    //   242: goto -> 203
    //   245: istore #10
    //   247: iload #7
    //   249: iload #10
    //   251: iadd
    //   252: istore #7
    //   254: goto -> 159
    //   257: iload #7
    //   259: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   262: invokestatic to : (Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
    //   265: aload #5
    //   267: swap
    //   268: invokeinterface add : (Ljava/lang/Object;)Z
    //   273: pop
    //   274: goto -> 59
    //   277: aload_3
    //   278: checkcast java/util/List
    //   281: checkcast java/lang/Iterable
    //   284: dup
    //   285: astore_3
    //   286: astore #4
    //   288: new java/util/ArrayList
    //   291: dup
    //   292: invokespecial <init> : ()V
    //   295: checkcast java/util/Collection
    //   298: astore_3
    //   299: aload #4
    //   301: invokeinterface iterator : ()Ljava/util/Iterator;
    //   306: astore #4
    //   308: aload #4
    //   310: invokeinterface hasNext : ()Z
    //   315: ifeq -> 369
    //   318: aload #4
    //   320: invokeinterface next : ()Ljava/lang/Object;
    //   325: dup
    //   326: astore #5
    //   328: checkcast kotlin/Pair
    //   331: dup
    //   332: astore #6
    //   334: invokevirtual component2 : ()Ljava/lang/Object;
    //   337: checkcast java/lang/Number
    //   340: invokevirtual intValue : ()I
    //   343: dup
    //   344: istore #6
    //   346: ifle -> 353
    //   349: iconst_1
    //   350: goto -> 354
    //   353: iconst_0
    //   354: ifeq -> 308
    //   357: aload_3
    //   358: aload #5
    //   360: invokeinterface add : (Ljava/lang/Object;)Z
    //   365: pop
    //   366: goto -> 308
    //   369: aload_3
    //   370: checkcast java/util/List
    //   373: checkcast java/lang/Iterable
    //   376: new com/aibrowser/desktop/ai/DesktopAiContextSelector$select$$inlined$compareByDescending$1
    //   379: dup
    //   380: invokespecial <init> : ()V
    //   383: checkcast java/util/Comparator
    //   386: astore_3
    //   387: new com/aibrowser/desktop/ai/DesktopAiContextSelector$select$$inlined$thenBy$1
    //   390: dup
    //   391: aload_3
    //   392: invokespecial <init> : (Ljava/util/Comparator;)V
    //   395: checkcast java/util/Comparator
    //   398: invokestatic sortedWith : (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
    //   401: checkcast java/lang/Iterable
    //   404: bipush #6
    //   406: invokestatic take : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   409: checkcast java/lang/Iterable
    //   412: dup
    //   413: astore_3
    //   414: astore #4
    //   416: new java/util/ArrayList
    //   419: dup
    //   420: aload_3
    //   421: bipush #10
    //   423: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   426: invokespecial <init> : (I)V
    //   429: checkcast java/util/Collection
    //   432: astore_3
    //   433: aload #4
    //   435: invokeinterface iterator : ()Ljava/util/Iterator;
    //   440: astore #4
    //   442: aload #4
    //   444: invokeinterface hasNext : ()Z
    //   449: ifeq -> 491
    //   452: aload #4
    //   454: invokeinterface next : ()Ljava/lang/Object;
    //   459: astore #5
    //   461: aload_3
    //   462: aload #5
    //   464: checkcast kotlin/Pair
    //   467: astore #6
    //   469: astore #5
    //   471: aload #6
    //   473: invokevirtual getFirst : ()Ljava/lang/Object;
    //   476: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   479: aload #5
    //   481: swap
    //   482: invokeinterface add : (Ljava/lang/Object;)Z
    //   487: pop
    //   488: goto -> 442
    //   491: aload_3
    //   492: checkcast java/util/List
    //   495: dup
    //   496: astore_3
    //   497: checkcast java/util/Collection
    //   500: dup
    //   501: astore_3
    //   502: invokeinterface isEmpty : ()Z
    //   507: ifeq -> 609
    //   510: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   513: pop
    //   514: aload_1
    //   515: invokestatic bodyPages : (Ljava/util/List;)Ljava/util/List;
    //   518: dup
    //   519: astore_3
    //   520: checkcast java/lang/Iterable
    //   523: astore_1
    //   524: iconst_0
    //   525: istore #4
    //   527: aload_1
    //   528: invokeinterface iterator : ()Ljava/util/Iterator;
    //   533: astore #5
    //   535: aload #5
    //   537: invokeinterface hasNext : ()Z
    //   542: ifeq -> 584
    //   545: aload #5
    //   547: invokeinterface next : ()Ljava/lang/Object;
    //   552: astore #6
    //   554: iload #4
    //   556: aload #6
    //   558: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   561: astore_1
    //   562: istore #6
    //   564: aload_1
    //   565: invokevirtual getText : ()Ljava/lang/String;
    //   568: invokevirtual length : ()I
    //   571: bipush #24
    //   573: iadd
    //   574: istore_1
    //   575: iload #6
    //   577: iload_1
    //   578: iadd
    //   579: istore #4
    //   581: goto -> 535
    //   584: iload #4
    //   586: sipush #1600
    //   589: if_icmpgt -> 596
    //   592: aload_3
    //   593: goto -> 610
    //   596: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   599: pop
    //   600: aload_3
    //   601: bipush #6
    //   603: invokestatic distributed : (Ljava/util/List;I)Ljava/util/List;
    //   606: goto -> 610
    //   609: aload_3
    //   610: checkcast java/lang/Iterable
    //   613: dup
    //   614: astore_3
    //   615: new com/aibrowser/desktop/ai/DesktopAiContextSelector$select$$inlined$sortedBy$1
    //   618: dup
    //   619: invokespecial <init> : ()V
    //   622: checkcast java/util/Comparator
    //   625: invokestatic sortedWith : (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
    //   628: dup
    //   629: astore_3
    //   630: aload_2
    //   631: sipush #1600
    //   634: istore_1
    //   635: astore #7
    //   637: dup
    //   638: astore #6
    //   640: invokeinterface isEmpty : ()Z
    //   645: ifne -> 652
    //   648: iload_1
    //   649: ifgt -> 655
    //   652: ldc ''
    //   654: areturn
    //   655: iload_1
    //   656: aload #6
    //   658: invokeinterface size : ()I
    //   663: idiv
    //   664: bipush #24
    //   666: isub
    //   667: iconst_1
    //   668: invokestatic coerceAtLeast : (II)I
    //   671: istore #8
    //   673: aload #6
    //   675: checkcast java/lang/Iterable
    //   678: dup
    //   679: astore #9
    //   681: astore #10
    //   683: new java/util/ArrayList
    //   686: dup
    //   687: aload #9
    //   689: bipush #10
    //   691: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   694: invokespecial <init> : (I)V
    //   697: checkcast java/util/Collection
    //   700: astore_2
    //   701: aload #10
    //   703: invokeinterface iterator : ()Ljava/util/Iterator;
    //   708: astore #10
    //   710: aload #10
    //   712: invokeinterface hasNext : ()Z
    //   717: ifeq -> 1034
    //   720: aload #10
    //   722: invokeinterface next : ()Ljava/lang/Object;
    //   727: astore #11
    //   729: aload_2
    //   730: aload #11
    //   732: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   735: astore #12
    //   737: astore #13
    //   739: aload #12
    //   741: invokevirtual getPageNumber : ()I
    //   744: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopAiContextSelector;
    //   747: aload #12
    //   749: invokevirtual getText : ()Ljava/lang/String;
    //   752: aload #7
    //   754: iload #8
    //   756: istore #4
    //   758: astore_3
    //   759: astore #15
    //   761: astore #14
    //   763: aload #15
    //   765: invokevirtual length : ()I
    //   768: iload #4
    //   770: if_icmpgt -> 778
    //   773: aload #15
    //   775: goto -> 1017
    //   778: aload #15
    //   780: astore #5
    //   782: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   785: dup
    //   786: ldc 'ROOT'
    //   788: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   791: aload #5
    //   793: swap
    //   794: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   797: dup
    //   798: ldc 'toLowerCase(...)'
    //   800: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   803: astore #5
    //   805: aload_3
    //   806: checkcast java/lang/Iterable
    //   809: dup
    //   810: astore_3
    //   811: astore #6
    //   813: new java/util/ArrayList
    //   816: dup
    //   817: aload_3
    //   818: bipush #10
    //   820: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   823: invokespecial <init> : (I)V
    //   826: checkcast java/util/Collection
    //   829: astore_3
    //   830: aload #6
    //   832: invokeinterface iterator : ()Ljava/util/Iterator;
    //   837: astore #6
    //   839: aload #6
    //   841: invokeinterface hasNext : ()Z
    //   846: ifeq -> 898
    //   849: aload #6
    //   851: invokeinterface next : ()Ljava/lang/Object;
    //   856: astore #9
    //   858: aload_3
    //   859: aload #9
    //   861: checkcast java/lang/String
    //   864: astore #11
    //   866: astore #9
    //   868: aload #5
    //   870: checkcast java/lang/CharSequence
    //   873: aload #11
    //   875: iconst_0
    //   876: iconst_0
    //   877: bipush #6
    //   879: aconst_null
    //   880: invokestatic indexOf$default : (Ljava/lang/CharSequence;Ljava/lang/String;IZILjava/lang/Object;)I
    //   883: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   886: aload #9
    //   888: swap
    //   889: invokeinterface add : (Ljava/lang/Object;)Z
    //   894: pop
    //   895: goto -> 839
    //   898: aload_3
    //   899: checkcast java/util/List
    //   902: checkcast java/lang/Iterable
    //   905: dup
    //   906: astore_3
    //   907: astore #6
    //   909: new java/util/ArrayList
    //   912: dup
    //   913: invokespecial <init> : ()V
    //   916: checkcast java/util/Collection
    //   919: astore_3
    //   920: aload #6
    //   922: invokeinterface iterator : ()Ljava/util/Iterator;
    //   927: astore #6
    //   929: aload #6
    //   931: invokeinterface hasNext : ()Z
    //   936: ifeq -> 981
    //   939: aload #6
    //   941: invokeinterface next : ()Ljava/lang/Object;
    //   946: dup
    //   947: astore #9
    //   949: checkcast java/lang/Number
    //   952: invokevirtual intValue : ()I
    //   955: dup
    //   956: istore #11
    //   958: iflt -> 965
    //   961: iconst_1
    //   962: goto -> 966
    //   965: iconst_0
    //   966: ifeq -> 929
    //   969: aload_3
    //   970: aload #9
    //   972: invokeinterface add : (Ljava/lang/Object;)Z
    //   977: pop
    //   978: goto -> 929
    //   981: aload_3
    //   982: checkcast java/util/List
    //   985: checkcast java/lang/Iterable
    //   988: invokestatic minOrNull : (Ljava/lang/Iterable;)Ljava/lang/Comparable;
    //   991: checkcast java/lang/Integer
    //   994: dup
    //   995: ifnull -> 1004
    //   998: invokevirtual intValue : ()I
    //   1001: goto -> 1006
    //   1004: pop
    //   1005: iconst_0
    //   1006: istore #5
    //   1008: aload #15
    //   1010: iload #5
    //   1012: iload #4
    //   1014: invokestatic window : (Ljava/lang/String;II)Ljava/lang/String;
    //   1017: <illegal opcode> makeConcatWithConstants : (ILjava/lang/String;)Ljava/lang/String;
    //   1022: aload #13
    //   1024: swap
    //   1025: invokeinterface add : (Ljava/lang/Object;)Z
    //   1030: pop
    //   1031: goto -> 710
    //   1034: aload_2
    //   1035: checkcast java/util/List
    //   1038: checkcast java/lang/Iterable
    //   1041: ldc '\\n\\n'
    //   1043: checkcast java/lang/CharSequence
    //   1046: aconst_null
    //   1047: aconst_null
    //   1048: iconst_0
    //   1049: aconst_null
    //   1050: aconst_null
    //   1051: bipush #62
    //   1053: aconst_null
    //   1054: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   1057: dup
    //   1058: astore #7
    //   1060: iload_1
    //   1061: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   1064: areturn
  }
  
  private static Set<String> queryTerms(String paramString) {
    paramString = paramString;
    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
    Intrinsics.checkNotNullExpressionValue(paramString.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    return SequencesKt.toSet(SequencesKt.filter(SequencesKt.map(Regex.findAll$default(WORD, paramString.toLowerCase(Locale.ROOT), 0, 2, null), (Function1)DesktopAiContextSelector$queryTerms$1.INSTANCE), DesktopAiContextSelector::queryTerms$lambda$0));
  }
  
  private static String window(String paramString, int paramInt1, int paramInt2) {
    paramInt1 = RangesKt.coerceIn(paramInt1 - paramInt2 / 3, 0, paramString.length() - paramInt2);
    Intrinsics.checkNotNullExpressionValue(paramString.substring(paramInt1, paramInt1 + paramInt2), "substring(...)");
    String str = paramString.substring(paramInt1, paramInt1 + paramInt2);
    StringBuilder stringBuilder1 = new StringBuilder();
    StringBuilder stringBuilder2 = stringBuilder1;
    if (paramInt1 > 0)
      stringBuilder2.append('…'); 
    stringBuilder2.append(str);
    if (paramInt1 + paramInt2 < paramString.length())
      stringBuilder2.append('…'); 
    return StringsKt.take(stringBuilder1.toString(), paramInt2);
  }
  
  private static final CharSequence selectWebPage$lambda$1(String paramString1, int paramInt, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString2, "it");
    return INSTANCE.excerptForQuestion(paramString2, paramString1, paramInt);
  }
  
  private static final String relevantWebPassages$lambda$1$0(MatchResult paramMatchResult) {
    Intrinsics.checkNotNullParameter(paramMatchResult, "it");
    return stem(paramMatchResult.getValue());
  }
  
  private static final boolean queryTerms$lambda$0(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    return (paramString.length() >= 3 && !STOP_WORDS.contains(paramString));
  }
  
  static {
    (arrayOfString = new String[45])[0] = "about";
    arrayOfString[1] = "also";
    arrayOfString[2] = "and";
    arrayOfString[3] = "can";
    arrayOfString[4] = "could";
    arrayOfString[5] = "document";
    arrayOfString[6] = "does";
    arrayOfString[7] = "exactly";
    arrayOfString[8] = "explain";
    arrayOfString[9] = "file";
    arrayOfString[10] = "from";
    arrayOfString[11] = "for";
    arrayOfString[12] = "have";
    arrayOfString[13] = "into";
    arrayOfString[14] = "is";
    arrayOfString[15] = "page";
    arrayOfString[16] = "pages";
    arrayOfString[17] = "pdf";
    arrayOfString[18] = "rdf";
    arrayOfString[19] = "read";
    arrayOfString[20] = "say";
    arrayOfString[21] = "saying";
    arrayOfString[22] = "content";
    arrayOfString[23] = "show";
    arrayOfString[24] = "showing";
    arrayOfString[25] = "describe";
    arrayOfString[26] = "describing";
    arrayOfString[27] = "current";
    arrayOfString[28] = "summarize";
    arrayOfString[29] = "summarise";
    arrayOfString[30] = "summaries";
    arrayOfString[31] = "summary";
    arrayOfString[32] = "summarizing";
    arrayOfString[33] = "summarising";
    arrayOfString[34] = "that";
    arrayOfString[35] = "the";
    arrayOfString[36] = "this";
    arrayOfString[37] = "what";
    arrayOfString[38] = "when";
    arrayOfString[39] = "where";
    arrayOfString[40] = "which";
    arrayOfString[41] = "with";
    arrayOfString[42] = "would";
    arrayOfString[43] = "you";
    arrayOfString[44] = "your";
    STOP_WORDS = SetsKt.setOf((Object[])arrayOfString);
  }
  
  static {
    RegexOption[] arrayOfRegexOption;
    (arrayOfRegexOption = new RegexOption[2])[0] = RegexOption.MULTILINE;
    arrayOfRegexOption[1] = RegexOption.IGNORE_CASE;
    REFERENCE_HEADING = new Regex("^\\s*(References|Bibliography|Further reading|External links)\\s*(?:\\[edit])?\\s*$", SetsKt.setOf((Object[])arrayOfRegexOption));
    String[] arrayOfString;
    (arrayOfString = new String[5])[0] = "plant";
    arrayOfString[1] = "article";
    arrayOfString[2] = "topic";
    arrayOfString[3] = "item";
    arrayOfString[4] = "subject";
    GENERIC_REFERENTS = SetsKt.setOf((Object[])arrayOfString);
  }
  
  static {
    (arrayOfString = new String[9])[0] = "how";
    arrayOfString[1] = "many";
    arrayOfString[2] = "number";
    arrayOfString[3] = "count";
    arrayOfString[4] = "has";
    arrayOfString[5] = "have";
    arrayOfString[6] = "are";
    arrayOfString[7] = "there";
    arrayOfString[8] = "its";
    COUNT_QUESTION_WORDS = SetsKt.setOf((Object[])arrayOfString);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiContextSelector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */