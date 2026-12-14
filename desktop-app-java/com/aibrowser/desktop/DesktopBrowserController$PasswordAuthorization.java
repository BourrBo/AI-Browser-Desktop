package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\000\n\002\030\002\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\016\020\004\032\n\030\0010\005j\004\030\001`\006¢\006\004\b\007\020\bJ\t\020\r\032\0020\003HÆ\003J\021\020\016\032\n\030\0010\005j\004\030\001`\006HÆ\003J%\020\017\032\0020\0002\b\b\002\020\002\032\0020\0032\020\b\002\020\004\032\n\030\0010\005j\004\030\001`\006HÆ\001J\024\020\020\032\0020\0212\b\020\022\032\004\030\0010\001HÖ\004J\n\020\023\032\0020\024HÖ\004J\n\020\025\032\0020\026HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\031\020\004\032\n\030\0010\005j\004\030\001`\006¢\006\b\n\000\032\004\b\013\020\f¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordAuthorization;", "", "generation", "", "lease", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "(JLjava/lang/AutoCloseable;)V", "getGeneration", "()J", "getLease", "()Ljava/lang/AutoCloseable;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class PasswordAuthorization {
  private final long generation;
  
  private final AutoCloseable lease;
  
  public PasswordAuthorization(long paramLong, AutoCloseable paramAutoCloseable) {
    this.generation = paramLong;
    this.lease = paramAutoCloseable;
  }
  
  public final long getGeneration() {
    return this.generation;
  }
  
  public final AutoCloseable getLease() {
    return this.lease;
  }
  
  public final String toString() {
    return "PasswordAuthorization(generation=" + this.generation + ", lease=" + this.lease + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Long.hashCode(this.generation)) * 31 + ((this.lease == null) ? 0 : this.lease.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof PasswordAuthorization))
      return false; 
    paramObject = paramObject;
    return (this.generation != ((PasswordAuthorization)paramObject).generation) ? false : (!!Intrinsics.areEqual(this.lease, ((PasswordAuthorization)paramObject).lease));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PasswordAuthorization.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */