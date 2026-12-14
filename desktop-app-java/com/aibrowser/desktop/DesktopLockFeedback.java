package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockResult;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\000\n\002\030\002\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0202\b\020\021\032\004\030\0010\001HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\025HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\002¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/DesktopLockFeedback;", "", "sequence", "", "result", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "<init>", "(JLcom/aibrowser/desktop/security/DesktopAppLockResult;)V", "getSequence", "()J", "getResult", "()Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopLockFeedback {
  private final long sequence;
  
  private final DesktopAppLockResult result;
  
  public DesktopLockFeedback(long paramLong, DesktopAppLockResult paramDesktopAppLockResult) {
    this.sequence = paramLong;
    this.result = paramDesktopAppLockResult;
  }
  
  public final long getSequence() {
    return this.sequence;
  }
  
  public final DesktopAppLockResult getResult() {
    return this.result;
  }
  
  public final String toString() {
    return "DesktopLockFeedback(sequence=" + this.sequence + ", result=" + this.result + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Long.hashCode(this.sequence)) * 31 + this.result.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopLockFeedback))
      return false; 
    paramObject = paramObject;
    return (this.sequence != ((DesktopLockFeedback)paramObject).sequence) ? false : (!(this.result != ((DesktopLockFeedback)paramObject).result));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopLockFeedback.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */