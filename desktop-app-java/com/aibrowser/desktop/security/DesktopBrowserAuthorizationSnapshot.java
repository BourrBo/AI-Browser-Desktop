package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\021\n\002\020\b\n\000\n\002\020\016\n\000\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003¢\006\004\b\006\020\007J\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\003HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\003HÆ\001J\024\020\022\032\0020\0032\b\020\023\032\004\030\0010\001HÖ\004J\n\020\024\032\0020\025HÖ\004J\n\020\026\032\0020\027HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\n\020\tR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\013\020\tR\021\020\f\032\0020\0038F¢\006\006\032\004\b\r\020\t¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserAuthorizationSnapshot;", "", "lifecycleReady", "", "operationReady", "policyCurrent", "<init>", "(ZZZ)V", "getLifecycleReady", "()Z", "getOperationReady", "getPolicyCurrent", "permitsCommit", "getPermitsCommit", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "AI Browser:desktop-app"})
final class DesktopBrowserAuthorizationSnapshot {
  private final boolean lifecycleReady;
  
  private final boolean operationReady;
  
  private final boolean policyCurrent;
  
  public DesktopBrowserAuthorizationSnapshot(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3) {
    this.lifecycleReady = paramBoolean1;
    this.operationReady = paramBoolean2;
    this.policyCurrent = paramBoolean3;
  }
  
  public final boolean getPermitsCommit() {
    return (this.lifecycleReady && this.operationReady && this.policyCurrent);
  }
  
  public final String toString() {
    return "DesktopBrowserAuthorizationSnapshot(lifecycleReady=" + this.lifecycleReady + ", operationReady=" + this.operationReady + ", policyCurrent=" + this.policyCurrent + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = Boolean.hashCode(this.lifecycleReady)) * 31 + Boolean.hashCode(this.operationReady)) * 31 + Boolean.hashCode(this.policyCurrent);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopBrowserAuthorizationSnapshot))
      return false; 
    paramObject = paramObject;
    return (this.lifecycleReady != ((DesktopBrowserAuthorizationSnapshot)paramObject).lifecycleReady) ? false : ((this.operationReady != ((DesktopBrowserAuthorizationSnapshot)paramObject).operationReady) ? false : (!(this.policyCurrent != ((DesktopBrowserAuthorizationSnapshot)paramObject).policyCurrent)));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserAuthorizationSnapshot.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */