package com.aibrowser.desktop;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopCredentialSummary;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000&\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\016\n\000\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006¨\006\013²\006\n\020\f\032\0020\rX\002²\006\n\020\016\032\0020\rX\002"}, d2 = {"DesktopPasswordPanel", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AI Browser:desktop-app", "username", "", "password"})
public final class DesktopPasswordPanelKt {
  public static final void DesktopPasswordPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc 1627555238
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
    //   139: ifeq -> 466
    //   142: aload_2
    //   143: dup
    //   144: astore #6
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
    //   172: astore #5
    //   174: aload #6
    //   176: aload #5
    //   178: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   183: aload #5
    //   185: goto -> 190
    //   188: aload #5
    //   190: checkcast androidx/compose/runtime/MutableState
    //   193: dup
    //   194: astore #6
    //   196: astore #5
    //   198: aload_2
    //   199: dup
    //   200: astore #7
    //   202: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   207: dup
    //   208: astore #8
    //   210: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   213: pop
    //   214: invokestatic getEmpty : ()Ljava/lang/Object;
    //   217: if_acmpne -> 244
    //   220: ldc ''
    //   222: aconst_null
    //   223: iconst_2
    //   224: aconst_null
    //   225: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   228: astore #6
    //   230: aload #7
    //   232: aload #6
    //   234: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   239: aload #6
    //   241: goto -> 246
    //   244: aload #8
    //   246: checkcast androidx/compose/runtime/MutableState
    //   249: dup
    //   250: astore #6
    //   252: astore #6
    //   254: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   257: checkcast androidx/compose/ui/Modifier
    //   260: fconst_0
    //   261: iconst_1
    //   262: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   265: ldc 14.0
    //   267: invokestatic constructor-impl : (F)F
    //   270: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   273: aconst_null
    //   274: aconst_null
    //   275: iconst_0
    //   276: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   279: pop
    //   280: ldc 10.0
    //   282: invokestatic constructor-impl : (F)F
    //   285: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   288: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   291: aconst_null
    //   292: aconst_null
    //   293: iconst_0
    //   294: aconst_null
    //   295: aload_2
    //   296: astore #7
    //   298: iload #4
    //   300: bipush #112
    //   302: iand
    //   303: bipush #32
    //   305: if_icmpeq -> 326
    //   308: iload #4
    //   310: bipush #64
    //   312: iand
    //   313: ifeq -> 330
    //   316: aload_2
    //   317: aload_1
    //   318: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   323: ifeq -> 330
    //   326: iconst_1
    //   327: goto -> 331
    //   330: iconst_0
    //   331: iload #4
    //   333: bipush #14
    //   335: iand
    //   336: iconst_4
    //   337: if_icmpeq -> 358
    //   340: iload #4
    //   342: bipush #8
    //   344: iand
    //   345: ifeq -> 362
    //   348: aload_2
    //   349: aload_0
    //   350: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   355: ifeq -> 362
    //   358: iconst_1
    //   359: goto -> 363
    //   362: iconst_0
    //   363: ior
    //   364: istore #4
    //   366: aload #7
    //   368: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   373: astore #8
    //   375: iload #4
    //   377: ifne -> 392
    //   380: aload #8
    //   382: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   385: pop
    //   386: invokestatic getEmpty : ()Ljava/lang/Object;
    //   389: if_acmpne -> 445
    //   392: pop
    //   393: pop
    //   394: pop
    //   395: pop
    //   396: astore #8
    //   398: pop
    //   399: pop
    //   400: pop
    //   401: astore #4
    //   403: aload_0
    //   404: aload #5
    //   406: aload #6
    //   408: aload_1
    //   409: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   414: astore #5
    //   416: aload #4
    //   418: aconst_null
    //   419: aconst_null
    //   420: iconst_0
    //   421: aload #8
    //   423: aconst_null
    //   424: aconst_null
    //   425: iconst_0
    //   426: aconst_null
    //   427: aload #5
    //   429: astore #4
    //   431: aload #7
    //   433: aload #4
    //   435: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   440: aload #4
    //   442: goto -> 447
    //   445: aload #8
    //   447: checkcast kotlin/jvm/functions/Function1
    //   450: dup
    //   451: astore #6
    //   453: aload_2
    //   454: sipush #24582
    //   457: sipush #494
    //   460: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   463: goto -> 472
    //   466: aload_2
    //   467: invokeinterface skipToGroupEnd : ()V
    //   472: aload_2
    //   473: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   478: dup
    //   479: ifnull -> 496
    //   482: aload_0
    //   483: aload_1
    //   484: iload_3
    //   485: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   490: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   495: return
    //   496: pop
    //   497: return
  }
  
  private static final String DesktopPasswordPanel$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final String DesktopPasswordPanel$lambda$4(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final void DesktopPasswordPanel$lambda$5(MutableState<String> paramMutableState, String paramString) {
    paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$0$0$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$0(MutableState<String> paramMutableState, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Object object = DesktopPasswordPanel$lambda$1(paramMutableState);
      Function1 function1 = paramMutableState::DesktopPasswordPanel$lambda$6$0$0$0$0;
      composer.updateRememberedValue(function1);
      Composer composer;
      OutlinedTextFieldKt.OutlinedTextField((String)object, function1 = ((object = (composer = paramComposer).rememberedValue()) == Composer.Companion.getEmpty()) ? function1 : (Function1)object, SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), false, false, null, ComposableSingletons$DesktopPasswordPanelKt.getLambda$-912404788$AI_Browser_desktop_app(), null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, null, null, paramComposer, 1573296, 0, 0, 8388536);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$1$0$0(MutableState<String> paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    DesktopPasswordPanel$lambda$5(paramMutableState, paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$1(MutableState<String> paramMutableState, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Object object = DesktopPasswordPanel$lambda$4(paramMutableState);
      Function1 function1 = paramMutableState::DesktopPasswordPanel$lambda$6$0$1$0$0;
      composer.updateRememberedValue(function1);
      Composer composer;
      OutlinedTextFieldKt.OutlinedTextField((String)object, function1 = ((object = (composer = paramComposer).rememberedValue()) == Composer.Companion.getEmpty()) ? function1 : (Function1)object, SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), false, false, null, ComposableSingletons$DesktopPasswordPanelKt.getLambda$1296719693$AI_Browser_desktop_app(), null, null, null, null, null, null, false, (VisualTransformation)new PasswordVisualTransformation(false, 1), null, null, false, 0, 0, null, null, null, paramComposer, 1573296, 0, 0, 8372152);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$2$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState1, MutableState<String> paramMutableState2) {
    paramDesktopBrowserController.savePassword(DesktopPasswordPanel$lambda$1(paramMutableState1), DesktopPasswordPanel$lambda$4(paramMutableState2));
    DesktopPasswordPanel$lambda$5(paramMutableState2, "");
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0$2(DesktopBrowserController paramDesktopBrowserController, MutableState paramMutableState1, MutableState paramMutableState2, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$item'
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
    //   32: ifeq -> 176
    //   35: aload #4
    //   37: astore_3
    //   38: aload #4
    //   40: aload_0
    //   41: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   46: istore #5
    //   48: aload_3
    //   49: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   54: astore #6
    //   56: iload #5
    //   58: ifne -> 73
    //   61: aload #6
    //   63: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   66: pop
    //   67: invokestatic getEmpty : ()Ljava/lang/Object;
    //   70: if_acmpne -> 93
    //   73: aload_0
    //   74: aload_1
    //   75: aload_2
    //   76: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   81: astore_0
    //   82: aload_3
    //   83: aload_0
    //   84: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   89: aload_0
    //   90: goto -> 95
    //   93: aload #6
    //   95: checkcast kotlin/jvm/functions/Function0
    //   98: dup
    //   99: astore_0
    //   100: aconst_null
    //   101: aload_1
    //   102: invokestatic DesktopPasswordPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   105: checkcast java/lang/CharSequence
    //   108: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   111: ifne -> 118
    //   114: iconst_1
    //   115: goto -> 119
    //   118: iconst_0
    //   119: ifeq -> 149
    //   122: aload_2
    //   123: invokestatic DesktopPasswordPanel$lambda$4 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   126: checkcast java/lang/CharSequence
    //   129: invokeinterface length : ()I
    //   134: ifle -> 141
    //   137: iconst_1
    //   138: goto -> 142
    //   141: iconst_0
    //   142: ifeq -> 149
    //   145: iconst_1
    //   146: goto -> 150
    //   149: iconst_0
    //   150: aconst_null
    //   151: aconst_null
    //   152: aconst_null
    //   153: aconst_null
    //   154: aconst_null
    //   155: aconst_null
    //   156: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt;
    //   159: pop
    //   160: invokestatic getLambda$-1674757212$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   163: aload #4
    //   165: ldc 805306368
    //   167: sipush #506
    //   170: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   173: goto -> 183
    //   176: aload #4
    //   178: invokeinterface skipToGroupEnd : ()V
    //   183: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   186: areturn
  }
  
  private static final Object DesktopPasswordPanel$lambda$6$0$3(DesktopCredentialSummary paramDesktopCredentialSummary) {
    Intrinsics.checkNotNullParameter(paramDesktopCredentialSummary, "it");
    return paramDesktopCredentialSummary.getId();
  }
  
  private static final Unit DesktopPasswordPanel$lambda$6$0(DesktopBrowserState paramDesktopBrowserState, MutableState paramMutableState1, MutableState paramMutableState2, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    // Byte code:
    //   0: aload #4
    //   2: ldc '$this$LazyColumn'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: aload #4
    //   9: aconst_null
    //   10: aconst_null
    //   11: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt;
    //   14: pop
    //   15: invokestatic getLambda$-555598853$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   18: iconst_3
    //   19: aconst_null
    //   20: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   23: aload #4
    //   25: aconst_null
    //   26: aconst_null
    //   27: ldc 823354034
    //   29: iconst_1
    //   30: aload_1
    //   31: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   36: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   39: checkcast kotlin/jvm/functions/Function3
    //   42: iconst_3
    //   43: aconst_null
    //   44: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   47: aload #4
    //   49: aconst_null
    //   50: aconst_null
    //   51: ldc -1262488781
    //   53: iconst_1
    //   54: aload_2
    //   55: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   60: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   63: checkcast kotlin/jvm/functions/Function3
    //   66: iconst_3
    //   67: aconst_null
    //   68: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   71: aload #4
    //   73: aconst_null
    //   74: aconst_null
    //   75: ldc 946635700
    //   77: iconst_1
    //   78: aload_3
    //   79: aload_1
    //   80: aload_2
    //   81: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function3;
    //   86: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   89: checkcast kotlin/jvm/functions/Function3
    //   92: iconst_3
    //   93: aconst_null
    //   94: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   97: aload_0
    //   98: invokevirtual getPasswords : ()Ljava/util/List;
    //   101: checkcast java/util/Collection
    //   104: invokeinterface isEmpty : ()Z
    //   109: ifne -> 116
    //   112: iconst_1
    //   113: goto -> 117
    //   116: iconst_0
    //   117: ifeq -> 136
    //   120: aload #4
    //   122: aconst_null
    //   123: aconst_null
    //   124: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPasswordPanelKt;
    //   127: pop
    //   128: invokestatic getLambda$-1866080554$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   131: iconst_3
    //   132: aconst_null
    //   133: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   136: aload #4
    //   138: astore_1
    //   139: aload_0
    //   140: invokevirtual getPasswords : ()Ljava/util/List;
    //   143: astore_0
    //   144: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   149: astore_2
    //   150: getstatic com/aibrowser/desktop/DesktopPasswordPanelKt$DesktopPasswordPanel$lambda$6$0$$inlined$items$default$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPasswordPanelKt$DesktopPasswordPanel$lambda$6$0$$inlined$items$default$1;
    //   153: checkcast kotlin/jvm/functions/Function1
    //   156: astore #4
    //   158: aload_1
    //   159: aload_0
    //   160: invokeinterface size : ()I
    //   165: aload_2
    //   166: ifnull -> 184
    //   169: new com/aibrowser/desktop/DesktopPasswordPanelKt$DesktopPasswordPanel$lambda$6$0$$inlined$items$default$2
    //   172: dup
    //   173: aload_2
    //   174: aload_0
    //   175: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   178: checkcast kotlin/jvm/functions/Function1
    //   181: goto -> 185
    //   184: aconst_null
    //   185: new com/aibrowser/desktop/DesktopPasswordPanelKt$DesktopPasswordPanel$lambda$6$0$$inlined$items$default$3
    //   188: dup
    //   189: aload #4
    //   191: aload_0
    //   192: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   195: checkcast kotlin/jvm/functions/Function1
    //   198: ldc 802480018
    //   200: iconst_1
    //   201: new com/aibrowser/desktop/DesktopPasswordPanelKt$DesktopPasswordPanel$lambda$6$0$$inlined$items$default$4
    //   204: dup
    //   205: aload_0
    //   206: aload_3
    //   207: invokespecial <init> : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   210: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   213: checkcast kotlin/jvm/functions/Function4
    //   216: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   221: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   224: areturn
  }
  
  private static final Unit DesktopPasswordPanel$lambda$7(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopPasswordPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$1$1 implements Function0<Unit> {
    DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopCredentialSummary param1DesktopCredentialSummary) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$2$1 implements Function0<Unit> {
    DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$2$1(DesktopBrowserController param1DesktopBrowserController, DesktopCredentialSummary param1DesktopCredentialSummary) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$3$1 implements Function0<Unit> {
    DesktopPasswordPanelKt$DesktopPasswordPanel$1$1$5$1$1$3$1(DesktopBrowserController param1DesktopBrowserController, DesktopCredentialSummary param1DesktopCredentialSummary) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPasswordPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */