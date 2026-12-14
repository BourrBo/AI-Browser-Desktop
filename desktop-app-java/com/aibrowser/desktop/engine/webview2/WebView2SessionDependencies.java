package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopBrowserListener;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000d\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\016\n\002\020\002\n\000\n\002\020\003\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\002\b\"\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\001\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\024\b\002\020\b\032\016\022\004\022\0020\n\022\004\022\0020\0130\t\022\024\b\002\020\f\032\016\022\004\022\0020\r\022\004\022\0020\0130\t\022\036\b\002\020\016\032\030\b\001\022\n\022\b\022\004\022\0020\0130\017\022\006\022\004\030\0010\0010\t\022\b\b\002\020\020\032\0020\021\022\016\b\002\020\022\032\b\022\004\022\0020\0240\023\022\b\b\002\020\025\032\0020\026\022\016\b\002\020\027\032\b\022\004\022\0020\0130\023¢\006\004\b\030\020\031J\t\020,\032\0020\003HÆ\003J\t\020-\032\0020\005HÆ\003J\t\020.\032\0020\007HÆ\003J\025\020/\032\016\022\004\022\0020\n\022\004\022\0020\0130\tHÆ\003J\025\0200\032\016\022\004\022\0020\r\022\004\022\0020\0130\tHÆ\003J$\0201\032\030\b\001\022\n\022\b\022\004\022\0020\0130\017\022\006\022\004\030\0010\0010\tHÆ\003¢\006\002\020!J\t\0202\032\0020\021HÆ\003J\017\0203\032\b\022\004\022\0020\0240\023HÆ\003J\t\0204\032\0020\026HÆ\003J\017\0205\032\b\022\004\022\0020\0130\023HÆ\003J¬\001\0206\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0072\024\b\002\020\b\032\016\022\004\022\0020\n\022\004\022\0020\0130\t2\024\b\002\020\f\032\016\022\004\022\0020\r\022\004\022\0020\0130\t2\036\b\002\020\016\032\030\b\001\022\n\022\b\022\004\022\0020\0130\017\022\006\022\004\030\0010\0010\t2\b\b\002\020\020\032\0020\0212\016\b\002\020\022\032\b\022\004\022\0020\0240\0232\b\b\002\020\025\032\0020\0262\016\b\002\020\027\032\b\022\004\022\0020\0130\023HÆ\001¢\006\002\0207J\024\0208\032\002092\b\020:\032\004\030\0010\001HÖ\004J\n\020;\032\0020<HÖ\004J\n\020=\032\0020\nHÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\032\020\033R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\034\020\035R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\036\020\037R\035\020\b\032\016\022\004\022\0020\n\022\004\022\0020\0130\t¢\006\b\n\000\032\004\b \020!R\035\020\f\032\016\022\004\022\0020\r\022\004\022\0020\0130\t¢\006\b\n\000\032\004\b\"\020!R)\020\016\032\030\b\001\022\n\022\b\022\004\022\0020\0130\017\022\006\022\004\030\0010\0010\t¢\006\n\n\002\020$\032\004\b#\020!R\021\020\020\032\0020\021¢\006\b\n\000\032\004\b%\020&R\027\020\022\032\b\022\004\022\0020\0240\023¢\006\b\n\000\032\004\b'\020(R\021\020\025\032\0020\026¢\006\b\n\000\032\004\b)\020*R\027\020\027\032\b\022\004\022\0020\0130\023¢\006\b\n\000\032\004\b+\020(Ê\001\f\b?\022\b\b@\022\004\b\003\020\000¨\006>"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;", "", "listener", "Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "transport", "Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onClosed", "Lkotlin/Function1;", "", "", "onCommandFailure", "", "beforeCommands", "Lkotlin/coroutines/Continuation;", "artifactRoot", "Ljava/nio/file/Path;", "helperPid", "Lkotlin/Function0;", "", "privacyNative", "Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;", "retireForPrivacy", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;Lkotlin/jvm/functions/Function0;)V", "getListener", "()Lcom/aibrowser/desktop/engine/DesktopBrowserListener;", "getTransport", "()Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "getOnClosed", "()Lkotlin/jvm/functions/Function1;", "getOnCommandFailure", "getBeforeCommands", "Lkotlin/jvm/functions/Function1;", "getArtifactRoot", "()Ljava/nio/file/Path;", "getHelperPid", "()Lkotlin/jvm/functions/Function0;", "getPrivacyNative", "()Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;", "getRetireForPrivacy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/aibrowser/desktop/engine/DesktopBrowserListener;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;Lkotlin/jvm/functions/Function0;)Lcom/aibrowser/desktop/engine/webview2/WebView2SessionDependencies;", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2SessionDependencies {
  private final DesktopBrowserListener listener;
  
  private final WebView2CommandTransport transport;
  
  private final CoroutineScope scope;
  
  private final Function1<String, Unit> onClosed;
  
  private final Function1<Throwable, Unit> onCommandFailure;
  
  private final Function1<Continuation<? super Unit>, Object> beforeCommands;
  
  private final Path artifactRoot;
  
  private final Function0<Long> helperPid;
  
  private final WebView2PrivacyNative privacyNative;
  
  private final Function0<Unit> retireForPrivacy;
  
  private WebView2SessionDependencies(DesktopBrowserListener paramDesktopBrowserListener, WebView2CommandTransport paramWebView2CommandTransport, CoroutineScope paramCoroutineScope, Function1<? super String, Unit> paramFunction1, Function1<? super Throwable, Unit> paramFunction11, Function1<? super Continuation<? super Unit>, ? extends Object> paramFunction12, Path paramPath, Function0<Long> paramFunction0, WebView2PrivacyNative paramWebView2PrivacyNative, Function0<Unit> paramFunction01) {
    this.listener = paramDesktopBrowserListener;
    this.transport = paramWebView2CommandTransport;
    this.scope = paramCoroutineScope;
    this.onClosed = (Function1)paramFunction1;
    this.onCommandFailure = (Function1)paramFunction11;
    this.beforeCommands = (Function1)paramFunction12;
    this.artifactRoot = paramPath;
    this.helperPid = paramFunction0;
    this.privacyNative = paramWebView2PrivacyNative;
    this.retireForPrivacy = paramFunction01;
  }
  
  public final DesktopBrowserListener getListener() {
    return this.listener;
  }
  
  public final WebView2CommandTransport getTransport() {
    return this.transport;
  }
  
  public final CoroutineScope getScope() {
    return this.scope;
  }
  
  public final Function1<String, Unit> getOnClosed() {
    return this.onClosed;
  }
  
  public final Function1<Throwable, Unit> getOnCommandFailure() {
    return this.onCommandFailure;
  }
  
  public final Function1<Continuation<? super Unit>, Object> getBeforeCommands() {
    return this.beforeCommands;
  }
  
  public final Path getArtifactRoot() {
    return this.artifactRoot;
  }
  
  public final Function0<Long> getHelperPid() {
    return this.helperPid;
  }
  
  public final WebView2PrivacyNative getPrivacyNative() {
    return this.privacyNative;
  }
  
  public final Function0<Unit> getRetireForPrivacy() {
    return this.retireForPrivacy;
  }
  
  public final String toString() {
    return "WebView2SessionDependencies(listener=" + this.listener + ", transport=" + this.transport + ", scope=" + this.scope + ", onClosed=" + this.onClosed + ", onCommandFailure=" + this.onCommandFailure + ", beforeCommands=" + this.beforeCommands + ", artifactRoot=" + this.artifactRoot + ", helperPid=" + this.helperPid + ", privacyNative=" + this.privacyNative + ", retireForPrivacy=" + this.retireForPrivacy + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = (i = (i = (i = (i = this.listener.hashCode()) * 31 + this.transport.hashCode()) * 31 + this.scope.hashCode()) * 31 + this.onClosed.hashCode()) * 31 + this.onCommandFailure.hashCode()) * 31 + this.beforeCommands.hashCode()) * 31 + this.artifactRoot.hashCode()) * 31 + this.helperPid.hashCode()) * 31 + this.privacyNative.hashCode()) * 31 + this.retireForPrivacy.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof WebView2SessionDependencies))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.listener, ((WebView2SessionDependencies)paramObject).listener) ? false : (!Intrinsics.areEqual(this.transport, ((WebView2SessionDependencies)paramObject).transport) ? false : (!Intrinsics.areEqual(this.scope, ((WebView2SessionDependencies)paramObject).scope) ? false : (!Intrinsics.areEqual(this.onClosed, ((WebView2SessionDependencies)paramObject).onClosed) ? false : (!Intrinsics.areEqual(this.onCommandFailure, ((WebView2SessionDependencies)paramObject).onCommandFailure) ? false : (!Intrinsics.areEqual(this.beforeCommands, ((WebView2SessionDependencies)paramObject).beforeCommands) ? false : (!Intrinsics.areEqual(this.artifactRoot, ((WebView2SessionDependencies)paramObject).artifactRoot) ? false : (!Intrinsics.areEqual(this.helperPid, ((WebView2SessionDependencies)paramObject).helperPid) ? false : (!Intrinsics.areEqual(this.privacyNative, ((WebView2SessionDependencies)paramObject).privacyNative) ? false : (!!Intrinsics.areEqual(this.retireForPrivacy, ((WebView2SessionDependencies)paramObject).retireForPrivacy))))))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SessionDependencies.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */