package com.aibrowser.desktop;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import com.aibrowser.desktop.model.DesktopBrowserState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000.\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\016\n\000\n\002\030\002\n\002\b\004\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\0325\020\013\032\0020\0012\006\020\f\032\0020\r2\f\020\016\032\b\022\004\022\0020\0010\017H\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\020¨\006\021²\006\n\020\022\032\0020\rX\002²\006\n\020\023\032\0020\rX\002"}, d2 = {"DesktopPageToolsPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ToolRow", "label", "", "action", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AI Browser:desktop-app", "query", "imageQuery"})
public final class DesktopPageToolsPanelKt {
  public static final void DesktopPageToolsPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -26368974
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
    //   139: ifeq -> 5334
    //   142: aload_2
    //   143: dup
    //   144: astore #7
    //   146: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   151: dup
    //   152: astore #10
    //   154: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   157: pop
    //   158: invokestatic getEmpty : ()Ljava/lang/Object;
    //   161: if_acmpne -> 188
    //   164: ldc ''
    //   166: aconst_null
    //   167: iconst_2
    //   168: aconst_null
    //   169: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   172: astore #12
    //   174: aload #7
    //   176: aload #12
    //   178: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   183: aload #12
    //   185: goto -> 190
    //   188: aload #10
    //   190: checkcast androidx/compose/runtime/MutableState
    //   193: dup
    //   194: astore #6
    //   196: astore #5
    //   198: aload_2
    //   199: dup
    //   200: astore #8
    //   202: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   207: dup
    //   208: astore #11
    //   210: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   213: pop
    //   214: invokestatic getEmpty : ()Ljava/lang/Object;
    //   217: if_acmpne -> 244
    //   220: ldc ''
    //   222: aconst_null
    //   223: iconst_2
    //   224: aconst_null
    //   225: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   228: astore #13
    //   230: aload #8
    //   232: aload #13
    //   234: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   239: aload #13
    //   241: goto -> 246
    //   244: aload #11
    //   246: checkcast androidx/compose/runtime/MutableState
    //   249: dup
    //   250: astore #7
    //   252: astore #6
    //   254: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   257: pop
    //   258: aload_0
    //   259: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   262: dup
    //   263: ifnull -> 306
    //   266: invokevirtual getUrl : ()Ljava/lang/String;
    //   269: dup
    //   270: ifnull -> 306
    //   273: astore #9
    //   275: new java/net/URI
    //   278: dup
    //   279: aload #9
    //   281: invokespecial <init> : (Ljava/lang/String;)V
    //   284: invokevirtual getHost : ()Ljava/lang/String;
    //   287: dup
    //   288: ifnull -> 306
    //   291: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   294: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   297: dup
    //   298: ldc 'toLowerCase(...)'
    //   300: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   303: goto -> 308
    //   306: pop
    //   307: aconst_null
    //   308: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   311: astore #8
    //   313: goto -> 332
    //   316: astore #9
    //   318: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   321: pop
    //   322: aload #9
    //   324: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   327: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   330: astore #8
    //   332: aload #8
    //   334: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   337: ifeq -> 344
    //   340: aconst_null
    //   341: goto -> 346
    //   344: aload #8
    //   346: checkcast java/lang/String
    //   349: dup
    //   350: astore #7
    //   352: dup
    //   353: ifnull -> 386
    //   356: astore #9
    //   358: aload_0
    //   359: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   362: invokevirtual getSiteProtections : ()Ljava/util/Map;
    //   365: astore #10
    //   367: aload #9
    //   369: astore #11
    //   371: aload #10
    //   373: aload #11
    //   375: invokeinterface get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   380: checkcast com/aibrowser/desktop/model/DesktopSiteProtection
    //   383: goto -> 388
    //   386: pop
    //   387: aconst_null
    //   388: dup
    //   389: astore #8
    //   391: dup
    //   392: ifnull -> 411
    //   395: invokevirtual getBlockTrackers : ()Ljava/lang/Boolean;
    //   398: dup
    //   399: astore #10
    //   401: dup
    //   402: ifnull -> 411
    //   405: invokevirtual booleanValue : ()Z
    //   408: goto -> 419
    //   411: pop
    //   412: aload_0
    //   413: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   416: invokevirtual getBlockTrackers : ()Z
    //   419: istore #9
    //   421: aload #8
    //   423: dup
    //   424: ifnull -> 443
    //   427: invokevirtual getBlockThirdPartyCookies : ()Ljava/lang/Boolean;
    //   430: dup
    //   431: astore #11
    //   433: dup
    //   434: ifnull -> 443
    //   437: invokevirtual booleanValue : ()Z
    //   440: goto -> 462
    //   443: pop
    //   444: aload_0
    //   445: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   448: invokevirtual getCookiePolicy : ()Lcom/aibrowser/desktop/model/DesktopCookiePolicy;
    //   451: getstatic com/aibrowser/desktop/model/DesktopCookiePolicy.BLOCK_THIRD_PARTY : Lcom/aibrowser/desktop/model/DesktopCookiePolicy;
    //   454: if_acmpne -> 461
    //   457: iconst_1
    //   458: goto -> 462
    //   461: iconst_0
    //   462: istore #10
    //   464: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   467: checkcast androidx/compose/ui/Modifier
    //   470: fconst_0
    //   471: iconst_1
    //   472: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   475: iconst_0
    //   476: aload_2
    //   477: iconst_0
    //   478: iconst_1
    //   479: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   482: iconst_0
    //   483: aconst_null
    //   484: iconst_0
    //   485: bipush #14
    //   487: invokestatic verticalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   490: ldc 16.0
    //   492: invokestatic constructor-impl : (F)F
    //   495: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   498: astore #11
    //   500: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   503: pop
    //   504: ldc 12.0
    //   506: invokestatic constructor-impl : (F)F
    //   509: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   512: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   515: astore #12
    //   517: aload_2
    //   518: astore #14
    //   520: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   523: pop
    //   524: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   527: astore #13
    //   529: aload #12
    //   531: aload #13
    //   533: aload #14
    //   535: bipush #6
    //   537: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   540: astore #12
    //   542: aload #11
    //   544: astore #11
    //   546: aload #12
    //   548: astore #12
    //   550: aload #14
    //   552: dup
    //   553: astore #13
    //   555: iconst_0
    //   556: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   559: invokestatic hashCode : (J)I
    //   562: istore #14
    //   564: aload #13
    //   566: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   571: astore #15
    //   573: aload #13
    //   575: aload #11
    //   577: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   580: astore #11
    //   582: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   585: pop
    //   586: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   589: astore #16
    //   591: aload #13
    //   593: dup
    //   594: astore #13
    //   596: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   601: instanceof androidx/compose/runtime/Applier
    //   604: ifne -> 610
    //   607: invokestatic invalidApplier : ()V
    //   610: aload #13
    //   612: invokeinterface startReusableNode : ()V
    //   617: aload #13
    //   619: invokeinterface getInserting : ()Z
    //   624: ifeq -> 639
    //   627: aload #13
    //   629: aload #16
    //   631: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   636: goto -> 646
    //   639: aload #13
    //   641: invokeinterface useNode : ()V
    //   646: aload #13
    //   648: dup
    //   649: astore #18
    //   651: dup
    //   652: astore #16
    //   654: aload #12
    //   656: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   659: pop
    //   660: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   663: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   666: aload #16
    //   668: aload #15
    //   670: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   673: pop
    //   674: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   677: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   680: aload #16
    //   682: iload #14
    //   684: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   687: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   690: pop
    //   691: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   694: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   697: aload #16
    //   699: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   702: pop
    //   703: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   706: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   709: aload #16
    //   711: aload #11
    //   713: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   716: pop
    //   717: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   720: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   723: aload #13
    //   725: astore #11
    //   727: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   730: aload #11
    //   732: astore #11
    //   734: checkcast androidx/compose/foundation/layout/ColumnScope
    //   737: pop
    //   738: ldc 'Find in page'
    //   740: aconst_null
    //   741: lconst_0
    //   742: aconst_null
    //   743: lconst_0
    //   744: aconst_null
    //   745: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   748: pop
    //   749: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   752: aconst_null
    //   753: lconst_0
    //   754: aconst_null
    //   755: aconst_null
    //   756: lconst_0
    //   757: iconst_0
    //   758: iconst_0
    //   759: iconst_0
    //   760: iconst_0
    //   761: aconst_null
    //   762: aconst_null
    //   763: aload #11
    //   765: ldc 1572870
    //   767: iconst_0
    //   768: ldc 262078
    //   770: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   773: aload #5
    //   775: invokestatic DesktopPageToolsPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   778: astore #12
    //   780: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   783: checkcast androidx/compose/ui/Modifier
    //   786: fconst_0
    //   787: iconst_1
    //   788: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   791: astore #14
    //   793: aload #12
    //   795: aload #11
    //   797: astore #15
    //   799: iload #4
    //   801: bipush #112
    //   803: iand
    //   804: bipush #32
    //   806: if_icmpeq -> 827
    //   809: iload #4
    //   811: bipush #64
    //   813: iand
    //   814: ifeq -> 831
    //   817: aload_2
    //   818: aload_1
    //   819: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   824: ifeq -> 831
    //   827: iconst_1
    //   828: goto -> 832
    //   831: iconst_0
    //   832: istore #12
    //   834: aload #15
    //   836: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   841: astore #16
    //   843: iload #12
    //   845: ifne -> 860
    //   848: aload #16
    //   850: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   853: pop
    //   854: invokestatic getEmpty : ()Ljava/lang/Object;
    //   857: if_acmpne -> 892
    //   860: astore #12
    //   862: aload_1
    //   863: aload #5
    //   865: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   870: astore #16
    //   872: aload #12
    //   874: aload #16
    //   876: astore #16
    //   878: aload #15
    //   880: aload #16
    //   882: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   887: aload #16
    //   889: goto -> 894
    //   892: aload #16
    //   894: checkcast kotlin/jvm/functions/Function1
    //   897: dup
    //   898: astore #16
    //   900: aload #14
    //   902: iconst_0
    //   903: iconst_0
    //   904: aconst_null
    //   905: aconst_null
    //   906: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   909: pop
    //   910: invokestatic getLambda$834449569$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   913: aconst_null
    //   914: aconst_null
    //   915: aconst_null
    //   916: aconst_null
    //   917: aconst_null
    //   918: iconst_0
    //   919: aconst_null
    //   920: aconst_null
    //   921: aconst_null
    //   922: iconst_1
    //   923: iconst_0
    //   924: iconst_0
    //   925: aconst_null
    //   926: aconst_null
    //   927: aconst_null
    //   928: aload #11
    //   930: ldc 12583296
    //   932: ldc 12582912
    //   934: iconst_0
    //   935: ldc 8257400
    //   937: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   940: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   943: pop
    //   944: ldc 8.0
    //   946: invokestatic constructor-impl : (F)F
    //   949: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   952: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   955: astore #14
    //   957: aload #11
    //   959: astore #15
    //   961: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   964: checkcast androidx/compose/ui/Modifier
    //   967: astore #12
    //   969: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   972: pop
    //   973: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   976: astore #16
    //   978: aload #14
    //   980: aload #16
    //   982: aload #15
    //   984: bipush #6
    //   986: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   989: astore #16
    //   991: aload #12
    //   993: astore #12
    //   995: aload #16
    //   997: astore #14
    //   999: aload #15
    //   1001: dup
    //   1002: astore #16
    //   1004: iconst_0
    //   1005: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1008: invokestatic hashCode : (J)I
    //   1011: istore #15
    //   1013: aload #16
    //   1015: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1020: astore #17
    //   1022: aload #16
    //   1024: aload #12
    //   1026: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1029: astore #12
    //   1031: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1034: pop
    //   1035: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1038: astore #18
    //   1040: aload #16
    //   1042: dup
    //   1043: astore #16
    //   1045: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1050: instanceof androidx/compose/runtime/Applier
    //   1053: ifne -> 1059
    //   1056: invokestatic invalidApplier : ()V
    //   1059: aload #16
    //   1061: invokeinterface startReusableNode : ()V
    //   1066: aload #16
    //   1068: invokeinterface getInserting : ()Z
    //   1073: ifeq -> 1088
    //   1076: aload #16
    //   1078: aload #18
    //   1080: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1085: goto -> 1095
    //   1088: aload #16
    //   1090: invokeinterface useNode : ()V
    //   1095: aload #16
    //   1097: dup
    //   1098: astore #18
    //   1100: dup
    //   1101: astore #18
    //   1103: aload #14
    //   1105: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1108: pop
    //   1109: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1112: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1115: aload #18
    //   1117: aload #17
    //   1119: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1122: pop
    //   1123: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1126: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1129: aload #18
    //   1131: iload #15
    //   1133: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1136: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1139: pop
    //   1140: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1143: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1146: aload #18
    //   1148: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1151: pop
    //   1152: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1155: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1158: aload #18
    //   1160: aload #12
    //   1162: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1165: pop
    //   1166: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1169: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1172: aload #16
    //   1174: astore #12
    //   1176: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1179: aload #12
    //   1181: astore #12
    //   1183: checkcast androidx/compose/foundation/layout/RowScope
    //   1186: pop
    //   1187: aload #12
    //   1189: astore #14
    //   1191: iload #4
    //   1193: bipush #112
    //   1195: iand
    //   1196: bipush #32
    //   1198: if_icmpeq -> 1219
    //   1201: iload #4
    //   1203: bipush #64
    //   1205: iand
    //   1206: ifeq -> 1223
    //   1209: aload_2
    //   1210: aload_1
    //   1211: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1216: ifeq -> 1223
    //   1219: iconst_1
    //   1220: goto -> 1224
    //   1223: iconst_0
    //   1224: istore #15
    //   1226: aload #14
    //   1228: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1233: astore #17
    //   1235: iload #15
    //   1237: ifne -> 1252
    //   1240: aload #17
    //   1242: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1245: pop
    //   1246: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1249: if_acmpne -> 1276
    //   1252: aload_1
    //   1253: aload #5
    //   1255: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   1260: astore #15
    //   1262: aload #14
    //   1264: aload #15
    //   1266: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1271: aload #15
    //   1273: goto -> 1278
    //   1276: aload #17
    //   1278: checkcast kotlin/jvm/functions/Function0
    //   1281: dup
    //   1282: astore #14
    //   1284: aconst_null
    //   1285: iconst_0
    //   1286: aconst_null
    //   1287: aconst_null
    //   1288: aconst_null
    //   1289: aconst_null
    //   1290: aconst_null
    //   1291: aconst_null
    //   1292: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   1295: pop
    //   1296: invokestatic getLambda$1517484030$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1299: aload #12
    //   1301: ldc 805306368
    //   1303: sipush #510
    //   1306: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1309: aload #12
    //   1311: astore #14
    //   1313: iload #4
    //   1315: bipush #112
    //   1317: iand
    //   1318: bipush #32
    //   1320: if_icmpeq -> 1341
    //   1323: iload #4
    //   1325: bipush #64
    //   1327: iand
    //   1328: ifeq -> 1345
    //   1331: aload_2
    //   1332: aload_1
    //   1333: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1338: ifeq -> 1345
    //   1341: iconst_1
    //   1342: goto -> 1346
    //   1345: iconst_0
    //   1346: istore #15
    //   1348: aload #14
    //   1350: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1355: astore #17
    //   1357: iload #15
    //   1359: ifne -> 1374
    //   1362: aload #17
    //   1364: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1367: pop
    //   1368: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1371: if_acmpne -> 1398
    //   1374: aload_1
    //   1375: aload #5
    //   1377: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   1382: astore #15
    //   1384: aload #14
    //   1386: aload #15
    //   1388: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1393: aload #15
    //   1395: goto -> 1400
    //   1398: aload #17
    //   1400: checkcast kotlin/jvm/functions/Function0
    //   1403: dup
    //   1404: astore #14
    //   1406: aconst_null
    //   1407: iconst_0
    //   1408: aconst_null
    //   1409: aconst_null
    //   1410: aconst_null
    //   1411: aconst_null
    //   1412: aconst_null
    //   1413: aconst_null
    //   1414: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   1417: pop
    //   1418: invokestatic getLambda$-1297520203$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1421: aload #12
    //   1423: ldc 805306368
    //   1425: sipush #510
    //   1428: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1431: aload #12
    //   1433: astore #14
    //   1435: iload #4
    //   1437: bipush #112
    //   1439: iand
    //   1440: bipush #32
    //   1442: if_icmpeq -> 1463
    //   1445: iload #4
    //   1447: bipush #64
    //   1449: iand
    //   1450: ifeq -> 1467
    //   1453: aload_2
    //   1454: aload_1
    //   1455: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1460: ifeq -> 1467
    //   1463: iconst_1
    //   1464: goto -> 1468
    //   1467: iconst_0
    //   1468: istore #15
    //   1470: aload #14
    //   1472: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1477: astore #17
    //   1479: iload #15
    //   1481: ifne -> 1496
    //   1484: aload #17
    //   1486: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1489: pop
    //   1490: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1493: if_acmpne -> 1523
    //   1496: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$2$3$1
    //   1499: dup
    //   1500: aload_1
    //   1501: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1504: checkcast kotlin/reflect/KFunction
    //   1507: astore #15
    //   1509: aload #14
    //   1511: aload #15
    //   1513: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1518: aload #15
    //   1520: goto -> 1525
    //   1523: aload #17
    //   1525: checkcast kotlin/reflect/KFunction
    //   1528: dup
    //   1529: astore #14
    //   1531: checkcast kotlin/jvm/functions/Function0
    //   1534: aconst_null
    //   1535: iconst_0
    //   1536: aconst_null
    //   1537: aconst_null
    //   1538: aconst_null
    //   1539: aconst_null
    //   1540: aconst_null
    //   1541: aconst_null
    //   1542: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   1545: pop
    //   1546: invokestatic getLambda$865782006$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1549: aload #12
    //   1551: ldc 805306368
    //   1553: sipush #510
    //   1556: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1559: aload #16
    //   1561: invokeinterface endNode : ()V
    //   1566: aload #7
    //   1568: ifnull -> 2133
    //   1571: aload #11
    //   1573: ldc 658152106
    //   1575: invokeinterface startReplaceGroup : (I)V
    //   1580: aload #7
    //   1582: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   1587: aconst_null
    //   1588: lconst_0
    //   1589: aconst_null
    //   1590: lconst_0
    //   1591: aconst_null
    //   1592: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   1595: pop
    //   1596: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   1599: aconst_null
    //   1600: lconst_0
    //   1601: aconst_null
    //   1602: aconst_null
    //   1603: lconst_0
    //   1604: iconst_0
    //   1605: iconst_0
    //   1606: iconst_0
    //   1607: iconst_0
    //   1608: aconst_null
    //   1609: aconst_null
    //   1610: aload #11
    //   1612: ldc 1572864
    //   1614: iconst_0
    //   1615: ldc 262078
    //   1617: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1620: aload #11
    //   1622: astore #14
    //   1624: iload #4
    //   1626: bipush #112
    //   1628: iand
    //   1629: bipush #32
    //   1631: if_icmpeq -> 1652
    //   1634: iload #4
    //   1636: bipush #64
    //   1638: iand
    //   1639: ifeq -> 1656
    //   1642: aload_2
    //   1643: aload_1
    //   1644: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1649: ifeq -> 1656
    //   1652: iconst_1
    //   1653: goto -> 1657
    //   1656: iconst_0
    //   1657: aload_2
    //   1658: iload #9
    //   1660: invokeinterface changed : (Z)Z
    //   1665: ior
    //   1666: istore #16
    //   1668: aload #14
    //   1670: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1675: astore #12
    //   1677: iload #16
    //   1679: ifne -> 1694
    //   1682: aload #12
    //   1684: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1687: pop
    //   1688: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1691: if_acmpne -> 1718
    //   1694: aload_1
    //   1695: iload #9
    //   1697: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Z)Lkotlin/jvm/functions/Function0;
    //   1702: astore #12
    //   1704: aload #14
    //   1706: aload #12
    //   1708: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1713: aload #12
    //   1715: goto -> 1720
    //   1718: aload #12
    //   1720: checkcast kotlin/jvm/functions/Function0
    //   1723: dup
    //   1724: astore #12
    //   1726: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1729: checkcast androidx/compose/ui/Modifier
    //   1732: fconst_0
    //   1733: iconst_1
    //   1734: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1737: iconst_0
    //   1738: aconst_null
    //   1739: aconst_null
    //   1740: aconst_null
    //   1741: aconst_null
    //   1742: aconst_null
    //   1743: aconst_null
    //   1744: ldc 718783797
    //   1746: iconst_1
    //   1747: iload #9
    //   1749: <illegal opcode> invoke : (Z)Lkotlin/jvm/functions/Function3;
    //   1754: aload #11
    //   1756: bipush #54
    //   1758: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1761: checkcast kotlin/jvm/functions/Function3
    //   1764: aload #11
    //   1766: ldc 805306416
    //   1768: sipush #508
    //   1771: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1774: aload #11
    //   1776: astore #14
    //   1778: iload #4
    //   1780: bipush #112
    //   1782: iand
    //   1783: bipush #32
    //   1785: if_icmpeq -> 1806
    //   1788: iload #4
    //   1790: bipush #64
    //   1792: iand
    //   1793: ifeq -> 1810
    //   1796: aload_2
    //   1797: aload_1
    //   1798: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1803: ifeq -> 1810
    //   1806: iconst_1
    //   1807: goto -> 1811
    //   1810: iconst_0
    //   1811: aload_2
    //   1812: iload #10
    //   1814: invokeinterface changed : (Z)Z
    //   1819: ior
    //   1820: istore #16
    //   1822: aload #14
    //   1824: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1829: astore #12
    //   1831: iload #16
    //   1833: ifne -> 1848
    //   1836: aload #12
    //   1838: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1841: pop
    //   1842: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1845: if_acmpne -> 1872
    //   1848: aload_1
    //   1849: iload #10
    //   1851: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Z)Lkotlin/jvm/functions/Function0;
    //   1856: astore #12
    //   1858: aload #14
    //   1860: aload #12
    //   1862: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1867: aload #12
    //   1869: goto -> 1874
    //   1872: aload #12
    //   1874: checkcast kotlin/jvm/functions/Function0
    //   1877: dup
    //   1878: astore #12
    //   1880: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1883: checkcast androidx/compose/ui/Modifier
    //   1886: fconst_0
    //   1887: iconst_1
    //   1888: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1891: aload_0
    //   1892: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   1895: invokevirtual getCookiePolicy : ()Lcom/aibrowser/desktop/model/DesktopCookiePolicy;
    //   1898: getstatic com/aibrowser/desktop/model/DesktopCookiePolicy.BLOCK_ALL : Lcom/aibrowser/desktop/model/DesktopCookiePolicy;
    //   1901: if_acmpeq -> 1908
    //   1904: iconst_1
    //   1905: goto -> 1909
    //   1908: iconst_0
    //   1909: aconst_null
    //   1910: aconst_null
    //   1911: aconst_null
    //   1912: aconst_null
    //   1913: aconst_null
    //   1914: aconst_null
    //   1915: ldc -227785108
    //   1917: iconst_1
    //   1918: iload #10
    //   1920: <illegal opcode> invoke : (Z)Lkotlin/jvm/functions/Function3;
    //   1925: aload #11
    //   1927: bipush #54
    //   1929: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1932: checkcast kotlin/jvm/functions/Function3
    //   1935: aload #11
    //   1937: ldc 805306416
    //   1939: sipush #504
    //   1942: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1945: aload #8
    //   1947: ifnull -> 2107
    //   1950: aload #11
    //   1952: ldc 659051292
    //   1954: invokeinterface startReplaceGroup : (I)V
    //   1959: aload #11
    //   1961: astore #14
    //   1963: iload #4
    //   1965: bipush #112
    //   1967: iand
    //   1968: bipush #32
    //   1970: if_icmpeq -> 1991
    //   1973: iload #4
    //   1975: bipush #64
    //   1977: iand
    //   1978: ifeq -> 1995
    //   1981: aload_2
    //   1982: aload_1
    //   1983: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1988: ifeq -> 1995
    //   1991: iconst_1
    //   1992: goto -> 1996
    //   1995: iconst_0
    //   1996: istore #16
    //   1998: aload #14
    //   2000: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2005: astore #12
    //   2007: iload #16
    //   2009: ifne -> 2024
    //   2012: aload #12
    //   2014: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2017: pop
    //   2018: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2021: if_acmpne -> 2051
    //   2024: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$7$1
    //   2027: dup
    //   2028: aload_1
    //   2029: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   2032: checkcast kotlin/reflect/KFunction
    //   2035: astore #12
    //   2037: aload #14
    //   2039: aload #12
    //   2041: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2046: aload #12
    //   2048: goto -> 2053
    //   2051: aload #12
    //   2053: checkcast kotlin/reflect/KFunction
    //   2056: dup
    //   2057: astore #12
    //   2059: checkcast kotlin/jvm/functions/Function0
    //   2062: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   2065: checkcast androidx/compose/ui/Modifier
    //   2068: fconst_0
    //   2069: iconst_1
    //   2070: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   2073: iconst_0
    //   2074: aconst_null
    //   2075: aconst_null
    //   2076: aconst_null
    //   2077: aconst_null
    //   2078: aconst_null
    //   2079: aconst_null
    //   2080: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   2083: pop
    //   2084: invokestatic getLambda$1104066192$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2087: aload #11
    //   2089: ldc 805306416
    //   2091: sipush #508
    //   2094: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2097: aload #11
    //   2099: invokeinterface endReplaceGroup : ()V
    //   2104: goto -> 2123
    //   2107: aload #11
    //   2109: ldc 659233882
    //   2111: invokeinterface startReplaceGroup : (I)V
    //   2116: aload #11
    //   2118: invokeinterface endReplaceGroup : ()V
    //   2123: aload #11
    //   2125: invokeinterface endReplaceGroup : ()V
    //   2130: goto -> 2149
    //   2133: aload #11
    //   2135: ldc 659243802
    //   2137: invokeinterface startReplaceGroup : (I)V
    //   2142: aload #11
    //   2144: invokeinterface endReplaceGroup : ()V
    //   2149: aload_0
    //   2150: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   2153: dup
    //   2154: astore #12
    //   2156: dup
    //   2157: ifnull -> 2169
    //   2160: invokevirtual getZoomPercent : ()I
    //   2163: dup
    //   2164: istore #14
    //   2166: goto -> 2172
    //   2169: pop
    //   2170: bipush #100
    //   2172: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   2177: aconst_null
    //   2178: lconst_0
    //   2179: aconst_null
    //   2180: lconst_0
    //   2181: aconst_null
    //   2182: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   2185: pop
    //   2186: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   2189: aconst_null
    //   2190: lconst_0
    //   2191: aconst_null
    //   2192: aconst_null
    //   2193: lconst_0
    //   2194: iconst_0
    //   2195: iconst_0
    //   2196: iconst_0
    //   2197: iconst_0
    //   2198: aconst_null
    //   2199: aconst_null
    //   2200: aload #11
    //   2202: ldc 1572864
    //   2204: iconst_0
    //   2205: ldc 262078
    //   2207: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   2210: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   2213: pop
    //   2214: ldc 8.0
    //   2216: invokestatic constructor-impl : (F)F
    //   2219: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   2222: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   2225: astore #14
    //   2227: aload #11
    //   2229: astore #15
    //   2231: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   2234: checkcast androidx/compose/ui/Modifier
    //   2237: astore #12
    //   2239: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   2242: pop
    //   2243: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   2246: astore #16
    //   2248: aload #14
    //   2250: aload #16
    //   2252: aload #15
    //   2254: bipush #6
    //   2256: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   2259: astore #16
    //   2261: aload #12
    //   2263: astore #12
    //   2265: aload #16
    //   2267: astore #14
    //   2269: aload #15
    //   2271: dup
    //   2272: astore #16
    //   2274: iconst_0
    //   2275: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   2278: invokestatic hashCode : (J)I
    //   2281: istore #15
    //   2283: aload #16
    //   2285: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   2290: astore #17
    //   2292: aload #16
    //   2294: aload #12
    //   2296: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   2299: astore #12
    //   2301: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2304: pop
    //   2305: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   2308: astore #18
    //   2310: aload #16
    //   2312: dup
    //   2313: astore #16
    //   2315: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   2320: instanceof androidx/compose/runtime/Applier
    //   2323: ifne -> 2329
    //   2326: invokestatic invalidApplier : ()V
    //   2329: aload #16
    //   2331: invokeinterface startReusableNode : ()V
    //   2336: aload #16
    //   2338: invokeinterface getInserting : ()Z
    //   2343: ifeq -> 2358
    //   2346: aload #16
    //   2348: aload #18
    //   2350: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   2355: goto -> 2365
    //   2358: aload #16
    //   2360: invokeinterface useNode : ()V
    //   2365: aload #16
    //   2367: dup
    //   2368: astore #18
    //   2370: dup
    //   2371: astore #18
    //   2373: aload #14
    //   2375: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2378: pop
    //   2379: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   2382: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2385: aload #18
    //   2387: aload #17
    //   2389: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2392: pop
    //   2393: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   2396: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2399: aload #18
    //   2401: iload #15
    //   2403: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   2406: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2409: pop
    //   2410: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   2413: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2416: aload #18
    //   2418: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2421: pop
    //   2422: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   2425: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   2428: aload #18
    //   2430: aload #12
    //   2432: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   2435: pop
    //   2436: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   2439: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   2442: aload #16
    //   2444: astore #12
    //   2446: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   2449: aload #12
    //   2451: astore #12
    //   2453: checkcast androidx/compose/foundation/layout/RowScope
    //   2456: pop
    //   2457: aload #12
    //   2459: astore #14
    //   2461: iload #4
    //   2463: bipush #112
    //   2465: iand
    //   2466: bipush #32
    //   2468: if_icmpeq -> 2489
    //   2471: iload #4
    //   2473: bipush #64
    //   2475: iand
    //   2476: ifeq -> 2493
    //   2479: aload_2
    //   2480: aload_1
    //   2481: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2486: ifeq -> 2493
    //   2489: iconst_1
    //   2490: goto -> 2494
    //   2493: iconst_0
    //   2494: istore #15
    //   2496: aload #14
    //   2498: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2503: astore #17
    //   2505: iload #15
    //   2507: ifne -> 2522
    //   2510: aload #17
    //   2512: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2515: pop
    //   2516: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2519: if_acmpne -> 2544
    //   2522: aload_1
    //   2523: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2528: astore #15
    //   2530: aload #14
    //   2532: aload #15
    //   2534: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2539: aload #15
    //   2541: goto -> 2546
    //   2544: aload #17
    //   2546: checkcast kotlin/jvm/functions/Function0
    //   2549: dup
    //   2550: astore #14
    //   2552: aconst_null
    //   2553: iconst_0
    //   2554: aconst_null
    //   2555: aconst_null
    //   2556: aconst_null
    //   2557: aconst_null
    //   2558: aconst_null
    //   2559: aconst_null
    //   2560: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   2563: pop
    //   2564: invokestatic getLambda$-1052026635$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2567: aload #12
    //   2569: ldc 805306368
    //   2571: sipush #510
    //   2574: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2577: aload #12
    //   2579: astore #14
    //   2581: iload #4
    //   2583: bipush #112
    //   2585: iand
    //   2586: bipush #32
    //   2588: if_icmpeq -> 2609
    //   2591: iload #4
    //   2593: bipush #64
    //   2595: iand
    //   2596: ifeq -> 2613
    //   2599: aload_2
    //   2600: aload_1
    //   2601: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2606: ifeq -> 2613
    //   2609: iconst_1
    //   2610: goto -> 2614
    //   2613: iconst_0
    //   2614: istore #15
    //   2616: aload #14
    //   2618: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2623: astore #17
    //   2625: iload #15
    //   2627: ifne -> 2642
    //   2630: aload #17
    //   2632: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2635: pop
    //   2636: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2639: if_acmpne -> 2669
    //   2642: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$8$2$1
    //   2645: dup
    //   2646: aload_1
    //   2647: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   2650: checkcast kotlin/reflect/KFunction
    //   2653: astore #15
    //   2655: aload #14
    //   2657: aload #15
    //   2659: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2664: aload #15
    //   2666: goto -> 2671
    //   2669: aload #17
    //   2671: checkcast kotlin/reflect/KFunction
    //   2674: dup
    //   2675: astore #14
    //   2677: checkcast kotlin/jvm/functions/Function0
    //   2680: aconst_null
    //   2681: iconst_0
    //   2682: aconst_null
    //   2683: aconst_null
    //   2684: aconst_null
    //   2685: aconst_null
    //   2686: aconst_null
    //   2687: aconst_null
    //   2688: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   2691: pop
    //   2692: invokestatic getLambda$-441698068$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2695: aload #12
    //   2697: ldc 805306368
    //   2699: sipush #510
    //   2702: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2705: aload #12
    //   2707: astore #14
    //   2709: iload #4
    //   2711: bipush #112
    //   2713: iand
    //   2714: bipush #32
    //   2716: if_icmpeq -> 2737
    //   2719: iload #4
    //   2721: bipush #64
    //   2723: iand
    //   2724: ifeq -> 2741
    //   2727: aload_2
    //   2728: aload_1
    //   2729: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2734: ifeq -> 2741
    //   2737: iconst_1
    //   2738: goto -> 2742
    //   2741: iconst_0
    //   2742: istore #15
    //   2744: aload #14
    //   2746: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2751: astore #17
    //   2753: iload #15
    //   2755: ifne -> 2770
    //   2758: aload #17
    //   2760: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2763: pop
    //   2764: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2767: if_acmpne -> 2792
    //   2770: aload_1
    //   2771: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2776: astore #15
    //   2778: aload #14
    //   2780: aload #15
    //   2782: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2787: aload #15
    //   2789: goto -> 2794
    //   2792: aload #17
    //   2794: checkcast kotlin/jvm/functions/Function0
    //   2797: dup
    //   2798: astore #14
    //   2800: aconst_null
    //   2801: iconst_0
    //   2802: aconst_null
    //   2803: aconst_null
    //   2804: aconst_null
    //   2805: aconst_null
    //   2806: aconst_null
    //   2807: aconst_null
    //   2808: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   2811: pop
    //   2812: invokestatic getLambda$-272446483$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   2815: aload #12
    //   2817: ldc 805306368
    //   2819: sipush #510
    //   2822: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   2825: aload #16
    //   2827: invokeinterface endNode : ()V
    //   2832: ldc 'Reader mode'
    //   2834: aload #11
    //   2836: astore #14
    //   2838: iload #4
    //   2840: bipush #112
    //   2842: iand
    //   2843: bipush #32
    //   2845: if_icmpeq -> 2866
    //   2848: iload #4
    //   2850: bipush #64
    //   2852: iand
    //   2853: ifeq -> 2870
    //   2856: aload_2
    //   2857: aload_1
    //   2858: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2863: ifeq -> 2870
    //   2866: iconst_1
    //   2867: goto -> 2871
    //   2870: iconst_0
    //   2871: istore #16
    //   2873: aload #14
    //   2875: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2880: astore #12
    //   2882: iload #16
    //   2884: ifne -> 2899
    //   2887: aload #12
    //   2889: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2892: pop
    //   2893: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2896: if_acmpne -> 2934
    //   2899: astore #12
    //   2901: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$9$1
    //   2904: dup
    //   2905: aload_1
    //   2906: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   2909: checkcast kotlin/reflect/KFunction
    //   2912: astore #16
    //   2914: aload #12
    //   2916: aload #16
    //   2918: astore #12
    //   2920: aload #14
    //   2922: aload #12
    //   2924: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2929: aload #12
    //   2931: goto -> 2936
    //   2934: aload #12
    //   2936: checkcast kotlin/reflect/KFunction
    //   2939: dup
    //   2940: astore #12
    //   2942: checkcast kotlin/jvm/functions/Function0
    //   2945: aload #11
    //   2947: bipush #6
    //   2949: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   2952: aload_0
    //   2953: invokevirtual getGameModeEnabled : ()Z
    //   2956: ifeq -> 2964
    //   2959: ldc 'Exit Game Mode'
    //   2961: goto -> 2966
    //   2964: ldc 'Start Game Mode (F11)'
    //   2966: aload #11
    //   2968: astore #14
    //   2970: iload #4
    //   2972: bipush #112
    //   2974: iand
    //   2975: bipush #32
    //   2977: if_icmpeq -> 2998
    //   2980: iload #4
    //   2982: bipush #64
    //   2984: iand
    //   2985: ifeq -> 3002
    //   2988: aload_2
    //   2989: aload_1
    //   2990: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2995: ifeq -> 3002
    //   2998: iconst_1
    //   2999: goto -> 3003
    //   3002: iconst_0
    //   3003: istore #16
    //   3005: aload #14
    //   3007: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3012: astore #12
    //   3014: iload #16
    //   3016: ifne -> 3031
    //   3019: aload #12
    //   3021: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3024: pop
    //   3025: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3028: if_acmpne -> 3066
    //   3031: astore #12
    //   3033: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$10$1
    //   3036: dup
    //   3037: aload_1
    //   3038: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3041: checkcast kotlin/reflect/KFunction
    //   3044: astore #16
    //   3046: aload #12
    //   3048: aload #16
    //   3050: astore #12
    //   3052: aload #14
    //   3054: aload #12
    //   3056: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3061: aload #12
    //   3063: goto -> 3068
    //   3066: aload #12
    //   3068: checkcast kotlin/reflect/KFunction
    //   3071: dup
    //   3072: astore #12
    //   3074: checkcast kotlin/jvm/functions/Function0
    //   3077: aload #11
    //   3079: iconst_0
    //   3080: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3083: ldc 'Print page'
    //   3085: aload #11
    //   3087: astore #14
    //   3089: iload #4
    //   3091: bipush #112
    //   3093: iand
    //   3094: bipush #32
    //   3096: if_icmpeq -> 3117
    //   3099: iload #4
    //   3101: bipush #64
    //   3103: iand
    //   3104: ifeq -> 3121
    //   3107: aload_2
    //   3108: aload_1
    //   3109: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3114: ifeq -> 3121
    //   3117: iconst_1
    //   3118: goto -> 3122
    //   3121: iconst_0
    //   3122: istore #16
    //   3124: aload #14
    //   3126: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3131: astore #12
    //   3133: iload #16
    //   3135: ifne -> 3150
    //   3138: aload #12
    //   3140: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3143: pop
    //   3144: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3147: if_acmpne -> 3185
    //   3150: astore #12
    //   3152: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$11$1
    //   3155: dup
    //   3156: aload_1
    //   3157: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3160: checkcast kotlin/reflect/KFunction
    //   3163: astore #16
    //   3165: aload #12
    //   3167: aload #16
    //   3169: astore #12
    //   3171: aload #14
    //   3173: aload #12
    //   3175: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3180: aload #12
    //   3182: goto -> 3187
    //   3185: aload #12
    //   3187: checkcast kotlin/reflect/KFunction
    //   3190: dup
    //   3191: astore #12
    //   3193: checkcast kotlin/jvm/functions/Function0
    //   3196: aload #11
    //   3198: bipush #6
    //   3200: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3203: ldc 'Save as PDF'
    //   3205: aload #11
    //   3207: astore #14
    //   3209: iload #4
    //   3211: bipush #112
    //   3213: iand
    //   3214: bipush #32
    //   3216: if_icmpeq -> 3237
    //   3219: iload #4
    //   3221: bipush #64
    //   3223: iand
    //   3224: ifeq -> 3241
    //   3227: aload_2
    //   3228: aload_1
    //   3229: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3234: ifeq -> 3241
    //   3237: iconst_1
    //   3238: goto -> 3242
    //   3241: iconst_0
    //   3242: istore #16
    //   3244: aload #14
    //   3246: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3251: astore #12
    //   3253: iload #16
    //   3255: ifne -> 3270
    //   3258: aload #12
    //   3260: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3263: pop
    //   3264: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3267: if_acmpne -> 3305
    //   3270: astore #12
    //   3272: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$12$1
    //   3275: dup
    //   3276: aload_1
    //   3277: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3280: checkcast kotlin/reflect/KFunction
    //   3283: astore #16
    //   3285: aload #12
    //   3287: aload #16
    //   3289: astore #12
    //   3291: aload #14
    //   3293: aload #12
    //   3295: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3300: aload #12
    //   3302: goto -> 3307
    //   3305: aload #12
    //   3307: checkcast kotlin/reflect/KFunction
    //   3310: dup
    //   3311: astore #12
    //   3313: checkcast kotlin/jvm/functions/Function0
    //   3316: aload #11
    //   3318: bipush #6
    //   3320: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3323: ldc 'Save complete page offline'
    //   3325: aload #11
    //   3327: astore #14
    //   3329: iload #4
    //   3331: bipush #112
    //   3333: iand
    //   3334: bipush #32
    //   3336: if_icmpeq -> 3357
    //   3339: iload #4
    //   3341: bipush #64
    //   3343: iand
    //   3344: ifeq -> 3361
    //   3347: aload_2
    //   3348: aload_1
    //   3349: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3354: ifeq -> 3361
    //   3357: iconst_1
    //   3358: goto -> 3362
    //   3361: iconst_0
    //   3362: istore #16
    //   3364: aload #14
    //   3366: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3371: astore #12
    //   3373: iload #16
    //   3375: ifne -> 3390
    //   3378: aload #12
    //   3380: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3383: pop
    //   3384: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3387: if_acmpne -> 3425
    //   3390: astore #12
    //   3392: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$13$1
    //   3395: dup
    //   3396: aload_1
    //   3397: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3400: checkcast kotlin/reflect/KFunction
    //   3403: astore #16
    //   3405: aload #12
    //   3407: aload #16
    //   3409: astore #12
    //   3411: aload #14
    //   3413: aload #12
    //   3415: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3420: aload #12
    //   3422: goto -> 3427
    //   3425: aload #12
    //   3427: checkcast kotlin/reflect/KFunction
    //   3430: dup
    //   3431: astore #12
    //   3433: checkcast kotlin/jvm/functions/Function0
    //   3436: aload #11
    //   3438: bipush #6
    //   3440: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3443: ldc 'Install web app'
    //   3445: aload #11
    //   3447: astore #14
    //   3449: iload #4
    //   3451: bipush #112
    //   3453: iand
    //   3454: bipush #32
    //   3456: if_icmpeq -> 3477
    //   3459: iload #4
    //   3461: bipush #64
    //   3463: iand
    //   3464: ifeq -> 3481
    //   3467: aload_2
    //   3468: aload_1
    //   3469: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3474: ifeq -> 3481
    //   3477: iconst_1
    //   3478: goto -> 3482
    //   3481: iconst_0
    //   3482: istore #16
    //   3484: aload #14
    //   3486: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3491: astore #12
    //   3493: iload #16
    //   3495: ifne -> 3510
    //   3498: aload #12
    //   3500: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3503: pop
    //   3504: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3507: if_acmpne -> 3545
    //   3510: astore #12
    //   3512: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$14$1
    //   3515: dup
    //   3516: aload_1
    //   3517: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3520: checkcast kotlin/reflect/KFunction
    //   3523: astore #16
    //   3525: aload #12
    //   3527: aload #16
    //   3529: astore #12
    //   3531: aload #14
    //   3533: aload #12
    //   3535: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3540: aload #12
    //   3542: goto -> 3547
    //   3545: aload #12
    //   3547: checkcast kotlin/reflect/KFunction
    //   3550: dup
    //   3551: astore #12
    //   3553: checkcast kotlin/jvm/functions/Function0
    //   3556: aload #11
    //   3558: bipush #6
    //   3560: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3563: ldc 'Copy address'
    //   3565: aload #11
    //   3567: astore #14
    //   3569: iload #4
    //   3571: bipush #112
    //   3573: iand
    //   3574: bipush #32
    //   3576: if_icmpeq -> 3597
    //   3579: iload #4
    //   3581: bipush #64
    //   3583: iand
    //   3584: ifeq -> 3601
    //   3587: aload_2
    //   3588: aload_1
    //   3589: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3594: ifeq -> 3601
    //   3597: iconst_1
    //   3598: goto -> 3602
    //   3601: iconst_0
    //   3602: istore #16
    //   3604: aload #14
    //   3606: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3611: astore #12
    //   3613: iload #16
    //   3615: ifne -> 3630
    //   3618: aload #12
    //   3620: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3623: pop
    //   3624: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3627: if_acmpne -> 3665
    //   3630: astore #12
    //   3632: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$15$1
    //   3635: dup
    //   3636: aload_1
    //   3637: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3640: checkcast kotlin/reflect/KFunction
    //   3643: astore #16
    //   3645: aload #12
    //   3647: aload #16
    //   3649: astore #12
    //   3651: aload #14
    //   3653: aload #12
    //   3655: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3660: aload #12
    //   3662: goto -> 3667
    //   3665: aload #12
    //   3667: checkcast kotlin/reflect/KFunction
    //   3670: dup
    //   3671: astore #12
    //   3673: checkcast kotlin/jvm/functions/Function0
    //   3676: aload #11
    //   3678: bipush #6
    //   3680: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3683: ldc 'Share by email'
    //   3685: aload #11
    //   3687: astore #14
    //   3689: iload #4
    //   3691: bipush #112
    //   3693: iand
    //   3694: bipush #32
    //   3696: if_icmpeq -> 3717
    //   3699: iload #4
    //   3701: bipush #64
    //   3703: iand
    //   3704: ifeq -> 3721
    //   3707: aload_2
    //   3708: aload_1
    //   3709: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3714: ifeq -> 3721
    //   3717: iconst_1
    //   3718: goto -> 3722
    //   3721: iconst_0
    //   3722: istore #16
    //   3724: aload #14
    //   3726: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3731: astore #12
    //   3733: iload #16
    //   3735: ifne -> 3750
    //   3738: aload #12
    //   3740: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3743: pop
    //   3744: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3747: if_acmpne -> 3785
    //   3750: astore #12
    //   3752: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$16$1
    //   3755: dup
    //   3756: aload_1
    //   3757: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3760: checkcast kotlin/reflect/KFunction
    //   3763: astore #16
    //   3765: aload #12
    //   3767: aload #16
    //   3769: astore #12
    //   3771: aload #14
    //   3773: aload #12
    //   3775: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3780: aload #12
    //   3782: goto -> 3787
    //   3785: aload #12
    //   3787: checkcast kotlin/reflect/KFunction
    //   3790: dup
    //   3791: astore #12
    //   3793: checkcast kotlin/jvm/functions/Function0
    //   3796: aload #11
    //   3798: bipush #6
    //   3800: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3803: ldc 'Open externally'
    //   3805: aload #11
    //   3807: astore #14
    //   3809: iload #4
    //   3811: bipush #112
    //   3813: iand
    //   3814: bipush #32
    //   3816: if_icmpeq -> 3837
    //   3819: iload #4
    //   3821: bipush #64
    //   3823: iand
    //   3824: ifeq -> 3841
    //   3827: aload_2
    //   3828: aload_1
    //   3829: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3834: ifeq -> 3841
    //   3837: iconst_1
    //   3838: goto -> 3842
    //   3841: iconst_0
    //   3842: istore #16
    //   3844: aload #14
    //   3846: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3851: astore #12
    //   3853: iload #16
    //   3855: ifne -> 3870
    //   3858: aload #12
    //   3860: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3863: pop
    //   3864: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3867: if_acmpne -> 3905
    //   3870: astore #12
    //   3872: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$17$1
    //   3875: dup
    //   3876: aload_1
    //   3877: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   3880: checkcast kotlin/reflect/KFunction
    //   3883: astore #16
    //   3885: aload #12
    //   3887: aload #16
    //   3889: astore #12
    //   3891: aload #14
    //   3893: aload #12
    //   3895: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   3900: aload #12
    //   3902: goto -> 3907
    //   3905: aload #12
    //   3907: checkcast kotlin/reflect/KFunction
    //   3910: dup
    //   3911: astore #12
    //   3913: checkcast kotlin/jvm/functions/Function0
    //   3916: aload #11
    //   3918: bipush #6
    //   3920: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   3923: ldc 'Generate page QR'
    //   3925: aload #11
    //   3927: astore #14
    //   3929: iload #4
    //   3931: bipush #112
    //   3933: iand
    //   3934: bipush #32
    //   3936: if_icmpeq -> 3957
    //   3939: iload #4
    //   3941: bipush #64
    //   3943: iand
    //   3944: ifeq -> 3961
    //   3947: aload_2
    //   3948: aload_1
    //   3949: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   3954: ifeq -> 3961
    //   3957: iconst_1
    //   3958: goto -> 3962
    //   3961: iconst_0
    //   3962: istore #16
    //   3964: aload #14
    //   3966: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   3971: astore #12
    //   3973: iload #16
    //   3975: ifne -> 3990
    //   3978: aload #12
    //   3980: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   3983: pop
    //   3984: invokestatic getEmpty : ()Ljava/lang/Object;
    //   3987: if_acmpne -> 4025
    //   3990: astore #12
    //   3992: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$18$1
    //   3995: dup
    //   3996: aload_1
    //   3997: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4000: checkcast kotlin/reflect/KFunction
    //   4003: astore #16
    //   4005: aload #12
    //   4007: aload #16
    //   4009: astore #12
    //   4011: aload #14
    //   4013: aload #12
    //   4015: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4020: aload #12
    //   4022: goto -> 4027
    //   4025: aload #12
    //   4027: checkcast kotlin/reflect/KFunction
    //   4030: dup
    //   4031: astore #12
    //   4033: checkcast kotlin/jvm/functions/Function0
    //   4036: aload #11
    //   4038: bipush #6
    //   4040: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4043: ldc 'Scan QR with camera'
    //   4045: aload #11
    //   4047: astore #14
    //   4049: iload #4
    //   4051: bipush #112
    //   4053: iand
    //   4054: bipush #32
    //   4056: if_icmpeq -> 4077
    //   4059: iload #4
    //   4061: bipush #64
    //   4063: iand
    //   4064: ifeq -> 4081
    //   4067: aload_2
    //   4068: aload_1
    //   4069: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4074: ifeq -> 4081
    //   4077: iconst_1
    //   4078: goto -> 4082
    //   4081: iconst_0
    //   4082: istore #16
    //   4084: aload #14
    //   4086: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4091: astore #12
    //   4093: iload #16
    //   4095: ifne -> 4110
    //   4098: aload #12
    //   4100: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4103: pop
    //   4104: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4107: if_acmpne -> 4145
    //   4110: astore #12
    //   4112: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$19$1
    //   4115: dup
    //   4116: aload_1
    //   4117: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4120: checkcast kotlin/reflect/KFunction
    //   4123: astore #16
    //   4125: aload #12
    //   4127: aload #16
    //   4129: astore #12
    //   4131: aload #14
    //   4133: aload #12
    //   4135: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4140: aload #12
    //   4142: goto -> 4147
    //   4145: aload #12
    //   4147: checkcast kotlin/reflect/KFunction
    //   4150: dup
    //   4151: astore #12
    //   4153: checkcast kotlin/jvm/functions/Function0
    //   4156: aload #11
    //   4158: bipush #6
    //   4160: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4163: ldc 'Scan QR image'
    //   4165: aload #11
    //   4167: astore #14
    //   4169: iload #4
    //   4171: bipush #112
    //   4173: iand
    //   4174: bipush #32
    //   4176: if_icmpeq -> 4197
    //   4179: iload #4
    //   4181: bipush #64
    //   4183: iand
    //   4184: ifeq -> 4201
    //   4187: aload_2
    //   4188: aload_1
    //   4189: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4194: ifeq -> 4201
    //   4197: iconst_1
    //   4198: goto -> 4202
    //   4201: iconst_0
    //   4202: istore #16
    //   4204: aload #14
    //   4206: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4211: astore #12
    //   4213: iload #16
    //   4215: ifne -> 4230
    //   4218: aload #12
    //   4220: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4223: pop
    //   4224: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4227: if_acmpne -> 4265
    //   4230: astore #12
    //   4232: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$20$1
    //   4235: dup
    //   4236: aload_1
    //   4237: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4240: checkcast kotlin/reflect/KFunction
    //   4243: astore #16
    //   4245: aload #12
    //   4247: aload #16
    //   4249: astore #12
    //   4251: aload #14
    //   4253: aload #12
    //   4255: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4260: aload #12
    //   4262: goto -> 4267
    //   4265: aload #12
    //   4267: checkcast kotlin/reflect/KFunction
    //   4270: dup
    //   4271: astore #12
    //   4273: checkcast kotlin/jvm/functions/Function0
    //   4276: aload #11
    //   4278: bipush #6
    //   4280: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4283: ldc 'Extract image text (offline OCR)'
    //   4285: aload #11
    //   4287: astore #14
    //   4289: iload #4
    //   4291: bipush #112
    //   4293: iand
    //   4294: bipush #32
    //   4296: if_icmpeq -> 4317
    //   4299: iload #4
    //   4301: bipush #64
    //   4303: iand
    //   4304: ifeq -> 4321
    //   4307: aload_2
    //   4308: aload_1
    //   4309: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4314: ifeq -> 4321
    //   4317: iconst_1
    //   4318: goto -> 4322
    //   4321: iconst_0
    //   4322: istore #16
    //   4324: aload #14
    //   4326: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4331: astore #12
    //   4333: iload #16
    //   4335: ifne -> 4350
    //   4338: aload #12
    //   4340: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4343: pop
    //   4344: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4347: if_acmpne -> 4385
    //   4350: astore #12
    //   4352: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$21$1
    //   4355: dup
    //   4356: aload_1
    //   4357: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4360: checkcast kotlin/reflect/KFunction
    //   4363: astore #16
    //   4365: aload #12
    //   4367: aload #16
    //   4369: astore #12
    //   4371: aload #14
    //   4373: aload #12
    //   4375: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4380: aload #12
    //   4382: goto -> 4387
    //   4385: aload #12
    //   4387: checkcast kotlin/reflect/KFunction
    //   4390: dup
    //   4391: astore #12
    //   4393: checkcast kotlin/jvm/functions/Function0
    //   4396: aload #11
    //   4398: bipush #6
    //   4400: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4403: ldc 'Voice search'
    //   4405: aload #11
    //   4407: astore #14
    //   4409: iload #4
    //   4411: bipush #112
    //   4413: iand
    //   4414: bipush #32
    //   4416: if_icmpeq -> 4437
    //   4419: iload #4
    //   4421: bipush #64
    //   4423: iand
    //   4424: ifeq -> 4441
    //   4427: aload_2
    //   4428: aload_1
    //   4429: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4434: ifeq -> 4441
    //   4437: iconst_1
    //   4438: goto -> 4442
    //   4441: iconst_0
    //   4442: istore #16
    //   4444: aload #14
    //   4446: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4451: astore #12
    //   4453: iload #16
    //   4455: ifne -> 4470
    //   4458: aload #12
    //   4460: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4463: pop
    //   4464: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4467: if_acmpne -> 4505
    //   4470: astore #12
    //   4472: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$22$1
    //   4475: dup
    //   4476: aload_1
    //   4477: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4480: checkcast kotlin/reflect/KFunction
    //   4483: astore #16
    //   4485: aload #12
    //   4487: aload #16
    //   4489: astore #12
    //   4491: aload #14
    //   4493: aload #12
    //   4495: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4500: aload #12
    //   4502: goto -> 4507
    //   4505: aload #12
    //   4507: checkcast kotlin/reflect/KFunction
    //   4510: dup
    //   4511: astore #12
    //   4513: checkcast kotlin/jvm/functions/Function0
    //   4516: aload #11
    //   4518: bipush #6
    //   4520: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4523: ldc 'Read page aloud'
    //   4525: aload #11
    //   4527: astore #14
    //   4529: iload #4
    //   4531: bipush #112
    //   4533: iand
    //   4534: bipush #32
    //   4536: if_icmpeq -> 4557
    //   4539: iload #4
    //   4541: bipush #64
    //   4543: iand
    //   4544: ifeq -> 4561
    //   4547: aload_2
    //   4548: aload_1
    //   4549: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4554: ifeq -> 4561
    //   4557: iconst_1
    //   4558: goto -> 4562
    //   4561: iconst_0
    //   4562: istore #16
    //   4564: aload #14
    //   4566: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4571: astore #12
    //   4573: iload #16
    //   4575: ifne -> 4590
    //   4578: aload #12
    //   4580: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4583: pop
    //   4584: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4587: if_acmpne -> 4625
    //   4590: astore #12
    //   4592: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$23$1
    //   4595: dup
    //   4596: aload_1
    //   4597: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4600: checkcast kotlin/reflect/KFunction
    //   4603: astore #16
    //   4605: aload #12
    //   4607: aload #16
    //   4609: astore #12
    //   4611: aload #14
    //   4613: aload #12
    //   4615: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4620: aload #12
    //   4622: goto -> 4627
    //   4625: aload #12
    //   4627: checkcast kotlin/reflect/KFunction
    //   4630: dup
    //   4631: astore #12
    //   4633: checkcast kotlin/jvm/functions/Function0
    //   4636: aload #11
    //   4638: bipush #6
    //   4640: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4643: ldc 'View source'
    //   4645: aload #11
    //   4647: astore #14
    //   4649: iload #4
    //   4651: bipush #112
    //   4653: iand
    //   4654: bipush #32
    //   4656: if_icmpeq -> 4677
    //   4659: iload #4
    //   4661: bipush #64
    //   4663: iand
    //   4664: ifeq -> 4681
    //   4667: aload_2
    //   4668: aload_1
    //   4669: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4674: ifeq -> 4681
    //   4677: iconst_1
    //   4678: goto -> 4682
    //   4681: iconst_0
    //   4682: istore #16
    //   4684: aload #14
    //   4686: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4691: astore #12
    //   4693: iload #16
    //   4695: ifne -> 4710
    //   4698: aload #12
    //   4700: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4703: pop
    //   4704: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4707: if_acmpne -> 4745
    //   4710: astore #12
    //   4712: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$24$1
    //   4715: dup
    //   4716: aload_1
    //   4717: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4720: checkcast kotlin/reflect/KFunction
    //   4723: astore #16
    //   4725: aload #12
    //   4727: aload #16
    //   4729: astore #12
    //   4731: aload #14
    //   4733: aload #12
    //   4735: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4740: aload #12
    //   4742: goto -> 4747
    //   4745: aload #12
    //   4747: checkcast kotlin/reflect/KFunction
    //   4750: dup
    //   4751: astore #12
    //   4753: checkcast kotlin/jvm/functions/Function0
    //   4756: aload #11
    //   4758: bipush #6
    //   4760: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4763: ldc 'Developer tools'
    //   4765: aload #11
    //   4767: astore #14
    //   4769: iload #4
    //   4771: bipush #112
    //   4773: iand
    //   4774: bipush #32
    //   4776: if_icmpeq -> 4797
    //   4779: iload #4
    //   4781: bipush #64
    //   4783: iand
    //   4784: ifeq -> 4801
    //   4787: aload_2
    //   4788: aload_1
    //   4789: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   4794: ifeq -> 4801
    //   4797: iconst_1
    //   4798: goto -> 4802
    //   4801: iconst_0
    //   4802: istore #16
    //   4804: aload #14
    //   4806: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4811: astore #12
    //   4813: iload #16
    //   4815: ifne -> 4830
    //   4818: aload #12
    //   4820: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4823: pop
    //   4824: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4827: if_acmpne -> 4865
    //   4830: astore #12
    //   4832: new com/aibrowser/desktop/DesktopPageToolsPanelKt$DesktopPageToolsPanel$1$25$1
    //   4835: dup
    //   4836: aload_1
    //   4837: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   4840: checkcast kotlin/reflect/KFunction
    //   4843: astore #16
    //   4845: aload #12
    //   4847: aload #16
    //   4849: astore #12
    //   4851: aload #14
    //   4853: aload #12
    //   4855: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4860: aload #12
    //   4862: goto -> 4867
    //   4865: aload #12
    //   4867: checkcast kotlin/reflect/KFunction
    //   4870: dup
    //   4871: astore #12
    //   4873: checkcast kotlin/jvm/functions/Function0
    //   4876: aload #11
    //   4878: bipush #6
    //   4880: invokestatic ToolRow : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   4883: ldc 'Image search'
    //   4885: aconst_null
    //   4886: lconst_0
    //   4887: aconst_null
    //   4888: lconst_0
    //   4889: aconst_null
    //   4890: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   4893: pop
    //   4894: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   4897: aconst_null
    //   4898: lconst_0
    //   4899: aconst_null
    //   4900: aconst_null
    //   4901: lconst_0
    //   4902: iconst_0
    //   4903: iconst_0
    //   4904: iconst_0
    //   4905: iconst_0
    //   4906: aconst_null
    //   4907: aconst_null
    //   4908: aload #11
    //   4910: ldc 1572870
    //   4912: iconst_0
    //   4913: ldc 262078
    //   4915: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   4918: aload #6
    //   4920: invokestatic DesktopPageToolsPanel$lambda$4 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   4923: astore #12
    //   4925: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   4928: checkcast androidx/compose/ui/Modifier
    //   4931: fconst_0
    //   4932: iconst_1
    //   4933: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   4936: astore #14
    //   4938: aload #12
    //   4940: aload #11
    //   4942: dup
    //   4943: astore #15
    //   4945: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   4950: dup
    //   4951: astore #16
    //   4953: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   4956: pop
    //   4957: invokestatic getEmpty : ()Ljava/lang/Object;
    //   4960: if_acmpne -> 4994
    //   4963: astore #12
    //   4965: aload #6
    //   4967: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   4972: astore #16
    //   4974: aload #12
    //   4976: aload #16
    //   4978: astore #16
    //   4980: aload #15
    //   4982: aload #16
    //   4984: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   4989: aload #16
    //   4991: goto -> 4996
    //   4994: aload #16
    //   4996: checkcast kotlin/jvm/functions/Function1
    //   4999: dup
    //   5000: astore #16
    //   5002: aload #14
    //   5004: iconst_0
    //   5005: iconst_0
    //   5006: aconst_null
    //   5007: aconst_null
    //   5008: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   5011: pop
    //   5012: invokestatic getLambda$-318147368$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   5015: aconst_null
    //   5016: aconst_null
    //   5017: aconst_null
    //   5018: aconst_null
    //   5019: aconst_null
    //   5020: iconst_0
    //   5021: aconst_null
    //   5022: aconst_null
    //   5023: aconst_null
    //   5024: iconst_1
    //   5025: iconst_0
    //   5026: iconst_0
    //   5027: aconst_null
    //   5028: aconst_null
    //   5029: aconst_null
    //   5030: aload #11
    //   5032: ldc 12583344
    //   5034: ldc 12582912
    //   5036: iconst_0
    //   5037: ldc 8257400
    //   5039: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   5042: aload #11
    //   5044: astore #14
    //   5046: iload #4
    //   5048: bipush #112
    //   5050: iand
    //   5051: bipush #32
    //   5053: if_icmpeq -> 5074
    //   5056: iload #4
    //   5058: bipush #64
    //   5060: iand
    //   5061: ifeq -> 5078
    //   5064: aload_2
    //   5065: aload_1
    //   5066: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   5071: ifeq -> 5078
    //   5074: iconst_1
    //   5075: goto -> 5079
    //   5078: iconst_0
    //   5079: istore #16
    //   5081: aload #14
    //   5083: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   5088: astore #12
    //   5090: iload #16
    //   5092: ifne -> 5107
    //   5095: aload #12
    //   5097: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   5100: pop
    //   5101: invokestatic getEmpty : ()Ljava/lang/Object;
    //   5104: if_acmpne -> 5131
    //   5107: aload_1
    //   5108: aload #6
    //   5110: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   5115: astore #12
    //   5117: aload #14
    //   5119: aload #12
    //   5121: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   5126: aload #12
    //   5128: goto -> 5133
    //   5131: aload #12
    //   5133: checkcast kotlin/jvm/functions/Function0
    //   5136: dup
    //   5137: astore #12
    //   5139: aconst_null
    //   5140: aload #6
    //   5142: invokestatic DesktopPageToolsPanel$lambda$4 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   5145: checkcast java/lang/CharSequence
    //   5148: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   5151: ifne -> 5158
    //   5154: iconst_1
    //   5155: goto -> 5159
    //   5158: iconst_0
    //   5159: aconst_null
    //   5160: aconst_null
    //   5161: aconst_null
    //   5162: aconst_null
    //   5163: aconst_null
    //   5164: aconst_null
    //   5165: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPageToolsPanelKt;
    //   5168: pop
    //   5169: invokestatic getLambda$798195224$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   5172: aload #11
    //   5174: ldc 805306368
    //   5176: sipush #506
    //   5179: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   5182: aload_0
    //   5183: invokevirtual getReaderContent : ()Ljava/lang/String;
    //   5186: checkcast java/lang/CharSequence
    //   5189: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   5192: ifne -> 5199
    //   5195: iconst_1
    //   5196: goto -> 5200
    //   5199: iconst_0
    //   5200: ifeq -> 5308
    //   5203: aload #11
    //   5205: ldc 661182108
    //   5207: invokeinterface startReplaceGroup : (I)V
    //   5212: ldc 'Reader'
    //   5214: aconst_null
    //   5215: lconst_0
    //   5216: aconst_null
    //   5217: lconst_0
    //   5218: aconst_null
    //   5219: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   5222: pop
    //   5223: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   5226: aconst_null
    //   5227: lconst_0
    //   5228: aconst_null
    //   5229: aconst_null
    //   5230: lconst_0
    //   5231: iconst_0
    //   5232: iconst_0
    //   5233: iconst_0
    //   5234: iconst_0
    //   5235: aconst_null
    //   5236: aconst_null
    //   5237: aload #11
    //   5239: ldc 1572870
    //   5241: iconst_0
    //   5242: ldc 262078
    //   5244: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   5247: aload_0
    //   5248: invokevirtual getReaderContent : ()Ljava/lang/String;
    //   5251: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   5254: checkcast androidx/compose/ui/Modifier
    //   5257: fconst_0
    //   5258: iconst_1
    //   5259: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   5262: ldc 180.0
    //   5264: invokestatic constructor-impl : (F)F
    //   5267: fconst_0
    //   5268: iconst_2
    //   5269: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   5272: lconst_0
    //   5273: aconst_null
    //   5274: lconst_0
    //   5275: aconst_null
    //   5276: aconst_null
    //   5277: aconst_null
    //   5278: lconst_0
    //   5279: aconst_null
    //   5280: aconst_null
    //   5281: lconst_0
    //   5282: iconst_0
    //   5283: iconst_0
    //   5284: iconst_0
    //   5285: iconst_0
    //   5286: aconst_null
    //   5287: aconst_null
    //   5288: aload #11
    //   5290: bipush #48
    //   5292: iconst_0
    //   5293: ldc 262140
    //   5295: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   5298: aload #11
    //   5300: invokeinterface endReplaceGroup : ()V
    //   5305: goto -> 5324
    //   5308: aload #11
    //   5310: ldc 661333946
    //   5312: invokeinterface startReplaceGroup : (I)V
    //   5317: aload #11
    //   5319: invokeinterface endReplaceGroup : ()V
    //   5324: aload #13
    //   5326: invokeinterface endNode : ()V
    //   5331: goto -> 5340
    //   5334: aload_2
    //   5335: invokeinterface skipToGroupEnd : ()V
    //   5340: aload_2
    //   5341: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   5346: dup
    //   5347: astore #5
    //   5349: dup
    //   5350: ifnull -> 5367
    //   5353: aload_0
    //   5354: aload_1
    //   5355: iload_3
    //   5356: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   5361: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   5366: return
    //   5367: pop
    //   5368: return
    // Exception table:
    //   from	to	target	type
    //   254	313	316	java/lang/Throwable
  }
  
  private static final void ToolRow(String paramString, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1037653042
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 39
    //   19: iload #4
    //   21: aload_2
    //   22: aload_0
    //   23: invokeinterface changed : (Ljava/lang/Object;)Z
    //   28: ifeq -> 35
    //   31: iconst_4
    //   32: goto -> 36
    //   35: iconst_2
    //   36: ior
    //   37: istore #4
    //   39: iload_3
    //   40: bipush #48
    //   42: iand
    //   43: ifne -> 68
    //   46: iload #4
    //   48: aload_2
    //   49: aload_1
    //   50: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   55: ifeq -> 63
    //   58: bipush #32
    //   60: goto -> 65
    //   63: bipush #16
    //   65: ior
    //   66: istore #4
    //   68: aload_2
    //   69: iload #4
    //   71: bipush #19
    //   73: iand
    //   74: bipush #18
    //   76: if_icmpeq -> 83
    //   79: iconst_1
    //   80: goto -> 84
    //   83: iconst_0
    //   84: iload #4
    //   86: iconst_1
    //   87: iand
    //   88: invokeinterface shouldExecute : (ZI)Z
    //   93: ifeq -> 153
    //   96: aload_1
    //   97: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   100: checkcast androidx/compose/ui/Modifier
    //   103: fconst_0
    //   104: iconst_1
    //   105: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   108: iconst_0
    //   109: aconst_null
    //   110: aconst_null
    //   111: aconst_null
    //   112: aconst_null
    //   113: aconst_null
    //   114: aconst_null
    //   115: ldc 1327881250
    //   117: iconst_1
    //   118: aload_0
    //   119: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function3;
    //   124: aload_2
    //   125: bipush #54
    //   127: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   130: checkcast kotlin/jvm/functions/Function3
    //   133: aload_2
    //   134: ldc 805306416
    //   136: bipush #14
    //   138: iload #4
    //   140: iconst_3
    //   141: ishr
    //   142: iand
    //   143: ior
    //   144: sipush #508
    //   147: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   150: goto -> 159
    //   153: aload_2
    //   154: invokeinterface skipToGroupEnd : ()V
    //   159: aload_2
    //   160: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   165: dup
    //   166: ifnull -> 183
    //   169: aload_0
    //   170: aload_1
    //   171: iload_3
    //   172: <illegal opcode> invoke : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   177: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   182: return
    //   183: pop
    //   184: return
  }
  
  private static final String DesktopPageToolsPanel$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final String DesktopPageToolsPanel$lambda$4(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    String str = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    str = str;
    paramMutableState.setValue(str);
    DesktopBrowserController.findInPage$default$3684afc9(paramDesktopBrowserController, paramString, false, false, 6);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$1$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.findInPage(DesktopPageToolsPanel$lambda$1(paramMutableState), false, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$1$1$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    DesktopBrowserController.findInPage$default$3684afc9(paramDesktopBrowserController, DesktopPageToolsPanel$lambda$1(paramMutableState), false, true, 2);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$2$0(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean) {
    paramDesktopBrowserController.setCurrentSiteTrackerBlocking(!paramBoolean);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$3(boolean paramBoolean, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramBoolean ? "Allow trackers on this site" : "Block trackers on this site", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$4$0(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean) {
    paramDesktopBrowserController.setCurrentSiteThirdPartyCookieBlocking(!paramBoolean);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$5(boolean paramBoolean, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramBoolean ? "Allow third-party cookies on this site" : "Block third-party cookies on this site", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$7$0$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.changeZoom(-10);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$7$2$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.changeZoom(10);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$25$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$7$26$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.imageSearch(DesktopPageToolsPanel$lambda$4(paramMutableState));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPageToolsPanel$lambda$8(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopPageToolsPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolRow$lambda$0(String paramString, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolRow$lambda$1(String paramString, Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    ToolRow(paramString, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPageToolsPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */