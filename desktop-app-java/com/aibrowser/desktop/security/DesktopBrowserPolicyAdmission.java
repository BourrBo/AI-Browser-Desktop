package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\t\n\002\b\027\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B+\022\b\020\002\032\004\030\0010\003\022\006\020\004\032\0020\005\022\b\020\006\032\004\030\0010\007\022\006\020\b\032\0020\007¢\006\004\b\t\020\nJ\013\020\026\032\004\030\0010\003HÆ\003J\t\020\027\032\0020\005HÆ\003J\020\020\030\032\004\030\0010\007HÆ\003¢\006\002\020\020J\t\020\031\032\0020\007HÆ\003J:\020\032\032\0020\0002\n\b\002\020\002\032\004\030\0010\0032\b\b\002\020\004\032\0020\0052\n\b\002\020\006\032\004\030\0010\0072\b\b\002\020\b\032\0020\007HÆ\001¢\006\002\020\033J\024\020\034\032\0020\0052\b\020\035\032\004\030\0010\001HÖ\004J\n\020\036\032\0020\037HÖ\004J\n\020 \032\0020!HÖ\004R\023\020\002\032\004\030\0010\003¢\006\b\n\000\032\004\b\013\020\fR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\r\020\016R\025\020\006\032\004\030\0010\007¢\006\n\n\002\020\021\032\004\b\017\020\020R\021\020\b\032\0020\007¢\006\b\n\000\032\004\b\022\020\023R\021\020\024\032\0020\0058F¢\006\006\032\004\b\025\020\016¨\006\""}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserPolicyAdmission;", "", "mode", "Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "authorized", "", "expectedGeneration", "", "currentGeneration", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockMode;ZLjava/lang/Long;J)V", "getMode", "()Lcom/aibrowser/desktop/security/DesktopAppLockMode;", "getAuthorized", "()Z", "getExpectedGeneration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCurrentGeneration", "()J", "current", "getCurrent", "component1", "component2", "component3", "component4", "copy", "(Lcom/aibrowser/desktop/security/DesktopAppLockMode;ZLjava/lang/Long;J)Lcom/aibrowser/desktop/security/DesktopBrowserPolicyAdmission;", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopBrowserPolicyAdmission {
  private final DesktopAppLockMode mode;
  
  private final boolean authorized;
  
  private final Long expectedGeneration;
  
  private final long currentGeneration;
  
  public DesktopBrowserPolicyAdmission(DesktopAppLockMode paramDesktopAppLockMode, boolean paramBoolean, Long paramLong, long paramLong1) {
    this.mode = paramDesktopAppLockMode;
    this.authorized = paramBoolean;
    this.expectedGeneration = paramLong;
    this.currentGeneration = paramLong1;
  }
  
  public final boolean getCurrent() {
    if (this.mode == DesktopAppLockMode.DISABLED || this.authorized)
      if (this.expectedGeneration != null) {
        long l = this.currentGeneration;
        if (this.expectedGeneration == null) {
        
        } else if (this.expectedGeneration.longValue() == l) {
          return true;
        } 
      } else {
        return true;
      }  
    return false;
  }
  
  public final String toString() {
    return "DesktopBrowserPolicyAdmission(mode=" + this.mode + ", authorized=" + this.authorized + ", expectedGeneration=" + this.expectedGeneration + ", currentGeneration=" + this.currentGeneration + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (this.mode == null) ? 0 : this.mode.hashCode()) * 31 + Boolean.hashCode(this.authorized)) * 31 + ((this.expectedGeneration == null) ? 0 : this.expectedGeneration.hashCode())) * 31 + Long.hashCode(this.currentGeneration);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserPolicyAdmission))
      return false; 
    paramObject = paramObject;
    return (this.mode != ((DesktopBrowserPolicyAdmission)paramObject).mode) ? false : ((this.authorized != ((DesktopBrowserPolicyAdmission)paramObject).authorized) ? false : (!Intrinsics.areEqual(this.expectedGeneration, ((DesktopBrowserPolicyAdmission)paramObject).expectedGeneration) ? false : (!(this.currentGeneration != ((DesktopBrowserPolicyAdmission)paramObject).currentGeneration))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserPolicyAdmission.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */