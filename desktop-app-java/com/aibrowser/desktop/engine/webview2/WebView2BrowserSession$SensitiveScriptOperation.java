package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\r\n\002\030\002\n\002\020\013\n\002\b\013\n\002\030\002\n\002\b\005\b\004\030\0002\0020\001B1\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\007\022\006\020\t\032\0020\007¢\006\004\b\n\020\013J\006\020%\032\0020\026J\006\020&\032\0020\026R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\016\020\017R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\020\020\021R\021\020\b\032\0020\007¢\006\b\n\000\032\004\b\022\020\021R\021\020\t\032\0020\007¢\006\b\n\000\032\004\b\023\020\021R\027\020\024\032\b\022\004\022\0020\0260\025¢\006\b\n\000\032\004\b\027\020\030R\032\020\031\032\0020\026X\016¢\006\016\n\000\032\004\b\032\020\033\"\004\b\034\020\035R\032\020\036\032\0020\026X\016¢\006\016\n\000\032\004\b\037\020\033\"\004\b \020\035R\021\020!\032\0020\"¢\006\b\n\000\032\004\b#\020$¨\006'"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;", "", "request", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "job", "Lkotlinx/coroutines/Job;", "privacyEpoch", "", "documentGeneration", "targetGeneration", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;Lkotlinx/coroutines/Job;JJJ)V", "getRequest", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;", "getJob", "()Lkotlinx/coroutines/Job;", "getPrivacyEpoch", "()J", "getDocumentGeneration", "getTargetGeneration", "completion", "Lkotlinx/coroutines/CompletableDeferred;", "", "getCompletion", "()Lkotlinx/coroutines/CompletableDeferred;", "cancelled", "getCancelled", "()Z", "setCancelled", "(Z)V", "handedOff", "getHandedOff", "setHandedOff", "handoff", "Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "getHandoff", "()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;", "locallyCurrent", "current", "AI Browser:desktop-app"})
final class SensitiveScriptOperation {
  private final WebView2BrowserSession.SensitiveScriptRequest request;
  
  private final Job job;
  
  private final long privacyEpoch;
  
  private final long documentGeneration;
  
  private final long targetGeneration;
  
  private final CompletableDeferred<Boolean> completion;
  
  private boolean cancelled;
  
  private boolean handedOff;
  
  private final WebView2BrowserSession.SensitiveHandoff handoff;
  
  public SensitiveScriptOperation(WebView2BrowserSession paramWebView2BrowserSession, WebView2BrowserSession.SensitiveScriptRequest paramSensitiveScriptRequest, Job paramJob, long paramLong1, long paramLong2, long paramLong3) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 'request'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: aload_1
    //   8: putfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   11: aload_0
    //   12: invokespecial <init> : ()V
    //   15: aload_0
    //   16: aload_2
    //   17: putfield request : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;
    //   20: aload_0
    //   21: aload_3
    //   22: putfield job : Lkotlinx/coroutines/Job;
    //   25: aload_0
    //   26: lload #4
    //   28: putfield privacyEpoch : J
    //   31: aload_0
    //   32: lload #6
    //   34: putfield documentGeneration : J
    //   37: aload_0
    //   38: lload #8
    //   40: putfield targetGeneration : J
    //   43: aload_0
    //   44: aconst_null
    //   45: iconst_1
    //   46: invokestatic CompletableDeferred$default$17173d20 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableDeferred;
    //   49: putfield completion : Lkotlinx/coroutines/CompletableDeferred;
    //   52: aload_0
    //   53: new com/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff
    //   56: dup
    //   57: aload_0
    //   58: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   61: aload_0
    //   62: <illegal opcode> invoke : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptOperation;)Lkotlin/jvm/functions/Function0;
    //   67: invokespecial <init> : (Lkotlin/jvm/functions/Function0;)V
    //   70: putfield handoff : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveHandoff;
    //   73: return
  }
  
  public final WebView2BrowserSession.SensitiveScriptRequest getRequest() {
    return this.request;
  }
  
  public final long getDocumentGeneration() {
    return this.documentGeneration;
  }
  
  public final CompletableDeferred<Boolean> getCompletion() {
    return this.completion;
  }
  
  public final boolean getCancelled() {
    return this.cancelled;
  }
  
  public final void setCancelled(boolean paramBoolean) {
    this.cancelled = true;
  }
  
  public final boolean getHandedOff() {
    return this.handedOff;
  }
  
  public final void setHandedOff(boolean paramBoolean) {
    this.handedOff = true;
  }
  
  public final WebView2BrowserSession.SensitiveHandoff getHandoff() {
    return this.handoff;
  }
  
  public final boolean locallyCurrent() {
    // Byte code:
    //   0: aload_0
    //   1: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   4: invokestatic access$getClosed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
    //   7: invokevirtual get : ()Z
    //   10: ifne -> 59
    //   13: aload_0
    //   14: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   17: invokestatic access$getSensitiveRevocationFailed$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicBoolean;
    //   20: invokevirtual get : ()Z
    //   23: ifne -> 59
    //   26: aload_0
    //   27: getfield job : Lkotlinx/coroutines/Job;
    //   30: dup
    //   31: ifnull -> 50
    //   34: invokeinterface isActive : ()Z
    //   39: ifne -> 46
    //   42: iconst_1
    //   43: goto -> 52
    //   46: iconst_0
    //   47: goto -> 52
    //   50: pop
    //   51: iconst_0
    //   52: ifne -> 59
    //   55: iconst_1
    //   56: goto -> 60
    //   59: iconst_0
    //   60: istore_1
    //   61: aload_0
    //   62: getfield privacyEpoch : J
    //   65: aload_0
    //   66: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   69: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   72: invokevirtual getEpoch : ()J
    //   75: lcmp
    //   76: ifne -> 101
    //   79: aload_0
    //   80: getfield documentGeneration : J
    //   83: aload_0
    //   84: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   87: invokestatic access$getGeneration$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
    //   90: invokevirtual get : ()J
    //   93: lcmp
    //   94: ifne -> 101
    //   97: iconst_1
    //   98: goto -> 102
    //   101: iconst_0
    //   102: istore_2
    //   103: aload_0
    //   104: getfield request : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveScriptRequest;
    //   107: invokevirtual getPrompt : ()Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$PromptTarget;
    //   110: invokevirtual getRevision : ()J
    //   113: aload_0
    //   114: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   117: invokestatic access$getPromptTargetRevision$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
    //   120: invokevirtual get : ()J
    //   123: lcmp
    //   124: ifne -> 149
    //   127: aload_0
    //   128: getfield targetGeneration : J
    //   131: aload_0
    //   132: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   135: invokestatic access$getSensitiveTarget$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
    //   138: invokevirtual get : ()J
    //   141: lcmp
    //   142: ifne -> 149
    //   145: iconst_1
    //   146: goto -> 150
    //   149: iconst_0
    //   150: istore_3
    //   151: iload_1
    //   152: ifeq -> 165
    //   155: iload_2
    //   156: ifeq -> 165
    //   159: iload_3
    //   160: ifeq -> 165
    //   163: iconst_1
    //   164: ireturn
    //   165: iconst_0
    //   166: ireturn
  }
  
  public final boolean current() {
    return (!WebView2BrowserSession.access$getPrivacy$p(this.this$0).getPermitsAttachment() || !locallyCurrent()) ? false : (!((Boolean)this.request.isCurrent().invoke()).booleanValue() ? false : ((locallyCurrent() && WebView2BrowserSession.access$getPrivacy$p(this.this$0).getPermitsAttachment())));
  }
  
  private static final Unit handoff$lambda$0(WebView2BrowserSession paramWebView2BrowserSession, SensitiveScriptOperation paramSensitiveScriptOperation) {
    WebView2BrowserSession.access$revokeSensitiveAccess(paramWebView2BrowserSession, paramSensitiveScriptOperation.request.getOnCancellation());
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$SensitiveScriptOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */