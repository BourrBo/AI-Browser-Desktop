package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\000\n\002\020\013\n\002\b\016\b\002\030\0002\0020\001B)\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\b\020\005\032\004\030\0010\006\022\006\020\007\032\0020\b¢\006\004\b\t\020\nR\032\020\002\032\0020\003X\016¢\006\016\n\000\032\004\b\013\020\f\"\004\b\r\020\016R\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\017\020\fR\034\020\005\032\004\030\0010\006X\016¢\006\016\n\000\032\004\b\020\020\021\"\004\b\022\020\023R\021\020\007\032\0020\b¢\006\b\n\000\032\004\b\024\020\025¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockAbsenceEpisode;", "", "started", "", "timeout", "owners", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;", "enabledOrigin", "", "<init>", "(JJLcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;Z)V", "getStarted", "()J", "setStarted", "(J)V", "getTimeout", "getOwners", "()Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;", "setOwners", "(Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Absence;)V", "getEnabledOrigin", "()Z", "AI Browser:desktop-app"})
final class DesktopAppLockAbsenceEpisode {
  private long started;
  
  private final long timeout;
  
  private DesktopOwnedDialogGuard.Absence owners;
  
  private final boolean enabledOrigin;
  
  public DesktopAppLockAbsenceEpisode(long paramLong1, long paramLong2, DesktopOwnedDialogGuard.Absence paramAbsence, boolean paramBoolean) {
    this.started = paramLong1;
    this.timeout = paramLong2;
    this.owners = paramAbsence;
    this.enabledOrigin = paramBoolean;
  }
  
  public final long getStarted() {
    return this.started;
  }
  
  public final void setStarted(long paramLong) {
    this.started = paramLong;
  }
  
  public final long getTimeout() {
    return this.timeout;
  }
  
  public final DesktopOwnedDialogGuard.Absence getOwners() {
    return this.owners;
  }
  
  public final void setOwners(DesktopOwnedDialogGuard.Absence paramAbsence) {
    this.owners = null;
  }
  
  public final boolean getEnabledOrigin() {
    return this.enabledOrigin;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockAbsenceEpisode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */