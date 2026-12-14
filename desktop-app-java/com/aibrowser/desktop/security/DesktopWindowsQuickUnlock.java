package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\0002\0020\001B\031\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005¢\006\004\b\006\020\007J\016\020\b\032\0020\tH@¢\006\002\020\nJ\026\020\013\032\0020\f2\006\020\r\032\0020\016H@¢\006\002\020\017J\030\020\020\032\0020\0212\006\020\022\032\0020\023H@¢\006\004\b\024\020\025R\016\020\002\032\0020\003X\004¢\006\002\n\000R\020\020\004\032\004\030\0010\005X\004¢\006\002\n\000Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\000¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsQuickUnlock;", "Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "helper", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;", "dialogs", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;)V", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "request", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchange", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "purpose", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "exchange$AI_Browser_desktop_app", "(Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWindowsQuickUnlock implements DesktopPlatformQuickUnlock {
  private final DesktopWindowsVerificationHelper helper;
  
  private final DesktopOwnedDialogGuard dialogs;
  
  @JvmField
  public static final int $stable = DesktopOwnedDialogGuard.$stable;
  
  public DesktopWindowsQuickUnlock(DesktopWindowsVerificationHelper paramDesktopWindowsVerificationHelper, DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard) {
    this.helper = paramDesktopWindowsVerificationHelper;
    this.dialogs = paramDesktopOwnedDialogGuard;
  }
  
  public final Object isAvailable(Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/security/DesktopWindowsQuickUnlock$isAvailable$1
    //   4: ifeq -> 36
    //   7: aload_1
    //   8: checkcast com/aibrowser/desktop/security/DesktopWindowsQuickUnlock$isAvailable$1
    //   11: dup
    //   12: astore_2
    //   13: getfield label : I
    //   16: ldc -2147483648
    //   18: iand
    //   19: ifeq -> 36
    //   22: aload_2
    //   23: dup
    //   24: getfield label : I
    //   27: ldc -2147483648
    //   29: isub
    //   30: putfield label : I
    //   33: goto -> 46
    //   36: new com/aibrowser/desktop/security/DesktopWindowsQuickUnlock$isAvailable$1
    //   39: dup
    //   40: aload_0
    //   41: aload_1
    //   42: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopWindowsQuickUnlock;Lkotlin/coroutines/Continuation;)V
    //   45: astore_2
    //   46: aload_2
    //   47: getfield result : Ljava/lang/Object;
    //   50: astore_1
    //   51: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   54: astore_3
    //   55: aload_2
    //   56: getfield label : I
    //   59: tableswitch default -> 124, 0 -> 80, 1 -> 104
    //   80: aload_1
    //   81: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   84: aload_0
    //   85: getstatic com/aibrowser/desktop/security/DesktopWindowsVerificationPurpose.AVAILABILITY : Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;
    //   88: aload_2
    //   89: dup
    //   90: iconst_1
    //   91: putfield label : I
    //   94: invokevirtual exchange$AI_Browser_desktop_app : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   97: dup
    //   98: aload_3
    //   99: if_acmpne -> 109
    //   102: aload_3
    //   103: areturn
    //   104: aload_1
    //   105: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   108: aload_1
    //   109: getstatic com/aibrowser/desktop/security/WindowsVerificationResult.VERIFIED : Lcom/aibrowser/desktop/security/WindowsVerificationResult;
    //   112: if_acmpne -> 119
    //   115: iconst_1
    //   116: goto -> 120
    //   119: iconst_0
    //   120: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   123: areturn
    //   124: new java/lang/IllegalStateException
    //   127: dup
    //   128: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   130: invokespecial <init> : (Ljava/lang/String;)V
    //   133: athrow
  }
  
  public final Object authenticate(DesktopAppLockPlatformRequest paramDesktopAppLockPlatformRequest, Continuation<? super DesktopPlatformAuthentication> paramContinuation) {
    DesktopWindowsQuickUnlock$authenticate$1 desktopWindowsQuickUnlock$authenticate$1;
    if (paramContinuation instanceof DesktopWindowsQuickUnlock$authenticate$1 && ((desktopWindowsQuickUnlock$authenticate$1 = (DesktopWindowsQuickUnlock$authenticate$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopWindowsQuickUnlock$authenticate$1.label -= Integer.MIN_VALUE;
    } else {
      desktopWindowsQuickUnlock$authenticate$1 = new DesktopWindowsQuickUnlock$authenticate$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopWindowsQuickUnlock$authenticate$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopWindowsQuickUnlock$authenticate$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        desktopWindowsQuickUnlock$authenticate$1.L$0$5f790d9c = paramDesktopAppLockPlatformRequest;
        desktopWindowsQuickUnlock$authenticate$1.label = 1;
        if (exchange$AI_Browser_desktop_app((paramDesktopAppLockPlatformRequest.getOperation() == DesktopAppLockPlatformOperation.LEGACY_SETUP) ? DesktopWindowsVerificationPurpose.LEGACY_SETUP : DesktopWindowsVerificationPurpose.BROWSER_UNLOCK, (Continuation<? super WindowsVerificationResult>)desktopWindowsQuickUnlock$authenticate$1) == object2)
          return object2; 
        switch (WhenMappings.$EnumSwitchMapping$0[((WindowsVerificationResult)exchange$AI_Browser_desktop_app((paramDesktopAppLockPlatformRequest.getOperation() == DesktopAppLockPlatformOperation.LEGACY_SETUP) ? DesktopWindowsVerificationPurpose.LEGACY_SETUP : DesktopWindowsVerificationPurpose.BROWSER_UNLOCK, (Continuation<? super WindowsVerificationResult>)desktopWindowsQuickUnlock$authenticate$1)).ordinal()]) {
          case 1:
            paramDesktopAppLockPlatformRequest = paramDesktopAppLockPlatformRequest;
            return new DesktopPlatformAuthentication.Authorized(paramDesktopAppLockPlatformRequest);
          case 2:
            return DesktopPlatformAuthentication.Canceled.INSTANCE;
          case 3:
            return DesktopPlatformAuthentication.Unavailable.INSTANCE;
          case 4:
            return DesktopPlatformAuthentication.Failed.INSTANCE;
        } 
        throw new NoWhenBranchMatchedException();
      case 1:
        paramDesktopAppLockPlatformRequest = desktopWindowsQuickUnlock$authenticate$1.L$0$5f790d9c;
        ResultKt.throwOnFailure(object1);
        switch (WhenMappings.$EnumSwitchMapping$0[((WindowsVerificationResult)object1).ordinal()]) {
          case 1:
            paramDesktopAppLockPlatformRequest = paramDesktopAppLockPlatformRequest;
            return new DesktopPlatformAuthentication.Authorized(paramDesktopAppLockPlatformRequest);
          case 2:
            return DesktopPlatformAuthentication.Canceled.INSTANCE;
          case 3:
            return DesktopPlatformAuthentication.Unavailable.INSTANCE;
          case 4:
            return DesktopPlatformAuthentication.Failed.INSTANCE;
        } 
        throw new NoWhenBranchMatchedException();
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Object exchange$AI_Browser_desktop_app(DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, Continuation<? super WindowsVerificationResult> paramContinuation) {
    DesktopWindowsQuickUnlock$exchange$1 desktopWindowsQuickUnlock$exchange$1;
    if (paramContinuation instanceof DesktopWindowsQuickUnlock$exchange$1 && ((desktopWindowsQuickUnlock$exchange$1 = (DesktopWindowsQuickUnlock$exchange$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopWindowsQuickUnlock$exchange$1.label -= Integer.MIN_VALUE;
    } else {
      desktopWindowsQuickUnlock$exchange$1 = new DesktopWindowsQuickUnlock$exchange$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopWindowsQuickUnlock$exchange$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopWindowsQuickUnlock$exchange$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        desktopWindowsQuickUnlock$exchange$1.L$0 = SpillingKt.nullOutSpilledVariable(paramDesktopWindowsVerificationPurpose);
        desktopWindowsQuickUnlock$exchange$1.label = 1;
        if (TimeoutKt.withTimeoutOrNull(60000L, new DesktopWindowsQuickUnlock$exchange$2(this, null), (Continuation)desktopWindowsQuickUnlock$exchange$1) == object2)
          return object2; 
        if ((WindowsVerificationResult)TimeoutKt.withTimeoutOrNull(60000L, new DesktopWindowsQuickUnlock$exchange$2(this, null), (Continuation)desktopWindowsQuickUnlock$exchange$1) == null)
          (WindowsVerificationResult)TimeoutKt.withTimeoutOrNull(60000L, new DesktopWindowsQuickUnlock$exchange$2(this, null), (Continuation)desktopWindowsQuickUnlock$exchange$1); 
        return WindowsVerificationResult.FAILED;
      case 1:
        (DesktopWindowsVerificationPurpose)desktopWindowsQuickUnlock$exchange$1.L$0;
        ResultKt.throwOnFailure(object1);
        if ((WindowsVerificationResult)object1 == null)
          (WindowsVerificationResult)object1; 
        return WindowsVerificationResult.FAILED;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  @DebugMetadata(f = "AI", l = {30}, nl = {29}, i = {0}, s = {"L$0"}, n = {"request"}, m = "authenticate", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopWindowsQuickUnlock$authenticate$1 extends ContinuationImpl {
    DesktopAppLockPlatformRequest L$0$5f790d9c;
    
    int label;
    
    DesktopWindowsQuickUnlock$authenticate$1(Continuation<? super DesktopWindowsQuickUnlock$authenticate$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopWindowsQuickUnlock.this.authenticate(null, (Continuation<? super DesktopPlatformAuthentication>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {45}, nl = {86}, i = {0}, s = {"L$0"}, n = {"purpose"}, m = "exchange$AI_Browser_desktop_app", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopWindowsQuickUnlock$exchange$1 extends ContinuationImpl {
    Object L$0;
    
    int label;
    
    DesktopWindowsQuickUnlock$exchange$1(Continuation<? super DesktopWindowsQuickUnlock$exchange$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopWindowsQuickUnlock.this.exchange$AI_Browser_desktop_app(null, (Continuation<? super WindowsVerificationResult>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {89}, nl = {89}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock$exchange$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\004\030\0010\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopWindowsQuickUnlock$exchange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WindowsVerificationResult>, Object> {
    private DesktopWindowsVerificationPurpose L$0$5f790d9c;
    
    private DesktopWindowsQuickUnlock L$1$5f790d9c;
    
    private int label;
    
    DesktopWindowsQuickUnlock$exchange$2(DesktopWindowsQuickUnlock param1DesktopWindowsQuickUnlock, Continuation<? super DesktopWindowsQuickUnlock$exchange$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      DesktopWindowsQuickUnlock desktopWindowsQuickUnlock;
      Continuation continuation;
      CancellableContinuationImpl cancellableContinuationImpl;
      CancellableContinuation<? super WindowsVerificationResult> cancellableContinuation;
      AutoCloseable autoCloseable;
      Object object1;
      Ref.BooleanRef booleanRef;
      Ref.ObjectRef<AutoCloseable> objectRef;
      Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          param1Object = this.$purpose;
          desktopWindowsQuickUnlock = DesktopWindowsQuickUnlock.this;
          this.L$0$5f790d9c = (DesktopWindowsVerificationPurpose)param1Object;
          this.L$1$5f790d9c = desktopWindowsQuickUnlock;
          this.label = 1;
          continuation = (Continuation)this;
          (cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1)).initCancellability();
          cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
          desktopWindowsQuickUnlock.dialogs;
          autoCloseable = (param1Object == DesktopWindowsVerificationPurpose.AVAILABILITY) ? null : ((desktopWindowsQuickUnlock.dialogs != null) ? desktopWindowsQuickUnlock.dialogs.acquire() : null);
          object1 = new Object();
          booleanRef = new Ref.BooleanRef();
          objectRef = new Ref.ObjectRef();
          cancellableContinuation.invokeOnCancellation(new DesktopWindowsQuickUnlock$exchange$2$1$1(object1, autoCloseable, cancellableContinuation, booleanRef, objectRef));
          try {
            synchronized (object1) {
              boolean bool = booleanRef.element;
            } 
            if (!bool) {
              AutoCloseable autoCloseable1 = desktopWindowsQuickUnlock.helper.start((DesktopWindowsVerificationPurpose)param1Object, new DesktopWindowsQuickUnlock$exchange$2$1$opened$1(object1, autoCloseable, cancellableContinuation, booleanRef, objectRef));
              synchronized (object1) {
                objectRef.element = autoCloseable1;
                boolean bool1 = booleanRef.element ? true : false;
              } 
              boolean bool;
              if (bool = bool1)
                try {
                  autoCloseable1.close();
                } catch (Exception exception) {} 
            } 
          } catch (Exception exception) {
            invokeSuspend$lambda$0$finish(object1, autoCloseable, cancellableContinuation, booleanRef, objectRef, WindowsVerificationResult.FAILED, true);
          } 
          if (cancellableContinuationImpl.getResult() == IntrinsicsKt.getCOROUTINE_SUSPENDED())
            DebugProbesKt.probeCoroutineSuspended((Continuation)this); 
          return (cancellableContinuationImpl.getResult() == object2) ? object2 : cancellableContinuationImpl.getResult();
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopWindowsQuickUnlock$exchange$2(DesktopWindowsQuickUnlock.this, (Continuation)param1Continuation);
    }
    
    private static final void invokeSuspend$lambda$0$finish(Object param1Object, AutoCloseable param1AutoCloseable, CancellableContinuation<? super WindowsVerificationResult> param1CancellableContinuation, Ref.BooleanRef param1BooleanRef, Ref.ObjectRef<AutoCloseable> param1ObjectRef, WindowsVerificationResult param1WindowsVerificationResult, boolean param1Boolean) {
      synchronized (param1Object) {
        if (param1BooleanRef.element)
          return; 
        param1BooleanRef.element = true;
        Object object;
        (AutoCloseable)(object = param1ObjectRef.element);
        param1ObjectRef.element = null;
        object = object;
      } 
      param1Object = object;
      try {
        if (param1Object != null) {
          param1Object.close();
        } else {
        
        } 
      } catch (Exception exception) {
      
      } finally {
        if (param1AutoCloseable != null) {
          param1AutoCloseable.close();
        } else {
        
        } 
      } 
      if (param1Boolean) {
        param1Object = param1CancellableContinuation;
        if (param1WindowsVerificationResult == null);
        WindowsVerificationResult windowsVerificationResult = WindowsVerificationResult.FAILED;
        param1Object.resumeWith(Result.constructor-impl(windowsVerificationResult));
      } 
    }
  }
  
  @DebugMetadata(f = "AI", l = {28}, nl = {-1}, i = {}, s = {}, n = {}, m = "isAvailable", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopWindowsQuickUnlock$isAvailable$1 extends ContinuationImpl {
    int label;
    
    DesktopWindowsQuickUnlock$isAvailable$1(Continuation<? super DesktopWindowsQuickUnlock$isAvailable$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopWindowsQuickUnlock.this.isAvailable((Continuation<? super Boolean>)this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsQuickUnlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */