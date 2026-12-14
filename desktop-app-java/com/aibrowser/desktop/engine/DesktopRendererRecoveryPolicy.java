package com.aibrowser.desktop.engine;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\t\n\002\b\003\n\002\020#\n\002\020\016\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\000 \0272\0020\001:\001\027B\027\022\016\b\002\020\002\032\b\022\004\022\0020\0040\003¢\006\004\b\005\020\006J\036\020\f\032\0020\r2\006\020\016\032\0020\t2\006\020\017\032\0020\0202\006\020\021\032\0020\022J\b\020\023\032\0020\rH\002J\020\020\024\032\0020\r2\006\020\025\032\0020\026H\002R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\024\020\007\032\b\022\004\022\0020\t0\bX\004¢\006\002\n\000R\022\020\n\032\004\030\0010\004X\016¢\006\004\n\002\020\013Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererRecoveryPolicy;", "", "nowMillis", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "recreatedSessions", "", "", "lastHelperRestartMillis", "Ljava/lang/Long;", "decide", "Lcom/aibrowser/desktop/engine/DesktopRecoveryAction;", "sessionId", "failure", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "shuttingDown", "", "helperAction", "repairOrError", "category", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRendererRecoveryPolicy {
  private final Function0<Long> nowMillis;
  
  private final Set<String> recreatedSessions;
  
  private Long lastHelperRestartMillis;
  
  private DesktopRendererRecoveryPolicy(Function0<Long> paramFunction0) {
    this.nowMillis = paramFunction0;
    this.recreatedSessions = new LinkedHashSet<>();
  }
  
  public final synchronized DesktopRecoveryAction decide(String paramString, DesktopRendererFailure paramDesktopRendererFailure, boolean paramBoolean) {
    DesktopRendererFailure.Category category;
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    Intrinsics.checkNotNullParameter(paramDesktopRendererFailure, "failure");
    if (paramBoolean)
      return DesktopRecoveryAction.IGNORE; 
    if (!paramDesktopRendererFailure.getRecoverable()) {
      switch (WhenMappings.$EnumSwitchMapping$0[(category = paramDesktopRendererFailure.getCategory()).ordinal()]) {
        case 3:
        case 4:
          return DesktopRecoveryAction.OFFER_REPAIR;
      } 
      return DesktopRecoveryAction.SHOW_ERROR;
    } 
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopRendererFailure.getCategory().ordinal()]) {
      case 1:
        return this.recreatedSessions.add(category) ? DesktopRecoveryAction.RECREATE_SESSION : DesktopRecoveryAction.SHOW_ERROR;
      case 2:
        return helperAction();
      case 3:
        return helperAction();
      case 4:
        return DesktopRecoveryAction.OFFER_REPAIR;
      case 5:
        return DesktopRecoveryAction.SHOW_ERROR;
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  private final DesktopRecoveryAction helperAction() {
    long l = ((Number)this.nowMillis.invoke()).longValue();
    Long long_;
    if ((long_ = this.lastHelperRestartMillis) == null || l - long_.longValue() >= 60000L) {
      this.lastHelperRestartMillis = Long.valueOf(l);
      return DesktopRecoveryAction.RESTART_HELPER;
    } 
    return DesktopRecoveryAction.SHOW_ERROR;
  }
  
  public DesktopRendererRecoveryPolicy() {
    this(null, 1);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererRecoveryPolicy$Companion;", "", "<init>", "()V", "HELPER_COOLING_MILLIS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRendererRecoveryPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */