package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\002\b\003\n\002\020\t\n\000\n\002\030\002\n\002\b\002\n\002\020\013\n\002\b\r\b\002\030\0002\0020\001B3\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\022\020\b\032\016\022\004\022\0020\n\022\004\022\0020\0130\t¢\006\004\b\f\020\rJ\025\020\023\032\0020\0242\b\020\025\032\004\030\0010\017¢\006\002\020\026J\026\020\027\032\0020\0132\006\020\030\032\0020\0172\006\020\031\032\0020\024J\006\020\032\032\0020\013J\016\020\033\032\0020\0242\006\020\034\032\0020\nJ\006\020\035\032\0020\024J\020\020\036\032\0020\0242\006\020\037\032\0020\nH\002J\006\020 \032\0020\013R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\032\020\b\032\016\022\004\022\0020\n\022\004\022\0020\0130\tX\004¢\006\002\n\000R\016\020\016\032\0020\017X\016¢\006\002\n\000R\020\020\020\032\004\030\0010\021X\016¢\006\002\n\000R\020\020\022\032\004\030\0010\nX\016¢\006\002\n\000¨\006!"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockAbsencePolicy;", "", "dialogs", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "onDeadline", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/security/DesktopAppLockAbsenceEpisode;", "", "<init>", "(Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lkotlinx/coroutines/CoroutineScope;Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;Lkotlin/jvm/functions/Function1;)V", "eventOrder", "", "deadlineJob", "Lkotlinx/coroutines/Job;", "episode", "accept", "", "order", "(Ljava/lang/Long;)Z", "begin", "timeout", "enabledOrigin", "end", "acceptDeadline", "expected", "evaluate", "evaluateCurrent", "current", "cancelDeadline", "AI Browser:desktop-app"})
final class DesktopAppLockAbsencePolicy {
  private final DesktopOwnedDialogGuard dialogs;
  
  private final CoroutineScope scope;
  
  private final DesktopAppLockMonotonicClock monotonicClock;
  
  private final Function1<DesktopAppLockAbsenceEpisode, Unit> onDeadline;
  
  private long eventOrder;
  
  private Job deadlineJob;
  
  private DesktopAppLockAbsenceEpisode episode;
  
  public DesktopAppLockAbsencePolicy(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, CoroutineScope paramCoroutineScope, DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock, Function1<? super DesktopAppLockAbsenceEpisode, Unit> paramFunction1) {
    this.dialogs = paramDesktopOwnedDialogGuard;
    this.scope = paramCoroutineScope;
    this.monotonicClock = paramDesktopAppLockMonotonicClock;
    this.onDeadline = (Function1)paramFunction1;
    this.eventOrder = Long.MIN_VALUE;
  }
  
  public final boolean accept(Long paramLong) {
    if (paramLong == null)
      return true; 
    if (paramLong.longValue() <= this.eventOrder)
      return false; 
    this.eventOrder = paramLong.longValue();
    return true;
  }
  
  public final void begin(long paramLong, boolean paramBoolean) {
    this.episode = new DesktopAppLockAbsenceEpisode(this.monotonicClock.nowMillis(), paramLong, this.dialogs.captureAbsence(), paramBoolean);
  }
  
  public final void end() {
    this.episode = null;
    cancelDeadline();
  }
  
  public final boolean acceptDeadline(DesktopAppLockAbsenceEpisode paramDesktopAppLockAbsenceEpisode) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockAbsenceEpisode, "expected");
    if (this.episode != paramDesktopAppLockAbsenceEpisode)
      return false; 
    this.deadlineJob = null;
    return true;
  }
  
  public final boolean evaluate() {
    DesktopAppLockAbsenceEpisode desktopAppLockAbsenceEpisode1 = this.episode;
    DesktopAppLockAbsenceEpisode desktopAppLockAbsenceEpisode2 = desktopAppLockAbsenceEpisode1;
    DesktopAppLockAbsencePolicy desktopAppLockAbsencePolicy = this;
    desktopAppLockAbsencePolicy.cancelDeadline();
    long l = desktopAppLockAbsencePolicy.monotonicClock.nowMillis();
    DesktopOwnedDialogGuard.Absence absence;
    if ((absence = desktopAppLockAbsenceEpisode2.getOwners()) != null && desktopAppLockAbsencePolicy.dialogs.coversAbsence(absence)) {
    
    } else {
      if (absence != null) {
        if (desktopAppLockAbsencePolicy.dialogs.uncoveredSince$AI_Browser_desktop_app(absence) != null) {
          long l1 = desktopAppLockAbsencePolicy.dialogs.uncoveredSince$AI_Browser_desktop_app(absence).longValue();
          desktopAppLockAbsenceEpisode2.setStarted(l1);
        } else {
          desktopAppLockAbsencePolicy.dialogs.uncoveredSince$AI_Browser_desktop_app(absence);
        } 
        desktopAppLockAbsenceEpisode2.setOwners(null);
      } 
      boolean bool;
      if (bool = (l < desktopAppLockAbsenceEpisode2.getStarted() || l - desktopAppLockAbsenceEpisode2.getStarted() >= desktopAppLockAbsenceEpisode2.getTimeout()) ? true : false) {
        desktopAppLockAbsencePolicy.cancelDeadline();
      } else if (desktopAppLockAbsencePolicy.deadlineJob == null) {
        desktopAppLockAbsencePolicy.deadlineJob = BuildersKt.launch$default(desktopAppLockAbsencePolicy.scope, null, null, new DesktopAppLockAbsencePolicy$evaluateCurrent$2(desktopAppLockAbsenceEpisode2, null), 3, null);
      } 
      return bool;
    } 
    return (this.episode != null) ? (!desktopAppLockAbsenceEpisode2.getEnabledOrigin() ? false : "JD-Core does not support Kotlin") : false;
  }
  
  public final void cancelDeadline() {
    if (this.deadlineJob != null) {
      Job.cancel$default(this.deadlineJob, null, 1, null);
    } else {
    
    } 
    this.deadlineJob = null;
  }
  
  @DebugMetadata(f = "AI", l = {461}, nl = {462}, i = {0}, s = {"J$0"}, n = {"elapsed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopAppLockAbsencePolicy$evaluateCurrent$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopAppLockAbsencePolicy$evaluateCurrent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private long J$0;
    
    private int label;
    
    DesktopAppLockAbsencePolicy$evaluateCurrent$2(DesktopAppLockAbsenceEpisode param1DesktopAppLockAbsenceEpisode, Continuation<? super DesktopAppLockAbsencePolicy$evaluateCurrent$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      long l;
      Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          this.J$0 = l;
          this.label = 1;
          if (DelayKt.delay(((l = DesktopAppLockAbsencePolicy.this.monotonicClock.nowMillis() - this.$current.getStarted()) < 0L) ? 0L : RangesKt.coerceAtLeast(this.$current.getTimeout() - l, 0L), (Continuation)this) == object)
            return object; 
          DesktopAppLockAbsencePolicy.this.onDeadline.invoke(this.$current);
          return Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          DesktopAppLockAbsencePolicy.this.onDeadline.invoke(this.$current);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopAppLockAbsencePolicy$evaluateCurrent$2(this.$current, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockAbsencePolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */