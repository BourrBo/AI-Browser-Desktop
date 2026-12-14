package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material3.ButtonKt;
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
import com.aibrowser.desktop.extensions.DesktopBrowserExtension;
import com.aibrowser.desktop.model.DesktopCookiePolicy;
import com.aibrowser.desktop.model.DesktopSearchProvider;
import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.model.DesktopThemePreference;
import com.aibrowser.desktop.search.DesktopSafeSearchLevel;
import com.aibrowser.desktop.security.DesktopAppLockPolicy;
import com.aibrowser.desktop.security.DesktopAppLockTimeout;
import java.util.Set;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000`\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\007\n\002\030\002\n\000\n\002\020\013\n\002\b\007\n\002\020\016\n\002\b\005\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\n\n\002\030\002\n\000\n\002\030\002\n\002\b\002\0329\020\000\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\0052\b\020\006\032\004\030\0010\007H\001b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\b\032'\020\r\032\0020\0012\006\020\016\032\0020\007H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\017\032?\020\020\032\0020\0012\006\020\021\032\0020\0222\006\020\023\032\0020\0242\006\020\025\032\0020\0242\006\020\016\032\0020\007H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\026\032?\020\027\032\0020\0012\006\020\021\032\0020\0222\006\020\023\032\0020\0242\006\020\025\032\0020\0242\006\020\016\032\0020\007H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\026\032'\020\030\032\0020\0012\006\020\004\032\0020\005H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\031\032'\020\032\032\0020\0012\006\020\033\032\0020\034H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020\035\032C\020\036\032\0020\0012\006\020\037\032\0020\0342\006\020 \032\0020\0242\022\020!\032\016\022\004\022\0020\024\022\004\022\0020\0010\"H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020#\032B\020$\032\0020\0012\006\020\037\032\0020\0342\006\020\033\032\0020\0342\021\020%\032\r\022\004\022\0020\0010&¢\006\002\b\tH\003b\002\b\tb\f\b(\022\b\b)\022\004\b\b(*¢\006\002\020'\0325\020+\032\0020\0012\006\020\037\032\0020\0342\f\020,\032\b\022\004\022\0020\0010&H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020-\032/\020.\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020/\032/\0200\032\0020\0012\006\020\002\032\0020\0032\006\020\004\032\0020\005H\003b\002\b\tb\f\b\n\022\b\b\013\022\004\b\b(\f¢\006\002\020/¨\0061²\006\f\020\021\032\004\030\0010\022X\002²\006\n\020\023\032\0020\024X\002²\006\n\020\025\032\0020\024X\002²\006\f\0202\032\004\030\00103X\002²\006\f\0204\032\004\030\00105X\002²\006\n\0206\032\0020\034X\002²\006\n\0207\032\0020\024X\002²\006\n\020\033\032\0020\034X\002²\006\n\020\033\032\0020\034X\002"}, d2 = {"DesktopSettingsPanel", "", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "lockActions", "Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;", "(Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DesktopBrowserLockSettings", "actions", "(Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V", "DesktopLockPolicyControls", "policy", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "available", "", "busy", "(Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;ZZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V", "DesktopMasterLockControls", "BackupControls", "(Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "SectionTitle", "value", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ToggleSetting", "label", "checked", "change", "Lkotlin/Function1;", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChoiceRow", "choices", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "DropdownChoice", "select", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SearchOriginSetting", "(Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "UserAgentSetting", "AI Browser:desktop-app", "feedback", "Lcom/aibrowser/desktop/DesktopLockFeedback;", "form", "Lcom/aibrowser/desktop/DesktopLockForm;", "passphrase", "expanded"})
public final class DesktopSettingsPanelKt {
  public static final void DesktopSettingsPanel(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'settings'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'controller'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc 1299503194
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
    //   125: ifne -> 171
    //   128: iload #5
    //   130: iload #4
    //   132: sipush #512
    //   135: iand
    //   136: ifne -> 149
    //   139: aload_3
    //   140: aload_2
    //   141: invokeinterface changed : (Ljava/lang/Object;)Z
    //   146: goto -> 156
    //   149: aload_3
    //   150: aload_2
    //   151: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   156: ifeq -> 165
    //   159: sipush #256
    //   162: goto -> 168
    //   165: sipush #128
    //   168: ior
    //   169: istore #5
    //   171: aload_3
    //   172: iload #5
    //   174: sipush #147
    //   177: iand
    //   178: sipush #146
    //   181: if_icmpeq -> 188
    //   184: iconst_1
    //   185: goto -> 189
    //   188: iconst_0
    //   189: iload #5
    //   191: iconst_1
    //   192: iand
    //   193: invokeinterface shouldExecute : (ZI)Z
    //   198: ifeq -> 447
    //   201: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   204: checkcast androidx/compose/ui/Modifier
    //   207: fconst_0
    //   208: iconst_1
    //   209: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   212: ldc 16.0
    //   214: invokestatic constructor-impl : (F)F
    //   217: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   220: aconst_null
    //   221: aconst_null
    //   222: iconst_0
    //   223: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   226: pop
    //   227: ldc 12.0
    //   229: invokestatic constructor-impl : (F)F
    //   232: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   235: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   238: aconst_null
    //   239: aconst_null
    //   240: iconst_0
    //   241: aconst_null
    //   242: aload_3
    //   243: astore #6
    //   245: iload #5
    //   247: bipush #14
    //   249: iand
    //   250: iconst_4
    //   251: if_icmpeq -> 272
    //   254: iload #5
    //   256: bipush #8
    //   258: iand
    //   259: ifeq -> 276
    //   262: aload_3
    //   263: aload_0
    //   264: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   269: ifeq -> 276
    //   272: iconst_1
    //   273: goto -> 277
    //   276: iconst_0
    //   277: iload #5
    //   279: bipush #112
    //   281: iand
    //   282: bipush #32
    //   284: if_icmpeq -> 305
    //   287: iload #5
    //   289: bipush #64
    //   291: iand
    //   292: ifeq -> 309
    //   295: aload_3
    //   296: aload_1
    //   297: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   302: ifeq -> 309
    //   305: iconst_1
    //   306: goto -> 310
    //   309: iconst_0
    //   310: ior
    //   311: iload #5
    //   313: sipush #896
    //   316: iand
    //   317: sipush #256
    //   320: if_icmpeq -> 342
    //   323: iload #5
    //   325: sipush #512
    //   328: iand
    //   329: ifeq -> 346
    //   332: aload_3
    //   333: aload_2
    //   334: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   339: ifeq -> 346
    //   342: iconst_1
    //   343: goto -> 347
    //   346: iconst_0
    //   347: ior
    //   348: istore #5
    //   350: aload #6
    //   352: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   357: astore #7
    //   359: iload #5
    //   361: ifne -> 376
    //   364: aload #7
    //   366: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   369: pop
    //   370: invokestatic getEmpty : ()Ljava/lang/Object;
    //   373: if_acmpne -> 426
    //   376: pop
    //   377: pop
    //   378: pop
    //   379: pop
    //   380: astore #7
    //   382: pop
    //   383: pop
    //   384: pop
    //   385: astore #5
    //   387: aload_0
    //   388: aload_1
    //   389: aload_2
    //   390: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function1;
    //   395: astore #8
    //   397: aload #5
    //   399: aconst_null
    //   400: aconst_null
    //   401: iconst_0
    //   402: aload #7
    //   404: aconst_null
    //   405: aconst_null
    //   406: iconst_0
    //   407: aconst_null
    //   408: aload #8
    //   410: astore #5
    //   412: aload #6
    //   414: aload #5
    //   416: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   421: aload #5
    //   423: goto -> 428
    //   426: aload #7
    //   428: checkcast kotlin/jvm/functions/Function1
    //   431: dup
    //   432: astore #5
    //   434: aload_3
    //   435: sipush #24582
    //   438: sipush #494
    //   441: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   444: goto -> 453
    //   447: aload_3
    //   448: invokeinterface skipToGroupEnd : ()V
    //   453: aload_3
    //   454: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   459: dup
    //   460: ifnull -> 479
    //   463: aload_0
    //   464: aload_1
    //   465: aload_2
    //   466: iload #4
    //   468: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;I)Lkotlin/jvm/functions/Function2;
    //   473: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   478: return
    //   479: pop
    //   480: return
  }
  
  private static final void DesktopBrowserLockSettings(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 441293180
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
    //   74: ifeq -> 940
    //   77: aload_0
    //   78: invokeinterface getPolicy : ()Lkotlinx/coroutines/flow/StateFlow;
    //   83: aconst_null
    //   84: aload_1
    //   85: iconst_0
    //   86: iconst_1
    //   87: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   90: astore #4
    //   92: aload_0
    //   93: invokeinterface getHelloAvailable : ()Lkotlinx/coroutines/flow/StateFlow;
    //   98: aconst_null
    //   99: aload_1
    //   100: iconst_0
    //   101: iconst_1
    //   102: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   105: astore #5
    //   107: aload_0
    //   108: invokeinterface getBusy : ()Lkotlinx/coroutines/flow/StateFlow;
    //   113: aconst_null
    //   114: aload_1
    //   115: iconst_0
    //   116: iconst_1
    //   117: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   120: astore #6
    //   122: aload_0
    //   123: invokeinterface getFeedback : ()Lkotlinx/coroutines/flow/StateFlow;
    //   128: aconst_null
    //   129: aload_1
    //   130: iconst_0
    //   131: iconst_1
    //   132: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   135: astore #7
    //   137: aload_0
    //   138: invokeinterface getForm : ()Lkotlinx/coroutines/flow/StateFlow;
    //   143: aconst_null
    //   144: aload_1
    //   145: iconst_0
    //   146: iconst_1
    //   147: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   150: astore #8
    //   152: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   155: aload_1
    //   156: astore #10
    //   158: iload_3
    //   159: bipush #14
    //   161: iand
    //   162: iconst_4
    //   163: if_icmpeq -> 183
    //   166: iload_3
    //   167: bipush #8
    //   169: iand
    //   170: ifeq -> 187
    //   173: aload_1
    //   174: aload_0
    //   175: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   180: ifeq -> 187
    //   183: iconst_1
    //   184: goto -> 188
    //   187: iconst_0
    //   188: istore #11
    //   190: aload #10
    //   192: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   197: astore #9
    //   199: iload #11
    //   201: ifne -> 216
    //   204: aload #9
    //   206: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   209: pop
    //   210: invokestatic getEmpty : ()Ljava/lang/Object;
    //   213: if_acmpne -> 249
    //   216: astore #9
    //   218: new com/aibrowser/desktop/DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1
    //   221: dup
    //   222: aload_0
    //   223: aconst_null
    //   224: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lkotlin/coroutines/Continuation;)V
    //   227: checkcast kotlin/jvm/functions/Function2
    //   230: aload #9
    //   232: swap
    //   233: astore #9
    //   235: aload #10
    //   237: aload #9
    //   239: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   244: aload #9
    //   246: goto -> 251
    //   249: aload #9
    //   251: checkcast kotlin/jvm/functions/Function2
    //   254: dup
    //   255: astore #9
    //   257: aload_1
    //   258: bipush #6
    //   260: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   263: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   266: checkcast androidx/compose/ui/Modifier
    //   269: fconst_0
    //   270: iconst_1
    //   271: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   274: astore #9
    //   276: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   279: pop
    //   280: ldc 8.0
    //   282: invokestatic constructor-impl : (F)F
    //   285: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   288: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   291: astore #10
    //   293: aload_1
    //   294: astore #12
    //   296: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   299: pop
    //   300: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   303: astore #11
    //   305: aload #10
    //   307: aload #11
    //   309: aload #12
    //   311: bipush #6
    //   313: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   316: astore #10
    //   318: aload #9
    //   320: astore #9
    //   322: aload #10
    //   324: astore #10
    //   326: aload #12
    //   328: dup
    //   329: astore #11
    //   331: iconst_0
    //   332: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   335: invokestatic hashCode : (J)I
    //   338: istore #12
    //   340: aload #11
    //   342: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   347: astore #13
    //   349: aload #11
    //   351: aload #9
    //   353: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   356: astore #9
    //   358: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   361: pop
    //   362: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   365: astore #14
    //   367: aload #11
    //   369: dup
    //   370: astore #11
    //   372: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   377: instanceof androidx/compose/runtime/Applier
    //   380: ifne -> 386
    //   383: invokestatic invalidApplier : ()V
    //   386: aload #11
    //   388: invokeinterface startReusableNode : ()V
    //   393: aload #11
    //   395: invokeinterface getInserting : ()Z
    //   400: ifeq -> 415
    //   403: aload #11
    //   405: aload #14
    //   407: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   412: goto -> 422
    //   415: aload #11
    //   417: invokeinterface useNode : ()V
    //   422: aload #11
    //   424: dup
    //   425: astore #14
    //   427: dup
    //   428: astore #14
    //   430: aload #10
    //   432: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   435: pop
    //   436: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   439: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   442: aload #14
    //   444: aload #13
    //   446: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   449: pop
    //   450: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   453: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   456: aload #14
    //   458: iload #12
    //   460: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   463: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   466: pop
    //   467: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   470: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   473: aload #14
    //   475: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   478: pop
    //   479: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   482: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   485: aload #14
    //   487: aload #9
    //   489: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   492: pop
    //   493: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   496: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   499: aload #11
    //   501: astore #9
    //   503: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   506: aload #9
    //   508: astore #9
    //   510: checkcast androidx/compose/foundation/layout/ColumnScope
    //   513: pop
    //   514: ldc 'Browser lock'
    //   516: aload #9
    //   518: bipush #6
    //   520: invokestatic SectionTitle : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   523: aload #4
    //   525: dup
    //   526: astore #4
    //   528: dup
    //   529: astore #4
    //   531: invokeinterface getValue : ()Ljava/lang/Object;
    //   536: checkcast com/aibrowser/desktop/security/DesktopAppLockPolicy
    //   539: dup
    //   540: astore #4
    //   542: ifnonnull -> 586
    //   545: aload #9
    //   547: ldc -1634904406
    //   549: invokeinterface startReplaceGroup : (I)V
    //   554: ldc 'Browser protection is unavailable. Exit or use browser reset from the lock screen.'
    //   556: aconst_null
    //   557: lconst_0
    //   558: aconst_null
    //   559: lconst_0
    //   560: aconst_null
    //   561: aconst_null
    //   562: aconst_null
    //   563: lconst_0
    //   564: aconst_null
    //   565: aconst_null
    //   566: lconst_0
    //   567: iconst_0
    //   568: iconst_0
    //   569: iconst_0
    //   570: iconst_0
    //   571: aconst_null
    //   572: aconst_null
    //   573: aload #9
    //   575: bipush #6
    //   577: iconst_0
    //   578: ldc 262142
    //   580: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   583: goto -> 923
    //   586: aload #8
    //   588: invokestatic DesktopBrowserLockSettings$lambda$4 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockForm;
    //   591: ifnull -> 761
    //   594: aload #9
    //   596: ldc -1634767603
    //   598: invokeinterface startReplaceGroup : (I)V
    //   603: aload #8
    //   605: invokestatic DesktopBrowserLockSettings$lambda$4 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockForm;
    //   608: dup
    //   609: ifnonnull -> 630
    //   612: pop
    //   613: ldc 'Required value was null.'
    //   615: astore #4
    //   617: new java/lang/IllegalArgumentException
    //   620: dup
    //   621: aload #4
    //   623: invokevirtual toString : ()Ljava/lang/String;
    //   626: invokespecial <init> : (Ljava/lang/String;)V
    //   629: athrow
    //   630: aload_0
    //   631: iconst_0
    //   632: aload #9
    //   634: astore #4
    //   636: iload_3
    //   637: bipush #14
    //   639: iand
    //   640: iconst_4
    //   641: if_icmpeq -> 661
    //   644: iload_3
    //   645: bipush #8
    //   647: iand
    //   648: ifeq -> 665
    //   651: aload_1
    //   652: aload_0
    //   653: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   658: ifeq -> 665
    //   661: iconst_1
    //   662: goto -> 666
    //   665: iconst_0
    //   666: istore #5
    //   668: aload #4
    //   670: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   675: astore #6
    //   677: iload #5
    //   679: ifne -> 694
    //   682: aload #6
    //   684: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   687: pop
    //   688: invokestatic getEmpty : ()Ljava/lang/Object;
    //   691: if_acmpne -> 735
    //   694: pop
    //   695: astore #5
    //   697: astore #6
    //   699: new com/aibrowser/desktop/DesktopSettingsPanelKt$DesktopBrowserLockSettings$2$1$1
    //   702: dup
    //   703: aload_0
    //   704: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)V
    //   707: checkcast kotlin/reflect/KFunction
    //   710: astore #7
    //   712: aload #6
    //   714: aload #5
    //   716: iconst_0
    //   717: aload #7
    //   719: astore #5
    //   721: aload #4
    //   723: aload #5
    //   725: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   730: aload #5
    //   732: goto -> 737
    //   735: aload #6
    //   737: checkcast kotlin/reflect/KFunction
    //   740: dup
    //   741: astore #4
    //   743: checkcast kotlin/jvm/functions/Function0
    //   746: aload #9
    //   748: bipush #112
    //   750: iload_3
    //   751: iconst_3
    //   752: ishl
    //   753: iand
    //   754: iconst_4
    //   755: invokestatic DesktopLockManagementForm : (Lcom/aibrowser/desktop/DesktopLockForm;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   758: goto -> 923
    //   761: aload #9
    //   763: ldc -1634650144
    //   765: invokeinterface startReplaceGroup : (I)V
    //   770: aload #4
    //   772: aload #5
    //   774: dup
    //   775: astore #4
    //   777: dup
    //   778: astore #4
    //   780: invokeinterface getValue : ()Ljava/lang/Object;
    //   785: checkcast java/lang/Boolean
    //   788: invokevirtual booleanValue : ()Z
    //   791: aload #6
    //   793: dup
    //   794: astore #4
    //   796: dup
    //   797: astore #4
    //   799: invokeinterface getValue : ()Ljava/lang/Object;
    //   804: checkcast java/lang/Boolean
    //   807: invokevirtual booleanValue : ()Z
    //   810: aload_0
    //   811: aload #9
    //   813: iconst_0
    //   814: sipush #7168
    //   817: iload_3
    //   818: bipush #9
    //   820: ishl
    //   821: iand
    //   822: ior
    //   823: invokestatic DesktopLockPolicyControls : (Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;ZZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V
    //   826: aload #7
    //   828: dup
    //   829: astore #4
    //   831: dup
    //   832: astore #4
    //   834: invokeinterface getValue : ()Ljava/lang/Object;
    //   839: checkcast com/aibrowser/desktop/DesktopLockFeedback
    //   842: dup
    //   843: astore #4
    //   845: ifnonnull -> 867
    //   848: aload #9
    //   850: ldc -1634557238
    //   852: invokeinterface startReplaceGroup : (I)V
    //   857: aload #9
    //   859: invokeinterface endReplaceGroup : ()V
    //   864: goto -> 923
    //   867: aload #9
    //   869: ldc -1634557237
    //   871: invokeinterface startReplaceGroup : (I)V
    //   876: aload #4
    //   878: dup
    //   879: astore_3
    //   880: invokevirtual getResult : ()Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   883: invokestatic desktopLockResultMessage : (Lcom/aibrowser/desktop/security/DesktopAppLockResult;)Ljava/lang/String;
    //   886: aconst_null
    //   887: lconst_0
    //   888: aconst_null
    //   889: lconst_0
    //   890: aconst_null
    //   891: aconst_null
    //   892: aconst_null
    //   893: lconst_0
    //   894: aconst_null
    //   895: aconst_null
    //   896: lconst_0
    //   897: iconst_0
    //   898: iconst_0
    //   899: iconst_0
    //   900: iconst_0
    //   901: aconst_null
    //   902: aconst_null
    //   903: aload #9
    //   905: iconst_0
    //   906: iconst_0
    //   907: ldc 262142
    //   909: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   912: aload #9
    //   914: invokeinterface endReplaceGroup : ()V
    //   919: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   922: pop
    //   923: aload #9
    //   925: invokeinterface endReplaceGroup : ()V
    //   930: aload #11
    //   932: invokeinterface endNode : ()V
    //   937: goto -> 946
    //   940: aload_1
    //   941: invokeinterface skipToGroupEnd : ()V
    //   946: aload_1
    //   947: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   952: dup
    //   953: ifnull -> 969
    //   956: aload_0
    //   957: iload_2
    //   958: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;I)Lkotlin/jvm/functions/Function2;
    //   963: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   968: return
    //   969: pop
    //   970: return
  }
  
  private static final void DesktopLockPolicyControls(DesktopAppLockPolicy paramDesktopAppLockPolicy, boolean paramBoolean1, boolean paramBoolean2, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -175274159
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
    //   75: iload_1
    //   76: invokeinterface changed : (Z)Z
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
    //   210: ifeq -> 948
    //   213: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   216: checkcast androidx/compose/ui/Modifier
    //   219: fconst_0
    //   220: iconst_1
    //   221: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   224: astore #7
    //   226: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   229: pop
    //   230: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   233: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   236: astore #8
    //   238: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   241: pop
    //   242: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   245: astore #9
    //   247: aload #4
    //   249: astore #10
    //   251: aload #8
    //   253: aload #9
    //   255: aload #10
    //   257: bipush #54
    //   259: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   262: astore #8
    //   264: aload #7
    //   266: astore #7
    //   268: aload #8
    //   270: astore #8
    //   272: aload #10
    //   274: dup
    //   275: astore #9
    //   277: iconst_0
    //   278: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   281: invokestatic hashCode : (J)I
    //   284: istore #10
    //   286: aload #9
    //   288: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   293: astore #11
    //   295: aload #9
    //   297: aload #7
    //   299: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   302: astore #7
    //   304: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   307: pop
    //   308: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   311: astore #12
    //   313: aload #9
    //   315: dup
    //   316: astore #9
    //   318: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   323: instanceof androidx/compose/runtime/Applier
    //   326: ifne -> 332
    //   329: invokestatic invalidApplier : ()V
    //   332: aload #9
    //   334: invokeinterface startReusableNode : ()V
    //   339: aload #9
    //   341: invokeinterface getInserting : ()Z
    //   346: ifeq -> 361
    //   349: aload #9
    //   351: aload #12
    //   353: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   358: goto -> 368
    //   361: aload #9
    //   363: invokeinterface useNode : ()V
    //   368: aload #9
    //   370: dup
    //   371: astore #12
    //   373: dup
    //   374: astore #12
    //   376: aload #8
    //   378: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   381: pop
    //   382: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   385: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   388: aload #12
    //   390: aload #11
    //   392: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   395: pop
    //   396: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   399: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   402: aload #12
    //   404: iload #10
    //   406: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   409: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   412: pop
    //   413: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   416: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   419: aload #12
    //   421: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   424: pop
    //   425: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   428: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   431: aload #12
    //   433: aload #7
    //   435: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   438: pop
    //   439: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   442: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   445: aload #9
    //   447: astore #7
    //   449: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   452: aload #7
    //   454: astore #7
    //   456: checkcast androidx/compose/foundation/layout/RowScope
    //   459: astore #8
    //   461: ldc 'Master-password protection'
    //   463: aload #8
    //   465: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   468: checkcast androidx/compose/ui/Modifier
    //   471: fconst_1
    //   472: iconst_0
    //   473: iconst_2
    //   474: aconst_null
    //   475: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   478: lconst_0
    //   479: aconst_null
    //   480: lconst_0
    //   481: aconst_null
    //   482: aconst_null
    //   483: aconst_null
    //   484: lconst_0
    //   485: aconst_null
    //   486: aconst_null
    //   487: lconst_0
    //   488: iconst_0
    //   489: iconst_0
    //   490: iconst_0
    //   491: iconst_0
    //   492: aconst_null
    //   493: aconst_null
    //   494: aload #7
    //   496: bipush #6
    //   498: iconst_0
    //   499: ldc 262140
    //   501: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   504: aload_0
    //   505: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   508: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.DISABLED : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   511: if_acmpeq -> 518
    //   514: iconst_1
    //   515: goto -> 519
    //   518: iconst_0
    //   519: aload #7
    //   521: astore #8
    //   523: iload #6
    //   525: sipush #7168
    //   528: iand
    //   529: sipush #2048
    //   532: if_icmpeq -> 555
    //   535: iload #6
    //   537: sipush #4096
    //   540: iand
    //   541: ifeq -> 559
    //   544: aload #4
    //   546: aload_3
    //   547: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   552: ifeq -> 559
    //   555: iconst_1
    //   556: goto -> 560
    //   559: iconst_0
    //   560: istore #10
    //   562: aload #8
    //   564: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   569: astore #11
    //   571: iload #10
    //   573: ifne -> 588
    //   576: aload #11
    //   578: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   581: pop
    //   582: invokestatic getEmpty : ()Ljava/lang/Object;
    //   585: if_acmpne -> 618
    //   588: istore #10
    //   590: aload_3
    //   591: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function1;
    //   596: astore #11
    //   598: iload #10
    //   600: aload #11
    //   602: astore #10
    //   604: aload #8
    //   606: aload #10
    //   608: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   613: aload #10
    //   615: goto -> 620
    //   618: aload #11
    //   620: checkcast kotlin/jvm/functions/Function1
    //   623: dup
    //   624: astore #8
    //   626: aconst_null
    //   627: aconst_null
    //   628: iload_2
    //   629: ifne -> 646
    //   632: aload_0
    //   633: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   636: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.LEGACY_PLATFORM_ONLY : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   639: if_acmpeq -> 646
    //   642: iconst_1
    //   643: goto -> 647
    //   646: iconst_0
    //   647: aconst_null
    //   648: aconst_null
    //   649: aload #7
    //   651: iconst_0
    //   652: bipush #108
    //   654: invokestatic Switch : (ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   657: aload #9
    //   659: invokeinterface endNode : ()V
    //   664: aload_0
    //   665: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   668: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.DISABLED : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   671: if_acmpne -> 864
    //   674: aload #4
    //   676: ldc 1088481640
    //   678: invokeinterface startReplaceGroup : (I)V
    //   683: ldc 'Require a master password on every cold start. Forgotten passwords cannot be recovered.'
    //   685: aconst_null
    //   686: lconst_0
    //   687: aconst_null
    //   688: lconst_0
    //   689: aconst_null
    //   690: aconst_null
    //   691: aconst_null
    //   692: lconst_0
    //   693: aconst_null
    //   694: aconst_null
    //   695: lconst_0
    //   696: iconst_0
    //   697: iconst_0
    //   698: iconst_0
    //   699: iconst_0
    //   700: aconst_null
    //   701: aconst_null
    //   702: aload #4
    //   704: bipush #6
    //   706: iconst_0
    //   707: ldc 262142
    //   709: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   712: aload #4
    //   714: astore #8
    //   716: iload #6
    //   718: sipush #7168
    //   721: iand
    //   722: sipush #2048
    //   725: if_icmpeq -> 748
    //   728: iload #6
    //   730: sipush #4096
    //   733: iand
    //   734: ifeq -> 752
    //   737: aload #4
    //   739: aload_3
    //   740: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   745: ifeq -> 752
    //   748: iconst_1
    //   749: goto -> 753
    //   752: iconst_0
    //   753: istore #9
    //   755: aload #8
    //   757: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   762: astore #6
    //   764: iload #9
    //   766: ifne -> 781
    //   769: aload #6
    //   771: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   774: pop
    //   775: invokestatic getEmpty : ()Ljava/lang/Object;
    //   778: if_acmpne -> 803
    //   781: aload_3
    //   782: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function0;
    //   787: astore #7
    //   789: aload #8
    //   791: aload #7
    //   793: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   798: aload #7
    //   800: goto -> 805
    //   803: aload #6
    //   805: checkcast kotlin/jvm/functions/Function0
    //   808: dup
    //   809: astore #7
    //   811: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   814: checkcast androidx/compose/ui/Modifier
    //   817: fconst_0
    //   818: iconst_1
    //   819: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   822: iload_2
    //   823: ifne -> 830
    //   826: iconst_1
    //   827: goto -> 831
    //   830: iconst_0
    //   831: aconst_null
    //   832: aconst_null
    //   833: aconst_null
    //   834: aconst_null
    //   835: aconst_null
    //   836: aconst_null
    //   837: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   840: pop
    //   841: invokestatic getLambda$-759372634$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   844: aload #4
    //   846: ldc 805306416
    //   848: sipush #504
    //   851: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   854: aload #4
    //   856: invokeinterface endReplaceGroup : ()V
    //   861: goto -> 945
    //   864: aload_0
    //   865: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   868: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   871: if_acmpne -> 929
    //   874: aload #4
    //   876: ldc 1088799142
    //   878: invokeinterface startReplaceGroup : (I)V
    //   883: aload_0
    //   884: iload_1
    //   885: iload_2
    //   886: aload_3
    //   887: aload #4
    //   889: iconst_0
    //   890: bipush #14
    //   892: iload #6
    //   894: iand
    //   895: ior
    //   896: bipush #112
    //   898: iload #6
    //   900: iand
    //   901: ior
    //   902: sipush #896
    //   905: iload #6
    //   907: iand
    //   908: ior
    //   909: sipush #7168
    //   912: iload #6
    //   914: iand
    //   915: ior
    //   916: invokestatic DesktopMasterLockControls : (Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;ZZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V
    //   919: aload #4
    //   921: invokeinterface endReplaceGroup : ()V
    //   926: goto -> 945
    //   929: aload #4
    //   931: ldc 1088871217
    //   933: invokeinterface startReplaceGroup : (I)V
    //   938: aload #4
    //   940: invokeinterface endReplaceGroup : ()V
    //   945: goto -> 955
    //   948: aload #4
    //   950: invokeinterface skipToGroupEnd : ()V
    //   955: aload #4
    //   957: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   962: dup
    //   963: ifnull -> 983
    //   966: aload_0
    //   967: iload_1
    //   968: iload_2
    //   969: aload_3
    //   970: iload #5
    //   972: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;ZZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;I)Lkotlin/jvm/functions/Function2;
    //   977: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   982: return
    //   983: pop
    //   984: return
  }
  
  private static final void DesktopMasterLockControls(DesktopAppLockPolicy paramDesktopAppLockPolicy, boolean paramBoolean1, boolean paramBoolean2, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc 457003233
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
    //   75: iload_1
    //   76: invokeinterface changed : (Z)Z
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
    //   210: ifeq -> 1255
    //   213: aload #4
    //   215: astore #8
    //   217: iload #6
    //   219: sipush #7168
    //   222: iand
    //   223: sipush #2048
    //   226: if_icmpeq -> 249
    //   229: iload #6
    //   231: sipush #4096
    //   234: iand
    //   235: ifeq -> 253
    //   238: aload #4
    //   240: aload_3
    //   241: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   246: ifeq -> 253
    //   249: iconst_1
    //   250: goto -> 254
    //   253: iconst_0
    //   254: istore #9
    //   256: aload #8
    //   258: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   263: astore #7
    //   265: iload #9
    //   267: ifne -> 282
    //   270: aload #7
    //   272: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   275: pop
    //   276: invokestatic getEmpty : ()Ljava/lang/Object;
    //   279: if_acmpne -> 304
    //   282: aload_3
    //   283: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function0;
    //   288: astore #7
    //   290: aload #8
    //   292: aload #7
    //   294: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   299: aload #7
    //   301: goto -> 306
    //   304: aload #7
    //   306: checkcast kotlin/jvm/functions/Function0
    //   309: dup
    //   310: astore #7
    //   312: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   315: checkcast androidx/compose/ui/Modifier
    //   318: fconst_0
    //   319: iconst_1
    //   320: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   323: iload_2
    //   324: ifne -> 331
    //   327: iconst_1
    //   328: goto -> 332
    //   331: iconst_0
    //   332: aconst_null
    //   333: aconst_null
    //   334: aconst_null
    //   335: aconst_null
    //   336: aconst_null
    //   337: aconst_null
    //   338: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   341: pop
    //   342: invokestatic getLambda$-653476817$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   345: aload #4
    //   347: ldc 805306416
    //   349: sipush #504
    //   352: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   355: aload #4
    //   357: astore #8
    //   359: iload #6
    //   361: sipush #7168
    //   364: iand
    //   365: sipush #2048
    //   368: if_icmpeq -> 391
    //   371: iload #6
    //   373: sipush #4096
    //   376: iand
    //   377: ifeq -> 395
    //   380: aload #4
    //   382: aload_3
    //   383: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   388: ifeq -> 395
    //   391: iconst_1
    //   392: goto -> 396
    //   395: iconst_0
    //   396: istore #9
    //   398: aload #8
    //   400: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   405: astore #7
    //   407: iload #9
    //   409: ifne -> 424
    //   412: aload #7
    //   414: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   417: pop
    //   418: invokestatic getEmpty : ()Ljava/lang/Object;
    //   421: if_acmpne -> 446
    //   424: aload_3
    //   425: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function0;
    //   430: astore #7
    //   432: aload #8
    //   434: aload #7
    //   436: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   441: aload #7
    //   443: goto -> 448
    //   446: aload #7
    //   448: checkcast kotlin/jvm/functions/Function0
    //   451: dup
    //   452: astore #7
    //   454: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   457: checkcast androidx/compose/ui/Modifier
    //   460: fconst_0
    //   461: iconst_1
    //   462: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   465: iload_2
    //   466: ifne -> 473
    //   469: iconst_1
    //   470: goto -> 474
    //   473: iconst_0
    //   474: aconst_null
    //   475: aconst_null
    //   476: aconst_null
    //   477: aconst_null
    //   478: aconst_null
    //   479: aconst_null
    //   480: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   483: pop
    //   484: invokestatic getLambda$-621807464$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   487: aload #4
    //   489: ldc 805306416
    //   491: sipush #504
    //   494: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   497: aload #4
    //   499: astore #8
    //   501: iload #6
    //   503: sipush #7168
    //   506: iand
    //   507: sipush #2048
    //   510: if_icmpeq -> 533
    //   513: iload #6
    //   515: sipush #4096
    //   518: iand
    //   519: ifeq -> 537
    //   522: aload #4
    //   524: aload_3
    //   525: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   530: ifeq -> 537
    //   533: iconst_1
    //   534: goto -> 538
    //   537: iconst_0
    //   538: istore #9
    //   540: aload #8
    //   542: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   547: astore #7
    //   549: iload #9
    //   551: ifne -> 566
    //   554: aload #7
    //   556: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   559: pop
    //   560: invokestatic getEmpty : ()Ljava/lang/Object;
    //   563: if_acmpne -> 593
    //   566: new com/aibrowser/desktop/DesktopSettingsPanelKt$DesktopMasterLockControls$3$1
    //   569: dup
    //   570: aload_3
    //   571: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)V
    //   574: checkcast kotlin/reflect/KFunction
    //   577: astore #7
    //   579: aload #8
    //   581: aload #7
    //   583: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   588: aload #7
    //   590: goto -> 595
    //   593: aload #7
    //   595: checkcast kotlin/reflect/KFunction
    //   598: dup
    //   599: astore #7
    //   601: checkcast kotlin/jvm/functions/Function0
    //   604: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   607: checkcast androidx/compose/ui/Modifier
    //   610: fconst_0
    //   611: iconst_1
    //   612: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   615: iload_2
    //   616: ifne -> 623
    //   619: iconst_1
    //   620: goto -> 624
    //   623: iconst_0
    //   624: aconst_null
    //   625: aconst_null
    //   626: aconst_null
    //   627: aconst_null
    //   628: aconst_null
    //   629: aconst_null
    //   630: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   633: pop
    //   634: invokestatic getLambda$-39582991$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   637: aload #4
    //   639: ldc 805306416
    //   641: sipush #504
    //   644: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   647: ldc 'Lock after leaving the browser'
    //   649: invokestatic getDesktopLockTimeoutChoices : ()Ljava/util/List;
    //   652: checkcast java/lang/Iterable
    //   655: astore #7
    //   657: astore #8
    //   659: aload #7
    //   661: invokeinterface iterator : ()Ljava/util/Iterator;
    //   666: astore #9
    //   668: aload #9
    //   670: invokeinterface hasNext : ()Z
    //   675: ifeq -> 717
    //   678: aload #9
    //   680: invokeinterface next : ()Ljava/lang/Object;
    //   685: dup
    //   686: astore #10
    //   688: checkcast kotlin/Pair
    //   691: dup
    //   692: astore #7
    //   694: invokevirtual getFirst : ()Ljava/lang/Object;
    //   697: aload_0
    //   698: invokevirtual getTimeout : ()Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
    //   701: if_acmpne -> 708
    //   704: iconst_1
    //   705: goto -> 709
    //   708: iconst_0
    //   709: ifeq -> 668
    //   712: aload #10
    //   714: goto -> 727
    //   717: new java/util/NoSuchElementException
    //   720: dup
    //   721: ldc 'Collection contains no element matching the predicate.'
    //   723: invokespecial <init> : (Ljava/lang/String;)V
    //   726: athrow
    //   727: aload #8
    //   729: swap
    //   730: checkcast kotlin/Pair
    //   733: invokevirtual getSecond : ()Ljava/lang/Object;
    //   736: checkcast java/lang/String
    //   739: ldc -1374177195
    //   741: iconst_1
    //   742: aload_3
    //   743: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function2;
    //   748: aload #4
    //   750: bipush #54
    //   752: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   755: checkcast kotlin/jvm/functions/Function2
    //   758: aload #4
    //   760: sipush #390
    //   763: invokestatic ChoiceRow : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   766: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   769: checkcast androidx/compose/ui/Modifier
    //   772: fconst_0
    //   773: iconst_1
    //   774: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   777: astore #7
    //   779: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   782: pop
    //   783: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   786: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   789: astore #8
    //   791: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   794: pop
    //   795: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   798: astore #9
    //   800: aload #4
    //   802: astore #10
    //   804: aload #8
    //   806: aload #9
    //   808: aload #10
    //   810: bipush #54
    //   812: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   815: astore #8
    //   817: aload #7
    //   819: astore #7
    //   821: aload #8
    //   823: astore #8
    //   825: aload #10
    //   827: dup
    //   828: astore #9
    //   830: iconst_0
    //   831: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   834: invokestatic hashCode : (J)I
    //   837: istore #10
    //   839: aload #9
    //   841: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   846: astore #11
    //   848: aload #9
    //   850: aload #7
    //   852: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   855: astore #7
    //   857: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   860: pop
    //   861: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   864: astore #12
    //   866: aload #9
    //   868: dup
    //   869: astore #9
    //   871: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   876: instanceof androidx/compose/runtime/Applier
    //   879: ifne -> 885
    //   882: invokestatic invalidApplier : ()V
    //   885: aload #9
    //   887: invokeinterface startReusableNode : ()V
    //   892: aload #9
    //   894: invokeinterface getInserting : ()Z
    //   899: ifeq -> 914
    //   902: aload #9
    //   904: aload #12
    //   906: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   911: goto -> 921
    //   914: aload #9
    //   916: invokeinterface useNode : ()V
    //   921: aload #9
    //   923: dup
    //   924: astore #12
    //   926: dup
    //   927: astore #12
    //   929: aload #8
    //   931: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   934: pop
    //   935: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   938: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   941: aload #12
    //   943: aload #11
    //   945: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   948: pop
    //   949: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   952: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   955: aload #12
    //   957: iload #10
    //   959: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   962: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   965: pop
    //   966: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   969: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   972: aload #12
    //   974: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   977: pop
    //   978: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   981: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   984: aload #12
    //   986: aload #7
    //   988: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   991: pop
    //   992: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   995: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   998: aload #9
    //   1000: astore #7
    //   1002: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   1005: aload #7
    //   1007: astore #7
    //   1009: checkcast androidx/compose/foundation/layout/RowScope
    //   1012: astore #8
    //   1014: ldc 'Windows Hello quick unlock'
    //   1016: aload #8
    //   1018: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1021: checkcast androidx/compose/ui/Modifier
    //   1024: fconst_1
    //   1025: iconst_0
    //   1026: iconst_2
    //   1027: aconst_null
    //   1028: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1031: lconst_0
    //   1032: aconst_null
    //   1033: lconst_0
    //   1034: aconst_null
    //   1035: aconst_null
    //   1036: aconst_null
    //   1037: lconst_0
    //   1038: aconst_null
    //   1039: aconst_null
    //   1040: lconst_0
    //   1041: iconst_0
    //   1042: iconst_0
    //   1043: iconst_0
    //   1044: iconst_0
    //   1045: aconst_null
    //   1046: aconst_null
    //   1047: aload #7
    //   1049: bipush #6
    //   1051: iconst_0
    //   1052: ldc 262140
    //   1054: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1057: aload_0
    //   1058: invokevirtual getQuickUnlockEnabled : ()Z
    //   1061: aload #7
    //   1063: astore #8
    //   1065: iload #6
    //   1067: sipush #7168
    //   1070: iand
    //   1071: sipush #2048
    //   1074: if_icmpeq -> 1097
    //   1077: iload #6
    //   1079: sipush #4096
    //   1082: iand
    //   1083: ifeq -> 1101
    //   1086: aload #4
    //   1088: aload_3
    //   1089: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1094: ifeq -> 1101
    //   1097: iconst_1
    //   1098: goto -> 1102
    //   1101: iconst_0
    //   1102: istore #6
    //   1104: aload #8
    //   1106: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1111: astore #10
    //   1113: iload #6
    //   1115: ifne -> 1130
    //   1118: aload #10
    //   1120: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1123: pop
    //   1124: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1127: if_acmpne -> 1165
    //   1130: istore #6
    //   1132: new com/aibrowser/desktop/DesktopSettingsPanelKt$DesktopMasterLockControls$6$1$1
    //   1135: dup
    //   1136: aload_3
    //   1137: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)V
    //   1140: checkcast kotlin/reflect/KFunction
    //   1143: astore #10
    //   1145: iload #6
    //   1147: aload #10
    //   1149: astore #6
    //   1151: aload #8
    //   1153: aload #6
    //   1155: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1160: aload #6
    //   1162: goto -> 1167
    //   1165: aload #10
    //   1167: checkcast kotlin/reflect/KFunction
    //   1170: dup
    //   1171: astore #6
    //   1173: checkcast kotlin/jvm/functions/Function1
    //   1176: aconst_null
    //   1177: aconst_null
    //   1178: iload_2
    //   1179: ifne -> 1197
    //   1182: iload_1
    //   1183: ifne -> 1193
    //   1186: aload_0
    //   1187: invokevirtual getQuickUnlockEnabled : ()Z
    //   1190: ifeq -> 1197
    //   1193: iconst_1
    //   1194: goto -> 1198
    //   1197: iconst_0
    //   1198: aconst_null
    //   1199: aconst_null
    //   1200: aload #7
    //   1202: iconst_0
    //   1203: bipush #108
    //   1205: invokestatic Switch : (ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   1208: aload #9
    //   1210: invokeinterface endNode : ()V
    //   1215: iload_1
    //   1216: ifeq -> 1224
    //   1219: ldc 'Windows verification is available. Your master password always remains an option.'
    //   1221: goto -> 1226
    //   1224: ldc 'Windows verification is unavailable. Use your master password; check Windows sign-in settings to enable quick unlock.'
    //   1226: aconst_null
    //   1227: lconst_0
    //   1228: aconst_null
    //   1229: lconst_0
    //   1230: aconst_null
    //   1231: aconst_null
    //   1232: aconst_null
    //   1233: lconst_0
    //   1234: aconst_null
    //   1235: aconst_null
    //   1236: lconst_0
    //   1237: iconst_0
    //   1238: iconst_0
    //   1239: iconst_0
    //   1240: iconst_0
    //   1241: aconst_null
    //   1242: aconst_null
    //   1243: aload #4
    //   1245: iconst_0
    //   1246: iconst_0
    //   1247: ldc 262142
    //   1249: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1252: goto -> 1262
    //   1255: aload #4
    //   1257: invokeinterface skipToGroupEnd : ()V
    //   1262: aload #4
    //   1264: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1269: dup
    //   1270: ifnull -> 1290
    //   1273: aload_0
    //   1274: iload_1
    //   1275: iload_2
    //   1276: aload_3
    //   1277: iload #5
    //   1279: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;ZZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;I)Lkotlin/jvm/functions/Function2;
    //   1284: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1289: return
    //   1290: pop
    //   1291: return
  }
  
  private static final void BackupControls(DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -1962697220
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
    //   74: ifeq -> 1076
    //   77: aload_1
    //   78: dup
    //   79: astore #6
    //   81: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   86: dup
    //   87: astore #4
    //   89: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   92: pop
    //   93: invokestatic getEmpty : ()Ljava/lang/Object;
    //   96: if_acmpne -> 123
    //   99: ldc ''
    //   101: aconst_null
    //   102: iconst_2
    //   103: aconst_null
    //   104: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   107: astore #7
    //   109: aload #6
    //   111: aload #7
    //   113: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   118: aload #7
    //   120: goto -> 125
    //   123: aload #4
    //   125: checkcast androidx/compose/runtime/MutableState
    //   128: dup
    //   129: astore #5
    //   131: astore #4
    //   133: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   136: pop
    //   137: ldc 8.0
    //   139: invokestatic constructor-impl : (F)F
    //   142: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   145: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   148: astore #6
    //   150: aload_1
    //   151: astore #8
    //   153: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   156: checkcast androidx/compose/ui/Modifier
    //   159: astore #5
    //   161: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   164: pop
    //   165: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   168: astore #7
    //   170: aload #6
    //   172: aload #7
    //   174: aload #8
    //   176: bipush #6
    //   178: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   181: astore #7
    //   183: aload #5
    //   185: astore #5
    //   187: aload #7
    //   189: astore #6
    //   191: aload #8
    //   193: dup
    //   194: astore #7
    //   196: iconst_0
    //   197: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   200: invokestatic hashCode : (J)I
    //   203: istore #8
    //   205: aload #7
    //   207: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   212: astore #9
    //   214: aload #7
    //   216: aload #5
    //   218: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   221: astore #5
    //   223: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   226: pop
    //   227: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   230: astore #10
    //   232: aload #7
    //   234: dup
    //   235: astore #7
    //   237: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   242: instanceof androidx/compose/runtime/Applier
    //   245: ifne -> 251
    //   248: invokestatic invalidApplier : ()V
    //   251: aload #7
    //   253: invokeinterface startReusableNode : ()V
    //   258: aload #7
    //   260: invokeinterface getInserting : ()Z
    //   265: ifeq -> 280
    //   268: aload #7
    //   270: aload #10
    //   272: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   277: goto -> 287
    //   280: aload #7
    //   282: invokeinterface useNode : ()V
    //   287: aload #7
    //   289: dup
    //   290: astore #11
    //   292: dup
    //   293: astore #10
    //   295: aload #6
    //   297: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   300: pop
    //   301: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   304: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   307: aload #10
    //   309: aload #9
    //   311: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   314: pop
    //   315: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   318: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   321: aload #10
    //   323: iload #8
    //   325: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   328: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   331: pop
    //   332: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   335: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   338: aload #10
    //   340: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   343: pop
    //   344: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   347: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   350: aload #10
    //   352: aload #5
    //   354: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   357: pop
    //   358: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   361: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   364: aload #7
    //   366: astore #5
    //   368: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   371: aload #5
    //   373: astore #5
    //   375: checkcast androidx/compose/foundation/layout/ColumnScope
    //   378: pop
    //   379: ldc 'Encrypted backup and device transfer'
    //   381: aload #5
    //   383: bipush #6
    //   385: invokestatic SectionTitle : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   388: ldc 'Passwords, cookies, private tabs, AI context, credentials, downloads, offline archives, and installed web-app shortcuts are always excluded.'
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
    //   406: aconst_null
    //   407: aload #5
    //   409: iconst_0
    //   410: iconst_0
    //   411: ldc 262142
    //   413: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   416: aload #4
    //   418: invokestatic BackupControls$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   421: aload #5
    //   423: dup
    //   424: astore #6
    //   426: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   431: dup
    //   432: astore #8
    //   434: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   437: pop
    //   438: invokestatic getEmpty : ()Ljava/lang/Object;
    //   441: if_acmpne -> 472
    //   444: astore #8
    //   446: aload #4
    //   448: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   453: aload #8
    //   455: swap
    //   456: astore #9
    //   458: aload #6
    //   460: aload #9
    //   462: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   467: aload #9
    //   469: goto -> 474
    //   472: aload #8
    //   474: checkcast kotlin/jvm/functions/Function1
    //   477: dup
    //   478: astore #9
    //   480: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   483: checkcast androidx/compose/ui/Modifier
    //   486: fconst_0
    //   487: iconst_1
    //   488: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   491: iconst_0
    //   492: iconst_0
    //   493: aconst_null
    //   494: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   497: pop
    //   498: invokestatic getLambda$-2073252724$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   501: aconst_null
    //   502: aconst_null
    //   503: aconst_null
    //   504: aconst_null
    //   505: aconst_null
    //   506: aconst_null
    //   507: iconst_0
    //   508: new androidx/compose/ui/text/input/PasswordVisualTransformation
    //   511: dup
    //   512: iconst_0
    //   513: iconst_1
    //   514: invokespecial <init> : (CI)V
    //   517: checkcast androidx/compose/ui/text/input/VisualTransformation
    //   520: aconst_null
    //   521: aconst_null
    //   522: iconst_1
    //   523: iconst_0
    //   524: iconst_0
    //   525: aconst_null
    //   526: aconst_null
    //   527: aconst_null
    //   528: aload #5
    //   530: ldc 1573296
    //   532: ldc 12582912
    //   534: iconst_0
    //   535: ldc 8241080
    //   537: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   540: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   543: pop
    //   544: ldc 8.0
    //   546: invokestatic constructor-impl : (F)F
    //   549: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   552: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   555: astore #6
    //   557: aload #5
    //   559: astore #8
    //   561: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   564: checkcast androidx/compose/ui/Modifier
    //   567: astore #9
    //   569: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   572: pop
    //   573: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   576: astore #5
    //   578: aload #6
    //   580: aload #5
    //   582: aload #8
    //   584: bipush #6
    //   586: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   589: astore #5
    //   591: aload #9
    //   593: astore #9
    //   595: aload #5
    //   597: astore #5
    //   599: aload #8
    //   601: dup
    //   602: astore #6
    //   604: iconst_0
    //   605: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   608: invokestatic hashCode : (J)I
    //   611: istore #8
    //   613: aload #6
    //   615: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   620: astore #10
    //   622: aload #6
    //   624: aload #9
    //   626: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   629: astore #9
    //   631: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   634: pop
    //   635: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   638: astore #11
    //   640: aload #6
    //   642: dup
    //   643: astore #6
    //   645: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   650: instanceof androidx/compose/runtime/Applier
    //   653: ifne -> 659
    //   656: invokestatic invalidApplier : ()V
    //   659: aload #6
    //   661: invokeinterface startReusableNode : ()V
    //   666: aload #6
    //   668: invokeinterface getInserting : ()Z
    //   673: ifeq -> 688
    //   676: aload #6
    //   678: aload #11
    //   680: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   685: goto -> 695
    //   688: aload #6
    //   690: invokeinterface useNode : ()V
    //   695: aload #6
    //   697: dup
    //   698: astore #11
    //   700: dup
    //   701: astore #11
    //   703: aload #5
    //   705: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   708: pop
    //   709: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   712: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   715: aload #11
    //   717: aload #10
    //   719: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   722: pop
    //   723: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   726: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   729: aload #11
    //   731: iload #8
    //   733: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   736: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   739: pop
    //   740: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   743: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   746: aload #11
    //   748: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   751: pop
    //   752: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   755: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   758: aload #11
    //   760: aload #9
    //   762: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   765: pop
    //   766: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   769: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   772: aload #6
    //   774: astore #5
    //   776: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   779: aload #5
    //   781: astore #5
    //   783: checkcast androidx/compose/foundation/layout/RowScope
    //   786: pop
    //   787: aload #5
    //   789: astore #8
    //   791: iload_3
    //   792: bipush #14
    //   794: iand
    //   795: iconst_4
    //   796: if_icmpeq -> 816
    //   799: iload_3
    //   800: bipush #8
    //   802: iand
    //   803: ifeq -> 820
    //   806: aload_1
    //   807: aload_0
    //   808: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   813: ifeq -> 820
    //   816: iconst_1
    //   817: goto -> 821
    //   820: iconst_0
    //   821: istore #9
    //   823: aload #8
    //   825: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   830: astore #10
    //   832: iload #9
    //   834: ifne -> 849
    //   837: aload #10
    //   839: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   842: pop
    //   843: invokestatic getEmpty : ()Ljava/lang/Object;
    //   846: if_acmpne -> 873
    //   849: aload_0
    //   850: aload #4
    //   852: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   857: astore #9
    //   859: aload #8
    //   861: aload #9
    //   863: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   868: aload #9
    //   870: goto -> 875
    //   873: aload #10
    //   875: checkcast kotlin/jvm/functions/Function0
    //   878: dup
    //   879: astore #8
    //   881: aconst_null
    //   882: aload #4
    //   884: invokestatic BackupControls$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   887: invokevirtual length : ()I
    //   890: bipush #12
    //   892: if_icmplt -> 899
    //   895: iconst_1
    //   896: goto -> 900
    //   899: iconst_0
    //   900: aconst_null
    //   901: aconst_null
    //   902: aconst_null
    //   903: aconst_null
    //   904: aconst_null
    //   905: aconst_null
    //   906: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   909: pop
    //   910: invokestatic getLambda$195845064$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   913: aload #5
    //   915: ldc 805306368
    //   917: sipush #506
    //   920: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   923: aload #5
    //   925: astore #8
    //   927: iload_3
    //   928: bipush #14
    //   930: iand
    //   931: iconst_4
    //   932: if_icmpeq -> 952
    //   935: iload_3
    //   936: bipush #8
    //   938: iand
    //   939: ifeq -> 956
    //   942: aload_1
    //   943: aload_0
    //   944: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   949: ifeq -> 956
    //   952: iconst_1
    //   953: goto -> 957
    //   956: iconst_0
    //   957: istore #9
    //   959: aload #8
    //   961: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   966: astore #10
    //   968: iload #9
    //   970: ifne -> 985
    //   973: aload #10
    //   975: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   978: pop
    //   979: invokestatic getEmpty : ()Ljava/lang/Object;
    //   982: if_acmpne -> 1009
    //   985: aload_0
    //   986: aload #4
    //   988: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   993: astore #9
    //   995: aload #8
    //   997: aload #9
    //   999: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1004: aload #9
    //   1006: goto -> 1011
    //   1009: aload #10
    //   1011: checkcast kotlin/jvm/functions/Function0
    //   1014: dup
    //   1015: astore #8
    //   1017: aconst_null
    //   1018: aload #4
    //   1020: invokestatic BackupControls$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   1023: invokevirtual length : ()I
    //   1026: bipush #12
    //   1028: if_icmplt -> 1035
    //   1031: iconst_1
    //   1032: goto -> 1036
    //   1035: iconst_0
    //   1036: aconst_null
    //   1037: aconst_null
    //   1038: aconst_null
    //   1039: aconst_null
    //   1040: aconst_null
    //   1041: aconst_null
    //   1042: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   1045: pop
    //   1046: invokestatic getLambda$768092230$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1049: aload #5
    //   1051: ldc 805306368
    //   1053: sipush #506
    //   1056: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1059: aload #6
    //   1061: invokeinterface endNode : ()V
    //   1066: aload #7
    //   1068: invokeinterface endNode : ()V
    //   1073: goto -> 1082
    //   1076: aload_1
    //   1077: invokeinterface skipToGroupEnd : ()V
    //   1082: aload_1
    //   1083: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1088: dup
    //   1089: ifnull -> 1105
    //   1092: aload_0
    //   1093: iload_2
    //   1094: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1099: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1104: return
    //   1105: pop
    //   1106: return
  }
  
  private static final void SectionTitle(String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -1789402710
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
    //   57: ifeq -> 101
    //   60: aload_0
    //   61: aconst_null
    //   62: lconst_0
    //   63: aconst_null
    //   64: lconst_0
    //   65: aconst_null
    //   66: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   69: pop
    //   70: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   73: aconst_null
    //   74: lconst_0
    //   75: aconst_null
    //   76: aconst_null
    //   77: lconst_0
    //   78: iconst_0
    //   79: iconst_0
    //   80: iconst_0
    //   81: iconst_0
    //   82: aconst_null
    //   83: aconst_null
    //   84: aload_1
    //   85: ldc 1572864
    //   87: bipush #14
    //   89: iload_3
    //   90: iand
    //   91: ior
    //   92: iconst_0
    //   93: ldc 262078
    //   95: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   98: goto -> 107
    //   101: aload_1
    //   102: invokeinterface skipToGroupEnd : ()V
    //   107: aload_1
    //   108: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   113: dup
    //   114: ifnull -> 130
    //   117: aload_0
    //   118: iload_2
    //   119: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function2;
    //   124: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   129: return
    //   130: pop
    //   131: return
  }
  
  private static final void ToggleSetting(String paramString, boolean paramBoolean, Function1<? super Boolean, Unit> paramFunction1, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc 787439078
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #5
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 41
    //   21: iload #5
    //   23: aload_3
    //   24: aload_0
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #5
    //   41: iload #4
    //   43: bipush #48
    //   45: iand
    //   46: ifne -> 71
    //   49: iload #5
    //   51: aload_3
    //   52: iload_1
    //   53: invokeinterface changed : (Z)Z
    //   58: ifeq -> 66
    //   61: bipush #32
    //   63: goto -> 68
    //   66: bipush #16
    //   68: ior
    //   69: istore #5
    //   71: iload #4
    //   73: sipush #384
    //   76: iand
    //   77: ifne -> 104
    //   80: iload #5
    //   82: aload_3
    //   83: aload_2
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 98
    //   92: sipush #256
    //   95: goto -> 101
    //   98: sipush #128
    //   101: ior
    //   102: istore #5
    //   104: aload_3
    //   105: iload #5
    //   107: sipush #147
    //   110: iand
    //   111: sipush #146
    //   114: if_icmpeq -> 121
    //   117: iconst_1
    //   118: goto -> 122
    //   121: iconst_0
    //   122: iload #5
    //   124: iconst_1
    //   125: iand
    //   126: invokeinterface shouldExecute : (ZI)Z
    //   131: ifeq -> 461
    //   134: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   137: checkcast androidx/compose/ui/Modifier
    //   140: fconst_0
    //   141: iconst_1
    //   142: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   145: astore #6
    //   147: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   150: pop
    //   151: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   154: astore #8
    //   156: aload_3
    //   157: astore #9
    //   159: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   162: pop
    //   163: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   166: dup
    //   167: astore #7
    //   169: aload #8
    //   171: aload #9
    //   173: bipush #48
    //   175: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   178: astore #7
    //   180: aload #6
    //   182: astore #6
    //   184: aload #7
    //   186: astore #7
    //   188: aload #9
    //   190: dup
    //   191: astore #8
    //   193: iconst_0
    //   194: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   197: invokestatic hashCode : (J)I
    //   200: istore #9
    //   202: aload #8
    //   204: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   209: astore #10
    //   211: aload #8
    //   213: aload #6
    //   215: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   218: astore #6
    //   220: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   223: pop
    //   224: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   227: astore #11
    //   229: aload #8
    //   231: dup
    //   232: astore #8
    //   234: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   239: instanceof androidx/compose/runtime/Applier
    //   242: ifne -> 248
    //   245: invokestatic invalidApplier : ()V
    //   248: aload #8
    //   250: invokeinterface startReusableNode : ()V
    //   255: aload #8
    //   257: invokeinterface getInserting : ()Z
    //   262: ifeq -> 277
    //   265: aload #8
    //   267: aload #11
    //   269: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   274: goto -> 284
    //   277: aload #8
    //   279: invokeinterface useNode : ()V
    //   284: aload #8
    //   286: dup
    //   287: astore #11
    //   289: dup
    //   290: astore #11
    //   292: aload #7
    //   294: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   297: pop
    //   298: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   301: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   304: aload #11
    //   306: aload #10
    //   308: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   311: pop
    //   312: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   315: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   318: aload #11
    //   320: iload #9
    //   322: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   325: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   328: pop
    //   329: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   332: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   335: aload #11
    //   337: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   340: pop
    //   341: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   344: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   347: aload #11
    //   349: aload #6
    //   351: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   354: pop
    //   355: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   358: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   361: aload #8
    //   363: astore #6
    //   365: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   368: aload #6
    //   370: astore #6
    //   372: checkcast androidx/compose/foundation/layout/RowScope
    //   375: astore #7
    //   377: aload_0
    //   378: aload #7
    //   380: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   383: checkcast androidx/compose/ui/Modifier
    //   386: fconst_1
    //   387: iconst_0
    //   388: iconst_2
    //   389: aconst_null
    //   390: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   393: lconst_0
    //   394: aconst_null
    //   395: lconst_0
    //   396: aconst_null
    //   397: aconst_null
    //   398: aconst_null
    //   399: lconst_0
    //   400: aconst_null
    //   401: aconst_null
    //   402: lconst_0
    //   403: iconst_0
    //   404: iconst_0
    //   405: iconst_0
    //   406: iconst_0
    //   407: aconst_null
    //   408: aconst_null
    //   409: aload #6
    //   411: bipush #14
    //   413: iload #5
    //   415: iand
    //   416: iconst_0
    //   417: ldc 262140
    //   419: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   422: iload_1
    //   423: aload_2
    //   424: aconst_null
    //   425: aconst_null
    //   426: iconst_0
    //   427: aconst_null
    //   428: aconst_null
    //   429: aload #6
    //   431: bipush #14
    //   433: iload #5
    //   435: iconst_3
    //   436: ishr
    //   437: iand
    //   438: bipush #112
    //   440: iload #5
    //   442: iconst_3
    //   443: ishr
    //   444: iand
    //   445: ior
    //   446: bipush #124
    //   448: invokestatic Switch : (ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/SwitchColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   451: aload #8
    //   453: invokeinterface endNode : ()V
    //   458: goto -> 467
    //   461: aload_3
    //   462: invokeinterface skipToGroupEnd : ()V
    //   467: aload_3
    //   468: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   473: dup
    //   474: ifnull -> 493
    //   477: aload_0
    //   478: iload_1
    //   479: aload_2
    //   480: iload #4
    //   482: <illegal opcode> invoke : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;I)Lkotlin/jvm/functions/Function2;
    //   487: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   492: return
    //   493: pop
    //   494: return
  }
  
  private static final void ChoiceRow(String paramString1, String paramString2, Function2<? super Composer, ? super Integer, Unit> paramFunction2, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -1757427136
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #5
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 41
    //   21: iload #5
    //   23: aload_3
    //   24: aload_0
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #5
    //   41: iload #4
    //   43: bipush #48
    //   45: iand
    //   46: ifne -> 71
    //   49: iload #5
    //   51: aload_3
    //   52: aload_1
    //   53: invokeinterface changed : (Ljava/lang/Object;)Z
    //   58: ifeq -> 66
    //   61: bipush #32
    //   63: goto -> 68
    //   66: bipush #16
    //   68: ior
    //   69: istore #5
    //   71: iload #4
    //   73: sipush #384
    //   76: iand
    //   77: ifne -> 104
    //   80: iload #5
    //   82: aload_3
    //   83: aload_2
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 98
    //   92: sipush #256
    //   95: goto -> 101
    //   98: sipush #128
    //   101: ior
    //   102: istore #5
    //   104: aload_3
    //   105: iload #5
    //   107: sipush #147
    //   110: iand
    //   111: sipush #146
    //   114: if_icmpeq -> 121
    //   117: iconst_1
    //   118: goto -> 122
    //   121: iconst_0
    //   122: iload #5
    //   124: iconst_1
    //   125: iand
    //   126: invokeinterface shouldExecute : (ZI)Z
    //   131: ifeq -> 963
    //   134: aload_3
    //   135: dup
    //   136: astore #8
    //   138: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   143: dup
    //   144: astore #6
    //   146: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   149: pop
    //   150: invokestatic getEmpty : ()Ljava/lang/Object;
    //   153: if_acmpne -> 181
    //   156: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   159: aconst_null
    //   160: iconst_2
    //   161: aconst_null
    //   162: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   165: astore #9
    //   167: aload #8
    //   169: aload #9
    //   171: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   176: aload #9
    //   178: goto -> 183
    //   181: aload #6
    //   183: checkcast androidx/compose/runtime/MutableState
    //   186: dup
    //   187: astore #7
    //   189: astore #6
    //   191: aload_3
    //   192: astore #10
    //   194: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   197: checkcast androidx/compose/ui/Modifier
    //   200: astore #7
    //   202: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   205: pop
    //   206: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   209: astore #8
    //   211: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   214: pop
    //   215: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   218: astore #9
    //   220: aload #8
    //   222: aload #9
    //   224: aload #10
    //   226: iconst_0
    //   227: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   230: astore #9
    //   232: aload #7
    //   234: astore #7
    //   236: aload #9
    //   238: astore #8
    //   240: aload #10
    //   242: dup
    //   243: astore #9
    //   245: iconst_0
    //   246: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   249: invokestatic hashCode : (J)I
    //   252: istore #10
    //   254: aload #9
    //   256: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   261: astore #11
    //   263: aload #9
    //   265: aload #7
    //   267: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   270: astore #7
    //   272: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   275: pop
    //   276: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   279: astore #12
    //   281: aload #9
    //   283: dup
    //   284: astore #9
    //   286: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   291: instanceof androidx/compose/runtime/Applier
    //   294: ifne -> 300
    //   297: invokestatic invalidApplier : ()V
    //   300: aload #9
    //   302: invokeinterface startReusableNode : ()V
    //   307: aload #9
    //   309: invokeinterface getInserting : ()Z
    //   314: ifeq -> 329
    //   317: aload #9
    //   319: aload #12
    //   321: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   326: goto -> 336
    //   329: aload #9
    //   331: invokeinterface useNode : ()V
    //   336: aload #9
    //   338: dup
    //   339: astore #14
    //   341: dup
    //   342: astore #12
    //   344: aload #8
    //   346: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   349: pop
    //   350: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   353: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   356: aload #12
    //   358: aload #11
    //   360: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   363: pop
    //   364: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   367: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   370: aload #12
    //   372: iload #10
    //   374: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   377: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   380: pop
    //   381: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   384: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   387: aload #12
    //   389: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   392: pop
    //   393: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   396: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   399: aload #12
    //   401: aload #7
    //   403: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   406: pop
    //   407: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   410: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   413: aload #9
    //   415: astore #7
    //   417: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   420: aload #7
    //   422: astore #7
    //   424: checkcast androidx/compose/foundation/layout/ColumnScope
    //   427: pop
    //   428: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   431: checkcast androidx/compose/ui/Modifier
    //   434: fconst_0
    //   435: iconst_1
    //   436: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   439: iconst_0
    //   440: aconst_null
    //   441: aconst_null
    //   442: aconst_null
    //   443: aload #7
    //   445: dup
    //   446: astore #8
    //   448: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   453: dup
    //   454: astore #10
    //   456: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   459: pop
    //   460: invokestatic getEmpty : ()Ljava/lang/Object;
    //   463: if_acmpne -> 505
    //   466: pop
    //   467: pop
    //   468: pop
    //   469: pop
    //   470: astore #10
    //   472: aload #6
    //   474: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   479: astore #11
    //   481: aload #10
    //   483: iconst_0
    //   484: aconst_null
    //   485: aconst_null
    //   486: aconst_null
    //   487: aload #11
    //   489: astore #10
    //   491: aload #8
    //   493: aload #10
    //   495: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   500: aload #10
    //   502: goto -> 507
    //   505: aload #10
    //   507: checkcast kotlin/jvm/functions/Function0
    //   510: dup
    //   511: astore #12
    //   513: bipush #15
    //   515: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   518: fconst_0
    //   519: ldc 8.0
    //   521: invokestatic constructor-impl : (F)F
    //   524: iconst_1
    //   525: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   528: astore #12
    //   530: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   533: pop
    //   534: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   537: astore #10
    //   539: aload #7
    //   541: astore #11
    //   543: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   546: pop
    //   547: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   550: dup
    //   551: astore #8
    //   553: aload #10
    //   555: aload #11
    //   557: bipush #48
    //   559: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   562: astore #8
    //   564: aload #12
    //   566: astore #10
    //   568: aload #8
    //   570: astore #8
    //   572: aload #11
    //   574: dup
    //   575: astore #11
    //   577: iconst_0
    //   578: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   581: invokestatic hashCode : (J)I
    //   584: istore #12
    //   586: aload #11
    //   588: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   593: astore #13
    //   595: aload #11
    //   597: aload #10
    //   599: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   602: astore #10
    //   604: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   607: pop
    //   608: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   611: astore #14
    //   613: aload #11
    //   615: dup
    //   616: astore #11
    //   618: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   623: instanceof androidx/compose/runtime/Applier
    //   626: ifne -> 632
    //   629: invokestatic invalidApplier : ()V
    //   632: aload #11
    //   634: invokeinterface startReusableNode : ()V
    //   639: aload #11
    //   641: invokeinterface getInserting : ()Z
    //   646: ifeq -> 661
    //   649: aload #11
    //   651: aload #14
    //   653: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   658: goto -> 668
    //   661: aload #11
    //   663: invokeinterface useNode : ()V
    //   668: aload #11
    //   670: dup
    //   671: astore #14
    //   673: dup
    //   674: astore #14
    //   676: aload #8
    //   678: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   681: pop
    //   682: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   685: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   688: aload #14
    //   690: aload #13
    //   692: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   695: pop
    //   696: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   699: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   702: aload #14
    //   704: iload #12
    //   706: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   709: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   712: pop
    //   713: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   716: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   719: aload #14
    //   721: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   724: pop
    //   725: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   728: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   731: aload #14
    //   733: aload #10
    //   735: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   738: pop
    //   739: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   742: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   745: aload #11
    //   747: astore #8
    //   749: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   752: aload #8
    //   754: astore #8
    //   756: checkcast androidx/compose/foundation/layout/RowScope
    //   759: astore #10
    //   761: aload_0
    //   762: aload #10
    //   764: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   767: checkcast androidx/compose/ui/Modifier
    //   770: fconst_1
    //   771: iconst_0
    //   772: iconst_2
    //   773: aconst_null
    //   774: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   777: lconst_0
    //   778: aconst_null
    //   779: lconst_0
    //   780: aconst_null
    //   781: aconst_null
    //   782: aconst_null
    //   783: lconst_0
    //   784: aconst_null
    //   785: aconst_null
    //   786: lconst_0
    //   787: iconst_0
    //   788: iconst_0
    //   789: iconst_0
    //   790: iconst_0
    //   791: aconst_null
    //   792: aconst_null
    //   793: aload #8
    //   795: bipush #14
    //   797: iload #5
    //   799: iand
    //   800: iconst_0
    //   801: ldc 262140
    //   803: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   806: aload_1
    //   807: aconst_null
    //   808: lconst_0
    //   809: aconst_null
    //   810: lconst_0
    //   811: aconst_null
    //   812: aconst_null
    //   813: aconst_null
    //   814: lconst_0
    //   815: aconst_null
    //   816: aconst_null
    //   817: lconst_0
    //   818: iconst_0
    //   819: iconst_0
    //   820: iconst_0
    //   821: iconst_0
    //   822: aconst_null
    //   823: aconst_null
    //   824: aload #8
    //   826: bipush #14
    //   828: iload #5
    //   830: iconst_3
    //   831: ishr
    //   832: iand
    //   833: iconst_0
    //   834: ldc 262142
    //   836: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   839: aload #11
    //   841: invokeinterface endNode : ()V
    //   846: aload #6
    //   848: invokestatic ChoiceRow$lambda$1 : (Landroidx/compose/runtime/MutableState;)Z
    //   851: aload #7
    //   853: dup
    //   854: astore #8
    //   856: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   861: dup
    //   862: astore #10
    //   864: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   867: pop
    //   868: invokestatic getEmpty : ()Ljava/lang/Object;
    //   871: if_acmpne -> 905
    //   874: istore #10
    //   876: aload #6
    //   878: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   883: astore #5
    //   885: iload #10
    //   887: aload #5
    //   889: astore #10
    //   891: aload #8
    //   893: aload #10
    //   895: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   900: aload #10
    //   902: goto -> 907
    //   905: aload #10
    //   907: checkcast kotlin/jvm/functions/Function0
    //   910: dup
    //   911: astore #12
    //   913: aconst_null
    //   914: lconst_0
    //   915: aconst_null
    //   916: aconst_null
    //   917: aconst_null
    //   918: lconst_0
    //   919: fconst_0
    //   920: fconst_0
    //   921: aconst_null
    //   922: ldc 63674779
    //   924: iconst_1
    //   925: aload_2
    //   926: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function3;
    //   931: aload #7
    //   933: bipush #54
    //   935: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   938: checkcast kotlin/jvm/functions/Function3
    //   941: aload #7
    //   943: bipush #48
    //   945: bipush #48
    //   947: sipush #2044
    //   950: invokestatic DropdownMenu-IlH_yew : (ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/ScrollState;Landroidx/compose/ui/window/PopupProperties;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   953: aload #9
    //   955: invokeinterface endNode : ()V
    //   960: goto -> 969
    //   963: aload_3
    //   964: invokeinterface skipToGroupEnd : ()V
    //   969: aload_3
    //   970: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   975: dup
    //   976: ifnull -> 995
    //   979: aload_0
    //   980: aload_1
    //   981: aload_2
    //   982: iload #4
    //   984: <illegal opcode> invoke : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;I)Lkotlin/jvm/functions/Function2;
    //   989: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   994: return
    //   995: pop
    //   996: return
  }
  
  private static final void DropdownChoice(String paramString, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -448465545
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
    //   93: ifeq -> 140
    //   96: ldc 1120082247
    //   98: iconst_1
    //   99: aload_0
    //   100: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   105: aload_2
    //   106: bipush #54
    //   108: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   111: checkcast kotlin/jvm/functions/Function2
    //   114: aload_1
    //   115: aconst_null
    //   116: aconst_null
    //   117: aconst_null
    //   118: iconst_0
    //   119: aconst_null
    //   120: aconst_null
    //   121: aconst_null
    //   122: aload_2
    //   123: bipush #6
    //   125: bipush #112
    //   127: iload #4
    //   129: iand
    //   130: ior
    //   131: sipush #508
    //   134: invokestatic DropdownMenuItem : (Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    //   137: goto -> 146
    //   140: aload_2
    //   141: invokeinterface skipToGroupEnd : ()V
    //   146: aload_2
    //   147: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   152: dup
    //   153: ifnull -> 170
    //   156: aload_0
    //   157: aload_1
    //   158: iload_3
    //   159: <illegal opcode> invoke : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   164: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   169: return
    //   170: pop
    //   171: return
  }
  
  private static final void SearchOriginSetting(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -1475616581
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
    //   127: ifeq -> 510
    //   130: aload_0
    //   131: invokevirtual getAiBrowserBaseUrl : ()Ljava/lang/String;
    //   134: astore #6
    //   136: aload_2
    //   137: astore #7
    //   139: aload_2
    //   140: aload #6
    //   142: invokeinterface changed : (Ljava/lang/Object;)Z
    //   147: istore #5
    //   149: aload #7
    //   151: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   156: astore #6
    //   158: iload #5
    //   160: ifne -> 175
    //   163: aload #6
    //   165: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   168: pop
    //   169: invokestatic getEmpty : ()Ljava/lang/Object;
    //   172: if_acmpne -> 201
    //   175: aload_0
    //   176: invokevirtual getAiBrowserBaseUrl : ()Ljava/lang/String;
    //   179: aconst_null
    //   180: iconst_2
    //   181: aconst_null
    //   182: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   185: astore #5
    //   187: aload #7
    //   189: aload #5
    //   191: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   196: aload #5
    //   198: goto -> 203
    //   201: aload #6
    //   203: checkcast androidx/compose/runtime/MutableState
    //   206: dup
    //   207: astore #6
    //   209: dup
    //   210: astore #5
    //   212: invokestatic SearchOriginSetting$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   215: aload_2
    //   216: astore #6
    //   218: aload_2
    //   219: aload #5
    //   221: invokeinterface changed : (Ljava/lang/Object;)Z
    //   226: istore #7
    //   228: aload #6
    //   230: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   235: astore #8
    //   237: iload #7
    //   239: ifne -> 254
    //   242: aload #8
    //   244: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   247: pop
    //   248: invokestatic getEmpty : ()Ljava/lang/Object;
    //   251: if_acmpne -> 282
    //   254: astore #7
    //   256: aload #5
    //   258: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   263: aload #7
    //   265: swap
    //   266: astore #7
    //   268: aload #6
    //   270: aload #7
    //   272: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   277: aload #7
    //   279: goto -> 284
    //   282: aload #8
    //   284: checkcast kotlin/jvm/functions/Function1
    //   287: dup
    //   288: astore #6
    //   290: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   293: checkcast androidx/compose/ui/Modifier
    //   296: fconst_0
    //   297: iconst_1
    //   298: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   301: iconst_0
    //   302: iconst_0
    //   303: aconst_null
    //   304: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   307: pop
    //   308: invokestatic getLambda$-1808719775$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   311: aconst_null
    //   312: aconst_null
    //   313: aconst_null
    //   314: aconst_null
    //   315: aconst_null
    //   316: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   319: pop
    //   320: invokestatic getLambda$-1974367948$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   323: iconst_0
    //   324: aconst_null
    //   325: aconst_null
    //   326: aconst_null
    //   327: iconst_1
    //   328: iconst_0
    //   329: iconst_0
    //   330: aconst_null
    //   331: aconst_null
    //   332: aconst_null
    //   333: aload_2
    //   334: ldc 1573248
    //   336: ldc 12583296
    //   338: iconst_0
    //   339: ldc 8253368
    //   341: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   344: aload_2
    //   345: astore #6
    //   347: iload #4
    //   349: bipush #112
    //   351: iand
    //   352: bipush #32
    //   354: if_icmpeq -> 375
    //   357: iload #4
    //   359: bipush #64
    //   361: iand
    //   362: ifeq -> 379
    //   365: aload_2
    //   366: aload_1
    //   367: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   372: ifeq -> 379
    //   375: iconst_1
    //   376: goto -> 380
    //   379: iconst_0
    //   380: iload #4
    //   382: bipush #14
    //   384: iand
    //   385: iconst_4
    //   386: if_icmpeq -> 407
    //   389: iload #4
    //   391: bipush #8
    //   393: iand
    //   394: ifeq -> 411
    //   397: aload_2
    //   398: aload_0
    //   399: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   404: ifeq -> 411
    //   407: iconst_1
    //   408: goto -> 412
    //   411: iconst_0
    //   412: ior
    //   413: aload_2
    //   414: aload #5
    //   416: invokeinterface changed : (Ljava/lang/Object;)Z
    //   421: ior
    //   422: istore #7
    //   424: aload #6
    //   426: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   431: astore #8
    //   433: iload #7
    //   435: ifne -> 450
    //   438: aload #8
    //   440: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   443: pop
    //   444: invokestatic getEmpty : ()Ljava/lang/Object;
    //   447: if_acmpne -> 475
    //   450: aload_1
    //   451: aload_0
    //   452: aload #5
    //   454: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   459: astore #7
    //   461: aload #6
    //   463: aload #7
    //   465: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   470: aload #7
    //   472: goto -> 477
    //   475: aload #8
    //   477: checkcast kotlin/jvm/functions/Function0
    //   480: dup
    //   481: astore #6
    //   483: aconst_null
    //   484: iconst_0
    //   485: aconst_null
    //   486: aconst_null
    //   487: aconst_null
    //   488: aconst_null
    //   489: aconst_null
    //   490: aconst_null
    //   491: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   494: pop
    //   495: invokestatic getLambda$88003275$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   498: aload_2
    //   499: ldc 805306368
    //   501: sipush #510
    //   504: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   507: goto -> 516
    //   510: aload_2
    //   511: invokeinterface skipToGroupEnd : ()V
    //   516: aload_2
    //   517: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   522: dup
    //   523: ifnull -> 540
    //   526: aload_0
    //   527: aload_1
    //   528: iload_3
    //   529: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   534: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   539: return
    //   540: pop
    //   541: return
  }
  
  private static final void UserAgentSetting(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -920432853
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
    //   127: ifeq -> 510
    //   130: aload_0
    //   131: invokevirtual getCustomUserAgent : ()Ljava/lang/String;
    //   134: astore #6
    //   136: aload_2
    //   137: astore #7
    //   139: aload_2
    //   140: aload #6
    //   142: invokeinterface changed : (Ljava/lang/Object;)Z
    //   147: istore #5
    //   149: aload #7
    //   151: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   156: astore #6
    //   158: iload #5
    //   160: ifne -> 175
    //   163: aload #6
    //   165: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   168: pop
    //   169: invokestatic getEmpty : ()Ljava/lang/Object;
    //   172: if_acmpne -> 201
    //   175: aload_0
    //   176: invokevirtual getCustomUserAgent : ()Ljava/lang/String;
    //   179: aconst_null
    //   180: iconst_2
    //   181: aconst_null
    //   182: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   185: astore #5
    //   187: aload #7
    //   189: aload #5
    //   191: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   196: aload #5
    //   198: goto -> 203
    //   201: aload #6
    //   203: checkcast androidx/compose/runtime/MutableState
    //   206: dup
    //   207: astore #6
    //   209: dup
    //   210: astore #5
    //   212: invokestatic UserAgentSetting$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/String;
    //   215: aload_2
    //   216: astore #6
    //   218: aload_2
    //   219: aload #5
    //   221: invokeinterface changed : (Ljava/lang/Object;)Z
    //   226: istore #7
    //   228: aload #6
    //   230: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   235: astore #8
    //   237: iload #7
    //   239: ifne -> 254
    //   242: aload #8
    //   244: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   247: pop
    //   248: invokestatic getEmpty : ()Ljava/lang/Object;
    //   251: if_acmpne -> 282
    //   254: astore #7
    //   256: aload #5
    //   258: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   263: aload #7
    //   265: swap
    //   266: astore #7
    //   268: aload #6
    //   270: aload #7
    //   272: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   277: aload #7
    //   279: goto -> 284
    //   282: aload #8
    //   284: checkcast kotlin/jvm/functions/Function1
    //   287: dup
    //   288: astore #6
    //   290: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   293: checkcast androidx/compose/ui/Modifier
    //   296: fconst_0
    //   297: iconst_1
    //   298: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   301: iconst_0
    //   302: iconst_0
    //   303: aconst_null
    //   304: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   307: pop
    //   308: invokestatic getLambda$-1422876347$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   311: aconst_null
    //   312: aconst_null
    //   313: aconst_null
    //   314: aconst_null
    //   315: aconst_null
    //   316: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   319: pop
    //   320: invokestatic getLambda$1864769874$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   323: iconst_0
    //   324: aconst_null
    //   325: aconst_null
    //   326: aconst_null
    //   327: iconst_0
    //   328: iconst_3
    //   329: iconst_0
    //   330: aconst_null
    //   331: aconst_null
    //   332: aconst_null
    //   333: aload_2
    //   334: ldc 1573248
    //   336: ldc 100663680
    //   338: iconst_0
    //   339: ldc 8122296
    //   341: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   344: aload_2
    //   345: astore #6
    //   347: iload #4
    //   349: bipush #112
    //   351: iand
    //   352: bipush #32
    //   354: if_icmpeq -> 375
    //   357: iload #4
    //   359: bipush #64
    //   361: iand
    //   362: ifeq -> 379
    //   365: aload_2
    //   366: aload_1
    //   367: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   372: ifeq -> 379
    //   375: iconst_1
    //   376: goto -> 380
    //   379: iconst_0
    //   380: iload #4
    //   382: bipush #14
    //   384: iand
    //   385: iconst_4
    //   386: if_icmpeq -> 407
    //   389: iload #4
    //   391: bipush #8
    //   393: iand
    //   394: ifeq -> 411
    //   397: aload_2
    //   398: aload_0
    //   399: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   404: ifeq -> 411
    //   407: iconst_1
    //   408: goto -> 412
    //   411: iconst_0
    //   412: ior
    //   413: aload_2
    //   414: aload #5
    //   416: invokeinterface changed : (Ljava/lang/Object;)Z
    //   421: ior
    //   422: istore #7
    //   424: aload #6
    //   426: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   431: astore #8
    //   433: iload #7
    //   435: ifne -> 450
    //   438: aload #8
    //   440: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   443: pop
    //   444: invokestatic getEmpty : ()Ljava/lang/Object;
    //   447: if_acmpne -> 475
    //   450: aload_1
    //   451: aload_0
    //   452: aload #5
    //   454: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   459: astore #7
    //   461: aload #6
    //   463: aload #7
    //   465: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   470: aload #7
    //   472: goto -> 477
    //   475: aload #8
    //   477: checkcast kotlin/jvm/functions/Function0
    //   480: dup
    //   481: astore #6
    //   483: aconst_null
    //   484: iconst_0
    //   485: aconst_null
    //   486: aconst_null
    //   487: aconst_null
    //   488: aconst_null
    //   489: aconst_null
    //   490: aconst_null
    //   491: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   494: pop
    //   495: invokestatic getLambda$79732381$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   498: aload_2
    //   499: ldc 805306368
    //   501: sipush #510
    //   504: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   507: goto -> 516
    //   510: aload_2
    //   511: invokeinterface skipToGroupEnd : ()V
    //   516: aload_2
    //   517: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   522: dup
    //   523: ifnull -> 540
    //   526: aload_0
    //   527: aload_1
    //   528: iload_3
    //   529: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   534: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   539: return
    //   540: pop
    //   541: return
  }
  
  private static final DesktopLockForm DesktopBrowserLockSettings$lambda$4(State<? extends DesktopLockForm> paramState) {
    return (DesktopLockForm)(paramState = paramState).getValue();
  }
  
  private static final String BackupControls$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final boolean ChoiceRow$lambda$1(MutableState<Boolean> paramMutableState) {
    State state;
    return ((Boolean)(state = (State)paramMutableState).getValue()).booleanValue();
  }
  
  private static final void ChoiceRow$lambda$2(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final String SearchOriginSetting$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final String UserAgentSetting$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$0$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, DesktopThemePreference paramDesktopThemePreference) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, paramDesktopThemePreference, false, false, null, null, null, false, null, false, false, false, false, false, null, null, null, 65534));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: iload_3
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_3
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 281
    //   24: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   27: checkcast java/lang/Iterable
    //   30: dup
    //   31: astore_3
    //   32: invokeinterface iterator : ()Ljava/util/Iterator;
    //   37: astore_3
    //   38: aload_3
    //   39: invokeinterface hasNext : ()Z
    //   44: ifeq -> 278
    //   47: aload_3
    //   48: invokeinterface next : ()Ljava/lang/Object;
    //   53: dup
    //   54: astore #4
    //   56: checkcast com/aibrowser/desktop/model/DesktopThemePreference
    //   59: dup
    //   60: astore #4
    //   62: invokevirtual name : ()Ljava/lang/String;
    //   65: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   68: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   71: dup
    //   72: ldc 'toLowerCase(...)'
    //   74: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   77: dup
    //   78: astore #5
    //   80: checkcast java/lang/CharSequence
    //   83: invokeinterface length : ()I
    //   88: ifle -> 95
    //   91: iconst_1
    //   92: goto -> 96
    //   95: iconst_0
    //   96: ifeq -> 169
    //   99: new java/lang/StringBuilder
    //   102: dup
    //   103: invokespecial <init> : ()V
    //   106: aload #5
    //   108: iconst_0
    //   109: invokevirtual charAt : (I)C
    //   112: istore #6
    //   114: astore #7
    //   116: iload #6
    //   118: invokestatic valueOf : (C)Ljava/lang/String;
    //   121: dup
    //   122: ldc 'null cannot be cast to non-null type java.lang.String'
    //   124: invokestatic checkNotNull : (Ljava/lang/Object;Ljava/lang/String;)V
    //   127: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   130: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   133: dup
    //   134: ldc 'toUpperCase(...)'
    //   136: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   139: aload #7
    //   141: swap
    //   142: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   145: aload #5
    //   147: dup
    //   148: astore #6
    //   150: iconst_1
    //   151: invokevirtual substring : (I)Ljava/lang/String;
    //   154: dup
    //   155: ldc 'substring(...)'
    //   157: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   160: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   163: invokevirtual toString : ()Ljava/lang/String;
    //   166: goto -> 171
    //   169: aload #5
    //   171: aload_2
    //   172: astore #6
    //   174: aload_2
    //   175: aload_0
    //   176: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   181: aload_2
    //   182: aload_1
    //   183: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   188: ior
    //   189: aload_2
    //   190: aload #4
    //   192: checkcast java/lang/Enum
    //   195: invokevirtual ordinal : ()I
    //   198: invokeinterface changed : (I)Z
    //   203: ior
    //   204: istore #5
    //   206: aload #6
    //   208: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   213: astore #7
    //   215: iload #5
    //   217: ifne -> 232
    //   220: aload #7
    //   222: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   225: pop
    //   226: invokestatic getEmpty : ()Ljava/lang/Object;
    //   229: if_acmpne -> 262
    //   232: astore #7
    //   234: aload_0
    //   235: aload_1
    //   236: aload #4
    //   238: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/model/DesktopThemePreference;)Lkotlin/jvm/functions/Function0;
    //   243: aload #7
    //   245: swap
    //   246: astore #4
    //   248: aload #6
    //   250: aload #4
    //   252: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   257: aload #4
    //   259: goto -> 264
    //   262: aload #7
    //   264: checkcast kotlin/jvm/functions/Function0
    //   267: dup
    //   268: astore #5
    //   270: aload_2
    //   271: iconst_0
    //   272: invokestatic DropdownChoice : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   275: goto -> 38
    //   278: goto -> 287
    //   281: aload_2
    //   282: invokeinterface skipToGroupEnd : ()V
    //   287: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   290: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$0(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 181
    //   34: ldc 'Theme'
    //   36: aload_0
    //   37: invokevirtual getTheme : ()Lcom/aibrowser/desktop/model/DesktopThemePreference;
    //   40: invokevirtual name : ()Ljava/lang/String;
    //   43: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   46: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   49: dup
    //   50: ldc 'toLowerCase(...)'
    //   52: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   55: dup
    //   56: astore_2
    //   57: checkcast java/lang/CharSequence
    //   60: invokeinterface length : ()I
    //   65: ifle -> 72
    //   68: iconst_1
    //   69: goto -> 73
    //   72: iconst_0
    //   73: ifeq -> 151
    //   76: new java/lang/StringBuilder
    //   79: dup
    //   80: invokespecial <init> : ()V
    //   83: aload_2
    //   84: iconst_0
    //   85: invokevirtual charAt : (I)C
    //   88: istore #4
    //   90: astore #6
    //   92: astore #5
    //   94: iload #4
    //   96: invokestatic valueOf : (C)Ljava/lang/String;
    //   99: dup
    //   100: ldc 'null cannot be cast to non-null type java.lang.String'
    //   102: invokestatic checkNotNull : (Ljava/lang/Object;Ljava/lang/String;)V
    //   105: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   108: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   111: dup
    //   112: ldc 'toUpperCase(...)'
    //   114: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   117: astore #4
    //   119: aload #5
    //   121: aload #6
    //   123: aload #4
    //   125: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   128: aload_2
    //   129: dup
    //   130: astore #4
    //   132: iconst_1
    //   133: invokevirtual substring : (I)Ljava/lang/String;
    //   136: dup
    //   137: ldc 'substring(...)'
    //   139: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   142: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   145: invokevirtual toString : ()Ljava/lang/String;
    //   148: goto -> 152
    //   151: aload_2
    //   152: ldc -318115726
    //   154: iconst_1
    //   155: aload_1
    //   156: aload_0
    //   157: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function2;
    //   162: aload_3
    //   163: bipush #54
    //   165: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   168: checkcast kotlin/jvm/functions/Function2
    //   171: aload_3
    //   172: sipush #390
    //   175: invokestatic ChoiceRow : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   178: goto -> 187
    //   181: aload_3
    //   182: invokeinterface skipToGroupEnd : ()V
    //   187: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   190: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$1$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, paramBoolean, false, null, null, null, false, null, false, false, false, false, false, null, null, null, 65533));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$1(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'High contrast'
    //   36: aload_0
    //   37: invokevirtual getHighContrast : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$2$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, DesktopSearchProvider paramDesktopSearchProvider) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, paramDesktopSearchProvider, null, null, false, null, false, false, false, false, false, null, null, null, 65527));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$2$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: iload_3
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_3
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 175
    //   24: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   27: checkcast java/lang/Iterable
    //   30: dup
    //   31: astore_3
    //   32: invokeinterface iterator : ()Ljava/util/Iterator;
    //   37: astore_3
    //   38: aload_3
    //   39: invokeinterface hasNext : ()Z
    //   44: ifeq -> 172
    //   47: aload_3
    //   48: invokeinterface next : ()Ljava/lang/Object;
    //   53: dup
    //   54: astore #4
    //   56: checkcast com/aibrowser/desktop/model/DesktopSearchProvider
    //   59: dup
    //   60: astore #4
    //   62: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   65: aload_2
    //   66: astore #5
    //   68: aload_2
    //   69: aload_0
    //   70: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   75: aload_2
    //   76: aload_1
    //   77: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   82: ior
    //   83: aload_2
    //   84: aload #4
    //   86: checkcast java/lang/Enum
    //   89: invokevirtual ordinal : ()I
    //   92: invokeinterface changed : (I)Z
    //   97: ior
    //   98: istore #6
    //   100: aload #5
    //   102: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   107: astore #7
    //   109: iload #6
    //   111: ifne -> 126
    //   114: aload #7
    //   116: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   119: pop
    //   120: invokestatic getEmpty : ()Ljava/lang/Object;
    //   123: if_acmpne -> 156
    //   126: astore #6
    //   128: aload_0
    //   129: aload_1
    //   130: aload #4
    //   132: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/model/DesktopSearchProvider;)Lkotlin/jvm/functions/Function0;
    //   137: aload #6
    //   139: swap
    //   140: astore #4
    //   142: aload #5
    //   144: aload #4
    //   146: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   151: aload #4
    //   153: goto -> 158
    //   156: aload #7
    //   158: checkcast kotlin/jvm/functions/Function0
    //   161: dup
    //   162: astore #4
    //   164: aload_2
    //   165: iconst_0
    //   166: invokestatic DropdownChoice : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   169: goto -> 38
    //   172: goto -> 181
    //   175: aload_2
    //   176: invokeinterface skipToGroupEnd : ()V
    //   181: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   184: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$2(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 72
    //   34: ldc 'Search engine'
    //   36: aload_0
    //   37: invokevirtual getSearchProvider : ()Lcom/aibrowser/desktop/model/DesktopSearchProvider;
    //   40: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   43: ldc 1826616373
    //   45: iconst_1
    //   46: aload_1
    //   47: aload_0
    //   48: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function2;
    //   53: aload_3
    //   54: bipush #54
    //   56: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   59: checkcast kotlin/jvm/functions/Function2
    //   62: aload_3
    //   63: sipush #390
    //   66: invokestatic ChoiceRow : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   69: goto -> 78
    //   72: aload_3
    //   73: invokeinterface skipToGroupEnd : ()V
    //   78: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   81: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$3$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSafeSearchLevel paramDesktopSafeSearchLevel) {
    paramDesktopBrowserController.selectPrivateSearchSafeSearch(paramDesktopSafeSearchLevel);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$3$0(DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: iload_2
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_2
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 158
    //   24: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   27: checkcast java/lang/Iterable
    //   30: dup
    //   31: astore_2
    //   32: invokeinterface iterator : ()Ljava/util/Iterator;
    //   37: astore_2
    //   38: aload_2
    //   39: invokeinterface hasNext : ()Z
    //   44: ifeq -> 155
    //   47: aload_2
    //   48: invokeinterface next : ()Ljava/lang/Object;
    //   53: dup
    //   54: astore_3
    //   55: checkcast com/aibrowser/desktop/search/DesktopSafeSearchLevel
    //   58: dup
    //   59: astore_3
    //   60: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   63: aload_1
    //   64: astore #4
    //   66: aload_1
    //   67: aload_0
    //   68: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   73: aload_1
    //   74: aload_3
    //   75: checkcast java/lang/Enum
    //   78: invokevirtual ordinal : ()I
    //   81: invokeinterface changed : (I)Z
    //   86: ior
    //   87: istore #5
    //   89: aload #4
    //   91: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   96: astore #6
    //   98: iload #5
    //   100: ifne -> 115
    //   103: aload #6
    //   105: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   108: pop
    //   109: invokestatic getEmpty : ()Ljava/lang/Object;
    //   112: if_acmpne -> 140
    //   115: astore #5
    //   117: aload_0
    //   118: aload_3
    //   119: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;)Lkotlin/jvm/functions/Function0;
    //   124: aload #5
    //   126: swap
    //   127: astore_3
    //   128: aload #4
    //   130: aload_3
    //   131: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   136: aload_3
    //   137: goto -> 142
    //   140: aload #6
    //   142: checkcast kotlin/jvm/functions/Function0
    //   145: dup
    //   146: astore_3
    //   147: aload_1
    //   148: iconst_0
    //   149: invokestatic DropdownChoice : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   152: goto -> 38
    //   155: goto -> 164
    //   158: aload_1
    //   159: invokeinterface skipToGroupEnd : ()V
    //   164: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   167: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$3(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      ChoiceRow("AI Browser Search · Safe Search", paramDesktopSettings.getSafeSearch().getDisplayName(), (Function2<? super Composer, ? super Integer, Unit>)ComposableLambdaKt.rememberComposableLambda$2465fffb(-321784458, true, (Function)paramDesktopBrowserController::DesktopSettingsPanel$lambda$0$0$3$0, paramComposer, 54), paramComposer, 390);
      TextKt.Text-Nvy7gAk("Filters explicit results where supported by the source engine; not a website blocker.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$4(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      SearchOriginSetting(paramDesktopSettings, paramDesktopBrowserController, paramComposer, DesktopSettings.$stable | DesktopBrowserController.$stable << 3);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$5(DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    KFunction kFunction;
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Modifier modifier = SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(8.0F));
      Composer composer5 = paramComposer;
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
      KFunction kFunction3 = (KFunction)new DesktopSettingsPanelKt$DesktopSettingsPanel$1$1$6$1$1$1(paramDesktopBrowserController);
      composer3.updateRememberedValue(kFunction3);
      KFunction kFunction1;
      ButtonKt.Button((Function0)(kFunction1 = (bool2 || object == Composer.Companion.getEmpty()) ? kFunction3 : (KFunction)object), null, false, null, null, null, null, null, null, ComposableSingletons$DesktopSettingsPanelKt.getLambda$1381499669$AI_Browser_desktop_app(), composer1, 805306368, 510);
      Composer composer2 = composer1;
      boolean bool1 = composer1.changedInstance(paramDesktopBrowserController);
      object = composer2.rememberedValue();
      KFunction kFunction2 = (KFunction)new DesktopSettingsPanelKt$DesktopSettingsPanel$1$1$6$1$2$1(paramDesktopBrowserController);
      composer2.updateRememberedValue(kFunction2);
      ButtonKt.OutlinedButton((Function0)(kFunction = (bool1 || object == Composer.Companion.getEmpty()) ? kFunction2 : (KFunction)object), null, false, null, null, null, null, null, null, ComposableSingletons$DesktopSettingsPanelKt.getLambda$552558615$AI_Browser_desktop_app(), composer1, 805306368, 510);
      composer4.endNode();
    } else {
      kFunction.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$6(DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Composer composer = paramComposer;
      boolean bool = paramComposer.changedInstance(paramDesktopBrowserController);
      Object object = composer.rememberedValue();
      KFunction kFunction = (KFunction)new DesktopSettingsPanelKt$DesktopSettingsPanel$1$1$7$1$1(paramDesktopBrowserController);
      composer.updateRememberedValue(kFunction);
      ButtonKt.OutlinedButton((Function0)(kFunction = (bool || object == Composer.Companion.getEmpty()) ? kFunction : (KFunction)object), SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), false, null, null, null, null, null, null, ComposableSingletons$DesktopSettingsPanelKt.getLambda$932152663$AI_Browser_desktop_app(), paramComposer, 805306416, 508);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$7(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      if (paramDesktopAppLockSettingsActions != null) {
        paramComposer.startReplaceGroup(-2005238157);
        DesktopBrowserLockSettings(paramDesktopAppLockSettingsActions, paramComposer, 0);
        paramComposer.endReplaceGroup();
      } else {
        paramComposer.startReplaceGroup(-2032803242);
        paramComposer.endReplaceGroup();
      } 
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$8$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, paramBoolean, null, false, false, false, false, false, null, null, null, 65471));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$8(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'HTTPS-only navigation'
    //   36: aload_0
    //   37: invokevirtual getHttpsOnly : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$9$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, false, false, paramBoolean, false, false, null, null, null, 64511));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$9(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'Block malformed and suspicious navigation'
    //   36: aload_0
    //   37: invokevirtual getBlockSuspiciousNavigation : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$10$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, paramBoolean, false, false, false, false, null, null, null, 65279));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$10(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'Tracker blocking'
    //   36: aload_0
    //   37: invokevirtual getBlockTrackers : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$11$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, DesktopCookiePolicy paramDesktopCookiePolicy) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, paramDesktopCookiePolicy, false, false, false, false, false, null, null, null, 65407));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$11$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: iload_3
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_3
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 291
    //   24: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   27: checkcast java/lang/Iterable
    //   30: dup
    //   31: astore_3
    //   32: invokeinterface iterator : ()Ljava/util/Iterator;
    //   37: astore_3
    //   38: aload_3
    //   39: invokeinterface hasNext : ()Z
    //   44: ifeq -> 288
    //   47: aload_3
    //   48: invokeinterface next : ()Ljava/lang/Object;
    //   53: dup
    //   54: astore #4
    //   56: checkcast com/aibrowser/desktop/model/DesktopCookiePolicy
    //   59: dup
    //   60: astore #4
    //   62: invokevirtual name : ()Ljava/lang/String;
    //   65: bipush #95
    //   67: bipush #32
    //   69: iconst_0
    //   70: iconst_4
    //   71: aconst_null
    //   72: invokestatic replace$default : (Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
    //   75: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   78: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   81: dup
    //   82: ldc 'toLowerCase(...)'
    //   84: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   87: dup
    //   88: astore #5
    //   90: checkcast java/lang/CharSequence
    //   93: invokeinterface length : ()I
    //   98: ifle -> 105
    //   101: iconst_1
    //   102: goto -> 106
    //   105: iconst_0
    //   106: ifeq -> 179
    //   109: new java/lang/StringBuilder
    //   112: dup
    //   113: invokespecial <init> : ()V
    //   116: aload #5
    //   118: iconst_0
    //   119: invokevirtual charAt : (I)C
    //   122: istore #6
    //   124: astore #7
    //   126: iload #6
    //   128: invokestatic valueOf : (C)Ljava/lang/String;
    //   131: dup
    //   132: ldc 'null cannot be cast to non-null type java.lang.String'
    //   134: invokestatic checkNotNull : (Ljava/lang/Object;Ljava/lang/String;)V
    //   137: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   140: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   143: dup
    //   144: ldc 'toUpperCase(...)'
    //   146: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   149: aload #7
    //   151: swap
    //   152: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   155: aload #5
    //   157: dup
    //   158: astore #6
    //   160: iconst_1
    //   161: invokevirtual substring : (I)Ljava/lang/String;
    //   164: dup
    //   165: ldc 'substring(...)'
    //   167: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   170: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   173: invokevirtual toString : ()Ljava/lang/String;
    //   176: goto -> 181
    //   179: aload #5
    //   181: aload_2
    //   182: astore #6
    //   184: aload_2
    //   185: aload_0
    //   186: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   191: aload_2
    //   192: aload_1
    //   193: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   198: ior
    //   199: aload_2
    //   200: aload #4
    //   202: checkcast java/lang/Enum
    //   205: invokevirtual ordinal : ()I
    //   208: invokeinterface changed : (I)Z
    //   213: ior
    //   214: istore #5
    //   216: aload #6
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: astore #7
    //   225: iload #5
    //   227: ifne -> 242
    //   230: aload #7
    //   232: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   235: pop
    //   236: invokestatic getEmpty : ()Ljava/lang/Object;
    //   239: if_acmpne -> 272
    //   242: astore #7
    //   244: aload_0
    //   245: aload_1
    //   246: aload #4
    //   248: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/model/DesktopCookiePolicy;)Lkotlin/jvm/functions/Function0;
    //   253: aload #7
    //   255: swap
    //   256: astore #4
    //   258: aload #6
    //   260: aload #4
    //   262: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   267: aload #4
    //   269: goto -> 274
    //   272: aload #7
    //   274: checkcast kotlin/jvm/functions/Function0
    //   277: dup
    //   278: astore #5
    //   280: aload_2
    //   281: iconst_0
    //   282: invokestatic DropdownChoice : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   285: goto -> 38
    //   288: goto -> 297
    //   291: aload_2
    //   292: invokeinterface skipToGroupEnd : ()V
    //   297: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   300: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$11(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 191
    //   34: ldc 'Cookies'
    //   36: aload_0
    //   37: invokevirtual getCookiePolicy : ()Lcom/aibrowser/desktop/model/DesktopCookiePolicy;
    //   40: invokevirtual name : ()Ljava/lang/String;
    //   43: bipush #95
    //   45: bipush #32
    //   47: iconst_0
    //   48: iconst_4
    //   49: aconst_null
    //   50: invokestatic replace$default : (Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;
    //   53: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   56: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   59: dup
    //   60: ldc 'toLowerCase(...)'
    //   62: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   65: dup
    //   66: astore_2
    //   67: checkcast java/lang/CharSequence
    //   70: invokeinterface length : ()I
    //   75: ifle -> 82
    //   78: iconst_1
    //   79: goto -> 83
    //   82: iconst_0
    //   83: ifeq -> 161
    //   86: new java/lang/StringBuilder
    //   89: dup
    //   90: invokespecial <init> : ()V
    //   93: aload_2
    //   94: iconst_0
    //   95: invokevirtual charAt : (I)C
    //   98: istore #4
    //   100: astore #6
    //   102: astore #5
    //   104: iload #4
    //   106: invokestatic valueOf : (C)Ljava/lang/String;
    //   109: dup
    //   110: ldc 'null cannot be cast to non-null type java.lang.String'
    //   112: invokestatic checkNotNull : (Ljava/lang/Object;Ljava/lang/String;)V
    //   115: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   118: invokevirtual toUpperCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   121: dup
    //   122: ldc 'toUpperCase(...)'
    //   124: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   127: astore #4
    //   129: aload #5
    //   131: aload #6
    //   133: aload #4
    //   135: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   138: aload_2
    //   139: dup
    //   140: astore #4
    //   142: iconst_1
    //   143: invokevirtual substring : (I)Ljava/lang/String;
    //   146: dup
    //   147: ldc 'substring(...)'
    //   149: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   152: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   155: invokevirtual toString : ()Ljava/lang/String;
    //   158: goto -> 162
    //   161: aload_2
    //   162: ldc -1932749091
    //   164: iconst_1
    //   165: aload_1
    //   166: aload_0
    //   167: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function2;
    //   172: aload_3
    //   173: bipush #54
    //   175: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   178: checkcast kotlin/jvm/functions/Function2
    //   181: aload_3
    //   182: sipush #390
    //   185: invokestatic ChoiceRow : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   188: goto -> 197
    //   191: aload_3
    //   192: invokeinterface skipToGroupEnd : ()V
    //   197: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   200: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$12$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, false, paramBoolean, false, false, false, null, null, null, 65023));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$12(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'Fingerprinting normalization'
    //   36: aload_0
    //   37: invokevirtual getFingerprintingProtection : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$13$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, boolean paramBoolean) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, false, false, false, false, paramBoolean, null, null, null, 61439));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$13(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   31: ifeq -> 129
    //   34: ldc 'Clear cookies and cache on exit'
    //   36: aload_0
    //   37: invokevirtual getClearSiteDataOnExit : ()Z
    //   40: aload_3
    //   41: astore_2
    //   42: aload_3
    //   43: aload_1
    //   44: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   49: aload_3
    //   50: aload_0
    //   51: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   56: ior
    //   57: istore #4
    //   59: aload_2
    //   60: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   65: astore #5
    //   67: iload #4
    //   69: ifne -> 84
    //   72: aload #5
    //   74: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   77: pop
    //   78: invokestatic getEmpty : ()Ljava/lang/Object;
    //   81: if_acmpne -> 113
    //   84: istore #5
    //   86: astore #4
    //   88: aload_1
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopSettings;)Lkotlin/jvm/functions/Function1;
    //   95: astore_0
    //   96: aload #4
    //   98: iload #5
    //   100: aload_0
    //   101: astore_0
    //   102: aload_2
    //   103: aload_0
    //   104: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   109: aload_0
    //   110: goto -> 115
    //   113: aload #5
    //   115: checkcast kotlin/jvm/functions/Function1
    //   118: dup
    //   119: astore_0
    //   120: aload_3
    //   121: bipush #6
    //   123: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   126: goto -> 135
    //   129: aload_3
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$14(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      UserAgentSetting(paramDesktopSettings, paramDesktopBrowserController, paramComposer, DesktopSettings.$stable | DesktopBrowserController.$stable << 3);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$15$0$0$0$0(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, DesktopBrowserExtension paramDesktopBrowserExtension, boolean paramBoolean) {
    Set set2 = CollectionsKt.toMutableSet(paramDesktopSettings.getEnabledExtensionIds());
    Set<String> set = set2;
    if (paramBoolean) {
      set.add(paramDesktopBrowserExtension.getId());
    } else {
      set.remove(paramDesktopBrowserExtension.getId());
    } 
    Set set1 = set2;
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, false, false, false, false, false, null, set1, null, 49151));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$15$0(DesktopBrowserExtension paramDesktopBrowserExtension, DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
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
    //   32: ifeq -> 464
    //   35: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   38: pop
    //   39: ldc 3.0
    //   41: invokestatic constructor-impl : (F)F
    //   44: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   47: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   50: astore #5
    //   52: aload #4
    //   54: astore #6
    //   56: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   59: checkcast androidx/compose/ui/Modifier
    //   62: astore_3
    //   63: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   66: pop
    //   67: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   70: astore #4
    //   72: aload #5
    //   74: aload #4
    //   76: aload #6
    //   78: bipush #6
    //   80: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   83: astore #4
    //   85: aload_3
    //   86: astore_3
    //   87: aload #4
    //   89: astore #4
    //   91: aload #6
    //   93: dup
    //   94: astore #5
    //   96: iconst_0
    //   97: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   100: invokestatic hashCode : (J)I
    //   103: istore #6
    //   105: aload #5
    //   107: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   112: astore #7
    //   114: aload #5
    //   116: aload_3
    //   117: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   120: astore_3
    //   121: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   124: pop
    //   125: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   128: astore #8
    //   130: aload #5
    //   132: dup
    //   133: astore #5
    //   135: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   140: instanceof androidx/compose/runtime/Applier
    //   143: ifne -> 149
    //   146: invokestatic invalidApplier : ()V
    //   149: aload #5
    //   151: invokeinterface startReusableNode : ()V
    //   156: aload #5
    //   158: invokeinterface getInserting : ()Z
    //   163: ifeq -> 178
    //   166: aload #5
    //   168: aload #8
    //   170: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   175: goto -> 185
    //   178: aload #5
    //   180: invokeinterface useNode : ()V
    //   185: aload #5
    //   187: dup
    //   188: astore #8
    //   190: dup
    //   191: astore #8
    //   193: aload #4
    //   195: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   198: pop
    //   199: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   202: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   205: aload #8
    //   207: aload #7
    //   209: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   212: pop
    //   213: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   216: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   219: aload #8
    //   221: iload #6
    //   223: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   226: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   229: pop
    //   230: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   233: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   236: aload #8
    //   238: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   241: pop
    //   242: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   245: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   248: aload #8
    //   250: aload_3
    //   251: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   254: pop
    //   255: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   258: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   261: aload #5
    //   263: astore_3
    //   264: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   267: aload_3
    //   268: astore_3
    //   269: checkcast androidx/compose/foundation/layout/ColumnScope
    //   272: pop
    //   273: aload_0
    //   274: invokevirtual getName : ()Ljava/lang/String;
    //   277: aload_0
    //   278: invokevirtual getVersion : ()Ljava/lang/String;
    //   281: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   286: aload_1
    //   287: invokevirtual getEnabledExtensionIds : ()Ljava/util/Set;
    //   290: aload_0
    //   291: invokevirtual getId : ()Ljava/lang/String;
    //   294: invokeinterface contains : (Ljava/lang/Object;)Z
    //   299: aload_3
    //   300: astore #4
    //   302: aload_3
    //   303: aload_1
    //   304: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   309: aload_3
    //   310: aload_0
    //   311: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   316: ior
    //   317: aload_3
    //   318: aload_2
    //   319: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   324: ior
    //   325: istore #6
    //   327: aload #4
    //   329: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   334: astore #7
    //   336: iload #6
    //   338: ifne -> 353
    //   341: aload #7
    //   343: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   346: pop
    //   347: invokestatic getEmpty : ()Ljava/lang/Object;
    //   350: if_acmpne -> 384
    //   353: istore #6
    //   355: astore #7
    //   357: aload_1
    //   358: aload_2
    //   359: aload_0
    //   360: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/extensions/DesktopBrowserExtension;)Lkotlin/jvm/functions/Function1;
    //   365: astore_1
    //   366: aload #7
    //   368: iload #6
    //   370: aload_1
    //   371: astore_1
    //   372: aload #4
    //   374: aload_1
    //   375: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   380: aload_1
    //   381: goto -> 386
    //   384: aload #7
    //   386: checkcast kotlin/jvm/functions/Function1
    //   389: dup
    //   390: astore_1
    //   391: aload_3
    //   392: iconst_0
    //   393: invokestatic ToggleSetting : (Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   396: aload_0
    //   397: invokevirtual getDescription : ()Ljava/lang/String;
    //   400: aconst_null
    //   401: lconst_0
    //   402: aconst_null
    //   403: lconst_0
    //   404: aconst_null
    //   405: aconst_null
    //   406: aconst_null
    //   407: lconst_0
    //   408: aconst_null
    //   409: aconst_null
    //   410: lconst_0
    //   411: iconst_0
    //   412: iconst_0
    //   413: iconst_0
    //   414: iconst_0
    //   415: aconst_null
    //   416: aconst_null
    //   417: aload_3
    //   418: iconst_0
    //   419: iconst_0
    //   420: ldc 262142
    //   422: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   425: aload_0
    //   426: invokevirtual getHostAccess : ()Ljava/lang/String;
    //   429: aconst_null
    //   430: lconst_0
    //   431: aconst_null
    //   432: lconst_0
    //   433: aconst_null
    //   434: aconst_null
    //   435: aconst_null
    //   436: lconst_0
    //   437: aconst_null
    //   438: aconst_null
    //   439: lconst_0
    //   440: iconst_0
    //   441: iconst_0
    //   442: iconst_0
    //   443: iconst_0
    //   444: aconst_null
    //   445: aconst_null
    //   446: aload_3
    //   447: iconst_0
    //   448: iconst_0
    //   449: ldc 262142
    //   451: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   454: aload #5
    //   456: invokeinterface endNode : ()V
    //   461: goto -> 471
    //   464: aload #4
    //   466: invokeinterface skipToGroupEnd : ()V
    //   471: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   474: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$16$0$0$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.clearBrowsingData(true, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$16$0$1$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.clearBrowsingData(false, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$16(DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Function0 function0;
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Modifier modifier = SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      Arrangement.Horizontal horizontal = (Arrangement.Horizontal)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(8.0F));
      Composer composer5 = paramComposer;
      Alignment.Vertical vertical = Alignment.Companion.getTop();
      MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy(horizontal, vertical, composer5, 6);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer4;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4 = composer5, 0));
      CompositionLocalMap compositionLocalMap = composer4.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer4, modifier);
      Function0 function04 = ComposeUiNode.Companion.getConstructor();
      if (!((composer4 = composer4).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer4.startReusableNode();
      if (composer4.getInserting()) {
        composer4.createNode(function04);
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
      Function0 function03 = paramDesktopBrowserController::DesktopSettingsPanel$lambda$0$0$16$0$0$0;
      composer3.updateRememberedValue(function03);
      Function0 function01;
      ButtonKt.OutlinedButton(function01 = (bool2 || object == Composer.Companion.getEmpty()) ? function03 : (Function0)object, null, false, null, null, null, null, null, null, ComposableSingletons$DesktopSettingsPanelKt.getLambda$-153099559$AI_Browser_desktop_app(), composer1, 805306368, 510);
      Composer composer2 = composer1;
      boolean bool1 = composer1.changedInstance(paramDesktopBrowserController);
      object = composer2.rememberedValue();
      Function0 function02 = paramDesktopBrowserController::DesktopSettingsPanel$lambda$0$0$16$0$1$0;
      composer2.updateRememberedValue(function02);
      ButtonKt.Button(function0 = (bool1 || object == Composer.Companion.getEmpty()) ? function02 : (Function0)object, null, false, null, null, null, null, null, null, ComposableSingletons$DesktopSettingsPanelKt.getLambda$539642395$AI_Browser_desktop_app(), composer1, 805306368, 510);
      composer4.endNode();
    } else {
      function0.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0$17(DesktopBrowserController paramDesktopBrowserController, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      BackupControls(paramDesktopBrowserController, paramComposer, DesktopBrowserController.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopSettingsPanel$lambda$0$0(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, LazyListScope paramLazyListScope) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$LazyColumn'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_3
    //   7: aconst_null
    //   8: aconst_null
    //   9: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   12: pop
    //   13: invokestatic getLambda$-865624465$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   16: iconst_3
    //   17: aconst_null
    //   18: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   21: aload_3
    //   22: aconst_null
    //   23: aconst_null
    //   24: ldc -725074330
    //   26: iconst_1
    //   27: aload_0
    //   28: aload_1
    //   29: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   34: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   37: checkcast kotlin/jvm/functions/Function3
    //   40: iconst_3
    //   41: aconst_null
    //   42: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   45: aload_3
    //   46: aconst_null
    //   47: aconst_null
    //   48: ldc 1421492135
    //   50: iconst_1
    //   51: aload_0
    //   52: aload_1
    //   53: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   58: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   61: checkcast kotlin/jvm/functions/Function3
    //   64: iconst_3
    //   65: aconst_null
    //   66: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   69: aload_3
    //   70: aconst_null
    //   71: aconst_null
    //   72: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   75: pop
    //   76: invokestatic getLambda$-726908696$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   79: iconst_3
    //   80: aconst_null
    //   81: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   84: aload_3
    //   85: aconst_null
    //   86: aconst_null
    //   87: ldc 1419657769
    //   89: iconst_1
    //   90: aload_0
    //   91: aload_1
    //   92: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   97: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   100: checkcast kotlin/jvm/functions/Function3
    //   103: iconst_3
    //   104: aconst_null
    //   105: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   108: aload_3
    //   109: aconst_null
    //   110: aconst_null
    //   111: ldc -728743062
    //   113: iconst_1
    //   114: aload_0
    //   115: aload_1
    //   116: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   121: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   124: checkcast kotlin/jvm/functions/Function3
    //   127: iconst_3
    //   128: aconst_null
    //   129: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   132: aload_0
    //   133: invokevirtual getSearchProvider : ()Lcom/aibrowser/desktop/model/DesktopSearchProvider;
    //   136: getstatic com/aibrowser/desktop/model/DesktopSearchProvider.AI_BROWSER : Lcom/aibrowser/desktop/model/DesktopSearchProvider;
    //   139: if_acmpne -> 233
    //   142: aload_3
    //   143: aconst_null
    //   144: aconst_null
    //   145: ldc 1836979594
    //   147: iconst_1
    //   148: aload_0
    //   149: aload_1
    //   150: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   155: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   158: checkcast kotlin/jvm/functions/Function3
    //   161: iconst_3
    //   162: aconst_null
    //   163: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   166: aload_3
    //   167: aconst_null
    //   168: aconst_null
    //   169: ldc 831286465
    //   171: iconst_1
    //   172: aload_1
    //   173: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   178: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   181: checkcast kotlin/jvm/functions/Function3
    //   184: iconst_3
    //   185: aconst_null
    //   186: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   189: aload_0
    //   190: invokevirtual getAiBrowserBaseUrl : ()Ljava/lang/String;
    //   193: checkcast java/lang/CharSequence
    //   196: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   199: ifne -> 206
    //   202: iconst_1
    //   203: goto -> 207
    //   206: iconst_0
    //   207: ifeq -> 233
    //   210: aload_3
    //   211: aconst_null
    //   212: aconst_null
    //   213: ldc 776644325
    //   215: iconst_1
    //   216: aload_1
    //   217: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   222: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   225: checkcast kotlin/jvm/functions/Function3
    //   228: iconst_3
    //   229: aconst_null
    //   230: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   233: aload_3
    //   234: aconst_null
    //   235: aconst_null
    //   236: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   239: pop
    //   240: invokestatic getLambda$1417823403$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   243: iconst_3
    //   244: aconst_null
    //   245: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   248: aload_3
    //   249: aconst_null
    //   250: aconst_null
    //   251: ldc -730577428
    //   253: iconst_1
    //   254: aload_2
    //   255: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;)Lkotlin/jvm/functions/Function3;
    //   260: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   263: checkcast kotlin/jvm/functions/Function3
    //   266: iconst_3
    //   267: aconst_null
    //   268: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   271: aload_3
    //   272: aconst_null
    //   273: aconst_null
    //   274: ldc 1415989037
    //   276: iconst_1
    //   277: aload_0
    //   278: aload_1
    //   279: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   284: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   287: checkcast kotlin/jvm/functions/Function3
    //   290: iconst_3
    //   291: aconst_null
    //   292: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   295: aload_3
    //   296: aconst_null
    //   297: aconst_null
    //   298: ldc -732411794
    //   300: iconst_1
    //   301: aload_0
    //   302: aload_1
    //   303: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   308: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   311: checkcast kotlin/jvm/functions/Function3
    //   314: iconst_3
    //   315: aconst_null
    //   316: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   319: aload_3
    //   320: aconst_null
    //   321: aconst_null
    //   322: ldc 484836904
    //   324: iconst_1
    //   325: aload_0
    //   326: aload_1
    //   327: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   332: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   335: checkcast kotlin/jvm/functions/Function3
    //   338: iconst_3
    //   339: aconst_null
    //   340: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   343: aload_3
    //   344: aconst_null
    //   345: aconst_null
    //   346: ldc -1663563927
    //   348: iconst_1
    //   349: aload_0
    //   350: aload_1
    //   351: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   356: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   359: checkcast kotlin/jvm/functions/Function3
    //   362: iconst_3
    //   363: aconst_null
    //   364: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   367: aload_3
    //   368: aconst_null
    //   369: aconst_null
    //   370: ldc 483002538
    //   372: iconst_1
    //   373: aload_0
    //   374: aload_1
    //   375: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   380: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   383: checkcast kotlin/jvm/functions/Function3
    //   386: iconst_3
    //   387: aconst_null
    //   388: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   391: aload_3
    //   392: aconst_null
    //   393: aconst_null
    //   394: ldc -1665398293
    //   396: iconst_1
    //   397: aload_0
    //   398: aload_1
    //   399: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   404: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   407: checkcast kotlin/jvm/functions/Function3
    //   410: iconst_3
    //   411: aconst_null
    //   412: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   415: aload_3
    //   416: aconst_null
    //   417: aconst_null
    //   418: ldc 481168172
    //   420: iconst_1
    //   421: aload_0
    //   422: aload_1
    //   423: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   428: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   431: checkcast kotlin/jvm/functions/Function3
    //   434: iconst_3
    //   435: aconst_null
    //   436: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   439: aload_3
    //   440: aconst_null
    //   441: aconst_null
    //   442: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   445: pop
    //   446: invokestatic getLambda$-1667232659$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   449: iconst_3
    //   450: aconst_null
    //   451: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   454: aload_3
    //   455: aconst_null
    //   456: aconst_null
    //   457: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopSettingsPanelKt;
    //   460: pop
    //   461: invokestatic getLambda$479333806$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   464: iconst_3
    //   465: aconst_null
    //   466: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   469: getstatic com/aibrowser/desktop/extensions/DesktopBrowserExtensions.INSTANCE : Lcom/aibrowser/desktop/extensions/DesktopBrowserExtensions;
    //   472: pop
    //   473: invokestatic getAvailable : ()Ljava/util/List;
    //   476: checkcast java/lang/Iterable
    //   479: dup
    //   480: astore_2
    //   481: invokeinterface iterator : ()Ljava/util/Iterator;
    //   486: astore_2
    //   487: aload_2
    //   488: invokeinterface hasNext : ()Z
    //   493: ifeq -> 543
    //   496: aload_2
    //   497: invokeinterface next : ()Ljava/lang/Object;
    //   502: dup
    //   503: astore #4
    //   505: checkcast com/aibrowser/desktop/extensions/DesktopBrowserExtension
    //   508: astore #4
    //   510: aload_3
    //   511: aload #4
    //   513: invokevirtual getId : ()Ljava/lang/String;
    //   516: aconst_null
    //   517: ldc -1443475381
    //   519: iconst_1
    //   520: aload #4
    //   522: aload_0
    //   523: aload_1
    //   524: <illegal opcode> invoke : (Lcom/aibrowser/desktop/extensions/DesktopBrowserExtension;Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   529: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   532: checkcast kotlin/jvm/functions/Function3
    //   535: iconst_2
    //   536: aconst_null
    //   537: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   540: goto -> 487
    //   543: aload_3
    //   544: aconst_null
    //   545: aconst_null
    //   546: ldc -1669067025
    //   548: iconst_1
    //   549: aload_1
    //   550: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   555: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   558: checkcast kotlin/jvm/functions/Function3
    //   561: iconst_3
    //   562: aconst_null
    //   563: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   566: aload_3
    //   567: aconst_null
    //   568: aconst_null
    //   569: ldc 477499440
    //   571: iconst_1
    //   572: aload_1
    //   573: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   578: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   581: checkcast kotlin/jvm/functions/Function3
    //   584: iconst_3
    //   585: aconst_null
    //   586: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   589: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   592: areturn
  }
  
  private static final Unit DesktopSettingsPanel$lambda$1(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopSettingsPanel(paramDesktopSettings, paramDesktopBrowserController, paramDesktopAppLockSettingsActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopBrowserLockSettings$lambda$7(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopBrowserLockSettings(paramDesktopAppLockSettingsActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPolicyControls$lambda$0$0$0(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, boolean paramBoolean) {
    paramDesktopAppLockSettingsActions.showForm(paramBoolean ? DesktopLockForm.SETUP : DesktopLockForm.DISABLE);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPolicyControls$lambda$1$0(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions) {
    paramDesktopAppLockSettingsActions.showForm(DesktopLockForm.SETUP);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPolicyControls$lambda$2(DesktopAppLockPolicy paramDesktopAppLockPolicy, boolean paramBoolean1, boolean paramBoolean2, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopLockPolicyControls(paramDesktopAppLockPolicy, paramBoolean1, paramBoolean2, paramDesktopAppLockSettingsActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopMasterLockControls$lambda$0$0(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions) {
    paramDesktopAppLockSettingsActions.showForm(DesktopLockForm.CHANGE);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopMasterLockControls$lambda$1$0(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions) {
    paramDesktopAppLockSettingsActions.showForm(DesktopLockForm.DISABLE);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopMasterLockControls$lambda$4$0$0$0(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, DesktopAppLockTimeout paramDesktopAppLockTimeout) {
    paramDesktopAppLockSettingsActions.setTimeout(paramDesktopAppLockTimeout);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopMasterLockControls$lambda$4(DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: iload_2
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_2
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 174
    //   24: invokestatic getDesktopLockTimeoutChoices : ()Ljava/util/List;
    //   27: checkcast java/lang/Iterable
    //   30: dup
    //   31: astore_2
    //   32: invokeinterface iterator : ()Ljava/util/Iterator;
    //   37: astore_2
    //   38: aload_2
    //   39: invokeinterface hasNext : ()Z
    //   44: ifeq -> 171
    //   47: aload_2
    //   48: invokeinterface next : ()Ljava/lang/Object;
    //   53: dup
    //   54: astore_3
    //   55: checkcast kotlin/Pair
    //   58: dup
    //   59: astore_3
    //   60: invokevirtual component1 : ()Ljava/lang/Object;
    //   63: checkcast com/aibrowser/desktop/security/DesktopAppLockTimeout
    //   66: astore #4
    //   68: aload_3
    //   69: invokevirtual component2 : ()Ljava/lang/Object;
    //   72: checkcast java/lang/String
    //   75: dup
    //   76: astore_3
    //   77: aload_1
    //   78: astore_3
    //   79: aload_1
    //   80: aload_0
    //   81: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   86: aload_1
    //   87: aload #4
    //   89: checkcast java/lang/Enum
    //   92: invokevirtual ordinal : ()I
    //   95: invokeinterface changed : (I)Z
    //   100: ior
    //   101: istore #5
    //   103: aload_3
    //   104: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   109: astore #6
    //   111: iload #5
    //   113: ifne -> 128
    //   116: aload #6
    //   118: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   121: pop
    //   122: invokestatic getEmpty : ()Ljava/lang/Object;
    //   125: if_acmpne -> 156
    //   128: astore #5
    //   130: aload_0
    //   131: aload #4
    //   133: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;)Lkotlin/jvm/functions/Function0;
    //   138: aload #5
    //   140: swap
    //   141: astore #4
    //   143: aload_3
    //   144: aload #4
    //   146: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   151: aload #4
    //   153: goto -> 158
    //   156: aload #6
    //   158: checkcast kotlin/jvm/functions/Function0
    //   161: dup
    //   162: astore_3
    //   163: aload_1
    //   164: iconst_0
    //   165: invokestatic DropdownChoice : (Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   168: goto -> 38
    //   171: goto -> 180
    //   174: aload_1
    //   175: invokeinterface skipToGroupEnd : ()V
    //   180: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   183: areturn
  }
  
  private static final Unit DesktopMasterLockControls$lambda$6(DesktopAppLockPolicy paramDesktopAppLockPolicy, boolean paramBoolean1, boolean paramBoolean2, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopMasterLockControls(paramDesktopAppLockPolicy, paramBoolean1, paramBoolean2, paramDesktopAppLockSettingsActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BackupControls$lambda$3$0$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit BackupControls$lambda$3$1$0$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.exportBackup(BackupControls$lambda$1(paramMutableState));
    return Unit.INSTANCE;
  }
  
  private static final Unit BackupControls$lambda$3$1$1$0(DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.restoreBackup(BackupControls$lambda$1(paramMutableState));
    return Unit.INSTANCE;
  }
  
  private static final Unit BackupControls$lambda$4(DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    BackupControls(paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SectionTitle$lambda$0(String paramString, int paramInt1, Composer paramComposer, int paramInt2) {
    SectionTitle(paramString, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ToggleSetting$lambda$1(String paramString, boolean paramBoolean, Function1<? super Boolean, Unit> paramFunction1, int paramInt1, Composer paramComposer, int paramInt2) {
    ToggleSetting(paramString, paramBoolean, paramFunction1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ChoiceRow$lambda$3$0$0(MutableState<Boolean> paramMutableState) {
    ChoiceRow$lambda$2(paramMutableState, true);
    return Unit.INSTANCE;
  }
  
  private static final Unit ChoiceRow$lambda$3$2$0(MutableState<Boolean> paramMutableState) {
    ChoiceRow$lambda$2(paramMutableState, false);
    return Unit.INSTANCE;
  }
  
  private static final Unit ChoiceRow$lambda$3$3(Function2 paramFunction2, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramColumnScope, "$this$DropdownMenu");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      paramFunction2.invoke(paramComposer, Integer.valueOf(0));
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ChoiceRow$lambda$4(String paramString1, String paramString2, Function2<? super Composer, ? super Integer, Unit> paramFunction2, int paramInt1, Composer paramComposer, int paramInt2) {
    ChoiceRow(paramString1, paramString2, paramFunction2, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DropdownChoice$lambda$0(String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DropdownChoice$lambda$1(String paramString, Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    DropdownChoice(paramString, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchOriginSetting$lambda$3$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchOriginSetting$lambda$4$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, SearchOriginSetting$lambda$1(paramMutableState), false, null, false, false, false, false, false, null, null, null, 65503));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchOriginSetting$lambda$5(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchOriginSetting(paramDesktopSettings, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit UserAgentSetting$lambda$3$0(MutableState paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramString = paramString;
    paramMutableState = paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit UserAgentSetting$lambda$4$0(DesktopBrowserController paramDesktopBrowserController, DesktopSettings paramDesktopSettings, MutableState<String> paramMutableState) {
    paramDesktopBrowserController.updateSettings(DesktopSettings.copy$default$50b124c7(paramDesktopSettings, null, false, false, null, null, null, false, null, false, false, false, false, false, UserAgentSetting$lambda$1(paramMutableState), null, null, 57343));
    return Unit.INSTANCE;
  }
  
  private static final Unit UserAgentSetting$lambda$5(DesktopSettings paramDesktopSettings, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    UserAgentSetting(paramDesktopSettings, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1(DesktopAppLockSettingsActions param1DesktopAppLockSettingsActions, Continuation<? super DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      this.$actions.refreshAvailability();
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopSettingsPanelKt$DesktopBrowserLockSettings$1$1(this.$actions, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopSettingsPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */