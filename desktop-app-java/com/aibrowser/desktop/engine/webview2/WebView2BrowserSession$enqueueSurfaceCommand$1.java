package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(f = "AI", l = {738, 746}, nl = {739, 749}, i = {1, 1}, s = {"L$0", "L$1"}, n = {"response", "identity"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WebView2BrowserSession$enqueueSurfaceCommand$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
final class WebView2BrowserSession$enqueueSurfaceCommand$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private int label;
  
  WebView2BrowserSession$enqueueSurfaceCommand$1(WebView2BrowserSession paramWebView2BrowserSession, long paramLong, SurfaceProtocolRequest paramSurfaceProtocolRequest, Continuation<? super WebView2BrowserSession$enqueueSurfaceCommand$1> paramContinuation) {
    super(1, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #8
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 465, 0 -> 36, 1 -> 190, 2 -> 441
    //   36: aload_1
    //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   40: aload_0
    //   41: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   44: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
    //   47: ifeq -> 85
    //   50: aload_0
    //   51: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   54: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   57: invokevirtual getPermitsAttachment : ()Z
    //   60: ifeq -> 81
    //   63: aload_0
    //   64: getfield $issued : J
    //   67: aload_0
    //   68: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   71: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   74: invokevirtual getEpoch : ()J
    //   77: lcmp
    //   78: ifeq -> 85
    //   81: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   84: areturn
    //   85: aload_0
    //   86: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   89: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Focus
    //   92: ifne -> 118
    //   95: aload_0
    //   96: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   99: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible
    //   102: ifeq -> 139
    //   105: aload_0
    //   106: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   109: checkcast com/aibrowser/desktop/engine/webview2/SurfaceCommand$Visible
    //   112: invokevirtual getVisible : ()Z
    //   115: ifeq -> 139
    //   118: aload_0
    //   119: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   122: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   125: aload_0
    //   126: getfield $issued : J
    //   129: invokevirtual canShow : (J)Z
    //   132: ifne -> 139
    //   135: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   138: areturn
    //   139: aload_0
    //   140: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   143: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   146: aload_0
    //   147: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
    //   150: invokevirtual getType : ()Ljava/lang/String;
    //   153: aload_0
    //   154: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
    //   157: invokevirtual getSessionId : ()Ljava/lang/String;
    //   160: aload_0
    //   161: getfield $request : Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;
    //   164: invokevirtual getPayload : ()Lkotlinx/serialization/json/JsonObject;
    //   167: aload_0
    //   168: checkcast kotlin/coroutines/Continuation
    //   171: aload_0
    //   172: iconst_1
    //   173: putfield label : I
    //   176: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   181: dup
    //   182: aload #8
    //   184: if_acmpne -> 195
    //   187: aload #8
    //   189: areturn
    //   190: aload_1
    //   191: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   194: aload_1
    //   195: checkcast kotlinx/serialization/json/JsonObject
    //   198: astore_1
    //   199: aload_0
    //   200: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   203: instanceof com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
    //   206: ifeq -> 461
    //   209: aload_0
    //   210: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   213: aload_1
    //   214: invokestatic access$reportAttachmentRejection : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;Lkotlinx/serialization/json/JsonObject;)Z
    //   217: ifeq -> 224
    //   220: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   223: areturn
    //   224: new com/aibrowser/desktop/engine/webview2/WebView2PopupIdentity
    //   227: dup
    //   228: aload_1
    //   229: ldc 'hwnd'
    //   231: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   234: checkcast kotlinx/serialization/json/JsonElement
    //   237: dup
    //   238: ifnull -> 268
    //   241: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   244: dup
    //   245: ifnull -> 268
    //   248: invokevirtual getContent : ()Ljava/lang/String;
    //   251: dup
    //   252: ifnull -> 268
    //   255: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
    //   258: dup
    //   259: ifnull -> 268
    //   262: invokevirtual longValue : ()J
    //   265: goto -> 270
    //   268: pop
    //   269: lconst_0
    //   270: aload_1
    //   271: ldc 'processId'
    //   273: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   276: checkcast kotlinx/serialization/json/JsonElement
    //   279: dup
    //   280: ifnull -> 310
    //   283: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   286: dup
    //   287: ifnull -> 310
    //   290: invokevirtual getContent : ()Ljava/lang/String;
    //   293: dup
    //   294: ifnull -> 310
    //   297: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
    //   300: dup
    //   301: ifnull -> 310
    //   304: invokevirtual longValue : ()J
    //   307: goto -> 312
    //   310: pop
    //   311: lconst_0
    //   312: invokespecial <init> : (JJ)V
    //   315: astore_2
    //   316: aload_0
    //   317: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   320: invokestatic access$getPrivacy$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacySurface;
    //   323: aload_2
    //   324: aload_0
    //   325: getfield $command : Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;
    //   328: checkcast com/aibrowser/desktop/engine/webview2/SurfaceCommand$Attach
    //   331: invokevirtual getHwnd : ()J
    //   334: aload_0
    //   335: getfield $issued : J
    //   338: invokevirtual attached : (Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;JJ)Z
    //   341: ifeq -> 461
    //   344: aload_0
    //   345: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   348: invokestatic access$getTransport$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Lcom/aibrowser/desktop/engine/webview2/WebView2CommandTransport;
    //   351: ldc 'surface-visible'
    //   353: aload_0
    //   354: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;
    //   357: invokestatic access$getSessionId$p : (Lcom/aibrowser/desktop/engine/webview2/WebView2BrowserSession;)Ljava/lang/String;
    //   360: new kotlinx/serialization/json/JsonObjectBuilder
    //   363: dup
    //   364: invokespecial <init> : ()V
    //   367: dup
    //   368: astore_3
    //   369: astore #4
    //   371: astore #7
    //   373: astore #6
    //   375: astore #5
    //   377: aload #4
    //   379: ldc 'visible'
    //   381: iconst_1
    //   382: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   385: invokestatic put : (Lkotlinx/serialization/json/JsonObjectBuilder;Ljava/lang/String;Ljava/lang/Boolean;)Lkotlinx/serialization/json/JsonElement;
    //   388: pop
    //   389: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   392: pop
    //   393: aload #5
    //   395: aload #6
    //   397: aload #7
    //   399: aload_3
    //   400: invokevirtual build : ()Lkotlinx/serialization/json/JsonObject;
    //   403: aload_0
    //   404: checkcast kotlin/coroutines/Continuation
    //   407: aload_0
    //   408: aload_1
    //   409: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   412: putfield L$0 : Ljava/lang/Object;
    //   415: aload_0
    //   416: aload_2
    //   417: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   420: putfield L$1 : Ljava/lang/Object;
    //   423: aload_0
    //   424: iconst_2
    //   425: putfield label : I
    //   428: invokeinterface request : (Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   433: aload #8
    //   435: if_acmpne -> 461
    //   438: aload #8
    //   440: areturn
    //   441: aload_0
    //   442: getfield L$1 : Ljava/lang/Object;
    //   445: checkcast com/aibrowser/desktop/engine/webview2/WebView2PopupIdentity
    //   448: pop
    //   449: aload_0
    //   450: getfield L$0 : Ljava/lang/Object;
    //   453: checkcast kotlinx/serialization/json/JsonObject
    //   456: pop
    //   457: aload_1
    //   458: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   461: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   464: areturn
    //   465: new java/lang/IllegalStateException
    //   468: dup
    //   469: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   471: invokespecial <init> : (Ljava/lang/String;)V
    //   474: athrow
  }
  
  public final Continuation<Unit> create(Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new WebView2BrowserSession$enqueueSurfaceCommand$1(WebView2BrowserSession.this, this.$issued, this.$request, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2BrowserSession$enqueueSurfaceCommand$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */