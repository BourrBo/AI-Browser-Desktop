package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\030\002\n\002\020\013\n\002\b\013\b\004\030\0002\0020\001B7\022\b\020\002\032\004\030\0010\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\005\022\006\020\007\032\0020\005\022\f\020\b\032\b\022\004\022\0020\n0\t¢\006\004\b\013\020\fJ\006\020\024\032\0020\nR\023\020\002\032\004\030\0010\003¢\006\b\n\000\032\004\b\r\020\016R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\017\020\020R\021\020\006\032\0020\005¢\006\b\n\000\032\004\b\021\020\020R\021\020\007\032\0020\005¢\006\b\n\000\032\004\b\022\020\020R\027\020\b\032\b\022\004\022\0020\n0\t¢\006\b\n\000\032\004\b\b\020\023¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession$SensitiveTargetAdmission;", "", "job", "Lkotlinx/coroutines/Job;", "privacyEpoch", "", "documentGeneration", "targetRevision", "isCurrent", "Lkotlin/Function0;", "", "<init>", "(Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlinx/coroutines/Job;JJJLkotlin/jvm/functions/Function0;)V", "getJob", "()Lkotlinx/coroutines/Job;", "getPrivacyEpoch", "()J", "getDocumentGeneration", "getTargetRevision", "()Lkotlin/jvm/functions/Function0;", "current", "AI Browser:desktop-app"})
final class SensitiveTargetAdmission {
  private final Job job;
  
  private final long privacyEpoch;
  
  private final long documentGeneration;
  
  private final long targetRevision;
  
  private final Function0<Boolean> isCurrent;
  
  public SensitiveTargetAdmission(Job paramJob, long paramLong1, long paramLong2, long paramLong3, Function0<Boolean> paramFunction0) {
    this.job = paramJob;
    this.privacyEpoch = paramLong1;
    this.documentGeneration = paramLong2;
    this.targetRevision = paramLong3;
    this.isCurrent = paramFunction0;
  }
  
  public final long getDocumentGeneration() {
    return this.documentGeneration;
  }
  
  public final long getTargetRevision() {
    return this.targetRevision;
  }
  
  public final boolean current() {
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
    //   62: getfield targetRevision : J
    //   65: lconst_0
    //   66: lcmp
    //   67: ifle -> 105
    //   70: aload_0
    //   71: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   74: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   77: invokevirtual getPermitsAttachment : ()Z
    //   80: ifeq -> 105
    //   83: aload_0
    //   84: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   87: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   90: invokevirtual getEpoch : ()J
    //   93: aload_0
    //   94: getfield privacyEpoch : J
    //   97: lcmp
    //   98: ifne -> 105
    //   101: iconst_1
    //   102: goto -> 106
    //   105: iconst_0
    //   106: istore_2
    //   107: iload_1
    //   108: ifeq -> 115
    //   111: iload_2
    //   112: ifne -> 117
    //   115: iconst_0
    //   116: ireturn
    //   117: aload_0
    //   118: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   121: invokestatic access$getGeneration$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
    //   124: invokevirtual get : ()J
    //   127: aload_0
    //   128: getfield documentGeneration : J
    //   131: lcmp
    //   132: ifne -> 157
    //   135: aload_0
    //   136: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   139: invokestatic access$getPromptTargetRevision$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/util/concurrent/atomic/AtomicLong;
    //   142: invokevirtual get : ()J
    //   145: aload_0
    //   146: getfield targetRevision : J
    //   149: lcmp
    //   150: ifne -> 157
    //   153: iconst_1
    //   154: goto -> 158
    //   157: iconst_0
    //   158: dup
    //   159: istore_1
    //   160: ifeq -> 183
    //   163: aload_0
    //   164: getfield isCurrent : Lkotlin/jvm/functions/Function0;
    //   167: invokeinterface invoke : ()Ljava/lang/Object;
    //   172: checkcast java/lang/Boolean
    //   175: invokevirtual booleanValue : ()Z
    //   178: ifeq -> 183
    //   181: iconst_1
    //   182: ireturn
    //   183: iconst_0
    //   184: ireturn
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$SensitiveTargetAdmission.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */