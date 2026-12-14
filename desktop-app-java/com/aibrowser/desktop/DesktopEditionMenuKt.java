package com.aibrowser.desktop;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\0008\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020 \n\002\030\002\n\002\020\016\n\002\030\002\n\002\b\002\n\002\020\013\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\" \020\013\032\024\022\020\022\016\022\004\022\0020\016\022\004\022\0020\0170\r0\fX\004¢\006\002\n\000¨\006\020²\006\n\020\021\032\0020\022X\002"}, d2 = {"DesktopEditionMenu", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EDITION_LIBRARY_ENTRIES", "", "Lkotlin/Pair;", "", "Lcom/aibrowser/desktop/model/DesktopPanel;", "AI Browser:desktop-app", "expanded", ""})
public final class DesktopEditionMenuKt {
  private static final List<Pair<String, DesktopPanel>> EDITION_LIBRARY_ENTRIES;
  
  public static final void DesktopEditionMenu(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc 308563966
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
    //   139: ifeq -> 647
    //   142: aload_2
    //   143: dup
    //   144: astore #6
    //   146: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   151: dup
    //   152: astore #4
    //   154: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   157: pop
    //   158: invokestatic getEmpty : ()Ljava/lang/Object;
    //   161: if_acmpne -> 189
    //   164: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   167: aconst_null
    //   168: iconst_2
    //   169: aconst_null
    //   170: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   173: astore #8
    //   175: aload #6
    //   177: aload #8
    //   179: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   184: aload #8
    //   186: goto -> 191
    //   189: aload #4
    //   191: checkcast androidx/compose/runtime/MutableState
    //   194: dup
    //   195: astore #5
    //   197: astore #4
    //   199: aload_2
    //   200: astore #7
    //   202: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   205: checkcast androidx/compose/ui/Modifier
    //   208: astore #5
    //   210: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   213: pop
    //   214: invokestatic getTopStart : ()Landroidx/compose/ui/Alignment;
    //   217: dup
    //   218: astore #6
    //   220: iconst_0
    //   221: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   224: astore #8
    //   226: aload #5
    //   228: astore #5
    //   230: aload #8
    //   232: astore #6
    //   234: aload #7
    //   236: dup
    //   237: astore #7
    //   239: iconst_0
    //   240: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   243: invokestatic hashCode : (J)I
    //   246: istore #8
    //   248: aload #7
    //   250: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   255: astore #9
    //   257: aload #7
    //   259: aload #5
    //   261: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   264: astore #5
    //   266: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   269: pop
    //   270: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   273: astore #10
    //   275: aload #7
    //   277: dup
    //   278: astore #7
    //   280: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   285: instanceof androidx/compose/runtime/Applier
    //   288: ifne -> 294
    //   291: invokestatic invalidApplier : ()V
    //   294: aload #7
    //   296: invokeinterface startReusableNode : ()V
    //   301: aload #7
    //   303: invokeinterface getInserting : ()Z
    //   308: ifeq -> 323
    //   311: aload #7
    //   313: aload #10
    //   315: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   320: goto -> 330
    //   323: aload #7
    //   325: invokeinterface useNode : ()V
    //   330: aload #7
    //   332: dup
    //   333: astore #10
    //   335: dup
    //   336: astore #10
    //   338: aload #6
    //   340: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   343: pop
    //   344: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   347: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   350: aload #10
    //   352: aload #9
    //   354: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   357: pop
    //   358: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   361: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   364: aload #10
    //   366: iload #8
    //   368: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   371: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   374: pop
    //   375: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   378: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   381: aload #10
    //   383: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   386: pop
    //   387: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   390: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   393: aload #10
    //   395: aload #5
    //   397: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   400: pop
    //   401: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   404: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   407: aload #7
    //   409: astore #5
    //   411: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   414: aload #5
    //   416: astore #5
    //   418: checkcast androidx/compose/foundation/layout/BoxScope
    //   421: pop
    //   422: aload #5
    //   424: dup
    //   425: astore #6
    //   427: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   432: dup
    //   433: astore #8
    //   435: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   438: pop
    //   439: invokestatic getEmpty : ()Ljava/lang/Object;
    //   442: if_acmpne -> 468
    //   445: aload #4
    //   447: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   452: astore #8
    //   454: aload #6
    //   456: aload #8
    //   458: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   463: aload #8
    //   465: goto -> 470
    //   468: aload #8
    //   470: checkcast kotlin/jvm/functions/Function0
    //   473: dup
    //   474: astore #6
    //   476: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   479: checkcast androidx/compose/ui/Modifier
    //   482: ldc 36.0
    //   484: invokestatic constructor-impl : (F)F
    //   487: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   490: iconst_0
    //   491: aconst_null
    //   492: aconst_null
    //   493: aconst_null
    //   494: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt;
    //   497: pop
    //   498: invokestatic getLambda$-1334872414$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   501: aload #5
    //   503: ldc 1572918
    //   505: bipush #60
    //   507: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   510: aload #4
    //   512: dup
    //   513: astore #6
    //   515: checkcast androidx/compose/runtime/State
    //   518: dup
    //   519: astore #6
    //   521: invokeinterface getValue : ()Ljava/lang/Object;
    //   526: checkcast java/lang/Boolean
    //   529: invokevirtual booleanValue : ()Z
    //   532: aload #5
    //   534: dup
    //   535: astore #6
    //   537: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   542: dup
    //   543: astore #8
    //   545: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   548: pop
    //   549: invokestatic getEmpty : ()Ljava/lang/Object;
    //   552: if_acmpne -> 586
    //   555: istore #8
    //   557: aload #4
    //   559: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   564: astore #9
    //   566: iload #8
    //   568: aload #9
    //   570: astore #8
    //   572: aload #6
    //   574: aload #8
    //   576: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   581: aload #8
    //   583: goto -> 588
    //   586: aload #8
    //   588: checkcast kotlin/jvm/functions/Function0
    //   591: dup
    //   592: astore #6
    //   594: aconst_null
    //   595: lconst_0
    //   596: aconst_null
    //   597: aconst_null
    //   598: aconst_null
    //   599: lconst_0
    //   600: fconst_0
    //   601: fconst_0
    //   602: aconst_null
    //   603: ldc 1144244713
    //   605: iconst_1
    //   606: aload_1
    //   607: aload_0
    //   608: aload #4
    //   610: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopBrowserState;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   615: aload #5
    //   617: bipush #54
    //   619: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   622: checkcast kotlin/jvm/functions/Function3
    //   625: aload #5
    //   627: bipush #48
    //   629: bipush #48
    //   631: sipush #2044
    //   634: invokestatic DropdownMenu-IlH_yew : (ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   637: aload #7
    //   639: invokeinterface endNode : ()V
    //   644: goto -> 653
    //   647: aload_2
    //   648: invokeinterface skipToGroupEnd : ()V
    //   653: aload_2
    //   654: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   659: dup
    //   660: ifnull -> 677
    //   663: aload_0
    //   664: aload_1
    //   665: iload_3
    //   666: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   671: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   676: return
    //   677: pop
    //   678: return
  }
  
  private static final void DesktopEditionMenu$lambda$2(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$0$0(MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$1$0(MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    paramDesktopBrowserController.goHome();
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$1$0(DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    paramDesktopBrowserController.goForward();
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$3(boolean paramBoolean, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramBoolean ? "Remove bookmark" : "Bookmark page", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$4$0(DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    paramDesktopBrowserController.toggleBookmark();
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$5$0(DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, false, null, null, false, 15);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$6$0(DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, true, null, null, false, 14);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$7$0(String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2$7$1$0(DesktopPanel paramDesktopPanel, DesktopBrowserController paramDesktopBrowserController, MutableState<Boolean> paramMutableState) {
    DesktopEditionMenu$lambda$2(paramMutableState, false);
    if (paramDesktopPanel == DesktopPanel.AI) {
      DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    } else {
      paramDesktopBrowserController.togglePanel(paramDesktopPanel);
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionMenu$lambda$3$2(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserState paramDesktopBrowserState, MutableState paramMutableState, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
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
    //   32: ifeq -> 854
    //   35: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt;
    //   38: pop
    //   39: invokestatic getLambda$1069136921$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   42: aload #4
    //   44: astore #5
    //   46: aload #4
    //   48: aload_0
    //   49: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   54: istore #6
    //   56: aload #5
    //   58: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   63: astore_3
    //   64: iload #6
    //   66: ifne -> 80
    //   69: aload_3
    //   70: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   73: pop
    //   74: invokestatic getEmpty : ()Ljava/lang/Object;
    //   77: if_acmpne -> 105
    //   80: astore #7
    //   82: aload_0
    //   83: aload_2
    //   84: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   89: aload #7
    //   91: swap
    //   92: astore_3
    //   93: aload #5
    //   95: aload_3
    //   96: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   101: aload_3
    //   102: goto -> 106
    //   105: aload_3
    //   106: checkcast kotlin/jvm/functions/Function0
    //   109: dup
    //   110: astore_3
    //   111: aconst_null
    //   112: aconst_null
    //   113: aconst_null
    //   114: iconst_0
    //   115: aconst_null
    //   116: aconst_null
    //   117: aconst_null
    //   118: aload #4
    //   120: bipush #6
    //   122: sipush #508
    //   125: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   128: aload_1
    //   129: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   132: dup
    //   133: ifnull -> 151
    //   136: invokevirtual getCanGoForward : ()Z
    //   139: iconst_1
    //   140: if_icmpne -> 147
    //   143: iconst_1
    //   144: goto -> 153
    //   147: iconst_0
    //   148: goto -> 153
    //   151: pop
    //   152: iconst_0
    //   153: istore_3
    //   154: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt;
    //   157: pop
    //   158: invokestatic getLambda$-1451036478$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   161: aload #4
    //   163: astore #6
    //   165: aload #4
    //   167: aload_0
    //   168: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   173: istore #5
    //   175: aload #6
    //   177: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   182: astore #7
    //   184: iload #5
    //   186: ifne -> 201
    //   189: aload #7
    //   191: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   194: pop
    //   195: invokestatic getEmpty : ()Ljava/lang/Object;
    //   198: if_acmpne -> 229
    //   201: astore #7
    //   203: aload_0
    //   204: aload_2
    //   205: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   210: aload #7
    //   212: swap
    //   213: astore #7
    //   215: aload #6
    //   217: aload #7
    //   219: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   224: aload #7
    //   226: goto -> 231
    //   229: aload #7
    //   231: checkcast kotlin/jvm/functions/Function0
    //   234: dup
    //   235: astore #5
    //   237: aconst_null
    //   238: aconst_null
    //   239: aconst_null
    //   240: iload_3
    //   241: aconst_null
    //   242: aconst_null
    //   243: aconst_null
    //   244: aload #4
    //   246: bipush #6
    //   248: sipush #476
    //   251: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   254: aload_1
    //   255: invokevirtual getBookmarks : ()Ljava/util/List;
    //   258: checkcast java/lang/Iterable
    //   261: dup
    //   262: astore #5
    //   264: instanceof java/util/Collection
    //   267: ifeq -> 283
    //   270: aload #5
    //   272: checkcast java/util/Collection
    //   275: invokeinterface isEmpty : ()Z
    //   280: ifne -> 346
    //   283: aload #5
    //   285: invokeinterface iterator : ()Ljava/util/Iterator;
    //   290: astore #5
    //   292: aload #5
    //   294: invokeinterface hasNext : ()Z
    //   299: ifeq -> 346
    //   302: aload #5
    //   304: invokeinterface next : ()Ljava/lang/Object;
    //   309: dup
    //   310: astore_3
    //   311: checkcast com/aibrowser/desktop/model/DesktopBookmark
    //   314: dup
    //   315: astore #7
    //   317: invokevirtual getUrl : ()Ljava/lang/String;
    //   320: aload_1
    //   321: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   324: dup
    //   325: ifnull -> 334
    //   328: invokevirtual getUrl : ()Ljava/lang/String;
    //   331: goto -> 336
    //   334: pop
    //   335: aconst_null
    //   336: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   339: ifeq -> 292
    //   342: iconst_1
    //   343: goto -> 347
    //   346: iconst_0
    //   347: istore_3
    //   348: ldc 1186822561
    //   350: iconst_1
    //   351: iload_3
    //   352: <illegal opcode> invoke : (Z)Lkotlin/jvm/functions/Function2;
    //   357: aload #4
    //   359: bipush #54
    //   361: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   364: checkcast kotlin/jvm/functions/Function2
    //   367: aload #4
    //   369: astore #6
    //   371: aload #4
    //   373: aload_0
    //   374: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   379: istore #5
    //   381: aload #6
    //   383: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   388: astore #7
    //   390: iload #5
    //   392: ifne -> 407
    //   395: aload #7
    //   397: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   400: pop
    //   401: invokestatic getEmpty : ()Ljava/lang/Object;
    //   404: if_acmpne -> 435
    //   407: astore #7
    //   409: aload_0
    //   410: aload_2
    //   411: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   416: aload #7
    //   418: swap
    //   419: astore #7
    //   421: aload #6
    //   423: aload #7
    //   425: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   430: aload #7
    //   432: goto -> 437
    //   435: aload #7
    //   437: checkcast kotlin/jvm/functions/Function0
    //   440: dup
    //   441: astore #5
    //   443: aconst_null
    //   444: aconst_null
    //   445: aconst_null
    //   446: iconst_0
    //   447: aconst_null
    //   448: aconst_null
    //   449: aconst_null
    //   450: aload #4
    //   452: bipush #6
    //   454: sipush #508
    //   457: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   460: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt;
    //   463: pop
    //   464: invokestatic getLambda$-470285696$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   467: aload #4
    //   469: astore #6
    //   471: aload #4
    //   473: aload_0
    //   474: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   479: istore #5
    //   481: aload #6
    //   483: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   488: astore #7
    //   490: iload #5
    //   492: ifne -> 507
    //   495: aload #7
    //   497: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   500: pop
    //   501: invokestatic getEmpty : ()Ljava/lang/Object;
    //   504: if_acmpne -> 535
    //   507: astore #7
    //   509: aload_0
    //   510: aload_2
    //   511: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   516: aload #7
    //   518: swap
    //   519: astore #7
    //   521: aload #6
    //   523: aload #7
    //   525: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   530: aload #7
    //   532: goto -> 537
    //   535: aload #7
    //   537: checkcast kotlin/jvm/functions/Function0
    //   540: dup
    //   541: astore #5
    //   543: aconst_null
    //   544: aconst_null
    //   545: aconst_null
    //   546: iconst_0
    //   547: aconst_null
    //   548: aconst_null
    //   549: aconst_null
    //   550: aload #4
    //   552: bipush #6
    //   554: sipush #508
    //   557: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   560: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopEditionMenuKt;
    //   563: pop
    //   564: invokestatic getLambda$-2127393953$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   567: aload #4
    //   569: astore #6
    //   571: aload #4
    //   573: aload_0
    //   574: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   579: istore #5
    //   581: aload #6
    //   583: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   588: astore #7
    //   590: iload #5
    //   592: ifne -> 607
    //   595: aload #7
    //   597: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   600: pop
    //   601: invokestatic getEmpty : ()Ljava/lang/Object;
    //   604: if_acmpne -> 635
    //   607: astore #7
    //   609: aload_0
    //   610: aload_2
    //   611: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   616: aload #7
    //   618: swap
    //   619: astore #7
    //   621: aload #6
    //   623: aload #7
    //   625: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   630: aload #7
    //   632: goto -> 637
    //   635: aload #7
    //   637: checkcast kotlin/jvm/functions/Function0
    //   640: dup
    //   641: astore #5
    //   643: aconst_null
    //   644: aconst_null
    //   645: aconst_null
    //   646: iconst_0
    //   647: aconst_null
    //   648: aconst_null
    //   649: aconst_null
    //   650: aload #4
    //   652: bipush #6
    //   654: sipush #508
    //   657: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   660: aconst_null
    //   661: fconst_0
    //   662: lconst_0
    //   663: aload #4
    //   665: iconst_0
    //   666: bipush #7
    //   668: invokestatic HorizontalDivider-9IZ8Weo : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V
    //   671: getstatic com/aibrowser/desktop/DesktopEditionMenuKt.EDITION_LIBRARY_ENTRIES : Ljava/util/List;
    //   674: checkcast java/lang/Iterable
    //   677: dup
    //   678: astore #5
    //   680: invokeinterface iterator : ()Ljava/util/Iterator;
    //   685: astore #5
    //   687: aload #5
    //   689: invokeinterface hasNext : ()Z
    //   694: ifeq -> 851
    //   697: aload #5
    //   699: invokeinterface next : ()Ljava/lang/Object;
    //   704: dup
    //   705: astore_3
    //   706: checkcast kotlin/Pair
    //   709: dup
    //   710: astore #7
    //   712: invokevirtual component1 : ()Ljava/lang/Object;
    //   715: checkcast java/lang/String
    //   718: astore_3
    //   719: aload #7
    //   721: invokevirtual component2 : ()Ljava/lang/Object;
    //   724: checkcast com/aibrowser/desktop/model/DesktopPanel
    //   727: astore #7
    //   729: ldc 727485632
    //   731: iconst_1
    //   732: aload_3
    //   733: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   738: aload #4
    //   740: bipush #54
    //   742: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   745: checkcast kotlin/jvm/functions/Function2
    //   748: aload #4
    //   750: astore_1
    //   751: aload #4
    //   753: aload #7
    //   755: checkcast java/lang/Enum
    //   758: invokevirtual ordinal : ()I
    //   761: invokeinterface changed : (I)Z
    //   766: aload #4
    //   768: aload_0
    //   769: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   774: ior
    //   775: istore_3
    //   776: aload_1
    //   777: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   782: astore #6
    //   784: iload_3
    //   785: ifne -> 800
    //   788: aload #6
    //   790: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   793: pop
    //   794: invokestatic getEmpty : ()Ljava/lang/Object;
    //   797: if_acmpne -> 824
    //   800: astore_3
    //   801: aload #7
    //   803: aload_0
    //   804: aload_2
    //   805: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopPanel;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   810: aload_3
    //   811: swap
    //   812: astore_3
    //   813: aload_1
    //   814: aload_3
    //   815: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   820: aload_3
    //   821: goto -> 826
    //   824: aload #6
    //   826: checkcast kotlin/jvm/functions/Function0
    //   829: dup
    //   830: astore_1
    //   831: aconst_null
    //   832: aconst_null
    //   833: aconst_null
    //   834: iconst_0
    //   835: aconst_null
    //   836: aconst_null
    //   837: aconst_null
    //   838: aload #4
    //   840: bipush #6
    //   842: sipush #508
    //   845: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   848: goto -> 687
    //   851: goto -> 861
    //   854: aload #4
    //   856: invokeinterface skipToGroupEnd : ()V
    //   861: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   864: areturn
  }
  
  private static final Unit DesktopEditionMenu$lambda$4(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopEditionMenu(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  static {
    Pair[] arrayOfPair;
    (arrayOfPair = new Pair[11])[0] = TuplesKt.to("Bookmarks", DesktopPanel.BOOKMARKS);
    arrayOfPair[1] = TuplesKt.to("History", DesktopPanel.HISTORY);
    arrayOfPair[2] = TuplesKt.to("Downloads", DesktopPanel.DOWNLOADS);
    arrayOfPair[3] = TuplesKt.to("Offline pages", DesktopPanel.OFFLINE_PAGES);
    arrayOfPair[4] = TuplesKt.to("Web apps", DesktopPanel.WEB_APPS);
    arrayOfPair[5] = TuplesKt.to("AI Browser Search", DesktopPanel.SEARCH);
    arrayOfPair[6] = TuplesKt.to("Passwords", DesktopPanel.PASSWORDS);
    arrayOfPair[7] = TuplesKt.to("Tabs and groups", DesktopPanel.TABS);
    arrayOfPair[8] = TuplesKt.to("Offline AI", DesktopPanel.AI);
    arrayOfPair[9] = TuplesKt.to("Page tools", DesktopPanel.PAGE_TOOLS);
    arrayOfPair[10] = TuplesKt.to("Settings", DesktopPanel.SETTINGS);
    EDITION_LIBRARY_ENTRIES = CollectionsKt.listOf((Object[])arrayOfPair);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionMenuKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */