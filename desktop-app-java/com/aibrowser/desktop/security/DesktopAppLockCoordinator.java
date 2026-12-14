package com.aibrowser.desktop.security;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\f\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\r\n\002\030\002\n\002\b\004\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\002\n\002\b\003\n\002\030\002\n\000\n\002\020\031\n\002\b\006\n\002\030\002\n\002\b\025\n\002\020\021\n\000\n\002\030\002\n\002\020 \n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\007\n\002\030\002\n\002\b\016\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\007\030\0002\0020\001:\002¢\001B?\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\t\022\006\020\n\032\0020\013\022\006\020\f\032\0020\r\022\006\020\016\032\0020\017¢\006\004\b\020\020\021J-\0204\032\0020&2\b\0205\032\004\030\0010\0242\022\0206\032\016\022\004\022\0020\024\022\004\022\0020&07H\000¢\006\004\b8\0209J\031\020M\032\0060Nj\002`O2\006\020P\032\0020QH\000¢\006\002\bRJ\016\020V\032\0020WH@¢\006\002\020XJ\016\020Y\032\0020WH@¢\006\002\020XJ\026\020Z\032\0020[2\006\020\\\032\0020]H@¢\006\002\020^J\016\020_\032\0020[H@¢\006\002\020XJ2\020`\032\0020[2\006\020\\\032\0020]2\006\020a\032\0020]2\b\b\002\020b\032\0020&2\b\b\002\020c\032\0020dH@¢\006\002\020eJ&\020f\032\0020[2\006\020g\032\0020]2\006\020\\\032\0020]2\006\020a\032\0020]H@¢\006\002\020hJ\026\020i\032\0020[2\006\020g\032\0020]H@¢\006\002\020^J\036\020j\032\0020[2\006\020c\032\0020d2\006\020b\032\0020&H@¢\006\002\020kJ\036\020l\032\0020[2\006\020\\\032\0020]2\006\020a\032\0020]H@¢\006\002\020mJ\027\020n\032\0020W2\n\b\002\020o\032\004\030\0010\024¢\006\002\020pJ\027\020q\032\0020W2\n\b\002\020o\032\004\030\0010\024¢\006\002\020pJ\024\020r\032\0020W2\f\020s\032\b\022\004\022\0020W0\023J\006\020t\032\0020WJ\006\020u\032\0020WJ\020\020v\032\0020&H@¢\006\004\bw\020XJL\020x\032\0020[2\022\020y\032\n\022\006\b\001\022\0020]0z\"\0020]2(\020{\032$\b\001\022\n\022\b\022\004\022\0020]0}\022\n\022\b\022\004\022\0020[0~\022\006\022\004\030\0010\0010|H@¢\006\002\020J\017\020\001\032\0020WH@¢\006\002\020XJ\n\020\001\032\0030\001H\002J7\020\001\032\003H\001\"\005\b\000\020\0012\035\020{\032\031\b\001\022\013\022\t\022\005\022\003H\0010~\022\006\022\004\030\0010\00107H@¢\006\003\020\001J\023\020\001\032\0020W2\b\020\001\032\0030\001H\002J\025\020\001\032\004\030\0010;2\b\020\001\032\0030\001H\002J\024\020\001\032\0020[2\t\b\002\020\001\032\0020[H\002J\t\020\001\032\0020&H\002J#\020\001\032\004\030\0010[2\006\020\\\032\0020]2\007\020\001\032\0020;H@¢\006\003\020\001J\031\020\001\032\0020[2\007\020\001\032\0020;H@¢\006\003\020\001J.\020\001\032\0020[2\007\020\001\032\0020;2\023\020\001\032\016\022\004\022\0020;\022\004\022\0020;07H@¢\006\003\020\001J\032\020\001\032\0020&2\b\020\001\032\0030\001H@¢\006\003\020\001J\t\020\001\032\0020WH\002J\t\020\001\032\0020WH\002J\023\020\001\032\0020W2\b\020\001\032\0030\001H\002J\t\020\001\032\0020WH\002J\t\020 \001\032\0020$H\002J\t\020¡\001\032\0020WH\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\n\032\0020\013X\004¢\006\002\n\000R\016\020\016\032\0020\017X\004¢\006\002\n\000R\024\020\022\032\b\022\004\022\0020\0240\023X\004¢\006\002\n\000R\016\020\025\032\0020\026X\004¢\006\002\n\000R\016\020\027\032\0020\030X\004¢\006\002\n\000R\016\020\031\032\0020\032X\004¢\006\002\n\000R\016\020\033\032\0020\034X\004¢\006\002\n\000R\016\020\035\032\0020\036X\004¢\006\002\n\000R\016\020\037\032\0020 X\004¢\006\002\n\000R\016\020!\032\0020\001X\004¢\006\002\n\000R\024\020\"\032\b\022\004\022\0020$0#X\004¢\006\002\n\000R\024\020%\032\b\022\004\022\0020&0#X\004¢\006\002\n\000R\026\020'\032\n\022\006\022\004\030\0010(0#X\004¢\006\002\n\000R\027\020)\032\b\022\004\022\0020$0*¢\006\b\n\000\032\004\b+\020,R\027\020-\032\b\022\004\022\0020&0*¢\006\b\n\000\032\004\b.\020,R\031\020/\032\n\022\006\022\004\030\0010(0*¢\006\b\n\000\032\004\b0\020,R\024\0201\032\0020\0248@X\004¢\006\006\032\004\b2\0203R\020\020:\032\004\030\0010;X\016¢\006\002\n\000R\016\020<\032\0020&X\016¢\006\002\n\000R\016\020=\032\0020&X\016¢\006\002\n\000R\016\020>\032\0020&X\016¢\006\002\n\000R\016\020?\032\0020&X\016¢\006\002\n\000R\016\020@\032\0020&X\016¢\006\002\n\000R\016\020A\032\0020&X\016¢\006\002\n\000R\016\020B\032\0020&X\016¢\006\002\n\000R\016\020C\032\0020&X\016¢\006\002\n\000R\016\020D\032\0020\024X\016¢\006\002\n\000R\016\020E\032\0020\024X\016¢\006\002\n\000R\016\020F\032\0020&X\016¢\006\002\n\000R\016\020G\032\0020\024X\016¢\006\002\n\000R\020\020H\032\004\030\0010IX\016¢\006\002\n\000R\016\020J\032\0020&X\016¢\006\002\n\000R\016\020K\032\0020&X\016¢\006\002\n\000R\020\020L\032\004\030\0010\001X\016¢\006\002\n\000R\016\020S\032\0020TX\004¢\006\002\n\000R\022\020U\032\0060Nj\002`OX\004¢\006\002\n\000Ê\001\016\b¤\001\022\t\b¥\001\022\004\b\003\020\000¨\006£\001"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;", "", "store", "Lcom/aibrowser/desktop/security/DesktopAppLockStore;", "legacy", "Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;", "verifier", "Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier;", "clocks", "Lcom/aibrowser/desktop/security/DesktopAppLockClockPorts;", "dialogs", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;", "coroutines", "Lcom/aibrowser/desktop/security/DesktopAppLockCoroutinePorts;", "platform", "Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockStore;Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier;Lcom/aibrowser/desktop/security/DesktopAppLockClockPorts;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopAppLockCoroutinePorts;Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;)V", "wallClock", "Lkotlin/Function0;", "", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "cooldown", "Lcom/aibrowser/desktop/security/DesktopAppLockCooldownTracker;", "platformAuthenticator", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "monitor", "mutableState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "mutableShield", "", "mutablePolicy", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "privacyShield", "getPrivacyShield", "policy", "getPolicy", "authorizationGeneration", "getAuthorizationGeneration$AI_Browser_desktop_app", "()J", "commitBrowserAuthorization", "expectedGeneration", "commit", "Lkotlin/Function1;", "commitBrowserAuthorization$AI_Browser_desktop_app", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)Z", "aggregate", "Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;", "started", "corrupt", "authorized", "resetting", "stopped", "resetFinalized", "active", "busy", "revocation", "operationGeneration", "blockedReveal", "resetGeneration", "sensitiveRegistration", "Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;", "sensitiveDetached", "sensitiveCleanupFailed", "resetCleanup", "registerSensitiveAccessRevocation", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "boundary", "Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;", "registerSensitiveAccessRevocation$AI_Browser_desktop_app", "absence", "Lcom/aibrowser/desktop/security/DesktopAppLockAbsencePolicy;", "dialogListener", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refresh", "verifyPassword", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "password", "", "([CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "quickUnlock", "configure", "confirmation", "quickUnlockEnabled", "timeout", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "([C[CZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "currentPassword", "([C[C[CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disable", "updatePolicy", "(Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "configureLegacyFallback", "([C[CLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onInactive", "eventOrder", "(Ljava/lang/Long;)V", "onActive", "lockNow", "closeSensitiveOverlays", "requestReset", "cancelReset", "quiesceForReset", "quiesceForReset$AI_Browser_desktop_app", "attempt", "inputs", "", "action", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "([[CLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCurrent", "safeLoad", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "closingOnCancellation", "T", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "install", "loaded", "ready", "mode", "Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "denied", "fallback", "cooling", "checkPassword", "current", "([CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wrongPassword", "(Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mutate", "expected", "transform", "(Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "operation", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorize", "revoke", "onAbsenceDeadline", "Lcom/aibrowser/desktop/security/DesktopAppLockAbsenceEpisode;", "evaluateEpisode", "authenticationPhase", "publish", "SensitiveRegistration", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockCoordinator {
  private final DesktopAppLockStore store;
  
  private final DesktopAppLockLegacyProfile legacy;
  
  private final DesktopAppLockPasswordVerifier verifier;
  
  private final DesktopOwnedDialogGuard dialogs;
  
  private final DesktopPlatformQuickUnlock platform;
  
  private final Function0<Long> wallClock;
  
  private final DesktopAppLockMonotonicClock monotonicClock;
  
  private final CoroutineScope scope;
  
  private final CoroutineDispatcher dispatcher;
  
  private final DesktopAppLockCooldownTracker cooldown;
  
  private final DesktopAppLockPlatformAuthenticator platformAuthenticator;
  
  private final Mutex mutex;
  
  private final Object monitor;
  
  private final MutableStateFlow<DesktopAppLockState> mutableState;
  
  private final MutableStateFlow<Boolean> mutableShield;
  
  private final MutableStateFlow<DesktopAppLockPolicy> mutablePolicy;
  
  private final StateFlow<DesktopAppLockState> state;
  
  private final StateFlow<Boolean> privacyShield;
  
  private final StateFlow<DesktopAppLockPolicy> policy;
  
  private DesktopAppLockAggregate aggregate;
  
  private boolean started;
  
  private boolean corrupt;
  
  private boolean authorized;
  
  private boolean resetting;
  
  private boolean stopped;
  
  private boolean resetFinalized;
  
  private boolean active;
  
  private boolean busy;
  
  private long revocation;
  
  private long operationGeneration;
  
  private boolean blockedReveal;
  
  private long resetGeneration;
  
  private SensitiveRegistration sensitiveRegistration;
  
  private boolean sensitiveDetached;
  
  private boolean sensitiveCleanupFailed;
  
  private Object resetCleanup;
  
  private final DesktopAppLockAbsencePolicy absence;
  
  private final AutoCloseable dialogListener;
  
  public DesktopAppLockCoordinator(DesktopAppLockStore paramDesktopAppLockStore, DesktopAppLockLegacyProfile paramDesktopAppLockLegacyProfile, DesktopAppLockPasswordVerifier paramDesktopAppLockPasswordVerifier, DesktopAppLockClockPorts paramDesktopAppLockClockPorts, DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, DesktopAppLockCoroutinePorts paramDesktopAppLockCoroutinePorts, DesktopPlatformQuickUnlock paramDesktopPlatformQuickUnlock) {
    this.store = paramDesktopAppLockStore;
    this.legacy = paramDesktopAppLockLegacyProfile;
    this.verifier = paramDesktopAppLockPasswordVerifier;
    this.dialogs = paramDesktopOwnedDialogGuard;
    this.platform = paramDesktopPlatformQuickUnlock;
    this.wallClock = paramDesktopAppLockClockPorts.getWallClock();
    this.monotonicClock = paramDesktopAppLockClockPorts.getMonotonicClock();
    this.scope = paramDesktopAppLockCoroutinePorts.getScope();
    this.dispatcher = paramDesktopAppLockCoroutinePorts.getDispatcher();
    this.cooldown = new DesktopAppLockCooldownTracker(this.wallClock, this.monotonicClock);
    this.platformAuthenticator = new DesktopAppLockPlatformAuthenticator(this.platform, this.monotonicClock);
    this.mutex = MutexKt.Mutex$default$6246f416(false, 1);
    this.monitor = new Object();
    this.mutableState = StateFlowKt.MutableStateFlow(DesktopAppLockState.Loading.INSTANCE);
    this.mutableShield = StateFlowKt.MutableStateFlow(Boolean.TRUE);
    this.mutablePolicy = StateFlowKt.MutableStateFlow(null);
    this.state = FlowKt.asStateFlow(this.mutableState);
    this.privacyShield = FlowKt.asStateFlow(this.mutableShield);
    this.policy = FlowKt.asStateFlow(this.mutablePolicy);
    this.active = true;
    this.absence = new DesktopAppLockAbsencePolicy(this.dialogs, this.scope, this.monotonicClock, new DesktopAppLockCoordinator$absence$1(this));
    this.dialogListener = this.dialogs.onChange$AI_Browser_desktop_app(this::dialogListener$lambda$0);
    if ((Job)this.scope.getCoroutineContext().get((CoroutineContext.Key)Job.Key) != null) {
      ((Job)this.scope.getCoroutineContext().get((CoroutineContext.Key)Job.Key)).invokeOnCompletion(this::_init_$lambda$0);
      return;
    } 
    (Job)this.scope.getCoroutineContext().get((CoroutineContext.Key)Job.Key);
  }
  
  public final StateFlow<DesktopAppLockState> getState() {
    return this.state;
  }
  
  public final StateFlow<Boolean> getPrivacyShield() {
    return this.privacyShield;
  }
  
  public final StateFlow<DesktopAppLockPolicy> getPolicy() {
    return this.policy;
  }
  
  public final long getAuthorizationGeneration$AI_Browser_desktop_app() {
    synchronized (this.monitor) {
      return this.revocation;
    } 
  }
  
  public final boolean commitBrowserAuthorization$AI_Browser_desktop_app(Long paramLong, Function1<? super Long, Boolean> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "commit");
    synchronized (this.monitor) {
      DesktopBrowserAuthorizationSnapshot desktopBrowserAuthorizationSnapshot;
      DesktopBrowserAuthorizationInputs desktopBrowserAuthorizationInputs;
      return (desktopBrowserAuthorizationSnapshot = (desktopBrowserAuthorizationInputs = new DesktopBrowserAuthorizationInputs(new DesktopBrowserLifecycleAdmission(CoroutineScopeKt.isActive(this.scope), this.started, this.stopped, this.corrupt, this.resetting, new DesktopBrowserCleanupAdmission((this.resetCleanup != null), this.sensitiveCleanupFailed, this.sensitiveDetached)), new DesktopBrowserOperationAdmission(this.busy, this.active, this.blockedReveal, ((Boolean)this.mutableShield.getValue()).booleanValue()), new DesktopBrowserPolicyAdmission((this.aggregate != null) ? this.aggregate.getMode() : null, this.authorized, paramLong, this.revocation))).decision()).getPermitsCommit() ? ((Boolean)paramFunction1.invoke(Long.valueOf(this.revocation))).booleanValue() : false;
    } 
  }
  
  public final AutoCloseable registerSensitiveAccessRevocation$AI_Browser_desktop_app(DesktopSensitiveAccessRevocation paramDesktopSensitiveAccessRevocation) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'boundary'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getfield monitor : Ljava/lang/Object;
    //   10: dup
    //   11: astore_2
    //   12: monitorenter
    //   13: aload_0
    //   14: getfield sensitiveRegistration : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;
    //   17: ifnonnull -> 48
    //   20: aload_0
    //   21: getfield sensitiveDetached : Z
    //   24: ifne -> 48
    //   27: aload_0
    //   28: getfield stopped : Z
    //   31: ifne -> 48
    //   34: aload_0
    //   35: getfield scope : Lkotlinx/coroutines/CoroutineScope;
    //   38: invokestatic isActive : (Lkotlinx/coroutines/CoroutineScope;)Z
    //   41: ifeq -> 48
    //   44: iconst_1
    //   45: goto -> 49
    //   48: iconst_0
    //   49: ifne -> 62
    //   52: new java/lang/IllegalStateException
    //   55: dup
    //   56: ldc 'Check failed.'
    //   58: invokespecial <init> : (Ljava/lang/String;)V
    //   61: athrow
    //   62: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration
    //   65: dup
    //   66: aload_1
    //   67: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;)V
    //   70: dup
    //   71: astore_1
    //   72: astore_3
    //   73: aload_0
    //   74: aload_3
    //   75: putfield sensitiveRegistration : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;
    //   78: aload_1
    //   79: astore_1
    //   80: aload_2
    //   81: monitorexit
    //   82: aload_1
    //   83: goto -> 91
    //   86: astore_1
    //   87: aload_2
    //   88: monitorexit
    //   89: aload_1
    //   90: athrow
    //   91: astore_1
    //   92: aload_0
    //   93: aload_1
    //   94: <illegal opcode> close : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;)Ljava/lang/AutoCloseable;
    //   99: areturn
    // Exception table:
    //   from	to	target	type
    //   13	80	86	finally
  }
  
  public final Object start$72b156b5(Continuation<? super Unit> paramContinuation) {
    if (closingOnCancellation(new DesktopAppLockCoordinator$start$2(null), paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return closingOnCancellation(new DesktopAppLockCoordinator$start$2(null), paramContinuation); 
    closingOnCancellation(new DesktopAppLockCoordinator$start$2(null), paramContinuation);
    return Unit.INSTANCE;
  }
  
  public final Object refresh(Continuation<? super Unit> paramContinuation) {
    if (closingOnCancellation(new DesktopAppLockCoordinator$refresh$2(null), paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return closingOnCancellation(new DesktopAppLockCoordinator$refresh$2(null), paramContinuation); 
    closingOnCancellation(new DesktopAppLockCoordinator$refresh$2(null), paramContinuation);
    return Unit.INSTANCE;
  }
  
  public final Object verifyPassword(char[] paramArrayOfchar, Continuation<? super DesktopAppLockResult> paramContinuation) {
    char[][] arrayOfChar;
    (arrayOfChar = new char[1][])[0] = paramArrayOfchar;
    return attempt(arrayOfChar, new DesktopAppLockCoordinator$verifyPassword$2(null), paramContinuation);
  }
  
  public final Object quickUnlock(Continuation<? super DesktopAppLockResult> paramContinuation) {
    return attempt(new char[0][], new DesktopAppLockCoordinator$quickUnlock$2(null), paramContinuation);
  }
  
  public final Object changePassword(char[] paramArrayOfchar1, char[] paramArrayOfchar2, char[] paramArrayOfchar3, Continuation<? super DesktopAppLockResult> paramContinuation) {
    char[][] arrayOfChar;
    (arrayOfChar = new char[3][])[0] = paramArrayOfchar1;
    arrayOfChar[1] = paramArrayOfchar2;
    arrayOfChar[2] = paramArrayOfchar3;
    return attempt(arrayOfChar, new DesktopAppLockCoordinator$changePassword$2(null), paramContinuation);
  }
  
  public final Object disable(char[] paramArrayOfchar, Continuation<? super DesktopAppLockResult> paramContinuation) {
    char[][] arrayOfChar;
    (arrayOfChar = new char[1][])[0] = paramArrayOfchar;
    return attempt(arrayOfChar, new DesktopAppLockCoordinator$disable$2(null), paramContinuation);
  }
  
  public final Object updatePolicy(DesktopAppLockTimeout paramDesktopAppLockTimeout, boolean paramBoolean, Continuation<? super DesktopAppLockResult> paramContinuation) {
    return attempt(new char[0][], new DesktopAppLockCoordinator$updatePolicy$2(paramBoolean, paramDesktopAppLockTimeout, null), paramContinuation);
  }
  
  public final Object configureLegacyFallback(char[] paramArrayOfchar1, char[] paramArrayOfchar2, Continuation<? super DesktopAppLockResult> paramContinuation) {
    char[][] arrayOfChar;
    (arrayOfChar = new char[2][])[0] = paramArrayOfchar1;
    arrayOfChar[1] = paramArrayOfchar2;
    return attempt(arrayOfChar, new DesktopAppLockCoordinator$configureLegacyFallback$2(null), paramContinuation);
  }
  
  public final void onInactive(Long paramLong) {
    // Byte code:
    //   0: aload_0
    //   1: getfield monitor : Ljava/lang/Object;
    //   4: dup
    //   5: astore_2
    //   6: monitorenter
    //   7: aload_0
    //   8: getfield absence : Lcom/aibrowser/desktop/security/DesktopAppLockAbsencePolicy;
    //   11: aload_1
    //   12: invokevirtual accept : (Ljava/lang/Long;)Z
    //   15: ifeq -> 143
    //   18: aload_0
    //   19: getfield active : Z
    //   22: ifeq -> 143
    //   25: aload_0
    //   26: iconst_0
    //   27: putfield active : Z
    //   30: aload_0
    //   31: getfield absence : Lcom/aibrowser/desktop/security/DesktopAppLockAbsencePolicy;
    //   34: aload_0
    //   35: getfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   38: dup
    //   39: ifnull -> 55
    //   42: invokevirtual getTimeout : ()Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
    //   45: dup
    //   46: ifnull -> 55
    //   49: invokevirtual getDurationMillis : ()J
    //   52: goto -> 57
    //   55: pop
    //   56: lconst_0
    //   57: aload_0
    //   58: getfield started : Z
    //   61: ifeq -> 119
    //   64: aload_0
    //   65: getfield corrupt : Z
    //   68: ifne -> 119
    //   71: aload_0
    //   72: getfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   75: dup
    //   76: ifnull -> 85
    //   79: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   82: goto -> 87
    //   85: pop
    //   86: aconst_null
    //   87: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   90: if_acmpeq -> 115
    //   93: aload_0
    //   94: getfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   97: dup
    //   98: ifnull -> 107
    //   101: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   104: goto -> 109
    //   107: pop
    //   108: aconst_null
    //   109: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.LEGACY_PLATFORM_ONLY : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   112: if_acmpne -> 119
    //   115: iconst_1
    //   116: goto -> 120
    //   119: iconst_0
    //   120: invokevirtual begin : (JZ)V
    //   123: aload_0
    //   124: getfield mutableShield : Lkotlinx/coroutines/flow/MutableStateFlow;
    //   127: getstatic java/lang/Boolean.TRUE : Ljava/lang/Boolean;
    //   130: invokeinterface setValue : (Ljava/lang/Object;)V
    //   135: aload_0
    //   136: invokespecial evaluateEpisode : ()V
    //   139: aload_0
    //   140: invokespecial publish : ()V
    //   143: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   146: pop
    //   147: aload_2
    //   148: monitorexit
    //   149: return
    //   150: astore_1
    //   151: aload_2
    //   152: monitorexit
    //   153: aload_1
    //   154: athrow
    // Exception table:
    //   from	to	target	type
    //   7	147	150	finally
  }
  
  public final void onActive(Long paramLong) {
    synchronized (this.monitor) {
      if (this.absence.accept(paramLong)) {
        evaluateEpisode();
        this.active = true;
        this.absence.end();
        publish();
      } 
      return;
    } 
  }
  
  public final void lockNow(Function0<Unit> paramFunction0) {
    Intrinsics.checkNotNullParameter(paramFunction0, "closeSensitiveOverlays");
    try {
      paramFunction0.invoke();
    } finally {
      synchronized (this.monitor) {
        revoke();
        publish();
      } 
    } 
  }
  
  public final void requestReset() {
    // Byte code:
    //   0: aload_0
    //   1: getfield monitor : Ljava/lang/Object;
    //   4: dup
    //   5: astore_3
    //   6: monitorenter
    //   7: aload_0
    //   8: iconst_1
    //   9: putfield resetting : Z
    //   12: aload_0
    //   13: invokespecial revoke : ()V
    //   16: aload_0
    //   17: dup
    //   18: getfield revocation : J
    //   21: putfield resetGeneration : J
    //   24: new com/aibrowser/desktop/security/DesktopAppLockResetCleanupSnapshot
    //   27: dup
    //   28: aload_0
    //   29: getfield resetCleanup : Ljava/lang/Object;
    //   32: ifnonnull -> 49
    //   35: aload_0
    //   36: getfield sensitiveCleanupFailed : Z
    //   39: ifne -> 49
    //   42: aload_0
    //   43: getfield sensitiveDetached : Z
    //   46: ifeq -> 53
    //   49: iconst_1
    //   50: goto -> 54
    //   53: iconst_0
    //   54: aload_0
    //   55: getfield stopped : Z
    //   58: ifne -> 71
    //   61: aload_0
    //   62: getfield scope : Lkotlinx/coroutines/CoroutineScope;
    //   65: invokestatic isActive : (Lkotlinx/coroutines/CoroutineScope;)Z
    //   68: ifne -> 75
    //   71: iconst_1
    //   72: goto -> 76
    //   75: iconst_0
    //   76: invokespecial <init> : (ZZ)V
    //   79: dup
    //   80: astore #4
    //   82: invokevirtual getBlocksStart : ()Z
    //   85: ifeq -> 95
    //   88: aload_0
    //   89: invokespecial publish : ()V
    //   92: aload_3
    //   93: monitorexit
    //   94: return
    //   95: new java/lang/Object
    //   98: dup
    //   99: invokespecial <init> : ()V
    //   102: astore_1
    //   103: aload_0
    //   104: aload_1
    //   105: putfield resetCleanup : Ljava/lang/Object;
    //   108: aload_0
    //   109: getfield sensitiveRegistration : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;
    //   112: astore_2
    //   113: aload_0
    //   114: invokespecial publish : ()V
    //   117: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   120: pop
    //   121: aload_3
    //   122: monitorexit
    //   123: goto -> 133
    //   126: astore #4
    //   128: aload_3
    //   129: monitorexit
    //   130: aload #4
    //   132: athrow
    //   133: aload_2
    //   134: ifnonnull -> 141
    //   137: iconst_1
    //   138: goto -> 197
    //   141: aload_2
    //   142: invokevirtual getAttached : ()Ljava/util/concurrent/atomic/AtomicBoolean;
    //   145: invokevirtual get : ()Z
    //   148: ifeq -> 196
    //   151: aload_2
    //   152: invokevirtual getBoundary : ()Ljava/lang/ref/WeakReference;
    //   155: invokevirtual get : ()Ljava/lang/Object;
    //   158: checkcast com/aibrowser/desktop/security/DesktopSensitiveAccessRevocation
    //   161: dup
    //   162: ifnull -> 187
    //   165: dup
    //   166: astore #4
    //   168: aload_0
    //   169: getfield monotonicClock : Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;
    //   172: invokestatic access$acknowledgeSensitiveRevocation : (Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;)Z
    //   175: iconst_1
    //   176: if_icmpne -> 183
    //   179: iconst_1
    //   180: goto -> 189
    //   183: iconst_0
    //   184: goto -> 189
    //   187: pop
    //   188: iconst_0
    //   189: ifeq -> 196
    //   192: iconst_1
    //   193: goto -> 197
    //   196: iconst_0
    //   197: istore_3
    //   198: aload_0
    //   199: getfield monitor : Ljava/lang/Object;
    //   202: dup
    //   203: astore #4
    //   205: monitorenter
    //   206: aload_0
    //   207: getfield resetCleanup : Ljava/lang/Object;
    //   210: aload_1
    //   211: if_acmpne -> 247
    //   214: aload_0
    //   215: aconst_null
    //   216: putfield resetCleanup : Ljava/lang/Object;
    //   219: iload_3
    //   220: ifeq -> 238
    //   223: aload_0
    //   224: getfield sensitiveDetached : Z
    //   227: ifne -> 238
    //   230: aload_2
    //   231: aload_0
    //   232: getfield sensitiveRegistration : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;
    //   235: if_acmpeq -> 243
    //   238: aload_0
    //   239: iconst_1
    //   240: putfield sensitiveCleanupFailed : Z
    //   243: aload_0
    //   244: invokespecial publish : ()V
    //   247: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   250: pop
    //   251: aload #4
    //   253: monitorexit
    //   254: return
    //   255: astore_1
    //   256: aload #4
    //   258: monitorexit
    //   259: aload_1
    //   260: athrow
    // Exception table:
    //   from	to	target	type
    //   7	92	126	finally
    //   95	121	126	finally
    //   206	251	255	finally
  }
  
  public final void cancelReset() {
    synchronized (this.monitor) {
      if (!this.resetFinalized)
        if (this.resetCleanup != null || this.sensitiveCleanupFailed || this.sensitiveDetached) {
          publish();
        } else {
          this.resetting = false;
          if (((this.aggregate != null) ? this.aggregate.getMode() : null) == DesktopAppLockMode.DISABLED && this.resetGeneration == this.revocation)
            this.blockedReveal = false; 
          publish();
        }  
      return;
    } 
  }
  
  public final Object quiesceForReset$AI_Browser_desktop_app(Continuation<? super Boolean> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockCoordinator$quiesceForReset$1
    //   4: ifeq -> 36
    //   7: aload_1
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator$quiesceForReset$1
    //   11: dup
    //   12: astore_3
    //   13: getfield label : I
    //   16: ldc -2147483648
    //   18: iand
    //   19: ifeq -> 36
    //   22: aload_3
    //   23: dup
    //   24: getfield label : I
    //   27: ldc -2147483648
    //   29: isub
    //   30: putfield label : I
    //   33: goto -> 46
    //   36: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$quiesceForReset$1
    //   39: dup
    //   40: aload_0
    //   41: aload_1
    //   42: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   45: astore_3
    //   46: aload_3
    //   47: getfield result : Ljava/lang/Object;
    //   50: astore_2
    //   51: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   54: astore #4
    //   56: aload_3
    //   57: getfield label : I
    //   60: tableswitch default -> 251, 0 -> 84, 1 -> 119
    //   84: aload_2
    //   85: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   88: aload_0
    //   89: getfield mutex : Lkotlinx/coroutines/sync/Mutex;
    //   92: dup
    //   93: astore_1
    //   94: aconst_null
    //   95: aload_3
    //   96: dup
    //   97: aload_1
    //   98: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   101: aload_3
    //   102: iconst_1
    //   103: putfield label : I
    //   106: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   111: aload #4
    //   113: if_acmpne -> 131
    //   116: aload #4
    //   118: areturn
    //   119: aload_3
    //   120: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   123: checkcast kotlinx/coroutines/sync/Mutex
    //   126: astore_1
    //   127: aload_2
    //   128: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   131: aload_0
    //   132: getfield monitor : Ljava/lang/Object;
    //   135: dup
    //   136: astore_2
    //   137: monitorenter
    //   138: aload_0
    //   139: getfield resetCleanup : Ljava/lang/Object;
    //   142: ifnonnull -> 159
    //   145: aload_0
    //   146: getfield sensitiveCleanupFailed : Z
    //   149: ifne -> 159
    //   152: aload_0
    //   153: getfield sensitiveDetached : Z
    //   156: ifeq -> 163
    //   159: iconst_1
    //   160: goto -> 164
    //   163: iconst_0
    //   164: istore_3
    //   165: aload_0
    //   166: getfield resetting : Z
    //   169: ifeq -> 183
    //   172: iload_3
    //   173: ifne -> 183
    //   176: aload_0
    //   177: getfield busy : Z
    //   180: ifeq -> 187
    //   183: iconst_0
    //   184: goto -> 213
    //   187: aload_0
    //   188: iconst_1
    //   189: putfield resetFinalized : Z
    //   192: aload_0
    //   193: iconst_1
    //   194: putfield stopped : Z
    //   197: aload_0
    //   198: getfield absence : Lcom/aibrowser/desktop/security/DesktopAppLockAbsencePolicy;
    //   201: invokevirtual cancelDeadline : ()V
    //   204: aload_0
    //   205: invokespecial revoke : ()V
    //   208: aload_0
    //   209: invokespecial publish : ()V
    //   212: iconst_1
    //   213: istore_3
    //   214: aload_2
    //   215: monitorexit
    //   216: iload_3
    //   217: goto -> 225
    //   220: astore_3
    //   221: aload_2
    //   222: monitorexit
    //   223: aload_3
    //   224: athrow
    //   225: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   228: astore_2
    //   229: aload_1
    //   230: aconst_null
    //   231: invokeinterface unlock : (Ljava/lang/Object;)V
    //   236: goto -> 249
    //   239: astore_2
    //   240: aload_1
    //   241: aconst_null
    //   242: invokeinterface unlock : (Ljava/lang/Object;)V
    //   247: aload_2
    //   248: athrow
    //   249: aload_2
    //   250: areturn
    //   251: new java/lang/IllegalStateException
    //   254: dup
    //   255: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   257: invokespecial <init> : (Ljava/lang/String;)V
    //   260: athrow
    // Exception table:
    //   from	to	target	type
    //   131	229	239	finally
    //   138	214	220	finally
  }
  
  private final Object attempt(char[][] paramArrayOfchar, Function2<? super List<char[]>, ? super Continuation<? super DesktopAppLockResult>, ? extends Object> paramFunction2, Continuation<? super DesktopAppLockResult> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockCoordinator$attempt$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator$attempt$1
    //   11: dup
    //   12: astore #9
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #9
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$attempt$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   47: astore #9
    //   49: aload #9
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #5
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #10
    //   61: aload #9
    //   63: getfield label : I
    //   66: tableswitch default -> 1092, 0 -> 96, 1 -> 389, 2 -> 505, 3 -> 740
    //   96: aload #5
    //   98: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   101: aload_0
    //   102: getfield mutex : Lkotlinx/coroutines/sync/Mutex;
    //   105: aconst_null
    //   106: iconst_1
    //   107: aconst_null
    //   108: invokestatic tryLock$default : (Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)Z
    //   111: ifne -> 118
    //   114: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.BUSY : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   117: areturn
    //   118: aload_0
    //   119: getfield monitor : Ljava/lang/Object;
    //   122: dup
    //   123: astore #4
    //   125: monitorenter
    //   126: aload_0
    //   127: getfield resetFinalized : Z
    //   130: istore #5
    //   132: aload #4
    //   134: monitorexit
    //   135: iload #5
    //   137: goto -> 148
    //   140: astore #6
    //   142: aload #4
    //   144: monitorexit
    //   145: aload #6
    //   147: athrow
    //   148: ifeq -> 165
    //   151: aload_0
    //   152: getfield mutex : Lkotlinx/coroutines/sync/Mutex;
    //   155: aconst_null
    //   156: iconst_1
    //   157: aconst_null
    //   158: invokestatic unlock$default : (Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)V
    //   161: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   164: areturn
    //   165: aload_1
    //   166: checkcast [Ljava/lang/Object;
    //   169: dup
    //   170: astore #4
    //   172: astore #6
    //   174: new java/util/ArrayList
    //   177: dup
    //   178: aload #4
    //   180: arraylength
    //   181: invokespecial <init> : (I)V
    //   184: checkcast java/util/Collection
    //   187: astore #7
    //   189: iconst_0
    //   190: istore_3
    //   191: aload #6
    //   193: arraylength
    //   194: istore #8
    //   196: iload_3
    //   197: iload #8
    //   199: if_icmpge -> 247
    //   202: aload #6
    //   204: iload_3
    //   205: aaload
    //   206: astore #5
    //   208: aload #7
    //   210: aload #5
    //   212: checkcast [C
    //   215: astore #4
    //   217: astore #5
    //   219: aload #4
    //   221: dup
    //   222: arraylength
    //   223: invokestatic copyOf : ([CI)[C
    //   226: dup
    //   227: ldc 'copyOf(...)'
    //   229: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   232: aload #5
    //   234: swap
    //   235: invokeinterface add : (Ljava/lang/Object;)Z
    //   240: pop
    //   241: iinc #3, 1
    //   244: goto -> 196
    //   247: aload #7
    //   249: checkcast java/util/List
    //   252: astore_3
    //   253: new kotlin/jvm/internal/Ref$BooleanRef
    //   256: dup
    //   257: invokespecial <init> : ()V
    //   260: astore #4
    //   262: aload_0
    //   263: getfield monitor : Ljava/lang/Object;
    //   266: dup
    //   267: astore #6
    //   269: monitorenter
    //   270: aload_0
    //   271: iconst_1
    //   272: putfield busy : Z
    //   275: aload_0
    //   276: dup
    //   277: getfield revocation : J
    //   280: putfield operationGeneration : J
    //   283: aload_0
    //   284: getfield mutableShield : Lkotlinx/coroutines/flow/MutableStateFlow;
    //   287: iconst_1
    //   288: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   291: invokeinterface setValue : (Ljava/lang/Object;)V
    //   296: aload_0
    //   297: invokespecial publish : ()V
    //   300: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   303: pop
    //   304: aload #6
    //   306: monitorexit
    //   307: goto -> 318
    //   310: astore #7
    //   312: aload #6
    //   314: monitorexit
    //   315: aload #7
    //   317: athrow
    //   318: aload_0
    //   319: astore #6
    //   321: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   324: pop
    //   325: aload #6
    //   327: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   330: dup
    //   331: astore #7
    //   333: aload #9
    //   335: dup
    //   336: aload_1
    //   337: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   340: putfield L$0 : Ljava/lang/Object;
    //   343: aload #9
    //   345: aload_2
    //   346: putfield L$1 : Ljava/lang/Object;
    //   349: aload #9
    //   351: aload_3
    //   352: putfield L$2 : Ljava/lang/Object;
    //   355: aload #9
    //   357: aload #4
    //   359: putfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   362: aload #9
    //   364: aload #7
    //   366: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   369: putfield L$4 : Ljava/lang/Object;
    //   372: aload #9
    //   374: iconst_1
    //   375: putfield label : I
    //   378: invokespecial readCurrent : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   381: aload #10
    //   383: if_acmpne -> 441
    //   386: aload #10
    //   388: areturn
    //   389: aload #9
    //   391: getfield L$4 : Ljava/lang/Object;
    //   394: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   397: astore #7
    //   399: aload #9
    //   401: getfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   404: checkcast kotlin/jvm/internal/Ref$BooleanRef
    //   407: astore #4
    //   409: aload #9
    //   411: getfield L$2 : Ljava/lang/Object;
    //   414: checkcast java/util/List
    //   417: astore_3
    //   418: aload #9
    //   420: getfield L$1 : Ljava/lang/Object;
    //   423: checkcast kotlin/jvm/functions/Function2
    //   426: astore_2
    //   427: aload #9
    //   429: getfield L$0 : Ljava/lang/Object;
    //   432: checkcast [[C
    //   435: astore_1
    //   436: aload #5
    //   438: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   441: aload_2
    //   442: aload_3
    //   443: aload #9
    //   445: dup
    //   446: aload_1
    //   447: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   450: putfield L$0 : Ljava/lang/Object;
    //   453: aload #9
    //   455: aload_2
    //   456: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   459: putfield L$1 : Ljava/lang/Object;
    //   462: aload #9
    //   464: aload_3
    //   465: putfield L$2 : Ljava/lang/Object;
    //   468: aload #9
    //   470: aload #4
    //   472: putfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   475: aload #9
    //   477: aload #7
    //   479: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   482: putfield L$4 : Ljava/lang/Object;
    //   485: aload #9
    //   487: iconst_2
    //   488: putfield label : I
    //   491: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   496: dup
    //   497: aload #10
    //   499: if_acmpne -> 558
    //   502: aload #10
    //   504: areturn
    //   505: aload #9
    //   507: getfield L$4 : Ljava/lang/Object;
    //   510: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
    //   513: pop
    //   514: aload #9
    //   516: getfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   519: checkcast kotlin/jvm/internal/Ref$BooleanRef
    //   522: astore #4
    //   524: aload #9
    //   526: getfield L$2 : Ljava/lang/Object;
    //   529: checkcast java/util/List
    //   532: astore_3
    //   533: aload #9
    //   535: getfield L$1 : Ljava/lang/Object;
    //   538: checkcast kotlin/jvm/functions/Function2
    //   541: astore_2
    //   542: aload #9
    //   544: getfield L$0 : Ljava/lang/Object;
    //   547: checkcast [[C
    //   550: astore_1
    //   551: aload #5
    //   553: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   556: aload #5
    //   558: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   561: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   564: astore #7
    //   566: goto -> 585
    //   569: astore #7
    //   571: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   574: pop
    //   575: aload #7
    //   577: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   580: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   583: astore #7
    //   585: aload #7
    //   587: dup
    //   588: astore #5
    //   590: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   593: dup
    //   594: astore #6
    //   596: ifnonnull -> 615
    //   599: aload #5
    //   601: dup
    //   602: astore #7
    //   604: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   607: aload #7
    //   609: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   612: goto -> 841
    //   615: aload #6
    //   617: instanceof java/util/concurrent/CancellationException
    //   620: ifeq -> 662
    //   623: aload #4
    //   625: iconst_1
    //   626: putfield element : Z
    //   629: aload_0
    //   630: getfield monitor : Ljava/lang/Object;
    //   633: dup
    //   634: astore #7
    //   636: monitorenter
    //   637: aload_0
    //   638: invokespecial revoke : ()V
    //   641: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   644: pop
    //   645: aload #7
    //   647: monitorexit
    //   648: goto -> 659
    //   651: astore #8
    //   653: aload #7
    //   655: monitorexit
    //   656: aload #8
    //   658: athrow
    //   659: aload #6
    //   661: athrow
    //   662: aload #6
    //   664: instanceof java/lang/Exception
    //   667: ifeq -> 838
    //   670: aload_0
    //   671: aload #9
    //   673: dup
    //   674: aload_1
    //   675: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   678: putfield L$0 : Ljava/lang/Object;
    //   681: aload #9
    //   683: aload_2
    //   684: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   687: putfield L$1 : Ljava/lang/Object;
    //   690: aload #9
    //   692: aload_3
    //   693: putfield L$2 : Ljava/lang/Object;
    //   696: aload #9
    //   698: aload #4
    //   700: putfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   703: aload #9
    //   705: aload #5
    //   707: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   710: putfield L$4 : Ljava/lang/Object;
    //   713: aload #9
    //   715: aload #6
    //   717: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   720: putfield L$5 : Ljava/lang/Object;
    //   723: aload #9
    //   725: iconst_3
    //   726: putfield label : I
    //   729: invokespecial readCurrent : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   732: aload #10
    //   734: if_acmpne -> 797
    //   737: aload #10
    //   739: areturn
    //   740: aload #9
    //   742: getfield L$5 : Ljava/lang/Object;
    //   745: checkcast java/lang/Throwable
    //   748: pop
    //   749: aload #9
    //   751: getfield L$4 : Ljava/lang/Object;
    //   754: pop
    //   755: aload #9
    //   757: getfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   760: checkcast kotlin/jvm/internal/Ref$BooleanRef
    //   763: astore #4
    //   765: aload #9
    //   767: getfield L$2 : Ljava/lang/Object;
    //   770: checkcast java/util/List
    //   773: astore_3
    //   774: aload #9
    //   776: getfield L$1 : Ljava/lang/Object;
    //   779: checkcast kotlin/jvm/functions/Function2
    //   782: pop
    //   783: aload #9
    //   785: getfield L$0 : Ljava/lang/Object;
    //   788: checkcast [[C
    //   791: pop
    //   792: aload #5
    //   794: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   797: aload_0
    //   798: getfield monitor : Ljava/lang/Object;
    //   801: dup
    //   802: astore #7
    //   804: monitorenter
    //   805: aload_0
    //   806: iconst_0
    //   807: putfield authorized : Z
    //   810: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   813: pop
    //   814: aload #7
    //   816: monitorexit
    //   817: goto -> 828
    //   820: astore #8
    //   822: aload #7
    //   824: monitorexit
    //   825: aload #8
    //   827: athrow
    //   828: aload_0
    //   829: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.STORAGE_FAILURE : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   832: invokespecial denied : (Lcom/aibrowser/desktop/security/DesktopAppLockResult;)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   835: goto -> 841
    //   838: aload #6
    //   840: athrow
    //   841: astore #5
    //   843: aload_3
    //   844: checkcast java/lang/Iterable
    //   847: dup
    //   848: astore #6
    //   850: invokeinterface iterator : ()Ljava/util/Iterator;
    //   855: astore #7
    //   857: aload #7
    //   859: invokeinterface hasNext : ()Z
    //   864: ifeq -> 894
    //   867: aload #7
    //   869: invokeinterface next : ()Ljava/lang/Object;
    //   874: dup
    //   875: astore_3
    //   876: checkcast [C
    //   879: dup
    //   880: astore #8
    //   882: iconst_0
    //   883: iconst_0
    //   884: iconst_0
    //   885: bipush #6
    //   887: aconst_null
    //   888: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   891: goto -> 857
    //   894: aload_0
    //   895: getfield monitor : Ljava/lang/Object;
    //   898: dup
    //   899: astore #7
    //   901: monitorenter
    //   902: aload_0
    //   903: iconst_0
    //   904: putfield busy : Z
    //   907: aload_0
    //   908: invokespecial evaluateEpisode : ()V
    //   911: aload_0
    //   912: invokespecial publish : ()V
    //   915: aload #4
    //   917: getfield element : Z
    //   920: ifeq -> 936
    //   923: aload_0
    //   924: getfield mutableShield : Lkotlinx/coroutines/flow/MutableStateFlow;
    //   927: iconst_1
    //   928: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   931: invokeinterface setValue : (Ljava/lang/Object;)V
    //   936: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   939: pop
    //   940: aload #7
    //   942: monitorexit
    //   943: goto -> 952
    //   946: astore_3
    //   947: aload #7
    //   949: monitorexit
    //   950: aload_3
    //   951: athrow
    //   952: aload_0
    //   953: getfield mutex : Lkotlinx/coroutines/sync/Mutex;
    //   956: aconst_null
    //   957: iconst_1
    //   958: aconst_null
    //   959: invokestatic unlock$default : (Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)V
    //   962: goto -> 1089
    //   965: astore #6
    //   967: aload_3
    //   968: checkcast java/lang/Iterable
    //   971: dup
    //   972: astore #7
    //   974: invokeinterface iterator : ()Ljava/util/Iterator;
    //   979: astore_3
    //   980: aload_3
    //   981: invokeinterface hasNext : ()Z
    //   986: ifeq -> 1016
    //   989: aload_3
    //   990: invokeinterface next : ()Ljava/lang/Object;
    //   995: dup
    //   996: astore #8
    //   998: checkcast [C
    //   1001: dup
    //   1002: astore #5
    //   1004: iconst_0
    //   1005: iconst_0
    //   1006: iconst_0
    //   1007: bipush #6
    //   1009: aconst_null
    //   1010: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   1013: goto -> 980
    //   1016: aload_0
    //   1017: getfield monitor : Ljava/lang/Object;
    //   1020: dup
    //   1021: astore #7
    //   1023: monitorenter
    //   1024: aload_0
    //   1025: iconst_0
    //   1026: putfield busy : Z
    //   1029: aload_0
    //   1030: invokespecial evaluateEpisode : ()V
    //   1033: aload_0
    //   1034: invokespecial publish : ()V
    //   1037: aload #4
    //   1039: getfield element : Z
    //   1042: ifeq -> 1058
    //   1045: aload_0
    //   1046: getfield mutableShield : Lkotlinx/coroutines/flow/MutableStateFlow;
    //   1049: iconst_1
    //   1050: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   1053: invokeinterface setValue : (Ljava/lang/Object;)V
    //   1058: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1061: pop
    //   1062: aload #7
    //   1064: monitorexit
    //   1065: goto -> 1076
    //   1068: astore #8
    //   1070: aload #7
    //   1072: monitorexit
    //   1073: aload #8
    //   1075: athrow
    //   1076: aload_0
    //   1077: getfield mutex : Lkotlinx/coroutines/sync/Mutex;
    //   1080: aconst_null
    //   1081: iconst_1
    //   1082: aconst_null
    //   1083: invokestatic unlock$default : (Lkotlinx/coroutines/sync/Mutex;Ljava/lang/Object;ILjava/lang/Object;)V
    //   1086: aload #6
    //   1088: athrow
    //   1089: aload #5
    //   1091: areturn
    //   1092: new java/lang/IllegalStateException
    //   1095: dup
    //   1096: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   1098: invokespecial <init> : (Ljava/lang/String;)V
    //   1101: athrow
    // Exception table:
    //   from	to	target	type
    //   126	132	140	finally
    //   270	304	310	finally
    //   318	381	965	finally
    //   321	381	569	java/lang/Throwable
    //   436	496	569	java/lang/Throwable
    //   436	496	965	finally
    //   551	566	569	java/lang/Throwable
    //   551	732	965	finally
    //   637	645	651	finally
    //   792	843	965	finally
    //   805	814	820	finally
    //   902	940	946	finally
    //   1024	1062	1068	finally
  }
  
  private final Object readCurrent(Continuation<? super Unit> paramContinuation) {
    if (closingOnCancellation(new DesktopAppLockCoordinator$readCurrent$2(null), paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return closingOnCancellation(new DesktopAppLockCoordinator$readCurrent$2(null), paramContinuation); 
    closingOnCancellation(new DesktopAppLockCoordinator$readCurrent$2(null), paramContinuation);
    return Unit.INSTANCE;
  }
  
  private final DesktopAppLockLoadState safeLoad() {
    DesktopAppLockLoadState desktopAppLockLoadState;
    try {
      desktopAppLockLoadState = this.store.load();
    } catch (CancellationException cancellationException2) {
      CancellationException cancellationException1;
      throw cancellationException1 = null;
    } catch (Exception exception) {
      desktopAppLockLoadState = new DesktopAppLockLoadState.Corrupt(DesktopAppLockStorageFailure.CORRUPT_DATA);
    } 
    return desktopAppLockLoadState;
  }
  
  private final <T> Object closingOnCancellation(Function1<? super Continuation<? super T>, ? extends Object> paramFunction1, Continuation<? super T> paramContinuation) {
    Object object1;
    DesktopAppLockCoordinator$closingOnCancellation$1 desktopAppLockCoordinator$closingOnCancellation$1;
    if (paramContinuation instanceof DesktopAppLockCoordinator$closingOnCancellation$1 && ((desktopAppLockCoordinator$closingOnCancellation$1 = (DesktopAppLockCoordinator$closingOnCancellation$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopAppLockCoordinator$closingOnCancellation$1.label -= Integer.MIN_VALUE;
    } else {
      desktopAppLockCoordinator$closingOnCancellation$1 = new DesktopAppLockCoordinator$closingOnCancellation$1((Continuation)paramContinuation);
    } 
    Object object2 = desktopAppLockCoordinator$closingOnCancellation$1.result;
    Object object3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopAppLockCoordinator$closingOnCancellation$1.label) {
      case 0:
        ResultKt.throwOnFailure(object2);
        try {
          desktopAppLockCoordinator$closingOnCancellation$1.L$0 = SpillingKt.nullOutSpilledVariable(paramFunction1);
          desktopAppLockCoordinator$closingOnCancellation$1.label = 1;
          if (paramFunction1.invoke(desktopAppLockCoordinator$closingOnCancellation$1) == object3)
            return object3; 
          Object object = paramFunction1.invoke(desktopAppLockCoordinator$closingOnCancellation$1);
        } catch (CancellationException null) {
          synchronized (this.monitor) {
            revoke();
            publish();
          } 
          throw paramFunction1;
        } 
        return paramFunction1;
      case 1:
        (Function1)desktopAppLockCoordinator$closingOnCancellation$1.L$0;
        ResultKt.throwOnFailure(object2);
        object1 = object2;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private final void install(DesktopAppLockLoadState paramDesktopAppLockLoadState) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   4: ifne -> 22
    //   7: aload_0
    //   8: iconst_1
    //   9: putfield corrupt : Z
    //   12: aload_0
    //   13: aconst_null
    //   14: putfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   17: aload_0
    //   18: invokespecial revoke : ()V
    //   21: return
    //   22: aload_0
    //   23: getfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   26: dup
    //   27: ifnull -> 36
    //   30: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   33: goto -> 38
    //   36: pop
    //   37: aconst_null
    //   38: aload_1
    //   39: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   42: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   45: invokevirtual getMode : ()Lcom/aibrowser/desktop/security/DesktopAppLockMode;
    //   48: if_acmpne -> 83
    //   51: aload_0
    //   52: getfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   55: dup
    //   56: ifnull -> 65
    //   59: invokevirtual getCredential : ()Lcom/aibrowser/desktop/security/DesktopAppLockCredential;
    //   62: goto -> 67
    //   65: pop
    //   66: aconst_null
    //   67: aload_1
    //   68: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   71: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   74: invokevirtual getCredential : ()Lcom/aibrowser/desktop/security/DesktopAppLockCredential;
    //   77: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   80: ifne -> 88
    //   83: aload_0
    //   84: iconst_0
    //   85: putfield authorized : Z
    //   88: aload_0
    //   89: aload_1
    //   90: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   93: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   96: putfield aggregate : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   99: aload_0
    //   100: iconst_0
    //   101: putfield corrupt : Z
    //   104: aload_0
    //   105: getfield cooldown : Lcom/aibrowser/desktop/security/DesktopAppLockCooldownTracker;
    //   108: aload_1
    //   109: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   112: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   115: invokevirtual getCooldownUntilEpochMillis : ()J
    //   118: invokevirtual observe : (J)V
    //   121: return
  }
  
  private final DesktopAppLockAggregate ready(DesktopAppLockMode paramDesktopAppLockMode) {
    synchronized (this.monitor) {
      DesktopAppLockAggregate desktopAppLockAggregate1 = this.aggregate;
      DesktopAppLockAggregate desktopAppLockAggregate2 = desktopAppLockAggregate1;
      return (this.aggregate != null) ? (((this.started && !this.stopped && !this.corrupt && !this.resetting && this.resetCleanup == null && !this.sensitiveCleanupFailed && !this.sensitiveDetached && desktopAppLockAggregate2.getMode() == paramDesktopAppLockMode)) ? desktopAppLockAggregate1 : null) : null;
    } 
  }
  
  private final DesktopAppLockResult denied(DesktopAppLockResult paramDesktopAppLockResult) {
    synchronized (this.monitor) {
      paramDesktopAppLockResult = this.corrupt ? DesktopAppLockResult.CORRUPT : paramDesktopAppLockResult;
      return paramDesktopAppLockResult;
    } 
  }
  
  private final boolean cooling() {
    synchronized (this.monitor) {
      return (this.cooldown.remaining() > 0L);
    } 
  }
  
  private final Object checkPassword(char[] paramArrayOfchar, DesktopAppLockAggregate paramDesktopAppLockAggregate, Continuation<? super DesktopAppLockResult> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockCoordinator$checkPassword$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator$checkPassword$1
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
    //   38: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$checkPassword$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 356, 0 -> 92, 1 -> 151, 2 -> 257
    //   92: aload_3
    //   93: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   96: aload_0
    //   97: getfield dispatcher : Lkotlinx/coroutines/CoroutineDispatcher;
    //   100: checkcast kotlin/coroutines/CoroutineContext
    //   103: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$checkPassword$2
    //   106: dup
    //   107: aload_0
    //   108: aload_1
    //   109: aload_2
    //   110: aconst_null
    //   111: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;[CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)V
    //   114: checkcast kotlin/jvm/functions/Function2
    //   117: aload #4
    //   119: dup
    //   120: aload_1
    //   121: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   124: putfield L$0 : Ljava/lang/Object;
    //   127: aload #4
    //   129: aload_2
    //   130: putfield L$1 : Ljava/lang/Object;
    //   133: aload #4
    //   135: iconst_1
    //   136: putfield label : I
    //   139: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   142: dup
    //   143: aload #5
    //   145: if_acmpne -> 174
    //   148: aload #5
    //   150: areturn
    //   151: aload #4
    //   153: getfield L$1 : Ljava/lang/Object;
    //   156: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   159: astore_2
    //   160: aload #4
    //   162: getfield L$0 : Ljava/lang/Object;
    //   165: checkcast [C
    //   168: astore_1
    //   169: aload_3
    //   170: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   173: aload_3
    //   174: checkcast com/aibrowser/desktop/security/DesktopPasswordVerification
    //   177: getstatic com/aibrowser/desktop/security/DesktopAppLockCoordinator$WhenMappings.$EnumSwitchMapping$0 : [I
    //   180: swap
    //   181: invokevirtual ordinal : ()I
    //   184: iaload
    //   185: tableswitch default -> 348, 1 -> 216, 2 -> 218, 3 -> 284, 4 -> 318
    //   216: aconst_null
    //   217: areturn
    //   218: aload_0
    //   219: aload_2
    //   220: aload #4
    //   222: dup
    //   223: aload_1
    //   224: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   227: putfield L$0 : Ljava/lang/Object;
    //   230: aload #4
    //   232: aload_2
    //   233: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   236: putfield L$1 : Ljava/lang/Object;
    //   239: aload #4
    //   241: iconst_2
    //   242: putfield label : I
    //   245: invokespecial wrongPassword : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   248: dup
    //   249: aload #5
    //   251: if_acmpne -> 280
    //   254: aload #5
    //   256: areturn
    //   257: aload #4
    //   259: getfield L$1 : Ljava/lang/Object;
    //   262: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   265: pop
    //   266: aload #4
    //   268: getfield L$0 : Ljava/lang/Object;
    //   271: checkcast [C
    //   274: pop
    //   275: aload_3
    //   276: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   279: aload_3
    //   280: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   283: areturn
    //   284: aload_0
    //   285: getfield monitor : Ljava/lang/Object;
    //   288: dup
    //   289: astore_1
    //   290: monitorenter
    //   291: aload_0
    //   292: iconst_1
    //   293: putfield corrupt : Z
    //   296: aload_0
    //   297: invokespecial revoke : ()V
    //   300: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   303: pop
    //   304: aload_1
    //   305: monitorexit
    //   306: goto -> 314
    //   309: astore_2
    //   310: aload_1
    //   311: monitorexit
    //   312: aload_2
    //   313: athrow
    //   314: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.CORRUPT : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   317: areturn
    //   318: aload_0
    //   319: getfield monitor : Ljava/lang/Object;
    //   322: dup
    //   323: astore_1
    //   324: monitorenter
    //   325: aload_0
    //   326: iconst_0
    //   327: putfield authorized : Z
    //   330: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   333: pop
    //   334: aload_1
    //   335: monitorexit
    //   336: goto -> 344
    //   339: astore_2
    //   340: aload_1
    //   341: monitorexit
    //   342: aload_2
    //   343: athrow
    //   344: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   347: areturn
    //   348: new kotlin/NoWhenBranchMatchedException
    //   351: dup
    //   352: invokespecial <init> : ()V
    //   355: athrow
    //   356: new java/lang/IllegalStateException
    //   359: dup
    //   360: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   362: invokespecial <init> : (Ljava/lang/String;)V
    //   365: athrow
    // Exception table:
    //   from	to	target	type
    //   291	304	309	finally
    //   325	334	339	finally
  }
  
  private final Object wrongPassword(DesktopAppLockAggregate paramDesktopAppLockAggregate, Continuation<? super DesktopAppLockResult> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockCoordinator$wrongPassword$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator$wrongPassword$1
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
    //   38: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$wrongPassword$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 227, 0 -> 88, 1 -> 143
    //   88: aload_3
    //   89: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   92: new kotlin/jvm/internal/Ref$LongRef
    //   95: dup
    //   96: invokespecial <init> : ()V
    //   99: astore_2
    //   100: aload_0
    //   101: aload_1
    //   102: aload_0
    //   103: aload_2
    //   104: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/jvm/internal/Ref$LongRef;)Lkotlin/jvm/functions/Function1;
    //   109: aload #4
    //   111: dup
    //   112: aload_1
    //   113: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   116: putfield L$0 : Ljava/lang/Object;
    //   119: aload #4
    //   121: aload_2
    //   122: putfield L$1$5f790d9c : Lkotlin/jvm/internal/Ref$LongRef;
    //   125: aload #4
    //   127: iconst_1
    //   128: putfield label : I
    //   131: invokespecial mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   134: dup
    //   135: aload #5
    //   137: if_acmpne -> 166
    //   140: aload #5
    //   142: areturn
    //   143: aload #4
    //   145: getfield L$1$5f790d9c : Lkotlin/jvm/internal/Ref$LongRef;
    //   148: checkcast kotlin/jvm/internal/Ref$LongRef
    //   151: astore_2
    //   152: aload #4
    //   154: getfield L$0 : Ljava/lang/Object;
    //   157: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   160: pop
    //   161: aload_3
    //   162: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   165: aload_3
    //   166: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   169: astore_1
    //   170: aload_0
    //   171: getfield monitor : Ljava/lang/Object;
    //   174: dup
    //   175: astore_3
    //   176: monitorenter
    //   177: aload_0
    //   178: iconst_0
    //   179: putfield authorized : Z
    //   182: aload_1
    //   183: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   186: if_acmpne -> 200
    //   189: aload_0
    //   190: getfield cooldown : Lcom/aibrowser/desktop/security/DesktopAppLockCooldownTracker;
    //   193: aload_2
    //   194: getfield element : J
    //   197: invokevirtual begin : (J)V
    //   200: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   203: pop
    //   204: aload_3
    //   205: monitorexit
    //   206: goto -> 214
    //   209: astore_1
    //   210: aload_3
    //   211: monitorexit
    //   212: aload_1
    //   213: athrow
    //   214: aload_1
    //   215: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   218: if_acmpne -> 225
    //   221: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.WRONG_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   224: areturn
    //   225: aload_1
    //   226: areturn
    //   227: new java/lang/IllegalStateException
    //   230: dup
    //   231: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   233: invokespecial <init> : (Ljava/lang/String;)V
    //   236: athrow
    // Exception table:
    //   from	to	target	type
    //   177	204	209	finally
  }
  
  private final Object mutate(DesktopAppLockAggregate paramDesktopAppLockAggregate, Function1<? super DesktopAppLockAggregate, DesktopAppLockAggregate> paramFunction1, Continuation<? super DesktopAppLockResult> paramContinuation) {
    // Byte code:
    //   0: aload_3
    //   1: instanceof com/aibrowser/desktop/security/DesktopAppLockCoordinator$mutate$1
    //   4: ifeq -> 38
    //   7: aload_3
    //   8: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator$mutate$1
    //   11: dup
    //   12: astore #7
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #7
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$mutate$1
    //   41: dup
    //   42: aload_0
    //   43: aload_3
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
    //   47: astore #7
    //   49: aload #7
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #6
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #8
    //   61: aload #7
    //   63: getfield label : I
    //   66: tableswitch default -> 395, 0 -> 88, 1 -> 208
    //   88: aload #6
    //   90: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   93: new kotlin/jvm/internal/Ref$ObjectRef
    //   96: dup
    //   97: invokespecial <init> : ()V
    //   100: astore_3
    //   101: new kotlin/jvm/internal/Ref$ObjectRef
    //   104: dup
    //   105: invokespecial <init> : ()V
    //   108: astore #4
    //   110: new kotlin/jvm/internal/Ref$BooleanRef
    //   113: dup
    //   114: invokespecial <init> : ()V
    //   117: astore #5
    //   119: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
    //   122: aload_0
    //   123: getfield dispatcher : Lkotlinx/coroutines/CoroutineDispatcher;
    //   126: checkcast kotlin/coroutines/CoroutineContext
    //   129: invokevirtual plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    //   132: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$mutate$loaded$1
    //   135: dup
    //   136: aload_0
    //   137: aload_1
    //   138: aload_2
    //   139: aload_3
    //   140: aload #5
    //   142: aload #4
    //   144: aconst_null
    //   145: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    //   148: checkcast kotlin/jvm/functions/Function2
    //   151: aload #7
    //   153: dup
    //   154: aload_1
    //   155: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   158: putfield L$0 : Ljava/lang/Object;
    //   161: aload #7
    //   163: aload_2
    //   164: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   167: putfield L$1 : Ljava/lang/Object;
    //   170: aload #7
    //   172: aload_3
    //   173: putfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   176: aload #7
    //   178: aload #4
    //   180: putfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   183: aload #7
    //   185: aload #5
    //   187: putfield L$4$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   190: aload #7
    //   192: iconst_1
    //   193: putfield label : I
    //   196: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   199: dup
    //   200: aload #8
    //   202: if_acmpne -> 262
    //   205: aload #8
    //   207: areturn
    //   208: aload #7
    //   210: getfield L$4$5f790d9c : Lkotlin/jvm/internal/Ref$BooleanRef;
    //   213: checkcast kotlin/jvm/internal/Ref$BooleanRef
    //   216: astore #5
    //   218: aload #7
    //   220: getfield L$3$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   223: checkcast kotlin/jvm/internal/Ref$ObjectRef
    //   226: astore #4
    //   228: aload #7
    //   230: getfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
    //   233: checkcast kotlin/jvm/internal/Ref$ObjectRef
    //   236: astore_3
    //   237: aload #7
    //   239: getfield L$1 : Ljava/lang/Object;
    //   242: checkcast kotlin/jvm/functions/Function1
    //   245: pop
    //   246: aload #7
    //   248: getfield L$0 : Ljava/lang/Object;
    //   251: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   254: pop
    //   255: aload #6
    //   257: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   260: aload #6
    //   262: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
    //   265: astore_1
    //   266: aload_0
    //   267: getfield monitor : Ljava/lang/Object;
    //   270: dup
    //   271: astore_2
    //   272: monitorenter
    //   273: aload_0
    //   274: aload_1
    //   275: invokespecial install : (Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;)V
    //   278: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   281: pop
    //   282: aload_2
    //   283: monitorexit
    //   284: goto -> 292
    //   287: astore_1
    //   288: aload_2
    //   289: monitorexit
    //   290: aload_1
    //   291: athrow
    //   292: aload #4
    //   294: getfield element : Ljava/lang/Object;
    //   297: checkcast java/util/concurrent/CancellationException
    //   300: dup
    //   301: ifnull -> 307
    //   304: dup
    //   305: astore_1
    //   306: athrow
    //   307: pop
    //   308: aload #7
    //   310: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   315: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   318: aload_1
    //   319: instanceof com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   322: ifne -> 329
    //   325: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.CORRUPT : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   328: areturn
    //   329: aload #5
    //   331: getfield element : Z
    //   334: ifeq -> 391
    //   337: aload_3
    //   338: getfield element : Ljava/lang/Object;
    //   341: ifnull -> 361
    //   344: aload_1
    //   345: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   348: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   351: aload_3
    //   352: getfield element : Ljava/lang/Object;
    //   355: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   358: ifne -> 391
    //   361: aload_0
    //   362: getfield monitor : Ljava/lang/Object;
    //   365: dup
    //   366: astore_2
    //   367: monitorenter
    //   368: aload_0
    //   369: iconst_0
    //   370: putfield authorized : Z
    //   373: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   376: pop
    //   377: aload_2
    //   378: monitorexit
    //   379: goto -> 387
    //   382: astore_1
    //   383: aload_2
    //   384: monitorexit
    //   385: aload_1
    //   386: athrow
    //   387: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.STORAGE_FAILURE : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   390: areturn
    //   391: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   394: areturn
    //   395: new java/lang/IllegalStateException
    //   398: dup
    //   399: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   401: invokespecial <init> : (Ljava/lang/String;)V
    //   404: athrow
    // Exception table:
    //   from	to	target	type
    //   273	282	287	finally
    //   368	377	382	finally
  }
  
  private final Object authenticate(DesktopAppLockPlatformOperation paramDesktopAppLockPlatformOperation, Continuation<? super Boolean> paramContinuation) {
    synchronized (this.monitor) {
      this.authorized = false;
    } 
    return this.platformAuthenticator.authenticate(paramDesktopAppLockPlatformOperation, paramContinuation);
  }
  
  private final void revoke() {
    long l = this.revocation;
    this.revocation = l + 1L;
    this.authorized = false;
    this.blockedReveal = true;
    this.mutableShield.setValue(Boolean.TRUE);
  }
  
  private final void evaluateEpisode() {
    if (this.absence.evaluate() && (this.authorized || this.operationGeneration == this.revocation))
      revoke(); 
  }
  
  private final DesktopAppLockState authenticationPhase() {
    long l;
    return (DesktopAppLockState)(((l = this.cooldown.remaining()) > 0L) ? new DesktopAppLockState.Cooldown(this.cooldown.remaining()) : (this.authorized ? DesktopAppLockState.Unlocked.INSTANCE : DesktopAppLockState.Locked.INSTANCE));
  }
  
  private final void publish() {
    DesktopAppLockAggregate desktopAppLockAggregate = this.aggregate;
    if ((new DesktopAppLockPhaseSnapshot(this.resetting, this.corrupt, this.started, (desktopAppLockAggregate != null), this.stopped, (this.busy && this.operationGeneration == this.revocation), (desktopAppLockAggregate != null) ? desktopAppLockAggregate.getMode() : null)).fixedPhase() == null)
      (new DesktopAppLockPhaseSnapshot(this.resetting, this.corrupt, this.started, (desktopAppLockAggregate != null), this.stopped, (this.busy && this.operationGeneration == this.revocation), (desktopAppLockAggregate != null) ? desktopAppLockAggregate.getMode() : null)).fixedPhase(); 
    DesktopAppLockState desktopAppLockState = authenticationPhase();
    DesktopAppLockPublication desktopAppLockPublication;
    if (!(desktopAppLockPublication = DesktopAppLockCoordinatorKt.access$renderDesktopAppLockPublication(desktopAppLockAggregate, this.corrupt, desktopAppLockState, new DesktopAppLockRevealSnapshot(this.active, this.blockedReveal, (this.resetCleanup != null), this.sensitiveCleanupFailed, this.sensitiveDetached))).getReveal())
      this.mutableShield.setValue(Boolean.TRUE); 
    this.mutablePolicy.setValue(desktopAppLockPublication.getPolicy());
    this.mutableState.setValue(desktopAppLockPublication.getPhase());
    if (desktopAppLockPublication.getReveal())
      this.mutableShield.setValue(Boolean.FALSE); 
  }
  
  private static final void registerSensitiveAccessRevocation$lambda$1(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, SensitiveRegistration paramSensitiveRegistration) {
    synchronized (paramDesktopAppLockCoordinator.monitor) {
      paramDesktopAppLockCoordinator.sensitiveRegistration = null;
      paramDesktopAppLockCoordinator.sensitiveDetached = true;
      paramDesktopAppLockCoordinator.revoke();
      paramDesktopAppLockCoordinator.publish();
      DesktopSensitiveAccessRevocation desktopSensitiveAccessRevocation1;
      (DesktopSensitiveAccessRevocation)(desktopSensitiveAccessRevocation1 = (DesktopSensitiveAccessRevocation)paramSensitiveRegistration.getBoundary().get());
      paramSensitiveRegistration.getBoundary().clear();
      desktopSensitiveAccessRevocation1 = (paramDesktopAppLockCoordinator.sensitiveRegistration != paramSensitiveRegistration || !paramSensitiveRegistration.getAttached().compareAndSet(true, false)) ? null : desktopSensitiveAccessRevocation1;
    } 
    DesktopSensitiveAccessRevocation desktopSensitiveAccessRevocation;
    if ((desktopSensitiveAccessRevocation = desktopSensitiveAccessRevocation1) != null) {
      boolean bool = DesktopAppLockCoordinatorKt.access$acknowledgeSensitiveRevocation(desktopSensitiveAccessRevocation, paramDesktopAppLockCoordinator.monotonicClock);
      synchronized (paramDesktopAppLockCoordinator.monitor) {
        if (!bool)
          paramDesktopAppLockCoordinator.sensitiveCleanupFailed = true; 
        paramDesktopAppLockCoordinator.publish();
        return;
      } 
    } 
  }
  
  private static final Unit dialogListener$lambda$0(DesktopAppLockCoordinator paramDesktopAppLockCoordinator) {
    synchronized (paramDesktopAppLockCoordinator.monitor) {
      paramDesktopAppLockCoordinator.evaluateEpisode();
      paramDesktopAppLockCoordinator.publish();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit _init_$lambda$0(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, Throwable paramThrowable) {
    paramDesktopAppLockCoordinator.dialogListener.close();
    synchronized (paramDesktopAppLockCoordinator.monitor) {
      paramDesktopAppLockCoordinator.stopped = true;
      paramDesktopAppLockCoordinator.revoke();
      paramDesktopAppLockCoordinator.publish();
    } 
    return Unit.INSTANCE;
  }
  
  private static final DesktopAppLockAggregate wrongPassword$lambda$0(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, Ref.LongRef paramLongRef, DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockAggregate, "it");
    DesktopWrongPasswordPlan desktopWrongPasswordPlan1 = DesktopAppLockCoordinatorKt.access$planWrongPassword(paramDesktopAppLockAggregate, RangesKt.coerceAtLeast(((Number)paramDesktopAppLockCoordinator.wallClock.invoke()).longValue(), 0L));
    DesktopWrongPasswordPlan desktopWrongPasswordPlan2 = desktopWrongPasswordPlan1;
    paramLongRef.element = desktopWrongPasswordPlan2.getDuration();
    return desktopWrongPasswordPlan1.getAggregate();
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\003\b\002\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\037\020\002\032\020\022\f\022\n \007*\004\030\0010\0030\0030\006¢\006\b\n\000\032\004\b\b\020\tR\021\020\n\032\0020\013¢\006\b\n\000\032\004\b\f\020\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$SensitiveRegistration;", "", "boundary", "Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;)V", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "getBoundary", "()Ljava/lang/ref/WeakReference;", "attached", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getAttached", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "AI Browser:desktop-app"})
  private static final class SensitiveRegistration {
    private final WeakReference<DesktopSensitiveAccessRevocation> boundary;
    
    private final AtomicBoolean attached;
    
    public SensitiveRegistration(DesktopSensitiveAccessRevocation param1DesktopSensitiveAccessRevocation) {
      this.boundary = new WeakReference<>(param1DesktopSensitiveAccessRevocation);
      this.attached = new AtomicBoolean(true);
    }
    
    public final WeakReference<DesktopSensitiveAccessRevocation> getBoundary() {
      return this.boundary;
    }
    
    public final AtomicBoolean getAttached() {
      return this.attached;
    }
  }
  
  @DebugMetadata(f = "AI", l = {940, 941, 954}, nl = {941, 939, 955}, i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"inputs", "action", "copies", "canceled", "$this$attempt_u24lambda_u243", "inputs", "action", "copies", "canceled", "$this$attempt_u24lambda_u243", "inputs", "action", "copies", "canceled", "outcome", "failure"}, m = "attempt", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$attempt$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Object L$2;
    
    Ref.BooleanRef L$3$5f790d9c;
    
    Object L$4;
    
    Object L$5;
    
    int label;
    
    DesktopAppLockCoordinator$attempt$1(Continuation<? super DesktopAppLockCoordinator$attempt$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.access$attempt(DesktopAppLockCoordinator.this, null, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {743, 745, 747}, nl = {1172, 747, 746}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$changePassword$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
  static final class DesktopAppLockCoordinator$changePassword$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$1;
    
    private Object L$2;
    
    private int label;
    
    DesktopAppLockCoordinator$changePassword$2(Continuation<? super DesktopAppLockCoordinator$changePassword$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast java/util/List
      //   7: astore_2
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: astore #4
      //   13: aload_0
      //   14: getfield label : I
      //   17: tableswitch default -> 367, 0 -> 48, 1 -> 138, 2 -> 253, 3 -> 326
      //   48: aload_1
      //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   52: aload_0
      //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   59: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   62: dup
      //   63: ifnonnull -> 77
      //   66: pop
      //   67: aload_0
      //   68: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   71: aconst_null
      //   72: iconst_1
      //   73: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   76: areturn
      //   77: astore_3
      //   78: aload_0
      //   79: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   82: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   85: ifeq -> 92
      //   88: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   91: areturn
      //   92: aload_0
      //   93: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   96: aload_2
      //   97: iconst_0
      //   98: invokeinterface get : (I)Ljava/lang/Object;
      //   103: checkcast [C
      //   106: aload_3
      //   107: aload_0
      //   108: checkcast kotlin/coroutines/Continuation
      //   111: aload_0
      //   112: aload_2
      //   113: putfield L$0 : Ljava/lang/Object;
      //   116: aload_0
      //   117: aload_3
      //   118: putfield L$1 : Ljava/lang/Object;
      //   121: aload_0
      //   122: iconst_1
      //   123: putfield label : I
      //   126: invokestatic access$checkPassword : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;[CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   129: dup
      //   130: aload #4
      //   132: if_acmpne -> 151
      //   135: aload #4
      //   137: areturn
      //   138: aload_0
      //   139: getfield L$1 : Ljava/lang/Object;
      //   142: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   145: astore_3
      //   146: aload_1
      //   147: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   150: aload_1
      //   151: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   154: dup
      //   155: ifnull -> 161
      //   158: dup
      //   159: astore_1
      //   160: areturn
      //   161: pop
      //   162: aload_2
      //   163: iconst_1
      //   164: invokeinterface get : (I)Ljava/lang/Object;
      //   169: checkcast [C
      //   172: aload_2
      //   173: iconst_2
      //   174: invokeinterface get : (I)Ljava/lang/Object;
      //   179: checkcast [C
      //   182: invokestatic access$validateDesktopPassword : ([C[C)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   185: dup
      //   186: ifnull -> 192
      //   189: dup
      //   190: astore_1
      //   191: areturn
      //   192: pop
      //   193: aload_0
      //   194: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   197: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
      //   200: checkcast kotlin/coroutines/CoroutineContext
      //   203: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$changePassword$2$credential$1
      //   206: dup
      //   207: aload_0
      //   208: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   211: aload_2
      //   212: aconst_null
      //   213: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
      //   216: checkcast kotlin/jvm/functions/Function2
      //   219: aload_0
      //   220: checkcast kotlin/coroutines/Continuation
      //   223: aload_0
      //   224: aload_2
      //   225: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   228: putfield L$0 : Ljava/lang/Object;
      //   231: aload_0
      //   232: aload_3
      //   233: putfield L$1 : Ljava/lang/Object;
      //   236: aload_0
      //   237: iconst_2
      //   238: putfield label : I
      //   241: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   244: dup
      //   245: aload #4
      //   247: if_acmpne -> 266
      //   250: aload #4
      //   252: areturn
      //   253: aload_0
      //   254: getfield L$1 : Ljava/lang/Object;
      //   257: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   260: astore_3
      //   261: aload_1
      //   262: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   265: aload_1
      //   266: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   269: astore_1
      //   270: aload_0
      //   271: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   274: aload_3
      //   275: aload_1
      //   276: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;)Lkotlin/jvm/functions/Function1;
      //   281: aload_0
      //   282: checkcast kotlin/coroutines/Continuation
      //   285: aload_0
      //   286: aload_2
      //   287: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   290: putfield L$0 : Ljava/lang/Object;
      //   293: aload_0
      //   294: aload_3
      //   295: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   298: putfield L$1 : Ljava/lang/Object;
      //   301: aload_0
      //   302: aload_1
      //   303: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   306: putfield L$2 : Ljava/lang/Object;
      //   309: aload_0
      //   310: iconst_3
      //   311: putfield label : I
      //   314: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   317: dup
      //   318: aload #4
      //   320: if_acmpne -> 347
      //   323: aload #4
      //   325: areturn
      //   326: aload_0
      //   327: getfield L$2 : Ljava/lang/Object;
      //   330: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   333: pop
      //   334: aload_0
      //   335: getfield L$1 : Ljava/lang/Object;
      //   338: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   341: pop
      //   342: aload_1
      //   343: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   346: aload_1
      //   347: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   350: dup
      //   351: astore_1
      //   352: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   355: if_acmpne -> 365
      //   358: aload_0
      //   359: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   362: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   365: aload_1
      //   366: areturn
      //   367: new java/lang/IllegalStateException
      //   370: dup
      //   371: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   373: invokespecial <init> : (Ljava/lang/String;)V
      //   376: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$changePassword$2 desktopAppLockCoordinator$changePassword$2;
      (desktopAppLockCoordinator$changePassword$2 = new DesktopAppLockCoordinator$changePassword$2((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$changePassword$2;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$2(DesktopAppLockCredential param1DesktopAppLockCredential, DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      return DesktopAppLockAggregate.copy$default$5eaee76d(param1DesktopAppLockAggregate, 0, null, param1DesktopAppLockCredential, false, null, 0, 0L, 27);
    }
    
    @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$changePassword$2$credential$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class DesktopAppLockCoordinator$changePassword$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
      private int label;
      
      DesktopAppLockCoordinator$changePassword$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$changePassword$2$credential$1> param1Continuation) {
        super(2, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(param1Object);
        return DesktopAppLockCoordinator.this.verifier.create(this.$copies.get(1), this.$copies.get(2));
      }
      
      public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new DesktopAppLockCoordinator$changePassword$2$credential$1(this.$copies, (Continuation)param1Continuation);
      }
    }
  }
  
  @DebugMetadata(f = "AI", l = {1034, 1037}, nl = {1035, 1040}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"password", "current", "password", "current"}, m = "checkPassword", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$checkPassword$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    int label;
    
    DesktopAppLockCoordinator$checkPassword$1(Continuation<? super DesktopAppLockCoordinator$checkPassword$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.this.checkPassword(null, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$checkPassword$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopPasswordVerification;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$checkPassword$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopPasswordVerification>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$checkPassword$2(char[] param1ArrayOfchar, DesktopAppLockAggregate param1DesktopAppLockAggregate, Continuation<? super DesktopAppLockCoordinator$checkPassword$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      if (this.$current.getCredential() == null) {
        this.$current.getCredential();
        param1Object = "Required value was null.";
        throw new IllegalArgumentException(param1Object.toString());
      } 
      return this.$password.verifyResult((char[])this.$current.getCredential(), this.$current.getCredential());
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$checkPassword$2(this.$password, this.$current, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {995}, nl = {996}, i = {0}, s = {"L$0"}, n = {"action"}, m = "closingOnCancellation", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$closingOnCancellation$1<T> extends ContinuationImpl {
    Object L$0;
    
    int label;
    
    DesktopAppLockCoordinator$closingOnCancellation$1(Continuation<? super DesktopAppLockCoordinator$closingOnCancellation$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.access$closingOnCancellation(DesktopAppLockCoordinator.this, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {721, 722, 723}, nl = {722, 723, 731}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configure$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
  static final class DesktopAppLockCoordinator$configure$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$1;
    
    private Object L$2;
    
    private int label;
    
    DesktopAppLockCoordinator$configure$2(boolean param1Boolean, DesktopAppLockTimeout param1DesktopAppLockTimeout, Continuation<? super DesktopAppLockCoordinator$configure$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast java/util/List
      //   7: astore_2
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: astore #4
      //   13: aload_0
      //   14: getfield label : I
      //   17: tableswitch default -> 362, 0 -> 48, 1 -> 154, 2 -> 240, 3 -> 321
      //   48: aload_1
      //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   52: aload_0
      //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.DISABLED : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   59: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   62: dup
      //   63: ifnonnull -> 77
      //   66: pop
      //   67: aload_0
      //   68: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   71: aconst_null
      //   72: iconst_1
      //   73: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   76: areturn
      //   77: astore_3
      //   78: aload_2
      //   79: iconst_0
      //   80: invokeinterface get : (I)Ljava/lang/Object;
      //   85: checkcast [C
      //   88: aload_2
      //   89: iconst_1
      //   90: invokeinterface get : (I)Ljava/lang/Object;
      //   95: checkcast [C
      //   98: invokestatic access$validateDesktopPassword : ([C[C)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   101: dup
      //   102: ifnull -> 108
      //   105: dup
      //   106: astore_1
      //   107: areturn
      //   108: pop
      //   109: aload_0
      //   110: getfield $quickUnlockEnabled : Z
      //   113: ifeq -> 180
      //   116: aload_0
      //   117: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   120: invokestatic access$getPlatformAuthenticator$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;
      //   123: aload_0
      //   124: checkcast kotlin/coroutines/Continuation
      //   127: aload_0
      //   128: aload_2
      //   129: putfield L$0 : Ljava/lang/Object;
      //   132: aload_0
      //   133: aload_3
      //   134: putfield L$1 : Ljava/lang/Object;
      //   137: aload_0
      //   138: iconst_1
      //   139: putfield label : I
      //   142: invokevirtual available : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   145: dup
      //   146: aload #4
      //   148: if_acmpne -> 167
      //   151: aload #4
      //   153: areturn
      //   154: aload_0
      //   155: getfield L$1 : Ljava/lang/Object;
      //   158: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   161: astore_3
      //   162: aload_1
      //   163: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   166: aload_1
      //   167: checkcast java/lang/Boolean
      //   170: invokevirtual booleanValue : ()Z
      //   173: ifne -> 180
      //   176: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   179: areturn
      //   180: aload_0
      //   181: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   184: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
      //   187: checkcast kotlin/coroutines/CoroutineContext
      //   190: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$configure$2$credential$1
      //   193: dup
      //   194: aload_0
      //   195: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   198: aload_2
      //   199: aconst_null
      //   200: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
      //   203: checkcast kotlin/jvm/functions/Function2
      //   206: aload_0
      //   207: checkcast kotlin/coroutines/Continuation
      //   210: aload_0
      //   211: aload_2
      //   212: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   215: putfield L$0 : Ljava/lang/Object;
      //   218: aload_0
      //   219: aload_3
      //   220: putfield L$1 : Ljava/lang/Object;
      //   223: aload_0
      //   224: iconst_2
      //   225: putfield label : I
      //   228: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   231: dup
      //   232: aload #4
      //   234: if_acmpne -> 253
      //   237: aload #4
      //   239: areturn
      //   240: aload_0
      //   241: getfield L$1 : Ljava/lang/Object;
      //   244: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   247: astore_3
      //   248: aload_1
      //   249: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   252: aload_1
      //   253: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   256: astore_1
      //   257: aload_0
      //   258: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   261: aload_3
      //   262: aload_1
      //   263: aload_0
      //   264: getfield $quickUnlockEnabled : Z
      //   267: aload_0
      //   268: getfield $timeout : Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
      //   271: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;)Lkotlin/jvm/functions/Function1;
      //   276: aload_0
      //   277: checkcast kotlin/coroutines/Continuation
      //   280: aload_0
      //   281: aload_2
      //   282: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   285: putfield L$0 : Ljava/lang/Object;
      //   288: aload_0
      //   289: aload_3
      //   290: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   293: putfield L$1 : Ljava/lang/Object;
      //   296: aload_0
      //   297: aload_1
      //   298: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   301: putfield L$2 : Ljava/lang/Object;
      //   304: aload_0
      //   305: iconst_3
      //   306: putfield label : I
      //   309: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   312: dup
      //   313: aload #4
      //   315: if_acmpne -> 342
      //   318: aload #4
      //   320: areturn
      //   321: aload_0
      //   322: getfield L$2 : Ljava/lang/Object;
      //   325: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   328: pop
      //   329: aload_0
      //   330: getfield L$1 : Ljava/lang/Object;
      //   333: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   336: pop
      //   337: aload_1
      //   338: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   341: aload_1
      //   342: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   345: dup
      //   346: astore_1
      //   347: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   350: if_acmpne -> 360
      //   353: aload_0
      //   354: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   357: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   360: aload_1
      //   361: areturn
      //   362: new java/lang/IllegalStateException
      //   365: dup
      //   366: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   368: invokespecial <init> : (Ljava/lang/String;)V
      //   371: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$configure$2 desktopAppLockCoordinator$configure$2;
      (desktopAppLockCoordinator$configure$2 = new DesktopAppLockCoordinator$configure$2(this.$quickUnlockEnabled, this.$timeout, (Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$configure$2;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockCredential param1DesktopAppLockCredential, boolean param1Boolean, DesktopAppLockTimeout param1DesktopAppLockTimeout, DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      DesktopAppLockMode desktopAppLockMode = DesktopAppLockMode.MASTER_PASSWORD;
      return new DesktopAppLockAggregate(0, desktopAppLockMode, param1DesktopAppLockCredential, param1Boolean, param1DesktopAppLockTimeout, 0, 0L, 97);
    }
    
    @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configure$2$credential$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class DesktopAppLockCoordinator$configure$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
      private int label;
      
      DesktopAppLockCoordinator$configure$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$configure$2$credential$1> param1Continuation) {
        super(2, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(param1Object);
        return DesktopAppLockCoordinator.this.verifier.create(this.$copies.get(0), this.$copies.get(1));
      }
      
      public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new DesktopAppLockCoordinator$configure$2$credential$1(this.$copies, (Continuation)param1Continuation);
      }
    }
  }
  
  @DebugMetadata(f = "AI", l = {780, 786, 794}, nl = {784, 788, 795}, i = {0, 0, 1, 1, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, n = {"copies", "current", "copies", "current", "copies", "current", "credential"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configureLegacyFallback$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
  static final class DesktopAppLockCoordinator$configureLegacyFallback$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$1;
    
    private Object L$2;
    
    private int label;
    
    DesktopAppLockCoordinator$configureLegacyFallback$2(Continuation<? super DesktopAppLockCoordinator$configureLegacyFallback$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast java/util/List
      //   7: astore_2
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: astore #6
      //   13: aload_0
      //   14: getfield label : I
      //   17: tableswitch default -> 421, 0 -> 48, 1 -> 148, 2 -> 234, 3 -> 378
      //   48: aload_1
      //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   52: aload_0
      //   53: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   56: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.LEGACY_PLATFORM_ONLY : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   59: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   62: dup
      //   63: ifnonnull -> 77
      //   66: pop
      //   67: aload_0
      //   68: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   71: aconst_null
      //   72: iconst_1
      //   73: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   76: areturn
      //   77: astore_3
      //   78: aload_2
      //   79: iconst_0
      //   80: invokeinterface get : (I)Ljava/lang/Object;
      //   85: checkcast [C
      //   88: aload_2
      //   89: iconst_1
      //   90: invokeinterface get : (I)Ljava/lang/Object;
      //   95: checkcast [C
      //   98: invokestatic access$validateDesktopPassword : ([C[C)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   101: dup
      //   102: ifnull -> 109
      //   105: dup
      //   106: astore #5
      //   108: areturn
      //   109: pop
      //   110: aload_0
      //   111: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   114: getstatic com/aibrowser/desktop/security/DesktopAppLockPlatformOperation.LEGACY_SETUP : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;
      //   117: aload_0
      //   118: checkcast kotlin/coroutines/Continuation
      //   121: aload_0
      //   122: aload_2
      //   123: putfield L$0 : Ljava/lang/Object;
      //   126: aload_0
      //   127: aload_3
      //   128: putfield L$1 : Ljava/lang/Object;
      //   131: aload_0
      //   132: iconst_1
      //   133: putfield label : I
      //   136: invokestatic access$authenticate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   139: dup
      //   140: aload #6
      //   142: if_acmpne -> 161
      //   145: aload #6
      //   147: areturn
      //   148: aload_0
      //   149: getfield L$1 : Ljava/lang/Object;
      //   152: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   155: astore_3
      //   156: aload_1
      //   157: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   160: aload_1
      //   161: checkcast java/lang/Boolean
      //   164: invokevirtual booleanValue : ()Z
      //   167: ifne -> 174
      //   170: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   173: areturn
      //   174: aload_0
      //   175: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   178: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
      //   181: checkcast kotlin/coroutines/CoroutineContext
      //   184: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1
      //   187: dup
      //   188: aload_0
      //   189: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   192: aload_2
      //   193: aconst_null
      //   194: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Ljava/util/List;Lkotlin/coroutines/Continuation;)V
      //   197: checkcast kotlin/jvm/functions/Function2
      //   200: aload_0
      //   201: checkcast kotlin/coroutines/Continuation
      //   204: aload_0
      //   205: aload_2
      //   206: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   209: putfield L$0 : Ljava/lang/Object;
      //   212: aload_0
      //   213: aload_3
      //   214: putfield L$1 : Ljava/lang/Object;
      //   217: aload_0
      //   218: iconst_2
      //   219: putfield label : I
      //   222: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   225: dup
      //   226: aload #6
      //   228: if_acmpne -> 247
      //   231: aload #6
      //   233: areturn
      //   234: aload_0
      //   235: getfield L$1 : Ljava/lang/Object;
      //   238: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   241: astore_3
      //   242: aload_1
      //   243: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   246: aload_1
      //   247: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   250: astore_1
      //   251: aload_0
      //   252: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   255: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   258: astore #4
      //   260: aload_0
      //   261: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   264: astore #5
      //   266: aload #4
      //   268: dup
      //   269: astore #4
      //   271: monitorenter
      //   272: aload #5
      //   274: invokestatic access$getOperationGeneration$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)J
      //   277: aload #5
      //   279: invokestatic access$getRevocation$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)J
      //   282: lcmp
      //   283: ifne -> 298
      //   286: aload #5
      //   288: invokestatic access$getResetting$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   291: ifne -> 298
      //   294: iconst_1
      //   295: goto -> 299
      //   298: iconst_0
      //   299: istore #5
      //   301: aload #4
      //   303: monitorexit
      //   304: iload #5
      //   306: goto -> 315
      //   309: astore_1
      //   310: aload #4
      //   312: monitorexit
      //   313: aload_1
      //   314: athrow
      //   315: ifne -> 322
      //   318: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   321: areturn
      //   322: aload_0
      //   323: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   326: aload_3
      //   327: aload_1
      //   328: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;)Lkotlin/jvm/functions/Function1;
      //   333: aload_0
      //   334: checkcast kotlin/coroutines/Continuation
      //   337: aload_0
      //   338: aload_2
      //   339: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   342: putfield L$0 : Ljava/lang/Object;
      //   345: aload_0
      //   346: aload_3
      //   347: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   350: putfield L$1 : Ljava/lang/Object;
      //   353: aload_0
      //   354: aload_1
      //   355: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   358: putfield L$2 : Ljava/lang/Object;
      //   361: aload_0
      //   362: iconst_3
      //   363: putfield label : I
      //   366: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   369: dup
      //   370: aload #6
      //   372: if_acmpne -> 399
      //   375: aload #6
      //   377: areturn
      //   378: aload_0
      //   379: getfield L$2 : Ljava/lang/Object;
      //   382: checkcast com/aibrowser/desktop/security/DesktopAppLockCredential
      //   385: pop
      //   386: aload_0
      //   387: getfield L$1 : Ljava/lang/Object;
      //   390: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   393: pop
      //   394: aload_1
      //   395: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   398: aload_1
      //   399: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   402: dup
      //   403: astore #4
      //   405: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   408: if_acmpne -> 418
      //   411: aload_0
      //   412: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   415: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   418: aload #4
      //   420: areturn
      //   421: new java/lang/IllegalStateException
      //   424: dup
      //   425: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   427: invokespecial <init> : (Ljava/lang/String;)V
      //   430: athrow
      // Exception table:
      //   from	to	target	type
      //   272	301	309	finally
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$configureLegacyFallback$2 desktopAppLockCoordinator$configureLegacyFallback$2;
      (desktopAppLockCoordinator$configureLegacyFallback$2 = new DesktopAppLockCoordinator$configureLegacyFallback$2((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$configureLegacyFallback$2;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$2(DesktopAppLockCredential param1DesktopAppLockCredential, DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      return DesktopAppLockAggregate.copy$default$5eaee76d(param1DesktopAppLockAggregate, 0, DesktopAppLockMode.MASTER_PASSWORD, param1DesktopAppLockCredential, false, null, 0, 0L, 121);
    }
    
    @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockCredential>, Object> {
      private int label;
      
      DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1(List<char[]> param1List, Continuation<? super DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1> param1Continuation) {
        super(2, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(param1Object);
        return DesktopAppLockCoordinator.this.verifier.create(this.$copies.get(0), this.$copies.get(1));
      }
      
      public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new DesktopAppLockCoordinator$configureLegacyFallback$2$credential$1(this.$copies, (Continuation)param1Continuation);
      }
    }
  }
  
  @DebugMetadata(f = "AI", l = {758, 759}, nl = {1172, -1}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"copies", "current", "copies", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$disable$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
  static final class DesktopAppLockCoordinator$disable$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$1;
    
    private int label;
    
    DesktopAppLockCoordinator$disable$2(Continuation<? super DesktopAppLockCoordinator$disable$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      DesktopAppLockAggregate desktopAppLockAggregate;
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          if (DesktopAppLockCoordinator.this.ready(DesktopAppLockMode.MASTER_PASSWORD) == null) {
            DesktopAppLockCoordinator.this.ready(DesktopAppLockMode.MASTER_PASSWORD);
            return DesktopAppLockCoordinator.denied$default$46855d32(DesktopAppLockCoordinator.this, null, 1);
          } 
          if (DesktopAppLockCoordinator.this.cooling())
            return DesktopAppLockResult.COOLDOWN; 
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.L$1 = desktopAppLockAggregate;
          this.label = 1;
          if (DesktopAppLockCoordinator.this.checkPassword(list.get(0), desktopAppLockAggregate, (Continuation)this) == object)
            return object; 
          if ((DesktopAppLockResult)DesktopAppLockCoordinator.this.checkPassword(list.get(0), desktopAppLockAggregate, (Continuation)this) != null)
            return param1Object = DesktopAppLockCoordinator.this.checkPassword(list.get(0), desktopAppLockAggregate, (Continuation)this); 
          (DesktopAppLockResult)DesktopAppLockCoordinator.this.checkPassword(list.get(0), desktopAppLockAggregate, (Continuation)this);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.L$1 = SpillingKt.nullOutSpilledVariable(desktopAppLockAggregate);
          this.label = 2;
          return (DesktopAppLockCoordinator.this.mutate(desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this) == object) ? object : DesktopAppLockCoordinator.this.mutate(desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this);
        case 1:
          desktopAppLockAggregate = (DesktopAppLockAggregate)this.L$1;
          ResultKt.throwOnFailure(param1Object);
          if ((DesktopAppLockResult)param1Object != null)
            return param1Object = param1Object; 
          (DesktopAppLockResult)param1Object;
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.L$1 = SpillingKt.nullOutSpilledVariable(desktopAppLockAggregate);
          this.label = 2;
          return (DesktopAppLockCoordinator.this.mutate(desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this) == object) ? object : DesktopAppLockCoordinator.this.mutate(desktopAppLockAggregate, DesktopAppLockCoordinator$disable$2::invokeSuspend$lambda$1, (Continuation)this);
        case 2:
          (DesktopAppLockAggregate)this.L$1;
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$disable$2 desktopAppLockCoordinator$disable$2;
      (desktopAppLockCoordinator$disable$2 = new DesktopAppLockCoordinator$disable$2((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$disable$2;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      return new DesktopAppLockAggregate(0, null, null, false, null, 0, 0L, 127);
    }
  }
  
  @DebugMetadata(f = "AI", l = {1076}, nl = {1090}, i = {0, 0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, n = {"expected", "transform", "desired", "cancellation", "failed"}, m = "mutate", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$mutate$1 extends ContinuationImpl {
    Object L$0;
    
    Object L$1;
    
    Ref.ObjectRef L$2$5f790d9c;
    
    Ref.ObjectRef L$3$5f790d9c;
    
    Ref.BooleanRef L$4$5f790d9c;
    
    int label;
    
    DesktopAppLockCoordinator$mutate$1(Continuation<? super DesktopAppLockCoordinator$mutate$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.this.mutate(null, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$mutate$loaded$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockCoordinator$mutate$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$mutate$loaded$1(DesktopAppLockAggregate param1DesktopAppLockAggregate, Function1<? super DesktopAppLockAggregate, DesktopAppLockAggregate> param1Function1, Ref.ObjectRef<DesktopAppLockAggregate> param1ObjectRef, Ref.BooleanRef param1BooleanRef, Ref.ObjectRef<CancellationException> param1ObjectRef1, Continuation<? super DesktopAppLockCoordinator$mutate$loaded$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<DesktopAppLockAggregate> param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast kotlinx/coroutines/CoroutineScope
      //   7: pop
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: pop
      //   12: aload_0
      //   13: getfield label : I
      //   16: pop
      //   17: aload_1
      //   18: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   21: aload_0
      //   22: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   25: astore_2
      //   26: aload_0
      //   27: getfield $expected : Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   30: astore_3
      //   31: aload_0
      //   32: getfield $transform : Lkotlin/jvm/functions/Function1;
      //   35: astore #4
      //   37: aload_0
      //   38: getfield $desired : Lkotlin/jvm/internal/Ref$ObjectRef;
      //   41: astore_1
      //   42: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   45: pop
      //   46: aload_2
      //   47: invokestatic access$getStore$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockStore;
      //   50: aload_3
      //   51: aload #4
      //   53: aload_1
      //   54: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$ObjectRef;)Lkotlin/jvm/functions/Function1;
      //   59: invokevirtual update : (Lkotlin/jvm/functions/Function1;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   62: astore_1
      //   63: new com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
      //   66: dup
      //   67: aload_1
      //   68: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;)V
      //   71: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   74: astore_1
      //   75: goto -> 91
      //   78: astore_1
      //   79: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   82: pop
      //   83: aload_1
      //   84: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
      //   87: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   90: astore_1
      //   91: aload_1
      //   92: astore_1
      //   93: aload_0
      //   94: getfield $failed : Lkotlin/jvm/internal/Ref$BooleanRef;
      //   97: astore_2
      //   98: aload_0
      //   99: getfield $cancellation : Lkotlin/jvm/internal/Ref$ObjectRef;
      //   102: astore_3
      //   103: aload_0
      //   104: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   107: astore #4
      //   109: aload_1
      //   110: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
      //   113: dup
      //   114: ifnonnull -> 120
      //   117: pop
      //   118: aload_1
      //   119: areturn
      //   120: dup
      //   121: astore_1
      //   122: invokestatic access$operationalExceptionOrThrow : (Ljava/lang/Throwable;)Ljava/lang/Exception;
      //   125: astore_1
      //   126: aload_2
      //   127: iconst_1
      //   128: putfield element : Z
      //   131: aload_3
      //   132: aload_1
      //   133: instanceof java/util/concurrent/CancellationException
      //   136: ifeq -> 146
      //   139: aload_1
      //   140: checkcast java/util/concurrent/CancellationException
      //   143: goto -> 147
      //   146: aconst_null
      //   147: putfield element : Ljava/lang/Object;
      //   150: aload #4
      //   152: invokestatic access$safeLoad : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;
      //   155: areturn
      // Exception table:
      //   from	to	target	type
      //   42	75	78	java/lang/Throwable
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$mutate$loaded$1 desktopAppLockCoordinator$mutate$loaded$1;
      (desktopAppLockCoordinator$mutate$loaded$1 = new DesktopAppLockCoordinator$mutate$loaded$1(this.$expected, this.$transform, this.$desired, this.$failed, this.$cancellation, (Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$mutate$loaded$1;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$0$0(DesktopAppLockAggregate param1DesktopAppLockAggregate1, Function1 param1Function1, Ref.ObjectRef param1ObjectRef, DesktopAppLockAggregate param1DesktopAppLockAggregate2) {
      if (!((param1DesktopAppLockAggregate2.getMode() == param1DesktopAppLockAggregate1.getMode() && Intrinsics.areEqual(param1DesktopAppLockAggregate2.getCredential(), param1DesktopAppLockAggregate1.getCredential())) ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
      Object object;
      DesktopAppLockAggregate desktopAppLockAggregate = (DesktopAppLockAggregate)(object = param1Function1.invoke(param1DesktopAppLockAggregate2));
      param1ObjectRef.element = desktopAppLockAggregate;
      return (DesktopAppLockAggregate)object;
    }
  }
  
  @DebugMetadata(f = "AI", l = {698, 704}, nl = {702, 708}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"current", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$quickUnlock$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "<unused var>", "", ""})
  static final class DesktopAppLockCoordinator$quickUnlock$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$0;
    
    private int label;
    
    DesktopAppLockCoordinator$quickUnlock$2(Continuation<? super DesktopAppLockCoordinator$quickUnlock$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_3
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 218, 0 -> 36, 1 -> 122, 2 -> 185
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   44: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   47: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   50: dup
      //   51: ifnonnull -> 65
      //   54: pop
      //   55: aload_0
      //   56: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   59: aconst_null
      //   60: iconst_1
      //   61: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   64: areturn
      //   65: dup
      //   66: astore_2
      //   67: invokevirtual getQuickUnlockEnabled : ()Z
      //   70: ifne -> 77
      //   73: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   76: areturn
      //   77: aload_0
      //   78: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   81: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   84: ifeq -> 91
      //   87: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   90: areturn
      //   91: aload_0
      //   92: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   95: getstatic com/aibrowser/desktop/security/DesktopAppLockPlatformOperation.QUICK_UNLOCK : Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;
      //   98: aload_0
      //   99: checkcast kotlin/coroutines/Continuation
      //   102: aload_0
      //   103: aload_2
      //   104: putfield L$0 : Ljava/lang/Object;
      //   107: aload_0
      //   108: iconst_1
      //   109: putfield label : I
      //   112: invokestatic access$authenticate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockPlatformOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   115: dup
      //   116: aload_3
      //   117: if_acmpne -> 135
      //   120: aload_3
      //   121: areturn
      //   122: aload_0
      //   123: getfield L$0 : Ljava/lang/Object;
      //   126: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   129: astore_2
      //   130: aload_1
      //   131: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   134: aload_1
      //   135: checkcast java/lang/Boolean
      //   138: invokevirtual booleanValue : ()Z
      //   141: ifne -> 148
      //   144: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_AUTHENTICATED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   147: areturn
      //   148: aload_0
      //   149: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   152: aload_2
      //   153: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
      //   158: aload_0
      //   159: checkcast kotlin/coroutines/Continuation
      //   162: aload_0
      //   163: aload_2
      //   164: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   167: putfield L$0 : Ljava/lang/Object;
      //   170: aload_0
      //   171: iconst_2
      //   172: putfield label : I
      //   175: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   178: dup
      //   179: aload_3
      //   180: if_acmpne -> 198
      //   183: aload_3
      //   184: areturn
      //   185: aload_0
      //   186: getfield L$0 : Ljava/lang/Object;
      //   189: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   192: pop
      //   193: aload_1
      //   194: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   197: aload_1
      //   198: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   201: dup
      //   202: astore_1
      //   203: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   206: if_acmpne -> 216
      //   209: aload_0
      //   210: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   213: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   216: aload_1
      //   217: areturn
      //   218: new java/lang/IllegalStateException
      //   221: dup
      //   222: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   224: invokespecial <init> : (Ljava/lang/String;)V
      //   227: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$quickUnlock$2((Continuation)param1Continuation);
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$0(DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      if (!param1DesktopAppLockAggregate.getQuickUnlockEnabled())
        throw new IllegalStateException("Check failed."); 
      return DesktopAppLockAggregate.copy$default$5eaee76d(param1DesktopAppLockAggregate, 0, null, null, false, null, 0, 0L, 31);
    }
  }
  
  @DebugMetadata(f = "AI", l = {1176}, nl = {1177}, i = {0}, s = {"L$0"}, n = {"$this$withLock_u24default$iv"}, m = "quiesceForReset$AI_Browser_desktop_app", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$quiesceForReset$1 extends ContinuationImpl {
    Mutex L$0$5f790d9c;
    
    int label;
    
    DesktopAppLockCoordinator$quiesceForReset$1(Continuation<? super DesktopAppLockCoordinator$quiesceForReset$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.this.quiesceForReset$AI_Browser_desktop_app((Continuation<? super Boolean>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {975}, nl = {976}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$readCurrent$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class DesktopAppLockCoordinator$readCurrent$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopAppLockCoordinator$readCurrent$2(Continuation<? super DesktopAppLockCoordinator$readCurrent$2> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #4
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 190, 0 -> 32, 1 -> 128
      //   32: aload_1
      //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   36: aload_0
      //   37: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   40: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   43: astore_1
      //   44: aload_0
      //   45: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   48: astore_2
      //   49: aload_1
      //   50: dup
      //   51: astore_3
      //   52: monitorenter
      //   53: aload_2
      //   54: invokestatic access$getStarted$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   57: istore_2
      //   58: aload_3
      //   59: monitorexit
      //   60: iload_2
      //   61: goto -> 69
      //   64: astore_1
      //   65: aload_3
      //   66: monitorexit
      //   67: aload_1
      //   68: athrow
      //   69: ifne -> 76
      //   72: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   75: areturn
      //   76: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
      //   79: aload_0
      //   80: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   83: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
      //   86: checkcast kotlin/coroutines/CoroutineContext
      //   89: invokevirtual plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
      //   92: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$readCurrent$2$loaded$1
      //   95: dup
      //   96: aload_0
      //   97: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   100: aconst_null
      //   101: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/coroutines/Continuation;)V
      //   104: checkcast kotlin/jvm/functions/Function2
      //   107: aload_0
      //   108: checkcast kotlin/coroutines/Continuation
      //   111: aload_0
      //   112: iconst_1
      //   113: putfield label : I
      //   116: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   119: dup
      //   120: aload #4
      //   122: if_acmpne -> 133
      //   125: aload #4
      //   127: areturn
      //   128: aload_1
      //   129: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   132: aload_1
      //   133: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
      //   136: astore_1
      //   137: aload_0
      //   138: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   141: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   144: astore_2
      //   145: aload_0
      //   146: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   149: astore_3
      //   150: aload_2
      //   151: dup
      //   152: astore_2
      //   153: monitorenter
      //   154: aload_3
      //   155: aload_1
      //   156: invokestatic access$install : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;)V
      //   159: aload_3
      //   160: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   163: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   166: pop
      //   167: aload_2
      //   168: monitorexit
      //   169: goto -> 177
      //   172: astore_1
      //   173: aload_2
      //   174: monitorexit
      //   175: aload_1
      //   176: athrow
      //   177: aload_0
      //   178: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
      //   183: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
      //   186: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   189: areturn
      //   190: new java/lang/IllegalStateException
      //   193: dup
      //   194: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   196: invokespecial <init> : (Ljava/lang/String;)V
      //   199: athrow
      // Exception table:
      //   from	to	target	type
      //   53	58	64	finally
      //   154	167	172	finally
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$readCurrent$2((Continuation)param1Continuation);
    }
    
    @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$readCurrent$2$loaded$1", v = 2)
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "Lkotlinx/coroutines/CoroutineScope;"})
    static final class DesktopAppLockCoordinator$readCurrent$2$loaded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DesktopAppLockLoadState>, Object> {
      private int label;
      
      DesktopAppLockCoordinator$readCurrent$2$loaded$1(Continuation<? super DesktopAppLockCoordinator$readCurrent$2$loaded$1> param1Continuation) {
        super(2, param1Continuation);
      }
      
      public final Object invokeSuspend(Object param1Object) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(param1Object);
        return DesktopAppLockCoordinator.this.safeLoad();
      }
      
      public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
        return (Continuation<Unit>)new DesktopAppLockCoordinator$readCurrent$2$loaded$1((Continuation)param1Continuation);
      }
    }
  }
  
  @DebugMetadata(f = "AI", l = {1176, 675}, nl = {1177, 676}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$refresh$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class DesktopAppLockCoordinator$refresh$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Mutex L$0$5f790d9c;
    
    private DesktopAppLockCoordinator L$1$5f790d9c;
    
    private int label;
    
    DesktopAppLockCoordinator$refresh$2(Continuation<? super DesktopAppLockCoordinator$refresh$2> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #5
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 240, 0 -> 36, 1 -> 87, 2 -> 163
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   44: invokestatic access$getMutex$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/sync/Mutex;
      //   47: astore_2
      //   48: aload_0
      //   49: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   52: astore_3
      //   53: aload_2
      //   54: aconst_null
      //   55: aload_0
      //   56: checkcast kotlin/coroutines/Continuation
      //   59: aload_0
      //   60: aload_2
      //   61: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   64: aload_0
      //   65: aload_3
      //   66: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   69: aload_0
      //   70: iconst_1
      //   71: putfield label : I
      //   74: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   79: aload #5
      //   81: if_acmpne -> 107
      //   84: aload #5
      //   86: areturn
      //   87: aload_0
      //   88: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   91: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
      //   94: astore_3
      //   95: aload_0
      //   96: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   99: checkcast kotlinx/coroutines/sync/Mutex
      //   102: astore_2
      //   103: aload_1
      //   104: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   107: aload_3
      //   108: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   111: dup
      //   112: astore_1
      //   113: monitorenter
      //   114: aload_3
      //   115: invokestatic access$getResetFinalized$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   118: istore #4
      //   120: aload_1
      //   121: monitorexit
      //   122: iload #4
      //   124: goto -> 132
      //   127: astore_3
      //   128: aload_1
      //   129: monitorexit
      //   130: aload_3
      //   131: athrow
      //   132: ifne -> 212
      //   135: aload_3
      //   136: aload_0
      //   137: dup
      //   138: aload_2
      //   139: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   142: aload_0
      //   143: aload_3
      //   144: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   147: aload_0
      //   148: iconst_2
      //   149: putfield label : I
      //   152: invokestatic access$readCurrent$10edd8bd : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator$refresh$2;)Ljava/lang/Object;
      //   155: aload #5
      //   157: if_acmpne -> 183
      //   160: aload #5
      //   162: areturn
      //   163: aload_0
      //   164: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   167: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
      //   170: astore_3
      //   171: aload_0
      //   172: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   175: checkcast kotlinx/coroutines/sync/Mutex
      //   178: astore_2
      //   179: aload_1
      //   180: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   183: aload_3
      //   184: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   187: dup
      //   188: astore_1
      //   189: monitorenter
      //   190: aload_3
      //   191: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   194: aload_3
      //   195: invokestatic access$publish : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   198: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   201: pop
      //   202: aload_1
      //   203: monitorexit
      //   204: goto -> 212
      //   207: astore_3
      //   208: aload_1
      //   209: monitorexit
      //   210: aload_3
      //   211: athrow
      //   212: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   215: pop
      //   216: aload_2
      //   217: aconst_null
      //   218: invokeinterface unlock : (Ljava/lang/Object;)V
      //   223: goto -> 236
      //   226: astore_1
      //   227: aload_2
      //   228: aconst_null
      //   229: invokeinterface unlock : (Ljava/lang/Object;)V
      //   234: aload_1
      //   235: athrow
      //   236: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   239: areturn
      //   240: new java/lang/IllegalStateException
      //   243: dup
      //   244: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   246: invokespecial <init> : (Ljava/lang/String;)V
      //   249: athrow
      // Exception table:
      //   from	to	target	type
      //   107	155	226	finally
      //   114	120	127	finally
      //   179	216	226	finally
      //   190	202	207	finally
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$refresh$2((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {1176, 645}, nl = {1177, 655}, i = {0, 1, 1}, s = {"L$0", "L$0", "L$2"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "cancellation"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$start$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\006\n\000\n\002\020\002\020\000\032\0020\001H\n"}, d2 = {"<anonymous>", ""})
  static final class DesktopAppLockCoordinator$start$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    private Mutex L$0$5f790d9c;
    
    private DesktopAppLockCoordinator L$1$5f790d9c;
    
    private Ref.ObjectRef L$2$5f790d9c;
    
    private int label;
    
    DesktopAppLockCoordinator$start$2(Continuation<? super DesktopAppLockCoordinator$start$2> param1Continuation) {
      super(1, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #6
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 362, 0 -> 36, 1 -> 87, 2 -> 205
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   44: invokestatic access$getMutex$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/sync/Mutex;
      //   47: astore_2
      //   48: aload_0
      //   49: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   52: astore_3
      //   53: aload_2
      //   54: aconst_null
      //   55: aload_0
      //   56: checkcast kotlin/coroutines/Continuation
      //   59: aload_0
      //   60: aload_2
      //   61: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   64: aload_0
      //   65: aload_3
      //   66: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   69: aload_0
      //   70: iconst_1
      //   71: putfield label : I
      //   74: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   79: aload #6
      //   81: if_acmpne -> 107
      //   84: aload #6
      //   86: areturn
      //   87: aload_0
      //   88: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   91: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
      //   94: astore_3
      //   95: aload_0
      //   96: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   99: checkcast kotlinx/coroutines/sync/Mutex
      //   102: astore_2
      //   103: aload_1
      //   104: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   107: aload_3
      //   108: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   111: dup
      //   112: astore_1
      //   113: monitorenter
      //   114: aload_3
      //   115: invokestatic access$getResetFinalized$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   118: istore #5
      //   120: aload_1
      //   121: monitorexit
      //   122: iload #5
      //   124: goto -> 132
      //   127: astore_3
      //   128: aload_1
      //   129: monitorexit
      //   130: aload_3
      //   131: athrow
      //   132: ifne -> 334
      //   135: new kotlin/jvm/internal/Ref$ObjectRef
      //   138: dup
      //   139: invokespecial <init> : ()V
      //   142: astore #4
      //   144: getstatic kotlinx/coroutines/NonCancellable.INSTANCE : Lkotlinx/coroutines/NonCancellable;
      //   147: aload_3
      //   148: invokestatic access$getDispatcher$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lkotlinx/coroutines/CoroutineDispatcher;
      //   151: checkcast kotlin/coroutines/CoroutineContext
      //   154: invokevirtual plus : (Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
      //   157: new com/aibrowser/desktop/security/DesktopAppLockCoordinator$start$2$1$loaded$1
      //   160: dup
      //   161: aload_3
      //   162: aload #4
      //   164: aconst_null
      //   165: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
      //   168: checkcast kotlin/jvm/functions/Function2
      //   171: aload_0
      //   172: dup
      //   173: aload_2
      //   174: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   177: aload_0
      //   178: aload_3
      //   179: putfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   182: aload_0
      //   183: aload #4
      //   185: putfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
      //   188: aload_0
      //   189: iconst_2
      //   190: putfield label : I
      //   193: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   196: dup
      //   197: aload #6
      //   199: if_acmpne -> 235
      //   202: aload #6
      //   204: areturn
      //   205: aload_0
      //   206: getfield L$2$5f790d9c : Lkotlin/jvm/internal/Ref$ObjectRef;
      //   209: checkcast kotlin/jvm/internal/Ref$ObjectRef
      //   212: astore #4
      //   214: aload_0
      //   215: getfield L$1$5f790d9c : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   218: checkcast com/aibrowser/desktop/security/DesktopAppLockCoordinator
      //   221: astore_3
      //   222: aload_0
      //   223: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
      //   226: checkcast kotlinx/coroutines/sync/Mutex
      //   229: astore_2
      //   230: aload_1
      //   231: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   234: aload_1
      //   235: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
      //   238: astore_1
      //   239: aload_0
      //   240: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
      //   245: invokestatic isActive : (Lkotlin/coroutines/CoroutineContext;)Z
      //   248: istore #5
      //   250: aload_3
      //   251: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   254: dup
      //   255: astore #6
      //   257: monitorenter
      //   258: aload_3
      //   259: iconst_1
      //   260: invokestatic access$setStarted$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Z)V
      //   263: aload_3
      //   264: aload_1
      //   265: invokestatic access$install : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;)V
      //   268: aload_3
      //   269: invokestatic access$evaluateEpisode : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   272: aload #4
      //   274: getfield element : Ljava/lang/Object;
      //   277: ifnonnull -> 285
      //   280: iload #5
      //   282: ifne -> 289
      //   285: aload_3
      //   286: invokestatic access$revoke : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   289: aload_3
      //   290: invokestatic access$publish : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   293: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   296: pop
      //   297: aload #6
      //   299: monitorexit
      //   300: goto -> 309
      //   303: astore_1
      //   304: aload #6
      //   306: monitorexit
      //   307: aload_1
      //   308: athrow
      //   309: aload #4
      //   311: getfield element : Ljava/lang/Object;
      //   314: checkcast java/util/concurrent/CancellationException
      //   317: dup
      //   318: ifnull -> 324
      //   321: dup
      //   322: astore_1
      //   323: athrow
      //   324: pop
      //   325: aload_0
      //   326: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
      //   331: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
      //   334: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   337: pop
      //   338: aload_2
      //   339: aconst_null
      //   340: invokeinterface unlock : (Ljava/lang/Object;)V
      //   345: goto -> 358
      //   348: astore_1
      //   349: aload_2
      //   350: aconst_null
      //   351: invokeinterface unlock : (Ljava/lang/Object;)V
      //   356: aload_1
      //   357: athrow
      //   358: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   361: areturn
      //   362: new java/lang/IllegalStateException
      //   365: dup
      //   366: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   368: invokespecial <init> : (Ljava/lang/String;)V
      //   371: athrow
      // Exception table:
      //   from	to	target	type
      //   107	196	348	finally
      //   114	120	127	finally
      //   230	338	348	finally
      //   258	297	303	finally
    }
    
    public final Continuation<Unit> create(Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$start$2((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {768, 772}, nl = {770, -1}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"current", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$updatePolicy$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "<unused var>", "", ""})
  static final class DesktopAppLockCoordinator$updatePolicy$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$0;
    
    private int label;
    
    DesktopAppLockCoordinator$updatePolicy$2(boolean param1Boolean, DesktopAppLockTimeout param1DesktopAppLockTimeout, Continuation<? super DesktopAppLockCoordinator$updatePolicy$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore #4
      //   5: aload_0
      //   6: getfield label : I
      //   9: tableswitch default -> 233, 0 -> 36, 1 -> 146, 2 -> 219
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   44: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   47: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   50: dup
      //   51: ifnonnull -> 65
      //   54: pop
      //   55: aload_0
      //   56: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   59: aconst_null
      //   60: iconst_1
      //   61: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   64: areturn
      //   65: astore_2
      //   66: aload_0
      //   67: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   70: invokestatic access$getMonitor$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Ljava/lang/Object;
      //   73: astore_1
      //   74: aload_0
      //   75: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   78: astore_3
      //   79: aload_1
      //   80: dup
      //   81: astore_1
      //   82: monitorenter
      //   83: aload_3
      //   84: invokestatic access$getAuthorized$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   87: istore_3
      //   88: aload_1
      //   89: monitorexit
      //   90: iload_3
      //   91: goto -> 99
      //   94: astore_2
      //   95: aload_1
      //   96: monitorexit
      //   97: aload_2
      //   98: athrow
      //   99: ifne -> 106
      //   102: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   105: areturn
      //   106: aload_0
      //   107: getfield $quickUnlockEnabled : Z
      //   110: ifeq -> 172
      //   113: aload_0
      //   114: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   117: invokestatic access$getPlatformAuthenticator$p : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Lcom/aibrowser/desktop/security/DesktopAppLockPlatformAuthenticator;
      //   120: aload_0
      //   121: checkcast kotlin/coroutines/Continuation
      //   124: aload_0
      //   125: aload_2
      //   126: putfield L$0 : Ljava/lang/Object;
      //   129: aload_0
      //   130: iconst_1
      //   131: putfield label : I
      //   134: invokevirtual available : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   137: dup
      //   138: aload #4
      //   140: if_acmpne -> 159
      //   143: aload #4
      //   145: areturn
      //   146: aload_0
      //   147: getfield L$0 : Ljava/lang/Object;
      //   150: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   153: astore_2
      //   154: aload_1
      //   155: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   158: aload_1
      //   159: checkcast java/lang/Boolean
      //   162: invokevirtual booleanValue : ()Z
      //   165: ifne -> 172
      //   168: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.NOT_ALLOWED : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   171: areturn
      //   172: aload_0
      //   173: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   176: aload_2
      //   177: aload_0
      //   178: getfield $quickUnlockEnabled : Z
      //   181: aload_0
      //   182: getfield $timeout : Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;
      //   185: <illegal opcode> invoke : (ZLcom/aibrowser/desktop/security/DesktopAppLockTimeout;)Lkotlin/jvm/functions/Function1;
      //   190: aload_0
      //   191: checkcast kotlin/coroutines/Continuation
      //   194: aload_0
      //   195: aload_2
      //   196: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   199: putfield L$0 : Ljava/lang/Object;
      //   202: aload_0
      //   203: iconst_2
      //   204: putfield label : I
      //   207: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   210: dup
      //   211: aload #4
      //   213: if_acmpne -> 232
      //   216: aload #4
      //   218: areturn
      //   219: aload_0
      //   220: getfield L$0 : Ljava/lang/Object;
      //   223: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   226: pop
      //   227: aload_1
      //   228: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   231: aload_1
      //   232: areturn
      //   233: new java/lang/IllegalStateException
      //   236: dup
      //   237: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   239: invokespecial <init> : (Ljava/lang/String;)V
      //   242: athrow
      // Exception table:
      //   from	to	target	type
      //   83	88	94	finally
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockCoordinator$updatePolicy$2(this.$quickUnlockEnabled, this.$timeout, (Continuation)param1Continuation);
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$1(boolean param1Boolean, DesktopAppLockTimeout param1DesktopAppLockTimeout, DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      return DesktopAppLockAggregate.copy$default$5eaee76d(param1DesktopAppLockAggregate, 0, null, null, param1Boolean, param1DesktopAppLockTimeout, 0, 0L, 103);
    }
  }
  
  @DebugMetadata(f = "AI", l = {687, 688}, nl = {1172, 689}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"copies", "current", "copies", "current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator$verifyPassword$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "copies", "", ""})
  static final class DesktopAppLockCoordinator$verifyPassword$2 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$1;
    
    private int label;
    
    DesktopAppLockCoordinator$verifyPassword$2(Continuation<? super DesktopAppLockCoordinator$verifyPassword$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast java/util/List
      //   7: astore_2
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: astore #4
      //   13: aload_0
      //   14: getfield label : I
      //   17: tableswitch default -> 241, 0 -> 44, 1 -> 137, 2 -> 208
      //   44: aload_1
      //   45: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   48: aload_0
      //   49: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   52: getstatic com/aibrowser/desktop/security/DesktopAppLockMode.MASTER_PASSWORD : Lcom/aibrowser/desktop/security/DesktopAppLockMode;
      //   55: invokestatic access$ready : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockMode;)Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
      //   58: dup
      //   59: ifnonnull -> 73
      //   62: pop
      //   63: aload_0
      //   64: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   67: aconst_null
      //   68: iconst_1
      //   69: invokestatic denied$default$46855d32 : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockResult;I)Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   72: areturn
      //   73: astore_3
      //   74: aload_0
      //   75: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   78: invokestatic access$cooling : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)Z
      //   81: ifeq -> 88
      //   84: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.COOLDOWN : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   87: areturn
      //   88: aload_0
      //   89: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   92: aload_2
      //   93: iconst_0
      //   94: invokeinterface get : (I)Ljava/lang/Object;
      //   99: checkcast [C
      //   102: aload_3
      //   103: aload_0
      //   104: checkcast kotlin/coroutines/Continuation
      //   107: aload_0
      //   108: aload_2
      //   109: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   112: putfield L$0 : Ljava/lang/Object;
      //   115: aload_0
      //   116: aload_3
      //   117: putfield L$1 : Ljava/lang/Object;
      //   120: aload_0
      //   121: iconst_1
      //   122: putfield label : I
      //   125: invokestatic access$checkPassword : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;[CLcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   128: dup
      //   129: aload #4
      //   131: if_acmpne -> 150
      //   134: aload #4
      //   136: areturn
      //   137: aload_0
      //   138: getfield L$1 : Ljava/lang/Object;
      //   141: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   144: astore_3
      //   145: aload_1
      //   146: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   149: aload_1
      //   150: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   153: dup
      //   154: ifnull -> 160
      //   157: dup
      //   158: astore_1
      //   159: areturn
      //   160: pop
      //   161: aload_0
      //   162: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   165: aload_3
      //   166: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
      //   171: aload_0
      //   172: checkcast kotlin/coroutines/Continuation
      //   175: aload_0
      //   176: aload_2
      //   177: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   180: putfield L$0 : Ljava/lang/Object;
      //   183: aload_0
      //   184: aload_3
      //   185: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   188: putfield L$1 : Ljava/lang/Object;
      //   191: aload_0
      //   192: iconst_2
      //   193: putfield label : I
      //   196: invokestatic access$mutate : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   199: dup
      //   200: aload #4
      //   202: if_acmpne -> 221
      //   205: aload #4
      //   207: areturn
      //   208: aload_0
      //   209: getfield L$1 : Ljava/lang/Object;
      //   212: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
      //   215: pop
      //   216: aload_1
      //   217: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   220: aload_1
      //   221: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   224: dup
      //   225: astore_1
      //   226: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   229: if_acmpne -> 239
      //   232: aload_0
      //   233: getfield this$0 : Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;
      //   236: invokestatic access$authorize : (Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;)V
      //   239: aload_1
      //   240: areturn
      //   241: new java/lang/IllegalStateException
      //   244: dup
      //   245: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   247: invokespecial <init> : (Ljava/lang/String;)V
      //   250: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopAppLockCoordinator$verifyPassword$2 desktopAppLockCoordinator$verifyPassword$2;
      (desktopAppLockCoordinator$verifyPassword$2 = new DesktopAppLockCoordinator$verifyPassword$2((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopAppLockCoordinator$verifyPassword$2;
    }
    
    private static final DesktopAppLockAggregate invokeSuspend$lambda$1(DesktopAppLockAggregate param1DesktopAppLockAggregate) {
      return DesktopAppLockAggregate.copy$default$5eaee76d(param1DesktopAppLockAggregate, 0, null, null, false, null, 0, 0L, 31);
    }
  }
  
  @DebugMetadata(f = "AI", l = {1054}, nl = {1057}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"current", "duration"}, m = "wrongPassword", c = "com.aibrowser.desktop.security.DesktopAppLockCoordinator", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopAppLockCoordinator$wrongPassword$1 extends ContinuationImpl {
    Object L$0;
    
    Ref.LongRef L$1$5f790d9c;
    
    int label;
    
    DesktopAppLockCoordinator$wrongPassword$1(Continuation<? super DesktopAppLockCoordinator$wrongPassword$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopAppLockCoordinator.access$wrongPassword(DesktopAppLockCoordinator.this, null, (Continuation)this);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */