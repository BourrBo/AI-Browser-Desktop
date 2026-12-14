package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.DesktopBrowserEngine;
import com.aibrowser.desktop.model.DesktopSettings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\b\020\b\032\0020\tH\002¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion;", "", "<init>", "()V", "create", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "installationDirectory", "Ljava/nio/file/Path;", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public final DesktopBrowserEngine create(DesktopSettings paramDesktopSettings) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'settings'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aconst_null
    //   7: iconst_1
    //   8: invokestatic SupervisorJob$default$11598906 : (Lkotlinx/coroutines/Job;I)Lkotlinx/coroutines/CompletableJob;
    //   11: invokestatic getDefault : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   14: checkcast kotlin/coroutines/CoroutineContext
    //   17: invokeinterface plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    //   22: invokestatic CoroutineScope : (Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/CoroutineScope;
    //   25: astore_1
    //   26: new com/aibrowser/desktop/engine/webview2/WebView2HostProcess
    //   29: dup
    //   30: new com/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator
    //   33: dup
    //   34: ldc 'compose.application.resources.dir'
    //   36: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   39: dup
    //   40: ifnull -> 72
    //   43: dup
    //   44: astore_2
    //   45: dup
    //   46: astore_3
    //   47: checkcast java/lang/CharSequence
    //   50: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   53: ifne -> 60
    //   56: iconst_1
    //   57: goto -> 61
    //   60: iconst_0
    //   61: ifeq -> 68
    //   64: aload_2
    //   65: goto -> 74
    //   68: aconst_null
    //   69: goto -> 74
    //   72: pop
    //   73: aconst_null
    //   74: dup
    //   75: astore_2
    //   76: dup
    //   77: ifnull -> 106
    //   80: iconst_0
    //   81: anewarray java/lang/String
    //   84: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   87: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   92: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   97: dup
    //   98: ldc 'normalize(...)'
    //   100: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   103: goto -> 222
    //   106: pop
    //   107: ldc 'jpackage.app-path'
    //   109: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   112: dup
    //   113: ifnull -> 145
    //   116: dup
    //   117: astore_3
    //   118: dup
    //   119: astore_2
    //   120: checkcast java/lang/CharSequence
    //   123: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   126: ifne -> 133
    //   129: iconst_1
    //   130: goto -> 134
    //   133: iconst_0
    //   134: ifeq -> 141
    //   137: aload_3
    //   138: goto -> 147
    //   141: aconst_null
    //   142: goto -> 147
    //   145: pop
    //   146: aconst_null
    //   147: dup
    //   148: astore_2
    //   149: dup
    //   150: ifnull -> 193
    //   153: dup
    //   154: astore_2
    //   155: iconst_0
    //   156: anewarray java/lang/String
    //   159: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   162: dup
    //   163: ifnull -> 193
    //   166: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   171: dup
    //   172: ifnull -> 193
    //   175: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   180: dup
    //   181: ifnull -> 193
    //   184: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   189: dup
    //   190: ifnonnull -> 222
    //   193: pop
    //   194: ldc 'user.dir'
    //   196: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   199: iconst_0
    //   200: anewarray java/lang/String
    //   203: invokestatic of : (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
    //   206: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   211: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   216: dup
    //   217: ldc 'normalize(...)'
    //   219: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   222: aconst_null
    //   223: aconst_null
    //   224: bipush #6
    //   226: invokespecial <init> : (Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;I)V
    //   229: aconst_null
    //   230: aconst_null
    //   231: aconst_null
    //   232: aconst_null
    //   233: aconst_null
    //   234: lconst_0
    //   235: bipush #126
    //   237: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2RuntimeLocator;Lcom/aibrowser/desktop/engine/webview2/RendererProcessStarter;Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JI)V
    //   240: astore_2
    //   241: aload_0
    //   242: astore_3
    //   243: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   246: pop
    //   247: aload_3
    //   248: checkcast com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion
    //   251: pop
    //   252: invokestatic getIO : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   255: checkcast kotlin/coroutines/CoroutineContext
    //   258: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine$Companion$create$1$transport$1
    //   261: dup
    //   262: aload_2
    //   263: aload_1
    //   264: aconst_null
    //   265: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WebView2HostProcess;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)V
    //   268: checkcast kotlin/jvm/functions/Function2
    //   271: invokestatic runBlockingK : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    //   274: checkcast com/aibrowser/desktop/engine/webview2/WebView2PipeTransport
    //   277: astore_3
    //   278: new com/aibrowser/desktop/engine/webview2/WebView2BrowserEngine
    //   281: dup
    //   282: aload_2
    //   283: checkcast java/lang/AutoCloseable
    //   286: aload_3
    //   287: checkcast com/aibrowser/desktop/engine/webview2/WebView2CommandTransport
    //   290: aload_1
    //   291: dup
    //   292: invokespecial <init> : (Ljava/lang/AutoCloseable;Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineScope;)V
    //   295: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   298: astore_3
    //   299: goto -> 315
    //   302: astore_3
    //   303: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   306: pop
    //   307: aload_3
    //   308: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   311: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   314: astore_3
    //   315: aload_3
    //   316: dup
    //   317: astore_3
    //   318: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   321: dup
    //   322: ifnonnull -> 330
    //   325: pop
    //   326: aload_3
    //   327: goto -> 348
    //   330: astore_3
    //   331: aload_2
    //   332: invokevirtual close : ()V
    //   335: aload_1
    //   336: aconst_null
    //   337: iconst_1
    //   338: istore_1
    //   339: astore_1
    //   340: dup
    //   341: astore_1
    //   342: aconst_null
    //   343: invokestatic cancel : (Lkotlinx/coroutines/CoroutineScope;Ljava/util/concurrent/CancellationException;)V
    //   346: aload_3
    //   347: athrow
    //   348: checkcast com/aibrowser/desktop/engine/DesktopBrowserEngine
    //   351: areturn
    // Exception table:
    //   from	to	target	type
    //   243	299	302	java/lang/Throwable
  }
  
  @DebugMetadata(f = "AI", l = {184}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserEngine$Companion$create$1$transport$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/WebView2PipeTransport;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WebView2BrowserEngine$Companion$create$1$transport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebView2PipeTransport>, Object> {
    private int label;
    
    WebView2BrowserEngine$Companion$create$1$transport$1(WebView2HostProcess param2WebView2HostProcess, CoroutineScope param2CoroutineScope, Continuation<? super WebView2BrowserEngine$Companion$create$1$transport$1> param2Continuation) {
      super(2, param2Continuation);
    }
    
    public final Object invokeSuspend(Object param2Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param2Object);
          this.label = 1;
          return (this.$host.start(this.$scope, (Continuation<? super WebView2PipeTransport>)this) == object) ? object : this.$host.start(this.$scope, (Continuation<? super WebView2PipeTransport>)this);
        case 1:
          ResultKt.throwOnFailure(param2Object);
          return param2Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param2Object, Continuation<?> param2Continuation) {
      return (Continuation<Unit>)new WebView2BrowserEngine$Companion$create$1$transport$1(this.$host, this.$scope, (Continuation)param2Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserEngine$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */