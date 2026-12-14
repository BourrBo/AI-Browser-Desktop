package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopRecentlyClosedTab;
import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000$\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\016\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006¨\006\013²\006\n\020\f\032\0020\rX\002"}, d2 = {"DesktopTabsPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AI Browser:desktop-app", "groupName", ""})
public final class DesktopTabsPanelKt {
  public static final void DesktopTabsPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -1772371028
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
    //   139: ifeq -> 408
    //   142: aload_2
    //   143: dup
    //   144: astore #6
    //   146: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   151: dup
    //   152: astore #7
    //   154: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   157: pop
    //   158: invokestatic getEmpty : ()Ljava/lang/Object;
    //   161: if_acmpne -> 188
    //   164: ldc ''
    //   166: aconst_null
    //   167: iconst_2
    //   168: aconst_null
    //   169: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   172: astore #5
    //   174: aload #6
    //   176: aload #5
    //   178: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   183: aload #5
    //   185: goto -> 190
    //   188: aload #7
    //   190: checkcast androidx/compose/runtime/MutableState
    //   193: dup
    //   194: astore #5
    //   196: astore #5
    //   198: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   201: checkcast androidx/compose/ui/Modifier
    //   204: fconst_0
    //   205: iconst_1
    //   206: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   209: ldc 14.0
    //   211: invokestatic constructor-impl : (F)F
    //   214: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   217: aconst_null
    //   218: aconst_null
    //   219: iconst_0
    //   220: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   223: pop
    //   224: ldc 10.0
    //   226: invokestatic constructor-impl : (F)F
    //   229: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   232: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   235: aconst_null
    //   236: aconst_null
    //   237: iconst_0
    //   238: aconst_null
    //   239: aload_2
    //   240: astore #6
    //   242: iload #4
    //   244: bipush #112
    //   246: iand
    //   247: bipush #32
    //   249: if_icmpeq -> 270
    //   252: iload #4
    //   254: bipush #64
    //   256: iand
    //   257: ifeq -> 274
    //   260: aload_2
    //   261: aload_1
    //   262: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   267: ifeq -> 274
    //   270: iconst_1
    //   271: goto -> 275
    //   274: iconst_0
    //   275: iload #4
    //   277: bipush #14
    //   279: iand
    //   280: iconst_4
    //   281: if_icmpeq -> 302
    //   284: iload #4
    //   286: bipush #8
    //   288: iand
    //   289: ifeq -> 306
    //   292: aload_2
    //   293: aload_0
    //   294: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   299: ifeq -> 306
    //   302: iconst_1
    //   303: goto -> 307
    //   306: iconst_0
    //   307: ior
    //   308: istore #4
    //   310: aload #6
    //   312: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   317: astore #7
    //   319: iload #4
    //   321: ifne -> 336
    //   324: aload #7
    //   326: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   329: pop
    //   330: invokestatic getEmpty : ()Ljava/lang/Object;
    //   333: if_acmpne -> 387
    //   336: pop
    //   337: pop
    //   338: pop
    //   339: pop
    //   340: astore #7
    //   342: pop
    //   343: pop
    //   344: pop
    //   345: astore #4
    //   347: aload_0
    //   348: aload_1
    //   349: aload #5
    //   351: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   356: astore #5
    //   358: aload #4
    //   360: aconst_null
    //   361: aconst_null
    //   362: iconst_0
    //   363: aload #7
    //   365: aconst_null
    //   366: aconst_null
    //   367: iconst_0
    //   368: aconst_null
    //   369: aload #5
    //   371: astore #4
    //   373: aload #6
    //   375: aload #4
    //   377: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   382: aload #4
    //   384: goto -> 389
    //   387: aload #7
    //   389: checkcast kotlin/jvm/functions/Function1
    //   392: dup
    //   393: astore #5
    //   395: aload_2
    //   396: sipush #24582
    //   399: sipush #494
    //   402: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   405: goto -> 414
    //   408: aload_2
    //   409: invokeinterface skipToGroupEnd : ()V
    //   414: aload_2
    //   415: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   420: dup
    //   421: ifnull -> 438
    //   424: aload_0
    //   425: aload_1
    //   426: iload_3
    //   427: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   432: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   437: return
    //   438: pop
    //   439: return
  }
  
  private static final String DesktopTabsPanel$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final void DesktopTabsPanel$lambda$2(MutableState<String> paramMutableState, String paramString) {
    paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$0$0$1(DesktopBrowserState paramDesktopBrowserState, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      paramDesktopBrowserState.getSelectedTab();
      TextKt.Text-Nvy7gAk(((paramDesktopBrowserState.getSelectedTab() != null) ? ((paramDesktopBrowserState.getSelectedTab().getPinned() == true)) : false) ? "Unpin tab" : "Pin tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserState paramDesktopBrowserState, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    KFunction kFunction;
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(8.0F));
      Composer composer5 = paramComposer;
      Modifier modifier = (Modifier)Modifier.Companion;
      Alignment.Vertical vertical = Alignment.Companion.getTop();
      MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy(horizontal, vertical, composer5, 6);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer4;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4 = composer5, 0));
      CompositionLocalMap compositionLocalMap = composer4.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer4, modifier);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer4 = composer4).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer4.startReusableNode();
      if (composer4.getInserting()) {
        composer4.createNode(function0);
      } else {
        composer4.useNode();
      } 
      Composer composer6;
      Updater.set-impl(composer6 = composer6 = composer4, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer6, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer6, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer6, modifier, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer4;
      composer1 = composer1;
      (RowScope)RowScopeInstance.INSTANCE;
      Composer composer3 = composer1;
      boolean bool2 = composer1.changedInstance(paramDesktopBrowserController);
      Object object = composer3.rememberedValue();
      KFunction kFunction3 = (KFunction)new DesktopTabsPanelKt$DesktopTabsPanel$1$1$1$1$1$1(paramDesktopBrowserController);
      composer3.updateRememberedValue(kFunction3);
      KFunction kFunction1;
      ButtonKt.Button((Function0)(kFunction1 = (bool2 || object == Composer.Companion.getEmpty()) ? kFunction3 : (KFunction)object), null, false, null, null, null, null, null, null, (Function3)ComposableLambdaKt.rememberComposableLambda$2465fffb(-1665374123, true, (Function)paramDesktopBrowserState::DesktopTabsPanel$lambda$3$0$0$0$1, composer1, 54), composer1, 805306368, 510);
      Composer composer2 = composer1;
      boolean bool1 = composer1.changedInstance(paramDesktopBrowserController);
      object = composer2.rememberedValue();
      KFunction kFunction2 = (KFunction)new DesktopTabsPanelKt$DesktopTabsPanel$1$1$1$1$3$1(paramDesktopBrowserController);
      composer2.updateRememberedValue(kFunction2);
      ButtonKt.OutlinedButton((Function0)(kFunction = (bool1 || object == Composer.Companion.getEmpty()) ? kFunction2 : (KFunction)object), null, false, null, null, null, null, null, null, ComposableSingletons$DesktopTabsPanelKt.getLambda$816863447$AI_Browser_desktop_app(), composer1, 805306368, 510);
      composer4.endNode();
    } else {
      kFunction.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$1$0$0(MutableState<String> paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    DesktopTabsPanel$lambda$2(paramMutableState, paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$1(MutableState<String> paramMutableState, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Object object = DesktopTabsPanel$lambda$1(paramMutableState);
      Function1 function1 = paramMutableState::DesktopTabsPanel$lambda$3$0$1$0$0;
      composer.updateRememberedValue(function1);
      Composer composer;
      OutlinedTextFieldKt.OutlinedTextField((String)object, function1 = ((object = (composer = paramComposer).rememberedValue()) == Composer.Companion.getEmpty()) ? function1 : (Function1)object, SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), false, false, null, ComposableSingletons$DesktopTabsPanelKt.getLambda$-401763630$AI_Browser_desktop_app(), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, null, null, paramComposer, 1573296, 12582912, 0, 8257464);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$2$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.createGroup(DesktopTabsPanel$lambda$1(paramMutableState));
    DesktopTabsPanel$lambda$2(paramMutableState, "");
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0$2(DesktopBrowserController paramDesktopBrowserController, MutableState paramMutableState, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$item'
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
    //   31: ifeq -> 140
    //   34: aload_3
    //   35: astore_2
    //   36: aload_3
    //   37: aload_0
    //   38: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   43: istore #4
    //   45: aload_2
    //   46: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   51: astore #5
    //   53: iload #4
    //   55: ifne -> 70
    //   58: aload #5
    //   60: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   63: pop
    //   64: invokestatic getEmpty : ()Ljava/lang/Object;
    //   67: if_acmpne -> 89
    //   70: aload_0
    //   71: aload_1
    //   72: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   77: astore_0
    //   78: aload_2
    //   79: aload_0
    //   80: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   85: aload_0
    //   86: goto -> 91
    //   89: aload #5
    //   91: checkcast kotlin/jvm/functions/Function0
    //   94: dup
    //   95: astore_0
    //   96: aconst_null
    //   97: aload_1
    //   98: invokestatic DesktopTabsPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   101: checkcast java/lang/CharSequence
    //   104: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   107: ifne -> 114
    //   110: iconst_1
    //   111: goto -> 115
    //   114: iconst_0
    //   115: aconst_null
    //   116: aconst_null
    //   117: aconst_null
    //   118: aconst_null
    //   119: aconst_null
    //   120: aconst_null
    //   121: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt;
    //   124: pop
    //   125: invokestatic getLambda$746698281$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   128: aload_3
    //   129: ldc 805306368
    //   131: sipush #506
    //   134: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   137: goto -> 146
    //   140: aload_3
    //   141: invokeinterface skipToGroupEnd : ()V
    //   146: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   149: areturn
  }
  
  private static final Object DesktopTabsPanel$lambda$3$0$3(DesktopTab paramDesktopTab) {
    Intrinsics.checkNotNullParameter(paramDesktopTab, "it");
    return paramDesktopTab.getId();
  }
  
  private static final Object DesktopTabsPanel$lambda$3$0$5(DesktopRecentlyClosedTab paramDesktopRecentlyClosedTab) {
    Intrinsics.checkNotNullParameter(paramDesktopRecentlyClosedTab, "it");
    return paramDesktopRecentlyClosedTab.getId();
  }
  
  private static final Unit DesktopTabsPanel$lambda$3$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, MutableState paramMutableState, LazyListScope paramLazyListScope) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$LazyColumn'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_3
    //   7: aconst_null
    //   8: aconst_null
    //   9: ldc 260939521
    //   11: iconst_1
    //   12: aload_1
    //   13: aload_0
    //   14: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function3;
    //   19: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   22: checkcast kotlin/jvm/functions/Function3
    //   25: iconst_3
    //   26: aconst_null
    //   27: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   30: aload_3
    //   31: aconst_null
    //   32: aconst_null
    //   33: ldc 435186872
    //   35: iconst_1
    //   36: aload_2
    //   37: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   42: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   45: checkcast kotlin/jvm/functions/Function3
    //   48: iconst_3
    //   49: aconst_null
    //   50: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   53: aload_3
    //   54: aconst_null
    //   55: aconst_null
    //   56: ldc -833483207
    //   58: iconst_1
    //   59: aload_1
    //   60: aload_2
    //   61: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   66: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   69: checkcast kotlin/jvm/functions/Function3
    //   72: iconst_3
    //   73: aconst_null
    //   74: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   77: aload_3
    //   78: aconst_null
    //   79: aconst_null
    //   80: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt;
    //   83: pop
    //   84: invokestatic getLambda$-2102153286$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   87: iconst_3
    //   88: aconst_null
    //   89: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   92: aload_3
    //   93: astore_2
    //   94: aload_0
    //   95: invokevirtual getTabs : ()Ljava/util/List;
    //   98: astore #4
    //   100: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   105: astore #5
    //   107: getstatic com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$1.INSTANCE : Lcom/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$1;
    //   110: checkcast kotlin/jvm/functions/Function1
    //   113: astore #6
    //   115: aload_2
    //   116: aload #4
    //   118: invokeinterface size : ()I
    //   123: aload #5
    //   125: ifnull -> 145
    //   128: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$2
    //   131: dup
    //   132: aload #5
    //   134: aload #4
    //   136: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   139: checkcast kotlin/jvm/functions/Function1
    //   142: goto -> 146
    //   145: aconst_null
    //   146: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$3
    //   149: dup
    //   150: aload #6
    //   152: aload #4
    //   154: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   157: checkcast kotlin/jvm/functions/Function1
    //   160: ldc 802480018
    //   162: iconst_1
    //   163: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$4
    //   166: dup
    //   167: aload #4
    //   169: aload_1
    //   170: invokespecial <init> : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   173: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   176: checkcast kotlin/jvm/functions/Function4
    //   179: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   184: aload_0
    //   185: invokevirtual getRecentlyClosed : ()Ljava/util/List;
    //   188: checkcast java/util/Collection
    //   191: invokeinterface isEmpty : ()Z
    //   196: ifne -> 203
    //   199: iconst_1
    //   200: goto -> 204
    //   203: iconst_0
    //   204: ifeq -> 314
    //   207: aload_3
    //   208: aconst_null
    //   209: aconst_null
    //   210: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopTabsPanelKt;
    //   213: pop
    //   214: invokestatic getLambda$-790410020$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   217: iconst_3
    //   218: aconst_null
    //   219: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   222: aload_3
    //   223: astore_2
    //   224: aload_0
    //   225: invokevirtual getRecentlyClosed : ()Ljava/util/List;
    //   228: astore #4
    //   230: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   235: astore #5
    //   237: getstatic com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$5.INSTANCE : Lcom/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$5;
    //   240: checkcast kotlin/jvm/functions/Function1
    //   243: astore #6
    //   245: aload_2
    //   246: aload #4
    //   248: invokeinterface size : ()I
    //   253: aload #5
    //   255: ifnull -> 275
    //   258: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$6
    //   261: dup
    //   262: aload #5
    //   264: aload #4
    //   266: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   269: checkcast kotlin/jvm/functions/Function1
    //   272: goto -> 276
    //   275: aconst_null
    //   276: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$7
    //   279: dup
    //   280: aload #6
    //   282: aload #4
    //   284: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   287: checkcast kotlin/jvm/functions/Function1
    //   290: ldc 802480018
    //   292: iconst_1
    //   293: new com/aibrowser/desktop/DesktopTabsPanelKt$DesktopTabsPanel$lambda$3$0$$inlined$items$default$8
    //   296: dup
    //   297: aload #4
    //   299: aload_1
    //   300: invokespecial <init> : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   303: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   306: checkcast kotlin/jvm/functions/Function4
    //   309: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   314: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   317: areturn
  }
  
  private static final Unit DesktopTabsPanel$lambda$4(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopTabsPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopTabsPanelKt$DesktopTabsPanel$1$1$5$1$1$1 implements Function0<Unit> {
    DesktopTabsPanelKt$DesktopTabsPanel$1$1$5$1$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopTab param1DesktopTab) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopTabsPanelKt$DesktopTabsPanel$1$1$7$1$1$1 implements Function0<Unit> {
    DesktopTabsPanelKt$DesktopTabsPanel$1$1$7$1$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopRecentlyClosedTab param1DesktopRecentlyClosedTab) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopTabsPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */