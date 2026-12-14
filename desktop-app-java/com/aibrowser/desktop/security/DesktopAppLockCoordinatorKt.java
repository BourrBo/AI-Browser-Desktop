package com.aibrowser.desktop.security;

import java.util.Arrays;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000T\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\003\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\000\n\002\020\031\n\002\b\006\n\002\030\002\n\000\n\002\030\002\n\000\032*\020\000\032\0020\0012\b\020\002\032\004\030\0010\0032\006\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\tH\002\032\020\020\n\032\0060\013j\002`\f*\0020\rH\002\032\030\020\016\032\0020\0172\006\020\002\032\0020\0032\006\020\020\032\0020\021H\002\032\032\020\022\032\004\030\0010\0232\006\020\024\032\0020\0252\006\020\026\032\0020\025H\002\032\030\020\027\032\0020\0212\006\020\030\032\0020\0212\006\020\031\032\0020\021H\002\032\030\020\032\032\0020\0052\006\020\033\032\0020\0342\006\020\035\032\0020\036H\002¨\006\037"}, d2 = {"renderDesktopAppLockPublication", "Lcom/aibrowser/desktop/security/DesktopAppLockPublication;", "current", "Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;", "corrupt", "", "phase", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "reveal", "Lcom/aibrowser/desktop/security/DesktopAppLockRevealSnapshot;", "operationalExceptionOrThrow", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "planWrongPassword", "Lcom/aibrowser/desktop/security/DesktopWrongPasswordPlan;", "now", "", "validateDesktopPassword", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "password", "", "confirmation", "saturatingAdd", "value", "amount", "acknowledgeSensitiveRevocation", "boundary", "Lcom/aibrowser/desktop/security/DesktopSensitiveAccessRevocation;", "monotonicClock", "Lcom/aibrowser/desktop/security/DesktopAppLockMonotonicClock;", "AI Browser:desktop-app"})
public final class DesktopAppLockCoordinatorKt {
  private static final boolean acknowledgeSensitiveRevocation(DesktopSensitiveAccessRevocation paramDesktopSensitiveAccessRevocation, DesktopAppLockMonotonicClock paramDesktopAppLockMonotonicClock) {
    boolean bool2;
    long l1 = paramDesktopAppLockMonotonicClock.nowMillis();
    try {
      bool2 = paramDesktopSensitiveAccessRevocation.revoke();
    } catch (Exception exception) {
      bool2 = false;
    } 
    boolean bool1 = bool2;
    long l2 = paramDesktopAppLockMonotonicClock.nowMillis() - l1;
    if (bool1)
      if ((0L <= l2) ? ((l2 < 2001L)) : false)
        return true;  
    return false;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockCoordinatorKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */