package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\000\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\031\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\013\020\r\032\004\030\0010\005HÆ\003J\037\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\005HÆ\001J\024\020\017\032\0020\0202\b\020\021\032\004\030\0010\001HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\025HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\n\020\013¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$RendererOperation;", "", "generation", "", "job", "Lkotlinx/coroutines/Job;", "<init>", "(JLkotlinx/coroutines/Job;)V", "getGeneration", "()J", "getJob", "()Lkotlinx/coroutines/Job;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class RendererOperation {
  private final long generation;
  
  private final Job job;
  
  public RendererOperation(long paramLong, Job paramJob) {
    this.generation = paramLong;
    this.job = paramJob;
  }
  
  public final long getGeneration() {
    return this.generation;
  }
  
  public final Job getJob() {
    return this.job;
  }
  
  public final String toString() {
    return "RendererOperation(generation=" + this.generation + ", job=" + this.job + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Long.hashCode(this.generation)) * 31 + ((this.job == null) ? 0 : this.job.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof RendererOperation))
      return false; 
    paramObject = paramObject;
    return (this.generation != ((RendererOperation)paramObject).generation) ? false : (!!Intrinsics.areEqual(this.job, ((RendererOperation)paramObject).job));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$RendererOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */