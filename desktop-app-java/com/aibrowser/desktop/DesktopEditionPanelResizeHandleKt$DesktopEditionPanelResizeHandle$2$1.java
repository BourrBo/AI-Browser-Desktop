package com.aibrowser.desktop;

import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
final class DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1 implements PointerInputEventHandler {
  DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1(FocusRequester paramFocusRequester, float paramFloat, boolean paramBoolean, State<? extends Function1<? super Integer, Unit>> paramState) {}
  
  public final Object invoke$40295a0c(PointerInputScope paramPointerInputScope, Continuation<? super Unit> paramContinuation) {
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
  
  private static final Unit invoke$lambda$0(Ref.FloatRef paramFloatRef, FocusRequester paramFocusRequester, Offset paramOffset) {
    paramFloatRef.element = 0.0F;
    FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(paramFocusRequester, 0, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit invoke$lambda$1(Ref.FloatRef paramFloatRef, float paramFloat1, boolean paramBoolean, State paramState, PointerInputChange paramPointerInputChange, float paramFloat2) {
    Intrinsics.checkNotNullParameter(paramPointerInputChange, "change");
    paramPointerInputChange.consume();
    paramFloatRef.element += paramFloat2 / paramFloat1 * (paramBoolean ? -1 : true);
    int i;
    if ((i = (int)paramFloatRef.element) != 0) {
      DesktopEditionPanelResizeHandleKt.access$DesktopEditionPanelResizeHandle$lambda$0(paramState).invoke(Integer.valueOf(i));
      paramFloatRef.element -= i;
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionPanelResizeHandleKt$DesktopEditionPanelResizeHandle$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */