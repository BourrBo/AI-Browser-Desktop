package com.aibrowser.desktop;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000&\n\000\n\002\020\002\n\000\n\002\020\b\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\032C\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\0052\022\020\006\032\016\022\004\022\0020\003\022\004\022\0020\0010\007H\001b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\b¨\006\r²\006\026\020\016\032\016\022\004\022\0020\003\022\004\022\0020\0010\007X\002"}, d2 = {"DesktopEditionPanelResizeHandle", "", "widthDp", "", "rightAttached", "", "onResizeBy", "Lkotlin/Function1;", "(IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AI Browser:desktop-app", "resize"})
public final class DesktopEditionPanelResizeHandleKt {
  public static final void DesktopEditionPanelResizeHandle(int paramInt1, boolean paramBoolean, Function1<? super Integer, Unit> paramFunction1, Composer paramComposer, int paramInt2) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 'onResizeBy'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_3
    //   7: ldc -541192455
    //   9: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   14: astore_3
    //   15: iload #4
    //   17: istore #5
    //   19: iload #4
    //   21: bipush #6
    //   23: iand
    //   24: ifne -> 47
    //   27: iload #5
    //   29: aload_3
    //   30: iload_0
    //   31: invokeinterface changed : (I)Z
    //   36: ifeq -> 43
    //   39: iconst_4
    //   40: goto -> 44
    //   43: iconst_2
    //   44: ior
    //   45: istore #5
    //   47: iload #4
    //   49: bipush #48
    //   51: iand
    //   52: ifne -> 77
    //   55: iload #5
    //   57: aload_3
    //   58: iload_1
    //   59: invokeinterface changed : (Z)Z
    //   64: ifeq -> 72
    //   67: bipush #32
    //   69: goto -> 74
    //   72: bipush #16
    //   74: ior
    //   75: istore #5
    //   77: iload #4
    //   79: sipush #384
    //   82: iand
    //   83: ifne -> 110
    //   86: iload #5
    //   88: aload_3
    //   89: aload_2
    //   90: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   95: ifeq -> 104
    //   98: sipush #256
    //   101: goto -> 107
    //   104: sipush #128
    //   107: ior
    //   108: istore #5
    //   110: aload_3
    //   111: iload #5
    //   113: sipush #147
    //   116: iand
    //   117: sipush #146
    //   120: if_icmpeq -> 127
    //   123: iconst_1
    //   124: goto -> 128
    //   127: iconst_0
    //   128: iload #5
    //   130: iconst_1
    //   131: iand
    //   132: invokeinterface shouldExecute : (ZI)Z
    //   137: ifeq -> 615
    //   140: aload_2
    //   141: aload_3
    //   142: bipush #14
    //   144: iload #5
    //   146: bipush #6
    //   148: ishr
    //   149: iand
    //   150: invokestatic rememberUpdatedState : (Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;
    //   153: astore #6
    //   155: invokestatic getLocalDensity : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   158: checkcast androidx/compose/runtime/CompositionLocal
    //   161: astore #8
    //   163: aload_3
    //   164: dup
    //   165: astore #9
    //   167: aload #8
    //   169: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   174: dup
    //   175: astore #7
    //   177: checkcast androidx/compose/ui/unit/Density
    //   180: invokeinterface getDensity : ()F
    //   185: fstore #7
    //   187: aload_3
    //   188: dup
    //   189: astore #9
    //   191: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   196: dup
    //   197: astore #11
    //   199: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   202: pop
    //   203: invokestatic getEmpty : ()Ljava/lang/Object;
    //   206: if_acmpne -> 232
    //   209: new androidx/compose/ui/focus/FocusRequester
    //   212: dup
    //   213: invokespecial <init> : ()V
    //   216: astore #8
    //   218: aload #9
    //   220: aload #8
    //   222: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   227: aload #8
    //   229: goto -> 234
    //   232: aload #11
    //   234: checkcast androidx/compose/ui/focus/FocusRequester
    //   237: dup
    //   238: astore #9
    //   240: astore #8
    //   242: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   245: checkcast androidx/compose/ui/Modifier
    //   248: ldc 6.0
    //   250: invokestatic constructor-impl : (F)F
    //   253: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   256: fconst_0
    //   257: iconst_1
    //   258: invokestatic fillMaxHeight$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   261: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   264: pop
    //   265: aload_3
    //   266: bipush #6
    //   268: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   271: invokevirtual getOutline-0d7_KjU : ()J
    //   274: aconst_null
    //   275: iconst_2
    //   276: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   279: iconst_0
    //   280: aload_3
    //   281: astore #9
    //   283: iload #5
    //   285: bipush #14
    //   287: iand
    //   288: iconst_4
    //   289: if_icmpne -> 296
    //   292: iconst_1
    //   293: goto -> 297
    //   296: iconst_0
    //   297: aload_3
    //   298: aload #6
    //   300: invokeinterface changed : (Ljava/lang/Object;)Z
    //   305: ior
    //   306: istore #10
    //   308: aload #9
    //   310: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   315: astore #11
    //   317: iload #10
    //   319: ifne -> 334
    //   322: aload #11
    //   324: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   327: pop
    //   328: invokestatic getEmpty : ()Ljava/lang/Object;
    //   331: if_acmpne -> 368
    //   334: pop
    //   335: astore #10
    //   337: iload_0
    //   338: aload #6
    //   340: <illegal opcode> invoke : (ILandroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function1;
    //   345: astore #11
    //   347: aload #10
    //   349: iconst_0
    //   350: aload #11
    //   352: astore #10
    //   354: aload #9
    //   356: aload #10
    //   358: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   363: aload #10
    //   365: goto -> 370
    //   368: aload #11
    //   370: checkcast kotlin/jvm/functions/Function1
    //   373: dup
    //   374: astore #9
    //   376: iconst_1
    //   377: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   380: fload #7
    //   382: invokestatic valueOf : (F)Ljava/lang/Float;
    //   385: iload_1
    //   386: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   389: aload_3
    //   390: astore #9
    //   392: aload_3
    //   393: fload #7
    //   395: invokeinterface changed : (F)Z
    //   400: iload #5
    //   402: bipush #112
    //   404: iand
    //   405: bipush #32
    //   407: if_icmpne -> 414
    //   410: iconst_1
    //   411: goto -> 415
    //   414: iconst_0
    //   415: ior
    //   416: aload_3
    //   417: aload #6
    //   419: invokeinterface changed : (Ljava/lang/Object;)Z
    //   424: ior
    //   425: istore #10
    //   427: aload #9
    //   429: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   434: astore #11
    //   436: iload #10
    //   438: ifne -> 453
    //   441: aload #11
    //   443: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   446: pop
    //   447: invokestatic getEmpty : ()Ljava/lang/Object;
    //   450: if_acmpne -> 502
    //   453: astore #11
    //   455: astore #5
    //   457: astore #10
    //   459: new com/aibrowser/desktop/DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1
    //   462: dup
    //   463: aload #8
    //   465: fload #7
    //   467: iload_1
    //   468: aload #6
    //   470: invokespecial <init> : (Landroidx/compose/ui/focus/FocusRequester;FZLandroidx/compose/runtime/State;)V
    //   473: checkcast androidx/compose/ui/input/pointer/PointerInputEventHandler
    //   476: astore #7
    //   478: aload #10
    //   480: aload #5
    //   482: aload #11
    //   484: aload #7
    //   486: astore #10
    //   488: aload #9
    //   490: aload #10
    //   492: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   497: aload #10
    //   499: goto -> 504
    //   502: aload #11
    //   504: checkcast androidx/compose/ui/input/pointer/PointerInputEventHandler
    //   507: dup
    //   508: astore #9
    //   510: invokestatic pointerInput : (Landroidx/compose/ui/Modifier;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/Modifier;
    //   513: aload_3
    //   514: astore #9
    //   516: aload_3
    //   517: aload #6
    //   519: invokeinterface changed : (Ljava/lang/Object;)Z
    //   524: istore #10
    //   526: aload #9
    //   528: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   533: astore #11
    //   535: iload #10
    //   537: ifne -> 552
    //   540: aload #11
    //   542: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   545: pop
    //   546: invokestatic getEmpty : ()Ljava/lang/Object;
    //   549: if_acmpne -> 585
    //   552: astore #10
    //   554: new com/aibrowser/desktop/DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$3$1
    //   557: dup
    //   558: aload #6
    //   560: invokespecial <init> : (Landroidx/compose/runtime/State;)V
    //   563: checkcast kotlin/jvm/functions/Function1
    //   566: aload #10
    //   568: swap
    //   569: astore #10
    //   571: aload #9
    //   573: aload #10
    //   575: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   580: aload #10
    //   582: goto -> 587
    //   585: aload #11
    //   587: checkcast kotlin/jvm/functions/Function1
    //   590: dup
    //   591: astore #9
    //   593: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   596: aload #8
    //   598: invokestatic focusRequester : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/FocusRequester;)Landroidx/compose/ui/Modifier;
    //   601: iconst_0
    //   602: aconst_null
    //   603: iconst_3
    //   604: invokestatic focusable$default$e8a19e8 : (Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;I)Landroidx/compose/ui/Modifier;
    //   607: aload_3
    //   608: iconst_0
    //   609: invokestatic Box : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   612: goto -> 621
    //   615: aload_3
    //   616: invokeinterface skipToGroupEnd : ()V
    //   621: aload_3
    //   622: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   627: dup
    //   628: ifnull -> 647
    //   631: iload_0
    //   632: iload_1
    //   633: aload_2
    //   634: iload #4
    //   636: <illegal opcode> invoke : (IZLkotlin/jvm/functions/Function1;I)Lkotlin/jvm/functions/Function2;
    //   641: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   646: return
    //   647: pop
    //   648: return
  }
  
  private static final Function1<Integer, Unit> DesktopEditionPanelResizeHandle$lambda$0(State<? extends Function1<? super Integer, Unit>> paramState) {
    return (Function1<Integer, Unit>)(paramState = paramState).getValue();
  }
  
  private static final boolean DesktopEditionPanelResizeHandle$lambda$2$0$0(State<? extends Function1<? super Integer, Unit>> paramState) {
    DesktopEditionPanelResizeHandle$lambda$0(paramState).invoke(Integer.valueOf(20));
    return true;
  }
  
  private static final boolean DesktopEditionPanelResizeHandle$lambda$2$0$1(State<? extends Function1<? super Integer, Unit>> paramState) {
    DesktopEditionPanelResizeHandle$lambda$0(paramState).invoke(Integer.valueOf(-20));
    return true;
  }
  
  private static final Unit DesktopEditionPanelResizeHandle$lambda$2$0(int paramInt, State paramState, SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setContentDescription(paramSemanticsPropertyReceiver, "Resize side panel");
    SemanticsPropertiesKt.setStateDescription(paramSemanticsPropertyReceiver, "Panel width " + paramInt + " logical pixels");
    CustomAccessibilityAction[] arrayOfCustomAccessibilityAction;
    (arrayOfCustomAccessibilityAction = new CustomAccessibilityAction[2])[0] = new CustomAccessibilityAction("Widen panel", paramState::DesktopEditionPanelResizeHandle$lambda$2$0$0);
    arrayOfCustomAccessibilityAction[1] = new CustomAccessibilityAction("Narrow panel", paramState::DesktopEditionPanelResizeHandle$lambda$2$0$1);
    SemanticsPropertiesKt.setCustomActions(paramSemanticsPropertyReceiver, CollectionsKt.listOf((Object[])arrayOfCustomAccessibilityAction));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionPanelResizeHandle$lambda$5(int paramInt1, boolean paramBoolean, Function1<? super Integer, Unit> paramFunction1, int paramInt2, Composer paramComposer, int paramInt3) {
    DesktopEditionPanelResizeHandle(paramInt1, paramBoolean, paramFunction1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1 implements PointerInputEventHandler {
    DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1(FocusRequester param1FocusRequester, float param1Float, boolean param1Boolean, State<? extends Function1<? super Integer, Unit>> param1State) {}
    
    public final Object invoke$40295a0c(PointerInputScope param1PointerInputScope, Continuation<? super Unit> param1Continuation) {
      // Byte code:
      //   0: new kotlin/jvm/internal/Ref$FloatRef
      //   3: dup
      //   4: invokespecial <init> : ()V
      //   7: astore_3
      //   8: aload_1
      //   9: aload_3
      //   10: aload_0
      //   11: getfield $focus : Landroidx/compose/ui/focus/FocusRequester;
      //   14: <illegal opcode> invoke : (Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/ui/focus/FocusRequester;)Lkotlin/jvm/functions/Function1;
      //   19: aconst_null
      //   20: aconst_null
      //   21: aload_3
      //   22: aload_0
      //   23: getfield $density : F
      //   26: aload_0
      //   27: getfield $rightAttached : Z
      //   30: aload_0
      //   31: getfield $resize$delegate : Landroidx/compose/runtime/State;
      //   34: <illegal opcode> invoke : (Lkotlin/jvm/internal/Ref$FloatRef;FZLandroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function2;
      //   39: aload_2
      //   40: bipush #6
      //   42: invokestatic detectHorizontalDragGestures$default$43f81612 : (Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;
      //   45: dup
      //   46: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   49: if_acmpne -> 53
      //   52: areturn
      //   53: pop
      //   54: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   57: areturn
    }
    
    private static final Unit invoke$lambda$0(Ref.FloatRef param1FloatRef, FocusRequester param1FocusRequester, Offset param1Offset) {
      param1FloatRef.element = 0.0F;
      FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(param1FocusRequester, 0, 1);
      return Unit.INSTANCE;
    }
    
    private static final Unit invoke$lambda$1(Ref.FloatRef param1FloatRef, float param1Float1, boolean param1Boolean, State<? extends Function1<? super Integer, Unit>> param1State, PointerInputChange param1PointerInputChange, float param1Float2) {
      Intrinsics.checkNotNullParameter(param1PointerInputChange, "change");
      param1PointerInputChange.consume();
      param1FloatRef.element += param1Float2 / param1Float1 * (param1Boolean ? -1 : true);
      int i;
      if ((i = (int)param1FloatRef.element) != 0) {
        DesktopEditionPanelResizeHandleKt.DesktopEditionPanelResizeHandle$lambda$0(param1State).invoke(Integer.valueOf(i));
        param1FloatRef.element -= i;
      } 
      return Unit.INSTANCE;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$3$1 implements Function1<KeyEvent, Boolean> {
    DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$3$1(State<? extends Function1<? super Integer, Unit>> param1State) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionPanelResizeHandleKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */