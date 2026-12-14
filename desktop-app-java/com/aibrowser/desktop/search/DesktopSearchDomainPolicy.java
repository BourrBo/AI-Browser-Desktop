package com.aibrowser.desktop.search;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\020\013\n\002\b\002\n\002\020 \n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\004\030\0010\0052\006\020\006\032\0020\005J\f\020\007\032\0020\b*\0020\005H\002J\f\020\t\032\0020\b*\0020\005H\002R\024\020\n\032\b\022\004\022\0020\0050\013X\004¢\006\002\n\000Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchDomainPolicy;", "", "<init>", "()V", "normalize", "", "value", "isSafeCandidate", "", "isValidHost", "DISALLOWED", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchDomainPolicy {
  public static final DesktopSearchDomainPolicy INSTANCE = new DesktopSearchDomainPolicy();
  
  private static final List<String> DISALLOWED;
  
  public static String normalize(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'value'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: checkcast java/lang/CharSequence
    //   10: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   13: invokevirtual toString : ()Ljava/lang/String;
    //   16: ldc '.'
    //   18: checkcast java/lang/CharSequence
    //   21: invokestatic removeSuffix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   24: dup
    //   25: astore_0
    //   26: dup
    //   27: astore_1
    //   28: dup
    //   29: astore_0
    //   30: dup
    //   31: astore_2
    //   32: checkcast java/lang/CharSequence
    //   35: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   38: ifne -> 45
    //   41: iconst_1
    //   42: goto -> 46
    //   45: iconst_0
    //   46: ifeq -> 192
    //   49: aload_2
    //   50: invokevirtual length : ()I
    //   53: sipush #253
    //   56: if_icmpgt -> 192
    //   59: aload_2
    //   60: checkcast java/lang/CharSequence
    //   63: astore_3
    //   64: iconst_0
    //   65: istore_0
    //   66: iload_0
    //   67: aload_3
    //   68: invokeinterface length : ()I
    //   73: if_icmpge -> 105
    //   76: aload_3
    //   77: iload_0
    //   78: invokeinterface charAt : (I)C
    //   83: dup
    //   84: istore #4
    //   86: dup
    //   87: istore #5
    //   89: invokestatic isWhitespace : (C)Z
    //   92: ifeq -> 99
    //   95: iconst_0
    //   96: goto -> 106
    //   99: iinc #0, 1
    //   102: goto -> 66
    //   105: iconst_1
    //   106: ifeq -> 192
    //   109: getstatic com/aibrowser/desktop/search/DesktopSearchDomainPolicy.DISALLOWED : Ljava/util/List;
    //   112: checkcast java/lang/Iterable
    //   115: dup
    //   116: astore_3
    //   117: instanceof java/util/Collection
    //   120: ifeq -> 135
    //   123: aload_3
    //   124: checkcast java/util/Collection
    //   127: invokeinterface isEmpty : ()Z
    //   132: ifne -> 184
    //   135: aload_3
    //   136: invokeinterface iterator : ()Ljava/util/Iterator;
    //   141: astore_0
    //   142: aload_0
    //   143: invokeinterface hasNext : ()Z
    //   148: ifeq -> 184
    //   151: aload_0
    //   152: invokeinterface next : ()Ljava/lang/Object;
    //   157: dup
    //   158: astore #4
    //   160: checkcast java/lang/CharSequence
    //   163: astore #5
    //   165: aload_2
    //   166: checkcast java/lang/CharSequence
    //   169: aload #5
    //   171: iconst_0
    //   172: iconst_2
    //   173: aconst_null
    //   174: invokestatic contains$default : (Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z
    //   177: ifeq -> 142
    //   180: iconst_0
    //   181: goto -> 185
    //   184: iconst_1
    //   185: ifeq -> 192
    //   188: iconst_1
    //   189: goto -> 193
    //   192: iconst_0
    //   193: ifeq -> 200
    //   196: aload_1
    //   197: goto -> 201
    //   200: aconst_null
    //   201: dup
    //   202: astore_0
    //   203: ifnull -> 284
    //   206: aload_0
    //   207: astore_0
    //   208: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   211: pop
    //   212: aload_0
    //   213: iconst_2
    //   214: invokestatic toASCII : (Ljava/lang/String;I)Ljava/lang/String;
    //   217: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   220: astore_0
    //   221: goto -> 237
    //   224: astore_0
    //   225: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   228: pop
    //   229: aload_0
    //   230: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   233: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   236: astore_0
    //   237: aload_0
    //   238: dup
    //   239: astore_0
    //   240: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   243: ifeq -> 250
    //   246: aconst_null
    //   247: goto -> 251
    //   250: aload_0
    //   251: checkcast java/lang/String
    //   254: dup
    //   255: astore_1
    //   256: ifnull -> 284
    //   259: aload_1
    //   260: astore_0
    //   261: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   264: dup
    //   265: ldc 'ROOT'
    //   267: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   270: aload_0
    //   271: swap
    //   272: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   275: dup
    //   276: ldc 'toLowerCase(...)'
    //   278: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   281: goto -> 285
    //   284: aconst_null
    //   285: dup
    //   286: astore_0
    //   287: dup
    //   288: ifnull -> 577
    //   291: dup
    //   292: astore_0
    //   293: dup
    //   294: astore_1
    //   295: dup
    //   296: astore_2
    //   297: checkcast java/lang/CharSequence
    //   300: iconst_1
    //   301: newarray char
    //   303: dup
    //   304: astore_1
    //   305: iconst_0
    //   306: bipush #46
    //   308: castore
    //   309: aload_1
    //   310: iconst_0
    //   311: iconst_0
    //   312: bipush #6
    //   314: aconst_null
    //   315: invokestatic split$default : (Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
    //   318: astore_3
    //   319: aload_2
    //   320: invokevirtual length : ()I
    //   323: sipush #253
    //   326: if_icmpgt -> 569
    //   329: aload_3
    //   330: invokeinterface size : ()I
    //   335: iconst_2
    //   336: if_icmplt -> 569
    //   339: aload_3
    //   340: checkcast java/lang/Iterable
    //   343: dup
    //   344: astore_1
    //   345: instanceof java/util/Collection
    //   348: ifeq -> 363
    //   351: aload_1
    //   352: checkcast java/util/Collection
    //   355: invokeinterface isEmpty : ()Z
    //   360: ifne -> 561
    //   363: aload_1
    //   364: invokeinterface iterator : ()Ljava/util/Iterator;
    //   369: astore #4
    //   371: aload #4
    //   373: invokeinterface hasNext : ()Z
    //   378: ifeq -> 561
    //   381: aload #4
    //   383: invokeinterface next : ()Ljava/lang/Object;
    //   388: dup
    //   389: astore #5
    //   391: checkcast java/lang/String
    //   394: dup
    //   395: astore_1
    //   396: invokevirtual length : ()I
    //   399: istore_2
    //   400: iload_2
    //   401: ifle -> 418
    //   404: iload_2
    //   405: bipush #64
    //   407: if_icmpge -> 414
    //   410: iconst_1
    //   411: goto -> 419
    //   414: iconst_0
    //   415: goto -> 419
    //   418: iconst_0
    //   419: ifeq -> 553
    //   422: aload_1
    //   423: checkcast java/lang/CharSequence
    //   426: invokestatic first : (Ljava/lang/CharSequence;)C
    //   429: bipush #45
    //   431: if_icmpeq -> 553
    //   434: aload_1
    //   435: checkcast java/lang/CharSequence
    //   438: invokestatic last : (Ljava/lang/CharSequence;)C
    //   441: bipush #45
    //   443: if_icmpeq -> 553
    //   446: aload_1
    //   447: checkcast java/lang/CharSequence
    //   450: astore_2
    //   451: iconst_0
    //   452: istore_1
    //   453: iload_1
    //   454: aload_2
    //   455: invokeinterface length : ()I
    //   460: if_icmpge -> 545
    //   463: aload_2
    //   464: iload_1
    //   465: invokeinterface charAt : (I)C
    //   470: dup
    //   471: istore_3
    //   472: istore_3
    //   473: bipush #97
    //   475: iload_3
    //   476: if_icmpgt -> 493
    //   479: iload_3
    //   480: bipush #123
    //   482: if_icmpge -> 489
    //   485: iconst_1
    //   486: goto -> 494
    //   489: iconst_0
    //   490: goto -> 494
    //   493: iconst_0
    //   494: ifne -> 527
    //   497: bipush #48
    //   499: iload_3
    //   500: if_icmpgt -> 517
    //   503: iload_3
    //   504: bipush #58
    //   506: if_icmpge -> 513
    //   509: iconst_1
    //   510: goto -> 518
    //   513: iconst_0
    //   514: goto -> 518
    //   517: iconst_0
    //   518: ifne -> 527
    //   521: iload_3
    //   522: bipush #45
    //   524: if_icmpne -> 531
    //   527: iconst_1
    //   528: goto -> 532
    //   531: iconst_0
    //   532: ifne -> 539
    //   535: iconst_0
    //   536: goto -> 546
    //   539: iinc #1, 1
    //   542: goto -> 453
    //   545: iconst_1
    //   546: ifeq -> 553
    //   549: iconst_1
    //   550: goto -> 554
    //   553: iconst_0
    //   554: ifne -> 371
    //   557: iconst_0
    //   558: goto -> 562
    //   561: iconst_1
    //   562: ifeq -> 569
    //   565: iconst_1
    //   566: goto -> 570
    //   569: iconst_0
    //   570: ifeq -> 575
    //   573: aload_0
    //   574: areturn
    //   575: aconst_null
    //   576: areturn
    //   577: pop
    //   578: aconst_null
    //   579: areturn
    // Exception table:
    //   from	to	target	type
    //   208	221	224	java/lang/Throwable
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[8])[0] = "://";
    arrayOfString[1] = "/";
    arrayOfString[2] = "\\";
    arrayOfString[3] = "?";
    arrayOfString[4] = "#";
    arrayOfString[5] = "@";
    arrayOfString[6] = ":";
    arrayOfString[7] = "*";
    DISALLOWED = CollectionsKt.listOf((Object[])arrayOfString);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchDomainPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */