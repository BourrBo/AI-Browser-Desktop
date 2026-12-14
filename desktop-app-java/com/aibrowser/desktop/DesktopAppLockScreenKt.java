package com.aibrowser.desktop;

import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import com.aibrowser.desktop.security.DesktopAppLockResult;
import com.aibrowser.desktop.security.DesktopAppLockState;
import com.aibrowser.desktop.security.DesktopResetConfirmation;
import com.aibrowser.desktop.security.DesktopResetPermit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\001\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\016\n\002\b\002\n\002\020\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\020\021\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\f\n\002\030\002\n\002\b\007\n\002\030\002\n\002\030\002\n\002\b\006\n\002\030\002\n\000\032\"\020\000\032\0020\0012\006\020\002\032\0020\0032\b\020\004\032\004\030\0010\0052\006\020\006\032\0020\007H\000\032\030\020\b\032\0020\t2\006\020\002\032\0020\0032\006\020\n\032\0020\007H\002\032O\020\013\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\t2\006\020\020\032\0020\0072\b\b\002\020\021\032\0020\0222\f\020\023\032\b\022\004\022\0020\f0\024H\001b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\020\025\032%\020\032\032\0020\f2\022\020\033\032\n\022\006\b\001\022\0020\0160\034\"\0020\016H\001b\002\b\026¢\006\002\020\035\032m\020\036\032\0020\f2\006\020\037\032\0020 2\f\020!\032\b\022\004\022\0020\f0\0242\f\020\"\032\b\022\004\022\0020\f0\0242\022\020#\032\016\022\004\022\0020%\022\004\022\0020\f0$2\006\020&\032\0020'2\f\020(\032\b\022\004\022\0020\f0\024H\001b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\020)\032W\020*\032\0020\f2\006\020+\032\0020'2\f\020,\032\b\022\004\022\0020\f0\0242\022\020-\032\016\022\004\022\0020%\022\004\022\0020\f0$2\f\020.\032\b\022\004\022\0020\f0\024H\003b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\020/\032\037\0200\032\0020\fH\003b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\0201\032Y\0202\032\0020\f2\006\0203\032\002042\006\0205\032\0020\0222\006\0206\032\0020\0222\f\020,\032\b\022\004\022\0020\f0\0242\022\020-\032\016\022\004\022\0020%\022\004\022\0020\f0$H\003b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\0207\032-\0208\032\0020\f2\f\020.\032\b\022\004\022\0020\f0\024H\003b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\0209\032G\020:\032\0020\f2\006\020;\032\0020<2\006\020\037\032\0020=2\b\b\002\020\n\032\0020\0072\f\020>\032\b\022\004\022\0020\f0\024H\001b\002\b\026b\f\b\027\022\b\b\030\022\004\b\b(\031¢\006\002\020?¨\006@²\006\n\020A\032\0020\007X\002²\006\n\020\002\032\0020\003X\002²\006\f\020\004\032\004\030\0010\005X\002²\006\n\020B\032\0020\007X\002²\006\f\020C\032\004\030\0010DX\002²\006\n\020E\032\0020\007X\002²\006\n\020E\032\0020\007X\002²\006\f\020C\032\004\030\0010DX\002"}, d2 = {"desktopAppLockPresentation", "Lcom/aibrowser/desktop/DesktopAppLockPresentation;", "state", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "policy", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "helloAvailable", "", "desktopLockStatus", "", "legacy", "DesktopLockPasswordField", "", "entry", "Lcom/aibrowser/desktop/DesktopLockPasswordEntry;", "label", "enabled", "focus", "Landroidx/compose/ui/focus/FocusRequester;", "onSubmit", "Lkotlin/Function0;", "(Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ClearDesktopLockEntries", "entries", "", "([Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/runtime/Composer;I)V", "DesktopAppLockScreen", "actions", "Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;", "onRequestReset", "onCancelReset", "onReset", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/security/DesktopResetPermit;", "resetStatus", "Lcom/aibrowser/desktop/DesktopResetUiStatus;", "onExit", "(Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DesktopResetPanel", "status", "cancel", "reset", "exit", "(Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DesktopResetExplanation", "(Landroidx/compose/runtime/Composer;I)V", "DesktopResetConfirmationPanel", "input", "Lcom/aibrowser/desktop/security/DesktopResetConfirmation;", "phraseFocus", "finalFocus", "(Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "DesktopResetFailure", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "DesktopLockManagementForm", "form", "Lcom/aibrowser/desktop/DesktopLockForm;", "Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;", "onDone", "(Lcom/aibrowser/desktop/DesktopLockForm;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "AI Browser:desktop-app", "focused", "available", "feedback", "Lcom/aibrowser/desktop/DesktopLockFeedback;", "busy"})
public final class DesktopAppLockScreenKt {
  private static void DesktopLockPasswordField(DesktopLockPasswordEntry paramDesktopLockPasswordEntry, String paramString, boolean paramBoolean, FocusRequester paramFocusRequester, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'entry'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'label'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload #4
    //   14: ldc 'onSubmit'
    //   16: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   19: aload #5
    //   21: ldc -684323472
    //   23: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   28: astore #5
    //   30: iload #6
    //   32: istore #8
    //   34: iload #6
    //   36: bipush #6
    //   38: iand
    //   39: ifne -> 63
    //   42: iload #8
    //   44: aload #5
    //   46: aload_0
    //   47: invokeinterface changed : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #8
    //   63: iload #6
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 94
    //   71: iload #8
    //   73: aload #5
    //   75: aload_1
    //   76: invokeinterface changed : (Ljava/lang/Object;)Z
    //   81: ifeq -> 89
    //   84: bipush #32
    //   86: goto -> 91
    //   89: bipush #16
    //   91: ior
    //   92: istore #8
    //   94: iload #6
    //   96: sipush #384
    //   99: iand
    //   100: ifne -> 128
    //   103: iload #8
    //   105: aload #5
    //   107: iload_2
    //   108: invokeinterface changed : (Z)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #8
    //   128: iload #7
    //   130: bipush #8
    //   132: iand
    //   133: ifeq -> 144
    //   136: iload #8
    //   138: sipush #3072
    //   141: goto -> 175
    //   144: iload #6
    //   146: sipush #3072
    //   149: iand
    //   150: ifne -> 178
    //   153: iload #8
    //   155: aload #5
    //   157: aload_3
    //   158: invokeinterface changed : (Ljava/lang/Object;)Z
    //   163: ifeq -> 172
    //   166: sipush #2048
    //   169: goto -> 175
    //   172: sipush #1024
    //   175: ior
    //   176: istore #8
    //   178: iload #6
    //   180: sipush #24576
    //   183: iand
    //   184: ifne -> 213
    //   187: iload #8
    //   189: aload #5
    //   191: aload #4
    //   193: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   198: ifeq -> 207
    //   201: sipush #16384
    //   204: goto -> 210
    //   207: sipush #8192
    //   210: ior
    //   211: istore #8
    //   213: aload #5
    //   215: iload #8
    //   217: sipush #9363
    //   220: iand
    //   221: sipush #9362
    //   224: if_icmpeq -> 231
    //   227: iconst_1
    //   228: goto -> 232
    //   231: iconst_0
    //   232: iload #8
    //   234: iconst_1
    //   235: iand
    //   236: invokeinterface shouldExecute : (ZI)Z
    //   241: ifeq -> 996
    //   244: iload #7
    //   246: bipush #8
    //   248: iand
    //   249: ifeq -> 307
    //   252: aload #5
    //   254: dup
    //   255: astore #10
    //   257: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   262: dup
    //   263: astore #13
    //   265: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   268: pop
    //   269: invokestatic getEmpty : ()Ljava/lang/Object;
    //   272: if_acmpne -> 298
    //   275: new androidx/compose/ui/focus/FocusRequester
    //   278: dup
    //   279: invokespecial <init> : ()V
    //   282: astore #11
    //   284: aload #10
    //   286: aload #11
    //   288: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   293: aload #11
    //   295: goto -> 300
    //   298: aload #13
    //   300: checkcast androidx/compose/ui/focus/FocusRequester
    //   303: dup
    //   304: astore #9
    //   306: astore_3
    //   307: invokestatic getLocalClipboardManager : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   310: checkcast androidx/compose/runtime/CompositionLocal
    //   313: astore #10
    //   315: aload #5
    //   317: dup
    //   318: astore #11
    //   320: aload #10
    //   322: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   327: dup
    //   328: astore #14
    //   330: checkcast androidx/compose/ui/platform/ClipboardManager
    //   333: astore #9
    //   335: aload #5
    //   337: dup
    //   338: astore #12
    //   340: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   345: dup
    //   346: astore #11
    //   348: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   351: pop
    //   352: invokestatic getEmpty : ()Ljava/lang/Object;
    //   355: if_acmpne -> 383
    //   358: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   361: aconst_null
    //   362: iconst_2
    //   363: aconst_null
    //   364: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   367: astore #13
    //   369: aload #12
    //   371: aload #13
    //   373: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   378: aload #13
    //   380: goto -> 385
    //   383: aload #11
    //   385: checkcast androidx/compose/runtime/MutableState
    //   388: dup
    //   389: astore #11
    //   391: astore #10
    //   393: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   396: pop
    //   397: ldc 4.0
    //   399: invokestatic constructor-impl : (F)F
    //   402: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   405: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   408: astore #12
    //   410: aload #5
    //   412: astore #14
    //   414: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   417: checkcast androidx/compose/ui/Modifier
    //   420: astore #11
    //   422: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   425: pop
    //   426: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   429: astore #13
    //   431: aload #12
    //   433: aload #13
    //   435: aload #14
    //   437: bipush #6
    //   439: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   442: astore #13
    //   444: aload #11
    //   446: astore #11
    //   448: aload #13
    //   450: astore #12
    //   452: aload #14
    //   454: dup
    //   455: astore #13
    //   457: iconst_0
    //   458: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   461: invokestatic hashCode : (J)I
    //   464: istore #14
    //   466: aload #13
    //   468: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   473: astore #15
    //   475: aload #13
    //   477: aload #11
    //   479: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   482: astore #11
    //   484: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   487: pop
    //   488: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   491: astore #16
    //   493: aload #13
    //   495: dup
    //   496: astore #13
    //   498: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   503: instanceof androidx/compose/runtime/Applier
    //   506: ifne -> 512
    //   509: invokestatic invalidApplier : ()V
    //   512: aload #13
    //   514: invokeinterface startReusableNode : ()V
    //   519: aload #13
    //   521: invokeinterface getInserting : ()Z
    //   526: ifeq -> 541
    //   529: aload #13
    //   531: aload #16
    //   533: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   538: goto -> 548
    //   541: aload #13
    //   543: invokeinterface useNode : ()V
    //   548: aload #13
    //   550: dup
    //   551: astore #16
    //   553: dup
    //   554: astore #16
    //   556: aload #12
    //   558: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   561: pop
    //   562: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   565: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   568: aload #16
    //   570: aload #15
    //   572: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   575: pop
    //   576: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   579: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   582: aload #16
    //   584: iload #14
    //   586: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   589: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   592: pop
    //   593: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   596: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   599: aload #16
    //   601: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   604: pop
    //   605: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   608: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   611: aload #16
    //   613: aload #11
    //   615: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   618: pop
    //   619: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   622: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   625: aload #13
    //   627: astore #11
    //   629: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   632: aload #11
    //   634: astore #11
    //   636: checkcast androidx/compose/foundation/layout/ColumnScope
    //   639: pop
    //   640: aload_1
    //   641: aconst_null
    //   642: lconst_0
    //   643: aconst_null
    //   644: lconst_0
    //   645: aconst_null
    //   646: aconst_null
    //   647: aconst_null
    //   648: lconst_0
    //   649: aconst_null
    //   650: aconst_null
    //   651: lconst_0
    //   652: iconst_0
    //   653: iconst_0
    //   654: iconst_0
    //   655: iconst_0
    //   656: aconst_null
    //   657: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   660: pop
    //   661: aload #11
    //   663: bipush #6
    //   665: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   668: invokevirtual getLabelLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   671: aload #11
    //   673: bipush #14
    //   675: iload #8
    //   677: iconst_3
    //   678: ishr
    //   679: iand
    //   680: iconst_0
    //   681: ldc 131070
    //   683: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   686: invokestatic getLocalAutofillManager : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   689: aconst_null
    //   690: astore #12
    //   692: dup
    //   693: astore #16
    //   695: aload #12
    //   697: invokevirtual defaultProvidedValue$runtime : (Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;
    //   700: ldc -226624602
    //   702: iconst_1
    //   703: aload_0
    //   704: aload_3
    //   705: iload_2
    //   706: aload #4
    //   708: aload_1
    //   709: aload #9
    //   711: aload #10
    //   713: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/focus/FocusRequester;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/ClipboardManager;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function2;
    //   718: aload #11
    //   720: bipush #54
    //   722: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   725: checkcast kotlin/jvm/functions/Function2
    //   728: aload #11
    //   730: bipush #48
    //   732: getstatic androidx/compose/runtime/ProvidedValue.$stable : I
    //   735: ior
    //   736: invokestatic CompositionLocalProvider : (Landroidx/compose/runtime/ProvidedValue;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   739: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   742: checkcast androidx/compose/ui/Modifier
    //   745: ldc 40.0
    //   747: invokestatic constructor-impl : (F)F
    //   750: fconst_0
    //   751: iconst_2
    //   752: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   755: iconst_0
    //   756: aload #11
    //   758: astore #9
    //   760: iload #8
    //   762: bipush #14
    //   764: iand
    //   765: iconst_4
    //   766: if_icmpne -> 773
    //   769: iconst_1
    //   770: goto -> 774
    //   773: iconst_0
    //   774: iload #8
    //   776: bipush #112
    //   778: iand
    //   779: bipush #32
    //   781: if_icmpne -> 788
    //   784: iconst_1
    //   785: goto -> 789
    //   788: iconst_0
    //   789: ior
    //   790: istore #10
    //   792: aload #9
    //   794: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   799: astore #12
    //   801: iload #10
    //   803: ifne -> 818
    //   806: aload #12
    //   808: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   811: pop
    //   812: invokestatic getEmpty : ()Ljava/lang/Object;
    //   815: if_acmpne -> 851
    //   818: pop
    //   819: astore #10
    //   821: aload_0
    //   822: aload_1
    //   823: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;
    //   828: astore #12
    //   830: aload #10
    //   832: iconst_0
    //   833: aload #12
    //   835: astore #10
    //   837: aload #9
    //   839: aload #10
    //   841: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   846: aload #10
    //   848: goto -> 853
    //   851: aload #12
    //   853: checkcast kotlin/jvm/functions/Function1
    //   856: dup
    //   857: astore #9
    //   859: iconst_1
    //   860: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   863: astore #14
    //   865: aload #11
    //   867: astore #9
    //   869: iload #8
    //   871: bipush #14
    //   873: iand
    //   874: iconst_4
    //   875: if_icmpne -> 882
    //   878: iconst_1
    //   879: goto -> 883
    //   882: iconst_0
    //   883: istore #10
    //   885: aload #9
    //   887: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   892: astore #12
    //   894: iload #10
    //   896: ifne -> 911
    //   899: aload #12
    //   901: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   904: pop
    //   905: invokestatic getEmpty : ()Ljava/lang/Object;
    //   908: if_acmpne -> 933
    //   911: aload_0
    //   912: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function0;
    //   917: astore #10
    //   919: aload #9
    //   921: aload #10
    //   923: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   928: aload #10
    //   930: goto -> 935
    //   933: aload #12
    //   935: checkcast kotlin/jvm/functions/Function0
    //   938: dup
    //   939: astore #9
    //   941: aload #14
    //   943: iload_2
    //   944: aconst_null
    //   945: aconst_null
    //   946: aconst_null
    //   947: aconst_null
    //   948: aconst_null
    //   949: aconst_null
    //   950: ldc 1848078627
    //   952: iconst_1
    //   953: aload_0
    //   954: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function3;
    //   959: aload #11
    //   961: bipush #54
    //   963: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   966: checkcast kotlin/jvm/functions/Function3
    //   969: aload #11
    //   971: ldc 805306368
    //   973: sipush #896
    //   976: iload #8
    //   978: iand
    //   979: ior
    //   980: sipush #504
    //   983: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   986: aload #13
    //   988: invokeinterface endNode : ()V
    //   993: goto -> 1003
    //   996: aload #5
    //   998: invokeinterface skipToGroupEnd : ()V
    //   1003: aload #5
    //   1005: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1010: dup
    //   1011: ifnull -> 1035
    //   1014: aload_0
    //   1015: aload_1
    //   1016: iload_2
    //   1017: aload_3
    //   1018: aload #4
    //   1020: iload #6
    //   1022: iload #7
    //   1024: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;II)Lkotlin/jvm/functions/Function2;
    //   1029: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1034: return
    //   1035: pop
    //   1036: return
  }
  
  private static void ClearDesktopLockEntries(DesktopLockPasswordEntry[] paramArrayOfDesktopLockPasswordEntry, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'entries'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 1897145300
    //   9: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   14: astore_1
    //   15: iload_2
    //   16: istore_3
    //   17: aload_1
    //   18: ldc 2090500732
    //   20: aload_0
    //   21: arraylength
    //   22: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   25: invokeinterface startMovableGroup : (ILjava/lang/Object;)V
    //   30: iload_3
    //   31: aload_1
    //   32: aload_0
    //   33: arraylength
    //   34: invokeinterface changed : (I)Z
    //   39: ifeq -> 46
    //   42: iconst_4
    //   43: goto -> 47
    //   46: iconst_0
    //   47: ior
    //   48: istore_3
    //   49: iconst_0
    //   50: istore #4
    //   52: aload_0
    //   53: arraylength
    //   54: istore #5
    //   56: iload #4
    //   58: iload #5
    //   60: if_icmpge -> 94
    //   63: aload_0
    //   64: iload #4
    //   66: aaload
    //   67: astore #6
    //   69: iload_3
    //   70: aload_1
    //   71: aload #6
    //   73: invokeinterface changed : (Ljava/lang/Object;)Z
    //   78: ifeq -> 85
    //   81: iconst_4
    //   82: goto -> 86
    //   85: iconst_0
    //   86: ior
    //   87: istore_3
    //   88: iinc #4, 1
    //   91: goto -> 56
    //   94: aload_1
    //   95: invokeinterface endMovableGroup : ()V
    //   100: iload_3
    //   101: bipush #14
    //   103: iand
    //   104: ifne -> 111
    //   107: iload_3
    //   108: iconst_2
    //   109: ior
    //   110: istore_3
    //   111: aload_1
    //   112: iload_3
    //   113: iconst_3
    //   114: iand
    //   115: iconst_2
    //   116: if_icmpeq -> 123
    //   119: iconst_1
    //   120: goto -> 124
    //   123: iconst_0
    //   124: iload_3
    //   125: iconst_1
    //   126: iand
    //   127: invokeinterface shouldExecute : (ZI)Z
    //   132: ifeq -> 289
    //   135: invokestatic getLocalWindowInfo : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   138: checkcast androidx/compose/runtime/CompositionLocal
    //   141: astore #5
    //   143: aload_1
    //   144: dup
    //   145: astore #6
    //   147: aload #5
    //   149: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   154: dup
    //   155: astore #5
    //   157: checkcast androidx/compose/ui/platform/WindowInfo
    //   160: invokeinterface isWindowFocused : ()Z
    //   165: istore #4
    //   167: new kotlin/jvm/internal/SpreadBuilder
    //   170: dup
    //   171: iconst_2
    //   172: invokespecial <init> : (I)V
    //   175: dup
    //   176: astore #5
    //   178: iload #4
    //   180: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   183: invokevirtual add : (Ljava/lang/Object;)V
    //   186: aload #5
    //   188: aload_0
    //   189: invokevirtual addSpread : (Ljava/lang/Object;)V
    //   192: aload #5
    //   194: dup
    //   195: invokevirtual size : ()I
    //   198: anewarray java/lang/Object
    //   201: invokevirtual toArray : ([Ljava/lang/Object;)[Ljava/lang/Object;
    //   204: aload_1
    //   205: astore #6
    //   207: aload_1
    //   208: iload #4
    //   210: invokeinterface changed : (Z)Z
    //   215: aload_1
    //   216: aload_0
    //   217: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   222: ior
    //   223: istore_3
    //   224: aload #6
    //   226: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   231: astore #5
    //   233: iload_3
    //   234: ifne -> 249
    //   237: aload #5
    //   239: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   242: pop
    //   243: invokestatic getEmpty : ()Ljava/lang/Object;
    //   246: if_acmpne -> 273
    //   249: astore_3
    //   250: iload #4
    //   252: aload_0
    //   253: <illegal opcode> invoke : (Z[Lcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function1;
    //   258: aload_3
    //   259: swap
    //   260: astore_3
    //   261: aload #6
    //   263: aload_3
    //   264: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   269: aload_3
    //   270: goto -> 275
    //   273: aload #5
    //   275: checkcast kotlin/jvm/functions/Function1
    //   278: dup
    //   279: astore #5
    //   281: aload_1
    //   282: iconst_0
    //   283: invokestatic DisposableEffect : ([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   286: goto -> 295
    //   289: aload_1
    //   290: invokeinterface skipToGroupEnd : ()V
    //   295: aload_1
    //   296: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   301: dup
    //   302: ifnull -> 318
    //   305: aload_0
    //   306: iload_2
    //   307: <illegal opcode> invoke : ([Lcom/aibrowser/desktop/DesktopLockPasswordEntry;I)Lkotlin/jvm/functions/Function2;
    //   312: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   317: return
    //   318: pop
    //   319: return
  }
  
  public static final void DesktopAppLockScreen(CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, Function1<? super DesktopResetPermit, Unit> paramFunction1, DesktopResetUiStatus paramDesktopResetUiStatus, Function0<Unit> paramFunction03, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'actions'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'onRequestReset'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: ldc 'onCancelReset'
    //   15: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   18: aload_3
    //   19: ldc 'onReset'
    //   21: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   24: aload #4
    //   26: ldc 'resetStatus'
    //   28: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   31: aload #5
    //   33: ldc 'onExit'
    //   35: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   38: aload #6
    //   40: ldc 1055187180
    //   42: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   47: astore #6
    //   49: iload #7
    //   51: istore #8
    //   53: iload #7
    //   55: bipush #6
    //   57: iand
    //   58: ifne -> 101
    //   61: iload #8
    //   63: iload #7
    //   65: bipush #8
    //   67: iand
    //   68: ifne -> 82
    //   71: aload #6
    //   73: aload_0
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 90
    //   82: aload #6
    //   84: aload_0
    //   85: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   90: ifeq -> 97
    //   93: iconst_4
    //   94: goto -> 98
    //   97: iconst_2
    //   98: ior
    //   99: istore #8
    //   101: iload #7
    //   103: bipush #48
    //   105: iand
    //   106: ifne -> 132
    //   109: iload #8
    //   111: aload #6
    //   113: aload_1
    //   114: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   119: ifeq -> 127
    //   122: bipush #32
    //   124: goto -> 129
    //   127: bipush #16
    //   129: ior
    //   130: istore #8
    //   132: iload #7
    //   134: sipush #384
    //   137: iand
    //   138: ifne -> 166
    //   141: iload #8
    //   143: aload #6
    //   145: aload_2
    //   146: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   151: ifeq -> 160
    //   154: sipush #256
    //   157: goto -> 163
    //   160: sipush #128
    //   163: ior
    //   164: istore #8
    //   166: iload #7
    //   168: sipush #3072
    //   171: iand
    //   172: ifne -> 200
    //   175: iload #8
    //   177: aload #6
    //   179: aload_3
    //   180: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   185: ifeq -> 194
    //   188: sipush #2048
    //   191: goto -> 197
    //   194: sipush #1024
    //   197: ior
    //   198: istore #8
    //   200: iload #7
    //   202: sipush #24576
    //   205: iand
    //   206: ifne -> 241
    //   209: iload #8
    //   211: aload #6
    //   213: aload #4
    //   215: checkcast java/lang/Enum
    //   218: invokevirtual ordinal : ()I
    //   221: invokeinterface changed : (I)Z
    //   226: ifeq -> 235
    //   229: sipush #16384
    //   232: goto -> 238
    //   235: sipush #8192
    //   238: ior
    //   239: istore #8
    //   241: iload #7
    //   243: ldc 196608
    //   245: iand
    //   246: ifne -> 273
    //   249: iload #8
    //   251: aload #6
    //   253: aload #5
    //   255: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   260: ifeq -> 268
    //   263: ldc 131072
    //   265: goto -> 270
    //   268: ldc 65536
    //   270: ior
    //   271: istore #8
    //   273: aload #6
    //   275: iload #8
    //   277: ldc 74899
    //   279: iand
    //   280: ldc 74898
    //   282: if_icmpeq -> 289
    //   285: iconst_1
    //   286: goto -> 290
    //   289: iconst_0
    //   290: iload #8
    //   292: iconst_1
    //   293: iand
    //   294: invokeinterface shouldExecute : (ZI)Z
    //   299: ifeq -> 1346
    //   302: aload_0
    //   303: invokevirtual getState : ()Lkotlinx/coroutines/flow/StateFlow;
    //   306: aconst_null
    //   307: aload #6
    //   309: iconst_0
    //   310: iconst_1
    //   311: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   314: astore #9
    //   316: aload_0
    //   317: invokevirtual getPolicy : ()Lkotlinx/coroutines/flow/StateFlow;
    //   320: aconst_null
    //   321: aload #6
    //   323: iconst_0
    //   324: iconst_1
    //   325: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   328: astore #10
    //   330: aload_0
    //   331: invokevirtual getHelloAvailable : ()Lkotlinx/coroutines/flow/StateFlow;
    //   334: aconst_null
    //   335: aload #6
    //   337: iconst_0
    //   338: iconst_1
    //   339: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   342: astore #11
    //   344: aload_0
    //   345: invokevirtual getFeedback : ()Lkotlinx/coroutines/flow/StateFlow;
    //   348: aconst_null
    //   349: aload #6
    //   351: iconst_0
    //   352: iconst_1
    //   353: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   356: astore #12
    //   358: aload_0
    //   359: invokevirtual getBusy : ()Lkotlinx/coroutines/flow/StateFlow;
    //   362: aconst_null
    //   363: aload #6
    //   365: iconst_0
    //   366: iconst_1
    //   367: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   370: astore #13
    //   372: aload #9
    //   374: invokestatic DesktopAppLockScreen$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   377: aload #10
    //   379: dup
    //   380: astore #10
    //   382: dup
    //   383: astore #14
    //   385: invokeinterface getValue : ()Ljava/lang/Object;
    //   390: checkcast com/aibrowser/desktop/security/DesktopAppLockPolicy
    //   393: aload #11
    //   395: dup
    //   396: astore #10
    //   398: dup
    //   399: astore #14
    //   401: invokeinterface getValue : ()Ljava/lang/Object;
    //   406: checkcast java/lang/Boolean
    //   409: invokevirtual booleanValue : ()Z
    //   412: istore #11
    //   414: astore #14
    //   416: dup
    //   417: astore #10
    //   419: ldc 'state'
    //   421: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   424: aload #10
    //   426: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Locked.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Locked;
    //   429: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   432: istore #15
    //   434: aload #10
    //   436: instanceof com/aibrowser/desktop/security/DesktopAppLockState$Cooldown
    //   439: ifeq -> 450
    //   442: aload #10
    //   444: checkcast com/aibrowser/desktop/security/DesktopAppLockState$Cooldown
    //   447: goto -> 451
    //   450: aconst_null
    //   451: astore #16
    //   453: iload #15
    //   455: ifeq -> 482
    //   458: aload #14
    //   460: dup
    //   461: ifnull -> 470
    //   464: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   467: goto -> 472
    //   470: pop
    //   471: aconst_null
    //   472: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.LEGACY_PLATFORM_ONLY : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   475: if_acmpne -> 482
    //   478: iconst_1
    //   479: goto -> 483
    //   482: iconst_0
    //   483: istore #17
    //   485: iload #15
    //   487: ifne -> 495
    //   490: aload #16
    //   492: ifnull -> 519
    //   495: aload #14
    //   497: dup
    //   498: ifnull -> 507
    //   501: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   504: goto -> 509
    //   507: pop
    //   508: aconst_null
    //   509: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   512: if_acmpne -> 519
    //   515: iconst_1
    //   516: goto -> 520
    //   519: iconst_0
    //   520: istore #18
    //   522: new com/aibrowser/desktop/DesktopAppLockPresentation
    //   525: dup
    //   526: iload #18
    //   528: dup
    //   529: ifeq -> 549
    //   532: aload #14
    //   534: invokevirtual getQuickUnlockEnabled : ()Z
    //   537: ifeq -> 549
    //   540: iload #11
    //   542: ifeq -> 549
    //   545: iconst_1
    //   546: goto -> 550
    //   549: iconst_0
    //   550: iload #17
    //   552: iload #15
    //   554: dup
    //   555: ifne -> 574
    //   558: aload #16
    //   560: ifnonnull -> 574
    //   563: aload #10
    //   565: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Corrupt.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Corrupt;
    //   568: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   571: ifeq -> 578
    //   574: iconst_1
    //   575: goto -> 579
    //   578: iconst_0
    //   579: aload #10
    //   581: iload #17
    //   583: istore #11
    //   585: dup
    //   586: astore #10
    //   588: dup
    //   589: astore #14
    //   591: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Loading.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Loading;
    //   594: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   597: ifeq -> 605
    //   600: ldc 'Checking browser protection…'
    //   602: goto -> 769
    //   605: aload #14
    //   607: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Verifying.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Verifying;
    //   610: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   613: ifeq -> 621
    //   616: ldc 'Verifying…'
    //   618: goto -> 769
    //   621: aload #14
    //   623: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Corrupt.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Corrupt;
    //   626: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   629: ifeq -> 637
    //   632: ldc 'Browser lock data cannot be read safely. Reset the browser or exit.'
    //   634: goto -> 769
    //   637: aload #14
    //   639: instanceof com/aibrowser/desktop/security/DesktopAppLockState$Cooldown
    //   642: ifeq -> 692
    //   645: aload #10
    //   647: checkcast com/aibrowser/desktop/security/DesktopAppLockState$Cooldown
    //   650: invokevirtual getRemainingMillis : ()J
    //   653: ldc2_w 1000
    //   656: ldiv
    //   657: aload #10
    //   659: checkcast com/aibrowser/desktop/security/DesktopAppLockState$Cooldown
    //   662: invokevirtual getRemainingMillis : ()J
    //   665: ldc2_w 1000
    //   668: lrem
    //   669: lconst_0
    //   670: lcmp
    //   671: ifne -> 678
    //   674: iconst_0
    //   675: goto -> 679
    //   678: iconst_1
    //   679: i2l
    //   680: ladd
    //   681: dup2
    //   682: lstore #36
    //   684: <illegal opcode> makeConcatWithConstants : (J)Ljava/lang/String;
    //   689: goto -> 769
    //   692: aload #14
    //   694: getstatic com/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation;
    //   697: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   700: ifeq -> 708
    //   703: ldc 'Destructive browser reset'
    //   705: goto -> 769
    //   708: aload #14
    //   710: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Disabled.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Disabled;
    //   713: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   716: ifne -> 730
    //   719: aload #14
    //   721: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Unlocked.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Unlocked;
    //   724: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   727: ifeq -> 735
    //   730: ldc 'Browser content is hidden. Return to this window to continue.'
    //   732: goto -> 769
    //   735: aload #14
    //   737: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Locked.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Locked;
    //   740: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   743: ifeq -> 761
    //   746: iload #11
    //   748: ifeq -> 756
    //   751: ldc 'Upgrade browser protection: create a master password, then verify with Windows.'
    //   753: goto -> 769
    //   756: ldc 'Enter your master password to continue.'
    //   758: goto -> 769
    //   761: new kotlin/NoWhenBranchMatchedException
    //   764: dup
    //   765: invokespecial <init> : ()V
    //   768: athrow
    //   769: invokespecial <init> : (ZZZZZLjava/lang/String;)V
    //   772: astore #10
    //   774: aload #6
    //   776: dup
    //   777: astore #15
    //   779: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   784: dup
    //   785: astore #11
    //   787: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   790: pop
    //   791: invokestatic getEmpty : ()Ljava/lang/Object;
    //   794: if_acmpne -> 820
    //   797: new com/aibrowser/desktop/DesktopLockPasswordEntry
    //   800: dup
    //   801: invokespecial <init> : ()V
    //   804: astore #11
    //   806: aload #15
    //   808: aload #11
    //   810: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   815: aload #11
    //   817: goto -> 822
    //   820: aload #11
    //   822: checkcast com/aibrowser/desktop/DesktopLockPasswordEntry
    //   825: dup
    //   826: astore #14
    //   828: astore #11
    //   830: aload #6
    //   832: dup
    //   833: astore #15
    //   835: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   840: dup
    //   841: astore #17
    //   843: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   846: pop
    //   847: invokestatic getEmpty : ()Ljava/lang/Object;
    //   850: if_acmpne -> 876
    //   853: new androidx/compose/ui/focus/FocusRequester
    //   856: dup
    //   857: invokespecial <init> : ()V
    //   860: astore #14
    //   862: aload #15
    //   864: aload #14
    //   866: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   871: aload #14
    //   873: goto -> 878
    //   876: aload #17
    //   878: checkcast androidx/compose/ui/focus/FocusRequester
    //   881: dup
    //   882: astore #15
    //   884: astore #14
    //   886: iconst_1
    //   887: anewarray com/aibrowser/desktop/DesktopLockPasswordEntry
    //   890: dup
    //   891: astore #15
    //   893: iconst_0
    //   894: aload #11
    //   896: aastore
    //   897: aload #15
    //   899: aload #6
    //   901: iconst_0
    //   902: invokestatic ClearDesktopLockEntries : ([Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/runtime/Composer;I)V
    //   905: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   908: aload #6
    //   910: astore #15
    //   912: iload #8
    //   914: bipush #14
    //   916: iand
    //   917: iconst_4
    //   918: if_icmpeq -> 940
    //   921: iload #8
    //   923: bipush #8
    //   925: iand
    //   926: ifeq -> 944
    //   929: aload #6
    //   931: aload_0
    //   932: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   937: ifeq -> 944
    //   940: iconst_1
    //   941: goto -> 945
    //   944: iconst_0
    //   945: istore #16
    //   947: aload #15
    //   949: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   954: astore #17
    //   956: iload #16
    //   958: ifne -> 973
    //   961: aload #17
    //   963: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   966: pop
    //   967: invokestatic getEmpty : ()Ljava/lang/Object;
    //   970: if_acmpne -> 1006
    //   973: astore #16
    //   975: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopAppLockScreen$1$1
    //   978: dup
    //   979: aload_0
    //   980: aconst_null
    //   981: invokespecial <init> : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lkotlin/coroutines/Continuation;)V
    //   984: checkcast kotlin/jvm/functions/Function2
    //   987: aload #16
    //   989: swap
    //   990: astore #16
    //   992: aload #15
    //   994: aload #16
    //   996: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1001: aload #16
    //   1003: goto -> 1008
    //   1006: aload #17
    //   1008: checkcast kotlin/jvm/functions/Function2
    //   1011: dup
    //   1012: astore #15
    //   1014: aload #6
    //   1016: bipush #6
    //   1018: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1021: aload #9
    //   1023: invokestatic DesktopAppLockScreen$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   1026: aload #6
    //   1028: astore #15
    //   1030: aload #6
    //   1032: aload #9
    //   1034: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1039: iload #8
    //   1041: bipush #14
    //   1043: iand
    //   1044: iconst_4
    //   1045: if_icmpeq -> 1067
    //   1048: iload #8
    //   1050: bipush #8
    //   1052: iand
    //   1053: ifeq -> 1071
    //   1056: aload #6
    //   1058: aload_0
    //   1059: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1064: ifeq -> 1071
    //   1067: iconst_1
    //   1068: goto -> 1072
    //   1071: iconst_0
    //   1072: ior
    //   1073: istore #16
    //   1075: aload #15
    //   1077: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1082: astore #17
    //   1084: iload #16
    //   1086: ifne -> 1101
    //   1089: aload #17
    //   1091: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1094: pop
    //   1095: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1098: if_acmpne -> 1136
    //   1101: astore #16
    //   1103: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopAppLockScreen$2$1
    //   1106: dup
    //   1107: aload_0
    //   1108: aload #9
    //   1110: aconst_null
    //   1111: invokespecial <init> : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Landroidx/compose/runtime/State;Lkotlin/coroutines/Continuation;)V
    //   1114: checkcast kotlin/jvm/functions/Function2
    //   1117: aload #16
    //   1119: swap
    //   1120: astore #16
    //   1122: aload #15
    //   1124: aload #16
    //   1126: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1131: aload #16
    //   1133: goto -> 1138
    //   1136: aload #17
    //   1138: checkcast kotlin/jvm/functions/Function2
    //   1141: dup
    //   1142: astore #15
    //   1144: aload #6
    //   1146: iconst_0
    //   1147: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1150: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1153: checkcast androidx/compose/ui/Modifier
    //   1156: fconst_0
    //   1157: iconst_1
    //   1158: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1161: aload #6
    //   1163: astore #15
    //   1165: aload #6
    //   1167: aload #9
    //   1169: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1174: iload #8
    //   1176: sipush #896
    //   1179: iand
    //   1180: sipush #256
    //   1183: if_icmpne -> 1190
    //   1186: iconst_1
    //   1187: goto -> 1191
    //   1190: iconst_0
    //   1191: ior
    //   1192: aload #6
    //   1194: aload #10
    //   1196: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1201: ior
    //   1202: aload #6
    //   1204: aload #13
    //   1206: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1211: ior
    //   1212: istore #16
    //   1214: aload #15
    //   1216: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1221: astore #17
    //   1223: iload #16
    //   1225: ifne -> 1240
    //   1228: aload #17
    //   1230: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1233: pop
    //   1234: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1237: if_acmpne -> 1282
    //   1240: astore #16
    //   1242: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopAppLockScreen$3$1
    //   1245: dup
    //   1246: aload_2
    //   1247: aload #10
    //   1249: aload #11
    //   1251: aload #14
    //   1253: aload #9
    //   1255: aload #13
    //   1257: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/DesktopAppLockPresentation;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V
    //   1260: checkcast kotlin/jvm/functions/Function1
    //   1263: aload #16
    //   1265: swap
    //   1266: astore #16
    //   1268: aload #15
    //   1270: aload #16
    //   1272: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1277: aload #16
    //   1279: goto -> 1284
    //   1282: aload #17
    //   1284: checkcast kotlin/jvm/functions/Function1
    //   1287: dup
    //   1288: astore #15
    //   1290: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   1293: aconst_null
    //   1294: iconst_0
    //   1295: ldc -1722610090
    //   1297: iconst_1
    //   1298: aload #10
    //   1300: aload #4
    //   1302: aload_2
    //   1303: aload_3
    //   1304: aload #5
    //   1306: aload #13
    //   1308: aload_0
    //   1309: aload #11
    //   1311: aload #14
    //   1313: aload_1
    //   1314: aload #9
    //   1316: aload #12
    //   1318: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockPresentation;Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function3;
    //   1323: aload #6
    //   1325: bipush #54
    //   1327: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1330: checkcast kotlin/jvm/functions/Function3
    //   1333: aload #6
    //   1335: sipush #3072
    //   1338: bipush #6
    //   1340: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1343: goto -> 1353
    //   1346: aload #6
    //   1348: invokeinterface skipToGroupEnd : ()V
    //   1353: aload #6
    //   1355: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1360: dup
    //   1361: ifnull -> 1385
    //   1364: aload_0
    //   1365: aload_1
    //   1366: aload_2
    //   1367: aload_3
    //   1368: aload #4
    //   1370: aload #5
    //   1372: iload #7
    //   1374: <illegal opcode> invoke : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   1379: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1384: return
    //   1385: pop
    //   1386: return
  }
  
  private static final void DesktopResetPanel(DesktopResetUiStatus paramDesktopResetUiStatus, Function0<Unit> paramFunction01, Function1<? super DesktopResetPermit, Unit> paramFunction1, Function0<Unit> paramFunction02, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -386574850
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 50
    //   23: iload #6
    //   25: aload #4
    //   27: aload_0
    //   28: checkcast java/lang/Enum
    //   31: invokevirtual ordinal : ()I
    //   34: invokeinterface changed : (I)Z
    //   39: ifeq -> 46
    //   42: iconst_4
    //   43: goto -> 47
    //   46: iconst_2
    //   47: ior
    //   48: istore #6
    //   50: iload #5
    //   52: bipush #48
    //   54: iand
    //   55: ifne -> 81
    //   58: iload #6
    //   60: aload #4
    //   62: aload_1
    //   63: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   68: ifeq -> 76
    //   71: bipush #32
    //   73: goto -> 78
    //   76: bipush #16
    //   78: ior
    //   79: istore #6
    //   81: iload #5
    //   83: sipush #384
    //   86: iand
    //   87: ifne -> 115
    //   90: iload #6
    //   92: aload #4
    //   94: aload_2
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: ifeq -> 109
    //   103: sipush #256
    //   106: goto -> 112
    //   109: sipush #128
    //   112: ior
    //   113: istore #6
    //   115: iload #5
    //   117: sipush #3072
    //   120: iand
    //   121: ifne -> 149
    //   124: iload #6
    //   126: aload #4
    //   128: aload_3
    //   129: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   134: ifeq -> 143
    //   137: sipush #2048
    //   140: goto -> 146
    //   143: sipush #1024
    //   146: ior
    //   147: istore #6
    //   149: aload #4
    //   151: iload #6
    //   153: sipush #1171
    //   156: iand
    //   157: sipush #1170
    //   160: if_icmpeq -> 167
    //   163: iconst_1
    //   164: goto -> 168
    //   167: iconst_0
    //   168: iload #6
    //   170: iconst_1
    //   171: iand
    //   172: invokeinterface shouldExecute : (ZI)Z
    //   177: ifeq -> 807
    //   180: aload #4
    //   182: dup
    //   183: astore #9
    //   185: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   190: dup
    //   191: astore #11
    //   193: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   196: pop
    //   197: invokestatic getEmpty : ()Ljava/lang/Object;
    //   200: if_acmpne -> 226
    //   203: new com/aibrowser/desktop/security/DesktopResetConfirmation
    //   206: dup
    //   207: invokespecial <init> : ()V
    //   210: astore #12
    //   212: aload #9
    //   214: aload #12
    //   216: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   221: aload #12
    //   223: goto -> 228
    //   226: aload #11
    //   228: checkcast com/aibrowser/desktop/security/DesktopResetConfirmation
    //   231: dup
    //   232: astore #8
    //   234: astore #7
    //   236: aload #4
    //   238: dup
    //   239: astore #10
    //   241: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   246: dup
    //   247: astore #8
    //   249: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   252: pop
    //   253: invokestatic getEmpty : ()Ljava/lang/Object;
    //   256: if_acmpne -> 282
    //   259: new androidx/compose/ui/focus/FocusRequester
    //   262: dup
    //   263: invokespecial <init> : ()V
    //   266: astore #8
    //   268: aload #10
    //   270: aload #8
    //   272: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   277: aload #8
    //   279: goto -> 284
    //   282: aload #8
    //   284: checkcast androidx/compose/ui/focus/FocusRequester
    //   287: dup
    //   288: astore #9
    //   290: astore #8
    //   292: aload #4
    //   294: dup
    //   295: astore #10
    //   297: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   302: dup
    //   303: astore #12
    //   305: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   308: pop
    //   309: invokestatic getEmpty : ()Ljava/lang/Object;
    //   312: if_acmpne -> 338
    //   315: new androidx/compose/ui/focus/FocusRequester
    //   318: dup
    //   319: invokespecial <init> : ()V
    //   322: astore #9
    //   324: aload #10
    //   326: aload #9
    //   328: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   333: aload #9
    //   335: goto -> 340
    //   338: aload #12
    //   340: checkcast androidx/compose/ui/focus/FocusRequester
    //   343: dup
    //   344: astore #10
    //   346: astore #9
    //   348: aload_0
    //   349: aload #7
    //   351: invokevirtual getSecond : ()Z
    //   354: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   357: aload #4
    //   359: astore #10
    //   361: iload #6
    //   363: bipush #14
    //   365: iand
    //   366: iconst_4
    //   367: if_icmpne -> 374
    //   370: iconst_1
    //   371: goto -> 375
    //   374: iconst_0
    //   375: aload #4
    //   377: aload #7
    //   379: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   384: ior
    //   385: istore #11
    //   387: aload #10
    //   389: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   394: astore #12
    //   396: iload #11
    //   398: ifne -> 413
    //   401: aload #12
    //   403: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   406: pop
    //   407: invokestatic getEmpty : ()Ljava/lang/Object;
    //   410: if_acmpne -> 459
    //   413: astore #12
    //   415: astore #11
    //   417: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopResetPanel$1$1
    //   420: dup
    //   421: aload_0
    //   422: aload #7
    //   424: aload #9
    //   426: aload #8
    //   428: aconst_null
    //   429: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopResetUiStatus;Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/coroutines/Continuation;)V
    //   432: checkcast kotlin/jvm/functions/Function2
    //   435: astore #13
    //   437: aload #11
    //   439: aload #12
    //   441: aload #13
    //   443: astore #11
    //   445: aload #10
    //   447: aload #11
    //   449: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   454: aload #11
    //   456: goto -> 461
    //   459: aload #12
    //   461: checkcast kotlin/jvm/functions/Function2
    //   464: dup
    //   465: astore #10
    //   467: aload #4
    //   469: bipush #14
    //   471: iload #6
    //   473: iand
    //   474: invokestatic LaunchedEffect : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   477: aload #4
    //   479: iconst_0
    //   480: invokestatic DesktopResetExplanation : (Landroidx/compose/runtime/Composer;I)V
    //   483: aload_0
    //   484: getstatic com/aibrowser/desktop/DesktopAppLockScreenKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   487: swap
    //   488: invokevirtual ordinal : ()I
    //   491: iaload
    //   492: tableswitch default -> 780, 1 -> 524, 2 -> 582, 3 -> 630, 4 -> 663
    //   524: aload #4
    //   526: ldc -2131224022
    //   528: invokeinterface startReplaceGroup : (I)V
    //   533: aload #7
    //   535: aload #8
    //   537: aload #9
    //   539: aload_1
    //   540: aload_2
    //   541: aload #4
    //   543: sipush #432
    //   546: getstatic com/aibrowser/desktop/security/DesktopResetConfirmation.$stable : I
    //   549: ior
    //   550: sipush #7168
    //   553: iload #6
    //   555: bipush #6
    //   557: ishl
    //   558: iand
    //   559: ior
    //   560: ldc 57344
    //   562: iload #6
    //   564: bipush #6
    //   566: ishl
    //   567: iand
    //   568: ior
    //   569: invokestatic DesktopResetConfirmationPanel : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   572: aload #4
    //   574: invokeinterface endReplaceGroup : ()V
    //   579: goto -> 804
    //   582: aload #4
    //   584: ldc -2131220250
    //   586: invokeinterface startReplaceGroup : (I)V
    //   591: ldc 'Closing browser work and removing local data. Do not reopen yet.'
    //   593: aconst_null
    //   594: lconst_0
    //   595: aconst_null
    //   596: lconst_0
    //   597: aconst_null
    //   598: aconst_null
    //   599: aconst_null
    //   600: lconst_0
    //   601: aconst_null
    //   602: aconst_null
    //   603: lconst_0
    //   604: iconst_0
    //   605: iconst_0
    //   606: iconst_0
    //   607: iconst_0
    //   608: aconst_null
    //   609: aconst_null
    //   610: aload #4
    //   612: bipush #6
    //   614: iconst_0
    //   615: ldc 262142
    //   617: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   620: aload #4
    //   622: invokeinterface endReplaceGroup : ()V
    //   627: goto -> 804
    //   630: aload #4
    //   632: ldc -2131216681
    //   634: invokeinterface startReplaceGroup : (I)V
    //   639: aload_3
    //   640: aload #4
    //   642: bipush #14
    //   644: iload #6
    //   646: bipush #9
    //   648: ishr
    //   649: iand
    //   650: invokestatic DesktopResetFailure : (Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   653: aload #4
    //   655: invokeinterface endReplaceGroup : ()V
    //   660: goto -> 804
    //   663: aload #4
    //   665: ldc -1643126914
    //   667: invokeinterface startReplaceGroup : (I)V
    //   672: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   675: checkcast androidx/compose/runtime/CompositionLocal
    //   678: astore #11
    //   680: aload #4
    //   682: dup
    //   683: astore #8
    //   685: aload #11
    //   687: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   692: dup
    //   693: astore #9
    //   695: checkcast com/aibrowser/core/branding/BrowserEdition
    //   698: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   701: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   704: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   709: aconst_null
    //   710: lconst_0
    //   711: aconst_null
    //   712: lconst_0
    //   713: aconst_null
    //   714: aconst_null
    //   715: aconst_null
    //   716: lconst_0
    //   717: aconst_null
    //   718: aconst_null
    //   719: lconst_0
    //   720: iconst_0
    //   721: iconst_0
    //   722: iconst_0
    //   723: iconst_0
    //   724: aconst_null
    //   725: aconst_null
    //   726: aload #4
    //   728: iconst_0
    //   729: iconst_0
    //   730: ldc 262142
    //   732: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   735: aload_3
    //   736: aconst_null
    //   737: iconst_0
    //   738: aconst_null
    //   739: aconst_null
    //   740: aconst_null
    //   741: aconst_null
    //   742: aconst_null
    //   743: aconst_null
    //   744: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   747: pop
    //   748: invokestatic getLambda$-993564958$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   751: aload #4
    //   753: ldc 805306368
    //   755: bipush #14
    //   757: iload #6
    //   759: bipush #9
    //   761: ishr
    //   762: iand
    //   763: ior
    //   764: sipush #510
    //   767: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   770: aload #4
    //   772: invokeinterface endReplaceGroup : ()V
    //   777: goto -> 804
    //   780: aload #4
    //   782: ldc -2131225385
    //   784: invokeinterface startReplaceGroup : (I)V
    //   789: aload #4
    //   791: invokeinterface endReplaceGroup : ()V
    //   796: new kotlin/NoWhenBranchMatchedException
    //   799: dup
    //   800: invokespecial <init> : ()V
    //   803: athrow
    //   804: goto -> 814
    //   807: aload #4
    //   809: invokeinterface skipToGroupEnd : ()V
    //   814: aload #4
    //   816: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   821: dup
    //   822: ifnull -> 842
    //   825: aload_0
    //   826: aload_1
    //   827: aload_2
    //   828: aload_3
    //   829: iload #5
    //   831: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   836: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   841: return
    //   842: pop
    //   843: return
  }
  
  private static final void DesktopResetExplanation(Composer paramComposer, int paramInt) {
    if ((paramComposer = paramComposer.startRestartGroup(866882667)).shouldExecute((paramInt != 0), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("There is no password recovery. Reset permanently removes tabs and groups; bookmarks, reading lists, collections and history; cookies, cache, site permissions and Chromium profiles; saved passwords and autofill; settings and extensions; search pairing; offline pages and temporary files; AI conversations, memory, models and caches; and the browser-lock credential and cooldown.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
      TextKt.Text-Nvy7gAk("Downloaded files in Downloads, the installed browser and the installed search companion are preserved. Download history is removed.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    if (paramComposer.endRestartGroup() != null) {
      paramComposer.endRestartGroup().updateScope(paramInt::DesktopResetExplanation$lambda$0);
      return;
    } 
    paramComposer.endRestartGroup();
  }
  
  private static final void DesktopResetConfirmationPanel(DesktopResetConfirmation paramDesktopResetConfirmation, FocusRequester paramFocusRequester1, FocusRequester paramFocusRequester2, Function0<Unit> paramFunction0, Function1<? super DesktopResetPermit, Unit> paramFunction1, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #5
    //   2: ldc -1048209578
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #5
    //   11: iload #6
    //   13: istore #7
    //   15: iload #6
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #7
    //   25: iload #6
    //   27: bipush #8
    //   29: iand
    //   30: ifne -> 44
    //   33: aload #5
    //   35: aload_0
    //   36: invokeinterface changed : (Ljava/lang/Object;)Z
    //   41: goto -> 52
    //   44: aload #5
    //   46: aload_0
    //   47: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #7
    //   63: iload #6
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 94
    //   71: iload #7
    //   73: aload #5
    //   75: aload_1
    //   76: invokeinterface changed : (Ljava/lang/Object;)Z
    //   81: ifeq -> 89
    //   84: bipush #32
    //   86: goto -> 91
    //   89: bipush #16
    //   91: ior
    //   92: istore #7
    //   94: iload #6
    //   96: sipush #384
    //   99: iand
    //   100: ifne -> 128
    //   103: iload #7
    //   105: aload #5
    //   107: aload_2
    //   108: invokeinterface changed : (Ljava/lang/Object;)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #7
    //   128: iload #6
    //   130: sipush #3072
    //   133: iand
    //   134: ifne -> 162
    //   137: iload #7
    //   139: aload #5
    //   141: aload_3
    //   142: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   147: ifeq -> 156
    //   150: sipush #2048
    //   153: goto -> 159
    //   156: sipush #1024
    //   159: ior
    //   160: istore #7
    //   162: iload #6
    //   164: sipush #24576
    //   167: iand
    //   168: ifne -> 197
    //   171: iload #7
    //   173: aload #5
    //   175: aload #4
    //   177: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   182: ifeq -> 191
    //   185: sipush #16384
    //   188: goto -> 194
    //   191: sipush #8192
    //   194: ior
    //   195: istore #7
    //   197: aload #5
    //   199: iload #7
    //   201: sipush #9363
    //   204: iand
    //   205: sipush #9362
    //   208: if_icmpeq -> 215
    //   211: iconst_1
    //   212: goto -> 216
    //   215: iconst_0
    //   216: iload #7
    //   218: iconst_1
    //   219: iand
    //   220: invokeinterface shouldExecute : (ZI)Z
    //   225: ifeq -> 963
    //   228: aload_0
    //   229: invokevirtual getSecond : ()Z
    //   232: ifne -> 654
    //   235: aload #5
    //   237: ldc 1495916850
    //   239: invokeinterface startReplaceGroup : (I)V
    //   244: ldc 'Step 1 of 2. Type RESET BROWSER exactly to acknowledge permanent data loss. This phrase is not authentication.'
    //   246: aconst_null
    //   247: lconst_0
    //   248: aconst_null
    //   249: lconst_0
    //   250: aconst_null
    //   251: aconst_null
    //   252: aconst_null
    //   253: lconst_0
    //   254: aconst_null
    //   255: aconst_null
    //   256: lconst_0
    //   257: iconst_0
    //   258: iconst_0
    //   259: iconst_0
    //   260: iconst_0
    //   261: aconst_null
    //   262: aconst_null
    //   263: aload #5
    //   265: iconst_0
    //   266: iconst_0
    //   267: ldc 262142
    //   269: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   272: aload_0
    //   273: invokevirtual getTyped : ()Ljava/lang/String;
    //   276: aload #5
    //   278: astore #9
    //   280: iload #7
    //   282: bipush #14
    //   284: iand
    //   285: iconst_4
    //   286: if_icmpeq -> 308
    //   289: iload #7
    //   291: bipush #8
    //   293: iand
    //   294: ifeq -> 312
    //   297: aload #5
    //   299: aload_0
    //   300: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   305: ifeq -> 312
    //   308: iconst_1
    //   309: goto -> 313
    //   312: iconst_0
    //   313: istore #8
    //   315: aload #9
    //   317: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   322: astore #10
    //   324: iload #8
    //   326: ifne -> 341
    //   329: aload #10
    //   331: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   334: pop
    //   335: invokestatic getEmpty : ()Ljava/lang/Object;
    //   338: if_acmpne -> 368
    //   341: astore #8
    //   343: aload_0
    //   344: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;)Lkotlin/jvm/functions/Function1;
    //   349: aload #8
    //   351: swap
    //   352: astore #8
    //   354: aload #9
    //   356: aload #8
    //   358: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   363: aload #8
    //   365: goto -> 370
    //   368: aload #10
    //   370: checkcast kotlin/jvm/functions/Function1
    //   373: dup
    //   374: astore #8
    //   376: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   379: checkcast androidx/compose/ui/Modifier
    //   382: fconst_0
    //   383: iconst_1
    //   384: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   387: aload_1
    //   388: invokestatic focusRequester : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/FocusRequester;)Landroidx/compose/ui/Modifier;
    //   391: iconst_0
    //   392: iconst_0
    //   393: aconst_null
    //   394: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   397: pop
    //   398: invokestatic getLambda$1435704897$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   401: aconst_null
    //   402: aconst_null
    //   403: aconst_null
    //   404: aconst_null
    //   405: aconst_null
    //   406: aconst_null
    //   407: iconst_0
    //   408: aconst_null
    //   409: aconst_null
    //   410: aconst_null
    //   411: iconst_1
    //   412: iconst_0
    //   413: iconst_0
    //   414: aconst_null
    //   415: aconst_null
    //   416: aconst_null
    //   417: aload #5
    //   419: ldc 1572864
    //   421: ldc 12582912
    //   423: iconst_0
    //   424: ldc 8257464
    //   426: invokestatic OutlinedTextField : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V
    //   429: aload #5
    //   431: astore #9
    //   433: iload #7
    //   435: bipush #14
    //   437: iand
    //   438: iconst_4
    //   439: if_icmpeq -> 461
    //   442: iload #7
    //   444: bipush #8
    //   446: iand
    //   447: ifeq -> 465
    //   450: aload #5
    //   452: aload_0
    //   453: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   458: ifeq -> 465
    //   461: iconst_1
    //   462: goto -> 466
    //   465: iconst_0
    //   466: istore #8
    //   468: aload #9
    //   470: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   475: astore #10
    //   477: iload #8
    //   479: ifne -> 494
    //   482: aload #10
    //   484: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   487: pop
    //   488: invokestatic getEmpty : ()Ljava/lang/Object;
    //   491: if_acmpne -> 521
    //   494: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopResetConfirmationPanel$2$1
    //   497: dup
    //   498: aload_0
    //   499: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;)V
    //   502: checkcast kotlin/reflect/KFunction
    //   505: astore #8
    //   507: aload #9
    //   509: aload #8
    //   511: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   516: aload #8
    //   518: goto -> 523
    //   521: aload #10
    //   523: checkcast kotlin/reflect/KFunction
    //   526: dup
    //   527: astore #8
    //   529: checkcast kotlin/jvm/functions/Function0
    //   532: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   535: checkcast androidx/compose/ui/Modifier
    //   538: fconst_0
    //   539: iconst_1
    //   540: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   543: aload_0
    //   544: invokevirtual getCanContinue : ()Z
    //   547: aconst_null
    //   548: aconst_null
    //   549: aconst_null
    //   550: aconst_null
    //   551: aconst_null
    //   552: aconst_null
    //   553: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   556: pop
    //   557: invokestatic getLambda$454204715$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   560: aload #5
    //   562: ldc 805306416
    //   564: sipush #504
    //   567: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   570: aload_3
    //   571: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   574: checkcast androidx/compose/ui/Modifier
    //   577: fconst_0
    //   578: iconst_1
    //   579: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   582: iconst_0
    //   583: aconst_null
    //   584: aconst_null
    //   585: aconst_null
    //   586: aconst_null
    //   587: aconst_null
    //   588: aconst_null
    //   589: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   592: pop
    //   593: invokestatic getLambda$-1039698178$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   596: aload #5
    //   598: ldc 805306416
    //   600: bipush #14
    //   602: iload #7
    //   604: bipush #9
    //   606: ishr
    //   607: iand
    //   608: ior
    //   609: sipush #508
    //   612: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   615: aload #5
    //   617: invokeinterface endReplaceGroup : ()V
    //   622: aload #5
    //   624: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   629: dup
    //   630: ifnull -> 652
    //   633: aload_0
    //   634: aload_1
    //   635: aload_2
    //   636: aload_3
    //   637: aload #4
    //   639: iload #6
    //   641: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;I)Lkotlin/jvm/functions/Function2;
    //   646: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   651: return
    //   652: pop
    //   653: return
    //   654: aload #5
    //   656: ldc 1496526124
    //   658: invokeinterface startReplaceGroup : (I)V
    //   663: aload #5
    //   665: invokeinterface endReplaceGroup : ()V
    //   670: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   673: checkcast androidx/compose/runtime/CompositionLocal
    //   676: astore #8
    //   678: aload #5
    //   680: dup
    //   681: astore #9
    //   683: aload #8
    //   685: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   690: dup
    //   691: astore #10
    //   693: checkcast com/aibrowser/core/branding/BrowserEdition
    //   696: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   699: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   702: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   707: aconst_null
    //   708: lconst_0
    //   709: aconst_null
    //   710: lconst_0
    //   711: aconst_null
    //   712: aconst_null
    //   713: aconst_null
    //   714: lconst_0
    //   715: aconst_null
    //   716: aconst_null
    //   717: lconst_0
    //   718: iconst_0
    //   719: iconst_0
    //   720: iconst_0
    //   721: iconst_0
    //   722: aconst_null
    //   723: aconst_null
    //   724: aload #5
    //   726: iconst_0
    //   727: iconst_0
    //   728: ldc 262142
    //   730: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   733: aload #5
    //   735: astore #9
    //   737: iload #7
    //   739: bipush #14
    //   741: iand
    //   742: iconst_4
    //   743: if_icmpeq -> 765
    //   746: iload #7
    //   748: bipush #8
    //   750: iand
    //   751: ifeq -> 769
    //   754: aload #5
    //   756: aload_0
    //   757: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   762: ifeq -> 769
    //   765: iconst_1
    //   766: goto -> 770
    //   769: iconst_0
    //   770: iload #7
    //   772: ldc 57344
    //   774: iand
    //   775: sipush #16384
    //   778: if_icmpne -> 785
    //   781: iconst_1
    //   782: goto -> 786
    //   785: iconst_0
    //   786: ior
    //   787: istore #8
    //   789: aload #9
    //   791: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   796: astore #10
    //   798: iload #8
    //   800: ifne -> 815
    //   803: aload #10
    //   805: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   808: pop
    //   809: invokestatic getEmpty : ()Ljava/lang/Object;
    //   812: if_acmpne -> 839
    //   815: aload_0
    //   816: aload #4
    //   818: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;
    //   823: astore #8
    //   825: aload #9
    //   827: aload #8
    //   829: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   834: aload #8
    //   836: goto -> 841
    //   839: aload #10
    //   841: checkcast kotlin/jvm/functions/Function0
    //   844: dup
    //   845: astore #8
    //   847: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   850: checkcast androidx/compose/ui/Modifier
    //   853: fconst_0
    //   854: iconst_1
    //   855: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   858: aload_2
    //   859: invokestatic focusRequester : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/FocusRequester;)Landroidx/compose/ui/Modifier;
    //   862: iconst_0
    //   863: aconst_null
    //   864: getstatic androidx/compose/material3/ButtonDefaults.INSTANCE : Landroidx/compose/material3/ButtonDefaults;
    //   867: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   870: pop
    //   871: aload #5
    //   873: bipush #6
    //   875: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   878: invokevirtual getError-0d7_KjU : ()J
    //   881: lconst_0
    //   882: lconst_0
    //   883: lconst_0
    //   884: aload #5
    //   886: sipush #24576
    //   889: bipush #14
    //   891: invokevirtual buttonColors-ro_MJ88 : (JJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/ButtonColors;
    //   894: aconst_null
    //   895: aconst_null
    //   896: aconst_null
    //   897: aconst_null
    //   898: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   901: pop
    //   902: invokestatic getLambda$1034006886$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   905: aload #5
    //   907: ldc 805306368
    //   909: sipush #492
    //   912: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   915: aload_3
    //   916: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   919: checkcast androidx/compose/ui/Modifier
    //   922: fconst_0
    //   923: iconst_1
    //   924: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   927: iconst_0
    //   928: aconst_null
    //   929: aconst_null
    //   930: aconst_null
    //   931: aconst_null
    //   932: aconst_null
    //   933: aconst_null
    //   934: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   937: pop
    //   938: invokestatic getLambda$-1953356039$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   941: aload #5
    //   943: ldc 805306416
    //   945: bipush #14
    //   947: iload #7
    //   949: bipush #9
    //   951: ishr
    //   952: iand
    //   953: ior
    //   954: sipush #508
    //   957: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   960: goto -> 970
    //   963: aload #5
    //   965: invokeinterface skipToGroupEnd : ()V
    //   970: aload #5
    //   972: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   977: dup
    //   978: ifnull -> 1000
    //   981: aload_0
    //   982: aload_1
    //   983: aload_2
    //   984: aload_3
    //   985: aload #4
    //   987: iload #6
    //   989: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopResetConfirmation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;I)Lkotlin/jvm/functions/Function2;
    //   994: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   999: return
    //   1000: pop
    //   1001: return
  }
  
  private static final void DesktopResetFailure(Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -350637132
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
    //   21: invokeinterface changedInstance : (Ljava/lang/Object;)Z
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
    //   57: ifeq -> 154
    //   60: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   63: checkcast androidx/compose/runtime/CompositionLocal
    //   66: astore #4
    //   68: aload_1
    //   69: dup
    //   70: astore #5
    //   72: aload #4
    //   74: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   79: dup
    //   80: astore #4
    //   82: checkcast com/aibrowser/core/branding/BrowserEdition
    //   85: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   88: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   91: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   96: aconst_null
    //   97: lconst_0
    //   98: aconst_null
    //   99: lconst_0
    //   100: aconst_null
    //   101: aconst_null
    //   102: aconst_null
    //   103: lconst_0
    //   104: aconst_null
    //   105: aconst_null
    //   106: lconst_0
    //   107: iconst_0
    //   108: iconst_0
    //   109: iconst_0
    //   110: iconst_0
    //   111: aconst_null
    //   112: aconst_null
    //   113: aload_1
    //   114: iconst_0
    //   115: iconst_0
    //   116: ldc 262142
    //   118: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   121: aload_0
    //   122: aconst_null
    //   123: iconst_0
    //   124: aconst_null
    //   125: aconst_null
    //   126: aconst_null
    //   127: aconst_null
    //   128: aconst_null
    //   129: aconst_null
    //   130: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   133: pop
    //   134: invokestatic getLambda$1531638769$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   137: aload_1
    //   138: ldc 805306368
    //   140: bipush #14
    //   142: iload_3
    //   143: iand
    //   144: ior
    //   145: sipush #510
    //   148: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   151: goto -> 160
    //   154: aload_1
    //   155: invokeinterface skipToGroupEnd : ()V
    //   160: aload_1
    //   161: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   166: dup
    //   167: ifnull -> 183
    //   170: aload_0
    //   171: iload_2
    //   172: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   177: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   182: return
    //   183: pop
    //   184: return
  }
  
  public static final void DesktopLockManagementForm(DesktopLockForm paramDesktopLockForm, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, boolean paramBoolean, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'form'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'actions'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc 'onDone'
    //   15: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   18: aload #4
    //   20: ldc 1400785924
    //   22: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   27: astore #4
    //   29: iload #5
    //   31: istore #7
    //   33: iload #5
    //   35: bipush #6
    //   37: iand
    //   38: ifne -> 68
    //   41: iload #7
    //   43: aload #4
    //   45: aload_0
    //   46: checkcast java/lang/Enum
    //   49: invokevirtual ordinal : ()I
    //   52: invokeinterface changed : (I)Z
    //   57: ifeq -> 64
    //   60: iconst_4
    //   61: goto -> 65
    //   64: iconst_2
    //   65: ior
    //   66: istore #7
    //   68: iload #5
    //   70: bipush #48
    //   72: iand
    //   73: ifne -> 118
    //   76: iload #7
    //   78: iload #5
    //   80: bipush #64
    //   82: iand
    //   83: ifne -> 97
    //   86: aload #4
    //   88: aload_1
    //   89: invokeinterface changed : (Ljava/lang/Object;)Z
    //   94: goto -> 105
    //   97: aload #4
    //   99: aload_1
    //   100: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   105: ifeq -> 113
    //   108: bipush #32
    //   110: goto -> 115
    //   113: bipush #16
    //   115: ior
    //   116: istore #7
    //   118: iload #6
    //   120: iconst_4
    //   121: iand
    //   122: ifeq -> 133
    //   125: iload #7
    //   127: sipush #384
    //   130: goto -> 164
    //   133: iload #5
    //   135: sipush #384
    //   138: iand
    //   139: ifne -> 167
    //   142: iload #7
    //   144: aload #4
    //   146: iload_2
    //   147: invokeinterface changed : (Z)Z
    //   152: ifeq -> 161
    //   155: sipush #256
    //   158: goto -> 164
    //   161: sipush #128
    //   164: ior
    //   165: istore #7
    //   167: iload #5
    //   169: sipush #3072
    //   172: iand
    //   173: ifne -> 201
    //   176: iload #7
    //   178: aload #4
    //   180: aload_3
    //   181: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   186: ifeq -> 195
    //   189: sipush #2048
    //   192: goto -> 198
    //   195: sipush #1024
    //   198: ior
    //   199: istore #7
    //   201: aload #4
    //   203: iload #7
    //   205: sipush #1171
    //   208: iand
    //   209: sipush #1170
    //   212: if_icmpeq -> 219
    //   215: iconst_1
    //   216: goto -> 220
    //   219: iconst_0
    //   220: iload #7
    //   222: iconst_1
    //   223: iand
    //   224: invokeinterface shouldExecute : (ZI)Z
    //   229: ifeq -> 2016
    //   232: iload #6
    //   234: iconst_4
    //   235: iand
    //   236: ifeq -> 241
    //   239: iconst_0
    //   240: istore_2
    //   241: aload #4
    //   243: dup
    //   244: astore #10
    //   246: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   251: dup
    //   252: astore #13
    //   254: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   257: pop
    //   258: invokestatic getEmpty : ()Ljava/lang/Object;
    //   261: if_acmpne -> 287
    //   264: new com/aibrowser/desktop/DesktopLockPasswordEntry
    //   267: dup
    //   268: invokespecial <init> : ()V
    //   271: astore #15
    //   273: aload #10
    //   275: aload #15
    //   277: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   282: aload #15
    //   284: goto -> 289
    //   287: aload #13
    //   289: checkcast com/aibrowser/desktop/DesktopLockPasswordEntry
    //   292: dup
    //   293: astore #9
    //   295: astore #8
    //   297: aload #4
    //   299: dup
    //   300: astore #11
    //   302: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   307: dup
    //   308: astore #14
    //   310: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   313: pop
    //   314: invokestatic getEmpty : ()Ljava/lang/Object;
    //   317: if_acmpne -> 343
    //   320: new com/aibrowser/desktop/DesktopLockPasswordEntry
    //   323: dup
    //   324: invokespecial <init> : ()V
    //   327: astore #16
    //   329: aload #11
    //   331: aload #16
    //   333: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   338: aload #16
    //   340: goto -> 345
    //   343: aload #14
    //   345: checkcast com/aibrowser/desktop/DesktopLockPasswordEntry
    //   348: dup
    //   349: astore #10
    //   351: astore #9
    //   353: aload #4
    //   355: dup
    //   356: astore #12
    //   358: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   363: dup
    //   364: astore #15
    //   366: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   369: pop
    //   370: invokestatic getEmpty : ()Ljava/lang/Object;
    //   373: if_acmpne -> 399
    //   376: new com/aibrowser/desktop/DesktopLockPasswordEntry
    //   379: dup
    //   380: invokespecial <init> : ()V
    //   383: astore #17
    //   385: aload #12
    //   387: aload #17
    //   389: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   394: aload #17
    //   396: goto -> 401
    //   399: aload #15
    //   401: checkcast com/aibrowser/desktop/DesktopLockPasswordEntry
    //   404: dup
    //   405: astore #11
    //   407: astore #10
    //   409: aload #4
    //   411: dup
    //   412: astore #13
    //   414: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   419: dup
    //   420: astore #16
    //   422: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   425: pop
    //   426: invokestatic getEmpty : ()Ljava/lang/Object;
    //   429: if_acmpne -> 455
    //   432: new androidx/compose/ui/focus/FocusRequester
    //   435: dup
    //   436: invokespecial <init> : ()V
    //   439: astore #18
    //   441: aload #13
    //   443: aload #18
    //   445: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   450: aload #18
    //   452: goto -> 457
    //   455: aload #16
    //   457: checkcast androidx/compose/ui/focus/FocusRequester
    //   460: dup
    //   461: astore #12
    //   463: astore #11
    //   465: aload_1
    //   466: invokeinterface getBusy : ()Lkotlinx/coroutines/flow/StateFlow;
    //   471: aconst_null
    //   472: aload #4
    //   474: iconst_0
    //   475: iconst_1
    //   476: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   479: astore #12
    //   481: aload_1
    //   482: invokeinterface getFeedback : ()Lkotlinx/coroutines/flow/StateFlow;
    //   487: aconst_null
    //   488: aload #4
    //   490: iconst_0
    //   491: iconst_1
    //   492: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   495: astore #13
    //   497: iconst_3
    //   498: anewarray com/aibrowser/desktop/DesktopLockPasswordEntry
    //   501: dup
    //   502: astore #14
    //   504: iconst_0
    //   505: aload #8
    //   507: aastore
    //   508: aload #14
    //   510: iconst_1
    //   511: aload #9
    //   513: aastore
    //   514: aload #14
    //   516: iconst_2
    //   517: aload #10
    //   519: aastore
    //   520: aload #14
    //   522: aload #4
    //   524: iconst_0
    //   525: invokestatic ClearDesktopLockEntries : ([Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/runtime/Composer;I)V
    //   528: aload #13
    //   530: invokestatic DesktopLockManagementForm$lambda$5 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockFeedback;
    //   533: dup
    //   534: ifnull -> 546
    //   537: invokevirtual getSequence : ()J
    //   540: invokestatic valueOf : (J)Ljava/lang/Long;
    //   543: goto -> 548
    //   546: pop
    //   547: aconst_null
    //   548: aload #4
    //   550: astore #15
    //   552: aload #4
    //   554: aload #13
    //   556: invokeinterface changed : (Ljava/lang/Object;)Z
    //   561: iload #7
    //   563: sipush #7168
    //   566: iand
    //   567: sipush #2048
    //   570: if_icmpne -> 577
    //   573: iconst_1
    //   574: goto -> 578
    //   577: iconst_0
    //   578: ior
    //   579: aload #4
    //   581: aload #12
    //   583: invokeinterface changed : (Ljava/lang/Object;)Z
    //   588: ior
    //   589: istore #16
    //   591: aload #15
    //   593: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   598: astore #18
    //   600: iload #16
    //   602: ifne -> 617
    //   605: aload #18
    //   607: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   610: pop
    //   611: invokestatic getEmpty : ()Ljava/lang/Object;
    //   614: if_acmpne -> 656
    //   617: astore #16
    //   619: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopLockManagementForm$1$1
    //   622: dup
    //   623: aload_3
    //   624: aload #11
    //   626: aload #13
    //   628: aload #12
    //   630: aconst_null
    //   631: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lkotlin/coroutines/Continuation;)V
    //   634: checkcast kotlin/jvm/functions/Function2
    //   637: aload #16
    //   639: swap
    //   640: astore #14
    //   642: aload #15
    //   644: aload #14
    //   646: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   651: aload #14
    //   653: goto -> 658
    //   656: aload #18
    //   658: checkcast kotlin/jvm/functions/Function2
    //   661: dup
    //   662: astore #14
    //   664: aload #4
    //   666: iconst_0
    //   667: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   670: aload #12
    //   672: invokestatic DesktopLockManagementForm$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   675: ifne -> 768
    //   678: aload_0
    //   679: getstatic com/aibrowser/desktop/DesktopLockForm.SETUP : Lcom/aibrowser/desktop/DesktopLockForm;
    //   682: if_acmpeq -> 709
    //   685: aload #8
    //   687: invokevirtual getText : ()Landroidx/compose/foundation/text/input/TextFieldState;
    //   690: invokevirtual getText : ()Ljava/lang/CharSequence;
    //   693: invokeinterface length : ()I
    //   698: ifle -> 705
    //   701: iconst_1
    //   702: goto -> 706
    //   705: iconst_0
    //   706: ifeq -> 768
    //   709: aload_0
    //   710: getstatic com/aibrowser/desktop/DesktopLockForm.DISABLE : Lcom/aibrowser/desktop/DesktopLockForm;
    //   713: if_acmpeq -> 764
    //   716: aload #9
    //   718: invokevirtual getText : ()Landroidx/compose/foundation/text/input/TextFieldState;
    //   721: invokevirtual getText : ()Ljava/lang/CharSequence;
    //   724: invokeinterface length : ()I
    //   729: ifle -> 736
    //   732: iconst_1
    //   733: goto -> 737
    //   736: iconst_0
    //   737: ifeq -> 768
    //   740: aload #10
    //   742: invokevirtual getText : ()Landroidx/compose/foundation/text/input/TextFieldState;
    //   745: invokevirtual getText : ()Ljava/lang/CharSequence;
    //   748: invokeinterface length : ()I
    //   753: ifle -> 760
    //   756: iconst_1
    //   757: goto -> 761
    //   760: iconst_0
    //   761: ifeq -> 768
    //   764: iconst_1
    //   765: goto -> 769
    //   768: iconst_0
    //   769: istore #14
    //   771: aload #4
    //   773: astore #17
    //   775: aload #4
    //   777: iload #14
    //   779: invokeinterface changed : (Z)Z
    //   784: iload #7
    //   786: bipush #14
    //   788: iand
    //   789: iconst_4
    //   790: if_icmpne -> 797
    //   793: iconst_1
    //   794: goto -> 798
    //   797: iconst_0
    //   798: ior
    //   799: iload #7
    //   801: sipush #896
    //   804: iand
    //   805: sipush #256
    //   808: if_icmpne -> 815
    //   811: iconst_1
    //   812: goto -> 816
    //   815: iconst_0
    //   816: ior
    //   817: iload #7
    //   819: bipush #112
    //   821: iand
    //   822: bipush #32
    //   824: if_icmpeq -> 846
    //   827: iload #7
    //   829: bipush #64
    //   831: iand
    //   832: ifeq -> 850
    //   835: aload #4
    //   837: aload_1
    //   838: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   843: ifeq -> 850
    //   846: iconst_1
    //   847: goto -> 851
    //   850: iconst_0
    //   851: ior
    //   852: istore #18
    //   854: aload #17
    //   856: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   861: astore #16
    //   863: iload #18
    //   865: ifne -> 880
    //   868: aload #16
    //   870: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   873: pop
    //   874: invokestatic getEmpty : ()Ljava/lang/Object;
    //   877: if_acmpne -> 912
    //   880: iload #14
    //   882: aload_0
    //   883: iload_2
    //   884: aload_1
    //   885: aload #9
    //   887: aload #10
    //   889: aload #8
    //   891: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/DesktopLockForm;ZLcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function0;
    //   896: astore #16
    //   898: aload #17
    //   900: aload #16
    //   902: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   907: aload #16
    //   909: goto -> 914
    //   912: aload #16
    //   914: checkcast kotlin/jvm/functions/Function0
    //   917: dup
    //   918: astore #16
    //   920: astore #15
    //   922: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   925: checkcast androidx/compose/ui/Modifier
    //   928: aload #4
    //   930: dup
    //   931: astore #17
    //   933: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   938: dup
    //   939: astore #16
    //   941: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   944: pop
    //   945: invokestatic getEmpty : ()Ljava/lang/Object;
    //   948: if_acmpne -> 990
    //   951: astore #16
    //   953: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopLockManagementForm$2$1
    //   956: dup
    //   957: aload #8
    //   959: aload #9
    //   961: aload #10
    //   963: aload #11
    //   965: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/focus/FocusRequester;)V
    //   968: checkcast kotlin/jvm/functions/Function1
    //   971: aload #16
    //   973: swap
    //   974: astore #16
    //   976: aload #17
    //   978: aload #16
    //   980: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   985: aload #16
    //   987: goto -> 992
    //   990: aload #16
    //   992: checkcast kotlin/jvm/functions/Function1
    //   995: dup
    //   996: astore #16
    //   998: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   1001: astore #16
    //   1003: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   1006: pop
    //   1007: ldc 8.0
    //   1009: invokestatic constructor-impl : (F)F
    //   1012: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   1015: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   1018: astore #17
    //   1020: aload #4
    //   1022: astore #19
    //   1024: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   1027: pop
    //   1028: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   1031: astore #18
    //   1033: aload #17
    //   1035: aload #18
    //   1037: aload #19
    //   1039: bipush #6
    //   1041: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   1044: astore #17
    //   1046: aload #16
    //   1048: astore #16
    //   1050: aload #17
    //   1052: astore #17
    //   1054: aload #19
    //   1056: dup
    //   1057: astore #18
    //   1059: iconst_0
    //   1060: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   1063: invokestatic hashCode : (J)I
    //   1066: istore #19
    //   1068: aload #18
    //   1070: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   1075: astore #20
    //   1077: aload #18
    //   1079: aload #16
    //   1081: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   1084: astore #16
    //   1086: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1089: pop
    //   1090: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1093: astore #21
    //   1095: aload #18
    //   1097: dup
    //   1098: astore #18
    //   1100: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1105: instanceof androidx/compose/runtime/Applier
    //   1108: ifne -> 1114
    //   1111: invokestatic invalidApplier : ()V
    //   1114: aload #18
    //   1116: invokeinterface startReusableNode : ()V
    //   1121: aload #18
    //   1123: invokeinterface getInserting : ()Z
    //   1128: ifeq -> 1143
    //   1131: aload #18
    //   1133: aload #21
    //   1135: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1140: goto -> 1150
    //   1143: aload #18
    //   1145: invokeinterface useNode : ()V
    //   1150: aload #18
    //   1152: dup
    //   1153: astore #21
    //   1155: dup
    //   1156: astore #21
    //   1158: aload #17
    //   1160: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1163: pop
    //   1164: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1167: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1170: aload #21
    //   1172: aload #20
    //   1174: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1177: pop
    //   1178: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1181: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1184: aload #21
    //   1186: iload #19
    //   1188: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1191: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1194: pop
    //   1195: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1198: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1201: aload #21
    //   1203: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1206: pop
    //   1207: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1210: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1213: aload #21
    //   1215: aload #16
    //   1217: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1220: pop
    //   1221: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1224: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1227: aload #18
    //   1229: astore #16
    //   1231: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   1234: aload #16
    //   1236: astore #16
    //   1238: checkcast androidx/compose/foundation/layout/ColumnScope
    //   1241: pop
    //   1242: aload_0
    //   1243: getstatic com/aibrowser/desktop/DesktopAppLockScreenKt$WhenMappings.$EnumSwitchMapping$1 : [I
    //   1246: swap
    //   1247: invokevirtual ordinal : ()I
    //   1250: iaload
    //   1251: tableswitch default -> 1291, 1 -> 1276, 2 -> 1281, 3 -> 1286
    //   1276: ldc 'Set master password'
    //   1278: goto -> 1299
    //   1281: ldc 'Change master password'
    //   1283: goto -> 1299
    //   1286: ldc 'Disable browser lock'
    //   1288: goto -> 1299
    //   1291: new kotlin/NoWhenBranchMatchedException
    //   1294: dup
    //   1295: invokespecial <init> : ()V
    //   1298: athrow
    //   1299: aconst_null
    //   1300: lconst_0
    //   1301: aconst_null
    //   1302: lconst_0
    //   1303: aconst_null
    //   1304: aconst_null
    //   1305: aconst_null
    //   1306: lconst_0
    //   1307: aconst_null
    //   1308: aconst_null
    //   1309: lconst_0
    //   1310: iconst_0
    //   1311: iconst_0
    //   1312: iconst_0
    //   1313: iconst_0
    //   1314: aconst_null
    //   1315: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   1318: pop
    //   1319: aload #16
    //   1321: bipush #6
    //   1323: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   1326: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   1329: aload #16
    //   1331: iconst_0
    //   1332: iconst_0
    //   1333: ldc 131070
    //   1335: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1338: aload_0
    //   1339: getstatic com/aibrowser/desktop/DesktopLockForm.SETUP : Lcom/aibrowser/desktop/DesktopLockForm;
    //   1342: if_acmpeq -> 1394
    //   1345: aload #16
    //   1347: ldc -888533730
    //   1349: invokeinterface startReplaceGroup : (I)V
    //   1354: aload #8
    //   1356: ldc 'Current master password'
    //   1358: aload #12
    //   1360: invokestatic DesktopLockManagementForm$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1363: ifne -> 1370
    //   1366: iconst_1
    //   1367: goto -> 1371
    //   1370: iconst_0
    //   1371: aload #11
    //   1373: aload #15
    //   1375: aload #16
    //   1377: sipush #3126
    //   1380: iconst_0
    //   1381: invokestatic DesktopLockPasswordField : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   1384: aload #16
    //   1386: invokeinterface endReplaceGroup : ()V
    //   1391: goto -> 1410
    //   1394: aload #16
    //   1396: ldc -888431864
    //   1398: invokeinterface startReplaceGroup : (I)V
    //   1403: aload #16
    //   1405: invokeinterface endReplaceGroup : ()V
    //   1410: aload_0
    //   1411: getstatic com/aibrowser/desktop/DesktopLockForm.DISABLE : Lcom/aibrowser/desktop/DesktopLockForm;
    //   1414: if_acmpeq -> 1638
    //   1417: aload #16
    //   1419: ldc -888363106
    //   1421: invokeinterface startReplaceGroup : (I)V
    //   1426: ldc 'Use 12–128 Unicode code points. Spaces remain significant; confirmation must match exactly. Forgotten passwords cannot be recovered. Reset permanently deletes local browser data.'
    //   1428: aconst_null
    //   1429: lconst_0
    //   1430: aconst_null
    //   1431: lconst_0
    //   1432: aconst_null
    //   1433: aconst_null
    //   1434: aconst_null
    //   1435: lconst_0
    //   1436: aconst_null
    //   1437: aconst_null
    //   1438: lconst_0
    //   1439: iconst_0
    //   1440: iconst_0
    //   1441: iconst_0
    //   1442: iconst_0
    //   1443: aconst_null
    //   1444: aconst_null
    //   1445: aload #16
    //   1447: iconst_0
    //   1448: iconst_0
    //   1449: ldc 262142
    //   1451: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1454: aload #9
    //   1456: ldc 'New master password'
    //   1458: aload #12
    //   1460: invokestatic DesktopLockManagementForm$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1463: ifne -> 1470
    //   1466: iconst_1
    //   1467: goto -> 1471
    //   1470: iconst_0
    //   1471: aload_0
    //   1472: getstatic com/aibrowser/desktop/DesktopLockForm.SETUP : Lcom/aibrowser/desktop/DesktopLockForm;
    //   1475: if_acmpne -> 1499
    //   1478: aload #16
    //   1480: ldc -887918597
    //   1482: invokeinterface startReplaceGroup : (I)V
    //   1487: aload #16
    //   1489: invokeinterface endReplaceGroup : ()V
    //   1494: aload #11
    //   1496: goto -> 1589
    //   1499: aload #16
    //   1501: ldc -887867261
    //   1503: invokeinterface startReplaceGroup : (I)V
    //   1508: aload #16
    //   1510: dup
    //   1511: astore #8
    //   1513: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1518: dup
    //   1519: astore #9
    //   1521: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1524: pop
    //   1525: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1528: if_acmpne -> 1570
    //   1531: istore #9
    //   1533: astore #11
    //   1535: astore #17
    //   1537: new androidx/compose/ui/focus/FocusRequester
    //   1540: dup
    //   1541: invokespecial <init> : ()V
    //   1544: astore #19
    //   1546: aload #17
    //   1548: aload #11
    //   1550: iload #9
    //   1552: aload #19
    //   1554: astore #9
    //   1556: aload #8
    //   1558: aload #9
    //   1560: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1565: aload #9
    //   1567: goto -> 1572
    //   1570: aload #9
    //   1572: checkcast androidx/compose/ui/focus/FocusRequester
    //   1575: dup
    //   1576: astore #8
    //   1578: astore #8
    //   1580: aload #16
    //   1582: invokeinterface endReplaceGroup : ()V
    //   1587: aload #8
    //   1589: aload #15
    //   1591: aload #16
    //   1593: bipush #54
    //   1595: iconst_0
    //   1596: invokestatic DesktopLockPasswordField : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   1599: aload #10
    //   1601: ldc 'Confirm new master password'
    //   1603: aload #12
    //   1605: invokestatic DesktopLockManagementForm$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1608: ifne -> 1615
    //   1611: iconst_1
    //   1612: goto -> 1616
    //   1615: iconst_0
    //   1616: aconst_null
    //   1617: aload #15
    //   1619: aload #16
    //   1621: bipush #54
    //   1623: bipush #8
    //   1625: invokestatic DesktopLockPasswordField : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   1628: aload #16
    //   1630: invokeinterface endReplaceGroup : ()V
    //   1635: goto -> 1682
    //   1638: aload #16
    //   1640: ldc -887633893
    //   1642: invokeinterface startReplaceGroup : (I)V
    //   1647: ldc 'Enter your current master password for this operation. An unlocked session or Windows Hello cannot disable protection.'
    //   1649: aconst_null
    //   1650: lconst_0
    //   1651: aconst_null
    //   1652: lconst_0
    //   1653: aconst_null
    //   1654: aconst_null
    //   1655: aconst_null
    //   1656: lconst_0
    //   1657: aconst_null
    //   1658: aconst_null
    //   1659: lconst_0
    //   1660: iconst_0
    //   1661: iconst_0
    //   1662: iconst_0
    //   1663: iconst_0
    //   1664: aconst_null
    //   1665: aconst_null
    //   1666: aload #16
    //   1668: iconst_0
    //   1669: iconst_0
    //   1670: ldc 262142
    //   1672: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1675: aload #16
    //   1677: invokeinterface endReplaceGroup : ()V
    //   1682: aload #13
    //   1684: invokestatic DesktopLockManagementForm$lambda$5 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockFeedback;
    //   1687: dup
    //   1688: astore #8
    //   1690: ifnonnull -> 1712
    //   1693: aload #16
    //   1695: ldc -887410787
    //   1697: invokeinterface startReplaceGroup : (I)V
    //   1702: aload #16
    //   1704: invokeinterface endReplaceGroup : ()V
    //   1709: goto -> 1849
    //   1712: aload #16
    //   1714: ldc -887410786
    //   1716: invokeinterface startReplaceGroup : (I)V
    //   1721: aload #8
    //   1723: dup
    //   1724: astore #8
    //   1726: invokevirtual getResult : ()Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   1729: invokestatic desktopLockResultMessage : (Lcom/aibrowser/desktop/security/DesktopAppLockResult;)Ljava/lang/String;
    //   1732: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1735: checkcast androidx/compose/ui/Modifier
    //   1738: iconst_0
    //   1739: aload #16
    //   1741: dup
    //   1742: astore #8
    //   1744: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1749: dup
    //   1750: astore #9
    //   1752: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1755: pop
    //   1756: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1759: if_acmpne -> 1797
    //   1762: pop
    //   1763: astore #9
    //   1765: astore #10
    //   1767: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   1772: astore #11
    //   1774: aload #10
    //   1776: aload #9
    //   1778: iconst_0
    //   1779: aload #11
    //   1781: astore #9
    //   1783: aload #8
    //   1785: aload #9
    //   1787: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1792: aload #9
    //   1794: goto -> 1799
    //   1797: aload #9
    //   1799: checkcast kotlin/jvm/functions/Function1
    //   1802: dup
    //   1803: astore #8
    //   1805: iconst_1
    //   1806: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   1809: lconst_0
    //   1810: aconst_null
    //   1811: lconst_0
    //   1812: aconst_null
    //   1813: aconst_null
    //   1814: aconst_null
    //   1815: lconst_0
    //   1816: aconst_null
    //   1817: aconst_null
    //   1818: lconst_0
    //   1819: iconst_0
    //   1820: iconst_0
    //   1821: iconst_0
    //   1822: iconst_0
    //   1823: aconst_null
    //   1824: aconst_null
    //   1825: aload #16
    //   1827: iconst_0
    //   1828: iconst_0
    //   1829: ldc 262140
    //   1831: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   1834: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1837: pop
    //   1838: aload #16
    //   1840: invokeinterface endReplaceGroup : ()V
    //   1845: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1848: pop
    //   1849: aload #15
    //   1851: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1854: checkcast androidx/compose/ui/Modifier
    //   1857: fconst_0
    //   1858: iconst_1
    //   1859: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1862: ldc 44.0
    //   1864: invokestatic constructor-impl : (F)F
    //   1867: fconst_0
    //   1868: iconst_2
    //   1869: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   1872: iload #14
    //   1874: aconst_null
    //   1875: aconst_null
    //   1876: aconst_null
    //   1877: aconst_null
    //   1878: aconst_null
    //   1879: aconst_null
    //   1880: ldc -1638197910
    //   1882: iconst_1
    //   1883: iload_2
    //   1884: aload_0
    //   1885: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/DesktopLockForm;)Lkotlin/jvm/functions/Function3;
    //   1890: aload #16
    //   1892: bipush #54
    //   1894: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1897: checkcast kotlin/jvm/functions/Function3
    //   1900: aload #16
    //   1902: ldc 805306416
    //   1904: sipush #504
    //   1907: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1910: iload_2
    //   1911: ifne -> 1990
    //   1914: aload #16
    //   1916: ldc -1691171063
    //   1918: invokeinterface startReplaceGroup : (I)V
    //   1923: aload_3
    //   1924: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1927: checkcast androidx/compose/ui/Modifier
    //   1930: fconst_0
    //   1931: iconst_1
    //   1932: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1935: aload #12
    //   1937: invokestatic DesktopLockManagementForm$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1940: ifne -> 1947
    //   1943: iconst_1
    //   1944: goto -> 1948
    //   1947: iconst_0
    //   1948: aconst_null
    //   1949: aconst_null
    //   1950: aconst_null
    //   1951: aconst_null
    //   1952: aconst_null
    //   1953: aconst_null
    //   1954: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   1957: pop
    //   1958: invokestatic getLambda$589071946$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1961: aload #16
    //   1963: ldc 805306416
    //   1965: bipush #14
    //   1967: iload #7
    //   1969: bipush #9
    //   1971: ishr
    //   1972: iand
    //   1973: ior
    //   1974: sipush #504
    //   1977: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1980: aload #16
    //   1982: invokeinterface endReplaceGroup : ()V
    //   1987: goto -> 2006
    //   1990: aload #16
    //   1992: ldc -886619480
    //   1994: invokeinterface startReplaceGroup : (I)V
    //   1999: aload #16
    //   2001: invokeinterface endReplaceGroup : ()V
    //   2006: aload #18
    //   2008: invokeinterface endNode : ()V
    //   2013: goto -> 2023
    //   2016: aload #4
    //   2018: invokeinterface skipToGroupEnd : ()V
    //   2023: aload #4
    //   2025: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   2030: dup
    //   2031: ifnull -> 2053
    //   2034: aload_0
    //   2035: aload_1
    //   2036: iload_2
    //   2037: aload_3
    //   2038: iload #5
    //   2040: iload #6
    //   2042: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopLockForm;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;ZLkotlin/jvm/functions/Function0;II)Lkotlin/jvm/functions/Function2;
    //   2047: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   2052: return
    //   2053: pop
    //   2054: return
  }
  
  private static final DesktopAppLockState DesktopAppLockScreen$lambda$0(State<? extends DesktopAppLockState> paramState) {
    return (DesktopAppLockState)(paramState = paramState).getValue();
  }
  
  private static final DesktopLockFeedback DesktopAppLockScreen$lambda$3(State<DesktopLockFeedback> paramState) {
    return (DesktopLockFeedback)(paramState = paramState).getValue();
  }
  
  private static final boolean DesktopAppLockScreen$lambda$4(State<Boolean> paramState) {
    return ((Boolean)(paramState = paramState).getValue()).booleanValue();
  }
  
  private static final boolean DesktopLockManagementForm$lambda$4(State<Boolean> paramState) {
    return ((Boolean)(paramState = paramState).getValue()).booleanValue();
  }
  
  private static final DesktopLockFeedback DesktopLockManagementForm$lambda$5(State<DesktopLockFeedback> paramState) {
    return (DesktopLockFeedback)(paramState = paramState).getValue();
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$0$0$0(MutableState paramMutableState, FocusState paramFocusState) {
    Intrinsics.checkNotNullParameter(paramFocusState, "it");
    boolean bool1 = paramFocusState.isFocused();
    paramMutableState = paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(bool1);
    paramMutableState.setValue(bool);
    return Unit.INSTANCE;
  }
  
  private static final boolean DesktopLockPasswordField$lambda$4$0$2$0$0(boolean paramBoolean, FocusRequester paramFocusRequester) {
    if (paramBoolean)
      FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(paramFocusRequester, 0, 1); 
    return paramBoolean;
  }
  
  private static final boolean DesktopLockPasswordField$lambda$4$0$2$0$1(boolean paramBoolean, DesktopLockPasswordEntry paramDesktopLockPasswordEntry, AnnotatedString paramAnnotatedString) {
    Intrinsics.checkNotNullParameter(paramAnnotatedString, "value");
    if (paramBoolean) {
      TextFieldState textFieldState;
      TextFieldBuffer textFieldBuffer = (textFieldState = paramDesktopLockPasswordEntry.getText()).startEdit();
      try {
        TextFieldBuffer textFieldBuffer1;
        (textFieldBuffer1 = textFieldBuffer).replace(0, textFieldBuffer1.getLength(), paramAnnotatedString.getText());
        textFieldState.commitEdit(textFieldBuffer);
      } finally {
        textFieldState.finishEditing();
      } 
    } 
    return paramBoolean;
  }
  
  private static final boolean DesktopLockPasswordField$lambda$4$0$2$0$2(boolean paramBoolean, ClipboardManager paramClipboardManager, DesktopLockPasswordEntry paramDesktopLockPasswordEntry) {
    if (paramBoolean)
      if (paramClipboardManager.getText() != null) {
        AnnotatedString annotatedString = paramClipboardManager.getText();
        TextFieldState textFieldState;
        TextFieldBuffer textFieldBuffer = (textFieldState = paramDesktopLockPasswordEntry.getText()).startEdit();
        try {
          TextFieldBuffer textFieldBuffer1;
          (textFieldBuffer1 = textFieldBuffer).replace(TextRange.getMin-impl(textFieldBuffer1.getSelection-d9O1mEE()), TextRange.getMax-impl(textFieldBuffer1.getSelection-d9O1mEE()), annotatedString.getText());
          textFieldState.commitEdit(textFieldBuffer);
        } finally {
          textFieldState.finishEditing();
        } 
      } else {
        paramClipboardManager.getText();
      }  
    return paramBoolean;
  }
  
  private static final boolean DesktopLockPasswordField$lambda$4$0$2$0$3(boolean paramBoolean, Function0 paramFunction0) {
    if (paramBoolean)
      paramFunction0.invoke(); 
    return paramBoolean;
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$0$2$0(String paramString, boolean paramBoolean, MutableState paramMutableState, FocusRequester paramFocusRequester, DesktopLockPasswordEntry paramDesktopLockPasswordEntry, ClipboardManager paramClipboardManager, Function0 paramFunction0, SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    // Byte code:
    //   0: aload #7
    //   2: ldc '$this$clearAndSetSemantics'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: aload #7
    //   9: aload_0
    //   10: invokestatic setContentDescription : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V
    //   13: aload #7
    //   15: invokestatic password : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V
    //   18: aload #7
    //   20: aload_2
    //   21: dup
    //   22: astore_0
    //   23: checkcast androidx/compose/runtime/State
    //   26: dup
    //   27: astore_0
    //   28: invokeinterface getValue : ()Ljava/lang/Object;
    //   33: checkcast java/lang/Boolean
    //   36: invokevirtual booleanValue : ()Z
    //   39: invokestatic setFocused : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Z)V
    //   42: aload #7
    //   44: new androidx/compose/ui/text/AnnotatedString
    //   47: dup
    //   48: ldc ''
    //   50: aconst_null
    //   51: iconst_2
    //   52: invokespecial <init> : (Ljava/lang/String;Ljava/util/List;I)V
    //   55: invokestatic setEditableText : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/text/AnnotatedString;)V
    //   58: aload #7
    //   60: new androidx/compose/ui/text/AnnotatedString
    //   63: dup
    //   64: ldc ''
    //   66: aconst_null
    //   67: iconst_2
    //   68: invokespecial <init> : (Ljava/lang/String;Ljava/util/List;I)V
    //   71: invokestatic setInputText : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Landroidx/compose/ui/text/AnnotatedString;)V
    //   74: iload_1
    //   75: ifne -> 83
    //   78: aload #7
    //   80: invokestatic disabled : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V
    //   83: aload #7
    //   85: aconst_null
    //   86: iload_1
    //   87: aload_3
    //   88: <illegal opcode> invoke : (ZLandroidx/compose/ui/focus/FocusRequester;)Lkotlin/jvm/functions/Function0;
    //   93: iconst_1
    //   94: invokestatic onClick$default$299c4719 : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function0;I)V
    //   97: aload #7
    //   99: aconst_null
    //   100: iload_1
    //   101: aload #4
    //   103: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function1;
    //   108: iconst_1
    //   109: invokestatic setText$default$73cde05a : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V
    //   112: aload #7
    //   114: aconst_null
    //   115: iload_1
    //   116: aload #5
    //   118: aload #4
    //   120: <illegal opcode> invoke : (ZLandroidx/compose/ui/platform/ClipboardManager;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;)Lkotlin/jvm/functions/Function0;
    //   125: iconst_1
    //   126: invokestatic pasteText$default$299c4719 : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;Lkotlin/jvm/functions/Function0;I)V
    //   129: aload #7
    //   131: getstatic androidx/compose/ui/text/input/ImeAction.Companion : Landroidx/compose/ui/text/input/ImeAction$Companion;
    //   134: pop
    //   135: invokestatic access$getDone$cp : ()I
    //   138: aconst_null
    //   139: iload_1
    //   140: aload #6
    //   142: <illegal opcode> invoke : (ZLkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;
    //   147: iconst_2
    //   148: invokestatic onImeAction-9UiTYpY$default$3a86abc0 : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;ILjava/lang/String;Lkotlin/jvm/functions/Function0;I)V
    //   151: aload #7
    //   153: getstatic androidx/compose/ui/text/input/ImeAction.Companion : Landroidx/compose/ui/text/input/ImeAction$Companion;
    //   156: pop
    //   157: invokestatic access$getDone$cp : ()I
    //   160: invokestatic setImeAction-4L7nppU : (Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;I)V
    //   163: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   166: areturn
  }
  
  private static final void DesktopLockPasswordField$lambda$4$0$3$0(boolean paramBoolean, Function0 paramFunction01, Function0 paramFunction02) {
    Intrinsics.checkNotNullParameter(paramFunction02, "it");
    if (paramBoolean)
      paramFunction01.invoke(); 
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$0(DesktopLockPasswordEntry paramDesktopLockPasswordEntry, FocusRequester paramFocusRequester, boolean paramBoolean, Function0<Unit> paramFunction0, String paramString, ClipboardManager paramClipboardManager, MutableState paramMutableState, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #7
    //   2: iload #8
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #8
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 624
    //   27: aload_0
    //   28: invokevirtual getText : ()Landroidx/compose/foundation/text/input/TextFieldState;
    //   31: astore #8
    //   33: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   36: checkcast androidx/compose/ui/Modifier
    //   39: fconst_0
    //   40: iconst_1
    //   41: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   44: ldc 52.0
    //   46: invokestatic constructor-impl : (F)F
    //   49: fconst_0
    //   50: iconst_2
    //   51: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   54: aload_1
    //   55: invokestatic focusRequester : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/focus/FocusRequester;)Landroidx/compose/ui/Modifier;
    //   58: aload #7
    //   60: dup
    //   61: astore #10
    //   63: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   68: dup
    //   69: astore #12
    //   71: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   74: pop
    //   75: invokestatic getEmpty : ()Ljava/lang/Object;
    //   78: if_acmpne -> 109
    //   81: astore #9
    //   83: aload #6
    //   85: <illegal opcode> invoke : (Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   90: aload #9
    //   92: swap
    //   93: astore #11
    //   95: aload #10
    //   97: aload #11
    //   99: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   104: aload #11
    //   106: goto -> 111
    //   109: aload #12
    //   111: checkcast kotlin/jvm/functions/Function1
    //   114: dup
    //   115: astore #9
    //   117: invokestatic onFocusChanged : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   120: aload #7
    //   122: astore #10
    //   124: aload #7
    //   126: iload_2
    //   127: invokeinterface changed : (Z)Z
    //   132: aload #7
    //   134: aload_3
    //   135: invokeinterface changed : (Ljava/lang/Object;)Z
    //   140: ior
    //   141: istore #11
    //   143: aload #10
    //   145: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   150: astore #12
    //   152: iload #11
    //   154: ifne -> 169
    //   157: aload #12
    //   159: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   162: pop
    //   163: invokestatic getEmpty : ()Ljava/lang/Object;
    //   166: if_acmpne -> 202
    //   169: astore #9
    //   171: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopLockPasswordField$2$1$2$1
    //   174: dup
    //   175: iload_2
    //   176: aload_3
    //   177: invokespecial <init> : (ZLkotlin/jvm/functions/Function0;)V
    //   180: checkcast kotlin/jvm/functions/Function1
    //   183: aload #9
    //   185: swap
    //   186: astore #11
    //   188: aload #10
    //   190: aload #11
    //   192: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   197: aload #11
    //   199: goto -> 204
    //   202: aload #12
    //   204: checkcast kotlin/jvm/functions/Function1
    //   207: dup
    //   208: astore #9
    //   210: invokestatic onPreviewKeyEvent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   213: fconst_1
    //   214: invokestatic constructor-impl : (F)F
    //   217: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   220: pop
    //   221: aload #7
    //   223: bipush #6
    //   225: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   228: invokevirtual getOutline-0d7_KjU : ()J
    //   231: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   234: pop
    //   235: aload #7
    //   237: bipush #6
    //   239: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   242: invokevirtual getSmall : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   245: checkcast androidx/compose/ui/graphics/Shape
    //   248: invokestatic border-xT4_qwU : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;
    //   251: ldc 12.0
    //   253: invokestatic constructor-impl : (F)F
    //   256: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   259: aload_1
    //   260: astore #9
    //   262: aload #7
    //   264: astore #11
    //   266: aload #7
    //   268: aload #4
    //   270: invokeinterface changed : (Ljava/lang/Object;)Z
    //   275: aload #7
    //   277: iload_2
    //   278: invokeinterface changed : (Z)Z
    //   283: ior
    //   284: aload #7
    //   286: aload #9
    //   288: invokeinterface changed : (Ljava/lang/Object;)Z
    //   293: ior
    //   294: aload #7
    //   296: aload_0
    //   297: invokeinterface changed : (Ljava/lang/Object;)Z
    //   302: ior
    //   303: aload #7
    //   305: aload #5
    //   307: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   312: ior
    //   313: aload #7
    //   315: aload_3
    //   316: invokeinterface changed : (Ljava/lang/Object;)Z
    //   321: ior
    //   322: istore #12
    //   324: aload #11
    //   326: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   331: astore #13
    //   333: iload #12
    //   335: ifne -> 350
    //   338: aload #13
    //   340: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   343: pop
    //   344: invokestatic getEmpty : ()Ljava/lang/Object;
    //   347: if_acmpne -> 383
    //   350: astore #9
    //   352: aload #4
    //   354: iload_2
    //   355: aload #6
    //   357: aload_1
    //   358: aload_0
    //   359: aload #5
    //   361: aload_3
    //   362: <illegal opcode> invoke : (Ljava/lang/String;ZLandroidx/compose/runtime/MutableState;Landroidx/compose/ui/focus/FocusRequester;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/platform/ClipboardManager;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;
    //   367: aload #9
    //   369: swap
    //   370: astore_1
    //   371: aload #11
    //   373: aload_1
    //   374: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   379: aload_1
    //   380: goto -> 385
    //   383: aload #13
    //   385: checkcast kotlin/jvm/functions/Function1
    //   388: dup
    //   389: astore #10
    //   391: invokestatic clearAndSetSemantics : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   394: astore_1
    //   395: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   398: pop
    //   399: aload #7
    //   401: bipush #6
    //   403: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   406: invokevirtual getBodyLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   409: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   412: pop
    //   413: aload #7
    //   415: bipush #6
    //   417: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   420: invokevirtual getOnSurface-0d7_KjU : ()J
    //   423: lconst_0
    //   424: aconst_null
    //   425: aconst_null
    //   426: aconst_null
    //   427: aconst_null
    //   428: aconst_null
    //   429: lconst_0
    //   430: aconst_null
    //   431: aconst_null
    //   432: aconst_null
    //   433: lconst_0
    //   434: aconst_null
    //   435: aconst_null
    //   436: aconst_null
    //   437: iconst_0
    //   438: iconst_0
    //   439: lconst_0
    //   440: aconst_null
    //   441: aconst_null
    //   442: aconst_null
    //   443: iconst_0
    //   444: iconst_0
    //   445: aconst_null
    //   446: ldc 16777214
    //   448: invokestatic copy-p1EtxEg$default$7db5f84e : (Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;I)Landroidx/compose/ui/text/TextStyle;
    //   451: astore #9
    //   453: new androidx/compose/foundation/text/KeyboardOptions
    //   456: dup
    //   457: iconst_0
    //   458: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   461: getstatic androidx/compose/ui/text/input/KeyboardType.Companion : Landroidx/compose/ui/text/input/KeyboardType$Companion;
    //   464: pop
    //   465: invokestatic access$getPassword$cp : ()I
    //   468: getstatic androidx/compose/ui/text/input/ImeAction.Companion : Landroidx/compose/ui/text/input/ImeAction$Companion;
    //   471: pop
    //   472: invokestatic access$getDone$cp : ()I
    //   475: aconst_null
    //   476: aconst_null
    //   477: aconst_null
    //   478: bipush #113
    //   480: invokespecial <init> : (ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;I)V
    //   483: astore #10
    //   485: aload #7
    //   487: astore #12
    //   489: aload #7
    //   491: iload_2
    //   492: invokeinterface changed : (Z)Z
    //   497: aload #7
    //   499: aload_3
    //   500: invokeinterface changed : (Ljava/lang/Object;)Z
    //   505: ior
    //   506: istore #13
    //   508: aload #12
    //   510: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   515: astore #11
    //   517: iload #13
    //   519: ifne -> 534
    //   522: aload #11
    //   524: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   527: pop
    //   528: invokestatic getEmpty : ()Ljava/lang/Object;
    //   531: if_acmpne -> 554
    //   534: iload_2
    //   535: aload_3
    //   536: <illegal opcode> onKeyboardAction : (ZLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/text/input/KeyboardActionHandler;
    //   541: astore_3
    //   542: aload #12
    //   544: aload_3
    //   545: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   550: aload_3
    //   551: goto -> 556
    //   554: aload #11
    //   556: checkcast androidx/compose/foundation/text/input/KeyboardActionHandler
    //   559: dup
    //   560: astore #12
    //   562: astore #11
    //   564: aload_0
    //   565: invokevirtual getRevealed : ()Z
    //   568: ifeq -> 581
    //   571: getstatic androidx/compose/foundation/text/input/TextObfuscationMode.Companion : Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;
    //   574: pop
    //   575: invokestatic access$getVisible$cp : ()I
    //   578: goto -> 588
    //   581: getstatic androidx/compose/foundation/text/input/TextObfuscationMode.Companion : Landroidx/compose/foundation/text/input/TextObfuscationMode$Companion;
    //   584: pop
    //   585: invokestatic access$getHidden$cp : ()I
    //   588: istore #12
    //   590: aload #8
    //   592: aload_1
    //   593: iload_2
    //   594: iconst_0
    //   595: aconst_null
    //   596: aload #9
    //   598: aload #10
    //   600: aload #11
    //   602: aconst_null
    //   603: aconst_null
    //   604: aconst_null
    //   605: aconst_null
    //   606: iload #12
    //   608: iconst_0
    //   609: aconst_null
    //   610: aload #7
    //   612: ldc 1572864
    //   614: iconst_0
    //   615: sipush #28440
    //   618: invokestatic BasicSecureTextField-ltb6GB4 : (Landroidx/compose/foundation/text/input/TextFieldState;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/text/input/InputTransformation;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/foundation/text/input/TextFieldDecorator;ICLandroidx/compose/foundation/ScrollState;Landroidx/compose/runtime/Composer;III)V
    //   621: goto -> 631
    //   624: aload #7
    //   626: invokeinterface skipToGroupEnd : ()V
    //   631: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   634: areturn
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$1$0(DesktopLockPasswordEntry paramDesktopLockPasswordEntry, String paramString, SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setContentDescription(paramSemanticsPropertyReceiver, paramDesktopLockPasswordEntry.getRevealed() ? ("Hide " + paramString) : ("Show " + paramString));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$2$0(DesktopLockPasswordEntry paramDesktopLockPasswordEntry) {
    paramDesktopLockPasswordEntry.setRevealed(!paramDesktopLockPasswordEntry.getRevealed());
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPasswordField$lambda$4$3(DesktopLockPasswordEntry paramDesktopLockPasswordEntry, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramDesktopLockPasswordEntry.getRevealed() ? "Hide password" : "Show password", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockPasswordField$lambda$5(DesktopLockPasswordEntry paramDesktopLockPasswordEntry, String paramString, boolean paramBoolean, FocusRequester paramFocusRequester, Function0<Unit> paramFunction0, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    DesktopLockPasswordField(paramDesktopLockPasswordEntry, paramString, paramBoolean, paramFocusRequester, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final DisposableEffectResult ClearDesktopLockEntries$lambda$0$0(boolean paramBoolean, DesktopLockPasswordEntry[] paramArrayOfDesktopLockPasswordEntry, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    if (!paramBoolean) {
      DesktopLockPasswordEntry[] arrayOfDesktopLockPasswordEntry = paramArrayOfDesktopLockPasswordEntry;
      byte b = 0;
      int i = arrayOfDesktopLockPasswordEntry.length;
      while (b < i) {
        DesktopLockPasswordEntry desktopLockPasswordEntry;
        (desktopLockPasswordEntry = desktopLockPasswordEntry = arrayOfDesktopLockPasswordEntry[b]).clear();
        b++;
      } 
    } 
    return new DesktopAppLockScreenKt$ClearDesktopLockEntries$lambda$0$0$$inlined$onDispose$1(paramArrayOfDesktopLockPasswordEntry);
  }
  
  private static final Unit ClearDesktopLockEntries$lambda$1(DesktopLockPasswordEntry[] paramArrayOfDesktopLockPasswordEntry, int paramInt1, Composer paramComposer, int paramInt2) {
    ClearDesktopLockEntries(paramArrayOfDesktopLockPasswordEntry, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0$0$0$0(SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setLiveRegion-hR3wRGc(paramSemanticsPropertyReceiver, LiveRegionMode.access$getPolite$cp());
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0$0$2$0$0(SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setLiveRegion-hR3wRGc(paramSemanticsPropertyReceiver, LiveRegionMode.access$getPolite$cp());
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0$0$3$0(DesktopAppLockPresentation paramDesktopAppLockPresentation, DesktopLockPasswordEntry paramDesktopLockPasswordEntry, CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, State<Boolean> paramState) {
    if (paramDesktopAppLockPresentation.getCanSubmit() && !DesktopAppLockScreen$lambda$4(paramState) && ((paramDesktopLockPasswordEntry.getText().getText().length() > 0)))
      paramCoordinatorDesktopAppLockActions.unlock(paramDesktopLockPasswordEntry.take()); 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0$0$6$0() {
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0$0$7(State<? extends DesktopAppLockState> paramState, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(Intrinsics.areEqual(DesktopAppLockScreen$lambda$0(paramState), DesktopAppLockState.Corrupt.INSTANCE) ? "Reset browser" : "Forgot password / Reset browser", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10$0$0(DesktopAppLockPresentation paramDesktopAppLockPresentation, DesktopResetUiStatus paramDesktopResetUiStatus, Function0<Unit> paramFunction01, Function1<? super DesktopResetPermit, Unit> paramFunction1, Function0<Unit> paramFunction02, State paramState1, CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, DesktopLockPasswordEntry paramDesktopLockPasswordEntry, FocusRequester paramFocusRequester, Function0 paramFunction03, State<? extends DesktopAppLockState> paramState2, State<DesktopLockFeedback> paramState3, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #12
    //   2: iload #13
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #13
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 1669
    //   27: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   30: checkcast androidx/compose/ui/Modifier
    //   33: ldc 24.0
    //   35: invokestatic constructor-impl : (F)F
    //   38: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   41: astore #13
    //   43: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   46: pop
    //   47: ldc 12.0
    //   49: invokestatic constructor-impl : (F)F
    //   52: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   55: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   58: astore #14
    //   60: aload #12
    //   62: astore #15
    //   64: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   67: pop
    //   68: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   71: astore #12
    //   73: aload #14
    //   75: aload #12
    //   77: aload #15
    //   79: bipush #6
    //   81: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   84: astore #12
    //   86: aload #13
    //   88: astore #13
    //   90: aload #12
    //   92: astore #12
    //   94: aload #15
    //   96: dup
    //   97: astore #14
    //   99: iconst_0
    //   100: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   103: invokestatic hashCode : (J)I
    //   106: istore #15
    //   108: aload #14
    //   110: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   115: astore #16
    //   117: aload #14
    //   119: aload #13
    //   121: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   124: astore #13
    //   126: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   129: pop
    //   130: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   133: astore #17
    //   135: aload #14
    //   137: dup
    //   138: astore #14
    //   140: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   145: instanceof androidx/compose/runtime/Applier
    //   148: ifne -> 154
    //   151: invokestatic invalidApplier : ()V
    //   154: aload #14
    //   156: invokeinterface startReusableNode : ()V
    //   161: aload #14
    //   163: invokeinterface getInserting : ()Z
    //   168: ifeq -> 183
    //   171: aload #14
    //   173: aload #17
    //   175: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   180: goto -> 190
    //   183: aload #14
    //   185: invokeinterface useNode : ()V
    //   190: aload #14
    //   192: dup
    //   193: astore #17
    //   195: dup
    //   196: astore #17
    //   198: aload #12
    //   200: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   203: pop
    //   204: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   207: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   210: aload #17
    //   212: aload #16
    //   214: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   217: pop
    //   218: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   221: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   224: aload #17
    //   226: iload #15
    //   228: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   231: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   234: pop
    //   235: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   238: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   241: aload #17
    //   243: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   246: pop
    //   247: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   250: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   253: aload #17
    //   255: aload #13
    //   257: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   260: pop
    //   261: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   264: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   267: aload #14
    //   269: astore #12
    //   271: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   274: aload #12
    //   276: astore #12
    //   278: checkcast androidx/compose/foundation/layout/ColumnScope
    //   281: pop
    //   282: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   285: checkcast androidx/compose/runtime/CompositionLocal
    //   288: astore #13
    //   290: aload #12
    //   292: dup
    //   293: astore #15
    //   295: aload #13
    //   297: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   302: dup
    //   303: astore #13
    //   305: checkcast com/aibrowser/core/branding/BrowserEdition
    //   308: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   311: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   314: aconst_null
    //   315: lconst_0
    //   316: aconst_null
    //   317: lconst_0
    //   318: aconst_null
    //   319: aconst_null
    //   320: aconst_null
    //   321: lconst_0
    //   322: aconst_null
    //   323: aconst_null
    //   324: lconst_0
    //   325: iconst_0
    //   326: iconst_0
    //   327: iconst_0
    //   328: iconst_0
    //   329: aconst_null
    //   330: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   333: pop
    //   334: aload #12
    //   336: bipush #6
    //   338: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   341: invokevirtual getLabelLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   344: aload #12
    //   346: iconst_0
    //   347: iconst_0
    //   348: ldc 131070
    //   350: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   353: aload #10
    //   355: invokestatic DesktopAppLockScreen$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   358: getstatic com/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation;
    //   361: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   364: ifeq -> 372
    //   367: ldc 'Reset browser'
    //   369: goto -> 374
    //   372: ldc 'Browser lock'
    //   374: aconst_null
    //   375: lconst_0
    //   376: aconst_null
    //   377: lconst_0
    //   378: aconst_null
    //   379: aconst_null
    //   380: aconst_null
    //   381: lconst_0
    //   382: aconst_null
    //   383: aconst_null
    //   384: lconst_0
    //   385: iconst_0
    //   386: iconst_0
    //   387: iconst_0
    //   388: iconst_0
    //   389: aconst_null
    //   390: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   393: pop
    //   394: aload #12
    //   396: bipush #6
    //   398: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   401: invokevirtual getHeadlineSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   404: aload #12
    //   406: iconst_0
    //   407: iconst_0
    //   408: ldc 131070
    //   410: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   413: aload_0
    //   414: invokevirtual getStatus : ()Ljava/lang/String;
    //   417: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   420: checkcast androidx/compose/ui/Modifier
    //   423: iconst_0
    //   424: aload #12
    //   426: dup
    //   427: astore #15
    //   429: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   434: dup
    //   435: astore #13
    //   437: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   440: pop
    //   441: invokestatic getEmpty : ()Ljava/lang/Object;
    //   444: if_acmpne -> 482
    //   447: pop
    //   448: astore #16
    //   450: astore #17
    //   452: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   457: astore #18
    //   459: aload #17
    //   461: aload #16
    //   463: iconst_0
    //   464: aload #18
    //   466: astore #13
    //   468: aload #15
    //   470: aload #13
    //   472: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   477: aload #13
    //   479: goto -> 484
    //   482: aload #13
    //   484: checkcast kotlin/jvm/functions/Function1
    //   487: dup
    //   488: astore #13
    //   490: iconst_1
    //   491: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   494: lconst_0
    //   495: aconst_null
    //   496: lconst_0
    //   497: aconst_null
    //   498: aconst_null
    //   499: aconst_null
    //   500: lconst_0
    //   501: aconst_null
    //   502: aconst_null
    //   503: lconst_0
    //   504: iconst_0
    //   505: iconst_0
    //   506: iconst_0
    //   507: iconst_0
    //   508: aconst_null
    //   509: aconst_null
    //   510: aload #12
    //   512: iconst_0
    //   513: iconst_0
    //   514: ldc 262140
    //   516: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   519: aload #10
    //   521: invokestatic DesktopAppLockScreen$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   524: getstatic com/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation;
    //   527: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   530: ifeq -> 563
    //   533: aload #12
    //   535: ldc 647489177
    //   537: invokeinterface startReplaceGroup : (I)V
    //   542: aload_1
    //   543: aload_2
    //   544: aload_3
    //   545: aload #4
    //   547: aload #12
    //   549: iconst_0
    //   550: invokestatic DesktopResetPanel : (Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   553: aload #12
    //   555: invokeinterface endReplaceGroup : ()V
    //   560: goto -> 1659
    //   563: aload #12
    //   565: ldc 647711664
    //   567: invokeinterface startReplaceGroup : (I)V
    //   572: aload #11
    //   574: invokestatic DesktopAppLockScreen$lambda$3 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockFeedback;
    //   577: dup
    //   578: ifnull -> 624
    //   581: dup
    //   582: astore_1
    //   583: dup
    //   584: astore_2
    //   585: invokevirtual getResult : ()Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   588: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   591: if_acmpeq -> 612
    //   594: aload #10
    //   596: invokestatic DesktopAppLockScreen$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   599: getstatic com/aibrowser/desktop/security/DesktopAppLockState$Corrupt.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockState$Corrupt;
    //   602: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   605: ifne -> 612
    //   608: iconst_1
    //   609: goto -> 613
    //   612: iconst_0
    //   613: ifeq -> 620
    //   616: aload_1
    //   617: goto -> 626
    //   620: aconst_null
    //   621: goto -> 626
    //   624: pop
    //   625: aconst_null
    //   626: dup
    //   627: astore #13
    //   629: ifnonnull -> 651
    //   632: aload #12
    //   634: ldc 647826611
    //   636: invokeinterface startReplaceGroup : (I)V
    //   641: aload #12
    //   643: invokeinterface endReplaceGroup : ()V
    //   648: goto -> 788
    //   651: aload #12
    //   653: ldc 647826612
    //   655: invokeinterface startReplaceGroup : (I)V
    //   660: aload #13
    //   662: dup
    //   663: astore_1
    //   664: invokevirtual getResult : ()Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   667: invokestatic desktopLockResultMessage : (Lcom/aibrowser/desktop/security/DesktopAppLockResult;)Ljava/lang/String;
    //   670: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   673: checkcast androidx/compose/ui/Modifier
    //   676: iconst_0
    //   677: aload #12
    //   679: dup
    //   680: astore #13
    //   682: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   687: dup
    //   688: astore_1
    //   689: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   692: pop
    //   693: invokestatic getEmpty : ()Ljava/lang/Object;
    //   696: if_acmpne -> 725
    //   699: pop
    //   700: astore_1
    //   701: astore_2
    //   702: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   707: astore_3
    //   708: aload_2
    //   709: aload_1
    //   710: iconst_0
    //   711: aload_3
    //   712: astore_1
    //   713: aload #13
    //   715: aload_1
    //   716: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   721: aload_1
    //   722: goto -> 726
    //   725: aload_1
    //   726: checkcast kotlin/jvm/functions/Function1
    //   729: dup
    //   730: astore_1
    //   731: iconst_1
    //   732: invokestatic semantics$default$4de45364 : (Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;I)Landroidx/compose/ui/Modifier;
    //   735: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   738: pop
    //   739: aload #12
    //   741: bipush #6
    //   743: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   746: invokevirtual getError-0d7_KjU : ()J
    //   749: aconst_null
    //   750: lconst_0
    //   751: aconst_null
    //   752: aconst_null
    //   753: aconst_null
    //   754: lconst_0
    //   755: aconst_null
    //   756: aconst_null
    //   757: lconst_0
    //   758: iconst_0
    //   759: iconst_0
    //   760: iconst_0
    //   761: iconst_0
    //   762: aconst_null
    //   763: aconst_null
    //   764: aload #12
    //   766: iconst_0
    //   767: iconst_0
    //   768: ldc 262136
    //   770: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   773: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   776: pop
    //   777: aload #12
    //   779: invokeinterface endReplaceGroup : ()V
    //   784: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   787: pop
    //   788: aload_0
    //   789: invokevirtual getPassword : ()Z
    //   792: ifeq -> 1162
    //   795: aload #12
    //   797: ldc 648338143
    //   799: invokeinterface startReplaceGroup : (I)V
    //   804: aload #12
    //   806: astore_1
    //   807: aload #12
    //   809: aload_0
    //   810: invokeinterface changed : (Ljava/lang/Object;)Z
    //   815: aload #12
    //   817: aload #5
    //   819: invokeinterface changed : (Ljava/lang/Object;)Z
    //   824: ior
    //   825: aload #12
    //   827: aload #6
    //   829: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   834: ior
    //   835: istore_2
    //   836: aload_1
    //   837: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   842: astore_3
    //   843: iload_2
    //   844: ifne -> 858
    //   847: aload_3
    //   848: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   851: pop
    //   852: invokestatic getEmpty : ()Ljava/lang/Object;
    //   855: if_acmpne -> 882
    //   858: aload_0
    //   859: aload #7
    //   861: aload #6
    //   863: aload #5
    //   865: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockPresentation;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function0;
    //   870: astore_2
    //   871: aload_1
    //   872: aload_2
    //   873: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   878: aload_2
    //   879: goto -> 883
    //   882: aload_3
    //   883: checkcast kotlin/jvm/functions/Function0
    //   886: dup
    //   887: astore #15
    //   889: astore #13
    //   891: aload #7
    //   893: ldc 'Master password'
    //   895: aload_0
    //   896: invokevirtual getCanSubmit : ()Z
    //   899: ifeq -> 914
    //   902: aload #5
    //   904: invokestatic DesktopAppLockScreen$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   907: ifne -> 914
    //   910: iconst_1
    //   911: goto -> 915
    //   914: iconst_0
    //   915: aload #8
    //   917: aload #13
    //   919: aload #12
    //   921: sipush #3126
    //   924: iconst_0
    //   925: invokestatic DesktopLockPasswordField : (Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Ljava/lang/String;ZLandroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   928: aload_0
    //   929: invokevirtual getCanSubmit : ()Z
    //   932: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   935: aload #5
    //   937: invokestatic DesktopAppLockScreen$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   940: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   943: aload #11
    //   945: invokestatic DesktopAppLockScreen$lambda$3 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/DesktopLockFeedback;
    //   948: dup
    //   949: ifnull -> 961
    //   952: invokevirtual getSequence : ()J
    //   955: invokestatic valueOf : (J)Ljava/lang/Long;
    //   958: goto -> 963
    //   961: pop
    //   962: aconst_null
    //   963: aload #12
    //   965: astore_1
    //   966: aload #12
    //   968: aload_0
    //   969: invokeinterface changed : (Ljava/lang/Object;)Z
    //   974: aload #12
    //   976: aload #5
    //   978: invokeinterface changed : (Ljava/lang/Object;)Z
    //   983: ior
    //   984: istore_2
    //   985: aload_1
    //   986: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   991: astore_3
    //   992: iload_2
    //   993: ifne -> 1007
    //   996: aload_3
    //   997: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1000: pop
    //   1001: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1004: if_acmpne -> 1049
    //   1007: astore_2
    //   1008: astore #16
    //   1010: astore #17
    //   1012: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1
    //   1015: dup
    //   1016: aload_0
    //   1017: aload #8
    //   1019: aload #5
    //   1021: aconst_null
    //   1022: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopAppLockPresentation;Landroidx/compose/ui/focus/FocusRequester;Landroidx/compose/runtime/State;Lkotlin/coroutines/Continuation;)V
    //   1025: checkcast kotlin/jvm/functions/Function2
    //   1028: astore #18
    //   1030: aload #17
    //   1032: aload #16
    //   1034: aload_2
    //   1035: aload #18
    //   1037: astore_2
    //   1038: aload_1
    //   1039: aload_2
    //   1040: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1045: aload_2
    //   1046: goto -> 1050
    //   1049: aload_3
    //   1050: checkcast kotlin/jvm/functions/Function2
    //   1053: dup
    //   1054: astore #15
    //   1056: aload #12
    //   1058: iconst_0
    //   1059: invokestatic LaunchedEffect : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1062: aload #13
    //   1064: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1067: checkcast androidx/compose/ui/Modifier
    //   1070: fconst_0
    //   1071: iconst_1
    //   1072: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1075: ldc 48.0
    //   1077: invokestatic constructor-impl : (F)F
    //   1080: fconst_0
    //   1081: iconst_2
    //   1082: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   1085: aload_0
    //   1086: invokevirtual getCanSubmit : ()Z
    //   1089: ifeq -> 1128
    //   1092: aload #5
    //   1094: invokestatic DesktopAppLockScreen$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1097: ifne -> 1128
    //   1100: aload #7
    //   1102: invokevirtual getText : ()Landroidx/compose/foundation/text/input/TextFieldState;
    //   1105: invokevirtual getText : ()Ljava/lang/CharSequence;
    //   1108: invokeinterface length : ()I
    //   1113: ifle -> 1120
    //   1116: iconst_1
    //   1117: goto -> 1121
    //   1120: iconst_0
    //   1121: ifeq -> 1128
    //   1124: iconst_1
    //   1125: goto -> 1129
    //   1128: iconst_0
    //   1129: aconst_null
    //   1130: aconst_null
    //   1131: aconst_null
    //   1132: aconst_null
    //   1133: aconst_null
    //   1134: aconst_null
    //   1135: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   1138: pop
    //   1139: invokestatic getLambda$-1618358518$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1142: aload #12
    //   1144: ldc 805306416
    //   1146: sipush #504
    //   1149: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1152: aload #12
    //   1154: invokeinterface endReplaceGroup : ()V
    //   1159: goto -> 1178
    //   1162: aload #12
    //   1164: ldc 649637415
    //   1166: invokeinterface startReplaceGroup : (I)V
    //   1171: aload #12
    //   1173: invokeinterface endReplaceGroup : ()V
    //   1178: aload_0
    //   1179: invokevirtual getHello : ()Z
    //   1182: ifeq -> 1343
    //   1185: aload #12
    //   1187: ldc 649696749
    //   1189: invokeinterface startReplaceGroup : (I)V
    //   1194: aload #12
    //   1196: astore #15
    //   1198: aload #12
    //   1200: aload #6
    //   1202: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1207: istore_1
    //   1208: aload #15
    //   1210: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1215: astore #13
    //   1217: iload_1
    //   1218: ifne -> 1233
    //   1221: aload #13
    //   1223: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1226: pop
    //   1227: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1230: if_acmpne -> 1258
    //   1233: new com/aibrowser/desktop/DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$5$1
    //   1236: dup
    //   1237: aload #6
    //   1239: invokespecial <init> : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)V
    //   1242: checkcast kotlin/reflect/KFunction
    //   1245: astore_1
    //   1246: aload #15
    //   1248: aload_1
    //   1249: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1254: aload_1
    //   1255: goto -> 1260
    //   1258: aload #13
    //   1260: checkcast kotlin/reflect/KFunction
    //   1263: dup
    //   1264: astore #13
    //   1266: checkcast kotlin/jvm/functions/Function0
    //   1269: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1272: checkcast androidx/compose/ui/Modifier
    //   1275: fconst_0
    //   1276: iconst_1
    //   1277: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1280: ldc 48.0
    //   1282: invokestatic constructor-impl : (F)F
    //   1285: fconst_0
    //   1286: iconst_2
    //   1287: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   1290: aload_0
    //   1291: invokevirtual getCanSubmit : ()Z
    //   1294: ifeq -> 1309
    //   1297: aload #5
    //   1299: invokestatic DesktopAppLockScreen$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1302: ifne -> 1309
    //   1305: iconst_1
    //   1306: goto -> 1310
    //   1309: iconst_0
    //   1310: aconst_null
    //   1311: aconst_null
    //   1312: aconst_null
    //   1313: aconst_null
    //   1314: aconst_null
    //   1315: aconst_null
    //   1316: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   1319: pop
    //   1320: invokestatic getLambda$-639854653$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1323: aload #12
    //   1325: ldc 805306416
    //   1327: sipush #504
    //   1330: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1333: aload #12
    //   1335: invokeinterface endReplaceGroup : ()V
    //   1340: goto -> 1359
    //   1343: aload #12
    //   1345: ldc 650029255
    //   1347: invokeinterface startReplaceGroup : (I)V
    //   1352: aload #12
    //   1354: invokeinterface endReplaceGroup : ()V
    //   1359: aload_0
    //   1360: invokevirtual getLegacySetup : ()Z
    //   1363: ifeq -> 1475
    //   1366: aload #12
    //   1368: ldc 650089085
    //   1370: invokeinterface startReplaceGroup : (I)V
    //   1375: getstatic com/aibrowser/desktop/DesktopLockForm.SETUP : Lcom/aibrowser/desktop/DesktopLockForm;
    //   1378: aload #6
    //   1380: checkcast com/aibrowser/desktop/DesktopAppLockSettingsActions
    //   1383: iconst_1
    //   1384: aload #12
    //   1386: dup
    //   1387: astore #15
    //   1389: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1394: dup
    //   1395: astore #13
    //   1397: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1400: pop
    //   1401: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1404: if_acmpne -> 1442
    //   1407: pop
    //   1408: astore #16
    //   1410: astore #17
    //   1412: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function0;
    //   1417: astore #18
    //   1419: aload #17
    //   1421: aload #16
    //   1423: iconst_1
    //   1424: aload #18
    //   1426: astore #13
    //   1428: aload #15
    //   1430: aload #13
    //   1432: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1437: aload #13
    //   1439: goto -> 1444
    //   1442: aload #13
    //   1444: checkcast kotlin/jvm/functions/Function0
    //   1447: dup
    //   1448: astore #13
    //   1450: aload #12
    //   1452: sipush #3462
    //   1455: getstatic com/aibrowser/desktop/CoordinatorDesktopAppLockActions.$stable : I
    //   1458: iconst_3
    //   1459: ishl
    //   1460: ior
    //   1461: iconst_0
    //   1462: invokestatic DesktopLockManagementForm : (Lcom/aibrowser/desktop/DesktopLockForm;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V
    //   1465: aload #12
    //   1467: invokeinterface endReplaceGroup : ()V
    //   1472: goto -> 1491
    //   1475: aload #12
    //   1477: ldc 650252455
    //   1479: invokeinterface startReplaceGroup : (I)V
    //   1484: aload #12
    //   1486: invokeinterface endReplaceGroup : ()V
    //   1491: aload_0
    //   1492: invokevirtual getReset : ()Z
    //   1495: ifeq -> 1589
    //   1498: aload #12
    //   1500: ldc 650320283
    //   1502: invokeinterface startReplaceGroup : (I)V
    //   1507: aload #9
    //   1509: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1512: checkcast androidx/compose/ui/Modifier
    //   1515: fconst_0
    //   1516: iconst_1
    //   1517: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1520: ldc 44.0
    //   1522: invokestatic constructor-impl : (F)F
    //   1525: fconst_0
    //   1526: iconst_2
    //   1527: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   1530: aload #5
    //   1532: invokestatic DesktopAppLockScreen$lambda$4 : (Landroidx/compose/runtime/State;)Z
    //   1535: ifne -> 1542
    //   1538: iconst_1
    //   1539: goto -> 1543
    //   1542: iconst_0
    //   1543: aconst_null
    //   1544: aconst_null
    //   1545: aconst_null
    //   1546: aconst_null
    //   1547: aconst_null
    //   1548: aconst_null
    //   1549: ldc -1584625840
    //   1551: iconst_1
    //   1552: aload #10
    //   1554: <illegal opcode> invoke : (Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function3;
    //   1559: aload #12
    //   1561: bipush #54
    //   1563: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1566: checkcast kotlin/jvm/functions/Function3
    //   1569: aload #12
    //   1571: ldc 805306416
    //   1573: sipush #504
    //   1576: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1579: aload #12
    //   1581: invokeinterface endReplaceGroup : ()V
    //   1586: goto -> 1605
    //   1589: aload #12
    //   1591: ldc 650916103
    //   1593: invokeinterface startReplaceGroup : (I)V
    //   1598: aload #12
    //   1600: invokeinterface endReplaceGroup : ()V
    //   1605: aload #4
    //   1607: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1610: checkcast androidx/compose/ui/Modifier
    //   1613: fconst_0
    //   1614: iconst_1
    //   1615: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   1618: ldc 44.0
    //   1620: invokestatic constructor-impl : (F)F
    //   1623: fconst_0
    //   1624: iconst_2
    //   1625: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   1628: iconst_0
    //   1629: aconst_null
    //   1630: aconst_null
    //   1631: aconst_null
    //   1632: aconst_null
    //   1633: aconst_null
    //   1634: aconst_null
    //   1635: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopAppLockScreenKt;
    //   1638: pop
    //   1639: invokestatic getLambda$-136071300$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1642: aload #12
    //   1644: ldc 805306416
    //   1646: sipush #508
    //   1649: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1652: aload #12
    //   1654: invokeinterface endReplaceGroup : ()V
    //   1659: aload #14
    //   1661: invokeinterface endNode : ()V
    //   1666: goto -> 1676
    //   1669: aload #12
    //   1671: invokeinterface skipToGroupEnd : ()V
    //   1676: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1679: areturn
  }
  
  private static final Unit DesktopAppLockScreen$lambda$10(DesktopAppLockPresentation paramDesktopAppLockPresentation, DesktopResetUiStatus paramDesktopResetUiStatus, Function0 paramFunction01, Function1 paramFunction1, Function0 paramFunction02, State paramState1, CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, DesktopLockPasswordEntry paramDesktopLockPasswordEntry, FocusRequester paramFocusRequester, Function0 paramFunction03, State paramState2, State paramState3, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #12
    //   2: ldc '$this$BoxWithConstraints'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: iload #14
    //   9: istore #15
    //   11: iload #14
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 41
    //   19: iload #15
    //   21: aload #13
    //   23: aload #12
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #15
    //   41: aload #13
    //   43: iload #15
    //   45: bipush #19
    //   47: iand
    //   48: bipush #18
    //   50: if_icmpeq -> 57
    //   53: iconst_1
    //   54: goto -> 58
    //   57: iconst_0
    //   58: iload #15
    //   60: iconst_1
    //   61: iand
    //   62: invokeinterface shouldExecute : (ZI)Z
    //   67: ifeq -> 525
    //   70: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   73: checkcast androidx/compose/ui/Modifier
    //   76: fconst_0
    //   77: iconst_1
    //   78: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   81: iconst_0
    //   82: aload #13
    //   84: iconst_0
    //   85: iconst_1
    //   86: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   89: iconst_0
    //   90: aconst_null
    //   91: iconst_0
    //   92: bipush #14
    //   94: invokestatic verticalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   97: ldc 24.0
    //   99: invokestatic constructor-impl : (F)F
    //   102: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   105: aload #12
    //   107: invokeinterface getMaxHeight-D9Ej5fM : ()F
    //   112: fstore #14
    //   114: ldc 48.0
    //   116: invokestatic constructor-impl : (F)F
    //   119: fstore #15
    //   121: fload #14
    //   123: fload #15
    //   125: fsub
    //   126: invokestatic constructor-impl : (F)F
    //   129: invokestatic box-impl : (F)Landroidx/compose/ui/unit/Dp;
    //   132: fconst_0
    //   133: invokestatic constructor-impl : (F)F
    //   136: invokestatic box-impl : (F)Landroidx/compose/ui/unit/Dp;
    //   139: invokestatic coerceAtLeast : (Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;
    //   142: checkcast androidx/compose/ui/unit/Dp
    //   145: invokevirtual unbox-impl : ()F
    //   148: fconst_0
    //   149: iconst_2
    //   150: invokestatic heightIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   153: astore #12
    //   155: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   158: pop
    //   159: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   162: astore #14
    //   164: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   167: pop
    //   168: invokestatic getCenter : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   171: astore #15
    //   173: aload #12
    //   175: astore #12
    //   177: aload #15
    //   179: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   182: astore #15
    //   184: aload #14
    //   186: astore #14
    //   188: aload #13
    //   190: astore #13
    //   192: aload #15
    //   194: aload #14
    //   196: aload #13
    //   198: bipush #54
    //   200: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   203: astore #14
    //   205: aload #12
    //   207: astore #12
    //   209: aload #14
    //   211: astore #14
    //   213: aload #13
    //   215: dup
    //   216: astore #13
    //   218: iconst_0
    //   219: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   222: invokestatic hashCode : (J)I
    //   225: istore #15
    //   227: aload #13
    //   229: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   234: astore #16
    //   236: aload #13
    //   238: aload #12
    //   240: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   243: astore #12
    //   245: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   248: pop
    //   249: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   252: astore #17
    //   254: aload #13
    //   256: dup
    //   257: astore #13
    //   259: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   264: instanceof androidx/compose/runtime/Applier
    //   267: ifne -> 273
    //   270: invokestatic invalidApplier : ()V
    //   273: aload #13
    //   275: invokeinterface startReusableNode : ()V
    //   280: aload #13
    //   282: invokeinterface getInserting : ()Z
    //   287: ifeq -> 302
    //   290: aload #13
    //   292: aload #17
    //   294: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   299: goto -> 309
    //   302: aload #13
    //   304: invokeinterface useNode : ()V
    //   309: aload #13
    //   311: dup
    //   312: astore #17
    //   314: dup
    //   315: astore #17
    //   317: aload #14
    //   319: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   322: pop
    //   323: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   326: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   329: aload #17
    //   331: aload #16
    //   333: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   336: pop
    //   337: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   340: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   343: aload #17
    //   345: iload #15
    //   347: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   350: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   353: pop
    //   354: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   357: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   360: aload #17
    //   362: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   365: pop
    //   366: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   369: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   372: aload #17
    //   374: aload #12
    //   376: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   379: pop
    //   380: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   383: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   386: aload #13
    //   388: astore #12
    //   390: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   393: aload #12
    //   395: astore #12
    //   397: checkcast androidx/compose/foundation/layout/ColumnScope
    //   400: pop
    //   401: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   404: checkcast androidx/compose/ui/Modifier
    //   407: fconst_0
    //   408: ldc 520.0
    //   410: invokestatic constructor-impl : (F)F
    //   413: iconst_1
    //   414: invokestatic widthIn-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   417: fconst_0
    //   418: iconst_1
    //   419: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   422: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   425: pop
    //   426: aload #12
    //   428: bipush #6
    //   430: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   433: invokevirtual getLarge : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   436: checkcast androidx/compose/ui/graphics/Shape
    //   439: lconst_0
    //   440: lconst_0
    //   441: ldc 3.0
    //   443: invokestatic constructor-impl : (F)F
    //   446: fconst_0
    //   447: fconst_1
    //   448: invokestatic constructor-impl : (F)F
    //   451: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   454: pop
    //   455: aload #12
    //   457: bipush #6
    //   459: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   462: invokevirtual getOutlineVariant-0d7_KjU : ()J
    //   465: invokestatic BorderStroke-cXLIe8U : (FJ)Landroidx/compose/foundation/BorderStroke;
    //   468: ldc -56698395
    //   470: iconst_1
    //   471: aload_0
    //   472: aload_1
    //   473: aload_2
    //   474: aload_3
    //   475: aload #4
    //   477: aload #5
    //   479: aload #6
    //   481: aload #7
    //   483: aload #8
    //   485: aload #9
    //   487: aload #10
    //   489: aload #11
    //   491: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopAppLockPresentation;Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lcom/aibrowser/desktop/DesktopLockPasswordEntry;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function2;
    //   496: aload #12
    //   498: bipush #54
    //   500: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   503: checkcast kotlin/jvm/functions/Function2
    //   506: aload #12
    //   508: ldc 12607494
    //   510: bipush #44
    //   512: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   515: aload #13
    //   517: invokeinterface endNode : ()V
    //   522: goto -> 532
    //   525: aload #13
    //   527: invokeinterface skipToGroupEnd : ()V
    //   532: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   535: areturn
  }
  
  private static final Unit DesktopAppLockScreen$lambda$11(CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, Function1<? super DesktopResetPermit, Unit> paramFunction1, DesktopResetUiStatus paramDesktopResetUiStatus, Function0<Unit> paramFunction03, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopAppLockScreen(paramCoordinatorDesktopAppLockActions, paramFunction01, paramFunction02, paramFunction1, paramDesktopResetUiStatus, paramFunction03, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetPanel$lambda$4(DesktopResetUiStatus paramDesktopResetUiStatus, Function0<Unit> paramFunction01, Function1<? super DesktopResetPermit, Unit> paramFunction1, Function0<Unit> paramFunction02, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopResetPanel(paramDesktopResetUiStatus, paramFunction01, paramFunction1, paramFunction02, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetExplanation$lambda$0(int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopResetExplanation(paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetConfirmationPanel$lambda$0$0(DesktopResetConfirmation paramDesktopResetConfirmation, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    paramDesktopResetConfirmation.setTyped(paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetConfirmationPanel$lambda$2(DesktopResetConfirmation paramDesktopResetConfirmation, FocusRequester paramFocusRequester1, FocusRequester paramFocusRequester2, Function0<Unit> paramFunction0, Function1<? super DesktopResetPermit, Unit> paramFunction1, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopResetConfirmationPanel(paramDesktopResetConfirmation, paramFocusRequester1, paramFocusRequester2, paramFunction0, paramFunction1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetConfirmationPanel$lambda$3$0(DesktopResetConfirmation paramDesktopResetConfirmation, Function1 paramFunction1) {
    if (paramDesktopResetConfirmation.confirm() != null) {
      paramFunction1.invoke(paramDesktopResetConfirmation.confirm());
    } else {
      paramDesktopResetConfirmation.confirm();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetConfirmationPanel$lambda$4(DesktopResetConfirmation paramDesktopResetConfirmation, FocusRequester paramFocusRequester1, FocusRequester paramFocusRequester2, Function0<Unit> paramFunction0, Function1<? super DesktopResetPermit, Unit> paramFunction1, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopResetConfirmationPanel(paramDesktopResetConfirmation, paramFocusRequester1, paramFocusRequester2, paramFunction0, paramFunction1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopResetFailure$lambda$0(Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopResetFailure(paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockManagementForm$lambda$7$0(boolean paramBoolean1, DesktopLockForm paramDesktopLockForm, boolean paramBoolean2, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, DesktopLockPasswordEntry paramDesktopLockPasswordEntry1, DesktopLockPasswordEntry paramDesktopLockPasswordEntry2, DesktopLockPasswordEntry paramDesktopLockPasswordEntry3) {
    if (paramBoolean1) {
      switch (WhenMappings.$EnumSwitchMapping$1[paramDesktopLockForm.ordinal()]) {
        case 1:
          if (paramBoolean2 && paramDesktopAppLockSettingsActions instanceof CoordinatorDesktopAppLockActions) {
            ((CoordinatorDesktopAppLockActions)paramDesktopAppLockSettingsActions).configureLegacy(paramDesktopLockPasswordEntry1.take(), paramDesktopLockPasswordEntry2.take());
          } else {
            paramDesktopAppLockSettingsActions.configure(paramDesktopLockPasswordEntry1.take(), paramDesktopLockPasswordEntry2.take());
          } 
          return Unit.INSTANCE;
        case 2:
          paramDesktopAppLockSettingsActions.changePassword(paramDesktopLockPasswordEntry3.take(), paramDesktopLockPasswordEntry1.take(), paramDesktopLockPasswordEntry2.take());
          return Unit.INSTANCE;
        case 3:
          paramDesktopAppLockSettingsActions.disable(paramDesktopLockPasswordEntry3.take());
          return Unit.INSTANCE;
      } 
      throw new NoWhenBranchMatchedException();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockManagementForm$lambda$9$1$0$0(SemanticsPropertyReceiver paramSemanticsPropertyReceiver) {
    Intrinsics.checkNotNullParameter(paramSemanticsPropertyReceiver, "$this$semantics");
    SemanticsPropertiesKt.setLiveRegion-hR3wRGc(paramSemanticsPropertyReceiver, LiveRegionMode.access$getPolite$cp());
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockManagementForm$lambda$9$2(boolean paramBoolean, DesktopLockForm paramDesktopLockForm, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramBoolean ? "Set password and verify with Windows" : ((paramDesktopLockForm == DesktopLockForm.SETUP) ? "Enable browser lock" : ((paramDesktopLockForm == DesktopLockForm.CHANGE) ? "Change password" : "Disable browser lock")), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopLockManagementForm$lambda$10(DesktopLockForm paramDesktopLockForm, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, boolean paramBoolean, Function0<Unit> paramFunction0, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    DesktopLockManagementForm(paramDesktopLockForm, paramDesktopAppLockSettingsActions, paramBoolean, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1(DesktopAppLockPresentation param1DesktopAppLockPresentation, FocusRequester param1FocusRequester, State<Boolean> param1State, Continuation<? super DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (this.$presentation.getCanSubmit() && !DesktopAppLockScreenKt.DesktopAppLockScreen$lambda$4(this.$busy$delegate))
        FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$focus, 0, 1); 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopAppLockScreen$4$1$1$1$4$1(this.$presentation, this.$focus, this.$busy$delegate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopAppLockScreen$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockScreenKt$DesktopAppLockScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockScreenKt$DesktopAppLockScreen$1$1(CoordinatorDesktopAppLockActions param1CoordinatorDesktopAppLockActions, Continuation<? super DesktopAppLockScreenKt$DesktopAppLockScreen$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      this.$actions.refreshAvailability();
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopAppLockScreen$1$1(this.$actions, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {265}, nl = {266}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopAppLockScreen$2$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockScreenKt$DesktopAppLockScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockScreenKt$DesktopAppLockScreen$2$1(CoordinatorDesktopAppLockActions param1CoordinatorDesktopAppLockActions, State<? extends DesktopAppLockState> param1State, Continuation<? super DesktopAppLockScreenKt$DesktopAppLockScreen$2$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          if (DesktopAppLockScreenKt.DesktopAppLockScreen$lambda$0(this.$state$delegate) instanceof DesktopAppLockState.Cooldown) {
            this.label = 1;
            if (DelayKt.delay(1000L, (Continuation)this) == object)
              return object; 
          } else {
            return Unit.INSTANCE;
          } 
          this.$actions.refreshCooldown();
          return Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          this.$actions.refreshCooldown();
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopAppLockScreen$2$1(this.$actions, this.$state$delegate, (Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopAppLockScreenKt$DesktopAppLockScreen$3$1 implements Function1<KeyEvent, Boolean> {
    DesktopAppLockScreenKt$DesktopAppLockScreen$3$1(Function0<Unit> param1Function0, DesktopAppLockPresentation param1DesktopAppLockPresentation, DesktopLockPasswordEntry param1DesktopLockPasswordEntry, FocusRequester param1FocusRequester, State<? extends DesktopAppLockState> param1State, State<Boolean> param1State1) {}
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopLockManagementForm$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockScreenKt$DesktopLockManagementForm$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockScreenKt$DesktopLockManagementForm$1$1(Function0<Unit> param1Function0, FocusRequester param1FocusRequester, State<DesktopLockFeedback> param1State, State<Boolean> param1State1, Continuation<? super DesktopAppLockScreenKt$DesktopLockManagementForm$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      DesktopAppLockScreenKt.DesktopLockManagementForm$lambda$5(this.$feedback$delegate);
      if (((DesktopAppLockScreenKt.DesktopLockManagementForm$lambda$5(this.$feedback$delegate) != null) ? DesktopAppLockScreenKt.DesktopLockManagementForm$lambda$5(this.$feedback$delegate).getResult() : null) == DesktopAppLockResult.SUCCESS) {
        this.$onDone.invoke();
      } else if (!DesktopAppLockScreenKt.DesktopLockManagementForm$lambda$4(this.$busy$delegate)) {
        FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$focus, 0, 1);
      } 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopLockManagementForm$1$1(this.$onDone, this.$focus, this.$feedback$delegate, this.$busy$delegate, (Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopAppLockScreenKt$DesktopLockManagementForm$2$1 implements Function1<KeyEvent, Boolean> {
    DesktopAppLockScreenKt$DesktopLockManagementForm$2$1(DesktopLockPasswordEntry param1DesktopLockPasswordEntry1, DesktopLockPasswordEntry param1DesktopLockPasswordEntry2, DesktopLockPasswordEntry param1DesktopLockPasswordEntry3, FocusRequester param1FocusRequester) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopAppLockScreenKt$DesktopLockPasswordField$2$1$2$1 implements Function1<KeyEvent, Boolean> {
    DesktopAppLockScreenKt$DesktopLockPasswordField$2$1$2$1(boolean param1Boolean, Function0<Unit> param1Function0) {}
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopAppLockScreenKt$DesktopResetPanel$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockScreenKt$DesktopResetPanel$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockScreenKt$DesktopResetPanel$1$1(DesktopResetUiStatus param1DesktopResetUiStatus, DesktopResetConfirmation param1DesktopResetConfirmation, FocusRequester param1FocusRequester1, FocusRequester param1FocusRequester2, Continuation<? super DesktopAppLockScreenKt$DesktopResetPanel$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (this.$status == DesktopResetUiStatus.CONFIRMING)
        if (this.$input.getSecond()) {
          FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$finalFocus, 0, 1);
        } else {
          FocusRequester.requestFocus-3ESFkO8$default$3c3a3caf(this.$phraseFocus, 0, 1);
        }  
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockScreenKt$DesktopResetPanel$1$1(this.$status, this.$input, this.$finalFocus, this.$phraseFocus, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockScreenKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */