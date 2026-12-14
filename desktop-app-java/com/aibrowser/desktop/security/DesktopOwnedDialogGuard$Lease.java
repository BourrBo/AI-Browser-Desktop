package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\r\n\002\030\002\n\002\b\005\b\002\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007R\021\020\b\032\0020\003¢\006\b\n\000\032\004\b\t\020\007R\036\020\n\032\004\030\0010\003X\016¢\006\020\n\002\020\017\032\004\b\013\020\f\"\004\b\r\020\016R\034\020\020\032\004\030\0010\021X\016¢\006\016\n\000\032\004\b\022\020\023\"\004\b\024\020\025¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard$Lease;", "", "started", "", "<init>", "(J)V", "getStarted", "()J", "deadline", "getDeadline", "ended", "getEnded", "()Ljava/lang/Long;", "setEnded", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "AI Browser:desktop-app"})
final class Lease {
  private final long started;
  
  private final long deadline;
  
  private Long ended;
  
  private Job job;
  
  public Lease(long paramLong) {
    this.started = paramLong;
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
  
  public final void setEnded(Long paramLong) {
    this.ended = paramLong;
  }
  
  public final Job getJob() {
    return this.job;
  }
  
  public final void setJob(Job paramJob) {
    this.job = paramJob;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopOwnedDialogGuard$Lease.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */