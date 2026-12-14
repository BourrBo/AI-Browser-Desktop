package com.aibrowser.desktop.engine.webview2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\000\n\002\020\013\n\000\n\002\020\002\n\002\b\b\n\002\030\002\n\002\b\026\n\002\020\001\n\000\n\002\020\003\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B9\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005\022\f\020\007\032\b\022\004\022\0020\b0\005\022\f\020\t\032\b\022\004\022\0020\n0\005¢\006\004\b\013\020\fJ\016\020\032\032\0020\b2\006\020\033\032\0020\006J\016\020\034\032\0020\n2\006\020\021\032\0020\bJ\036\020\035\032\0020\b2\006\020\022\032\0020\0232\006\020\024\032\0020\0062\006\020\036\032\0020\006J \020\037\032\0020\b2\006\020\022\032\0020\0232\006\020\024\032\0020\0062\006\020\036\032\0020\006H\002J\016\020 \032\0020\b2\006\020\036\032\0020\006J\b\020!\032\0020\bH\002J\020\020\"\032\0020\b2\006\020\036\032\0020\006H\002J\020\020#\032\0020\b2\006\020\036\032\0020\006H\002J\020\020$\032\0020\b2\006\020%\032\0020\023H\002J\020\020&\032\0020\n2\006\020%\032\0020\023H\002J\b\020'\032\0020\bH\002J\b\020(\032\0020\nH\002J\020\020)\032\0020*2\006\020+\032\0020,H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\024\020\004\032\b\022\004\022\0020\0060\005X\004¢\006\002\n\000R\024\020\007\032\b\022\004\022\0020\b0\005X\004¢\006\002\n\000R\024\020\t\032\b\022\004\022\0020\n0\005X\004¢\006\002\n\000R\036\020\016\032\0020\0062\006\020\r\032\0020\006@BX\016¢\006\b\n\000\032\004\b\017\020\020R\016\020\021\032\0020\bX\016¢\006\002\n\000R\020\020\022\032\004\030\0010\023X\016¢\006\002\n\000R\016\020\024\032\0020\006X\016¢\006\002\n\000R\016\020\025\032\0020\bX\016¢\006\002\n\000R\016\020\026\032\0020\bX\016¢\006\002\n\000R\021\020\027\032\0020\b8F¢\006\006\032\004\b\030\020\031Ê\001\f\b.\022\b\b/\022\004\b\003\020\000¨\006-"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;", "", "native", "Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;", "helperPid", "Lkotlin/Function0;", "", "canvasVisible", "", "retire", "", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "value", "epoch", "getEpoch", "()J", "shielded", "identity", "Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;", "canvasHwnd", "retired", "retirementFailed", "permitsAttachment", "getPermitsAttachment", "()Z", "ownsForeground", "hwnd", "shield", "attached", "issuedEpoch", "attachCurrent", "canShow", "foregroundPermitted", "attachmentPermitted", "revealPermitted", "exactNativeIdentity", "current", "hideAndMute", "retireAndReject", "retireOnce", "recordRetirementFailure", "", "failure", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2PrivacySurface {
  private final WebView2PrivacyNative native;
  
  private final Function0<Long> helperPid;
  
  private final Function0<Boolean> canvasVisible;
  
  private final Function0<Unit> retire;
  
  private volatile long epoch;
  
  private boolean shielded;
  
  private WebView2PopupIdentity identity;
  
  private long canvasHwnd;
  
  private boolean retired;
  
  private boolean retirementFailed;
  
  public WebView2PrivacySurface(WebView2PrivacyNative paramWebView2PrivacyNative, Function0<Long> paramFunction0, Function0<Boolean> paramFunction01, Function0<Unit> paramFunction02) {
    this.native = paramWebView2PrivacyNative;
    this.helperPid = paramFunction0;
    this.canvasVisible = paramFunction01;
    this.retire = paramFunction02;
  }
  
  public final long getEpoch() {
    return this.epoch;
  }
  
  public final synchronized boolean getPermitsAttachment() {
    return (!this.retired && !this.shielded);
  }
  
  public final synchronized boolean ownsForeground(long paramLong) {
    WebView2PopupIdentity webView2PopupIdentity = this.identity;
    if (foregroundPermitted())
      if ((webView2PopupIdentity != null) ? (((((webView2PopupIdentity = webView2PopupIdentity).getHwnd() == paramLong && exactNativeIdentity(webView2PopupIdentity)) ? true : false) == true)) : false)
        return true;  
    return false;
  }
  
  public final synchronized void shield(boolean paramBoolean) {
    if (!(!this.retirementFailed ? 1 : 0)) {
      String str = "Renderer privacy retirement was not acknowledged.";
      throw new IllegalStateException(str.toString());
    } 
    if (this.shielded == paramBoolean)
      return; 
    if (this.shielded != paramBoolean) {
      long l = this.epoch;
      this.epoch = l + 1L;
    } 
    this.shielded = paramBoolean;
    if (paramBoolean)
      if (this.identity != null) {
        WebView2PopupIdentity webView2PopupIdentity = this.identity;
        hideAndMute(webView2PopupIdentity);
        return;
      }  
  }
  
  public final synchronized boolean attached(WebView2PopupIdentity paramWebView2PopupIdentity, long paramLong1, long paramLong2) {
    Intrinsics.checkNotNullParameter(paramWebView2PopupIdentity, "identity");
    if (this.retired)
      return false; 
    long l2 = paramLong2;
    long l1 = paramLong1;
    WebView2PopupIdentity webView2PopupIdentity = paramWebView2PopupIdentity;
    WebView2PrivacySurface webView2PrivacySurface1;
    (webView2PrivacySurface1 = this).identity = webView2PopupIdentity;
    webView2PrivacySurface1.canvasHwnd = l1;
    if (!webView2PrivacySurface1.exactNativeIdentity(webView2PopupIdentity))
      return webView2PrivacySurface1.retireAndReject(); 
    long l3 = l2;
    WebView2PrivacySurface webView2PrivacySurface2;
    if (!((!(webView2PrivacySurface2 = webView2PrivacySurface1).shielded && l3 == webView2PrivacySurface2.epoch && ((Boolean)webView2PrivacySurface2.canvasVisible.invoke()).booleanValue()) ? 1 : 0)) {
      webView2PrivacySurface1.hideAndMute(webView2PopupIdentity);
      return false;
    } 
    return webView2PrivacySurface1.canShow(l2);
  }
  
  public final synchronized boolean canShow(long paramLong) {
    WebView2PopupIdentity webView2PopupIdentity = this.identity;
    long l = paramLong;
    Object object;
    if (!(((object = this).foregroundPermitted() && ((WebView2PrivacySurface)object).epoch == l) ? 1 : 0) || webView2PopupIdentity == null)
      return false; 
    if (!exactNativeIdentity(webView2PopupIdentity))
      return retireAndReject(); 
    try {
      Object object1 = Result.constructor-impl(Boolean.valueOf(this.native.mute(webView2PopupIdentity, false)));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (Result.exceptionOrNull-impl(object) == null) {
      boolean bool;
      Result.exceptionOrNull-impl(object);
    } else {
      boolean bool;
      if (!(bool = bool = ((Boolean)object).booleanValue() instanceof Exception))
        throw bool; 
    } 
    return !false ? retireAndReject() : true;
  }
  
  private final boolean foregroundPermitted() {
    return (!this.retired && !this.shielded && ((Boolean)this.canvasVisible.invoke()).booleanValue());
  }
  
  private final boolean exactNativeIdentity(WebView2PopupIdentity paramWebView2PopupIdentity) {
    try {
      object = Result.constructor-impl(Boolean.valueOf(this.native.valid(paramWebView2PopupIdentity, this.canvasHwnd, ((Number)this.helperPid.invoke()).longValue())));
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (Result.exceptionOrNull-impl(object) == null) {
      Result.exceptionOrNull-impl(object);
      boolean bool;
      return bool = ((Boolean)object).booleanValue();
    } 
    Object object;
    if (!(object = Result.exceptionOrNull-impl(object) instanceof Exception))
      throw object; 
    return false;
  }
  
  private final void hideAndMute(WebView2PopupIdentity paramWebView2PopupIdentity) {
    if (!this.retired) {
      Object object;
      if (!exactNativeIdentity(paramWebView2PopupIdentity)) {
        retireOnce();
        return;
      } 
      try {
        object = Result.constructor-impl(Boolean.valueOf(this.native.hideAndMute(paramWebView2PopupIdentity)));
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.exceptionOrNull-impl(object) == null) {
        boolean bool;
        Result.exceptionOrNull-impl(object);
      } else {
        boolean bool;
        if (!(bool = bool = ((Boolean)object).booleanValue() instanceof Exception))
          throw bool; 
      } 
      if (!false)
        retireOnce(); 
    } 
  }
  
  private final boolean retireAndReject() {
    retireOnce();
    return false;
  }
  
  private final void retireOnce() {
    if (!this.retired) {
      this.retired = true;
      Object object = this.retire;
      try {
        Object object1 = Result.constructor-impl(object.invoke());
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if ((object = Result.exceptionOrNull-impl(object)) != null) {
        object = object;
        recordRetirementFailure((Throwable)object);
        throw new KotlinNothingValueException();
      } 
    } 
  }
  
  private final Void recordRetirementFailure(Throwable paramThrowable) {
    Object object;
    if (((paramThrowable instanceof Exception) ? paramThrowable : null) == null) {
      (paramThrowable instanceof Exception) ? paramThrowable : null;
      throw paramThrowable;
    } 
    this.retirementFailed = true;
    throw object;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2PrivacySurface.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */