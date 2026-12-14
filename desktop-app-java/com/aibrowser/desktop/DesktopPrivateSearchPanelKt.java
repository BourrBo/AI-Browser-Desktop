package com.aibrowser.desktop;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.search.DesktopSafeSearchLevel;
import com.aibrowser.desktop.search.DesktopSearchCategory;
import com.aibrowser.desktop.search.DesktopSearchLanguage;
import com.aibrowser.desktop.search.DesktopSearchTimeRange;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000B\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\006\n\002\020\016\n\000\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\005\n\002\020 \n\002\b\006\n\002\020\013\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\032'\020\013\032\0020\0012\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\f\032K\020\r\032\0020\0012\006\020\002\032\0020\0032\006\020\016\032\0020\0172\022\020\020\032\016\022\004\022\0020\017\022\004\022\0020\0010\0212\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\022\032'\020\023\032\0020\0012\006\020\024\032\0020\017H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\025\0329\020\026\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\0052\b\b\002\020\027\032\0020\030H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\031\032c\020\032\032\0020\001\"\004\b\000\020\0332\006\020\034\032\0020\0172\f\020\035\032\b\022\004\022\002H\0330\0362\022\020\037\032\016\022\004\022\002H\033\022\004\022\0020\0170\0212\022\020 \032\016\022\004\022\002H\033\022\004\022\0020\0010\021H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020!¨\006\"²\006\n\020#\032\0020\017X\002²\006\n\020\016\032\0020\017X\002²\006\n\020$\032\0020%X\002"}, d2 = {"DesktopPrivateSearchPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "SearchPageHeader", "(Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "SearchFilters", "domain", "", "onDomainChange", "Lkotlin/Function1;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "SearchError", "message", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "SearchResultList", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SearchFilterMenu", "T", "label", "values", "", "valueLabel", "onSelect", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "AI Browser:desktop-app", "query", "expanded", ""})
public final class DesktopPrivateSearchPanelKt {
  public static final void DesktopPrivateSearchPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -417433006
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
    //   139: ifeq -> 1904
    //   142: aload_0
    //   143: invokevirtual getPrivateSearchQuery : ()Ljava/lang/String;
    //   146: astore #6
    //   148: aload_2
    //   149: astore #8
    //   151: aload_2
    //   152: aload #6
    //   154: invokeinterface changed : (Ljava/lang/Object;)Z
    //   159: istore #6
    //   161: aload #8
    //   163: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   168: astore #5
    //   170: iload #6
    //   172: ifne -> 187
    //   175: aload #5
    //   177: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   180: pop
    //   181: invokestatic getEmpty : ()Ljava/lang/Object;
    //   184: if_acmpne -> 213
    //   187: aload_0
    //   188: invokevirtual getPrivateSearchQuery : ()Ljava/lang/String;
    //   191: aconst_null
    //   192: iconst_2
    //   193: aconst_null
    //   194: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   197: astore #7
    //   199: aload #8
    //   201: aload #7
    //   203: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   208: aload #7
    //   210: goto -> 215
    //   213: aload #5
    //   215: checkcast androidx/compose/runtime/MutableState
    //   218: dup
    //   219: astore #7
    //   221: astore #5
    //   223: aload_0
    //   224: invokevirtual getPrivateSearchDomain : ()Ljava/lang/String;
    //   227: astore #7
    //   229: aload_2
    //   230: astore #6
    //   232: aload_2
    //   233: aload #7
    //   235: invokeinterface changed : (Ljava/lang/Object;)Z
    //   240: istore #9
    //   242: aload #6
    //   244: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   249: astore #7
    //   251: iload #9
    //   253: ifne -> 268
    //   256: aload #7
    //   258: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   261: pop
    //   262: invokestatic getEmpty : ()Ljava/lang/Object;
    //   265: if_acmpne -> 301
    //   268: aload_0
    //   269: invokevirtual getPrivateSearchDomain : ()Ljava/lang/String;
    //   272: dup
    //   273: ifnonnull -> 279
    //   276: pop
    //   277: ldc ''
    //   279: aconst_null
    //   280: iconst_2
    //   281: aconst_null
    //   282: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   285: astore #8
    //   287: aload #6
    //   289: aload #8
    //   291: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   296: aload #8
    //   298: goto -> 303
    //   301: aload #7
    //   303: checkcast androidx/compose/runtime/MutableState
    //   306: dup
    //   307: astore #8
    //   309: astore #6
    //   311: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   314: checkcast androidx/compose/ui/Modifier
    //   317: fconst_0
    //   318: iconst_1
    //   319: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   322: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   325: pop
    //   326: aload_2
    //   327: bipush #6
    //   329: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   332: invokevirtual getBackground-0d7_KjU : ()J
    //   335: aconst_null
    //   336: iconst_2
    //   337: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   340: ldc 24.0
    //   342: invokestatic constructor-impl : (F)F
    //   345: ldc 18.0
    //   347: invokestatic constructor-impl : (F)F
    //   350: invokestatic padding-VpY3zN4 : (Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;
    //   353: astore #7
    //   355: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   358: pop
    //   359: invokestatic getTopCenter : ()Landroidx/compose/ui/Alignment;
    //   362: astore #8
    //   364: aload_2
    //   365: astore #9
    //   367: aload #8
    //   369: iconst_0
    //   370: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   373: astore #8
    //   375: aload #7
    //   377: astore #7
    //   379: aload #8
    //   381: astore #8
    //   383: aload #9
    //   385: dup
    //   386: astore #9
    //   388: iconst_0
    //   389: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   392: invokestatic hashCode : (J)I
    //   395: istore #10
    //   397: aload #9
    //   399: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   404: astore #11
    //   406: aload #9
    //   408: aload #7
    //   410: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   413: astore #7
    //   415: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   418: pop
    //   419: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   422: astore #12
    //   424: aload #9
    //   426: dup
    //   427: astore #9
    //   429: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   434: instanceof androidx/compose/runtime/Applier
    //   437: ifne -> 443
    //   440: invokestatic invalidApplier : ()V
    //   443: aload #9
    //   445: invokeinterface startReusableNode : ()V
    //   450: aload #9
    //   452: invokeinterface getInserting : ()Z
    //   457: ifeq -> 472
    //   460: aload #9
    //   462: aload #12
    //   464: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   469: goto -> 479
    //   472: aload #9
    //   474: invokeinterface useNode : ()V
    //   479: aload #9
    //   481: dup
    //   482: astore #75
    //   484: dup
    //   485: astore #12
    //   487: aload #8
    //   489: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   492: pop
    //   493: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   496: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   499: aload #12
    //   501: aload #11
    //   503: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   506: pop
    //   507: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   510: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   513: aload #12
    //   515: iload #10
    //   517: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   520: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   523: pop
    //   524: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   527: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   530: aload #12
    //   532: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   535: pop
    //   536: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   539: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   542: aload #12
    //   544: aload #7
    //   546: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   549: pop
    //   550: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   553: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   556: aload #9
    //   558: astore #7
    //   560: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   563: aload #7
    //   565: astore #7
    //   567: checkcast androidx/compose/foundation/layout/BoxScope
    //   570: pop
    //   571: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   574: checkcast androidx/compose/ui/Modifier
    //   577: fconst_0
    //   578: iconst_1
    //   579: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   582: fconst_0
    //   583: ldc 1180.0
    //   585: invokestatic constructor-impl : (F)F
    //   588: iconst_1
    //   589: invokestatic widthIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   592: astore #8
    //   594: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   597: pop
    //   598: ldc 10.0
    //   600: invokestatic constructor-impl : (F)F
    //   603: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   606: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   609: astore #10
    //   611: aload #7
    //   613: astore #11
    //   615: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   618: pop
    //   619: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   622: astore #7
    //   624: aload #10
    //   626: aload #7
    //   628: aload #11
    //   630: bipush #6
    //   632: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   635: astore #7
    //   637: aload #8
    //   639: astore #8
    //   641: aload #7
    //   643: astore #7
    //   645: aload #11
    //   647: dup
    //   648: astore #10
    //   650: iconst_0
    //   651: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   654: invokestatic hashCode : (J)I
    //   657: istore #11
    //   659: aload #10
    //   661: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   666: astore #12
    //   668: aload #10
    //   670: aload #8
    //   672: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   675: astore #8
    //   677: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   680: pop
    //   681: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   684: astore #13
    //   686: aload #10
    //   688: dup
    //   689: astore #10
    //   691: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   696: instanceof androidx/compose/runtime/Applier
    //   699: ifne -> 705
    //   702: invokestatic invalidApplier : ()V
    //   705: aload #10
    //   707: invokeinterface startReusableNode : ()V
    //   712: aload #10
    //   714: invokeinterface getInserting : ()Z
    //   719: ifeq -> 734
    //   722: aload #10
    //   724: aload #13
    //   726: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   731: goto -> 741
    //   734: aload #10
    //   736: invokeinterface useNode : ()V
    //   741: aload #10
    //   743: dup
    //   744: astore #75
    //   746: dup
    //   747: astore #13
    //   749: aload #7
    //   751: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   754: pop
    //   755: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   758: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   761: aload #13
    //   763: aload #12
    //   765: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   768: pop
    //   769: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   772: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   775: aload #13
    //   777: iload #11
    //   779: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   782: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   785: pop
    //   786: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   789: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   792: aload #13
    //   794: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   797: pop
    //   798: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   801: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   804: aload #13
    //   806: aload #8
    //   808: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   811: pop
    //   812: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   815: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   818: aload #10
    //   820: astore #7
    //   822: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   825: aload #7
    //   827: astore #7
    //   829: checkcast androidx/compose/foundation/layout/ColumnScope
    //   832: astore #8
    //   834: aload_1
    //   835: aload #7
    //   837: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   840: bipush #14
    //   842: iload #4
    //   844: iconst_3
    //   845: ishr
    //   846: iand
    //   847: ior
    //   848: invokestatic SearchPageHeader : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   851: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   854: checkcast androidx/compose/ui/Modifier
    //   857: fconst_0
    //   858: iconst_1
    //   859: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   862: ldc 22.0
    //   864: invokestatic constructor-impl : (F)F
    //   867: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   870: checkcast androidx/compose/ui/graphics/Shape
    //   873: lconst_0
    //   874: lconst_0
    //   875: ldc 3.0
    //   877: invokestatic constructor-impl : (F)F
    //   880: fconst_0
    //   881: aconst_null
    //   882: ldc -1740609303
    //   884: iconst_1
    //   885: aload #5
    //   887: aload_1
    //   888: aload_0
    //   889: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function2;
    //   894: aload #7
    //   896: bipush #54
    //   898: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   901: checkcast kotlin/jvm/functions/Function2
    //   904: aload #7
    //   906: ldc 12607494
    //   908: bipush #108
    //   910: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   913: aload_0
    //   914: invokevirtual getPrivateSearchSuggestions : ()Ljava/util/List;
    //   917: checkcast java/util/Collection
    //   920: invokeinterface isEmpty : ()Z
    //   925: ifne -> 932
    //   928: iconst_1
    //   929: goto -> 933
    //   932: iconst_0
    //   933: ifeq -> 1446
    //   936: aload #7
    //   938: ldc -8904968
    //   940: invokeinterface startReplaceGroup : (I)V
    //   945: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   948: checkcast androidx/compose/ui/Modifier
    //   951: fconst_0
    //   952: iconst_1
    //   953: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   956: iconst_0
    //   957: aload #7
    //   959: iconst_0
    //   960: iconst_1
    //   961: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   964: iconst_0
    //   965: aconst_null
    //   966: iconst_0
    //   967: bipush #14
    //   969: invokestatic horizontalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   972: astore #11
    //   974: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   977: pop
    //   978: ldc 4.0
    //   980: invokestatic constructor-impl : (F)F
    //   983: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   986: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   989: astore #12
    //   991: aload #7
    //   993: astore #14
    //   995: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   998: pop
    //   999: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   1002: astore #13
    //   1004: aload #12
    //   1006: aload #13
    //   1008: aload #14
    //   1010: bipush #6
    //   1012: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1015: astore #12
    //   1017: aload #11
    //   1019: astore #11
    //   1021: aload #12
    //   1023: astore #12
    //   1025: aload #14
    //   1027: dup
    //   1028: astore #13
    //   1030: iconst_0
    //   1031: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1034: invokestatic hashCode : (J)I
    //   1037: istore #14
    //   1039: aload #13
    //   1041: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1046: astore #15
    //   1048: aload #13
    //   1050: aload #11
    //   1052: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1055: astore #11
    //   1057: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1060: pop
    //   1061: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1064: astore #16
    //   1066: aload #13
    //   1068: dup
    //   1069: astore #13
    //   1071: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1076: instanceof androidx/compose/runtime/Applier
    //   1079: ifne -> 1085
    //   1082: invokestatic invalidApplier : ()V
    //   1085: aload #13
    //   1087: invokeinterface startReusableNode : ()V
    //   1092: aload #13
    //   1094: invokeinterface getInserting : ()Z
    //   1099: ifeq -> 1114
    //   1102: aload #13
    //   1104: aload #16
    //   1106: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1111: goto -> 1121
    //   1114: aload #13
    //   1116: invokeinterface useNode : ()V
    //   1121: aload #13
    //   1123: dup
    //   1124: astore #75
    //   1126: dup
    //   1127: astore #16
    //   1129: aload #12
    //   1131: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1134: pop
    //   1135: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1138: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1141: aload #16
    //   1143: aload #15
    //   1145: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1148: pop
    //   1149: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1152: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1155: aload #16
    //   1157: iload #14
    //   1159: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1162: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1165: pop
    //   1166: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1169: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1172: aload #16
    //   1174: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1177: pop
    //   1178: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1181: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1184: aload #16
    //   1186: aload #11
    //   1188: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1191: pop
    //   1192: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1195: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1198: aload #13
    //   1200: astore #11
    //   1202: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1205: aload #11
    //   1207: astore #11
    //   1209: checkcast androidx/compose/foundation/layout/RowScope
    //   1212: pop
    //   1213: aload #11
    //   1215: ldc 1057202287
    //   1217: invokeinterface startReplaceGroup : (I)V
    //   1222: aload_0
    //   1223: invokevirtual getPrivateSearchSuggestions : ()Ljava/util/List;
    //   1226: checkcast java/lang/Iterable
    //   1229: dup
    //   1230: astore #12
    //   1232: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1237: astore #12
    //   1239: aload #12
    //   1241: invokeinterface hasNext : ()Z
    //   1246: ifeq -> 1422
    //   1249: aload #12
    //   1251: invokeinterface next : ()Ljava/lang/Object;
    //   1256: dup
    //   1257: astore #14
    //   1259: checkcast java/lang/String
    //   1262: astore #14
    //   1264: aload #11
    //   1266: astore #15
    //   1268: aload_2
    //   1269: aload #5
    //   1271: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1276: aload_2
    //   1277: aload #14
    //   1279: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1284: ior
    //   1285: iload #4
    //   1287: bipush #112
    //   1289: iand
    //   1290: bipush #32
    //   1292: if_icmpeq -> 1313
    //   1295: iload #4
    //   1297: bipush #64
    //   1299: iand
    //   1300: ifeq -> 1317
    //   1303: aload_2
    //   1304: aload_1
    //   1305: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1310: ifeq -> 1317
    //   1313: iconst_1
    //   1314: goto -> 1318
    //   1317: iconst_0
    //   1318: ior
    //   1319: istore #64
    //   1321: aload #15
    //   1323: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1328: astore #65
    //   1330: iload #64
    //   1332: ifne -> 1347
    //   1335: aload #65
    //   1337: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1340: pop
    //   1341: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1344: if_acmpne -> 1373
    //   1347: aload #14
    //   1349: aload_1
    //   1350: aload #5
    //   1352: <illegal opcode> invoke : (Ljava/lang/String;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   1357: astore #66
    //   1359: aload #15
    //   1361: aload #66
    //   1363: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1368: aload #66
    //   1370: goto -> 1375
    //   1373: aload #65
    //   1375: checkcast kotlin/jvm/functions/Function0
    //   1378: dup
    //   1379: astore #67
    //   1381: aconst_null
    //   1382: iconst_0
    //   1383: aconst_null
    //   1384: aconst_null
    //   1385: aconst_null
    //   1386: aconst_null
    //   1387: aconst_null
    //   1388: aconst_null
    //   1389: ldc 850896768
    //   1391: iconst_1
    //   1392: aload #14
    //   1394: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function3;
    //   1399: aload #11
    //   1401: bipush #54
    //   1403: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1406: checkcast kotlin/jvm/functions/Function3
    //   1409: aload #11
    //   1411: ldc 805306368
    //   1413: sipush #510
    //   1416: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1419: goto -> 1239
    //   1422: aload #11
    //   1424: invokeinterface endReplaceGroup : ()V
    //   1429: aload #13
    //   1431: invokeinterface endNode : ()V
    //   1436: aload #7
    //   1438: invokeinterface endReplaceGroup : ()V
    //   1443: goto -> 1462
    //   1446: aload #7
    //   1448: ldc -8386028
    //   1450: invokeinterface startReplaceGroup : (I)V
    //   1455: aload #7
    //   1457: invokeinterface endReplaceGroup : ()V
    //   1462: aload_0
    //   1463: aload #6
    //   1465: dup
    //   1466: astore #73
    //   1468: checkcast androidx/compose/runtime/State
    //   1471: dup
    //   1472: astore #74
    //   1474: invokeinterface getValue : ()Ljava/lang/Object;
    //   1479: checkcast java/lang/String
    //   1482: aload #7
    //   1484: astore #12
    //   1486: aload #7
    //   1488: aload #6
    //   1490: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1495: istore #13
    //   1497: aload #12
    //   1499: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1504: astore #5
    //   1506: iload #13
    //   1508: ifne -> 1523
    //   1511: aload #5
    //   1513: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1516: pop
    //   1517: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1520: if_acmpne -> 1558
    //   1523: astore #68
    //   1525: astore #69
    //   1527: aload #6
    //   1529: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   1534: astore #70
    //   1536: aload #69
    //   1538: aload #68
    //   1540: aload #70
    //   1542: astore #11
    //   1544: aload #12
    //   1546: aload #11
    //   1548: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1553: aload #11
    //   1555: goto -> 1560
    //   1558: aload #5
    //   1560: checkcast kotlin/jvm/functions/Function1
    //   1563: dup
    //   1564: astore #11
    //   1566: aload_1
    //   1567: aload #7
    //   1569: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   1572: bipush #14
    //   1574: iload #4
    //   1576: iand
    //   1577: ior
    //   1578: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   1581: bipush #9
    //   1583: ishl
    //   1584: ior
    //   1585: sipush #7168
    //   1588: iload #4
    //   1590: bipush #6
    //   1592: ishl
    //   1593: iand
    //   1594: ior
    //   1595: invokestatic SearchFilters : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   1598: aload_0
    //   1599: invokevirtual getPrivateSearchLoading : ()Z
    //   1602: ifeq -> 1648
    //   1605: aload #7
    //   1607: ldc -970098114
    //   1609: invokeinterface startReplaceGroup : (I)V
    //   1614: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1617: checkcast androidx/compose/ui/Modifier
    //   1620: fconst_0
    //   1621: iconst_1
    //   1622: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1625: lconst_0
    //   1626: lconst_0
    //   1627: iconst_0
    //   1628: fconst_0
    //   1629: aload #7
    //   1631: bipush #6
    //   1633: bipush #30
    //   1635: invokestatic LinearProgressIndicator-rIrjwxo : (Landroidx/compose/ui/Modifier;JJIFLandroidx/compose/runtime/Composer;II)V
    //   1638: aload #7
    //   1640: invokeinterface endReplaceGroup : ()V
    //   1645: goto -> 1664
    //   1648: aload #7
    //   1650: ldc -8224332
    //   1652: invokeinterface startReplaceGroup : (I)V
    //   1657: aload #7
    //   1659: invokeinterface endReplaceGroup : ()V
    //   1664: aload_0
    //   1665: invokevirtual getPrivateSearchError : ()Ljava/lang/String;
    //   1668: dup
    //   1669: astore #11
    //   1671: ifnonnull -> 1693
    //   1674: aload #7
    //   1676: ldc -8184560
    //   1678: invokeinterface startReplaceGroup : (I)V
    //   1683: aload #7
    //   1685: invokeinterface endReplaceGroup : ()V
    //   1690: goto -> 1728
    //   1693: aload #7
    //   1695: ldc -8184559
    //   1697: invokeinterface startReplaceGroup : (I)V
    //   1702: aload #11
    //   1704: dup
    //   1705: astore #13
    //   1707: aload #7
    //   1709: iconst_0
    //   1710: invokestatic SearchError : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   1713: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1716: pop
    //   1717: aload #7
    //   1719: invokeinterface endReplaceGroup : ()V
    //   1724: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1727: pop
    //   1728: aload_0
    //   1729: invokevirtual getPrivateSearchUnavailableEngines : ()I
    //   1732: ifle -> 1827
    //   1735: aload #7
    //   1737: ldc -8064992
    //   1739: invokeinterface startReplaceGroup : (I)V
    //   1744: aload_0
    //   1745: invokevirtual getPrivateSearchUnavailableEngines : ()I
    //   1748: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   1753: astore #11
    //   1755: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1758: pop
    //   1759: aload #7
    //   1761: bipush #6
    //   1763: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1766: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   1769: astore #12
    //   1771: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1774: pop
    //   1775: aload #7
    //   1777: bipush #6
    //   1779: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   1782: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   1785: lstore #71
    //   1787: aload #11
    //   1789: aconst_null
    //   1790: lload #71
    //   1792: aconst_null
    //   1793: lconst_0
    //   1794: aconst_null
    //   1795: aconst_null
    //   1796: aconst_null
    //   1797: lconst_0
    //   1798: aconst_null
    //   1799: aconst_null
    //   1800: lconst_0
    //   1801: iconst_0
    //   1802: iconst_0
    //   1803: iconst_0
    //   1804: iconst_0
    //   1805: aconst_null
    //   1806: aload #12
    //   1808: aload #7
    //   1810: iconst_0
    //   1811: iconst_0
    //   1812: ldc 131066
    //   1814: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1817: aload #7
    //   1819: invokeinterface endReplaceGroup : ()V
    //   1824: goto -> 1843
    //   1827: aload #7
    //   1829: ldc -7785868
    //   1831: invokeinterface startReplaceGroup : (I)V
    //   1836: aload #7
    //   1838: invokeinterface endReplaceGroup : ()V
    //   1843: aload_0
    //   1844: aload_1
    //   1845: aload #8
    //   1847: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1850: checkcast androidx/compose/ui/Modifier
    //   1853: fconst_1
    //   1854: iconst_0
    //   1855: iconst_2
    //   1856: aconst_null
    //   1857: invokestatic weight$default : (Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1860: aload #7
    //   1862: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   1865: bipush #14
    //   1867: iload #4
    //   1869: iand
    //   1870: ior
    //   1871: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   1874: iconst_3
    //   1875: ishl
    //   1876: ior
    //   1877: bipush #112
    //   1879: iload #4
    //   1881: iand
    //   1882: ior
    //   1883: iconst_0
    //   1884: invokestatic SearchResultList : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    //   1887: aload #10
    //   1889: invokeinterface endNode : ()V
    //   1894: aload #9
    //   1896: invokeinterface endNode : ()V
    //   1901: goto -> 1910
    //   1904: aload_2
    //   1905: invokeinterface skipToGroupEnd : ()V
    //   1910: aload_2
    //   1911: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1916: dup
    //   1917: ifnull -> 1934
    //   1920: aload_0
    //   1921: aload_1
    //   1922: iload_3
    //   1923: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1928: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1933: return
    //   1934: pop
    //   1935: return
  }
  
  private static final void SearchPageHeader(DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -456387324
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_1
    //   9: iload_2
    //   10: istore_3
    //   11: iload_2
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 53
    //   18: iload_3
    //   19: iload_2
    //   20: bipush #8
    //   22: iand
    //   23: ifne -> 36
    //   26: aload_1
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: goto -> 43
    //   36: aload_1
    //   37: aload_0
    //   38: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   43: ifeq -> 50
    //   46: iconst_4
    //   47: goto -> 51
    //   50: iconst_2
    //   51: ior
    //   52: istore_3
    //   53: aload_1
    //   54: iload_3
    //   55: iconst_3
    //   56: iand
    //   57: iconst_2
    //   58: if_icmpeq -> 65
    //   61: iconst_1
    //   62: goto -> 66
    //   65: iconst_0
    //   66: iload_3
    //   67: iconst_1
    //   68: iand
    //   69: invokeinterface shouldExecute : (ZI)Z
    //   74: ifeq -> 884
    //   77: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   80: checkcast androidx/compose/ui/Modifier
    //   83: fconst_0
    //   84: iconst_1
    //   85: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   88: astore #4
    //   90: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   93: pop
    //   94: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   97: astore #6
    //   99: aload_1
    //   100: astore #7
    //   102: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   105: pop
    //   106: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   109: dup
    //   110: astore #5
    //   112: aload #6
    //   114: aload #7
    //   116: bipush #48
    //   118: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   121: astore #5
    //   123: aload #4
    //   125: astore #4
    //   127: aload #5
    //   129: astore #5
    //   131: aload #7
    //   133: dup
    //   134: astore #6
    //   136: iconst_0
    //   137: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   140: invokestatic hashCode : (J)I
    //   143: istore #7
    //   145: aload #6
    //   147: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   152: astore #8
    //   154: aload #6
    //   156: aload #4
    //   158: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   161: astore #4
    //   163: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   166: pop
    //   167: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   170: astore #9
    //   172: aload #6
    //   174: dup
    //   175: astore #6
    //   177: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   182: instanceof androidx/compose/runtime/Applier
    //   185: ifne -> 191
    //   188: invokestatic invalidApplier : ()V
    //   191: aload #6
    //   193: invokeinterface startReusableNode : ()V
    //   198: aload #6
    //   200: invokeinterface getInserting : ()Z
    //   205: ifeq -> 220
    //   208: aload #6
    //   210: aload #9
    //   212: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   217: goto -> 227
    //   220: aload #6
    //   222: invokeinterface useNode : ()V
    //   227: aload #6
    //   229: dup
    //   230: astore #11
    //   232: dup
    //   233: astore #9
    //   235: aload #5
    //   237: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   240: pop
    //   241: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   244: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   247: aload #9
    //   249: aload #8
    //   251: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   254: pop
    //   255: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   258: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   261: aload #9
    //   263: iload #7
    //   265: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   268: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   271: pop
    //   272: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   275: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   278: aload #9
    //   280: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   283: pop
    //   284: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   287: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   290: aload #9
    //   292: aload #4
    //   294: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   297: pop
    //   298: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   301: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   304: aload #6
    //   306: astore #4
    //   308: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   311: aload #4
    //   313: astore #4
    //   315: checkcast androidx/compose/foundation/layout/RowScope
    //   318: astore #5
    //   320: aconst_null
    //   321: ldc 14.0
    //   323: invokestatic constructor-impl : (F)F
    //   326: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   329: checkcast androidx/compose/ui/graphics/Shape
    //   332: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   335: pop
    //   336: aload #4
    //   338: bipush #6
    //   340: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   343: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   346: lconst_0
    //   347: fconst_0
    //   348: fconst_0
    //   349: aconst_null
    //   350: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   353: pop
    //   354: invokestatic getLambda$135079973$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   357: aload #4
    //   359: ldc 12582912
    //   361: bipush #121
    //   363: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   366: aload #5
    //   368: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   371: checkcast androidx/compose/ui/Modifier
    //   374: ldc 12.0
    //   376: invokestatic constructor-impl : (F)F
    //   379: fconst_0
    //   380: fconst_0
    //   381: fconst_0
    //   382: bipush #14
    //   384: invokestatic padding-qDBjuR0$default$1e752774 : (Landroidx/compose/ui/Modifier;FFFFI)Landroidx/compose/ui/Modifier;
    //   387: fconst_1
    //   388: iconst_0
    //   389: iconst_2
    //   390: aconst_null
    //   391: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   394: astore #5
    //   396: aload #4
    //   398: astore #8
    //   400: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   403: pop
    //   404: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   407: astore #7
    //   409: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   412: pop
    //   413: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   416: astore #9
    //   418: aload #7
    //   420: aload #9
    //   422: aload #8
    //   424: iconst_0
    //   425: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   428: astore #7
    //   430: aload #5
    //   432: astore #5
    //   434: aload #7
    //   436: astore #7
    //   438: aload #8
    //   440: dup
    //   441: astore #8
    //   443: iconst_0
    //   444: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   447: invokestatic hashCode : (J)I
    //   450: istore #9
    //   452: aload #8
    //   454: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   459: astore #10
    //   461: aload #8
    //   463: aload #5
    //   465: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   468: astore #5
    //   470: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   473: pop
    //   474: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   477: astore #11
    //   479: aload #8
    //   481: dup
    //   482: astore #8
    //   484: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   489: instanceof androidx/compose/runtime/Applier
    //   492: ifne -> 498
    //   495: invokestatic invalidApplier : ()V
    //   498: aload #8
    //   500: invokeinterface startReusableNode : ()V
    //   505: aload #8
    //   507: invokeinterface getInserting : ()Z
    //   512: ifeq -> 527
    //   515: aload #8
    //   517: aload #11
    //   519: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   524: goto -> 534
    //   527: aload #8
    //   529: invokeinterface useNode : ()V
    //   534: aload #8
    //   536: dup
    //   537: astore #11
    //   539: dup
    //   540: astore #11
    //   542: aload #7
    //   544: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   547: pop
    //   548: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   551: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   554: aload #11
    //   556: aload #10
    //   558: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   561: pop
    //   562: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   565: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   568: aload #11
    //   570: iload #9
    //   572: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   575: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   578: pop
    //   579: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   582: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   585: aload #11
    //   587: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   590: pop
    //   591: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   594: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   597: aload #11
    //   599: aload #5
    //   601: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   604: pop
    //   605: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   608: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   611: aload #8
    //   613: astore #5
    //   615: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   618: aload #5
    //   620: astore #5
    //   622: checkcast androidx/compose/foundation/layout/ColumnScope
    //   625: pop
    //   626: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   629: pop
    //   630: aload #5
    //   632: bipush #6
    //   634: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   637: invokevirtual getTitleLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   640: astore #7
    //   642: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   645: pop
    //   646: invokestatic access$getBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   649: astore #9
    //   651: ldc 'AI Browser Search'
    //   653: aconst_null
    //   654: lconst_0
    //   655: aconst_null
    //   656: lconst_0
    //   657: aconst_null
    //   658: aload #9
    //   660: aconst_null
    //   661: lconst_0
    //   662: aconst_null
    //   663: aconst_null
    //   664: lconst_0
    //   665: iconst_0
    //   666: iconst_0
    //   667: iconst_0
    //   668: iconst_0
    //   669: aconst_null
    //   670: aload #7
    //   672: aload #5
    //   674: ldc 1572870
    //   676: iconst_0
    //   677: ldc 131006
    //   679: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   682: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   685: pop
    //   686: aload #5
    //   688: bipush #6
    //   690: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   693: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   696: astore #7
    //   698: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   701: pop
    //   702: aload #5
    //   704: bipush #6
    //   706: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   709: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   712: lstore #40
    //   714: ldc 'Authenticated locally · credentials never enter Chromium'
    //   716: aconst_null
    //   717: lload #40
    //   719: aconst_null
    //   720: lconst_0
    //   721: aconst_null
    //   722: aconst_null
    //   723: aconst_null
    //   724: lconst_0
    //   725: aconst_null
    //   726: aconst_null
    //   727: lconst_0
    //   728: iconst_0
    //   729: iconst_0
    //   730: iconst_0
    //   731: iconst_0
    //   732: aconst_null
    //   733: aload #7
    //   735: aload #5
    //   737: bipush #6
    //   739: iconst_0
    //   740: ldc 131066
    //   742: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   745: aload #8
    //   747: invokeinterface endNode : ()V
    //   752: aload #4
    //   754: astore #7
    //   756: iload_3
    //   757: bipush #14
    //   759: iand
    //   760: iconst_4
    //   761: if_icmpeq -> 781
    //   764: iload_3
    //   765: bipush #8
    //   767: iand
    //   768: ifeq -> 785
    //   771: aload_1
    //   772: aload_0
    //   773: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   778: ifeq -> 785
    //   781: iconst_1
    //   782: goto -> 786
    //   785: iconst_0
    //   786: istore #9
    //   788: aload #7
    //   790: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   795: astore_3
    //   796: iload #9
    //   798: ifne -> 812
    //   801: aload_3
    //   802: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   805: pop
    //   806: invokestatic getEmpty : ()Ljava/lang/Object;
    //   809: if_acmpne -> 839
    //   812: new com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchPageHeader$1$2$1
    //   815: dup
    //   816: aload_0
    //   817: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   820: checkcast kotlin/reflect/KFunction
    //   823: astore #5
    //   825: aload #7
    //   827: aload #5
    //   829: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   834: aload #5
    //   836: goto -> 840
    //   839: aload_3
    //   840: checkcast kotlin/reflect/KFunction
    //   843: dup
    //   844: astore #5
    //   846: checkcast kotlin/jvm/functions/Function0
    //   849: aconst_null
    //   850: iconst_0
    //   851: aconst_null
    //   852: aconst_null
    //   853: aconst_null
    //   854: aconst_null
    //   855: aconst_null
    //   856: aconst_null
    //   857: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   860: pop
    //   861: invokestatic getLambda$-644653458$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   864: aload #4
    //   866: ldc 805306368
    //   868: sipush #510
    //   871: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   874: aload #6
    //   876: invokeinterface endNode : ()V
    //   881: goto -> 890
    //   884: aload_1
    //   885: invokeinterface skipToGroupEnd : ()V
    //   890: aload_1
    //   891: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   896: dup
    //   897: ifnull -> 913
    //   900: aload_0
    //   901: iload_2
    //   902: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   907: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   912: return
    //   913: pop
    //   914: return
  }
  
  private static final void SearchFilters(DesktopBrowserState paramDesktopBrowserState, String paramString, Function1<? super String, Unit> paramFunction1, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc 1560670582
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
    //   107: aload_2
    //   108: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #6
    //   128: iload #5
    //   130: sipush #3072
    //   133: iand
    //   134: ifne -> 182
    //   137: iload #6
    //   139: iload #5
    //   141: sipush #4096
    //   144: iand
    //   145: ifne -> 159
    //   148: aload #4
    //   150: aload_3
    //   151: invokeinterface changed : (Ljava/lang/Object;)Z
    //   156: goto -> 167
    //   159: aload #4
    //   161: aload_3
    //   162: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   167: ifeq -> 176
    //   170: sipush #2048
    //   173: goto -> 179
    //   176: sipush #1024
    //   179: ior
    //   180: istore #6
    //   182: aload #4
    //   184: iload #6
    //   186: sipush #1171
    //   189: iand
    //   190: sipush #1170
    //   193: if_icmpeq -> 200
    //   196: iconst_1
    //   197: goto -> 201
    //   200: iconst_0
    //   201: iload #6
    //   203: iconst_1
    //   204: iand
    //   205: invokeinterface shouldExecute : (ZI)Z
    //   210: ifeq -> 1473
    //   213: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   216: checkcast androidx/compose/ui/Modifier
    //   219: fconst_0
    //   220: iconst_1
    //   221: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   224: iconst_0
    //   225: aload #4
    //   227: iconst_0
    //   228: iconst_1
    //   229: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   232: iconst_0
    //   233: aconst_null
    //   234: iconst_0
    //   235: bipush #14
    //   237: invokestatic horizontalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   240: astore #7
    //   242: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   245: pop
    //   246: ldc 6.0
    //   248: invokestatic constructor-impl : (F)F
    //   251: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   254: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   257: astore #8
    //   259: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   262: pop
    //   263: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   266: astore #9
    //   268: aload #4
    //   270: astore #10
    //   272: aload #8
    //   274: aload #9
    //   276: aload #10
    //   278: bipush #54
    //   280: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   283: astore #8
    //   285: aload #7
    //   287: astore #7
    //   289: aload #8
    //   291: astore #8
    //   293: aload #10
    //   295: dup
    //   296: astore #9
    //   298: iconst_0
    //   299: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   302: invokestatic hashCode : (J)I
    //   305: istore #10
    //   307: aload #9
    //   309: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   314: astore #11
    //   316: aload #9
    //   318: aload #7
    //   320: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   323: astore #7
    //   325: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   328: pop
    //   329: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   332: astore #12
    //   334: aload #9
    //   336: dup
    //   337: astore #9
    //   339: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   344: instanceof androidx/compose/runtime/Applier
    //   347: ifne -> 353
    //   350: invokestatic invalidApplier : ()V
    //   353: aload #9
    //   355: invokeinterface startReusableNode : ()V
    //   360: aload #9
    //   362: invokeinterface getInserting : ()Z
    //   367: ifeq -> 382
    //   370: aload #9
    //   372: aload #12
    //   374: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   379: goto -> 389
    //   382: aload #9
    //   384: invokeinterface useNode : ()V
    //   389: aload #9
    //   391: dup
    //   392: astore #12
    //   394: dup
    //   395: astore #12
    //   397: aload #8
    //   399: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   402: pop
    //   403: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   406: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   409: aload #12
    //   411: aload #11
    //   413: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   416: pop
    //   417: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   420: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   423: aload #12
    //   425: iload #10
    //   427: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   430: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   433: pop
    //   434: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   437: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   440: aload #12
    //   442: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   445: pop
    //   446: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   449: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   452: aload #12
    //   454: aload #7
    //   456: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   459: pop
    //   460: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   463: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   466: aload #9
    //   468: astore #7
    //   470: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   473: aload #7
    //   475: astore #7
    //   477: checkcast androidx/compose/foundation/layout/RowScope
    //   480: pop
    //   481: aload #7
    //   483: ldc 713781794
    //   485: invokeinterface startReplaceGroup : (I)V
    //   490: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   493: checkcast java/lang/Iterable
    //   496: dup
    //   497: astore #8
    //   499: invokeinterface iterator : ()Ljava/util/Iterator;
    //   504: astore #11
    //   506: aload #11
    //   508: invokeinterface hasNext : ()Z
    //   513: ifeq -> 714
    //   516: aload #11
    //   518: invokeinterface next : ()Ljava/lang/Object;
    //   523: dup
    //   524: astore #10
    //   526: checkcast com/aibrowser/desktop/search/DesktopSearchCategory
    //   529: astore #8
    //   531: aload_0
    //   532: invokevirtual getPrivateSearchCategory : ()Lcom/aibrowser/desktop/search/DesktopSearchCategory;
    //   535: aload #8
    //   537: if_acmpne -> 544
    //   540: iconst_1
    //   541: goto -> 545
    //   544: iconst_0
    //   545: aload #7
    //   547: astore #10
    //   549: iload #6
    //   551: sipush #7168
    //   554: iand
    //   555: sipush #2048
    //   558: if_icmpeq -> 581
    //   561: iload #6
    //   563: sipush #4096
    //   566: iand
    //   567: ifeq -> 585
    //   570: aload #4
    //   572: aload_3
    //   573: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   578: ifeq -> 585
    //   581: iconst_1
    //   582: goto -> 586
    //   585: iconst_0
    //   586: aload #4
    //   588: aload #8
    //   590: checkcast java/lang/Enum
    //   593: invokevirtual ordinal : ()I
    //   596: invokeinterface changed : (I)Z
    //   601: ior
    //   602: istore #12
    //   604: aload #10
    //   606: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   611: astore #13
    //   613: iload #12
    //   615: ifne -> 630
    //   618: aload #13
    //   620: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   623: pop
    //   624: invokestatic getEmpty : ()Ljava/lang/Object;
    //   627: if_acmpne -> 662
    //   630: istore #12
    //   632: aload_3
    //   633: aload #8
    //   635: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/search/DesktopSearchCategory;)Lkotlin/jvm/functions/Function0;
    //   640: astore #13
    //   642: iload #12
    //   644: aload #13
    //   646: astore #12
    //   648: aload #10
    //   650: aload #12
    //   652: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   657: aload #12
    //   659: goto -> 664
    //   662: aload #13
    //   664: checkcast kotlin/jvm/functions/Function0
    //   667: dup
    //   668: astore #10
    //   670: ldc 1838603444
    //   672: iconst_1
    //   673: aload #8
    //   675: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchCategory;)Lkotlin/jvm/functions/Function2;
    //   680: aload #7
    //   682: bipush #54
    //   684: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   687: checkcast kotlin/jvm/functions/Function2
    //   690: aconst_null
    //   691: iconst_0
    //   692: aconst_null
    //   693: aconst_null
    //   694: aconst_null
    //   695: aconst_null
    //   696: aconst_null
    //   697: aconst_null
    //   698: aconst_null
    //   699: aload #7
    //   701: sipush #384
    //   704: iconst_0
    //   705: sipush #4088
    //   708: invokestatic FilterChip : (ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SelectableChipColors;Landroidx/compose/material3/SelectableChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V
    //   711: goto -> 506
    //   714: aload #7
    //   716: invokeinterface endReplaceGroup : ()V
    //   721: aload_0
    //   722: invokevirtual getPrivateSearchTimeRange : ()Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;
    //   725: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   728: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   731: checkcast java/util/List
    //   734: getstatic com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$2.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$2;
    //   737: checkcast kotlin/jvm/functions/Function1
    //   740: aload #7
    //   742: astore #10
    //   744: iload #6
    //   746: sipush #7168
    //   749: iand
    //   750: sipush #2048
    //   753: if_icmpeq -> 776
    //   756: iload #6
    //   758: sipush #4096
    //   761: iand
    //   762: ifeq -> 780
    //   765: aload #4
    //   767: aload_3
    //   768: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   773: ifeq -> 780
    //   776: iconst_1
    //   777: goto -> 781
    //   780: iconst_0
    //   781: istore #11
    //   783: aload #10
    //   785: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   790: astore #8
    //   792: iload #11
    //   794: ifne -> 809
    //   797: aload #8
    //   799: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   802: pop
    //   803: invokestatic getEmpty : ()Ljava/lang/Object;
    //   806: if_acmpne -> 852
    //   809: astore #8
    //   811: astore #11
    //   813: astore #12
    //   815: new com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$3$1
    //   818: dup
    //   819: aload_3
    //   820: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   823: checkcast kotlin/reflect/KFunction
    //   826: astore #13
    //   828: aload #12
    //   830: aload #11
    //   832: aload #8
    //   834: aload #13
    //   836: astore #12
    //   838: aload #10
    //   840: aload #12
    //   842: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   847: aload #12
    //   849: goto -> 854
    //   852: aload #8
    //   854: checkcast kotlin/reflect/KFunction
    //   857: dup
    //   858: astore #8
    //   860: checkcast kotlin/jvm/functions/Function1
    //   863: aload #7
    //   865: iconst_0
    //   866: invokestatic SearchFilterMenu : (Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   869: aload_0
    //   870: invokevirtual getPrivateSearchLanguage : ()Lcom/aibrowser/desktop/search/DesktopSearchLanguage;
    //   873: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   876: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   879: checkcast java/util/List
    //   882: getstatic com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$4.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$4;
    //   885: checkcast kotlin/jvm/functions/Function1
    //   888: aload #7
    //   890: astore #10
    //   892: iload #6
    //   894: sipush #7168
    //   897: iand
    //   898: sipush #2048
    //   901: if_icmpeq -> 924
    //   904: iload #6
    //   906: sipush #4096
    //   909: iand
    //   910: ifeq -> 928
    //   913: aload #4
    //   915: aload_3
    //   916: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   921: ifeq -> 928
    //   924: iconst_1
    //   925: goto -> 929
    //   928: iconst_0
    //   929: istore #11
    //   931: aload #10
    //   933: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   938: astore #8
    //   940: iload #11
    //   942: ifne -> 957
    //   945: aload #8
    //   947: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   950: pop
    //   951: invokestatic getEmpty : ()Ljava/lang/Object;
    //   954: if_acmpne -> 1000
    //   957: astore #8
    //   959: astore #11
    //   961: astore #12
    //   963: new com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$5$1
    //   966: dup
    //   967: aload_3
    //   968: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   971: checkcast kotlin/reflect/KFunction
    //   974: astore #13
    //   976: aload #12
    //   978: aload #11
    //   980: aload #8
    //   982: aload #13
    //   984: astore #12
    //   986: aload #10
    //   988: aload #12
    //   990: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   995: aload #12
    //   997: goto -> 1002
    //   1000: aload #8
    //   1002: checkcast kotlin/reflect/KFunction
    //   1005: dup
    //   1006: astore #8
    //   1008: checkcast kotlin/jvm/functions/Function1
    //   1011: aload #7
    //   1013: iconst_0
    //   1014: invokestatic SearchFilterMenu : (Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1017: aload_0
    //   1018: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   1021: invokevirtual getSafeSearch : ()Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;
    //   1024: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   1027: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1032: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   1035: checkcast java/util/List
    //   1038: getstatic com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$6.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$6;
    //   1041: checkcast kotlin/jvm/functions/Function1
    //   1044: aload #7
    //   1046: astore #10
    //   1048: iload #6
    //   1050: sipush #7168
    //   1053: iand
    //   1054: sipush #2048
    //   1057: if_icmpeq -> 1080
    //   1060: iload #6
    //   1062: sipush #4096
    //   1065: iand
    //   1066: ifeq -> 1084
    //   1069: aload #4
    //   1071: aload_3
    //   1072: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1077: ifeq -> 1084
    //   1080: iconst_1
    //   1081: goto -> 1085
    //   1084: iconst_0
    //   1085: istore #11
    //   1087: aload #10
    //   1089: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1094: astore #8
    //   1096: iload #11
    //   1098: ifne -> 1113
    //   1101: aload #8
    //   1103: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1106: pop
    //   1107: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1110: if_acmpne -> 1156
    //   1113: astore #8
    //   1115: astore #11
    //   1117: astore #12
    //   1119: new com/aibrowser/desktop/DesktopPrivateSearchPanelKt$SearchFilters$1$7$1
    //   1122: dup
    //   1123: aload_3
    //   1124: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1127: checkcast kotlin/reflect/KFunction
    //   1130: astore #13
    //   1132: aload #12
    //   1134: aload #11
    //   1136: aload #8
    //   1138: aload #13
    //   1140: astore #12
    //   1142: aload #10
    //   1144: aload #12
    //   1146: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1151: aload #12
    //   1153: goto -> 1158
    //   1156: aload #8
    //   1158: checkcast kotlin/reflect/KFunction
    //   1161: dup
    //   1162: astore #8
    //   1164: checkcast kotlin/jvm/functions/Function1
    //   1167: aload #7
    //   1169: iconst_0
    //   1170: invokestatic SearchFilterMenu : (Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1173: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1176: checkcast androidx/compose/ui/Modifier
    //   1179: ldc 240.0
    //   1181: invokestatic constructor-impl : (F)F
    //   1184: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   1187: astore #8
    //   1189: aload_1
    //   1190: aload #7
    //   1192: astore #11
    //   1194: iload #6
    //   1196: sipush #896
    //   1199: iand
    //   1200: sipush #256
    //   1203: if_icmpne -> 1210
    //   1206: iconst_1
    //   1207: goto -> 1211
    //   1210: iconst_0
    //   1211: istore #10
    //   1213: aload #11
    //   1215: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1220: astore #12
    //   1222: iload #10
    //   1224: ifne -> 1239
    //   1227: aload #12
    //   1229: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1232: pop
    //   1233: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1236: if_acmpne -> 1266
    //   1239: astore #12
    //   1241: aload_2
    //   1242: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;
    //   1247: aload #12
    //   1249: swap
    //   1250: astore #10
    //   1252: aload #11
    //   1254: aload #10
    //   1256: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1261: aload #10
    //   1263: goto -> 1268
    //   1266: aload #12
    //   1268: checkcast kotlin/jvm/functions/Function1
    //   1271: dup
    //   1272: astore #10
    //   1274: aload #8
    //   1276: iconst_0
    //   1277: iconst_0
    //   1278: aconst_null
    //   1279: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   1282: pop
    //   1283: invokestatic getLambda$940246712$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   1286: aconst_null
    //   1287: aconst_null
    //   1288: aconst_null
    //   1289: aconst_null
    //   1290: aconst_null
    //   1291: aconst_null
    //   1292: iconst_0
    //   1293: aconst_null
    //   1294: aconst_null
    //   1295: aconst_null
    //   1296: iconst_1
    //   1297: iconst_0
    //   1298: iconst_0
    //   1299: aconst_null
    //   1300: aconst_null
    //   1301: aconst_null
    //   1302: aload #7
    //   1304: ldc 1573248
    //   1306: bipush #14
    //   1308: iload #6
    //   1310: iconst_3
    //   1311: ishr
    //   1312: iand
    //   1313: ior
    //   1314: ldc 12582912
    //   1316: iconst_0
    //   1317: ldc 8257464
    //   1319: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   1322: aload #7
    //   1324: astore #10
    //   1326: iload #6
    //   1328: sipush #7168
    //   1331: iand
    //   1332: sipush #2048
    //   1335: if_icmpeq -> 1358
    //   1338: iload #6
    //   1340: sipush #4096
    //   1343: iand
    //   1344: ifeq -> 1362
    //   1347: aload #4
    //   1349: aload_3
    //   1350: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1355: ifeq -> 1362
    //   1358: iconst_1
    //   1359: goto -> 1363
    //   1362: iconst_0
    //   1363: iload #6
    //   1365: bipush #112
    //   1367: iand
    //   1368: bipush #32
    //   1370: if_icmpne -> 1377
    //   1373: iconst_1
    //   1374: goto -> 1378
    //   1377: iconst_0
    //   1378: ior
    //   1379: istore #11
    //   1381: aload #10
    //   1383: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1388: astore #8
    //   1390: iload #11
    //   1392: ifne -> 1407
    //   1395: aload #8
    //   1397: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1400: pop
    //   1401: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1404: if_acmpne -> 1430
    //   1407: aload_3
    //   1408: aload_1
    //   1409: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Ljava/lang/String;)Lkotlin/jvm/functions/Function0;
    //   1414: astore #12
    //   1416: aload #10
    //   1418: aload #12
    //   1420: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1425: aload #12
    //   1427: goto -> 1432
    //   1430: aload #8
    //   1432: checkcast kotlin/jvm/functions/Function0
    //   1435: dup
    //   1436: astore #8
    //   1438: aconst_null
    //   1439: iconst_0
    //   1440: aconst_null
    //   1441: aconst_null
    //   1442: aconst_null
    //   1443: aconst_null
    //   1444: aconst_null
    //   1445: aconst_null
    //   1446: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   1449: pop
    //   1450: invokestatic getLambda$-998612896$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1453: aload #7
    //   1455: ldc 805306368
    //   1457: sipush #510
    //   1460: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1463: aload #9
    //   1465: invokeinterface endNode : ()V
    //   1470: goto -> 1480
    //   1473: aload #4
    //   1475: invokeinterface skipToGroupEnd : ()V
    //   1480: aload #4
    //   1482: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1487: dup
    //   1488: ifnull -> 1508
    //   1491: aload_0
    //   1492: aload_1
    //   1493: aload_2
    //   1494: aload_3
    //   1495: iload #5
    //   1497: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1502: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1507: return
    //   1508: pop
    //   1509: return
  }
  
  private static final void SearchError(String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 493811227
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_1
    //   9: iload_2
    //   10: istore_3
    //   11: iload_2
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 36
    //   18: iload_3
    //   19: aload_1
    //   20: aload_0
    //   21: invokeinterface changed : (Ljava/lang/Object;)Z
    //   26: ifeq -> 33
    //   29: iconst_4
    //   30: goto -> 34
    //   33: iconst_2
    //   34: ior
    //   35: istore_3
    //   36: aload_1
    //   37: iload_3
    //   38: iconst_3
    //   39: iand
    //   40: iconst_2
    //   41: if_icmpeq -> 48
    //   44: iconst_1
    //   45: goto -> 49
    //   48: iconst_0
    //   49: iload_3
    //   50: iconst_1
    //   51: iand
    //   52: invokeinterface shouldExecute : (ZI)Z
    //   57: ifeq -> 138
    //   60: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   63: checkcast androidx/compose/ui/Modifier
    //   66: fconst_0
    //   67: iconst_1
    //   68: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   71: astore_3
    //   72: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   75: pop
    //   76: aload_1
    //   77: bipush #6
    //   79: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   82: invokevirtual getErrorContainer-0d7_KjU : ()J
    //   85: lstore #5
    //   87: ldc 12.0
    //   89: invokestatic constructor-impl : (F)F
    //   92: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   95: astore #4
    //   97: aload_3
    //   98: aload #4
    //   100: checkcast androidx/compose/ui/graphics/Shape
    //   103: lload #5
    //   105: lconst_0
    //   106: fconst_0
    //   107: fconst_0
    //   108: aconst_null
    //   109: ldc -1433646602
    //   111: iconst_1
    //   112: aload_0
    //   113: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   118: aload_1
    //   119: bipush #54
    //   121: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   124: checkcast kotlin/jvm/functions/Function2
    //   127: aload_1
    //   128: ldc 12582918
    //   130: bipush #120
    //   132: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   135: goto -> 144
    //   138: aload_1
    //   139: invokeinterface skipToGroupEnd : ()V
    //   144: aload_1
    //   145: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   150: dup
    //   151: ifnull -> 167
    //   154: aload_0
    //   155: iload_2
    //   156: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function2;
    //   161: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   166: return
    //   167: pop
    //   168: return
  }
  
  private static final void SearchResultList(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Modifier paramModifier, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_3
    //   1: ldc 1714054629
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #6
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 59
    //   21: iload #6
    //   23: iload #4
    //   25: bipush #8
    //   27: iand
    //   28: ifne -> 41
    //   31: aload_3
    //   32: aload_0
    //   33: invokeinterface changed : (Ljava/lang/Object;)Z
    //   38: goto -> 48
    //   41: aload_3
    //   42: aload_0
    //   43: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   48: ifeq -> 55
    //   51: iconst_4
    //   52: goto -> 56
    //   55: iconst_2
    //   56: ior
    //   57: istore #6
    //   59: iload #4
    //   61: bipush #48
    //   63: iand
    //   64: ifne -> 107
    //   67: iload #6
    //   69: iload #4
    //   71: bipush #64
    //   73: iand
    //   74: ifne -> 87
    //   77: aload_3
    //   78: aload_1
    //   79: invokeinterface changed : (Ljava/lang/Object;)Z
    //   84: goto -> 94
    //   87: aload_3
    //   88: aload_1
    //   89: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   94: ifeq -> 102
    //   97: bipush #32
    //   99: goto -> 104
    //   102: bipush #16
    //   104: ior
    //   105: istore #6
    //   107: iload #5
    //   109: iconst_4
    //   110: iand
    //   111: ifeq -> 122
    //   114: iload #6
    //   116: sipush #384
    //   119: goto -> 152
    //   122: iload #4
    //   124: sipush #384
    //   127: iand
    //   128: ifne -> 155
    //   131: iload #6
    //   133: aload_3
    //   134: aload_2
    //   135: invokeinterface changed : (Ljava/lang/Object;)Z
    //   140: ifeq -> 149
    //   143: sipush #256
    //   146: goto -> 152
    //   149: sipush #128
    //   152: ior
    //   153: istore #6
    //   155: aload_3
    //   156: iload #6
    //   158: sipush #147
    //   161: iand
    //   162: sipush #146
    //   165: if_icmpeq -> 172
    //   168: iconst_1
    //   169: goto -> 173
    //   172: iconst_0
    //   173: iload #6
    //   175: iconst_1
    //   176: iand
    //   177: invokeinterface shouldExecute : (ZI)Z
    //   182: ifeq -> 241
    //   185: iload #5
    //   187: iconst_4
    //   188: iand
    //   189: ifeq -> 199
    //   192: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   195: checkcast androidx/compose/ui/Modifier
    //   198: astore_2
    //   199: aload_0
    //   200: aload_1
    //   201: checkcast com/aibrowser/desktop/DesktopPrivateSearchActions
    //   204: aload_2
    //   205: aload_3
    //   206: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   209: bipush #14
    //   211: iload #6
    //   213: iand
    //   214: ior
    //   215: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   218: iconst_3
    //   219: ishl
    //   220: ior
    //   221: bipush #112
    //   223: iload #6
    //   225: iand
    //   226: ior
    //   227: sipush #896
    //   230: iload #6
    //   232: iand
    //   233: ior
    //   234: iconst_0
    //   235: invokestatic DesktopPrivateSearchResults : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V
    //   238: goto -> 247
    //   241: aload_3
    //   242: invokeinterface skipToGroupEnd : ()V
    //   247: aload_3
    //   248: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   253: dup
    //   254: ifnull -> 275
    //   257: aload_0
    //   258: aload_1
    //   259: aload_2
    //   260: iload #4
    //   262: iload #5
    //   264: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/Modifier;II)Lkotlin/jvm/functions/Function2;
    //   269: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   274: return
    //   275: pop
    //   276: return
  }
  
  private static final <T> void SearchFilterMenu(String paramString, List<? extends T> paramList, Function1<? super T, String> paramFunction1, Function1<? super T, Unit> paramFunction11, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc 1921718922
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #6
    //   25: aload #4
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #6
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 94
    //   52: iload #6
    //   54: iload #5
    //   56: bipush #64
    //   58: iand
    //   59: ifne -> 73
    //   62: aload #4
    //   64: aload_1
    //   65: invokeinterface changed : (Ljava/lang/Object;)Z
    //   70: goto -> 81
    //   73: aload #4
    //   75: aload_1
    //   76: invokeinterface changedInstance : (Ljava/lang/Object;)Z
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
    //   107: aload_2
    //   108: invokeinterface changedInstance : (Ljava/lang/Object;)Z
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
    //   142: invokeinterface changedInstance : (Ljava/lang/Object;)Z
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
    //   190: ifeq -> 687
    //   193: aload #4
    //   195: dup
    //   196: astore #8
    //   198: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   203: dup
    //   204: astore #6
    //   206: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   209: pop
    //   210: invokestatic getEmpty : ()Ljava/lang/Object;
    //   213: if_acmpne -> 241
    //   216: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   219: aconst_null
    //   220: iconst_2
    //   221: aconst_null
    //   222: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   225: astore #10
    //   227: aload #8
    //   229: aload #10
    //   231: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   236: aload #10
    //   238: goto -> 243
    //   241: aload #6
    //   243: checkcast androidx/compose/runtime/MutableState
    //   246: dup
    //   247: astore #7
    //   249: astore #6
    //   251: aload #4
    //   253: astore #9
    //   255: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   258: checkcast androidx/compose/ui/Modifier
    //   261: astore #7
    //   263: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   266: pop
    //   267: invokestatic getTopStart : ()Landroidx/compose/ui/Alignment;
    //   270: dup
    //   271: astore #8
    //   273: iconst_0
    //   274: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   277: astore #10
    //   279: aload #7
    //   281: astore #7
    //   283: aload #10
    //   285: astore #8
    //   287: aload #9
    //   289: dup
    //   290: astore #9
    //   292: iconst_0
    //   293: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   296: invokestatic hashCode : (J)I
    //   299: istore #10
    //   301: aload #9
    //   303: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   308: astore #11
    //   310: aload #9
    //   312: aload #7
    //   314: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   317: astore #7
    //   319: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   322: pop
    //   323: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   326: astore #12
    //   328: aload #9
    //   330: dup
    //   331: astore #9
    //   333: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   338: instanceof androidx/compose/runtime/Applier
    //   341: ifne -> 347
    //   344: invokestatic invalidApplier : ()V
    //   347: aload #9
    //   349: invokeinterface startReusableNode : ()V
    //   354: aload #9
    //   356: invokeinterface getInserting : ()Z
    //   361: ifeq -> 376
    //   364: aload #9
    //   366: aload #12
    //   368: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   373: goto -> 383
    //   376: aload #9
    //   378: invokeinterface useNode : ()V
    //   383: aload #9
    //   385: dup
    //   386: astore #12
    //   388: dup
    //   389: astore #12
    //   391: aload #8
    //   393: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   396: pop
    //   397: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   400: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   403: aload #12
    //   405: aload #11
    //   407: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   410: pop
    //   411: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   414: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   417: aload #12
    //   419: iload #10
    //   421: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   424: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   427: pop
    //   428: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   431: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   434: aload #12
    //   436: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   439: pop
    //   440: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   443: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   446: aload #12
    //   448: aload #7
    //   450: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   453: pop
    //   454: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   457: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   460: aload #9
    //   462: astore #7
    //   464: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   467: aload #7
    //   469: astore #7
    //   471: checkcast androidx/compose/foundation/layout/BoxScope
    //   474: pop
    //   475: aload #7
    //   477: dup
    //   478: astore #8
    //   480: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   485: dup
    //   486: astore #10
    //   488: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   491: pop
    //   492: invokestatic getEmpty : ()Ljava/lang/Object;
    //   495: if_acmpne -> 521
    //   498: aload #6
    //   500: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   505: astore #10
    //   507: aload #8
    //   509: aload #10
    //   511: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   516: aload #10
    //   518: goto -> 523
    //   521: aload #10
    //   523: checkcast kotlin/jvm/functions/Function0
    //   526: dup
    //   527: astore #8
    //   529: aconst_null
    //   530: iconst_0
    //   531: aconst_null
    //   532: aconst_null
    //   533: aconst_null
    //   534: aconst_null
    //   535: aconst_null
    //   536: aconst_null
    //   537: ldc -704031870
    //   539: iconst_1
    //   540: aload_0
    //   541: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function3;
    //   546: aload #7
    //   548: bipush #54
    //   550: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   553: checkcast kotlin/jvm/functions/Function3
    //   556: aload #7
    //   558: ldc 805306374
    //   560: sipush #510
    //   563: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   566: aload #6
    //   568: invokestatic SearchFilterMenu$lambda$1 : (Landroidx/compose/runtime/MutableState;)Z
    //   571: aload #7
    //   573: dup
    //   574: astore #8
    //   576: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   581: dup
    //   582: astore #10
    //   584: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   587: pop
    //   588: invokestatic getEmpty : ()Ljava/lang/Object;
    //   591: if_acmpne -> 625
    //   594: istore #10
    //   596: aload #6
    //   598: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   603: astore #11
    //   605: iload #10
    //   607: aload #11
    //   609: astore #10
    //   611: aload #8
    //   613: aload #10
    //   615: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   620: aload #10
    //   622: goto -> 627
    //   625: aload #10
    //   627: checkcast kotlin/jvm/functions/Function0
    //   630: dup
    //   631: astore #8
    //   633: aconst_null
    //   634: lconst_0
    //   635: aconst_null
    //   636: aconst_null
    //   637: aconst_null
    //   638: lconst_0
    //   639: fconst_0
    //   640: fconst_0
    //   641: aconst_null
    //   642: ldc 1516023669
    //   644: iconst_1
    //   645: aload_1
    //   646: aload_3
    //   647: aload_2
    //   648: aload #6
    //   650: <illegal opcode> invoke : (Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   655: aload #7
    //   657: bipush #54
    //   659: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   662: checkcast kotlin/jvm/functions/Function3
    //   665: aload #7
    //   667: bipush #48
    //   669: bipush #48
    //   671: sipush #2044
    //   674: invokestatic DropdownMenu-IlH_yew : (ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   677: aload #9
    //   679: invokeinterface endNode : ()V
    //   684: goto -> 694
    //   687: aload #4
    //   689: invokeinterface skipToGroupEnd : ()V
    //   694: aload #4
    //   696: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   701: dup
    //   702: ifnull -> 722
    //   705: aload_0
    //   706: aload_1
    //   707: aload_2
    //   708: aload_3
    //   709: iload #5
    //   711: <illegal opcode> invoke : (Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;I)Lkotlin/jvm/functions/Function2;
    //   716: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   721: return
    //   722: pop
    //   723: return
  }
  
  private static final String DesktopPrivateSearchPanel$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final void DesktopPrivateSearchPanel$lambda$2(MutableState<String> paramMutableState, String paramString) {
    paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
  }
  
  private static final boolean SearchFilterMenu$lambda$1(MutableState<Boolean> paramMutableState) {
    State state;
    return ((Boolean)(state = (State)paramMutableState).getValue()).booleanValue();
  }
  
  private static final void SearchFilterMenu$lambda$2(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$0$0$1$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    DesktopPrivateSearchPanel$lambda$2(paramMutableState, paramString);
    paramDesktopBrowserController.requestPrivateSearchSuggestions(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$0$0$2$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    DesktopBrowserController.searchPrivately$default$b2e472e(paramDesktopBrowserController, DesktopPrivateSearchPanel$lambda$1(paramMutableState), 0, 2);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$0(MutableState<String> paramMutableState, DesktopBrowserController paramDesktopBrowserController, DesktopBrowserState paramDesktopBrowserState, Composer paramComposer, int paramInt) {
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
    //   23: ifeq -> 693
    //   26: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   29: checkcast androidx/compose/ui/Modifier
    //   32: fconst_0
    //   33: iconst_1
    //   34: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   37: ldc 10.0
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
    //   284: aload_0
    //   285: invokestatic DesktopPrivateSearchPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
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
    //   312: invokeinterface changed : (Ljava/lang/Object;)Z
    //   317: aload #4
    //   319: aload_1
    //   320: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   325: ior
    //   326: istore #7
    //   328: aload #5
    //   330: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   335: astore #8
    //   337: iload #7
    //   339: ifne -> 354
    //   342: aload #8
    //   344: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   347: pop
    //   348: invokestatic getEmpty : ()Ljava/lang/Object;
    //   351: if_acmpne -> 387
    //   354: astore #8
    //   356: new com/aibrowser/desktop/DesktopPrivateSearchPanelKt$DesktopPrivateSearchPanel$1$1$1$1$1$1
    //   359: dup
    //   360: aload_1
    //   361: aload_0
    //   362: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)V
    //   365: checkcast kotlin/jvm/functions/Function1
    //   368: aload #8
    //   370: swap
    //   371: astore #7
    //   373: aload #5
    //   375: aload #7
    //   377: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   382: aload #7
    //   384: goto -> 389
    //   387: aload #8
    //   389: checkcast kotlin/jvm/functions/Function1
    //   392: dup
    //   393: astore #9
    //   395: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   398: astore #10
    //   400: ldc 16.0
    //   402: invokestatic constructor-impl : (F)F
    //   405: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   408: astore #9
    //   410: aload #6
    //   412: aload #4
    //   414: astore #7
    //   416: aload #4
    //   418: aload_0
    //   419: invokeinterface changed : (Ljava/lang/Object;)Z
    //   424: aload #4
    //   426: aload_1
    //   427: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   432: ior
    //   433: istore #5
    //   435: aload #7
    //   437: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   442: astore #6
    //   444: iload #5
    //   446: ifne -> 461
    //   449: aload #6
    //   451: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   454: pop
    //   455: invokestatic getEmpty : ()Ljava/lang/Object;
    //   458: if_acmpne -> 489
    //   461: astore #8
    //   463: aload_1
    //   464: aload_0
    //   465: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   470: aload #8
    //   472: swap
    //   473: astore #5
    //   475: aload #7
    //   477: aload #5
    //   479: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   484: aload #5
    //   486: goto -> 491
    //   489: aload #6
    //   491: checkcast kotlin/jvm/functions/Function1
    //   494: dup
    //   495: astore #5
    //   497: aload #10
    //   499: iconst_0
    //   500: iconst_0
    //   501: aconst_null
    //   502: aconst_null
    //   503: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   506: pop
    //   507: invokestatic getLambda$1029185836$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   510: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   513: pop
    //   514: invokestatic getLambda$653352365$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   517: aconst_null
    //   518: aconst_null
    //   519: aconst_null
    //   520: aconst_null
    //   521: iconst_0
    //   522: aconst_null
    //   523: aconst_null
    //   524: aconst_null
    //   525: iconst_1
    //   526: iconst_0
    //   527: iconst_0
    //   528: aconst_null
    //   529: aload #9
    //   531: checkcast androidx/compose/ui/graphics/Shape
    //   534: aconst_null
    //   535: aload #4
    //   537: ldc 113246208
    //   539: ldc 12582912
    //   541: iconst_0
    //   542: ldc 6159992
    //   544: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   547: aload #4
    //   549: astore #10
    //   551: aload #4
    //   553: aload_1
    //   554: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   559: aload #4
    //   561: aload_0
    //   562: invokeinterface changed : (Ljava/lang/Object;)Z
    //   567: ior
    //   568: istore #9
    //   570: aload #10
    //   572: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   577: astore #7
    //   579: iload #9
    //   581: ifne -> 596
    //   584: aload #7
    //   586: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   589: pop
    //   590: invokestatic getEmpty : ()Ljava/lang/Object;
    //   593: if_acmpne -> 619
    //   596: aload_1
    //   597: aload_0
    //   598: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   603: astore #6
    //   605: aload #10
    //   607: aload #6
    //   609: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   614: aload #6
    //   616: goto -> 621
    //   619: aload #7
    //   621: checkcast kotlin/jvm/functions/Function0
    //   624: dup
    //   625: astore #6
    //   627: aconst_null
    //   628: aload_0
    //   629: invokestatic DesktopPrivateSearchPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   632: checkcast java/lang/CharSequence
    //   635: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   638: ifne -> 645
    //   641: iconst_1
    //   642: goto -> 646
    //   645: iconst_0
    //   646: ifeq -> 660
    //   649: aload_2
    //   650: invokevirtual getPrivateSearchLoading : ()Z
    //   653: ifne -> 660
    //   656: iconst_1
    //   657: goto -> 661
    //   660: iconst_0
    //   661: aconst_null
    //   662: aconst_null
    //   663: aconst_null
    //   664: aconst_null
    //   665: aconst_null
    //   666: aconst_null
    //   667: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchPanelKt;
    //   670: pop
    //   671: invokestatic getLambda$-1863869163$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   674: aload #4
    //   676: ldc 805306368
    //   678: sipush #506
    //   681: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   684: aload_3
    //   685: invokeinterface endNode : ()V
    //   690: goto -> 699
    //   693: aload_3
    //   694: invokeinterface skipToGroupEnd : ()V
    //   699: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   702: areturn
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$1$0$0$0(String paramString, DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    DesktopPrivateSearchPanel$lambda$2(paramMutableState, paramString);
    DesktopBrowserController.searchPrivately$default$b2e472e(paramDesktopBrowserController, paramString, 0, 2);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$1$0$1(String paramString, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, paramComposer, 0, 24576, 245758);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$6$0$2$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPrivateSearchPanel$lambda$7(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopPrivateSearchPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchPageHeader$lambda$1(DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchPageHeader(paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilters$lambda$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSearchCategory paramDesktopSearchCategory) {
    paramDesktopBrowserController.selectPrivateSearchCategory(paramDesktopSearchCategory);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilters$lambda$0$0$1(DesktopSearchCategory paramDesktopSearchCategory, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramDesktopSearchCategory.getDisplayName(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilters$lambda$0$4$0(Function1 paramFunction1, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramFunction1.invoke(StringsKt.take(paramString, 253));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilters$lambda$0$5$0(DesktopBrowserController paramDesktopBrowserController, String paramString) {
    paramDesktopBrowserController.applyPrivateSearchDomain(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilters$lambda$1(DesktopBrowserState paramDesktopBrowserState, String paramString, Function1<? super String, Unit> paramFunction1, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchFilters(paramDesktopBrowserState, paramString, paramFunction1, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchError$lambda$0(String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(12.0F)), MaterialTheme.getColorScheme(paramComposer, 6).getOnErrorContainer-0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 48, 0, 262136);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchError$lambda$1(String paramString, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchError(paramString, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchResultList$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Modifier paramModifier, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    SearchResultList(paramDesktopBrowserState, paramDesktopBrowserController, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$0$0(MutableState<Boolean> paramMutableState) {
    SearchFilterMenu$lambda$2(paramMutableState, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$1(String paramString, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$2$0(MutableState<Boolean> paramMutableState) {
    SearchFilterMenu$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$3$0$0(Function1 paramFunction1, Object paramObject, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk((String)paramFunction1.invoke(paramObject), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$3$0$1$0(Function1 paramFunction1, Object paramObject, MutableState<Boolean> paramMutableState) {
    SearchFilterMenu$lambda$2(paramMutableState, false);
    paramFunction1.invoke(paramObject);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchFilterMenu$lambda$3$3(List<?> paramList, Function1 paramFunction11, Function1 paramFunction12, MutableState paramMutableState, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc '$this$DropdownMenu'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: aload #5
    //   9: iload #6
    //   11: bipush #17
    //   13: iand
    //   14: bipush #16
    //   16: if_icmpeq -> 23
    //   19: iconst_1
    //   20: goto -> 24
    //   23: iconst_0
    //   24: iload #6
    //   26: iconst_1
    //   27: iand
    //   28: invokeinterface shouldExecute : (ZI)Z
    //   33: ifeq -> 200
    //   36: aload_0
    //   37: checkcast java/lang/Iterable
    //   40: dup
    //   41: astore_0
    //   42: invokeinterface iterator : ()Ljava/util/Iterator;
    //   47: astore_0
    //   48: aload_0
    //   49: invokeinterface hasNext : ()Z
    //   54: ifeq -> 197
    //   57: aload_0
    //   58: invokeinterface next : ()Ljava/lang/Object;
    //   63: dup
    //   64: astore #4
    //   66: astore #4
    //   68: ldc -909599192
    //   70: iconst_1
    //   71: aload_2
    //   72: aload #4
    //   74: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function2;
    //   79: aload #5
    //   81: bipush #54
    //   83: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   86: checkcast kotlin/jvm/functions/Function2
    //   89: aload #5
    //   91: astore #6
    //   93: aload #5
    //   95: aload_1
    //   96: invokeinterface changed : (Ljava/lang/Object;)Z
    //   101: aload #5
    //   103: aload #4
    //   105: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   110: ior
    //   111: istore #7
    //   113: aload #6
    //   115: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   120: astore #8
    //   122: iload #7
    //   124: ifne -> 139
    //   127: aload #8
    //   129: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   132: pop
    //   133: invokestatic getEmpty : ()Ljava/lang/Object;
    //   136: if_acmpne -> 169
    //   139: astore #7
    //   141: aload_1
    //   142: aload #4
    //   144: aload_3
    //   145: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   150: aload #7
    //   152: swap
    //   153: astore #4
    //   155: aload #6
    //   157: aload #4
    //   159: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   164: aload #4
    //   166: goto -> 171
    //   169: aload #8
    //   171: checkcast kotlin/jvm/functions/Function0
    //   174: dup
    //   175: astore #4
    //   177: aconst_null
    //   178: aconst_null
    //   179: aconst_null
    //   180: iconst_0
    //   181: aconst_null
    //   182: aconst_null
    //   183: aconst_null
    //   184: aload #5
    //   186: bipush #6
    //   188: sipush #508
    //   191: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   194: goto -> 48
    //   197: goto -> 207
    //   200: aload #5
    //   202: invokeinterface skipToGroupEnd : ()V
    //   207: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   210: areturn
  }
  
  private static final Unit SearchFilterMenu$lambda$4(String paramString, List<?> paramList, Function1<?, String> paramFunction11, Function1<?, Unit> paramFunction12, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchFilterMenu(paramString, paramList, paramFunction11, paramFunction12, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPrivateSearchPanelKt$DesktopPrivateSearchPanel$1$1$1$1$1$1 implements Function1<KeyEvent, Boolean> {
    DesktopPrivateSearchPanelKt$DesktopPrivateSearchPanel$1$1$1$1$1$1(DesktopBrowserController param1DesktopBrowserController, MutableState<String> param1MutableState) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivateSearchPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */