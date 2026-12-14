package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000<\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020 \n\002\030\002\n\002\b\004\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\0329\020\013\032\0020\0012\006\020\f\032\0020\r2\006\020\016\032\0020\r2\b\b\002\020\017\032\0020\020H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\021\"\032\020\022\032\b\022\004\022\0020\0240\023X\004¢\006\b\n\000\032\004\b\025\020\026¨\006\027²\006\n\020\030\032\0020\rX\002"}, d2 = {"DesktopHomeScreen", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "HomeStatusCard", "title", "", "detail", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DESKTOP_QUICK_SITES", "", "Lcom/aibrowser/desktop/QuickSite;", "getDESKTOP_QUICK_SITES", "()Ljava/util/List;", "AI Browser:desktop-app", "query"})
public final class DesktopHomeScreenKt {
  private static final List<QuickSite> DESKTOP_QUICK_SITES;
  
  public static final void DesktopHomeScreen(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc 8526226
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
    //   139: ifeq -> 2603
    //   142: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   145: checkcast androidx/compose/runtime/CompositionLocal
    //   148: astore #5
    //   150: aload_2
    //   151: dup
    //   152: astore #6
    //   154: aload #5
    //   156: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   161: dup
    //   162: astore #5
    //   164: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   167: if_acmpeq -> 237
    //   170: aload_2
    //   171: ldc 601883366
    //   173: invokeinterface startReplaceGroup : (I)V
    //   178: aload_0
    //   179: aload_1
    //   180: aload_2
    //   181: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   184: bipush #14
    //   186: iload #4
    //   188: iand
    //   189: ior
    //   190: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   193: iconst_3
    //   194: ishl
    //   195: ior
    //   196: bipush #112
    //   198: iload #4
    //   200: iand
    //   201: ior
    //   202: invokestatic DesktopEditionHomeScreen : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   205: aload_2
    //   206: invokeinterface endReplaceGroup : ()V
    //   211: aload_2
    //   212: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   217: dup
    //   218: ifnull -> 235
    //   221: aload_0
    //   222: aload_1
    //   223: iload_3
    //   224: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   229: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   234: return
    //   235: pop
    //   236: return
    //   237: aload_2
    //   238: ldc 601954480
    //   240: invokeinterface startReplaceGroup : (I)V
    //   245: aload_2
    //   246: invokeinterface endReplaceGroup : ()V
    //   251: aload_2
    //   252: dup
    //   253: astore #7
    //   255: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   260: dup
    //   261: astore #8
    //   263: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   266: pop
    //   267: invokestatic getEmpty : ()Ljava/lang/Object;
    //   270: if_acmpne -> 297
    //   273: ldc ''
    //   275: aconst_null
    //   276: iconst_2
    //   277: aconst_null
    //   278: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   281: astore #5
    //   283: aload #7
    //   285: aload #5
    //   287: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   292: aload #5
    //   294: goto -> 299
    //   297: aload #8
    //   299: checkcast androidx/compose/runtime/MutableState
    //   302: dup
    //   303: astore #6
    //   305: astore #5
    //   307: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   310: pop
    //   311: aload_2
    //   312: bipush #6
    //   314: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   317: astore #6
    //   319: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   322: checkcast androidx/compose/ui/Modifier
    //   325: fconst_0
    //   326: iconst_1
    //   327: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   330: getstatic androidx/compose/ui/graphics/Brush.Companion : Landroidx/compose/ui/graphics/Brush$Companion;
    //   333: iconst_3
    //   334: anewarray androidx/compose/ui/graphics/Color
    //   337: dup
    //   338: astore #7
    //   340: iconst_0
    //   341: aload #6
    //   343: invokevirtual getSurface-0d7_KjU : ()J
    //   346: invokestatic box-impl : (J)Landroidx/compose/ui/graphics/Color;
    //   349: aastore
    //   350: aload #7
    //   352: iconst_1
    //   353: aload #6
    //   355: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   358: ldc 0.34
    //   360: fconst_0
    //   361: fconst_0
    //   362: fconst_0
    //   363: bipush #14
    //   365: invokestatic copy-wmQWz5c$default$65b62ebc : (JFFFFI)J
    //   368: invokestatic box-impl : (J)Landroidx/compose/ui/graphics/Color;
    //   371: aastore
    //   372: aload #7
    //   374: iconst_2
    //   375: aload #6
    //   377: invokevirtual getSurface-0d7_KjU : ()J
    //   380: invokestatic box-impl : (J)Landroidx/compose/ui/graphics/Color;
    //   383: aastore
    //   384: aload #7
    //   386: invokestatic listOf : ([Ljava/lang/Object;)Ljava/util/List;
    //   389: fconst_0
    //   390: fconst_0
    //   391: iconst_0
    //   392: bipush #14
    //   394: invokestatic verticalGradient-8A-3gB4$default$14150b24 : (Landroidx/compose/ui/graphics/Brush$Companion;Ljava/util/List;FFII)Landroidx/compose/ui/graphics/Brush;
    //   397: aconst_null
    //   398: fconst_0
    //   399: bipush #6
    //   401: invokestatic background$default$2582c6a7 : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;FI)Landroidx/compose/ui/Modifier;
    //   404: iconst_0
    //   405: aload_2
    //   406: iconst_0
    //   407: iconst_1
    //   408: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   411: iconst_0
    //   412: aconst_null
    //   413: iconst_0
    //   414: bipush #14
    //   416: invokestatic verticalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   419: ldc 28.0
    //   421: invokestatic constructor-impl : (F)F
    //   424: ldc 42.0
    //   426: invokestatic constructor-impl : (F)F
    //   429: invokestatic padding-VpY3zN4 : (Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;
    //   432: astore #7
    //   434: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   437: pop
    //   438: invokestatic getTopCenter : ()Landroidx/compose/ui/Alignment;
    //   441: astore #6
    //   443: aload_2
    //   444: astore #8
    //   446: aload #6
    //   448: iconst_0
    //   449: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   452: astore #6
    //   454: aload #7
    //   456: astore #7
    //   458: aload #6
    //   460: astore #6
    //   462: aload #8
    //   464: dup
    //   465: astore #8
    //   467: iconst_0
    //   468: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   471: invokestatic hashCode : (J)I
    //   474: istore #9
    //   476: aload #8
    //   478: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   483: astore #10
    //   485: aload #8
    //   487: aload #7
    //   489: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   492: astore #7
    //   494: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   497: pop
    //   498: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   501: astore #11
    //   503: aload #8
    //   505: dup
    //   506: astore #8
    //   508: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   513: instanceof androidx/compose/runtime/Applier
    //   516: ifne -> 522
    //   519: invokestatic invalidApplier : ()V
    //   522: aload #8
    //   524: invokeinterface startReusableNode : ()V
    //   529: aload #8
    //   531: invokeinterface getInserting : ()Z
    //   536: ifeq -> 551
    //   539: aload #8
    //   541: aload #11
    //   543: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   548: goto -> 558
    //   551: aload #8
    //   553: invokeinterface useNode : ()V
    //   558: aload #8
    //   560: dup
    //   561: astore #72
    //   563: dup
    //   564: astore #11
    //   566: aload #6
    //   568: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   571: pop
    //   572: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   575: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   578: aload #11
    //   580: aload #10
    //   582: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   585: pop
    //   586: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   589: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   592: aload #11
    //   594: iload #9
    //   596: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   599: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   602: pop
    //   603: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   606: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   609: aload #11
    //   611: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   614: pop
    //   615: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   618: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   621: aload #11
    //   623: aload #7
    //   625: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   628: pop
    //   629: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   632: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   635: aload #8
    //   637: astore #6
    //   639: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   642: aload #6
    //   644: astore #6
    //   646: checkcast androidx/compose/foundation/layout/BoxScope
    //   649: pop
    //   650: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   653: checkcast androidx/compose/ui/Modifier
    //   656: fconst_0
    //   657: ldc 860.0
    //   659: invokestatic constructor-impl : (F)F
    //   662: iconst_1
    //   663: invokestatic widthIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   666: fconst_0
    //   667: iconst_1
    //   668: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   671: astore #10
    //   673: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   676: pop
    //   677: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   680: astore #7
    //   682: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   685: pop
    //   686: ldc 20.0
    //   688: invokestatic constructor-impl : (F)F
    //   691: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   694: astore #9
    //   696: aload #10
    //   698: astore #10
    //   700: aload #9
    //   702: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   705: astore #9
    //   707: aload #7
    //   709: astore #7
    //   711: aload #6
    //   713: astore #6
    //   715: aload #9
    //   717: aload #7
    //   719: aload #6
    //   721: bipush #54
    //   723: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   726: astore #7
    //   728: aload #10
    //   730: astore #9
    //   732: aload #7
    //   734: astore #7
    //   736: aload #6
    //   738: dup
    //   739: astore #6
    //   741: iconst_0
    //   742: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   745: invokestatic hashCode : (J)I
    //   748: istore #10
    //   750: aload #6
    //   752: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   757: astore #11
    //   759: aload #6
    //   761: aload #9
    //   763: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   766: astore #9
    //   768: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   771: pop
    //   772: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   775: astore #12
    //   777: aload #6
    //   779: dup
    //   780: astore #6
    //   782: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   787: instanceof androidx/compose/runtime/Applier
    //   790: ifne -> 796
    //   793: invokestatic invalidApplier : ()V
    //   796: aload #6
    //   798: invokeinterface startReusableNode : ()V
    //   803: aload #6
    //   805: invokeinterface getInserting : ()Z
    //   810: ifeq -> 825
    //   813: aload #6
    //   815: aload #12
    //   817: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   822: goto -> 832
    //   825: aload #6
    //   827: invokeinterface useNode : ()V
    //   832: aload #6
    //   834: dup
    //   835: astore #72
    //   837: dup
    //   838: astore #12
    //   840: aload #7
    //   842: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   845: pop
    //   846: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   849: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   852: aload #12
    //   854: aload #11
    //   856: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   859: pop
    //   860: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   863: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   866: aload #12
    //   868: iload #10
    //   870: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   873: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   876: pop
    //   877: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   880: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   883: aload #12
    //   885: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   888: pop
    //   889: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   892: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   895: aload #12
    //   897: aload #9
    //   899: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   902: pop
    //   903: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   906: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   909: aload #6
    //   911: astore #7
    //   913: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   916: aload #7
    //   918: astore #7
    //   920: checkcast androidx/compose/foundation/layout/ColumnScope
    //   923: pop
    //   924: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   927: pop
    //   928: aload #7
    //   930: bipush #6
    //   932: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   935: invokevirtual getDisplaySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   938: astore #9
    //   940: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   943: pop
    //   944: invokestatic access$getBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   947: astore #10
    //   949: ldc 'AI Browser'
    //   951: aconst_null
    //   952: lconst_0
    //   953: aconst_null
    //   954: lconst_0
    //   955: aconst_null
    //   956: aload #10
    //   958: aconst_null
    //   959: lconst_0
    //   960: aconst_null
    //   961: aconst_null
    //   962: lconst_0
    //   963: iconst_0
    //   964: iconst_0
    //   965: iconst_0
    //   966: iconst_0
    //   967: aconst_null
    //   968: aload #9
    //   970: aload #7
    //   972: ldc 1572870
    //   974: iconst_0
    //   975: ldc 131006
    //   977: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   980: aload_0
    //   981: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   984: dup
    //   985: ifnull -> 1003
    //   988: invokevirtual getPrivate : ()Z
    //   991: iconst_1
    //   992: if_icmpne -> 999
    //   995: iconst_1
    //   996: goto -> 1005
    //   999: iconst_0
    //   1000: goto -> 1005
    //   1003: pop
    //   1004: iconst_0
    //   1005: ifeq -> 1013
    //   1008: ldc 'Private window · activity from this tab is not saved'
    //   1010: goto -> 1015
    //   1013: ldc 'Private by design · powered by your selected search provider'
    //   1015: astore #9
    //   1017: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1020: pop
    //   1021: aload #7
    //   1023: bipush #6
    //   1025: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1028: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   1031: astore #10
    //   1033: getstatic androidx/compose/ui/text/style/TextAlign.Companion : Landroidx/compose/ui/text/style/TextAlign$Companion;
    //   1036: pop
    //   1037: invokestatic access$getCenter$cp : ()I
    //   1040: istore #11
    //   1042: aload #9
    //   1044: aconst_null
    //   1045: lconst_0
    //   1046: aconst_null
    //   1047: lconst_0
    //   1048: aconst_null
    //   1049: aconst_null
    //   1050: aconst_null
    //   1051: lconst_0
    //   1052: aconst_null
    //   1053: iload #11
    //   1055: invokestatic box-impl : (I)Landroidx/compose/ui/text/style/TextAlign;
    //   1058: lconst_0
    //   1059: iconst_0
    //   1060: iconst_0
    //   1061: iconst_0
    //   1062: iconst_0
    //   1063: aconst_null
    //   1064: aload #10
    //   1066: aload #7
    //   1068: iconst_0
    //   1069: iconst_0
    //   1070: ldc 130046
    //   1072: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1075: ldc 24.0
    //   1077: invokestatic constructor-impl : (F)F
    //   1080: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   1083: astore #9
    //   1085: ldc 4.0
    //   1087: invokestatic constructor-impl : (F)F
    //   1090: fstore #10
    //   1092: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1095: checkcast androidx/compose/ui/Modifier
    //   1098: fconst_0
    //   1099: iconst_1
    //   1100: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1103: aload #9
    //   1105: checkcast androidx/compose/ui/graphics/Shape
    //   1108: lconst_0
    //   1109: lconst_0
    //   1110: fload #10
    //   1112: fconst_0
    //   1113: aconst_null
    //   1114: ldc -1796598231
    //   1116: iconst_1
    //   1117: aload_1
    //   1118: aload #5
    //   1120: aload_0
    //   1121: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function2;
    //   1126: aload #7
    //   1128: bipush #54
    //   1130: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1133: checkcast kotlin/jvm/functions/Function2
    //   1136: aload #7
    //   1138: ldc 12607494
    //   1140: bipush #108
    //   1142: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1145: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1148: pop
    //   1149: aload #7
    //   1151: bipush #6
    //   1153: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1156: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   1159: astore #9
    //   1161: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   1164: pop
    //   1165: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   1168: astore #10
    //   1170: ldc 'Quick sites'
    //   1172: aconst_null
    //   1173: lconst_0
    //   1174: aconst_null
    //   1175: lconst_0
    //   1176: aconst_null
    //   1177: aload #10
    //   1179: aconst_null
    //   1180: lconst_0
    //   1181: aconst_null
    //   1182: aconst_null
    //   1183: lconst_0
    //   1184: iconst_0
    //   1185: iconst_0
    //   1186: iconst_0
    //   1187: iconst_0
    //   1188: aconst_null
    //   1189: aload #9
    //   1191: aload #7
    //   1193: ldc 1572870
    //   1195: iconst_0
    //   1196: ldc 131006
    //   1198: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1201: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1204: checkcast androidx/compose/ui/Modifier
    //   1207: fconst_0
    //   1208: iconst_1
    //   1209: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1212: astore #9
    //   1214: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1217: pop
    //   1218: ldc 10.0
    //   1220: invokestatic constructor-impl : (F)F
    //   1223: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1226: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   1229: astore #10
    //   1231: aload #7
    //   1233: astore #5
    //   1235: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   1238: pop
    //   1239: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   1242: astore #11
    //   1244: aload #10
    //   1246: aload #11
    //   1248: aload #5
    //   1250: bipush #6
    //   1252: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1255: astore #10
    //   1257: aload #9
    //   1259: astore #9
    //   1261: aload #10
    //   1263: astore #10
    //   1265: aload #5
    //   1267: dup
    //   1268: astore #5
    //   1270: iconst_0
    //   1271: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1274: invokestatic hashCode : (J)I
    //   1277: istore #11
    //   1279: aload #5
    //   1281: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1286: astore #12
    //   1288: aload #5
    //   1290: aload #9
    //   1292: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1295: astore #9
    //   1297: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1300: pop
    //   1301: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1304: astore #13
    //   1306: aload #5
    //   1308: dup
    //   1309: astore #5
    //   1311: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1316: instanceof androidx/compose/runtime/Applier
    //   1319: ifne -> 1325
    //   1322: invokestatic invalidApplier : ()V
    //   1325: aload #5
    //   1327: invokeinterface startReusableNode : ()V
    //   1332: aload #5
    //   1334: invokeinterface getInserting : ()Z
    //   1339: ifeq -> 1354
    //   1342: aload #5
    //   1344: aload #13
    //   1346: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1351: goto -> 1361
    //   1354: aload #5
    //   1356: invokeinterface useNode : ()V
    //   1361: aload #5
    //   1363: dup
    //   1364: astore #72
    //   1366: dup
    //   1367: astore #13
    //   1369: aload #10
    //   1371: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1374: pop
    //   1375: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1378: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1381: aload #13
    //   1383: aload #12
    //   1385: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1388: pop
    //   1389: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1392: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1395: aload #13
    //   1397: iload #11
    //   1399: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1402: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1405: pop
    //   1406: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1409: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1412: aload #13
    //   1414: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1417: pop
    //   1418: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1421: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1424: aload #13
    //   1426: aload #9
    //   1428: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1431: pop
    //   1432: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1435: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1438: aload #5
    //   1440: astore #9
    //   1442: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1445: aload #9
    //   1447: astore #9
    //   1449: checkcast androidx/compose/foundation/layout/RowScope
    //   1452: astore #10
    //   1454: aload #9
    //   1456: ldc -357987309
    //   1458: invokeinterface startReplaceGroup : (I)V
    //   1463: getstatic com/aibrowser/desktop/DesktopHomeScreenKt.DESKTOP_QUICK_SITES : Ljava/util/List;
    //   1466: checkcast java/lang/Iterable
    //   1469: dup
    //   1470: astore #11
    //   1472: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1477: astore #11
    //   1479: aload #11
    //   1481: invokeinterface hasNext : ()Z
    //   1486: ifeq -> 1701
    //   1489: aload #11
    //   1491: invokeinterface next : ()Ljava/lang/Object;
    //   1496: dup
    //   1497: astore #12
    //   1499: checkcast com/aibrowser/desktop/QuickSite
    //   1502: astore #64
    //   1504: aload #10
    //   1506: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1509: checkcast androidx/compose/ui/Modifier
    //   1512: fconst_1
    //   1513: iconst_0
    //   1514: iconst_2
    //   1515: aconst_null
    //   1516: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1519: iconst_0
    //   1520: aconst_null
    //   1521: aconst_null
    //   1522: aconst_null
    //   1523: aload #9
    //   1525: astore #65
    //   1527: iload #4
    //   1529: bipush #112
    //   1531: iand
    //   1532: bipush #32
    //   1534: if_icmpeq -> 1555
    //   1537: iload #4
    //   1539: bipush #64
    //   1541: iand
    //   1542: ifeq -> 1559
    //   1545: aload_2
    //   1546: aload_1
    //   1547: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1552: ifeq -> 1559
    //   1555: iconst_1
    //   1556: goto -> 1560
    //   1559: iconst_0
    //   1560: aload_2
    //   1561: aload #64
    //   1563: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1568: ior
    //   1569: istore #66
    //   1571: aload #65
    //   1573: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1578: astore #67
    //   1580: iload #66
    //   1582: ifne -> 1597
    //   1585: aload #67
    //   1587: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1590: pop
    //   1591: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1594: if_acmpne -> 1637
    //   1597: pop
    //   1598: pop
    //   1599: pop
    //   1600: pop
    //   1601: astore #68
    //   1603: aload_1
    //   1604: aload #64
    //   1606: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/QuickSite;)Lkotlin/jvm/functions/Function0;
    //   1611: astore #69
    //   1613: aload #68
    //   1615: iconst_0
    //   1616: aconst_null
    //   1617: aconst_null
    //   1618: aconst_null
    //   1619: aload #69
    //   1621: astore #70
    //   1623: aload #65
    //   1625: aload #70
    //   1627: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1632: aload #70
    //   1634: goto -> 1639
    //   1637: aload #67
    //   1639: checkcast kotlin/jvm/functions/Function0
    //   1642: dup
    //   1643: astore #71
    //   1645: bipush #15
    //   1647: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   1650: ldc 18.0
    //   1652: invokestatic constructor-impl : (F)F
    //   1655: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   1658: checkcast androidx/compose/ui/graphics/Shape
    //   1661: lconst_0
    //   1662: lconst_0
    //   1663: fconst_2
    //   1664: invokestatic constructor-impl : (F)F
    //   1667: fconst_0
    //   1668: aconst_null
    //   1669: ldc -386822582
    //   1671: iconst_1
    //   1672: aload #64
    //   1674: <illegal opcode> invoke : (Lcom/aibrowser/desktop/QuickSite;)Lkotlin/jvm/functions/Function2;
    //   1679: aload #9
    //   1681: bipush #54
    //   1683: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1686: checkcast kotlin/jvm/functions/Function2
    //   1689: aload #9
    //   1691: ldc 12607488
    //   1693: bipush #108
    //   1695: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1698: goto -> 1479
    //   1701: aload #9
    //   1703: invokeinterface endReplaceGroup : ()V
    //   1708: aload #5
    //   1710: invokeinterface endNode : ()V
    //   1715: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1718: checkcast androidx/compose/ui/Modifier
    //   1721: fconst_0
    //   1722: iconst_1
    //   1723: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1726: astore #9
    //   1728: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1731: pop
    //   1732: ldc 12.0
    //   1734: invokestatic constructor-impl : (F)F
    //   1737: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1740: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   1743: astore #10
    //   1745: aload #7
    //   1747: astore #5
    //   1749: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   1752: pop
    //   1753: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   1756: astore #11
    //   1758: aload #10
    //   1760: aload #11
    //   1762: aload #5
    //   1764: bipush #6
    //   1766: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1769: astore #10
    //   1771: aload #9
    //   1773: astore #9
    //   1775: aload #10
    //   1777: astore #10
    //   1779: aload #5
    //   1781: dup
    //   1782: astore #5
    //   1784: iconst_0
    //   1785: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1788: invokestatic hashCode : (J)I
    //   1791: istore #11
    //   1793: aload #5
    //   1795: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1800: astore #12
    //   1802: aload #5
    //   1804: aload #9
    //   1806: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1809: astore #9
    //   1811: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1814: pop
    //   1815: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1818: astore #13
    //   1820: aload #5
    //   1822: dup
    //   1823: astore #5
    //   1825: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1830: instanceof androidx/compose/runtime/Applier
    //   1833: ifne -> 1839
    //   1836: invokestatic invalidApplier : ()V
    //   1839: aload #5
    //   1841: invokeinterface startReusableNode : ()V
    //   1846: aload #5
    //   1848: invokeinterface getInserting : ()Z
    //   1853: ifeq -> 1868
    //   1856: aload #5
    //   1858: aload #13
    //   1860: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1865: goto -> 1875
    //   1868: aload #5
    //   1870: invokeinterface useNode : ()V
    //   1875: aload #5
    //   1877: dup
    //   1878: astore #72
    //   1880: dup
    //   1881: astore #13
    //   1883: aload #10
    //   1885: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1888: pop
    //   1889: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1892: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1895: aload #13
    //   1897: aload #12
    //   1899: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1902: pop
    //   1903: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1906: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1909: aload #13
    //   1911: iload #11
    //   1913: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1916: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1919: pop
    //   1920: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1923: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1926: aload #13
    //   1928: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1931: pop
    //   1932: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1935: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1938: aload #13
    //   1940: aload #9
    //   1942: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1945: pop
    //   1946: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1949: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1952: aload #5
    //   1954: astore #9
    //   1956: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1959: aload #9
    //   1961: astore #9
    //   1963: checkcast androidx/compose/foundation/layout/RowScope
    //   1966: astore #10
    //   1968: ldc 'Privacy protection'
    //   1970: aload_0
    //   1971: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   1974: invokevirtual getBlockTrackers : ()Z
    //   1977: ifeq -> 1985
    //   1980: ldc 'Tracker blocking is on'
    //   1982: goto -> 1987
    //   1985: ldc 'Tracker blocking is off'
    //   1987: aload #10
    //   1989: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1992: checkcast androidx/compose/ui/Modifier
    //   1995: fconst_1
    //   1996: iconst_0
    //   1997: iconst_2
    //   1998: aconst_null
    //   1999: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   2002: aload #9
    //   2004: bipush #6
    //   2006: iconst_0
    //   2007: invokestatic HomeStatusCard : (Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    //   2010: ldc 'Offline AI'
    //   2012: ldc 'Qwen3 0.6B runs locally; page sharing is explicit'
    //   2014: aload #10
    //   2016: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   2019: checkcast androidx/compose/ui/Modifier
    //   2022: fconst_1
    //   2023: iconst_0
    //   2024: iconst_2
    //   2025: aconst_null
    //   2026: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   2029: aload #9
    //   2031: bipush #54
    //   2033: iconst_0
    //   2034: invokestatic HomeStatusCard : (Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    //   2037: ldc 'Session'
    //   2039: aload_0
    //   2040: invokevirtual getTabs : ()Ljava/util/List;
    //   2043: invokeinterface size : ()I
    //   2048: aload_0
    //   2049: invokevirtual getBookmarks : ()Ljava/util/List;
    //   2052: invokeinterface size : ()I
    //   2057: <illegal opcode> makeConcatWithConstants : (II)Ljava/lang/String;
    //   2062: aload #10
    //   2064: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   2067: checkcast androidx/compose/ui/Modifier
    //   2070: fconst_1
    //   2071: iconst_0
    //   2072: iconst_2
    //   2073: aconst_null
    //   2074: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   2077: aload #9
    //   2079: bipush #6
    //   2081: iconst_0
    //   2082: invokestatic HomeStatusCard : (Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    //   2085: aload #5
    //   2087: invokeinterface endNode : ()V
    //   2092: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   2095: pop
    //   2096: ldc 10.0
    //   2098: invokestatic constructor-impl : (F)F
    //   2101: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   2104: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   2107: astore #10
    //   2109: aload #7
    //   2111: astore #5
    //   2113: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   2116: checkcast androidx/compose/ui/Modifier
    //   2119: astore #9
    //   2121: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   2124: pop
    //   2125: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   2128: astore #11
    //   2130: aload #10
    //   2132: aload #11
    //   2134: aload #5
    //   2136: bipush #6
    //   2138: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   2141: astore #10
    //   2143: aload #9
    //   2145: astore #9
    //   2147: aload #10
    //   2149: astore #10
    //   2151: aload #5
    //   2153: dup
    //   2154: astore #5
    //   2156: iconst_0
    //   2157: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   2160: invokestatic hashCode : (J)I
    //   2163: istore #11
    //   2165: aload #5
    //   2167: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   2172: astore #12
    //   2174: aload #5
    //   2176: aload #9
    //   2178: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   2181: astore #9
    //   2183: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2186: pop
    //   2187: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   2190: astore #13
    //   2192: aload #5
    //   2194: dup
    //   2195: astore #5
    //   2197: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   2202: instanceof androidx/compose/runtime/Applier
    //   2205: ifne -> 2211
    //   2208: invokestatic invalidApplier : ()V
    //   2211: aload #5
    //   2213: invokeinterface startReusableNode : ()V
    //   2218: aload #5
    //   2220: invokeinterface getInserting : ()Z
    //   2225: ifeq -> 2240
    //   2228: aload #5
    //   2230: aload #13
    //   2232: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   2237: goto -> 2247
    //   2240: aload #5
    //   2242: invokeinterface useNode : ()V
    //   2247: aload #5
    //   2249: dup
    //   2250: astore #72
    //   2252: dup
    //   2253: astore #13
    //   2255: aload #10
    //   2257: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2260: pop
    //   2261: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   2264: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2267: aload #13
    //   2269: aload #12
    //   2271: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2274: pop
    //   2275: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   2278: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2281: aload #13
    //   2283: iload #11
    //   2285: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   2288: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2291: pop
    //   2292: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   2295: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2298: aload #13
    //   2300: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2303: pop
    //   2304: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   2307: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   2310: aload #13
    //   2312: aload #9
    //   2314: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2317: pop
    //   2318: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   2321: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2324: aload #5
    //   2326: astore #9
    //   2328: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   2331: aload #9
    //   2333: astore #9
    //   2335: checkcast androidx/compose/foundation/layout/RowScope
    //   2338: pop
    //   2339: aload #9
    //   2341: astore #11
    //   2343: iload #4
    //   2345: bipush #112
    //   2347: iand
    //   2348: bipush #32
    //   2350: if_icmpeq -> 2371
    //   2353: iload #4
    //   2355: bipush #64
    //   2357: iand
    //   2358: ifeq -> 2375
    //   2361: aload_2
    //   2362: aload_1
    //   2363: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2368: ifeq -> 2375
    //   2371: iconst_1
    //   2372: goto -> 2376
    //   2375: iconst_0
    //   2376: istore #7
    //   2378: aload #11
    //   2380: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2385: astore #12
    //   2387: iload #7
    //   2389: ifne -> 2404
    //   2392: aload #12
    //   2394: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2397: pop
    //   2398: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2401: if_acmpne -> 2426
    //   2404: aload_1
    //   2405: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2410: astore #65
    //   2412: aload #11
    //   2414: aload #65
    //   2416: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2421: aload #65
    //   2423: goto -> 2428
    //   2426: aload #12
    //   2428: checkcast kotlin/jvm/functions/Function0
    //   2431: dup
    //   2432: astore #66
    //   2434: aconst_null
    //   2435: iconst_0
    //   2436: aconst_null
    //   2437: aconst_null
    //   2438: aconst_null
    //   2439: aconst_null
    //   2440: aconst_null
    //   2441: aconst_null
    //   2442: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt;
    //   2445: pop
    //   2446: invokestatic getLambda$-643531430$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2449: aload #9
    //   2451: ldc 805306368
    //   2453: sipush #510
    //   2456: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2459: aload #9
    //   2461: astore #11
    //   2463: iload #4
    //   2465: bipush #112
    //   2467: iand
    //   2468: bipush #32
    //   2470: if_icmpeq -> 2491
    //   2473: iload #4
    //   2475: bipush #64
    //   2477: iand
    //   2478: ifeq -> 2495
    //   2481: aload_2
    //   2482: aload_1
    //   2483: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2488: ifeq -> 2495
    //   2491: iconst_1
    //   2492: goto -> 2496
    //   2495: iconst_0
    //   2496: istore #7
    //   2498: aload #11
    //   2500: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2505: astore #12
    //   2507: iload #7
    //   2509: ifne -> 2524
    //   2512: aload #12
    //   2514: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2517: pop
    //   2518: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2521: if_acmpne -> 2546
    //   2524: aload_1
    //   2525: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2530: astore #65
    //   2532: aload #11
    //   2534: aload #65
    //   2536: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2541: aload #65
    //   2543: goto -> 2548
    //   2546: aload #12
    //   2548: checkcast kotlin/jvm/functions/Function0
    //   2551: dup
    //   2552: astore #66
    //   2554: aconst_null
    //   2555: iconst_0
    //   2556: aconst_null
    //   2557: aconst_null
    //   2558: aconst_null
    //   2559: aconst_null
    //   2560: aconst_null
    //   2561: aconst_null
    //   2562: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt;
    //   2565: pop
    //   2566: invokestatic getLambda$-796258340$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2569: aload #9
    //   2571: ldc 805306368
    //   2573: sipush #510
    //   2576: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2579: aload #5
    //   2581: invokeinterface endNode : ()V
    //   2586: aload #6
    //   2588: invokeinterface endNode : ()V
    //   2593: aload #8
    //   2595: invokeinterface endNode : ()V
    //   2600: goto -> 2609
    //   2603: aload_2
    //   2604: invokeinterface skipToGroupEnd : ()V
    //   2609: aload_2
    //   2610: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   2615: dup
    //   2616: ifnull -> 2633
    //   2619: aload_0
    //   2620: aload_1
    //   2621: iload_3
    //   2622: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   2627: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   2632: return
    //   2633: pop
    //   2634: return
  }
  
  private static final void HomeStatusCard(String paramString1, String paramString2, Modifier paramModifier, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_3
    //   1: ldc 1503262336
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #6
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 41
    //   21: iload #6
    //   23: aload_3
    //   24: aload_0
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #6
    //   41: iload #4
    //   43: bipush #48
    //   45: iand
    //   46: ifne -> 71
    //   49: iload #6
    //   51: aload_3
    //   52: aload_1
    //   53: invokeinterface changed : (Ljava/lang/Object;)Z
    //   58: ifeq -> 66
    //   61: bipush #32
    //   63: goto -> 68
    //   66: bipush #16
    //   68: ior
    //   69: istore #6
    //   71: iload #5
    //   73: iconst_4
    //   74: iand
    //   75: ifeq -> 86
    //   78: iload #6
    //   80: sipush #384
    //   83: goto -> 116
    //   86: iload #4
    //   88: sipush #384
    //   91: iand
    //   92: ifne -> 119
    //   95: iload #6
    //   97: aload_3
    //   98: aload_2
    //   99: invokeinterface changed : (Ljava/lang/Object;)Z
    //   104: ifeq -> 113
    //   107: sipush #256
    //   110: goto -> 116
    //   113: sipush #128
    //   116: ior
    //   117: istore #6
    //   119: aload_3
    //   120: iload #6
    //   122: sipush #147
    //   125: iand
    //   126: sipush #146
    //   129: if_icmpeq -> 136
    //   132: iconst_1
    //   133: goto -> 137
    //   136: iconst_0
    //   137: iload #6
    //   139: iconst_1
    //   140: iand
    //   141: invokeinterface shouldExecute : (ZI)Z
    //   146: ifeq -> 222
    //   149: iload #5
    //   151: iconst_4
    //   152: iand
    //   153: ifeq -> 163
    //   156: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   159: checkcast androidx/compose/ui/Modifier
    //   162: astore_2
    //   163: aload_2
    //   164: ldc 18.0
    //   166: invokestatic constructor-impl : (F)F
    //   169: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   172: checkcast androidx/compose/ui/graphics/Shape
    //   175: lconst_0
    //   176: lconst_0
    //   177: fconst_2
    //   178: invokestatic constructor-impl : (F)F
    //   181: fconst_0
    //   182: aconst_null
    //   183: ldc -1779221563
    //   185: iconst_1
    //   186: aload_0
    //   187: aload_1
    //   188: <illegal opcode> invoke : (Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   193: aload_3
    //   194: bipush #54
    //   196: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   199: checkcast kotlin/jvm/functions/Function2
    //   202: aload_3
    //   203: ldc 12607488
    //   205: bipush #14
    //   207: iload #6
    //   209: bipush #6
    //   211: ishr
    //   212: iand
    //   213: ior
    //   214: bipush #108
    //   216: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   219: goto -> 228
    //   222: aload_3
    //   223: invokeinterface skipToGroupEnd : ()V
    //   228: aload_3
    //   229: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   234: dup
    //   235: ifnull -> 256
    //   238: aload_0
    //   239: aload_1
    //   240: aload_2
    //   241: iload #4
    //   243: iload #5
    //   245: <illegal opcode> invoke : (Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;II)Lkotlin/jvm/functions/Function2;
    //   250: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   255: return
    //   256: pop
    //   257: return
  }
  
  public static final List<QuickSite> getDESKTOP_QUICK_SITES() {
    return DESKTOP_QUICK_SITES;
  }
  
  private static final String DesktopHomeScreen$lambda$2(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final Unit DesktopHomeScreen$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopHomeScreen(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$0$0$1$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$0$0$2(DesktopBrowserState paramDesktopBrowserState, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Search " + paramDesktopBrowserState.getSettings().getSearchProvider().getDisplayName() + " or enter an address", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$0$0$3$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.navigate(DesktopHomeScreen$lambda$2(paramMutableState));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState, DesktopBrowserState paramDesktopBrowserState, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: iload #4
    //   3: iconst_3
    //   4: iand
    //   5: iconst_2
    //   6: if_icmpeq -> 13
    //   9: iconst_1
    //   10: goto -> 14
    //   13: iconst_0
    //   14: iload #4
    //   16: iconst_1
    //   17: iand
    //   18: invokeinterface shouldExecute : (ZI)Z
    //   23: ifeq -> 639
    //   26: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   29: checkcast androidx/compose/ui/Modifier
    //   32: fconst_0
    //   33: iconst_1
    //   34: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   37: ldc 14.0
    //   39: invokestatic constructor-impl : (F)F
    //   42: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   45: astore #4
    //   47: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   50: pop
    //   51: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   54: astore #5
    //   56: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   59: pop
    //   60: ldc 10.0
    //   62: invokestatic constructor-impl : (F)F
    //   65: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   68: astore #6
    //   70: aload #4
    //   72: astore #4
    //   74: aload #6
    //   76: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   79: astore #6
    //   81: aload #5
    //   83: astore #5
    //   85: aload_3
    //   86: astore_3
    //   87: aload #6
    //   89: aload #5
    //   91: aload_3
    //   92: bipush #54
    //   94: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   97: astore #5
    //   99: aload #4
    //   101: astore #4
    //   103: aload #5
    //   105: astore #5
    //   107: aload_3
    //   108: dup
    //   109: astore_3
    //   110: iconst_0
    //   111: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   114: invokestatic hashCode : (J)I
    //   117: istore #6
    //   119: aload_3
    //   120: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   125: astore #7
    //   127: aload_3
    //   128: aload #4
    //   130: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   133: astore #4
    //   135: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   138: pop
    //   139: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   142: astore #8
    //   144: aload_3
    //   145: dup
    //   146: astore_3
    //   147: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   152: instanceof androidx/compose/runtime/Applier
    //   155: ifne -> 161
    //   158: invokestatic invalidApplier : ()V
    //   161: aload_3
    //   162: invokeinterface startReusableNode : ()V
    //   167: aload_3
    //   168: invokeinterface getInserting : ()Z
    //   173: ifeq -> 187
    //   176: aload_3
    //   177: aload #8
    //   179: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   184: goto -> 193
    //   187: aload_3
    //   188: invokeinterface useNode : ()V
    //   193: aload_3
    //   194: dup
    //   195: astore #8
    //   197: dup
    //   198: astore #8
    //   200: aload #5
    //   202: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   205: pop
    //   206: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   209: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   212: aload #8
    //   214: aload #7
    //   216: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   219: pop
    //   220: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   223: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   226: aload #8
    //   228: iload #6
    //   230: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   233: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   236: pop
    //   237: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   240: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   243: aload #8
    //   245: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   248: pop
    //   249: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   252: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   255: aload #8
    //   257: aload #4
    //   259: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   262: pop
    //   263: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   266: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   269: aload_3
    //   270: astore #4
    //   272: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   275: aload #4
    //   277: astore #4
    //   279: checkcast androidx/compose/foundation/layout/RowScope
    //   282: astore #5
    //   284: aload_1
    //   285: invokestatic DesktopHomeScreen$lambda$2 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   288: astore #6
    //   290: aload #5
    //   292: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   295: checkcast androidx/compose/ui/Modifier
    //   298: fconst_1
    //   299: iconst_0
    //   300: iconst_2
    //   301: aconst_null
    //   302: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   305: aload #4
    //   307: astore #5
    //   309: aload #4
    //   311: aload_0
    //   312: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   317: istore #7
    //   319: aload #5
    //   321: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   326: astore #8
    //   328: iload #7
    //   330: ifne -> 345
    //   333: aload #8
    //   335: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   338: pop
    //   339: invokestatic getEmpty : ()Ljava/lang/Object;
    //   342: if_acmpne -> 378
    //   345: astore #8
    //   347: new com/aibrowser/desktop/DesktopHomeScreenKt$DesktopHomeScreen$2$1$1$1$1$1
    //   350: dup
    //   351: aload_0
    //   352: aload_1
    //   353: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)V
    //   356: checkcast kotlin/jvm/functions/Function1
    //   359: aload #8
    //   361: swap
    //   362: astore #7
    //   364: aload #5
    //   366: aload #7
    //   368: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   373: aload #7
    //   375: goto -> 380
    //   378: aload #8
    //   380: checkcast kotlin/jvm/functions/Function1
    //   383: dup
    //   384: astore #9
    //   386: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   389: astore #10
    //   391: ldc 18.0
    //   393: invokestatic constructor-impl : (F)F
    //   396: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   399: astore #9
    //   401: aload #6
    //   403: aload #4
    //   405: dup
    //   406: astore #7
    //   408: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   413: dup
    //   414: astore #5
    //   416: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   419: pop
    //   420: invokestatic getEmpty : ()Ljava/lang/Object;
    //   423: if_acmpne -> 453
    //   426: astore #8
    //   428: aload_1
    //   429: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   434: aload #8
    //   436: swap
    //   437: astore #5
    //   439: aload #7
    //   441: aload #5
    //   443: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   448: aload #5
    //   450: goto -> 455
    //   453: aload #5
    //   455: checkcast kotlin/jvm/functions/Function1
    //   458: dup
    //   459: astore #5
    //   461: aload #10
    //   463: iconst_0
    //   464: iconst_0
    //   465: aconst_null
    //   466: ldc -435399189
    //   468: iconst_1
    //   469: aload_2
    //   470: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function2;
    //   475: aload #4
    //   477: bipush #54
    //   479: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   482: checkcast kotlin/jvm/functions/Function2
    //   485: aconst_null
    //   486: aconst_null
    //   487: aconst_null
    //   488: aconst_null
    //   489: aconst_null
    //   490: aconst_null
    //   491: iconst_0
    //   492: aconst_null
    //   493: aconst_null
    //   494: aconst_null
    //   495: iconst_1
    //   496: iconst_0
    //   497: iconst_0
    //   498: aconst_null
    //   499: aload #9
    //   501: checkcast androidx/compose/ui/graphics/Shape
    //   504: aconst_null
    //   505: aload #4
    //   507: ldc 1572912
    //   509: ldc 12582912
    //   511: iconst_0
    //   512: ldc 6160312
    //   514: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   517: aload #4
    //   519: astore #10
    //   521: aload #4
    //   523: aload_0
    //   524: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   529: istore #9
    //   531: aload #10
    //   533: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   538: astore #7
    //   540: iload #9
    //   542: ifne -> 557
    //   545: aload #7
    //   547: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   550: pop
    //   551: invokestatic getEmpty : ()Ljava/lang/Object;
    //   554: if_acmpne -> 580
    //   557: aload_0
    //   558: aload_1
    //   559: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   564: astore #5
    //   566: aload #10
    //   568: aload #5
    //   570: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   575: aload #5
    //   577: goto -> 582
    //   580: aload #7
    //   582: checkcast kotlin/jvm/functions/Function0
    //   585: dup
    //   586: astore #6
    //   588: aconst_null
    //   589: aload_1
    //   590: invokestatic DesktopHomeScreen$lambda$2 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   593: checkcast java/lang/CharSequence
    //   596: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   599: ifne -> 606
    //   602: iconst_1
    //   603: goto -> 607
    //   606: iconst_0
    //   607: aconst_null
    //   608: aconst_null
    //   609: aconst_null
    //   610: aconst_null
    //   611: aconst_null
    //   612: aconst_null
    //   613: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopHomeScreenKt;
    //   616: pop
    //   617: invokestatic getLambda$1945576021$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   620: aload #4
    //   622: ldc 805306368
    //   624: sipush #506
    //   627: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   630: aload_3
    //   631: invokeinterface endNode : ()V
    //   636: goto -> 645
    //   639: aload_3
    //   640: invokeinterface skipToGroupEnd : ()V
    //   645: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   648: areturn
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$1$0$0$0(DesktopBrowserController paramDesktopBrowserController, QuickSite paramQuickSite) {
    paramDesktopBrowserController.navigate(paramQuickSite.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$1$0$1(QuickSite paramQuickSite, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F));
      Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
      Composer composer2 = paramComposer;
      Arrangement.Vertical vertical;
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical = Arrangement.getTop(), horizontal, composer2, 48);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer1;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer2, 0));
      CompositionLocalMap compositionLocalMap = composer1.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer1, modifier);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer1 = composer1).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer1.startReusableNode();
      if (composer1.getInserting()) {
        composer1.createNode(function0);
      } else {
        composer1.useNode();
      } 
      Composer composer3;
      Updater.set-impl(composer3 = composer3 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer3, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer3, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer3, modifier, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      String str = paramQuickSite.getMonogram();
      TextStyle textStyle = MaterialTheme.getTypography(composer, 6).getHeadlineSmall();
      FontWeight fontWeight = FontWeight.access$getBold$cp();
      TextKt.Text-Nvy7gAk(str, null, 0L, null, 0L, null, fontWeight, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer, 1572864, 0, 131006);
      TextKt.Text-Nvy7gAk(paramQuickSite.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$3$0$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$4$0$3$1$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.SETTINGS);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopHomeScreen$lambda$5(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopHomeScreen(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit HomeStatusCard$lambda$0(String paramString1, String paramString2, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F));
      Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(6.0F));
      Composer composer2 = paramComposer;
      Alignment.Horizontal horizontal = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal, composer2, 6);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer1;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer2, 0));
      CompositionLocalMap compositionLocalMap = composer1.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer1, modifier);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer1 = composer1).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer1.startReusableNode();
      if (composer1.getInserting()) {
        composer1.createNode(function0);
      } else {
        composer1.useNode();
      } 
      Composer composer3;
      Updater.set-impl(composer3 = composer3 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer3, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer3, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer3, modifier, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      TextKt.Text-Nvy7gAk(paramString1, null, 0L, null, 0L, null, FontWeight.access$getSemiBold$cp(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
      TextKt.Text-Nvy7gAk(paramString2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131070);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit HomeStatusCard$lambda$1(String paramString1, String paramString2, Modifier paramModifier, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    HomeStatusCard(paramString1, paramString2, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  static {
    QuickSite[] arrayOfQuickSite;
    (arrayOfQuickSite = new QuickSite[4])[0] = new QuickSite("Wikipedia", "W", "https://www.wikipedia.org/");
    arrayOfQuickSite[1] = new QuickSite("YouTube", "▶", "https://www.youtube.com/");
    arrayOfQuickSite[2] = new QuickSite("GitHub", "GH", "https://github.com/");
    arrayOfQuickSite[3] = new QuickSite("Gmail", "M", "https://mail.google.com/");
    DESKTOP_QUICK_SITES = CollectionsKt.listOf((Object[])arrayOfQuickSite);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopHomeScreenKt$DesktopHomeScreen$2$1$1$1$1$1 implements Function1<KeyEvent, Boolean> {
    DesktopHomeScreenKt$DesktopHomeScreen$2$1$1$1$1$1(DesktopBrowserController param1DesktopBrowserController, MutableState<String> param1MutableState) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopHomeScreenKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */