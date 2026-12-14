package com.aibrowser.desktop.diagnostics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\020\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B'\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J\t\020\021\032\0020\003HÆ\003J1\020\022\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\003HÆ\001J\024\020\023\032\0020\0242\b\020\025\032\004\030\0010\001HÖ\004J\n\020\026\032\0020\027HÖ\004J\n\020\030\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\f\020\nR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\r\020\n¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/diagnostics/LocalDesktopCrashReporter$SafeDiagnostic;", "", "operation", "", "category", "frame", "fingerprint", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOperation", "()Ljava/lang/String;", "getCategory", "getFrame", "getFingerprint", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
final class SafeDiagnostic {
  private final String operation;
  
  private final String category;
  
  private final String frame;
  
  private final String fingerprint;
  
  public SafeDiagnostic(String paramString1, String paramString2, String paramString3, String paramString4) {
    this.operation = paramString1;
    this.category = paramString2;
    this.frame = paramString3;
    this.fingerprint = paramString4;
  }
  
  public final String getOperation() {
    return this.operation;
  }
  
  public final String getCategory() {
    return this.category;
  }
  
  public final String getFrame() {
    return this.frame;
  }
  
  public final String getFingerprint() {
    return this.fingerprint;
  }
  
  public final String toString() {
    return "SafeDiagnostic(operation=" + this.operation + ", category=" + this.category + ", frame=" + this.frame + ", fingerprint=" + this.fingerprint + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = this.operation.hashCode()) * 31 + this.category.hashCode()) * 31 + this.frame.hashCode()) * 31 + this.fingerprint.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof SafeDiagnostic))
      return false; 
    paramObject = paramObject;
    return !Intrinsics.areEqual(this.operation, ((SafeDiagnostic)paramObject).operation) ? false : (!Intrinsics.areEqual(this.category, ((SafeDiagnostic)paramObject).category) ? false : (!Intrinsics.areEqual(this.frame, ((SafeDiagnostic)paramObject).frame) ? false : (!!Intrinsics.areEqual(this.fingerprint, ((SafeDiagnostic)paramObject).fingerprint))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\diagnostics\LocalDesktopCrashReporter$SafeDiagnostic.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */