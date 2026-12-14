package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {89}, nl = {89}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopWindowsQuickUnlock$exchange$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\004\030\0010\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopWindowsQuickUnlock$exchange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WindowsVerificationResult>, Object> {
  private DesktopWindowsVerificationPurpose L$0$5f790d9c;
  
  private DesktopWindowsQuickUnlock L$1$5f790d9c;
  
  private int label;
  
  DesktopWindowsQuickUnlock$exchange$2(DesktopWindowsQuickUnlock paramDesktopWindowsQuickUnlock, Continuation<? super DesktopWindowsQuickUnlock$exchange$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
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
        ResultKt.throwOnFailure(paramObject);
        paramObject = this.$purpose;
        desktopWindowsQuickUnlock = DesktopWindowsQuickUnlock.this;
        this.L$0$5f790d9c = (DesktopWindowsVerificationPurpose)paramObject;
        this.L$1$5f790d9c = desktopWindowsQuickUnlock;
        this.label = 1;
        continuation = (Continuation)this;
        (cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1)).initCancellability();
        cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
        DesktopWindowsQuickUnlock.access$getDialogs$p(desktopWindowsQuickUnlock);
        autoCloseable = (paramObject == DesktopWindowsVerificationPurpose.AVAILABILITY) ? null : ((DesktopWindowsQuickUnlock.access$getDialogs$p(desktopWindowsQuickUnlock) != null) ? DesktopWindowsQuickUnlock.access$getDialogs$p(desktopWindowsQuickUnlock).acquire() : null);
        object1 = new Object();
        booleanRef = new Ref.BooleanRef();
        objectRef = new Ref.ObjectRef();
        cancellableContinuation.invokeOnCancellation(new DesktopWindowsQuickUnlock$exchange$2$1$1(object1, autoCloseable, cancellableContinuation, booleanRef, objectRef));
        try {
          synchronized (object1) {
            boolean bool = booleanRef.element;
          } 
          if (!bool) {
            AutoCloseable autoCloseable1 = DesktopWindowsQuickUnlock.access$getHelper$p(desktopWindowsQuickUnlock).start((DesktopWindowsVerificationPurpose)paramObject, new DesktopWindowsQuickUnlock$exchange$2$1$opened$1(object1, autoCloseable, cancellableContinuation, booleanRef, objectRef));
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
        ResultKt.throwOnFailure(paramObject);
        return paramObject;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopWindowsQuickUnlock$exchange$2(DesktopWindowsQuickUnlock.this, (Continuation)paramContinuation);
  }
  
  private static final void invokeSuspend$lambda$0$finish(Object paramObject, AutoCloseable paramAutoCloseable, CancellableContinuation<? super WindowsVerificationResult> paramCancellableContinuation, Ref.BooleanRef paramBooleanRef, Ref.ObjectRef<AutoCloseable> paramObjectRef, WindowsVerificationResult paramWindowsVerificationResult, boolean paramBoolean) {
    synchronized (paramObject) {
      if (paramBooleanRef.element)
        return; 
      paramBooleanRef.element = true;
      Object object;
      (AutoCloseable)(object = paramObjectRef.element);
      paramObjectRef.element = null;
      object = object;
    } 
    paramObject = object;
    try {
      if (paramObject != null) {
        paramObject.close();
      } else {
      
      } 
    } catch (Exception exception) {
    
    } finally {
      if (paramAutoCloseable != null) {
        paramAutoCloseable.close();
      } else {
      
      } 
    } 
    if (paramBoolean) {
      paramObject = paramCancellableContinuation;
      if (paramWindowsVerificationResult == null);
      WindowsVerificationResult windowsVerificationResult = WindowsVerificationResult.FAILED;
      paramObject.resumeWith(Result.constructor-impl(windowsVerificationResult));
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsQuickUnlock$exchange$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */