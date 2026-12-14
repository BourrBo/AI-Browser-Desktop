package com.aibrowser.desktop;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.window.ApplicationScope;
import androidx.compose.ui.window.Application_desktopKt;
import androidx.compose.ui.window.FrameWindowScope;
import com.aibrowser.desktop.diagnostics.LocalDesktopCrashReporter;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.security.DesktopAppLockCoordinator;
import com.aibrowser.desktop.security.DesktopAppLockState;
import com.aibrowser.desktop.security.DesktopOwnedDialogGuard;
import com.aibrowser.desktop.security.DesktopResetPermit;
import com.aibrowser.desktop.security.WindowsUserVerification;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000t\n\000\n\002\020\002\n\000\n\002\020\021\n\002\020\016\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\032\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003¢\006\002\020\005\032)\020\006\032\0020\0012\006\020\007\032\0020\b2\006\020\t\032\0020\n2\006\020\013\032\0020\fH\003b\002\b\016¢\006\002\020\r\032\031\020\017\032\0020\0012\006\020\t\032\0020\nH\003b\002\b\016¢\006\002\020\020\032\030\020\021\032\0020\0222\006\020\023\032\0020\0242\006\020\t\032\0020\nH\002\032 \020\025\032\0020\0222\006\020\023\032\0020\0242\006\020\026\032\0020\0272\006\020\t\032\0020\nH\002\032\037\020\033\032\0020\0222\006\020\034\032\0020\0352\006\020\t\032\0020\nH\002¢\006\004\b\036\020\037\032\037\020 \032\0020\0222\006\020!\032\0020\"2\006\020\t\032\0020\nH\002¢\006\004\b#\020$\032\037\020%\032\0020\0222\006\020!\032\0020\"2\006\020\t\032\0020\nH\002¢\006\004\b&\020$\032\f\020'\032\0020\022*\0020(H\002\"\016\020\030\032\0020\004XT¢\006\002\n\000\"\016\020\031\032\0020\024XT¢\006\002\n\000\"\016\020\032\032\0020\024XT¢\006\002\n\000¨\006)²\006\n\020*\032\0020+X\002²\006\n\020,\032\0020\022X\002²\006\n\020-\032\0020\022X\002²\006\n\020.\032\0020/X\002²\006\f\0200\032\004\030\00101X\002²\006\n\0202\032\00203X\002"}, d2 = {"main", "", "args", "", "", "([Ljava/lang/String;)V", "InstallWindowLifecycle", "gate", "Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "window", "Ljava/awt/Window;", "(Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/DesktopBrowserController;Ljava/awt/Window;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "InstallGameKeyDispatcher", "(Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "handleF11Key", "", "eventId", "", "handleEscapeKey", "latch", "Lcom/aibrowser/desktop/DesktopKeyPressLatch;", "WEB_APP_ARGUMENT", "MINIMUM_WINDOW_WIDTH", "MINIMUM_WINDOW_HEIGHT", "handleGlobalShortcut", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "handleGlobalShortcut-YhN2O0w", "(Ljava/lang/Object;Lcom/aibrowser/desktop/DesktopBrowserController;)Z", "handleControlShortcut", "key", "Landroidx/compose/ui/input/key/Key;", "handleControlShortcut-odU-Sow", "(JLcom/aibrowser/desktop/DesktopBrowserController;)Z", "handleAltShortcut", "handleAltShortcut-odU-Sow", "authorizesBrowser", "Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;", "AI Browser:desktop-app", "browserState", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "revealed", "restoreLockSettings", "lockState", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "lockFeedback", "Lcom/aibrowser/desktop/DesktopLockFeedback;", "resetStatus", "Lcom/aibrowser/desktop/DesktopResetUiStatus;"})
public final class MainKt {
  public static final void main(String[] paramArrayOfString) {
    Intrinsics.checkNotNullParameter(paramArrayOfString, "args");
    Application_desktopKt.application$default$3bc2fabc(false, (Function3)ComposableLambdaKt.composableLambdaInstance$5f26acf7(825810532, true, (Function)paramArrayOfString::main$lambda$0), 1);
  }
  
  private static final void InstallWindowLifecycle(DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DesktopBrowserController paramDesktopBrowserController, Window paramWindow, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -691668526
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
    //   25: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #5
    //   41: iload #4
    //   43: bipush #48
    //   45: iand
    //   46: ifne -> 89
    //   49: iload #5
    //   51: iload #4
    //   53: bipush #64
    //   55: iand
    //   56: ifne -> 69
    //   59: aload_3
    //   60: aload_1
    //   61: invokeinterface changed : (Ljava/lang/Object;)Z
    //   66: goto -> 76
    //   69: aload_3
    //   70: aload_1
    //   71: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   76: ifeq -> 84
    //   79: bipush #32
    //   81: goto -> 86
    //   84: bipush #16
    //   86: ior
    //   87: istore #5
    //   89: iload #4
    //   91: sipush #384
    //   94: iand
    //   95: ifne -> 122
    //   98: iload #5
    //   100: aload_3
    //   101: aload_2
    //   102: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   107: ifeq -> 116
    //   110: sipush #256
    //   113: goto -> 119
    //   116: sipush #128
    //   119: ior
    //   120: istore #5
    //   122: aload_3
    //   123: iload #5
    //   125: sipush #147
    //   128: iand
    //   129: sipush #146
    //   132: if_icmpeq -> 139
    //   135: iconst_1
    //   136: goto -> 140
    //   139: iconst_0
    //   140: iload #5
    //   142: iconst_1
    //   143: iand
    //   144: invokeinterface shouldExecute : (ZI)Z
    //   149: ifeq -> 298
    //   152: aload_0
    //   153: aload_2
    //   154: aload_3
    //   155: astore #6
    //   157: aload_3
    //   158: aload_2
    //   159: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   164: aload_3
    //   165: aload_0
    //   166: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   171: ior
    //   172: iload #5
    //   174: bipush #112
    //   176: iand
    //   177: bipush #32
    //   179: if_icmpeq -> 200
    //   182: iload #5
    //   184: bipush #64
    //   186: iand
    //   187: ifeq -> 204
    //   190: aload_3
    //   191: aload_1
    //   192: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   197: ifeq -> 204
    //   200: iconst_1
    //   201: goto -> 205
    //   204: iconst_0
    //   205: ior
    //   206: istore #7
    //   208: aload #6
    //   210: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   215: astore #8
    //   217: iload #7
    //   219: ifne -> 234
    //   222: aload #8
    //   224: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   227: pop
    //   228: invokestatic getEmpty : ()Ljava/lang/Object;
    //   231: if_acmpne -> 270
    //   234: astore #8
    //   236: astore #7
    //   238: aload_2
    //   239: aload_1
    //   240: aload_0
    //   241: <illegal opcode> invoke : (Ljava/awt/Window;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlin/jvm/functions/Function1;
    //   246: astore #9
    //   248: aload #7
    //   250: aload #8
    //   252: aload #9
    //   254: astore #7
    //   256: aload #6
    //   258: aload #7
    //   260: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   265: aload #7
    //   267: goto -> 272
    //   270: aload #8
    //   272: checkcast kotlin/jvm/functions/Function1
    //   275: dup
    //   276: astore #6
    //   278: aload_3
    //   279: bipush #14
    //   281: iload #5
    //   283: iand
    //   284: bipush #112
    //   286: iload #5
    //   288: iconst_3
    //   289: ishr
    //   290: iand
    //   291: ior
    //   292: invokestatic DisposableEffect : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   295: goto -> 304
    //   298: aload_3
    //   299: invokeinterface skipToGroupEnd : ()V
    //   304: aload_3
    //   305: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   310: dup
    //   311: ifnull -> 330
    //   314: aload_0
    //   315: aload_1
    //   316: aload_2
    //   317: iload #4
    //   319: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/DesktopBrowserController;Ljava/awt/Window;I)Lkotlin/jvm/functions/Function2;
    //   324: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   329: return
    //   330: pop
    //   331: return
  }
  
  private static final void InstallGameKeyDispatcher(DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -315671001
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
    //   74: ifeq -> 189
    //   77: aload_0
    //   78: aload_1
    //   79: astore #4
    //   81: iload_3
    //   82: bipush #14
    //   84: iand
    //   85: iconst_4
    //   86: if_icmpeq -> 106
    //   89: iload_3
    //   90: bipush #8
    //   92: iand
    //   93: ifeq -> 110
    //   96: aload_1
    //   97: aload_0
    //   98: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   103: ifeq -> 110
    //   106: iconst_1
    //   107: goto -> 111
    //   110: iconst_0
    //   111: istore #5
    //   113: aload #4
    //   115: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   120: astore #6
    //   122: iload #5
    //   124: ifne -> 139
    //   127: aload #6
    //   129: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   132: pop
    //   133: invokestatic getEmpty : ()Ljava/lang/Object;
    //   136: if_acmpne -> 166
    //   139: astore #5
    //   141: aload_0
    //   142: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   147: aload #5
    //   149: swap
    //   150: astore #5
    //   152: aload #4
    //   154: aload #5
    //   156: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   161: aload #5
    //   163: goto -> 168
    //   166: aload #6
    //   168: checkcast kotlin/jvm/functions/Function1
    //   171: dup
    //   172: astore #4
    //   174: aload_1
    //   175: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   178: bipush #14
    //   180: iload_3
    //   181: iand
    //   182: ior
    //   183: invokestatic DisposableEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   186: goto -> 195
    //   189: aload_1
    //   190: invokeinterface skipToGroupEnd : ()V
    //   195: aload_1
    //   196: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   201: dup
    //   202: ifnull -> 218
    //   205: aload_0
    //   206: iload_2
    //   207: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   212: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   217: return
    //   218: pop
    //   219: return
  }
  
  private static final boolean main$lambda$0$16$4(State<Boolean> paramState) {
    return ((Boolean)(paramState = paramState).getValue()).booleanValue();
  }
  
  private static final boolean main$lambda$0$16$8(MutableState<Boolean> paramMutableState) {
    State state;
    return ((Boolean)(state = (State)paramMutableState).getValue()).booleanValue();
  }
  
  private static final void main$lambda$0$16$9(MutableState<Boolean> paramMutableState, boolean paramBoolean) {
    paramMutableState = paramMutableState;
    Boolean bool = Boolean.valueOf(paramBoolean);
    paramMutableState.setValue(bool);
  }
  
  private static final DesktopAppLockState main$lambda$0$16$11(State<? extends DesktopAppLockState> paramState) {
    return (DesktopAppLockState)(paramState = paramState).getValue();
  }
  
  private static final DesktopResetUiStatus main$lambda$0$16$16(MutableState<DesktopResetUiStatus> paramMutableState) {
    State state;
    return (DesktopResetUiStatus)(state = (State)paramMutableState).getValue();
  }
  
  private static final void main$lambda$0$16$17(MutableState<DesktopResetUiStatus> paramMutableState, DesktopResetUiStatus paramDesktopResetUiStatus) {
    paramMutableState = paramMutableState;
    paramDesktopResetUiStatus = paramDesktopResetUiStatus;
    paramMutableState.setValue(paramDesktopResetUiStatus);
  }
  
  private static final DesktopBrowserState main$lambda$0$12(State<DesktopBrowserState> paramState) {
    return (DesktopBrowserState)(paramState = paramState).getValue();
  }
  
  private static final void InstallWindowLifecycle$lambda$0$0$signal(DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, Ref.BooleanRef paramBooleanRef1, Ref.BooleanRef paramBooleanRef2, Ref.LongRef paramLongRef) {
    paramLongRef.element++;
    paramDesktopBrowserPrivacyGate.onWindowState(paramBooleanRef1.element, paramBooleanRef2.element, paramLongRef.element);
  }
  
  private static final void InstallWindowLifecycle$lambda$0$0$refreshForeground(DesktopPrivacyForeground paramDesktopPrivacyForeground, AtomicLong paramAtomicLong) {
    paramDesktopPrivacyForeground.accept(WindowsDesktopForegroundHook.Companion.foregroundWindow(), paramAtomicLong.incrementAndGet());
  }
  
  private static final long main$lambda$0$4$0() {
    return System.nanoTime() / 1000000L;
  }
  
  private static final long main$lambda$0$9$0(DesktopAppLockCoordinator paramDesktopAppLockCoordinator) {
    return paramDesktopAppLockCoordinator.getAuthorizationGeneration$AI_Browser_desktop_app();
  }
  
  private static final boolean main$lambda$0$9$1(DesktopAppLockCoordinator paramDesktopAppLockCoordinator) {
    return (!((Boolean)(paramDesktopAppLockCoordinator = paramDesktopAppLockCoordinator).getPrivacyShield().getValue()).booleanValue() && (Intrinsics.areEqual(paramDesktopAppLockCoordinator.getState().getValue(), DesktopAppLockState.Disabled.INSTANCE) || Intrinsics.areEqual(paramDesktopAppLockCoordinator.getState().getValue(), DesktopAppLockState.Unlocked.INSTANCE)));
  }
  
  private static final DisposableEffectResult main$lambda$0$11$0(AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, DesktopBrowserController paramDesktopBrowserController, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    return new MainKt$main$lambda$0$11$0$$inlined$onDispose$1(paramAutoCloseable, paramDesktopPrivacyWindowOwner, paramDesktopBrowserController);
  }
  
  private static final void main$lambda$0$13$0$0(LocalDesktopCrashReporter paramLocalDesktopCrashReporter, Thread.UncaughtExceptionHandler paramUncaughtExceptionHandler, Thread paramThread, Throwable paramThrowable) {
    Intrinsics.checkNotNull(paramThrowable);
    paramLocalDesktopCrashReporter.record("uncaught", paramThrowable);
    if (paramUncaughtExceptionHandler != null) {
      paramUncaughtExceptionHandler.uncaughtException(paramThread, paramThrowable);
      return;
    } 
  }
  
  private static final DisposableEffectResult main$lambda$0$13$0(LocalDesktopCrashReporter paramLocalDesktopCrashReporter, DisposableEffectScope paramDisposableEffectScope) {
    // Byte code:
    //   0: aload_1
    //   1: ldc '$this$DisposableEffect'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: invokestatic getDefaultUncaughtExceptionHandler : ()Ljava/lang/Thread$UncaughtExceptionHandler;
    //   9: astore_1
    //   10: aload_0
    //   11: aload_1
    //   12: <illegal opcode> uncaughtException : (Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Ljava/lang/Thread$UncaughtExceptionHandler;)Ljava/lang/Thread$UncaughtExceptionHandler;
    //   17: invokestatic setDefaultUncaughtExceptionHandler : (Ljava/lang/Thread$UncaughtExceptionHandler;)V
    //   20: new com/aibrowser/desktop/MainKt$main$lambda$0$13$0$$inlined$onDispose$1
    //   23: dup
    //   24: aload_1
    //   25: invokespecial <init> : (Ljava/lang/Thread$UncaughtExceptionHandler;)V
    //   28: checkcast androidx/compose/runtime/DisposableEffectResult
    //   31: areturn
  }
  
  private static final Unit main$lambda$0$14$0(AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, DesktopBrowserController paramDesktopBrowserController, ApplicationScope paramApplicationScope) {
    paramAutoCloseable.close();
    paramDesktopPrivacyWindowOwner.close();
    paramDesktopBrowserController.close();
    paramApplicationScope.exitApplication();
    return Unit.INSTANCE;
  }
  
  private static final Unit main$lambda$0$16$2$0$0(MainKt$main$1$5$cover$1$1 paramMainKt$main$1$5$cover$1$1, boolean paramBoolean, FrameWindowScope paramFrameWindowScope) {
    paramMainKt$main$1$5$cover$1$1.setVisible(paramBoolean);
    if (paramBoolean) {
      paramFrameWindowScope.getWindow().getRootPane().validate();
      if (paramMainKt$main$1$5$cover$1$1.getGraphics() != null) {
        Graphics graphics = paramMainKt$main$1$5$cover$1$1.getGraphics();
        try {
          paramMainKt$main$1$5$cover$1$1.paint(graphics);
        } finally {
          graphics.dispose();
        } 
      } else {
        paramMainKt$main$1$5$cover$1$1.getGraphics();
      } 
      Toolkit.getDefaultToolkit().sync();
    } 
    return Unit.INSTANCE;
  }
  
  private static final void main$lambda$0$16$2$0$1(Function0 paramFunction0) {
    paramFunction0.invoke();
  }
  
  private static final Unit main$lambda$0$16$2$0(MainKt$main$1$5$cover$1$1 paramMainKt$main$1$5$cover$1$1, FrameWindowScope paramFrameWindowScope, boolean paramBoolean) {
    // Byte code:
    //   0: aload_0
    //   1: iload_2
    //   2: aload_1
    //   3: <illegal opcode> invoke : (Lcom/aibrowser/desktop/MainKt$main$1$5$cover$1$1;ZLandroidx/compose/ui/window/FrameWindowScope;)Lkotlin/jvm/functions/Function0;
    //   8: astore_0
    //   9: invokestatic isDispatchThread : ()Z
    //   12: ifeq -> 25
    //   15: aload_0
    //   16: invokeinterface invoke : ()Ljava/lang/Object;
    //   21: pop
    //   22: goto -> 34
    //   25: aload_0
    //   26: <illegal opcode> run : (Lkotlin/jvm/functions/Function0;)Ljava/lang/Runnable;
    //   31: invokestatic invokeAndWait : (Ljava/lang/Runnable;)V
    //   34: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   37: areturn
  }
  
  private static final Unit main$lambda$0$16$10$0(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, MutableState<Boolean> paramMutableState) {
    main$lambda$0$16$9(paramMutableState, (((DesktopBrowserState)paramDesktopBrowserController.getState().getValue()).getPanel() == DesktopPanel.SETTINGS));
    paramDesktopBrowserPrivacyGate.prepareForLockOperation();
    return Unit.INSTANCE;
  }
  
  private static final DisposableEffectResult main$lambda$0$16$18$0(CompletableJob paramCompletableJob, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    return new MainKt$main$lambda$0$16$18$0$$inlined$onDispose$1(paramCompletableJob);
  }
  
  private static final DisposableEffectResult main$lambda$0$16$21$0(DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, FrameWindowScope paramFrameWindowScope, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    paramDesktopPrivacyWindowOwner.attach(Pointer.nativeValue(Native.getWindowPointer((Window)paramFrameWindowScope.getWindow())));
    return new MainKt$main$lambda$0$16$21$0$$inlined$onDispose$1(paramDesktopPrivacyWindowOwner, paramDesktopBrowserPrivacyGate);
  }
  
  private static final DisposableEffectResult main$lambda$0$16$23$0(DesktopFullscreenWindowController paramDesktopFullscreenWindowController, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    return new MainKt$main$lambda$0$16$23$0$$inlined$onDispose$1(paramDesktopFullscreenWindowController, paramLocalDesktopCrashReporter);
  }
  
  private static final void main$lambda$0$16$25$0$0(DesktopPrivacyCurtain paramDesktopPrivacyCurtain, long paramLong, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate) {
    paramDesktopPrivacyCurtain.neutralDrawn(paramLong);
    paramDesktopBrowserPrivacyGate.reconcile();
  }
  
  private static final Unit main$lambda$0$16$25$0(DesktopPrivacyCurtain paramDesktopPrivacyCurtain, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: lload_2
    //   2: aload_1
    //   3: <illegal opcode> run : (Lcom/aibrowser/desktop/DesktopPrivacyCurtain;JLcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Ljava/lang/Runnable;
    //   8: invokestatic invokeLater : (Ljava/lang/Runnable;)V
    //   11: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   14: areturn
  }
  
  private static final Unit main$lambda$0$16$26$0$0(DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, MutableState<DesktopResetUiStatus> paramMutableState) {
    main$lambda$0$16$17(paramMutableState, DesktopResetUiStatus.CONFIRMING);
    paramDesktopBrowserPrivacyGate.requestReset();
    return Unit.INSTANCE;
  }
  
  private static final Unit main$lambda$0$16$26$1$0(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate) {
    paramDesktopAppLockCoordinator.cancelReset();
    paramDesktopBrowserPrivacyGate.reconcile();
    return Unit.INSTANCE;
  }
  
  private static final Unit main$lambda$0$16$26$2$0(DesktopBrowserController paramDesktopBrowserController, CoroutineScope paramCoroutineScope, MutableState<DesktopResetUiStatus> paramMutableState, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DesktopAppLockCoordinator paramDesktopAppLockCoordinator, AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, CompletableJob paramCompletableJob, ApplicationScope paramApplicationScope, DesktopResetPermit paramDesktopResetPermit) {
    Intrinsics.checkNotNullParameter(paramDesktopResetPermit, "permit");
    if (main$lambda$0$16$16(paramMutableState) == DesktopResetUiStatus.CONFIRMING) {
      paramDesktopBrowserController.prepareDataReset$AI_Browser_desktop_app();
      main$lambda$0$16$17(paramMutableState, DesktopResetUiStatus.WORKING);
      BuildersKt.launch$default(paramCoroutineScope, null, null, new MainKt$main$1$5$11$3$1$1(paramDesktopResetPermit, paramDesktopBrowserPrivacyGate, paramDesktopAppLockCoordinator, paramAutoCloseable, paramDesktopPrivacyWindowOwner, paramDesktopBrowserController, paramLocalDesktopCrashReporter, paramCompletableJob, paramApplicationScope, paramMutableState, null), 3, null);
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit main$lambda$0$16$26$3$0(AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, DesktopBrowserController paramDesktopBrowserController, ApplicationScope paramApplicationScope) {
    paramAutoCloseable.close();
    paramDesktopPrivacyWindowOwner.close();
    paramDesktopBrowserController.close();
    paramApplicationScope.exitApplication();
    return Unit.INSTANCE;
  }
  
  private static final Unit main$lambda$0$16$26(CoordinatorDesktopAppLockActions paramCoordinatorDesktopAppLockActions, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DesktopAppLockCoordinator paramDesktopAppLockCoordinator, DesktopBrowserController paramDesktopBrowserController, CoroutineScope paramCoroutineScope, CompletableJob paramCompletableJob, AutoCloseable paramAutoCloseable, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, ApplicationScope paramApplicationScope, MutableState paramMutableState, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #11
    //   2: iload #12
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #12
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 499
    //   27: aload_0
    //   28: aload #11
    //   30: astore_0
    //   31: aload #11
    //   33: aload_1
    //   34: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   39: istore #12
    //   41: aload_0
    //   42: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   47: astore #13
    //   49: iload #12
    //   51: ifne -> 66
    //   54: aload #13
    //   56: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   59: pop
    //   60: invokestatic getEmpty : ()Ljava/lang/Object;
    //   63: if_acmpne -> 94
    //   66: astore #12
    //   68: aload_1
    //   69: aload #10
    //   71: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   76: aload #12
    //   78: swap
    //   79: astore #12
    //   81: aload_0
    //   82: aload #12
    //   84: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   89: aload #12
    //   91: goto -> 96
    //   94: aload #13
    //   96: checkcast kotlin/jvm/functions/Function0
    //   99: dup
    //   100: astore_0
    //   101: aload #11
    //   103: astore_0
    //   104: aload #11
    //   106: aload_2
    //   107: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   112: aload #11
    //   114: aload_1
    //   115: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   120: ior
    //   121: istore #12
    //   123: aload_0
    //   124: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   129: astore #13
    //   131: iload #12
    //   133: ifne -> 148
    //   136: aload #13
    //   138: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   141: pop
    //   142: invokestatic getEmpty : ()Ljava/lang/Object;
    //   145: if_acmpne -> 182
    //   148: astore #13
    //   150: astore #12
    //   152: aload_2
    //   153: aload_1
    //   154: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlin/jvm/functions/Function0;
    //   159: astore #14
    //   161: aload #12
    //   163: aload #13
    //   165: aload #14
    //   167: astore #12
    //   169: aload_0
    //   170: aload #12
    //   172: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   177: aload #12
    //   179: goto -> 184
    //   182: aload #13
    //   184: checkcast kotlin/jvm/functions/Function0
    //   187: dup
    //   188: astore_0
    //   189: aload #11
    //   191: astore_0
    //   192: aload #11
    //   194: aload_3
    //   195: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   200: aload #11
    //   202: aload #4
    //   204: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   209: ior
    //   210: aload #11
    //   212: aload_1
    //   213: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   218: ior
    //   219: aload #11
    //   221: aload #5
    //   223: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   228: ior
    //   229: aload #11
    //   231: aload_2
    //   232: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   237: ior
    //   238: aload #11
    //   240: aload #6
    //   242: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   247: ior
    //   248: aload #11
    //   250: aload #7
    //   252: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   257: ior
    //   258: aload #11
    //   260: aload #8
    //   262: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   267: ior
    //   268: aload #11
    //   270: aload #9
    //   272: invokeinterface changed : (Ljava/lang/Object;)Z
    //   277: ior
    //   278: istore #12
    //   280: aload_0
    //   281: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   286: astore #13
    //   288: iload #12
    //   290: ifne -> 305
    //   293: aload #13
    //   295: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   298: pop
    //   299: invokestatic getEmpty : ()Ljava/lang/Object;
    //   302: if_acmpne -> 356
    //   305: astore #14
    //   307: astore #13
    //   309: astore #12
    //   311: aload_3
    //   312: aload #4
    //   314: aload #10
    //   316: aload_1
    //   317: aload_2
    //   318: aload #6
    //   320: aload #7
    //   322: aload #8
    //   324: aload #5
    //   326: aload #9
    //   328: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Lkotlinx/coroutines/CompletableJob;Landroidx/compose/ui/window/ApplicationScope;)Lkotlin/jvm/functions/Function1;
    //   333: astore_1
    //   334: aload #12
    //   336: aload #13
    //   338: aload #14
    //   340: aload_1
    //   341: astore #12
    //   343: aload_0
    //   344: aload #12
    //   346: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   351: aload #12
    //   353: goto -> 358
    //   356: aload #13
    //   358: checkcast kotlin/jvm/functions/Function1
    //   361: dup
    //   362: astore_0
    //   363: aload #10
    //   365: invokestatic main$lambda$0$16$16 : (Landroidx/compose/runtime/MutableState;)Lcom/aibrowser/desktop/DesktopResetUiStatus;
    //   368: aload #11
    //   370: astore_0
    //   371: aload #11
    //   373: aload #6
    //   375: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   380: aload #11
    //   382: aload #7
    //   384: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   389: ior
    //   390: aload #11
    //   392: aload_3
    //   393: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   398: ior
    //   399: aload #11
    //   401: aload #9
    //   403: invokeinterface changed : (Ljava/lang/Object;)Z
    //   408: ior
    //   409: istore #12
    //   411: aload_0
    //   412: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   417: astore #13
    //   419: iload #12
    //   421: ifne -> 436
    //   424: aload #13
    //   426: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   429: pop
    //   430: invokestatic getEmpty : ()Ljava/lang/Object;
    //   433: if_acmpne -> 481
    //   436: astore_2
    //   437: astore_1
    //   438: astore #14
    //   440: astore #13
    //   442: astore #12
    //   444: aload #6
    //   446: aload #7
    //   448: aload_3
    //   449: aload #9
    //   451: <illegal opcode> invoke : (Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/window/ApplicationScope;)Lkotlin/jvm/functions/Function0;
    //   456: astore_3
    //   457: aload #12
    //   459: aload #13
    //   461: aload #14
    //   463: aload_1
    //   464: aload_2
    //   465: aload_3
    //   466: astore #12
    //   468: aload_0
    //   469: aload #12
    //   471: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   476: aload #12
    //   478: goto -> 483
    //   481: aload #13
    //   483: checkcast kotlin/jvm/functions/Function0
    //   486: dup
    //   487: astore_0
    //   488: aload #11
    //   490: getstatic com/aibrowser/desktop/CoordinatorDesktopAppLockActions.$stable : I
    //   493: invokestatic DesktopAppLockScreen : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopResetUiStatus;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   496: goto -> 506
    //   499: aload #11
    //   501: invokeinterface skipToGroupEnd : ()V
    //   506: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   509: areturn
  }
  
  private static final Unit main$lambda$0$16(DesktopBrowserController paramDesktopBrowserController, DesktopAppLockCoordinator paramDesktopAppLockCoordinator, DesktopPrivacyWindowOwner paramDesktopPrivacyWindowOwner, State paramState, LocalDesktopCrashReporter paramLocalDesktopCrashReporter, CoroutineScope paramCoroutineScope, WindowsUserVerification paramWindowsUserVerification, AutoCloseable paramAutoCloseable, ApplicationScope paramApplicationScope, FrameWindowScope paramFrameWindowScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #9
    //   2: ldc '$this$Window'
    //   4: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   7: iload #11
    //   9: istore #12
    //   11: iload #11
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 41
    //   19: iload #12
    //   21: aload #10
    //   23: aload #9
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #12
    //   41: aload #10
    //   43: iload #12
    //   45: bipush #19
    //   47: iand
    //   48: bipush #18
    //   50: if_icmpeq -> 57
    //   53: iconst_1
    //   54: goto -> 58
    //   57: iconst_0
    //   58: iload #12
    //   60: iconst_1
    //   61: iand
    //   62: invokeinterface shouldExecute : (ZI)Z
    //   67: ifeq -> 2209
    //   70: aload #9
    //   72: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   77: astore #13
    //   79: aload #10
    //   81: astore #14
    //   83: aload #10
    //   85: aload #13
    //   87: invokeinterface changed : (Ljava/lang/Object;)Z
    //   92: istore #15
    //   94: aload #14
    //   96: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   101: astore #17
    //   103: iload #15
    //   105: ifne -> 120
    //   108: aload #17
    //   110: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   113: pop
    //   114: invokestatic getEmpty : ()Ljava/lang/Object;
    //   117: if_acmpne -> 165
    //   120: new com/aibrowser/desktop/DesktopFullscreenWindowController
    //   123: dup
    //   124: new com/aibrowser/desktop/WindowsFullscreenWindow
    //   127: dup
    //   128: aload #9
    //   130: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   135: checkcast java/awt/Frame
    //   138: aconst_null
    //   139: iconst_2
    //   140: invokespecial <init> : (Ljava/awt/Frame;Lcom/sun/jna/platform/win32/User32;I)V
    //   143: checkcast com/aibrowser/desktop/FullscreenWindow
    //   146: invokespecial <init> : (Lcom/aibrowser/desktop/FullscreenWindow;)V
    //   149: astore #20
    //   151: aload #14
    //   153: aload #20
    //   155: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   160: aload #20
    //   162: goto -> 167
    //   165: aload #17
    //   167: checkcast com/aibrowser/desktop/DesktopFullscreenWindowController
    //   170: dup
    //   171: astore #13
    //   173: astore #11
    //   175: aload #9
    //   177: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   182: astore #13
    //   184: aload #10
    //   186: astore #15
    //   188: aload #10
    //   190: aload #13
    //   192: invokeinterface changed : (Ljava/lang/Object;)Z
    //   197: istore #16
    //   199: aload #15
    //   201: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   206: astore #18
    //   208: iload #16
    //   210: ifne -> 225
    //   213: aload #18
    //   215: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   218: pop
    //   219: invokestatic getEmpty : ()Ljava/lang/Object;
    //   222: if_acmpne -> 273
    //   225: new com/aibrowser/desktop/MainKt$main$1$5$cover$1$1
    //   228: dup
    //   229: invokespecial <init> : ()V
    //   232: dup
    //   233: astore #21
    //   235: astore #20
    //   237: aload #9
    //   239: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   244: invokevirtual getRootPane : ()Ljavax/swing/JRootPane;
    //   247: aload #20
    //   249: checkcast java/awt/Component
    //   252: invokevirtual setGlassPane : (Ljava/awt/Component;)V
    //   255: aload #21
    //   257: astore #23
    //   259: aload #15
    //   261: aload #23
    //   263: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   268: aload #23
    //   270: goto -> 275
    //   273: aload #18
    //   275: checkcast com/aibrowser/desktop/MainKt$main$1$5$cover$1$1
    //   278: dup
    //   279: astore #14
    //   281: astore #13
    //   283: aload #9
    //   285: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   290: astore #14
    //   292: aload #10
    //   294: astore #16
    //   296: aload #10
    //   298: aload #14
    //   300: invokeinterface changed : (Ljava/lang/Object;)Z
    //   305: istore #17
    //   307: aload #16
    //   309: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   314: astore #19
    //   316: iload #17
    //   318: ifne -> 333
    //   321: aload #19
    //   323: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   326: pop
    //   327: invokestatic getEmpty : ()Ljava/lang/Object;
    //   330: if_acmpne -> 365
    //   333: new com/aibrowser/desktop/DesktopPrivacyCurtain
    //   336: dup
    //   337: aload #13
    //   339: aload #9
    //   341: <illegal opcode> invoke : (Lcom/aibrowser/desktop/MainKt$main$1$5$cover$1$1;Landroidx/compose/ui/window/FrameWindowScope;)Lkotlin/jvm/functions/Function1;
    //   346: invokespecial <init> : (Lkotlin/jvm/functions/Function1;)V
    //   349: astore #20
    //   351: aload #16
    //   353: aload #20
    //   355: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   360: aload #20
    //   362: goto -> 367
    //   365: aload #19
    //   367: checkcast com/aibrowser/desktop/DesktopPrivacyCurtain
    //   370: dup
    //   371: astore #15
    //   373: astore #13
    //   375: aload #9
    //   377: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   382: astore #15
    //   384: aload #10
    //   386: astore #17
    //   388: aload #10
    //   390: aload #15
    //   392: invokeinterface changed : (Ljava/lang/Object;)Z
    //   397: aload #10
    //   399: aload_0
    //   400: invokeinterface changed : (Ljava/lang/Object;)Z
    //   405: ior
    //   406: aload #10
    //   408: aload_1
    //   409: invokeinterface changed : (Ljava/lang/Object;)Z
    //   414: ior
    //   415: istore #18
    //   417: aload #17
    //   419: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   424: astore #20
    //   426: iload #18
    //   428: ifne -> 443
    //   431: aload #20
    //   433: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   436: pop
    //   437: invokestatic getEmpty : ()Ljava/lang/Object;
    //   440: if_acmpne -> 484
    //   443: new com/aibrowser/desktop/DesktopBrowserPrivacyGate
    //   446: dup
    //   447: aload_1
    //   448: new com/aibrowser/desktop/MainKt$main$1$5$gate$1$1
    //   451: dup
    //   452: aload_0
    //   453: aload #11
    //   455: aload #13
    //   457: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopFullscreenWindowController;Lcom/aibrowser/desktop/DesktopPrivacyCurtain;)V
    //   460: checkcast com/aibrowser/desktop/DesktopPrivacyTarget
    //   463: aload #5
    //   465: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/DesktopPrivacyTarget;Lkotlinx/coroutines/CoroutineScope;)V
    //   468: astore #22
    //   470: aload #17
    //   472: aload #22
    //   474: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   479: aload #22
    //   481: goto -> 486
    //   484: aload #20
    //   486: checkcast com/aibrowser/desktop/DesktopBrowserPrivacyGate
    //   489: dup
    //   490: astore #16
    //   492: dup
    //   493: astore #14
    //   495: invokevirtual getRevealed : ()Lkotlinx/coroutines/flow/StateFlow;
    //   498: aconst_null
    //   499: aload #10
    //   501: iconst_0
    //   502: iconst_1
    //   503: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   506: astore #15
    //   508: aload #10
    //   510: dup
    //   511: astore #18
    //   513: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   518: dup
    //   519: astore #21
    //   521: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   524: pop
    //   525: invokestatic getEmpty : ()Ljava/lang/Object;
    //   528: if_acmpne -> 571
    //   531: aload #5
    //   533: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
    //   538: getstatic kotlinx/coroutines/Job.Key : Lkotlinx/coroutines/Job$Key;
    //   541: checkcast kotlin/coroutines/CoroutineContext$Key
    //   544: invokeinterface get : (Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    //   549: checkcast kotlinx/coroutines/Job
    //   552: invokestatic SupervisorJob : (Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/CompletableJob;
    //   555: astore #23
    //   557: aload #18
    //   559: aload #23
    //   561: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   566: aload #23
    //   568: goto -> 573
    //   571: aload #21
    //   573: checkcast kotlinx/coroutines/CompletableJob
    //   576: dup
    //   577: astore #17
    //   579: astore #16
    //   581: aload #10
    //   583: dup
    //   584: astore #19
    //   586: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   591: dup
    //   592: astore #20
    //   594: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   597: pop
    //   598: invokestatic getEmpty : ()Ljava/lang/Object;
    //   601: if_acmpne -> 640
    //   604: aload #5
    //   606: invokeinterface getCoroutineContext : ()Lkotlin/coroutines/CoroutineContext;
    //   611: aload #16
    //   613: checkcast kotlin/coroutines/CoroutineContext
    //   616: invokeinterface plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    //   621: invokestatic CoroutineScope : (Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;
    //   624: astore #18
    //   626: aload #19
    //   628: aload #18
    //   630: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   635: aload #18
    //   637: goto -> 642
    //   640: aload #20
    //   642: checkcast kotlinx/coroutines/CoroutineScope
    //   645: dup
    //   646: astore #18
    //   648: astore #17
    //   650: aload #10
    //   652: dup
    //   653: astore #20
    //   655: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   660: dup
    //   661: astore #22
    //   663: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   666: pop
    //   667: invokestatic getEmpty : ()Ljava/lang/Object;
    //   670: if_acmpne -> 698
    //   673: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   676: aconst_null
    //   677: iconst_2
    //   678: aconst_null
    //   679: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   682: astore #18
    //   684: aload #20
    //   686: aload #18
    //   688: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   693: aload #18
    //   695: goto -> 700
    //   698: aload #22
    //   700: checkcast androidx/compose/runtime/MutableState
    //   703: dup
    //   704: astore #19
    //   706: astore #18
    //   708: aload #10
    //   710: astore #21
    //   712: aload #10
    //   714: aload #14
    //   716: invokeinterface changed : (Ljava/lang/Object;)Z
    //   721: istore #20
    //   723: aload #21
    //   725: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   730: astore #23
    //   732: iload #20
    //   734: ifne -> 749
    //   737: aload #23
    //   739: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   742: pop
    //   743: invokestatic getEmpty : ()Ljava/lang/Object;
    //   746: if_acmpne -> 802
    //   749: new com/aibrowser/desktop/CoordinatorDesktopAppLockActions
    //   752: dup
    //   753: aload_1
    //   754: aload #6
    //   756: checkcast com/aibrowser/desktop/security/DesktopPlatformQuickUnlock
    //   759: aload #17
    //   761: aload_0
    //   762: aload #14
    //   764: aload #18
    //   766: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
    //   771: new com/aibrowser/desktop/MainKt$main$1$5$lockActions$1$2
    //   774: dup
    //   775: aload #14
    //   777: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
    //   780: checkcast kotlin/jvm/functions/Function0
    //   783: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    //   786: astore #6
    //   788: aload #21
    //   790: aload #6
    //   792: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   797: aload #6
    //   799: goto -> 804
    //   802: aload #23
    //   804: checkcast com/aibrowser/desktop/CoordinatorDesktopAppLockActions
    //   807: dup
    //   808: astore #20
    //   810: astore #19
    //   812: aload_1
    //   813: invokevirtual getState : ()Lkotlinx/coroutines/flow/StateFlow;
    //   816: aconst_null
    //   817: aload #10
    //   819: iconst_0
    //   820: iconst_1
    //   821: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   824: astore #20
    //   826: aload #19
    //   828: invokevirtual getFeedback : ()Lkotlinx/coroutines/flow/StateFlow;
    //   831: aconst_null
    //   832: aload #10
    //   834: iconst_0
    //   835: iconst_1
    //   836: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   839: astore #21
    //   841: aload #20
    //   843: invokestatic main$lambda$0$16$11 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/security/DesktopAppLockState;
    //   846: aload #10
    //   848: astore #22
    //   850: aload #10
    //   852: aload #20
    //   854: invokeinterface changed : (Ljava/lang/Object;)Z
    //   859: aload #10
    //   861: aload #19
    //   863: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   868: ior
    //   869: istore #23
    //   871: aload #22
    //   873: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   878: astore #6
    //   880: iload #23
    //   882: ifne -> 897
    //   885: aload #6
    //   887: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   890: pop
    //   891: invokestatic getEmpty : ()Ljava/lang/Object;
    //   894: if_acmpne -> 935
    //   897: astore #6
    //   899: new com/aibrowser/desktop/MainKt$main$1$5$1$1
    //   902: dup
    //   903: aload #19
    //   905: aload #20
    //   907: aload #18
    //   909: aconst_null
    //   910: invokespecial <init> : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    //   913: checkcast kotlin/jvm/functions/Function2
    //   916: aload #6
    //   918: swap
    //   919: astore #6
    //   921: aload #22
    //   923: aload #6
    //   925: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   930: aload #6
    //   932: goto -> 937
    //   935: aload #6
    //   937: checkcast kotlin/jvm/functions/Function2
    //   940: dup
    //   941: astore #20
    //   943: aload #10
    //   945: iconst_0
    //   946: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   949: aload #15
    //   951: invokestatic main$lambda$0$16$4 : (Landroidx/compose/runtime/State;)Z
    //   954: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   957: aload #18
    //   959: invokestatic main$lambda$0$16$8 : (Landroidx/compose/runtime/MutableState;)Z
    //   962: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   965: aload #21
    //   967: dup
    //   968: astore #6
    //   970: dup
    //   971: astore #6
    //   973: invokeinterface getValue : ()Ljava/lang/Object;
    //   978: checkcast com/aibrowser/desktop/DesktopLockFeedback
    //   981: dup
    //   982: ifnull -> 994
    //   985: invokevirtual getSequence : ()J
    //   988: invokestatic valueOf : (J)Ljava/lang/Long;
    //   991: goto -> 996
    //   994: pop
    //   995: aconst_null
    //   996: aload #10
    //   998: astore #22
    //   1000: aload #10
    //   1002: aload #15
    //   1004: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1009: aload #10
    //   1011: aload_0
    //   1012: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1017: ior
    //   1018: istore #23
    //   1020: aload #22
    //   1022: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1027: astore #6
    //   1029: iload #23
    //   1031: ifne -> 1046
    //   1034: aload #6
    //   1036: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1039: pop
    //   1040: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1043: if_acmpne -> 1094
    //   1046: astore #36
    //   1048: astore #17
    //   1050: astore #6
    //   1052: new com/aibrowser/desktop/MainKt$main$1$5$2$1
    //   1055: dup
    //   1056: aload_0
    //   1057: aload #15
    //   1059: aload #18
    //   1061: aconst_null
    //   1062: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    //   1065: checkcast kotlin/jvm/functions/Function2
    //   1068: astore #37
    //   1070: aload #6
    //   1072: aload #17
    //   1074: aload #36
    //   1076: aload #37
    //   1078: astore #6
    //   1080: aload #22
    //   1082: aload #6
    //   1084: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1089: aload #6
    //   1091: goto -> 1096
    //   1094: aload #6
    //   1096: checkcast kotlin/jvm/functions/Function2
    //   1099: dup
    //   1100: astore #20
    //   1102: aload #10
    //   1104: iconst_0
    //   1105: invokestatic LaunchedEffect : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1108: aload #10
    //   1110: dup
    //   1111: astore #23
    //   1113: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1118: dup
    //   1119: astore #6
    //   1121: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1124: pop
    //   1125: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1128: if_acmpne -> 1156
    //   1131: getstatic com/aibrowser/desktop/DesktopResetUiStatus.CONFIRMING : Lcom/aibrowser/desktop/DesktopResetUiStatus;
    //   1134: aconst_null
    //   1135: iconst_2
    //   1136: aconst_null
    //   1137: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   1140: astore #6
    //   1142: aload #23
    //   1144: aload #6
    //   1146: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1151: aload #6
    //   1153: goto -> 1158
    //   1156: aload #6
    //   1158: checkcast androidx/compose/runtime/MutableState
    //   1161: dup
    //   1162: astore #22
    //   1164: astore #20
    //   1166: aload #16
    //   1168: aload #10
    //   1170: astore #23
    //   1172: aload #10
    //   1174: aload #16
    //   1176: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1181: istore #18
    //   1183: aload #23
    //   1185: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1190: astore #6
    //   1192: iload #18
    //   1194: ifne -> 1209
    //   1197: aload #6
    //   1199: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1202: pop
    //   1203: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1206: if_acmpne -> 1237
    //   1209: astore #6
    //   1211: aload #16
    //   1213: <illegal opcode> invoke : (Lkotlinx/coroutines/CompletableJob;)Lkotlin/jvm/functions/Function1;
    //   1218: aload #6
    //   1220: swap
    //   1221: astore #6
    //   1223: aload #23
    //   1225: aload #6
    //   1227: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1232: aload #6
    //   1234: goto -> 1239
    //   1237: aload #6
    //   1239: checkcast kotlin/jvm/functions/Function1
    //   1242: dup
    //   1243: astore #22
    //   1245: aload #10
    //   1247: iconst_0
    //   1248: invokestatic DisposableEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1251: invokestatic getLocalWindowInfo : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   1254: checkcast androidx/compose/runtime/CompositionLocal
    //   1257: astore #23
    //   1259: aload #10
    //   1261: dup
    //   1262: astore #18
    //   1264: aload #23
    //   1266: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   1271: dup
    //   1272: astore #17
    //   1274: checkcast androidx/compose/ui/platform/WindowInfo
    //   1277: invokeinterface isWindowFocused : ()Z
    //   1282: dup
    //   1283: istore #22
    //   1285: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1288: aload #10
    //   1290: astore #18
    //   1292: aload #10
    //   1294: iload #22
    //   1296: invokeinterface changed : (Z)Z
    //   1301: aload #10
    //   1303: aload #19
    //   1305: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1310: ior
    //   1311: istore #6
    //   1313: aload #18
    //   1315: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1320: astore #17
    //   1322: iload #6
    //   1324: ifne -> 1339
    //   1327: aload #17
    //   1329: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1332: pop
    //   1333: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1336: if_acmpne -> 1375
    //   1339: astore #6
    //   1341: new com/aibrowser/desktop/MainKt$main$1$5$4$1
    //   1344: dup
    //   1345: iload #22
    //   1347: aload #19
    //   1349: aconst_null
    //   1350: invokespecial <init> : (ZLcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lkotlin/coroutines/Continuation;)V
    //   1353: checkcast kotlin/jvm/functions/Function2
    //   1356: aload #6
    //   1358: swap
    //   1359: astore #6
    //   1361: aload #18
    //   1363: aload #6
    //   1365: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1370: aload #6
    //   1372: goto -> 1377
    //   1375: aload #17
    //   1377: checkcast kotlin/jvm/functions/Function2
    //   1380: dup
    //   1381: astore #23
    //   1383: aload #10
    //   1385: iconst_0
    //   1386: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1389: aload #14
    //   1391: aload #10
    //   1393: astore #18
    //   1395: aload #10
    //   1397: aload #14
    //   1399: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1404: istore #6
    //   1406: aload #18
    //   1408: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1413: astore #17
    //   1415: iload #6
    //   1417: ifne -> 1432
    //   1420: aload #17
    //   1422: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1425: pop
    //   1426: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1429: if_acmpne -> 1466
    //   1432: astore #6
    //   1434: new com/aibrowser/desktop/MainKt$main$1$5$5$1
    //   1437: dup
    //   1438: aload #14
    //   1440: aconst_null
    //   1441: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lkotlin/coroutines/Continuation;)V
    //   1444: checkcast kotlin/jvm/functions/Function2
    //   1447: aload #6
    //   1449: swap
    //   1450: astore #6
    //   1452: aload #18
    //   1454: aload #6
    //   1456: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1461: aload #6
    //   1463: goto -> 1468
    //   1466: aload #17
    //   1468: checkcast kotlin/jvm/functions/Function2
    //   1471: dup
    //   1472: astore #23
    //   1474: aload #10
    //   1476: iconst_0
    //   1477: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1480: aload #15
    //   1482: invokestatic main$lambda$0$16$4 : (Landroidx/compose/runtime/State;)Z
    //   1485: ifeq -> 1516
    //   1488: aload #10
    //   1490: ldc -1699899946
    //   1492: invokeinterface startReplaceGroup : (I)V
    //   1497: aload_0
    //   1498: aload #10
    //   1500: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   1503: invokestatic InstallGameKeyDispatcher : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   1506: aload #10
    //   1508: invokeinterface endReplaceGroup : ()V
    //   1513: goto -> 1532
    //   1516: aload #10
    //   1518: ldc -1157256176
    //   1520: invokeinterface startReplaceGroup : (I)V
    //   1525: aload #10
    //   1527: invokeinterface endReplaceGroup : ()V
    //   1532: aload #9
    //   1534: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   1539: aload #14
    //   1541: aload #10
    //   1543: astore #18
    //   1545: aload #10
    //   1547: aload_2
    //   1548: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1553: iload #12
    //   1555: bipush #14
    //   1557: iand
    //   1558: iconst_4
    //   1559: if_icmpne -> 1566
    //   1562: iconst_1
    //   1563: goto -> 1567
    //   1566: iconst_0
    //   1567: ior
    //   1568: aload #10
    //   1570: aload #14
    //   1572: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1577: ior
    //   1578: istore #6
    //   1580: aload #18
    //   1582: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1587: astore #17
    //   1589: iload #6
    //   1591: ifne -> 1606
    //   1594: aload #17
    //   1596: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1599: pop
    //   1600: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1603: if_acmpne -> 1644
    //   1606: astore #17
    //   1608: astore #6
    //   1610: aload_2
    //   1611: aload #9
    //   1613: aload #14
    //   1615: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Landroidx/compose/ui/window/FrameWindowScope;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlin/jvm/functions/Function1;
    //   1620: astore #36
    //   1622: aload #6
    //   1624: aload #17
    //   1626: aload #36
    //   1628: astore #6
    //   1630: aload #18
    //   1632: aload #6
    //   1634: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1639: aload #6
    //   1641: goto -> 1646
    //   1644: aload #17
    //   1646: checkcast kotlin/jvm/functions/Function1
    //   1649: dup
    //   1650: astore #23
    //   1652: aload #10
    //   1654: getstatic androidx/compose/ui/awt/ComposeWindow.$stable : I
    //   1657: invokestatic DisposableEffect : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1660: aload_3
    //   1661: invokestatic main$lambda$0$12 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   1664: invokevirtual getWindowFullscreen : ()Z
    //   1667: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   1670: aload #11
    //   1672: aload #10
    //   1674: astore #18
    //   1676: aload #10
    //   1678: aload_0
    //   1679: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1684: aload #10
    //   1686: aload #11
    //   1688: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1693: ior
    //   1694: aload #10
    //   1696: aload_3
    //   1697: invokeinterface changed : (Ljava/lang/Object;)Z
    //   1702: ior
    //   1703: aload #10
    //   1705: aload #4
    //   1707: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1712: ior
    //   1713: istore #6
    //   1715: aload #18
    //   1717: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1722: astore #17
    //   1724: iload #6
    //   1726: ifne -> 1741
    //   1729: aload #17
    //   1731: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1734: pop
    //   1735: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1738: if_acmpne -> 1786
    //   1741: astore #17
    //   1743: astore #6
    //   1745: new com/aibrowser/desktop/MainKt$main$1$5$7$1
    //   1748: dup
    //   1749: aload_0
    //   1750: aload #11
    //   1752: aload_3
    //   1753: aload #4
    //   1755: aconst_null
    //   1756: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopFullscreenWindowController;Landroidx/compose/runtime/State;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Lkotlin/coroutines/Continuation;)V
    //   1759: checkcast kotlin/jvm/functions/Function2
    //   1762: astore #36
    //   1764: aload #6
    //   1766: aload #17
    //   1768: aload #36
    //   1770: astore #6
    //   1772: aload #18
    //   1774: aload #6
    //   1776: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1781: aload #6
    //   1783: goto -> 1788
    //   1786: aload #17
    //   1788: checkcast kotlin/jvm/functions/Function2
    //   1791: dup
    //   1792: astore #23
    //   1794: aload #10
    //   1796: getstatic com/aibrowser/desktop/DesktopFullscreenWindowController.$stable : I
    //   1799: iconst_3
    //   1800: ishl
    //   1801: invokestatic LaunchedEffect : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   1804: aload #11
    //   1806: aload #10
    //   1808: astore #18
    //   1810: aload #10
    //   1812: aload #11
    //   1814: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1819: aload #10
    //   1821: aload #4
    //   1823: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1828: ior
    //   1829: istore #6
    //   1831: aload #18
    //   1833: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1838: astore #17
    //   1840: iload #6
    //   1842: ifne -> 1857
    //   1845: aload #17
    //   1847: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1850: pop
    //   1851: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1854: if_acmpne -> 1887
    //   1857: astore #6
    //   1859: aload #11
    //   1861: aload #4
    //   1863: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopFullscreenWindowController;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;)Lkotlin/jvm/functions/Function1;
    //   1868: aload #6
    //   1870: swap
    //   1871: astore #6
    //   1873: aload #18
    //   1875: aload #6
    //   1877: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1882: aload #6
    //   1884: goto -> 1889
    //   1887: aload #17
    //   1889: checkcast kotlin/jvm/functions/Function1
    //   1892: dup
    //   1893: astore #23
    //   1895: aload #10
    //   1897: getstatic com/aibrowser/desktop/DesktopFullscreenWindowController.$stable : I
    //   1900: invokestatic DisposableEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1903: aload #9
    //   1905: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   1910: aload #10
    //   1912: astore #18
    //   1914: iload #12
    //   1916: bipush #14
    //   1918: iand
    //   1919: iconst_4
    //   1920: if_icmpne -> 1927
    //   1923: iconst_1
    //   1924: goto -> 1928
    //   1927: iconst_0
    //   1928: istore #6
    //   1930: aload #18
    //   1932: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1937: astore #17
    //   1939: iload #6
    //   1941: ifne -> 1956
    //   1944: aload #17
    //   1946: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1949: pop
    //   1950: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1953: if_acmpne -> 1990
    //   1956: astore #6
    //   1958: new com/aibrowser/desktop/MainKt$main$1$5$9$1
    //   1961: dup
    //   1962: aload #9
    //   1964: aconst_null
    //   1965: invokespecial <init> : (Landroidx/compose/ui/window/FrameWindowScope;Lkotlin/coroutines/Continuation;)V
    //   1968: checkcast kotlin/jvm/functions/Function2
    //   1971: aload #6
    //   1973: swap
    //   1974: astore #6
    //   1976: aload #18
    //   1978: aload #6
    //   1980: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1985: aload #6
    //   1987: goto -> 1992
    //   1990: aload #17
    //   1992: checkcast kotlin/jvm/functions/Function2
    //   1995: dup
    //   1996: astore #23
    //   1998: aload #10
    //   2000: getstatic androidx/compose/ui/awt/ComposeWindow.$stable : I
    //   2003: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   2006: aload #14
    //   2008: aload_0
    //   2009: aload #9
    //   2011: invokeinterface getWindow : ()Landroidx/compose/ui/awt/ComposeWindow;
    //   2016: checkcast java/awt/Window
    //   2019: aload #10
    //   2021: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   2024: iconst_3
    //   2025: ishl
    //   2026: getstatic androidx/compose/ui/awt/ComposeWindow.$stable : I
    //   2029: bipush #6
    //   2031: ishl
    //   2032: ior
    //   2033: invokestatic InstallWindowLifecycle : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/DesktopBrowserController;Ljava/awt/Window;Landroidx/compose/runtime/Composer;I)V
    //   2036: aload_0
    //   2037: aload #15
    //   2039: invokestatic main$lambda$0$16$4 : (Landroidx/compose/runtime/State;)Z
    //   2042: aload #13
    //   2044: invokevirtual getEpoch : ()J
    //   2047: aload #10
    //   2049: astore #18
    //   2051: aload #10
    //   2053: aload #13
    //   2055: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2060: aload #10
    //   2062: aload #14
    //   2064: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2069: ior
    //   2070: istore #6
    //   2072: aload #18
    //   2074: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2079: astore #17
    //   2081: iload #6
    //   2083: ifne -> 2098
    //   2086: aload #17
    //   2088: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2091: pop
    //   2092: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2095: if_acmpne -> 2137
    //   2098: lstore #36
    //   2100: istore #17
    //   2102: astore #6
    //   2104: aload #13
    //   2106: aload #14
    //   2108: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivacyCurtain;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlin/jvm/functions/Function1;
    //   2113: astore_3
    //   2114: aload #6
    //   2116: iload #17
    //   2118: lload #36
    //   2120: aload_3
    //   2121: astore #6
    //   2123: aload #18
    //   2125: aload #6
    //   2127: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2132: aload #6
    //   2134: goto -> 2139
    //   2137: aload #17
    //   2139: checkcast kotlin/jvm/functions/Function1
    //   2142: dup
    //   2143: astore #23
    //   2145: aload #19
    //   2147: checkcast com/aibrowser/desktop/DesktopAppLockSettingsActions
    //   2150: ldc -1234466835
    //   2152: iconst_1
    //   2153: aload #19
    //   2155: aload #14
    //   2157: aload_1
    //   2158: aload_0
    //   2159: aload #5
    //   2161: aload #16
    //   2163: aload #7
    //   2165: aload_2
    //   2166: aload #4
    //   2168: aload #8
    //   2170: aload #20
    //   2172: <illegal opcode> invoke : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/DesktopBrowserController;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CompletableJob;Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Landroidx/compose/ui/window/ApplicationScope;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function2;
    //   2177: aload #10
    //   2179: bipush #54
    //   2181: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   2184: checkcast kotlin/jvm/functions/Function2
    //   2187: aload #10
    //   2189: ldc 196608
    //   2191: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   2194: ior
    //   2195: getstatic com/aibrowser/desktop/CoordinatorDesktopAppLockActions.$stable : I
    //   2198: bipush #12
    //   2200: ishl
    //   2201: ior
    //   2202: iconst_0
    //   2203: invokestatic DesktopBrowserApp : (Lcom/aibrowser/desktop/DesktopBrowserController;ZJLkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   2206: goto -> 2216
    //   2209: aload #10
    //   2211: invokeinterface skipToGroupEnd : ()V
    //   2216: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   2219: areturn
  }
  
  private static final Unit main$lambda$0(String[] paramArrayOfString, ApplicationScope paramApplicationScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc '$this$application'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: iload_3
    //   7: istore #4
    //   9: iload_3
    //   10: bipush #6
    //   12: iand
    //   13: ifne -> 36
    //   16: iload #4
    //   18: aload_2
    //   19: aload_1
    //   20: invokeinterface changed : (Ljava/lang/Object;)Z
    //   25: ifeq -> 32
    //   28: iconst_4
    //   29: goto -> 33
    //   32: iconst_2
    //   33: ior
    //   34: istore #4
    //   36: aload_2
    //   37: iload #4
    //   39: bipush #19
    //   41: iand
    //   42: bipush #18
    //   44: if_icmpeq -> 51
    //   47: iconst_1
    //   48: goto -> 52
    //   51: iconst_0
    //   52: iload #4
    //   54: iconst_1
    //   55: iand
    //   56: invokeinterface shouldExecute : (ZI)Z
    //   61: ifeq -> 1573
    //   64: aload_2
    //   65: dup
    //   66: astore #6
    //   68: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   73: dup
    //   74: astore #8
    //   76: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   79: pop
    //   80: invokestatic getEmpty : ()Ljava/lang/Object;
    //   83: if_acmpne -> 110
    //   86: getstatic com/aibrowser/desktop/engine/DesktopRendererLaunchPolicy.Companion : Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy$Companion;
    //   89: pop
    //   90: aload_0
    //   91: invokestatic parse : ([Ljava/lang/String;)Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;
    //   94: astore #11
    //   96: aload #6
    //   98: aload #11
    //   100: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   105: aload #11
    //   107: goto -> 112
    //   110: aload #8
    //   112: checkcast com/aibrowser/desktop/engine/DesktopRendererLaunchPolicy
    //   115: dup
    //   116: astore #5
    //   118: astore_3
    //   119: aload_0
    //   120: astore_0
    //   121: iconst_0
    //   122: istore #8
    //   124: aload_0
    //   125: arraylength
    //   126: istore #9
    //   128: iload #8
    //   130: iload #9
    //   132: if_icmpge -> 167
    //   135: aload_0
    //   136: iload #8
    //   138: aaload
    //   139: dup
    //   140: astore #10
    //   142: dup
    //   143: astore #11
    //   145: ldc '--web-app='
    //   147: iconst_0
    //   148: iconst_2
    //   149: aconst_null
    //   150: invokestatic startsWith$default : (Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z
    //   153: ifeq -> 161
    //   156: aload #10
    //   158: goto -> 168
    //   161: iinc #8, 1
    //   164: goto -> 128
    //   167: aconst_null
    //   168: dup
    //   169: astore #6
    //   171: ifnull -> 211
    //   174: aload #6
    //   176: ldc '--web-app='
    //   178: checkcast java/lang/CharSequence
    //   181: invokestatic removePrefix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   184: dup
    //   185: astore_0
    //   186: ifnull -> 211
    //   189: aload_0
    //   190: astore #7
    //   192: getstatic com/aibrowser/desktop/device/DesktopWebAppLaunch.INSTANCE : Lcom/aibrowser/desktop/device/DesktopWebAppLaunch;
    //   195: astore #8
    //   197: aload #7
    //   199: astore #9
    //   201: aload #8
    //   203: aload #9
    //   205: invokevirtual decode : (Ljava/lang/String;)Ljava/lang/String;
    //   208: goto -> 212
    //   211: aconst_null
    //   212: astore #5
    //   214: aload_2
    //   215: dup
    //   216: astore #7
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: dup
    //   224: astore #10
    //   226: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   229: pop
    //   230: invokestatic getEmpty : ()Ljava/lang/Object;
    //   233: if_acmpne -> 261
    //   236: new com/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter
    //   239: dup
    //   240: aconst_null
    //   241: iconst_1
    //   242: invokespecial <init> : (Ljava/nio/file/Path;I)V
    //   245: astore #12
    //   247: aload #7
    //   249: aload #12
    //   251: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   256: aload #12
    //   258: goto -> 263
    //   261: aload #10
    //   263: checkcast com/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter
    //   266: dup
    //   267: astore_0
    //   268: astore #6
    //   270: aload_2
    //   271: dup
    //   272: astore #8
    //   274: astore #11
    //   276: aload #8
    //   278: dup
    //   279: astore #12
    //   281: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   286: dup
    //   287: astore #15
    //   289: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   292: pop
    //   293: invokestatic getEmpty : ()Ljava/lang/Object;
    //   296: if_acmpne -> 326
    //   299: getstatic kotlin/coroutines/EmptyCoroutineContext.INSTANCE : Lkotlin/coroutines/EmptyCoroutineContext;
    //   302: checkcast kotlin/coroutines/CoroutineContext
    //   305: aload #11
    //   307: invokestatic createCompositionCoroutineScope : (Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;)Lkotlinx/coroutines/CoroutineScope;
    //   310: astore #18
    //   312: aload #12
    //   314: aload #18
    //   316: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   321: aload #18
    //   323: goto -> 328
    //   326: aload #15
    //   328: checkcast kotlinx/coroutines/CoroutineScope
    //   331: dup
    //   332: astore #8
    //   334: dup
    //   335: astore #8
    //   337: astore_0
    //   338: aload_2
    //   339: dup
    //   340: astore #9
    //   342: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   347: dup
    //   348: astore #12
    //   350: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   353: pop
    //   354: invokestatic getEmpty : ()Ljava/lang/Object;
    //   357: if_acmpne -> 389
    //   360: new com/aibrowser/desktop/DesktopPrivacyWindowOwner
    //   363: dup
    //   364: getstatic com/aibrowser/desktop/security/DesktopNativeVerificationWindowFacts.INSTANCE : Lcom/aibrowser/desktop/security/DesktopNativeVerificationWindowFacts;
    //   367: checkcast com/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts
    //   370: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;)V
    //   373: astore #14
    //   375: aload #9
    //   377: aload #14
    //   379: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   384: aload #14
    //   386: goto -> 391
    //   389: aload #12
    //   391: checkcast com/aibrowser/desktop/DesktopPrivacyWindowOwner
    //   394: dup
    //   395: astore #8
    //   397: astore #7
    //   399: aload_2
    //   400: dup
    //   401: astore #10
    //   403: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   408: dup
    //   409: astore #13
    //   411: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   414: pop
    //   415: invokestatic getEmpty : ()Ljava/lang/Object;
    //   418: if_acmpne -> 442
    //   421: <illegal opcode> nowMillis : ()Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;
    //   426: astore #15
    //   428: aload #10
    //   430: aload #15
    //   432: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   437: aload #15
    //   439: goto -> 444
    //   442: aload #13
    //   444: checkcast com/aibrowser/desktop/security/DesktopAppLockMonotonicClock
    //   447: dup
    //   448: astore #9
    //   450: astore #8
    //   452: aload_2
    //   453: dup
    //   454: astore #11
    //   456: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   461: dup
    //   462: astore #14
    //   464: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   467: pop
    //   468: invokestatic getEmpty : ()Ljava/lang/Object;
    //   471: if_acmpne -> 500
    //   474: new com/aibrowser/desktop/security/DesktopOwnedDialogGuard
    //   477: dup
    //   478: aload #8
    //   480: aload_0
    //   481: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;Lkotlinx/coroutines/CoroutineScope;)V
    //   484: astore #17
    //   486: aload #11
    //   488: aload #17
    //   490: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   495: aload #17
    //   497: goto -> 502
    //   500: aload #14
    //   502: checkcast com/aibrowser/desktop/security/DesktopOwnedDialogGuard
    //   505: dup
    //   506: astore #10
    //   508: astore #9
    //   510: aload_2
    //   511: dup
    //   512: astore #12
    //   514: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   519: dup
    //   520: astore #15
    //   522: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   525: pop
    //   526: invokestatic getEmpty : ()Ljava/lang/Object;
    //   529: if_acmpne -> 562
    //   532: new com/aibrowser/desktop/security/WindowsUserVerification
    //   535: dup
    //   536: aload #9
    //   538: aload #7
    //   540: checkcast com/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider
    //   543: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;)V
    //   546: astore #18
    //   548: aload #12
    //   550: aload #18
    //   552: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   557: aload #18
    //   559: goto -> 564
    //   562: aload #15
    //   564: checkcast com/aibrowser/desktop/security/WindowsUserVerification
    //   567: dup
    //   568: astore #11
    //   570: astore #10
    //   572: aload_2
    //   573: dup
    //   574: astore #13
    //   576: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   581: dup
    //   582: astore #16
    //   584: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   587: pop
    //   588: invokestatic getEmpty : ()Ljava/lang/Object;
    //   591: if_acmpne -> 619
    //   594: new com/aibrowser/desktop/storage/DesktopProfileStore
    //   597: dup
    //   598: aconst_null
    //   599: iconst_1
    //   600: invokespecial <init> : (Ljava/nio/file/Path;I)V
    //   603: astore #18
    //   605: aload #13
    //   607: aload #18
    //   609: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   614: aload #18
    //   616: goto -> 621
    //   619: aload #16
    //   621: checkcast com/aibrowser/desktop/storage/DesktopProfileStore
    //   624: dup
    //   625: astore #12
    //   627: astore #11
    //   629: aload_2
    //   630: dup
    //   631: astore #14
    //   633: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   638: dup
    //   639: astore #17
    //   641: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   644: pop
    //   645: invokestatic getEmpty : ()Ljava/lang/Object;
    //   648: if_acmpne -> 732
    //   651: new com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   654: dup
    //   655: new com/aibrowser/desktop/security/DesktopAppLockStore
    //   658: dup
    //   659: aconst_null
    //   660: aconst_null
    //   661: iconst_3
    //   662: invokespecial <init> : (Ljava/nio/file/Path;Lcom/aibrowser/desktop/security/DesktopDataProtector;I)V
    //   665: aload #11
    //   667: checkcast com/aibrowser/desktop/security/DesktopAppLockLegacyProfile
    //   670: new com/aibrowser/desktop/security/DesktopAppLockPasswordVerifier
    //   673: dup
    //   674: aconst_null
    //   675: aconst_null
    //   676: iconst_3
    //   677: invokespecial <init> : (Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;I)V
    //   680: new com/aibrowser/desktop/security/DesktopAppLockClockPorts
    //   683: dup
    //   684: getstatic com/aibrowser/desktop/MainKt$main$1$coordinator$1$1.INSTANCE : Lcom/aibrowser/desktop/MainKt$main$1$coordinator$1$1;
    //   687: checkcast kotlin/jvm/functions/Function0
    //   690: aload #8
    //   692: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;)V
    //   695: aload #9
    //   697: new com/aibrowser/desktop/security/DesktopAppLockCoroutinePorts
    //   700: dup
    //   701: aload_0
    //   702: invokestatic getIO : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   705: invokespecial <init> : (Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V
    //   708: aload #10
    //   710: checkcast com/aibrowser/desktop/security/DesktopPlatformQuickUnlock
    //   713: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockStore;Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier;Lcom/aibrowser/desktop/security/DesktopAppLockClockPorts;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopAppLockCoroutinePorts;Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;)V
    //   716: astore #8
    //   718: aload #14
    //   720: aload #8
    //   722: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   727: aload #8
    //   729: goto -> 734
    //   732: aload #17
    //   734: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   737: dup
    //   738: astore #13
    //   740: astore #12
    //   742: aload_2
    //   743: astore #15
    //   745: aload_2
    //   746: aload #5
    //   748: invokeinterface changed : (Ljava/lang/Object;)Z
    //   753: aload_2
    //   754: aload_3
    //   755: invokeinterface changed : (Ljava/lang/Object;)Z
    //   760: ior
    //   761: istore #16
    //   763: aload #15
    //   765: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   770: astore #18
    //   772: iload #16
    //   774: ifne -> 789
    //   777: aload #18
    //   779: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   782: pop
    //   783: invokestatic getEmpty : ()Ljava/lang/Object;
    //   786: if_acmpne -> 924
    //   789: new com/aibrowser/desktop/DesktopBrowserController
    //   792: dup
    //   793: new com/aibrowser/desktop/DesktopBrowserDataPorts
    //   796: dup
    //   797: aload #11
    //   799: aconst_null
    //   800: aconst_null
    //   801: bipush #6
    //   803: invokespecial <init> : (Lcom/aibrowser/desktop/storage/DesktopProfileStore;Lcom/aibrowser/desktop/security/DesktopAiConversationStore;Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;I)V
    //   806: new com/aibrowser/desktop/DesktopRendererPorts
    //   809: dup
    //   810: aload_3
    //   811: aconst_null
    //   812: aload #6
    //   814: checkcast com/aibrowser/desktop/diagnostics/DesktopCrashReporter
    //   817: aconst_null
    //   818: bipush #10
    //   820: invokespecial <init> : (Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;Lcom/aibrowser/desktop/engine/DesktopRendererFactory;Lcom/aibrowser/desktop/diagnostics/DesktopCrashReporter;Lkotlinx/coroutines/CoroutineDispatcher;I)V
    //   823: aconst_null
    //   824: new com/aibrowser/desktop/DesktopPasswordPorts
    //   827: dup
    //   828: aconst_null
    //   829: aload #10
    //   831: aconst_null
    //   832: aconst_null
    //   833: aconst_null
    //   834: new com/aibrowser/desktop/DesktopPasswordAuthorizationPorts
    //   837: dup
    //   838: new com/aibrowser/desktop/MainKt$main$1$controller$1$1
    //   841: dup
    //   842: aload #9
    //   844: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;)V
    //   847: checkcast kotlin/jvm/functions/Function0
    //   850: aload #12
    //   852: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlin/jvm/functions/Function0;
    //   857: new com/aibrowser/desktop/MainKt$main$1$controller$1$3
    //   860: dup
    //   861: aload #12
    //   863: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
    //   866: checkcast kotlin/jvm/functions/Function2
    //   869: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V
    //   872: bipush #29
    //   874: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopPasswordVault;Lcom/aibrowser/desktop/security/WindowsUserVerification;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopPasswordClipboard;Lcom/aibrowser/desktop/DesktopPasswordAuthorizationPorts;I)V
    //   877: new com/aibrowser/desktop/DesktopBrowserPrivacyPorts
    //   880: dup
    //   881: new com/aibrowser/desktop/MainKt$main$1$controller$1$4
    //   884: dup
    //   885: aload #9
    //   887: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;)V
    //   890: checkcast kotlin/jvm/functions/Function0
    //   893: aload #12
    //   895: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlin/jvm/functions/Function0;
    //   900: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    //   903: aconst_null
    //   904: aload #5
    //   906: bipush #36
    //   908: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserDataPorts;Lcom/aibrowser/desktop/DesktopRendererPorts;Lcom/aibrowser/desktop/DesktopContentPorts;Lcom/aibrowser/desktop/DesktopPasswordPorts;Lcom/aibrowser/desktop/DesktopBrowserPrivacyPorts;Lcom/aibrowser/desktop/DesktopBrowserLifecyclePorts;Ljava/lang/String;I)V
    //   911: astore_3
    //   912: aload #15
    //   914: aload_3
    //   915: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   920: aload_3
    //   921: goto -> 926
    //   924: aload #18
    //   926: checkcast com/aibrowser/desktop/DesktopBrowserController
    //   929: dup
    //   930: astore #14
    //   932: astore #13
    //   934: aload_2
    //   935: astore #16
    //   937: aload_2
    //   938: aload #12
    //   940: invokeinterface changed : (Ljava/lang/Object;)Z
    //   945: aload_2
    //   946: aload #13
    //   948: invokeinterface changed : (Ljava/lang/Object;)Z
    //   953: ior
    //   954: istore #17
    //   956: aload #16
    //   958: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   963: astore #8
    //   965: iload #17
    //   967: ifne -> 982
    //   970: aload #8
    //   972: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   975: pop
    //   976: invokestatic getEmpty : ()Ljava/lang/Object;
    //   979: if_acmpne -> 1005
    //   982: aload #12
    //   984: aload #13
    //   986: invokevirtual getSensitiveAccessRevocation$AI_Browser_desktop_app : ()Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;
    //   989: invokevirtual registerSensitiveAccessRevocation$AI_Browser_desktop_app : (Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;)Ljava/lang/AutoCloseable;
    //   992: astore_3
    //   993: aload #16
    //   995: aload_3
    //   996: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1001: aload_3
    //   1002: goto -> 1007
    //   1005: aload #8
    //   1007: checkcast java/lang/AutoCloseable
    //   1010: dup
    //   1011: astore #15
    //   1013: dup
    //   1014: astore #14
    //   1016: aload #13
    //   1018: aload_2
    //   1019: astore #16
    //   1021: aload_2
    //   1022: aload #14
    //   1024: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1029: aload_2
    //   1030: aload #7
    //   1032: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1037: ior
    //   1038: aload_2
    //   1039: aload #13
    //   1041: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1046: ior
    //   1047: istore #17
    //   1049: aload #16
    //   1051: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1056: astore #8
    //   1058: iload #17
    //   1060: ifne -> 1075
    //   1063: aload #8
    //   1065: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1068: pop
    //   1069: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1072: if_acmpne -> 1109
    //   1075: astore #9
    //   1077: astore_3
    //   1078: aload #14
    //   1080: aload #7
    //   1082: aload #13
    //   1084: <illegal opcode> invoke : (Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   1089: astore #8
    //   1091: aload_3
    //   1092: aload #9
    //   1094: aload #8
    //   1096: astore_3
    //   1097: aload #16
    //   1099: aload_3
    //   1100: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1105: aload_3
    //   1106: goto -> 1111
    //   1109: aload #8
    //   1111: checkcast kotlin/jvm/functions/Function1
    //   1114: dup
    //   1115: astore #15
    //   1117: aload_2
    //   1118: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   1121: iconst_3
    //   1122: ishl
    //   1123: invokestatic DisposableEffect : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1126: ldc 1360.0
    //   1128: invokestatic constructor-impl : (F)F
    //   1131: fstore #16
    //   1133: ldc 860.0
    //   1135: invokestatic constructor-impl : (F)F
    //   1138: fstore #17
    //   1140: getstatic androidx/compose/ui/window/WindowPosition$PlatformDefault.INSTANCE : Landroidx/compose/ui/window/WindowPosition$PlatformDefault;
    //   1143: astore #18
    //   1145: aconst_null
    //   1146: iconst_0
    //   1147: aload #18
    //   1149: checkcast androidx/compose/ui/window/WindowPosition
    //   1152: fload #16
    //   1154: fload #17
    //   1156: aload_2
    //   1157: sipush #28032
    //   1160: iconst_3
    //   1161: invokestatic rememberWindowState-6PoWaU8 : (Landroidx/compose/ui/window/WindowPlacement;ZLandroidx/compose/ui/window/WindowPosition;FFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/WindowState;
    //   1164: astore #15
    //   1166: aload #13
    //   1168: invokevirtual getState : ()Lkotlinx/coroutines/flow/StateFlow;
    //   1171: aconst_null
    //   1172: aload_2
    //   1173: iconst_0
    //   1174: iconst_1
    //   1175: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   1178: astore #16
    //   1180: aload #6
    //   1182: aload_2
    //   1183: astore #18
    //   1185: aload_2
    //   1186: aload #6
    //   1188: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1193: istore #8
    //   1195: aload #18
    //   1197: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1202: astore_3
    //   1203: iload #8
    //   1205: ifne -> 1219
    //   1208: aload_3
    //   1209: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1212: pop
    //   1213: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1216: if_acmpne -> 1242
    //   1219: astore_3
    //   1220: aload #6
    //   1222: <illegal opcode> invoke : (Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;)Lkotlin/jvm/functions/Function1;
    //   1227: aload_3
    //   1228: swap
    //   1229: astore_3
    //   1230: aload #18
    //   1232: aload_3
    //   1233: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1238: aload_3
    //   1239: goto -> 1243
    //   1242: aload_3
    //   1243: checkcast kotlin/jvm/functions/Function1
    //   1246: dup
    //   1247: astore #17
    //   1249: aload_2
    //   1250: getstatic com/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter.$stable : I
    //   1253: invokestatic DisposableEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   1256: getstatic com/aibrowser/desktop/DesktopEdition.INSTANCE : Lcom/aibrowser/desktop/DesktopEdition;
    //   1259: pop
    //   1260: invokestatic getCurrent : ()Lcom/aibrowser/core/branding/BrowserEdition;
    //   1263: aload_2
    //   1264: iconst_0
    //   1265: invokestatic desktopEditionWindowIcon : (Lcom/aibrowser/core/branding/BrowserEdition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;
    //   1268: astore #17
    //   1270: getstatic com/aibrowser/desktop/DesktopEdition.INSTANCE : Lcom/aibrowser/desktop/DesktopEdition;
    //   1273: pop
    //   1274: invokestatic getCurrent : ()Lcom/aibrowser/core/branding/BrowserEdition;
    //   1277: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   1280: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   1283: aload #5
    //   1285: ifnonnull -> 1293
    //   1288: ldc ''
    //   1290: goto -> 1295
    //   1293: ldc ' Web App'
    //   1295: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   1300: astore #18
    //   1302: aload_2
    //   1303: astore #8
    //   1305: aload_2
    //   1306: aload #14
    //   1308: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1313: aload_2
    //   1314: aload #7
    //   1316: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1321: ior
    //   1322: aload_2
    //   1323: aload #13
    //   1325: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1330: ior
    //   1331: iload #4
    //   1333: bipush #14
    //   1335: iand
    //   1336: iconst_4
    //   1337: if_icmpne -> 1344
    //   1340: iconst_1
    //   1341: goto -> 1345
    //   1344: iconst_0
    //   1345: ior
    //   1346: istore_3
    //   1347: aload #8
    //   1349: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1354: astore #4
    //   1356: iload_3
    //   1357: ifne -> 1372
    //   1360: aload #4
    //   1362: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1365: pop
    //   1366: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1369: if_acmpne -> 1397
    //   1372: aload #14
    //   1374: aload #7
    //   1376: aload #13
    //   1378: aload_1
    //   1379: <illegal opcode> invoke : (Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/window/ApplicationScope;)Lkotlin/jvm/functions/Function0;
    //   1384: astore_3
    //   1385: aload #8
    //   1387: aload_3
    //   1388: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1393: aload_3
    //   1394: goto -> 1399
    //   1397: aload #4
    //   1399: checkcast kotlin/jvm/functions/Function0
    //   1402: dup
    //   1403: astore #8
    //   1405: aload #15
    //   1407: iconst_0
    //   1408: aload #18
    //   1410: aload #17
    //   1412: iconst_0
    //   1413: iconst_0
    //   1414: iconst_0
    //   1415: iconst_0
    //   1416: iconst_0
    //   1417: iconst_0
    //   1418: aload_2
    //   1419: astore #8
    //   1421: aload_2
    //   1422: aload #13
    //   1424: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1429: istore_3
    //   1430: aload #8
    //   1432: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1437: astore #4
    //   1439: iload_3
    //   1440: ifne -> 1455
    //   1443: aload #4
    //   1445: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1448: pop
    //   1449: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1452: if_acmpne -> 1512
    //   1455: pop
    //   1456: pop
    //   1457: pop
    //   1458: pop
    //   1459: pop
    //   1460: pop
    //   1461: astore #5
    //   1463: astore #4
    //   1465: pop
    //   1466: astore #9
    //   1468: astore_3
    //   1469: new com/aibrowser/desktop/MainKt$main$1$4$1
    //   1472: dup
    //   1473: aload #13
    //   1475: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1478: checkcast kotlin/jvm/functions/Function1
    //   1481: astore #11
    //   1483: aload_3
    //   1484: aload #9
    //   1486: iconst_0
    //   1487: aload #4
    //   1489: aload #5
    //   1491: iconst_0
    //   1492: iconst_0
    //   1493: iconst_0
    //   1494: iconst_0
    //   1495: iconst_0
    //   1496: iconst_0
    //   1497: aload #11
    //   1499: astore_3
    //   1500: aload #8
    //   1502: aload_3
    //   1503: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1508: aload_3
    //   1509: goto -> 1514
    //   1512: aload #4
    //   1514: checkcast kotlin/jvm/functions/Function1
    //   1517: dup
    //   1518: astore #8
    //   1520: aconst_null
    //   1521: ldc -1230817966
    //   1523: iconst_1
    //   1524: aload #13
    //   1526: aload #12
    //   1528: aload #7
    //   1530: aload #16
    //   1532: aload #6
    //   1534: aload_0
    //   1535: aload #10
    //   1537: aload #14
    //   1539: aload_1
    //   1540: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Landroidx/compose/runtime/State;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Lkotlinx/coroutines/CoroutineScope;Lcom/aibrowser/desktop/security/WindowsUserVerification;Ljava/lang/AutoCloseable;Landroidx/compose/ui/window/ApplicationScope;)Lkotlin/jvm/functions/Function3;
    //   1545: aload_2
    //   1546: bipush #54
    //   1548: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   1551: checkcast kotlin/jvm/functions/Function3
    //   1554: aload_2
    //   1555: getstatic androidx/compose/ui/graphics/painter/Painter.$stable : I
    //   1558: bipush #12
    //   1560: ishl
    //   1561: sipush #3072
    //   1564: sipush #6116
    //   1567: invokestatic Window : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/WindowState;ZLjava/lang/String;Landroidx/compose/ui/graphics/painter/Painter;ZZZZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V
    //   1570: goto -> 1579
    //   1573: aload_2
    //   1574: invokeinterface skipToGroupEnd : ()V
    //   1579: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1582: areturn
  }
  
  private static final void InstallWindowLifecycle$lambda$0$0$0$0(Function0 paramFunction0) {
    paramFunction0.invoke();
  }
  
  private static final boolean InstallWindowLifecycle$lambda$0$0$0(DisposableEffectScope paramDisposableEffectScope, Function0 paramFunction0) {
    Intrinsics.checkNotNullParameter(paramFunction0, "action");
    if (EventQueue.isDispatchThread()) {
      paramFunction0.invoke();
      return true;
    } 
    FutureTask<Unit> futureTask;
    EventQueue.invokeLater(futureTask = new FutureTask<>(paramFunction0::InstallWindowLifecycle$lambda$0$0$0$0, Unit.INSTANCE));
    try {
      futureTask.get(250L, TimeUnit.MILLISECONDS);
      object2 = Result.constructor-impl(Boolean.TRUE);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = Boolean.FALSE;
    return ((Boolean)(Result.isFailure-impl(object1) ? (Boolean)object2 : (Boolean)object1)).booleanValue();
  }
  
  private static final Unit InstallWindowLifecycle$lambda$0$0$1(Ref.BooleanRef paramBooleanRef1, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, Ref.BooleanRef paramBooleanRef2, Ref.LongRef paramLongRef, boolean paramBoolean) {
    paramBooleanRef1.element = paramBoolean;
    InstallWindowLifecycle$lambda$0$0$signal(paramDesktopBrowserPrivacyGate, paramBooleanRef1, paramBooleanRef2, paramLongRef);
    return Unit.INSTANCE;
  }
  
  private static final Unit InstallWindowLifecycle$lambda$0$0$2$0(Function2 paramFunction2, AtomicLong paramAtomicLong, long paramLong) {
    paramFunction2.invoke(Long.valueOf(paramLong), Long.valueOf(paramAtomicLong.incrementAndGet()));
    return Unit.INSTANCE;
  }
  
  private static final AutoCloseable InstallWindowLifecycle$lambda$0$0$2(AtomicLong paramAtomicLong, Function2 paramFunction2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'received'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: new com/aibrowser/desktop/WindowsDesktopForegroundHook
    //   9: dup
    //   10: aload_1
    //   11: aload_0
    //   12: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function2;Ljava/util/concurrent/atomic/AtomicLong;)Lkotlin/jvm/functions/Function1;
    //   17: invokespecial <init> : (Lkotlin/jvm/functions/Function1;)V
    //   20: checkcast java/lang/AutoCloseable
    //   23: areturn
  }
  
  private static final DisposableEffectResult InstallWindowLifecycle$lambda$0$0(Window paramWindow, DesktopBrowserController paramDesktopBrowserController, DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DisposableEffectScope paramDisposableEffectScope) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$DisposableEffect'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: new kotlin/jvm/internal/Ref$BooleanRef
    //   9: dup
    //   10: invokespecial <init> : ()V
    //   13: dup
    //   14: astore #4
    //   16: aload_0
    //   17: invokevirtual isActive : ()Z
    //   20: putfield element : Z
    //   23: new kotlin/jvm/internal/Ref$BooleanRef
    //   26: dup
    //   27: invokespecial <init> : ()V
    //   30: dup
    //   31: astore #5
    //   33: aload_0
    //   34: invokevirtual isVisible : ()Z
    //   37: putfield element : Z
    //   40: new kotlin/jvm/internal/Ref$LongRef
    //   43: dup
    //   44: invokespecial <init> : ()V
    //   47: astore #6
    //   49: new java/util/concurrent/atomic/AtomicLong
    //   52: dup
    //   53: invokespecial <init> : ()V
    //   56: astore #7
    //   58: new com/aibrowser/desktop/DesktopPrivacyForegroundDelivery
    //   61: dup
    //   62: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$delivery$1
    //   65: dup
    //   66: aload_1
    //   67: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   70: checkcast kotlin/jvm/functions/Function0
    //   73: aload_3
    //   74: <illegal opcode> invoke : (Landroidx/compose/runtime/DisposableEffectScope;)Lkotlin/jvm/functions/Function1;
    //   79: aload #4
    //   81: aload_2
    //   82: aload #5
    //   84: aload #6
    //   86: <illegal opcode> invoke : (Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function1;
    //   91: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$delivery$4
    //   94: dup
    //   95: aload_1
    //   96: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   99: checkcast kotlin/jvm/functions/Function0
    //   102: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
    //   105: astore_3
    //   106: new com/aibrowser/desktop/DesktopPrivacyForeground
    //   109: dup
    //   110: aload_0
    //   111: invokestatic getWindowPointer : (Ljava/awt/Window;)Lcom/sun/jna/Pointer;
    //   114: invokestatic nativeValue : (Lcom/sun/jna/Pointer;)J
    //   117: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$foreground$1
    //   120: dup
    //   121: aload_1
    //   122: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   125: checkcast kotlin/jvm/functions/Function1
    //   128: aload #7
    //   130: <illegal opcode> invoke : (Ljava/util/concurrent/atomic/AtomicLong;)Lkotlin/jvm/functions/Function1;
    //   135: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$foreground$3
    //   138: dup
    //   139: aload_3
    //   140: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopPrivacyForegroundDelivery;)V
    //   143: checkcast kotlin/jvm/functions/Function2
    //   146: invokespecial <init> : (JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V
    //   149: astore_1
    //   150: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$listener$1
    //   153: dup
    //   154: aload_1
    //   155: aload #7
    //   157: aload #5
    //   159: aload_2
    //   160: aload #4
    //   162: aload #6
    //   164: aload_0
    //   165: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopPrivacyForeground;Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$LongRef;Ljava/awt/Window;)V
    //   168: astore #8
    //   170: aload_0
    //   171: aload #8
    //   173: checkcast java/awt/event/WindowListener
    //   176: invokevirtual addWindowListener : (Ljava/awt/event/WindowListener;)V
    //   179: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   182: pop
    //   183: aload_1
    //   184: invokevirtual start : ()V
    //   187: aload_1
    //   188: aload #7
    //   190: invokestatic InstallWindowLifecycle$lambda$0$0$refreshForeground : (Lcom/aibrowser/desktop/DesktopPrivacyForeground;Ljava/util/concurrent/atomic/AtomicLong;)V
    //   193: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   196: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   199: astore #7
    //   201: goto -> 220
    //   204: astore #7
    //   206: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   209: pop
    //   210: aload #7
    //   212: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   215: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   218: astore #7
    //   220: aload #7
    //   222: dup
    //   223: astore #7
    //   225: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   228: ifnull -> 247
    //   231: aload #4
    //   233: iconst_0
    //   234: putfield element : Z
    //   237: aload_2
    //   238: aload #4
    //   240: aload #5
    //   242: aload #6
    //   244: invokestatic InstallWindowLifecycle$lambda$0$0$signal : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$LongRef;)V
    //   247: new com/aibrowser/desktop/MainKt$InstallWindowLifecycle$lambda$0$0$$inlined$onDispose$1
    //   250: dup
    //   251: aload_3
    //   252: aload_1
    //   253: aload_0
    //   254: aload #8
    //   256: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopPrivacyForegroundDelivery;Lcom/aibrowser/desktop/DesktopPrivacyForeground;Ljava/awt/Window;Lcom/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$listener$1;)V
    //   259: checkcast androidx/compose/runtime/DisposableEffectResult
    //   262: areturn
    // Exception table:
    //   from	to	target	type
    //   179	201	204	java/lang/Throwable
  }
  
  private static final Unit InstallWindowLifecycle$lambda$1(DesktopBrowserPrivacyGate paramDesktopBrowserPrivacyGate, DesktopBrowserController paramDesktopBrowserController, Window paramWindow, int paramInt1, Composer paramComposer, int paramInt2) {
    InstallWindowLifecycle(paramDesktopBrowserPrivacyGate, paramDesktopBrowserController, paramWindow, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final boolean InstallGameKeyDispatcher$lambda$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopKeyPressLatch paramDesktopKeyPressLatch, KeyEvent paramKeyEvent) {
    // Byte code:
    //   0: aload_2
    //   1: invokevirtual getKeyCode : ()I
    //   4: lookupswitch default -> 152, 27 -> 86, 122 -> 32
    //   32: aload_2
    //   33: invokevirtual getID : ()I
    //   36: aload_0
    //   37: astore_1
    //   38: istore_0
    //   39: aload_1
    //   40: invokevirtual getBrowserCommandsAllowed : ()Z
    //   43: ifeq -> 84
    //   46: iload_0
    //   47: tableswitch default -> 84, 401 -> 75, 402 -> 68
    //   68: aload_1
    //   69: invokevirtual onF11Released : ()V
    //   72: goto -> 84
    //   75: aload_1
    //   76: invokevirtual requestGameModeToggle : ()Z
    //   79: pop
    //   80: iconst_1
    //   81: goto -> 153
    //   84: iconst_0
    //   85: ireturn
    //   86: aload_2
    //   87: invokevirtual getID : ()I
    //   90: aload_1
    //   91: aload_0
    //   92: astore_2
    //   93: astore_1
    //   94: dup
    //   95: istore_0
    //   96: tableswitch default -> 150, 401 -> 128, 402 -> 120
    //   120: aload_1
    //   121: iconst_0
    //   122: invokevirtual updatePhysicalState : (Z)V
    //   125: goto -> 150
    //   128: aload_1
    //   129: invokevirtual tryPress : ()Z
    //   132: ifeq -> 146
    //   135: aload_2
    //   136: invokevirtual handleGameEscape : ()Z
    //   139: ifeq -> 146
    //   142: iconst_1
    //   143: goto -> 153
    //   146: iconst_0
    //   147: goto -> 153
    //   150: iconst_0
    //   151: ireturn
    //   152: iconst_0
    //   153: ireturn
  }
  
  private static final DisposableEffectResult InstallGameKeyDispatcher$lambda$0$0(DesktopBrowserController paramDesktopBrowserController, DisposableEffectScope paramDisposableEffectScope) {
    // Byte code:
    //   0: aload_1
    //   1: ldc '$this$DisposableEffect'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: new com/aibrowser/desktop/DesktopKeyPressLatch
    //   9: dup
    //   10: invokespecial <init> : ()V
    //   13: astore_1
    //   14: aload_0
    //   15: aload_1
    //   16: <illegal opcode> dispatchKeyEvent : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopKeyPressLatch;)Ljava/awt/KeyEventDispatcher;
    //   21: astore_0
    //   22: invokestatic getCurrentKeyboardFocusManager : ()Ljava/awt/KeyboardFocusManager;
    //   25: dup
    //   26: astore_1
    //   27: aload_0
    //   28: invokevirtual addKeyEventDispatcher : (Ljava/awt/KeyEventDispatcher;)V
    //   31: new com/aibrowser/desktop/MainKt$InstallGameKeyDispatcher$lambda$0$0$$inlined$onDispose$1
    //   34: dup
    //   35: aload_1
    //   36: aload_0
    //   37: invokespecial <init> : (Ljava/awt/KeyboardFocusManager;Ljava/awt/KeyEventDispatcher;)V
    //   40: checkcast androidx/compose/runtime/DisposableEffectResult
    //   43: areturn
  }
  
  private static final Unit InstallGameKeyDispatcher$lambda$1(DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    InstallGameKeyDispatcher(paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\006*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\007\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\b\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\t\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\n\032\0020\0032\006\020\004\032\0020\005H\026¨\006\013"}, d2 = {"com/aibrowser/desktop/MainKt$InstallWindowLifecycle$1$1$listener$1", "Ljava/awt/event/WindowAdapter;", "windowActivated", "", "event", "Ljava/awt/event/WindowEvent;", "windowDeactivated", "windowIconified", "windowDeiconified", "windowOpened", "windowClosing", "AI Browser:desktop-app"})
  public static final class MainKt$InstallWindowLifecycle$1$1$listener$1 extends WindowAdapter {
    MainKt$InstallWindowLifecycle$1$1$listener$1(DesktopPrivacyForeground param1DesktopPrivacyForeground, AtomicLong param1AtomicLong, Ref.BooleanRef param1BooleanRef1, DesktopBrowserPrivacyGate param1DesktopBrowserPrivacyGate, Ref.BooleanRef param1BooleanRef2, Ref.LongRef param1LongRef, Window param1Window) {}
    
    public final void windowActivated(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      MainKt.InstallWindowLifecycle$lambda$0$0$refreshForeground(this.$foreground, this.$foregroundOrder);
    }
    
    public final void windowDeactivated(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      MainKt.InstallWindowLifecycle$lambda$0$0$refreshForeground(this.$foreground, this.$foregroundOrder);
    }
    
    public final void windowIconified(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      this.$visible.element = false;
      MainKt.InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
    }
    
    public final void windowDeiconified(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      this.$visible.element = true;
      this.$active.element = this.$window.isActive();
      MainKt.InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
    }
    
    public final void windowOpened(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      this.$visible.element = true;
      this.$active.element = this.$window.isActive();
      MainKt.InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
    }
    
    public final void windowClosing(WindowEvent param1WindowEvent) {
      Intrinsics.checkNotNullParameter(param1WindowEvent, "event");
      this.$visible.element = false;
      MainKt.InstallWindowLifecycle$lambda$0$0$signal(this.$gate, this.$active, this.$visible, this.$order);
    }
  }
  
  @DebugMetadata(f = "AI", l = {320}, nl = {321}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$11$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$11$3$1$1(DesktopResetPermit param1DesktopResetPermit, DesktopBrowserPrivacyGate param1DesktopBrowserPrivacyGate, DesktopAppLockCoordinator param1DesktopAppLockCoordinator, AutoCloseable param1AutoCloseable, DesktopPrivacyWindowOwner param1DesktopPrivacyWindowOwner, DesktopBrowserController param1DesktopBrowserController, LocalDesktopCrashReporter param1LocalDesktopCrashReporter, CompletableJob param1CompletableJob, ApplicationScope param1ApplicationScope, MutableState<DesktopResetUiStatus> param1MutableState, Continuation<? super MainKt$main$1$5$11$3$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_2
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 158, 0 -> 32, 1 -> 118
      //   32: aload_1
      //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   36: getstatic com/aibrowser/desktop/security/DesktopBrowserDataResetter.Companion : Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$Companion;
      //   39: pop
      //   40: new com/aibrowser/desktop/MainKt$main$1$5$11$3$1$1$result$1
      //   43: dup
      //   44: aload_0
      //   45: getfield $gate : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   48: aload_0
      //   49: getfield $coordinator : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   52: aload_0
      //   53: getfield $sensitiveRegistration : Ljava/lang/AutoCloseable;
      //   56: aload_0
      //   57: getfield $owners : Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;
      //   60: aload_0
      //   61: getfield $controller : Lcom/aibrowser/desktop/DesktopBrowserController;
      //   64: aload_0
      //   65: getfield $crashReporter : Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;
      //   68: aload_0
      //   69: getfield $lockOperationJob : Lkotlinx/coroutines/CompletableJob;
      //   72: aconst_null
      //   73: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;Lkotlinx/coroutines/CompletableJob;Lkotlin/coroutines/Continuation;)V
      //   76: checkcast kotlin/jvm/functions/Function1
      //   79: aload_0
      //   80: getfield $this_application : Landroidx/compose/ui/window/ApplicationScope;
      //   83: aload_0
      //   84: getfield $resetStatus$delegate : Landroidx/compose/runtime/MutableState;
      //   87: <illegal opcode> invoke : (Landroidx/compose/ui/window/ApplicationScope;Landroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function0;
      //   92: invokestatic windows : (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;
      //   95: aload_0
      //   96: getfield $permit : Lcom/aibrowser/desktop/security/DesktopResetPermit;
      //   99: aload_0
      //   100: checkcast kotlin/coroutines/Continuation
      //   103: aload_0
      //   104: iconst_1
      //   105: putfield label : I
      //   108: invokevirtual reset : (Lcom/aibrowser/desktop/security/DesktopResetPermit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   111: dup
      //   112: aload_2
      //   113: if_acmpne -> 123
      //   116: aload_2
      //   117: areturn
      //   118: aload_1
      //   119: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   122: aload_1
      //   123: checkcast com/aibrowser/desktop/security/DesktopBrowserResetResult
      //   126: astore_1
      //   127: goto -> 135
      //   130: pop
      //   131: getstatic com/aibrowser/desktop/security/DesktopBrowserResetResult.FAILED : Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;
      //   134: astore_1
      //   135: aload_1
      //   136: dup
      //   137: astore_1
      //   138: getstatic com/aibrowser/desktop/security/DesktopBrowserResetResult.FAILED : Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;
      //   141: if_acmpne -> 154
      //   144: aload_0
      //   145: getfield $resetStatus$delegate : Landroidx/compose/runtime/MutableState;
      //   148: getstatic com/aibrowser/desktop/DesktopResetUiStatus.FAILED : Lcom/aibrowser/desktop/DesktopResetUiStatus;
      //   151: invokestatic access$main$lambda$0$16$17 : (Landroidx/compose/runtime/MutableState;Lcom/aibrowser/desktop/DesktopResetUiStatus;)V
      //   154: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   157: areturn
      //   158: new java/lang/IllegalStateException
      //   161: dup
      //   162: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   164: invokespecial <init> : (Ljava/lang/String;)V
      //   167: athrow
      // Exception table:
      //   from	to	target	type
      //   36	111	130	java/lang/Exception
      //   118	127	130	java/lang/Exception
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1(this.$permit, this.$gate, this.$coordinator, this.$sensitiveRegistration, this.$owners, this.$controller, this.$crashReporter, this.$lockOperationJob, this.$this_application, this.$resetStatus$delegate, (Continuation)param1Continuation);
    }
    
    private static final Unit invokeSuspend$lambda$0(ApplicationScope param1ApplicationScope, MutableState param1MutableState) {
      MainKt.main$lambda$0$16$17(param1MutableState, DesktopResetUiStatus.REOPEN_REQUIRED);
      param1ApplicationScope.exitApplication();
      return Unit.INSTANCE;
    }
    
    @DebugMetadata(f = "AI", l = {304, 306, 310, 313}, nl = {306, 309, 311, 314}, i = {1, 2, 2, 3, 3, 3}, s = {"Z$0", "Z$0", "Z$1", "Z$0", "Z$1", "I$0"}, n = {"gateClosed", "gateClosed", "operationsClosed", "gateClosed", "operationsClosed", "storageClosed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1$result$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\013\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
    static final class MainKt$main$1$5$11$3$1$1$result$1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
      private boolean Z$0;
      
      private boolean Z$1;
      
      private int I$0;
      
      private int label;
      
      MainKt$main$1$5$11$3$1$1$result$1(DesktopBrowserPrivacyGate param1DesktopBrowserPrivacyGate, DesktopAppLockCoordinator param1DesktopAppLockCoordinator, AutoCloseable param1AutoCloseable, DesktopPrivacyWindowOwner param1DesktopPrivacyWindowOwner, DesktopBrowserController param1DesktopBrowserController, LocalDesktopCrashReporter param1LocalDesktopCrashReporter, CompletableJob param1CompletableJob, Continuation<? super MainKt$main$1$5$11$3$1$1$result$1> param1Continuation) {
        super(1, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        // Byte code:
        //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
        //   3: astore #5
        //   5: aload_0
        //   6: getfield label : I
        //   9: tableswitch default -> 344, 0 -> 44, 1 -> 73, 2 -> 129, 3 -> 186, 4 -> 274
        //   44: aload_1
        //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
        //   48: aload_0
        //   49: getfield $gate : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
        //   52: aload_0
        //   53: checkcast kotlin/coroutines/Continuation
        //   56: aload_0
        //   57: iconst_1
        //   58: putfield label : I
        //   61: invokevirtual closeAndJoin : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
        //   64: dup
        //   65: aload #5
        //   67: if_acmpne -> 78
        //   70: aload #5
        //   72: areturn
        //   73: aload_1
        //   74: invokestatic throwOnFailure : (Ljava/lang/Object;)V
        //   77: aload_1
        //   78: checkcast java/lang/Boolean
        //   81: invokevirtual booleanValue : ()Z
        //   84: istore_2
        //   85: ldc2_w 10000
        //   88: new com/aibrowser/desktop/MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1
        //   91: dup
        //   92: aload_0
        //   93: getfield $lockOperationJob : Lkotlinx/coroutines/CompletableJob;
        //   96: aconst_null
        //   97: invokespecial <init> : (Lkotlinx/coroutines/CompletableJob;Lkotlin/coroutines/Continuation;)V
        //   100: checkcast kotlin/jvm/functions/Function2
        //   103: aload_0
        //   104: checkcast kotlin/coroutines/Continuation
        //   107: aload_0
        //   108: iload_2
        //   109: putfield Z$0 : Z
        //   112: aload_0
        //   113: iconst_2
        //   114: putfield label : I
        //   117: invokestatic withTimeoutOrNull : (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
        //   120: dup
        //   121: aload #5
        //   123: if_acmpne -> 139
        //   126: aload #5
        //   128: areturn
        //   129: aload_0
        //   130: getfield Z$0 : Z
        //   133: istore_2
        //   134: aload_1
        //   135: invokestatic throwOnFailure : (Ljava/lang/Object;)V
        //   138: aload_1
        //   139: iconst_1
        //   140: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
        //   143: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
        //   146: dup
        //   147: istore_3
        //   148: ifeq -> 214
        //   151: aload_0
        //   152: getfield $coordinator : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
        //   155: aload_0
        //   156: checkcast kotlin/coroutines/Continuation
        //   159: aload_0
        //   160: iload_2
        //   161: putfield Z$0 : Z
        //   164: aload_0
        //   165: iload_3
        //   166: putfield Z$1 : Z
        //   169: aload_0
        //   170: iconst_3
        //   171: putfield label : I
        //   174: invokevirtual quiesceForReset$AI_Browser_desktop_app : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
        //   177: dup
        //   178: aload #5
        //   180: if_acmpne -> 201
        //   183: aload #5
        //   185: areturn
        //   186: aload_0
        //   187: getfield Z$1 : Z
        //   190: istore_3
        //   191: aload_0
        //   192: getfield Z$0 : Z
        //   195: istore_2
        //   196: aload_1
        //   197: invokestatic throwOnFailure : (Ljava/lang/Object;)V
        //   200: aload_1
        //   201: checkcast java/lang/Boolean
        //   204: invokevirtual booleanValue : ()Z
        //   207: ifeq -> 214
        //   210: iconst_1
        //   211: goto -> 215
        //   214: iconst_0
        //   215: istore #4
        //   217: aload_0
        //   218: getfield $sensitiveRegistration : Ljava/lang/AutoCloseable;
        //   221: invokeinterface close : ()V
        //   226: aload_0
        //   227: getfield $owners : Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;
        //   230: invokevirtual close : ()V
        //   233: aload_0
        //   234: getfield $controller : Lcom/aibrowser/desktop/DesktopBrowserController;
        //   237: aload_0
        //   238: checkcast kotlin/coroutines/Continuation
        //   241: aload_0
        //   242: iload_2
        //   243: putfield Z$0 : Z
        //   246: aload_0
        //   247: iload_3
        //   248: putfield Z$1 : Z
        //   251: aload_0
        //   252: iload #4
        //   254: putfield I$0 : I
        //   257: aload_0
        //   258: iconst_4
        //   259: putfield label : I
        //   262: invokevirtual closeForReset$AI_Browser_desktop_app : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
        //   265: dup
        //   266: aload #5
        //   268: if_acmpne -> 295
        //   271: aload #5
        //   273: areturn
        //   274: aload_0
        //   275: getfield I$0 : I
        //   278: istore #4
        //   280: aload_0
        //   281: getfield Z$1 : Z
        //   284: istore_3
        //   285: aload_0
        //   286: getfield Z$0 : Z
        //   289: istore_2
        //   290: aload_1
        //   291: invokestatic throwOnFailure : (Ljava/lang/Object;)V
        //   294: aload_1
        //   295: checkcast java/lang/Boolean
        //   298: invokevirtual booleanValue : ()Z
        //   301: istore_1
        //   302: aload_0
        //   303: getfield $crashReporter : Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;
        //   306: lconst_0
        //   307: iconst_1
        //   308: invokestatic closeForReset$AI_Browser_desktop_app$default$5c2512d9 : (Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter;JI)Z
        //   311: istore #5
        //   313: iload_2
        //   314: ifeq -> 339
        //   317: iload_3
        //   318: ifeq -> 339
        //   321: iload #4
        //   323: ifeq -> 339
        //   326: iload_1
        //   327: ifeq -> 339
        //   330: iload #5
        //   332: ifeq -> 339
        //   335: iconst_1
        //   336: goto -> 340
        //   339: iconst_0
        //   340: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
        //   343: areturn
        //   344: new java/lang/IllegalStateException
        //   347: dup
        //   348: ldc 'call to 'resume' before 'invoke' with coroutine'
        //   350: invokespecial <init> : (Ljava/lang/String;)V
        //   353: athrow
      }
      
      public final Continuation<Unit> create(Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1$result$1(this.$gate, this.$coordinator, this.$sensitiveRegistration, this.$owners, this.$controller, this.$crashReporter, this.$lockOperationJob, (Continuation)param1Continuation);
      }
      
      @DebugMetadata(f = "AI", l = {307}, nl = {308}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1", v = 2)
      @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
      static final class MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        private int label;
        
        MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(CompletableJob param1CompletableJob, Continuation<? super MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1> param1Continuation) {
          super(2, param1Continuation);
        }
        
        public final Object invokeSuspend(Object param1Object) {
          Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
          switch (this.label) {
            case 0:
              ResultKt.throwOnFailure(param1Object);
              this.label = 1;
              return (JobKt.cancelAndJoin((Job)this.$lockOperationJob, (Continuation)this) == object) ? object : Boxing.boxBoolean(true);
            case 1:
              ResultKt.throwOnFailure(param1Object);
              return Boxing.boxBoolean(true);
          } 
          throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        
        public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
          return (Continuation<Unit>)new MainKt$main$1$5$11$3$1$1$result$1$operationsClosed$1(this.$lockOperationJob, (Continuation)param1Continuation);
        }
      }
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/MainKt$main$1$5$cover$1$1", "Ljava/awt/Canvas;", "paint", "", "graphics", "Ljava/awt/Graphics;", "update", "AI Browser:desktop-app"})
  public static final class MainKt$main$1$5$cover$1$1 extends Canvas {
    public final void paint(Graphics param1Graphics) {
      Intrinsics.checkNotNullParameter(param1Graphics, "graphics");
      param1Graphics.setColor(new Color(14, 17, 22));
      param1Graphics.fillRect(0, 0, getWidth(), getHeight());
    }
    
    public final void update(Graphics param1Graphics) {
      Intrinsics.checkNotNullParameter(param1Graphics, "graphics");
      paint(param1Graphics);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$1$1(CoordinatorDesktopAppLockActions param1CoordinatorDesktopAppLockActions, State<? extends DesktopAppLockState> param1State, MutableState<Boolean> param1MutableState, Continuation<? super MainKt$main$1$5$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (Intrinsics.areEqual(param1Object = MainKt.main$lambda$0$16$11(this.$lockState$delegate), DesktopAppLockState.Locked.INSTANCE) || Intrinsics.areEqual(param1Object, DesktopAppLockState.Corrupt.INSTANCE) || Intrinsics.areEqual(param1Object, DesktopAppLockState.ResetConfirmation.INSTANCE) || param1Object instanceof DesktopAppLockState.Cooldown) {
        MainKt.access$main$lambda$0$16$9(this.$restoreLockSettings$delegate, false);
        this.$lockActions.dismissForm();
      } 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$1$1(this.$lockActions, this.$lockState$delegate, this.$restoreLockSettings$delegate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$2$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$2$1(DesktopBrowserController param1DesktopBrowserController, State<Boolean> param1State, MutableState<Boolean> param1MutableState, Continuation<? super MainKt$main$1$5$2$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (MainKt.main$lambda$0$16$4(this.$revealed$delegate) && MainKt.main$lambda$0$16$8(this.$restoreLockSettings$delegate) && this.$controller.getBrowserCommandsAllowed()) {
        MainKt.access$main$lambda$0$16$9(this.$restoreLockSettings$delegate, false);
        this.$controller.togglePanel(DesktopPanel.SETTINGS);
      } 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$2$1(this.$controller, this.$revealed$delegate, this.$restoreLockSettings$delegate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {244}, nl = {247}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$4$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$4$1(boolean param1Boolean, CoordinatorDesktopAppLockActions param1CoordinatorDesktopAppLockActions, Continuation<? super MainKt$main$1$5$4$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          if (!this.$windowFocused)
            return Unit.INSTANCE; 
          do {
            this.$lockActions.refreshAvailability();
            this.label = 1;
          } while (DelayKt.delay(30000L, (Continuation)this) != object);
          return object;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          do {
            this.$lockActions.refreshAvailability();
            this.label = 1;
          } while (DelayKt.delay(30000L, (Continuation)this) == object);
          return object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$4$1(this.$windowFocused, this.$lockActions, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {248}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$5$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$5$1(DesktopBrowserPrivacyGate param1DesktopBrowserPrivacyGate, Continuation<? super MainKt$main$1$5$5$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (this.$gate.start((Continuation<? super Unit>)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$5$1(this.$gate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$7$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$7$1(DesktopBrowserController param1DesktopBrowserController, DesktopFullscreenWindowController param1DesktopFullscreenWindowController, State<DesktopBrowserState> param1State, LocalDesktopCrashReporter param1LocalDesktopCrashReporter, Continuation<? super MainKt$main$1$5$7$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      (CoroutineScope)this.L$0;
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      DesktopBrowserController desktopBrowserController = this.$controller;
      param1Object = this.$fullscreenController;
      State<DesktopBrowserState> state = this.$browserState$delegate;
      try {
        if (desktopBrowserController.getBrowserCommandsAllowed()) {
          param1Object.setFullscreen(MainKt.main$lambda$0$12(state).getWindowFullscreen());
        } else {
          param1Object.restoreForPrivacy$AI_Browser_desktop_app();
        } 
        param1Object = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Object object = object;
      LocalDesktopCrashReporter localDesktopCrashReporter = this.$crashReporter;
      if (Result.exceptionOrNull-impl(object) != null) {
        Object object1 = object = Result.exceptionOrNull-impl(object);
        localDesktopCrashReporter.record("fullscreen_transition", (Throwable)object1);
      } else {
        Result.exceptionOrNull-impl(object);
      } 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      MainKt$main$1$5$7$1 mainKt$main$1$5$7$1;
      (mainKt$main$1$5$7$1 = new MainKt$main$1$5$7$1(this.$controller, this.$fullscreenController, this.$browserState$delegate, this.$crashReporter, (Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)mainKt$main$1$5$7$1;
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.MainKt$main$1$5$9$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class MainKt$main$1$5$9$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    MainKt$main$1$5$9$1(FrameWindowScope param1FrameWindowScope, Continuation<? super MainKt$main$1$5$9$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      this.$this_Window.getWindow().setMinimumSize(new Dimension(900, 600));
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new MainKt$main$1$5$9$1(this.$this_Window, (Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000#\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\020\013\n\002\b\002\n\002\020\002\n\002\b\t*\001\000\b\n\030\0002\0020\001J\020\020\006\032\0020\0072\006\020\b\032\0020\003H\026J\016\020\t\032\0020\nH@¢\006\002\020\013J\016\020\f\032\0020\nH@¢\006\002\020\013J\020\020\020\032\0020\n2\006\020\021\032\0020\007H\026J\b\020\022\032\0020\nH\026R\024\020\002\032\0020\0038VX\004¢\006\006\032\004\b\004\020\005R\024\020\r\032\0020\0078VX\004¢\006\006\032\004\b\016\020\017¨\006\023"}, d2 = {"com/aibrowser/desktop/MainKt$main$1$5$gate$1$1", "Lcom/aibrowser/desktop/DesktopPrivacyTarget;", "privacyEpoch", "", "getPrivacyEpoch", "()J", "authorizePrivacyEpoch", "", "expectedEpoch", "initialize", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAfterPrivacy", "readyToReveal", "getReadyToReveal", "()Z", "setPrivacyShielded", "shielded", "prepareForPrivacy", "AI Browser:desktop-app"})
  public static final class MainKt$main$1$5$gate$1$1 implements DesktopPrivacyTarget {
    MainKt$main$1$5$gate$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopFullscreenWindowController param1DesktopFullscreenWindowController, DesktopPrivacyCurtain param1DesktopPrivacyCurtain) {}
    
    public final long getPrivacyEpoch() {
      return this.$controller.getPrivacyEpoch();
    }
    
    public final boolean authorizePrivacyEpoch(long param1Long) {
      return this.$controller.authorizePrivacyEpoch(param1Long);
    }
    
    public final Object initialize(Continuation<? super Unit> param1Continuation) {
      if (this.$controller.initialize(param1Continuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
        return this.$controller.initialize(param1Continuation); 
      this.$controller.initialize(param1Continuation);
      return Unit.INSTANCE;
    }
    
    public final Object resumeAfterPrivacy(Continuation<? super Unit> param1Continuation) {
      this.$fullscreenController.restoreForPrivacy$AI_Browser_desktop_app();
      if (this.$controller.resumeAfterPrivacy(param1Continuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
        return this.$controller.resumeAfterPrivacy(param1Continuation); 
      this.$controller.resumeAfterPrivacy(param1Continuation);
      return Unit.INSTANCE;
    }
    
    public final boolean getReadyToReveal() {
      return (this.$curtain.getReadyToReveal() && this.$controller.getReadyToReveal());
    }
    
    public final void setPrivacyShielded(boolean param1Boolean) {
      if (param1Boolean) {
        this.$curtain.shield(this.$controller::setPrivacyShielded$lambda$0);
        return;
      } 
      if (this.$curtain.getReadyToReveal()) {
        this.$controller.setPrivacyShielded(false);
        this.$curtain.reveal();
      } 
    }
    
    public final void prepareForPrivacy() {
      this.$controller.prepareForPrivacy();
      this.$fullscreenController.restoreForPrivacy$AI_Browser_desktop_app();
    }
    
    private static final Unit setPrivacyShielded$lambda$0(DesktopBrowserController param1DesktopBrowserController) {
      param1DesktopBrowserController.setPrivacyShielded(true);
      return Unit.INSTANCE;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class MainKt$main$1$4$1 implements Function1<KeyEvent, Boolean> {
    MainKt$main$1$4$1(DesktopBrowserController param1DesktopBrowserController) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */