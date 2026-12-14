package com.aibrowser.desktop;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.model.DesktopAiContextKind;
import com.aibrowser.desktop.model.DesktopAiMessage;
import com.aibrowser.desktop.model.DesktopAiOperation;
import com.aibrowser.desktop.model.DesktopAiRuntimeState;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPdfContextStage;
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

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000:\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\004\n\002\020\016\n\000\n\002\020\013\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\032\021\020\013\032\0020\fH\003b\002\b\007¢\006\002\020\r\032/\020\016\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\032/\020\017\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\032/\020\020\032\0020\0012\006\020\021\032\0020\0222\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\023\032/\020\024\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006¨\006\025²\006\n\020\026\032\0020\027X\002²\006\n\020\030\032\0020\031X\002²\006\n\020\030\032\0020\031X\002"}, d2 = {"DesktopAiPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "aiMessageShape", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "AiStatus", "EditionAiStatus", "AiOperationPicker", "operation", "Lcom/aibrowser/desktop/model/DesktopAiOperation;", "(Lcom/aibrowser/desktop/model/DesktopAiOperation;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "AiContextControls", "AI Browser:desktop-app", "input", "", "expanded", ""})
public final class DesktopAiPanelKt {
  public static final void DesktopAiPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -1376311488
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
    //   139: ifeq -> 1556
    //   142: aload_2
    //   143: dup
    //   144: astore #7
    //   146: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   151: dup
    //   152: astore #5
    //   154: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   157: pop
    //   158: invokestatic getEmpty : ()Ljava/lang/Object;
    //   161: if_acmpne -> 188
    //   164: ldc ''
    //   166: aconst_null
    //   167: iconst_2
    //   168: aconst_null
    //   169: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   172: astore #8
    //   174: aload #7
    //   176: aload #8
    //   178: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   183: aload #8
    //   185: goto -> 190
    //   188: aload #5
    //   190: checkcast androidx/compose/runtime/MutableState
    //   193: dup
    //   194: astore #6
    //   196: astore #5
    //   198: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   201: checkcast androidx/compose/ui/Modifier
    //   204: fconst_0
    //   205: iconst_1
    //   206: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   209: ldc 12.0
    //   211: invokestatic constructor-impl : (F)F
    //   214: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   217: astore #6
    //   219: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   222: pop
    //   223: ldc 8.0
    //   225: invokestatic constructor-impl : (F)F
    //   228: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   231: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   234: astore #7
    //   236: aload_2
    //   237: astore #9
    //   239: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   242: pop
    //   243: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   246: astore #8
    //   248: aload #7
    //   250: aload #8
    //   252: aload #9
    //   254: bipush #6
    //   256: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   259: astore #8
    //   261: aload #6
    //   263: astore #6
    //   265: aload #8
    //   267: astore #7
    //   269: aload #9
    //   271: dup
    //   272: astore #8
    //   274: iconst_0
    //   275: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   278: invokestatic hashCode : (J)I
    //   281: istore #9
    //   283: aload #8
    //   285: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   290: astore #10
    //   292: aload #8
    //   294: aload #6
    //   296: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   299: astore #6
    //   301: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   304: pop
    //   305: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   308: astore #11
    //   310: aload #8
    //   312: dup
    //   313: astore #8
    //   315: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   320: instanceof androidx/compose/runtime/Applier
    //   323: ifne -> 329
    //   326: invokestatic invalidApplier : ()V
    //   329: aload #8
    //   331: invokeinterface startReusableNode : ()V
    //   336: aload #8
    //   338: invokeinterface getInserting : ()Z
    //   343: ifeq -> 358
    //   346: aload #8
    //   348: aload #11
    //   350: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   355: goto -> 365
    //   358: aload #8
    //   360: invokeinterface useNode : ()V
    //   365: aload #8
    //   367: dup
    //   368: astore #12
    //   370: dup
    //   371: astore #11
    //   373: aload #7
    //   375: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   378: pop
    //   379: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   382: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   385: aload #11
    //   387: aload #10
    //   389: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   392: pop
    //   393: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   396: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   399: aload #11
    //   401: iload #9
    //   403: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   406: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   409: pop
    //   410: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   413: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   416: aload #11
    //   418: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   421: pop
    //   422: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   425: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   428: aload #11
    //   430: aload #6
    //   432: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   435: pop
    //   436: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   439: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   442: aload #8
    //   444: astore #6
    //   446: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   449: aload #6
    //   451: astore #6
    //   453: checkcast androidx/compose/foundation/layout/ColumnScope
    //   456: astore #7
    //   458: aload_0
    //   459: aload_1
    //   460: aload #6
    //   462: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   465: bipush #14
    //   467: iload #4
    //   469: iand
    //   470: ior
    //   471: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   474: iconst_3
    //   475: ishl
    //   476: ior
    //   477: bipush #112
    //   479: iload #4
    //   481: iand
    //   482: ior
    //   483: invokestatic AiStatus : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   486: aload_0
    //   487: invokevirtual getAiOperation : ()Lcom/aibrowser/desktop/model/DesktopAiOperation;
    //   490: aload_1
    //   491: aload #6
    //   493: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   496: iconst_3
    //   497: ishl
    //   498: bipush #112
    //   500: iload #4
    //   502: iand
    //   503: ior
    //   504: invokestatic AiOperationPicker : (Lcom/aibrowser/desktop/model/DesktopAiOperation;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   507: aload_0
    //   508: aload_1
    //   509: aload #6
    //   511: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   514: bipush #14
    //   516: iload #4
    //   518: iand
    //   519: ior
    //   520: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   523: iconst_3
    //   524: ishl
    //   525: ior
    //   526: bipush #112
    //   528: iload #4
    //   530: iand
    //   531: ior
    //   532: invokestatic AiContextControls : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   535: aload #7
    //   537: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   540: checkcast androidx/compose/ui/Modifier
    //   543: fconst_1
    //   544: iconst_0
    //   545: iconst_2
    //   546: aconst_null
    //   547: invokestatic weight$default : (Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   550: fconst_0
    //   551: iconst_1
    //   552: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   555: aconst_null
    //   556: aconst_null
    //   557: iconst_0
    //   558: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   561: pop
    //   562: ldc 8.0
    //   564: invokestatic constructor-impl : (F)F
    //   567: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   570: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   573: aconst_null
    //   574: aconst_null
    //   575: iconst_0
    //   576: aconst_null
    //   577: aload #6
    //   579: astore #9
    //   581: iload #4
    //   583: bipush #14
    //   585: iand
    //   586: iconst_4
    //   587: if_icmpeq -> 608
    //   590: iload #4
    //   592: bipush #8
    //   594: iand
    //   595: ifeq -> 612
    //   598: aload_2
    //   599: aload_0
    //   600: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   605: ifeq -> 612
    //   608: iconst_1
    //   609: goto -> 613
    //   612: iconst_0
    //   613: istore #10
    //   615: aload #9
    //   617: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   622: astore #7
    //   624: iload #10
    //   626: ifne -> 641
    //   629: aload #7
    //   631: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   634: pop
    //   635: invokestatic getEmpty : ()Ljava/lang/Object;
    //   638: if_acmpne -> 689
    //   641: pop
    //   642: pop
    //   643: pop
    //   644: pop
    //   645: astore #7
    //   647: pop
    //   648: pop
    //   649: pop
    //   650: astore #10
    //   652: aload_0
    //   653: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function1;
    //   658: astore #11
    //   660: aload #10
    //   662: aconst_null
    //   663: aconst_null
    //   664: iconst_0
    //   665: aload #7
    //   667: aconst_null
    //   668: aconst_null
    //   669: iconst_0
    //   670: aconst_null
    //   671: aload #11
    //   673: astore #7
    //   675: aload #9
    //   677: aload #7
    //   679: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   684: aload #7
    //   686: goto -> 691
    //   689: aload #7
    //   691: checkcast kotlin/jvm/functions/Function1
    //   694: dup
    //   695: astore #7
    //   697: aload #6
    //   699: sipush #24576
    //   702: sipush #494
    //   705: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   708: aload #5
    //   710: invokestatic DesktopAiPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   713: astore #7
    //   715: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   718: checkcast androidx/compose/ui/Modifier
    //   721: fconst_0
    //   722: iconst_1
    //   723: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   726: astore #9
    //   728: aload #7
    //   730: aload #6
    //   732: dup
    //   733: astore #11
    //   735: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   740: dup
    //   741: astore #10
    //   743: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   746: pop
    //   747: invokestatic getEmpty : ()Ljava/lang/Object;
    //   750: if_acmpne -> 781
    //   753: astore #10
    //   755: aload #5
    //   757: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   762: aload #10
    //   764: swap
    //   765: astore #10
    //   767: aload #11
    //   769: aload #10
    //   771: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   776: aload #10
    //   778: goto -> 783
    //   781: aload #10
    //   783: checkcast kotlin/jvm/functions/Function1
    //   786: dup
    //   787: astore #10
    //   789: aload #9
    //   791: iconst_0
    //   792: iconst_0
    //   793: aconst_null
    //   794: aconst_null
    //   795: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   798: pop
    //   799: invokestatic getLambda$-2069229073$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   802: aconst_null
    //   803: aconst_null
    //   804: aconst_null
    //   805: aconst_null
    //   806: aconst_null
    //   807: iconst_0
    //   808: aconst_null
    //   809: aconst_null
    //   810: aconst_null
    //   811: iconst_0
    //   812: iconst_5
    //   813: iconst_2
    //   814: aconst_null
    //   815: aconst_null
    //   816: aconst_null
    //   817: aload #6
    //   819: ldc 12583344
    //   821: ldc 905969664
    //   823: iconst_0
    //   824: ldc 7602040
    //   826: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   829: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   832: pop
    //   833: ldc 8.0
    //   835: invokestatic constructor-impl : (F)F
    //   838: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   841: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   844: astore #9
    //   846: aload #6
    //   848: astore #11
    //   850: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   853: checkcast androidx/compose/ui/Modifier
    //   856: astore #7
    //   858: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   861: pop
    //   862: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   865: astore #10
    //   867: aload #9
    //   869: aload #10
    //   871: aload #11
    //   873: bipush #6
    //   875: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   878: astore #10
    //   880: aload #7
    //   882: astore #7
    //   884: aload #10
    //   886: astore #6
    //   888: aload #11
    //   890: dup
    //   891: astore #10
    //   893: iconst_0
    //   894: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   897: invokestatic hashCode : (J)I
    //   900: istore #9
    //   902: aload #10
    //   904: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   909: astore #11
    //   911: aload #10
    //   913: aload #7
    //   915: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   918: astore #7
    //   920: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   923: pop
    //   924: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   927: astore #12
    //   929: aload #10
    //   931: dup
    //   932: astore #10
    //   934: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   939: instanceof androidx/compose/runtime/Applier
    //   942: ifne -> 948
    //   945: invokestatic invalidApplier : ()V
    //   948: aload #10
    //   950: invokeinterface startReusableNode : ()V
    //   955: aload #10
    //   957: invokeinterface getInserting : ()Z
    //   962: ifeq -> 977
    //   965: aload #10
    //   967: aload #12
    //   969: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   974: goto -> 984
    //   977: aload #10
    //   979: invokeinterface useNode : ()V
    //   984: aload #10
    //   986: dup
    //   987: astore #12
    //   989: dup
    //   990: astore #12
    //   992: aload #6
    //   994: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   997: pop
    //   998: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1001: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1004: aload #12
    //   1006: aload #11
    //   1008: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1011: pop
    //   1012: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1015: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1018: aload #12
    //   1020: iload #9
    //   1022: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1025: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1028: pop
    //   1029: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1032: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1035: aload #12
    //   1037: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1040: pop
    //   1041: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1044: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1047: aload #12
    //   1049: aload #7
    //   1051: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1054: pop
    //   1055: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1058: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1061: aload #10
    //   1063: astore #6
    //   1065: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1068: aload #6
    //   1070: astore #6
    //   1072: checkcast androidx/compose/foundation/layout/RowScope
    //   1075: pop
    //   1076: aload_0
    //   1077: invokevirtual getAiGenerating : ()Z
    //   1080: ifeq -> 1230
    //   1083: aload #6
    //   1085: ldc -1451635917
    //   1087: invokeinterface startReplaceGroup : (I)V
    //   1092: aload #6
    //   1094: astore #7
    //   1096: iload #4
    //   1098: bipush #112
    //   1100: iand
    //   1101: bipush #32
    //   1103: if_icmpeq -> 1124
    //   1106: iload #4
    //   1108: bipush #64
    //   1110: iand
    //   1111: ifeq -> 1128
    //   1114: aload_2
    //   1115: aload_1
    //   1116: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1121: ifeq -> 1128
    //   1124: iconst_1
    //   1125: goto -> 1129
    //   1128: iconst_0
    //   1129: istore #9
    //   1131: aload #7
    //   1133: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1138: astore #11
    //   1140: iload #9
    //   1142: ifne -> 1157
    //   1145: aload #11
    //   1147: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1150: pop
    //   1151: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1154: if_acmpne -> 1184
    //   1157: new com/aibrowser/desktop/DesktopAiPanelKt$DesktopAiPanel$1$3$1$1
    //   1160: dup
    //   1161: aload_1
    //   1162: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1165: checkcast kotlin/reflect/KFunction
    //   1168: astore #9
    //   1170: aload #7
    //   1172: aload #9
    //   1174: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1179: aload #9
    //   1181: goto -> 1186
    //   1184: aload #11
    //   1186: checkcast kotlin/reflect/KFunction
    //   1189: dup
    //   1190: astore #7
    //   1192: checkcast kotlin/jvm/functions/Function0
    //   1195: aconst_null
    //   1196: iconst_0
    //   1197: aconst_null
    //   1198: aconst_null
    //   1199: aconst_null
    //   1200: aconst_null
    //   1201: aconst_null
    //   1202: aconst_null
    //   1203: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1206: pop
    //   1207: invokestatic getLambda$981806501$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1210: aload #6
    //   1212: ldc 805306368
    //   1214: sipush #510
    //   1217: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1220: aload #6
    //   1222: invokeinterface endReplaceGroup : ()V
    //   1227: goto -> 1411
    //   1230: aload #6
    //   1232: ldc -1451536717
    //   1234: invokeinterface startReplaceGroup : (I)V
    //   1239: aload #6
    //   1241: astore #7
    //   1243: iload #4
    //   1245: bipush #112
    //   1247: iand
    //   1248: bipush #32
    //   1250: if_icmpeq -> 1271
    //   1253: iload #4
    //   1255: bipush #64
    //   1257: iand
    //   1258: ifeq -> 1275
    //   1261: aload_2
    //   1262: aload_1
    //   1263: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1268: ifeq -> 1275
    //   1271: iconst_1
    //   1272: goto -> 1276
    //   1275: iconst_0
    //   1276: istore #9
    //   1278: aload #7
    //   1280: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1285: astore #11
    //   1287: iload #9
    //   1289: ifne -> 1304
    //   1292: aload #11
    //   1294: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1297: pop
    //   1298: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1301: if_acmpne -> 1328
    //   1304: aload_1
    //   1305: aload #5
    //   1307: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   1312: astore #9
    //   1314: aload #7
    //   1316: aload #9
    //   1318: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1323: aload #9
    //   1325: goto -> 1330
    //   1328: aload #11
    //   1330: checkcast kotlin/jvm/functions/Function0
    //   1333: dup
    //   1334: astore #7
    //   1336: aconst_null
    //   1337: aload #5
    //   1339: invokestatic DesktopAiPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   1342: checkcast java/lang/CharSequence
    //   1345: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   1348: ifne -> 1355
    //   1351: iconst_1
    //   1352: goto -> 1356
    //   1355: iconst_0
    //   1356: ifeq -> 1380
    //   1359: aload_0
    //   1360: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1363: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.LOADING : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1366: if_acmpeq -> 1380
    //   1369: aload_0
    //   1370: invokevirtual getPdfContextStage : ()Lcom/aibrowser/desktop/model/DesktopPdfContextStage;
    //   1373: ifnonnull -> 1380
    //   1376: iconst_1
    //   1377: goto -> 1381
    //   1380: iconst_0
    //   1381: aconst_null
    //   1382: aconst_null
    //   1383: aconst_null
    //   1384: aconst_null
    //   1385: aconst_null
    //   1386: aconst_null
    //   1387: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1390: pop
    //   1391: invokestatic getLambda$1949213614$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1394: aload #6
    //   1396: ldc 805306368
    //   1398: sipush #506
    //   1401: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1404: aload #6
    //   1406: invokeinterface endReplaceGroup : ()V
    //   1411: aload #6
    //   1413: astore #7
    //   1415: iload #4
    //   1417: bipush #112
    //   1419: iand
    //   1420: bipush #32
    //   1422: if_icmpeq -> 1443
    //   1425: iload #4
    //   1427: bipush #64
    //   1429: iand
    //   1430: ifeq -> 1447
    //   1433: aload_2
    //   1434: aload_1
    //   1435: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1440: ifeq -> 1447
    //   1443: iconst_1
    //   1444: goto -> 1448
    //   1447: iconst_0
    //   1448: istore #9
    //   1450: aload #7
    //   1452: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1457: astore #11
    //   1459: iload #9
    //   1461: ifne -> 1476
    //   1464: aload #11
    //   1466: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1469: pop
    //   1470: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1473: if_acmpne -> 1503
    //   1476: new com/aibrowser/desktop/DesktopAiPanelKt$DesktopAiPanel$1$3$3$1
    //   1479: dup
    //   1480: aload_1
    //   1481: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1484: checkcast kotlin/reflect/KFunction
    //   1487: astore #9
    //   1489: aload #7
    //   1491: aload #9
    //   1493: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1498: aload #9
    //   1500: goto -> 1505
    //   1503: aload #11
    //   1505: checkcast kotlin/reflect/KFunction
    //   1508: dup
    //   1509: astore #7
    //   1511: checkcast kotlin/jvm/functions/Function0
    //   1514: aconst_null
    //   1515: iconst_0
    //   1516: aconst_null
    //   1517: aconst_null
    //   1518: aconst_null
    //   1519: aconst_null
    //   1520: aconst_null
    //   1521: aconst_null
    //   1522: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1525: pop
    //   1526: invokestatic getLambda$-2132160500$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1529: aload #6
    //   1531: ldc 805306368
    //   1533: sipush #510
    //   1536: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1539: aload #10
    //   1541: invokeinterface endNode : ()V
    //   1546: aload #8
    //   1548: invokeinterface endNode : ()V
    //   1553: goto -> 1562
    //   1556: aload_2
    //   1557: invokeinterface skipToGroupEnd : ()V
    //   1562: aload_2
    //   1563: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1568: dup
    //   1569: ifnull -> 1586
    //   1572: aload_0
    //   1573: aload_1
    //   1574: iload_3
    //   1575: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1580: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1585: return
    //   1586: pop
    //   1587: return
  }
  
  private static final void AiStatus(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1273061190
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
    //   127: ifeq -> 1010
    //   130: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   133: checkcast androidx/compose/runtime/CompositionLocal
    //   136: astore #5
    //   138: aload_2
    //   139: dup
    //   140: astore #6
    //   142: aload #5
    //   144: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   149: dup
    //   150: astore #5
    //   152: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   155: if_acmpeq -> 225
    //   158: aload_2
    //   159: ldc 1204833467
    //   161: invokeinterface startReplaceGroup : (I)V
    //   166: aload_0
    //   167: aload_1
    //   168: aload_2
    //   169: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   172: bipush #14
    //   174: iload #4
    //   176: iand
    //   177: ior
    //   178: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   181: iconst_3
    //   182: ishl
    //   183: ior
    //   184: bipush #112
    //   186: iload #4
    //   188: iand
    //   189: ior
    //   190: invokestatic EditionAiStatus : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   193: aload_2
    //   194: invokeinterface endReplaceGroup : ()V
    //   199: aload_2
    //   200: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   205: dup
    //   206: ifnull -> 223
    //   209: aload_0
    //   210: aload_1
    //   211: iload_3
    //   212: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   217: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   222: return
    //   223: pop
    //   224: return
    //   225: aload_2
    //   226: ldc 1204895932
    //   228: invokeinterface startReplaceGroup : (I)V
    //   233: aload_2
    //   234: invokeinterface endReplaceGroup : ()V
    //   239: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   242: checkcast androidx/compose/ui/Modifier
    //   245: fconst_0
    //   246: iconst_1
    //   247: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   250: astore #5
    //   252: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   255: pop
    //   256: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   259: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   262: astore #6
    //   264: aload_2
    //   265: astore #8
    //   267: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   270: pop
    //   271: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   274: astore #7
    //   276: aload #6
    //   278: aload #7
    //   280: aload #8
    //   282: bipush #6
    //   284: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   287: astore #6
    //   289: aload #5
    //   291: astore #5
    //   293: aload #6
    //   295: astore #6
    //   297: aload #8
    //   299: dup
    //   300: astore #7
    //   302: iconst_0
    //   303: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   306: invokestatic hashCode : (J)I
    //   309: istore #8
    //   311: aload #7
    //   313: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   318: astore #9
    //   320: aload #7
    //   322: aload #5
    //   324: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   327: astore #5
    //   329: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   332: pop
    //   333: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   336: astore #10
    //   338: aload #7
    //   340: dup
    //   341: astore #7
    //   343: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   348: instanceof androidx/compose/runtime/Applier
    //   351: ifne -> 357
    //   354: invokestatic invalidApplier : ()V
    //   357: aload #7
    //   359: invokeinterface startReusableNode : ()V
    //   364: aload #7
    //   366: invokeinterface getInserting : ()Z
    //   371: ifeq -> 386
    //   374: aload #7
    //   376: aload #10
    //   378: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   383: goto -> 393
    //   386: aload #7
    //   388: invokeinterface useNode : ()V
    //   393: aload #7
    //   395: dup
    //   396: astore #12
    //   398: dup
    //   399: astore #10
    //   401: aload #6
    //   403: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   406: pop
    //   407: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   410: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   413: aload #10
    //   415: aload #9
    //   417: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   420: pop
    //   421: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   424: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   427: aload #10
    //   429: iload #8
    //   431: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   434: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   437: pop
    //   438: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   441: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   444: aload #10
    //   446: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   449: pop
    //   450: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   453: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   456: aload #10
    //   458: aload #5
    //   460: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   463: pop
    //   464: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   467: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   470: aload #7
    //   472: astore #5
    //   474: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   477: aload #5
    //   479: astore #5
    //   481: checkcast androidx/compose/foundation/layout/RowScope
    //   484: dup
    //   485: astore #6
    //   487: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   490: checkcast androidx/compose/ui/Modifier
    //   493: fconst_1
    //   494: iconst_0
    //   495: iconst_2
    //   496: aconst_null
    //   497: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   500: astore #6
    //   502: aload #5
    //   504: astore #8
    //   506: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   509: pop
    //   510: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   513: astore #9
    //   515: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   518: pop
    //   519: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   522: astore #10
    //   524: aload #9
    //   526: aload #10
    //   528: aload #8
    //   530: iconst_0
    //   531: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   534: astore #9
    //   536: aload #6
    //   538: astore #6
    //   540: aload #9
    //   542: astore #9
    //   544: aload #8
    //   546: dup
    //   547: astore #8
    //   549: iconst_0
    //   550: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   553: invokestatic hashCode : (J)I
    //   556: istore #10
    //   558: aload #8
    //   560: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   565: astore #11
    //   567: aload #8
    //   569: aload #6
    //   571: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   574: astore #6
    //   576: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   579: pop
    //   580: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   583: astore #12
    //   585: aload #8
    //   587: dup
    //   588: astore #8
    //   590: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   595: instanceof androidx/compose/runtime/Applier
    //   598: ifne -> 604
    //   601: invokestatic invalidApplier : ()V
    //   604: aload #8
    //   606: invokeinterface startReusableNode : ()V
    //   611: aload #8
    //   613: invokeinterface getInserting : ()Z
    //   618: ifeq -> 633
    //   621: aload #8
    //   623: aload #12
    //   625: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   630: goto -> 640
    //   633: aload #8
    //   635: invokeinterface useNode : ()V
    //   640: aload #8
    //   642: dup
    //   643: astore #12
    //   645: dup
    //   646: astore #12
    //   648: aload #9
    //   650: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   653: pop
    //   654: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   657: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   660: aload #12
    //   662: aload #11
    //   664: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   667: pop
    //   668: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   671: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   674: aload #12
    //   676: iload #10
    //   678: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   681: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   684: pop
    //   685: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   688: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   691: aload #12
    //   693: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   696: pop
    //   697: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   700: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   703: aload #12
    //   705: aload #6
    //   707: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   710: pop
    //   711: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   714: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   717: aload #8
    //   719: astore #6
    //   721: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   724: aload #6
    //   726: astore #6
    //   728: checkcast androidx/compose/foundation/layout/ColumnScope
    //   731: pop
    //   732: ldc 'Qwen3 0.6B INT4 • private on-device AI'
    //   734: aconst_null
    //   735: lconst_0
    //   736: aconst_null
    //   737: lconst_0
    //   738: aconst_null
    //   739: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   742: pop
    //   743: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   746: aconst_null
    //   747: lconst_0
    //   748: aconst_null
    //   749: aconst_null
    //   750: lconst_0
    //   751: iconst_0
    //   752: iconst_0
    //   753: iconst_0
    //   754: iconst_0
    //   755: aconst_null
    //   756: aconst_null
    //   757: aload #6
    //   759: ldc 1572870
    //   761: iconst_0
    //   762: ldc 262078
    //   764: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   767: aload_0
    //   768: invokevirtual getAiRuntimeMessage : ()Ljava/lang/String;
    //   771: aconst_null
    //   772: lconst_0
    //   773: aconst_null
    //   774: lconst_0
    //   775: aconst_null
    //   776: aconst_null
    //   777: aconst_null
    //   778: lconst_0
    //   779: aconst_null
    //   780: aconst_null
    //   781: lconst_0
    //   782: iconst_0
    //   783: iconst_0
    //   784: iconst_0
    //   785: iconst_0
    //   786: aconst_null
    //   787: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   790: pop
    //   791: aload #6
    //   793: bipush #6
    //   795: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   798: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   801: aload #6
    //   803: iconst_0
    //   804: iconst_0
    //   805: ldc 131070
    //   807: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   810: aload #8
    //   812: invokeinterface endNode : ()V
    //   817: aload_0
    //   818: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   821: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.NOT_LOADED : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   824: if_acmpeq -> 837
    //   827: aload_0
    //   828: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   831: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.FAILED : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   834: if_acmpne -> 984
    //   837: aload #5
    //   839: ldc 1698087306
    //   841: invokeinterface startReplaceGroup : (I)V
    //   846: aload #5
    //   848: astore #9
    //   850: iload #4
    //   852: bipush #112
    //   854: iand
    //   855: bipush #32
    //   857: if_icmpeq -> 878
    //   860: iload #4
    //   862: bipush #64
    //   864: iand
    //   865: ifeq -> 882
    //   868: aload_2
    //   869: aload_1
    //   870: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   875: ifeq -> 882
    //   878: iconst_1
    //   879: goto -> 883
    //   882: iconst_0
    //   883: istore #10
    //   885: aload #9
    //   887: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   892: astore #4
    //   894: iload #10
    //   896: ifne -> 911
    //   899: aload #4
    //   901: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   904: pop
    //   905: invokestatic getEmpty : ()Ljava/lang/Object;
    //   908: if_acmpne -> 938
    //   911: new com/aibrowser/desktop/DesktopAiPanelKt$AiStatus$2$2$1
    //   914: dup
    //   915: aload_1
    //   916: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   919: checkcast kotlin/reflect/KFunction
    //   922: astore #6
    //   924: aload #9
    //   926: aload #6
    //   928: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   933: aload #6
    //   935: goto -> 940
    //   938: aload #4
    //   940: checkcast kotlin/reflect/KFunction
    //   943: dup
    //   944: astore #6
    //   946: checkcast kotlin/jvm/functions/Function0
    //   949: aconst_null
    //   950: iconst_0
    //   951: aconst_null
    //   952: aconst_null
    //   953: aconst_null
    //   954: aconst_null
    //   955: aconst_null
    //   956: aconst_null
    //   957: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   960: pop
    //   961: invokestatic getLambda$1841382903$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   964: aload #5
    //   966: ldc 805306368
    //   968: sipush #510
    //   971: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   974: aload #5
    //   976: invokeinterface endReplaceGroup : ()V
    //   981: goto -> 1000
    //   984: aload #5
    //   986: ldc 1698162264
    //   988: invokeinterface startReplaceGroup : (I)V
    //   993: aload #5
    //   995: invokeinterface endReplaceGroup : ()V
    //   1000: aload #7
    //   1002: invokeinterface endNode : ()V
    //   1007: goto -> 1016
    //   1010: aload_2
    //   1011: invokeinterface skipToGroupEnd : ()V
    //   1016: aload_2
    //   1017: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1022: dup
    //   1023: ifnull -> 1040
    //   1026: aload_0
    //   1027: aload_1
    //   1028: iload_3
    //   1029: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1034: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1039: return
    //   1040: pop
    //   1041: return
  }
  
  private static final void EditionAiStatus(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 2140265796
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
    //   127: ifeq -> 1633
    //   130: aload_0
    //   131: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   134: astore #6
    //   136: aload_2
    //   137: astore #8
    //   139: aload_2
    //   140: aload #6
    //   142: checkcast java/lang/Enum
    //   145: invokevirtual ordinal : ()I
    //   148: invokeinterface changed : (I)Z
    //   153: istore #9
    //   155: aload #8
    //   157: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   162: astore #5
    //   164: iload #9
    //   166: ifne -> 181
    //   169: aload #5
    //   171: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   174: pop
    //   175: invokestatic getEmpty : ()Ljava/lang/Object;
    //   178: if_acmpne -> 221
    //   181: aload_0
    //   182: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   185: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.FAILED : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   188: if_acmpne -> 195
    //   191: iconst_1
    //   192: goto -> 196
    //   195: iconst_0
    //   196: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   199: aconst_null
    //   200: iconst_2
    //   201: aconst_null
    //   202: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   205: astore #7
    //   207: aload #8
    //   209: aload #7
    //   211: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   216: aload #7
    //   218: goto -> 223
    //   221: aload #5
    //   223: checkcast androidx/compose/runtime/MutableState
    //   226: dup
    //   227: astore #7
    //   229: astore #5
    //   231: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   234: checkcast androidx/compose/ui/Modifier
    //   237: fconst_0
    //   238: iconst_1
    //   239: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   242: astore #6
    //   244: aload_2
    //   245: astore #9
    //   247: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   250: pop
    //   251: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   254: astore #7
    //   256: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   259: pop
    //   260: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   263: astore #8
    //   265: aload #7
    //   267: aload #8
    //   269: aload #9
    //   271: iconst_0
    //   272: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   275: astore #7
    //   277: aload #6
    //   279: astore #6
    //   281: aload #7
    //   283: astore #7
    //   285: aload #9
    //   287: dup
    //   288: astore #8
    //   290: iconst_0
    //   291: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   294: invokestatic hashCode : (J)I
    //   297: istore #9
    //   299: aload #8
    //   301: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   306: astore #10
    //   308: aload #8
    //   310: aload #6
    //   312: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   315: astore #6
    //   317: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   320: pop
    //   321: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   324: astore #11
    //   326: aload #8
    //   328: dup
    //   329: astore #8
    //   331: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   336: instanceof androidx/compose/runtime/Applier
    //   339: ifne -> 345
    //   342: invokestatic invalidApplier : ()V
    //   345: aload #8
    //   347: invokeinterface startReusableNode : ()V
    //   352: aload #8
    //   354: invokeinterface getInserting : ()Z
    //   359: ifeq -> 374
    //   362: aload #8
    //   364: aload #11
    //   366: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   371: goto -> 381
    //   374: aload #8
    //   376: invokeinterface useNode : ()V
    //   381: aload #8
    //   383: dup
    //   384: astore #15
    //   386: dup
    //   387: astore #11
    //   389: aload #7
    //   391: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   394: pop
    //   395: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   398: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   401: aload #11
    //   403: aload #10
    //   405: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   408: pop
    //   409: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   412: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   415: aload #11
    //   417: iload #9
    //   419: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   422: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   425: pop
    //   426: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   429: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   432: aload #11
    //   434: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   437: pop
    //   438: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   441: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   444: aload #11
    //   446: aload #6
    //   448: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   451: pop
    //   452: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   455: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   458: aload #8
    //   460: astore #6
    //   462: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   465: aload #6
    //   467: astore #6
    //   469: checkcast androidx/compose/foundation/layout/ColumnScope
    //   472: pop
    //   473: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   476: checkcast androidx/compose/ui/Modifier
    //   479: fconst_0
    //   480: iconst_1
    //   481: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   484: astore #7
    //   486: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   489: pop
    //   490: ldc 8.0
    //   492: invokestatic constructor-impl : (F)F
    //   495: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   498: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   501: astore #9
    //   503: aload #6
    //   505: astore #11
    //   507: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   510: pop
    //   511: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   514: astore #10
    //   516: aload #9
    //   518: aload #10
    //   520: aload #11
    //   522: bipush #6
    //   524: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   527: astore #9
    //   529: aload #7
    //   531: astore #7
    //   533: aload #9
    //   535: astore #9
    //   537: aload #11
    //   539: dup
    //   540: astore #10
    //   542: iconst_0
    //   543: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   546: invokestatic hashCode : (J)I
    //   549: istore #11
    //   551: aload #10
    //   553: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   558: astore #12
    //   560: aload #10
    //   562: aload #7
    //   564: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   567: astore #7
    //   569: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   572: pop
    //   573: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   576: astore #13
    //   578: aload #10
    //   580: dup
    //   581: astore #10
    //   583: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   588: instanceof androidx/compose/runtime/Applier
    //   591: ifne -> 597
    //   594: invokestatic invalidApplier : ()V
    //   597: aload #10
    //   599: invokeinterface startReusableNode : ()V
    //   604: aload #10
    //   606: invokeinterface getInserting : ()Z
    //   611: ifeq -> 626
    //   614: aload #10
    //   616: aload #13
    //   618: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   623: goto -> 633
    //   626: aload #10
    //   628: invokeinterface useNode : ()V
    //   633: aload #10
    //   635: dup
    //   636: astore #15
    //   638: dup
    //   639: astore #13
    //   641: aload #9
    //   643: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   646: pop
    //   647: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   650: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   653: aload #13
    //   655: aload #12
    //   657: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   660: pop
    //   661: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   664: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   667: aload #13
    //   669: iload #11
    //   671: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   674: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   677: pop
    //   678: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   681: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   684: aload #13
    //   686: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   689: pop
    //   690: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   693: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   696: aload #13
    //   698: aload #7
    //   700: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   703: pop
    //   704: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   707: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   710: aload #10
    //   712: astore #7
    //   714: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   717: aload #7
    //   719: astore #7
    //   721: checkcast androidx/compose/foundation/layout/RowScope
    //   724: dup
    //   725: astore #9
    //   727: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   730: checkcast androidx/compose/ui/Modifier
    //   733: fconst_1
    //   734: iconst_0
    //   735: iconst_2
    //   736: aconst_null
    //   737: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   740: astore #9
    //   742: aload #7
    //   744: astore #11
    //   746: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   749: pop
    //   750: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   753: astore #12
    //   755: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   758: pop
    //   759: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   762: astore #13
    //   764: aload #12
    //   766: aload #13
    //   768: aload #11
    //   770: iconst_0
    //   771: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   774: astore #12
    //   776: aload #9
    //   778: astore #9
    //   780: aload #12
    //   782: astore #12
    //   784: aload #11
    //   786: dup
    //   787: astore #11
    //   789: iconst_0
    //   790: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   793: invokestatic hashCode : (J)I
    //   796: istore #13
    //   798: aload #11
    //   800: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   805: astore #14
    //   807: aload #11
    //   809: aload #9
    //   811: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   814: astore #9
    //   816: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   819: pop
    //   820: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   823: astore #15
    //   825: aload #11
    //   827: dup
    //   828: astore #11
    //   830: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   835: instanceof androidx/compose/runtime/Applier
    //   838: ifne -> 844
    //   841: invokestatic invalidApplier : ()V
    //   844: aload #11
    //   846: invokeinterface startReusableNode : ()V
    //   851: aload #11
    //   853: invokeinterface getInserting : ()Z
    //   858: ifeq -> 873
    //   861: aload #11
    //   863: aload #15
    //   865: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   870: goto -> 880
    //   873: aload #11
    //   875: invokeinterface useNode : ()V
    //   880: aload #11
    //   882: dup
    //   883: astore #15
    //   885: dup
    //   886: astore #15
    //   888: aload #12
    //   890: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   893: pop
    //   894: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   897: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   900: aload #15
    //   902: aload #14
    //   904: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   907: pop
    //   908: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   911: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   914: aload #15
    //   916: iload #13
    //   918: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   921: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   924: pop
    //   925: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   928: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   931: aload #15
    //   933: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   936: pop
    //   937: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   940: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   943: aload #15
    //   945: aload #9
    //   947: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   950: pop
    //   951: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   954: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   957: aload #11
    //   959: astore #9
    //   961: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   964: aload #9
    //   966: astore #9
    //   968: checkcast androidx/compose/foundation/layout/ColumnScope
    //   971: pop
    //   972: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   975: pop
    //   976: aload #9
    //   978: bipush #6
    //   980: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   983: invokevirtual getLabelLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   986: astore #12
    //   988: ldc 'Qwen3 0.6B INT4'
    //   990: aconst_null
    //   991: lconst_0
    //   992: aconst_null
    //   993: lconst_0
    //   994: aconst_null
    //   995: aconst_null
    //   996: aconst_null
    //   997: lconst_0
    //   998: aconst_null
    //   999: aconst_null
    //   1000: lconst_0
    //   1001: iconst_0
    //   1002: iconst_0
    //   1003: iconst_1
    //   1004: iconst_0
    //   1005: aconst_null
    //   1006: aload #12
    //   1008: aload #9
    //   1010: bipush #6
    //   1012: sipush #24576
    //   1015: ldc 114686
    //   1017: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1020: aload_0
    //   1021: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1024: getstatic com/aibrowser/desktop/DesktopAiPanelKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   1027: swap
    //   1028: invokevirtual ordinal : ()I
    //   1031: iaload
    //   1032: tableswitch default -> 1084, 1 -> 1064, 2 -> 1069, 3 -> 1074, 4 -> 1079
    //   1064: ldc 'Model not loaded'
    //   1066: goto -> 1092
    //   1069: ldc 'Loading on-device model'
    //   1071: goto -> 1092
    //   1074: ldc 'Ready offline'
    //   1076: goto -> 1092
    //   1079: ldc 'Model error'
    //   1081: goto -> 1092
    //   1084: new kotlin/NoWhenBranchMatchedException
    //   1087: dup
    //   1088: invokespecial <init> : ()V
    //   1091: athrow
    //   1092: astore #12
    //   1094: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1097: pop
    //   1098: aload #9
    //   1100: bipush #6
    //   1102: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1105: invokevirtual getLabelSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   1108: astore #13
    //   1110: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   1113: pop
    //   1114: invokestatic access$getEllipsis$cp : ()I
    //   1117: istore #14
    //   1119: aload #12
    //   1121: aconst_null
    //   1122: lconst_0
    //   1123: aconst_null
    //   1124: lconst_0
    //   1125: aconst_null
    //   1126: aconst_null
    //   1127: aconst_null
    //   1128: lconst_0
    //   1129: aconst_null
    //   1130: aconst_null
    //   1131: lconst_0
    //   1132: iload #14
    //   1134: iconst_0
    //   1135: iconst_1
    //   1136: iconst_0
    //   1137: aconst_null
    //   1138: aload #13
    //   1140: aload #9
    //   1142: iconst_0
    //   1143: sipush #24960
    //   1146: ldc 110590
    //   1148: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1151: aload #11
    //   1153: invokeinterface endNode : ()V
    //   1158: iconst_2
    //   1159: anewarray com/aibrowser/desktop/model/DesktopAiRuntimeState
    //   1162: dup
    //   1163: astore #9
    //   1165: iconst_0
    //   1166: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.NOT_LOADED : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1169: aastore
    //   1170: aload #9
    //   1172: iconst_1
    //   1173: getstatic com/aibrowser/desktop/model/DesktopAiRuntimeState.FAILED : Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1176: aastore
    //   1177: aload #9
    //   1179: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   1182: aload_0
    //   1183: invokevirtual getAiRuntime : ()Lcom/aibrowser/desktop/model/DesktopAiRuntimeState;
    //   1186: invokeinterface contains : (Ljava/lang/Object;)Z
    //   1191: ifeq -> 1341
    //   1194: aload #7
    //   1196: ldc -242518206
    //   1198: invokeinterface startReplaceGroup : (I)V
    //   1203: aload #7
    //   1205: astore #12
    //   1207: iload #4
    //   1209: bipush #112
    //   1211: iand
    //   1212: bipush #32
    //   1214: if_icmpeq -> 1235
    //   1217: iload #4
    //   1219: bipush #64
    //   1221: iand
    //   1222: ifeq -> 1239
    //   1225: aload_2
    //   1226: aload_1
    //   1227: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1232: ifeq -> 1239
    //   1235: iconst_1
    //   1236: goto -> 1240
    //   1239: iconst_0
    //   1240: istore #13
    //   1242: aload #12
    //   1244: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1249: astore #4
    //   1251: iload #13
    //   1253: ifne -> 1268
    //   1256: aload #4
    //   1258: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1261: pop
    //   1262: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1265: if_acmpne -> 1295
    //   1268: new com/aibrowser/desktop/DesktopAiPanelKt$EditionAiStatus$1$1$2$1
    //   1271: dup
    //   1272: aload_1
    //   1273: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1276: checkcast kotlin/reflect/KFunction
    //   1279: astore #9
    //   1281: aload #12
    //   1283: aload #9
    //   1285: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1290: aload #9
    //   1292: goto -> 1297
    //   1295: aload #4
    //   1297: checkcast kotlin/reflect/KFunction
    //   1300: dup
    //   1301: astore #9
    //   1303: checkcast kotlin/jvm/functions/Function0
    //   1306: aconst_null
    //   1307: iconst_0
    //   1308: aconst_null
    //   1309: aconst_null
    //   1310: aconst_null
    //   1311: aconst_null
    //   1312: aconst_null
    //   1313: aconst_null
    //   1314: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1317: pop
    //   1318: invokestatic getLambda$-1957951939$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1321: aload #7
    //   1323: ldc 805306368
    //   1325: sipush #510
    //   1328: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1331: aload #7
    //   1333: invokeinterface endReplaceGroup : ()V
    //   1338: goto -> 1357
    //   1341: aload #7
    //   1343: ldc -242435560
    //   1345: invokeinterface startReplaceGroup : (I)V
    //   1350: aload #7
    //   1352: invokeinterface endReplaceGroup : ()V
    //   1357: aload #7
    //   1359: astore #12
    //   1361: aload #7
    //   1363: aload #5
    //   1365: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1370: istore #13
    //   1372: aload #12
    //   1374: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1379: astore #4
    //   1381: iload #13
    //   1383: ifne -> 1398
    //   1386: aload #4
    //   1388: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1391: pop
    //   1392: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1395: if_acmpne -> 1421
    //   1398: aload #5
    //   1400: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   1405: astore #9
    //   1407: aload #12
    //   1409: aload #9
    //   1411: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1416: aload #9
    //   1418: goto -> 1423
    //   1421: aload #4
    //   1423: checkcast kotlin/jvm/functions/Function0
    //   1426: dup
    //   1427: astore #9
    //   1429: aconst_null
    //   1430: iconst_0
    //   1431: aconst_null
    //   1432: aconst_null
    //   1433: aconst_null
    //   1434: aconst_null
    //   1435: aconst_null
    //   1436: aconst_null
    //   1437: ldc -1620567731
    //   1439: iconst_1
    //   1440: aload #5
    //   1442: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   1447: aload #7
    //   1449: bipush #54
    //   1451: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1454: checkcast kotlin/jvm/functions/Function3
    //   1457: aload #7
    //   1459: ldc 805306368
    //   1461: sipush #510
    //   1464: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1467: aload #10
    //   1469: invokeinterface endNode : ()V
    //   1474: aload #5
    //   1476: invokestatic EditionAiStatus$lambda$1 : (Landroidx/compose/runtime/MutableState;)Z
    //   1479: ifeq -> 1607
    //   1482: aload #6
    //   1484: ldc 930047794
    //   1486: invokeinterface startReplaceGroup : (I)V
    //   1491: aload_0
    //   1492: invokevirtual getAiRuntimeMessage : ()Ljava/lang/String;
    //   1495: aconst_null
    //   1496: lconst_0
    //   1497: aconst_null
    //   1498: lconst_0
    //   1499: aconst_null
    //   1500: aconst_null
    //   1501: aconst_null
    //   1502: lconst_0
    //   1503: aconst_null
    //   1504: aconst_null
    //   1505: lconst_0
    //   1506: iconst_0
    //   1507: iconst_0
    //   1508: iconst_0
    //   1509: iconst_0
    //   1510: aconst_null
    //   1511: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1514: pop
    //   1515: aload #6
    //   1517: bipush #6
    //   1519: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1522: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   1525: aload #6
    //   1527: iconst_0
    //   1528: iconst_0
    //   1529: ldc 131070
    //   1531: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1534: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1537: pop
    //   1538: aload #6
    //   1540: bipush #6
    //   1542: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1545: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   1548: astore #7
    //   1550: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1553: pop
    //   1554: aload #6
    //   1556: bipush #6
    //   1558: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   1561: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   1564: lstore #60
    //   1566: ldc 'Private on-device AI. Page and document context is shared only when you choose.'
    //   1568: aconst_null
    //   1569: lload #60
    //   1571: aconst_null
    //   1572: lconst_0
    //   1573: aconst_null
    //   1574: aconst_null
    //   1575: aconst_null
    //   1576: lconst_0
    //   1577: aconst_null
    //   1578: aconst_null
    //   1579: lconst_0
    //   1580: iconst_0
    //   1581: iconst_0
    //   1582: iconst_0
    //   1583: iconst_0
    //   1584: aconst_null
    //   1585: aload #7
    //   1587: aload #6
    //   1589: bipush #6
    //   1591: iconst_0
    //   1592: ldc 131066
    //   1594: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1597: aload #6
    //   1599: invokeinterface endReplaceGroup : ()V
    //   1604: goto -> 1623
    //   1607: aload #6
    //   1609: ldc 930387988
    //   1611: invokeinterface startReplaceGroup : (I)V
    //   1616: aload #6
    //   1618: invokeinterface endReplaceGroup : ()V
    //   1623: aload #8
    //   1625: invokeinterface endNode : ()V
    //   1630: goto -> 1639
    //   1633: aload_2
    //   1634: invokeinterface skipToGroupEnd : ()V
    //   1639: aload_2
    //   1640: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1645: dup
    //   1646: ifnull -> 1663
    //   1649: aload_0
    //   1650: aload_1
    //   1651: iload_3
    //   1652: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1657: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1662: return
    //   1663: pop
    //   1664: return
  }
  
  private static final void AiOperationPicker(DesktopAiOperation paramDesktopAiOperation, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -1933414177
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 45
    //   19: iload #4
    //   21: aload_2
    //   22: aload_0
    //   23: checkcast java/lang/Enum
    //   26: invokevirtual ordinal : ()I
    //   29: invokeinterface changed : (I)Z
    //   34: ifeq -> 41
    //   37: iconst_4
    //   38: goto -> 42
    //   41: iconst_2
    //   42: ior
    //   43: istore #4
    //   45: iload_3
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 91
    //   52: iload #4
    //   54: iload_3
    //   55: bipush #64
    //   57: iand
    //   58: ifne -> 71
    //   61: aload_2
    //   62: aload_1
    //   63: invokeinterface changed : (Ljava/lang/Object;)Z
    //   68: goto -> 78
    //   71: aload_2
    //   72: aload_1
    //   73: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   78: ifeq -> 86
    //   81: bipush #32
    //   83: goto -> 88
    //   86: bipush #16
    //   88: ior
    //   89: istore #4
    //   91: aload_2
    //   92: iload #4
    //   94: bipush #19
    //   96: iand
    //   97: bipush #18
    //   99: if_icmpeq -> 106
    //   102: iconst_1
    //   103: goto -> 107
    //   106: iconst_0
    //   107: iload #4
    //   109: iconst_1
    //   110: iand
    //   111: invokeinterface shouldExecute : (ZI)Z
    //   116: ifeq -> 692
    //   119: aload_2
    //   120: dup
    //   121: astore #6
    //   123: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   128: dup
    //   129: astore #5
    //   131: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   134: pop
    //   135: invokestatic getEmpty : ()Ljava/lang/Object;
    //   138: if_acmpne -> 166
    //   141: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   144: aconst_null
    //   145: iconst_2
    //   146: aconst_null
    //   147: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   150: astore #7
    //   152: aload #6
    //   154: aload #7
    //   156: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   161: aload #7
    //   163: goto -> 168
    //   166: aload #5
    //   168: checkcast androidx/compose/runtime/MutableState
    //   171: dup
    //   172: astore #5
    //   174: astore #4
    //   176: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   179: checkcast androidx/compose/ui/Modifier
    //   182: fconst_0
    //   183: iconst_1
    //   184: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   187: iconst_0
    //   188: aconst_null
    //   189: aconst_null
    //   190: aconst_null
    //   191: aload_2
    //   192: dup
    //   193: astore #6
    //   195: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   200: dup
    //   201: astore #5
    //   203: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   206: pop
    //   207: invokestatic getEmpty : ()Ljava/lang/Object;
    //   210: if_acmpne -> 252
    //   213: pop
    //   214: pop
    //   215: pop
    //   216: pop
    //   217: astore #5
    //   219: aload #4
    //   221: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   226: astore #7
    //   228: aload #5
    //   230: iconst_0
    //   231: aconst_null
    //   232: aconst_null
    //   233: aconst_null
    //   234: aload #7
    //   236: astore #5
    //   238: aload #6
    //   240: aload #5
    //   242: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   247: aload #5
    //   249: goto -> 254
    //   252: aload #5
    //   254: checkcast kotlin/jvm/functions/Function0
    //   257: dup
    //   258: astore #5
    //   260: bipush #15
    //   262: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   265: fconst_0
    //   266: ldc 6.0
    //   268: invokestatic constructor-impl : (F)F
    //   271: iconst_1
    //   272: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   275: astore #5
    //   277: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   280: pop
    //   281: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   284: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   287: astore #6
    //   289: aload_2
    //   290: astore #8
    //   292: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   295: pop
    //   296: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   299: astore #7
    //   301: aload #6
    //   303: aload #7
    //   305: aload #8
    //   307: bipush #6
    //   309: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   312: astore #7
    //   314: aload #5
    //   316: astore #5
    //   318: aload #7
    //   320: astore #6
    //   322: aload #8
    //   324: dup
    //   325: astore #7
    //   327: iconst_0
    //   328: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   331: invokestatic hashCode : (J)I
    //   334: istore #8
    //   336: aload #7
    //   338: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   343: astore #9
    //   345: aload #7
    //   347: aload #5
    //   349: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   352: astore #5
    //   354: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   357: pop
    //   358: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   361: astore #10
    //   363: aload #7
    //   365: dup
    //   366: astore #7
    //   368: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   373: instanceof androidx/compose/runtime/Applier
    //   376: ifne -> 382
    //   379: invokestatic invalidApplier : ()V
    //   382: aload #7
    //   384: invokeinterface startReusableNode : ()V
    //   389: aload #7
    //   391: invokeinterface getInserting : ()Z
    //   396: ifeq -> 411
    //   399: aload #7
    //   401: aload #10
    //   403: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   408: goto -> 418
    //   411: aload #7
    //   413: invokeinterface useNode : ()V
    //   418: aload #7
    //   420: dup
    //   421: astore #10
    //   423: dup
    //   424: astore #10
    //   426: aload #6
    //   428: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   431: pop
    //   432: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   435: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   438: aload #10
    //   440: aload #9
    //   442: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   445: pop
    //   446: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   449: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   452: aload #10
    //   454: iload #8
    //   456: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   459: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   462: pop
    //   463: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   466: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   469: aload #10
    //   471: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   474: pop
    //   475: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   478: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   481: aload #10
    //   483: aload #5
    //   485: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   488: pop
    //   489: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   492: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   495: aload #7
    //   497: astore #5
    //   499: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   502: aload #5
    //   504: astore #5
    //   506: checkcast androidx/compose/foundation/layout/RowScope
    //   509: pop
    //   510: ldc 'Workflow'
    //   512: aconst_null
    //   513: lconst_0
    //   514: aconst_null
    //   515: lconst_0
    //   516: aconst_null
    //   517: aconst_null
    //   518: aconst_null
    //   519: lconst_0
    //   520: aconst_null
    //   521: aconst_null
    //   522: lconst_0
    //   523: iconst_0
    //   524: iconst_0
    //   525: iconst_0
    //   526: iconst_0
    //   527: aconst_null
    //   528: aconst_null
    //   529: aload #5
    //   531: bipush #6
    //   533: iconst_0
    //   534: ldc 262142
    //   536: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   539: aload_0
    //   540: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   543: aconst_null
    //   544: lconst_0
    //   545: aconst_null
    //   546: lconst_0
    //   547: aconst_null
    //   548: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   551: pop
    //   552: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   555: aconst_null
    //   556: lconst_0
    //   557: aconst_null
    //   558: aconst_null
    //   559: lconst_0
    //   560: iconst_0
    //   561: iconst_0
    //   562: iconst_0
    //   563: iconst_0
    //   564: aconst_null
    //   565: aconst_null
    //   566: aload #5
    //   568: ldc 1572864
    //   570: iconst_0
    //   571: ldc 262078
    //   573: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   576: aload #7
    //   578: invokeinterface endNode : ()V
    //   583: aload #4
    //   585: invokestatic AiOperationPicker$lambda$1 : (Landroidx/compose/runtime/MutableState;)Z
    //   588: aload_2
    //   589: dup
    //   590: astore #6
    //   592: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   597: dup
    //   598: astore #5
    //   600: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   603: pop
    //   604: invokestatic getEmpty : ()Ljava/lang/Object;
    //   607: if_acmpne -> 641
    //   610: istore #5
    //   612: aload #4
    //   614: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   619: astore #7
    //   621: iload #5
    //   623: aload #7
    //   625: astore #5
    //   627: aload #6
    //   629: aload #5
    //   631: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   636: aload #5
    //   638: goto -> 643
    //   641: aload #5
    //   643: checkcast kotlin/jvm/functions/Function0
    //   646: dup
    //   647: astore #5
    //   649: aconst_null
    //   650: lconst_0
    //   651: aconst_null
    //   652: aconst_null
    //   653: aconst_null
    //   654: lconst_0
    //   655: fconst_0
    //   656: fconst_0
    //   657: aconst_null
    //   658: ldc 202830148
    //   660: iconst_1
    //   661: aload_1
    //   662: aload #4
    //   664: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   669: aload_2
    //   670: bipush #54
    //   672: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   675: checkcast kotlin/jvm/functions/Function3
    //   678: aload_2
    //   679: bipush #48
    //   681: bipush #48
    //   683: sipush #2044
    //   686: invokestatic DropdownMenu-IlH_yew : (ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   689: goto -> 698
    //   692: aload_2
    //   693: invokeinterface skipToGroupEnd : ()V
    //   698: aload_2
    //   699: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   704: dup
    //   705: ifnull -> 722
    //   708: aload_0
    //   709: aload_1
    //   710: iload_3
    //   711: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopAiOperation;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   716: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   721: return
    //   722: pop
    //   723: return
  }
  
  private static final void AiContextControls(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1760986495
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
    //   127: ifeq -> 1942
    //   130: aload_0
    //   131: invokevirtual getPdfContextStage : ()Lcom/aibrowser/desktop/model/DesktopPdfContextStage;
    //   134: dup
    //   135: astore #5
    //   137: ifnonnull -> 157
    //   140: aload_2
    //   141: ldc -1476701681
    //   143: invokeinterface startReplaceGroup : (I)V
    //   148: aload_2
    //   149: invokeinterface endReplaceGroup : ()V
    //   154: goto -> 878
    //   157: aload_2
    //   158: ldc -1476701680
    //   160: invokeinterface startReplaceGroup : (I)V
    //   165: aload #5
    //   167: astore #7
    //   169: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   172: checkcast androidx/compose/ui/Modifier
    //   175: fconst_0
    //   176: iconst_1
    //   177: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   180: astore #5
    //   182: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   185: pop
    //   186: ldc 6.0
    //   188: invokestatic constructor-impl : (F)F
    //   191: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   194: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   197: astore #6
    //   199: aload_2
    //   200: astore #10
    //   202: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   205: pop
    //   206: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   209: astore #9
    //   211: aload #6
    //   213: aload #9
    //   215: aload #10
    //   217: bipush #6
    //   219: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   222: astore #6
    //   224: aload #5
    //   226: astore #5
    //   228: aload #6
    //   230: astore #8
    //   232: aload #10
    //   234: dup
    //   235: astore #9
    //   237: iconst_0
    //   238: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   241: invokestatic hashCode : (J)I
    //   244: istore #6
    //   246: aload #9
    //   248: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   253: astore #10
    //   255: aload #9
    //   257: aload #5
    //   259: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   262: astore #5
    //   264: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   267: pop
    //   268: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   271: astore #11
    //   273: aload #9
    //   275: dup
    //   276: astore #9
    //   278: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   283: instanceof androidx/compose/runtime/Applier
    //   286: ifne -> 292
    //   289: invokestatic invalidApplier : ()V
    //   292: aload #9
    //   294: invokeinterface startReusableNode : ()V
    //   299: aload #9
    //   301: invokeinterface getInserting : ()Z
    //   306: ifeq -> 321
    //   309: aload #9
    //   311: aload #11
    //   313: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   318: goto -> 328
    //   321: aload #9
    //   323: invokeinterface useNode : ()V
    //   328: aload #9
    //   330: dup
    //   331: astore #11
    //   333: dup
    //   334: astore #11
    //   336: aload #8
    //   338: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   341: pop
    //   342: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   345: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   348: aload #11
    //   350: aload #10
    //   352: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   355: pop
    //   356: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   359: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   362: aload #11
    //   364: iload #6
    //   366: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   369: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   372: pop
    //   373: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   376: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   379: aload #11
    //   381: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   384: pop
    //   385: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   388: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   391: aload #11
    //   393: aload #5
    //   395: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   398: pop
    //   399: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   402: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   405: aload #9
    //   407: astore #8
    //   409: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   412: aload #8
    //   414: astore #8
    //   416: checkcast androidx/compose/foundation/layout/ColumnScope
    //   419: pop
    //   420: aload #7
    //   422: getstatic com/aibrowser/desktop/DesktopAiPanelKt$WhenMappings.$EnumSwitchMapping$1 : [I
    //   425: swap
    //   426: invokevirtual ordinal : ()I
    //   429: iaload
    //   430: tableswitch default -> 482, 1 -> 456, 2 -> 461, 3 -> 466
    //   456: ldc 'Downloading PDF…'
    //   458: goto -> 490
    //   461: ldc 'Reading PDF text…'
    //   463: goto -> 490
    //   466: aload_0
    //   467: invokevirtual getPdfContextCompleted : ()I
    //   470: aload_0
    //   471: invokevirtual getPdfContextTotal : ()I
    //   474: <illegal opcode> makeConcatWithConstants : (II)Ljava/lang/String;
    //   479: goto -> 490
    //   482: new kotlin/NoWhenBranchMatchedException
    //   485: dup
    //   486: invokespecial <init> : ()V
    //   489: athrow
    //   490: dup
    //   491: astore #7
    //   493: aconst_null
    //   494: lconst_0
    //   495: aconst_null
    //   496: lconst_0
    //   497: aconst_null
    //   498: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   501: pop
    //   502: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   505: aconst_null
    //   506: lconst_0
    //   507: aconst_null
    //   508: aconst_null
    //   509: lconst_0
    //   510: iconst_0
    //   511: iconst_0
    //   512: iconst_0
    //   513: iconst_0
    //   514: aconst_null
    //   515: aconst_null
    //   516: aload #8
    //   518: ldc 1572864
    //   520: iconst_0
    //   521: ldc 262078
    //   523: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   526: aload_0
    //   527: invokevirtual getPdfContextTotal : ()I
    //   530: ifle -> 671
    //   533: aload #8
    //   535: ldc 2078120503
    //   537: invokeinterface startReplaceGroup : (I)V
    //   542: aload #8
    //   544: astore #5
    //   546: iload #4
    //   548: bipush #14
    //   550: iand
    //   551: iconst_4
    //   552: if_icmpeq -> 573
    //   555: iload #4
    //   557: bipush #8
    //   559: iand
    //   560: ifeq -> 577
    //   563: aload_2
    //   564: aload_0
    //   565: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   570: ifeq -> 577
    //   573: iconst_1
    //   574: goto -> 578
    //   577: iconst_0
    //   578: istore #10
    //   580: aload #5
    //   582: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   587: astore #7
    //   589: iload #10
    //   591: ifne -> 606
    //   594: aload #7
    //   596: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   599: pop
    //   600: invokestatic getEmpty : ()Ljava/lang/Object;
    //   603: if_acmpne -> 628
    //   606: aload_0
    //   607: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function0;
    //   612: astore #6
    //   614: aload #5
    //   616: aload #6
    //   618: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   623: aload #6
    //   625: goto -> 630
    //   628: aload #7
    //   630: checkcast kotlin/jvm/functions/Function0
    //   633: dup
    //   634: astore #5
    //   636: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   639: checkcast androidx/compose/ui/Modifier
    //   642: fconst_0
    //   643: iconst_1
    //   644: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   647: lconst_0
    //   648: lconst_0
    //   649: iconst_0
    //   650: fconst_0
    //   651: aconst_null
    //   652: aload #8
    //   654: bipush #48
    //   656: bipush #124
    //   658: invokestatic LinearProgressIndicator-GJbTh5U : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJIFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   661: aload #8
    //   663: invokeinterface endReplaceGroup : ()V
    //   668: goto -> 711
    //   671: aload #8
    //   673: ldc 2078345160
    //   675: invokeinterface startReplaceGroup : (I)V
    //   680: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   683: checkcast androidx/compose/ui/Modifier
    //   686: fconst_0
    //   687: iconst_1
    //   688: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   691: lconst_0
    //   692: lconst_0
    //   693: iconst_0
    //   694: fconst_0
    //   695: aload #8
    //   697: bipush #6
    //   699: bipush #30
    //   701: invokestatic LinearProgressIndicator-rIrjwxo : (Landroidx/compose/ui/Modifier;JJIFLandroidx/compose/runtime/Composer;II)V
    //   704: aload #8
    //   706: invokeinterface endReplaceGroup : ()V
    //   711: aload #8
    //   713: astore #5
    //   715: iload #4
    //   717: bipush #112
    //   719: iand
    //   720: bipush #32
    //   722: if_icmpeq -> 743
    //   725: iload #4
    //   727: bipush #64
    //   729: iand
    //   730: ifeq -> 747
    //   733: aload_2
    //   734: aload_1
    //   735: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   740: ifeq -> 747
    //   743: iconst_1
    //   744: goto -> 748
    //   747: iconst_0
    //   748: istore #10
    //   750: aload #5
    //   752: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   757: astore #7
    //   759: iload #10
    //   761: ifne -> 776
    //   764: aload #7
    //   766: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   769: pop
    //   770: invokestatic getEmpty : ()Ljava/lang/Object;
    //   773: if_acmpne -> 803
    //   776: new com/aibrowser/desktop/DesktopAiPanelKt$AiContextControls$1$1$2$1
    //   779: dup
    //   780: aload_1
    //   781: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   784: checkcast kotlin/reflect/KFunction
    //   787: astore #6
    //   789: aload #5
    //   791: aload #6
    //   793: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   798: aload #6
    //   800: goto -> 805
    //   803: aload #7
    //   805: checkcast kotlin/reflect/KFunction
    //   808: dup
    //   809: astore #5
    //   811: checkcast kotlin/jvm/functions/Function0
    //   814: aconst_null
    //   815: iconst_0
    //   816: aconst_null
    //   817: aconst_null
    //   818: aconst_null
    //   819: aconst_null
    //   820: aconst_null
    //   821: aconst_null
    //   822: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   825: pop
    //   826: invokestatic getLambda$1938279704$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   829: aload #8
    //   831: ldc 805306368
    //   833: sipush #510
    //   836: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   839: aload #9
    //   841: invokeinterface endNode : ()V
    //   846: aload_2
    //   847: invokeinterface endReplaceGroup : ()V
    //   852: aload_2
    //   853: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   858: dup
    //   859: ifnull -> 876
    //   862: aload_0
    //   863: aload_1
    //   864: iload_3
    //   865: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   870: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   875: return
    //   876: pop
    //   877: return
    //   878: aload_0
    //   879: invokevirtual getAiPageContextText : ()Ljava/lang/String;
    //   882: checkcast java/lang/CharSequence
    //   885: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   888: ifeq -> 1417
    //   891: aload_2
    //   892: ldc -1475709370
    //   894: invokeinterface startReplaceGroup : (I)V
    //   899: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   902: pop
    //   903: ldc 8.0
    //   905: invokestatic constructor-impl : (F)F
    //   908: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   911: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   914: astore #6
    //   916: aload_2
    //   917: astore #8
    //   919: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   922: checkcast androidx/compose/ui/Modifier
    //   925: astore #5
    //   927: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   930: pop
    //   931: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   934: astore #7
    //   936: aload #6
    //   938: aload #7
    //   940: aload #8
    //   942: bipush #6
    //   944: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   947: astore #9
    //   949: aload #5
    //   951: astore #10
    //   953: aload #9
    //   955: astore #5
    //   957: aload #8
    //   959: dup
    //   960: astore #6
    //   962: iconst_0
    //   963: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   966: invokestatic hashCode : (J)I
    //   969: istore #8
    //   971: aload #6
    //   973: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   978: astore #9
    //   980: aload #6
    //   982: aload #10
    //   984: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   987: astore #7
    //   989: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   992: pop
    //   993: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   996: astore #10
    //   998: aload #6
    //   1000: dup
    //   1001: astore #6
    //   1003: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1008: instanceof androidx/compose/runtime/Applier
    //   1011: ifne -> 1017
    //   1014: invokestatic invalidApplier : ()V
    //   1017: aload #6
    //   1019: invokeinterface startReusableNode : ()V
    //   1024: aload #6
    //   1026: invokeinterface getInserting : ()Z
    //   1031: ifeq -> 1046
    //   1034: aload #6
    //   1036: aload #10
    //   1038: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1043: goto -> 1053
    //   1046: aload #6
    //   1048: invokeinterface useNode : ()V
    //   1053: aload #6
    //   1055: dup
    //   1056: astore #11
    //   1058: dup
    //   1059: astore #11
    //   1061: aload #5
    //   1063: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1066: pop
    //   1067: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1070: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1073: aload #11
    //   1075: aload #9
    //   1077: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1080: pop
    //   1081: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1084: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1087: aload #11
    //   1089: iload #8
    //   1091: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1094: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1097: pop
    //   1098: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1101: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1104: aload #11
    //   1106: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1109: pop
    //   1110: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1113: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1116: aload #11
    //   1118: aload #7
    //   1120: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1123: pop
    //   1124: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1127: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1130: aload #6
    //   1132: astore #5
    //   1134: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1137: aload #5
    //   1139: astore #5
    //   1141: checkcast androidx/compose/foundation/layout/RowScope
    //   1144: pop
    //   1145: aload #5
    //   1147: astore #7
    //   1149: iload #4
    //   1151: bipush #112
    //   1153: iand
    //   1154: bipush #32
    //   1156: if_icmpeq -> 1177
    //   1159: iload #4
    //   1161: bipush #64
    //   1163: iand
    //   1164: ifeq -> 1181
    //   1167: aload_2
    //   1168: aload_1
    //   1169: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1174: ifeq -> 1181
    //   1177: iconst_1
    //   1178: goto -> 1182
    //   1181: iconst_0
    //   1182: istore #8
    //   1184: aload #7
    //   1186: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1191: astore #9
    //   1193: iload #8
    //   1195: ifne -> 1210
    //   1198: aload #9
    //   1200: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1203: pop
    //   1204: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1207: if_acmpne -> 1237
    //   1210: new com/aibrowser/desktop/DesktopAiPanelKt$AiContextControls$2$1$1
    //   1213: dup
    //   1214: aload_1
    //   1215: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1218: checkcast kotlin/reflect/KFunction
    //   1221: astore #10
    //   1223: aload #7
    //   1225: aload #10
    //   1227: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1232: aload #10
    //   1234: goto -> 1239
    //   1237: aload #9
    //   1239: checkcast kotlin/reflect/KFunction
    //   1242: dup
    //   1243: astore #7
    //   1245: checkcast kotlin/jvm/functions/Function0
    //   1248: aconst_null
    //   1249: iconst_0
    //   1250: aconst_null
    //   1251: aconst_null
    //   1252: aconst_null
    //   1253: aconst_null
    //   1254: aconst_null
    //   1255: aconst_null
    //   1256: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1259: pop
    //   1260: invokestatic getLambda$100512686$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1263: aload #5
    //   1265: ldc 805306368
    //   1267: sipush #510
    //   1270: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1273: aload #5
    //   1275: astore #7
    //   1277: iload #4
    //   1279: bipush #112
    //   1281: iand
    //   1282: bipush #32
    //   1284: if_icmpeq -> 1305
    //   1287: iload #4
    //   1289: bipush #64
    //   1291: iand
    //   1292: ifeq -> 1309
    //   1295: aload_2
    //   1296: aload_1
    //   1297: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1302: ifeq -> 1309
    //   1305: iconst_1
    //   1306: goto -> 1310
    //   1309: iconst_0
    //   1310: istore #8
    //   1312: aload #7
    //   1314: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1319: astore #9
    //   1321: iload #8
    //   1323: ifne -> 1338
    //   1326: aload #9
    //   1328: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1331: pop
    //   1332: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1335: if_acmpne -> 1365
    //   1338: new com/aibrowser/desktop/DesktopAiPanelKt$AiContextControls$2$2$1
    //   1341: dup
    //   1342: aload_1
    //   1343: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1346: checkcast kotlin/reflect/KFunction
    //   1349: astore #10
    //   1351: aload #7
    //   1353: aload #10
    //   1355: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1360: aload #10
    //   1362: goto -> 1367
    //   1365: aload #9
    //   1367: checkcast kotlin/reflect/KFunction
    //   1370: dup
    //   1371: astore #7
    //   1373: checkcast kotlin/jvm/functions/Function0
    //   1376: aconst_null
    //   1377: iconst_0
    //   1378: aconst_null
    //   1379: aconst_null
    //   1380: aconst_null
    //   1381: aconst_null
    //   1382: aconst_null
    //   1383: aconst_null
    //   1384: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1387: pop
    //   1388: invokestatic getLambda$1017618839$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1391: aload #5
    //   1393: ldc 805306368
    //   1395: sipush #510
    //   1398: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1401: aload #6
    //   1403: invokeinterface endNode : ()V
    //   1408: aload_2
    //   1409: invokeinterface endReplaceGroup : ()V
    //   1414: goto -> 1939
    //   1417: aload_2
    //   1418: ldc -1475442646
    //   1420: invokeinterface startReplaceGroup : (I)V
    //   1425: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1428: checkcast androidx/compose/ui/Modifier
    //   1431: fconst_0
    //   1432: iconst_1
    //   1433: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1436: astore #5
    //   1438: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1441: pop
    //   1442: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1445: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   1448: astore #6
    //   1450: aload_2
    //   1451: astore #8
    //   1453: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   1456: pop
    //   1457: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   1460: astore #7
    //   1462: aload #6
    //   1464: aload #7
    //   1466: aload #8
    //   1468: bipush #6
    //   1470: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1473: astore #9
    //   1475: aload #5
    //   1477: astore #10
    //   1479: aload #9
    //   1481: astore #5
    //   1483: aload #8
    //   1485: dup
    //   1486: astore #6
    //   1488: iconst_0
    //   1489: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1492: invokestatic hashCode : (J)I
    //   1495: istore #8
    //   1497: aload #6
    //   1499: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1504: astore #9
    //   1506: aload #6
    //   1508: aload #10
    //   1510: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1513: astore #7
    //   1515: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1518: pop
    //   1519: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1522: astore #10
    //   1524: aload #6
    //   1526: dup
    //   1527: astore #6
    //   1529: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1534: instanceof androidx/compose/runtime/Applier
    //   1537: ifne -> 1543
    //   1540: invokestatic invalidApplier : ()V
    //   1543: aload #6
    //   1545: invokeinterface startReusableNode : ()V
    //   1550: aload #6
    //   1552: invokeinterface getInserting : ()Z
    //   1557: ifeq -> 1572
    //   1560: aload #6
    //   1562: aload #10
    //   1564: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1569: goto -> 1579
    //   1572: aload #6
    //   1574: invokeinterface useNode : ()V
    //   1579: aload #6
    //   1581: dup
    //   1582: astore #11
    //   1584: dup
    //   1585: astore #11
    //   1587: aload #5
    //   1589: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1592: pop
    //   1593: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1596: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1599: aload #11
    //   1601: aload #9
    //   1603: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1606: pop
    //   1607: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1610: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1613: aload #11
    //   1615: iload #8
    //   1617: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1620: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1623: pop
    //   1624: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1627: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1630: aload #11
    //   1632: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1635: pop
    //   1636: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1639: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1642: aload #11
    //   1644: aload #7
    //   1646: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1649: pop
    //   1650: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1653: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1656: aload #6
    //   1658: astore #5
    //   1660: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1663: aload #5
    //   1665: astore #5
    //   1667: checkcast androidx/compose/foundation/layout/RowScope
    //   1670: astore #8
    //   1672: aload_0
    //   1673: invokevirtual getAiPageContextKind : ()Lcom/aibrowser/desktop/model/DesktopAiContextKind;
    //   1676: getstatic com/aibrowser/desktop/DesktopAiPanelKt$WhenMappings.$EnumSwitchMapping$2 : [I
    //   1679: swap
    //   1680: invokevirtual ordinal : ()I
    //   1683: iaload
    //   1684: tableswitch default -> 1736, 1 -> 1716, 2 -> 1721, 3 -> 1726, 4 -> 1731
    //   1716: ldc 'PDF text'
    //   1718: goto -> 1744
    //   1721: ldc 'PDF OCR'
    //   1723: goto -> 1744
    //   1726: ldc 'Page'
    //   1728: goto -> 1744
    //   1731: ldc 'Context'
    //   1733: goto -> 1744
    //   1736: new kotlin/NoWhenBranchMatchedException
    //   1739: dup
    //   1740: invokespecial <init> : ()V
    //   1743: athrow
    //   1744: dup
    //   1745: astore #7
    //   1747: aload_0
    //   1748: invokevirtual getAiPageContextTitle : ()Ljava/lang/String;
    //   1751: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1756: aload #8
    //   1758: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1761: checkcast androidx/compose/ui/Modifier
    //   1764: fconst_1
    //   1765: iconst_0
    //   1766: iconst_2
    //   1767: aconst_null
    //   1768: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1771: lconst_0
    //   1772: aconst_null
    //   1773: lconst_0
    //   1774: aconst_null
    //   1775: aconst_null
    //   1776: aconst_null
    //   1777: lconst_0
    //   1778: aconst_null
    //   1779: aconst_null
    //   1780: lconst_0
    //   1781: iconst_0
    //   1782: iconst_0
    //   1783: iconst_1
    //   1784: iconst_0
    //   1785: aconst_null
    //   1786: aconst_null
    //   1787: aload #5
    //   1789: iconst_0
    //   1790: sipush #24576
    //   1793: ldc 245756
    //   1795: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1798: aload #5
    //   1800: astore #8
    //   1802: iload #4
    //   1804: bipush #112
    //   1806: iand
    //   1807: bipush #32
    //   1809: if_icmpeq -> 1830
    //   1812: iload #4
    //   1814: bipush #64
    //   1816: iand
    //   1817: ifeq -> 1834
    //   1820: aload_2
    //   1821: aload_1
    //   1822: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1827: ifeq -> 1834
    //   1830: iconst_1
    //   1831: goto -> 1835
    //   1834: iconst_0
    //   1835: istore #4
    //   1837: aload #8
    //   1839: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1844: astore #7
    //   1846: iload #4
    //   1848: ifne -> 1863
    //   1851: aload #7
    //   1853: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1856: pop
    //   1857: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1860: if_acmpne -> 1890
    //   1863: new com/aibrowser/desktop/DesktopAiPanelKt$AiContextControls$3$1$1
    //   1866: dup
    //   1867: aload_1
    //   1868: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1871: checkcast kotlin/reflect/KFunction
    //   1874: astore #7
    //   1876: aload #8
    //   1878: aload #7
    //   1880: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1885: aload #7
    //   1887: goto -> 1892
    //   1890: aload #7
    //   1892: checkcast kotlin/reflect/KFunction
    //   1895: dup
    //   1896: astore #7
    //   1898: checkcast kotlin/jvm/functions/Function0
    //   1901: aconst_null
    //   1902: iconst_0
    //   1903: aconst_null
    //   1904: aconst_null
    //   1905: aconst_null
    //   1906: aconst_null
    //   1907: aconst_null
    //   1908: aconst_null
    //   1909: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAiPanelKt;
    //   1912: pop
    //   1913: invokestatic getLambda$-1134288571$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1916: aload #5
    //   1918: ldc 805306368
    //   1920: sipush #510
    //   1923: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1926: aload #6
    //   1928: invokeinterface endNode : ()V
    //   1933: aload_2
    //   1934: invokeinterface endReplaceGroup : ()V
    //   1939: goto -> 1948
    //   1942: aload_2
    //   1943: invokeinterface skipToGroupEnd : ()V
    //   1948: aload_2
    //   1949: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1954: dup
    //   1955: ifnull -> 1972
    //   1958: aload_0
    //   1959: aload_1
    //   1960: iload_3
    //   1961: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1966: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1971: return
    //   1972: pop
    //   1973: return
  }
  
  private static final String DesktopAiPanel$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final void DesktopAiPanel$lambda$2(MutableState<String> paramMutableState, String paramString) {
    paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
  }
  
  private static final boolean EditionAiStatus$lambda$1(MutableState<Boolean> paramMutableState) {
    State state;
    return ((Boolean)(state = (State)paramMutableState).getValue()).booleanValue();
  }
  
  private static final boolean AiOperationPicker$lambda$1(MutableState<Boolean> paramMutableState) {
    State state;
    return ((Boolean)(state = (State)paramMutableState).getValue()).booleanValue();
  }
  
  private static final void AiOperationPicker$lambda$2(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final Object DesktopAiPanel$lambda$3$0$0$0(DesktopAiMessage paramDesktopAiMessage) {
    Intrinsics.checkNotNullParameter(paramDesktopAiMessage, "it");
    return paramDesktopAiMessage.getId();
  }
  
  private static final Unit DesktopAiPanel$lambda$3$0$0(DesktopBrowserState paramDesktopBrowserState, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getAiMessages();
    Function1 function1 = DesktopAiPanelKt::DesktopAiPanel$lambda$3$0$0$0;
    DesktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$1 desktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$1 = DesktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$2(function1, list) : null, new DesktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$3(desktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopAiPanelKt$DesktopAiPanel$lambda$3$0$0$$inlined$items$default$4(list)));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAiPanel$lambda$3$1$0(MutableState<String> paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    DesktopAiPanel$lambda$2(paramMutableState, paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAiPanel$lambda$3$2$1$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    if (paramDesktopBrowserController.sendAiMessage(DesktopAiPanel$lambda$1(paramMutableState)))
      DesktopAiPanel$lambda$2(paramMutableState, ""); 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAiPanel$lambda$4(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopAiPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit AiStatus$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    AiStatus(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit AiStatus$lambda$2(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    AiStatus(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionAiStatus$lambda$3$0$2$0(MutableState<Boolean> paramMutableState) {
    boolean bool1 = !EditionAiStatus$lambda$1(paramMutableState) ? true : false;
    paramMutableState = paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(bool1);
    paramMutableState.setValue(bool);
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionAiStatus$lambda$3$0$3(MutableState<Boolean> paramMutableState, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(EditionAiStatus$lambda$1(paramMutableState) ? "Hide" : "Details", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionAiStatus$lambda$4(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    EditionAiStatus(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit AiOperationPicker$lambda$3$0(MutableState<Boolean> paramMutableState) {
    AiOperationPicker$lambda$2(paramMutableState, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit AiOperationPicker$lambda$5$0(MutableState<Boolean> paramMutableState) {
    AiOperationPicker$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit AiOperationPicker$lambda$6$0$0(DesktopAiOperation paramDesktopAiOperation, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramDesktopAiOperation.getDisplayName(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit AiOperationPicker$lambda$6$0$1$0(DesktopBrowserController paramDesktopBrowserController, DesktopAiOperation paramDesktopAiOperation, MutableState<Boolean> paramMutableState) {
    paramDesktopBrowserController.selectAiOperation(paramDesktopAiOperation);
    AiOperationPicker$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit AiOperationPicker$lambda$6(DesktopBrowserController paramDesktopBrowserController, MutableState paramMutableState, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$DropdownMenu'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_3
    //   7: iload #4
    //   9: bipush #17
    //   11: iand
    //   12: bipush #16
    //   14: if_icmpeq -> 21
    //   17: iconst_1
    //   18: goto -> 22
    //   21: iconst_0
    //   22: iload #4
    //   24: iconst_1
    //   25: iand
    //   26: invokeinterface shouldExecute : (ZI)Z
    //   31: ifeq -> 203
    //   34: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   37: checkcast java/lang/Iterable
    //   40: dup
    //   41: astore_2
    //   42: invokeinterface iterator : ()Ljava/util/Iterator;
    //   47: astore_2
    //   48: aload_2
    //   49: invokeinterface hasNext : ()Z
    //   54: ifeq -> 200
    //   57: aload_2
    //   58: invokeinterface next : ()Ljava/lang/Object;
    //   63: dup
    //   64: astore #4
    //   66: checkcast com/aibrowser/desktop/model/DesktopAiOperation
    //   69: astore #4
    //   71: ldc 719460274
    //   73: iconst_1
    //   74: aload #4
    //   76: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopAiOperation;)Lkotlin/jvm/functions/Function2;
    //   81: aload_3
    //   82: bipush #54
    //   84: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   87: checkcast kotlin/jvm/functions/Function2
    //   90: aload_3
    //   91: astore #5
    //   93: aload_3
    //   94: aload_0
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: aload_3
    //   101: aload #4
    //   103: checkcast java/lang/Enum
    //   106: invokevirtual ordinal : ()I
    //   109: invokeinterface changed : (I)Z
    //   114: ior
    //   115: istore #6
    //   117: aload #5
    //   119: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   124: astore #7
    //   126: iload #6
    //   128: ifne -> 143
    //   131: aload #7
    //   133: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   136: pop
    //   137: invokestatic getEmpty : ()Ljava/lang/Object;
    //   140: if_acmpne -> 173
    //   143: astore #6
    //   145: aload_0
    //   146: aload #4
    //   148: aload_1
    //   149: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopAiOperation;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   154: aload #6
    //   156: swap
    //   157: astore #4
    //   159: aload #5
    //   161: aload #4
    //   163: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   168: aload #4
    //   170: goto -> 175
    //   173: aload #7
    //   175: checkcast kotlin/jvm/functions/Function0
    //   178: dup
    //   179: astore #4
    //   181: aconst_null
    //   182: aconst_null
    //   183: aconst_null
    //   184: iconst_0
    //   185: aconst_null
    //   186: aconst_null
    //   187: aconst_null
    //   188: aload_3
    //   189: bipush #6
    //   191: sipush #508
    //   194: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   197: goto -> 48
    //   200: goto -> 209
    //   203: aload_3
    //   204: invokeinterface skipToGroupEnd : ()V
    //   209: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   212: areturn
  }
  
  private static final Unit AiOperationPicker$lambda$7(DesktopAiOperation paramDesktopAiOperation, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    AiOperationPicker(paramDesktopAiOperation, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final float AiContextControls$lambda$0$0$0$0(DesktopBrowserState paramDesktopBrowserState) {
    return paramDesktopBrowserState.getPdfContextCompleted() / paramDesktopBrowserState.getPdfContextTotal();
  }
  
  private static final Unit AiContextControls$lambda$0$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    AiContextControls(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit AiContextControls$lambda$3(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    AiContextControls(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAiPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */