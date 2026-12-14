package com.aibrowser.desktop.ai;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\b\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\020 \n\002\b\006\n\002\020\"\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\030\020\004\032\004\030\0010\0052\006\020\006\032\0020\0052\006\020\007\032\0020\005J\030\020\b\032\004\030\0010\0052\006\020\006\032\0020\0052\006\020\007\032\0020\005J\032\020\t\032\004\030\0010\0052\006\020\006\032\0020\0052\006\020\007\032\0020\005H\002J\022\020\n\032\004\030\0010\0052\006\020\007\032\0020\005H\002J \020\013\032\004\030\0010\0052\006\020\006\032\0020\0052\006\020\007\032\0020\0052\006\020\004\032\0020\005J\f\020\f\032\0020\005*\0020\005H\002J\f\020\r\032\0020\016*\0020\005H\002J\f\020\017\032\0020\016*\0020\005H\002R\016\020\020\032\0020\021X\004¢\006\002\n\000R\024\020\022\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\024\020\024\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\024\020\025\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\024\020\026\032\b\022\004\022\0020\0050\023X\004¢\006\002\n\000R\016\020\027\032\0020\021X\004¢\006\002\n\000R\016\020\030\032\0020\021X\004¢\006\002\n\000R\024\020\031\032\b\022\004\022\0020\0050\032X\004¢\006\002\n\000R\016\020\033\032\0020\034XT¢\006\002\n\000R\016\020\035\032\0020\034XT¢\006\002\n\000Ê\001\f\b\037\022\b\b \022\004\b\003\020\002¨\006\036"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopPageContentAnswer;", "", "<init>", "()V", "answer", "", "question", "pageText", "fallback", "questionExcerpts", "overviewHighlights", "recoverUnsupportedAnswer", "normalized", "isPageContentQuestion", "", "isSummaryQuestion", "WHITESPACE", "Lkotlin/text/Regex;", "CONTENT_TERMS", "", "PAGE_REFERENCES", "DOCUMENT_REFERENCES", "REFUSAL_PHRASES", "REFUSAL_START", "ACKNOWLEDGMENT", "SUMMARY_PREAMBLES", "", "MAX_HIGHLIGHTS", "", "MAX_HIGHLIGHT_CHARACTERS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPageContentAnswer {
  public static final DesktopPageContentAnswer INSTANCE = new DesktopPageContentAnswer();
  
  private static final Regex WHITESPACE = new Regex("\\s+");
  
  private static final List<String> CONTENT_TERMS;
  
  private static final List<String> PAGE_REFERENCES;
  
  private static final List<String> DOCUMENT_REFERENCES;
  
  private static final List<String> REFUSAL_PHRASES;
  
  private static final Regex REFUSAL_START;
  
  private static final Regex ACKNOWLEDGMENT = new Regex("^(?:certainly|sure|okay|of course)[.!:]\\s*", RegexOption.IGNORE_CASE);
  
  private static final Set<String> SUMMARY_PREAMBLES;
  
  public final String answer(String paramString1, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString1, "question");
    Intrinsics.checkNotNullParameter(paramString2, "pageText");
    if (!StringsKt.isBlank(paramString2))
      return null; 
    paramString1 = paramString1;
    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
    Intrinsics.checkNotNullExpressionValue(paramString1.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    CharSequence charSequence = paramString1.toLowerCase(Locale.ROOT);
    Regex regex = WHITESPACE;
    String str = " ";
    return !isPageContentQuestion((String)(charSequence = StringsKt.trim(regex.replace(charSequence, str)).toString())) ? null : "No readable page text is shared. Choose Use page, wait for extraction to finish, and try again.";
  }
  
  public final String fallback(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'question'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'pageText'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: checkcast java/lang/CharSequence
    //   16: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   19: ifeq -> 24
    //   22: aconst_null
    //   23: areturn
    //   24: aload_1
    //   25: invokestatic normalized : (Ljava/lang/String;)Ljava/lang/String;
    //   28: dup
    //   29: astore_3
    //   30: dup
    //   31: astore #4
    //   33: checkcast java/lang/CharSequence
    //   36: ldc 'summar'
    //   38: checkcast java/lang/CharSequence
    //   41: iconst_0
    //   42: iconst_2
    //   43: aconst_null
    //   44: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   47: ifeq -> 226
    //   50: getstatic com/aibrowser/desktop/ai/DesktopPageContentAnswer.PAGE_REFERENCES : Ljava/util/List;
    //   53: checkcast java/lang/Iterable
    //   56: dup
    //   57: astore #5
    //   59: instanceof java/util/Collection
    //   62: ifeq -> 78
    //   65: aload #5
    //   67: checkcast java/util/Collection
    //   70: invokeinterface isEmpty : ()Z
    //   75: ifne -> 132
    //   78: aload #5
    //   80: invokeinterface iterator : ()Ljava/util/Iterator;
    //   85: astore #5
    //   87: aload #5
    //   89: invokeinterface hasNext : ()Z
    //   94: ifeq -> 132
    //   97: aload #5
    //   99: invokeinterface next : ()Ljava/lang/Object;
    //   104: dup
    //   105: astore #6
    //   107: checkcast java/lang/CharSequence
    //   110: astore #6
    //   112: aload #4
    //   114: checkcast java/lang/CharSequence
    //   117: aload #6
    //   119: iconst_0
    //   120: iconst_2
    //   121: aconst_null
    //   122: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   125: ifeq -> 87
    //   128: iconst_1
    //   129: goto -> 133
    //   132: iconst_0
    //   133: ifne -> 222
    //   136: getstatic com/aibrowser/desktop/ai/DesktopPageContentAnswer.DOCUMENT_REFERENCES : Ljava/util/List;
    //   139: checkcast java/lang/Iterable
    //   142: dup
    //   143: astore #5
    //   145: instanceof java/util/Collection
    //   148: ifeq -> 164
    //   151: aload #5
    //   153: checkcast java/util/Collection
    //   156: invokeinterface isEmpty : ()Z
    //   161: ifne -> 218
    //   164: aload #5
    //   166: invokeinterface iterator : ()Ljava/util/Iterator;
    //   171: astore #5
    //   173: aload #5
    //   175: invokeinterface hasNext : ()Z
    //   180: ifeq -> 218
    //   183: aload #5
    //   185: invokeinterface next : ()Ljava/lang/Object;
    //   190: dup
    //   191: astore #6
    //   193: checkcast java/lang/CharSequence
    //   196: astore #6
    //   198: aload #4
    //   200: checkcast java/lang/CharSequence
    //   203: aload #6
    //   205: iconst_0
    //   206: iconst_2
    //   207: aconst_null
    //   208: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   211: ifeq -> 173
    //   214: iconst_1
    //   215: goto -> 219
    //   218: iconst_0
    //   219: ifeq -> 226
    //   222: iconst_1
    //   223: goto -> 227
    //   226: iconst_0
    //   227: ifne -> 247
    //   230: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopAiContextSelector;
    //   233: aload_1
    //   234: invokevirtual hasWebQuestionTerms : (Ljava/lang/String;)Z
    //   237: ifne -> 251
    //   240: aload_3
    //   241: invokestatic isPageContentQuestion : (Ljava/lang/String;)Z
    //   244: ifeq -> 251
    //   247: iconst_1
    //   248: goto -> 252
    //   251: iconst_0
    //   252: dup
    //   253: istore_3
    //   254: ifeq -> 573
    //   257: aload_2
    //   258: astore #4
    //   260: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   263: pop
    //   264: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   267: aload #4
    //   269: invokevirtual pages : (Ljava/lang/String;)Ljava/util/List;
    //   272: invokestatic bodyPages : (Ljava/util/List;)Ljava/util/List;
    //   275: astore #5
    //   277: getstatic com/aibrowser/desktop/ai/DesktopDocumentEvidence.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopDocumentEvidence;
    //   280: pop
    //   281: aload #5
    //   283: bipush #6
    //   285: invokestatic distributed : (Ljava/util/List;I)Ljava/util/List;
    //   288: dup
    //   289: astore_1
    //   290: checkcast java/lang/Iterable
    //   293: invokeinterface iterator : ()Ljava/util/Iterator;
    //   298: dup
    //   299: astore_2
    //   300: invokeinterface hasNext : ()Z
    //   305: ifne -> 312
    //   308: aconst_null
    //   309: goto -> 393
    //   312: aload_2
    //   313: invokeinterface next : ()Ljava/lang/Object;
    //   318: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   321: dup
    //   322: astore_3
    //   323: invokevirtual getPassages : ()Ljava/util/List;
    //   326: invokeinterface size : ()I
    //   331: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   334: checkcast java/lang/Comparable
    //   337: astore_3
    //   338: aload_2
    //   339: invokeinterface hasNext : ()Z
    //   344: ifeq -> 392
    //   347: aload_2
    //   348: invokeinterface next : ()Ljava/lang/Object;
    //   353: checkcast com/aibrowser/desktop/ai/DesktopDocumentEvidence$Page
    //   356: dup
    //   357: astore #5
    //   359: invokevirtual getPassages : ()Ljava/util/List;
    //   362: invokeinterface size : ()I
    //   367: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   370: checkcast java/lang/Comparable
    //   373: astore #5
    //   375: aload_3
    //   376: aload #5
    //   378: invokeinterface compareTo : (Ljava/lang/Object;)I
    //   383: ifge -> 338
    //   386: aload #5
    //   388: astore_3
    //   389: goto -> 338
    //   392: aload_3
    //   393: checkcast java/lang/Integer
    //   396: dup
    //   397: ifnull -> 406
    //   400: invokevirtual intValue : ()I
    //   403: goto -> 408
    //   406: pop
    //   407: iconst_0
    //   408: istore #5
    //   410: iconst_0
    //   411: iload #5
    //   413: invokestatic until : (II)Lkotlin/ranges/IntRange;
    //   416: checkcast java/lang/Iterable
    //   419: invokestatic asSequence : (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
    //   422: aload_1
    //   423: <illegal opcode> invoke : (Ljava/util/List;)Lkotlin/jvm/functions/Function1;
    //   428: invokestatic flatMap : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   431: astore #6
    //   433: aload #4
    //   435: checkcast java/lang/CharSequence
    //   438: ldc '--- Page'
    //   440: checkcast java/lang/CharSequence
    //   443: iconst_0
    //   444: iconst_2
    //   445: aconst_null
    //   446: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   449: ifeq -> 457
    //   452: aload #6
    //   454: goto -> 472
    //   457: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopAiContextSelector;
    //   460: pop
    //   461: aload #4
    //   463: invokestatic webOverviewPassages : (Ljava/lang/String;)Ljava/util/List;
    //   466: checkcast java/lang/Iterable
    //   469: invokestatic asSequence : (Ljava/lang/Iterable;)Lkotlin/sequences/Sequence;
    //   472: dup
    //   473: astore #6
    //   475: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   480: invokestatic distinctBy : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   483: bipush #6
    //   485: invokestatic take : (Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;
    //   488: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   493: invokestatic map : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   496: invokestatic toList : (Lkotlin/sequences/Sequence;)Ljava/util/List;
    //   499: dup
    //   500: astore_2
    //   501: invokeinterface isEmpty : ()Z
    //   506: ifeq -> 513
    //   509: aconst_null
    //   510: goto -> 668
    //   513: aload #4
    //   515: checkcast java/lang/CharSequence
    //   518: ldc '--- Page'
    //   520: checkcast java/lang/CharSequence
    //   523: iconst_0
    //   524: iconst_2
    //   525: aconst_null
    //   526: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   529: ifeq -> 537
    //   532: ldc 'Extracted document highlights (not a generated summary):'
    //   534: goto -> 539
    //   537: ldc 'Visible page highlights:'
    //   539: dup
    //   540: astore_3
    //   541: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   546: astore #5
    //   548: aload_2
    //   549: checkcast java/lang/Iterable
    //   552: ldc '\\n- '
    //   554: checkcast java/lang/CharSequence
    //   557: aload #5
    //   559: checkcast java/lang/CharSequence
    //   562: aconst_null
    //   563: iconst_0
    //   564: aconst_null
    //   565: aconst_null
    //   566: bipush #60
    //   568: aconst_null
    //   569: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   572: areturn
    //   573: aload_1
    //   574: aload_2
    //   575: astore_1
    //   576: astore #4
    //   578: getstatic com/aibrowser/desktop/ai/DesktopAiContextSelector.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopAiContextSelector;
    //   581: aload_1
    //   582: aload #4
    //   584: invokevirtual relevantWebPassages : (Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;
    //   587: dup
    //   588: astore_1
    //   589: dup
    //   590: astore #5
    //   592: dup
    //   593: astore #6
    //   595: checkcast java/util/Collection
    //   598: invokeinterface isEmpty : ()Z
    //   603: ifne -> 610
    //   606: iconst_1
    //   607: goto -> 611
    //   610: iconst_0
    //   611: ifeq -> 619
    //   614: aload #5
    //   616: goto -> 620
    //   619: aconst_null
    //   620: dup
    //   621: ifnull -> 666
    //   624: checkcast java/lang/Iterable
    //   627: bipush #6
    //   629: invokestatic take : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   632: dup
    //   633: ifnull -> 666
    //   636: checkcast java/lang/Iterable
    //   639: ldc '\\n- '
    //   641: checkcast java/lang/CharSequence
    //   644: ldc 'Source excerpts (not a generated answer):\\n- '
    //   646: checkcast java/lang/CharSequence
    //   649: aconst_null
    //   650: iconst_0
    //   651: aconst_null
    //   652: aload #4
    //   654: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
    //   659: bipush #28
    //   661: aconst_null
    //   662: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   665: areturn
    //   666: pop
    //   667: aconst_null
    //   668: areturn
  }
  
  public final String recoverUnsupportedAnswer(String paramString1, String paramString2, String paramString3) {
    Intrinsics.checkNotNullParameter(paramString1, "question");
    Intrinsics.checkNotNullParameter(paramString2, "pageText");
    Intrinsics.checkNotNullParameter(paramString3, "answer");
    paramString3 = StringsKt.trim(paramString3).toString();
    MatchResult matchResult;
    if ((matchResult = Regex.find$default(REFUSAL_START, paramString3, 0, 2, null)) == null && (!StringsKt.isBlank(paramString3)))
      return null; 
    matchResult = matchResult;
    if (((matchResult != null) ? StringsKt.trim(StringsKt.take(paramString3, matchResult.getRange().getFirst())).toString() : null) == null)
      (matchResult != null) ? StringsKt.trim(StringsKt.take(paramString3, matchResult.getRange().getFirst())).toString() : null; 
    CharSequence charSequence = paramString3 = "";
    Regex regex = ACKNOWLEDGMENT;
    String str = "";
    return (!StringsKt.isBlank(charSequence = StringsKt.trim(SequencesKt.joinToString$default(SequencesKt.filterNot(StringsKt.lineSequence(regex.replace(charSequence, str)), DesktopPageContentAnswer::recoverUnsupportedAnswer$lambda$1), "\n", null, null, 0, null, null, 62, null)).toString())) ? paramString3 : fallback(paramString1, paramString2);
  }
  
  private static String normalized(String paramString) {
    paramString = paramString;
    Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
    Intrinsics.checkNotNullExpressionValue(paramString.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    CharSequence charSequence = paramString.toLowerCase(Locale.ROOT);
    Regex regex = WHITESPACE;
    String str = " ";
    return StringsKt.trim(regex.replace(charSequence, str)).toString();
  }
  
  private static boolean isPageContentQuestion(String paramString) {
    // Byte code:
    //   0: getstatic com/aibrowser/desktop/ai/DesktopPageContentAnswer.PAGE_REFERENCES : Ljava/util/List;
    //   3: checkcast java/lang/Iterable
    //   6: dup
    //   7: astore_1
    //   8: instanceof java/util/Collection
    //   11: ifeq -> 26
    //   14: aload_1
    //   15: checkcast java/util/Collection
    //   18: invokeinterface isEmpty : ()Z
    //   23: ifne -> 72
    //   26: aload_1
    //   27: invokeinterface iterator : ()Ljava/util/Iterator;
    //   32: astore_1
    //   33: aload_1
    //   34: invokeinterface hasNext : ()Z
    //   39: ifeq -> 72
    //   42: aload_1
    //   43: invokeinterface next : ()Ljava/lang/Object;
    //   48: dup
    //   49: astore_2
    //   50: checkcast java/lang/CharSequence
    //   53: astore_2
    //   54: aload_0
    //   55: checkcast java/lang/CharSequence
    //   58: aload_2
    //   59: iconst_0
    //   60: iconst_2
    //   61: aconst_null
    //   62: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   65: ifeq -> 33
    //   68: iconst_1
    //   69: goto -> 73
    //   72: iconst_0
    //   73: ifne -> 152
    //   76: getstatic com/aibrowser/desktop/ai/DesktopPageContentAnswer.DOCUMENT_REFERENCES : Ljava/util/List;
    //   79: checkcast java/lang/Iterable
    //   82: dup
    //   83: astore_1
    //   84: instanceof java/util/Collection
    //   87: ifeq -> 102
    //   90: aload_1
    //   91: checkcast java/util/Collection
    //   94: invokeinterface isEmpty : ()Z
    //   99: ifne -> 148
    //   102: aload_1
    //   103: invokeinterface iterator : ()Ljava/util/Iterator;
    //   108: astore_1
    //   109: aload_1
    //   110: invokeinterface hasNext : ()Z
    //   115: ifeq -> 148
    //   118: aload_1
    //   119: invokeinterface next : ()Ljava/lang/Object;
    //   124: dup
    //   125: astore_2
    //   126: checkcast java/lang/CharSequence
    //   129: astore_2
    //   130: aload_0
    //   131: checkcast java/lang/CharSequence
    //   134: aload_2
    //   135: iconst_0
    //   136: iconst_2
    //   137: aconst_null
    //   138: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   141: ifeq -> 109
    //   144: iconst_1
    //   145: goto -> 149
    //   148: iconst_0
    //   149: ifeq -> 156
    //   152: iconst_1
    //   153: goto -> 157
    //   156: iconst_0
    //   157: istore_1
    //   158: aload_0
    //   159: checkcast java/lang/CharSequence
    //   162: ldc 'summar'
    //   164: checkcast java/lang/CharSequence
    //   167: iconst_0
    //   168: iconst_2
    //   169: aconst_null
    //   170: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   173: ifeq -> 180
    //   176: iload_1
    //   177: ifne -> 260
    //   180: iload_1
    //   181: ifeq -> 262
    //   184: getstatic com/aibrowser/desktop/ai/DesktopPageContentAnswer.CONTENT_TERMS : Ljava/util/List;
    //   187: checkcast java/lang/Iterable
    //   190: dup
    //   191: astore_1
    //   192: instanceof java/util/Collection
    //   195: ifeq -> 210
    //   198: aload_1
    //   199: checkcast java/util/Collection
    //   202: invokeinterface isEmpty : ()Z
    //   207: ifne -> 256
    //   210: aload_1
    //   211: invokeinterface iterator : ()Ljava/util/Iterator;
    //   216: astore_1
    //   217: aload_1
    //   218: invokeinterface hasNext : ()Z
    //   223: ifeq -> 256
    //   226: aload_1
    //   227: invokeinterface next : ()Ljava/lang/Object;
    //   232: dup
    //   233: astore_2
    //   234: checkcast java/lang/CharSequence
    //   237: astore_2
    //   238: aload_0
    //   239: checkcast java/lang/CharSequence
    //   242: aload_2
    //   243: iconst_0
    //   244: iconst_2
    //   245: aconst_null
    //   246: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   249: ifeq -> 217
    //   252: iconst_1
    //   253: goto -> 257
    //   256: iconst_0
    //   257: ifeq -> 262
    //   260: iconst_1
    //   261: ireturn
    //   262: iconst_0
    //   263: ireturn
  }
  
  private static final CharSequence questionExcerpts$lambda$0(String paramString1, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString2, "it");
    return DesktopAiContextSelector.INSTANCE.excerptForQuestion(paramString2, paramString1, 280);
  }
  
  private static final String overviewHighlights$lambda$1$0(int paramInt, DesktopDocumentEvidence.Page paramPage) {
    Intrinsics.checkNotNullParameter(paramPage, "it");
    return (String)CollectionsKt.getOrNull(paramPage.getPassages(), paramInt);
  }
  
  private static final Sequence overviewHighlights$lambda$1(List paramList, int paramInt) {
    return SequencesKt.mapNotNull(CollectionsKt.asSequence(paramList), paramInt::overviewHighlights$lambda$1$0);
  }
  
  private static final String overviewHighlights$lambda$2(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    return normalized(paramString);
  }
  
  private static final String overviewHighlights$lambda$3(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    return StringsKt.take(paramString, 280);
  }
  
  private static final boolean recoverUnsupportedAnswer$lambda$1(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    char[] arrayOfChar;
    (arrayOfChar = new char[1])[0] = ':';
    return SUMMARY_PREAMBLES.contains(StringsKt.trimEnd(normalized(paramString), arrayOfChar));
  }
  
  static {
    String[] arrayOfString1;
    (arrayOfString1 = new String[5])[0] = "here is a summary";
    arrayOfString1[1] = "here's a summary";
    arrayOfString1[2] = "here is a summary of the page";
    arrayOfString1[3] = "here's a summary of the page";
    arrayOfString1[4] = "from the provided text";
    SUMMARY_PREAMBLES = SetsKt.setOf((Object[])arrayOfString1);
  }
  
  static {
    String[] arrayOfString2;
    (arrayOfString2 = new String[7])[0] = "content";
    arrayOfString2[1] = "read";
    arrayOfString2[2] = "say";
    arrayOfString2[3] = "show";
    arrayOfString2[4] = "contain";
    arrayOfString2[5] = "describe";
    arrayOfString2[6] = "explain";
    CONTENT_TERMS = CollectionsKt.listOf((Object[])arrayOfString2);
    (arrayOfString2 = new String[3])[0] = "this page";
    arrayOfString2[1] = "current page";
    arrayOfString2[2] = "the page";
    PAGE_REFERENCES = CollectionsKt.listOf((Object[])arrayOfString2);
    (arrayOfString2 = new String[5])[0] = "pdf";
    arrayOfString2[1] = "this document";
    arrayOfString2[2] = "the document";
    arrayOfString2[3] = "this file";
    arrayOfString2[4] = "the file";
    DOCUMENT_REFERENCES = CollectionsKt.listOf((Object[])arrayOfString2);
    (arrayOfString2 = new String[5])[0] = "I cannot answer that from the shared page";
    arrayOfString2[1] = "I can't answer that from the shared page";
    arrayOfString2[2] = "From the shared page text, I cannot answer that directly";
    arrayOfString2[3] = "The offline model could not complete this response";
    arrayOfString2[4] = "Offline model could not complete this response";
    REFUSAL_PHRASES = CollectionsKt.listOf((Object[])arrayOfString2);
    RegexOption[] arrayOfRegexOption;
    (arrayOfRegexOption = new RegexOption[2])[0] = RegexOption.IGNORE_CASE;
    arrayOfRegexOption[1] = RegexOption.MULTILINE;
    REFUSAL_START = new Regex("(?:^|(?<=[.!?])\\s+)(?:" + CollectionsKt.joinToString$default(REFUSAL_PHRASES, "|", null, null, 0, null, new DesktopPageContentAnswer$REFUSAL_START$1(Regex.Companion), 30, null) + ")(?=[.!?\\s]|$)", SetsKt.setOf((Object[])arrayOfRegexOption));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopPageContentAnswer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */