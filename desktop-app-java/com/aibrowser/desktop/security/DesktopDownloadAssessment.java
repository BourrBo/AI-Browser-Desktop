package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\000\n\002\020\016\n\002\b\013\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B\033\022\006\020\002\032\0020\003\022\n\b\002\020\004\032\004\030\0010\005¢\006\004\b\006\020\007J\t\020\013\032\0020\003HÆ\003J\013\020\f\032\004\030\0010\005HÆ\003J\037\020\r\032\0020\0002\b\b\002\020\002\032\0020\0032\n\b\002\020\004\032\004\030\0010\005HÆ\001J\024\020\016\032\0020\0032\b\020\017\032\004\030\0010\001HÖ\004J\n\020\020\032\0020\021HÖ\004J\n\020\022\032\0020\005HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\002\020\bR\023\020\004\032\004\030\0010\005¢\006\b\n\000\032\004\b\t\020\nÊ\001\f\b\024\022\b\b\025\022\004\b\003\020\002¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopDownloadAssessment;", "", "isAllowed", "", "reason", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDownloadAssessment {
  private final boolean isAllowed;
  
  private final String reason;
  
  public DesktopDownloadAssessment(boolean paramBoolean, String paramString) {
    this.isAllowed = paramBoolean;
    this.reason = paramString;
  }
  
  public final boolean isAllowed() {
    return this.isAllowed;
  }
  
  public final String getReason() {
    return this.reason;
  }
  
  public final String toString() {
    return "DesktopDownloadAssessment(isAllowed=" + this.isAllowed + ", reason=" + this.reason + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = Boolean.hashCode(this.isAllowed)) * 31 + ((this.reason == null) ? 0 : this.reason.hashCode());
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopDownloadAssessment))
      return false; 
    paramObject = paramObject;
    return (this.isAllowed != ((DesktopDownloadAssessment)paramObject).isAllowed) ? false : (!!Intrinsics.areEqual(this.reason, ((DesktopDownloadAssessment)paramObject).reason));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopDownloadAssessment.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */