package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\024\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J\t\020\022\032\0020\003HÆ\003J\t\020\023\032\0020\003HÆ\003J1\020\024\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\025\032\0020\0032\b\020\026\032\004\030\0010\001HÖ\004J\n\020\027\032\0020\030HÖ\004J\n\020\031\032\0020\032HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\nR\021\020\016\032\0020\0038F¢\006\006\032\004\b\017\020\n¨\006\033"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserOperationAdmission;", "", "busy", "", "active", "blockedReveal", "shielded", "<init>", "(ZZZZ)V", "getBusy", "()Z", "getActive", "getBlockedReveal", "getShielded", "ready", "getReady", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopBrowserOperationAdmission {
  private final boolean busy;
  
  private final boolean active;
  
  private final boolean blockedReveal;
  
  private final boolean shielded;
  
  public DesktopBrowserOperationAdmission(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4) {
    this.busy = paramBoolean1;
    this.active = paramBoolean2;
    this.blockedReveal = paramBoolean3;
    this.shielded = paramBoolean4;
  }
  
  public final boolean getReady() {
    return (!this.busy && this.active && !this.blockedReveal && !this.shielded);
  }
  
  public final String toString() {
    return "DesktopBrowserOperationAdmission(busy=" + this.busy + ", active=" + this.active + ", blockedReveal=" + this.blockedReveal + ", shielded=" + this.shielded + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = Boolean.hashCode(this.busy)) * 31 + Boolean.hashCode(this.active)) * 31 + Boolean.hashCode(this.blockedReveal)) * 31 + Boolean.hashCode(this.shielded);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserOperationAdmission))
      return false; 
    paramObject = paramObject;
    return (this.busy != ((DesktopBrowserOperationAdmission)paramObject).busy) ? false : ((this.active != ((DesktopBrowserOperationAdmission)paramObject).active) ? false : ((this.blockedReveal != ((DesktopBrowserOperationAdmission)paramObject).blockedReveal) ? false : (!(this.shielded != ((DesktopBrowserOperationAdmission)paramObject).shielded))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserOperationAdmission.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */