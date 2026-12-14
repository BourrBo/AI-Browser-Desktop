package com.aibrowser.desktop;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.BookmarkBorderKt;
import androidx.compose.material.icons.filled.BookmarkKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.MoreVertKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.SmartToyKt;
import androidx.compose.material.icons.filled.StopKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TooltipScope;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_desktopKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.model.DesktopBookmark;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopDownload;
import com.aibrowser.desktop.model.DesktopHistoryEntry;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.model.DesktopTab;
import java.awt.Component;
import java.util.Arrays;
import java.util.List;
import javax.swing.JPanel;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000ª\001\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\030\002\n\002\b\002\n\002\020\013\n\002\b\002\n\002\020\002\n\000\n\002\030\002\n\002\b\002\n\002\020\t\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\006\n\002\020\016\n\002\b\006\n\002\030\002\n\002\b\013\n\002\020\b\n\002\b\004\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\f\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\017\n\002\030\002\n\002\b\016\n\002\030\002\n\000\n\002\020 \n\002\b\006\n\002\020\007\n\002\b\002\032\030\020\b\032\0020\0012\006\020\t\032\0020\n2\006\020\013\032\0020\nH\000\032r\020\f\032\0020\r2\006\020\016\032\0020\0172\b\b\002\020\020\032\0020\n2\b\b\002\020\021\032\0020\0222\024\b\002\020\023\032\016\022\004\022\0020\022\022\004\022\0020\r0\0242\n\b\002\020\025\032\004\030\0010\0072\023\b\002\020\026\032\r\022\004\022\0020\r0\027¢\006\002\b\030H\001b\002\b\030b\f\b\032\022\b\b\033\022\004\b\b(\034¢\006\002\020\031\032N\020\035\032\0020\r2\006\020\021\032\0020\0222\022\020\023\032\016\022\004\022\0020\022\022\004\022\0020\r0\0242\021\020\026\032\r\022\004\022\0020\r0\027¢\006\002\b\030H\003b\002\b\030b\f\b\032\022\b\b\033\022\004\b\b(\034¢\006\002\020\036\0321\020\037\032\0020\r2\006\020\016\032\0020\0172\b\020\025\032\004\030\0010\007H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020 \032\037\020$\032\0020\rH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020%\032'\020&\032\0020\r2\006\020'\032\0020(H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020)\0327\020*\032\0020\r2\006\020'\032\0020(2\006\020+\032\0020\n2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020,\032/\020-\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032M\0201\032\0020\r2\006\0202\032\0020\n2\021\0203\032\r\022\004\022\0020\r0\027¢\006\002\b\0302\021\0204\032\r\022\004\022\0020\r0\027¢\006\002\b\030H\001b\002\b\030b\f\b\032\022\b\b\033\022\004\b\b(6¢\006\002\0205\0327\0207\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\0172\006\0202\032\0020\nH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0208\032?\0209\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\0172\006\0202\032\0020\n2\006\020:\032\0020;H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020<\0327\020=\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\0172\006\0202\032\0020\nH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0208\032/\020>\032\0020\r2\006\020?\032\0020@2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020A\0329\020B\032\0020\r2\006\020'\032\0020(2\006\020\016\032\0020\0172\b\b\002\020C\032\0020DH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020E\032/\020F\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032-\020G\032\0020\r2\f\020H\032\b\022\004\022\0020\r0\027H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020I\0327\020J\032\0020\r2\006\020?\032\0020@2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020K\032U\020L\032\0020\r2\006\020M\032\0020(2\022\020N\032\016\022\004\022\0020(\022\004\022\0020\r0\0242\006\020O\032\0020\n2\006\020P\032\0020Q2\b\b\002\020C\032\0020DH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020R\032E\020S\032\0020\r2\006\020T\032\0020(2\006\020U\032\0020V2\006\020W\032\0020\n2\f\020X\032\b\022\004\022\0020\r0\027H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020Y\0327\020Z\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\0172\006\020[\032\0020;H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020\\\032E\020]\032\0020\r2\006\020U\032\0020V2\006\020T\032\0020(2\006\020^\032\0020\n2\f\020X\032\b\022\004\022\0020\r0\027H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020_\032A\020`\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\0172\006\020:\032\0020;2\b\b\002\020a\032\0020\nH\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020b\032/\020c\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032\020\020d\032\0020(2\006\020e\032\0020fH\002\032/\020g\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032/\020h\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032/\020i\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032/\020j\032\0020\r2\006\020.\032\0020/2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\0200\032'\020k\032\0020\r2\006\020'\032\0020(H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020)\032O\020l\032\0020\r2\006\020m\032\0020(2\006\020n\032\0020(2\f\020o\032\b\022\004\022\0020\r0\0272\020\b\002\020p\032\n\022\004\022\0020\r\030\0010\027H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020q\032\020\020r\032\0020(2\006\020M\032\0020\022H\002\032S\020s\032\0020\r2\b\020t\032\004\030\0010u2\f\020v\032\b\022\004\022\0020u0w2\f\020x\032\b\022\004\022\0020\r0\0272\f\020y\032\b\022\004\022\0020\r0\027H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020z\032/\020{\032\0020\r2\006\020?\032\0020@2\006\020\016\032\0020\017H\003b\002\b\030b\f\b!\022\b\b\"\022\004\b\b(#¢\006\002\020A\"\016\020\000\032\0020\001X\004¢\006\002\n\000\"\016\020\002\032\0020\001X\004¢\006\002\n\000\"\016\020\003\032\0020\001X\004¢\006\002\n\000\"\016\020\004\032\0020\001X\004¢\006\002\n\000\"\026\020\005\032\n\022\006\022\004\030\0010\0070\006X\004¢\006\002\n\000¨\006|²\006\n\020.\032\0020/X\002²\006\n\020}\032\0020~X\002²\006\n\020\032\0020(X\002²\006\r\020\001\032\004\030\0010;X\002"}, d2 = {"BrowserDark", "Landroidx/compose/material3/ColorScheme;", "BrowserLight", "BrowserDarkHighContrast", "BrowserLightHighContrast", "LocalDesktopAppLockSettings", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;", "originalDesktopColorScheme", "dark", "", "highContrast", "DesktopBrowserApp", "", "controller", "Lcom/aibrowser/desktop/DesktopBrowserController;", "revealed", "privacyEpoch", "", "onNeutralDrawn", "Lkotlin/Function1;", "lockSettings", "lockScreen", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/aibrowser/desktop/DesktopBrowserController;ZJLkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "LockedDesktopBrowserSurface", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "RevealedDesktopBrowserSurface", "(Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "NeutralPrivacyScreen", "(Landroidx/compose/runtime/Composer;I)V", "InitializationScreen", "message", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "FatalErrorScreen", "repairAvailable", "(Ljava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "BrowserWorkspace", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "RetainedBrowserContent", "fullscreen", "chrome", "browser", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "[0[0][0]]", "BrowserContentArea", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZLandroidx/compose/runtime/Composer;I)V", "BrowserSideChrome", "windowWidthDp", "", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZILandroidx/compose/runtime/Composer;I)V", "BrowserPageContent", "WebAppToolbar", "tab", "Lcom/aibrowser/desktop/model/DesktopTab;", "(Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "StatusBanner", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TabStrip", "TabCloseButton", "onClose", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BrowserToolbar", "(Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V", "CompactAddressField", "value", "onValueChange", "privateMode", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ToolbarIcon", "label", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "enabled", "action", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "NavigationRail", "widthDp", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ILandroidx/compose/runtime/Composer;I)V", "RailButton", "selected", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LibraryPanel", "rightAttached", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;IZLandroidx/compose/runtime/Composer;II)V", "LibraryPanelHeader", "panelTitle", "panel", "Lcom/aibrowser/desktop/model/DesktopPanel;", "LibraryPanelContent", "BookmarkList", "HistoryList", "DownloadList", "EmptyLibrary", "LibraryRow", "title", "url", "onOpen", "onRemove", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "formatBytes", "ChromiumSurface", "component", "Ljava/awt/Component;", "liveComponents", "", "onAttached", "onDetached", "(Ljava/awt/Component;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RendererError", "AI Browser:desktop-app", "animatedProgress", "", "address", "requestedWidth"})
public final class DesktopBrowserAppKt {
  private static final ColorScheme BrowserDark = ColorSchemeKt.darkColorScheme-_VG5OTI$default(ColorKt.Color(4288465663L), ColorKt.Color(4278202968L), 0L, 0L, 0L, ColorKt.Color(4290234856L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4279111958L), 0L, ColorKt.Color(4279572767L), 0L, ColorKt.Color(4280297006L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4282008914L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67280932, 65535, null);
  
  private static final ColorScheme BrowserLight = ColorSchemeKt.lightColorScheme-_VG5OTI$default(ColorKt.Color(4279721640L), Color.access$getWhite$cp(), 0L, 0L, 0L, ColorKt.Color(4282539906L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4294441468L), 0L, ColorKt.Color(4294967295L), 0L, ColorKt.Color(4293324019L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4285429893L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67280932, 65535, null);
  
  private static final ColorScheme BrowserDarkHighContrast;
  
  private static final ColorScheme BrowserLightHighContrast;
  
  private static final ProvidableCompositionLocal<DesktopAppLockSettingsActions> LocalDesktopAppLockSettings = CompositionLocalKt.staticCompositionLocalOf(DesktopBrowserAppKt::LocalDesktopAppLockSettings$lambda$0);
  
  public static final ColorScheme originalDesktopColorScheme(boolean paramBoolean1, boolean paramBoolean2) {
    return (paramBoolean2 && paramBoolean1) ? BrowserDarkHighContrast : (paramBoolean2 ? BrowserLightHighContrast : (paramBoolean1 ? BrowserDark : BrowserLight));
  }
  
  public static final void DesktopBrowserApp(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, long paramLong, Function1<? super Long, Unit> paramFunction1, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Function2<? super Composer, ? super Integer, Unit> paramFunction2, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'controller'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload #7
    //   8: ldc 1192854933
    //   10: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   15: astore #7
    //   17: iload #8
    //   19: istore #10
    //   21: iload #8
    //   23: bipush #6
    //   25: iand
    //   26: ifne -> 69
    //   29: iload #10
    //   31: iload #8
    //   33: bipush #8
    //   35: iand
    //   36: ifne -> 50
    //   39: aload #7
    //   41: aload_0
    //   42: invokeinterface changed : (Ljava/lang/Object;)Z
    //   47: goto -> 58
    //   50: aload #7
    //   52: aload_0
    //   53: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   58: ifeq -> 65
    //   61: iconst_4
    //   62: goto -> 66
    //   65: iconst_2
    //   66: ior
    //   67: istore #10
    //   69: iload #9
    //   71: iconst_2
    //   72: iand
    //   73: ifeq -> 83
    //   76: iload #10
    //   78: bipush #48
    //   80: goto -> 111
    //   83: iload #8
    //   85: bipush #48
    //   87: iand
    //   88: ifne -> 114
    //   91: iload #10
    //   93: aload #7
    //   95: iload_1
    //   96: invokeinterface changed : (Z)Z
    //   101: ifeq -> 109
    //   104: bipush #32
    //   106: goto -> 111
    //   109: bipush #16
    //   111: ior
    //   112: istore #10
    //   114: iload #9
    //   116: iconst_4
    //   117: iand
    //   118: ifeq -> 129
    //   121: iload #10
    //   123: sipush #384
    //   126: goto -> 160
    //   129: iload #8
    //   131: sipush #384
    //   134: iand
    //   135: ifne -> 163
    //   138: iload #10
    //   140: aload #7
    //   142: lload_2
    //   143: invokeinterface changed : (J)Z
    //   148: ifeq -> 157
    //   151: sipush #256
    //   154: goto -> 160
    //   157: sipush #128
    //   160: ior
    //   161: istore #10
    //   163: iload #9
    //   165: bipush #8
    //   167: iand
    //   168: ifeq -> 179
    //   171: iload #10
    //   173: sipush #3072
    //   176: goto -> 211
    //   179: iload #8
    //   181: sipush #3072
    //   184: iand
    //   185: ifne -> 214
    //   188: iload #10
    //   190: aload #7
    //   192: aload #4
    //   194: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   199: ifeq -> 208
    //   202: sipush #2048
    //   205: goto -> 211
    //   208: sipush #1024
    //   211: ior
    //   212: istore #10
    //   214: iload #9
    //   216: bipush #16
    //   218: iand
    //   219: ifeq -> 230
    //   222: iload #10
    //   224: sipush #24576
    //   227: goto -> 282
    //   230: iload #8
    //   232: sipush #24576
    //   235: iand
    //   236: ifne -> 285
    //   239: iload #10
    //   241: iload #8
    //   243: ldc 32768
    //   245: iand
    //   246: ifne -> 261
    //   249: aload #7
    //   251: aload #5
    //   253: invokeinterface changed : (Ljava/lang/Object;)Z
    //   258: goto -> 270
    //   261: aload #7
    //   263: aload #5
    //   265: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   270: ifeq -> 279
    //   273: sipush #16384
    //   276: goto -> 282
    //   279: sipush #8192
    //   282: ior
    //   283: istore #10
    //   285: iload #9
    //   287: bipush #32
    //   289: iand
    //   290: ifeq -> 300
    //   293: iload #10
    //   295: ldc 196608
    //   297: goto -> 329
    //   300: iload #8
    //   302: ldc 196608
    //   304: iand
    //   305: ifne -> 332
    //   308: iload #10
    //   310: aload #7
    //   312: aload #6
    //   314: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   319: ifeq -> 327
    //   322: ldc 131072
    //   324: goto -> 329
    //   327: ldc 65536
    //   329: ior
    //   330: istore #10
    //   332: aload #7
    //   334: iload #10
    //   336: ldc 74899
    //   338: iand
    //   339: ldc 74898
    //   341: if_icmpeq -> 348
    //   344: iconst_1
    //   345: goto -> 349
    //   348: iconst_0
    //   349: iload #10
    //   351: iconst_1
    //   352: iand
    //   353: invokeinterface shouldExecute : (ZI)Z
    //   358: ifeq -> 581
    //   361: iload #9
    //   363: iconst_2
    //   364: iand
    //   365: ifeq -> 370
    //   368: iconst_0
    //   369: istore_1
    //   370: iload #9
    //   372: iconst_4
    //   373: iand
    //   374: ifeq -> 379
    //   377: lconst_0
    //   378: lstore_2
    //   379: iload #9
    //   381: bipush #8
    //   383: iand
    //   384: ifeq -> 441
    //   387: aload #7
    //   389: dup
    //   390: astore #4
    //   392: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   397: dup
    //   398: astore #11
    //   400: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   403: pop
    //   404: invokestatic getEmpty : ()Ljava/lang/Object;
    //   407: if_acmpne -> 431
    //   410: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   415: astore #11
    //   417: aload #4
    //   419: aload #11
    //   421: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   426: aload #11
    //   428: goto -> 433
    //   431: aload #11
    //   433: checkcast kotlin/jvm/functions/Function1
    //   436: dup
    //   437: astore #4
    //   439: astore #4
    //   441: iload #9
    //   443: bipush #16
    //   445: iand
    //   446: ifeq -> 452
    //   449: aconst_null
    //   450: astore #5
    //   452: iload #9
    //   454: bipush #32
    //   456: iand
    //   457: ifeq -> 469
    //   460: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   463: pop
    //   464: invokestatic getLambda$-1121056592$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   467: astore #6
    //   469: iload_1
    //   470: ifeq -> 480
    //   473: aload_0
    //   474: invokevirtual getBrowserCommandsAllowed : ()Z
    //   477: ifne -> 536
    //   480: aload #7
    //   482: ldc -217747272
    //   484: invokeinterface startReplaceGroup : (I)V
    //   489: lload_2
    //   490: aload #4
    //   492: aload #6
    //   494: aload #7
    //   496: bipush #14
    //   498: iload #10
    //   500: bipush #6
    //   502: ishr
    //   503: iand
    //   504: bipush #112
    //   506: iload #10
    //   508: bipush #6
    //   510: ishr
    //   511: iand
    //   512: ior
    //   513: sipush #896
    //   516: iload #10
    //   518: bipush #9
    //   520: ishr
    //   521: iand
    //   522: ior
    //   523: invokestatic LockedDesktopBrowserSurface : (JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   526: aload #7
    //   528: invokeinterface endReplaceGroup : ()V
    //   533: goto -> 578
    //   536: aload #7
    //   538: ldc -217657434
    //   540: invokeinterface startReplaceGroup : (I)V
    //   545: aload_0
    //   546: aload #5
    //   548: aload #7
    //   550: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   553: bipush #14
    //   555: iload #10
    //   557: iand
    //   558: ior
    //   559: bipush #112
    //   561: iload #10
    //   563: bipush #9
    //   565: ishr
    //   566: iand
    //   567: ior
    //   568: invokestatic RevealedDesktopBrowserSurface : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V
    //   571: aload #7
    //   573: invokeinterface endReplaceGroup : ()V
    //   578: goto -> 588
    //   581: aload #7
    //   583: invokeinterface skipToGroupEnd : ()V
    //   588: aload #7
    //   590: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   595: dup
    //   596: ifnull -> 623
    //   599: aload_0
    //   600: iload_1
    //   601: lload_2
    //   602: aload #4
    //   604: aload #5
    //   606: aload #6
    //   608: iload #8
    //   610: iload #9
    //   612: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;ZJLkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Lkotlin/jvm/functions/Function2;II)Lkotlin/jvm/functions/Function2;
    //   617: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   622: return
    //   623: pop
    //   624: return
  }
  
  private static final void LockedDesktopBrowserSurface(long paramLong, Function1<? super Long, Unit> paramFunction1, Function2<? super Composer, ? super Integer, Unit> paramFunction2, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -1398167461
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #6
    //   25: aload #4
    //   27: lload_0
    //   28: invokeinterface changed : (J)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #6
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 75
    //   52: iload #6
    //   54: aload #4
    //   56: aload_2
    //   57: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   62: ifeq -> 70
    //   65: bipush #32
    //   67: goto -> 72
    //   70: bipush #16
    //   72: ior
    //   73: istore #6
    //   75: iload #5
    //   77: sipush #384
    //   80: iand
    //   81: ifne -> 109
    //   84: iload #6
    //   86: aload #4
    //   88: aload_3
    //   89: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   94: ifeq -> 103
    //   97: sipush #256
    //   100: goto -> 106
    //   103: sipush #128
    //   106: ior
    //   107: istore #6
    //   109: aload #4
    //   111: iload #6
    //   113: sipush #147
    //   116: iand
    //   117: sipush #146
    //   120: if_icmpeq -> 127
    //   123: iconst_1
    //   124: goto -> 128
    //   127: iconst_0
    //   128: iload #6
    //   130: iconst_1
    //   131: iand
    //   132: invokeinterface shouldExecute : (ZI)Z
    //   137: ifeq -> 212
    //   140: getstatic com/aibrowser/desktop/DesktopEdition.INSTANCE : Lcom/aibrowser/desktop/DesktopEdition;
    //   143: pop
    //   144: invokestatic getCurrent : ()Lcom/aibrowser/core/branding/BrowserEdition;
    //   147: dup
    //   148: astore #6
    //   150: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   153: if_acmpne -> 162
    //   156: getstatic com/aibrowser/desktop/model/DesktopThemePreference.DARK : Lcom/aibrowser/desktop/model/DesktopThemePreference;
    //   159: goto -> 173
    //   162: aload #6
    //   164: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   167: invokevirtual getDefaultTheme : ()Ljava/lang/String;
    //   170: invokestatic valueOf : (Ljava/lang/String;)Lcom/aibrowser/desktop/model/DesktopThemePreference;
    //   173: astore #7
    //   175: aload #6
    //   177: aload #7
    //   179: iconst_0
    //   180: ldc 182566388
    //   182: iconst_1
    //   183: aload_2
    //   184: lload_0
    //   185: aload_3
    //   186: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;
    //   191: aload #4
    //   193: bipush #54
    //   195: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   198: checkcast kotlin/jvm/functions/Function2
    //   201: aload #4
    //   203: sipush #3456
    //   206: invokestatic DesktopEditionTheme : (Lcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/model/DesktopThemePreference;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   209: goto -> 219
    //   212: aload #4
    //   214: invokeinterface skipToGroupEnd : ()V
    //   219: aload #4
    //   221: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   226: dup
    //   227: ifnull -> 246
    //   230: lload_0
    //   231: aload_2
    //   232: aload_3
    //   233: iload #5
    //   235: <illegal opcode> invoke : (JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;I)Lkotlin/jvm/functions/Function2;
    //   240: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   245: return
    //   246: pop
    //   247: return
  }
  
  private static final void RevealedDesktopBrowserSurface(DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -533649061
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
    //   127: ifeq -> 203
    //   130: aload_0
    //   131: invokevirtual getState : ()Lkotlinx/coroutines/flow/StateFlow;
    //   134: aconst_null
    //   135: aload_2
    //   136: iconst_0
    //   137: iconst_1
    //   138: invokestatic collectAsState : (Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;
    //   141: astore #4
    //   143: getstatic com/aibrowser/desktop/DesktopEdition.INSTANCE : Lcom/aibrowser/desktop/DesktopEdition;
    //   146: pop
    //   147: invokestatic getCurrent : ()Lcom/aibrowser/core/branding/BrowserEdition;
    //   150: aload #4
    //   152: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   155: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   158: invokevirtual getTheme : ()Lcom/aibrowser/desktop/model/DesktopThemePreference;
    //   161: aload #4
    //   163: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   166: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   169: invokevirtual getHighContrast : ()Z
    //   172: ldc -1382017484
    //   174: iconst_1
    //   175: aload_0
    //   176: aload_1
    //   177: aload #4
    //   179: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function2;
    //   184: aload_2
    //   185: bipush #54
    //   187: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   190: checkcast kotlin/jvm/functions/Function2
    //   193: aload_2
    //   194: sipush #3072
    //   197: invokestatic DesktopEditionTheme : (Lcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/model/DesktopThemePreference;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   200: goto -> 209
    //   203: aload_2
    //   204: invokeinterface skipToGroupEnd : ()V
    //   209: aload_2
    //   210: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   215: dup
    //   216: ifnull -> 233
    //   219: aload_0
    //   220: aload_1
    //   221: iload_3
    //   222: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;I)Lkotlin/jvm/functions/Function2;
    //   227: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   232: return
    //   233: pop
    //   234: return
  }
  
  private static final void NeutralPrivacyScreen(Composer paramComposer, int paramInt) {
    if ((paramComposer = paramComposer.startRestartGroup(1382047669)).shouldExecute((paramInt != 0), paramInt & 0x1)) {
      Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxSize$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl(40.0F));
      Alignment.Horizontal horizontal = Alignment.Companion.getCenterHorizontally();
      Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.getCenter();
      modifier = modifier;
      Arrangement.Vertical vertical = (Arrangement.Vertical)horizontalOrVertical;
      horizontal = horizontal;
      Composer composer3 = paramComposer;
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal, composer3, 54);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer2;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2 = composer3, 0));
      CompositionLocalMap compositionLocalMap = composer2.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer2, modifier);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer2 = composer2).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer2.startReusableNode();
      if (composer2.getInserting()) {
        composer2.createNode(function0);
      } else {
        composer2.useNode();
      } 
      Composer composer5;
      Updater.set-impl(composer5 = composer5 = composer2, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer5, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer5, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer5, modifier, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer2;
      composer1 = composer1;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      SurfaceKt.Surface-T9BRK9s(null, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24.0F)), MaterialTheme.getColorScheme(composer1, 6).getPrimaryContainer-0d7_KjU(), 0L, 0.0F, 0.0F, null, ComposableSingletons$DesktopBrowserAppKt.getLambda$-1183730236$AI_Browser_desktop_app(), composer1, 12582912, 121);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(20.0F)), composer1, 6);
      CompositionLocal compositionLocal = (CompositionLocal)DesktopEditionThemeKt.getLocalDesktopEdition();
      Composer composer4;
      Object object = ((BrowserEdition)(object = (composer4 = composer1).consume(compositionLocal))).getIdentity().getDisplayName() + " is locked";
      TextStyle textStyle = MaterialTheme.getTypography(composer1, 6).getHeadlineSmall();
      FontWeight fontWeight = FontWeight.access$getSemiBold$cp();
      TextKt.Text-Nvy7gAk((String)object, null, 0L, null, 0L, null, fontWeight, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer1, 1572864, 0, 131006);
      SpacerKt.Spacer(SizeKt.height-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(8.0F)), composer1, 6);
      composer2.endNode();
    } else {
      paramComposer.skipToGroupEnd();
    } 
    if (paramComposer.endRestartGroup() != null) {
      paramComposer.endRestartGroup().updateScope(paramInt::NeutralPrivacyScreen$lambda$1);
      return;
    } 
    paramComposer.endRestartGroup();
  }
  
  private static final void InitializationScreen(String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 1804727299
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
    //   57: ifeq -> 603
    //   60: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   63: checkcast androidx/compose/ui/Modifier
    //   66: fconst_0
    //   67: iconst_1
    //   68: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   71: astore #4
    //   73: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   76: pop
    //   77: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   80: astore #5
    //   82: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   85: pop
    //   86: invokestatic getCenter : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   89: astore #6
    //   91: aload #4
    //   93: astore #4
    //   95: aload #6
    //   97: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   100: astore #6
    //   102: aload #5
    //   104: astore #5
    //   106: aload_1
    //   107: astore #7
    //   109: aload #6
    //   111: aload #5
    //   113: aload #7
    //   115: bipush #54
    //   117: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   120: astore #5
    //   122: aload #4
    //   124: astore #4
    //   126: aload #5
    //   128: astore #5
    //   130: aload #7
    //   132: dup
    //   133: astore #6
    //   135: iconst_0
    //   136: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   139: invokestatic hashCode : (J)I
    //   142: istore #7
    //   144: aload #6
    //   146: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   151: astore #8
    //   153: aload #6
    //   155: aload #4
    //   157: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   160: astore #4
    //   162: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   165: pop
    //   166: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   169: astore #9
    //   171: aload #6
    //   173: dup
    //   174: astore #6
    //   176: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   181: instanceof androidx/compose/runtime/Applier
    //   184: ifne -> 190
    //   187: invokestatic invalidApplier : ()V
    //   190: aload #6
    //   192: invokeinterface startReusableNode : ()V
    //   197: aload #6
    //   199: invokeinterface getInserting : ()Z
    //   204: ifeq -> 219
    //   207: aload #6
    //   209: aload #9
    //   211: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   216: goto -> 226
    //   219: aload #6
    //   221: invokeinterface useNode : ()V
    //   226: aload #6
    //   228: dup
    //   229: astore #9
    //   231: dup
    //   232: astore #9
    //   234: aload #5
    //   236: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   239: pop
    //   240: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   243: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   246: aload #9
    //   248: aload #8
    //   250: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   253: pop
    //   254: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   257: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   260: aload #9
    //   262: iload #7
    //   264: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   267: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   270: pop
    //   271: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   274: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   277: aload #9
    //   279: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   282: pop
    //   283: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   286: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   289: aload #9
    //   291: aload #4
    //   293: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   296: pop
    //   297: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   300: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   303: aload #6
    //   305: astore #4
    //   307: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   310: aload #4
    //   312: astore #4
    //   314: checkcast androidx/compose/foundation/layout/ColumnScope
    //   317: pop
    //   318: aconst_null
    //   319: ldc 24.0
    //   321: invokestatic constructor-impl : (F)F
    //   324: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   327: checkcast androidx/compose/ui/graphics/Shape
    //   330: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   333: pop
    //   334: aload #4
    //   336: bipush #6
    //   338: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   341: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   344: lconst_0
    //   345: fconst_0
    //   346: fconst_0
    //   347: aconst_null
    //   348: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   351: pop
    //   352: invokestatic getLambda$-213368110$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   355: aload #4
    //   357: ldc 12582912
    //   359: bipush #121
    //   361: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   364: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   367: checkcast androidx/compose/ui/Modifier
    //   370: ldc 22.0
    //   372: invokestatic constructor-impl : (F)F
    //   375: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   378: aload #4
    //   380: bipush #6
    //   382: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   385: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   388: checkcast androidx/compose/runtime/CompositionLocal
    //   391: astore #7
    //   393: aload #4
    //   395: dup
    //   396: astore #8
    //   398: aload #7
    //   400: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   405: dup
    //   406: astore #5
    //   408: checkcast com/aibrowser/core/branding/BrowserEdition
    //   411: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   414: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   417: astore #5
    //   419: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   422: pop
    //   423: aload #4
    //   425: bipush #6
    //   427: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   430: invokevirtual getHeadlineMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   433: astore #7
    //   435: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   438: pop
    //   439: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   442: astore #8
    //   444: aload #5
    //   446: aconst_null
    //   447: lconst_0
    //   448: aconst_null
    //   449: lconst_0
    //   450: aconst_null
    //   451: aload #8
    //   453: aconst_null
    //   454: lconst_0
    //   455: aconst_null
    //   456: aconst_null
    //   457: lconst_0
    //   458: iconst_0
    //   459: iconst_0
    //   460: iconst_0
    //   461: iconst_0
    //   462: aconst_null
    //   463: aload #7
    //   465: aload #4
    //   467: ldc 1572864
    //   469: iconst_0
    //   470: ldc 131006
    //   472: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   475: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   478: checkcast androidx/compose/ui/Modifier
    //   481: ldc 10.0
    //   483: invokestatic constructor-impl : (F)F
    //   486: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   489: aload #4
    //   491: bipush #6
    //   493: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   496: aload_0
    //   497: aconst_null
    //   498: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   501: pop
    //   502: aload #4
    //   504: bipush #6
    //   506: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   509: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   512: aconst_null
    //   513: lconst_0
    //   514: aconst_null
    //   515: aconst_null
    //   516: aconst_null
    //   517: lconst_0
    //   518: aconst_null
    //   519: aconst_null
    //   520: lconst_0
    //   521: iconst_0
    //   522: iconst_0
    //   523: iconst_0
    //   524: iconst_0
    //   525: aconst_null
    //   526: aconst_null
    //   527: aload #4
    //   529: bipush #14
    //   531: iload_3
    //   532: iand
    //   533: iconst_0
    //   534: ldc 262138
    //   536: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   539: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   542: checkcast androidx/compose/ui/Modifier
    //   545: ldc 22.0
    //   547: invokestatic constructor-impl : (F)F
    //   550: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   553: aload #4
    //   555: bipush #6
    //   557: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   560: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   563: checkcast androidx/compose/ui/Modifier
    //   566: ldc 28.0
    //   568: invokestatic constructor-impl : (F)F
    //   571: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   574: lconst_0
    //   575: ldc 3.0
    //   577: invokestatic constructor-impl : (F)F
    //   580: lconst_0
    //   581: iconst_0
    //   582: fconst_0
    //   583: aload #4
    //   585: sipush #390
    //   588: bipush #58
    //   590: invokestatic CircularProgressIndicator-4lLiAd8 : (Landroidx/compose/ui/Modifier;JFJIFLandroidx/compose/runtime/Composer;II)V
    //   593: aload #6
    //   595: invokeinterface endNode : ()V
    //   600: goto -> 609
    //   603: aload_1
    //   604: invokeinterface skipToGroupEnd : ()V
    //   609: aload_1
    //   610: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   615: dup
    //   616: ifnull -> 632
    //   619: aload_0
    //   620: iload_2
    //   621: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function2;
    //   626: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   631: return
    //   632: pop
    //   633: return
  }
  
  private static final void FatalErrorScreen(String paramString, boolean paramBoolean, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -1417833979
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
    //   77: ifne -> 123
    //   80: iload #5
    //   82: iload #4
    //   84: sipush #512
    //   87: iand
    //   88: ifne -> 101
    //   91: aload_3
    //   92: aload_2
    //   93: invokeinterface changed : (Ljava/lang/Object;)Z
    //   98: goto -> 108
    //   101: aload_3
    //   102: aload_2
    //   103: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   108: ifeq -> 117
    //   111: sipush #256
    //   114: goto -> 120
    //   117: sipush #128
    //   120: ior
    //   121: istore #5
    //   123: aload_3
    //   124: iload #5
    //   126: sipush #147
    //   129: iand
    //   130: sipush #146
    //   133: if_icmpeq -> 140
    //   136: iconst_1
    //   137: goto -> 141
    //   140: iconst_0
    //   141: iload #5
    //   143: iconst_1
    //   144: iand
    //   145: invokeinterface shouldExecute : (ZI)Z
    //   150: ifeq -> 790
    //   153: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   156: checkcast androidx/compose/ui/Modifier
    //   159: fconst_0
    //   160: iconst_1
    //   161: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   164: ldc 40.0
    //   166: invokestatic constructor-impl : (F)F
    //   169: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   172: astore #6
    //   174: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   177: pop
    //   178: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   181: astore #7
    //   183: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   186: pop
    //   187: invokestatic getCenter : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   190: astore #8
    //   192: aload #6
    //   194: astore #6
    //   196: aload #8
    //   198: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   201: astore #8
    //   203: aload #7
    //   205: astore #7
    //   207: aload_3
    //   208: astore #9
    //   210: aload #8
    //   212: aload #7
    //   214: aload #9
    //   216: bipush #54
    //   218: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   221: astore #7
    //   223: aload #6
    //   225: astore #6
    //   227: aload #7
    //   229: astore #7
    //   231: aload #9
    //   233: dup
    //   234: astore #8
    //   236: iconst_0
    //   237: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   240: invokestatic hashCode : (J)I
    //   243: istore #9
    //   245: aload #8
    //   247: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   252: astore #10
    //   254: aload #8
    //   256: aload #6
    //   258: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   261: astore #6
    //   263: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   266: pop
    //   267: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   270: astore #11
    //   272: aload #8
    //   274: dup
    //   275: astore #8
    //   277: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   282: instanceof androidx/compose/runtime/Applier
    //   285: ifne -> 291
    //   288: invokestatic invalidApplier : ()V
    //   291: aload #8
    //   293: invokeinterface startReusableNode : ()V
    //   298: aload #8
    //   300: invokeinterface getInserting : ()Z
    //   305: ifeq -> 320
    //   308: aload #8
    //   310: aload #11
    //   312: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   317: goto -> 327
    //   320: aload #8
    //   322: invokeinterface useNode : ()V
    //   327: aload #8
    //   329: dup
    //   330: astore #11
    //   332: dup
    //   333: astore #11
    //   335: aload #7
    //   337: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   340: pop
    //   341: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   344: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   347: aload #11
    //   349: aload #10
    //   351: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   354: pop
    //   355: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   358: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   361: aload #11
    //   363: iload #9
    //   365: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   368: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   371: pop
    //   372: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   375: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   378: aload #11
    //   380: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   383: pop
    //   384: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   387: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   390: aload #11
    //   392: aload #6
    //   394: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   397: pop
    //   398: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   401: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   404: aload #8
    //   406: astore #6
    //   408: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   411: aload #6
    //   413: astore #6
    //   415: checkcast androidx/compose/foundation/layout/ColumnScope
    //   418: pop
    //   419: ldc 'Chromium could not start'
    //   421: aconst_null
    //   422: lconst_0
    //   423: aconst_null
    //   424: lconst_0
    //   425: aconst_null
    //   426: aconst_null
    //   427: aconst_null
    //   428: lconst_0
    //   429: aconst_null
    //   430: aconst_null
    //   431: lconst_0
    //   432: iconst_0
    //   433: iconst_0
    //   434: iconst_0
    //   435: iconst_0
    //   436: aconst_null
    //   437: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   440: pop
    //   441: aload #6
    //   443: bipush #6
    //   445: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   448: invokevirtual getHeadlineSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   451: aload #6
    //   453: bipush #6
    //   455: iconst_0
    //   456: ldc 131070
    //   458: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   461: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   464: checkcast androidx/compose/ui/Modifier
    //   467: ldc 12.0
    //   469: invokestatic constructor-impl : (F)F
    //   472: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   475: aload #6
    //   477: bipush #6
    //   479: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   482: aload_0
    //   483: aconst_null
    //   484: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   487: pop
    //   488: aload #6
    //   490: bipush #6
    //   492: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   495: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   498: aconst_null
    //   499: lconst_0
    //   500: aconst_null
    //   501: aconst_null
    //   502: aconst_null
    //   503: lconst_0
    //   504: aconst_null
    //   505: aconst_null
    //   506: lconst_0
    //   507: iconst_0
    //   508: iconst_0
    //   509: iconst_0
    //   510: iconst_0
    //   511: aconst_null
    //   512: aconst_null
    //   513: aload #6
    //   515: bipush #14
    //   517: iload #5
    //   519: iand
    //   520: iconst_0
    //   521: ldc 262138
    //   523: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   526: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   529: checkcast androidx/compose/ui/Modifier
    //   532: ldc 18.0
    //   534: invokestatic constructor-impl : (F)F
    //   537: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   540: aload #6
    //   542: bipush #6
    //   544: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   547: ldc 'Check the release log and ensure the bundled Chromium files were not quarantined.'
    //   549: aconst_null
    //   550: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   553: pop
    //   554: aload #6
    //   556: bipush #6
    //   558: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   561: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   564: aconst_null
    //   565: lconst_0
    //   566: aconst_null
    //   567: aconst_null
    //   568: aconst_null
    //   569: lconst_0
    //   570: aconst_null
    //   571: aconst_null
    //   572: lconst_0
    //   573: iconst_0
    //   574: iconst_0
    //   575: iconst_0
    //   576: iconst_0
    //   577: aconst_null
    //   578: aconst_null
    //   579: aload #6
    //   581: bipush #6
    //   583: iconst_0
    //   584: ldc 262138
    //   586: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   589: iload_1
    //   590: ifeq -> 764
    //   593: aload #6
    //   595: ldc 1034498878
    //   597: invokeinterface startReplaceGroup : (I)V
    //   602: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   605: checkcast androidx/compose/ui/Modifier
    //   608: ldc 18.0
    //   610: invokestatic constructor-impl : (F)F
    //   613: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   616: aload #6
    //   618: bipush #6
    //   620: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   623: aload #6
    //   625: astore #7
    //   627: iload #5
    //   629: sipush #896
    //   632: iand
    //   633: sipush #256
    //   636: if_icmpeq -> 658
    //   639: iload #5
    //   641: sipush #512
    //   644: iand
    //   645: ifeq -> 662
    //   648: aload_3
    //   649: aload_2
    //   650: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   655: ifeq -> 662
    //   658: iconst_1
    //   659: goto -> 663
    //   662: iconst_0
    //   663: istore #5
    //   665: aload #7
    //   667: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   672: astore #9
    //   674: iload #5
    //   676: ifne -> 691
    //   679: aload #9
    //   681: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   684: pop
    //   685: invokestatic getEmpty : ()Ljava/lang/Object;
    //   688: if_acmpne -> 718
    //   691: new com/aibrowser/desktop/DesktopBrowserAppKt$FatalErrorScreen$1$1$1
    //   694: dup
    //   695: aload_2
    //   696: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   699: checkcast kotlin/reflect/KFunction
    //   702: astore #5
    //   704: aload #7
    //   706: aload #5
    //   708: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   713: aload #5
    //   715: goto -> 720
    //   718: aload #9
    //   720: checkcast kotlin/reflect/KFunction
    //   723: dup
    //   724: astore #5
    //   726: checkcast kotlin/jvm/functions/Function0
    //   729: aconst_null
    //   730: iconst_0
    //   731: aconst_null
    //   732: aconst_null
    //   733: aconst_null
    //   734: aconst_null
    //   735: aconst_null
    //   736: aconst_null
    //   737: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   740: pop
    //   741: invokestatic getLambda$555393862$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   744: aload #6
    //   746: ldc 805306368
    //   748: sipush #510
    //   751: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   754: aload #6
    //   756: invokeinterface endReplaceGroup : ()V
    //   761: goto -> 780
    //   764: aload #6
    //   766: ldc 1034630535
    //   768: invokeinterface startReplaceGroup : (I)V
    //   773: aload #6
    //   775: invokeinterface endReplaceGroup : ()V
    //   780: aload #8
    //   782: invokeinterface endNode : ()V
    //   787: goto -> 796
    //   790: aload_3
    //   791: invokeinterface skipToGroupEnd : ()V
    //   796: aload_3
    //   797: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   802: dup
    //   803: ifnull -> 822
    //   806: aload_0
    //   807: iload_1
    //   808: aload_2
    //   809: iload #4
    //   811: <illegal opcode> invoke : (Ljava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   816: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   821: return
    //   822: pop
    //   823: return
  }
  
  private static final void BrowserWorkspace(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 169173030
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
    //   127: ifeq -> 470
    //   130: aload_0
    //   131: invokevirtual getWindowFullscreen : ()Z
    //   134: istore #4
    //   136: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   139: checkcast androidx/compose/ui/Modifier
    //   142: fconst_0
    //   143: iconst_1
    //   144: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   147: iload #4
    //   149: ifeq -> 162
    //   152: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   155: pop
    //   156: invokestatic access$getBlack$cp : ()J
    //   159: goto -> 169
    //   162: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   165: pop
    //   166: invokestatic access$getTransparent$cp : ()J
    //   169: aconst_null
    //   170: iconst_2
    //   171: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   174: astore #5
    //   176: aload_2
    //   177: astore #8
    //   179: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   182: pop
    //   183: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   186: astore #6
    //   188: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   191: pop
    //   192: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   195: astore #7
    //   197: aload #6
    //   199: aload #7
    //   201: aload #8
    //   203: iconst_0
    //   204: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   207: astore #6
    //   209: aload #5
    //   211: astore #5
    //   213: aload #6
    //   215: astore #6
    //   217: aload #8
    //   219: dup
    //   220: astore #7
    //   222: iconst_0
    //   223: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   226: invokestatic hashCode : (J)I
    //   229: istore #8
    //   231: aload #7
    //   233: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   238: astore #9
    //   240: aload #7
    //   242: aload #5
    //   244: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   247: astore #5
    //   249: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   252: pop
    //   253: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   256: astore #10
    //   258: aload #7
    //   260: dup
    //   261: astore #7
    //   263: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   268: instanceof androidx/compose/runtime/Applier
    //   271: ifne -> 277
    //   274: invokestatic invalidApplier : ()V
    //   277: aload #7
    //   279: invokeinterface startReusableNode : ()V
    //   284: aload #7
    //   286: invokeinterface getInserting : ()Z
    //   291: ifeq -> 306
    //   294: aload #7
    //   296: aload #10
    //   298: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   303: goto -> 313
    //   306: aload #7
    //   308: invokeinterface useNode : ()V
    //   313: aload #7
    //   315: dup
    //   316: astore #10
    //   318: dup
    //   319: astore #10
    //   321: aload #6
    //   323: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   326: pop
    //   327: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   330: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   333: aload #10
    //   335: aload #9
    //   337: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   340: pop
    //   341: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   344: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   347: aload #10
    //   349: iload #8
    //   351: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   354: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   357: pop
    //   358: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   361: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   364: aload #10
    //   366: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   369: pop
    //   370: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   373: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   376: aload #10
    //   378: aload #5
    //   380: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   383: pop
    //   384: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   387: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   390: aload #7
    //   392: astore #5
    //   394: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   397: aload #5
    //   399: astore #5
    //   401: checkcast androidx/compose/foundation/layout/ColumnScope
    //   404: astore #6
    //   406: iload #4
    //   408: ldc 123771469
    //   410: iconst_1
    //   411: aload_0
    //   412: aload_1
    //   413: aload #6
    //   415: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/foundation/layout/ColumnScope;)Lkotlin/jvm/functions/Function2;
    //   420: aload #5
    //   422: bipush #54
    //   424: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   427: checkcast kotlin/jvm/functions/Function2
    //   430: ldc -310192212
    //   432: iconst_1
    //   433: aload_0
    //   434: aload_1
    //   435: iload #4
    //   437: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Z)Lkotlin/jvm/functions/Function2;
    //   442: aload #5
    //   444: bipush #54
    //   446: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   449: checkcast kotlin/jvm/functions/Function2
    //   452: aload #5
    //   454: sipush #432
    //   457: invokestatic RetainedBrowserContent : (ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   460: aload #7
    //   462: invokeinterface endNode : ()V
    //   467: goto -> 476
    //   470: aload_2
    //   471: invokeinterface skipToGroupEnd : ()V
    //   476: aload_2
    //   477: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   482: dup
    //   483: ifnull -> 500
    //   486: aload_0
    //   487: aload_1
    //   488: iload_3
    //   489: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   494: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   499: return
    //   500: pop
    //   501: return
  }
  
  private static void RetainedBrowserContent(boolean paramBoolean, Function2<? super Composer, ? super Integer, Unit> paramFunction21, Function2<? super Composer, ? super Integer, Unit> paramFunction22, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'chrome'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'browser'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc -1485943999
    //   15: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   20: astore_3
    //   21: iload #4
    //   23: istore #5
    //   25: iload #4
    //   27: bipush #6
    //   29: iand
    //   30: ifne -> 53
    //   33: iload #5
    //   35: aload_3
    //   36: iload_0
    //   37: invokeinterface changed : (Z)Z
    //   42: ifeq -> 49
    //   45: iconst_4
    //   46: goto -> 50
    //   49: iconst_2
    //   50: ior
    //   51: istore #5
    //   53: iload #4
    //   55: bipush #48
    //   57: iand
    //   58: ifne -> 83
    //   61: iload #5
    //   63: aload_3
    //   64: aload_1
    //   65: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   70: ifeq -> 78
    //   73: bipush #32
    //   75: goto -> 80
    //   78: bipush #16
    //   80: ior
    //   81: istore #5
    //   83: iload #4
    //   85: sipush #384
    //   88: iand
    //   89: ifne -> 116
    //   92: iload #5
    //   94: aload_3
    //   95: aload_2
    //   96: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   101: ifeq -> 110
    //   104: sipush #256
    //   107: goto -> 113
    //   110: sipush #128
    //   113: ior
    //   114: istore #5
    //   116: aload_3
    //   117: iload #5
    //   119: sipush #147
    //   122: iand
    //   123: sipush #146
    //   126: if_icmpeq -> 133
    //   129: iconst_1
    //   130: goto -> 134
    //   133: iconst_0
    //   134: iload #5
    //   136: iconst_1
    //   137: iand
    //   138: invokeinterface shouldExecute : (ZI)Z
    //   143: ifeq -> 221
    //   146: iload_0
    //   147: ifne -> 185
    //   150: aload_3
    //   151: ldc -2063035959
    //   153: invokeinterface startReplaceGroup : (I)V
    //   158: aload_1
    //   159: aload_3
    //   160: bipush #14
    //   162: iload #5
    //   164: iconst_3
    //   165: ishr
    //   166: iand
    //   167: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   170: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   175: pop
    //   176: aload_3
    //   177: invokeinterface endReplaceGroup : ()V
    //   182: goto -> 199
    //   185: aload_3
    //   186: ldc 470402401
    //   188: invokeinterface startReplaceGroup : (I)V
    //   193: aload_3
    //   194: invokeinterface endReplaceGroup : ()V
    //   199: aload_2
    //   200: aload_3
    //   201: bipush #14
    //   203: iload #5
    //   205: bipush #6
    //   207: ishr
    //   208: iand
    //   209: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   212: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   217: pop
    //   218: goto -> 227
    //   221: aload_3
    //   222: invokeinterface skipToGroupEnd : ()V
    //   227: aload_3
    //   228: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   233: dup
    //   234: ifnull -> 253
    //   237: iload_0
    //   238: aload_1
    //   239: aload_2
    //   240: iload #4
    //   242: <illegal opcode> invoke : (ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;I)Lkotlin/jvm/functions/Function2;
    //   247: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   252: return
    //   253: pop
    //   254: return
  }
  
  private static final void BrowserContentArea(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -1569293797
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
    //   167: ifeq -> 215
    //   170: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   173: checkcast androidx/compose/ui/Modifier
    //   176: fconst_0
    //   177: iconst_1
    //   178: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   181: aconst_null
    //   182: iconst_0
    //   183: ldc -1865666299
    //   185: iconst_1
    //   186: iload_2
    //   187: aload_0
    //   188: aload_1
    //   189: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function3;
    //   194: aload_3
    //   195: bipush #54
    //   197: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   200: checkcast kotlin/jvm/functions/Function3
    //   203: aload_3
    //   204: sipush #3078
    //   207: bipush #6
    //   209: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   212: goto -> 221
    //   215: aload_3
    //   216: invokeinterface skipToGroupEnd : ()V
    //   221: aload_3
    //   222: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   227: dup
    //   228: ifnull -> 247
    //   231: aload_0
    //   232: aload_1
    //   233: iload_2
    //   234: iload #4
    //   236: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZI)Lkotlin/jvm/functions/Function2;
    //   241: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   246: return
    //   247: pop
    //   248: return
  }
  
  private static final void BrowserSideChrome(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, Composer paramComposer, int paramInt2) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -1754503017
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
    //   68: ifne -> 113
    //   71: iload #6
    //   73: iload #5
    //   75: bipush #64
    //   77: iand
    //   78: ifne -> 92
    //   81: aload #4
    //   83: aload_1
    //   84: invokeinterface changed : (Ljava/lang/Object;)Z
    //   89: goto -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: ifeq -> 108
    //   103: bipush #32
    //   105: goto -> 110
    //   108: bipush #16
    //   110: ior
    //   111: istore #6
    //   113: iload #5
    //   115: sipush #384
    //   118: iand
    //   119: ifne -> 147
    //   122: iload #6
    //   124: aload #4
    //   126: iload_2
    //   127: invokeinterface changed : (Z)Z
    //   132: ifeq -> 141
    //   135: sipush #256
    //   138: goto -> 144
    //   141: sipush #128
    //   144: ior
    //   145: istore #6
    //   147: iload #5
    //   149: sipush #3072
    //   152: iand
    //   153: ifne -> 181
    //   156: iload #6
    //   158: aload #4
    //   160: iload_3
    //   161: invokeinterface changed : (I)Z
    //   166: ifeq -> 175
    //   169: sipush #2048
    //   172: goto -> 178
    //   175: sipush #1024
    //   178: ior
    //   179: istore #6
    //   181: aload #4
    //   183: iload #6
    //   185: sipush #1171
    //   188: iand
    //   189: sipush #1170
    //   192: if_icmpeq -> 199
    //   195: iconst_1
    //   196: goto -> 200
    //   199: iconst_0
    //   200: iload #6
    //   202: iconst_1
    //   203: iand
    //   204: invokeinterface shouldExecute : (ZI)Z
    //   209: ifeq -> 519
    //   212: iload_2
    //   213: ifne -> 223
    //   216: aload_0
    //   217: invokevirtual getWebAppMode : ()Z
    //   220: ifeq -> 253
    //   223: aload #4
    //   225: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   230: dup
    //   231: ifnull -> 251
    //   234: aload_0
    //   235: aload_1
    //   236: iload_2
    //   237: iload_3
    //   238: iload #5
    //   240: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZII)Lkotlin/jvm/functions/Function2;
    //   245: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   250: return
    //   251: pop
    //   252: return
    //   253: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   256: checkcast androidx/compose/runtime/CompositionLocal
    //   259: astore #7
    //   261: aload #4
    //   263: dup
    //   264: astore #8
    //   266: aload #7
    //   268: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   273: dup
    //   274: astore #7
    //   276: checkcast com/aibrowser/core/branding/BrowserEdition
    //   279: iload_3
    //   280: invokestatic desktopEditionChrome : (Lcom/aibrowser/core/branding/BrowserEdition;I)Lcom/aibrowser/desktop/DesktopEditionChromePolicy;
    //   283: dup
    //   284: astore #7
    //   286: invokevirtual getVerticalTabs : ()Z
    //   289: ifeq -> 344
    //   292: aload #4
    //   294: ldc 1844757878
    //   296: invokeinterface startReplaceGroup : (I)V
    //   301: aload_0
    //   302: aload_1
    //   303: aload #7
    //   305: invokevirtual getSidebarWidthDp : ()I
    //   308: aload #4
    //   310: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   313: bipush #14
    //   315: iload #6
    //   317: iand
    //   318: ior
    //   319: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   322: iconst_3
    //   323: ishl
    //   324: ior
    //   325: bipush #112
    //   327: iload #6
    //   329: iand
    //   330: ior
    //   331: invokestatic ForgeWorkspaceSidebar : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ILandroidx/compose/runtime/Composer;I)V
    //   334: aload #4
    //   336: invokeinterface endReplaceGroup : ()V
    //   341: goto -> 360
    //   344: aload #4
    //   346: ldc 1352979915
    //   348: invokeinterface startReplaceGroup : (I)V
    //   353: aload #4
    //   355: invokeinterface endReplaceGroup : ()V
    //   360: aload #7
    //   362: invokevirtual getNavigationRail : ()Z
    //   365: ifeq -> 420
    //   368: aload #4
    //   370: ldc 1844760911
    //   372: invokeinterface startReplaceGroup : (I)V
    //   377: aload_0
    //   378: aload_1
    //   379: aload #7
    //   381: invokevirtual getSidebarWidthDp : ()I
    //   384: aload #4
    //   386: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   389: bipush #14
    //   391: iload #6
    //   393: iand
    //   394: ior
    //   395: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   398: iconst_3
    //   399: ishl
    //   400: ior
    //   401: bipush #112
    //   403: iload #6
    //   405: iand
    //   406: ior
    //   407: invokestatic NavigationRail : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ILandroidx/compose/runtime/Composer;I)V
    //   410: aload #4
    //   412: invokeinterface endReplaceGroup : ()V
    //   417: goto -> 436
    //   420: aload #4
    //   422: ldc 1353067211
    //   424: invokeinterface startReplaceGroup : (I)V
    //   429: aload #4
    //   431: invokeinterface endReplaceGroup : ()V
    //   436: aload_0
    //   437: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   440: getstatic com/aibrowser/desktop/model/DesktopPanel.NONE : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   443: if_acmpeq -> 478
    //   446: aload_0
    //   447: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   450: getstatic com/aibrowser/desktop/model/DesktopPanel.SEARCH : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   453: if_acmpeq -> 478
    //   456: aload_0
    //   457: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   460: getstatic com/aibrowser/desktop/model/DesktopPanel.AI : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   463: if_acmpne -> 474
    //   466: aload #7
    //   468: invokevirtual getRightAiPanel : ()Z
    //   471: ifne -> 478
    //   474: iconst_1
    //   475: goto -> 479
    //   478: iconst_0
    //   479: dup
    //   480: istore #7
    //   482: aconst_null
    //   483: aconst_null
    //   484: aconst_null
    //   485: aconst_null
    //   486: ldc 1421904751
    //   488: iconst_1
    //   489: aload_0
    //   490: aload_1
    //   491: iload_3
    //   492: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function3;
    //   497: aload #4
    //   499: bipush #54
    //   501: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   504: checkcast kotlin/jvm/functions/Function3
    //   507: aload #4
    //   509: ldc 196608
    //   511: bipush #30
    //   513: invokestatic AnimatedVisibility : (ZLandroidx/compose/ui/Modifier;Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   516: goto -> 526
    //   519: aload #4
    //   521: invokeinterface skipToGroupEnd : ()V
    //   526: aload #4
    //   528: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   533: dup
    //   534: ifnull -> 554
    //   537: aload_0
    //   538: aload_1
    //   539: iload_2
    //   540: iload_3
    //   541: iload #5
    //   543: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZII)Lkotlin/jvm/functions/Function2;
    //   548: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   553: return
    //   554: pop
    //   555: return
  }
  
  private static final void BrowserPageContent(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc 2009442655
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
    //   167: ifeq -> 1027
    //   170: aload_0
    //   171: invokevirtual getSelectedTab : ()Lcom/aibrowser/desktop/model/DesktopTab;
    //   174: astore #6
    //   176: getstatic com/aibrowser/desktop/engine/DesktopGameModePolicy.INSTANCE : Lcom/aibrowser/desktop/engine/DesktopGameModePolicy;
    //   179: pop
    //   180: aload #6
    //   182: ifnull -> 202
    //   185: aload #6
    //   187: invokevirtual getUrl : ()Ljava/lang/String;
    //   190: ldc 'aibrowser://home'
    //   192: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   195: ifne -> 202
    //   198: iconst_1
    //   199: goto -> 203
    //   202: iconst_0
    //   203: aload #6
    //   205: dup
    //   206: ifnull -> 224
    //   209: invokevirtual getCrashed : ()Z
    //   212: iconst_1
    //   213: if_icmpne -> 220
    //   216: iconst_1
    //   217: goto -> 226
    //   220: iconst_0
    //   221: goto -> 226
    //   224: pop
    //   225: iconst_0
    //   226: aload_0
    //   227: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   230: getstatic com/aibrowser/desktop/model/DesktopPanel.SEARCH : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   233: if_acmpne -> 240
    //   236: iconst_1
    //   237: goto -> 241
    //   240: iconst_0
    //   241: iload_2
    //   242: invokestatic keepWebSurfaceMounted : (ZZZZ)Z
    //   245: dup
    //   246: istore #7
    //   248: ifeq -> 258
    //   251: aload_1
    //   252: invokevirtual selectedComponent : ()Ljava/awt/Component;
    //   255: goto -> 259
    //   258: aconst_null
    //   259: astore #8
    //   261: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   264: checkcast androidx/compose/ui/Modifier
    //   267: fconst_0
    //   268: iconst_1
    //   269: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   272: astore #9
    //   274: aload_3
    //   275: astore #11
    //   277: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   280: pop
    //   281: invokestatic getTopStart : ()Landroidx/compose/ui/Alignment;
    //   284: dup
    //   285: astore #10
    //   287: iconst_0
    //   288: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   291: astore #10
    //   293: aload #9
    //   295: astore #9
    //   297: aload #10
    //   299: astore #10
    //   301: aload #11
    //   303: dup
    //   304: astore #11
    //   306: iconst_0
    //   307: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   310: invokestatic hashCode : (J)I
    //   313: istore #12
    //   315: aload #11
    //   317: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   322: astore #13
    //   324: aload #11
    //   326: aload #9
    //   328: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   331: astore #9
    //   333: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   336: pop
    //   337: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   340: astore #14
    //   342: aload #11
    //   344: dup
    //   345: astore #11
    //   347: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   352: instanceof androidx/compose/runtime/Applier
    //   355: ifne -> 361
    //   358: invokestatic invalidApplier : ()V
    //   361: aload #11
    //   363: invokeinterface startReusableNode : ()V
    //   368: aload #11
    //   370: invokeinterface getInserting : ()Z
    //   375: ifeq -> 390
    //   378: aload #11
    //   380: aload #14
    //   382: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   387: goto -> 397
    //   390: aload #11
    //   392: invokeinterface useNode : ()V
    //   397: aload #11
    //   399: dup
    //   400: astore #14
    //   402: dup
    //   403: astore #14
    //   405: aload #10
    //   407: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   410: pop
    //   411: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   414: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   417: aload #14
    //   419: aload #13
    //   421: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   424: pop
    //   425: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   428: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   431: aload #14
    //   433: iload #12
    //   435: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   438: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   441: pop
    //   442: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   445: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   448: aload #14
    //   450: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   453: pop
    //   454: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   457: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   460: aload #14
    //   462: aload #9
    //   464: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   467: pop
    //   468: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   471: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   474: aload #11
    //   476: astore #9
    //   478: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   481: aload #9
    //   483: astore #9
    //   485: checkcast androidx/compose/foundation/layout/BoxScope
    //   488: astore #10
    //   490: aload #8
    //   492: aload_1
    //   493: invokevirtual liveComponents : ()Ljava/util/List;
    //   496: aload #9
    //   498: astore #12
    //   500: iload #5
    //   502: bipush #112
    //   504: iand
    //   505: bipush #32
    //   507: if_icmpeq -> 528
    //   510: iload #5
    //   512: bipush #64
    //   514: iand
    //   515: ifeq -> 532
    //   518: aload_3
    //   519: aload_1
    //   520: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   525: ifeq -> 532
    //   528: iconst_1
    //   529: goto -> 533
    //   532: iconst_0
    //   533: istore #13
    //   535: aload #12
    //   537: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   542: astore #14
    //   544: iload #13
    //   546: ifne -> 561
    //   549: aload #14
    //   551: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   554: pop
    //   555: invokestatic getEmpty : ()Ljava/lang/Object;
    //   558: if_acmpne -> 600
    //   561: astore #13
    //   563: astore #14
    //   565: new com/aibrowser/desktop/DesktopBrowserAppKt$BrowserPageContent$1$1$1
    //   568: dup
    //   569: aload_1
    //   570: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   573: checkcast kotlin/reflect/KFunction
    //   576: astore #15
    //   578: aload #14
    //   580: aload #13
    //   582: aload #15
    //   584: astore #13
    //   586: aload #12
    //   588: aload #13
    //   590: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   595: aload #13
    //   597: goto -> 602
    //   600: aload #14
    //   602: checkcast kotlin/reflect/KFunction
    //   605: dup
    //   606: astore #12
    //   608: checkcast kotlin/jvm/functions/Function0
    //   611: aload #9
    //   613: astore #12
    //   615: iload #5
    //   617: bipush #112
    //   619: iand
    //   620: bipush #32
    //   622: if_icmpeq -> 643
    //   625: iload #5
    //   627: bipush #64
    //   629: iand
    //   630: ifeq -> 647
    //   633: aload_3
    //   634: aload_1
    //   635: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   640: ifeq -> 647
    //   643: iconst_1
    //   644: goto -> 648
    //   647: iconst_0
    //   648: istore #13
    //   650: aload #12
    //   652: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   657: astore #14
    //   659: iload #13
    //   661: ifne -> 676
    //   664: aload #14
    //   666: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   669: pop
    //   670: invokestatic getEmpty : ()Ljava/lang/Object;
    //   673: if_acmpne -> 719
    //   676: astore #15
    //   678: astore #13
    //   680: astore #14
    //   682: new com/aibrowser/desktop/DesktopBrowserAppKt$BrowserPageContent$1$2$1
    //   685: dup
    //   686: aload_1
    //   687: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   690: checkcast kotlin/reflect/KFunction
    //   693: astore #16
    //   695: aload #14
    //   697: aload #13
    //   699: aload #15
    //   701: aload #16
    //   703: astore #13
    //   705: aload #12
    //   707: aload #13
    //   709: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   714: aload #13
    //   716: goto -> 721
    //   719: aload #14
    //   721: checkcast kotlin/reflect/KFunction
    //   724: dup
    //   725: astore #12
    //   727: checkcast kotlin/jvm/functions/Function0
    //   730: aload #9
    //   732: iconst_0
    //   733: invokestatic ChromiumSurface : (Ljava/awt/Component;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   736: iload_2
    //   737: ifne -> 802
    //   740: aload_0
    //   741: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   744: getstatic com/aibrowser/desktop/model/DesktopPanel.SEARCH : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   747: if_acmpne -> 802
    //   750: iload #7
    //   752: ifne -> 802
    //   755: aload #9
    //   757: ldc -1000936923
    //   759: invokeinterface startReplaceGroup : (I)V
    //   764: aload_0
    //   765: aload_1
    //   766: aload #9
    //   768: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   771: bipush #14
    //   773: iload #5
    //   775: iand
    //   776: ior
    //   777: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   780: iconst_3
    //   781: ishl
    //   782: ior
    //   783: bipush #112
    //   785: iload #5
    //   787: iand
    //   788: ior
    //   789: invokestatic DesktopPrivateSearchPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   792: aload #9
    //   794: invokeinterface endReplaceGroup : ()V
    //   799: goto -> 1017
    //   802: aload #6
    //   804: dup
    //   805: ifnull -> 814
    //   808: invokevirtual getUrl : ()Ljava/lang/String;
    //   811: goto -> 816
    //   814: pop
    //   815: aconst_null
    //   816: ldc 'aibrowser://home'
    //   818: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   821: ifeq -> 871
    //   824: aload #9
    //   826: ldc -1000933699
    //   828: invokeinterface startReplaceGroup : (I)V
    //   833: aload_0
    //   834: aload_1
    //   835: aload #9
    //   837: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   840: bipush #14
    //   842: iload #5
    //   844: iand
    //   845: ior
    //   846: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   849: iconst_3
    //   850: ishl
    //   851: ior
    //   852: bipush #112
    //   854: iload #5
    //   856: iand
    //   857: ior
    //   858: invokestatic DesktopHomeScreen : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   861: aload #9
    //   863: invokeinterface endReplaceGroup : ()V
    //   868: goto -> 1017
    //   871: aload #6
    //   873: dup
    //   874: ifnull -> 892
    //   877: invokevirtual getCrashed : ()Z
    //   880: iconst_1
    //   881: if_icmpne -> 888
    //   884: iconst_1
    //   885: goto -> 894
    //   888: iconst_0
    //   889: goto -> 894
    //   892: pop
    //   893: iconst_0
    //   894: ifeq -> 939
    //   897: aload #9
    //   899: ldc -1000931337
    //   901: invokeinterface startReplaceGroup : (I)V
    //   906: aload #6
    //   908: aload_1
    //   909: aload #9
    //   911: getstatic com/aibrowser/desktop/model/DesktopTab.$stable : I
    //   914: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   917: iconst_3
    //   918: ishl
    //   919: ior
    //   920: bipush #112
    //   922: iload #5
    //   924: iand
    //   925: ior
    //   926: invokestatic RendererError : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   929: aload #9
    //   931: invokeinterface endReplaceGroup : ()V
    //   936: goto -> 1017
    //   939: iload #7
    //   941: ifeq -> 1001
    //   944: aload #8
    //   946: ifnonnull -> 1001
    //   949: aload #9
    //   951: ldc -1000928140
    //   953: invokeinterface startReplaceGroup : (I)V
    //   958: aload #10
    //   960: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   963: checkcast androidx/compose/ui/Modifier
    //   966: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   969: pop
    //   970: invokestatic getCenter : ()Landroidx/compose/ui/Alignment;
    //   973: invokeinterface align : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;)Landroidx/compose/ui/Modifier;
    //   978: lconst_0
    //   979: fconst_0
    //   980: lconst_0
    //   981: iconst_0
    //   982: fconst_0
    //   983: aload #9
    //   985: iconst_0
    //   986: bipush #62
    //   988: invokestatic CircularProgressIndicator-4lLiAd8 : (Landroidx/compose/ui/Modifier;JFJIFLandroidx/compose/runtime/Composer;II)V
    //   991: aload #9
    //   993: invokeinterface endReplaceGroup : ()V
    //   998: goto -> 1017
    //   1001: aload #9
    //   1003: ldc -963934647
    //   1005: invokeinterface startReplaceGroup : (I)V
    //   1010: aload #9
    //   1012: invokeinterface endReplaceGroup : ()V
    //   1017: aload #11
    //   1019: invokeinterface endNode : ()V
    //   1024: goto -> 1033
    //   1027: aload_3
    //   1028: invokeinterface skipToGroupEnd : ()V
    //   1033: aload_3
    //   1034: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1039: dup
    //   1040: ifnull -> 1059
    //   1043: aload_0
    //   1044: aload_1
    //   1045: iload_2
    //   1046: iload #4
    //   1048: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;ZI)Lkotlin/jvm/functions/Function2;
    //   1053: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1058: return
    //   1059: pop
    //   1060: return
  }
  
  private static final void WebAppToolbar(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -597189969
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
    //   127: ifeq -> 1046
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: ldc 52.0
    //   143: invokestatic constructor-impl : (F)F
    //   146: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   149: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   152: pop
    //   153: aload_2
    //   154: bipush #6
    //   156: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   159: invokevirtual getSurface-0d7_KjU : ()J
    //   162: aconst_null
    //   163: iconst_2
    //   164: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   167: ldc 10.0
    //   169: invokestatic constructor-impl : (F)F
    //   172: fconst_0
    //   173: iconst_2
    //   174: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   177: astore #5
    //   179: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   182: pop
    //   183: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   186: astore #6
    //   188: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   191: pop
    //   192: ldc 6.0
    //   194: invokestatic constructor-impl : (F)F
    //   197: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   200: astore #7
    //   202: aload #5
    //   204: astore #5
    //   206: aload #7
    //   208: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   211: astore #7
    //   213: aload #6
    //   215: astore #6
    //   217: aload_2
    //   218: astore #8
    //   220: aload #7
    //   222: aload #6
    //   224: aload #8
    //   226: bipush #54
    //   228: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   231: astore #6
    //   233: aload #5
    //   235: astore #5
    //   237: aload #6
    //   239: astore #6
    //   241: aload #8
    //   243: dup
    //   244: astore #7
    //   246: iconst_0
    //   247: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   250: invokestatic hashCode : (J)I
    //   253: istore #8
    //   255: aload #7
    //   257: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   262: astore #9
    //   264: aload #7
    //   266: aload #5
    //   268: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   271: astore #5
    //   273: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   276: pop
    //   277: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   280: astore #10
    //   282: aload #7
    //   284: dup
    //   285: astore #7
    //   287: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   292: instanceof androidx/compose/runtime/Applier
    //   295: ifne -> 301
    //   298: invokestatic invalidApplier : ()V
    //   301: aload #7
    //   303: invokeinterface startReusableNode : ()V
    //   308: aload #7
    //   310: invokeinterface getInserting : ()Z
    //   315: ifeq -> 330
    //   318: aload #7
    //   320: aload #10
    //   322: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   327: goto -> 337
    //   330: aload #7
    //   332: invokeinterface useNode : ()V
    //   337: aload #7
    //   339: dup
    //   340: astore #10
    //   342: dup
    //   343: astore #10
    //   345: aload #6
    //   347: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   350: pop
    //   351: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   354: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   357: aload #10
    //   359: aload #9
    //   361: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   364: pop
    //   365: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   368: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   371: aload #10
    //   373: iload #8
    //   375: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   378: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   381: pop
    //   382: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   385: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   388: aload #10
    //   390: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   393: pop
    //   394: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   397: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   400: aload #10
    //   402: aload #5
    //   404: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   407: pop
    //   408: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   411: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   414: aload #7
    //   416: astore #5
    //   418: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   421: aload #5
    //   423: astore #5
    //   425: checkcast androidx/compose/foundation/layout/RowScope
    //   428: astore #6
    //   430: ldc 'Back'
    //   432: getstatic androidx/compose/material/icons/Icons$AutoMirrored$Filled.INSTANCE : Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;
    //   435: invokestatic getArrowBack : (Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   438: aload_0
    //   439: invokevirtual getCanGoBack : ()Z
    //   442: aload #5
    //   444: astore #8
    //   446: iload #4
    //   448: bipush #112
    //   450: iand
    //   451: bipush #32
    //   453: if_icmpeq -> 474
    //   456: iload #4
    //   458: bipush #64
    //   460: iand
    //   461: ifeq -> 478
    //   464: aload_2
    //   465: aload_1
    //   466: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   471: ifeq -> 478
    //   474: iconst_1
    //   475: goto -> 479
    //   478: iconst_0
    //   479: istore #9
    //   481: aload #8
    //   483: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   488: astore #10
    //   490: iload #9
    //   492: ifne -> 507
    //   495: aload #10
    //   497: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   500: pop
    //   501: invokestatic getEmpty : ()Ljava/lang/Object;
    //   504: if_acmpne -> 550
    //   507: istore #9
    //   509: astore #10
    //   511: astore #11
    //   513: new com/aibrowser/desktop/DesktopBrowserAppKt$WebAppToolbar$1$1$1
    //   516: dup
    //   517: aload_1
    //   518: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   521: checkcast kotlin/reflect/KFunction
    //   524: astore #12
    //   526: aload #11
    //   528: aload #10
    //   530: iload #9
    //   532: aload #12
    //   534: astore #9
    //   536: aload #8
    //   538: aload #9
    //   540: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   545: aload #9
    //   547: goto -> 552
    //   550: aload #10
    //   552: checkcast kotlin/reflect/KFunction
    //   555: dup
    //   556: astore #10
    //   558: checkcast kotlin/jvm/functions/Function0
    //   561: aload #5
    //   563: bipush #6
    //   565: invokestatic ToolbarIcon : (Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   568: ldc 'Forward'
    //   570: getstatic androidx/compose/material/icons/Icons$AutoMirrored$Filled.INSTANCE : Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;
    //   573: invokestatic getArrowForward : (Landroidx/compose/material/icons/Icons$AutoMirrored$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   576: aload_0
    //   577: invokevirtual getCanGoForward : ()Z
    //   580: aload #5
    //   582: astore #8
    //   584: iload #4
    //   586: bipush #112
    //   588: iand
    //   589: bipush #32
    //   591: if_icmpeq -> 612
    //   594: iload #4
    //   596: bipush #64
    //   598: iand
    //   599: ifeq -> 616
    //   602: aload_2
    //   603: aload_1
    //   604: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   609: ifeq -> 616
    //   612: iconst_1
    //   613: goto -> 617
    //   616: iconst_0
    //   617: istore #9
    //   619: aload #8
    //   621: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   626: astore #10
    //   628: iload #9
    //   630: ifne -> 645
    //   633: aload #10
    //   635: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   638: pop
    //   639: invokestatic getEmpty : ()Ljava/lang/Object;
    //   642: if_acmpne -> 688
    //   645: istore #9
    //   647: astore #10
    //   649: astore #11
    //   651: new com/aibrowser/desktop/DesktopBrowserAppKt$WebAppToolbar$1$2$1
    //   654: dup
    //   655: aload_1
    //   656: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   659: checkcast kotlin/reflect/KFunction
    //   662: astore #12
    //   664: aload #11
    //   666: aload #10
    //   668: iload #9
    //   670: aload #12
    //   672: astore #9
    //   674: aload #8
    //   676: aload #9
    //   678: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   683: aload #9
    //   685: goto -> 690
    //   688: aload #10
    //   690: checkcast kotlin/reflect/KFunction
    //   693: dup
    //   694: astore #10
    //   696: checkcast kotlin/jvm/functions/Function0
    //   699: aload #5
    //   701: bipush #6
    //   703: invokestatic ToolbarIcon : (Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   706: ldc 'Reload'
    //   708: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   711: pop
    //   712: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   715: invokestatic getRefresh : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   718: iconst_1
    //   719: aload #5
    //   721: astore #8
    //   723: iload #4
    //   725: bipush #112
    //   727: iand
    //   728: bipush #32
    //   730: if_icmpeq -> 751
    //   733: iload #4
    //   735: bipush #64
    //   737: iand
    //   738: ifeq -> 755
    //   741: aload_2
    //   742: aload_1
    //   743: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   748: ifeq -> 755
    //   751: iconst_1
    //   752: goto -> 756
    //   755: iconst_0
    //   756: istore #9
    //   758: aload #8
    //   760: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   765: astore #10
    //   767: iload #9
    //   769: ifne -> 784
    //   772: aload #10
    //   774: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   777: pop
    //   778: invokestatic getEmpty : ()Ljava/lang/Object;
    //   781: if_acmpne -> 825
    //   784: pop
    //   785: astore #10
    //   787: astore #11
    //   789: new com/aibrowser/desktop/DesktopBrowserAppKt$WebAppToolbar$1$3$1
    //   792: dup
    //   793: aload_1
    //   794: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   797: checkcast kotlin/reflect/KFunction
    //   800: astore #12
    //   802: aload #11
    //   804: aload #10
    //   806: iconst_1
    //   807: aload #12
    //   809: astore #9
    //   811: aload #8
    //   813: aload #9
    //   815: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   820: aload #9
    //   822: goto -> 827
    //   825: aload #10
    //   827: checkcast kotlin/reflect/KFunction
    //   830: dup
    //   831: astore #10
    //   833: checkcast kotlin/jvm/functions/Function0
    //   836: aload #5
    //   838: sipush #390
    //   841: invokestatic ToolbarIcon : (Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   844: aload_0
    //   845: invokevirtual getTitle : ()Ljava/lang/String;
    //   848: astore #10
    //   850: aload #6
    //   852: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   855: checkcast androidx/compose/ui/Modifier
    //   858: fconst_1
    //   859: iconst_0
    //   860: iconst_2
    //   861: aconst_null
    //   862: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   865: astore #8
    //   867: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   870: pop
    //   871: invokestatic access$getEllipsis$cp : ()I
    //   874: istore #9
    //   876: aload #10
    //   878: aload #8
    //   880: lconst_0
    //   881: aconst_null
    //   882: lconst_0
    //   883: aconst_null
    //   884: aconst_null
    //   885: aconst_null
    //   886: lconst_0
    //   887: aconst_null
    //   888: aconst_null
    //   889: lconst_0
    //   890: iload #9
    //   892: iconst_0
    //   893: iconst_1
    //   894: iconst_0
    //   895: aconst_null
    //   896: aconst_null
    //   897: aload #5
    //   899: iconst_0
    //   900: sipush #24960
    //   903: ldc 241660
    //   905: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   908: aload #5
    //   910: astore #8
    //   912: iload #4
    //   914: bipush #112
    //   916: iand
    //   917: bipush #32
    //   919: if_icmpeq -> 940
    //   922: iload #4
    //   924: bipush #64
    //   926: iand
    //   927: ifeq -> 944
    //   930: aload_2
    //   931: aload_1
    //   932: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   937: ifeq -> 944
    //   940: iconst_1
    //   941: goto -> 945
    //   944: iconst_0
    //   945: istore #9
    //   947: aload #8
    //   949: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   954: astore #10
    //   956: iload #9
    //   958: ifne -> 973
    //   961: aload #10
    //   963: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   966: pop
    //   967: invokestatic getEmpty : ()Ljava/lang/Object;
    //   970: if_acmpne -> 1000
    //   973: new com/aibrowser/desktop/DesktopBrowserAppKt$WebAppToolbar$1$4$1
    //   976: dup
    //   977: aload_1
    //   978: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   981: checkcast kotlin/reflect/KFunction
    //   984: astore #9
    //   986: aload #8
    //   988: aload #9
    //   990: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   995: aload #9
    //   997: goto -> 1002
    //   1000: aload #10
    //   1002: checkcast kotlin/reflect/KFunction
    //   1005: dup
    //   1006: astore #10
    //   1008: checkcast kotlin/jvm/functions/Function0
    //   1011: aconst_null
    //   1012: iconst_0
    //   1013: aconst_null
    //   1014: aconst_null
    //   1015: aconst_null
    //   1016: aconst_null
    //   1017: aconst_null
    //   1018: aconst_null
    //   1019: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   1022: pop
    //   1023: invokestatic getLambda$-785456103$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1026: aload #5
    //   1028: ldc 805306368
    //   1030: sipush #510
    //   1033: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1036: aload #7
    //   1038: invokeinterface endNode : ()V
    //   1043: goto -> 1052
    //   1046: aload_2
    //   1047: invokeinterface skipToGroupEnd : ()V
    //   1052: aload_2
    //   1053: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1058: dup
    //   1059: ifnull -> 1076
    //   1062: aload_0
    //   1063: aload_1
    //   1064: iload_3
    //   1065: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1070: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1075: return
    //   1076: pop
    //   1077: return
  }
  
  private static final void StatusBanner(String paramString, DesktopBrowserController paramDesktopBrowserController, Modifier paramModifier, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -329270394
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #6
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 41
    //   21: iload #6
    //   23: aload_3
    //   24: aload_0
    //   25: invokeinterface changed : (Ljava/lang/Object;)Z
    //   30: ifeq -> 37
    //   33: iconst_4
    //   34: goto -> 38
    //   37: iconst_2
    //   38: ior
    //   39: istore #6
    //   41: iload #4
    //   43: bipush #48
    //   45: iand
    //   46: ifne -> 89
    //   49: iload #6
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
    //   87: istore #6
    //   89: iload #5
    //   91: iconst_4
    //   92: iand
    //   93: ifeq -> 104
    //   96: iload #6
    //   98: sipush #384
    //   101: goto -> 134
    //   104: iload #4
    //   106: sipush #384
    //   109: iand
    //   110: ifne -> 137
    //   113: iload #6
    //   115: aload_3
    //   116: aload_2
    //   117: invokeinterface changed : (Ljava/lang/Object;)Z
    //   122: ifeq -> 131
    //   125: sipush #256
    //   128: goto -> 134
    //   131: sipush #128
    //   134: ior
    //   135: istore #6
    //   137: aload_3
    //   138: iload #6
    //   140: sipush #147
    //   143: iand
    //   144: sipush #146
    //   147: if_icmpeq -> 154
    //   150: iconst_1
    //   151: goto -> 155
    //   154: iconst_0
    //   155: iload #6
    //   157: iconst_1
    //   158: iand
    //   159: invokeinterface shouldExecute : (ZI)Z
    //   164: ifeq -> 257
    //   167: iload #5
    //   169: iconst_4
    //   170: iand
    //   171: ifeq -> 181
    //   174: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   177: checkcast androidx/compose/ui/Modifier
    //   180: astore_2
    //   181: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   184: pop
    //   185: aload_3
    //   186: bipush #6
    //   188: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   191: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   194: lstore #7
    //   196: ldc 12.0
    //   198: invokestatic constructor-impl : (F)F
    //   201: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   204: astore #9
    //   206: aload_2
    //   207: aload #9
    //   209: checkcast androidx/compose/ui/graphics/Shape
    //   212: lload #7
    //   214: lconst_0
    //   215: fconst_0
    //   216: fconst_0
    //   217: aconst_null
    //   218: ldc -581445941
    //   220: iconst_1
    //   221: aload_0
    //   222: aload_1
    //   223: <illegal opcode> invoke : (Ljava/lang/String;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function2;
    //   228: aload_3
    //   229: bipush #54
    //   231: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   234: checkcast kotlin/jvm/functions/Function2
    //   237: aload_3
    //   238: ldc 12582912
    //   240: bipush #14
    //   242: iload #6
    //   244: bipush #6
    //   246: ishr
    //   247: iand
    //   248: ior
    //   249: bipush #120
    //   251: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   254: goto -> 263
    //   257: aload_3
    //   258: invokeinterface skipToGroupEnd : ()V
    //   263: aload_3
    //   264: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   269: dup
    //   270: ifnull -> 291
    //   273: aload_0
    //   274: aload_1
    //   275: aload_2
    //   276: iload #4
    //   278: iload #5
    //   280: <illegal opcode> invoke : (Ljava/lang/String;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/Modifier;II)Lkotlin/jvm/functions/Function2;
    //   285: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   290: return
    //   291: pop
    //   292: return
  }
  
  private static final void TabStrip(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 723140572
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
    //   127: ifeq -> 1074
    //   130: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   133: checkcast androidx/compose/runtime/CompositionLocal
    //   136: astore #6
    //   138: aload_2
    //   139: dup
    //   140: astore #7
    //   142: aload #6
    //   144: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   149: dup
    //   150: astore #10
    //   152: checkcast com/aibrowser/core/branding/BrowserEdition
    //   155: dup
    //   156: astore #5
    //   158: iconst_0
    //   159: iconst_2
    //   160: istore #6
    //   162: istore #6
    //   164: dup
    //   165: astore #13
    //   167: sipush #1280
    //   170: invokestatic desktopEditionChrome : (Lcom/aibrowser/core/branding/BrowserEdition;I)Lcom/aibrowser/desktop/DesktopEditionChromePolicy;
    //   173: astore #6
    //   175: aload #5
    //   177: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   180: if_acmpne -> 211
    //   183: aload_2
    //   184: ldc -846604779
    //   186: invokeinterface startReplaceGroup : (I)V
    //   191: aload_2
    //   192: invokeinterface endReplaceGroup : ()V
    //   197: ldc 12.0
    //   199: invokestatic constructor-impl : (F)F
    //   202: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   205: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   208: goto -> 242
    //   211: aload_2
    //   212: ldc -846603134
    //   214: invokeinterface startReplaceGroup : (I)V
    //   219: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   222: pop
    //   223: aload_2
    //   224: bipush #6
    //   226: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   229: invokevirtual getMedium : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   232: astore #8
    //   234: aload_2
    //   235: invokeinterface endReplaceGroup : ()V
    //   240: aload #8
    //   242: astore #7
    //   244: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   247: checkcast androidx/compose/ui/Modifier
    //   250: fconst_0
    //   251: iconst_1
    //   252: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   255: aload #6
    //   257: invokevirtual getTabStripHeightDp : ()I
    //   260: dup
    //   261: istore #9
    //   263: i2f
    //   264: invokestatic constructor-impl : (F)F
    //   267: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   270: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   273: pop
    //   274: aload_2
    //   275: bipush #6
    //   277: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   280: invokevirtual getBackground-0d7_KjU : ()J
    //   283: aconst_null
    //   284: iconst_2
    //   285: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   288: iconst_0
    //   289: aload_2
    //   290: iconst_0
    //   291: iconst_1
    //   292: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   295: iconst_0
    //   296: aconst_null
    //   297: iconst_0
    //   298: bipush #14
    //   300: invokestatic horizontalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   303: ldc 8.0
    //   305: invokestatic constructor-impl : (F)F
    //   308: fconst_0
    //   309: iconst_2
    //   310: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   313: astore #8
    //   315: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   318: pop
    //   319: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   322: astore #9
    //   324: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   327: pop
    //   328: ldc 4.0
    //   330: invokestatic constructor-impl : (F)F
    //   333: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   336: astore #10
    //   338: aload #8
    //   340: astore #8
    //   342: aload #10
    //   344: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   347: astore #10
    //   349: aload #9
    //   351: astore #9
    //   353: aload_2
    //   354: astore #11
    //   356: aload #10
    //   358: aload #9
    //   360: aload #11
    //   362: bipush #54
    //   364: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   367: astore #9
    //   369: aload #8
    //   371: astore #8
    //   373: aload #9
    //   375: astore #9
    //   377: aload #11
    //   379: dup
    //   380: astore #10
    //   382: iconst_0
    //   383: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   386: invokestatic hashCode : (J)I
    //   389: istore #11
    //   391: aload #10
    //   393: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   398: astore #12
    //   400: aload #10
    //   402: aload #8
    //   404: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   407: astore #8
    //   409: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   412: pop
    //   413: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   416: astore #13
    //   418: aload #10
    //   420: dup
    //   421: astore #10
    //   423: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   428: instanceof androidx/compose/runtime/Applier
    //   431: ifne -> 437
    //   434: invokestatic invalidApplier : ()V
    //   437: aload #10
    //   439: invokeinterface startReusableNode : ()V
    //   444: aload #10
    //   446: invokeinterface getInserting : ()Z
    //   451: ifeq -> 466
    //   454: aload #10
    //   456: aload #13
    //   458: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   463: goto -> 473
    //   466: aload #10
    //   468: invokeinterface useNode : ()V
    //   473: aload #10
    //   475: dup
    //   476: astore #13
    //   478: dup
    //   479: astore #13
    //   481: aload #9
    //   483: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   486: pop
    //   487: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   490: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   493: aload #13
    //   495: aload #12
    //   497: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   500: pop
    //   501: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   504: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   507: aload #13
    //   509: iload #11
    //   511: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   514: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   517: pop
    //   518: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   521: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   524: aload #13
    //   526: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   529: pop
    //   530: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   533: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   536: aload #13
    //   538: aload #8
    //   540: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   543: pop
    //   544: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   547: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   550: aload #10
    //   552: astore #8
    //   554: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   557: aload #8
    //   559: astore #8
    //   561: checkcast androidx/compose/foundation/layout/RowScope
    //   564: pop
    //   565: aload #8
    //   567: ldc 533830365
    //   569: invokeinterface startReplaceGroup : (I)V
    //   574: aload_0
    //   575: invokevirtual getTabs : ()Ljava/util/List;
    //   578: checkcast java/lang/Iterable
    //   581: dup
    //   582: astore #9
    //   584: invokeinterface iterator : ()Ljava/util/Iterator;
    //   589: astore #9
    //   591: aload #9
    //   593: invokeinterface hasNext : ()Z
    //   598: ifeq -> 928
    //   601: aload #9
    //   603: invokeinterface next : ()Ljava/lang/Object;
    //   608: dup
    //   609: astore #11
    //   611: checkcast com/aibrowser/desktop/model/DesktopTab
    //   614: dup
    //   615: astore #11
    //   617: invokevirtual getId : ()Ljava/lang/String;
    //   620: aload_0
    //   621: invokevirtual getSelectedTabId : ()Ljava/lang/String;
    //   624: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   627: istore #12
    //   629: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   632: checkcast androidx/compose/ui/Modifier
    //   635: aload #5
    //   637: getstatic com/aibrowser/core/branding/BrowserEdition.SENTINEL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   640: if_acmpne -> 651
    //   643: ldc 180.0
    //   645: invokestatic constructor-impl : (F)F
    //   648: goto -> 656
    //   651: ldc 210.0
    //   653: invokestatic constructor-impl : (F)F
    //   656: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   659: aload #6
    //   661: invokevirtual getTabHeightDp : ()I
    //   664: dup
    //   665: istore #13
    //   667: i2f
    //   668: invokestatic constructor-impl : (F)F
    //   671: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   674: aload #7
    //   676: checkcast androidx/compose/ui/graphics/Shape
    //   679: invokestatic clip : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;
    //   682: iconst_0
    //   683: aconst_null
    //   684: aconst_null
    //   685: aconst_null
    //   686: aload #8
    //   688: astore #13
    //   690: iload #4
    //   692: bipush #112
    //   694: iand
    //   695: bipush #32
    //   697: if_icmpeq -> 718
    //   700: iload #4
    //   702: bipush #64
    //   704: iand
    //   705: ifeq -> 722
    //   708: aload_2
    //   709: aload_1
    //   710: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   715: ifeq -> 722
    //   718: iconst_1
    //   719: goto -> 723
    //   722: iconst_0
    //   723: aload_2
    //   724: aload #11
    //   726: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   731: ior
    //   732: istore #14
    //   734: aload #13
    //   736: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   741: astore #15
    //   743: iload #14
    //   745: ifne -> 760
    //   748: aload #15
    //   750: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   753: pop
    //   754: invokestatic getEmpty : ()Ljava/lang/Object;
    //   757: if_acmpne -> 800
    //   760: pop
    //   761: pop
    //   762: pop
    //   763: pop
    //   764: astore #14
    //   766: aload_1
    //   767: aload #11
    //   769: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function0;
    //   774: astore #15
    //   776: aload #14
    //   778: iconst_0
    //   779: aconst_null
    //   780: aconst_null
    //   781: aconst_null
    //   782: aload #15
    //   784: astore #14
    //   786: aload #13
    //   788: aload #14
    //   790: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   795: aload #14
    //   797: goto -> 802
    //   800: aload #15
    //   802: checkcast kotlin/jvm/functions/Function0
    //   805: dup
    //   806: astore #13
    //   808: bipush #15
    //   810: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   813: astore #13
    //   815: iload #12
    //   817: ifeq -> 857
    //   820: aload #8
    //   822: ldc -532777714
    //   824: invokeinterface startReplaceGroup : (I)V
    //   829: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   832: pop
    //   833: aload #8
    //   835: bipush #6
    //   837: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   840: invokevirtual getSurfaceVariant-0d7_KjU : ()J
    //   843: lstore #41
    //   845: aload #8
    //   847: invokeinterface endReplaceGroup : ()V
    //   852: lload #41
    //   854: goto -> 880
    //   857: aload #8
    //   859: ldc -532776885
    //   861: invokeinterface startReplaceGroup : (I)V
    //   866: aload #8
    //   868: invokeinterface endReplaceGroup : ()V
    //   873: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   876: pop
    //   877: invokestatic access$getTransparent$cp : ()J
    //   880: lstore #43
    //   882: aload #13
    //   884: aload #7
    //   886: checkcast androidx/compose/ui/graphics/Shape
    //   889: lload #43
    //   891: lconst_0
    //   892: fconst_0
    //   893: fconst_0
    //   894: aconst_null
    //   895: ldc 410657723
    //   897: iconst_1
    //   898: aload #11
    //   900: aload_1
    //   901: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function2;
    //   906: aload #8
    //   908: bipush #54
    //   910: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   913: checkcast kotlin/jvm/functions/Function2
    //   916: aload #8
    //   918: ldc 12582912
    //   920: bipush #120
    //   922: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   925: goto -> 591
    //   928: aload #8
    //   930: invokeinterface endReplaceGroup : ()V
    //   935: aload #8
    //   937: astore #5
    //   939: iload #4
    //   941: bipush #112
    //   943: iand
    //   944: bipush #32
    //   946: if_icmpeq -> 967
    //   949: iload #4
    //   951: bipush #64
    //   953: iand
    //   954: ifeq -> 971
    //   957: aload_2
    //   958: aload_1
    //   959: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   964: ifeq -> 971
    //   967: iconst_1
    //   968: goto -> 972
    //   971: iconst_0
    //   972: istore #9
    //   974: aload #5
    //   976: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   981: astore #11
    //   983: iload #9
    //   985: ifne -> 1000
    //   988: aload #11
    //   990: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   993: pop
    //   994: invokestatic getEmpty : ()Ljava/lang/Object;
    //   997: if_acmpne -> 1022
    //   1000: aload_1
    //   1001: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1006: astore #13
    //   1008: aload #5
    //   1010: aload #13
    //   1012: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1017: aload #13
    //   1019: goto -> 1024
    //   1022: aload #11
    //   1024: checkcast kotlin/jvm/functions/Function0
    //   1027: dup
    //   1028: astore #9
    //   1030: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1033: checkcast androidx/compose/ui/Modifier
    //   1036: ldc 32.0
    //   1038: invokestatic constructor-impl : (F)F
    //   1041: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   1044: iconst_0
    //   1045: aconst_null
    //   1046: aconst_null
    //   1047: aconst_null
    //   1048: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   1051: pop
    //   1052: invokestatic getLambda$492319258$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   1055: aload #8
    //   1057: ldc 1572912
    //   1059: bipush #60
    //   1061: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1064: aload #10
    //   1066: invokeinterface endNode : ()V
    //   1071: goto -> 1080
    //   1074: aload_2
    //   1075: invokeinterface skipToGroupEnd : ()V
    //   1080: aload_2
    //   1081: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1086: dup
    //   1087: ifnull -> 1104
    //   1090: aload_0
    //   1091: aload_1
    //   1092: iload_3
    //   1093: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1098: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1103: return
    //   1104: pop
    //   1105: return
  }
  
  private static final void TabCloseButton(Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -1253038129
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
    //   57: ifeq -> 102
    //   60: aload_0
    //   61: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   64: checkcast androidx/compose/ui/Modifier
    //   67: ldc 28.0
    //   69: invokestatic constructor-impl : (F)F
    //   72: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   75: iconst_0
    //   76: aconst_null
    //   77: aconst_null
    //   78: aconst_null
    //   79: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   82: pop
    //   83: invokestatic getLambda$-1204185363$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   86: aload_1
    //   87: ldc 1572912
    //   89: bipush #14
    //   91: iload_3
    //   92: iand
    //   93: ior
    //   94: bipush #60
    //   96: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   99: goto -> 108
    //   102: aload_1
    //   103: invokeinterface skipToGroupEnd : ()V
    //   108: aload_1
    //   109: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   114: dup
    //   115: ifnull -> 131
    //   118: aload_0
    //   119: iload_2
    //   120: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   125: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   130: return
    //   131: pop
    //   132: return
  }
  
  private static final void BrowserToolbar(DesktopTab paramDesktopTab, DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -1715103225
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
    //   113: ifne -> 159
    //   116: iload #5
    //   118: iload #4
    //   120: sipush #512
    //   123: iand
    //   124: ifne -> 137
    //   127: aload_3
    //   128: aload_2
    //   129: invokeinterface changed : (Ljava/lang/Object;)Z
    //   134: goto -> 144
    //   137: aload_3
    //   138: aload_2
    //   139: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   144: ifeq -> 153
    //   147: sipush #256
    //   150: goto -> 156
    //   153: sipush #128
    //   156: ior
    //   157: istore #5
    //   159: aload_3
    //   160: iload #5
    //   162: sipush #147
    //   165: iand
    //   166: sipush #146
    //   169: if_icmpeq -> 176
    //   172: iconst_1
    //   173: goto -> 177
    //   176: iconst_0
    //   177: iload #5
    //   179: iconst_1
    //   180: iand
    //   181: invokeinterface shouldExecute : (ZI)Z
    //   186: ifeq -> 870
    //   189: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   192: checkcast androidx/compose/runtime/CompositionLocal
    //   195: astore #7
    //   197: aload_3
    //   198: dup
    //   199: astore #8
    //   201: aload #7
    //   203: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   208: dup
    //   209: astore #11
    //   211: checkcast com/aibrowser/core/branding/BrowserEdition
    //   214: dup
    //   215: astore #6
    //   217: iconst_0
    //   218: iconst_2
    //   219: istore #7
    //   221: istore #7
    //   223: dup
    //   224: astore #7
    //   226: sipush #1280
    //   229: invokestatic desktopEditionChrome : (Lcom/aibrowser/core/branding/BrowserEdition;I)Lcom/aibrowser/desktop/DesktopEditionChromePolicy;
    //   232: astore #7
    //   234: aload_0
    //   235: invokevirtual getId : ()Ljava/lang/String;
    //   238: astore #9
    //   240: aload_3
    //   241: astore #11
    //   243: aload_3
    //   244: aload #9
    //   246: invokeinterface changed : (Ljava/lang/Object;)Z
    //   251: istore #12
    //   253: aload #11
    //   255: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   260: astore #13
    //   262: iload #12
    //   264: ifne -> 279
    //   267: aload #13
    //   269: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   272: pop
    //   273: invokestatic getEmpty : ()Ljava/lang/Object;
    //   276: if_acmpne -> 332
    //   279: aload_0
    //   280: invokevirtual getUrl : ()Ljava/lang/String;
    //   283: dup
    //   284: astore #10
    //   286: dup
    //   287: astore #8
    //   289: ldc 'aibrowser://home'
    //   291: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   294: ifne -> 302
    //   297: aload #10
    //   299: goto -> 303
    //   302: aconst_null
    //   303: dup
    //   304: ifnonnull -> 310
    //   307: pop
    //   308: ldc ''
    //   310: aconst_null
    //   311: iconst_2
    //   312: aconst_null
    //   313: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   316: astore #8
    //   318: aload #11
    //   320: aload #8
    //   322: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   327: aload #8
    //   329: goto -> 334
    //   332: aload #13
    //   334: checkcast androidx/compose/runtime/MutableState
    //   337: dup
    //   338: astore #10
    //   340: astore #8
    //   342: invokestatic getLocalFocusManager : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   345: checkcast androidx/compose/runtime/CompositionLocal
    //   348: astore #10
    //   350: aload_3
    //   351: dup
    //   352: astore #11
    //   354: aload #10
    //   356: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   361: dup
    //   362: astore #13
    //   364: checkcast androidx/compose/ui/focus/FocusManager
    //   367: astore #9
    //   369: aload_3
    //   370: dup
    //   371: astore #12
    //   373: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   378: dup
    //   379: astore #11
    //   381: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   384: pop
    //   385: invokestatic getEmpty : ()Ljava/lang/Object;
    //   388: if_acmpne -> 414
    //   391: new androidx/compose/ui/focus/FocusRequester
    //   394: dup
    //   395: invokespecial <init> : ()V
    //   398: astore #10
    //   400: aload #12
    //   402: aload #10
    //   404: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   409: aload #10
    //   411: goto -> 416
    //   414: aload #11
    //   416: checkcast androidx/compose/ui/focus/FocusRequester
    //   419: dup
    //   420: astore #11
    //   422: astore #10
    //   424: aload_1
    //   425: invokevirtual getBookmarks : ()Ljava/util/List;
    //   428: checkcast java/lang/Iterable
    //   431: dup
    //   432: astore #12
    //   434: instanceof java/util/Collection
    //   437: ifeq -> 453
    //   440: aload #12
    //   442: checkcast java/util/Collection
    //   445: invokeinterface isEmpty : ()Z
    //   450: ifne -> 505
    //   453: aload #12
    //   455: invokeinterface iterator : ()Ljava/util/Iterator;
    //   460: astore #13
    //   462: aload #13
    //   464: invokeinterface hasNext : ()Z
    //   469: ifeq -> 505
    //   472: aload #13
    //   474: invokeinterface next : ()Ljava/lang/Object;
    //   479: dup
    //   480: astore #11
    //   482: checkcast com/aibrowser/desktop/model/DesktopBookmark
    //   485: dup
    //   486: astore #14
    //   488: invokevirtual getUrl : ()Ljava/lang/String;
    //   491: aload_0
    //   492: invokevirtual getUrl : ()Ljava/lang/String;
    //   495: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   498: ifeq -> 462
    //   501: iconst_1
    //   502: goto -> 506
    //   505: iconst_0
    //   506: istore #11
    //   508: aload_0
    //   509: invokevirtual getUrl : ()Ljava/lang/String;
    //   512: aload_1
    //   513: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   516: aload_1
    //   517: invokevirtual getPrivateSearchQuery : ()Ljava/lang/String;
    //   520: aload_3
    //   521: astore #12
    //   523: aload_3
    //   524: aload #8
    //   526: invokeinterface changed : (Ljava/lang/Object;)Z
    //   531: iload #5
    //   533: bipush #112
    //   535: iand
    //   536: bipush #32
    //   538: if_icmpeq -> 559
    //   541: iload #5
    //   543: bipush #64
    //   545: iand
    //   546: ifeq -> 563
    //   549: aload_3
    //   550: aload_1
    //   551: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   556: ifeq -> 563
    //   559: iconst_1
    //   560: goto -> 564
    //   563: iconst_0
    //   564: ior
    //   565: iload #5
    //   567: bipush #14
    //   569: iand
    //   570: iconst_4
    //   571: if_icmpeq -> 592
    //   574: iload #5
    //   576: bipush #8
    //   578: iand
    //   579: ifeq -> 596
    //   582: aload_3
    //   583: aload_0
    //   584: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   589: ifeq -> 596
    //   592: iconst_1
    //   593: goto -> 597
    //   596: iconst_0
    //   597: ior
    //   598: istore #13
    //   600: aload #12
    //   602: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   607: astore #14
    //   609: iload #13
    //   611: ifne -> 626
    //   614: aload #14
    //   616: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   619: pop
    //   620: invokestatic getEmpty : ()Ljava/lang/Object;
    //   623: if_acmpne -> 673
    //   626: astore #15
    //   628: astore #14
    //   630: astore #13
    //   632: new com/aibrowser/desktop/DesktopBrowserAppKt$BrowserToolbar$1$1
    //   635: dup
    //   636: aload_1
    //   637: aload_0
    //   638: aload #8
    //   640: aconst_null
    //   641: invokespecial <init> : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/model/DesktopTab;Landroidx/compose/runtime/MutableState;Lkotlin/coroutines/Continuation;)V
    //   644: checkcast kotlin/jvm/functions/Function2
    //   647: astore #16
    //   649: aload #13
    //   651: aload #14
    //   653: aload #15
    //   655: aload #16
    //   657: astore #13
    //   659: aload #12
    //   661: aload #13
    //   663: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   668: aload #13
    //   670: goto -> 675
    //   673: aload #14
    //   675: checkcast kotlin/jvm/functions/Function2
    //   678: dup
    //   679: astore #12
    //   681: aload_3
    //   682: iconst_0
    //   683: invokestatic LaunchedEffect : (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   686: aload_2
    //   687: aload_3
    //   688: astore #12
    //   690: iload #5
    //   692: sipush #896
    //   695: iand
    //   696: sipush #256
    //   699: if_icmpeq -> 721
    //   702: iload #5
    //   704: sipush #512
    //   707: iand
    //   708: ifeq -> 725
    //   711: aload_3
    //   712: aload_2
    //   713: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   718: ifeq -> 725
    //   721: iconst_1
    //   722: goto -> 726
    //   725: iconst_0
    //   726: istore #13
    //   728: aload #12
    //   730: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   735: astore #14
    //   737: iload #13
    //   739: ifne -> 754
    //   742: aload #14
    //   744: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   747: pop
    //   748: invokestatic getEmpty : ()Ljava/lang/Object;
    //   751: if_acmpne -> 789
    //   754: astore #13
    //   756: new com/aibrowser/desktop/DesktopBrowserAppKt$BrowserToolbar$2$1
    //   759: dup
    //   760: aload_2
    //   761: aload #10
    //   763: aconst_null
    //   764: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/ui/focus/FocusRequester;Lkotlin/coroutines/Continuation;)V
    //   767: checkcast kotlin/jvm/functions/Function2
    //   770: aload #13
    //   772: swap
    //   773: astore #13
    //   775: aload #12
    //   777: aload #13
    //   779: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   784: aload #13
    //   786: goto -> 791
    //   789: aload #14
    //   791: checkcast kotlin/jvm/functions/Function2
    //   794: dup
    //   795: astore #12
    //   797: aload_3
    //   798: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   801: bipush #14
    //   803: iload #5
    //   805: bipush #6
    //   807: ishr
    //   808: iand
    //   809: ior
    //   810: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   813: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   816: checkcast androidx/compose/ui/Modifier
    //   819: fconst_0
    //   820: iconst_1
    //   821: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   824: aconst_null
    //   825: iconst_0
    //   826: ldc -339190307
    //   828: iconst_1
    //   829: aload #6
    //   831: aload #7
    //   833: aload_0
    //   834: aload_2
    //   835: aload #8
    //   837: aload #9
    //   839: aload #10
    //   841: iload #11
    //   843: aload_1
    //   844: <illegal opcode> invoke : (Lcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/DesktopEditionChromePolicy;Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/focus/FocusRequester;ZLcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function3;
    //   849: aload_3
    //   850: bipush #54
    //   852: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   855: checkcast kotlin/jvm/functions/Function3
    //   858: aload_3
    //   859: sipush #3078
    //   862: bipush #6
    //   864: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   867: goto -> 876
    //   870: aload_3
    //   871: invokeinterface skipToGroupEnd : ()V
    //   876: aload_3
    //   877: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   882: dup
    //   883: ifnull -> 902
    //   886: aload_0
    //   887: aload_1
    //   888: aload_2
    //   889: iload #4
    //   891: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   896: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   901: return
    //   902: pop
    //   903: return
  }
  
  private static final void CompactAddressField(String paramString, Function1<? super String, Unit> paramFunction1, boolean paramBoolean, FocusRequester paramFocusRequester, Modifier paramModifier, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload #5
    //   2: ldc -2076907608
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #5
    //   11: iload #6
    //   13: istore #8
    //   15: iload #6
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #8
    //   25: aload #5
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #8
    //   44: iload #6
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 75
    //   52: iload #8
    //   54: aload #5
    //   56: aload_1
    //   57: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   62: ifeq -> 70
    //   65: bipush #32
    //   67: goto -> 72
    //   70: bipush #16
    //   72: ior
    //   73: istore #8
    //   75: iload #6
    //   77: sipush #384
    //   80: iand
    //   81: ifne -> 109
    //   84: iload #8
    //   86: aload #5
    //   88: iload_2
    //   89: invokeinterface changed : (Z)Z
    //   94: ifeq -> 103
    //   97: sipush #256
    //   100: goto -> 106
    //   103: sipush #128
    //   106: ior
    //   107: istore #8
    //   109: iload #6
    //   111: sipush #3072
    //   114: iand
    //   115: ifne -> 143
    //   118: iload #8
    //   120: aload #5
    //   122: aload_3
    //   123: invokeinterface changed : (Ljava/lang/Object;)Z
    //   128: ifeq -> 137
    //   131: sipush #2048
    //   134: goto -> 140
    //   137: sipush #1024
    //   140: ior
    //   141: istore #8
    //   143: iload #7
    //   145: bipush #16
    //   147: iand
    //   148: ifeq -> 159
    //   151: iload #8
    //   153: sipush #24576
    //   156: goto -> 191
    //   159: iload #6
    //   161: sipush #24576
    //   164: iand
    //   165: ifne -> 194
    //   168: iload #8
    //   170: aload #5
    //   172: aload #4
    //   174: invokeinterface changed : (Ljava/lang/Object;)Z
    //   179: ifeq -> 188
    //   182: sipush #16384
    //   185: goto -> 191
    //   188: sipush #8192
    //   191: ior
    //   192: istore #8
    //   194: aload #5
    //   196: iload #8
    //   198: sipush #9363
    //   201: iand
    //   202: sipush #9362
    //   205: if_icmpeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: iload #8
    //   215: iconst_1
    //   216: iand
    //   217: invokeinterface shouldExecute : (ZI)Z
    //   222: ifeq -> 452
    //   225: iload #7
    //   227: bipush #16
    //   229: iand
    //   230: ifeq -> 241
    //   233: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   236: checkcast androidx/compose/ui/Modifier
    //   239: astore #4
    //   241: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   244: pop
    //   245: aload #5
    //   247: bipush #6
    //   249: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   252: invokevirtual getSurfaceVariant-0d7_KjU : ()J
    //   255: ldc 0.34
    //   257: fconst_0
    //   258: fconst_0
    //   259: fconst_0
    //   260: bipush #14
    //   262: invokestatic copy-wmQWz5c$default$65b62ebc : (JFFFFI)J
    //   265: lstore #9
    //   267: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   270: checkcast androidx/compose/runtime/CompositionLocal
    //   273: astore #12
    //   275: aload #5
    //   277: dup
    //   278: astore #11
    //   280: aload #12
    //   282: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   287: dup
    //   288: astore #11
    //   290: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   293: if_acmpne -> 326
    //   296: aload #5
    //   298: ldc 144691753
    //   300: invokeinterface startReplaceGroup : (I)V
    //   305: aload #5
    //   307: invokeinterface endReplaceGroup : ()V
    //   312: ldc 16.0
    //   314: invokestatic constructor-impl : (F)F
    //   317: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   320: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   323: goto -> 360
    //   326: aload #5
    //   328: ldc 144746344
    //   330: invokeinterface startReplaceGroup : (I)V
    //   335: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   338: pop
    //   339: aload #5
    //   341: bipush #6
    //   343: invokestatic getShapes : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Shapes;
    //   346: invokevirtual getLarge : ()Landroidx/compose/foundation/shape/CornerBasedShape;
    //   349: astore #12
    //   351: aload #5
    //   353: invokeinterface endReplaceGroup : ()V
    //   358: aload #12
    //   360: astore #11
    //   362: fconst_1
    //   363: invokestatic constructor-impl : (F)F
    //   366: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   369: pop
    //   370: aload #5
    //   372: bipush #6
    //   374: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   377: invokevirtual getOutline-0d7_KjU : ()J
    //   380: ldc 0.72
    //   382: fconst_0
    //   383: fconst_0
    //   384: fconst_0
    //   385: bipush #14
    //   387: invokestatic copy-wmQWz5c$default$65b62ebc : (JFFFFI)J
    //   390: invokestatic BorderStroke-cXLIe8U : (FJ)Landroidx/compose/foundation/BorderStroke;
    //   393: astore #12
    //   395: aload #4
    //   397: aload #11
    //   399: checkcast androidx/compose/ui/graphics/Shape
    //   402: lload #9
    //   404: lconst_0
    //   405: fconst_0
    //   406: fconst_0
    //   407: aload #12
    //   409: ldc -1292617277
    //   411: iconst_1
    //   412: iload_2
    //   413: aload_3
    //   414: aload_0
    //   415: aload_1
    //   416: <illegal opcode> invoke : (ZLandroidx/compose/ui/focus/FocusRequester;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function2;
    //   421: aload #5
    //   423: bipush #54
    //   425: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   428: checkcast kotlin/jvm/functions/Function2
    //   431: aload #5
    //   433: ldc 12582912
    //   435: bipush #14
    //   437: iload #8
    //   439: bipush #12
    //   441: ishr
    //   442: iand
    //   443: ior
    //   444: bipush #56
    //   446: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   449: goto -> 459
    //   452: aload #5
    //   454: invokeinterface skipToGroupEnd : ()V
    //   459: aload #5
    //   461: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   466: dup
    //   467: ifnull -> 491
    //   470: aload_0
    //   471: aload_1
    //   472: iload_2
    //   473: aload_3
    //   474: aload #4
    //   476: iload #6
    //   478: iload #7
    //   480: <illegal opcode> invoke : (Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/focus/FocusRequester;Landroidx/compose/ui/Modifier;II)Lkotlin/jvm/functions/Function2;
    //   485: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   490: return
    //   491: pop
    //   492: return
  }
  
  private static final void ToolbarIcon(String paramString, ImageVector paramImageVector, boolean paramBoolean, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -1260845899
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #6
    //   25: aload #4
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #6
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 75
    //   52: iload #6
    //   54: aload #4
    //   56: aload_1
    //   57: invokeinterface changed : (Ljava/lang/Object;)Z
    //   62: ifeq -> 70
    //   65: bipush #32
    //   67: goto -> 72
    //   70: bipush #16
    //   72: ior
    //   73: istore #6
    //   75: iload #5
    //   77: sipush #384
    //   80: iand
    //   81: ifne -> 109
    //   84: iload #6
    //   86: aload #4
    //   88: iload_2
    //   89: invokeinterface changed : (Z)Z
    //   94: ifeq -> 103
    //   97: sipush #256
    //   100: goto -> 106
    //   103: sipush #128
    //   106: ior
    //   107: istore #6
    //   109: iload #5
    //   111: sipush #3072
    //   114: iand
    //   115: ifne -> 143
    //   118: iload #6
    //   120: aload #4
    //   122: aload_3
    //   123: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   128: ifeq -> 137
    //   131: sipush #2048
    //   134: goto -> 140
    //   137: sipush #1024
    //   140: ior
    //   141: istore #6
    //   143: aload #4
    //   145: iload #6
    //   147: sipush #1171
    //   150: iand
    //   151: sipush #1170
    //   154: if_icmpeq -> 161
    //   157: iconst_1
    //   158: goto -> 162
    //   161: iconst_0
    //   162: iload #6
    //   164: iconst_1
    //   165: iand
    //   166: invokeinterface shouldExecute : (ZI)Z
    //   171: ifeq -> 265
    //   174: getstatic androidx/compose/material3/TooltipDefaults.INSTANCE : Landroidx/compose/material3/TooltipDefaults;
    //   177: pop
    //   178: getstatic androidx/compose/material3/TooltipAnchorPosition.Companion : Landroidx/compose/material3/TooltipAnchorPosition$Companion;
    //   181: pop
    //   182: invokestatic access$getAbove$cp : ()I
    //   185: fconst_0
    //   186: aload #4
    //   188: sipush #384
    //   191: iconst_2
    //   192: invokestatic rememberTooltipPositionProvider-Hu5FAss : (IFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/PopupPositionProvider;
    //   195: ldc 31099498
    //   197: iconst_1
    //   198: aload_0
    //   199: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function3;
    //   204: aload #4
    //   206: bipush #54
    //   208: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   211: checkcast kotlin/jvm/functions/Function3
    //   214: iconst_0
    //   215: iconst_0
    //   216: aconst_null
    //   217: aload #4
    //   219: iconst_0
    //   220: bipush #7
    //   222: invokestatic rememberTooltipState : (ZZLandroidx/compose/foundation/MutatorMutex;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TooltipState;
    //   225: aconst_null
    //   226: aconst_null
    //   227: iconst_0
    //   228: iconst_0
    //   229: iconst_0
    //   230: ldc 1326303570
    //   232: iconst_1
    //   233: aload_3
    //   234: iload_2
    //   235: aload_1
    //   236: aload_0
    //   237: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   242: aload #4
    //   244: bipush #54
    //   246: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   249: checkcast kotlin/jvm/functions/Function2
    //   252: aload #4
    //   254: ldc 100663344
    //   256: sipush #248
    //   259: invokestatic TooltipBox : (Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   262: goto -> 272
    //   265: aload #4
    //   267: invokeinterface skipToGroupEnd : ()V
    //   272: aload #4
    //   274: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   279: dup
    //   280: ifnull -> 300
    //   283: aload_0
    //   284: aload_1
    //   285: iload_2
    //   286: aload_3
    //   287: iload #5
    //   289: <illegal opcode> invoke : (Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   294: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   299: return
    //   300: pop
    //   301: return
  }
  
  private static final void NavigationRail(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -384475876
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
    //   120: invokeinterface changed : (I)Z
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
    //   167: ifeq -> 2214
    //   170: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   173: checkcast androidx/compose/ui/Modifier
    //   176: iload_2
    //   177: dup
    //   178: istore #7
    //   180: i2f
    //   181: invokestatic constructor-impl : (F)F
    //   184: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   187: fconst_0
    //   188: iconst_1
    //   189: invokestatic fillMaxHeight$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   192: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   195: pop
    //   196: aload_3
    //   197: bipush #6
    //   199: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   202: invokevirtual getSurface-0d7_KjU : ()J
    //   205: aconst_null
    //   206: iconst_2
    //   207: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   210: fconst_0
    //   211: ldc 8.0
    //   213: invokestatic constructor-impl : (F)F
    //   216: iconst_1
    //   217: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   220: astore #6
    //   222: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   225: pop
    //   226: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   229: astore #7
    //   231: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   234: pop
    //   235: ldc 6.0
    //   237: invokestatic constructor-impl : (F)F
    //   240: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   243: astore #8
    //   245: aload #6
    //   247: astore #6
    //   249: aload #8
    //   251: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   254: astore #8
    //   256: aload #7
    //   258: astore #7
    //   260: aload_3
    //   261: astore #9
    //   263: aload #8
    //   265: aload #7
    //   267: aload #9
    //   269: bipush #54
    //   271: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   274: astore #7
    //   276: aload #6
    //   278: astore #6
    //   280: aload #7
    //   282: astore #7
    //   284: aload #9
    //   286: dup
    //   287: astore #8
    //   289: iconst_0
    //   290: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   293: invokestatic hashCode : (J)I
    //   296: istore #9
    //   298: aload #8
    //   300: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   305: astore #10
    //   307: aload #8
    //   309: aload #6
    //   311: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   314: astore #6
    //   316: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   319: pop
    //   320: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   323: astore #11
    //   325: aload #8
    //   327: dup
    //   328: astore #8
    //   330: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   335: instanceof androidx/compose/runtime/Applier
    //   338: ifne -> 344
    //   341: invokestatic invalidApplier : ()V
    //   344: aload #8
    //   346: invokeinterface startReusableNode : ()V
    //   351: aload #8
    //   353: invokeinterface getInserting : ()Z
    //   358: ifeq -> 373
    //   361: aload #8
    //   363: aload #11
    //   365: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   370: goto -> 380
    //   373: aload #8
    //   375: invokeinterface useNode : ()V
    //   380: aload #8
    //   382: dup
    //   383: astore #11
    //   385: dup
    //   386: astore #11
    //   388: aload #7
    //   390: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   393: pop
    //   394: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   397: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   400: aload #11
    //   402: aload #10
    //   404: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   407: pop
    //   408: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   411: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   414: aload #11
    //   416: iload #9
    //   418: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   421: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   424: pop
    //   425: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   428: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   431: aload #11
    //   433: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   436: pop
    //   437: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   440: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   443: aload #11
    //   445: aload #6
    //   447: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   450: pop
    //   451: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   454: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   457: aload #8
    //   459: astore #6
    //   461: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   464: aload #6
    //   466: astore #6
    //   468: checkcast androidx/compose/foundation/layout/ColumnScope
    //   471: astore #7
    //   473: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   476: pop
    //   477: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   480: invokestatic getBookmark : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   483: ldc 'Bookmarks'
    //   485: aload_0
    //   486: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   489: getstatic com/aibrowser/desktop/model/DesktopPanel.BOOKMARKS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   492: if_acmpne -> 499
    //   495: iconst_1
    //   496: goto -> 500
    //   499: iconst_0
    //   500: aload #6
    //   502: astore #9
    //   504: iload #5
    //   506: bipush #112
    //   508: iand
    //   509: bipush #32
    //   511: if_icmpeq -> 532
    //   514: iload #5
    //   516: bipush #64
    //   518: iand
    //   519: ifeq -> 536
    //   522: aload_3
    //   523: aload_1
    //   524: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   529: ifeq -> 536
    //   532: iconst_1
    //   533: goto -> 537
    //   536: iconst_0
    //   537: istore #10
    //   539: aload #9
    //   541: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   546: astore #11
    //   548: iload #10
    //   550: ifne -> 565
    //   553: aload #11
    //   555: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   558: pop
    //   559: invokestatic getEmpty : ()Ljava/lang/Object;
    //   562: if_acmpne -> 603
    //   565: istore #10
    //   567: astore #11
    //   569: astore #12
    //   571: aload_1
    //   572: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   577: astore #13
    //   579: aload #12
    //   581: aload #11
    //   583: iload #10
    //   585: aload #13
    //   587: astore #10
    //   589: aload #9
    //   591: aload #10
    //   593: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   598: aload #10
    //   600: goto -> 605
    //   603: aload #11
    //   605: checkcast kotlin/jvm/functions/Function0
    //   608: dup
    //   609: astore #9
    //   611: aload #6
    //   613: bipush #48
    //   615: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   618: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   621: pop
    //   622: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   625: invokestatic getHistory : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   628: ldc 'History'
    //   630: aload_0
    //   631: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   634: getstatic com/aibrowser/desktop/model/DesktopPanel.HISTORY : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   637: if_acmpne -> 644
    //   640: iconst_1
    //   641: goto -> 645
    //   644: iconst_0
    //   645: aload #6
    //   647: astore #9
    //   649: iload #5
    //   651: bipush #112
    //   653: iand
    //   654: bipush #32
    //   656: if_icmpeq -> 677
    //   659: iload #5
    //   661: bipush #64
    //   663: iand
    //   664: ifeq -> 681
    //   667: aload_3
    //   668: aload_1
    //   669: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   674: ifeq -> 681
    //   677: iconst_1
    //   678: goto -> 682
    //   681: iconst_0
    //   682: istore #10
    //   684: aload #9
    //   686: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   691: astore #11
    //   693: iload #10
    //   695: ifne -> 710
    //   698: aload #11
    //   700: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   703: pop
    //   704: invokestatic getEmpty : ()Ljava/lang/Object;
    //   707: if_acmpne -> 748
    //   710: istore #10
    //   712: astore #11
    //   714: astore #12
    //   716: aload_1
    //   717: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   722: astore #13
    //   724: aload #12
    //   726: aload #11
    //   728: iload #10
    //   730: aload #13
    //   732: astore #10
    //   734: aload #9
    //   736: aload #10
    //   738: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   743: aload #10
    //   745: goto -> 750
    //   748: aload #11
    //   750: checkcast kotlin/jvm/functions/Function0
    //   753: dup
    //   754: astore #9
    //   756: aload #6
    //   758: bipush #48
    //   760: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   763: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   766: pop
    //   767: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   770: invokestatic getDownload : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   773: ldc 'Downloads'
    //   775: aload_0
    //   776: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   779: getstatic com/aibrowser/desktop/model/DesktopPanel.DOWNLOADS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   782: if_acmpne -> 789
    //   785: iconst_1
    //   786: goto -> 790
    //   789: iconst_0
    //   790: aload #6
    //   792: astore #9
    //   794: iload #5
    //   796: bipush #112
    //   798: iand
    //   799: bipush #32
    //   801: if_icmpeq -> 822
    //   804: iload #5
    //   806: bipush #64
    //   808: iand
    //   809: ifeq -> 826
    //   812: aload_3
    //   813: aload_1
    //   814: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   819: ifeq -> 826
    //   822: iconst_1
    //   823: goto -> 827
    //   826: iconst_0
    //   827: istore #10
    //   829: aload #9
    //   831: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   836: astore #11
    //   838: iload #10
    //   840: ifne -> 855
    //   843: aload #11
    //   845: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   848: pop
    //   849: invokestatic getEmpty : ()Ljava/lang/Object;
    //   852: if_acmpne -> 893
    //   855: istore #10
    //   857: astore #11
    //   859: astore #12
    //   861: aload_1
    //   862: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   867: astore #13
    //   869: aload #12
    //   871: aload #11
    //   873: iload #10
    //   875: aload #13
    //   877: astore #10
    //   879: aload #9
    //   881: aload #10
    //   883: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   888: aload #10
    //   890: goto -> 895
    //   893: aload #11
    //   895: checkcast kotlin/jvm/functions/Function0
    //   898: dup
    //   899: astore #9
    //   901: aload #6
    //   903: bipush #48
    //   905: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   908: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   911: pop
    //   912: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   915: invokestatic getHome : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   918: ldc 'Offline pages'
    //   920: aload_0
    //   921: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   924: getstatic com/aibrowser/desktop/model/DesktopPanel.OFFLINE_PAGES : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   927: if_acmpne -> 934
    //   930: iconst_1
    //   931: goto -> 935
    //   934: iconst_0
    //   935: aload #6
    //   937: astore #9
    //   939: iload #5
    //   941: bipush #112
    //   943: iand
    //   944: bipush #32
    //   946: if_icmpeq -> 967
    //   949: iload #5
    //   951: bipush #64
    //   953: iand
    //   954: ifeq -> 971
    //   957: aload_3
    //   958: aload_1
    //   959: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   964: ifeq -> 971
    //   967: iconst_1
    //   968: goto -> 972
    //   971: iconst_0
    //   972: istore #10
    //   974: aload #9
    //   976: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   981: astore #11
    //   983: iload #10
    //   985: ifne -> 1000
    //   988: aload #11
    //   990: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   993: pop
    //   994: invokestatic getEmpty : ()Ljava/lang/Object;
    //   997: if_acmpne -> 1038
    //   1000: istore #10
    //   1002: astore #11
    //   1004: astore #12
    //   1006: aload_1
    //   1007: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1012: astore #13
    //   1014: aload #12
    //   1016: aload #11
    //   1018: iload #10
    //   1020: aload #13
    //   1022: astore #10
    //   1024: aload #9
    //   1026: aload #10
    //   1028: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1033: aload #10
    //   1035: goto -> 1040
    //   1038: aload #11
    //   1040: checkcast kotlin/jvm/functions/Function0
    //   1043: dup
    //   1044: astore #9
    //   1046: aload #6
    //   1048: bipush #48
    //   1050: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1053: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1056: pop
    //   1057: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1060: invokestatic getApps : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1063: ldc 'Web apps'
    //   1065: aload_0
    //   1066: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1069: getstatic com/aibrowser/desktop/model/DesktopPanel.WEB_APPS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1072: if_acmpne -> 1079
    //   1075: iconst_1
    //   1076: goto -> 1080
    //   1079: iconst_0
    //   1080: aload #6
    //   1082: astore #9
    //   1084: iload #5
    //   1086: bipush #112
    //   1088: iand
    //   1089: bipush #32
    //   1091: if_icmpeq -> 1112
    //   1094: iload #5
    //   1096: bipush #64
    //   1098: iand
    //   1099: ifeq -> 1116
    //   1102: aload_3
    //   1103: aload_1
    //   1104: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1109: ifeq -> 1116
    //   1112: iconst_1
    //   1113: goto -> 1117
    //   1116: iconst_0
    //   1117: istore #10
    //   1119: aload #9
    //   1121: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1126: astore #11
    //   1128: iload #10
    //   1130: ifne -> 1145
    //   1133: aload #11
    //   1135: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1138: pop
    //   1139: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1142: if_acmpne -> 1183
    //   1145: istore #10
    //   1147: astore #11
    //   1149: astore #12
    //   1151: aload_1
    //   1152: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1157: astore #13
    //   1159: aload #12
    //   1161: aload #11
    //   1163: iload #10
    //   1165: aload #13
    //   1167: astore #10
    //   1169: aload #9
    //   1171: aload #10
    //   1173: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1178: aload #10
    //   1180: goto -> 1185
    //   1183: aload #11
    //   1185: checkcast kotlin/jvm/functions/Function0
    //   1188: dup
    //   1189: astore #9
    //   1191: aload #6
    //   1193: bipush #48
    //   1195: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1198: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1201: pop
    //   1202: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1205: invokestatic getKey : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1208: ldc 'Passwords'
    //   1210: aload_0
    //   1211: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1214: getstatic com/aibrowser/desktop/model/DesktopPanel.PASSWORDS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1217: if_acmpne -> 1224
    //   1220: iconst_1
    //   1221: goto -> 1225
    //   1224: iconst_0
    //   1225: aload #6
    //   1227: astore #9
    //   1229: iload #5
    //   1231: bipush #112
    //   1233: iand
    //   1234: bipush #32
    //   1236: if_icmpeq -> 1257
    //   1239: iload #5
    //   1241: bipush #64
    //   1243: iand
    //   1244: ifeq -> 1261
    //   1247: aload_3
    //   1248: aload_1
    //   1249: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1254: ifeq -> 1261
    //   1257: iconst_1
    //   1258: goto -> 1262
    //   1261: iconst_0
    //   1262: istore #10
    //   1264: aload #9
    //   1266: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1271: astore #11
    //   1273: iload #10
    //   1275: ifne -> 1290
    //   1278: aload #11
    //   1280: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1283: pop
    //   1284: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1287: if_acmpne -> 1328
    //   1290: istore #10
    //   1292: astore #11
    //   1294: astore #12
    //   1296: aload_1
    //   1297: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1302: astore #13
    //   1304: aload #12
    //   1306: aload #11
    //   1308: iload #10
    //   1310: aload #13
    //   1312: astore #10
    //   1314: aload #9
    //   1316: aload #10
    //   1318: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1323: aload #10
    //   1325: goto -> 1330
    //   1328: aload #11
    //   1330: checkcast kotlin/jvm/functions/Function0
    //   1333: dup
    //   1334: astore #9
    //   1336: aload #6
    //   1338: bipush #48
    //   1340: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1343: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1346: pop
    //   1347: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1350: invokestatic getTab : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1353: ldc 'Tabs'
    //   1355: aload_0
    //   1356: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1359: getstatic com/aibrowser/desktop/model/DesktopPanel.TABS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1362: if_acmpne -> 1369
    //   1365: iconst_1
    //   1366: goto -> 1370
    //   1369: iconst_0
    //   1370: aload #6
    //   1372: astore #9
    //   1374: iload #5
    //   1376: bipush #112
    //   1378: iand
    //   1379: bipush #32
    //   1381: if_icmpeq -> 1402
    //   1384: iload #5
    //   1386: bipush #64
    //   1388: iand
    //   1389: ifeq -> 1406
    //   1392: aload_3
    //   1393: aload_1
    //   1394: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1399: ifeq -> 1406
    //   1402: iconst_1
    //   1403: goto -> 1407
    //   1406: iconst_0
    //   1407: istore #10
    //   1409: aload #9
    //   1411: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1416: astore #11
    //   1418: iload #10
    //   1420: ifne -> 1435
    //   1423: aload #11
    //   1425: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1428: pop
    //   1429: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1432: if_acmpne -> 1473
    //   1435: istore #10
    //   1437: astore #11
    //   1439: astore #12
    //   1441: aload_1
    //   1442: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1447: astore #13
    //   1449: aload #12
    //   1451: aload #11
    //   1453: iload #10
    //   1455: aload #13
    //   1457: astore #10
    //   1459: aload #9
    //   1461: aload #10
    //   1463: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1468: aload #10
    //   1470: goto -> 1475
    //   1473: aload #11
    //   1475: checkcast kotlin/jvm/functions/Function0
    //   1478: dup
    //   1479: astore #9
    //   1481: aload #6
    //   1483: bipush #48
    //   1485: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1488: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1491: pop
    //   1492: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1495: invokestatic getTune : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1498: ldc 'Page tools'
    //   1500: aload_0
    //   1501: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1504: getstatic com/aibrowser/desktop/model/DesktopPanel.PAGE_TOOLS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1507: if_acmpne -> 1514
    //   1510: iconst_1
    //   1511: goto -> 1515
    //   1514: iconst_0
    //   1515: aload #6
    //   1517: astore #9
    //   1519: iload #5
    //   1521: bipush #112
    //   1523: iand
    //   1524: bipush #32
    //   1526: if_icmpeq -> 1547
    //   1529: iload #5
    //   1531: bipush #64
    //   1533: iand
    //   1534: ifeq -> 1551
    //   1537: aload_3
    //   1538: aload_1
    //   1539: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1544: ifeq -> 1551
    //   1547: iconst_1
    //   1548: goto -> 1552
    //   1551: iconst_0
    //   1552: istore #10
    //   1554: aload #9
    //   1556: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1561: astore #11
    //   1563: iload #10
    //   1565: ifne -> 1580
    //   1568: aload #11
    //   1570: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1573: pop
    //   1574: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1577: if_acmpne -> 1618
    //   1580: istore #10
    //   1582: astore #11
    //   1584: astore #12
    //   1586: aload_1
    //   1587: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1592: astore #13
    //   1594: aload #12
    //   1596: aload #11
    //   1598: iload #10
    //   1600: aload #13
    //   1602: astore #10
    //   1604: aload #9
    //   1606: aload #10
    //   1608: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1613: aload #10
    //   1615: goto -> 1620
    //   1618: aload #11
    //   1620: checkcast kotlin/jvm/functions/Function0
    //   1623: dup
    //   1624: astore #9
    //   1626: aload #6
    //   1628: bipush #48
    //   1630: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1633: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1636: pop
    //   1637: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1640: invokestatic getSettings : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1643: ldc 'Settings'
    //   1645: aload_0
    //   1646: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1649: getstatic com/aibrowser/desktop/model/DesktopPanel.SETTINGS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1652: if_acmpne -> 1659
    //   1655: iconst_1
    //   1656: goto -> 1660
    //   1659: iconst_0
    //   1660: aload #6
    //   1662: astore #9
    //   1664: iload #5
    //   1666: bipush #112
    //   1668: iand
    //   1669: bipush #32
    //   1671: if_icmpeq -> 1692
    //   1674: iload #5
    //   1676: bipush #64
    //   1678: iand
    //   1679: ifeq -> 1696
    //   1682: aload_3
    //   1683: aload_1
    //   1684: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1689: ifeq -> 1696
    //   1692: iconst_1
    //   1693: goto -> 1697
    //   1696: iconst_0
    //   1697: istore #10
    //   1699: aload #9
    //   1701: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1706: astore #11
    //   1708: iload #10
    //   1710: ifne -> 1725
    //   1713: aload #11
    //   1715: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1718: pop
    //   1719: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1722: if_acmpne -> 1763
    //   1725: istore #10
    //   1727: astore #11
    //   1729: astore #12
    //   1731: aload_1
    //   1732: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1737: astore #13
    //   1739: aload #12
    //   1741: aload #11
    //   1743: iload #10
    //   1745: aload #13
    //   1747: astore #10
    //   1749: aload #9
    //   1751: aload #10
    //   1753: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1758: aload #10
    //   1760: goto -> 1765
    //   1763: aload #11
    //   1765: checkcast kotlin/jvm/functions/Function0
    //   1768: dup
    //   1769: astore #9
    //   1771: aload #6
    //   1773: bipush #48
    //   1775: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1778: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1781: pop
    //   1782: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1785: invokestatic getSmartToy : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1788: ldc 'Offline AI'
    //   1790: aload_0
    //   1791: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1794: getstatic com/aibrowser/desktop/model/DesktopPanel.AI : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   1797: if_acmpne -> 1804
    //   1800: iconst_1
    //   1801: goto -> 1805
    //   1804: iconst_0
    //   1805: aload #6
    //   1807: astore #9
    //   1809: iload #5
    //   1811: bipush #112
    //   1813: iand
    //   1814: bipush #32
    //   1816: if_icmpeq -> 1837
    //   1819: iload #5
    //   1821: bipush #64
    //   1823: iand
    //   1824: ifeq -> 1841
    //   1827: aload_3
    //   1828: aload_1
    //   1829: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1834: ifeq -> 1841
    //   1837: iconst_1
    //   1838: goto -> 1842
    //   1841: iconst_0
    //   1842: istore #10
    //   1844: aload #9
    //   1846: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1851: astore #11
    //   1853: iload #10
    //   1855: ifne -> 1870
    //   1858: aload #11
    //   1860: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1863: pop
    //   1864: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1867: if_acmpne -> 1908
    //   1870: istore #10
    //   1872: astore #11
    //   1874: astore #12
    //   1876: aload_1
    //   1877: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   1882: astore #13
    //   1884: aload #12
    //   1886: aload #11
    //   1888: iload #10
    //   1890: aload #13
    //   1892: astore #10
    //   1894: aload #9
    //   1896: aload #10
    //   1898: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1903: aload #10
    //   1905: goto -> 1910
    //   1908: aload #11
    //   1910: checkcast kotlin/jvm/functions/Function0
    //   1913: dup
    //   1914: astore #9
    //   1916: aload #6
    //   1918: bipush #48
    //   1920: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   1923: aload #7
    //   1925: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   1928: checkcast androidx/compose/ui/Modifier
    //   1931: fconst_1
    //   1932: iconst_0
    //   1933: iconst_2
    //   1934: aconst_null
    //   1935: invokestatic weight$default : (Landroidx/compose/foundation/layout/ColumnScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   1938: aload #6
    //   1940: iconst_0
    //   1941: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   1944: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   1947: pop
    //   1948: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   1951: invokestatic getLock : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   1954: ldc 'New private tab'
    //   1956: iconst_0
    //   1957: aload #6
    //   1959: astore #9
    //   1961: iload #5
    //   1963: bipush #112
    //   1965: iand
    //   1966: bipush #32
    //   1968: if_icmpeq -> 1989
    //   1971: iload #5
    //   1973: bipush #64
    //   1975: iand
    //   1976: ifeq -> 1993
    //   1979: aload_3
    //   1980: aload_1
    //   1981: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1986: ifeq -> 1993
    //   1989: iconst_1
    //   1990: goto -> 1994
    //   1993: iconst_0
    //   1994: istore #10
    //   1996: aload #9
    //   1998: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2003: astore #11
    //   2005: iload #10
    //   2007: ifne -> 2022
    //   2010: aload #11
    //   2012: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2015: pop
    //   2016: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2019: if_acmpne -> 2058
    //   2022: pop
    //   2023: astore #11
    //   2025: astore #12
    //   2027: aload_1
    //   2028: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2033: astore #13
    //   2035: aload #12
    //   2037: aload #11
    //   2039: iconst_0
    //   2040: aload #13
    //   2042: astore #10
    //   2044: aload #9
    //   2046: aload #10
    //   2048: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2053: aload #10
    //   2055: goto -> 2060
    //   2058: aload #11
    //   2060: checkcast kotlin/jvm/functions/Function0
    //   2063: dup
    //   2064: astore #9
    //   2066: aload #6
    //   2068: sipush #432
    //   2071: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   2074: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   2077: pop
    //   2078: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   2081: invokestatic getAdd : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   2084: ldc 'New tab'
    //   2086: iconst_0
    //   2087: aload #6
    //   2089: astore #9
    //   2091: iload #5
    //   2093: bipush #112
    //   2095: iand
    //   2096: bipush #32
    //   2098: if_icmpeq -> 2119
    //   2101: iload #5
    //   2103: bipush #64
    //   2105: iand
    //   2106: ifeq -> 2123
    //   2109: aload_3
    //   2110: aload_1
    //   2111: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   2116: ifeq -> 2123
    //   2119: iconst_1
    //   2120: goto -> 2124
    //   2123: iconst_0
    //   2124: istore #10
    //   2126: aload #9
    //   2128: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   2133: astore #11
    //   2135: iload #10
    //   2137: ifne -> 2152
    //   2140: aload #11
    //   2142: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   2145: pop
    //   2146: invokestatic getEmpty : ()Ljava/lang/Object;
    //   2149: if_acmpne -> 2188
    //   2152: pop
    //   2153: astore #11
    //   2155: astore #12
    //   2157: aload_1
    //   2158: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function0;
    //   2163: astore #13
    //   2165: aload #12
    //   2167: aload #11
    //   2169: iconst_0
    //   2170: aload #13
    //   2172: astore #10
    //   2174: aload #9
    //   2176: aload #10
    //   2178: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   2183: aload #10
    //   2185: goto -> 2190
    //   2188: aload #11
    //   2190: checkcast kotlin/jvm/functions/Function0
    //   2193: dup
    //   2194: astore #9
    //   2196: aload #6
    //   2198: sipush #432
    //   2201: invokestatic RailButton : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   2204: aload #8
    //   2206: invokeinterface endNode : ()V
    //   2211: goto -> 2220
    //   2214: aload_3
    //   2215: invokeinterface skipToGroupEnd : ()V
    //   2220: aload_3
    //   2221: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   2226: dup
    //   2227: ifnull -> 2246
    //   2230: aload_0
    //   2231: aload_1
    //   2232: iload_2
    //   2233: iload #4
    //   2235: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;II)Lkotlin/jvm/functions/Function2;
    //   2240: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   2245: return
    //   2246: pop
    //   2247: return
  }
  
  private static final void RailButton(ImageVector paramImageVector, String paramString, boolean paramBoolean, Function0<Unit> paramFunction0, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -289709115
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #6
    //   25: aload #4
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #6
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 75
    //   52: iload #6
    //   54: aload #4
    //   56: aload_1
    //   57: invokeinterface changed : (Ljava/lang/Object;)Z
    //   62: ifeq -> 70
    //   65: bipush #32
    //   67: goto -> 72
    //   70: bipush #16
    //   72: ior
    //   73: istore #6
    //   75: iload #5
    //   77: sipush #384
    //   80: iand
    //   81: ifne -> 109
    //   84: iload #6
    //   86: aload #4
    //   88: iload_2
    //   89: invokeinterface changed : (Z)Z
    //   94: ifeq -> 103
    //   97: sipush #256
    //   100: goto -> 106
    //   103: sipush #128
    //   106: ior
    //   107: istore #6
    //   109: iload #5
    //   111: sipush #3072
    //   114: iand
    //   115: ifne -> 143
    //   118: iload #6
    //   120: aload #4
    //   122: aload_3
    //   123: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   128: ifeq -> 137
    //   131: sipush #2048
    //   134: goto -> 140
    //   137: sipush #1024
    //   140: ior
    //   141: istore #6
    //   143: aload #4
    //   145: iload #6
    //   147: sipush #1171
    //   150: iand
    //   151: sipush #1170
    //   154: if_icmpeq -> 161
    //   157: iconst_1
    //   158: goto -> 162
    //   161: iconst_0
    //   162: iload #6
    //   164: iconst_1
    //   165: iand
    //   166: invokeinterface shouldExecute : (ZI)Z
    //   171: ifeq -> 335
    //   174: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   177: checkcast androidx/compose/ui/Modifier
    //   180: ldc 42.0
    //   182: invokestatic constructor-impl : (F)F
    //   185: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   188: ldc 13.0
    //   190: invokestatic constructor-impl : (F)F
    //   193: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   196: checkcast androidx/compose/ui/graphics/Shape
    //   199: invokestatic clip : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;
    //   202: iconst_0
    //   203: aconst_null
    //   204: aconst_null
    //   205: aconst_null
    //   206: aload_3
    //   207: bipush #15
    //   209: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   212: astore #6
    //   214: iload_2
    //   215: ifeq -> 255
    //   218: aload #4
    //   220: ldc 762423061
    //   222: invokeinterface startReplaceGroup : (I)V
    //   227: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   230: pop
    //   231: aload #4
    //   233: bipush #6
    //   235: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   238: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   241: lstore #10
    //   243: aload #4
    //   245: invokeinterface endReplaceGroup : ()V
    //   250: lload #10
    //   252: goto -> 278
    //   255: aload #4
    //   257: ldc 762423952
    //   259: invokeinterface startReplaceGroup : (I)V
    //   264: aload #4
    //   266: invokeinterface endReplaceGroup : ()V
    //   271: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   274: pop
    //   275: invokestatic access$getTransparent$cp : ()J
    //   278: lstore #8
    //   280: ldc 13.0
    //   282: invokestatic constructor-impl : (F)F
    //   285: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   288: astore #10
    //   290: aload #6
    //   292: aload #10
    //   294: checkcast androidx/compose/ui/graphics/Shape
    //   297: lload #8
    //   299: lconst_0
    //   300: fconst_0
    //   301: fconst_0
    //   302: aconst_null
    //   303: ldc 363239114
    //   305: iconst_1
    //   306: aload_0
    //   307: aload_1
    //   308: <illegal opcode> invoke : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   313: aload #4
    //   315: bipush #54
    //   317: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   320: checkcast kotlin/jvm/functions/Function2
    //   323: aload #4
    //   325: ldc 12582912
    //   327: bipush #120
    //   329: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   332: goto -> 342
    //   335: aload #4
    //   337: invokeinterface skipToGroupEnd : ()V
    //   342: aload #4
    //   344: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   349: dup
    //   350: ifnull -> 370
    //   353: aload_0
    //   354: aload_1
    //   355: iload_2
    //   356: aload_3
    //   357: iload #5
    //   359: <illegal opcode> invoke : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   364: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   369: return
    //   370: pop
    //   371: return
  }
  
  private static final void LibraryPanel(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, boolean paramBoolean, Composer paramComposer, int paramInt2, int paramInt3) {
    // Byte code:
    //   0: aload #4
    //   2: ldc 1371500355
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #7
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #7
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
    //   61: istore #7
    //   63: iload #5
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 113
    //   71: iload #7
    //   73: iload #5
    //   75: bipush #64
    //   77: iand
    //   78: ifne -> 92
    //   81: aload #4
    //   83: aload_1
    //   84: invokeinterface changed : (Ljava/lang/Object;)Z
    //   89: goto -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: ifeq -> 108
    //   103: bipush #32
    //   105: goto -> 110
    //   108: bipush #16
    //   110: ior
    //   111: istore #7
    //   113: iload #5
    //   115: sipush #384
    //   118: iand
    //   119: ifne -> 147
    //   122: iload #7
    //   124: aload #4
    //   126: iload_2
    //   127: invokeinterface changed : (I)Z
    //   132: ifeq -> 141
    //   135: sipush #256
    //   138: goto -> 144
    //   141: sipush #128
    //   144: ior
    //   145: istore #7
    //   147: iload #6
    //   149: bipush #8
    //   151: iand
    //   152: ifeq -> 163
    //   155: iload #7
    //   157: sipush #3072
    //   160: goto -> 194
    //   163: iload #5
    //   165: sipush #3072
    //   168: iand
    //   169: ifne -> 197
    //   172: iload #7
    //   174: aload #4
    //   176: iload_3
    //   177: invokeinterface changed : (Z)Z
    //   182: ifeq -> 191
    //   185: sipush #2048
    //   188: goto -> 194
    //   191: sipush #1024
    //   194: ior
    //   195: istore #7
    //   197: aload #4
    //   199: iload #7
    //   201: sipush #1171
    //   204: iand
    //   205: sipush #1170
    //   208: if_icmpeq -> 215
    //   211: iconst_1
    //   212: goto -> 216
    //   215: iconst_0
    //   216: iload #7
    //   218: iconst_1
    //   219: iand
    //   220: invokeinterface shouldExecute : (ZI)Z
    //   225: ifeq -> 981
    //   228: iload #6
    //   230: bipush #8
    //   232: iand
    //   233: ifeq -> 238
    //   236: iconst_0
    //   237: istore_3
    //   238: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   241: checkcast androidx/compose/runtime/CompositionLocal
    //   244: astore #9
    //   246: aload #4
    //   248: dup
    //   249: astore #10
    //   251: aload #9
    //   253: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   258: dup
    //   259: astore #12
    //   261: checkcast com/aibrowser/core/branding/BrowserEdition
    //   264: astore #8
    //   266: iconst_2
    //   267: anewarray com/aibrowser/desktop/model/DesktopPanel
    //   270: dup
    //   271: astore #10
    //   273: iconst_0
    //   274: getstatic com/aibrowser/desktop/model/DesktopPanel.SEARCH : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   277: aastore
    //   278: aload #10
    //   280: iconst_1
    //   281: getstatic com/aibrowser/desktop/model/DesktopPanel.AI : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   284: aastore
    //   285: aload #10
    //   287: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   290: aload_0
    //   291: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   294: invokeinterface contains : (Ljava/lang/Object;)Z
    //   299: istore #9
    //   301: aload #4
    //   303: astore #10
    //   305: aload #4
    //   307: aload #8
    //   309: checkcast java/lang/Enum
    //   312: invokevirtual ordinal : ()I
    //   315: invokeinterface changed : (I)Z
    //   320: aload #4
    //   322: iload #9
    //   324: invokeinterface changed : (Z)Z
    //   329: ior
    //   330: istore #12
    //   332: aload #10
    //   334: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   339: astore #14
    //   341: iload #12
    //   343: ifne -> 358
    //   346: aload #14
    //   348: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   351: pop
    //   352: invokestatic getEmpty : ()Ljava/lang/Object;
    //   355: if_acmpne -> 381
    //   358: aconst_null
    //   359: aconst_null
    //   360: iconst_2
    //   361: aconst_null
    //   362: invokestatic mutableStateOf$default : (Ljava/lang/Object;Landroidx/compose/runtime/SnapshotMutationPolicy;ILjava/lang/Object;)Landroidx/compose/runtime/MutableState;
    //   365: astore #12
    //   367: aload #10
    //   369: aload #12
    //   371: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   376: aload #12
    //   378: goto -> 383
    //   381: aload #14
    //   383: checkcast androidx/compose/runtime/MutableState
    //   386: dup
    //   387: astore #11
    //   389: astore #10
    //   391: aload #8
    //   393: iload_2
    //   394: iload #9
    //   396: aload #10
    //   398: invokestatic LibraryPanel$lambda$1 : (Landroidx/compose/runtime/MutableState;)Ljava/lang/Integer;
    //   401: invokestatic desktopEditionPanelWidth : (Lcom/aibrowser/core/branding/BrowserEdition;IZLjava/lang/Integer;)I
    //   404: istore #11
    //   406: aload #4
    //   408: astore #13
    //   410: aload #4
    //   412: aload #8
    //   414: checkcast java/lang/Enum
    //   417: invokevirtual ordinal : ()I
    //   420: invokeinterface changed : (I)Z
    //   425: iload #7
    //   427: sipush #896
    //   430: iand
    //   431: sipush #256
    //   434: if_icmpne -> 441
    //   437: iconst_1
    //   438: goto -> 442
    //   441: iconst_0
    //   442: ior
    //   443: aload #4
    //   445: iload #9
    //   447: invokeinterface changed : (Z)Z
    //   452: ior
    //   453: aload #4
    //   455: aload #10
    //   457: invokeinterface changed : (Ljava/lang/Object;)Z
    //   462: ior
    //   463: istore #14
    //   465: aload #13
    //   467: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   472: astore #12
    //   474: iload #14
    //   476: ifne -> 491
    //   479: aload #12
    //   481: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   484: pop
    //   485: invokestatic getEmpty : ()Ljava/lang/Object;
    //   488: if_acmpne -> 519
    //   491: aload #8
    //   493: iload_2
    //   494: iload #9
    //   496: aload #10
    //   498: <illegal opcode> invoke : (Lcom/aibrowser/core/branding/BrowserEdition;IZLandroidx/compose/runtime/MutableState;)Lkotlin/jvm/functions/Function1;
    //   503: astore #12
    //   505: aload #13
    //   507: aload #12
    //   509: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   514: aload #12
    //   516: goto -> 521
    //   519: aload #12
    //   521: checkcast kotlin/jvm/functions/Function1
    //   524: dup
    //   525: astore #12
    //   527: astore #10
    //   529: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   532: checkcast androidx/compose/ui/Modifier
    //   535: iload #11
    //   537: dup
    //   538: istore #12
    //   540: i2f
    //   541: invokestatic constructor-impl : (F)F
    //   544: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   547: fconst_0
    //   548: iconst_1
    //   549: invokestatic fillMaxHeight$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   552: astore #12
    //   554: aload #4
    //   556: astore #7
    //   558: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   561: pop
    //   562: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   565: astore #13
    //   567: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   570: pop
    //   571: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   574: astore #14
    //   576: aload #13
    //   578: aload #14
    //   580: aload #7
    //   582: iconst_0
    //   583: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   586: astore #9
    //   588: aload #12
    //   590: astore #12
    //   592: aload #9
    //   594: astore #9
    //   596: aload #7
    //   598: dup
    //   599: astore #7
    //   601: iconst_0
    //   602: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   605: invokestatic hashCode : (J)I
    //   608: istore #13
    //   610: aload #7
    //   612: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   617: astore #14
    //   619: aload #7
    //   621: aload #12
    //   623: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   626: astore #12
    //   628: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   631: pop
    //   632: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   635: astore #15
    //   637: aload #7
    //   639: dup
    //   640: astore #7
    //   642: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   647: instanceof androidx/compose/runtime/Applier
    //   650: ifne -> 656
    //   653: invokestatic invalidApplier : ()V
    //   656: aload #7
    //   658: invokeinterface startReusableNode : ()V
    //   663: aload #7
    //   665: invokeinterface getInserting : ()Z
    //   670: ifeq -> 685
    //   673: aload #7
    //   675: aload #15
    //   677: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   682: goto -> 692
    //   685: aload #7
    //   687: invokeinterface useNode : ()V
    //   692: aload #7
    //   694: dup
    //   695: astore #15
    //   697: dup
    //   698: astore #15
    //   700: aload #9
    //   702: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   705: pop
    //   706: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   709: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   712: aload #15
    //   714: aload #14
    //   716: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   719: pop
    //   720: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   723: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   726: aload #15
    //   728: iload #13
    //   730: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   733: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   736: pop
    //   737: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   740: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   743: aload #15
    //   745: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   748: pop
    //   749: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   752: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   755: aload #15
    //   757: aload #12
    //   759: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   762: pop
    //   763: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   766: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   769: aload #7
    //   771: astore #9
    //   773: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   776: aload #9
    //   778: astore #9
    //   780: checkcast androidx/compose/foundation/layout/RowScope
    //   783: astore #12
    //   785: iload_3
    //   786: ifeq -> 828
    //   789: aload #8
    //   791: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   794: if_acmpeq -> 828
    //   797: aload #9
    //   799: ldc -508577421
    //   801: invokeinterface startReplaceGroup : (I)V
    //   806: iload #11
    //   808: iconst_1
    //   809: aload #10
    //   811: aload #9
    //   813: bipush #48
    //   815: invokestatic DesktopEditionPanelResizeHandle : (IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   818: aload #9
    //   820: invokeinterface endReplaceGroup : ()V
    //   825: goto -> 844
    //   828: aload #9
    //   830: ldc -508469789
    //   832: invokeinterface startReplaceGroup : (I)V
    //   837: aload #9
    //   839: invokeinterface endReplaceGroup : ()V
    //   844: aload #12
    //   846: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   849: checkcast androidx/compose/ui/Modifier
    //   852: fconst_1
    //   853: iconst_0
    //   854: iconst_2
    //   855: aconst_null
    //   856: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   859: fconst_0
    //   860: iconst_1
    //   861: invokestatic fillMaxHeight$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   864: aconst_null
    //   865: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   868: pop
    //   869: aload #9
    //   871: bipush #6
    //   873: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   876: invokevirtual getSurfaceVariant-0d7_KjU : ()J
    //   879: lconst_0
    //   880: fconst_0
    //   881: fconst_0
    //   882: aconst_null
    //   883: ldc 1148233700
    //   885: iconst_1
    //   886: aload_0
    //   887: aload_1
    //   888: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function2;
    //   893: aload #9
    //   895: bipush #54
    //   897: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   900: checkcast kotlin/jvm/functions/Function2
    //   903: aload #9
    //   905: ldc 12582912
    //   907: bipush #122
    //   909: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   912: iload_3
    //   913: ifne -> 955
    //   916: aload #8
    //   918: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   921: if_acmpeq -> 955
    //   924: aload #9
    //   926: ldc -508072462
    //   928: invokeinterface startReplaceGroup : (I)V
    //   933: iload #11
    //   935: iconst_0
    //   936: aload #10
    //   938: aload #9
    //   940: bipush #48
    //   942: invokestatic DesktopEditionPanelResizeHandle : (IZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   945: aload #9
    //   947: invokeinterface endReplaceGroup : ()V
    //   952: goto -> 971
    //   955: aload #9
    //   957: ldc -507963869
    //   959: invokeinterface startReplaceGroup : (I)V
    //   964: aload #9
    //   966: invokeinterface endReplaceGroup : ()V
    //   971: aload #7
    //   973: invokeinterface endNode : ()V
    //   978: goto -> 988
    //   981: aload #4
    //   983: invokeinterface skipToGroupEnd : ()V
    //   988: aload #4
    //   990: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   995: dup
    //   996: ifnull -> 1018
    //   999: aload_0
    //   1000: aload_1
    //   1001: iload_2
    //   1002: iload_3
    //   1003: iload #5
    //   1005: iload #6
    //   1007: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;IZII)Lkotlin/jvm/functions/Function2;
    //   1012: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1017: return
    //   1018: pop
    //   1019: return
  }
  
  private static final void LibraryPanelHeader(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -459577969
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
    //   127: ifeq -> 1093
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   144: checkcast androidx/compose/runtime/CompositionLocal
    //   147: astore #5
    //   149: aload_2
    //   150: dup
    //   151: astore #6
    //   153: aload #5
    //   155: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   160: dup
    //   161: astore #5
    //   163: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   166: if_acmpne -> 177
    //   169: ldc 54.0
    //   171: invokestatic constructor-impl : (F)F
    //   174: goto -> 182
    //   177: ldc 48.0
    //   179: invokestatic constructor-impl : (F)F
    //   182: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   185: ldc 16.0
    //   187: invokestatic constructor-impl : (F)F
    //   190: fconst_0
    //   191: iconst_2
    //   192: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   195: astore #5
    //   197: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   200: pop
    //   201: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   204: astore #7
    //   206: aload_2
    //   207: astore #8
    //   209: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   212: pop
    //   213: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   216: dup
    //   217: astore #6
    //   219: aload #7
    //   221: aload #8
    //   223: bipush #48
    //   225: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   228: astore #6
    //   230: aload #5
    //   232: astore #5
    //   234: aload #6
    //   236: astore #6
    //   238: aload #8
    //   240: dup
    //   241: astore #7
    //   243: iconst_0
    //   244: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   247: invokestatic hashCode : (J)I
    //   250: istore #8
    //   252: aload #7
    //   254: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   259: astore #9
    //   261: aload #7
    //   263: aload #5
    //   265: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   268: astore #5
    //   270: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   273: pop
    //   274: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   277: astore #10
    //   279: aload #7
    //   281: dup
    //   282: astore #7
    //   284: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   289: instanceof androidx/compose/runtime/Applier
    //   292: ifne -> 298
    //   295: invokestatic invalidApplier : ()V
    //   298: aload #7
    //   300: invokeinterface startReusableNode : ()V
    //   305: aload #7
    //   307: invokeinterface getInserting : ()Z
    //   312: ifeq -> 327
    //   315: aload #7
    //   317: aload #10
    //   319: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   324: goto -> 334
    //   327: aload #7
    //   329: invokeinterface useNode : ()V
    //   334: aload #7
    //   336: dup
    //   337: astore #10
    //   339: dup
    //   340: astore #10
    //   342: aload #6
    //   344: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   347: pop
    //   348: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   351: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   354: aload #10
    //   356: aload #9
    //   358: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   361: pop
    //   362: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   365: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   368: aload #10
    //   370: iload #8
    //   372: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   375: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   378: pop
    //   379: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   382: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   385: aload #10
    //   387: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   390: pop
    //   391: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   394: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   397: aload #10
    //   399: aload #5
    //   401: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   404: pop
    //   405: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   408: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   411: aload #7
    //   413: astore #5
    //   415: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   418: aload #5
    //   420: astore #5
    //   422: checkcast androidx/compose/foundation/layout/RowScope
    //   425: astore #6
    //   427: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   430: checkcast androidx/compose/runtime/CompositionLocal
    //   433: astore #8
    //   435: aload #5
    //   437: dup
    //   438: astore #9
    //   440: aload #8
    //   442: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   447: dup
    //   448: astore #8
    //   450: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   453: if_acmpne -> 482
    //   456: aload #5
    //   458: ldc -1251446142
    //   460: invokeinterface startReplaceGroup : (I)V
    //   465: aload #5
    //   467: invokeinterface endReplaceGroup : ()V
    //   472: aload_0
    //   473: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   476: invokestatic panelTitle : (Lcom/aibrowser/desktop/model/DesktopPanel;)Ljava/lang/String;
    //   479: goto -> 653
    //   482: aload_0
    //   483: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   486: getstatic com/aibrowser/desktop/model/DesktopPanel.AI : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   489: if_acmpne -> 560
    //   492: aload #5
    //   494: ldc -1251443041
    //   496: invokeinterface startReplaceGroup : (I)V
    //   501: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   504: checkcast androidx/compose/runtime/CompositionLocal
    //   507: astore #9
    //   509: aload #5
    //   511: dup
    //   512: astore #10
    //   514: aload #9
    //   516: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   521: dup
    //   522: astore #8
    //   524: checkcast com/aibrowser/core/branding/BrowserEdition
    //   527: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   530: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   533: ldc 'AI Browser '
    //   535: checkcast java/lang/CharSequence
    //   538: invokestatic removePrefix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
    //   541: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   546: astore #8
    //   548: aload #5
    //   550: invokeinterface endReplaceGroup : ()V
    //   555: aload #8
    //   557: goto -> 653
    //   560: aload_0
    //   561: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   564: getstatic com/aibrowser/desktop/model/DesktopPanel.SETTINGS : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   567: if_acmpne -> 630
    //   570: aload #5
    //   572: ldc -1251438519
    //   574: invokeinterface startReplaceGroup : (I)V
    //   579: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   582: checkcast androidx/compose/runtime/CompositionLocal
    //   585: astore #9
    //   587: aload #5
    //   589: dup
    //   590: astore #10
    //   592: aload #9
    //   594: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   599: dup
    //   600: astore #8
    //   602: checkcast com/aibrowser/core/branding/BrowserEdition
    //   605: invokevirtual getIdentity : ()Lcom/aibrowser/core/branding/EditionIdentity;
    //   608: invokevirtual getDisplayName : ()Ljava/lang/String;
    //   611: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   616: astore #8
    //   618: aload #5
    //   620: invokeinterface endReplaceGroup : ()V
    //   625: aload #8
    //   627: goto -> 653
    //   630: aload #5
    //   632: ldc -1251435742
    //   634: invokeinterface startReplaceGroup : (I)V
    //   639: aload #5
    //   641: invokeinterface endReplaceGroup : ()V
    //   646: aload_0
    //   647: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   650: invokestatic panelTitle : (Lcom/aibrowser/desktop/model/DesktopPanel;)Ljava/lang/String;
    //   653: astore #11
    //   655: aload #6
    //   657: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   660: checkcast androidx/compose/ui/Modifier
    //   663: fconst_1
    //   664: iconst_0
    //   665: iconst_2
    //   666: aconst_null
    //   667: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   670: astore #8
    //   672: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   675: pop
    //   676: aload #5
    //   678: bipush #6
    //   680: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   683: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   686: astore #9
    //   688: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   691: pop
    //   692: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   695: astore #10
    //   697: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   700: pop
    //   701: invokestatic access$getEllipsis$cp : ()I
    //   704: istore #6
    //   706: aload #11
    //   708: aload #8
    //   710: lconst_0
    //   711: aconst_null
    //   712: lconst_0
    //   713: aconst_null
    //   714: aload #10
    //   716: aconst_null
    //   717: lconst_0
    //   718: aconst_null
    //   719: aconst_null
    //   720: lconst_0
    //   721: iload #6
    //   723: iconst_0
    //   724: iconst_1
    //   725: iconst_0
    //   726: aconst_null
    //   727: aload #9
    //   729: aload #5
    //   731: ldc 1572864
    //   733: sipush #24960
    //   736: ldc 110524
    //   738: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   741: aload_0
    //   742: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   745: getstatic com/aibrowser/desktop/model/DesktopPanel.HISTORY : Lcom/aibrowser/desktop/model/DesktopPanel;
    //   748: if_acmpne -> 917
    //   751: aload_0
    //   752: invokevirtual getHistory : ()Ljava/util/List;
    //   755: checkcast java/util/Collection
    //   758: invokeinterface isEmpty : ()Z
    //   763: ifne -> 770
    //   766: iconst_1
    //   767: goto -> 771
    //   770: iconst_0
    //   771: ifeq -> 917
    //   774: aload #5
    //   776: ldc -139454392
    //   778: invokeinterface startReplaceGroup : (I)V
    //   783: aload #5
    //   785: astore #8
    //   787: iload #4
    //   789: bipush #112
    //   791: iand
    //   792: bipush #32
    //   794: if_icmpeq -> 815
    //   797: iload #4
    //   799: bipush #64
    //   801: iand
    //   802: ifeq -> 819
    //   805: aload_2
    //   806: aload_1
    //   807: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   812: ifeq -> 819
    //   815: iconst_1
    //   816: goto -> 820
    //   819: iconst_0
    //   820: istore #9
    //   822: aload #8
    //   824: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   829: astore #6
    //   831: iload #9
    //   833: ifne -> 848
    //   836: aload #6
    //   838: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   841: pop
    //   842: invokestatic getEmpty : ()Ljava/lang/Object;
    //   845: if_acmpne -> 875
    //   848: new com/aibrowser/desktop/DesktopBrowserAppKt$LibraryPanelHeader$1$1$1
    //   851: dup
    //   852: aload_1
    //   853: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   856: checkcast kotlin/reflect/KFunction
    //   859: astore #6
    //   861: aload #8
    //   863: aload #6
    //   865: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   870: aload #6
    //   872: goto -> 877
    //   875: aload #6
    //   877: checkcast kotlin/reflect/KFunction
    //   880: dup
    //   881: astore #11
    //   883: checkcast kotlin/jvm/functions/Function0
    //   886: aconst_null
    //   887: iconst_0
    //   888: aconst_null
    //   889: aconst_null
    //   890: aconst_null
    //   891: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   894: pop
    //   895: invokestatic getLambda$934928978$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   898: aload #5
    //   900: ldc 1572864
    //   902: bipush #62
    //   904: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   907: aload #5
    //   909: invokeinterface endReplaceGroup : ()V
    //   914: goto -> 933
    //   917: aload #5
    //   919: ldc -139316969
    //   921: invokeinterface startReplaceGroup : (I)V
    //   926: aload #5
    //   928: invokeinterface endReplaceGroup : ()V
    //   933: aload #5
    //   935: astore #8
    //   937: iload #4
    //   939: bipush #112
    //   941: iand
    //   942: bipush #32
    //   944: if_icmpeq -> 965
    //   947: iload #4
    //   949: bipush #64
    //   951: iand
    //   952: ifeq -> 969
    //   955: aload_2
    //   956: aload_1
    //   957: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   962: ifeq -> 969
    //   965: iconst_1
    //   966: goto -> 970
    //   969: iconst_0
    //   970: iload #4
    //   972: bipush #14
    //   974: iand
    //   975: iconst_4
    //   976: if_icmpeq -> 997
    //   979: iload #4
    //   981: bipush #8
    //   983: iand
    //   984: ifeq -> 1001
    //   987: aload_2
    //   988: aload_0
    //   989: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   994: ifeq -> 1001
    //   997: iconst_1
    //   998: goto -> 1002
    //   1001: iconst_0
    //   1002: ior
    //   1003: istore #9
    //   1005: aload #8
    //   1007: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1012: astore #6
    //   1014: iload #9
    //   1016: ifne -> 1031
    //   1019: aload #6
    //   1021: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1024: pop
    //   1025: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1028: if_acmpne -> 1054
    //   1031: aload_1
    //   1032: aload_0
    //   1033: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function0;
    //   1038: astore #6
    //   1040: aload #8
    //   1042: aload #6
    //   1044: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1049: aload #6
    //   1051: goto -> 1056
    //   1054: aload #6
    //   1056: checkcast kotlin/jvm/functions/Function0
    //   1059: dup
    //   1060: astore #11
    //   1062: aconst_null
    //   1063: iconst_0
    //   1064: aconst_null
    //   1065: aconst_null
    //   1066: aconst_null
    //   1067: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   1070: pop
    //   1071: invokestatic getLambda$787882573$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   1074: aload #5
    //   1076: ldc 1572864
    //   1078: bipush #62
    //   1080: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   1083: aload #7
    //   1085: invokeinterface endNode : ()V
    //   1090: goto -> 1099
    //   1093: aload_2
    //   1094: invokeinterface skipToGroupEnd : ()V
    //   1099: aload_2
    //   1100: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1105: dup
    //   1106: ifnull -> 1123
    //   1109: aload_0
    //   1110: aload_1
    //   1111: iload_3
    //   1112: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1117: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1122: return
    //   1123: pop
    //   1124: return
  }
  
  private static final String panelTitle(DesktopPanel paramDesktopPanel) {
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopPanel.ordinal()]) {
      case 1:
        return "Bookmarks";
      case 2:
        return "History";
      case 3:
        return "Downloads";
      case 4:
        return "Offline pages";
      case 5:
        return "Web apps";
      case 6:
        return "AI Browser Search";
      case 7:
        return "Passwords";
      case 8:
        return "Tabs and groups";
      case 9:
        return "Settings";
      case 10:
        return "Page tools";
      case 11:
        return "Offline AI";
    } 
    return "Library";
  }
  
  private static final void LibraryPanelContent(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1777786541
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
    //   127: ifeq -> 723
    //   130: aload_0
    //   131: invokevirtual getPanel : ()Lcom/aibrowser/desktop/model/DesktopPanel;
    //   134: getstatic com/aibrowser/desktop/DesktopBrowserAppKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   137: swap
    //   138: invokevirtual ordinal : ()I
    //   141: iaload
    //   142: tableswitch default -> 706, 1 -> 200, 2 -> 244, 3 -> 288, 4 -> 332, 5 -> 376, 6 -> 420, 7 -> 464, 8 -> 508, 9 -> 552, 10 -> 618, 11 -> 662
    //   200: aload_2
    //   201: ldc -944113044
    //   203: invokeinterface startReplaceGroup : (I)V
    //   208: aload_0
    //   209: aload_1
    //   210: aload_2
    //   211: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   214: bipush #14
    //   216: iload #4
    //   218: iand
    //   219: ior
    //   220: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   223: iconst_3
    //   224: ishl
    //   225: ior
    //   226: bipush #112
    //   228: iload #4
    //   230: iand
    //   231: ior
    //   232: invokestatic BookmarkList : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   235: aload_2
    //   236: invokeinterface endReplaceGroup : ()V
    //   241: goto -> 720
    //   244: aload_2
    //   245: ldc -944110997
    //   247: invokeinterface startReplaceGroup : (I)V
    //   252: aload_0
    //   253: aload_1
    //   254: aload_2
    //   255: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   258: bipush #14
    //   260: iload #4
    //   262: iand
    //   263: ior
    //   264: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   267: iconst_3
    //   268: ishl
    //   269: ior
    //   270: bipush #112
    //   272: iload #4
    //   274: iand
    //   275: ior
    //   276: invokestatic HistoryList : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   279: aload_2
    //   280: invokeinterface endReplaceGroup : ()V
    //   285: goto -> 720
    //   288: aload_2
    //   289: ldc -944108916
    //   291: invokeinterface startReplaceGroup : (I)V
    //   296: aload_0
    //   297: aload_1
    //   298: aload_2
    //   299: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   302: bipush #14
    //   304: iload #4
    //   306: iand
    //   307: ior
    //   308: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   311: iconst_3
    //   312: ishl
    //   313: ior
    //   314: bipush #112
    //   316: iload #4
    //   318: iand
    //   319: ior
    //   320: invokestatic DownloadList : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   323: aload_2
    //   324: invokeinterface endReplaceGroup : ()V
    //   329: goto -> 720
    //   332: aload_2
    //   333: ldc -944106664
    //   335: invokeinterface startReplaceGroup : (I)V
    //   340: aload_0
    //   341: aload_1
    //   342: aload_2
    //   343: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   346: bipush #14
    //   348: iload #4
    //   350: iand
    //   351: ior
    //   352: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   355: iconst_3
    //   356: ishl
    //   357: ior
    //   358: bipush #112
    //   360: iload #4
    //   362: iand
    //   363: ior
    //   364: invokestatic DesktopOfflinePagesPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   367: aload_2
    //   368: invokeinterface endReplaceGroup : ()V
    //   373: goto -> 720
    //   376: aload_2
    //   377: ldc -944104205
    //   379: invokeinterface startReplaceGroup : (I)V
    //   384: aload_0
    //   385: aload_1
    //   386: aload_2
    //   387: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   390: bipush #14
    //   392: iload #4
    //   394: iand
    //   395: ior
    //   396: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   399: iconst_3
    //   400: ishl
    //   401: ior
    //   402: bipush #112
    //   404: iload #4
    //   406: iand
    //   407: ior
    //   408: invokestatic DesktopWebAppsPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   411: aload_2
    //   412: invokeinterface endReplaceGroup : ()V
    //   417: goto -> 720
    //   420: aload_2
    //   421: ldc -944101959
    //   423: invokeinterface startReplaceGroup : (I)V
    //   428: aload_0
    //   429: aload_1
    //   430: aload_2
    //   431: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   434: bipush #14
    //   436: iload #4
    //   438: iand
    //   439: ior
    //   440: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   443: iconst_3
    //   444: ishl
    //   445: ior
    //   446: bipush #112
    //   448: iload #4
    //   450: iand
    //   451: ior
    //   452: invokestatic DesktopPrivateSearchPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   455: aload_2
    //   456: invokeinterface endReplaceGroup : ()V
    //   461: goto -> 720
    //   464: aload_2
    //   465: ldc -944099436
    //   467: invokeinterface startReplaceGroup : (I)V
    //   472: aload_0
    //   473: aload_1
    //   474: aload_2
    //   475: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   478: bipush #14
    //   480: iload #4
    //   482: iand
    //   483: ior
    //   484: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   487: iconst_3
    //   488: ishl
    //   489: ior
    //   490: bipush #112
    //   492: iload #4
    //   494: iand
    //   495: ior
    //   496: invokestatic DesktopPasswordPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   499: aload_2
    //   500: invokeinterface endReplaceGroup : ()V
    //   505: goto -> 720
    //   508: aload_2
    //   509: ldc -944097232
    //   511: invokeinterface startReplaceGroup : (I)V
    //   516: aload_0
    //   517: aload_1
    //   518: aload_2
    //   519: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   522: bipush #14
    //   524: iload #4
    //   526: iand
    //   527: ior
    //   528: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   531: iconst_3
    //   532: ishl
    //   533: ior
    //   534: bipush #112
    //   536: iload #4
    //   538: iand
    //   539: ior
    //   540: invokestatic DesktopTabsPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   543: aload_2
    //   544: invokeinterface endReplaceGroup : ()V
    //   549: goto -> 720
    //   552: aload_2
    //   553: ldc -944094974
    //   555: invokeinterface startReplaceGroup : (I)V
    //   560: aload_0
    //   561: invokevirtual getSettings : ()Lcom/aibrowser/desktop/model/DesktopSettings;
    //   564: aload_1
    //   565: getstatic com/aibrowser/desktop/DesktopBrowserAppKt.LocalDesktopAppLockSettings : Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   568: checkcast androidx/compose/runtime/CompositionLocal
    //   571: astore #5
    //   573: aload_2
    //   574: dup
    //   575: astore #6
    //   577: aload #5
    //   579: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   584: dup
    //   585: astore #5
    //   587: checkcast com/aibrowser/desktop/DesktopAppLockSettingsActions
    //   590: aload_2
    //   591: getstatic com/aibrowser/desktop/model/DesktopSettings.$stable : I
    //   594: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   597: iconst_3
    //   598: ishl
    //   599: ior
    //   600: bipush #112
    //   602: iload #4
    //   604: iand
    //   605: ior
    //   606: invokestatic DesktopSettingsPanel : (Lcom/aibrowser/desktop/model/DesktopSettings;Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/Composer;I)V
    //   609: aload_2
    //   610: invokeinterface endReplaceGroup : ()V
    //   615: goto -> 720
    //   618: aload_2
    //   619: ldc -944091147
    //   621: invokeinterface startReplaceGroup : (I)V
    //   626: aload_0
    //   627: aload_1
    //   628: aload_2
    //   629: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   632: bipush #14
    //   634: iload #4
    //   636: iand
    //   637: ior
    //   638: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   641: iconst_3
    //   642: ishl
    //   643: ior
    //   644: bipush #112
    //   646: iload #4
    //   648: iand
    //   649: ior
    //   650: invokestatic DesktopPageToolsPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   653: aload_2
    //   654: invokeinterface endReplaceGroup : ()V
    //   659: goto -> 720
    //   662: aload_2
    //   663: ldc -944088978
    //   665: invokeinterface startReplaceGroup : (I)V
    //   670: aload_0
    //   671: aload_1
    //   672: aload_2
    //   673: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   676: bipush #14
    //   678: iload #4
    //   680: iand
    //   681: ior
    //   682: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   685: iconst_3
    //   686: ishl
    //   687: ior
    //   688: bipush #112
    //   690: iload #4
    //   692: iand
    //   693: ior
    //   694: invokestatic DesktopAiPanel : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   697: aload_2
    //   698: invokeinterface endReplaceGroup : ()V
    //   703: goto -> 720
    //   706: aload_2
    //   707: ldc -944087407
    //   709: invokeinterface startReplaceGroup : (I)V
    //   714: aload_2
    //   715: invokeinterface endReplaceGroup : ()V
    //   720: goto -> 729
    //   723: aload_2
    //   724: invokeinterface skipToGroupEnd : ()V
    //   729: aload_2
    //   730: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   735: dup
    //   736: ifnull -> 753
    //   739: aload_0
    //   740: aload_1
    //   741: iload_3
    //   742: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   747: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   752: return
    //   753: pop
    //   754: return
  }
  
  private static final void BookmarkList(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1440254605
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
    //   127: ifeq -> 364
    //   130: aload_0
    //   131: invokevirtual getBookmarks : ()Ljava/util/List;
    //   134: invokeinterface isEmpty : ()Z
    //   139: ifeq -> 167
    //   142: aload_2
    //   143: ldc 1105209981
    //   145: invokeinterface startReplaceGroup : (I)V
    //   150: ldc 'Bookmark a page to keep it here.'
    //   152: aload_2
    //   153: bipush #6
    //   155: invokestatic EmptyLibrary : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   158: aload_2
    //   159: invokeinterface endReplaceGroup : ()V
    //   164: goto -> 181
    //   167: aload_2
    //   168: ldc -98182827
    //   170: invokeinterface startReplaceGroup : (I)V
    //   175: aload_2
    //   176: invokeinterface endReplaceGroup : ()V
    //   181: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   184: checkcast androidx/compose/ui/Modifier
    //   187: fconst_0
    //   188: iconst_1
    //   189: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   192: aconst_null
    //   193: aconst_null
    //   194: iconst_0
    //   195: aconst_null
    //   196: aconst_null
    //   197: aconst_null
    //   198: iconst_0
    //   199: aconst_null
    //   200: aload_2
    //   201: astore #5
    //   203: iload #4
    //   205: bipush #14
    //   207: iand
    //   208: iconst_4
    //   209: if_icmpeq -> 230
    //   212: iload #4
    //   214: bipush #8
    //   216: iand
    //   217: ifeq -> 234
    //   220: aload_2
    //   221: aload_0
    //   222: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   227: ifeq -> 234
    //   230: iconst_1
    //   231: goto -> 235
    //   234: iconst_0
    //   235: iload #4
    //   237: bipush #112
    //   239: iand
    //   240: bipush #32
    //   242: if_icmpeq -> 263
    //   245: iload #4
    //   247: bipush #64
    //   249: iand
    //   250: ifeq -> 267
    //   253: aload_2
    //   254: aload_1
    //   255: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   260: ifeq -> 267
    //   263: iconst_1
    //   264: goto -> 268
    //   267: iconst_0
    //   268: ior
    //   269: istore #4
    //   271: aload #5
    //   273: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   278: astore #6
    //   280: iload #4
    //   282: ifne -> 297
    //   285: aload #6
    //   287: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   290: pop
    //   291: invokestatic getEmpty : ()Ljava/lang/Object;
    //   294: if_acmpne -> 344
    //   297: pop
    //   298: pop
    //   299: pop
    //   300: pop
    //   301: pop
    //   302: pop
    //   303: pop
    //   304: pop
    //   305: astore #4
    //   307: aload_0
    //   308: aload_1
    //   309: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   314: astore #6
    //   316: aload #4
    //   318: aconst_null
    //   319: aconst_null
    //   320: iconst_0
    //   321: aconst_null
    //   322: aconst_null
    //   323: aconst_null
    //   324: iconst_0
    //   325: aconst_null
    //   326: aload #6
    //   328: astore #4
    //   330: aload #5
    //   332: aload #4
    //   334: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   339: aload #4
    //   341: goto -> 346
    //   344: aload #6
    //   346: checkcast kotlin/jvm/functions/Function1
    //   349: dup
    //   350: astore #4
    //   352: aload_2
    //   353: bipush #6
    //   355: sipush #510
    //   358: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   361: goto -> 370
    //   364: aload_2
    //   365: invokeinterface skipToGroupEnd : ()V
    //   370: aload_2
    //   371: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   376: dup
    //   377: ifnull -> 394
    //   380: aload_0
    //   381: aload_1
    //   382: iload_3
    //   383: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   388: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   393: return
    //   394: pop
    //   395: return
  }
  
  private static final void HistoryList(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 112674895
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
    //   127: ifeq -> 364
    //   130: aload_0
    //   131: invokevirtual getHistory : ()Ljava/util/List;
    //   134: invokeinterface isEmpty : ()Z
    //   139: ifeq -> 167
    //   142: aload_2
    //   143: ldc 906395504
    //   145: invokeinterface startReplaceGroup : (I)V
    //   150: ldc 'Pages you visit outside private tabs appear here.'
    //   152: aload_2
    //   153: bipush #6
    //   155: invokestatic EmptyLibrary : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   158: aload_2
    //   159: invokeinterface endReplaceGroup : ()V
    //   164: goto -> 181
    //   167: aload_2
    //   168: ldc -1966447981
    //   170: invokeinterface startReplaceGroup : (I)V
    //   175: aload_2
    //   176: invokeinterface endReplaceGroup : ()V
    //   181: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   184: checkcast androidx/compose/ui/Modifier
    //   187: fconst_0
    //   188: iconst_1
    //   189: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   192: aconst_null
    //   193: aconst_null
    //   194: iconst_0
    //   195: aconst_null
    //   196: aconst_null
    //   197: aconst_null
    //   198: iconst_0
    //   199: aconst_null
    //   200: aload_2
    //   201: astore #5
    //   203: iload #4
    //   205: bipush #14
    //   207: iand
    //   208: iconst_4
    //   209: if_icmpeq -> 230
    //   212: iload #4
    //   214: bipush #8
    //   216: iand
    //   217: ifeq -> 234
    //   220: aload_2
    //   221: aload_0
    //   222: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   227: ifeq -> 234
    //   230: iconst_1
    //   231: goto -> 235
    //   234: iconst_0
    //   235: iload #4
    //   237: bipush #112
    //   239: iand
    //   240: bipush #32
    //   242: if_icmpeq -> 263
    //   245: iload #4
    //   247: bipush #64
    //   249: iand
    //   250: ifeq -> 267
    //   253: aload_2
    //   254: aload_1
    //   255: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   260: ifeq -> 267
    //   263: iconst_1
    //   264: goto -> 268
    //   267: iconst_0
    //   268: ior
    //   269: istore #4
    //   271: aload #5
    //   273: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   278: astore #6
    //   280: iload #4
    //   282: ifne -> 297
    //   285: aload #6
    //   287: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   290: pop
    //   291: invokestatic getEmpty : ()Ljava/lang/Object;
    //   294: if_acmpne -> 344
    //   297: pop
    //   298: pop
    //   299: pop
    //   300: pop
    //   301: pop
    //   302: pop
    //   303: pop
    //   304: pop
    //   305: astore #4
    //   307: aload_0
    //   308: aload_1
    //   309: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   314: astore #6
    //   316: aload #4
    //   318: aconst_null
    //   319: aconst_null
    //   320: iconst_0
    //   321: aconst_null
    //   322: aconst_null
    //   323: aconst_null
    //   324: iconst_0
    //   325: aconst_null
    //   326: aload #6
    //   328: astore #4
    //   330: aload #5
    //   332: aload #4
    //   334: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   339: aload #4
    //   341: goto -> 346
    //   344: aload #6
    //   346: checkcast kotlin/jvm/functions/Function1
    //   349: dup
    //   350: astore #4
    //   352: aload_2
    //   353: bipush #6
    //   355: sipush #510
    //   358: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   361: goto -> 370
    //   364: aload_2
    //   365: invokeinterface skipToGroupEnd : ()V
    //   370: aload_2
    //   371: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   376: dup
    //   377: ifnull -> 394
    //   380: aload_0
    //   381: aload_1
    //   382: iload_3
    //   383: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   388: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   393: return
    //   394: pop
    //   395: return
  }
  
  private static final void DownloadList(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -554313889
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
    //   127: ifeq -> 364
    //   130: aload_0
    //   131: invokevirtual getDownloads : ()Ljava/util/List;
    //   134: invokeinterface isEmpty : ()Z
    //   139: ifeq -> 167
    //   142: aload_2
    //   143: ldc -119698735
    //   145: invokeinterface startReplaceGroup : (I)V
    //   150: ldc 'Downloaded files will appear here.'
    //   152: aload_2
    //   153: bipush #6
    //   155: invokestatic EmptyLibrary : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   158: aload_2
    //   159: invokeinterface endReplaceGroup : ()V
    //   164: goto -> 181
    //   167: aload_2
    //   168: ldc 584354563
    //   170: invokeinterface startReplaceGroup : (I)V
    //   175: aload_2
    //   176: invokeinterface endReplaceGroup : ()V
    //   181: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   184: checkcast androidx/compose/ui/Modifier
    //   187: fconst_0
    //   188: iconst_1
    //   189: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   192: aconst_null
    //   193: aconst_null
    //   194: iconst_0
    //   195: aconst_null
    //   196: aconst_null
    //   197: aconst_null
    //   198: iconst_0
    //   199: aconst_null
    //   200: aload_2
    //   201: astore #5
    //   203: iload #4
    //   205: bipush #14
    //   207: iand
    //   208: iconst_4
    //   209: if_icmpeq -> 230
    //   212: iload #4
    //   214: bipush #8
    //   216: iand
    //   217: ifeq -> 234
    //   220: aload_2
    //   221: aload_0
    //   222: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   227: ifeq -> 234
    //   230: iconst_1
    //   231: goto -> 235
    //   234: iconst_0
    //   235: iload #4
    //   237: bipush #112
    //   239: iand
    //   240: bipush #32
    //   242: if_icmpeq -> 263
    //   245: iload #4
    //   247: bipush #64
    //   249: iand
    //   250: ifeq -> 267
    //   253: aload_2
    //   254: aload_1
    //   255: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   260: ifeq -> 267
    //   263: iconst_1
    //   264: goto -> 268
    //   267: iconst_0
    //   268: ior
    //   269: istore #4
    //   271: aload #5
    //   273: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   278: astore #6
    //   280: iload #4
    //   282: ifne -> 297
    //   285: aload #6
    //   287: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   290: pop
    //   291: invokestatic getEmpty : ()Ljava/lang/Object;
    //   294: if_acmpne -> 344
    //   297: pop
    //   298: pop
    //   299: pop
    //   300: pop
    //   301: pop
    //   302: pop
    //   303: pop
    //   304: pop
    //   305: astore #4
    //   307: aload_0
    //   308: aload_1
    //   309: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;)Lkotlin/jvm/functions/Function1;
    //   314: astore #6
    //   316: aload #4
    //   318: aconst_null
    //   319: aconst_null
    //   320: iconst_0
    //   321: aconst_null
    //   322: aconst_null
    //   323: aconst_null
    //   324: iconst_0
    //   325: aconst_null
    //   326: aload #6
    //   328: astore #4
    //   330: aload #5
    //   332: aload #4
    //   334: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   339: aload #4
    //   341: goto -> 346
    //   344: aload #6
    //   346: checkcast kotlin/jvm/functions/Function1
    //   349: dup
    //   350: astore #4
    //   352: aload_2
    //   353: bipush #6
    //   355: sipush #510
    //   358: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   361: goto -> 370
    //   364: aload_2
    //   365: invokeinterface skipToGroupEnd : ()V
    //   370: aload_2
    //   371: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   376: dup
    //   377: ifnull -> 394
    //   380: aload_0
    //   381: aload_1
    //   382: iload_3
    //   383: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   388: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   393: return
    //   394: pop
    //   395: return
  }
  
  private static final void EmptyLibrary(String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 481057669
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
    //   57: ifeq -> 350
    //   60: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   63: checkcast androidx/compose/ui/Modifier
    //   66: fconst_0
    //   67: iconst_1
    //   68: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   71: ldc 24.0
    //   73: invokestatic constructor-impl : (F)F
    //   76: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   79: astore #4
    //   81: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   84: pop
    //   85: invokestatic getCenter : ()Landroidx/compose/ui/Alignment;
    //   88: astore #5
    //   90: aload_1
    //   91: astore #6
    //   93: aload #5
    //   95: iconst_0
    //   96: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   99: astore #5
    //   101: aload #4
    //   103: astore #4
    //   105: aload #5
    //   107: astore #5
    //   109: aload #6
    //   111: dup
    //   112: astore #6
    //   114: iconst_0
    //   115: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   118: invokestatic hashCode : (J)I
    //   121: istore #7
    //   123: aload #6
    //   125: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   130: astore #8
    //   132: aload #6
    //   134: aload #4
    //   136: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   139: astore #4
    //   141: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   144: pop
    //   145: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   148: astore #9
    //   150: aload #6
    //   152: dup
    //   153: astore #6
    //   155: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   160: instanceof androidx/compose/runtime/Applier
    //   163: ifne -> 169
    //   166: invokestatic invalidApplier : ()V
    //   169: aload #6
    //   171: invokeinterface startReusableNode : ()V
    //   176: aload #6
    //   178: invokeinterface getInserting : ()Z
    //   183: ifeq -> 198
    //   186: aload #6
    //   188: aload #9
    //   190: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   195: goto -> 205
    //   198: aload #6
    //   200: invokeinterface useNode : ()V
    //   205: aload #6
    //   207: dup
    //   208: astore #9
    //   210: dup
    //   211: astore #9
    //   213: aload #5
    //   215: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   218: pop
    //   219: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   222: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   225: aload #9
    //   227: aload #8
    //   229: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   232: pop
    //   233: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   236: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   239: aload #9
    //   241: iload #7
    //   243: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   246: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   249: pop
    //   250: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   253: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   256: aload #9
    //   258: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   261: pop
    //   262: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   265: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   268: aload #9
    //   270: aload #4
    //   272: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   275: pop
    //   276: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   279: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   282: aload #6
    //   284: astore #4
    //   286: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   289: aload #4
    //   291: astore #4
    //   293: checkcast androidx/compose/foundation/layout/BoxScope
    //   296: pop
    //   297: aload_0
    //   298: aconst_null
    //   299: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   302: pop
    //   303: aload #4
    //   305: bipush #6
    //   307: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   310: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   313: aconst_null
    //   314: lconst_0
    //   315: aconst_null
    //   316: aconst_null
    //   317: aconst_null
    //   318: lconst_0
    //   319: aconst_null
    //   320: aconst_null
    //   321: lconst_0
    //   322: iconst_0
    //   323: iconst_0
    //   324: iconst_0
    //   325: iconst_0
    //   326: aconst_null
    //   327: aconst_null
    //   328: aload #4
    //   330: bipush #14
    //   332: iload_3
    //   333: iand
    //   334: iconst_0
    //   335: ldc 262138
    //   337: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   340: aload #6
    //   342: invokeinterface endNode : ()V
    //   347: goto -> 356
    //   350: aload_1
    //   351: invokeinterface skipToGroupEnd : ()V
    //   356: aload_1
    //   357: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   362: dup
    //   363: ifnull -> 379
    //   366: aload_0
    //   367: iload_2
    //   368: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function2;
    //   373: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   378: return
    //   379: pop
    //   380: return
  }
  
  private static final void LibraryRow(String paramString1, String paramString2, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload #4
    //   2: ldc 1620268921
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #7
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #7
    //   25: aload #4
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #7
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 75
    //   52: iload #7
    //   54: aload #4
    //   56: aload_1
    //   57: invokeinterface changed : (Ljava/lang/Object;)Z
    //   62: ifeq -> 70
    //   65: bipush #32
    //   67: goto -> 72
    //   70: bipush #16
    //   72: ior
    //   73: istore #7
    //   75: iload #5
    //   77: sipush #384
    //   80: iand
    //   81: ifne -> 109
    //   84: iload #7
    //   86: aload #4
    //   88: aload_2
    //   89: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   94: ifeq -> 103
    //   97: sipush #256
    //   100: goto -> 106
    //   103: sipush #128
    //   106: ior
    //   107: istore #7
    //   109: iload #6
    //   111: bipush #8
    //   113: iand
    //   114: ifeq -> 125
    //   117: iload #7
    //   119: sipush #3072
    //   122: goto -> 156
    //   125: iload #5
    //   127: sipush #3072
    //   130: iand
    //   131: ifne -> 159
    //   134: iload #7
    //   136: aload #4
    //   138: aload_3
    //   139: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   144: ifeq -> 153
    //   147: sipush #2048
    //   150: goto -> 156
    //   153: sipush #1024
    //   156: ior
    //   157: istore #7
    //   159: aload #4
    //   161: iload #7
    //   163: sipush #1171
    //   166: iand
    //   167: sipush #1170
    //   170: if_icmpeq -> 177
    //   173: iconst_1
    //   174: goto -> 178
    //   177: iconst_0
    //   178: iload #7
    //   180: iconst_1
    //   181: iand
    //   182: invokeinterface shouldExecute : (ZI)Z
    //   187: ifeq -> 948
    //   190: iload #6
    //   192: bipush #8
    //   194: iand
    //   195: ifeq -> 200
    //   198: aconst_null
    //   199: astore_3
    //   200: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   203: checkcast androidx/compose/ui/Modifier
    //   206: fconst_0
    //   207: iconst_1
    //   208: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   211: iconst_0
    //   212: aconst_null
    //   213: aconst_null
    //   214: aconst_null
    //   215: aload_2
    //   216: bipush #15
    //   218: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   221: ldc 14.0
    //   223: invokestatic constructor-impl : (F)F
    //   226: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   229: astore #8
    //   231: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   234: pop
    //   235: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   238: astore #10
    //   240: aload #4
    //   242: astore #11
    //   244: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   247: pop
    //   248: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   251: dup
    //   252: astore #9
    //   254: aload #10
    //   256: aload #11
    //   258: bipush #48
    //   260: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   263: astore #9
    //   265: aload #8
    //   267: astore #8
    //   269: aload #9
    //   271: astore #9
    //   273: aload #11
    //   275: dup
    //   276: astore #10
    //   278: iconst_0
    //   279: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   282: invokestatic hashCode : (J)I
    //   285: istore #11
    //   287: aload #10
    //   289: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   294: astore #12
    //   296: aload #10
    //   298: aload #8
    //   300: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   303: astore #8
    //   305: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   308: pop
    //   309: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   312: astore #13
    //   314: aload #10
    //   316: dup
    //   317: astore #10
    //   319: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   324: instanceof androidx/compose/runtime/Applier
    //   327: ifne -> 333
    //   330: invokestatic invalidApplier : ()V
    //   333: aload #10
    //   335: invokeinterface startReusableNode : ()V
    //   340: aload #10
    //   342: invokeinterface getInserting : ()Z
    //   347: ifeq -> 362
    //   350: aload #10
    //   352: aload #13
    //   354: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   359: goto -> 369
    //   362: aload #10
    //   364: invokeinterface useNode : ()V
    //   369: aload #10
    //   371: dup
    //   372: astore #15
    //   374: dup
    //   375: astore #13
    //   377: aload #9
    //   379: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   382: pop
    //   383: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   386: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   389: aload #13
    //   391: aload #12
    //   393: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   396: pop
    //   397: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   400: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   403: aload #13
    //   405: iload #11
    //   407: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   410: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   413: pop
    //   414: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   417: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   420: aload #13
    //   422: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   425: pop
    //   426: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   429: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   432: aload #13
    //   434: aload #8
    //   436: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   439: pop
    //   440: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   443: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   446: aload #10
    //   448: astore #8
    //   450: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   453: aload #8
    //   455: astore #8
    //   457: checkcast androidx/compose/foundation/layout/RowScope
    //   460: dup
    //   461: astore #9
    //   463: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   466: checkcast androidx/compose/ui/Modifier
    //   469: fconst_1
    //   470: iconst_0
    //   471: iconst_2
    //   472: aconst_null
    //   473: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   476: astore #9
    //   478: aload #8
    //   480: astore #11
    //   482: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   485: pop
    //   486: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   489: astore #12
    //   491: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   494: pop
    //   495: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   498: astore #13
    //   500: aload #12
    //   502: aload #13
    //   504: aload #11
    //   506: iconst_0
    //   507: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   510: astore #12
    //   512: aload #9
    //   514: astore #9
    //   516: aload #12
    //   518: astore #12
    //   520: aload #11
    //   522: dup
    //   523: astore #11
    //   525: iconst_0
    //   526: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   529: invokestatic hashCode : (J)I
    //   532: istore #13
    //   534: aload #11
    //   536: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   541: astore #14
    //   543: aload #11
    //   545: aload #9
    //   547: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   550: astore #9
    //   552: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   555: pop
    //   556: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   559: astore #15
    //   561: aload #11
    //   563: dup
    //   564: astore #11
    //   566: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   571: instanceof androidx/compose/runtime/Applier
    //   574: ifne -> 580
    //   577: invokestatic invalidApplier : ()V
    //   580: aload #11
    //   582: invokeinterface startReusableNode : ()V
    //   587: aload #11
    //   589: invokeinterface getInserting : ()Z
    //   594: ifeq -> 609
    //   597: aload #11
    //   599: aload #15
    //   601: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   606: goto -> 616
    //   609: aload #11
    //   611: invokeinterface useNode : ()V
    //   616: aload #11
    //   618: dup
    //   619: astore #15
    //   621: dup
    //   622: astore #15
    //   624: aload #12
    //   626: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   629: pop
    //   630: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   633: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   636: aload #15
    //   638: aload #14
    //   640: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   643: pop
    //   644: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   647: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   650: aload #15
    //   652: iload #13
    //   654: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   657: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   660: pop
    //   661: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   664: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   667: aload #15
    //   669: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   672: pop
    //   673: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   676: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   679: aload #15
    //   681: aload #9
    //   683: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   686: pop
    //   687: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   690: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   693: aload #11
    //   695: astore #9
    //   697: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   700: aload #9
    //   702: astore #9
    //   704: checkcast androidx/compose/foundation/layout/ColumnScope
    //   707: pop
    //   708: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   711: pop
    //   712: invokestatic access$getEllipsis$cp : ()I
    //   715: istore #12
    //   717: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   720: pop
    //   721: invokestatic access$getMedium$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   724: astore #13
    //   726: aload_0
    //   727: aconst_null
    //   728: lconst_0
    //   729: aconst_null
    //   730: lconst_0
    //   731: aconst_null
    //   732: aload #13
    //   734: aconst_null
    //   735: lconst_0
    //   736: aconst_null
    //   737: aconst_null
    //   738: lconst_0
    //   739: iload #12
    //   741: iconst_0
    //   742: iconst_1
    //   743: iconst_0
    //   744: aconst_null
    //   745: aconst_null
    //   746: aload #9
    //   748: ldc 1572864
    //   750: bipush #14
    //   752: iload #7
    //   754: iand
    //   755: ior
    //   756: sipush #24960
    //   759: ldc 241598
    //   761: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   764: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   767: pop
    //   768: invokestatic access$getEllipsis$cp : ()I
    //   771: istore #12
    //   773: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   776: pop
    //   777: aload #9
    //   779: bipush #6
    //   781: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   784: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   787: astore #13
    //   789: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   792: pop
    //   793: aload #9
    //   795: bipush #6
    //   797: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   800: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   803: lstore #43
    //   805: aload_1
    //   806: aconst_null
    //   807: lload #43
    //   809: aconst_null
    //   810: lconst_0
    //   811: aconst_null
    //   812: aconst_null
    //   813: aconst_null
    //   814: lconst_0
    //   815: aconst_null
    //   816: aconst_null
    //   817: lconst_0
    //   818: iload #12
    //   820: iconst_0
    //   821: iconst_1
    //   822: iconst_0
    //   823: aconst_null
    //   824: aload #13
    //   826: aload #9
    //   828: bipush #14
    //   830: iload #7
    //   832: iconst_3
    //   833: ishr
    //   834: iand
    //   835: sipush #24960
    //   838: ldc 110586
    //   840: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   843: aload #11
    //   845: invokeinterface endNode : ()V
    //   850: aload_3
    //   851: ifnonnull -> 873
    //   854: aload #8
    //   856: ldc -1566074810
    //   858: invokeinterface startReplaceGroup : (I)V
    //   863: aload #8
    //   865: invokeinterface endReplaceGroup : ()V
    //   870: goto -> 927
    //   873: aload #8
    //   875: ldc -1566074809
    //   877: invokeinterface startReplaceGroup : (I)V
    //   882: aload_3
    //   883: dup
    //   884: astore #12
    //   886: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   889: checkcast androidx/compose/ui/Modifier
    //   892: ldc 34.0
    //   894: invokestatic constructor-impl : (F)F
    //   897: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   900: iconst_0
    //   901: aconst_null
    //   902: aconst_null
    //   903: aconst_null
    //   904: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   907: pop
    //   908: invokestatic getLambda$-914544978$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   911: aload #8
    //   913: ldc 1572912
    //   915: bipush #60
    //   917: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   920: aload #8
    //   922: invokeinterface endReplaceGroup : ()V
    //   927: aload #10
    //   929: invokeinterface endNode : ()V
    //   934: aconst_null
    //   935: fconst_0
    //   936: lconst_0
    //   937: aload #4
    //   939: iconst_0
    //   940: bipush #7
    //   942: invokestatic HorizontalDivider-9IZ8Weo : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V
    //   945: goto -> 955
    //   948: aload #4
    //   950: invokeinterface skipToGroupEnd : ()V
    //   955: aload #4
    //   957: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   962: dup
    //   963: ifnull -> 985
    //   966: aload_0
    //   967: aload_1
    //   968: aload_2
    //   969: aload_3
    //   970: iload #5
    //   972: iload #6
    //   974: <illegal opcode> invoke : (Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;II)Lkotlin/jvm/functions/Function2;
    //   979: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   984: return
    //   985: pop
    //   986: return
  }
  
  private static final void ChromiumSurface(Component paramComponent, List<? extends Component> paramList, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -1871504802
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 44
    //   23: iload #6
    //   25: aload #4
    //   27: aload_0
    //   28: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   33: ifeq -> 40
    //   36: iconst_4
    //   37: goto -> 41
    //   40: iconst_2
    //   41: ior
    //   42: istore #6
    //   44: iload #5
    //   46: bipush #48
    //   48: iand
    //   49: ifne -> 94
    //   52: iload #6
    //   54: iload #5
    //   56: bipush #64
    //   58: iand
    //   59: ifne -> 73
    //   62: aload #4
    //   64: aload_1
    //   65: invokeinterface changed : (Ljava/lang/Object;)Z
    //   70: goto -> 81
    //   73: aload #4
    //   75: aload_1
    //   76: invokeinterface changedInstance : (Ljava/lang/Object;)Z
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
    //   107: aload_2
    //   108: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   113: ifeq -> 122
    //   116: sipush #256
    //   119: goto -> 125
    //   122: sipush #128
    //   125: ior
    //   126: istore #6
    //   128: iload #5
    //   130: sipush #3072
    //   133: iand
    //   134: ifne -> 162
    //   137: iload #6
    //   139: aload #4
    //   141: aload_3
    //   142: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   147: ifeq -> 156
    //   150: sipush #2048
    //   153: goto -> 159
    //   156: sipush #1024
    //   159: ior
    //   160: istore #6
    //   162: aload #4
    //   164: iload #6
    //   166: sipush #1171
    //   169: iand
    //   170: sipush #1170
    //   173: if_icmpeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #6
    //   183: iconst_1
    //   184: iand
    //   185: invokeinterface shouldExecute : (ZI)Z
    //   190: ifeq -> 931
    //   193: aload #4
    //   195: dup
    //   196: astore #9
    //   198: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   203: dup
    //   204: astore #11
    //   206: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   209: pop
    //   210: invokestatic getEmpty : ()Ljava/lang/Object;
    //   213: if_acmpne -> 239
    //   216: new com/aibrowser/desktop/DesktopBrowserSurfaceHost
    //   219: dup
    //   220: invokespecial <init> : ()V
    //   223: astore #12
    //   225: aload #9
    //   227: aload #12
    //   229: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   234: aload #12
    //   236: goto -> 241
    //   239: aload #11
    //   241: checkcast com/aibrowser/desktop/DesktopBrowserSurfaceHost
    //   244: dup
    //   245: astore #8
    //   247: astore #7
    //   249: aload #4
    //   251: astore #9
    //   253: aload #4
    //   255: aload_0
    //   256: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   261: aload #4
    //   263: aload #7
    //   265: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   270: ior
    //   271: iload #6
    //   273: sipush #896
    //   276: iand
    //   277: sipush #256
    //   280: if_icmpne -> 287
    //   283: iconst_1
    //   284: goto -> 288
    //   287: iconst_0
    //   288: ior
    //   289: istore #10
    //   291: aload #9
    //   293: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   298: astore #12
    //   300: iload #10
    //   302: ifne -> 317
    //   305: aload #12
    //   307: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   310: pop
    //   311: invokestatic getEmpty : ()Ljava/lang/Object;
    //   314: if_acmpne -> 342
    //   317: aload_0
    //   318: aload #7
    //   320: aload_2
    //   321: <illegal opcode> invoke : (Ljava/awt/Component;Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;
    //   326: astore #8
    //   328: aload #9
    //   330: aload #8
    //   332: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   337: aload #8
    //   339: goto -> 344
    //   342: aload #12
    //   344: checkcast kotlin/jvm/functions/Function0
    //   347: dup
    //   348: astore #9
    //   350: astore #8
    //   352: aload_0
    //   353: ifnonnull -> 372
    //   356: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   359: checkcast androidx/compose/ui/Modifier
    //   362: fconst_0
    //   363: invokestatic constructor-impl : (F)F
    //   366: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   369: goto -> 383
    //   372: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   375: checkcast androidx/compose/ui/Modifier
    //   378: fconst_0
    //   379: iconst_1
    //   380: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   383: dup
    //   384: astore #9
    //   386: aload #4
    //   388: astore #11
    //   390: aload #4
    //   392: aload #8
    //   394: invokeinterface changed : (Ljava/lang/Object;)Z
    //   399: istore #12
    //   401: aload #11
    //   403: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   408: astore #10
    //   410: iload #12
    //   412: ifne -> 427
    //   415: aload #10
    //   417: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   420: pop
    //   421: invokestatic getEmpty : ()Ljava/lang/Object;
    //   424: if_acmpne -> 455
    //   427: astore #20
    //   429: aload #8
    //   431: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;
    //   436: aload #20
    //   438: swap
    //   439: astore #9
    //   441: aload #11
    //   443: aload #9
    //   445: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   450: aload #9
    //   452: goto -> 457
    //   455: aload #10
    //   457: checkcast kotlin/jvm/functions/Function1
    //   460: dup
    //   461: astore #10
    //   463: invokestatic onGloballyPositioned : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   466: astore #9
    //   468: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   471: pop
    //   472: invokestatic access$getWhite$cp : ()J
    //   475: aload #4
    //   477: astore #12
    //   479: aload #4
    //   481: aload #7
    //   483: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   488: istore #10
    //   490: aload #12
    //   492: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   497: astore #11
    //   499: iload #10
    //   501: ifne -> 516
    //   504: aload #11
    //   506: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   509: pop
    //   510: invokestatic getEmpty : ()Ljava/lang/Object;
    //   513: if_acmpne -> 547
    //   516: lstore #20
    //   518: aload #7
    //   520: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;)Lkotlin/jvm/functions/Function0;
    //   525: astore #10
    //   527: lload #20
    //   529: aload #10
    //   531: astore #10
    //   533: aload #12
    //   535: aload #10
    //   537: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   542: aload #10
    //   544: goto -> 549
    //   547: aload #11
    //   549: checkcast kotlin/jvm/functions/Function0
    //   552: dup
    //   553: astore #12
    //   555: aload #9
    //   557: aload #4
    //   559: astore #12
    //   561: aload #4
    //   563: aload #7
    //   565: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   570: iload #6
    //   572: bipush #112
    //   574: iand
    //   575: bipush #32
    //   577: if_icmpeq -> 599
    //   580: iload #6
    //   582: bipush #64
    //   584: iand
    //   585: ifeq -> 603
    //   588: aload #4
    //   590: aload_1
    //   591: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   596: ifeq -> 603
    //   599: iconst_1
    //   600: goto -> 604
    //   603: iconst_0
    //   604: ior
    //   605: aload #4
    //   607: aload_0
    //   608: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   613: ior
    //   614: aload #4
    //   616: aload #8
    //   618: invokeinterface changed : (Ljava/lang/Object;)Z
    //   623: ior
    //   624: istore #10
    //   626: aload #12
    //   628: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   633: astore #11
    //   635: iload #10
    //   637: ifne -> 652
    //   640: aload #11
    //   642: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   645: pop
    //   646: invokestatic getEmpty : ()Ljava/lang/Object;
    //   649: if_acmpne -> 695
    //   652: astore #9
    //   654: astore #10
    //   656: lstore #20
    //   658: aload #7
    //   660: aload_1
    //   661: aload_0
    //   662: aload #8
    //   664: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;Ljava/util/List;Ljava/awt/Component;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;
    //   669: astore #8
    //   671: lload #20
    //   673: aload #10
    //   675: aload #9
    //   677: aload #8
    //   679: astore #10
    //   681: aload #12
    //   683: aload #10
    //   685: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   690: aload #10
    //   692: goto -> 697
    //   695: aload #11
    //   697: checkcast kotlin/jvm/functions/Function1
    //   700: dup
    //   701: astore #12
    //   703: aload #4
    //   705: bipush #6
    //   707: iconst_0
    //   708: invokestatic SwingPanel-euL9pac : (JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   711: aload_0
    //   712: aload #4
    //   714: astore #10
    //   716: aload #4
    //   718: aload_0
    //   719: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   724: iload #6
    //   726: sipush #7168
    //   729: iand
    //   730: sipush #2048
    //   733: if_icmpne -> 740
    //   736: iconst_1
    //   737: goto -> 741
    //   740: iconst_0
    //   741: ior
    //   742: istore #11
    //   744: aload #10
    //   746: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   751: astore #12
    //   753: iload #11
    //   755: ifne -> 770
    //   758: aload #12
    //   760: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   763: pop
    //   764: invokestatic getEmpty : ()Ljava/lang/Object;
    //   767: if_acmpne -> 804
    //   770: astore #20
    //   772: new com/aibrowser/desktop/DesktopBrowserAppKt$ChromiumSurface$4$1
    //   775: dup
    //   776: aload_0
    //   777: aload_3
    //   778: aconst_null
    //   779: invokespecial <init> : (Ljava/awt/Component;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V
    //   782: checkcast kotlin/jvm/functions/Function2
    //   785: aload #20
    //   787: swap
    //   788: astore #11
    //   790: aload #10
    //   792: aload #11
    //   794: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   799: aload #11
    //   801: goto -> 806
    //   804: aload #12
    //   806: checkcast kotlin/jvm/functions/Function2
    //   809: dup
    //   810: astore #9
    //   812: aload #4
    //   814: bipush #14
    //   816: iload #6
    //   818: iand
    //   819: invokestatic LaunchedEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   822: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   825: aload #4
    //   827: astore #10
    //   829: iload #6
    //   831: sipush #7168
    //   834: iand
    //   835: sipush #2048
    //   838: if_icmpne -> 845
    //   841: iconst_1
    //   842: goto -> 846
    //   845: iconst_0
    //   846: aload #4
    //   848: aload #7
    //   850: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   855: ior
    //   856: istore #11
    //   858: aload #10
    //   860: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   865: astore #12
    //   867: iload #11
    //   869: ifne -> 884
    //   872: aload #12
    //   874: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   877: pop
    //   878: invokestatic getEmpty : ()Ljava/lang/Object;
    //   881: if_acmpne -> 913
    //   884: astore #20
    //   886: aload_3
    //   887: aload #7
    //   889: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;)Lkotlin/jvm/functions/Function1;
    //   894: aload #20
    //   896: swap
    //   897: astore #11
    //   899: aload #10
    //   901: aload #11
    //   903: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   908: aload #11
    //   910: goto -> 915
    //   913: aload #12
    //   915: checkcast kotlin/jvm/functions/Function1
    //   918: dup
    //   919: astore #9
    //   921: aload #4
    //   923: bipush #6
    //   925: invokestatic DisposableEffect : (Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V
    //   928: goto -> 938
    //   931: aload #4
    //   933: invokeinterface skipToGroupEnd : ()V
    //   938: aload #4
    //   940: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   945: dup
    //   946: ifnull -> 966
    //   949: aload_0
    //   950: aload_1
    //   951: aload_2
    //   952: aload_3
    //   953: iload #5
    //   955: <illegal opcode> invoke : (Ljava/awt/Component;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)Lkotlin/jvm/functions/Function2;
    //   960: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   965: return
    //   966: pop
    //   967: return
  }
  
  private static final void RendererError(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1093793688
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
    //   127: ifeq -> 1301
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: astore #5
    //   143: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   146: pop
    //   147: invokestatic getCenterHorizontally : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   150: astore #6
    //   152: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   155: pop
    //   156: invokestatic getCenter : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   159: astore #7
    //   161: aload #5
    //   163: astore #5
    //   165: aload #7
    //   167: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   170: astore #7
    //   172: aload #6
    //   174: astore #6
    //   176: aload_2
    //   177: astore #8
    //   179: aload #7
    //   181: aload #6
    //   183: aload #8
    //   185: bipush #54
    //   187: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   190: astore #6
    //   192: aload #5
    //   194: astore #5
    //   196: aload #6
    //   198: astore #6
    //   200: aload #8
    //   202: dup
    //   203: astore #7
    //   205: iconst_0
    //   206: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   209: invokestatic hashCode : (J)I
    //   212: istore #8
    //   214: aload #7
    //   216: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   221: astore #9
    //   223: aload #7
    //   225: aload #5
    //   227: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   230: astore #5
    //   232: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   235: pop
    //   236: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   239: astore #10
    //   241: aload #7
    //   243: dup
    //   244: astore #7
    //   246: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   251: instanceof androidx/compose/runtime/Applier
    //   254: ifne -> 260
    //   257: invokestatic invalidApplier : ()V
    //   260: aload #7
    //   262: invokeinterface startReusableNode : ()V
    //   267: aload #7
    //   269: invokeinterface getInserting : ()Z
    //   274: ifeq -> 289
    //   277: aload #7
    //   279: aload #10
    //   281: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   286: goto -> 296
    //   289: aload #7
    //   291: invokeinterface useNode : ()V
    //   296: aload #7
    //   298: dup
    //   299: astore #11
    //   301: dup
    //   302: astore #10
    //   304: aload #6
    //   306: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   309: pop
    //   310: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   313: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   316: aload #10
    //   318: aload #9
    //   320: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   323: pop
    //   324: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   327: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   330: aload #10
    //   332: iload #8
    //   334: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   337: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   340: pop
    //   341: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   344: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   347: aload #10
    //   349: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   352: pop
    //   353: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   356: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   359: aload #10
    //   361: aload #5
    //   363: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   366: pop
    //   367: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   370: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   373: aload #7
    //   375: astore #5
    //   377: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   380: aload #5
    //   382: astore #5
    //   384: checkcast androidx/compose/foundation/layout/ColumnScope
    //   387: pop
    //   388: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   391: pop
    //   392: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   395: invokestatic getShield : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   398: aconst_null
    //   399: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   402: checkcast androidx/compose/ui/Modifier
    //   405: ldc 48.0
    //   407: invokestatic constructor-impl : (F)F
    //   410: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   413: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   416: pop
    //   417: aload #5
    //   419: bipush #6
    //   421: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   424: invokevirtual getError-0d7_KjU : ()J
    //   427: aload #5
    //   429: sipush #432
    //   432: iconst_0
    //   433: invokestatic Icon-ww6aTOc : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V
    //   436: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   439: checkcast androidx/compose/ui/Modifier
    //   442: ldc 16.0
    //   444: invokestatic constructor-impl : (F)F
    //   447: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   450: aload #5
    //   452: bipush #6
    //   454: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   457: aload_0
    //   458: invokevirtual getTitle : ()Ljava/lang/String;
    //   461: aconst_null
    //   462: lconst_0
    //   463: aconst_null
    //   464: lconst_0
    //   465: aconst_null
    //   466: aconst_null
    //   467: aconst_null
    //   468: lconst_0
    //   469: aconst_null
    //   470: aconst_null
    //   471: lconst_0
    //   472: iconst_0
    //   473: iconst_0
    //   474: iconst_0
    //   475: iconst_0
    //   476: aconst_null
    //   477: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   480: pop
    //   481: aload #5
    //   483: bipush #6
    //   485: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   488: invokevirtual getHeadlineSmall : ()Landroidx/compose/ui/text/TextStyle;
    //   491: aload #5
    //   493: iconst_0
    //   494: iconst_0
    //   495: ldc 131070
    //   497: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   500: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   503: checkcast androidx/compose/ui/Modifier
    //   506: ldc 8.0
    //   508: invokestatic constructor-impl : (F)F
    //   511: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   514: aload #5
    //   516: bipush #6
    //   518: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   521: aload_0
    //   522: invokevirtual getUrl : ()Ljava/lang/String;
    //   525: aconst_null
    //   526: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   529: pop
    //   530: aload #5
    //   532: bipush #6
    //   534: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   537: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   540: aconst_null
    //   541: lconst_0
    //   542: aconst_null
    //   543: aconst_null
    //   544: aconst_null
    //   545: lconst_0
    //   546: aconst_null
    //   547: aconst_null
    //   548: lconst_0
    //   549: iconst_0
    //   550: iconst_0
    //   551: iconst_0
    //   552: iconst_0
    //   553: aconst_null
    //   554: aconst_null
    //   555: aload #5
    //   557: iconst_0
    //   558: iconst_0
    //   559: ldc 262138
    //   561: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   564: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   567: checkcast androidx/compose/ui/Modifier
    //   570: ldc 20.0
    //   572: invokestatic constructor-impl : (F)F
    //   575: invokestatic height-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   578: aload #5
    //   580: bipush #6
    //   582: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   585: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   588: pop
    //   589: ldc 10.0
    //   591: invokestatic constructor-impl : (F)F
    //   594: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   597: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   600: astore #6
    //   602: aload #5
    //   604: astore #9
    //   606: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   609: checkcast androidx/compose/ui/Modifier
    //   612: astore #5
    //   614: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   617: pop
    //   618: invokestatic getTop : ()Landroidx/compose/ui/Alignment$Vertical;
    //   621: astore #8
    //   623: aload #6
    //   625: aload #8
    //   627: aload #9
    //   629: bipush #6
    //   631: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   634: astore #6
    //   636: aload #5
    //   638: astore #5
    //   640: aload #6
    //   642: astore #6
    //   644: aload #9
    //   646: dup
    //   647: astore #8
    //   649: iconst_0
    //   650: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   653: invokestatic hashCode : (J)I
    //   656: istore #9
    //   658: aload #8
    //   660: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   665: astore #10
    //   667: aload #8
    //   669: aload #5
    //   671: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   674: astore #5
    //   676: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   679: pop
    //   680: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   683: astore #11
    //   685: aload #8
    //   687: dup
    //   688: astore #8
    //   690: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   695: instanceof androidx/compose/runtime/Applier
    //   698: ifne -> 704
    //   701: invokestatic invalidApplier : ()V
    //   704: aload #8
    //   706: invokeinterface startReusableNode : ()V
    //   711: aload #8
    //   713: invokeinterface getInserting : ()Z
    //   718: ifeq -> 733
    //   721: aload #8
    //   723: aload #11
    //   725: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   730: goto -> 740
    //   733: aload #8
    //   735: invokeinterface useNode : ()V
    //   740: aload #8
    //   742: dup
    //   743: astore #11
    //   745: dup
    //   746: astore #11
    //   748: aload #6
    //   750: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   753: pop
    //   754: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   757: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   760: aload #11
    //   762: aload #10
    //   764: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   767: pop
    //   768: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   771: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   774: aload #11
    //   776: iload #9
    //   778: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   781: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   784: pop
    //   785: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   788: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   791: aload #11
    //   793: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   796: pop
    //   797: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   800: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   803: aload #11
    //   805: aload #5
    //   807: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   810: pop
    //   811: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   814: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   817: aload #8
    //   819: astore #5
    //   821: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   824: aload #5
    //   826: astore #5
    //   828: checkcast androidx/compose/foundation/layout/RowScope
    //   831: pop
    //   832: aload #5
    //   834: astore #6
    //   836: iload #4
    //   838: bipush #112
    //   840: iand
    //   841: bipush #32
    //   843: if_icmpeq -> 864
    //   846: iload #4
    //   848: bipush #64
    //   850: iand
    //   851: ifeq -> 868
    //   854: aload_2
    //   855: aload_1
    //   856: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   861: ifeq -> 868
    //   864: iconst_1
    //   865: goto -> 869
    //   868: iconst_0
    //   869: iload #4
    //   871: bipush #14
    //   873: iand
    //   874: iconst_4
    //   875: if_icmpeq -> 896
    //   878: iload #4
    //   880: bipush #8
    //   882: iand
    //   883: ifeq -> 900
    //   886: aload_2
    //   887: aload_0
    //   888: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   893: ifeq -> 900
    //   896: iconst_1
    //   897: goto -> 901
    //   900: iconst_0
    //   901: ior
    //   902: istore #9
    //   904: aload #6
    //   906: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   911: astore #10
    //   913: iload #9
    //   915: ifne -> 930
    //   918: aload #10
    //   920: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   923: pop
    //   924: invokestatic getEmpty : ()Ljava/lang/Object;
    //   927: if_acmpne -> 953
    //   930: aload_1
    //   931: aload_0
    //   932: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function0;
    //   937: astore #9
    //   939: aload #6
    //   941: aload #9
    //   943: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   948: aload #9
    //   950: goto -> 955
    //   953: aload #10
    //   955: checkcast kotlin/jvm/functions/Function0
    //   958: dup
    //   959: astore #6
    //   961: aconst_null
    //   962: iconst_0
    //   963: aconst_null
    //   964: aconst_null
    //   965: aconst_null
    //   966: aconst_null
    //   967: aconst_null
    //   968: aconst_null
    //   969: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   972: pop
    //   973: invokestatic getLambda$590685710$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   976: aload #5
    //   978: ldc 805306368
    //   980: sipush #510
    //   983: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   986: aload #5
    //   988: astore #6
    //   990: iload #4
    //   992: bipush #112
    //   994: iand
    //   995: bipush #32
    //   997: if_icmpeq -> 1018
    //   1000: iload #4
    //   1002: bipush #64
    //   1004: iand
    //   1005: ifeq -> 1022
    //   1008: aload_2
    //   1009: aload_1
    //   1010: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1015: ifeq -> 1022
    //   1018: iconst_1
    //   1019: goto -> 1023
    //   1022: iconst_0
    //   1023: istore #9
    //   1025: aload #6
    //   1027: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1032: astore #10
    //   1034: iload #9
    //   1036: ifne -> 1051
    //   1039: aload #10
    //   1041: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1044: pop
    //   1045: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1048: if_acmpne -> 1078
    //   1051: new com/aibrowser/desktop/DesktopBrowserAppKt$RendererError$1$1$2$1
    //   1054: dup
    //   1055: aload_1
    //   1056: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1059: checkcast kotlin/reflect/KFunction
    //   1062: astore #9
    //   1064: aload #6
    //   1066: aload #9
    //   1068: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1073: aload #9
    //   1075: goto -> 1080
    //   1078: aload #10
    //   1080: checkcast kotlin/reflect/KFunction
    //   1083: dup
    //   1084: astore #6
    //   1086: checkcast kotlin/jvm/functions/Function0
    //   1089: aconst_null
    //   1090: iconst_0
    //   1091: aconst_null
    //   1092: aconst_null
    //   1093: aconst_null
    //   1094: aconst_null
    //   1095: aconst_null
    //   1096: aconst_null
    //   1097: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   1100: pop
    //   1101: invokestatic getLambda$958028876$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1104: aload #5
    //   1106: ldc 805306368
    //   1108: sipush #510
    //   1111: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1114: aload_0
    //   1115: invokevirtual getRendererRepairAvailable : ()Z
    //   1118: ifeq -> 1268
    //   1121: aload #5
    //   1123: ldc 1780246230
    //   1125: invokeinterface startReplaceGroup : (I)V
    //   1130: aload #5
    //   1132: astore #6
    //   1134: iload #4
    //   1136: bipush #112
    //   1138: iand
    //   1139: bipush #32
    //   1141: if_icmpeq -> 1162
    //   1144: iload #4
    //   1146: bipush #64
    //   1148: iand
    //   1149: ifeq -> 1166
    //   1152: aload_2
    //   1153: aload_1
    //   1154: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   1159: ifeq -> 1166
    //   1162: iconst_1
    //   1163: goto -> 1167
    //   1166: iconst_0
    //   1167: istore #9
    //   1169: aload #6
    //   1171: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   1176: astore #10
    //   1178: iload #9
    //   1180: ifne -> 1195
    //   1183: aload #10
    //   1185: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   1188: pop
    //   1189: invokestatic getEmpty : ()Ljava/lang/Object;
    //   1192: if_acmpne -> 1222
    //   1195: new com/aibrowser/desktop/DesktopBrowserAppKt$RendererError$1$1$3$1
    //   1198: dup
    //   1199: aload_1
    //   1200: invokespecial <init> : (Lcom/aibrowser/desktop/DesktopBrowserController;)V
    //   1203: checkcast kotlin/reflect/KFunction
    //   1206: astore #9
    //   1208: aload #6
    //   1210: aload #9
    //   1212: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   1217: aload #9
    //   1219: goto -> 1224
    //   1222: aload #10
    //   1224: checkcast kotlin/reflect/KFunction
    //   1227: dup
    //   1228: astore #6
    //   1230: checkcast kotlin/jvm/functions/Function0
    //   1233: aconst_null
    //   1234: iconst_0
    //   1235: aconst_null
    //   1236: aconst_null
    //   1237: aconst_null
    //   1238: aconst_null
    //   1239: aconst_null
    //   1240: aconst_null
    //   1241: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopBrowserAppKt;
    //   1244: pop
    //   1245: invokestatic getLambda$404564369$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   1248: aload #5
    //   1250: ldc 805306368
    //   1252: sipush #510
    //   1255: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   1258: aload #5
    //   1260: invokeinterface endReplaceGroup : ()V
    //   1265: goto -> 1284
    //   1268: aload #5
    //   1270: ldc 1780351940
    //   1272: invokeinterface startReplaceGroup : (I)V
    //   1277: aload #5
    //   1279: invokeinterface endReplaceGroup : ()V
    //   1284: aload #8
    //   1286: invokeinterface endNode : ()V
    //   1291: aload #7
    //   1293: invokeinterface endNode : ()V
    //   1298: goto -> 1307
    //   1301: aload_2
    //   1302: invokeinterface skipToGroupEnd : ()V
    //   1307: aload_2
    //   1308: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   1313: dup
    //   1314: ifnull -> 1331
    //   1317: aload_0
    //   1318: aload_1
    //   1319: iload_3
    //   1320: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopTab;Lcom/aibrowser/desktop/DesktopBrowserController;I)Lkotlin/jvm/functions/Function2;
    //   1325: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   1330: return
    //   1331: pop
    //   1332: return
  }
  
  private static final DesktopBrowserState RevealedDesktopBrowserSurface$lambda$0(State<DesktopBrowserState> paramState) {
    return (DesktopBrowserState)(paramState = paramState).getValue();
  }
  
  private static final String BrowserToolbar$lambda$1(MutableState<String> paramMutableState) {
    State state;
    return (String)(state = (State)paramMutableState).getValue();
  }
  
  private static final void BrowserToolbar$lambda$2(MutableState<String> paramMutableState, String paramString) {
    paramMutableState = paramMutableState;
    paramString = paramString;
    paramMutableState.setValue(paramString);
  }
  
  private static final Integer LibraryPanel$lambda$1(MutableState<Integer> paramMutableState) {
    State state;
    return (Integer)(state = (State)paramMutableState).getValue();
  }
  
  private static final DesktopAppLockSettingsActions LocalDesktopAppLockSettings$lambda$0() {
    return null;
  }
  
  private static final Unit DesktopBrowserApp$lambda$0$0(long paramLong) {
    return Unit.INSTANCE;
  }
  
  private static final Unit DesktopBrowserApp$lambda$1(DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, long paramLong, Function1<? super Long, Unit> paramFunction1, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, Function2<? super Composer, ? super Integer, Unit> paramFunction2, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    DesktopBrowserApp(paramDesktopBrowserController, paramBoolean, paramLong, paramFunction1, paramDesktopAppLockSettingsActions, paramFunction2, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final Unit LockedDesktopBrowserSurface$lambda$0$0$0(Function1 paramFunction1, long paramLong, ContentDrawScope paramContentDrawScope) {
    Intrinsics.checkNotNullParameter(paramContentDrawScope, "$this$drawWithContent");
    paramContentDrawScope.drawContent();
    paramFunction1.invoke(Long.valueOf(paramLong));
    return Unit.INSTANCE;
  }
  
  private static final Unit LockedDesktopBrowserSurface$lambda$0$1(Function2 paramFunction2, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      paramFunction2.invoke(paramComposer, Integer.valueOf(0));
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit LockedDesktopBrowserSurface$lambda$0(Function1 paramFunction1, long paramLong, Function2 paramFunction2, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: iload #5
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #5
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 159
    //   27: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   30: checkcast androidx/compose/ui/Modifier
    //   33: fconst_0
    //   34: iconst_1
    //   35: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   38: aload #4
    //   40: astore #5
    //   42: aload #4
    //   44: aload_0
    //   45: invokeinterface changed : (Ljava/lang/Object;)Z
    //   50: aload #4
    //   52: lload_1
    //   53: invokeinterface changed : (J)Z
    //   58: ior
    //   59: istore #6
    //   61: aload #5
    //   63: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   68: astore #7
    //   70: iload #6
    //   72: ifne -> 87
    //   75: aload #7
    //   77: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   80: pop
    //   81: invokestatic getEmpty : ()Ljava/lang/Object;
    //   84: if_acmpne -> 112
    //   87: astore #6
    //   89: aload_0
    //   90: lload_1
    //   91: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;J)Lkotlin/jvm/functions/Function1;
    //   96: aload #6
    //   98: swap
    //   99: astore_0
    //   100: aload #5
    //   102: aload_0
    //   103: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   108: aload_0
    //   109: goto -> 114
    //   112: aload #7
    //   114: checkcast kotlin/jvm/functions/Function1
    //   117: dup
    //   118: astore_0
    //   119: invokestatic drawWithContent : (Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;
    //   122: aconst_null
    //   123: lconst_0
    //   124: lconst_0
    //   125: fconst_0
    //   126: fconst_0
    //   127: aconst_null
    //   128: ldc -495239559
    //   130: iconst_1
    //   131: aload_3
    //   132: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;
    //   137: aload #4
    //   139: bipush #54
    //   141: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   144: checkcast kotlin/jvm/functions/Function2
    //   147: aload #4
    //   149: ldc 12582912
    //   151: bipush #126
    //   153: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   156: goto -> 166
    //   159: aload #4
    //   161: invokeinterface skipToGroupEnd : ()V
    //   166: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   169: areturn
  }
  
  private static final Unit LockedDesktopBrowserSurface$lambda$1(long paramLong, Function1<? super Long, Unit> paramFunction1, Function2<? super Composer, ? super Integer, Unit> paramFunction2, int paramInt1, Composer paramComposer, int paramInt2) {
    LockedDesktopBrowserSurface(paramLong, paramFunction1, paramFunction2, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit RevealedDesktopBrowserSurface$lambda$1$0$0(DesktopBrowserController paramDesktopBrowserController, State<DesktopBrowserState> paramState, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      BrowserWorkspace(RevealedDesktopBrowserSurface$lambda$0(paramState), paramDesktopBrowserController, paramComposer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit RevealedDesktopBrowserSurface$lambda$1$0(DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, State<DesktopBrowserState> paramState, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: iload #4
    //   3: iconst_3
    //   4: iand
    //   5: iconst_2
    //   6: if_icmpeq -> 13
    //   9: iconst_1
    //   10: goto -> 14
    //   13: iconst_0
    //   14: iload #4
    //   16: iconst_1
    //   17: iand
    //   18: invokeinterface shouldExecute : (ZI)Z
    //   23: ifeq -> 194
    //   26: aload_2
    //   27: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   30: invokevirtual getInitializing : ()Z
    //   33: ifeq -> 65
    //   36: aload_3
    //   37: ldc 1982128714
    //   39: invokeinterface startReplaceGroup : (I)V
    //   44: aload_2
    //   45: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   48: invokevirtual getInitializationMessage : ()Ljava/lang/String;
    //   51: aload_3
    //   52: iconst_0
    //   53: invokestatic InitializationScreen : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   56: aload_3
    //   57: invokeinterface endReplaceGroup : ()V
    //   62: goto -> 191
    //   65: aload_2
    //   66: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   69: invokevirtual getFatalError : ()Ljava/lang/String;
    //   72: ifnull -> 139
    //   75: aload_2
    //   76: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   79: invokevirtual getTabs : ()Ljava/util/List;
    //   82: invokeinterface isEmpty : ()Z
    //   87: ifeq -> 139
    //   90: aload_3
    //   91: ldc 1982132637
    //   93: invokeinterface startReplaceGroup : (I)V
    //   98: aload_2
    //   99: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   102: invokevirtual getFatalError : ()Ljava/lang/String;
    //   105: dup
    //   106: ifnonnull -> 112
    //   109: pop
    //   110: ldc ''
    //   112: aload_2
    //   113: invokestatic RevealedDesktopBrowserSurface$lambda$0 : (Landroidx/compose/runtime/State;)Lcom/aibrowser/desktop/model/DesktopBrowserState;
    //   116: invokevirtual getRuntimeRepairAvailable : ()Z
    //   119: aload_0
    //   120: aload_3
    //   121: getstatic com/aibrowser/desktop/DesktopBrowserController.$stable : I
    //   124: bipush #6
    //   126: ishl
    //   127: invokestatic FatalErrorScreen : (Ljava/lang/String;ZLcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/Composer;I)V
    //   130: aload_3
    //   131: invokeinterface endReplaceGroup : ()V
    //   136: goto -> 191
    //   139: aload_3
    //   140: ldc 1982138704
    //   142: invokeinterface startReplaceGroup : (I)V
    //   147: getstatic com/aibrowser/desktop/DesktopBrowserAppKt.LocalDesktopAppLockSettings : Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   150: aload_1
    //   151: astore #4
    //   153: dup
    //   154: astore_1
    //   155: aload #4
    //   157: invokevirtual defaultProvidedValue$runtime : (Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;
    //   160: ldc 280376314
    //   162: iconst_1
    //   163: aload_0
    //   164: aload_2
    //   165: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function2;
    //   170: aload_3
    //   171: bipush #54
    //   173: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   176: checkcast kotlin/jvm/functions/Function2
    //   179: aload_3
    //   180: bipush #48
    //   182: invokestatic CompositionLocalProvider : (Landroidx/compose/runtime/ProvidedValue;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   185: aload_3
    //   186: invokeinterface endReplaceGroup : ()V
    //   191: goto -> 200
    //   194: aload_3
    //   195: invokeinterface skipToGroupEnd : ()V
    //   200: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   203: areturn
  }
  
  private static final Unit RevealedDesktopBrowserSurface$lambda$1(DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, State paramState, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: iload #4
    //   3: iconst_3
    //   4: iand
    //   5: iconst_2
    //   6: if_icmpeq -> 13
    //   9: iconst_1
    //   10: goto -> 14
    //   13: iconst_0
    //   14: iload #4
    //   16: iconst_1
    //   17: iand
    //   18: invokeinterface shouldExecute : (ZI)Z
    //   23: ifeq -> 74
    //   26: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   29: checkcast androidx/compose/ui/Modifier
    //   32: fconst_0
    //   33: iconst_1
    //   34: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   37: aconst_null
    //   38: lconst_0
    //   39: lconst_0
    //   40: fconst_0
    //   41: fconst_0
    //   42: aconst_null
    //   43: ldc 886977785
    //   45: iconst_1
    //   46: aload_0
    //   47: aload_1
    //   48: aload_2
    //   49: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;Landroidx/compose/runtime/State;)Lkotlin/jvm/functions/Function2;
    //   54: aload_3
    //   55: bipush #54
    //   57: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   60: checkcast kotlin/jvm/functions/Function2
    //   63: aload_3
    //   64: ldc 12582918
    //   66: bipush #126
    //   68: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   71: goto -> 80
    //   74: aload_3
    //   75: invokeinterface skipToGroupEnd : ()V
    //   80: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   83: areturn
  }
  
  private static final Unit RevealedDesktopBrowserSurface$lambda$2(DesktopBrowserController paramDesktopBrowserController, DesktopAppLockSettingsActions paramDesktopAppLockSettingsActions, int paramInt1, Composer paramComposer, int paramInt2) {
    RevealedDesktopBrowserSurface(paramDesktopBrowserController, paramDesktopAppLockSettingsActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit NeutralPrivacyScreen$lambda$1(int paramInt1, Composer paramComposer, int paramInt2) {
    NeutralPrivacyScreen(paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit InitializationScreen$lambda$1(String paramString, int paramInt1, Composer paramComposer, int paramInt2) {
    InitializationScreen(paramString, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit FatalErrorScreen$lambda$1(String paramString, boolean paramBoolean, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    FatalErrorScreen(paramString, paramBoolean, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final float BrowserWorkspace$lambda$0$0$0$1$0$0(State paramState) {
    return ((Number)(paramState = paramState = paramState).getValue()).floatValue();
  }
  
  private static final Unit BrowserWorkspace$lambda$0$0$0$1(State paramState, AnimatedVisibilityScope paramAnimatedVisibilityScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramAnimatedVisibilityScope, "$this$AnimatedVisibility");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Composer composer = paramComposer;
      boolean bool = paramComposer.changed(paramState);
      Object object = composer.rememberedValue();
      Function0 function0 = paramState::BrowserWorkspace$lambda$0$0$0$1$0$0;
      composer.updateRememberedValue(function0);
      ProgressIndicatorKt.LinearProgressIndicator-GJbTh5U(function0 = (bool || object == Composer.Companion.getEmpty()) ? function0 : (Function0)object, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl(2.0F)), 0L, 0L, 0, 0.0F, null, paramComposer, 48, 124);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserWorkspace$lambda$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, ColumnScope paramColumnScope, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      paramComposer.startReplaceGroup(-1314699589);
      CompositionLocal compositionLocal = (CompositionLocal)DesktopEditionThemeKt.getLocalDesktopEdition();
      byte b = 2;
      b = 0;
      BrowserEdition browserEdition;
      Object object;
      Composer composer;
      boolean bool = DesktopEditionChromeKt.desktopEditionChrome(browserEdition = (BrowserEdition)(object = (composer = paramComposer).consume(compositionLocal)), 1280).getHorizontalTabs();
      paramComposer.endReplaceGroup();
      paramComposer.startReplaceGroup(-2100980358);
      paramComposer.endReplaceGroup();
      if (!paramDesktopBrowserState.getWebAppMode() ? bool : false) {
        paramComposer.startReplaceGroup(-2100964078);
        TabStrip(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
        paramComposer.endReplaceGroup();
      } else {
        paramComposer.startReplaceGroup(-2100899691);
        paramComposer.endReplaceGroup();
      } 
      DesktopTab desktopTab;
      if ((desktopTab = paramDesktopBrowserState.getSelectedTab()) == null) {
        paramComposer.startReplaceGroup(-2100845008);
        paramComposer.endReplaceGroup();
      } else {
        paramComposer.startReplaceGroup(-2100845007);
        DesktopTab desktopTab1 = desktopTab;
        if (paramDesktopBrowserState.getWebAppMode()) {
          paramComposer.startReplaceGroup(-246980351);
          WebAppToolbar(desktopTab1, paramDesktopBrowserController, paramComposer, DesktopTab.$stable | DesktopBrowserController.$stable << 3);
          paramComposer.endReplaceGroup();
        } else {
          paramComposer.startReplaceGroup(-246979191);
          BrowserToolbar(desktopTab1, paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, DesktopTab.$stable | DesktopBrowserState.$stable << 3 | DesktopBrowserController.$stable << 6);
          paramComposer.endReplaceGroup();
        } 
        State state = AnimateAsStateKt.animateFloatAsState(desktopTab1.getProgress(), null, 0.0F, "page-progress", null, paramComposer, 3072, 22);
        AnimatedVisibilityKt.AnimatedVisibility(paramColumnScope, desktopTab1.getLoading(), null, EnterExitTransitionKt.fadeIn$default$64338df7(null, 0.0F, 3), EnterExitTransitionKt.fadeOut$default$1ec09853(null, 0.0F, 3), null, (Function3)ComposableLambdaKt.rememberComposableLambda$2465fffb(-1894008293, true, (Function)state::BrowserWorkspace$lambda$0$0$0$1, paramComposer, 54), paramComposer, 1600512, 18);
        paramComposer.endReplaceGroup();
      } 
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserWorkspace$lambda$0$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      BrowserContentArea(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramComposer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserWorkspace$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    BrowserWorkspace(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit RetainedBrowserContent$lambda$0(boolean paramBoolean, Function2<? super Composer, ? super Integer, Unit> paramFunction21, Function2<? super Composer, ? super Integer, Unit> paramFunction22, int paramInt1, Composer paramComposer, int paramInt2) {
    RetainedBrowserContent(paramBoolean, paramFunction21, paramFunction22, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserContentArea$lambda$0(boolean paramBoolean, DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramBoxWithConstraintsScope, "$this$BoxWithConstraints");
    int i = paramInt;
    if ((paramInt & 0x6) == 0)
      i |= paramComposer.changed(paramBoxWithConstraintsScope) ? 4 : 2; 
    if (paramComposer.shouldExecute(((i & 0x13) != 18), i & 0x1)) {
      paramInt = (int)paramBoxWithConstraintsScope.getMaxWidth-D9Ej5fM();
      Modifier modifier1 = SizeKt.fillMaxSize$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      Composer composer5 = paramComposer;
      Arrangement.Horizontal horizontal = Arrangement.getStart();
      Alignment.Vertical vertical = Alignment.Companion.getTop();
      MeasurePolicy measurePolicy1 = RowKt.rowMeasurePolicy(horizontal, vertical, composer5, 0);
      modifier1 = modifier1;
      measurePolicy1 = measurePolicy1;
      Composer composer3;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3 = composer5, 0));
      CompositionLocalMap compositionLocalMap1 = composer3.getCurrentCompositionLocalMap();
      modifier1 = ComposedModifierKt.materializeModifier(composer3, modifier1);
      Function0 function01 = ComposeUiNode.Companion.getConstructor();
      if (!((composer3 = composer3).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer3.startReusableNode();
      if (composer3.getInserting()) {
        composer3.createNode(function01);
      } else {
        composer3.useNode();
      } 
      Composer composer6;
      Composer composer8;
      Updater.set-impl(composer6 = composer8 = composer3, measurePolicy1, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer6, compositionLocalMap1, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer6, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer6, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer6, modifier1, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer3;
      composer1 = composer1;
      RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
      BrowserSideChrome(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramInt, composer1, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
      Modifier modifier2 = SizeKt.fillMaxHeight$default$37eaabc2(RowScope.weight$default(rowScope, (Modifier)Modifier.Companion, 1.0F, false, 2, null), 0.0F, 1);
      Composer composer4 = composer1;
      Alignment alignment;
      MeasurePolicy measurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(alignment = Alignment.Companion.getTopStart(), false);
      modifier2 = modifier2;
      measurePolicy2 = measurePolicy2;
      int k = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4 = composer4, 0));
      CompositionLocalMap compositionLocalMap2 = composer4.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer4, modifier2);
      Function0 function02 = ComposeUiNode.Companion.getConstructor();
      if (!((composer4 = composer4).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer4.startReusableNode();
      if (composer4.getInserting()) {
        composer4.createNode(function02);
      } else {
        composer4.useNode();
      } 
      Composer composer7;
      Updater.set-impl(composer7 = composer7 = composer4, measurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer7, compositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer7, Integer.valueOf(k), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer7, modifier2, ComposeUiNode.Companion.getSetModifier());
      Composer composer2 = composer4;
      composer2 = composer2;
      (BoxScope)BoxScopeInstance.INSTANCE;
      BrowserPageContent(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, composer2, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
      composer4.endNode();
      CompositionLocal compositionLocal = (CompositionLocal)DesktopEditionThemeKt.getLocalDesktopEdition();
      Object object;
      boolean bool = DesktopEditionChromeKt.desktopEditionChrome((BrowserEdition)(object = (composer2 = composer1).consume(compositionLocal)), paramInt).getRightAiPanel();
      boolean bool1;
      if ((bool1 = (!paramBoolean && !paramDesktopBrowserState.getWebAppMode()) ? true : false) && paramDesktopBrowserState.getPanel() == DesktopPanel.AI && bool) {
        composer1.startReplaceGroup(-1350919971);
        LibraryPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramInt, true, composer1, 0xC00 | DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3, 0);
        composer1.endReplaceGroup();
      } else {
        composer1.startReplaceGroup(-1350823871);
        composer1.endReplaceGroup();
      } 
      composer3.endNode();
      if (!paramBoolean) {
        paramComposer.startReplaceGroup(-1903927115);
        String str;
        if ((str = paramDesktopBrowserState.getStatusMessage()) == null) {
          paramComposer.startReplaceGroup(1107801580);
          paramComposer.endReplaceGroup();
        } else {
          paramComposer.startReplaceGroup(1107801581);
          String str1;
          StatusBanner(str1 = str, paramDesktopBrowserController, PaddingKt.padding-VpY3zN4(paramBoxWithConstraintsScope.align((Modifier)Modifier.Companion, Alignment.Companion.getTopCenter()), Dp.constructor-impl(12.0F), Dp.constructor-impl(8.0F)), paramComposer, DesktopBrowserController.$stable << 3, 0);
          paramComposer.endReplaceGroup();
        } 
        paramComposer.endReplaceGroup();
      } else {
        paramComposer.startReplaceGroup(1108042141);
        paramComposer.endReplaceGroup();
      } 
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserContentArea$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, Composer paramComposer, int paramInt2) {
    BrowserContentArea(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserSideChrome$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    BrowserSideChrome(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramInt1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserSideChrome$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, AnimatedVisibilityScope paramAnimatedVisibilityScope, Composer paramComposer, int paramInt2) {
    Intrinsics.checkNotNullParameter(paramAnimatedVisibilityScope, "$this$AnimatedVisibility");
    if (paramComposer.shouldExecute(((paramInt2 & 0x11) != 16), paramInt2 & 0x1)) {
      LibraryPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramInt1, false, paramComposer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserSideChrome$lambda$2(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    BrowserSideChrome(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramInt1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserPageContent$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, boolean paramBoolean, int paramInt1, Composer paramComposer, int paramInt2) {
    BrowserPageContent(paramDesktopBrowserState, paramDesktopBrowserController, paramBoolean, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit WebAppToolbar$lambda$1(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    WebAppToolbar(paramDesktopTab, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit StatusBanner$lambda$0(String paramString, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier2 = PaddingKt.padding-VpY3zN4$default$4d748e34(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl(40.0F)), Dp.constructor-impl(14.0F), 0.0F, 2);
      Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
      Composer composer3 = paramComposer;
      Arrangement.Horizontal horizontal;
      MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy(horizontal = Arrangement.getStart(), vertical, composer3, 48);
      modifier2 = modifier2;
      measurePolicy = measurePolicy;
      Composer composer1;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer3, 0));
      CompositionLocalMap compositionLocalMap = composer1.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer1, modifier2);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer1 = composer1).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer1.startReusableNode();
      if (composer1.getInserting()) {
        composer1.createNode(function0);
      } else {
        composer1.useNode();
      } 
      Composer composer4;
      Updater.set-impl(composer4 = composer4 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer4, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer4, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer4, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer4, modifier2, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      RowScope rowScope;
      Modifier modifier1 = RowScope.weight$default(rowScope = (RowScope)RowScopeInstance.INSTANCE, (Modifier)Modifier.Companion, 1.0F, false, 2, null);
      i = TextOverflow.access$getEllipsis$cp();
      TextKt.Text-Nvy7gAk(paramString, modifier1, 0L, null, 0L, null, null, null, 0L, null, null, 0L, i, false, 1, 0, null, null, composer, 0, 24960, 241660);
      Composer composer2 = composer;
      boolean bool = composer.changedInstance(paramDesktopBrowserController);
      Object object = composer2.rememberedValue();
      KFunction kFunction = (KFunction)new DesktopBrowserAppKt$StatusBanner$1$1$1$1(paramDesktopBrowserController);
      composer2.updateRememberedValue(kFunction);
      IconButtonKt.IconButton((Function0)(object = (bool || object == Composer.Companion.getEmpty()) ? kFunction : (KFunction)object), SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(36.0F)), false, null, null, null, ComposableSingletons$DesktopBrowserAppKt.getLambda$1249182285$AI_Browser_desktop_app(), composer, 1572912, 60);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit StatusBanner$lambda$1(String paramString, DesktopBrowserController paramDesktopBrowserController, Modifier paramModifier, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    StatusBanner(paramString, paramDesktopBrowserController, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final Unit TabStrip$lambda$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab) {
    paramDesktopBrowserController.selectTab(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit TabStrip$lambda$0$0$1$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab) {
    paramDesktopBrowserController.closeTab(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit TabStrip$lambda$0$0$1(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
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
    //   21: ifeq -> 576
    //   24: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   27: checkcast androidx/compose/ui/Modifier
    //   30: fconst_0
    //   31: iconst_1
    //   32: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   35: ldc 10.0
    //   37: invokestatic constructor-impl : (F)F
    //   40: fconst_0
    //   41: ldc 3.0
    //   43: invokestatic constructor-impl : (F)F
    //   46: fconst_0
    //   47: bipush #10
    //   49: invokestatic padding-qDBjuR0$default$1e752774 : (Landroidx/compose/ui/Modifier;FFFFI)Landroidx/compose/ui/Modifier;
    //   52: astore_3
    //   53: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   56: pop
    //   57: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   60: astore #4
    //   62: aload_2
    //   63: astore #5
    //   65: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   68: pop
    //   69: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   72: dup
    //   73: astore_2
    //   74: aload #4
    //   76: aload #5
    //   78: bipush #48
    //   80: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   83: astore_2
    //   84: aload_3
    //   85: astore_3
    //   86: aload_2
    //   87: astore_2
    //   88: aload #5
    //   90: dup
    //   91: astore #4
    //   93: iconst_0
    //   94: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   97: invokestatic hashCode : (J)I
    //   100: istore #5
    //   102: aload #4
    //   104: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   109: astore #6
    //   111: aload #4
    //   113: aload_3
    //   114: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   117: astore_3
    //   118: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   121: pop
    //   122: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   125: astore #7
    //   127: aload #4
    //   129: dup
    //   130: astore #4
    //   132: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   137: instanceof androidx/compose/runtime/Applier
    //   140: ifne -> 146
    //   143: invokestatic invalidApplier : ()V
    //   146: aload #4
    //   148: invokeinterface startReusableNode : ()V
    //   153: aload #4
    //   155: invokeinterface getInserting : ()Z
    //   160: ifeq -> 175
    //   163: aload #4
    //   165: aload #7
    //   167: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   172: goto -> 182
    //   175: aload #4
    //   177: invokeinterface useNode : ()V
    //   182: aload #4
    //   184: dup
    //   185: astore #7
    //   187: dup
    //   188: astore #7
    //   190: aload_2
    //   191: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   194: pop
    //   195: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   198: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   201: aload #7
    //   203: aload #6
    //   205: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   208: pop
    //   209: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   212: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   215: aload #7
    //   217: iload #5
    //   219: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   222: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   225: pop
    //   226: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   229: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   232: aload #7
    //   234: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   237: pop
    //   238: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   241: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   244: aload #7
    //   246: aload_3
    //   247: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   250: pop
    //   251: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   254: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   257: aload #4
    //   259: astore_2
    //   260: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   263: aload_2
    //   264: astore_2
    //   265: checkcast androidx/compose/foundation/layout/RowScope
    //   268: astore_3
    //   269: aload_0
    //   270: invokevirtual getPrivate : ()Z
    //   273: ifeq -> 289
    //   276: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   279: pop
    //   280: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   283: invokestatic getLock : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   286: goto -> 299
    //   289: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   292: pop
    //   293: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   296: invokestatic getShield : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   299: aconst_null
    //   300: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   303: checkcast androidx/compose/ui/Modifier
    //   306: ldc 15.0
    //   308: invokestatic constructor-impl : (F)F
    //   311: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   314: aload_0
    //   315: invokevirtual getPrivate : ()Z
    //   318: ifeq -> 355
    //   321: aload_2
    //   322: ldc -180222736
    //   324: invokeinterface startReplaceGroup : (I)V
    //   329: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   332: pop
    //   333: aload_2
    //   334: bipush #6
    //   336: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   339: invokevirtual getSecondary-0d7_KjU : ()J
    //   342: lstore #23
    //   344: aload_2
    //   345: invokeinterface endReplaceGroup : ()V
    //   350: lload #23
    //   352: goto -> 386
    //   355: aload_2
    //   356: ldc -180126574
    //   358: invokeinterface startReplaceGroup : (I)V
    //   363: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   366: pop
    //   367: aload_2
    //   368: bipush #6
    //   370: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   373: invokevirtual getPrimary-0d7_KjU : ()J
    //   376: lstore #23
    //   378: aload_2
    //   379: invokeinterface endReplaceGroup : ()V
    //   384: lload #23
    //   386: aload_2
    //   387: sipush #432
    //   390: iconst_0
    //   391: invokestatic Icon-ww6aTOc : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V
    //   394: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   397: checkcast androidx/compose/ui/Modifier
    //   400: ldc 6.0
    //   402: invokestatic constructor-impl : (F)F
    //   405: invokestatic width-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   408: aload_2
    //   409: bipush #6
    //   411: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   414: aload_0
    //   415: invokevirtual getTitle : ()Ljava/lang/String;
    //   418: astore #5
    //   420: aload_3
    //   421: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   424: checkcast androidx/compose/ui/Modifier
    //   427: fconst_1
    //   428: iconst_0
    //   429: iconst_2
    //   430: aconst_null
    //   431: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   434: astore_3
    //   435: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   438: pop
    //   439: invokestatic access$getEllipsis$cp : ()I
    //   442: istore #6
    //   444: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   447: pop
    //   448: aload_2
    //   449: bipush #6
    //   451: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   454: invokevirtual getLabelLarge : ()Landroidx/compose/ui/text/TextStyle;
    //   457: astore #7
    //   459: aload #5
    //   461: aload_3
    //   462: lconst_0
    //   463: aconst_null
    //   464: lconst_0
    //   465: aconst_null
    //   466: aconst_null
    //   467: aconst_null
    //   468: lconst_0
    //   469: aconst_null
    //   470: aconst_null
    //   471: lconst_0
    //   472: iload #6
    //   474: iconst_0
    //   475: iconst_1
    //   476: iconst_0
    //   477: aconst_null
    //   478: aload #7
    //   480: aload_2
    //   481: iconst_0
    //   482: sipush #24960
    //   485: ldc 110588
    //   487: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   490: aload_2
    //   491: astore_3
    //   492: aload_2
    //   493: aload_1
    //   494: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   499: aload_2
    //   500: aload_0
    //   501: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   506: ior
    //   507: istore #6
    //   509: aload_3
    //   510: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   515: astore #5
    //   517: iload #6
    //   519: ifne -> 534
    //   522: aload #5
    //   524: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   527: pop
    //   528: invokestatic getEmpty : ()Ljava/lang/Object;
    //   531: if_acmpne -> 553
    //   534: aload_1
    //   535: aload_0
    //   536: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopBrowserController;Lcom/aibrowser/desktop/model/DesktopTab;)Lkotlin/jvm/functions/Function0;
    //   541: astore_0
    //   542: aload_3
    //   543: aload_0
    //   544: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   549: aload_0
    //   550: goto -> 555
    //   553: aload #5
    //   555: checkcast kotlin/jvm/functions/Function0
    //   558: dup
    //   559: astore #5
    //   561: aload_2
    //   562: iconst_0
    //   563: invokestatic TabCloseButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V
    //   566: aload #4
    //   568: invokeinterface endNode : ()V
    //   573: goto -> 582
    //   576: aload_2
    //   577: invokeinterface skipToGroupEnd : ()V
    //   582: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   585: areturn
  }
  
  private static final Unit TabStrip$lambda$0$1$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, false, null, null, false, 15);
    return Unit.INSTANCE;
  }
  
  private static final Unit TabStrip$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    TabStrip(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit TabCloseButton$lambda$0(Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    TabCloseButton(paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserToolbar$lambda$7$0$5$0(MutableState<String> paramMutableState, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    BrowserToolbar$lambda$2(paramMutableState, paramString);
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserToolbar$lambda$7$0$7$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.PAGE_TOOLS);
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserToolbar$lambda$7$0$8$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserToolbar$lambda$7(BrowserEdition paramBrowserEdition, DesktopEditionChromePolicy paramDesktopEditionChromePolicy, DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, MutableState<String> paramMutableState, FocusManager paramFocusManager, FocusRequester paramFocusRequester, boolean paramBoolean, DesktopBrowserState paramDesktopBrowserState, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramBoxWithConstraintsScope, "$this$BoxWithConstraints");
    int i = paramInt;
    if ((paramInt & 0x6) == 0)
      i |= paramComposer.changed(paramBoxWithConstraintsScope) ? 4 : 2; 
    if (paramComposer.shouldExecute(((i & 0x13) != 18), i & 0x1)) {
      boolean bool = (paramBrowserEdition != BrowserEdition.ORIGINAL && Dp.compareTo-0680j_4(paramBoxWithConstraintsScope.getMaxWidth-D9Ej5fM(), Dp.constructor-impl(900.0F)) < 0) ? true : false;
      Modifier modifier1 = PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default$166757a0(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl((i = paramDesktopEditionChromePolicy.getToolbarHeightDp()))), MaterialTheme.getColorScheme(paramComposer, 6).getSurface-0d7_KjU(), null, 2), Dp.constructor-impl(8.0F), Dp.constructor-impl(5.0F));
      Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
      Arrangement.HorizontalOrVertical horizontalOrVertical = Arrangement.spacedBy-0680j_4(Dp.constructor-impl(4.0F));
      modifier1 = modifier1;
      Arrangement.Horizontal horizontal = (Arrangement.Horizontal)horizontalOrVertical;
      vertical = vertical;
      paramComposer = paramComposer;
      MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy(horizontal, vertical, paramComposer, 54);
      modifier1 = modifier1;
      measurePolicy = measurePolicy;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(paramComposer = paramComposer, 0));
      CompositionLocalMap compositionLocalMap = paramComposer.getCurrentCompositionLocalMap();
      modifier1 = ComposedModifierKt.materializeModifier(paramComposer, modifier1);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((paramComposer = paramComposer).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      paramComposer.startReusableNode();
      if (paramComposer.getInserting()) {
        paramComposer.createNode(function0);
      } else {
        paramComposer.useNode();
      } 
      Composer composer5;
      Updater.set-impl(composer5 = composer5 = paramComposer, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer5, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer5, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer5, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer5, modifier1, ComposeUiNode.Companion.getSetModifier());
      Composer composer2 = paramComposer;
      composer2 = composer2;
      RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
      Composer composer3 = composer2;
      boolean bool3 = composer2.changedInstance(paramDesktopBrowserController);
      Object object2 = composer3.rememberedValue();
      bool3 = paramDesktopTab.getCanGoBack();
      object2 = ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE);
      String str2 = "Back";
      KFunction kFunction3 = (KFunction)new DesktopBrowserAppKt$BrowserToolbar$3$1$1$1(paramDesktopBrowserController);
      KFunction kFunction2 = kFunction3;
      composer3.updateRememberedValue(kFunction2);
      ToolbarIcon(str2, (ImageVector)object2, bool3, (Function0<Unit>)(kFunction3 = (bool3 || object2 == Composer.Companion.getEmpty()) ? kFunction2 : (KFunction)object2), composer2, 6);
      if (!bool) {
        composer2.startReplaceGroup(-502124296);
        composer3 = composer2;
        bool3 = composer2.changedInstance(paramDesktopBrowserController);
        object2 = composer3.rememberedValue();
        bool3 = paramDesktopTab.getCanGoForward();
        object2 = ArrowForwardKt.getArrowForward(Icons.AutoMirrored.Filled.INSTANCE);
        String str = "Forward";
        kFunction3 = (KFunction)new DesktopBrowserAppKt$BrowserToolbar$3$1$2$1(paramDesktopBrowserController);
        KFunction kFunction = kFunction3;
        composer3.updateRememberedValue(kFunction);
        ToolbarIcon(str, (ImageVector)object2, bool3, (Function0<Unit>)(kFunction3 = (bool3 || object2 == Composer.Companion.getEmpty()) ? kFunction : (KFunction)object2), composer2, 6);
        composer2.endReplaceGroup();
      } else {
        composer2.startReplaceGroup(-501900383);
        composer2.endReplaceGroup();
      } 
      composer3 = composer2;
      bool3 = composer2.changedInstance(paramDesktopBrowserController);
      object2 = composer3.rememberedValue();
      true;
      object2 = paramDesktopTab.getLoading() ? StopKt.getStop(Icons.getDefault()) : RefreshKt.getRefresh(Icons.getDefault());
      String str1 = paramDesktopTab.getLoading() ? "Stop" : "Reload";
      kFunction3 = (KFunction)new DesktopBrowserAppKt$BrowserToolbar$3$1$3$1(paramDesktopBrowserController);
      KFunction kFunction1 = kFunction3;
      composer3.updateRememberedValue(kFunction1);
      ToolbarIcon(str1, (ImageVector)object2, true, (Function0<Unit>)(kFunction3 = (bool3 || object2 == Composer.Companion.getEmpty()) ? kFunction1 : (KFunction)object2), composer2, 384);
      if (!bool) {
        composer2.startReplaceGroup(-16181854);
        composer3 = composer2;
        bool3 = composer2.changedInstance(paramDesktopBrowserController);
        object2 = composer3.rememberedValue();
        true;
        object2 = HomeKt.getHome(Icons.getDefault());
        String str = "Home";
        kFunction3 = (KFunction)new DesktopBrowserAppKt$BrowserToolbar$3$1$4$1(paramDesktopBrowserController);
        KFunction kFunction = kFunction3;
        composer3.updateRememberedValue(kFunction);
        ToolbarIcon(str, (ImageVector)object2, true, (Function0<Unit>)(kFunction3 = (bool3 || object2 == Composer.Companion.getEmpty()) ? kFunction : (KFunction)object2), composer2, 390);
        composer2.endReplaceGroup();
      } else {
        composer2.startReplaceGroup(-501575007);
        composer2.endReplaceGroup();
      } 
      String str3 = BrowserToolbar$lambda$1(paramMutableState);
      Composer composer1 = composer2;
      int m = composer2.changedInstance(paramDesktopBrowserController) | composer2.changed(paramMutableState) | composer2.changedInstance(paramFocusManager);
      Object object1 = composer1.rememberedValue();
      int k;
      Modifier modifier3 = SizeKt.height-3ABfNKs(RowScope.weight$default(rowScope, (Modifier)Modifier.Companion, 1.0F, false, 2, null), Dp.constructor-impl((k = paramDesktopEditionChromePolicy.getAddressHeightDp())));
      DesktopBrowserAppKt$BrowserToolbar$3$1$5$1 desktopBrowserAppKt$BrowserToolbar$3$1$5$1 = new DesktopBrowserAppKt$BrowserToolbar$3$1$5$1(paramDesktopBrowserController, paramFocusManager, paramMutableState);
      composer1.updateRememberedValue(desktopBrowserAppKt$BrowserToolbar$3$1$5$1);
      Function1 function11;
      Modifier modifier2 = KeyInputModifierKt.onPreviewKeyEvent(modifier3, function11 = (m != 0 || object1 == Composer.Companion.getEmpty()) ? desktopBrowserAppKt$BrowserToolbar$3$1$5$1 : (Function1)object1);
      boolean bool2 = paramDesktopTab.getPrivate();
      Composer composer4 = composer2;
      boolean bool1 = composer2.changed(paramMutableState);
      Object<Unit> object = (Object<Unit>)composer4.rememberedValue();
      object = (Object<Unit>)str3;
      Function1<? super String, Unit> function1 = paramMutableState::BrowserToolbar$lambda$7$0$5$0;
      composer4.updateRememberedValue(function1);
      CompactAddressField((String)object, function1 = (bool1 || object == Composer.Companion.getEmpty()) ? function1 : (Function1)object, bool2, paramFocusRequester, modifier2, composer2, 3072, 0);
      if (!bool) {
        composer2.startReplaceGroup(-500796752);
        Composer composer = composer2;
        bool2 = composer2.changedInstance(paramDesktopBrowserController);
        Object object3 = composer.rememberedValue();
        true;
        object3 = paramBoolean ? BookmarkKt.getBookmark(Icons.getDefault()) : BookmarkBorderKt.getBookmarkBorder(Icons.getDefault());
        object = (Object<Unit>)(paramBoolean ? "Remove bookmark" : "Bookmark page");
        KFunction kFunction = (KFunction)new DesktopBrowserAppKt$BrowserToolbar$3$1$7$1(paramDesktopBrowserController);
        object = (Object<Unit>)kFunction;
        composer.updateRememberedValue(object);
        ToolbarIcon((String)object, (ImageVector)object3, true, (Function0<Unit>)(kFunction = (bool2 || object3 == Composer.Companion.getEmpty()) ? (KFunction)object : (KFunction)object3), composer2, 384);
        composer2.endReplaceGroup();
      } else {
        composer2.startReplaceGroup(-500503647);
        composer2.endReplaceGroup();
      } 
      if (paramBrowserEdition == BrowserEdition.ORIGINAL) {
        composer2.startReplaceGroup(-500445646);
        Composer composer = composer2;
        bool2 = composer2.changedInstance(paramDesktopBrowserController);
        Object object3 = composer.rememberedValue();
        true;
        object3 = MoreVertKt.getMoreVert(Icons.getDefault());
        object = (Object<Unit>)"Page tools";
        Function0<Unit> function01 = paramDesktopBrowserController::BrowserToolbar$lambda$7$0$7$0;
        object = (Object<Unit>)function01;
        composer.updateRememberedValue(object);
        ToolbarIcon((String)object, (ImageVector)object3, true, function01 = (bool2 || object3 == Composer.Companion.getEmpty()) ? (Function0<Unit>)object : (Function0<Unit>)object3, composer2, 390);
        composer2.endReplaceGroup();
      } else {
        composer2.startReplaceGroup(-500266404);
        Composer composer = composer2;
        bool2 = composer2.changedInstance(paramDesktopBrowserController);
        Object object3 = composer.rememberedValue();
        true;
        object3 = SmartToyKt.getSmartToy(Icons.getDefault());
        object = (Object<Unit>)"Offline AI";
        Function0<Unit> function02 = paramDesktopBrowserController::BrowserToolbar$lambda$7$0$8$0;
        Function0<Unit> function01 = function02;
        composer.updateRememberedValue(function01);
        ToolbarIcon((String)object, (ImageVector)object3, true, function02 = (bool2 || object3 == Composer.Companion.getEmpty()) ? function01 : (Function0<Unit>)object3, composer2, 390);
        DesktopEditionMenuKt.DesktopEditionMenu(paramDesktopBrowserState, paramDesktopBrowserController, composer2, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
        composer2.endReplaceGroup();
      } 
      paramComposer.endNode();
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit BrowserToolbar$lambda$8(DesktopTab paramDesktopTab, DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    BrowserToolbar(paramDesktopTab, paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit CompactAddressField$lambda$0$0$0(String paramString, Function2 paramFunction2, Composer paramComposer, int paramInt) {
    Composer composer;
    Intrinsics.checkNotNullParameter(paramFunction2, "innerTextField");
    int i = paramInt;
    if ((paramInt & 0x6) == 0)
      i |= paramComposer.changedInstance(paramFunction2) ? 4 : 2; 
    if (paramComposer.shouldExecute(((i & 0x13) != 18), i & 0x1)) {
      Alignment alignment = Alignment.Companion.getCenterStart();
      Composer composer1 = paramComposer;
      Modifier modifier = (Modifier)Modifier.Companion;
      MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment, false);
      modifier = modifier;
      measurePolicy = measurePolicy;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer1, 0));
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
      Composer composer2;
      Updater.set-impl(composer2 = composer2 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer2, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer2, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer2, modifier, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      (BoxScope)BoxScopeInstance.INSTANCE;
      if ((paramString.length() == 0)) {
        composer.startReplaceGroup(1956162735);
        TextStyle textStyle = TextStyle.copy-p1EtxEg$default$7db5f84e(MaterialTheme.getTypography(composer, 6).getBodyMedium(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(18), null, null, null, 0, 0, null, 16646143);
        long l = MaterialTheme.getColorScheme(composer, 6).getOnSurfaceVariant-0d7_KjU();
        TextKt.Text-Nvy7gAk("Search or enter address", null, l, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer, 6, 0, 131066);
        composer.endReplaceGroup();
      } else {
        composer.startReplaceGroup(1956456646);
        composer.endReplaceGroup();
      } 
      paramFunction2.invoke(composer, Integer.valueOf(0xE & i));
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit CompactAddressField$lambda$0(boolean paramBoolean, FocusRequester paramFocusRequester, String paramString, Function1 paramFunction1, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier2 = PaddingKt.padding-VpY3zN4$default$4d748e34(SizeKt.fillMaxSize$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), Dp.constructor-impl(10.0F), 0.0F, 2);
      Alignment.Vertical vertical = Alignment.Companion.getCenterVertically();
      Composer composer2 = paramComposer;
      Arrangement.Horizontal horizontal;
      MeasurePolicy measurePolicy = RowKt.rowMeasurePolicy(horizontal = Arrangement.getStart(), vertical, composer2, 48);
      modifier2 = modifier2;
      measurePolicy = measurePolicy;
      Composer composer1;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer2, 0));
      CompositionLocalMap compositionLocalMap = composer1.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer1, modifier2);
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
      Updater.set-impl(composer3, modifier2, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
      IconKt.Icon-ww6aTOc(paramBoolean ? LockKt.getLock(Icons.getDefault()) : SearchKt.getSearch(Icons.getDefault()), paramBoolean ? "Private tab" : "Address or search", SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F)), MaterialTheme.getColorScheme(composer, 6).getOnSurfaceVariant-0d7_KjU(), composer, 384, 0);
      SpacerKt.Spacer(SizeKt.width-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(8.0F)), composer, 6);
      Modifier modifier1 = FocusRequesterModifierKt.focusRequester(RowScope.weight$default(rowScope, (Modifier)Modifier.Companion, 1.0F, false, 2, null), paramFocusRequester);
      TextStyle textStyle = TextStyle.copy-p1EtxEg$default$7db5f84e(MaterialTheme.getTypography(composer, 6).getBodyMedium(), MaterialTheme.getColorScheme(composer, 6).getOnSurface-0d7_KjU(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(18), null, null, null, 0, 0, null, 16646142);
      SolidColor solidColor = new SolidColor(MaterialTheme.getColorScheme(composer, 6).getPrimary-0d7_KjU(), (byte)0);
      BasicTextFieldKt.BasicTextField(paramString, paramFunction1, modifier1, false, false, textStyle, null, null, true, 0, 0, null, null, null, (Brush)solidColor, (Function3)ComposableLambdaKt.rememberComposableLambda$2465fffb(-1675534142, true, (Function)paramString::CompactAddressField$lambda$0$0$0, composer, 54), composer, 100663296, 196608, 16088);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit CompactAddressField$lambda$1(String paramString, Function1<? super String, Unit> paramFunction1, boolean paramBoolean, FocusRequester paramFocusRequester, Modifier paramModifier, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    CompactAddressField(paramString, paramFunction1, paramBoolean, paramFocusRequester, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolbarIcon$lambda$0$0(String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(8.0F)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 48, 0, 262140);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolbarIcon$lambda$0(String paramString, TooltipScope paramTooltipScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramTooltipScope, "$this$TooltipBox");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      SurfaceKt.Surface-T9BRK9s(null, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0F)), 0L, 0L, 0.0F, 0.0F, null, (Function2)ComposableLambdaKt.rememberComposableLambda$2465fffb(677182767, true, (Function)paramString::ToolbarIcon$lambda$0$0, paramComposer, 54), paramComposer, 12582912, 125);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolbarIcon$lambda$1$0(ImageVector paramImageVector, String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(paramImageVector, paramString, SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(20.0F)), 0L, paramComposer, 384, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ToolbarIcon$lambda$1(Function0 paramFunction0, boolean paramBoolean, ImageVector paramImageVector, String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: iload #5
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #5
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 128
    //   27: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   30: checkcast androidx/compose/ui/Modifier
    //   33: invokestatic getLocalDesktopEdition : ()Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   36: checkcast androidx/compose/runtime/CompositionLocal
    //   39: astore #5
    //   41: aload #4
    //   43: dup
    //   44: astore #6
    //   46: aload #5
    //   48: invokeinterface consume : (Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;
    //   53: dup
    //   54: astore #5
    //   56: checkcast com/aibrowser/core/branding/BrowserEdition
    //   59: iconst_0
    //   60: iconst_2
    //   61: istore #5
    //   63: istore #5
    //   65: dup
    //   66: astore #5
    //   68: sipush #1280
    //   71: invokestatic desktopEditionChrome : (Lcom/aibrowser/core/branding/BrowserEdition;I)Lcom/aibrowser/desktop/DesktopEditionChromePolicy;
    //   74: invokevirtual getToolbarButtonSizeDp : ()I
    //   77: dup
    //   78: istore #5
    //   80: i2f
    //   81: invokestatic constructor-impl : (F)F
    //   84: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   87: astore #5
    //   89: aload_0
    //   90: aload #5
    //   92: iload_1
    //   93: aconst_null
    //   94: aconst_null
    //   95: aconst_null
    //   96: ldc -1841395344
    //   98: iconst_1
    //   99: aload_2
    //   100: aload_3
    //   101: <illegal opcode> invoke : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   106: aload #4
    //   108: bipush #54
    //   110: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   113: checkcast kotlin/jvm/functions/Function2
    //   116: aload #4
    //   118: ldc 1572864
    //   120: bipush #56
    //   122: invokestatic IconButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/IconButtonColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   125: goto -> 135
    //   128: aload #4
    //   130: invokeinterface skipToGroupEnd : ()V
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
  }
  
  private static final Unit ToolbarIcon$lambda$2(String paramString, ImageVector paramImageVector, boolean paramBoolean, Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    ToolbarIcon(paramString, paramImageVector, paramBoolean, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$0$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.BOOKMARKS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$1$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.HISTORY);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$2$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.DOWNLOADS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$3$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.OFFLINE_PAGES);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$4$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.WEB_APPS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$5$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.PASSWORDS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$6$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.TABS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$7$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.PAGE_TOOLS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$8$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.togglePanel(DesktopPanel.SETTINGS);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$9$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.openAi$default$4250a869(paramDesktopBrowserController, false, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$10$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, true, null, null, false, 14);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$0$11$0(DesktopBrowserController paramDesktopBrowserController) {
    DesktopBrowserController.newTab$default$40de7b67(paramDesktopBrowserController, false, null, null, false, 15);
    return Unit.INSTANCE;
  }
  
  private static final Unit NavigationRail$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    NavigationRail(paramDesktopBrowserState, paramDesktopBrowserController, paramInt1, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit RailButton$lambda$0(ImageVector paramImageVector, String paramString, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Alignment alignment = Alignment.Companion.getCenter();
      Composer composer1 = paramComposer;
      Modifier modifier = (Modifier)Modifier.Companion;
      MeasurePolicy measurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment, false);
      modifier = modifier;
      measurePolicy = measurePolicy;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer1, 0));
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
      Composer composer2;
      Updater.set-impl(composer2 = composer2 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer2, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer2, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer2, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer2, modifier, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      (BoxScope)BoxScopeInstance.INSTANCE;
      IconKt.Icon-ww6aTOc(paramImageVector, paramString, SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(20.0F)), 0L, composer, 384, 8);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit RailButton$lambda$1(ImageVector paramImageVector, String paramString, boolean paramBoolean, Function0<Unit> paramFunction0, int paramInt1, Composer paramComposer, int paramInt2) {
    RailButton(paramImageVector, paramString, paramBoolean, paramFunction0, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanel$lambda$3$0(BrowserEdition paramBrowserEdition, int paramInt1, boolean paramBoolean, MutableState<Integer> paramMutableState, int paramInt2) {
    int i = DesktopEditionChromeKt.desktopEditionPanelWidth(paramBrowserEdition, paramInt1, paramBoolean, LibraryPanel$lambda$1(paramMutableState));
    Integer integer = Integer.valueOf(DesktopEditionChromeKt.desktopEditionPanelWidth(paramBrowserEdition, paramInt1, paramBoolean, Integer.valueOf(i + paramInt2)));
    MutableState<Integer> mutableState = paramMutableState;
    MutableState<Integer> mutableState = mutableState;
    integer = integer;
    mutableState.setValue(integer);
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanel$lambda$4$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier = SizeKt.fillMaxSize$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1);
      Composer composer2 = paramComposer;
      Arrangement.Vertical vertical = Arrangement.getTop();
      Alignment.Horizontal horizontal = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal, composer2, 0);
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
      LibraryPanelHeader(paramDesktopBrowserState, paramDesktopBrowserController, composer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
      DividerKt.HorizontalDivider-9IZ8Weo(null, 0.0F, 0L, composer, 0, 7);
      LibraryPanelContent(paramDesktopBrowserState, paramDesktopBrowserController, composer, DesktopBrowserState.$stable | DesktopBrowserController.$stable << 3);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanel$lambda$5(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, boolean paramBoolean, int paramInt2, int paramInt3, Composer paramComposer, int paramInt4) {
    LibraryPanel(paramDesktopBrowserState, paramDesktopBrowserController, paramInt1, paramBoolean, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt2 | 0x1), paramInt3);
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanelHeader$lambda$0$1$0(DesktopBrowserController paramDesktopBrowserController, DesktopBrowserState paramDesktopBrowserState) {
    paramDesktopBrowserController.togglePanel(paramDesktopBrowserState.getPanel());
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanelHeader$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    LibraryPanelHeader(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryPanelContent$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    LibraryPanelContent(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Object BookmarkList$lambda$0$0$0(DesktopBookmark paramDesktopBookmark) {
    Intrinsics.checkNotNullParameter(paramDesktopBookmark, "it");
    return paramDesktopBookmark.getId();
  }
  
  private static final Unit BookmarkList$lambda$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getBookmarks();
    Function1 function1 = DesktopBrowserAppKt::BookmarkList$lambda$0$0$0;
    DesktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$1 desktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$1 = DesktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$2(function1, list) : null, new DesktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$3(desktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopBrowserAppKt$BookmarkList$lambda$0$0$$inlined$items$default$4(list, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit BookmarkList$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    BookmarkList(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Object HistoryList$lambda$0$0$0(DesktopHistoryEntry paramDesktopHistoryEntry) {
    Intrinsics.checkNotNullParameter(paramDesktopHistoryEntry, "it");
    return paramDesktopHistoryEntry.getId();
  }
  
  private static final Unit HistoryList$lambda$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getHistory();
    Function1 function1 = DesktopBrowserAppKt::HistoryList$lambda$0$0$0;
    DesktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$1 desktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$1 = DesktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$2(function1, list) : null, new DesktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$3(desktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopBrowserAppKt$HistoryList$lambda$0$0$$inlined$items$default$4(list, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit HistoryList$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    HistoryList(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Object DownloadList$lambda$0$0$0(DesktopDownload paramDesktopDownload) {
    Intrinsics.checkNotNullParameter(paramDesktopDownload, "it");
    return paramDesktopDownload.getId();
  }
  
  private static final Unit DownloadList$lambda$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, LazyListScope paramLazyListScope) {
    Intrinsics.checkNotNullParameter(paramLazyListScope, "$this$LazyColumn");
    paramLazyListScope = paramLazyListScope;
    List list = paramDesktopBrowserState.getDownloads();
    Function1 function1 = DesktopBrowserAppKt::DownloadList$lambda$0$0$0;
    DesktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$1 desktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$1 = DesktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$1.INSTANCE;
    paramLazyListScope.items(list.size(), (function1 != null) ? new DesktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$2(function1, list) : null, new DesktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$3(desktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$1, list), (Function4)ComposableLambdaKt.composableLambdaInstance$5f26acf7(802480018, true, (Function)new DesktopBrowserAppKt$DownloadList$lambda$0$0$$inlined$items$default$4(list, paramDesktopBrowserController)));
    return Unit.INSTANCE;
  }
  
  private static final Unit DownloadList$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    DownloadList(paramDesktopBrowserState, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit EmptyLibrary$lambda$1(String paramString, int paramInt1, Composer paramComposer, int paramInt2) {
    EmptyLibrary(paramString, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit LibraryRow$lambda$1(String paramString1, String paramString2, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    LibraryRow(paramString1, paramString2, paramFunction01, paramFunction02, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final void ChromiumSurface$lambda$1$0$0(DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost, Component paramComponent, Function0<Unit> paramFunction0) {
    paramDesktopBrowserSurfaceHost.notifyWhenAttached(paramComponent, paramFunction0);
  }
  
  private static final Unit ChromiumSurface$lambda$1$0(Component paramComponent, DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost, Function0 paramFunction0) {
    // Byte code:
    //   0: aload_0
    //   1: ifnull -> 15
    //   4: aload_1
    //   5: aload_0
    //   6: aload_2
    //   7: <illegal opcode> run : (Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;Ljava/awt/Component;Lkotlin/jvm/functions/Function0;)Ljava/lang/Runnable;
    //   12: invokestatic invokeLater : (Ljava/lang/Runnable;)V
    //   15: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   18: areturn
  }
  
  private static final Unit ChromiumSurface$lambda$2$0(Function0 paramFunction0, LayoutCoordinates paramLayoutCoordinates) {
    Intrinsics.checkNotNullParameter(paramLayoutCoordinates, "it");
    paramFunction0.invoke();
    return Unit.INSTANCE;
  }
  
  private static final JPanel ChromiumSurface$lambda$3$0(DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost) {
    return paramDesktopBrowserSurfaceHost.getPanel();
  }
  
  private static final Unit ChromiumSurface$lambda$4$0(DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost, List<? extends Component> paramList, Component paramComponent, Function0 paramFunction0, JPanel paramJPanel) {
    Intrinsics.checkNotNullParameter(paramJPanel, "it");
    paramDesktopBrowserSurfaceHost.retain(paramList);
    if (paramDesktopBrowserSurfaceHost.attach(paramComponent))
      paramFunction0.invoke(); 
    return Unit.INSTANCE;
  }
  
  private static final DisposableEffectResult ChromiumSurface$lambda$6$0(Function0 paramFunction0, DesktopBrowserSurfaceHost paramDesktopBrowserSurfaceHost, DisposableEffectScope paramDisposableEffectScope) {
    Intrinsics.checkNotNullParameter(paramDisposableEffectScope, "$this$DisposableEffect");
    return new DesktopBrowserAppKt$ChromiumSurface$lambda$6$0$$inlined$onDispose$1(paramFunction0, paramDesktopBrowserSurfaceHost);
  }
  
  private static final Unit ChromiumSurface$lambda$7(Component paramComponent, List<? extends Component> paramList, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02, int paramInt1, Composer paramComposer, int paramInt2) {
    ChromiumSurface(paramComponent, paramList, paramFunction01, paramFunction02, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit RendererError$lambda$0$0$0$0(DesktopBrowserController paramDesktopBrowserController, DesktopTab paramDesktopTab) {
    paramDesktopBrowserController.retryRenderer(paramDesktopTab.getId());
    return Unit.INSTANCE;
  }
  
  private static final Unit RendererError$lambda$1(DesktopTab paramDesktopTab, DesktopBrowserController paramDesktopBrowserController, int paramInt1, Composer paramComposer, int paramInt2) {
    RendererError(paramDesktopTab, paramDesktopBrowserController, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  static {
    long l1 = ColorKt.Color(4290305279L);
    long l2 = Color.access$getBlack$cp();
    long l3 = Color.access$getWhite$cp();
    long l4 = Color.access$getBlack$cp();
    long l5 = ColorKt.Color(4278782217L);
    long l6 = ColorKt.Color(4279769112L);
    long l7 = Color.access$getWhite$cp();
    long l8 = ColorKt.Color(4294111986L);
    long l9 = Color.access$getWhite$cp();
    BrowserDarkHighContrast = ColorSchemeKt.darkColorScheme-_VG5OTI$default(l1, l2, 0L, 0L, 0L, l3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l4, 0L, l5, l7, l6, l8, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l9, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67608612, 65535, null);
    l1 = ColorKt.Color(4278205557L);
    l2 = Color.access$getWhite$cp();
    l3 = ColorKt.Color(4279250769L);
    l4 = Color.access$getWhite$cp();
    l5 = Color.access$getWhite$cp();
    l6 = ColorKt.Color(4293454056L);
    l7 = Color.access$getBlack$cp();
    l8 = ColorKt.Color(4279242768L);
    l9 = Color.access$getBlack$cp();
    BrowserLightHighContrast = ColorSchemeKt.lightColorScheme-_VG5OTI$default(l1, l2, 0L, 0L, 0L, l3, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l4, 0L, l5, l7, l6, l8, 0L, 0L, 0L, 0L, 0L, 0L, 0L, l9, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67608612, 65535, null);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$BookmarkList$1$1$2$1$1 implements Function0<Unit> {
    DesktopBrowserAppKt$BookmarkList$1$1$2$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopBookmark param1DesktopBookmark) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$BookmarkList$1$1$2$2$1 implements Function0<Unit> {
    DesktopBrowserAppKt$BookmarkList$1$1$2$2$1(DesktopBrowserController param1DesktopBrowserController, DesktopBookmark param1DesktopBookmark) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$BrowserToolbar$3$1$5$1 implements Function1<KeyEvent, Boolean> {
    DesktopBrowserAppKt$BrowserToolbar$3$1$5$1(DesktopBrowserController param1DesktopBrowserController, FocusManager param1FocusManager, MutableState<String> param1MutableState) {}
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserAppKt$BrowserToolbar$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserAppKt$BrowserToolbar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserAppKt$BrowserToolbar$1$1(DesktopBrowserState param1DesktopBrowserState, DesktopTab param1DesktopTab, MutableState<String> param1MutableState, Continuation<? super DesktopBrowserAppKt$BrowserToolbar$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      Object object = param1Object = this.$tab.getUrl();
      MutableState<String> mutableState = this.$address$delegate;
      boolean bool = Intrinsics.areEqual(object, "aibrowser://home");
      if ((!bool ? (MutableState)param1Object : null) == null)
        !bool ? (MutableState)param1Object : null; 
      DesktopBrowserAppKt.BrowserToolbar$lambda$2(!bool ? (MutableState)param1Object : null, (this.$state.getPanel() == DesktopPanel.SEARCH) ? this.$state.getPrivateSearchQuery() : "");
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserAppKt$BrowserToolbar$1$1(this.$state, this.$tab, this.$address$delegate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {524}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserAppKt$BrowserToolbar$2$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserAppKt$BrowserToolbar$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserAppKt$BrowserToolbar$2$1(DesktopBrowserController param1DesktopBrowserController, FocusRequester param1FocusRequester, Continuation<? super DesktopBrowserAppKt$BrowserToolbar$2$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          if (this.$controller.getAddressFocusRequests().collect(new FlowCollector(this.$addressFocusRequester) {
              
              },  (Continuation)this) == object)
            return object; 
          throw new KotlinNothingValueException();
        case 1:
          ResultKt.throwOnFailure(param1Object);
          throw new KotlinNothingValueException();
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserAppKt$BrowserToolbar$2$1(this.$controller, this.$addressFocusRequester, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserAppKt$ChromiumSurface$4$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserAppKt$ChromiumSurface$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserAppKt$ChromiumSurface$4$1(Component param1Component, Function0<Unit> param1Function0, Continuation<? super DesktopBrowserAppKt$ChromiumSurface$4$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (this.$component == null)
        this.$onDetached.invoke(); 
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserAppKt$ChromiumSurface$4$1(this.$component, this.$onDetached, (Continuation)param1Continuation);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$DownloadList$1$1$2$1$2$1$1 implements Function0<Unit> {
    DesktopBrowserAppKt$DownloadList$1$1$2$1$2$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopDownload param1DesktopDownload) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$DownloadList$1$1$2$1$2$2$1 implements Function0<Unit> {
    DesktopBrowserAppKt$DownloadList$1$1$2$1$2$2$1(DesktopBrowserController param1DesktopBrowserController, DesktopDownload param1DesktopDownload) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$DownloadList$1$1$2$1$2$3$1 implements Function0<Unit> {
    DesktopBrowserAppKt$DownloadList$1$1$2$1$2$3$1(DesktopBrowserController param1DesktopBrowserController, DesktopDownload param1DesktopDownload) {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
  static final class DesktopBrowserAppKt$HistoryList$1$1$2$1$1 implements Function0<Unit> {
    DesktopBrowserAppKt$HistoryList$1$1$2$1$1(DesktopBrowserController param1DesktopBrowserController, DesktopHistoryEntry param1DesktopHistoryEntry) {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserAppKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */