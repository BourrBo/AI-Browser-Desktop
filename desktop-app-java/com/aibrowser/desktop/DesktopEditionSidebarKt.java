package com.aibrowser.desktop;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.MoreVertKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.model.DesktopTab;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000J\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\016\n\002\b\004\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\002\0327\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\007H\001b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\b\032I\020\r\032\0020\0012\006\020\016\032\0020\0172\006\020\020\032\0020\0212\b\020\022\032\004\030\0010\0232\006\020\024\032\0020\0212\006\020\004\032\0020\005H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\025\032A\020\026\032\0020\0012\006\020\016\032\0020\0172\b\020\022\032\004\030\0010\0232\006\020\024\032\0020\0212\006\020\027\032\0020\030H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\031\032/\020\032\032\0020\0012\006\020\016\032\0020\0172\006\020\004\032\0020\005H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\033\032&\020\034\032\0020\0012\006\020\035\032\0020\0232\006\020\004\032\0020\0052\f\020\036\032\b\022\004\022\0020\0010\037H\002¨\006 ²\006\n\020!\032\0020\021X\002"}, d2 = {"ForgeWorkspaceSidebar", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "widthDp", "", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ILandroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "WorkspaceTab", "tab", "Lcom/aibrowser/desktop/model/DesktopTab;", "active", "", "group", "", "compact", "(Lcom/aibrowser/desktop/model/DesktopTab;ZLjava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "WorkspaceTabLabel", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/aibrowser/desktop/model/DesktopTab;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "WorkspaceTabMenu", "(Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "withWorkspaceTabSelected", "id", "action", "Lkotlin/Function0;", "AI Browser:desktop-app", "expanded"})
public final class DesktopEditionSidebarKt {
  public static final void ForgeWorkspaceSidebar(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc 645033923
    //   15: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   20: astore_3
    //   21: iload #4
    //   23: istore #5
    //   25: iload #4
    //   27: bipush #6
    //   29: iand
    //   30: ifne -> 71
    //   33: iload #5
    //   35: iload #4
    //   37: bipush #8
    //   39: iand
    //   40: ifne -> 53
    //   43: aload_3
    //   44: aload_0
    //   45: invokeinterface changed : (Ljava/lang/Object;)Z
    //   50: goto -> 60
    //   53: aload_3
    //   54: aload_0
    //   55: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   60: ifeq -> 67
    //   63: iconst_4
    //   64: goto -> 68
    //   67: iconst_2
    //   68: ior
    //   69: istore #5
    //   71: iload #4
    //   73: bipush #48
    //   75: iand
    //   76: ifne -> 119
    //   79: iload #5
    //   81: iload #4
    //   83: bipush #64
    //   85: iand
    //   86: ifne -> 99
    //   89: aload_3
    //   90: aload_1
    //   91: invokeinterface changed : (Ljava/lang/Object;)Z
    //   96: goto -> 106
    //   99: aload_3
    //   100: aload_1
    //   101: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   106: ifeq -> 114
    //   109: bipush #32
    //   111: goto -> 116
    //   114: bipush #16
    //   116: ior
    //   117: istore #5
    //   119: iload #4
    //   121: sipush #384
    //   124: iand
    //   125: ifne -> 152
    //   128: iload #5
    //   130: aload_3
    //   131: iload_2
    //   132: invokeinterface changed : (I)Z
    //   137: ifeq -> 146
    //   140: sipush #256
    //   143: goto -> 149
    //   146: sipush #128
    //   149: ior
    //   150: istore #5
    //   152: aload_3
    //   153: iload #5
    //   155: sipush #147
    //   158: iand
    //   159: sipush #146
    //   162: if_icmpeq -> 169
    //   165: iconst_1
    //   166: goto -> 170
    //   169: iconst_0
    //   170: iload #5
    //   172: iconst_1
    //   173: iand
    //   174: invokeinterface shouldExecute : (ZI)Z
    //   179: ifeq -> 2061
    //   182: iload_2
    //   183: sipush #160
    //   186: if_icmpge -> 193
    //   189: iconst_1
    //   190: goto -> 194
    //   193: iconst_0
    //   194: istore #6
    //   196: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   199: checkcast androidx/compose/ui/Modifier
    //   202: iload_2
    //   203: dup
    //   204: istore #8
    //   206: i2f
    //   207: invokestatic constructor-impl : (F)F
    //   210: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   213: fconst_0
    //   214: iconst_1
    //   215: invokestatic fillMaxHeight$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   218: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   221: pop
    //   222: aload_3
    //   223: bipush #6
    //   225: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   228: invokevirtual getSurfaceContainerLow-0d7_KjU : ()J
    //   231: aconst_null
    //   232: iconst_2
    //   233: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   236: iload #6
    //   238: ifeq -> 249
    //   241: ldc 6.0
    //   243: invokestatic constructor-impl : (F)F
    //   246: goto -> 254
    //   249: ldc 12.0
    //   251: invokestatic constructor-impl : (F)F
    //   254: ldc 12.0
    //   256: invokestatic constructor-impl : (F)F
    //   259: invokestatic padding-VpY3zN4 : (Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;
    //   262: astore #7
    //   264: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   267: pop
    //   268: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   271: astore #8
    //   273: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   276: pop
    //   277: ldc 8.0
    //   279: invokestatic constructor-impl : (F)F
    //   282: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   285: astore #9
    //   287: aload #7
    //   289: astore #7
    //   291: aload #9
    //   293: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   296: astore #9
    //   298: aload #8
    //   300: astore #8
    //   302: aload_3
    //   303: astore #10
    //   305: aload #9
    //   307: aload #8
    //   309: aload #10
    //   311: bipush #54
    //   313: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   316: astore #8
    //   318: aload #7
    //   320: astore #7
    //   322: aload #8
    //   324: astore #8
    //   326: aload #10
    //   328: dup
    //   329: astore #9
    //   331: iconst_0
    //   332: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   335: invokestatic hashCode : (J)I
    //   338: istore #10
    //   340: aload #9
    //   342: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   347: astore #11
    //   349: aload #9
    //   351: aload #7
    //   353: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   356: astore #7
    //   358: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   361: pop
    //   362: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   365: astore #12
    //   367: aload #9
    //   369: dup
    //   370: astore #9
    //   372: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   377: instanceof androidx/compose/runtime/Applier
    //   380: ifne -> 386
    //   383: invokestatic invalidApplier : ()V
    //   386: aload #9
    //   388: invokeinterface startReusableNode : ()V
    //   393: aload #9
    //   395: invokeinterface getInserting : ()Z
    //   400: ifeq -> 415
    //   403: aload #9
    //   405: aload #12
    //   407: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   412: goto -> 422
    //   415: aload #9
    //   417: invokeinterface useNode : ()V
    //   422: aload #9
    //   424: dup
    //   425: astore #13
    //   427: dup
    //   428: astore #12
    //   430: aload #8
    //   432: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   435: pop
    //   436: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   439: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   442: aload #12
    //   444: aload #11
    //   446: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   449: pop
    //   450: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   453: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   456: aload #12
    //   458: iload #10
    //   460: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   463: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   466: pop
    //   467: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   470: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   473: aload #12
    //   475: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   478: pop
    //   479: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   482: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   485: aload #12
    //   487: aload #7
    //   489: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   492: pop
    //   493: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   496: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   499: aload #9
    //   501: astore #7
    //   503: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   506: aload #7
    //   508: astore #7
    //   510: checkcast androidx/compose/foundation/layout/ColumnScope
    //   513: astore #8
    //   515: iload #6
    //   517: ifeq -> 541
    //   520: aload #7
    //   522: ldc -1847026134
    //   524: invokeinterface startReplaceGroup : (I)V
    //   529: aload #7
    //   531: invokeinterface endReplaceGroup : ()V
    //   536: ldc 'F'
    //   538: goto -> 601
    //   541: aload #7
    //   543: ldc -1722147596
    //   545: invokeinterface startReplaceGroup : (I)V
    //   550: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   553: checkcast androidx/compose/runtime/CompositionLocal
    //   556: astore #10
    //   558: aload #7
    //   560: dup
    //   561: astore #11
    //   563: aload #10
    //   565: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   570: dup
    //   571: astore #10
    //   573: checkcast com/aibrowser/core/branding/BrowserEdition
    //   576: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   579: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   582: ldc 'AI Browser '
    //   584: checkcast java/lang/CharSequence
    //   587: invokestatic removePrefix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   590: astore #12
    //   592: aload #7
    //   594: invokeinterface endReplaceGroup : ()V
    //   599: aload #12
    //   601: astore #13
    //   603: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   606: pop
    //   607: aload #7
    //   609: bipush #6
    //   611: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   614: invokevirtual getTitleLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   617: astore #12
    //   619: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   622: pop
    //   623: aload #7
    //   625: bipush #6
    //   627: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   630: invokevirtual getPrimary-0d7_KjU : ()J
    //   633: lstore #33
    //   635: aload #13
    //   637: aconst_null
    //   638: lload #33
    //   640: aconst_null
    //   641: lconst_0
    //   642: aconst_null
    //   643: aconst_null
    //   644: aconst_null
    //   645: lconst_0
    //   646: aconst_null
    //   647: aconst_null
    //   648: lconst_0
    //   649: iconst_0
    //   650: iconst_0
    //   651: iconst_0
    //   652: iconst_0
    //   653: aconst_null
    //   654: aload #12
    //   656: aload #7
    //   658: iconst_0
    //   659: iconst_0
    //   660: ldc 131066
    //   662: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   665: iload #6
    //   667: ifne -> 742
    //   670: aload #7
    //   672: ldc -1722142030
    //   674: invokeinterface startReplaceGroup : (I)V
    //   679: aload_0
    //   680: invokevirtual getTabs : ()Ljava/util/List;
    //   683: invokeinterface size : ()I
    //   688: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   693: aconst_null
    //   694: lconst_0
    //   695: aconst_null
    //   696: lconst_0
    //   697: aconst_null
    //   698: aconst_null
    //   699: aconst_null
    //   700: lconst_0
    //   701: aconst_null
    //   702: aconst_null
    //   703: lconst_0
    //   704: iconst_0
    //   705: iconst_0
    //   706: iconst_0
    //   707: iconst_0
    //   708: aconst_null
    //   709: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   712: pop
    //   713: aload #7
    //   715: bipush #6
    //   717: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   720: invokevirtual getLabelMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   723: aload #7
    //   725: iconst_0
    //   726: iconst_0
    //   727: ldc 131070
    //   729: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   732: aload #7
    //   734: invokeinterface endReplaceGroup : ()V
    //   739: goto -> 758
    //   742: aload #7
    //   744: ldc -1846709847
    //   746: invokeinterface startReplaceGroup : (I)V
    //   751: aload #7
    //   753: invokeinterface endReplaceGroup : ()V
    //   758: iload #6
    //   760: ifeq -> 898
    //   763: aload #7
    //   765: ldc -1846684985
    //   767: invokeinterface startReplaceGroup : (I)V
    //   772: aload #7
    //   774: astore #12
    //   776: iload #5
    //   778: bipush #112
    //   780: iand
    //   781: bipush #32
    //   783: if_icmpeq -> 804
    //   786: iload #5
    //   788: bipush #64
    //   790: iand
    //   791: ifeq -> 808
    //   794: aload_3
    //   795: aload_1
    //   796: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   801: ifeq -> 808
    //   804: iconst_1
    //   805: goto -> 809
    //   808: iconst_0
    //   809: istore #10
    //   811: aload #12
    //   813: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   818: astore #11
    //   820: iload #10
    //   822: ifne -> 837
    //   825: aload #11
    //   827: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   830: pop
    //   831: invokestatic getEmpty : ()Ljava/lang/Object;
    //   834: if_acmpne -> 859
    //   837: aload_1
    //   838: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   843: astore #13
    //   845: aload #12
    //   847: aload #13
    //   849: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   854: aload #13
    //   856: goto -> 861
    //   859: aload #11
    //   861: checkcast kotlin/jvm/functions/Function0
    //   864: dup
    //   865: astore #13
    //   867: aconst_null
    //   868: iconst_0
    //   869: aconst_null
    //   870: aconst_null
    //   871: aconst_null
    //   872: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   875: pop
    //   876: invokestatic getLambda$-609403223$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   879: aload #7
    //   881: ldc 1572864
    //   883: bipush #62
    //   885: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   888: aload #7
    //   890: invokeinterface endReplaceGroup : ()V
    //   895: goto -> 1044
    //   898: aload #7
    //   900: ldc -1846577446
    //   902: invokeinterface startReplaceGroup : (I)V
    //   907: aload #7
    //   909: astore #12
    //   911: iload #5
    //   913: bipush #112
    //   915: iand
    //   916: bipush #32
    //   918: if_icmpeq -> 939
    //   921: iload #5
    //   923: bipush #64
    //   925: iand
    //   926: ifeq -> 943
    //   929: aload_3
    //   930: aload_1
    //   931: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   936: ifeq -> 943
    //   939: iconst_1
    //   940: goto -> 944
    //   943: iconst_0
    //   944: istore #10
    //   946: aload #12
    //   948: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   953: astore #11
    //   955: iload #10
    //   957: ifne -> 972
    //   960: aload #11
    //   962: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   965: pop
    //   966: invokestatic getEmpty : ()Ljava/lang/Object;
    //   969: if_acmpne -> 994
    //   972: aload_1
    //   973: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   978: astore #13
    //   980: aload #12
    //   982: aload #13
    //   984: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   989: aload #13
    //   991: goto -> 996
    //   994: aload #11
    //   996: checkcast kotlin/jvm/functions/Function0
    //   999: dup
    //   1000: astore #13
    //   1002: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1005: checkcast androidx/compose/ui/Modifier
    //   1008: fconst_0
    //   1009: iconst_1
    //   1010: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1013: iconst_0
    //   1014: aconst_null
    //   1015: aconst_null
    //   1016: aconst_null
    //   1017: aconst_null
    //   1018: aconst_null
    //   1019: aconst_null
    //   1020: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   1023: pop
    //   1024: invokestatic getLambda$-89582012$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1027: aload #7
    //   1029: ldc 805306416
    //   1031: sipush #508
    //   1034: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1037: aload #7
    //   1039: invokeinterface endReplaceGroup : ()V
    //   1044: aconst_null
    //   1045: fconst_0
    //   1046: lconst_0
    //   1047: aload #7
    //   1049: iconst_0
    //   1050: bipush #7
    //   1052: invokestatic HorizontalDivider-9IZ8Weo : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V
    //   1055: aload #8
    //   1057: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1060: checkcast androidx/compose/ui/Modifier
    //   1063: fconst_1
    //   1064: iconst_0
    //   1065: iconst_2
    //   1066: aconst_null
    //   1067: invokestatic weight$default : (Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1070: fconst_0
    //   1071: iconst_1
    //   1072: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1075: aconst_null
    //   1076: aconst_null
    //   1077: iconst_0
    //   1078: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1081: pop
    //   1082: ldc 6.0
    //   1084: invokestatic constructor-impl : (F)F
    //   1087: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1090: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   1093: aconst_null
    //   1094: aconst_null
    //   1095: iconst_0
    //   1096: aconst_null
    //   1097: aload #7
    //   1099: astore #12
    //   1101: iload #5
    //   1103: bipush #14
    //   1105: iand
    //   1106: iconst_4
    //   1107: if_icmpeq -> 1128
    //   1110: iload #5
    //   1112: bipush #8
    //   1114: iand
    //   1115: ifeq -> 1132
    //   1118: aload_3
    //   1119: aload_0
    //   1120: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1125: ifeq -> 1132
    //   1128: iconst_1
    //   1129: goto -> 1133
    //   1132: iconst_0
    //   1133: aload_3
    //   1134: iload #6
    //   1136: invokeinterface changed : (Z)Z
    //   1141: ior
    //   1142: iload #5
    //   1144: bipush #112
    //   1146: iand
    //   1147: bipush #32
    //   1149: if_icmpeq -> 1170
    //   1152: iload #5
    //   1154: bipush #64
    //   1156: iand
    //   1157: ifeq -> 1174
    //   1160: aload_3
    //   1161: aload_1
    //   1162: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1167: ifeq -> 1174
    //   1170: iconst_1
    //   1171: goto -> 1175
    //   1174: iconst_0
    //   1175: ior
    //   1176: istore #10
    //   1178: aload #12
    //   1180: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1185: astore #11
    //   1187: iload #10
    //   1189: ifne -> 1204
    //   1192: aload #11
    //   1194: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1197: pop
    //   1198: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1201: if_acmpne -> 1255
    //   1204: pop
    //   1205: pop
    //   1206: pop
    //   1207: pop
    //   1208: astore #8
    //   1210: pop
    //   1211: pop
    //   1212: pop
    //   1213: astore #10
    //   1215: aload_0
    //   1216: iload #6
    //   1218: aload_1
    //   1219: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;ZLcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   1224: astore #11
    //   1226: aload #10
    //   1228: aconst_null
    //   1229: aconst_null
    //   1230: iconst_0
    //   1231: aload #8
    //   1233: aconst_null
    //   1234: aconst_null
    //   1235: iconst_0
    //   1236: aconst_null
    //   1237: aload #11
    //   1239: astore #13
    //   1241: aload #12
    //   1243: aload #13
    //   1245: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1250: aload #13
    //   1252: goto -> 1257
    //   1255: aload #11
    //   1257: checkcast kotlin/jvm/functions/Function1
    //   1260: dup
    //   1261: astore #13
    //   1263: aload #7
    //   1265: sipush #24576
    //   1268: sipush #494
    //   1271: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   1274: aconst_null
    //   1275: fconst_0
    //   1276: lconst_0
    //   1277: aload #7
    //   1279: iconst_0
    //   1280: bipush #7
    //   1282: invokestatic HorizontalDivider-9IZ8Weo : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V
    //   1285: iload #6
    //   1287: ifeq -> 1541
    //   1290: aload #7
    //   1292: ldc -1845814040
    //   1294: invokeinterface startReplaceGroup : (I)V
    //   1299: aload #7
    //   1301: astore #12
    //   1303: iload #5
    //   1305: bipush #112
    //   1307: iand
    //   1308: bipush #32
    //   1310: if_icmpeq -> 1331
    //   1313: iload #5
    //   1315: bipush #64
    //   1317: iand
    //   1318: ifeq -> 1335
    //   1321: aload_3
    //   1322: aload_1
    //   1323: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1328: ifeq -> 1335
    //   1331: iconst_1
    //   1332: goto -> 1336
    //   1335: iconst_0
    //   1336: istore #10
    //   1338: aload #12
    //   1340: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1345: astore #11
    //   1347: iload #10
    //   1349: ifne -> 1364
    //   1352: aload #11
    //   1354: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1357: pop
    //   1358: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1361: if_acmpne -> 1386
    //   1364: aload_1
    //   1365: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1370: astore #13
    //   1372: aload #12
    //   1374: aload #13
    //   1376: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1381: aload #13
    //   1383: goto -> 1388
    //   1386: aload #11
    //   1388: checkcast kotlin/jvm/functions/Function0
    //   1391: dup
    //   1392: astore #13
    //   1394: aconst_null
    //   1395: iconst_0
    //   1396: aconst_null
    //   1397: aconst_null
    //   1398: aconst_null
    //   1399: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   1402: pop
    //   1403: invokestatic getLambda$1599721258$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   1406: aload #7
    //   1408: ldc 1572864
    //   1410: bipush #62
    //   1412: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1415: aload #7
    //   1417: astore #12
    //   1419: iload #5
    //   1421: bipush #112
    //   1423: iand
    //   1424: bipush #32
    //   1426: if_icmpeq -> 1447
    //   1429: iload #5
    //   1431: bipush #64
    //   1433: iand
    //   1434: ifeq -> 1451
    //   1437: aload_3
    //   1438: aload_1
    //   1439: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1444: ifeq -> 1451
    //   1447: iconst_1
    //   1448: goto -> 1452
    //   1451: iconst_0
    //   1452: istore #10
    //   1454: aload #12
    //   1456: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1461: astore #11
    //   1463: iload #10
    //   1465: ifne -> 1480
    //   1468: aload #11
    //   1470: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1473: pop
    //   1474: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1477: if_acmpne -> 1502
    //   1480: aload_1
    //   1481: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1486: astore #13
    //   1488: aload #12
    //   1490: aload #13
    //   1492: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1497: aload #13
    //   1499: goto -> 1504
    //   1502: aload #11
    //   1504: checkcast kotlin/jvm/functions/Function0
    //   1507: dup
    //   1508: astore #13
    //   1510: aconst_null
    //   1511: iconst_0
    //   1512: aconst_null
    //   1513: aconst_null
    //   1514: aconst_null
    //   1515: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   1518: pop
    //   1519: invokestatic getLambda$1804865569$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   1522: aload #7
    //   1524: ldc 1572864
    //   1526: bipush #62
    //   1528: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1531: aload #7
    //   1533: invokeinterface endReplaceGroup : ()V
    //   1538: goto -> 2051
    //   1541: aload #7
    //   1543: ldc -1845582811
    //   1545: invokeinterface startReplaceGroup : (I)V
    //   1550: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1553: checkcast androidx/compose/ui/Modifier
    //   1556: fconst_0
    //   1557: iconst_1
    //   1558: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1561: astore #13
    //   1563: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1566: pop
    //   1567: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1570: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   1573: astore #12
    //   1575: aload #7
    //   1577: astore #11
    //   1579: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   1582: pop
    //   1583: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   1586: astore #10
    //   1588: aload #12
    //   1590: aload #10
    //   1592: aload #11
    //   1594: bipush #6
    //   1596: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1599: astore #10
    //   1601: aload #13
    //   1603: astore #13
    //   1605: aload #10
    //   1607: astore #6
    //   1609: aload #11
    //   1611: dup
    //   1612: astore #8
    //   1614: iconst_0
    //   1615: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1618: invokestatic hashCode : (J)I
    //   1621: istore #10
    //   1623: aload #8
    //   1625: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1630: astore #11
    //   1632: aload #8
    //   1634: aload #13
    //   1636: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1639: astore #12
    //   1641: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1644: pop
    //   1645: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1648: astore #13
    //   1650: aload #8
    //   1652: dup
    //   1653: astore #8
    //   1655: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1660: instanceof androidx/compose/runtime/Applier
    //   1663: ifne -> 1669
    //   1666: invokestatic invalidApplier : ()V
    //   1669: aload #8
    //   1671: invokeinterface startReusableNode : ()V
    //   1676: aload #8
    //   1678: invokeinterface getInserting : ()Z
    //   1683: ifeq -> 1698
    //   1686: aload #8
    //   1688: aload #13
    //   1690: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1695: goto -> 1705
    //   1698: aload #8
    //   1700: invokeinterface useNode : ()V
    //   1705: aload #8
    //   1707: dup
    //   1708: astore #13
    //   1710: dup
    //   1711: astore #13
    //   1713: aload #6
    //   1715: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1718: pop
    //   1719: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1722: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1725: aload #13
    //   1727: aload #11
    //   1729: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1732: pop
    //   1733: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1736: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1739: aload #13
    //   1741: iload #10
    //   1743: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1746: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1749: pop
    //   1750: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1753: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1756: aload #13
    //   1758: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1761: pop
    //   1762: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1765: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1768: aload #13
    //   1770: aload #12
    //   1772: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1775: pop
    //   1776: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1779: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1782: aload #8
    //   1784: astore #6
    //   1786: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1789: aload #6
    //   1791: astore #6
    //   1793: checkcast androidx/compose/foundation/layout/RowScope
    //   1796: pop
    //   1797: aload #6
    //   1799: astore #10
    //   1801: iload #5
    //   1803: bipush #112
    //   1805: iand
    //   1806: bipush #32
    //   1808: if_icmpeq -> 1829
    //   1811: iload #5
    //   1813: bipush #64
    //   1815: iand
    //   1816: ifeq -> 1833
    //   1819: aload_3
    //   1820: aload_1
    //   1821: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1826: ifeq -> 1833
    //   1829: iconst_1
    //   1830: goto -> 1834
    //   1833: iconst_0
    //   1834: istore #11
    //   1836: aload #10
    //   1838: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1843: astore #12
    //   1845: iload #11
    //   1847: ifne -> 1862
    //   1850: aload #12
    //   1852: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1855: pop
    //   1856: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1859: if_acmpne -> 1884
    //   1862: aload_1
    //   1863: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1868: astore #11
    //   1870: aload #10
    //   1872: aload #11
    //   1874: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1879: aload #11
    //   1881: goto -> 1886
    //   1884: aload #12
    //   1886: checkcast kotlin/jvm/functions/Function0
    //   1889: dup
    //   1890: astore #10
    //   1892: aconst_null
    //   1893: iconst_0
    //   1894: aconst_null
    //   1895: aconst_null
    //   1896: aconst_null
    //   1897: aconst_null
    //   1898: aconst_null
    //   1899: aconst_null
    //   1900: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   1903: pop
    //   1904: invokestatic getLambda$423337398$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1907: aload #6
    //   1909: ldc 805306368
    //   1911: sipush #510
    //   1914: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1917: aload #6
    //   1919: astore #10
    //   1921: iload #5
    //   1923: bipush #112
    //   1925: iand
    //   1926: bipush #32
    //   1928: if_icmpeq -> 1949
    //   1931: iload #5
    //   1933: bipush #64
    //   1935: iand
    //   1936: ifeq -> 1953
    //   1939: aload_3
    //   1940: aload_1
    //   1941: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1946: ifeq -> 1953
    //   1949: iconst_1
    //   1950: goto -> 1954
    //   1953: iconst_0
    //   1954: istore #11
    //   1956: aload #10
    //   1958: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1963: astore #12
    //   1965: iload #11
    //   1967: ifne -> 1982
    //   1970: aload #12
    //   1972: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1975: pop
    //   1976: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1979: if_acmpne -> 2004
    //   1982: aload_1
    //   1983: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1988: astore #11
    //   1990: aload #10
    //   1992: aload #11
    //   1994: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1999: aload #11
    //   2001: goto -> 2006
    //   2004: aload #12
    //   2006: checkcast kotlin/jvm/functions/Function0
    //   2009: dup
    //   2010: astore #10
    //   2012: aconst_null
    //   2013: iconst_0
    //   2014: aconst_null
    //   2015: aconst_null
    //   2016: aconst_null
    //   2017: aconst_null
    //   2018: aconst_null
    //   2019: aconst_null
    //   2020: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   2023: pop
    //   2024: invokestatic getLambda$681413741$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2027: aload #6
    //   2029: ldc 805306368
    //   2031: sipush #510
    //   2034: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2037: aload #8
    //   2039: invokeinterface endNode : ()V
    //   2044: aload #7
    //   2046: invokeinterface endReplaceGroup : ()V
    //   2051: aload #9
    //   2053: invokeinterface endNode : ()V
    //   2058: goto -> 2067
    //   2061: aload_3
    //   2062: invokeinterface skipToGroupEnd : ()V
    //   2067: aload_3
    //   2068: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   2073: dup
    //   2074: ifnull -> 2093
    //   2077: aload_0
    //   2078: aload_1
    //   2079: iload_2
    //   2080: iload #4
    //   2082: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;II)Lkotlin/jvm/functions/Function2;
    //   2087: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   2092: return
    //   2093: pop
    //   2094: return
  }
  
  private static final void WorkspaceTab(DesktopTab paramDesktopTab, boolean paramBoolean1, String paramString, boolean paramBoolean2, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #5
    //   2: ldc 2063309939
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #5
    //   11: iload #6
    //   13: istore #7
    //   15: iload #6
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #7
    //   25: iload #6
    //   27: bipush #8
    //   29: iand
    //   30: ifne -> 44
    //   33: aload #5
    //   35: aload_0
    //   36: invokeinterface changed : (Ljava/lang/Object;)Z
    //   41: goto -> 52
    //   44: aload #5
    //   46: aload_0
    //   47: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #7
    //   63: iload #6
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 94
    //   71: iload #7
    //   73: aload #5
    //   75: iload_1
    //   76: invokeinterface changed : (Z)Z
    //   81: ifeq -> 89
    //   84: bipush #32
    //   86: goto -> 91
    //   89: bipush #16
    //   91: ior
    //   92: istore #7
    //   94: iload #6
    //   96: sipush #384
    //   99: iand
    //   100: ifne -> 128
    //   103: iload #7
    //   105: aload #5
    //   107: aload_2
    //   108: invokeinterface changed : (Ljava/lang/Object;)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #7
    //   128: iload #6
    //   130: sipush #3072
    //   133: iand
    //   134: ifne -> 162
    //   137: iload #7
    //   139: aload #5
    //   141: iload_3
    //   142: invokeinterface changed : (Z)Z
    //   147: ifeq -> 156
    //   150: sipush #2048
    //   153: goto -> 159
    //   156: sipush #1024
    //   159: ior
    //   160: istore #7
    //   162: iload #6
    //   164: sipush #24576
    //   167: iand
    //   168: ifne -> 217
    //   171: iload #7
    //   173: iload #6
    //   175: ldc 32768
    //   177: iand
    //   178: ifne -> 193
    //   181: aload #5
    //   183: aload #4
    //   185: invokeinterface changed : (Ljava/lang/Object;)Z
    //   190: goto -> 202
    //   193: aload #5
    //   195: aload #4
    //   197: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   202: ifeq -> 211
    //   205: sipush #16384
    //   208: goto -> 214
    //   211: sipush #8192
    //   214: ior
    //   215: istore #7
    //   217: aload #5
    //   219: iload #7
    //   221: sipush #9363
    //   224: iand
    //   225: sipush #9362
    //   228: if_icmpeq -> 235
    //   231: iconst_1
    //   232: goto -> 236
    //   235: iconst_0
    //   236: iload #7
    //   238: iconst_1
    //   239: iand
    //   240: invokeinterface shouldExecute : (ZI)Z
    //   245: ifeq -> 687
    //   248: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   251: checkcast androidx/compose/ui/Modifier
    //   254: fconst_0
    //   255: iconst_1
    //   256: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   259: iconst_0
    //   260: aload #5
    //   262: astore #9
    //   264: iload #7
    //   266: bipush #14
    //   268: iand
    //   269: iconst_4
    //   270: if_icmpeq -> 292
    //   273: iload #7
    //   275: bipush #8
    //   277: iand
    //   278: ifeq -> 296
    //   281: aload #5
    //   283: aload_0
    //   284: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   289: ifeq -> 296
    //   292: iconst_1
    //   293: goto -> 297
    //   296: iconst_0
    //   297: iload #7
    //   299: bipush #112
    //   301: iand
    //   302: bipush #32
    //   304: if_icmpne -> 311
    //   307: iconst_1
    //   308: goto -> 312
    //   311: iconst_0
    //   312: ior
    //   313: istore #8
    //   315: aload #9
    //   317: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   322: astore #10
    //   324: iload #8
    //   326: ifne -> 341
    //   329: aload #10
    //   331: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   334: pop
    //   335: invokestatic getEmpty : ()Ljava/lang/Object;
    //   338: if_acmpne -> 374
    //   341: pop
    //   342: astore #8
    //   344: aload_0
    //   345: iload_1
    //   346: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Z)Lkotlin/jvm/functions/Function1;
    //   351: astore #10
    //   353: aload #8
    //   355: iconst_0
    //   356: aload #10
    //   358: astore #8
    //   360: aload #9
    //   362: aload #8
    //   364: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   369: aload #8
    //   371: goto -> 376
    //   374: aload #10
    //   376: checkcast kotlin/jvm/functions/Function1
    //   379: dup
    //   380: astore #8
    //   382: iconst_1
    //   383: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   386: iconst_0
    //   387: aconst_null
    //   388: getstatic androidx/compose/ui/semantics/Role.Companion : Landroidx/compose/ui/semantics/Role$Companion;
    //   391: pop
    //   392: invokestatic access$getTab$cp : ()I
    //   395: invokestatic box-impl : (I)Landroidx/compose/ui/semantics/Role;
    //   398: aconst_null
    //   399: aload #5
    //   401: astore #9
    //   403: iload #7
    //   405: ldc 57344
    //   407: iand
    //   408: sipush #16384
    //   411: if_icmpeq -> 434
    //   414: iload #7
    //   416: ldc 32768
    //   418: iand
    //   419: ifeq -> 438
    //   422: aload #5
    //   424: aload #4
    //   426: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   431: ifeq -> 438
    //   434: iconst_1
    //   435: goto -> 439
    //   438: iconst_0
    //   439: iload #7
    //   441: bipush #14
    //   443: iand
    //   444: iconst_4
    //   445: if_icmpeq -> 467
    //   448: iload #7
    //   450: bipush #8
    //   452: iand
    //   453: ifeq -> 471
    //   456: aload #5
    //   458: aload_0
    //   459: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   464: ifeq -> 471
    //   467: iconst_1
    //   468: goto -> 472
    //   471: iconst_0
    //   472: ior
    //   473: istore #8
    //   475: aload #9
    //   477: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   482: astore #10
    //   484: iload #8
    //   486: ifne -> 501
    //   489: aload #10
    //   491: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   494: pop
    //   495: invokestatic getEmpty : ()Ljava/lang/Object;
    //   498: if_acmpne -> 543
    //   501: pop
    //   502: astore #7
    //   504: pop
    //   505: pop
    //   506: astore #8
    //   508: aload #4
    //   510: aload_0
    //   511: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function0;
    //   516: astore #10
    //   518: aload #8
    //   520: iconst_0
    //   521: aconst_null
    //   522: aload #7
    //   524: aconst_null
    //   525: aload #10
    //   527: astore #8
    //   529: aload #9
    //   531: aload #8
    //   533: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   538: aload #8
    //   540: goto -> 545
    //   543: aload #10
    //   545: checkcast kotlin/jvm/functions/Function0
    //   548: dup
    //   549: astore #8
    //   551: bipush #11
    //   553: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   556: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   559: pop
    //   560: aload #5
    //   562: bipush #6
    //   564: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   567: invokevirtual getMedium : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   570: checkcast androidx/compose/ui/graphics/Shape
    //   573: iload_1
    //   574: ifeq -> 614
    //   577: aload #5
    //   579: ldc -1505107091
    //   581: invokeinterface startReplaceGroup : (I)V
    //   586: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   589: pop
    //   590: aload #5
    //   592: bipush #6
    //   594: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   597: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   600: lstore #8
    //   602: aload #5
    //   604: invokeinterface endReplaceGroup : ()V
    //   609: lload #8
    //   611: goto -> 648
    //   614: aload #5
    //   616: ldc -1505035574
    //   618: invokeinterface startReplaceGroup : (I)V
    //   623: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   626: pop
    //   627: aload #5
    //   629: bipush #6
    //   631: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   634: invokevirtual getSurfaceContainerLow-0d7_KjU : ()J
    //   637: lstore #8
    //   639: aload #5
    //   641: invokeinterface endReplaceGroup : ()V
    //   646: lload #8
    //   648: lconst_0
    //   649: fconst_0
    //   650: fconst_0
    //   651: aconst_null
    //   652: ldc 477873656
    //   654: iconst_1
    //   655: aload_0
    //   656: aload_2
    //   657: iload_3
    //   658: aload #4
    //   660: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Ljava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function2;
    //   665: aload #5
    //   667: bipush #54
    //   669: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   672: checkcast kotlin/jvm/functions/Function2
    //   675: aload #5
    //   677: ldc 12582912
    //   679: bipush #120
    //   681: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   684: goto -> 694
    //   687: aload #5
    //   689: invokeinterface skipToGroupEnd : ()V
    //   694: aload #5
    //   696: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   701: dup
    //   702: ifnull -> 724
    //   705: aload_0
    //   706: iload_1
    //   707: aload_2
    //   708: iload_3
    //   709: aload #4
    //   711: iload #6
    //   713: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;ZLjava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   718: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   723: return
    //   724: pop
    //   725: return
  }
  
  private static final void WorkspaceTabLabel(DesktopTab paramDesktopTab, String paramString, boolean paramBoolean, Modifier paramModifier, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -397713224
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #6
    //   25: iload #5
    //   27: bipush #8
    //   29: iand
    //   30: ifne -> 44
    //   33: aload #4
    //   35: aload_0
    //   36: invokeinterface changed : (Ljava/lang/Object;)Z
    //   41: goto -> 52
    //   44: aload #4
    //   46: aload_0
    //   47: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #6
    //   63: iload #5
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 94
    //   71: iload #6
    //   73: aload #4
    //   75: aload_1
    //   76: invokeinterface changed : (Ljava/lang/Object;)Z
    //   81: ifeq -> 89
    //   84: bipush #32
    //   86: goto -> 91
    //   89: bipush #16
    //   91: ior
    //   92: istore #6
    //   94: iload #5
    //   96: sipush #384
    //   99: iand
    //   100: ifne -> 128
    //   103: iload #6
    //   105: aload #4
    //   107: iload_2
    //   108: invokeinterface changed : (Z)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #6
    //   128: iload #5
    //   130: sipush #3072
    //   133: iand
    //   134: ifne -> 162
    //   137: iload #6
    //   139: aload #4
    //   141: aload_3
    //   142: invokeinterface changed : (Ljava/lang/Object;)Z
    //   147: ifeq -> 156
    //   150: sipush #2048
    //   153: goto -> 159
    //   156: sipush #1024
    //   159: ior
    //   160: istore #6
    //   162: aload #4
    //   164: iload #6
    //   166: sipush #1171
    //   169: iand
    //   170: sipush #1170
    //   173: if_icmpeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #6
    //   183: iconst_1
    //   184: iand
    //   185: invokeinterface shouldExecute : (ZI)Z
    //   190: ifeq -> 1204
    //   193: aload_3
    //   194: ldc 4.0
    //   196: invokestatic constructor-impl : (F)F
    //   199: fconst_0
    //   200: iconst_2
    //   201: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   204: astore #7
    //   206: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   209: pop
    //   210: fconst_2
    //   211: invokestatic constructor-impl : (F)F
    //   214: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   217: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   220: astore #8
    //   222: aload #4
    //   224: astore #10
    //   226: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   229: pop
    //   230: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   233: astore #9
    //   235: aload #8
    //   237: aload #9
    //   239: aload #10
    //   241: bipush #6
    //   243: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   246: astore #8
    //   248: aload #7
    //   250: astore #7
    //   252: aload #8
    //   254: astore #8
    //   256: aload #10
    //   258: dup
    //   259: astore #9
    //   261: iconst_0
    //   262: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   265: invokestatic hashCode : (J)I
    //   268: istore #10
    //   270: aload #9
    //   272: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   277: astore #11
    //   279: aload #9
    //   281: aload #7
    //   283: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   286: astore #7
    //   288: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   291: pop
    //   292: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   295: astore #12
    //   297: aload #9
    //   299: dup
    //   300: astore #9
    //   302: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   307: instanceof androidx/compose/runtime/Applier
    //   310: ifne -> 316
    //   313: invokestatic invalidApplier : ()V
    //   316: aload #9
    //   318: invokeinterface startReusableNode : ()V
    //   323: aload #9
    //   325: invokeinterface getInserting : ()Z
    //   330: ifeq -> 345
    //   333: aload #9
    //   335: aload #12
    //   337: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   342: goto -> 352
    //   345: aload #9
    //   347: invokeinterface useNode : ()V
    //   352: aload #9
    //   354: dup
    //   355: astore #14
    //   357: dup
    //   358: astore #12
    //   360: aload #8
    //   362: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   365: pop
    //   366: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   369: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   372: aload #12
    //   374: aload #11
    //   376: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   379: pop
    //   380: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   383: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   386: aload #12
    //   388: iload #10
    //   390: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   393: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   396: pop
    //   397: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   400: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   403: aload #12
    //   405: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   408: pop
    //   409: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   412: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   415: aload #12
    //   417: aload #7
    //   419: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   422: pop
    //   423: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   426: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   429: aload #9
    //   431: astore #7
    //   433: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   436: aload #7
    //   438: astore #7
    //   440: checkcast androidx/compose/foundation/layout/ColumnScope
    //   443: pop
    //   444: iload_2
    //   445: ifeq -> 626
    //   448: aload #7
    //   450: ldc 262898833
    //   452: invokeinterface startReplaceGroup : (I)V
    //   457: aload_0
    //   458: invokevirtual getPrivate : ()Z
    //   461: ifeq -> 519
    //   464: aload #7
    //   466: ldc 262924160
    //   468: invokeinterface startReplaceGroup : (I)V
    //   473: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   476: pop
    //   477: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   480: invokestatic getLock : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   483: aconst_null
    //   484: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   487: checkcast androidx/compose/ui/Modifier
    //   490: ldc 18.0
    //   492: invokestatic constructor-impl : (F)F
    //   495: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   498: lconst_0
    //   499: aload #7
    //   501: sipush #432
    //   504: bipush #8
    //   506: invokestatic Icon-ww6aTOc : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V
    //   509: aload #7
    //   511: invokeinterface endReplaceGroup : ()V
    //   516: goto -> 616
    //   519: aload #7
    //   521: ldc 263014804
    //   523: invokeinterface startReplaceGroup : (I)V
    //   528: aload_0
    //   529: invokevirtual getTitle : ()Ljava/lang/String;
    //   532: iconst_1
    //   533: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   536: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   539: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   542: dup
    //   543: ldc 'toUpperCase(...)'
    //   545: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   548: checkcast java/lang/CharSequence
    //   551: dup
    //   552: astore #8
    //   554: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   557: ifeq -> 565
    //   560: ldc '·'
    //   562: goto -> 567
    //   565: aload #8
    //   567: checkcast java/lang/String
    //   570: aconst_null
    //   571: lconst_0
    //   572: aconst_null
    //   573: lconst_0
    //   574: aconst_null
    //   575: aconst_null
    //   576: aconst_null
    //   577: lconst_0
    //   578: aconst_null
    //   579: aconst_null
    //   580: lconst_0
    //   581: iconst_0
    //   582: iconst_0
    //   583: iconst_0
    //   584: iconst_0
    //   585: aconst_null
    //   586: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   589: pop
    //   590: aload #7
    //   592: bipush #6
    //   594: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   597: invokevirtual getTitleSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   600: aload #7
    //   602: iconst_0
    //   603: iconst_0
    //   604: ldc 131070
    //   606: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   609: aload #7
    //   611: invokeinterface endReplaceGroup : ()V
    //   616: aload #7
    //   618: invokeinterface endReplaceGroup : ()V
    //   623: goto -> 1194
    //   626: aload #7
    //   628: ldc 263180127
    //   630: invokeinterface startReplaceGroup : (I)V
    //   635: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   638: pop
    //   639: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   642: astore #11
    //   644: aload #7
    //   646: astore #12
    //   648: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   651: checkcast androidx/compose/ui/Modifier
    //   654: astore #8
    //   656: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   659: pop
    //   660: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   663: dup
    //   664: astore #10
    //   666: aload #11
    //   668: aload #12
    //   670: bipush #48
    //   672: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   675: astore #10
    //   677: aload #8
    //   679: astore #8
    //   681: aload #10
    //   683: astore #10
    //   685: aload #12
    //   687: dup
    //   688: astore #11
    //   690: iconst_0
    //   691: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   694: invokestatic hashCode : (J)I
    //   697: istore #12
    //   699: aload #11
    //   701: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   706: astore #13
    //   708: aload #11
    //   710: aload #8
    //   712: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   715: astore #8
    //   717: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   720: pop
    //   721: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   724: astore #14
    //   726: aload #11
    //   728: dup
    //   729: astore #11
    //   731: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   736: instanceof androidx/compose/runtime/Applier
    //   739: ifne -> 745
    //   742: invokestatic invalidApplier : ()V
    //   745: aload #11
    //   747: invokeinterface startReusableNode : ()V
    //   752: aload #11
    //   754: invokeinterface getInserting : ()Z
    //   759: ifeq -> 774
    //   762: aload #11
    //   764: aload #14
    //   766: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   771: goto -> 781
    //   774: aload #11
    //   776: invokeinterface useNode : ()V
    //   781: aload #11
    //   783: dup
    //   784: astore #14
    //   786: dup
    //   787: astore #14
    //   789: aload #10
    //   791: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   794: pop
    //   795: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   798: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   801: aload #14
    //   803: aload #13
    //   805: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   808: pop
    //   809: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   812: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   815: aload #14
    //   817: iload #12
    //   819: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   822: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   825: pop
    //   826: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   829: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   832: aload #14
    //   834: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   837: pop
    //   838: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   841: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   844: aload #14
    //   846: aload #8
    //   848: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   851: pop
    //   852: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   855: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   858: aload #11
    //   860: astore #8
    //   862: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   865: aload #8
    //   867: astore #8
    //   869: checkcast androidx/compose/foundation/layout/RowScope
    //   872: pop
    //   873: aload_0
    //   874: invokevirtual getPrivate : ()Z
    //   877: ifne -> 887
    //   880: aload_0
    //   881: invokevirtual getPinned : ()Z
    //   884: ifeq -> 996
    //   887: aload #8
    //   889: ldc -777286391
    //   891: invokeinterface startReplaceGroup : (I)V
    //   896: aload_0
    //   897: invokevirtual getPrivate : ()Z
    //   900: ifeq -> 916
    //   903: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   906: pop
    //   907: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   910: invokestatic getLock : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   913: goto -> 926
    //   916: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   919: pop
    //   920: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   923: invokestatic getPushPin : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   926: aload_0
    //   927: invokevirtual getPrivate : ()Z
    //   930: ifeq -> 938
    //   933: ldc 'Private tab'
    //   935: goto -> 940
    //   938: ldc 'Pinned tab'
    //   940: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   943: checkcast androidx/compose/ui/Modifier
    //   946: ldc 14.0
    //   948: invokestatic constructor-impl : (F)F
    //   951: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   954: lconst_0
    //   955: aload #8
    //   957: sipush #384
    //   960: bipush #8
    //   962: invokestatic Icon-ww6aTOc : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V
    //   965: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   968: checkcast androidx/compose/ui/Modifier
    //   971: ldc 4.0
    //   973: invokestatic constructor-impl : (F)F
    //   976: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   979: aload #8
    //   981: bipush #6
    //   983: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   986: aload #8
    //   988: invokeinterface endReplaceGroup : ()V
    //   993: goto -> 1012
    //   996: aload #8
    //   998: ldc -776975988
    //   1000: invokeinterface startReplaceGroup : (I)V
    //   1005: aload #8
    //   1007: invokeinterface endReplaceGroup : ()V
    //   1012: aload_0
    //   1013: invokevirtual getTitle : ()Ljava/lang/String;
    //   1016: astore #10
    //   1018: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   1021: pop
    //   1022: invokestatic access$getEllipsis$cp : ()I
    //   1025: istore #12
    //   1027: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1030: pop
    //   1031: aload #8
    //   1033: bipush #6
    //   1035: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1038: invokevirtual getLabelLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   1041: astore #13
    //   1043: aload #10
    //   1045: aconst_null
    //   1046: lconst_0
    //   1047: aconst_null
    //   1048: lconst_0
    //   1049: aconst_null
    //   1050: aconst_null
    //   1051: aconst_null
    //   1052: lconst_0
    //   1053: aconst_null
    //   1054: aconst_null
    //   1055: lconst_0
    //   1056: iload #12
    //   1058: iconst_0
    //   1059: iconst_1
    //   1060: iconst_0
    //   1061: aconst_null
    //   1062: aload #13
    //   1064: aload #8
    //   1066: iconst_0
    //   1067: sipush #24960
    //   1070: ldc 110590
    //   1072: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1075: aload #11
    //   1077: invokeinterface endNode : ()V
    //   1082: aload_1
    //   1083: ifnull -> 1171
    //   1086: aload #7
    //   1088: ldc 263876108
    //   1090: invokeinterface startReplaceGroup : (I)V
    //   1095: aload_1
    //   1096: astore #8
    //   1098: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   1101: pop
    //   1102: invokestatic access$getEllipsis$cp : ()I
    //   1105: istore #10
    //   1107: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1110: pop
    //   1111: aload #7
    //   1113: bipush #6
    //   1115: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1118: invokevirtual getLabelSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   1121: astore #11
    //   1123: aload #8
    //   1125: aconst_null
    //   1126: lconst_0
    //   1127: aconst_null
    //   1128: lconst_0
    //   1129: aconst_null
    //   1130: aconst_null
    //   1131: aconst_null
    //   1132: lconst_0
    //   1133: aconst_null
    //   1134: aconst_null
    //   1135: lconst_0
    //   1136: iload #10
    //   1138: iconst_0
    //   1139: iconst_1
    //   1140: iconst_0
    //   1141: aconst_null
    //   1142: aload #11
    //   1144: aload #7
    //   1146: bipush #14
    //   1148: iload #6
    //   1150: iconst_3
    //   1151: ishr
    //   1152: iand
    //   1153: sipush #24960
    //   1156: ldc 110590
    //   1158: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1161: aload #7
    //   1163: invokeinterface endReplaceGroup : ()V
    //   1168: goto -> 1187
    //   1171: aload #7
    //   1173: ldc 263989940
    //   1175: invokeinterface startReplaceGroup : (I)V
    //   1180: aload #7
    //   1182: invokeinterface endReplaceGroup : ()V
    //   1187: aload #7
    //   1189: invokeinterface endReplaceGroup : ()V
    //   1194: aload #9
    //   1196: invokeinterface endNode : ()V
    //   1201: goto -> 1211
    //   1204: aload #4
    //   1206: invokeinterface skipToGroupEnd : ()V
    //   1211: aload #4
    //   1213: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1218: dup
    //   1219: ifnull -> 1239
    //   1222: aload_0
    //   1223: aload_1
    //   1224: iload_2
    //   1225: aload_3
    //   1226: iload #5
    //   1228: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;I)Lkotlin/jvm/functions/Function2;
    //   1233: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1238: return
    //   1239: pop
    //   1240: return
  }
  
  private static final void WorkspaceTabMenu(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -70537859
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 719
    //   130: aload_0
    //   131: invokevirtual getId : ()Ljava/lang/String;
    //   134: astore #5
    //   136: aload_2
    //   137: astore #7
    //   139: aload_2
    //   140: aload #5
    //   142: invokeinterface changed : (Ljava/lang/Object;)Z
    //   147: istore #8
    //   149: aload #7
    //   151: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   156: astore #4
    //   158: iload #8
    //   160: ifne -> 175
    //   163: aload #4
    //   165: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   168: pop
    //   169: invokestatic getEmpty : ()Ljava/lang/Object;
    //   172: if_acmpne -> 200
    //   175: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   178: aconst_null
    //   179: iconst_2
    //   180: aconst_null
    //   181: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   184: astore #5
    //   186: aload #7
    //   188: aload #5
    //   190: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   195: aload #5
    //   197: goto -> 202
    //   200: aload #4
    //   202: checkcast androidx/compose/runtime/MutableState
    //   205: dup
    //   206: astore #6
    //   208: astore #4
    //   210: aload_2
    //   211: astore #8
    //   213: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   216: checkcast androidx/compose/ui/Modifier
    //   219: astore #5
    //   221: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   224: pop
    //   225: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   228: astore #6
    //   230: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   233: pop
    //   234: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   237: astore #7
    //   239: aload #6
    //   241: aload #7
    //   243: aload #8
    //   245: iconst_0
    //   246: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   249: astore #6
    //   251: aload #5
    //   253: astore #5
    //   255: aload #6
    //   257: astore #6
    //   259: aload #8
    //   261: dup
    //   262: astore #7
    //   264: iconst_0
    //   265: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   268: invokestatic hashCode : (J)I
    //   271: istore #8
    //   273: aload #7
    //   275: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   280: astore #9
    //   282: aload #7
    //   284: aload #5
    //   286: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   289: astore #5
    //   291: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   294: pop
    //   295: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   298: astore #10
    //   300: aload #7
    //   302: dup
    //   303: astore #7
    //   305: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   310: instanceof androidx/compose/runtime/Applier
    //   313: ifne -> 319
    //   316: invokestatic invalidApplier : ()V
    //   319: aload #7
    //   321: invokeinterface startReusableNode : ()V
    //   326: aload #7
    //   328: invokeinterface getInserting : ()Z
    //   333: ifeq -> 348
    //   336: aload #7
    //   338: aload #10
    //   340: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   345: goto -> 355
    //   348: aload #7
    //   350: invokeinterface useNode : ()V
    //   355: aload #7
    //   357: dup
    //   358: astore #10
    //   360: dup
    //   361: astore #10
    //   363: aload #6
    //   365: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   368: pop
    //   369: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   372: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   375: aload #10
    //   377: aload #9
    //   379: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   382: pop
    //   383: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   386: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   389: aload #10
    //   391: iload #8
    //   393: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   396: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   399: pop
    //   400: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   403: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   406: aload #10
    //   408: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   411: pop
    //   412: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   415: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   418: aload #10
    //   420: aload #5
    //   422: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   425: pop
    //   426: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   429: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   432: aload #7
    //   434: astore #5
    //   436: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   439: aload #5
    //   441: astore #5
    //   443: checkcast androidx/compose/foundation/layout/ColumnScope
    //   446: pop
    //   447: aload #5
    //   449: astore #6
    //   451: aload #5
    //   453: aload #4
    //   455: invokeinterface changed : (Ljava/lang/Object;)Z
    //   460: istore #8
    //   462: aload #6
    //   464: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   469: astore #9
    //   471: iload #8
    //   473: ifne -> 488
    //   476: aload #9
    //   478: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   481: pop
    //   482: invokestatic getEmpty : ()Ljava/lang/Object;
    //   485: if_acmpne -> 511
    //   488: aload #4
    //   490: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   495: astore #8
    //   497: aload #6
    //   499: aload #8
    //   501: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   506: aload #8
    //   508: goto -> 513
    //   511: aload #9
    //   513: checkcast kotlin/jvm/functions/Function0
    //   516: dup
    //   517: astore #6
    //   519: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   522: checkcast androidx/compose/ui/Modifier
    //   525: ldc 28.0
    //   527: invokestatic constructor-impl : (F)F
    //   530: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   533: iconst_0
    //   534: aconst_null
    //   535: aconst_null
    //   536: aconst_null
    //   537: ldc 1458425361
    //   539: iconst_1
    //   540: aload_0
    //   541: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function2;
    //   546: aload #5
    //   548: bipush #54
    //   550: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   553: checkcast kotlin/jvm/functions/Function2
    //   556: aload #5
    //   558: ldc 1572912
    //   560: bipush #60
    //   562: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   565: aload #4
    //   567: dup
    //   568: astore #6
    //   570: checkcast androidx/compose/runtime/State
    //   573: dup
    //   574: astore #6
    //   576: invokeinterface getValue : ()Ljava/lang/Object;
    //   581: checkcast java/lang/Boolean
    //   584: invokevirtual booleanValue : ()Z
    //   587: aload #5
    //   589: astore #6
    //   591: aload #5
    //   593: aload #4
    //   595: invokeinterface changed : (Ljava/lang/Object;)Z
    //   600: istore #8
    //   602: aload #6
    //   604: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   609: astore #9
    //   611: iload #8
    //   613: ifne -> 628
    //   616: aload #9
    //   618: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   621: pop
    //   622: invokestatic getEmpty : ()Ljava/lang/Object;
    //   625: if_acmpne -> 659
    //   628: istore #8
    //   630: aload #4
    //   632: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   637: astore #9
    //   639: iload #8
    //   641: aload #9
    //   643: astore #8
    //   645: aload #6
    //   647: aload #8
    //   649: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   654: aload #8
    //   656: goto -> 661
    //   659: aload #9
    //   661: checkcast kotlin/jvm/functions/Function0
    //   664: dup
    //   665: astore #6
    //   667: aconst_null
    //   668: lconst_0
    //   669: aconst_null
    //   670: aconst_null
    //   671: aconst_null
    //   672: lconst_0
    //   673: fconst_0
    //   674: fconst_0
    //   675: aconst_null
    //   676: ldc 1349273368
    //   678: iconst_1
    //   679: aload #4
    //   681: aload_0
    //   682: aload_1
    //   683: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   688: aload #5
    //   690: bipush #54
    //   692: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   695: checkcast kotlin/jvm/functions/Function3
    //   698: aload #5
    //   700: iconst_0
    //   701: bipush #48
    //   703: sipush #2044
    //   706: invokestatic DropdownMenu-IlH_yew : (ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   709: aload #7
    //   711: invokeinterface endNode : ()V
    //   716: goto -> 725
    //   719: aload_2
    //   720: invokeinterface skipToGroupEnd : ()V
    //   725: aload_2
    //   726: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   731: dup
    //   732: ifnull -> 749
    //   735: aload_0
    //   736: aload_1
    //   737: iload_3
    //   738: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   743: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   748: return
    //   749: pop
    //   750: return
  }
  
  private static final void withWorkspaceTabSelected(String paramString, DesktopBrowserController paramDesktopBrowserController, Function0<Unit> paramFunction0) {
    paramDesktopBrowserController.selectTab(paramString);
    if (Intrinsics.areEqual(((DesktopBrowserState)paramDesktopBrowserController.getState().getValue()).getSelectedTabId(), paramString))
      paramFunction0.invoke(); 
  }
  
  private static final void WorkspaceTabMenu$lambda$2(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$0$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, false, null, null, false, 15);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$1$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, false, null, null, false, 15);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$2$0(DesktopBrowserState paramDesktopBrowserState, boolean paramBoolean, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getTabs();
    Function1 function1 = (Function1)DesktopEditionSidebarKt$ForgeWorkspaceSidebar$1$3$1$1.INSTANCE;
    DesktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$1 desktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$1 = DesktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$2(function1, list) : null, new DesktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$3(desktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopEditionSidebarKt$ForgeWorkspaceSidebar$lambda$0$2$0$$inlined$items$default$4(list, paramDesktopBrowserState, paramBoolean, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$3$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$4$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.SETTINGS);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$5$0$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$0$5$1$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.SETTINGS);
    return Unit.INSTANCE;
  }
  
  private static final Unit ForgeWorkspaceSidebar$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    ForgeWorkspaceSidebar(paramDesktopBrowserState, paramDesktopBrowserController, paramInt1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTab$lambda$0$0(DesktopTab paramDesktopTab, boolean paramBoolean, SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setContentDescription(paramSemanticsPropertyReceiver, StringsKt.take(paramDesktopTab.getTitle(), 160));
    SemanticsPropertiesKt.setSelected(paramSemanticsPropertyReceiver, paramBoolean);
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTab$lambda$1$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab) {
    paramDesktopBrowserController.selectTab(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTab$lambda$2$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab) {
    paramDesktopBrowserController.closeTab(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTab$lambda$2$0$1(DesktopTab paramDesktopTab, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.getDefault()), "Close " + StringsKt.take(paramDesktopTab.getTitle(), 160), SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F)), 0L, paramComposer, 384, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTab$lambda$2(DesktopTab paramDesktopTab, String paramString, boolean paramBoolean, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: iload #5
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #5
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 492
    //   27: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   30: checkcast androidx/compose/ui/Modifier
    //   33: fconst_0
    //   34: iconst_1
    //   35: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   38: ldc 4.0
    //   40: invokestatic constructor-impl : (F)F
    //   43: ldc 4.0
    //   45: invokestatic constructor-impl : (F)F
    //   48: invokestatic padding-VpY3zN4 : (Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;
    //   51: astore #5
    //   53: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   56: pop
    //   57: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   60: astore #6
    //   62: aload #4
    //   64: astore #7
    //   66: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   69: pop
    //   70: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   73: dup
    //   74: astore #4
    //   76: aload #6
    //   78: aload #7
    //   80: bipush #48
    //   82: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   85: astore #4
    //   87: aload #5
    //   89: astore #5
    //   91: aload #4
    //   93: astore #4
    //   95: aload #7
    //   97: dup
    //   98: astore #6
    //   100: iconst_0
    //   101: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   104: invokestatic hashCode : (J)I
    //   107: istore #7
    //   109: aload #6
    //   111: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   116: astore #8
    //   118: aload #6
    //   120: aload #5
    //   122: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   125: astore #5
    //   127: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   130: pop
    //   131: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   134: astore #9
    //   136: aload #6
    //   138: dup
    //   139: astore #6
    //   141: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   146: instanceof androidx/compose/runtime/Applier
    //   149: ifne -> 155
    //   152: invokestatic invalidApplier : ()V
    //   155: aload #6
    //   157: invokeinterface startReusableNode : ()V
    //   162: aload #6
    //   164: invokeinterface getInserting : ()Z
    //   169: ifeq -> 184
    //   172: aload #6
    //   174: aload #9
    //   176: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   181: goto -> 191
    //   184: aload #6
    //   186: invokeinterface useNode : ()V
    //   191: aload #6
    //   193: dup
    //   194: astore #9
    //   196: dup
    //   197: astore #9
    //   199: aload #4
    //   201: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   204: pop
    //   205: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   208: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   211: aload #9
    //   213: aload #8
    //   215: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   218: pop
    //   219: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   222: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   225: aload #9
    //   227: iload #7
    //   229: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   232: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   235: pop
    //   236: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   239: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   242: aload #9
    //   244: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   247: pop
    //   248: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   251: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   254: aload #9
    //   256: aload #5
    //   258: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   261: pop
    //   262: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   265: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   268: aload #6
    //   270: astore #4
    //   272: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   275: aload #4
    //   277: astore #4
    //   279: checkcast androidx/compose/foundation/layout/RowScope
    //   282: astore #5
    //   284: aload_0
    //   285: aload_1
    //   286: iload_2
    //   287: aload #5
    //   289: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   292: checkcast androidx/compose/ui/Modifier
    //   295: fconst_1
    //   296: iconst_0
    //   297: iconst_2
    //   298: aconst_null
    //   299: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   302: aload #4
    //   304: getstatic com/aibrowser/desktop/model/DesktopTab.$stable : I
    //   307: invokestatic WorkspaceTabLabel : (Lcom/aibrowser/desktop/model/DesktopTab;Ljava/lang/String;ZLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   310: aload_0
    //   311: aload_3
    //   312: aload #4
    //   314: getstatic com/aibrowser/desktop/model/DesktopTab.$stable : I
    //   317: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   320: iconst_3
    //   321: ishl
    //   322: ior
    //   323: invokestatic WorkspaceTabMenu : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   326: iload_2
    //   327: ifne -> 466
    //   330: aload #4
    //   332: ldc 261497218
    //   334: invokeinterface startReplaceGroup : (I)V
    //   339: aload #4
    //   341: astore_1
    //   342: aload #4
    //   344: aload_3
    //   345: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   350: aload #4
    //   352: aload_0
    //   353: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   358: ior
    //   359: istore_2
    //   360: aload_1
    //   361: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   366: astore #5
    //   368: iload_2
    //   369: ifne -> 384
    //   372: aload #5
    //   374: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   377: pop
    //   378: invokestatic getEmpty : ()Ljava/lang/Object;
    //   381: if_acmpne -> 403
    //   384: aload_3
    //   385: aload_0
    //   386: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function0;
    //   391: astore_2
    //   392: aload_1
    //   393: aload_2
    //   394: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   399: aload_2
    //   400: goto -> 405
    //   403: aload #5
    //   405: checkcast kotlin/jvm/functions/Function0
    //   408: dup
    //   409: astore_1
    //   410: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   413: checkcast androidx/compose/ui/Modifier
    //   416: ldc 28.0
    //   418: invokestatic constructor-impl : (F)F
    //   421: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   424: iconst_0
    //   425: aconst_null
    //   426: aconst_null
    //   427: aconst_null
    //   428: ldc -1268499179
    //   430: iconst_1
    //   431: aload_0
    //   432: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function2;
    //   437: aload #4
    //   439: bipush #54
    //   441: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   444: checkcast kotlin/jvm/functions/Function2
    //   447: aload #4
    //   449: ldc 1572912
    //   451: bipush #60
    //   453: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   456: aload #4
    //   458: invokeinterface endReplaceGroup : ()V
    //   463: goto -> 482
    //   466: aload #4
    //   468: ldc 261716326
    //   470: invokeinterface startReplaceGroup : (I)V
    //   475: aload #4
    //   477: invokeinterface endReplaceGroup : ()V
    //   482: aload #6
    //   484: invokeinterface endNode : ()V
    //   489: goto -> 499
    //   492: aload #4
    //   494: invokeinterface skipToGroupEnd : ()V
    //   499: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   502: areturn
  }
  
  private static final Unit WorkspaceTab$lambda$3(DesktopTab paramDesktopTab, boolean paramBoolean1, String paramString, boolean paramBoolean2, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    WorkspaceTab(paramDesktopTab, paramBoolean1, paramString, paramBoolean2, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabLabel$lambda$1(DesktopTab paramDesktopTab, String paramString, boolean paramBoolean, Modifier paramModifier, int paramInt1, Composer paramComposer, int paramInt2) {
    WorkspaceTabLabel(paramDesktopTab, paramString, paramBoolean, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$0$0(MutableState<Boolean> paramMutableState) {
    WorkspaceTabMenu$lambda$2(paramMutableState, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$1(DesktopTab paramDesktopTab, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(MoreVertKt.getMoreVert(Icons.getDefault()), "Tab options: " + StringsKt.take(paramDesktopTab.getTitle(), 160), SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F)), 0L, paramComposer, 384, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$2$0(MutableState<Boolean> paramMutableState) {
    WorkspaceTabMenu$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3$0(DesktopTab paramDesktopTab, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramDesktopTab.getPinned() ? "Unpin tab" : "Pin tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3$1$0(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    WorkspaceTabMenu$lambda$2(paramMutableState, false);
    withWorkspaceTabSelected(paramDesktopTab.getId(), paramDesktopBrowserController, new DesktopEditionSidebarKt$WorkspaceTabMenu$1$4$2$1$1(paramDesktopBrowserController));
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3$2$0$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.TABS);
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3$2$0(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    WorkspaceTabMenu$lambda$2(paramMutableState, false);
    withWorkspaceTabSelected(paramDesktopTab.getId(), paramDesktopBrowserController, paramDesktopBrowserController::WorkspaceTabMenu$lambda$3$3$2$0$0);
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3$3$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab, MutableState<Boolean> paramMutableState) {
    WorkspaceTabMenu$lambda$2(paramMutableState, false);
    paramDesktopBrowserController.closeTab(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit WorkspaceTabMenu$lambda$3$3(MutableState paramMutableState, DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$DropdownMenu'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload #4
    //   8: iload #5
    //   10: bipush #17
    //   12: iand
    //   13: bipush #16
    //   15: if_icmpeq -> 22
    //   18: iconst_1
    //   19: goto -> 23
    //   22: iconst_0
    //   23: iload #5
    //   25: iconst_1
    //   26: iand
    //   27: invokeinterface shouldExecute : (ZI)Z
    //   32: ifeq -> 395
    //   35: ldc 1210647880
    //   37: iconst_1
    //   38: aload_1
    //   39: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function2;
    //   44: aload #4
    //   46: bipush #54
    //   48: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   51: checkcast kotlin/jvm/functions/Function2
    //   54: aload #4
    //   56: astore_3
    //   57: aload #4
    //   59: aload_0
    //   60: invokeinterface changed : (Ljava/lang/Object;)Z
    //   65: aload #4
    //   67: aload_1
    //   68: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   73: ior
    //   74: aload #4
    //   76: aload_2
    //   77: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   82: ior
    //   83: istore #5
    //   85: aload_3
    //   86: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   91: astore #6
    //   93: iload #5
    //   95: ifne -> 110
    //   98: aload #6
    //   100: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   103: pop
    //   104: invokestatic getEmpty : ()Ljava/lang/Object;
    //   107: if_acmpne -> 138
    //   110: astore #5
    //   112: aload_1
    //   113: aload_2
    //   114: aload_0
    //   115: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   120: aload #5
    //   122: swap
    //   123: astore #5
    //   125: aload_3
    //   126: aload #5
    //   128: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   133: aload #5
    //   135: goto -> 140
    //   138: aload #6
    //   140: checkcast kotlin/jvm/functions/Function0
    //   143: dup
    //   144: astore_3
    //   145: aconst_null
    //   146: aconst_null
    //   147: aconst_null
    //   148: iconst_0
    //   149: aconst_null
    //   150: aconst_null
    //   151: aconst_null
    //   152: aload #4
    //   154: bipush #6
    //   156: sipush #508
    //   159: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   162: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   165: pop
    //   166: invokestatic getLambda$484003889$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   169: aload #4
    //   171: astore_3
    //   172: aload #4
    //   174: aload_0
    //   175: invokeinterface changed : (Ljava/lang/Object;)Z
    //   180: aload #4
    //   182: aload_1
    //   183: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   188: ior
    //   189: aload #4
    //   191: aload_2
    //   192: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   197: ior
    //   198: istore #5
    //   200: aload_3
    //   201: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   206: astore #6
    //   208: iload #5
    //   210: ifne -> 225
    //   213: aload #6
    //   215: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   218: pop
    //   219: invokestatic getEmpty : ()Ljava/lang/Object;
    //   222: if_acmpne -> 253
    //   225: astore #5
    //   227: aload_1
    //   228: aload_2
    //   229: aload_0
    //   230: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   235: aload #5
    //   237: swap
    //   238: astore #5
    //   240: aload_3
    //   241: aload #5
    //   243: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   248: aload #5
    //   250: goto -> 255
    //   253: aload #6
    //   255: checkcast kotlin/jvm/functions/Function0
    //   258: dup
    //   259: astore_3
    //   260: aconst_null
    //   261: aconst_null
    //   262: aconst_null
    //   263: iconst_0
    //   264: aconst_null
    //   265: aconst_null
    //   266: aconst_null
    //   267: aload #4
    //   269: bipush #6
    //   271: sipush #508
    //   274: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   277: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionSidebarKt;
    //   280: pop
    //   281: invokestatic getLambda$1385071824$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   284: aload #4
    //   286: astore_3
    //   287: aload #4
    //   289: aload_0
    //   290: invokeinterface changed : (Ljava/lang/Object;)Z
    //   295: aload #4
    //   297: aload_2
    //   298: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   303: ior
    //   304: aload #4
    //   306: aload_1
    //   307: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   312: ior
    //   313: istore #5
    //   315: aload_3
    //   316: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   321: astore #6
    //   323: iload #5
    //   325: ifne -> 340
    //   328: aload #6
    //   330: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   333: pop
    //   334: invokestatic getEmpty : ()Ljava/lang/Object;
    //   337: if_acmpne -> 368
    //   340: astore #5
    //   342: aload_2
    //   343: aload_1
    //   344: aload_0
    //   345: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   350: aload #5
    //   352: swap
    //   353: astore #5
    //   355: aload_3
    //   356: aload #5
    //   358: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   363: aload #5
    //   365: goto -> 370
    //   368: aload #6
    //   370: checkcast kotlin/jvm/functions/Function0
    //   373: dup
    //   374: astore_3
    //   375: aconst_null
    //   376: aconst_null
    //   377: aconst_null
    //   378: iconst_0
    //   379: aconst_null
    //   380: aconst_null
    //   381: aconst_null
    //   382: aload #4
    //   384: bipush #6
    //   386: sipush #508
    //   389: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   392: goto -> 402
    //   395: aload #4
    //   397: invokeinterface skipToGroupEnd : ()V
    //   402: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   405: areturn
  }
  
  private static final Unit WorkspaceTabMenu$lambda$4(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    WorkspaceTabMenu(paramDesktopTab, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionSidebarKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */