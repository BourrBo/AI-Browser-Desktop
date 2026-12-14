package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.win32.W32APIOptions;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000>\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\004\n\002\020\b\n\002\b\004\n\002\020\013\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\t\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J \020\025\032\0020\0262\006\020\027\032\0020\0302\006\020\031\032\0020\0322\006\020\033\032\0020\032H\026J\030\020\034\032\0020\0262\006\020\027\032\0020\0302\006\020\033\032\0020\032H\002J \020\035\032\0020\0262\006\020\027\032\0020\0302\006\020\031\032\0020\0322\006\020\033\032\0020\032H\002J\020\020\036\032\0020\0262\006\020\027\032\0020\030H\026J\030\020\037\032\0020\0262\006\020\027\032\0020\0302\006\020 \032\0020\026H\026J \020!\032\0020\0262\006\020\027\032\0020\0302\006\020 \032\0020\0262\006\020\"\032\0020\021H\002R#\020\004\032\n \006*\004\030\0010\0050\0058BX\002¢\006\f\n\004\b\t\020\n\032\004\b\007\020\bR#\020\013\032\n \006*\004\030\0010\f0\f8BX\002¢\006\f\n\004\b\017\020\n\032\004\b\r\020\016R\033\020\020\032\0020\0218BX\002¢\006\f\n\004\b\024\020\n\032\004\b\022\020\023Ê\001\f\b$\022\b\b%\022\004\b\003\020\002¨\006#"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsWebView2PrivacyNative;", "Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyNative;", "<init>", "()V", "user", "Lcom/sun/jna/platform/win32/User32;", "kotlin.jvm.PlatformType", "getUser", "()Lcom/sun/jna/platform/win32/User32;", "user$delegate", "Lkotlin/Lazy;", "messages", "Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyMessages;", "getMessages", "()Lcom/aibrowser/desktop/engine/webview2/WebView2PrivacyMessages;", "messages$delegate", "message", "", "getMessage", "()I", "message$delegate", "valid", "", "identity", "Lcom/aibrowser/desktop/engine/webview2/WebView2PopupIdentity;", "canvasHwnd", "", "helperPid", "validProcessIdentity", "validWindowTree", "hideAndMute", "mute", "muted", "sendMute", "timeoutMillis", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsWebView2PrivacyNative implements WebView2PrivacyNative {
  public static final WindowsWebView2PrivacyNative INSTANCE = new WindowsWebView2PrivacyNative();
  
  private static final Lazy user$delegate = LazyKt.lazy(WindowsWebView2PrivacyNative::user_delegate$lambda$0);
  
  private static final Lazy messages$delegate = LazyKt.lazy(WindowsWebView2PrivacyNative::messages_delegate$lambda$0);
  
  private static final Lazy message$delegate = LazyKt.lazy(WindowsWebView2PrivacyNative::message_delegate$lambda$0);
  
  private static User32 getUser() {
    Lazy lazy;
    return (User32)(lazy = user$delegate).getValue();
  }
  
  private static WebView2PrivacyMessages getMessages() {
    Lazy lazy;
    return (WebView2PrivacyMessages)(lazy = messages$delegate).getValue();
  }
  
  private static int getMessage() {
    Lazy lazy;
    return ((Number)(lazy = message$delegate).getValue()).intValue();
  }
  
  public final boolean valid(WebView2PopupIdentity paramWebView2PopupIdentity, long paramLong1, long paramLong2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'identity'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: lload #4
    //   9: lstore #7
    //   11: dup
    //   12: astore #6
    //   14: invokevirtual getHwnd : ()J
    //   17: lconst_0
    //   18: lcmp
    //   19: ifle -> 33
    //   22: lload #7
    //   24: lconst_0
    //   25: lcmp
    //   26: ifle -> 33
    //   29: iconst_1
    //   30: goto -> 34
    //   33: iconst_0
    //   34: istore #10
    //   36: aload #6
    //   38: invokevirtual getProcessId : ()J
    //   41: lload #7
    //   43: lcmp
    //   44: ifne -> 65
    //   47: lload #7
    //   49: invokestatic current : ()Ljava/lang/ProcessHandle;
    //   52: invokeinterface pid : ()J
    //   57: lcmp
    //   58: ifeq -> 65
    //   61: iconst_1
    //   62: goto -> 66
    //   65: iconst_0
    //   66: istore #11
    //   68: iload #10
    //   70: ifeq -> 82
    //   73: iload #11
    //   75: ifeq -> 82
    //   78: iconst_1
    //   79: goto -> 83
    //   82: iconst_0
    //   83: ifeq -> 296
    //   86: aload_0
    //   87: aload_1
    //   88: lload_2
    //   89: lload #4
    //   91: lstore #10
    //   93: lstore #8
    //   95: astore #7
    //   97: astore #6
    //   99: new com/sun/jna/platform/win32/WinDef$HWND
    //   102: dup
    //   103: new com/sun/jna/Pointer
    //   106: dup
    //   107: aload #7
    //   109: invokevirtual getHwnd : ()J
    //   112: invokespecial <init> : (J)V
    //   115: invokespecial <init> : (Lcom/sun/jna/Pointer;)V
    //   118: astore_1
    //   119: new com/sun/jna/platform/win32/WinDef$HWND
    //   122: dup
    //   123: new com/sun/jna/Pointer
    //   126: dup
    //   127: lload #8
    //   129: invokespecial <init> : (J)V
    //   132: invokespecial <init> : (Lcom/sun/jna/Pointer;)V
    //   135: astore_2
    //   136: lload #8
    //   138: lconst_0
    //   139: lcmp
    //   140: ifeq -> 167
    //   143: invokestatic getUser : ()Lcom/sun/jna/platform/win32/User32;
    //   146: aload_1
    //   147: invokeinterface IsWindow : (Lcom/sun/jna/platform/win32/WinDef$HWND;)Z
    //   152: ifeq -> 167
    //   155: invokestatic getUser : ()Lcom/sun/jna/platform/win32/User32;
    //   158: aload_2
    //   159: invokeinterface IsWindow : (Lcom/sun/jna/platform/win32/WinDef$HWND;)Z
    //   164: ifne -> 171
    //   167: iconst_0
    //   168: goto -> 291
    //   171: invokestatic getUser : ()Lcom/sun/jna/platform/win32/User32;
    //   174: aload_2
    //   175: iconst_2
    //   176: invokeinterface GetAncestor : (Lcom/sun/jna/platform/win32/WinDef$HWND;I)Lcom/sun/jna/platform/win32/WinDef$HWND;
    //   181: dup
    //   182: ifnonnull -> 189
    //   185: pop
    //   186: goto -> 290
    //   189: astore_3
    //   190: invokestatic current : ()Ljava/lang/ProcessHandle;
    //   193: invokeinterface pid : ()J
    //   198: lstore #15
    //   200: aload_1
    //   201: invokestatic validWindowTree$pid : (Lcom/sun/jna/platform/win32/WinDef$HWND;)J
    //   204: lload #10
    //   206: lcmp
    //   207: ifne -> 234
    //   210: aload_2
    //   211: invokestatic validWindowTree$pid : (Lcom/sun/jna/platform/win32/WinDef$HWND;)J
    //   214: lload #15
    //   216: lcmp
    //   217: ifne -> 234
    //   220: aload_3
    //   221: invokestatic validWindowTree$pid : (Lcom/sun/jna/platform/win32/WinDef$HWND;)J
    //   224: lload #15
    //   226: lcmp
    //   227: ifne -> 234
    //   230: iconst_1
    //   231: goto -> 235
    //   234: iconst_0
    //   235: istore_2
    //   236: invokestatic getUser : ()Lcom/sun/jna/platform/win32/User32;
    //   239: aload_1
    //   240: iconst_3
    //   241: invokeinterface GetAncestor : (Lcom/sun/jna/platform/win32/WinDef$HWND;I)Lcom/sun/jna/platform/win32/WinDef$HWND;
    //   246: dup
    //   247: ifnull -> 256
    //   250: invokevirtual getPointer : ()Lcom/sun/jna/Pointer;
    //   253: goto -> 258
    //   256: pop
    //   257: aconst_null
    //   258: invokestatic nativeValue : (Lcom/sun/jna/Pointer;)J
    //   261: aload_3
    //   262: invokevirtual getPointer : ()Lcom/sun/jna/Pointer;
    //   265: invokestatic nativeValue : (Lcom/sun/jna/Pointer;)J
    //   268: lcmp
    //   269: ifne -> 276
    //   272: iconst_1
    //   273: goto -> 277
    //   276: iconst_0
    //   277: istore_1
    //   278: iload_2
    //   279: ifeq -> 290
    //   282: iload_1
    //   283: ifeq -> 290
    //   286: iconst_1
    //   287: goto -> 291
    //   290: iconst_0
    //   291: ifeq -> 296
    //   294: iconst_1
    //   295: ireturn
    //   296: iconst_0
    //   297: ireturn
  }
  
  public final boolean hideAndMute(WebView2PopupIdentity paramWebView2PopupIdentity) {
    Intrinsics.checkNotNullParameter(paramWebView2PopupIdentity, "identity");
    WinDef.HWND hWND = new WinDef.HWND(new Pointer(paramWebView2PopupIdentity.getHwnd()));
    return (new BoundedWebView2PrivacyHandshake(hWND::hideAndMute$lambda$0, new WindowsWebView2PrivacyNative$hideAndMute$2(hWND, paramWebView2PopupIdentity), paramWebView2PopupIdentity::hideAndMute$lambda$1, null, null, 24)).perform();
  }
  
  public final boolean mute(WebView2PopupIdentity paramWebView2PopupIdentity, boolean paramBoolean) {
    Intrinsics.checkNotNullParameter(paramWebView2PopupIdentity, "identity");
    return sendMute(paramWebView2PopupIdentity, false, 250);
  }
  
  private final boolean sendMute(WebView2PopupIdentity paramWebView2PopupIdentity, boolean paramBoolean, int paramInt) {
    if (getMessage() == 0)
      return false; 
    LongByReference longByReference = new LongByReference();
    Pointer pointer;
    return (Pointer.nativeValue(pointer = getMessages().SendMessageTimeout(new WinDef.HWND(new Pointer(paramWebView2PopupIdentity.getHwnd())), getMessage(), paramBoolean ? 1L : 0L, 0L, 35, paramInt, longByReference)) != 0L && longByReference.getValue() == 1095320144L);
  }
  
  private static final long validWindowTree$pid(WinDef.HWND paramHWND) {
    IntByReference intByReference = new IntByReference();
    getUser().GetWindowThreadProcessId(paramHWND, intByReference);
    return Integer.toUnsignedLong(intByReference.getValue());
  }
  
  private static final User32 user_delegate$lambda$0() {
    return User32.INSTANCE;
  }
  
  private static final WebView2PrivacyMessages messages_delegate$lambda$0() {
    return (WebView2PrivacyMessages)Native.load("user32", WebView2PrivacyMessages.class, W32APIOptions.UNICODE_OPTIONS);
  }
  
  private static final int message_delegate$lambda$0() {
    return getMessages().RegisterWindowMessage("AI.Browser.RendererHost.PrivacyMute.v1.7F4A9B2C");
  }
  
  private static final boolean hideAndMute$lambda$0(WinDef.HWND paramHWND) {
    return getMessages().ShowWindowAsync(paramHWND, 0);
  }
  
  private static final boolean hideAndMute$lambda$1(WebView2PopupIdentity paramWebView2PopupIdentity, int paramInt) {
    return INSTANCE.sendMute(paramWebView2PopupIdentity, true, paramInt);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsWebView2PrivacyNative.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */