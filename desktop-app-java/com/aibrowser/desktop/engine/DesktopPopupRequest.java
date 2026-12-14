package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\003\n\002\030\002\n\000\b\b\030\000 \0232\0020\001:\001\023B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006J\t\020\n\032\0020\003HÆ\003J\t\020\013\032\0020\003HÆ\003J\035\020\f\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\003HÆ\001J\024\020\r\032\0020\0162\b\020\017\032\004\030\0010\001HÖ\004J\n\020\020\032\0020\021HÖ\004J\n\020\022\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bÊ\001\f\b\025\022\b\b\026\022\004\b\003\020\002¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "", "token", "", "targetUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "getTargetUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPopupRequest {
  private final String token;
  
  private final String targetUrl;
  
  private static final Regex POPUP_TOKEN = new Regex("[A-Za-z0-9_-]{32,128}");
  
  public DesktopPopupRequest(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'token'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'targetUrl'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: invokespecial <init> : ()V
    //   16: aload_0
    //   17: aload_1
    //   18: putfield token : Ljava/lang/String;
    //   21: aload_0
    //   22: aload_2
    //   23: putfield targetUrl : Ljava/lang/String;
    //   26: getstatic com/aibrowser/desktop/engine/DesktopPopupRequest.POPUP_TOKEN : Lkotlin/text/Regex;
    //   29: aload_0
    //   30: getfield token : Ljava/lang/String;
    //   33: checkcast java/lang/CharSequence
    //   36: invokevirtual matches : (Ljava/lang/CharSequence;)Z
    //   39: ifne -> 57
    //   42: ldc 'Popup token is invalid.'
    //   44: astore_2
    //   45: new java/lang/IllegalArgumentException
    //   48: dup
    //   49: aload_2
    //   50: invokevirtual toString : ()Ljava/lang/String;
    //   53: invokespecial <init> : (Ljava/lang/String;)V
    //   56: athrow
    //   57: aload_0
    //   58: astore_2
    //   59: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   62: pop
    //   63: aload_2
    //   64: checkcast com/aibrowser/desktop/engine/DesktopPopupRequest
    //   67: astore_1
    //   68: new java/net/URI
    //   71: dup
    //   72: aload_1
    //   73: getfield targetUrl : Ljava/lang/String;
    //   76: invokespecial <init> : (Ljava/lang/String;)V
    //   79: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   82: astore_1
    //   83: goto -> 99
    //   86: astore_1
    //   87: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   90: pop
    //   91: aload_1
    //   92: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   95: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   98: astore_1
    //   99: aload_1
    //   100: dup
    //   101: astore_2
    //   102: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   105: ifeq -> 112
    //   108: aconst_null
    //   109: goto -> 113
    //   112: aload_2
    //   113: checkcast java/net/URI
    //   116: astore_1
    //   117: aload_0
    //   118: getfield targetUrl : Ljava/lang/String;
    //   121: ldc 'about:blank'
    //   123: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   126: ifne -> 210
    //   129: aload_1
    //   130: dup
    //   131: ifnull -> 149
    //   134: invokevirtual isAbsolute : ()Z
    //   137: iconst_1
    //   138: if_icmpne -> 145
    //   141: iconst_1
    //   142: goto -> 151
    //   145: iconst_0
    //   146: goto -> 151
    //   149: pop
    //   150: iconst_0
    //   151: ifeq -> 214
    //   154: iconst_2
    //   155: anewarray java/lang/String
    //   158: dup
    //   159: astore_2
    //   160: iconst_0
    //   161: ldc 'http'
    //   163: aastore
    //   164: aload_2
    //   165: iconst_1
    //   166: ldc 'https'
    //   168: aastore
    //   169: aload_2
    //   170: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   173: aload_1
    //   174: invokevirtual getScheme : ()Ljava/lang/String;
    //   177: dup
    //   178: ldc 'getScheme(...)'
    //   180: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   183: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   186: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   189: dup
    //   190: ldc 'toLowerCase(...)'
    //   192: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   195: invokeinterface contains : (Ljava/lang/Object;)Z
    //   200: ifeq -> 214
    //   203: aload_1
    //   204: invokevirtual getHost : ()Ljava/lang/String;
    //   207: ifnull -> 214
    //   210: iconst_1
    //   211: goto -> 215
    //   214: iconst_0
    //   215: ifne -> 233
    //   218: ldc 'Popup target URL is invalid.'
    //   220: astore_1
    //   221: new java/lang/IllegalArgumentException
    //   224: dup
    //   225: aload_1
    //   226: invokevirtual toString : ()Ljava/lang/String;
    //   229: invokespecial <init> : (Ljava/lang/String;)V
    //   232: athrow
    //   233: return
    // Exception table:
    //   from	to	target	type
    //   59	83	86	java/lang/Throwable
  }
  
  public final String getToken() {
    return this.token;
  }
  
  public final String getTargetUrl() {
    return this.targetUrl;
  }
  
  public final String toString() {
    return "DesktopPopupRequest(token=" + this.token + ", targetUrl=" + this.targetUrl + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.token.hashCode()) * 31 + this.targetUrl.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopPopupRequest))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.token, ((DesktopPopupRequest)paramObject).token) ? false : (!!Intrinsics.areEqual(this.targetUrl, ((DesktopPopupRequest)paramObject).targetUrl));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\003\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopPopupRequest$Companion;", "", "<init>", "()V", "POPUP_TOKEN", "Lkotlin/text/Regex;", "getPOPUP_TOKEN", "()Lkotlin/text/Regex;", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopPopupRequest.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */