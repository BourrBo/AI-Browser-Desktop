package com.aibrowser.desktop.security;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000R\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\020#\n\002\030\002\n\000\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\020\t\n\002\b\013\n\002\030\002\n\000\b\007\030\0002\0020\001:\002!\"B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\n\020\017\032\0060\020j\002`\021J\006\020\022\032\0020\023J\016\020\024\032\0020\0252\006\020\026\032\0020\023J\031\020\027\032\004\030\0010\0302\006\020\026\032\0020\023H\000¢\006\004\b\031\020\032J\037\020\033\032\0060\020j\002`\0212\f\020\034\032\b\022\004\022\0020\0160\rH\000¢\006\002\b\035J\020\020\036\032\0020\0162\006\020\037\032\0020\013H\002J\020\020 \032\0020\0252\006\020\037\032\0020\013H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\b\032\0020\001X\004¢\006\002\n\000R\024\020\t\032\b\022\004\022\0020\0130\nX\004¢\006\002\n\000R\032\020\f\032\016\022\n\022\b\022\004\022\0020\0160\r0\nX\004¢\006\002\n\000Ê\001\f\b$\022\b\b%\022\004\b\003\020\000¨\006#"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;", "", "clock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;Lkotlinx/coroutines/CoroutineScope;)V", "monitor", "leases", "", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;", "listeners", "Lkotlin/Function0;", "", "acquire", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "captureAbsence", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;", "coversAbsence", "", "absence", "uncoveredSince", "", "uncoveredSince$AI_Browser_desktop_app", "(Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;)Ljava/lang/Long;", "onChange", "listener", "onChange$AI_Browser_desktop_app", "retire", "lease", "live", "Absence", "Lease", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopOwnedDialogGuard {
  private final DesktopAppLockMonotonicClock clock;
  
  private final CoroutineScope scope;
  
  private final Object monitor;
  
  private final Set<Lease> leases;
  
  private final Set<Function0<Unit>> listeners;
  
  @JvmField
  public static final int $stable = 8;
  
  public DesktopOwnedDialogGuard(DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock, CoroutineScope paramCoroutineScope) {
    this.clock = paramDesktopAppLockMonotonicClock;
    this.scope = paramCoroutineScope;
    this.monitor = new Object();
    this.leases = new LinkedHashSet<>();
    this.listeners = new LinkedHashSet<>();
  }
  
  public final AutoCloseable acquire() {
    // Byte code:
    //   0: aload_0
    //   1: getfield monitor : Ljava/lang/Object;
    //   4: dup
    //   5: astore_1
    //   6: monitorenter
    //   7: new com/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease
    //   10: dup
    //   11: aload_0
    //   12: getfield clock : Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;
    //   15: invokeinterface nowMillis : ()J
    //   20: invokespecial <init> : (J)V
    //   23: dup
    //   24: astore_2
    //   25: astore_3
    //   26: aload_0
    //   27: getfield leases : Ljava/util/Set;
    //   30: checkcast java/util/Collection
    //   33: aload_3
    //   34: invokeinterface add : (Ljava/lang/Object;)Z
    //   39: pop
    //   40: aload_2
    //   41: astore_2
    //   42: aload_1
    //   43: monitorexit
    //   44: aload_2
    //   45: goto -> 53
    //   48: astore_2
    //   49: aload_1
    //   50: monitorexit
    //   51: aload_2
    //   52: athrow
    //   53: dup
    //   54: astore_1
    //   55: aload_0
    //   56: getfield scope : Lkotlinx/coroutines/CoroutineScope;
    //   59: aconst_null
    //   60: aconst_null
    //   61: new com/aibrowser/desktop/security/DesktopOwnedDialogGuard$acquire$1
    //   64: dup
    //   65: aload_0
    //   66: aload_1
    //   67: aconst_null
    //   68: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;Lkotlin/coroutines/Continuation;)V
    //   71: checkcast kotlin/jvm/functions/Function2
    //   74: iconst_3
    //   75: aconst_null
    //   76: invokestatic launch$default : (Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/Job;
    //   79: invokevirtual setJob : (Lkotlinx/coroutines/Job;)V
    //   82: aload_1
    //   83: invokevirtual getJob : ()Lkotlinx/coroutines/Job;
    //   86: dup
    //   87: ifnull -> 106
    //   90: aload_0
    //   91: aload_1
    //   92: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;)Lkotlin/jvm/functions/Function1;
    //   97: invokeinterface invokeOnCompletion : (Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;
    //   102: pop
    //   103: goto -> 107
    //   106: pop
    //   107: aload_0
    //   108: aload_1
    //   109: <illegal opcode> close : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;)Ljava/lang/AutoCloseable;
    //   114: areturn
    // Exception table:
    //   from	to	target	type
    //   7	42	48	finally
  }
  
  public final Absence captureAbsence() {
    synchronized (this.monitor) {
      Set<Lease> set1 = this.leases;
      Set<Lease> set1 = set1;
      ArrayList<Lease> arrayList = new ArrayList();
      Iterator<Lease> iterator = set1.iterator();
      while (iterator.hasNext()) {
        Lease lease1;
        Lease lease2 = (Lease)(lease1 = (Lease)iterator.next());
        if (live(lease2))
          arrayList.add(lease1); 
      } 
      Set<? extends Object> set = CollectionsKt.toSet(arrayList);
      return new Absence(set);
    } 
  }
  
  public final boolean coversAbsence(Absence paramAbsence) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'absence'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getfield monitor : Ljava/lang/Object;
    //   10: dup
    //   11: astore_2
    //   12: monitorenter
    //   13: aload_0
    //   14: getfield leases : Ljava/util/Set;
    //   17: checkcast java/lang/Iterable
    //   20: dup
    //   21: astore_3
    //   22: instanceof java/util/Collection
    //   25: ifeq -> 40
    //   28: aload_3
    //   29: checkcast java/util/Collection
    //   32: invokeinterface isEmpty : ()Z
    //   37: ifne -> 105
    //   40: aload_3
    //   41: invokeinterface iterator : ()Ljava/util/Iterator;
    //   46: astore_3
    //   47: aload_3
    //   48: invokeinterface hasNext : ()Z
    //   53: ifeq -> 105
    //   56: aload_3
    //   57: invokeinterface next : ()Ljava/lang/Object;
    //   62: dup
    //   63: astore #4
    //   65: checkcast com/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease
    //   68: astore #4
    //   70: aload_0
    //   71: aload #4
    //   73: invokespecial live : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;)Z
    //   76: ifeq -> 97
    //   79: aload_1
    //   80: invokevirtual getOwners$AI_Browser_desktop_app : ()Ljava/util/Set;
    //   83: aload #4
    //   85: invokeinterface contains : (Ljava/lang/Object;)Z
    //   90: ifeq -> 97
    //   93: iconst_1
    //   94: goto -> 98
    //   97: iconst_0
    //   98: ifeq -> 47
    //   101: iconst_1
    //   102: goto -> 106
    //   105: iconst_0
    //   106: istore_1
    //   107: aload_2
    //   108: monitorexit
    //   109: iload_1
    //   110: ireturn
    //   111: astore_3
    //   112: aload_2
    //   113: monitorexit
    //   114: aload_3
    //   115: athrow
    // Exception table:
    //   from	to	target	type
    //   13	107	111	finally
  }
  
  public final Long uncoveredSince$AI_Browser_desktop_app(Absence paramAbsence) {
    Intrinsics.checkNotNullParameter(paramAbsence, "absence");
    synchronized (this.monitor) {
      Set<Object> set1 = paramAbsence.getOwners$AI_Browser_desktop_app();
      Set<Object> set2 = set1;
      ArrayList<Set<Object>> arrayList = new ArrayList();
      Iterator<Set<Object>> iterator = set2.iterator();
      while (iterator.hasNext()) {
        if (set2 = iterator.next() instanceof Lease)
          arrayList.add(set2); 
      } 
      Lease lease;
      (lease = (Lease)iterator.next()).getEnded();
      Long long_ = Long.valueOf(((lease = (Lease)iterator.next()).getEnded() != null) ? (lease = (Lease)iterator.next()).getEnded().longValue() : lease.getDeadline());
      while (iterator.hasNext()) {
        Lease lease1;
        (lease1 = (Lease)iterator.next()).getEnded();
        Long long_1 = Long.valueOf(((lease1 = (Lease)iterator.next()).getEnded() != null) ? (lease1 = (Lease)iterator.next()).getEnded().longValue() : lease1.getDeadline());
        if (long_.compareTo(long_1) < 0)
          long_ = long_1; 
      } 
      return !(iterator = arrayList.iterator()).hasNext() ? null : long_;
    } 
  }
  
  public final AutoCloseable onChange$AI_Browser_desktop_app(Function0<Unit> paramFunction0) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'listener'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getfield monitor : Ljava/lang/Object;
    //   10: dup
    //   11: astore_2
    //   12: monitorenter
    //   13: aload_0
    //   14: getfield listeners : Ljava/util/Set;
    //   17: checkcast java/util/Collection
    //   20: aload_1
    //   21: invokeinterface add : (Ljava/lang/Object;)Z
    //   26: pop
    //   27: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   30: pop
    //   31: aload_2
    //   32: monitorexit
    //   33: goto -> 41
    //   36: astore_1
    //   37: aload_2
    //   38: monitorexit
    //   39: aload_1
    //   40: athrow
    //   41: aload_0
    //   42: aload_1
    //   43: <illegal opcode> close : (Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lkotlin/jvm/functions/Function0;)Ljava/lang/AutoCloseable;
    //   48: areturn
    // Exception table:
    //   from	to	target	type
    //   13	31	36	finally
  }
  
  private final void retire(Lease paramLease) {
    synchronized (this.monitor) {
      if (!this.leases.remove(paramLease))
        return; 
      paramLease.setEnded(Long.valueOf(Math.min(this.clock.nowMillis(), paramLease.getDeadline())));
      List<?> list = CollectionsKt.toList(this.listeners);
    } 
    List<?> list2 = list;
    if (paramLease.getJob() != null) {
      Job.cancel$default(paramLease.getJob(), null, 1, null);
    } else {
      paramLease.getJob();
    } 
    List<?> list1;
    Iterator<?> iterator = (list1 = list2).iterator();
    while (iterator.hasNext()) {
      Function0 function0;
      (function0 = (Function0)(list1 = (List<?>)iterator.next())).invoke();
    } 
  }
  
  private final boolean live(Lease paramLease) {
    long l;
    return ((l = this.clock.nowMillis()) >= paramLease.getStarted() && l - paramLease.getStarted() < 900000L);
  }
  
  private static final Unit acquire$lambda$1(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, Lease paramLease, Throwable paramThrowable) {
    paramDesktopOwnedDialogGuard.retire(paramLease);
    return Unit.INSTANCE;
  }
  
  private static final void acquire$lambda$2(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, Lease paramLease) {
    paramDesktopOwnedDialogGuard.retire(paramLease);
  }
  
  private static final void onChange$lambda$1(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, Function0 paramFunction0) {
    synchronized (paramDesktopOwnedDialogGuard.monitor) {
      paramDesktopOwnedDialogGuard.listeners.remove(paramFunction0);
      return;
    } 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\000\n\002\020\"\n\002\b\005\n\002\030\002\n\000\b\007\030\0002\0020\001B\027\b\000\022\f\020\002\032\b\022\004\022\0020\0010\003¢\006\004\b\004\020\005R\032\020\002\032\b\022\004\022\0020\0010\003X\004¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\t\022\b\b\n\022\004\b\003\020\000¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;", "", "owners", "", "<init>", "(Ljava/util/Set;)V", "getOwners$AI_Browser_desktop_app", "()Ljava/util/Set;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Absence {
    private final Set<Object> owners;
    
    public Absence(Set<? extends Object> param1Set) {
      this.owners = (Set)param1Set;
    }
    
    public final Set<Object> getOwners$AI_Browser_desktop_app() {
      return this.owners;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\r\n\002\030\002\n\002\b\005\b\002\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\t\020\007R\036\020\n\032\004\030\0010\003X\016¢\006\020\n\002\020\017\032\004\b\013\020\f\"\004\b\r\020\016R\034\020\020\032\004\030\0010\021X\016¢\006\016\n\000\032\004\b\022\020\023\"\004\b\024\020\025¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;", "", "started", "", "<init>", "(J)V", "getStarted", "()J", "deadline", "getDeadline", "ended", "getEnded", "()Ljava/lang/Long;", "setEnded", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "AI Browser:desktop-app"})
  private static final class Lease {
    private final long started;
    
    private final long deadline;
    
    private Long ended;
    
    private Job job;
    
    public Lease(long param1Long) {
      this.started = param1Long;
      this.deadline = (this.started > 9223372036853875807L) ? Long.MAX_VALUE : (this.started + 900000L);
    }
    
    public final long getStarted() {
      return this.started;
    }
    
    public final long getDeadline() {
      return this.deadline;
    }
    
    public final Long getEnded() {
      return this.ended;
    }
    
    public final void setEnded(Long param1Long) {
      this.ended = param1Long;
    }
    
    public final Job getJob() {
      return this.job;
    }
    
    public final void setJob(Job param1Job) {
      this.job = param1Job;
    }
  }
  
  @DebugMetadata(f = "AI", l = {39}, nl = {40}, i = {0}, s = {"J$0"}, n = {"elapsed"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopOwnedDialogGuard$acquire$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopOwnedDialogGuard$acquire$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private long J$0;
    
    private int label;
    
    DesktopOwnedDialogGuard$acquire$1(DesktopOwnedDialogGuard.Lease param1Lease, Continuation<? super DesktopOwnedDialogGuard$acquire$1> param1Continuation) {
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
          if (DelayKt.delay(((l = DesktopOwnedDialogGuard.this.clock.nowMillis() - this.$lease.getStarted()) < 0L) ? 0L : RangesKt.coerceAtLeast(900000L - l, 0L), (Continuation)this) == object)
            return object; 
          DesktopOwnedDialogGuard.this.retire(this.$lease);
          return Unit.INSTANCE;
        case 1:
          ResultKt.throwOnFailure(param1Object);
          DesktopOwnedDialogGuard.this.retire(this.$lease);
          return Unit.INSTANCE;
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopOwnedDialogGuard$acquire$1(this.$lease, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopOwnedDialogGuard.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */