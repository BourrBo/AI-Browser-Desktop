package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0008\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\020\013\n\002\b\005\n\002\020\000\n\000\n\002\020\t\n\002\b\b\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002BS\022\f\020\003\032\b\022\004\022\0020\0050\004\022\030\020\006\032\024\022\n\022\b\022\004\022\0020\0050\004\022\004\022\0020\b0\007\022\022\020\t\032\016\022\004\022\0020\b\022\004\022\0020\0050\007\022\016\b\002\020\n\032\b\022\004\022\0020\0050\004¢\006\004\b\013\020\fJ\026\020\024\032\0020\0052\006\020\025\032\0020\b2\006\020\026\032\0020\020J\b\020\027\032\0020\005H\026R\024\020\003\032\b\022\004\022\0020\0050\004X\004¢\006\002\n\000R \020\006\032\024\022\n\022\b\022\004\022\0020\0050\004\022\004\022\0020\b0\007X\004¢\006\002\n\000R\032\020\t\032\016\022\004\022\0020\b\022\004\022\0020\0050\007X\004¢\006\002\n\000R\024\020\n\032\b\022\004\022\0020\0050\004X\004¢\006\002\n\000R\016\020\r\032\0020\016X\004¢\006\002\n\000R\016\020\017\032\0020\020X\016¢\006\002\n\000R\016\020\021\032\0020\bX\016¢\006\002\n\000R\016\020\022\032\0020\bX\016¢\006\002\n\000R\016\020\023\032\0020\bX\016¢\006\002\n\000Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivacyForegroundDelivery;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "nativePrivacy", "Lkotlin/Function0;", "", "dispatch", "Lkotlin/Function1;", "", "changed", "deliveryFailed", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "monitor", "", "order", "", "pendingInactive", "failed", "closed", "accept", "active", "sequence", "close", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivacyForegroundDelivery implements AutoCloseable {
  private final Function0<Unit> nativePrivacy;
  
  private final Function1<Function0<Unit>, Boolean> dispatch;
  
  private final Function1<Boolean, Unit> changed;
  
  private final Function0<Unit> deliveryFailed;
  
  private final Object monitor;
  
  private long order;
  
  private boolean pendingInactive;
  
  private boolean failed;
  
  private boolean closed;
  
  public DesktopPrivacyForegroundDelivery(Function0<Unit> paramFunction01, Function1<? super Function0<Unit>, Boolean> paramFunction1, Function1<? super Boolean, Unit> paramFunction11, Function0<Unit> paramFunction02) {
    this.nativePrivacy = paramFunction01;
    this.dispatch = (Function1)paramFunction1;
    this.changed = (Function1)paramFunction11;
    this.deliveryFailed = paramFunction02;
    this.monitor = new Object();
    this.order = Long.MIN_VALUE;
  }
  
  public final void accept(boolean paramBoolean, long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: getfield monitor : Ljava/lang/Object;
    //   4: dup
    //   5: astore #4
    //   7: monitorenter
    //   8: aload_0
    //   9: getfield closed : Z
    //   12: ifne -> 24
    //   15: lload_2
    //   16: aload_0
    //   17: getfield order : J
    //   20: lcmp
    //   21: ifgt -> 28
    //   24: aload #4
    //   26: monitorexit
    //   27: return
    //   28: aload_0
    //   29: lload_2
    //   30: putfield order : J
    //   33: iload_1
    //   34: ifne -> 96
    //   37: aload_0
    //   38: iconst_1
    //   39: putfield pendingInactive : Z
    //   42: aload_0
    //   43: getfield nativePrivacy : Lkotlin/jvm/functions/Function0;
    //   46: astore #5
    //   48: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   51: pop
    //   52: aload #5
    //   54: invokeinterface invoke : ()Ljava/lang/Object;
    //   59: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   62: astore #6
    //   64: goto -> 83
    //   67: astore #5
    //   69: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   72: pop
    //   73: aload #5
    //   75: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   78: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   81: astore #6
    //   83: aload #6
    //   85: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   88: ifeq -> 96
    //   91: aload_0
    //   92: iconst_1
    //   93: putfield failed : Z
    //   96: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   99: pop
    //   100: aload #4
    //   102: monitorexit
    //   103: goto -> 114
    //   106: astore #5
    //   108: aload #4
    //   110: monitorexit
    //   111: aload #5
    //   113: athrow
    //   114: aload_0
    //   115: astore #4
    //   117: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   120: pop
    //   121: aload #4
    //   123: checkcast com/aibrowser/desktop/DesktopPrivacyForegroundDelivery
    //   126: dup
    //   127: astore #5
    //   129: getfield dispatch : Lkotlin/jvm/functions/Function1;
    //   132: aload #5
    //   134: iload_1
    //   135: lload_2
    //   136: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivacyForegroundDelivery;ZJ)Lkotlin/jvm/functions/Function0;
    //   141: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   146: checkcast java/lang/Boolean
    //   149: invokevirtual booleanValue : ()Z
    //   152: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   155: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: astore #5
    //   160: goto -> 179
    //   163: astore #5
    //   165: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   168: pop
    //   169: aload #5
    //   171: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   174: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   177: astore #5
    //   179: aload #5
    //   181: astore #4
    //   183: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   186: astore #5
    //   188: aload #4
    //   190: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   193: ifeq -> 201
    //   196: aload #5
    //   198: goto -> 203
    //   201: aload #4
    //   203: checkcast java/lang/Boolean
    //   206: invokevirtual booleanValue : ()Z
    //   209: dup
    //   210: istore_1
    //   211: ifne -> 287
    //   214: aload_0
    //   215: getfield monitor : Ljava/lang/Object;
    //   218: dup
    //   219: astore #5
    //   221: monitorenter
    //   222: aload_0
    //   223: getfield closed : Z
    //   226: ifne -> 271
    //   229: aload_0
    //   230: iconst_1
    //   231: putfield failed : Z
    //   234: aload_0
    //   235: getfield deliveryFailed : Lkotlin/jvm/functions/Function0;
    //   238: astore #6
    //   240: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   243: pop
    //   244: aload #6
    //   246: invokeinterface invoke : ()Ljava/lang/Object;
    //   251: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   254: pop
    //   255: goto -> 271
    //   258: astore_1
    //   259: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   262: pop
    //   263: aload_1
    //   264: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   267: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   270: pop
    //   271: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   274: pop
    //   275: aload #5
    //   277: monitorexit
    //   278: return
    //   279: astore #6
    //   281: aload #5
    //   283: monitorexit
    //   284: aload #6
    //   286: athrow
    //   287: return
    // Exception table:
    //   from	to	target	type
    //   8	24	106	finally
    //   28	100	106	finally
    //   48	64	67	java/lang/Throwable
    //   117	160	163	java/lang/Throwable
    //   222	275	279	finally
    //   240	255	258	java/lang/Throwable
  }
  
  public final void close() {
    synchronized (this.monitor) {
      this.closed = true;
      return;
    } 
  }
  
  private static final Unit accept$lambda$1$0(DesktopPrivacyForegroundDelivery paramDesktopPrivacyForegroundDelivery, boolean paramBoolean, long paramLong) {
    synchronized (paramDesktopPrivacyForegroundDelivery.monitor) {
      if (!paramDesktopPrivacyForegroundDelivery.closed) {
        if (paramDesktopPrivacyForegroundDelivery.pendingInactive) {
          paramDesktopPrivacyForegroundDelivery.pendingInactive = false;
          paramDesktopPrivacyForegroundDelivery.changed.invoke(Boolean.FALSE);
        } 
        if (!paramDesktopPrivacyForegroundDelivery.failed && paramBoolean && paramLong == paramDesktopPrivacyForegroundDelivery.order)
          paramDesktopPrivacyForegroundDelivery.changed.invoke(Boolean.TRUE); 
      } 
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivacyForegroundDelivery.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */