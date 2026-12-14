package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockCoordinator;
import com.aibrowser.desktop.security.DesktopAppLockPolicy;
import com.aibrowser.desktop.security.DesktopAppLockResult;
import com.aibrowser.desktop.security.DesktopAppLockState;
import com.aibrowser.desktop.security.DesktopAppLockTimeout;
import com.aibrowser.desktop.security.DesktopPlatformQuickUnlock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\002\b\004\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\t\n\002\b\002\n\002\020\031\n\002\b\n\n\002\030\002\n\002\b\b\n\002\020\021\n\000\n\002\030\002\n\002\020 \n\002\030\002\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B=\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\016\b\002\020\b\032\b\022\004\022\0020\n0\t\022\f\020\013\032\b\022\004\022\0020\n0\t¢\006\004\b\f\020\rJ\016\020*\032\0020\n2\006\020+\032\0020,J\006\020-\032\0020\nJ\006\020.\032\0020\nJ\030\020/\032\0020\n2\006\020+\032\0020,2\006\0200\032\0020,H\026J\026\0201\032\0020\n2\006\020+\032\0020,2\006\0200\032\0020,J \0202\032\0020\n2\006\0203\032\0020,2\006\020+\032\0020,2\006\0200\032\0020,H\026J\020\0204\032\0020\n2\006\0203\032\0020,H\026J\020\0205\032\0020\n2\006\0206\032\00207H\026J\020\0208\032\0020\n2\006\0209\032\0020\030H\026J\020\020:\032\0020\n2\006\020$\032\0020#H\026J\b\020;\032\0020\nH\026J\b\020<\032\0020\nH\026J\b\020=\032\0020\nH\026JK\020>\032\0020\n2\022\020?\032\n\022\006\b\001\022\0020,0@\"\0020,2(\020A\032$\b\001\022\n\022\b\022\004\022\0020,0C\022\n\022\b\022\004\022\0020E0D\022\006\022\004\030\0010F0BH\002¢\006\002\020GR\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\024\020\b\032\b\022\004\022\0020\n0\tX\004¢\006\002\n\000R\024\020\013\032\b\022\004\022\0020\n0\tX\004¢\006\002\n\000R\027\020\016\032\b\022\004\022\0020\0200\017¢\006\b\n\000\032\004\b\021\020\022R\034\020\023\032\n\022\006\022\004\030\0010\0240\017X\004¢\006\b\n\000\032\004\b\025\020\022R\024\020\026\032\b\022\004\022\0020\0300\027X\004¢\006\002\n\000R\032\020\031\032\b\022\004\022\0020\0300\017X\004¢\006\b\n\000\032\004\b\032\020\022R\026\020\033\032\n\022\006\022\004\030\0010\0340\027X\004¢\006\002\n\000R\034\020\035\032\n\022\006\022\004\030\0010\0340\017X\004¢\006\b\n\000\032\004\b\036\020\022R\024\020\037\032\b\022\004\022\0020\0300\027X\004¢\006\002\n\000R\032\020 \032\b\022\004\022\0020\0300\017X\004¢\006\b\n\000\032\004\b!\020\022R\026\020\"\032\n\022\006\022\004\030\0010#0\027X\004¢\006\002\n\000R\034\020$\032\n\022\006\022\004\030\0010#0\017X\004¢\006\b\n\000\032\004\b%\020\022R\020\020&\032\004\030\0010'X\016¢\006\002\n\000R\016\020(\032\0020)X\016¢\006\002\n\000Ê\001\f\bI\022\b\bJ\022\004\b\003\020\000¨\006H"}, d2 = {"Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;", "Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;", "coordinator", "Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;", "platform", "Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "prepareOperation", "Lkotlin/Function0;", "", "manualLock", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockCoordinator;Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "policy", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "getPolicy", "available", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "helloAvailable", "getHelloAvailable", "outcome", "Lcom/aibrowser/desktop/DesktopLockFeedback;", "feedback", "getFeedback", "running", "busy", "getBusy", "currentForm", "Lcom/aibrowser/desktop/DesktopLockForm;", "form", "getForm", "availabilityJob", "Lkotlinx/coroutines/Job;", "sequence", "", "unlock", "password", "", "quickUnlock", "refreshCooldown", "configure", "confirmation", "configureLegacy", "changePassword", "current", "disable", "setTimeout", "timeout", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "setQuickUnlock", "enabled", "showForm", "dismissForm", "lockNow", "refreshAvailability", "submit", "caller", "", "operation", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "", "([[CLkotlin/jvm/functions/Function2;)V", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class CoordinatorDesktopAppLockActions implements DesktopAppLockSettingsActions {
  private final DesktopAppLockCoordinator coordinator;
  
  private final DesktopPlatformQuickUnlock platform;
  
  private final CoroutineScope scope;
  
  private final Function0<Unit> prepareOperation;
  
  private final Function0<Unit> manualLock;
  
  private final StateFlow<DesktopAppLockState> state;
  
  private final StateFlow<DesktopAppLockPolicy> policy;
  
  private final MutableStateFlow<Boolean> available;
  
  private final StateFlow<Boolean> helloAvailable;
  
  private final MutableStateFlow<DesktopLockFeedback> outcome;
  
  private final StateFlow<DesktopLockFeedback> feedback;
  
  private final MutableStateFlow<Boolean> running;
  
  private final StateFlow<Boolean> busy;
  
  private final MutableStateFlow<DesktopLockForm> currentForm;
  
  private final StateFlow<DesktopLockForm> form;
  
  private Job availabilityJob;
  
  private long sequence;
  
  @JvmField
  public static final int $stable = 8;
  
  public CoordinatorDesktopAppLockActions(DesktopAppLockCoordinator paramDesktopAppLockCoordinator, DesktopPlatformQuickUnlock paramDesktopPlatformQuickUnlock, CoroutineScope paramCoroutineScope, Function0<Unit> paramFunction01, Function0<Unit> paramFunction02) {
    this.coordinator = paramDesktopAppLockCoordinator;
    this.platform = paramDesktopPlatformQuickUnlock;
    this.scope = paramCoroutineScope;
    this.prepareOperation = paramFunction01;
    this.manualLock = paramFunction02;
    this.state = this.coordinator.getState();
    this.policy = this.coordinator.getPolicy();
    this.available = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    this.helloAvailable = FlowKt.asStateFlow(this.available);
    this.outcome = StateFlowKt.MutableStateFlow(null);
    this.feedback = FlowKt.asStateFlow(this.outcome);
    this.running = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    this.busy = FlowKt.asStateFlow(this.running);
    this.currentForm = StateFlowKt.MutableStateFlow(null);
    this.form = FlowKt.asStateFlow(this.currentForm);
  }
  
  public final StateFlow<DesktopAppLockState> getState() {
    return this.state;
  }
  
  public final StateFlow<DesktopAppLockPolicy> getPolicy() {
    return this.policy;
  }
  
  public final StateFlow<Boolean> getHelloAvailable() {
    return this.helloAvailable;
  }
  
  public final StateFlow<DesktopLockFeedback> getFeedback() {
    return this.feedback;
  }
  
  public final StateFlow<Boolean> getBusy() {
    return this.busy;
  }
  
  public final StateFlow<DesktopLockForm> getForm() {
    return this.form;
  }
  
  public final void unlock(char[] paramArrayOfchar) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar, "password");
    char[][] arrayOfChar;
    (arrayOfChar = new char[1][])[0] = paramArrayOfchar;
    submit(arrayOfChar, new CoordinatorDesktopAppLockActions$unlock$1(null));
  }
  
  public final void quickUnlock() {
    submit(new char[0][], new CoordinatorDesktopAppLockActions$quickUnlock$1(null));
  }
  
  public final void refreshCooldown() {
    if (CoroutineScopeKt.isActive(this.scope) && !((Boolean)this.running.getValue()).booleanValue())
      BuildersKt.launch$default(this.scope, null, null, new CoordinatorDesktopAppLockActions$refreshCooldown$1(null), 3, null); 
  }
  
  public final void configure(char[] paramArrayOfchar1, char[] paramArrayOfchar2) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar1, "password");
    Intrinsics.checkNotNullParameter(paramArrayOfchar2, "confirmation");
    char[][] arrayOfChar;
    (arrayOfChar = new char[2][])[0] = paramArrayOfchar1;
    arrayOfChar[1] = paramArrayOfchar2;
    submit(arrayOfChar, new CoordinatorDesktopAppLockActions$configure$1(null));
  }
  
  public final void configureLegacy(char[] paramArrayOfchar1, char[] paramArrayOfchar2) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar1, "password");
    Intrinsics.checkNotNullParameter(paramArrayOfchar2, "confirmation");
    char[][] arrayOfChar;
    (arrayOfChar = new char[2][])[0] = paramArrayOfchar1;
    arrayOfChar[1] = paramArrayOfchar2;
    submit(arrayOfChar, new CoordinatorDesktopAppLockActions$configureLegacy$1(null));
  }
  
  public final void changePassword(char[] paramArrayOfchar1, char[] paramArrayOfchar2, char[] paramArrayOfchar3) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar1, "current");
    Intrinsics.checkNotNullParameter(paramArrayOfchar2, "password");
    Intrinsics.checkNotNullParameter(paramArrayOfchar3, "confirmation");
    char[][] arrayOfChar;
    (arrayOfChar = new char[3][])[0] = paramArrayOfchar1;
    arrayOfChar[1] = paramArrayOfchar2;
    arrayOfChar[2] = paramArrayOfchar3;
    submit(arrayOfChar, new CoordinatorDesktopAppLockActions$changePassword$1(null));
  }
  
  public final void disable(char[] paramArrayOfchar) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar, "current");
    char[][] arrayOfChar;
    (arrayOfChar = new char[1][])[0] = paramArrayOfchar;
    submit(arrayOfChar, new CoordinatorDesktopAppLockActions$disable$1(null));
  }
  
  public final void setTimeout(DesktopAppLockTimeout paramDesktopAppLockTimeout) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockTimeout, "timeout");
    submit(new char[0][], new CoordinatorDesktopAppLockActions$setTimeout$1(paramDesktopAppLockTimeout, null));
  }
  
  public final void setQuickUnlock(boolean paramBoolean) {
    submit(new char[0][], new CoordinatorDesktopAppLockActions$setQuickUnlock$1(paramBoolean, null));
  }
  
  public final void showForm(DesktopLockForm paramDesktopLockForm) {
    Intrinsics.checkNotNullParameter(paramDesktopLockForm, "form");
    if (!((Boolean)this.running.getValue()).booleanValue()) {
      this.outcome.setValue(null);
      this.currentForm.setValue(paramDesktopLockForm);
    } 
  }
  
  public final void dismissForm() {
    this.currentForm.setValue(null);
  }
  
  public final void lockNow() {
    dismissForm();
    this.manualLock.invoke();
  }
  
  public final void refreshAvailability() {
    if (((this.availabilityJob != null) ? ((this.availabilityJob.isActive() == true)) : false) || !CoroutineScopeKt.isActive(this.scope))
      return; 
    this.availabilityJob = BuildersKt.launch$default(this.scope, null, null, new CoordinatorDesktopAppLockActions$refreshAvailability$1(null), 3, null);
  }
  
  private final void submit(char[][] paramArrayOfchar, Function2<? super List<char[]>, ? super Continuation<? super DesktopAppLockResult>, ? extends Object> paramFunction2) {
    int i;
    Object object2;
    try {
      Object[] arrayOfObject1 = (Object[])paramArrayOfchar;
      Object[] arrayOfObject3 = arrayOfObject1;
      ArrayList<char[]> arrayList2 = new ArrayList(arrayOfObject1.length);
      byte b2 = 0;
      int j = arrayOfObject3.length;
      while (b2 < j) {
        object2 = arrayOfObject3[b2];
        object2 = object2;
        ArrayList<char[]> arrayList = arrayList2;
        Intrinsics.checkNotNullExpressionValue(Arrays.copyOf((char[])object2, object2.length), "copyOf(...)");
        arrayList.add(Arrays.copyOf((char[])object2, object2.length));
        b2++;
      } 
      ArrayList<char[]> arrayList1 = arrayList2;
    } finally {
      Object[] arrayOfObject = (Object[])i;
      i = 0;
      int j = arrayOfObject.length;
      while (i < j) {
        Object object;
        ArraysKt.fill$default(object2 = object = arrayOfObject[i], false, 0, 0, 6, null);
        i++;
      } 
    } 
    Object object1 = object2;
    if (!CoroutineScopeKt.isActive(this.scope) || !this.running.compareAndSet(Boolean.FALSE, Boolean.TRUE)) {
      Iterator<?> iterator = (object2 = object1).iterator();
      while (iterator.hasNext()) {
        Object object;
        ArraysKt.fill$default((char[])(object1 = object = iterator.next()), false, 0, 0, 6, null);
      } 
      return;
    } 
    BuildersKt.launch$default(this.scope, null, CoroutineStart.UNDISPATCHED, new CoordinatorDesktopAppLockActions$submit$2(paramFunction2, (List<char[]>)object1, null), 1, null);
  }
  
  @DebugMetadata(f = "AI", l = {78}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$changePassword$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$changePassword$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$changePassword$1(Continuation<? super CoordinatorDesktopAppLockActions$changePassword$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.changePassword(list.get(0), list.get(1), list.get(2), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.changePassword(list.get(0), list.get(1), list.get(2), (Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      CoordinatorDesktopAppLockActions$changePassword$1 coordinatorDesktopAppLockActions$changePassword$1;
      (coordinatorDesktopAppLockActions$changePassword$1 = new CoordinatorDesktopAppLockActions$changePassword$1((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)coordinatorDesktopAppLockActions$changePassword$1;
    }
  }
  
  @DebugMetadata(f = "AI", l = {71}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$configure$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$configure$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$configure$1(Continuation<? super CoordinatorDesktopAppLockActions$configure$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.label = 1;
          return (DesktopAppLockCoordinator.configure$default$282a8cdd(CoordinatorDesktopAppLockActions.this.coordinator, list.get(0), list.get(1), false, null, (Continuation)this, 12) == object) ? object : DesktopAppLockCoordinator.configure$default$282a8cdd(CoordinatorDesktopAppLockActions.this.coordinator, list.get(0), list.get(1), false, null, (Continuation)this, 12);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      CoordinatorDesktopAppLockActions$configure$1 coordinatorDesktopAppLockActions$configure$1;
      (coordinatorDesktopAppLockActions$configure$1 = new CoordinatorDesktopAppLockActions$configure$1((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)coordinatorDesktopAppLockActions$configure$1;
    }
  }
  
  @DebugMetadata(f = "AI", l = {74}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$configureLegacy$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$configureLegacy$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$configureLegacy$1(Continuation<? super CoordinatorDesktopAppLockActions$configureLegacy$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.configureLegacyFallback(list.get(0), list.get(1), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.configureLegacyFallback(list.get(0), list.get(1), (Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      CoordinatorDesktopAppLockActions$configureLegacy$1 coordinatorDesktopAppLockActions$configureLegacy$1;
      (coordinatorDesktopAppLockActions$configureLegacy$1 = new CoordinatorDesktopAppLockActions$configureLegacy$1((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)coordinatorDesktopAppLockActions$configureLegacy$1;
    }
  }
  
  @DebugMetadata(f = "AI", l = {80}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$disable$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$disable$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$disable$1(Continuation<? super CoordinatorDesktopAppLockActions$disable$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.disable(list.get(0), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.disable(list.get(0), (Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      CoordinatorDesktopAppLockActions$disable$1 coordinatorDesktopAppLockActions$disable$1;
      (coordinatorDesktopAppLockActions$disable$1 = new CoordinatorDesktopAppLockActions$disable$1((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)coordinatorDesktopAppLockActions$disable$1;
    }
  }
  
  @DebugMetadata(f = "AI", l = {66}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$quickUnlock$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$quickUnlock$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$quickUnlock$1(Continuation<? super CoordinatorDesktopAppLockActions$quickUnlock$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.quickUnlock((Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.quickUnlock((Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$quickUnlock$1((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {106}, nl = {107}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$refreshAvailability$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class CoordinatorDesktopAppLockActions$refreshAvailability$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private MutableStateFlow L$0$5f790d9c;
    
    private MutableStateFlow L$1$5f790d9c;
    
    private int label;
    
    CoordinatorDesktopAppLockActions$refreshAvailability$1(Continuation<? super CoordinatorDesktopAppLockActions$refreshAvailability$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      boolean bool;
      MutableStateFlow mutableStateFlow1;
      MutableStateFlow mutableStateFlow2;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          mutableStateFlow1 = CoordinatorDesktopAppLockActions.this.available;
          try {
            MutableStateFlow mutableStateFlow = mutableStateFlow1;
            this.L$0$5f790d9c = mutableStateFlow1;
            this.L$1$5f790d9c = mutableStateFlow;
            this.label = 1;
            if (TimeoutKt.withTimeoutOrNull(60000L, new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(null) {
                  private int label;
                  
                  public final Object invokeSuspend(Object param1Object) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                      case 0:
                        ResultKt.throwOnFailure(param1Object);
                        this.label = 1;
                        return (CoordinatorDesktopAppLockActions.this.platform.isAvailable((Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.platform.isAvailable((Continuation)this);
                      case 1:
                        ResultKt.throwOnFailure(param1Object);
                        return param1Object;
                    } 
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
                  
                  public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                    return (Continuation)new Function2<>(CoordinatorDesktopAppLockActions.this, (Continuation)param1Continuation);
                  }
                }(Continuation)this) == object)
              return object; 
            bool = Intrinsics.areEqual(TimeoutKt.withTimeoutOrNull(60000L, new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(null) {
                    private int label;
                    
                    public final Object invokeSuspend(Object param1Object) {
                      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                      switch (this.label) {
                        case 0:
                          ResultKt.throwOnFailure(param1Object);
                          this.label = 1;
                          return (CoordinatorDesktopAppLockActions.this.platform.isAvailable((Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.platform.isAvailable((Continuation)this);
                        case 1:
                          ResultKt.throwOnFailure(param1Object);
                          return param1Object;
                      } 
                      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    
                    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
                      return (Continuation)new Function2<>(CoordinatorDesktopAppLockActions.this, (Continuation)param1Continuation);
                    }
                  }(Continuation)this), Boxing.boxBoolean(true));
          } catch (CancellationException cancellationException) {
            throw param1Object = null;
          } catch (Exception exception) {
            bool = false;
          } 
          mutableStateFlow1.setValue(Boxing.boxBoolean(bool));
          return Unit.INSTANCE;
        case 1:
          mutableStateFlow2 = this.L$1$5f790d9c;
          mutableStateFlow1 = this.L$0$5f790d9c;
          ResultKt.throwOnFailure(bool);
          bool = Intrinsics.areEqual(bool, Boxing.boxBoolean(true));
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$refreshAvailability$1((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {68}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$refreshCooldown$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class CoordinatorDesktopAppLockActions$refreshCooldown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$refreshCooldown$1(Continuation<? super CoordinatorDesktopAppLockActions$refreshCooldown$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.refresh((Continuation)this) == object) ? object : Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$refreshCooldown$1((Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {87}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$setQuickUnlock$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$setQuickUnlock$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$0;
    
    private int label;
    
    CoordinatorDesktopAppLockActions$setQuickUnlock$1(boolean param1Boolean, Continuation<? super CoordinatorDesktopAppLockActions$setQuickUnlock$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          if ((DesktopAppLockPolicy)CoordinatorDesktopAppLockActions.this.getPolicy().getValue() == null) {
            (DesktopAppLockPolicy)CoordinatorDesktopAppLockActions.this.getPolicy().getValue();
            return DesktopAppLockResult.NOT_ALLOWED;
          } 
          this.L$0 = SpillingKt.nullOutSpilledVariable(param1Object);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.updatePolicy(param1Object.getTimeout(), this.$enabled, (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.updatePolicy(param1Object.getTimeout(), this.$enabled, (Continuation)this);
        case 1:
          (DesktopAppLockPolicy)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$setQuickUnlock$1(this.$enabled, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {83}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"current"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$setTimeout$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$setTimeout$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private Object L$0;
    
    private int label;
    
    CoordinatorDesktopAppLockActions$setTimeout$1(DesktopAppLockTimeout param1DesktopAppLockTimeout, Continuation<? super CoordinatorDesktopAppLockActions$setTimeout$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          if ((DesktopAppLockPolicy)CoordinatorDesktopAppLockActions.this.getPolicy().getValue() == null) {
            (DesktopAppLockPolicy)CoordinatorDesktopAppLockActions.this.getPolicy().getValue();
            return DesktopAppLockResult.NOT_ALLOWED;
          } 
          this.L$0 = SpillingKt.nullOutSpilledVariable(param1Object);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.updatePolicy(this.$timeout, param1Object.getQuickUnlockEnabled(), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.updatePolicy(this.$timeout, param1Object.getQuickUnlockEnabled(), (Continuation)this);
        case 1:
          (DesktopAppLockPolicy)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$setTimeout$1(this.$timeout, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {131}, nl = {132}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$submit$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class CoordinatorDesktopAppLockActions$submit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$submit$2(Function2<? super List<char[]>, ? super Continuation<? super DesktopAppLockResult>, ? extends Object> param1Function2, List<char[]> param1List, Continuation<? super CoordinatorDesktopAppLockActions$submit$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<char[]> param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_2
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 434, 0 -> 32, 1 -> 84
      //   32: aload_1
      //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   36: aload_0
      //   37: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
      //   42: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
      //   45: aload_0
      //   46: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   49: invokestatic access$getPrepareOperation$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlin/jvm/functions/Function0;
      //   52: invokeinterface invoke : ()Ljava/lang/Object;
      //   57: pop
      //   58: aload_0
      //   59: getfield $operation : Lkotlin/jvm/functions/Function2;
      //   62: aload_0
      //   63: getfield $owned : Ljava/util/List;
      //   66: aload_0
      //   67: dup
      //   68: iconst_1
      //   69: putfield label : I
      //   72: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      //   77: dup
      //   78: aload_2
      //   79: if_acmpne -> 89
      //   82: aload_2
      //   83: areturn
      //   84: aload_1
      //   85: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   88: aload_1
      //   89: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
      //   92: astore_1
      //   93: aload_0
      //   94: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   97: invokestatic access$getOutcome$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   100: new com/aibrowser/desktop/DesktopLockFeedback
      //   103: dup
      //   104: aload_0
      //   105: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   108: aload_0
      //   109: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   112: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
      //   115: lconst_1
      //   116: ladd
      //   117: invokestatic access$setSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;J)V
      //   120: aload_0
      //   121: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   124: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
      //   127: aload_1
      //   128: invokespecial <init> : (JLcom/aibrowser/desktop/security/DesktopAppLockResult;)V
      //   131: invokeinterface setValue : (Ljava/lang/Object;)V
      //   136: aload_1
      //   137: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   140: if_acmpne -> 156
      //   143: aload_0
      //   144: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   147: invokestatic access$getCurrentForm$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   150: aconst_null
      //   151: invokeinterface setValue : (Ljava/lang/Object;)V
      //   156: aload_0
      //   157: getfield $owned : Ljava/util/List;
      //   160: checkcast java/lang/Iterable
      //   163: dup
      //   164: astore_1
      //   165: invokeinterface iterator : ()Ljava/util/Iterator;
      //   170: astore_1
      //   171: aload_1
      //   172: invokeinterface hasNext : ()Z
      //   177: ifeq -> 205
      //   180: aload_1
      //   181: invokeinterface next : ()Ljava/lang/Object;
      //   186: dup
      //   187: astore_2
      //   188: checkcast [C
      //   191: dup
      //   192: astore_3
      //   193: iconst_0
      //   194: iconst_0
      //   195: iconst_0
      //   196: bipush #6
      //   198: aconst_null
      //   199: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
      //   202: goto -> 171
      //   205: aload_0
      //   206: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   209: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   212: iconst_0
      //   213: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   216: invokeinterface setValue : (Ljava/lang/Object;)V
      //   221: aload_0
      //   222: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   225: invokevirtual refreshAvailability : ()V
      //   228: goto -> 430
      //   231: dup
      //   232: astore_1
      //   233: athrow
      //   234: pop
      //   235: aload_0
      //   236: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   239: invokestatic access$getOutcome$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   242: new com/aibrowser/desktop/DesktopLockFeedback
      //   245: dup
      //   246: aload_0
      //   247: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   250: aload_0
      //   251: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   254: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
      //   257: lconst_1
      //   258: ladd
      //   259: invokestatic access$setSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;J)V
      //   262: aload_0
      //   263: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   266: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
      //   269: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.STORAGE_FAILURE : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
      //   272: invokespecial <init> : (JLcom/aibrowser/desktop/security/DesktopAppLockResult;)V
      //   275: invokeinterface setValue : (Ljava/lang/Object;)V
      //   280: aload_0
      //   281: getfield $owned : Ljava/util/List;
      //   284: checkcast java/lang/Iterable
      //   287: dup
      //   288: astore_1
      //   289: invokeinterface iterator : ()Ljava/util/Iterator;
      //   294: astore_1
      //   295: aload_1
      //   296: invokeinterface hasNext : ()Z
      //   301: ifeq -> 329
      //   304: aload_1
      //   305: invokeinterface next : ()Ljava/lang/Object;
      //   310: dup
      //   311: astore_2
      //   312: checkcast [C
      //   315: dup
      //   316: astore_3
      //   317: iconst_0
      //   318: iconst_0
      //   319: iconst_0
      //   320: bipush #6
      //   322: aconst_null
      //   323: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
      //   326: goto -> 295
      //   329: aload_0
      //   330: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   333: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   336: iconst_0
      //   337: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   340: invokeinterface setValue : (Ljava/lang/Object;)V
      //   345: aload_0
      //   346: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   349: invokevirtual refreshAvailability : ()V
      //   352: goto -> 430
      //   355: astore_1
      //   356: aload_0
      //   357: getfield $owned : Ljava/util/List;
      //   360: checkcast java/lang/Iterable
      //   363: dup
      //   364: astore_2
      //   365: invokeinterface iterator : ()Ljava/util/Iterator;
      //   370: astore_2
      //   371: aload_2
      //   372: invokeinterface hasNext : ()Z
      //   377: ifeq -> 405
      //   380: aload_2
      //   381: invokeinterface next : ()Ljava/lang/Object;
      //   386: dup
      //   387: astore_3
      //   388: checkcast [C
      //   391: dup
      //   392: astore_3
      //   393: iconst_0
      //   394: iconst_0
      //   395: iconst_0
      //   396: bipush #6
      //   398: aconst_null
      //   399: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
      //   402: goto -> 371
      //   405: aload_0
      //   406: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   409: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
      //   412: iconst_0
      //   413: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
      //   416: invokeinterface setValue : (Ljava/lang/Object;)V
      //   421: aload_0
      //   422: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
      //   425: invokevirtual refreshAvailability : ()V
      //   428: aload_1
      //   429: athrow
      //   430: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   433: areturn
      //   434: new java/lang/IllegalStateException
      //   437: dup
      //   438: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   440: invokespecial <init> : (Ljava/lang/String;)V
      //   443: athrow
      // Exception table:
      //   from	to	target	type
      //   36	77	231	java/util/concurrent/CancellationException
      //   36	77	234	java/lang/Exception
      //   36	77	355	finally
      //   84	156	231	java/util/concurrent/CancellationException
      //   84	156	234	java/lang/Exception
      //   84	156	355	finally
      //   231	234	355	finally
      //   234	280	355	finally
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$submit$2(this.$operation, this.$owned, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {65}, nl = {-1}, i = {0}, s = {"L$0"}, n = {"it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$unlock$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\000\n\002\030\002\n\000\n\002\020 \n\002\020\031\020\000\032\0020\0012\f\020\002\032\b\022\004\022\0020\0040\003H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "it", "", ""})
  static final class CoordinatorDesktopAppLockActions$unlock$1 extends SuspendLambda implements Function2<List<? extends char[]>, Continuation<? super DesktopAppLockResult>, Object> {
    private int label;
    
    CoordinatorDesktopAppLockActions$unlock$1(Continuation<? super CoordinatorDesktopAppLockActions$unlock$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      List<char[]> list = (List)this.L$0;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.L$0 = SpillingKt.nullOutSpilledVariable(list);
          this.label = 1;
          return (CoordinatorDesktopAppLockActions.this.coordinator.verifyPassword(list.get(0), (Continuation)this) == object) ? object : CoordinatorDesktopAppLockActions.this.coordinator.verifyPassword(list.get(0), (Continuation)this);
        case 1:
          ResultKt.throwOnFailure(param1Object);
          return param1Object;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      CoordinatorDesktopAppLockActions$unlock$1 coordinatorDesktopAppLockActions$unlock$1;
      (coordinatorDesktopAppLockActions$unlock$1 = new CoordinatorDesktopAppLockActions$unlock$1((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)coordinatorDesktopAppLockActions$unlock$1;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\CoordinatorDesktopAppLockActions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */