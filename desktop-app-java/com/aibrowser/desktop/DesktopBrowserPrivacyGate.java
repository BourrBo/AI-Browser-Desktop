package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockCoordinator;
import com.aibrowser.desktop.security.DesktopAppLockState;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000R\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\b\005\n\002\020\t\n\002\b\005\n\002\030\002\n\002\b\005\n\002\020\002\n\002\b\016\n\002\030\002\n\000\b\001\030\0002\0060\001j\002`\002B\037\022\006\020\003\032\0020\004\022\006\020\005\032\0020\006\022\006\020\007\032\0020\b¢\006\004\b\t\020\nJ\016\020 \032\0020!H@¢\006\002\020\"J\006\020#\032\0020!J\b\020$\032\0020!H\002J\b\020%\032\0020!H\002J\036\020&\032\0020!2\006\020\022\032\0020\r2\006\020\023\032\0020\r2\006\020\024\032\0020\025J\006\020'\032\0020!J\006\020(\032\0020!J\006\020)\032\0020!J\016\020*\032\0020\rH@¢\006\002\020\"J\b\020+\032\0020!H\026J\b\020,\032\0020\rH\002J\b\020-\032\0020\rH\002J\b\020.\032\0020!H\002R\016\020\003\032\0020\004X\004¢\006\002\n\000R\016\020\005\032\0020\006X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\024\020\013\032\b\022\004\022\0020\r0\fX\004¢\006\002\n\000R\027\020\016\032\b\022\004\022\0020\r0\017¢\006\b\n\000\032\004\b\020\020\021R\016\020\022\032\0020\rX\016¢\006\002\n\000R\016\020\023\032\0020\rX\016¢\006\002\n\000R\016\020\024\032\0020\025X\016¢\006\002\n\000R\016\020\026\032\0020\rX\016¢\006\002\n\000R\016\020\027\032\0020\rX\016¢\006\002\n\000R\016\020\030\032\0020\rX\016¢\006\002\n\000R\016\020\031\032\0020\rX\016¢\006\002\n\000R\020\020\032\032\004\030\0010\033X\016¢\006\002\n\000R\020\020\034\032\004\030\0010\033X\016¢\006\002\n\000R\016\020\035\032\0020\rX\016¢\006\002\n\000R\020\020\036\032\004\030\0010\033X\016¢\006\002\n\000R\016\020\037\032\0020\025X\016¢\006\002\n\000Ê\001\f\b0\022\b\b1\022\004\b\003\020\000¨\006/"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "coordinator", "Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;", "browser", "Lcom/aibrowser/desktop/DesktopPrivacyTarget;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/DesktopPrivacyTarget;Lkotlinx/coroutines/CoroutineScope;)V", "mutableRevealed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "revealed", "Lkotlinx/coroutines/flow/StateFlow;", "getRevealed", "()Lkotlinx/coroutines/flow/StateFlow;", "active", "visible", "order", "", "closed", "attempted", "retryRequiresSignal", "ready", "initialization", "Lkotlinx/coroutines/Job;", "observation", "resuming", "recovery", "admissionEpoch", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reconcile", "startInitializationIfReady", "startResumeIfReady", "onWindowState", "lockNow", "prepareForLockOperation", "requestReset", "closeAndJoin", "close", "authorized", "hasShellAuthority", "shield", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserPrivacyGate implements AutoCloseable {
  private final DesktopAppLockCoordinator coordinator;
  
  private final DesktopPrivacyTarget browser;
  
  private final CoroutineScope scope;
  
  private final MutableStateFlow<Boolean> mutableRevealed;
  
  private final StateFlow<Boolean> revealed;
  
  private boolean active;
  
  private boolean visible;
  
  private long order;
  
  private boolean closed;
  
  private boolean attempted;
  
  private boolean retryRequiresSignal;
  
  private boolean ready;
  
  private Job initialization;
  
  private Job observation;
  
  private boolean resuming;
  
  private Job recovery;
  
  private long admissionEpoch;
  
  public DesktopBrowserPrivacyGate(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, DesktopPrivacyTarget paramDesktopPrivacyTarget, CoroutineScope paramCoroutineScope) {
    this.coordinator = paramDesktopAppLockCoordinator;
    this.browser = paramDesktopPrivacyTarget;
    this.scope = paramCoroutineScope;
    this.mutableRevealed = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    this.revealed = (StateFlow<Boolean>)this.mutableRevealed;
    this.active = true;
    this.visible = true;
    this.order = Long.MIN_VALUE;
    this.browser.setPrivacyShielded(true);
    this.admissionEpoch = this.browser.getPrivacyEpoch();
  }
  
  public final StateFlow<Boolean> getRevealed() {
    return this.revealed;
  }
  
  public final Object start(Continuation<? super Unit> paramContinuation) {
    DesktopBrowserPrivacyGate$start$1 desktopBrowserPrivacyGate$start$1;
    if (paramContinuation instanceof DesktopBrowserPrivacyGate$start$1 && ((desktopBrowserPrivacyGate$start$1 = (DesktopBrowserPrivacyGate$start$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopBrowserPrivacyGate$start$1.label -= Integer.MIN_VALUE;
    } else {
      desktopBrowserPrivacyGate$start$1 = new DesktopBrowserPrivacyGate$start$1((Continuation)paramContinuation);
    } 
    object1 = desktopBrowserPrivacyGate$start$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopBrowserPrivacyGate$start$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        if (this.observation == null)
          this.observation = BuildersKt.launch$default(this.scope, null, null, new DesktopBrowserPrivacyGate$start$2(null), 3, null); 
        try {
          desktopBrowserPrivacyGate$start$1.label = 1;
          if (this.coordinator.start$72b156b5(desktopBrowserPrivacyGate$start$1) == object2)
            return object2; 
          reconcile();
        } catch (CancellationException object1) {
          shield();
          throw object1;
        } 
        return Unit.INSTANCE;
      case 1:
        ResultKt.throwOnFailure(object1);
        reconcile();
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final void reconcile() {
    if (!hasShellAuthority()) {
      this.mutableRevealed.setValue(Boolean.FALSE);
      this.retryRequiresSignal = false;
      return;
    } 
    if (!authorized()) {
      this.mutableRevealed.setValue(Boolean.FALSE);
      return;
    } 
    if (!this.attempted) {
      startInitializationIfReady();
      return;
    } 
    startResumeIfReady();
  }
  
  private final void startInitializationIfReady() {
    if (this.retryRequiresSignal || !this.browser.getReadyToReveal())
      return; 
    long l = this.admissionEpoch;
    this.attempted = true;
    Job job1 = BuildersKt.launch$default(this.scope, null, CoroutineStart.LAZY, new DesktopBrowserPrivacyGate$startInitializationIfReady$1(l, null), 1, null);
    Job job2 = job1;
    DesktopBrowserPrivacyGate desktopBrowserPrivacyGate = this;
    job2.start();
    desktopBrowserPrivacyGate.initialization = job1;
  }
  
  private final void startResumeIfReady() {
    if (!this.ready || !this.browser.getReadyToReveal())
      return; 
    if (((Boolean)this.mutableRevealed.getValue()).booleanValue() || this.resuming)
      return; 
    long l = this.admissionEpoch;
    this.resuming = true;
    Job job1 = BuildersKt.launch$default(this.scope, null, CoroutineStart.LAZY, new DesktopBrowserPrivacyGate$startResumeIfReady$1(l, null), 1, null);
    Job job2 = job1;
    DesktopBrowserPrivacyGate desktopBrowserPrivacyGate = this;
    job2.start();
    desktopBrowserPrivacyGate.recovery = job1;
  }
  
  public final void onWindowState(boolean paramBoolean1, boolean paramBoolean2, long paramLong) {
    if (this.closed || paramLong <= this.order)
      return; 
    this.retryRequiresSignal = false;
    this.order = paramLong;
    this.active = paramBoolean1;
    this.visible = paramBoolean2;
    if (paramBoolean1 && paramBoolean2) {
      this.coordinator.onActive(Long.valueOf(paramLong));
      this.admissionEpoch = this.browser.getPrivacyEpoch();
    } else {
      shield();
      this.coordinator.onInactive(Long.valueOf(paramLong));
    } 
    reconcile();
  }
  
  public final void lockNow() {
    this.coordinator.lockNow(new DesktopBrowserPrivacyGate$lockNow$1(this));
  }
  
  public final void prepareForLockOperation() {
    shield();
  }
  
  public final void requestReset() {
    try {
      shield();
      return;
    } finally {
      this.coordinator.requestReset();
    } 
  }
  
  public final Object closeAndJoin(Continuation<? super Boolean> paramContinuation) {
    boolean bool;
    DesktopBrowserPrivacyGate$closeAndJoin$1 desktopBrowserPrivacyGate$closeAndJoin$1;
    if (paramContinuation instanceof DesktopBrowserPrivacyGate$closeAndJoin$1 && ((desktopBrowserPrivacyGate$closeAndJoin$1 = (DesktopBrowserPrivacyGate$closeAndJoin$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopBrowserPrivacyGate$closeAndJoin$1.label -= Integer.MIN_VALUE;
    } else {
      desktopBrowserPrivacyGate$closeAndJoin$1 = new DesktopBrowserPrivacyGate$closeAndJoin$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopBrowserPrivacyGate$closeAndJoin$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopBrowserPrivacyGate$closeAndJoin$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        try {
          close();
          desktopBrowserPrivacyGate$closeAndJoin$1.label = 1;
          if (TimeoutKt.withTimeoutOrNull(10000L, new DesktopBrowserPrivacyGate$closeAndJoin$2(null), (Continuation)desktopBrowserPrivacyGate$closeAndJoin$1) == object2)
            return object2; 
          bool = Intrinsics.areEqual(TimeoutKt.withTimeoutOrNull(10000L, new DesktopBrowserPrivacyGate$closeAndJoin$2(null), (Continuation)desktopBrowserPrivacyGate$closeAndJoin$1), Boxing.boxBoolean(true));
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
  
  public final void close() {
    if (this.closed)
      return; 
    this.closed = true;
    try {
      shield();
    } finally {
      if (this.initialization != null) {
        Job.cancel$default(this.initialization, null, 1, null);
      } else {
      
      } 
      if (this.recovery != null) {
        Job.cancel$default(this.recovery, null, 1, null);
      } else {
      
      } 
      if (this.observation != null) {
        Job.cancel$default(this.observation, null, 1, null);
      } else {
      
      } 
    } 
  }
  
  private final boolean authorized() {
    return (hasShellAuthority() && this.admissionEpoch == this.browser.getPrivacyEpoch());
  }
  
  private final boolean hasShellAuthority() {
    DesktopAppLockState desktopAppLockState;
    return (!this.closed && this.active && this.visible && !((Boolean)this.coordinator.getPrivacyShield().getValue()).booleanValue() && ((Intrinsics.areEqual(desktopAppLockState = (DesktopAppLockState)this.coordinator.getState().getValue(), DesktopAppLockState.Disabled.INSTANCE) || Intrinsics.areEqual(desktopAppLockState, DesktopAppLockState.Unlocked.INSTANCE))));
  }
  
  private final void shield() {
    this.mutableRevealed.setValue(Boolean.FALSE);
    this.browser.setPrivacyShielded(true);
    this.browser.prepareForPrivacy();
    this.admissionEpoch = this.browser.getPrivacyEpoch();
  }
  
  @DebugMetadata(f = "AI", l = {657}, nl = {662}, i = {}, s = {}, n = {}, m = "closeAndJoin", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopBrowserPrivacyGate$closeAndJoin$1 extends ContinuationImpl {
    int label;
    
    DesktopBrowserPrivacyGate$closeAndJoin$1(Continuation<? super DesktopBrowserPrivacyGate$closeAndJoin$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopBrowserPrivacyGate.this.closeAndJoin((Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {658, 659, 660}, nl = {659, 660, 661}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$closeAndJoin$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserPrivacyGate$closeAndJoin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    private int label;
    
    DesktopBrowserPrivacyGate$closeAndJoin$2(Continuation<? super DesktopBrowserPrivacyGate$closeAndJoin$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_2
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 166, 0 -> 40, 1 -> 75, 2 -> 114, 3 -> 153
      //   40: aload_1
      //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   44: aload_0
      //   45: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   48: invokestatic access$getInitialization$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
      //   51: dup
      //   52: ifnull -> 82
      //   55: aload_0
      //   56: checkcast kotlin/coroutines/Continuation
      //   59: aload_0
      //   60: iconst_1
      //   61: putfield label : I
      //   64: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   69: aload_2
      //   70: if_acmpne -> 79
      //   73: aload_2
      //   74: areturn
      //   75: aload_1
      //   76: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   79: goto -> 83
      //   82: pop
      //   83: aload_0
      //   84: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   87: invokestatic access$getRecovery$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
      //   90: dup
      //   91: ifnull -> 121
      //   94: aload_0
      //   95: checkcast kotlin/coroutines/Continuation
      //   98: aload_0
      //   99: iconst_2
      //   100: putfield label : I
      //   103: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   108: aload_2
      //   109: if_acmpne -> 118
      //   112: aload_2
      //   113: areturn
      //   114: aload_1
      //   115: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   118: goto -> 122
      //   121: pop
      //   122: aload_0
      //   123: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   126: invokestatic access$getObservation$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/Job;
      //   129: dup
      //   130: ifnull -> 160
      //   133: aload_0
      //   134: checkcast kotlin/coroutines/Continuation
      //   137: aload_0
      //   138: iconst_3
      //   139: putfield label : I
      //   142: invokeinterface join : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   147: aload_2
      //   148: if_acmpne -> 157
      //   151: aload_2
      //   152: areturn
      //   153: aload_1
      //   154: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   157: goto -> 161
      //   160: pop
      //   161: iconst_1
      //   162: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   165: areturn
      //   166: new java/lang/IllegalStateException
      //   169: dup
      //   170: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   172: invokespecial <init> : (Ljava/lang/String;)V
      //   175: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserPrivacyGate$closeAndJoin$2((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {540}, nl = {541}, i = {}, s = {}, n = {}, m = "start", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopBrowserPrivacyGate$start$1 extends ContinuationImpl {
    int label;
    
    DesktopBrowserPrivacyGate$start$1(Continuation<? super DesktopBrowserPrivacyGate$start$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopBrowserPrivacyGate.this.start((Continuation<? super Unit>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {536}, nl = {537}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$start$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserPrivacyGate$start$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserPrivacyGate$start$2(Continuation<? super DesktopBrowserPrivacyGate$start$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (FlowKt.combine((Flow)DesktopBrowserPrivacyGate.this.coordinator.getState(), (Flow)DesktopBrowserPrivacyGate.this.coordinator.getPrivacyShield(), new Function3<DesktopAppLockState, Boolean, Continuation<? super Unit>, Object>(null) {
                private int label;
                
                public final Object invokeSuspend(Object param1Object) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  ResultKt.throwOnFailure(param1Object);
                  return Unit.INSTANCE;
                }
              }).collect(new FlowCollector() {
              
              },  (Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserPrivacyGate$start$2((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {576}, nl = {577}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$startInitializationIfReady$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserPrivacyGate$startInitializationIfReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserPrivacyGate$startInitializationIfReady$1(long param1Long, Continuation<? super DesktopBrowserPrivacyGate$startInitializationIfReady$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          try {
            if (!DesktopBrowserPrivacyGate.this.authorized() || !DesktopBrowserPrivacyGate.this.browser.authorizePrivacyEpoch(this.$issuedEpoch))
              throw new CancellationException("Browser initialization authority was revoked."); 
            this.label = 1;
            if (DesktopBrowserPrivacyGate.this.browser.initialize((Continuation<? super Unit>)this) == object)
              return object; 
            DesktopBrowserPrivacyGate.this.ready = true;
            DesktopBrowserPrivacyGate.this.reconcile();
          } catch (CancellationException cancellationException) {
            DesktopBrowserPrivacyGate.this.ready = false;
            DesktopBrowserPrivacyGate.access$setAttempted$p(DesktopBrowserPrivacyGate.this, false);
            DesktopBrowserPrivacyGate.this.retryRequiresSignal = DesktopBrowserPrivacyGate.this.hasShellAuthority();
            DesktopBrowserPrivacyGate.this.shield();
            throw cancellationException;
          } catch (Exception exception) {
            DesktopBrowserPrivacyGate.this.shield();
          } 
          return Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(cancellationException);
          DesktopBrowserPrivacyGate.this.ready = true;
          DesktopBrowserPrivacyGate.this.reconcile();
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserPrivacyGate$startInitializationIfReady$1(this.$issuedEpoch, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {601}, nl = {602}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserPrivacyGate$startResumeIfReady$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserPrivacyGate$startResumeIfReady$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopBrowserPrivacyGate$startResumeIfReady$1(long param1Long, Continuation<? super DesktopBrowserPrivacyGate$startResumeIfReady$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_2
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 269, 0 -> 32, 1 -> 102
      //   32: aload_1
      //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   36: aload_0
      //   37: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   40: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
      //   43: ifeq -> 65
      //   46: aload_0
      //   47: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   50: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
      //   53: aload_0
      //   54: getfield $issuedEpoch : J
      //   57: invokeinterface authorizePrivacyEpoch : (J)Z
      //   62: ifne -> 75
      //   65: new java/util/concurrent/CancellationException
      //   68: dup
      //   69: ldc 'Browser resume authority was revoked.'
      //   71: invokespecial <init> : (Ljava/lang/String;)V
      //   74: athrow
      //   75: aload_0
      //   76: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   79: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
      //   82: aload_0
      //   83: checkcast kotlin/coroutines/Continuation
      //   86: aload_0
      //   87: iconst_1
      //   88: putfield label : I
      //   91: invokeinterface resumeAfterPrivacy : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   96: aload_2
      //   97: if_acmpne -> 106
      //   100: aload_2
      //   101: areturn
      //   102: aload_1
      //   103: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   106: aload_0
      //   107: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   110: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
      //   113: ifeq -> 186
      //   116: aload_0
      //   117: getfield $issuedEpoch : J
      //   120: aload_0
      //   121: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   124: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
      //   127: invokeinterface getPrivacyEpoch : ()J
      //   132: lcmp
      //   133: ifne -> 186
      //   136: aload_0
      //   137: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   140: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
      //   143: invokeinterface getReadyToReveal : ()Z
      //   148: ifeq -> 186
      //   151: aload_0
      //   152: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   155: invokestatic access$getBrowser$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lcom/aibrowser/desktop/DesktopPrivacyTarget;
      //   158: iconst_0
      //   159: invokeinterface setPrivacyShielded : (Z)V
      //   164: aload_0
      //   165: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   168: invokestatic access$getMutableRevealed$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   171: aload_0
      //   172: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   175: invokestatic access$authorized : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Z
      //   178: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   181: invokeinterface setValue : (Ljava/lang/Object;)V
      //   186: aload_0
      //   187: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   190: invokestatic access$getMutableRevealed$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   193: invokeinterface getValue : ()Ljava/lang/Object;
      //   198: checkcast java/lang/Boolean
      //   201: invokevirtual booleanValue : ()Z
      //   204: ifne -> 214
      //   207: aload_0
      //   208: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   211: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
      //   214: aload_0
      //   215: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   218: iconst_0
      //   219: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
      //   222: goto -> 265
      //   225: astore_1
      //   226: aload_0
      //   227: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   230: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
      //   233: aload_1
      //   234: athrow
      //   235: pop
      //   236: aload_0
      //   237: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   240: invokestatic access$shield : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;)V
      //   243: aload_0
      //   244: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   247: iconst_0
      //   248: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
      //   251: goto -> 265
      //   254: astore_1
      //   255: aload_0
      //   256: getfield this$0 : Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;
      //   259: iconst_0
      //   260: invokestatic access$setResuming$p : (Lcom/aibrowser/desktop/DesktopBrowserPrivacyGate;Z)V
      //   263: aload_1
      //   264: athrow
      //   265: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   268: areturn
      //   269: new java/lang/IllegalStateException
      //   272: dup
      //   273: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   275: invokespecial <init> : (Ljava/lang/String;)V
      //   278: athrow
      // Exception table:
      //   from	to	target	type
      //   36	96	225	java/util/concurrent/CancellationException
      //   36	96	235	java/lang/Exception
      //   36	96	254	finally
      //   102	214	225	java/util/concurrent/CancellationException
      //   102	214	235	java/lang/Exception
      //   102	214	254	finally
      //   225	235	254	finally
      //   235	243	254	finally
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserPrivacyGate$startResumeIfReady$1(this.$issuedEpoch, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyGate.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */