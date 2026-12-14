package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopWebApp;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000 \n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\003\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006¨\006\013"}, d2 = {"DesktopWebAppsPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AI Browser:desktop-app"})
public final class DesktopWebAppsPanelKt {
  public static final void DesktopWebAppsPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -589430606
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
    //   139: ifeq -> 746
    //   142: aload_0
    //   143: invokevirtual getWebApps : ()Ljava/util/List;
    //   146: invokeinterface isEmpty : ()Z
    //   151: ifeq -> 524
    //   154: aload_2
    //   155: ldc -1900743686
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
    //   187: ldc 10.0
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
    //   421: ldc 'No installed web apps'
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
    //   456: ldc 'Open an installable HTTPS site, then choose Install web app in Page tools.'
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
    //   525: ldc -1900445776
    //   527: invokeinterface startReplaceGroup : (I)V
    //   532: aload_2
    //   533: invokeinterface endReplaceGroup : ()V
    //   538: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   541: checkcast androidx/compose/ui/Modifier
    //   544: fconst_0
    //   545: iconst_1
    //   546: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   549: ldc 12.0
    //   551: invokestatic constructor-impl : (F)F
    //   554: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   557: aconst_null
    //   558: aconst_null
    //   559: iconst_0
    //   560: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   563: pop
    //   564: ldc 8.0
    //   566: invokestatic constructor-impl : (F)F
    //   569: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   572: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   575: aconst_null
    //   576: aconst_null
    //   577: iconst_0
    //   578: aconst_null
    //   579: aload_2
    //   580: astore #5
    //   582: iload #4
    //   584: bipush #14
    //   586: iand
    //   587: iconst_4
    //   588: if_icmpeq -> 609
    //   591: iload #4
    //   593: bipush #8
    //   595: iand
    //   596: ifeq -> 613
    //   599: aload_2
    //   600: aload_0
    //   601: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   606: ifeq -> 613
    //   609: iconst_1
    //   610: goto -> 614
    //   613: iconst_0
    //   614: iload #4
    //   616: bipush #112
    //   618: iand
    //   619: bipush #32
    //   621: if_icmpeq -> 642
    //   624: iload #4
    //   626: bipush #64
    //   628: iand
    //   629: ifeq -> 646
    //   632: aload_2
    //   633: aload_1
    //   634: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   639: ifeq -> 646
    //   642: iconst_1
    //   643: goto -> 647
    //   646: iconst_0
    //   647: ior
    //   648: istore #6
    //   650: aload #5
    //   652: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   657: astore #4
    //   659: iload #6
    //   661: ifne -> 676
    //   664: aload #4
    //   666: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   669: pop
    //   670: invokestatic getEmpty : ()Ljava/lang/Object;
    //   673: if_acmpne -> 725
    //   676: pop
    //   677: pop
    //   678: pop
    //   679: pop
    //   680: astore #6
    //   682: pop
    //   683: pop
    //   684: pop
    //   685: astore #4
    //   687: aload_0
    //   688: aload_1
    //   689: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   694: astore #7
    //   696: aload #4
    //   698: aconst_null
    //   699: aconst_null
    //   700: iconst_0
    //   701: aload #6
    //   703: aconst_null
    //   704: aconst_null
    //   705: iconst_0
    //   706: aconst_null
    //   707: aload #7
    //   709: astore #4
    //   711: aload #5
    //   713: aload #4
    //   715: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   720: aload #4
    //   722: goto -> 727
    //   725: aload #4
    //   727: checkcast kotlin/jvm/functions/Function1
    //   730: dup
    //   731: astore #4
    //   733: aload_2
    //   734: sipush #24582
    //   737: sipush #494
    //   740: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   743: goto -> 752
    //   746: aload_2
    //   747: invokeinterface skipToGroupEnd : ()V
    //   752: aload_2
    //   753: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   758: dup
    //   759: ifnull -> 776
    //   762: aload_0
    //   763: aload_1
    //   764: iload_3
    //   765: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   770: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   775: return
    //   776: pop
    //   777: return
  }
  
  private static final Unit DesktopWebAppsPanel$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopWebAppsPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Object DesktopWebAppsPanel$lambda$2$0$0(DesktopWebApp paramDesktopWebApp) {
    Intrinsics.checkNotNullParameter(paramDesktopWebApp, "it");
    return paramDesktopWebApp.getId();
  }
  
  private static final Unit DesktopWebAppsPanel$lambda$2$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getWebApps();
    Function1 function1 = DesktopWebAppsPanelKt::DesktopWebAppsPanel$lambda$2$0$0;
    DesktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$1 desktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$1 = DesktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$2(function1, list) : null, new DesktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$3(desktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopWebAppsPanelKt$DesktopWebAppsPanel$lambda$2$0$$inlined$items$default$4(list, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopWebAppsPanel$lambda$3(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopWebAppsPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopWebAppsPanelKt$DesktopWebAppsPanel$3$1$2$1 implements Function2<Composer, Integer, Unit> {
    DesktopWebAppsPanelKt$DesktopWebAppsPanel$3$1$2$1(DesktopWebApp param1DesktopWebApp, DesktopBrowserController param1DesktopBrowserController) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopWebAppsPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */