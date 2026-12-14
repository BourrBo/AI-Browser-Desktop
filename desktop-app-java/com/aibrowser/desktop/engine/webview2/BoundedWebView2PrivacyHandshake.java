package com.aibrowser.desktop.engine.webview2;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\013\n\002\b\002\n\002\030\002\n\002\020\b\n\000\n\002\020\t\n\000\n\002\020\002\n\002\b\004\n\002\030\002\n\000\b\001\030\0002\0020\001B]\022\f\020\002\032\b\022\004\022\0020\0040\003\022\f\020\005\032\b\022\004\022\0020\0040\003\022\022\020\006\032\016\022\004\022\0020\b\022\004\022\0020\0040\007\022\016\b\002\020\t\032\b\022\004\022\0020\n0\003\022\024\b\002\020\013\032\016\022\004\022\0020\n\022\004\022\0020\f0\007¢\006\004\b\r\020\016J\006\020\017\032\0020\004R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\024\020\005\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\b\022\004\022\0020\0040\007X\004¢\006\002\n\000R\024\020\t\032\b\022\004\022\0020\n0\003X\004¢\006\002\n\000R\032\020\013\032\016\022\004\022\0020\n\022\004\022\0020\f0\007X\004¢\006\002\n\000Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\002¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/BoundedWebView2PrivacyHandshake;", "", "requestHide", "Lkotlin/Function0;", "", "visible", "mute", "Lkotlin/Function1;", "", "now", "", "wait", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "perform", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class BoundedWebView2PrivacyHandshake {
  private final Function0<Boolean> requestHide;
  
  private final Function0<Boolean> visible;
  
  private final Function1<Integer, Boolean> mute;
  
  private final Function0<Long> now;
  
  private final Function1<Long, Unit> wait;
  
  private BoundedWebView2PrivacyHandshake(Function0<Boolean> paramFunction01, Function0<Boolean> paramFunction02, Function1<? super Integer, Boolean> paramFunction1, Function0<Long> paramFunction0, Function1<? super Long, Unit> paramFunction11) {
    this.requestHide = paramFunction01;
    this.visible = paramFunction02;
    this.mute = (Function1)paramFunction1;
    this.now = paramFunction0;
    this.wait = (Function1)paramFunction11;
  }
  
  public final boolean perform() {
    // Byte code:
    //   0: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   3: pop
    //   4: aload_0
    //   5: getfield now : Lkotlin/jvm/functions/Function0;
    //   8: invokeinterface invoke : ()Ljava/lang/Object;
    //   13: checkcast java/lang/Number
    //   16: invokevirtual longValue : ()J
    //   19: ldc2_w 250000000
    //   22: ladd
    //   23: lstore_1
    //   24: aload_0
    //   25: getfield requestHide : Lkotlin/jvm/functions/Function0;
    //   28: invokeinterface invoke : ()Ljava/lang/Object;
    //   33: checkcast java/lang/Boolean
    //   36: invokevirtual booleanValue : ()Z
    //   39: ifeq -> 204
    //   42: aload_0
    //   43: getfield visible : Lkotlin/jvm/functions/Function0;
    //   46: invokeinterface invoke : ()Ljava/lang/Object;
    //   51: checkcast java/lang/Boolean
    //   54: invokevirtual booleanValue : ()Z
    //   57: ifeq -> 107
    //   60: lload_1
    //   61: aload_0
    //   62: getfield now : Lkotlin/jvm/functions/Function0;
    //   65: invokeinterface invoke : ()Ljava/lang/Object;
    //   70: checkcast java/lang/Number
    //   73: invokevirtual longValue : ()J
    //   76: lsub
    //   77: dup2
    //   78: lstore_3
    //   79: lconst_0
    //   80: lcmp
    //   81: ifle -> 204
    //   84: aload_0
    //   85: getfield wait : Lkotlin/jvm/functions/Function1;
    //   88: lload_3
    //   89: ldc2_w 1000000
    //   92: invokestatic min : (JJ)J
    //   95: invokestatic valueOf : (J)Ljava/lang/Long;
    //   98: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   103: pop
    //   104: goto -> 42
    //   107: lload_1
    //   108: aload_0
    //   109: getfield now : Lkotlin/jvm/functions/Function0;
    //   112: invokeinterface invoke : ()Ljava/lang/Object;
    //   117: checkcast java/lang/Number
    //   120: invokevirtual longValue : ()J
    //   123: lsub
    //   124: ldc2_w 1000000
    //   127: ldiv
    //   128: ldc2_w 250
    //   131: invokestatic coerceAtMost : (JJ)J
    //   134: l2i
    //   135: dup
    //   136: istore_3
    //   137: ifle -> 204
    //   140: aload_0
    //   141: getfield mute : Lkotlin/jvm/functions/Function1;
    //   144: iload_3
    //   145: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   148: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   153: checkcast java/lang/Boolean
    //   156: invokevirtual booleanValue : ()Z
    //   159: ifeq -> 204
    //   162: aload_0
    //   163: getfield visible : Lkotlin/jvm/functions/Function0;
    //   166: invokeinterface invoke : ()Ljava/lang/Object;
    //   171: checkcast java/lang/Boolean
    //   174: invokevirtual booleanValue : ()Z
    //   177: ifne -> 204
    //   180: aload_0
    //   181: getfield now : Lkotlin/jvm/functions/Function0;
    //   184: invokeinterface invoke : ()Ljava/lang/Object;
    //   189: checkcast java/lang/Number
    //   192: invokevirtual longValue : ()J
    //   195: lload_1
    //   196: lcmp
    //   197: ifgt -> 204
    //   200: iconst_1
    //   201: goto -> 205
    //   204: iconst_0
    //   205: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   208: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   211: astore_1
    //   212: goto -> 228
    //   215: astore_1
    //   216: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   219: pop
    //   220: aload_1
    //   221: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   224: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   227: astore_1
    //   228: aload_1
    //   229: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   232: dup
    //   233: ifnonnull -> 247
    //   236: pop
    //   237: aload_1
    //   238: checkcast java/lang/Boolean
    //   241: invokevirtual booleanValue : ()Z
    //   244: dup
    //   245: istore_1
    //   246: ireturn
    //   247: dup
    //   248: astore_1
    //   249: instanceof java/lang/Exception
    //   252: ifne -> 257
    //   255: aload_1
    //   256: athrow
    //   257: iconst_0
    //   258: ireturn
    // Exception table:
    //   from	to	target	type
    //   0	212	215	java/lang/Throwable
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\BoundedWebView2PrivacyHandshake.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */