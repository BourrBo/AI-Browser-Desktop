package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopWindowsVerificationOwner;
import com.aibrowser.desktop.security.DesktopWindowsVerificationOwnerKt;
import com.aibrowser.desktop.security.DesktopWindowsVerificationOwnerProvider;
import com.aibrowser.desktop.security.DesktopWindowsVerificationWindowFacts;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\020\002\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\n\020\n\032\004\030\0010\007H\026J\016\020\013\032\0020\f2\006\020\r\032\0020\016J\006\020\017\032\0020\fR\016\020\002\032\0020\003X\004¢\006\002\n\000R\020\020\006\032\004\030\0010\007X\016¢\006\002\n\000R\016\020\b\032\0020\tX\016¢\006\002\n\000Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivacyWindowOwner;", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;", "facts", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;)V", "owner", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwner;", "closed", "", "current", "attach", "", "hwnd", "", "close", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivacyWindowOwner implements DesktopWindowsVerificationOwnerProvider {
  private final DesktopWindowsVerificationWindowFacts facts;
  
  private volatile DesktopWindowsVerificationOwner owner;
  
  private boolean closed;
  
  public DesktopPrivacyWindowOwner(DesktopWindowsVerificationWindowFacts paramDesktopWindowsVerificationWindowFacts) {
    this.facts = paramDesktopWindowsVerificationWindowFacts;
  }
  
  public final DesktopWindowsVerificationOwner current() {
    return this.owner;
  }
  
  public final synchronized void attach(long paramLong) {
    if (!this.closed && this.owner == null) {
      DesktopPrivacyWindowOwner desktopPrivacyWindowOwner = this;
      try {
        DesktopPrivacyWindowOwner desktopPrivacyWindowOwner1 = desktopPrivacyWindowOwner;
        object2 = Result.constructor-impl(Boolean.valueOf(DesktopWindowsVerificationOwnerKt.validWindowsVerificationOwner(paramLong, desktopPrivacyWindowOwner1.facts)));
      } catch (Throwable throwable) {
        object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Object object1 = object2;
      Object object2 = Boolean.FALSE;
      if (((Boolean)(Result.isFailure-impl(object1) ? (Boolean)object2 : (Boolean)object1)).booleanValue())
        this.owner = new DesktopWindowsVerificationOwner(paramLong); 
    } 
  }
  
  public final synchronized void close() {
    this.closed = true;
    this.owner = null;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivacyWindowOwner.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */