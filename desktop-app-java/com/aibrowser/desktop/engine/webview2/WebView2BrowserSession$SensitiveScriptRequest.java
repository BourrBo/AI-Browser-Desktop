package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\020\002\n\000\n\002\020\013\n\002\b\022\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B;\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\f\020\007\032\b\022\004\022\0020\t0\b\022\f\020\n\032\b\022\004\022\0020\0130\b¢\006\004\b\f\020\rJ\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\005HÆ\003J\t\020\027\032\0020\005HÆ\003J\017\020\030\032\b\022\004\022\0020\t0\bHÆ\003J\017\020\031\032\b\022\004\022\0020\0130\bHÆ\003JG\020\032\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\0052\016\b\002\020\007\032\b\022\004\022\0020\t0\b2\016\b\002\020\n\032\b\022\004\022\0020\0130\bHÆ\001J\024\020\033\032\0020\0132\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\036HÖ\004J\n\020\037\032\0020\005HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\016\020\017R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\020\020\021R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\022\020\021R\027\020\007\032\b\022\004\022\0020\t0\b¢\006\b\n\000\032\004\b\023\020\024R\027\020\n\032\b\022\004\022\0020\0130\b¢\006\b\n\000\032\004\b\n\020\024¨\006 "}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "", "prompt", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "script", "", "origin", "onCancellation", "Lkotlin/Function0;", "", "isCurrent", "", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getPrompt", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;", "getScript", "()Ljava/lang/String;", "getOrigin", "getOnCancellation", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
final class SensitiveScriptRequest {
  private final WebView2BrowserSession.PromptTarget prompt;
  
  private final String script;
  
  private final String origin;
  
  private final Function0<Unit> onCancellation;
  
  private final Function0<Boolean> isCurrent;
  
  public SensitiveScriptRequest(WebView2BrowserSession.PromptTarget paramPromptTarget, String paramString1, String paramString2, Function0<Unit> paramFunction0, Function0<Boolean> paramFunction01) {
    this.prompt = paramPromptTarget;
    this.script = paramString1;
    this.origin = paramString2;
    this.onCancellation = paramFunction0;
    this.isCurrent = paramFunction01;
  }
  
  public final WebView2BrowserSession.PromptTarget getPrompt() {
    return this.prompt;
  }
  
  public final String getScript() {
    return this.script;
  }
  
  public final String getOrigin() {
    return this.origin;
  }
  
  public final Function0<Unit> getOnCancellation() {
    return this.onCancellation;
  }
  
  public final Function0<Boolean> isCurrent() {
    return this.isCurrent;
  }
  
  public final String toString() {
    return "SensitiveScriptRequest(prompt=" + this.prompt + ", script=" + this.script + ", origin=" + this.origin + ", onCancellation=" + this.onCancellation + ", isCurrent=" + this.isCurrent + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = this.prompt.hashCode()) * 31 + this.script.hashCode()) * 31 + this.origin.hashCode()) * 31 + this.onCancellation.hashCode()) * 31 + this.isCurrent.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof SensitiveScriptRequest))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.prompt, ((SensitiveScriptRequest)paramObject).prompt) ? false : (!Intrinsics.areEqual(this.script, ((SensitiveScriptRequest)paramObject).script) ? false : (!Intrinsics.areEqual(this.origin, ((SensitiveScriptRequest)paramObject).origin) ? false : (!Intrinsics.areEqual(this.onCancellation, ((SensitiveScriptRequest)paramObject).onCancellation) ? false : (!!Intrinsics.areEqual(this.isCurrent, ((SensitiveScriptRequest)paramObject).isCurrent)))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$SensitiveScriptRequest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */