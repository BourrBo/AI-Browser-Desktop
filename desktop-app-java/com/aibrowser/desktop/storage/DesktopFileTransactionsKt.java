package com.aibrowser.desktop.storage;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\016\n\000\n\002\020\002\n\000\n\002\020\016\n\000\032\020\020\000\032\0020\0012\006\020\002\032\0020\003H\000¨\006\004"}, d2 = {"requireDesktopWindowsLeaf", "", "leaf", "", "AI Browser:desktop-app"})
public final class DesktopFileTransactionsKt {
  public static final void requireDesktopWindowsLeaf(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'leaf'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: checkcast java/lang/CharSequence
    //   10: invokeinterface length : ()I
    //   15: ifle -> 22
    //   18: iconst_1
    //   19: goto -> 23
    //   22: iconst_0
    //   23: ifeq -> 58
    //   26: aload_0
    //   27: invokevirtual length : ()I
    //   30: sipush #255
    //   33: if_icmpgt -> 58
    //   36: aload_0
    //   37: ldc '.'
    //   39: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   42: ifne -> 58
    //   45: aload_0
    //   46: ldc '..'
    //   48: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   51: ifne -> 58
    //   54: iconst_1
    //   55: goto -> 59
    //   58: iconst_0
    //   59: ifne -> 77
    //   62: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   64: astore_2
    //   65: new java/lang/IllegalArgumentException
    //   68: dup
    //   69: aload_2
    //   70: invokevirtual toString : ()Ljava/lang/String;
    //   73: invokespecial <init> : (Ljava/lang/String;)V
    //   76: athrow
    //   77: aload_0
    //   78: checkcast java/lang/CharSequence
    //   81: bipush #46
    //   83: iconst_0
    //   84: iconst_2
    //   85: aconst_null
    //   86: invokestatic endsWith$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   89: ifne -> 181
    //   92: aload_0
    //   93: checkcast java/lang/CharSequence
    //   96: bipush #32
    //   98: iconst_0
    //   99: iconst_2
    //   100: aconst_null
    //   101: invokestatic endsWith$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   104: ifne -> 181
    //   107: aload_0
    //   108: checkcast java/lang/CharSequence
    //   111: astore_1
    //   112: iconst_0
    //   113: istore_3
    //   114: iload_3
    //   115: aload_1
    //   116: invokeinterface length : ()I
    //   121: if_icmpge -> 173
    //   124: aload_1
    //   125: iload_3
    //   126: invokeinterface charAt : (I)C
    //   131: dup
    //   132: istore_2
    //   133: dup
    //   134: istore_2
    //   135: bipush #32
    //   137: if_icmplt -> 155
    //   140: ldc '<>:"/\|?*'
    //   142: checkcast java/lang/CharSequence
    //   145: iload_2
    //   146: iconst_0
    //   147: iconst_2
    //   148: aconst_null
    //   149: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   152: ifeq -> 159
    //   155: iconst_1
    //   156: goto -> 160
    //   159: iconst_0
    //   160: ifeq -> 167
    //   163: iconst_0
    //   164: goto -> 174
    //   167: iinc #3, 1
    //   170: goto -> 114
    //   173: iconst_1
    //   174: ifeq -> 181
    //   177: iconst_1
    //   178: goto -> 182
    //   181: iconst_0
    //   182: ifne -> 200
    //   185: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   187: astore_2
    //   188: new java/lang/IllegalArgumentException
    //   191: dup
    //   192: aload_2
    //   193: invokevirtual toString : ()Ljava/lang/String;
    //   196: invokespecial <init> : (Ljava/lang/String;)V
    //   199: athrow
    //   200: iconst_0
    //   201: istore_1
    //   202: iload_1
    //   203: aload_0
    //   204: invokevirtual length : ()I
    //   207: if_icmpge -> 301
    //   210: aload_0
    //   211: iload_1
    //   212: iinc #1, 1
    //   215: invokevirtual charAt : (I)C
    //   218: dup
    //   219: istore_2
    //   220: invokestatic isHighSurrogate : (C)Z
    //   223: ifeq -> 271
    //   226: iload_1
    //   227: aload_0
    //   228: invokevirtual length : ()I
    //   231: if_icmpge -> 252
    //   234: aload_0
    //   235: iload_1
    //   236: iinc #1, 1
    //   239: invokevirtual charAt : (I)C
    //   242: invokestatic isLowSurrogate : (C)Z
    //   245: ifeq -> 252
    //   248: iconst_1
    //   249: goto -> 253
    //   252: iconst_0
    //   253: ifne -> 202
    //   256: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   258: astore_2
    //   259: new java/lang/IllegalArgumentException
    //   262: dup
    //   263: aload_2
    //   264: invokevirtual toString : ()Ljava/lang/String;
    //   267: invokespecial <init> : (Ljava/lang/String;)V
    //   270: athrow
    //   271: iload_2
    //   272: invokestatic isLowSurrogate : (C)Z
    //   275: ifne -> 282
    //   278: iconst_1
    //   279: goto -> 283
    //   282: iconst_0
    //   283: ifne -> 202
    //   286: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   288: astore_2
    //   289: new java/lang/IllegalArgumentException
    //   292: dup
    //   293: aload_2
    //   294: invokevirtual toString : ()Ljava/lang/String;
    //   297: invokespecial <init> : (Ljava/lang/String;)V
    //   300: athrow
    //   301: aload_0
    //   302: bipush #46
    //   304: aconst_null
    //   305: iconst_2
    //   306: aconst_null
    //   307: invokestatic substringBefore$default : (Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    //   310: iconst_1
    //   311: newarray char
    //   313: dup
    //   314: astore_3
    //   315: iconst_0
    //   316: bipush #32
    //   318: castore
    //   319: aload_3
    //   320: invokestatic trimEnd : (Ljava/lang/String;[C)Ljava/lang/String;
    //   323: astore_3
    //   324: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   327: dup
    //   328: ldc 'ROOT'
    //   330: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   333: aload_3
    //   334: swap
    //   335: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   338: dup
    //   339: ldc 'toUpperCase(...)'
    //   341: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   344: astore_2
    //   345: bipush #7
    //   347: anewarray java/lang/String
    //   350: dup
    //   351: astore_3
    //   352: iconst_0
    //   353: ldc 'CON'
    //   355: aastore
    //   356: aload_3
    //   357: iconst_1
    //   358: ldc 'PRN'
    //   360: aastore
    //   361: aload_3
    //   362: iconst_2
    //   363: ldc 'AUX'
    //   365: aastore
    //   366: aload_3
    //   367: iconst_3
    //   368: ldc 'NUL'
    //   370: aastore
    //   371: aload_3
    //   372: iconst_4
    //   373: ldc 'CONIN$'
    //   375: aastore
    //   376: aload_3
    //   377: iconst_5
    //   378: ldc 'CONOUT$'
    //   380: aastore
    //   381: aload_3
    //   382: bipush #6
    //   384: ldc 'CLOCK$'
    //   386: aastore
    //   387: aload_3
    //   388: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   391: aload_2
    //   392: invokeinterface contains : (Ljava/lang/Object;)Z
    //   397: ifne -> 404
    //   400: iconst_1
    //   401: goto -> 405
    //   404: iconst_0
    //   405: ifne -> 423
    //   408: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   410: astore_2
    //   411: new java/lang/IllegalArgumentException
    //   414: dup
    //   415: aload_2
    //   416: invokevirtual toString : ()Ljava/lang/String;
    //   419: invokespecial <init> : (Ljava/lang/String;)V
    //   422: athrow
    //   423: aload_2
    //   424: invokevirtual length : ()I
    //   427: iconst_4
    //   428: if_icmpne -> 474
    //   431: aload_2
    //   432: ldc 'COM'
    //   434: iconst_0
    //   435: iconst_2
    //   436: aconst_null
    //   437: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   440: ifne -> 455
    //   443: aload_2
    //   444: ldc 'LPT'
    //   446: iconst_0
    //   447: iconst_2
    //   448: aconst_null
    //   449: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   452: ifeq -> 474
    //   455: ldc '123456789¹²³'
    //   457: checkcast java/lang/CharSequence
    //   460: aload_2
    //   461: iconst_3
    //   462: invokevirtual charAt : (I)C
    //   465: iconst_0
    //   466: iconst_2
    //   467: aconst_null
    //   468: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
    //   471: ifne -> 478
    //   474: iconst_1
    //   475: goto -> 479
    //   478: iconst_0
    //   479: ifne -> 497
    //   482: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   484: astore_2
    //   485: new java/lang/IllegalArgumentException
    //   488: dup
    //   489: aload_2
    //   490: invokevirtual toString : ()Ljava/lang/String;
    //   493: invokespecial <init> : (Ljava/lang/String;)V
    //   496: athrow
    //   497: return
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopFileTransactionsKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */