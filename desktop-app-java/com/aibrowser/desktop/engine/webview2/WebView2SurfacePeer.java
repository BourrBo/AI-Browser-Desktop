package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import java.awt.Canvas;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.HierarchyBoundsAdapter;
import java.awt.event.HierarchyEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000j\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\020\t\n\000\n\002\020\006\n\000\n\002\020\013\n\002\b\004\n\002\b\003\n\002\b\003\n\002\030\002\n\002\b\013\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\002\b\022\n\002\030\002\n\000*\002\024\027\b\001\030\0002\0060\001j\002`\002:\001?Bu\022\006\020\003\032\0020\004\022\022\020\005\032\016\022\004\022\0020\007\022\004\022\0020\b0\006\022\020\b\002\020\t\032\n\022\004\022\0020\013\030\0010\n\022\020\b\002\020\f\032\n\022\004\022\0020\r\030\0010\n\022\020\b\002\020\016\032\n\022\004\022\0020\017\030\0010\n\022\032\b\002\020\020\032\024\022\n\022\b\022\004\022\0020\b0\n\022\004\022\0020\b0\006¢\006\004\b\021\020\022J\016\020*\032\0020\b2\006\020+\032\0020\017J\006\020,\032\0020\017J\026\020-\032\020\022\004\022\0020\013\022\004\022\0020&\030\0010.H\002J\r\020/\032\0020\bH\000¢\006\002\b0J\006\0201\032\0020\bJ\006\0202\032\0020\bJ\020\0203\032\0020\b2\006\0204\032\0020\017H\002J\016\0205\032\0020\b2\006\0206\032\0020\017J\006\0207\032\0020\bJ\b\0208\032\0020\bH\002J\b\0209\032\0020\bH\026J\b\020:\032\0020\bH\002J\b\020;\032\0020\bH\002J\b\020<\032\0020\bH\002J\b\020=\032\0020&H\002J\b\020>\032\0020\013H\002R\016\020\003\032\0020\004X\004¢\006\002\n\000R\032\020\005\032\016\022\004\022\0020\007\022\004\022\0020\b0\006X\004¢\006\002\n\000R\026\020\t\032\n\022\004\022\0020\013\030\0010\nX\004¢\006\002\n\000R\026\020\f\032\n\022\004\022\0020\r\030\0010\nX\004¢\006\002\n\000R\026\020\016\032\n\022\004\022\0020\017\030\0010\nX\004¢\006\002\n\000R \020\020\032\024\022\n\022\b\022\004\022\0020\b0\n\022\004\022\0020\b0\006X\004¢\006\002\n\000R\020\020\023\032\0020\024X\004¢\006\004\n\002\020\025R\020\020\026\032\0020\027X\004¢\006\004\n\002\020\030R\021\020\031\032\0020\032¢\006\b\n\000\032\004\b\033\020\034R\016\020\035\032\0020\017X\016¢\006\002\n\000R\016\020\036\032\0020\017X\016¢\006\002\n\000R\016\020\037\032\0020\017X\016¢\006\002\n\000R\016\020 \032\0020\017X\016¢\006\002\n\000R\016\020!\032\0020\017X\016¢\006\002\n\000R\016\020\"\032\0020\017X\016¢\006\002\n\000R\016\020#\032\0020\017X\016¢\006\002\n\000R\016\020$\032\0020\017X\016¢\006\002\n\000R\020\020%\032\004\030\0010&X\016¢\006\002\n\000R\020\020'\032\004\030\0010(X\016¢\006\002\n\000R\016\020)\032\0020\017X\016¢\006\002\n\000Ê\001\f\bA\022\b\bB\022\004\b\003\020\000¨\006@"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "sessionId", "", "command", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "", "hwndProvider", "Lkotlin/Function0;", "", "scaleProvider", "", "displayableProvider", "", "schedule", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "rootWindowListener", "com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$rootWindowListener$1", "Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$rootWindowListener$1;", "ancestorBoundsListener", "com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1", "Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1;", "canvas", "Ljava/awt/Canvas;", "getCanvas", "()Ljava/awt/Canvas;", "attached", "attachmentRefreshRequired", "visible", "closed", "boundsScheduled", "forceBoundsRefresh", "focusPending", "surfaceReplayScheduled", "lastBounds", "Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$PhysicalBounds;", "rootWindow", "Ljava/awt/Window;", "privacyShielded", "setPrivacyShielded", "shielded", "onAttached", "attachmentSnapshot", "Lkotlin/Pair;", "onDisplayabilityChanged", "onDisplayabilityChanged$AI_Browser_desktop_app", "onBoundsChanged", "onAncestorBoundsChanged", "scheduleBounds", "forceRefresh", "setVisible", "value", "requestFocus", "focusAttachedSurface", "close", "replayDisplayableSurface", "flushBounds", "bindRootWindow", "physicalBounds", "defaultHwnd", "PhysicalBounds", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2SurfacePeer implements AutoCloseable {
  private final String sessionId;
  
  private final Function1<SurfaceCommand, Unit> command;
  
  private final Function0<Long> hwndProvider;
  
  private final Function0<Double> scaleProvider;
  
  private final Function0<Boolean> displayableProvider;
  
  private final Function1<Function0<Unit>, Unit> schedule;
  
  private final WebView2SurfacePeer$rootWindowListener$1 rootWindowListener;
  
  private final WebView2SurfacePeer$ancestorBoundsListener$1 ancestorBoundsListener;
  
  private final Canvas canvas;
  
  private boolean attached;
  
  private boolean attachmentRefreshRequired;
  
  private boolean visible;
  
  private volatile boolean closed;
  
  private boolean boundsScheduled;
  
  private boolean forceBoundsRefresh;
  
  private boolean focusPending;
  
  private boolean surfaceReplayScheduled;
  
  private PhysicalBounds lastBounds;
  
  private Window rootWindow;
  
  private boolean privacyShielded;
  
  private WebView2SurfacePeer(String paramString, Function1<? super SurfaceCommand, Unit> paramFunction1, Function0<Long> paramFunction0, Function0<Double> paramFunction01, Function0<Boolean> paramFunction02, Function1<? super Function0<Unit>, Unit> paramFunction11) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'sessionId'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'command'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload #6
    //   14: ldc 'schedule'
    //   16: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   19: aload_0
    //   20: invokespecial <init> : ()V
    //   23: aload_0
    //   24: aload_1
    //   25: putfield sessionId : Ljava/lang/String;
    //   28: aload_0
    //   29: aload_2
    //   30: putfield command : Lkotlin/jvm/functions/Function1;
    //   33: aload_0
    //   34: aload_3
    //   35: putfield hwndProvider : Lkotlin/jvm/functions/Function0;
    //   38: aload_0
    //   39: aload #4
    //   41: putfield scaleProvider : Lkotlin/jvm/functions/Function0;
    //   44: aload_0
    //   45: aload #5
    //   47: putfield displayableProvider : Lkotlin/jvm/functions/Function0;
    //   50: aload_0
    //   51: aload #6
    //   53: putfield schedule : Lkotlin/jvm/functions/Function1;
    //   56: aload_0
    //   57: new com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$rootWindowListener$1
    //   60: dup
    //   61: aload_0
    //   62: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;)V
    //   65: putfield rootWindowListener : Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$rootWindowListener$1;
    //   68: aload_0
    //   69: new com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1
    //   72: dup
    //   73: aload_0
    //   74: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;)V
    //   77: putfield ancestorBoundsListener : Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1;
    //   80: aload_0
    //   81: new java/awt/Canvas
    //   84: dup
    //   85: invokespecial <init> : ()V
    //   88: dup
    //   89: astore_1
    //   90: astore_2
    //   91: astore_3
    //   92: aload_2
    //   93: aload_0
    //   94: getfield ancestorBoundsListener : Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1;
    //   97: checkcast java/awt/event/HierarchyBoundsListener
    //   100: invokevirtual addHierarchyBoundsListener : (Ljava/awt/event/HierarchyBoundsListener;)V
    //   103: aload_2
    //   104: new com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$canvas$1$1
    //   107: dup
    //   108: aload_0
    //   109: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;)V
    //   112: checkcast java/awt/event/ComponentListener
    //   115: invokevirtual addComponentListener : (Ljava/awt/event/ComponentListener;)V
    //   118: aload_2
    //   119: dup
    //   120: aload_0
    //   121: <illegal opcode> hierarchyChanged : (Ljava/awt/Canvas;Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer;)Ljava/awt/event/HierarchyListener;
    //   126: invokevirtual addHierarchyListener : (Ljava/awt/event/HierarchyListener;)V
    //   129: aload_3
    //   130: aload_1
    //   131: putfield canvas : Ljava/awt/Canvas;
    //   134: aload_0
    //   135: iconst_1
    //   136: putfield attachmentRefreshRequired : Z
    //   139: aload_0
    //   140: iconst_1
    //   141: putfield visible : Z
    //   144: return
  }
  
  public final Canvas getCanvas() {
    return this.canvas;
  }
  
  public final synchronized void setPrivacyShielded(boolean paramBoolean) {
    this.privacyShielded = paramBoolean;
    if (paramBoolean) {
      this.attachmentRefreshRequired = true;
      this.focusPending = false;
      setVisible(false);
    } 
  }
  
  private boolean onAttached() {
    synchronized (this) {
      boolean bool = (!this.closed && !this.privacyShielded) ? true : false;
    } 
    boolean bool1;
    if ((null = (Pair<Long, PhysicalBounds>)((bool1 = bool) ? attachmentSnapshot() : null)) == null)
      return false; 
    boolean bool2 = false;
    synchronized (this) {
      if (this.closed || this.privacyShielded)
        return false; 
      long l = ((Number)(null = null).component1()).longValue();
      PhysicalBounds physicalBounds = (PhysicalBounds)null.component2();
      this.command.invoke(new SurfaceCommand.Attach(this.sessionId, l, physicalBounds.getX(), physicalBounds.getY(), physicalBounds.getWidth(), physicalBounds.getHeight()));
      this.lastBounds = physicalBounds;
      this.attached = true;
      this.attachmentRefreshRequired = false;
      if (!this.visible)
        this.command.invoke(new SurfaceCommand.Visible(this.sessionId, false)); 
      if (this.focusPending) {
        String str;
        WebView2SurfacePeer webView2SurfacePeer;
        if (!(((webView2SurfacePeer = this).attached && !webView2SurfacePeer.closed) ? 1 : 0)) {
          str = "Renderer surface must be attached before focus.";
          throw new IllegalStateException(str.toString());
        } 
        if (!((WebView2SurfacePeer)str).visible)
          str.setVisible(true); 
        ((WebView2SurfacePeer)str).command.invoke(new SurfaceCommand.Focus(((WebView2SurfacePeer)str).sessionId));
        ((WebView2SurfacePeer)str).focusPending = false;
        bool2 = true;
      } 
    } 
    if (bool2)
      this.schedule.invoke(this::onAttached$lambda$2); 
    return true;
  }
  
  private final Pair<Long, PhysicalBounds> attachmentSnapshot() {
    Intrinsics.checkNotNullExpressionValue(this.canvas.getTreeLock(), "getTreeLock(...)");
    synchronized (this.canvas.getTreeLock()) {
      if (!((this.displayableProvider != null) ? ((Boolean)this.displayableProvider.invoke()).booleanValue() : this.canvas.isDisplayable()))
        return null; 
      long l;
      WebView2SurfacePeer webView2SurfacePeer;
      if (!(((l = (this.hwndProvider != null) ? ((Number)this.hwndProvider.invoke()).longValue() : Pointer.nativeValue(Native.getComponentPointer((webView2SurfacePeer = this).canvas))) != 0L) ? 1 : 0)) {
        String str = "Renderer canvas did not expose a native window handle.";
        throw new IllegalStateException(str.toString());
      } 
      PhysicalBounds physicalBounds;
      if ((physicalBounds = physicalBounds()).getWidth() <= 0 || physicalBounds.getHeight() <= 0)
        return null; 
      if (!(webView2SurfacePeer = this).closed) {
        Container container;
        for (container = webView2SurfacePeer.canvas.getParent(); container != null && !(container instanceof Window); container = container.getParent());
        if ((container = container) != webView2SurfacePeer.rootWindow) {
          if (webView2SurfacePeer.rootWindow != null) {
            webView2SurfacePeer.rootWindow.removeComponentListener(webView2SurfacePeer.rootWindowListener);
          } else {
          
          } 
          webView2SurfacePeer.rootWindow = (Window)container;
          if ((Window)container != null) {
            ((Window)container).addComponentListener(webView2SurfacePeer.rootWindowListener);
          } else {
            (Window)container;
          } 
        } 
      } 
      return TuplesKt.to(Long.valueOf(l), physicalBounds);
    } 
  }
  
  public final void onBoundsChanged() {
    scheduleBounds(false);
  }
  
  public final void onAncestorBoundsChanged() {
    scheduleBounds(true);
  }
  
  private final void scheduleBounds(boolean paramBoolean) {
    synchronized (this) {
      if (!this.attached || this.closed)
        return; 
      this.forceBoundsRefresh = (this.forceBoundsRefresh || paramBoolean);
      if (this.boundsScheduled)
        return; 
      this.boundsScheduled = true;
    } 
    this.schedule.invoke(new WebView2SurfacePeer$scheduleBounds$2(this));
  }
  
  public final void setVisible(boolean paramBoolean) {
    synchronized (this) {
      if (this.closed || this.visible == paramBoolean)
        return; 
      if (paramBoolean && this.privacyShielded)
        return; 
      this.visible = paramBoolean;
      if (!paramBoolean)
        this.attachmentRefreshRequired = true; 
      if (this.attached)
        this.command.invoke(new SurfaceCommand.Visible(this.sessionId, paramBoolean)); 
      paramBoolean = (paramBoolean && this.attached && this.attachmentRefreshRequired);
    } 
    if (paramBoolean = paramBoolean)
      onAttached(); 
  }
  
  public final void requestFocus() {
    synchronized (this) {
      if (!(!this.closed ? 1 : 0)) {
        String str = "Renderer surface is closed.";
        throw new IllegalStateException(str.toString());
      } 
      if (this.privacyShielded)
        return; 
      this.focusPending = true;
    } 
    onAttached();
  }
  
  public final void close() {
    synchronized (this) {
      if (this.closed)
        return; 
      this.closed = true;
      this.focusPending = false;
      if (this.attached) {
        if (this.visible)
          this.command.invoke(new SurfaceCommand.Visible(this.sessionId, false)); 
        this.command.invoke(new SurfaceCommand.Destroy(this.sessionId));
      } 
      this.attached = false;
    } 
    this.schedule.invoke(this::close$lambda$1);
  }
  
  private final PhysicalBounds physicalBounds() {
    String str;
    this.canvas.getGraphicsConfiguration().getDefaultTransform();
    double d;
    if (!((((Math.abs(d = (this.scaleProvider != null) ? ((Number)this.scaleProvider.invoke()).doubleValue() : ((this.canvas.getGraphicsConfiguration() != null && this.canvas.getGraphicsConfiguration().getDefaultTransform() != null) ? this.canvas.getGraphicsConfiguration().getDefaultTransform().getScaleX() : 1.0D)) <= Double.MAX_VALUE)) && d > 0.0D) ? 1 : 0)) {
      str = "Renderer surface scale must be positive.";
      throw new IllegalArgumentException(str.toString());
    } 
    return new PhysicalBounds(MathKt.roundToInt(this.canvas.getX() * str), MathKt.roundToInt(this.canvas.getY() * str), MathKt.roundToInt(this.canvas.getWidth() * str), MathKt.roundToInt(this.canvas.getHeight() * str));
  }
  
  private static final void _init_$lambda$0$0(Function0 paramFunction0) {
    paramFunction0.invoke();
  }
  
  private static final Unit _init_$lambda$0(Function0 paramFunction0) {
    Intrinsics.checkNotNullParameter(paramFunction0, "action");
    EventQueue.invokeLater(paramFunction0::_init_$lambda$0$0);
    return Unit.INSTANCE;
  }
  
  private static final void canvas$lambda$0$0(Canvas paramCanvas, WebView2SurfacePeer paramWebView2SurfacePeer, HierarchyEvent paramHierarchyEvent) {
    if ((paramHierarchyEvent.getChangeFlags() & 0x2L) != 0L && paramCanvas.isDisplayable()) {
      synchronized (null = paramWebView2SurfacePeer) {
        if (null.closed || null.surfaceReplayScheduled)
          return; 
        null.attachmentRefreshRequired = true;
        if (!null.attached && !null.focusPending)
          return; 
        null.surfaceReplayScheduled = true;
      } 
      ((WebView2SurfacePeer)paramCanvas).schedule.invoke(new WebView2SurfacePeer$onDisplayabilityChanged$2((WebView2SurfacePeer)paramCanvas));
    } 
  }
  
  private static final Unit onAttached$lambda$2(WebView2SurfacePeer paramWebView2SurfacePeer) {
    synchronized (paramWebView2SurfacePeer) {
      boolean bool1 = (!paramWebView2SurfacePeer.closed && !paramWebView2SurfacePeer.privacyShielded && paramWebView2SurfacePeer.visible) ? true : false;
    } 
    boolean bool;
    if (bool = bool1)
      paramWebView2SurfacePeer.canvas.requestFocusInWindow(); 
    return Unit.INSTANCE;
  }
  
  private static final Unit close$lambda$1(WebView2SurfacePeer paramWebView2SurfacePeer) {
    Intrinsics.checkNotNullExpressionValue(paramWebView2SurfacePeer.canvas.getTreeLock(), "getTreeLock(...)");
    synchronized (paramWebView2SurfacePeer.canvas.getTreeLock()) {
      if (paramWebView2SurfacePeer.rootWindow != null) {
        paramWebView2SurfacePeer.rootWindow.removeComponentListener(paramWebView2SurfacePeer.rootWindowListener);
      } else {
      
      } 
      paramWebView2SurfacePeer.rootWindow = null;
      paramWebView2SurfacePeer.canvas.removeHierarchyBoundsListener(paramWebView2SurfacePeer.ancestorBoundsListener);
    } 
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$rootWindowListener$1", "Ljava/awt/event/ComponentAdapter;", "componentMoved", "", "event", "Ljava/awt/event/ComponentEvent;", "componentResized", "AI Browser:desktop-app"})
  public static final class WebView2SurfacePeer$rootWindowListener$1 extends ComponentAdapter {
    public final void componentMoved(ComponentEvent param1ComponentEvent) {
      Intrinsics.checkNotNullParameter(param1ComponentEvent, "event");
      WebView2SurfacePeer.this.onAncestorBoundsChanged();
    }
    
    public final void componentResized(ComponentEvent param1ComponentEvent) {
      Intrinsics.checkNotNullParameter(param1ComponentEvent, "event");
      WebView2SurfacePeer.this.onAncestorBoundsChanged();
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1", "Ljava/awt/event/HierarchyBoundsAdapter;", "ancestorMoved", "", "event", "Ljava/awt/event/HierarchyEvent;", "ancestorResized", "AI Browser:desktop-app"})
  public static final class WebView2SurfacePeer$ancestorBoundsListener$1 extends HierarchyBoundsAdapter {
    public final void ancestorMoved(HierarchyEvent param1HierarchyEvent) {
      Intrinsics.checkNotNullParameter(param1HierarchyEvent, "event");
      WebView2SurfacePeer.this.onAncestorBoundsChanged();
    }
    
    public final void ancestorResized(HierarchyEvent param1HierarchyEvent) {
      Intrinsics.checkNotNullParameter(param1HierarchyEvent, "event");
      WebView2SurfacePeer.this.onAncestorBoundsChanged();
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$canvas$1$1", "Ljava/awt/event/ComponentAdapter;", "componentMoved", "", "event", "Ljava/awt/event/ComponentEvent;", "componentResized", "AI Browser:desktop-app"})
  public static final class WebView2SurfacePeer$canvas$1$1 extends ComponentAdapter {
    public final void componentMoved(ComponentEvent param1ComponentEvent) {
      Intrinsics.checkNotNullParameter(param1ComponentEvent, "event");
      WebView2SurfacePeer.this.onBoundsChanged();
    }
    
    public final void componentResized(ComponentEvent param1ComponentEvent) {
      Intrinsics.checkNotNullParameter(param1ComponentEvent, "event");
      WebView2SurfacePeer.this.onBoundsChanged();
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\b\n\002\b\020\n\002\020\013\n\002\b\003\n\002\020\016\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J1\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\003HÖ\004J\n\020\027\032\0020\030HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$PhysicalBounds;", "", "x", "", "y", "width", "height", "<init>", "(IIII)V", "getX", "()I", "getY", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "AI Browser:desktop-app"})
  private static final class PhysicalBounds {
    private final int x;
    
    private final int y;
    
    private final int width;
    
    private final int height;
    
    public PhysicalBounds(int param1Int1, int param1Int2, int param1Int3, int param1Int4) {
      this.x = param1Int1;
      this.y = param1Int2;
      this.width = param1Int3;
      this.height = param1Int4;
    }
    
    public final int getX() {
      return this.x;
    }
    
    public final int getY() {
      return this.y;
    }
    
    public final int getWidth() {
      return this.width;
    }
    
    public final int getHeight() {
      return this.height;
    }
    
    public final String toString() {
      return "PhysicalBounds(x=" + this.x + ", y=" + this.y + ", width=" + this.width + ", height=" + this.height + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = (i = (i = Integer.hashCode(this.x)) * 31 + Integer.hashCode(this.y)) * 31 + Integer.hashCode(this.width)) * 31 + Integer.hashCode(this.height);
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof PhysicalBounds))
        return false; 
      param1Object = param1Object;
      return (this.x != ((PhysicalBounds)param1Object).x) ? false : ((this.y != ((PhysicalBounds)param1Object).y) ? false : ((this.width != ((PhysicalBounds)param1Object).width) ? false : (!(this.height != ((PhysicalBounds)param1Object).height))));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SurfacePeer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */