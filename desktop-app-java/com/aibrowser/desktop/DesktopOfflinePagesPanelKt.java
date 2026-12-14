package com.aibrowser.desktop;

import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopOfflinePage;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000 \n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\003\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006¨\006\013"}, d2 = {"DesktopOfflinePagesPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AI Browser:desktop-app"})
public final class DesktopOfflinePagesPanelKt {
  public static final void DesktopOfflinePagesPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -1673234126
    //   15: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   20: astore_2
    //   21: iload_3
    //   22: istore #4
    //   24: iload_3
    //   25: bipush #6
    //   27: iand
    //   28: ifne -> 68
    //   31: iload #4
    //   33: iload_3
    //   34: bipush #8
    //   36: iand
    //   37: ifne -> 50
    //   40: aload_2
    //   41: aload_0
    //   42: invokeinterface changed : (Ljava/lang/Object;)Z
    //   47: goto -> 57
    //   50: aload_2
    //   51: aload_0
    //   52: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   57: ifeq -> 64
    //   60: iconst_4
    //   61: goto -> 65
    //   64: iconst_2
    //   65: ior
    //   66: istore #4
    //   68: iload_3
    //   69: bipush #48
    //   71: iand
    //   72: ifne -> 114
    //   75: iload #4
    //   77: iload_3
    //   78: bipush #64
    //   80: iand
    //   81: ifne -> 94
    //   84: aload_2
    //   85: aload_1
    //   86: invokeinterface changed : (Ljava/lang/Object;)Z
    //   91: goto -> 101
    //   94: aload_2
    //   95: aload_1
    //   96: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   101: ifeq -> 109
    //   104: bipush #32
    //   106: goto -> 111
    //   109: bipush #16
    //   111: ior
    //   112: istore #4
    //   114: aload_2
    //   115: iload #4
    //   117: bipush #19
    //   119: iand
    //   120: bipush #18
    //   122: if_icmpeq -> 129
    //   125: iconst_1
    //   126: goto -> 130
    //   129: iconst_0
    //   130: iload #4
    //   132: iconst_1
    //   133: iand
    //   134: invokeinterface shouldExecute : (ZI)Z
    //   139: ifeq -> 738
    //   142: aload_0
    //   143: invokevirtual getOfflinePages : ()Ljava/util/List;
    //   146: invokeinterface isEmpty : ()Z
    //   151: ifeq -> 524
    //   154: aload_2
    //   155: ldc 72732126
    //   157: invokeinterface startReplaceGroup : (I)V
    //   162: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   165: checkcast androidx/compose/ui/Modifier
    //   168: fconst_0
    //   169: iconst_1
    //   170: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   173: ldc 18.0
    //   175: invokestatic constructor-impl : (F)F
    //   178: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   181: astore #4
    //   183: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   186: pop
    //   187: ldc 8.0
    //   189: invokestatic constructor-impl : (F)F
    //   192: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   195: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   198: astore #5
    //   200: aload_2
    //   201: astore #7
    //   203: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   206: pop
    //   207: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   210: astore #6
    //   212: aload #5
    //   214: aload #6
    //   216: aload #7
    //   218: bipush #6
    //   220: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   223: astore #5
    //   225: aload #4
    //   227: astore #4
    //   229: aload #5
    //   231: astore #5
    //   233: aload #7
    //   235: dup
    //   236: astore #6
    //   238: iconst_0
    //   239: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   242: invokestatic hashCode : (J)I
    //   245: istore #7
    //   247: aload #6
    //   249: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   254: astore #8
    //   256: aload #6
    //   258: aload #4
    //   260: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   263: astore #4
    //   265: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   268: pop
    //   269: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   272: astore #9
    //   274: aload #6
    //   276: dup
    //   277: astore #6
    //   279: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   284: instanceof androidx/compose/runtime/Applier
    //   287: ifne -> 293
    //   290: invokestatic invalidApplier : ()V
    //   293: aload #6
    //   295: invokeinterface startReusableNode : ()V
    //   300: aload #6
    //   302: invokeinterface getInserting : ()Z
    //   307: ifeq -> 322
    //   310: aload #6
    //   312: aload #9
    //   314: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   319: goto -> 329
    //   322: aload #6
    //   324: invokeinterface useNode : ()V
    //   329: aload #6
    //   331: dup
    //   332: astore #9
    //   334: dup
    //   335: astore #9
    //   337: aload #5
    //   339: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   342: pop
    //   343: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   346: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   349: aload #9
    //   351: aload #8
    //   353: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   356: pop
    //   357: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   360: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   363: aload #9
    //   365: iload #7
    //   367: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   370: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   373: pop
    //   374: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   377: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   380: aload #9
    //   382: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   385: pop
    //   386: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   389: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   392: aload #9
    //   394: aload #4
    //   396: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   399: pop
    //   400: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   403: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   406: aload #6
    //   408: astore #4
    //   410: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   413: aload #4
    //   415: astore #4
    //   417: checkcast androidx/compose/foundation/layout/ColumnScope
    //   420: pop
    //   421: ldc 'No offline pages'
    //   423: aconst_null
    //   424: lconst_0
    //   425: aconst_null
    //   426: lconst_0
    //   427: aconst_null
    //   428: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   431: pop
    //   432: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   435: aconst_null
    //   436: lconst_0
    //   437: aconst_null
    //   438: aconst_null
    //   439: lconst_0
    //   440: iconst_0
    //   441: iconst_0
    //   442: iconst_0
    //   443: iconst_0
    //   444: aconst_null
    //   445: aconst_null
    //   446: aload #4
    //   448: ldc 1572870
    //   450: iconst_0
    //   451: ldc 262078
    //   453: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   456: ldc 'Use Page tools → Save complete page offline.'
    //   458: aconst_null
    //   459: lconst_0
    //   460: aconst_null
    //   461: lconst_0
    //   462: aconst_null
    //   463: aconst_null
    //   464: aconst_null
    //   465: lconst_0
    //   466: aconst_null
    //   467: aconst_null
    //   468: lconst_0
    //   469: iconst_0
    //   470: iconst_0
    //   471: iconst_0
    //   472: iconst_0
    //   473: aconst_null
    //   474: aconst_null
    //   475: aload #4
    //   477: bipush #6
    //   479: iconst_0
    //   480: ldc 262142
    //   482: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   485: aload #6
    //   487: invokeinterface endNode : ()V
    //   492: aload_2
    //   493: invokeinterface endReplaceGroup : ()V
    //   498: aload_2
    //   499: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   504: dup
    //   505: ifnull -> 522
    //   508: aload_0
    //   509: aload_1
    //   510: iload_3
    //   511: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   516: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   521: return
    //   522: pop
    //   523: return
    //   524: aload_2
    //   525: ldc 72995440
    //   527: invokeinterface startReplaceGroup : (I)V
    //   532: aload_2
    //   533: invokeinterface endReplaceGroup : ()V
    //   538: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   541: checkcast androidx/compose/ui/Modifier
    //   544: fconst_0
    //   545: iconst_1
    //   546: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   549: aconst_null
    //   550: aconst_null
    //   551: iconst_0
    //   552: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   555: pop
    //   556: ldc 4.0
    //   558: invokestatic constructor-impl : (F)F
    //   561: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   564: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   567: aconst_null
    //   568: aconst_null
    //   569: iconst_0
    //   570: aconst_null
    //   571: aload_2
    //   572: astore #5
    //   574: iload #4
    //   576: bipush #14
    //   578: iand
    //   579: iconst_4
    //   580: if_icmpeq -> 601
    //   583: iload #4
    //   585: bipush #8
    //   587: iand
    //   588: ifeq -> 605
    //   591: aload_2
    //   592: aload_0
    //   593: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   598: ifeq -> 605
    //   601: iconst_1
    //   602: goto -> 606
    //   605: iconst_0
    //   606: iload #4
    //   608: bipush #112
    //   610: iand
    //   611: bipush #32
    //   613: if_icmpeq -> 634
    //   616: iload #4
    //   618: bipush #64
    //   620: iand
    //   621: ifeq -> 638
    //   624: aload_2
    //   625: aload_1
    //   626: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   631: ifeq -> 638
    //   634: iconst_1
    //   635: goto -> 639
    //   638: iconst_0
    //   639: ior
    //   640: istore #6
    //   642: aload #5
    //   644: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   649: astore #4
    //   651: iload #6
    //   653: ifne -> 668
    //   656: aload #4
    //   658: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   661: pop
    //   662: invokestatic getEmpty : ()Ljava/lang/Object;
    //   665: if_acmpne -> 717
    //   668: pop
    //   669: pop
    //   670: pop
    //   671: pop
    //   672: astore #6
    //   674: pop
    //   675: pop
    //   676: pop
    //   677: astore #4
    //   679: aload_0
    //   680: aload_1
    //   681: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   686: astore #7
    //   688: aload #4
    //   690: aconst_null
    //   691: aconst_null
    //   692: iconst_0
    //   693: aload #6
    //   695: aconst_null
    //   696: aconst_null
    //   697: iconst_0
    //   698: aconst_null
    //   699: aload #7
    //   701: astore #4
    //   703: aload #5
    //   705: aload #4
    //   707: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   712: aload #4
    //   714: goto -> 719
    //   717: aload #4
    //   719: checkcast kotlin/jvm/functions/Function1
    //   722: dup
    //   723: astore #4
    //   725: aload_2
    //   726: sipush #24582
    //   729: sipush #494
    //   732: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   735: goto -> 744
    //   738: aload_2
    //   739: invokeinterface skipToGroupEnd : ()V
    //   744: aload_2
    //   745: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   750: dup
    //   751: ifnull -> 768
    //   754: aload_0
    //   755: aload_1
    //   756: iload_3
    //   757: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   762: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   767: return
    //   768: pop
    //   769: return
  }
  
  private static final Unit DesktopOfflinePagesPanel$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopOfflinePagesPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Object DesktopOfflinePagesPanel$lambda$2$0$0(DesktopOfflinePage paramDesktopOfflinePage) {
    Intrinsics.checkNotNullParameter(paramDesktopOfflinePage, "it");
    return paramDesktopOfflinePage.getId();
  }
  
  private static final Unit DesktopOfflinePagesPanel$lambda$2$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getOfflinePages();
    Function1 function1 = DesktopOfflinePagesPanelKt::DesktopOfflinePagesPanel$lambda$2$0$0;
    DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$1 desktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$1 = DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$2(function1, list) : null, new DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$3(desktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$lambda$2$0$$inlined$items$default$4(list, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopOfflinePagesPanel$lambda$3(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopOfflinePagesPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$3$1$2$1$2$1$1 implements Function0<Unit> {
    DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$3$1$2$1$2$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopOfflinePage param1DesktopOfflinePage) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$3$1$2$1$2$2$1 implements Function0<Unit> {
    DesktopOfflinePagesPanelKt$DesktopOfflinePagesPanel$3$1$2$1$2$2$1(DesktopBrowserController param1DesktopBrowserController, DesktopOfflinePage param1DesktopOfflinePage) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopOfflinePagesPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */