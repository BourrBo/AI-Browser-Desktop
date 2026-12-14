package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\002\b\b\n\002\030\002\n\000\b\001\030\0002\0020\001BY\022\026\b\002\020\002\032\020\022\f\022\n\030\0010\004j\004\030\001`\0050\003\022\016\b\002\020\006\032\b\022\004\022\0020\0070\003\022(\b\002\020\b\032\"\022\006\022\004\030\0010\007\022\020\022\016\022\004\022\0020\007\022\004\022\0020\0130\n\022\004\022\0020\0130\t¢\006\004\b\f\020\rR\037\020\002\032\020\022\f\022\n\030\0010\004j\004\030\001`\0050\003¢\006\b\n\000\032\004\b\016\020\017R\027\020\006\032\b\022\004\022\0020\0070\003¢\006\b\n\000\032\004\b\020\020\017R1\020\b\032\"\022\006\022\004\030\0010\007\022\020\022\016\022\004\022\0020\007\022\004\022\0020\0130\n\022\004\022\0020\0130\t¢\006\b\n\000\032\004\b\021\020\022Ê\001\f\b\024\022\b\b\025\022\004\b\003\020\002¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/DesktopPasswordAuthorizationPorts;", "", "promptLease", "Lkotlin/Function0;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "generation", "", "commit", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "getPromptLease", "()Lkotlin/jvm/functions/Function0;", "getGeneration", "getCommit", "()Lkotlin/jvm/functions/Function2;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPasswordAuthorizationPorts {
  private final Function0<AutoCloseable> promptLease;
  
  private final Function0<Long> generation;
  
  private final Function2<Long, Function1<? super Long, Boolean>, Boolean> commit;
  
  public DesktopPasswordAuthorizationPorts(Function0<? extends AutoCloseable> paramFunction0, Function0<Long> paramFunction01, Function2<? super Long, ? super Function1<? super Long, Boolean>, Boolean> paramFunction2) {
    this.promptLease = (Function0)paramFunction0;
    this.generation = paramFunction01;
    this.commit = (Function2)paramFunction2;
  }
  
  public final Function0<AutoCloseable> getPromptLease() {
    return this.promptLease;
  }
  
  public final Function0<Long> getGeneration() {
    return this.generation;
  }
  
  public final Function2<Long, Function1<? super Long, Boolean>, Boolean> getCommit() {
    return this.commit;
  }
  
  public DesktopPasswordAuthorizationPorts() {
    this(null, null, null, 7);
  }
  
  private static final AutoCloseable _init_$lambda$0() {
    return null;
  }
  
  private static final long _init_$lambda$1() {
    return 0L;
  }
  
  private static final boolean _init_$lambda$2(Long paramLong, Function1 paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "<unused var>");
    return false;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPasswordAuthorizationPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */