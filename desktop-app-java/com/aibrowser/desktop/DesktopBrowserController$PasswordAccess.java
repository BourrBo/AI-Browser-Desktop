package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserSession;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000X\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\013\n\002\020\016\n\002\b\003\n\002\030\002\n\002\b\t\n\002\030\002\n\002\030\002\n\002\b\007\n\002\030\002\n\002\b\b\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\b\002\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007\022\006\020\b\032\0020\t¢\006\004\b\n\020\013R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\016\020\017R\021\020\006\032\0020\007¢\006\b\n\000\032\004\b\020\020\021R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\022\020\023R\021\020\024\032\0020\0258F¢\006\006\032\004\b\026\020\027R\023\020\030\032\004\030\0010\0318F¢\006\006\032\004\b\032\020\033R\023\020\034\032\004\030\0010\0258F¢\006\006\032\004\b\035\020\027R\021\020\036\032\0020\0038F¢\006\006\032\004\b\037\020\rR\021\020 \032\0020\0038F¢\006\006\032\004\b!\020\rR\031\020\"\032\n\030\0010#j\004\030\001`$8F¢\006\006\032\004\b%\020&R\032\020'\032\0020\003X\016¢\006\016\n\000\032\004\b(\020\r\"\004\b)\020*R\034\020+\032\004\030\0010,X\016¢\006\016\n\000\032\004\b-\020.\"\004\b/\0200R\034\0201\032\004\030\0010,X\016¢\006\016\n\000\032\004\b2\020.\"\004\b3\0200R\021\0204\032\00205¢\006\b\n\000\032\004\b6\0207R\027\0208\032\b\022\004\022\0020\00309¢\006\b\n\000\032\004\b:\020;¨\006<"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAccess;", "", "sequence", "", "operation", "Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "target", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordTarget;", "authorization", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAuthorization;", "<init>", "(JLcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordTarget;Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAuthorization;)V", "getSequence", "()J", "getOperation", "()Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "getTarget", "()Lcom/aibrowser/desktop/DesktopBrowserController$PasswordTarget;", "getAuthorization", "()Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAuthorization;", "tabId", "", "getTabId", "()Ljava/lang/String;", "session", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "getSession", "()Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "origin", "getOrigin", "targetRevision", "getTargetRevision", "authorizationGeneration", "getAuthorizationGeneration", "lease", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "getLease", "()Ljava/lang/AutoCloseable;", "privacyGeneration", "getPrivacyGeneration", "setPrivacyGeneration", "(J)V", "job", "Lkotlinx/coroutines/Job;", "getJob", "()Lkotlinx/coroutines/Job;", "setJob", "(Lkotlinx/coroutines/Job;)V", "cancellationJob", "getCancellationJob", "setCancellationJob", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getClosed", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "resumed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getResumed", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "AI Browser:desktop-app"})
final class PasswordAccess {
  private final long sequence;
  
  private final DesktopBrowserController.RendererOperation operation;
  
  private final DesktopBrowserController.PasswordTarget target;
  
  private final DesktopBrowserController.PasswordAuthorization authorization;
  
  private volatile long privacyGeneration;
  
  private volatile Job job;
  
  private volatile Job cancellationJob;
  
  private final AtomicBoolean closed;
  
  private final MutableStateFlow<Long> resumed;
  
  public PasswordAccess(long paramLong, DesktopBrowserController.RendererOperation paramRendererOperation, DesktopBrowserController.PasswordTarget paramPasswordTarget, DesktopBrowserController.PasswordAuthorization paramPasswordAuthorization) {
    this.sequence = paramLong;
    this.operation = paramRendererOperation;
    this.target = paramPasswordTarget;
    this.authorization = paramPasswordAuthorization;
    this.privacyGeneration = this.operation.getGeneration();
    this.job = this.operation.getJob();
    this.closed = new AtomicBoolean();
    this.resumed = StateFlowKt.MutableStateFlow(Long.valueOf(0L));
  }
  
  public final long getSequence() {
    return this.sequence;
  }
  
  public final String getTabId() {
    return this.target.getTabId();
  }
  
  public final DesktopBrowserSession getSession() {
    return this.target.getSession();
  }
  
  public final String getOrigin() {
    return this.target.getOrigin();
  }
  
  public final long getTargetRevision() {
    return this.target.getRevision();
  }
  
  public final long getAuthorizationGeneration() {
    return this.authorization.getGeneration();
  }
  
  public final AutoCloseable getLease() {
    return this.authorization.getLease();
  }
  
  public final long getPrivacyGeneration() {
    return this.privacyGeneration;
  }
  
  public final void setPrivacyGeneration(long paramLong) {
    this.privacyGeneration = paramLong;
  }
  
  public final Job getJob() {
    return this.job;
  }
  
  public final void setJob(Job paramJob) {
    this.job = paramJob;
  }
  
  public final Job getCancellationJob() {
    return this.cancellationJob;
  }
  
  public final void setCancellationJob(Job paramJob) {
    this.cancellationJob = paramJob;
  }
  
  public final AtomicBoolean getClosed() {
    return this.closed;
  }
  
  public final MutableStateFlow<Long> getResumed() {
    return this.resumed;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PasswordAccess.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */