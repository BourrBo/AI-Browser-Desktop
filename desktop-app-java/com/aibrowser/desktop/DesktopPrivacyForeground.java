package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\020\002\n\002\b\r\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002Bg\022\006\020\003\032\0020\004\022\022\020\005\032\016\022\004\022\0020\004\022\004\022\0020\0070\006\022(\020\b\032$\022\026\022\024\022\004\022\0020\004\022\004\022\0020\004\022\004\022\0020\n0\t\022\b\022\0060\001j\002`\0020\006\022\030\020\013\032\024\022\004\022\0020\007\022\004\022\0020\004\022\004\022\0020\n0\t¢\006\004\b\f\020\rJ\006\020\022\032\0020\nJ\026\020\023\032\0020\n2\006\020\024\032\0020\0042\006\020\025\032\0020\004J\b\020\026\032\0020\nH\026R\016\020\003\032\0020\004X\004¢\006\002\n\000R\032\020\005\032\016\022\004\022\0020\004\022\004\022\0020\0070\006X\004¢\006\002\n\000R0\020\b\032$\022\026\022\024\022\004\022\0020\004\022\004\022\0020\004\022\004\022\0020\n0\t\022\b\022\0060\001j\002`\0020\006X\004¢\006\002\n\000R \020\013\032\024\022\004\022\0020\007\022\004\022\0020\004\022\004\022\0020\n0\tX\004¢\006\002\n\000R\026\020\016\032\n\030\0010\001j\004\030\001`\002X\016¢\006\002\n\000R\016\020\017\032\0020\007X\016¢\006\002\n\000R\016\020\020\032\0020\007X\016¢\006\002\n\000R\016\020\021\032\0020\004X\016¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\000¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivacyForeground;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "root", "", "rendererOwns", "Lkotlin/Function1;", "", "observe", "Lkotlin/Function2;", "", "changed", "<init>", "(JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "registration", "started", "closed", "order", "start", "accept", "hwnd", "sequence", "close", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivacyForeground implements AutoCloseable {
  private final long root;
  
  private final Function1<Long, Boolean> rendererOwns;
  
  private final Function1<Function2<? super Long, ? super Long, Unit>, AutoCloseable> observe;
  
  private final Function2<Boolean, Long, Unit> changed;
  
  private AutoCloseable registration;
  
  private boolean started;
  
  private boolean closed;
  
  private long order;
  
  public DesktopPrivacyForeground(long paramLong, Function1<? super Long, Boolean> paramFunction1, Function1<? super Function2<? super Long, ? super Long, Unit>, ? extends AutoCloseable> paramFunction11, Function2<? super Boolean, ? super Long, Unit> paramFunction2) {
    this.root = paramLong;
    this.rendererOwns = (Function1)paramFunction1;
    this.observe = (Function1)paramFunction11;
    this.changed = (Function2)paramFunction2;
    this.order = Long.MIN_VALUE;
  }
  
  public final synchronized void start() {
    if (this.started || this.closed)
      return; 
    this.started = true;
    this.registration = (AutoCloseable)this.observe.invoke(new DesktopPrivacyForeground$start$1(this));
  }
  
  public final synchronized void accept(long paramLong1, long paramLong2) {
    // Byte code:
    //   0: aload_0
    //   1: getfield closed : Z
    //   4: ifne -> 16
    //   7: lload_3
    //   8: aload_0
    //   9: getfield order : J
    //   12: lcmp
    //   13: ifgt -> 17
    //   16: return
    //   17: aload_0
    //   18: lload_3
    //   19: putfield order : J
    //   22: aload_0
    //   23: getfield changed : Lkotlin/jvm/functions/Function2;
    //   26: lload_1
    //   27: lconst_0
    //   28: lcmp
    //   29: ifeq -> 141
    //   32: lload_1
    //   33: aload_0
    //   34: getfield root : J
    //   37: lcmp
    //   38: ifeq -> 137
    //   41: aload_0
    //   42: astore #5
    //   44: astore #7
    //   46: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   49: pop
    //   50: aload #5
    //   52: checkcast com/aibrowser/desktop/DesktopPrivacyForeground
    //   55: dup
    //   56: astore #6
    //   58: getfield rendererOwns : Lkotlin/jvm/functions/Function1;
    //   61: lload_1
    //   62: invokestatic valueOf : (J)Ljava/lang/Long;
    //   65: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   70: checkcast java/lang/Boolean
    //   73: invokevirtual booleanValue : ()Z
    //   76: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   79: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   82: astore #6
    //   84: goto -> 101
    //   87: astore_1
    //   88: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   91: pop
    //   92: aload_1
    //   93: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   96: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   99: astore #6
    //   101: aload #6
    //   103: aload #7
    //   105: swap
    //   106: astore #5
    //   108: getstatic java/lang/Boolean.FALSE : Ljava/lang/Boolean;
    //   111: astore #6
    //   113: aload #5
    //   115: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   118: ifeq -> 126
    //   121: aload #6
    //   123: goto -> 128
    //   126: aload #5
    //   128: checkcast java/lang/Boolean
    //   131: invokevirtual booleanValue : ()Z
    //   134: ifeq -> 141
    //   137: iconst_1
    //   138: goto -> 142
    //   141: iconst_0
    //   142: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   145: lload_3
    //   146: invokestatic valueOf : (J)Ljava/lang/Long;
    //   149: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   154: pop
    //   155: return
    // Exception table:
    //   from	to	target	type
    //   46	84	87	java/lang/Throwable
  }
  
  public final synchronized void close() {
    if (this.closed)
      return; 
    this.closed = true;
    if (this.registration != null) {
      this.registration.close();
    } else {
    
    } 
    this.registration = null;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivacyForeground.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */