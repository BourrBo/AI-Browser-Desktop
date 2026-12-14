package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\t\n\002\030\002\n\002\b\005\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\006\020\020\032\0020\021J\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\005HÆ\003J\t\020\024\032\0020\007HÆ\003J'\020\025\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\b\b\002\020\006\032\0020\007HÆ\001J\024\020\026\032\0020\0272\b\020\030\032\004\030\0010\001HÖ\004J\n\020\031\032\0020\032HÖ\004J\n\020\033\032\0020\034HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\016\020\017¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserAuthorizationInputs;", "", "lifecycle", "Lcom/aibrowser/desktop/security/DesktopBrowserLifecycleAdmission;", "operation", "Lcom/aibrowser/desktop/security/DesktopBrowserOperationAdmission;", "policy", "Lcom/aibrowser/desktop/security/DesktopBrowserPolicyAdmission;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopBrowserLifecycleAdmission;Lcom/aibrowser/desktop/security/DesktopBrowserOperationAdmission;Lcom/aibrowser/desktop/security/DesktopBrowserPolicyAdmission;)V", "getLifecycle", "()Lcom/aibrowser/desktop/security/DesktopBrowserLifecycleAdmission;", "getOperation", "()Lcom/aibrowser/desktop/security/DesktopBrowserOperationAdmission;", "getPolicy", "()Lcom/aibrowser/desktop/security/DesktopBrowserPolicyAdmission;", "decision", "Lcom/aibrowser/desktop/security/DesktopBrowserAuthorizationSnapshot;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopBrowserAuthorizationInputs {
  private final DesktopBrowserLifecycleAdmission lifecycle;
  
  private final DesktopBrowserOperationAdmission operation;
  
  private final DesktopBrowserPolicyAdmission policy;
  
  public DesktopBrowserAuthorizationInputs(DesktopBrowserLifecycleAdmission paramDesktopBrowserLifecycleAdmission, DesktopBrowserOperationAdmission paramDesktopBrowserOperationAdmission, DesktopBrowserPolicyAdmission paramDesktopBrowserPolicyAdmission) {
    this.lifecycle = paramDesktopBrowserLifecycleAdmission;
    this.operation = paramDesktopBrowserOperationAdmission;
    this.policy = paramDesktopBrowserPolicyAdmission;
  }
  
  public final DesktopBrowserAuthorizationSnapshot decision() {
    return new DesktopBrowserAuthorizationSnapshot(this.lifecycle.getReady(), this.operation.getReady(), this.policy.getCurrent());
  }
  
  public final String toString() {
    return "DesktopBrowserAuthorizationInputs(lifecycle=" + this.lifecycle + ", operation=" + this.operation + ", policy=" + this.policy + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = this.lifecycle.hashCode()) * 31 + this.operation.hashCode()) * 31 + this.policy.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserAuthorizationInputs))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.lifecycle, ((DesktopBrowserAuthorizationInputs)paramObject).lifecycle) ? false : (!Intrinsics.areEqual(this.operation, ((DesktopBrowserAuthorizationInputs)paramObject).operation) ? false : (!!Intrinsics.areEqual(this.policy, ((DesktopBrowserAuthorizationInputs)paramObject).policy)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserAuthorizationInputs.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */