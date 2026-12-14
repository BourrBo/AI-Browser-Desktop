package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000,\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\013\n\002\b\005\n\002\020\016\032/\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\001b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\006\0327\020\013\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\f\032\0020\rH\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\016\032/\020\017\032\0020\0012\006\020\004\032\0020\0052\006\020\f\032\0020\rH\003b\002\b\007b\f\b\b\022\b\b\t\022\004\b\b(\n¢\006\002\020\020¨\006\021²\006\n\020\022\032\0020\023X\002"}, d2 = {"DesktopEditionHomeScreen", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EditionHomeSearch", "compact", "", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZLandroidx/compose/runtime/Composer;I)V", "EditionQuickSites", "(Lcom/aibrowser/desktop/DesktopBrowserController;ZLandroidx/compose/runtime/Composer;I)V", "AI Browser:desktop-app", "query", ""})
public final class DesktopEditionHomeScreenKt {
  public static final void DesktopEditionHomeScreen(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc -2034360858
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
    //   139: ifeq -> 297
    //   142: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   145: checkcast androidx/compose/runtime/CompositionLocal
    //   148: astore #5
    //   150: aload_2
    //   151: dup
    //   152: astore #4
    //   154: aload #5
    //   156: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   161: dup
    //   162: astore #4
    //   164: checkcast com/aibrowser/core/branding/BrowserEdition
    //   167: dup
    //   168: astore #4
    //   170: getstatic com/aibrowser/core/branding/BrowserEdition.CLARITY : Lcom/aibrowser/core/branding/BrowserEdition;
    //   173: if_acmpne -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: istore #5
    //   183: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   186: checkcast androidx/compose/ui/Modifier
    //   189: fconst_0
    //   190: iconst_1
    //   191: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   194: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   197: pop
    //   198: aload_2
    //   199: bipush #6
    //   201: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   204: invokevirtual getBackground-0d7_KjU : ()J
    //   207: aconst_null
    //   208: iconst_2
    //   209: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   212: iconst_0
    //   213: aload_2
    //   214: iconst_0
    //   215: iconst_1
    //   216: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   219: iconst_0
    //   220: aconst_null
    //   221: iconst_0
    //   222: bipush #14
    //   224: invokestatic verticalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   227: ldc 28.0
    //   229: invokestatic constructor-impl : (F)F
    //   232: ldc 28.0
    //   234: invokestatic constructor-impl : (F)F
    //   237: invokestatic padding-VpY3zN4 : (Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;
    //   240: iload #5
    //   242: ifeq -> 255
    //   245: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   248: pop
    //   249: invokestatic getTopCenter : ()Landroidx/compose/ui/Alignment;
    //   252: goto -> 262
    //   255: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   258: pop
    //   259: invokestatic getTopStart : ()Landroidx/compose/ui/Alignment;
    //   262: iconst_0
    //   263: ldc 1725442364
    //   265: iconst_1
    //   266: iload #5
    //   268: aload #4
    //   270: aload_0
    //   271: aload_1
    //   272: <illegal opcode> invoke : (ZLcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   277: aload_2
    //   278: bipush #54
    //   280: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   283: checkcast kotlin/jvm/functions/Function3
    //   286: aload_2
    //   287: sipush #3072
    //   290: iconst_4
    //   291: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   294: goto -> 303
    //   297: aload_2
    //   298: invokeinterface skipToGroupEnd : ()V
    //   303: aload_2
    //   304: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   309: dup
    //   310: ifnull -> 327
    //   313: aload_0
    //   314: aload_1
    //   315: iload_3
    //   316: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   321: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   326: return
    //   327: pop
    //   328: return
  }
  
  private static final void EditionHomeSearch(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -985442970
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #5
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 59
    //   21: iload #5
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
    //   57: istore #5
    //   59: iload #4
    //   61: bipush #48
    //   63: iand
    //   64: ifne -> 107
    //   67: iload #5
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
    //   105: istore #5
    //   107: iload #4
    //   109: sipush #384
    //   112: iand
    //   113: ifne -> 140
    //   116: iload #5
    //   118: aload_3
    //   119: iload_2
    //   120: invokeinterface changed : (Z)Z
    //   125: ifeq -> 134
    //   128: sipush #256
    //   131: goto -> 137
    //   134: sipush #128
    //   137: ior
    //   138: istore #5
    //   140: aload_3
    //   141: iload #5
    //   143: sipush #147
    //   146: iand
    //   147: sipush #146
    //   150: if_icmpeq -> 157
    //   153: iconst_1
    //   154: goto -> 158
    //   157: iconst_0
    //   158: iload #5
    //   160: iconst_1
    //   161: iand
    //   162: invokeinterface shouldExecute : (ZI)Z
    //   167: ifeq -> 424
    //   170: aload_0
    //   171: invokevirtual getSelectedTabId : ()Ljava/lang/String;
    //   174: astore #7
    //   176: aload_3
    //   177: astore #8
    //   179: aload_3
    //   180: aload #7
    //   182: invokeinterface changed : (Ljava/lang/Object;)Z
    //   187: istore #7
    //   189: aload #8
    //   191: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   196: astore #9
    //   198: iload #7
    //   200: ifne -> 215
    //   203: aload #9
    //   205: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   208: pop
    //   209: invokestatic getEmpty : ()Ljava/lang/Object;
    //   212: if_acmpne -> 239
    //   215: ldc ''
    //   217: aconst_null
    //   218: iconst_2
    //   219: aconst_null
    //   220: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   223: astore #6
    //   225: aload #8
    //   227: aload #6
    //   229: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   234: aload #6
    //   236: goto -> 241
    //   239: aload #9
    //   241: checkcast androidx/compose/runtime/MutableState
    //   244: dup
    //   245: astore #7
    //   247: astore #6
    //   249: aload_3
    //   250: astore #8
    //   252: aload_3
    //   253: aload #6
    //   255: invokeinterface changed : (Ljava/lang/Object;)Z
    //   260: iload #5
    //   262: bipush #112
    //   264: iand
    //   265: bipush #32
    //   267: if_icmpeq -> 288
    //   270: iload #5
    //   272: bipush #64
    //   274: iand
    //   275: ifeq -> 292
    //   278: aload_3
    //   279: aload_1
    //   280: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   285: ifeq -> 292
    //   288: iconst_1
    //   289: goto -> 293
    //   292: iconst_0
    //   293: ior
    //   294: istore #7
    //   296: aload #8
    //   298: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   303: astore #9
    //   305: iload #7
    //   307: ifne -> 322
    //   310: aload #9
    //   312: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   315: pop
    //   316: invokestatic getEmpty : ()Ljava/lang/Object;
    //   319: if_acmpne -> 346
    //   322: aload_1
    //   323: aload #6
    //   325: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   330: astore #5
    //   332: aload #8
    //   334: aload #5
    //   336: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   341: aload #5
    //   343: goto -> 348
    //   346: aload #9
    //   348: checkcast kotlin/jvm/functions/Function0
    //   351: dup
    //   352: astore #7
    //   354: astore #7
    //   356: aconst_null
    //   357: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   360: pop
    //   361: aload_3
    //   362: bipush #6
    //   364: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   367: invokevirtual getLarge : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   370: checkcast androidx/compose/ui/graphics/Shape
    //   373: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   376: pop
    //   377: aload_3
    //   378: bipush #6
    //   380: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   383: invokevirtual getSurfaceContainerLow-0d7_KjU : ()J
    //   386: lconst_0
    //   387: fconst_0
    //   388: fconst_0
    //   389: aconst_null
    //   390: ldc 123679147
    //   392: iconst_1
    //   393: aload #7
    //   395: aload #6
    //   397: aload_0
    //   398: iload_2
    //   399: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/model/DesktopBrowserState;Z)Lkotlin/jvm/functions/Function2;
    //   404: aload_3
    //   405: bipush #54
    //   407: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   410: checkcast kotlin/jvm/functions/Function2
    //   413: aload_3
    //   414: ldc 12582912
    //   416: bipush #121
    //   418: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   421: goto -> 430
    //   424: aload_3
    //   425: invokeinterface skipToGroupEnd : ()V
    //   430: aload_3
    //   431: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   436: dup
    //   437: ifnull -> 456
    //   440: aload_0
    //   441: aload_1
    //   442: iload_2
    //   443: iload #4
    //   445: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZI)Lkotlin/jvm/functions/Function2;
    //   450: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   455: return
    //   456: pop
    //   457: return
  }
  
  private static final void EditionQuickSites(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -2117198393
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
    //   60: ifne -> 85
    //   63: iload #4
    //   65: aload_2
    //   66: iload_1
    //   67: invokeinterface changed : (Z)Z
    //   72: ifeq -> 80
    //   75: bipush #32
    //   77: goto -> 82
    //   80: bipush #16
    //   82: ior
    //   83: istore #4
    //   85: aload_2
    //   86: iload #4
    //   88: bipush #19
    //   90: iand
    //   91: bipush #18
    //   93: if_icmpeq -> 100
    //   96: iconst_1
    //   97: goto -> 101
    //   100: iconst_0
    //   101: iload #4
    //   103: iconst_1
    //   104: iand
    //   105: invokeinterface shouldExecute : (ZI)Z
    //   110: ifeq -> 977
    //   113: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   116: checkcast androidx/compose/ui/Modifier
    //   119: fconst_0
    //   120: iconst_1
    //   121: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   124: astore #5
    //   126: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   129: pop
    //   130: ldc 10.0
    //   132: invokestatic constructor-impl : (F)F
    //   135: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   138: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   141: astore #6
    //   143: aload_2
    //   144: astore #8
    //   146: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   149: pop
    //   150: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   153: astore #7
    //   155: aload #6
    //   157: aload #7
    //   159: aload #8
    //   161: bipush #6
    //   163: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   166: astore #6
    //   168: aload #5
    //   170: astore #5
    //   172: aload #6
    //   174: astore #6
    //   176: aload #8
    //   178: dup
    //   179: astore #7
    //   181: iconst_0
    //   182: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   185: invokestatic hashCode : (J)I
    //   188: istore #8
    //   190: aload #7
    //   192: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   197: astore #9
    //   199: aload #7
    //   201: aload #5
    //   203: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   206: astore #5
    //   208: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   211: pop
    //   212: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   215: astore #10
    //   217: aload #7
    //   219: dup
    //   220: astore #7
    //   222: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   227: instanceof androidx/compose/runtime/Applier
    //   230: ifne -> 236
    //   233: invokestatic invalidApplier : ()V
    //   236: aload #7
    //   238: invokeinterface startReusableNode : ()V
    //   243: aload #7
    //   245: invokeinterface getInserting : ()Z
    //   250: ifeq -> 265
    //   253: aload #7
    //   255: aload #10
    //   257: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   262: goto -> 272
    //   265: aload #7
    //   267: invokeinterface useNode : ()V
    //   272: aload #7
    //   274: dup
    //   275: astore #14
    //   277: dup
    //   278: astore #10
    //   280: aload #6
    //   282: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   285: pop
    //   286: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   289: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   292: aload #10
    //   294: aload #9
    //   296: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   299: pop
    //   300: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   303: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   306: aload #10
    //   308: iload #8
    //   310: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   313: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   316: pop
    //   317: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   320: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   323: aload #10
    //   325: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   328: pop
    //   329: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   332: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   335: aload #10
    //   337: aload #5
    //   339: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   342: pop
    //   343: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   346: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   349: aload #7
    //   351: astore #5
    //   353: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   356: aload #5
    //   358: astore #5
    //   360: checkcast androidx/compose/foundation/layout/ColumnScope
    //   363: pop
    //   364: aload #5
    //   366: ldc -90399915
    //   368: invokeinterface startReplaceGroup : (I)V
    //   373: invokestatic getDESKTOP_QUICK_SITES : ()Ljava/util/List;
    //   376: checkcast java/lang/Iterable
    //   379: iload_1
    //   380: ifeq -> 387
    //   383: iconst_2
    //   384: goto -> 388
    //   387: iconst_4
    //   388: invokestatic chunked : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   391: checkcast java/lang/Iterable
    //   394: dup
    //   395: astore #6
    //   397: invokeinterface iterator : ()Ljava/util/Iterator;
    //   402: astore #6
    //   404: aload #6
    //   406: invokeinterface hasNext : ()Z
    //   411: ifeq -> 960
    //   414: aload #6
    //   416: invokeinterface next : ()Ljava/lang/Object;
    //   421: dup
    //   422: astore #8
    //   424: checkcast java/util/List
    //   427: astore #8
    //   429: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   432: checkcast androidx/compose/ui/Modifier
    //   435: fconst_0
    //   436: iconst_1
    //   437: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   440: astore #9
    //   442: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   445: pop
    //   446: ldc 10.0
    //   448: invokestatic constructor-impl : (F)F
    //   451: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   454: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   457: astore #10
    //   459: aload #5
    //   461: astore #12
    //   463: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   466: pop
    //   467: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   470: astore #11
    //   472: aload #10
    //   474: aload #11
    //   476: aload #12
    //   478: bipush #6
    //   480: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   483: astore #10
    //   485: aload #9
    //   487: astore #9
    //   489: aload #10
    //   491: astore #10
    //   493: aload #12
    //   495: dup
    //   496: astore #11
    //   498: iconst_0
    //   499: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   502: invokestatic hashCode : (J)I
    //   505: istore #12
    //   507: aload #11
    //   509: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   514: astore #13
    //   516: aload #11
    //   518: aload #9
    //   520: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   523: astore #9
    //   525: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   528: pop
    //   529: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   532: astore #14
    //   534: aload #11
    //   536: dup
    //   537: astore #11
    //   539: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   544: instanceof androidx/compose/runtime/Applier
    //   547: ifne -> 553
    //   550: invokestatic invalidApplier : ()V
    //   553: aload #11
    //   555: invokeinterface startReusableNode : ()V
    //   560: aload #11
    //   562: invokeinterface getInserting : ()Z
    //   567: ifeq -> 582
    //   570: aload #11
    //   572: aload #14
    //   574: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   579: goto -> 589
    //   582: aload #11
    //   584: invokeinterface useNode : ()V
    //   589: aload #11
    //   591: dup
    //   592: astore #14
    //   594: dup
    //   595: astore #14
    //   597: aload #10
    //   599: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   602: pop
    //   603: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   606: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   609: aload #14
    //   611: aload #13
    //   613: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   616: pop
    //   617: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   620: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   623: aload #14
    //   625: iload #12
    //   627: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   630: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   633: pop
    //   634: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   637: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   640: aload #14
    //   642: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   645: pop
    //   646: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   649: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   652: aload #14
    //   654: aload #9
    //   656: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   659: pop
    //   660: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   663: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   666: aload #11
    //   668: astore #9
    //   670: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   673: aload #9
    //   675: astore #9
    //   677: checkcast androidx/compose/foundation/layout/RowScope
    //   680: astore #10
    //   682: aload #9
    //   684: ldc -365467397
    //   686: invokeinterface startReplaceGroup : (I)V
    //   691: aload #8
    //   693: checkcast java/lang/Iterable
    //   696: dup
    //   697: astore #8
    //   699: invokeinterface iterator : ()Ljava/util/Iterator;
    //   704: astore #8
    //   706: aload #8
    //   708: invokeinterface hasNext : ()Z
    //   713: ifeq -> 943
    //   716: aload #8
    //   718: invokeinterface next : ()Ljava/lang/Object;
    //   723: dup
    //   724: astore #12
    //   726: checkcast com/aibrowser/desktop/QuickSite
    //   729: astore #12
    //   731: aload #10
    //   733: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   736: checkcast androidx/compose/ui/Modifier
    //   739: fconst_1
    //   740: iconst_0
    //   741: iconst_2
    //   742: aconst_null
    //   743: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   746: iconst_0
    //   747: aconst_null
    //   748: aconst_null
    //   749: aconst_null
    //   750: aload #9
    //   752: astore #13
    //   754: iload #4
    //   756: bipush #14
    //   758: iand
    //   759: iconst_4
    //   760: if_icmpeq -> 781
    //   763: iload #4
    //   765: bipush #8
    //   767: iand
    //   768: ifeq -> 785
    //   771: aload_2
    //   772: aload_0
    //   773: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   778: ifeq -> 785
    //   781: iconst_1
    //   782: goto -> 786
    //   785: iconst_0
    //   786: aload_2
    //   787: aload #12
    //   789: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   794: ior
    //   795: istore #14
    //   797: aload #13
    //   799: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   804: astore #15
    //   806: iload #14
    //   808: ifne -> 823
    //   811: aload #15
    //   813: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   816: pop
    //   817: invokestatic getEmpty : ()Ljava/lang/Object;
    //   820: if_acmpne -> 863
    //   823: pop
    //   824: pop
    //   825: pop
    //   826: pop
    //   827: astore #14
    //   829: aload_0
    //   830: aload #12
    //   832: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/QuickSite;)Lkotlin/jvm/functions/Function0;
    //   837: astore #15
    //   839: aload #14
    //   841: iconst_0
    //   842: aconst_null
    //   843: aconst_null
    //   844: aconst_null
    //   845: aload #15
    //   847: astore #14
    //   849: aload #13
    //   851: aload #14
    //   853: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   858: aload #14
    //   860: goto -> 865
    //   863: aload #15
    //   865: checkcast kotlin/jvm/functions/Function0
    //   868: dup
    //   869: astore #13
    //   871: bipush #15
    //   873: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   876: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   879: pop
    //   880: aload #9
    //   882: bipush #6
    //   884: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   887: invokevirtual getMedium : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   890: checkcast androidx/compose/ui/graphics/Shape
    //   893: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   896: pop
    //   897: aload #9
    //   899: bipush #6
    //   901: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   904: invokevirtual getSurfaceContainerLow-0d7_KjU : ()J
    //   907: lconst_0
    //   908: fconst_0
    //   909: fconst_0
    //   910: aconst_null
    //   911: ldc -291559408
    //   913: iconst_1
    //   914: aload #12
    //   916: <illegal opcode> invoke : (Lcom/aibrowser/desktop/QuickSite;)Lkotlin/jvm/functions/Function2;
    //   921: aload #9
    //   923: bipush #54
    //   925: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   928: checkcast kotlin/jvm/functions/Function2
    //   931: aload #9
    //   933: ldc 12582912
    //   935: bipush #120
    //   937: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   940: goto -> 706
    //   943: aload #9
    //   945: invokeinterface endReplaceGroup : ()V
    //   950: aload #11
    //   952: invokeinterface endNode : ()V
    //   957: goto -> 404
    //   960: aload #5
    //   962: invokeinterface endReplaceGroup : ()V
    //   967: aload #7
    //   969: invokeinterface endNode : ()V
    //   974: goto -> 983
    //   977: aload_2
    //   978: invokeinterface skipToGroupEnd : ()V
    //   983: aload_2
    //   984: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   989: dup
    //   990: ifnull -> 1007
    //   993: aload_0
    //   994: iload_1
    //   995: iload_3
    //   996: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;ZI)Lkotlin/jvm/functions/Function2;
    //   1001: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1006: return
    //   1007: pop
    //   1008: return
  }
  
  private static final String EditionHomeSearch$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$0$0$0$0$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$0$0$0$1$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.BOOKMARKS);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$0$0$0$2$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.SETTINGS);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$0$0$0(DesktopBrowserController paramDesktopBrowserController, FlowRowScope paramFlowRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramFlowRowScope, "$this$FlowRow");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Composer composer3 = paramComposer;
      boolean bool3 = paramComposer.changedInstance(paramDesktopBrowserController);
      Object object = composer3.rememberedValue();
      Function0 function06 = paramDesktopBrowserController::DesktopEditionHomeScreen$lambda$0$0$0$0$0;
      composer3.updateRememberedValue(function06);
      Function0 function03;
      ButtonKt.Button(function03 = (bool3 || object == Composer.Companion.getEmpty()) ? function06 : (Function0)object, null, false, null, null, null, null, null, null, ComposableSingletons$DesktopEditionHomeScreenKt.getLambda$-1183267449$AI_Browser_desktop_app(), paramComposer, 805306368, 510);
      Composer composer2 = paramComposer;
      boolean bool2 = paramComposer.changedInstance(paramDesktopBrowserController);
      object = composer2.rememberedValue();
      Function0 function05 = paramDesktopBrowserController::DesktopEditionHomeScreen$lambda$0$0$0$1$0;
      composer2.updateRememberedValue(function05);
      Function0 function02;
      ButtonKt.OutlinedButton(function02 = (bool2 || object == Composer.Companion.getEmpty()) ? function05 : (Function0)object, null, false, null, null, null, null, null, null, ComposableSingletons$DesktopEditionHomeScreenKt.getLambda$1891300233$AI_Browser_desktop_app(), paramComposer, 805306368, 510);
      Composer composer1 = paramComposer;
      boolean bool1 = paramComposer.changedInstance(paramDesktopBrowserController);
      object = composer1.rememberedValue();
      Function0 function04 = paramDesktopBrowserController::DesktopEditionHomeScreen$lambda$0$0$0$2$0;
      composer1.updateRememberedValue(function04);
      Function0 function01;
      ButtonKt.OutlinedButton(function01 = (bool1 || object == Composer.Companion.getEmpty()) ? function04 : (Function0)object, null, false, null, null, null, null, null, null, ComposableSingletons$DesktopEditionHomeScreenKt.getLambda$271967872$AI_Browser_desktop_app(), paramComposer, 805306368, 510);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$0(boolean paramBoolean, BrowserEdition paramBrowserEdition, DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc '$this$BoxWithConstraints'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: iload #6
    //   9: istore #7
    //   11: iload #6
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 41
    //   19: iload #7
    //   21: aload #5
    //   23: aload #4
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #7
    //   41: aload #5
    //   43: iload #7
    //   45: bipush #19
    //   47: iand
    //   48: bipush #18
    //   50: if_icmpeq -> 57
    //   53: iconst_1
    //   54: goto -> 58
    //   57: iconst_0
    //   58: iload #7
    //   60: iconst_1
    //   61: iand
    //   62: invokeinterface shouldExecute : (ZI)Z
    //   67: ifeq -> 944
    //   70: aload #4
    //   72: invokeinterface getMaxWidth-D9Ej5fM : ()F
    //   77: ldc 720.0
    //   79: invokestatic constructor-impl : (F)F
    //   82: invokestatic compareTo-0680j_4 : (FF)I
    //   85: ifge -> 92
    //   88: iconst_1
    //   89: goto -> 93
    //   92: iconst_0
    //   93: istore #4
    //   95: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   98: checkcast androidx/compose/ui/Modifier
    //   101: fconst_0
    //   102: ldc 900.0
    //   104: invokestatic constructor-impl : (F)F
    //   107: iconst_1
    //   108: invokestatic widthIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   111: fconst_0
    //   112: iconst_1
    //   113: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   116: astore #6
    //   118: iload_0
    //   119: ifeq -> 132
    //   122: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   125: pop
    //   126: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   129: goto -> 139
    //   132: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   135: pop
    //   136: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   139: astore #7
    //   141: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   144: pop
    //   145: ldc 22.0
    //   147: invokestatic constructor-impl : (F)F
    //   150: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   153: astore #8
    //   155: aload #6
    //   157: astore #6
    //   159: aload #8
    //   161: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   164: astore #8
    //   166: aload #7
    //   168: astore #7
    //   170: aload #5
    //   172: astore #5
    //   174: aload #8
    //   176: aload #7
    //   178: aload #5
    //   180: bipush #6
    //   182: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   185: astore #7
    //   187: aload #6
    //   189: astore #6
    //   191: aload #7
    //   193: astore #7
    //   195: aload #5
    //   197: dup
    //   198: astore #5
    //   200: iconst_0
    //   201: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   204: invokestatic hashCode : (J)I
    //   207: istore #8
    //   209: aload #5
    //   211: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   216: astore #9
    //   218: aload #5
    //   220: aload #6
    //   222: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   225: astore #6
    //   227: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   230: pop
    //   231: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   234: astore #10
    //   236: aload #5
    //   238: dup
    //   239: astore #5
    //   241: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   246: instanceof androidx/compose/runtime/Applier
    //   249: ifne -> 255
    //   252: invokestatic invalidApplier : ()V
    //   255: aload #5
    //   257: invokeinterface startReusableNode : ()V
    //   262: aload #5
    //   264: invokeinterface getInserting : ()Z
    //   269: ifeq -> 284
    //   272: aload #5
    //   274: aload #10
    //   276: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   281: goto -> 291
    //   284: aload #5
    //   286: invokeinterface useNode : ()V
    //   291: aload #5
    //   293: dup
    //   294: astore #10
    //   296: dup
    //   297: astore #10
    //   299: aload #7
    //   301: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   304: pop
    //   305: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   308: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   311: aload #10
    //   313: aload #9
    //   315: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   318: pop
    //   319: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   322: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   325: aload #10
    //   327: iload #8
    //   329: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   332: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   335: pop
    //   336: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   339: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   342: aload #10
    //   344: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   347: pop
    //   348: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   351: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   354: aload #10
    //   356: aload #6
    //   358: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   361: pop
    //   362: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   365: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   368: aload #5
    //   370: astore #6
    //   372: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   375: aload #6
    //   377: astore #6
    //   379: checkcast androidx/compose/foundation/layout/ColumnScope
    //   382: pop
    //   383: aload_1
    //   384: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   387: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   390: aconst_null
    //   391: lconst_0
    //   392: aconst_null
    //   393: lconst_0
    //   394: aconst_null
    //   395: aconst_null
    //   396: aconst_null
    //   397: lconst_0
    //   398: aconst_null
    //   399: aconst_null
    //   400: lconst_0
    //   401: iconst_0
    //   402: iconst_0
    //   403: iconst_0
    //   404: iconst_0
    //   405: aconst_null
    //   406: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   409: pop
    //   410: aload #6
    //   412: bipush #6
    //   414: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   417: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   420: aload #6
    //   422: iconst_0
    //   423: iconst_0
    //   424: ldc 131070
    //   426: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   429: aload_1
    //   430: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   433: invokevirtual getWindowsPackageVersion : ()Ljava/lang/String;
    //   436: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   441: astore #7
    //   443: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   446: pop
    //   447: aload #6
    //   449: bipush #6
    //   451: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   454: invokevirtual getLabelSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   457: astore #8
    //   459: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   462: pop
    //   463: aload #6
    //   465: bipush #6
    //   467: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   470: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   473: lstore #30
    //   475: aload #7
    //   477: aconst_null
    //   478: lload #30
    //   480: aconst_null
    //   481: lconst_0
    //   482: aconst_null
    //   483: aconst_null
    //   484: aconst_null
    //   485: lconst_0
    //   486: aconst_null
    //   487: aconst_null
    //   488: lconst_0
    //   489: iconst_0
    //   490: iconst_0
    //   491: iconst_0
    //   492: iconst_0
    //   493: aconst_null
    //   494: aload #8
    //   496: aload #6
    //   498: iconst_0
    //   499: iconst_0
    //   500: ldc 131066
    //   502: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   505: aload_1
    //   506: getstatic com/aibrowser/desktop/DesktopEditionHomeScreenKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   509: swap
    //   510: invokevirtual ordinal : ()I
    //   513: iaload
    //   514: tableswitch default -> 564, 1 -> 544, 2 -> 549, 3 -> 554, 4 -> 559
    //   544: ldc 'A sharper view of the web.'
    //   546: goto -> 572
    //   549: ldc 'Less noise. More discovery.'
    //   551: goto -> 572
    //   554: ldc 'Your next idea starts here.'
    //   556: goto -> 572
    //   559: ldc 'AI Browser'
    //   561: goto -> 572
    //   564: new kotlin/NoWhenBranchMatchedException
    //   567: dup
    //   568: invokespecial <init> : ()V
    //   571: athrow
    //   572: astore #7
    //   574: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   577: pop
    //   578: aload #6
    //   580: bipush #6
    //   582: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   585: invokevirtual getDisplaySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   588: astore #8
    //   590: iload_0
    //   591: ifeq -> 604
    //   594: getstatic androidx/compose/ui/text/style/TextAlign.Companion : Landroidx/compose/ui/text/style/TextAlign$Companion;
    //   597: pop
    //   598: invokestatic access$getCenter$cp : ()I
    //   601: goto -> 611
    //   604: getstatic androidx/compose/ui/text/style/TextAlign.Companion : Landroidx/compose/ui/text/style/TextAlign$Companion;
    //   607: pop
    //   608: invokestatic access$getStart$cp : ()I
    //   611: istore_0
    //   612: aload #7
    //   614: aconst_null
    //   615: lconst_0
    //   616: aconst_null
    //   617: lconst_0
    //   618: aconst_null
    //   619: aconst_null
    //   620: aconst_null
    //   621: lconst_0
    //   622: aconst_null
    //   623: iload_0
    //   624: invokestatic box-impl : (I)Landroidx/compose/ui/text/style/TextAlign;
    //   627: lconst_0
    //   628: iconst_0
    //   629: iconst_0
    //   630: iconst_0
    //   631: iconst_0
    //   632: aconst_null
    //   633: aload #8
    //   635: aload #6
    //   637: iconst_0
    //   638: iconst_0
    //   639: ldc 130046
    //   641: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   644: aload_2
    //   645: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   648: dup
    //   649: ifnull -> 667
    //   652: invokevirtual getPrivate : ()Z
    //   655: iconst_1
    //   656: if_icmpne -> 663
    //   659: iconst_1
    //   660: goto -> 669
    //   663: iconst_0
    //   664: goto -> 669
    //   667: pop
    //   668: iconst_0
    //   669: ifeq -> 677
    //   672: ldc 'Private tab · browsing activity from this tab is not saved'
    //   674: goto -> 692
    //   677: aload_2
    //   678: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   681: invokevirtual getSearchProvider : ()Lcom/aibrowser/desktop/model/DesktopSearchProvider;
    //   684: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   687: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   692: astore #7
    //   694: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   697: pop
    //   698: aload #6
    //   700: bipush #6
    //   702: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   705: invokevirtual getBodyLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   708: astore #8
    //   710: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   713: pop
    //   714: aload #6
    //   716: bipush #6
    //   718: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   721: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   724: lstore #30
    //   726: aload #7
    //   728: aconst_null
    //   729: lload #30
    //   731: aconst_null
    //   732: lconst_0
    //   733: aconst_null
    //   734: aconst_null
    //   735: aconst_null
    //   736: lconst_0
    //   737: aconst_null
    //   738: aconst_null
    //   739: lconst_0
    //   740: iconst_0
    //   741: iconst_0
    //   742: iconst_0
    //   743: iconst_0
    //   744: aconst_null
    //   745: aload #8
    //   747: aload #6
    //   749: iconst_0
    //   750: iconst_0
    //   751: ldc 131066
    //   753: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   756: aload_2
    //   757: aload_3
    //   758: iload #4
    //   760: aload #6
    //   762: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   765: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   768: iconst_3
    //   769: ishl
    //   770: ior
    //   771: invokestatic EditionHomeSearch : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZLandroidx/compose/runtime/Composer;I)V
    //   774: aload_3
    //   775: iload #4
    //   777: aload #6
    //   779: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   782: invokestatic EditionQuickSites : (Lcom/aibrowser/desktop/DesktopBrowserController;ZLandroidx/compose/runtime/Composer;I)V
    //   785: aconst_null
    //   786: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   789: pop
    //   790: ldc 10.0
    //   792: invokestatic constructor-impl : (F)F
    //   795: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   798: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   801: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   804: pop
    //   805: ldc 8.0
    //   807: invokestatic constructor-impl : (F)F
    //   810: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   813: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   816: aconst_null
    //   817: iconst_0
    //   818: iconst_0
    //   819: ldc -173526633
    //   821: iconst_1
    //   822: aload_3
    //   823: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   828: aload #6
    //   830: bipush #54
    //   832: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   835: checkcast kotlin/jvm/functions/Function3
    //   838: aload #6
    //   840: ldc 1573296
    //   842: bipush #57
    //   844: invokestatic FlowRow : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   847: aload_2
    //   848: invokevirtual getTabs : ()Ljava/util/List;
    //   851: invokeinterface size : ()I
    //   856: aload_2
    //   857: invokevirtual getBookmarks : ()Ljava/util/List;
    //   860: invokeinterface size : ()I
    //   865: <illegal opcode> makeConcatWithConstants : (II)Ljava/lang/String;
    //   870: astore #7
    //   872: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   875: pop
    //   876: aload #6
    //   878: bipush #6
    //   880: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   883: invokevirtual getLabelMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   886: astore #8
    //   888: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   891: pop
    //   892: aload #6
    //   894: bipush #6
    //   896: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   899: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   902: lstore #30
    //   904: aload #7
    //   906: aconst_null
    //   907: lload #30
    //   909: aconst_null
    //   910: lconst_0
    //   911: aconst_null
    //   912: aconst_null
    //   913: aconst_null
    //   914: lconst_0
    //   915: aconst_null
    //   916: aconst_null
    //   917: lconst_0
    //   918: iconst_0
    //   919: iconst_0
    //   920: iconst_0
    //   921: iconst_0
    //   922: aconst_null
    //   923: aload #8
    //   925: aload #6
    //   927: iconst_0
    //   928: iconst_0
    //   929: ldc 131066
    //   931: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   934: aload #5
    //   936: invokeinterface endNode : ()V
    //   941: goto -> 951
    //   944: aload #5
    //   946: invokeinterface skipToGroupEnd : ()V
    //   951: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   954: areturn
  }
  
  private static final Unit DesktopEditionHomeScreen$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopEditionHomeScreen(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionHomeSearch$lambda$3$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    if (!StringsKt.isBlank(EditionHomeSearch$lambda$1(paramMutableState)))
      paramDesktopBrowserController.navigate(EditionHomeSearch$lambda$1(paramMutableState)); 
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionHomeSearch$lambda$4$0$1$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionHomeSearch$lambda$4$0$2(DesktopBrowserState paramDesktopBrowserState, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Search " + paramDesktopBrowserState.getSettings().getSearchProvider().getDisplayName() + " or enter an address", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionHomeSearch$lambda$4(Function0<Unit> paramFunction0, MutableState<String> paramMutableState, DesktopBrowserState paramDesktopBrowserState, boolean paramBoolean, Composer paramComposer, int paramInt) {
    int i;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier2 = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl(16.0F));
      Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(10.0F));
      Composer composer5 = paramComposer;
      Alignment.Horizontal horizontal = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal, composer5, 6);
      modifier2 = modifier2;
      measurePolicy = measurePolicy;
      Composer composer2;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2 = composer5, 0));
      CompositionLocalMap compositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer2, modifier2);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer2 = composer2).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer2.startReusableNode();
      if (composer2.getInserting()) {
        composer2.createNode(function0);
      } else {
        composer2.useNode();
      } 
      Composer composer7;
      Updater.set-impl(composer7 = composer7 = composer2, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer7, compositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer7, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer7, modifier2, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer2;
      composer1 = composer1;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      String str = EditionHomeSearch$lambda$1(paramMutableState);
      Composer composer4 = composer1;
      boolean bool2 = composer1.changed(paramFunction0);
      Object object2 = composer4.rememberedValue();
      object2 = SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      DesktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1 desktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1 = new DesktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1(paramFunction0);
      composer4.updateRememberedValue(desktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1);
      Function1 function13;
      Modifier modifier4 = KeyInputModifierKt.onPreviewKeyEvent((Modifier)object2, function13 = (bool2 || object2 == Composer.Companion.getEmpty()) ? desktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1 : (Function1)object2);
      CornerBasedShape cornerBasedShape = MaterialTheme.getShapes(composer1, 6).getMedium();
      Composer composer6 = composer1;
      boolean bool1 = composer1.changed(paramMutableState);
      Object object3 = composer6.rememberedValue();
      object2 = str;
      Function1 function11 = paramMutableState::EditionHomeSearch$lambda$4$0$1$0;
      composer6.updateRememberedValue(function11);
      Function1 function12;
      OutlinedTextFieldKt.OutlinedTextField((String)object2, function12 = (bool1 || object3 == Composer.Companion.getEmpty()) ? function11 : (Function1)object3, modifier4, false, false, null, (Function2)ComposableLambdaKt.rememberComposableLambda$2465fffb(576350267, true, (Function)paramDesktopBrowserState::EditionHomeSearch$lambda$4$0$2, composer1, 54), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, (Shape)cornerBasedShape, null, composer1, 1572864, 12582912, 0, 6160312);
      Modifier modifier1 = SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      Arrangement.Horizontal horizontal1 = (Arrangement.Horizontal)Arrangement.getSpaceBetween();
      Composer composer3 = composer1;
      Alignment.Vertical vertical1 = Alignment.Companion.getTop();
      object2 = RowKt.rowMeasurePolicy(horizontal1, vertical1, composer3, 6);
      object3 = modifier1;
      Object object1 = object2;
      i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6 = composer3, 0));
      CompositionLocalMap compositionLocalMap1 = composer6.getCurrentCompositionLocalMap();
      Modifier modifier3 = ComposedModifierKt.materializeModifier(composer6, (Modifier)object3);
      object2 = ComposeUiNode.Companion.getConstructor();
      if (!((composer6 = composer6).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer6.startReusableNode();
      if (composer6.getInserting()) {
        composer6.createNode((Function0)object2);
      } else {
        composer6.useNode();
      } 
      Updater.set-impl((Composer)(object2 = object2 = composer6), object1, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl((Composer)object2, compositionLocalMap1, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl((Composer)object2, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl((Composer)object2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl((Composer)object2, modifier3, ComposeUiNode.Companion.getSetModifier());
      object1 = composer6;
      object1 = object1;
      (RowScope)RowScopeInstance.INSTANCE;
      if (!paramBoolean) {
        object1.startReplaceGroup(1853793304);
        TextKt.Text-Nvy7gAk("Your selected search provider", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.getTypography((Composer)object1, 6).getLabelMedium(), (Composer)object1, 6, 0, 131070);
        object1.endReplaceGroup();
      } else {
        object1.startReplaceGroup(1633097341);
        object1.endReplaceGroup();
      } 
      ButtonKt.Button(paramFunction0, null, !StringsKt.isBlank(EditionHomeSearch$lambda$1(paramMutableState)), null, null, null, null, null, null, ComposableSingletons$DesktopEditionHomeScreenKt.getLambda$268782837$AI_Browser_desktop_app(), (Composer)object1, 805306368, 506);
      composer6.endNode();
      composer2.endNode();
    } else {
      i.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionHomeSearch$lambda$5(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, Composer paramComposer, int paramInt2) {
    EditionHomeSearch(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionQuickSites$lambda$0$0$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, QuickSite paramQuickSite) {
    paramDesktopBrowserController.navigate(paramQuickSite.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionQuickSites$lambda$0$0$0$0$1(QuickSite paramQuickSite, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F));
      Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(8.0F));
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
      String str = paramQuickSite.getMonogram();
      TextStyle textStyle = MaterialTheme.getTypography(composer, 6).getTitleLarge();
      long l = MaterialTheme.getColorScheme(composer, 6).getPrimary-0d7_KjU();
      TextKt.Text-Nvy7gAk(str, null, l, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer, 0, 0, 131066);
      TextKt.Text-Nvy7gAk(paramQuickSite.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.getTypography(composer, 6).getLabelLarge(), composer, 0, 0, 131070);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit EditionQuickSites$lambda$1(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, Composer paramComposer, int paramInt2) {
    EditionQuickSites(paramDesktopBrowserController, paramBoolean, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1 implements Function1<KeyEvent, Boolean> {
    DesktopEditionHomeScreenKt$EditionHomeSearch$1$1$1$1(Function0<Unit> param1Function0) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionHomeScreenKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */