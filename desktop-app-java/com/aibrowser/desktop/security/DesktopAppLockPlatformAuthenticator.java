package com.aibrowser.desktop.security;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\002\b\002\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\016\020\b\032\0020\tH@¢\006\002\020\nJ\026\020\013\032\0020\t2\006\020\f\032\0020\rH@¢\006\002\020\016R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;", "", "platform", "Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;)V", "available", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "operation", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
final class DesktopAppLockPlatformAuthenticator {
  private final DesktopPlatformQuickUnlock platform;
  
  private final DesktopAppLockMonotonicClock monotonicClock;
  
  public DesktopAppLockPlatformAuthenticator(DesktopPlatformQuickUnlock paramDesktopPlatformQuickUnlock, DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock) {
    this.platform = paramDesktopPlatformQuickUnlock;
    this.monotonicClock = paramDesktopAppLockMonotonicClock;
  }
  
  public final Object available(Continuation<? super Boolean> paramContinuation) {
    boolean bool;
    DesktopAppLockPlatformAuthenticator$available$1 desktopAppLockPlatformAuthenticator$available$1;
    if (paramContinuation instanceof DesktopAppLockPlatformAuthenticator$available$1 && ((desktopAppLockPlatformAuthenticator$available$1 = (DesktopAppLockPlatformAuthenticator$available$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopAppLockPlatformAuthenticator$available$1.label -= Integer.MIN_VALUE;
    } else {
      desktopAppLockPlatformAuthenticator$available$1 = new DesktopAppLockPlatformAuthenticator$available$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopAppLockPlatformAuthenticator$available$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopAppLockPlatformAuthenticator$available$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        try {
          desktopAppLockPlatformAuthenticator$available$1.label = 1;
          if (TimeoutKt.withTimeoutOrNull(60000L, new DesktopAppLockPlatformAuthenticator$available$2(null), (Continuation)desktopAppLockPlatformAuthenticator$available$1) == object2)
            return object2; 
          bool = Intrinsics.areEqual(TimeoutKt.withTimeoutOrNull(60000L, new DesktopAppLockPlatformAuthenticator$available$2(null), (Continuation)desktopAppLockPlatformAuthenticator$available$1), Boxing.boxBoolean(true));
        } catch (CancellationException cancellationException) {
          throw object1 = null;
        } catch (Exception exception) {
          bool = false;
        } 
        return Boxing.boxBoolean(bool);
      case 1:
        ResultKt.throwOnFailure(bool);
        bool = Intrinsics.areEqual(bool, Boxing.boxBoolean(true));
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Object authenticate(DesktopAppLockPlatformOperation paramDesktopAppLockPlatformOperation, Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator$authenticate$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator$authenticate$1
    //   11: dup
    //   12: astore #4
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #4
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator$authenticate$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 314, 0 -> 92, 1 -> 122, 2 -> 218
    //   92: aload_3
    //   93: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   96: aload_0
    //   97: aload #4
    //   99: dup
    //   100: aload_1
    //   101: putfield L$0 : Ljava/lang/Object;
    //   104: aload #4
    //   106: iconst_1
    //   107: putfield label : I
    //   110: invokevirtual available : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   113: dup
    //   114: aload #5
    //   116: if_acmpne -> 136
    //   119: aload #5
    //   121: areturn
    //   122: aload #4
    //   124: getfield L$0 : Ljava/lang/Object;
    //   127: checkcast com/aibrowser/desktop/security/DesktopAppLockPlatformOperation
    //   130: astore_1
    //   131: aload_3
    //   132: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   135: aload_3
    //   136: checkcast java/lang/Boolean
    //   139: invokevirtual booleanValue : ()Z
    //   142: ifne -> 150
    //   145: iconst_0
    //   146: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   149: areturn
    //   150: new com/aibrowser/desktop/security/DesktopAppLockPlatformRequest
    //   153: dup
    //   154: aload_1
    //   155: aload_0
    //   156: getfield monotonicClock : Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;
    //   159: invokeinterface nowMillis : ()J
    //   164: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;J)V
    //   167: astore_2
    //   168: ldc2_w 60000
    //   171: new com/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator$authenticate$result$1
    //   174: dup
    //   175: aload_0
    //   176: aload_2
    //   177: aconst_null
    //   178: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;Lkotlin/coroutines/Continuation;)V
    //   181: checkcast kotlin/jvm/functions/Function2
    //   184: aload #4
    //   186: dup
    //   187: aload_1
    //   188: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   191: putfield L$0 : Ljava/lang/Object;
    //   194: aload #4
    //   196: aload_2
    //   197: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;
    //   200: aload #4
    //   202: iconst_2
    //   203: putfield label : I
    //   206: invokestatic withTimeoutOrNull : (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   209: dup
    //   210: aload #5
    //   212: if_acmpne -> 241
    //   215: aload #5
    //   217: areturn
    //   218: aload #4
    //   220: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;
    //   223: checkcast com/aibrowser/desktop/security/DesktopAppLockPlatformRequest
    //   226: astore_2
    //   227: aload #4
    //   229: getfield L$0 : Ljava/lang/Object;
    //   232: checkcast com/aibrowser/desktop/security/DesktopAppLockPlatformOperation
    //   235: pop
    //   236: aload_3
    //   237: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   240: aload_3
    //   241: checkcast com/aibrowser/desktop/security/DesktopPlatformAuthentication
    //   244: dup
    //   245: ifnonnull -> 255
    //   248: pop
    //   249: getstatic com/aibrowser/desktop/security/DesktopPlatformAuthentication$Unavailable.INSTANCE : Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Unavailable;
    //   252: checkcast com/aibrowser/desktop/security/DesktopPlatformAuthentication
    //   255: astore_1
    //   256: goto -> 270
    //   259: dup
    //   260: astore_1
    //   261: athrow
    //   262: pop
    //   263: getstatic com/aibrowser/desktop/security/DesktopPlatformAuthentication$Failed.INSTANCE : Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Failed;
    //   266: checkcast com/aibrowser/desktop/security/DesktopPlatformAuthentication
    //   269: astore_1
    //   270: aload_1
    //   271: astore_1
    //   272: aload_2
    //   273: aload_1
    //   274: aload_0
    //   275: getfield monotonicClock : Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;
    //   278: invokeinterface nowMillis : ()J
    //   283: invokevirtual consume$AI_Browser_desktop_app : (Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;J)Z
    //   286: istore_1
    //   287: aload_2
    //   288: invokevirtual close$AI_Browser_desktop_app : ()V
    //   291: goto -> 301
    //   294: astore_1
    //   295: aload_2
    //   296: invokevirtual close$AI_Browser_desktop_app : ()V
    //   299: aload_1
    //   300: athrow
    //   301: iload_1
    //   302: ifeq -> 309
    //   305: iconst_1
    //   306: goto -> 310
    //   309: iconst_0
    //   310: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   313: areturn
    //   314: new java/lang/IllegalStateException
    //   317: dup
    //   318: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   320: invokespecial <init> : (Ljava/lang/String;)V
    //   323: athrow
    // Exception table:
    //   from	to	target	type
    //   168	209	259	java/util/concurrent/CancellationException
    //   168	209	262	java/lang/Exception
    //   168	209	294	finally
    //   236	256	259	java/util/concurrent/CancellationException
    //   236	256	262	java/lang/Exception
    //   236	287	294	finally
  }
  
  @DebugMetadata(f = "AI", l = {364, 368}, nl = {365, 369}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$1"}, n = {"operation", "operation", "request"}, m = "authenticate", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockPlatformAuthenticator$authenticate$1 extends ContinuationImpl {
    Object L$0;
    
    DesktopAppLockPlatformRequest L$1$5f790d9c;
    
    int label;
    
    DesktopAppLockPlatformAuthenticator$authenticate$1(Continuation<? super DesktopAppLockPlatformAuthenticator$authenticate$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockPlatformAuthenticator.this.authenticate(null, (Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {368}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator$authenticate$result$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockPlatformAuthenticator$authenticate$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopPlatformAuthentication>, Object> {
    private int label;
    
    DesktopAppLockPlatformAuthenticator$authenticate$result$1(DesktopAppLockPlatformRequest param1DesktopAppLockPlatformRequest, Continuation<? super DesktopAppLockPlatformAuthenticator$authenticate$result$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (DesktopAppLockPlatformAuthenticator.this.platform.authenticate(this.$request, (Continuation<? super DesktopPlatformAuthentication>)this) == object) ? object : DesktopAppLockPlatformAuthenticator.this.platform.authenticate(this.$request, (Continuation<? super DesktopPlatformAuthentication>)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockPlatformAuthenticator$authenticate$result$1(this.$request, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {356}, nl = {357}, i = {}, s = {}, n = {}, m = "available", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockPlatformAuthenticator$available$1 extends ContinuationImpl {
    int label;
    
    DesktopAppLockPlatformAuthenticator$available$1(Continuation<? super DesktopAppLockPlatformAuthenticator$available$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockPlatformAuthenticator.this.available((Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {356}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockPlatformAuthenticator$available$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockPlatformAuthenticator$available$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private int label;
    
    DesktopAppLockPlatformAuthenticator$available$2(Continuation<? super DesktopAppLockPlatformAuthenticator$available$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (DesktopAppLockPlatformAuthenticator.this.platform.isAvailable((Continuation<? super Boolean>)this) == object) ? object : DesktopAppLockPlatformAuthenticator.this.platform.isAvailable((Continuation<? super Boolean>)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockPlatformAuthenticator$available$2((Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPlatformAuthenticator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */