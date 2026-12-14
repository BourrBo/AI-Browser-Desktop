package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\004\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\bv\030\0002\0020\001:\004\002\003\004\005\001\004\006\007\b\t¨\006\nÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "", "Authorized", "Canceled", "Unavailable", "Failed", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Authorized;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Canceled;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Failed;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Unavailable;", "AI Browser:desktop-app"})
public interface DesktopPlatformAuthentication {
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\007\030\0002\0020\001B\021\b\000\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\024\020\002\032\0020\003X\004¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\t\022\b\b\n\022\004\b\003\020\000¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Authorized;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "request", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;)V", "getRequest$AI_Browser_desktop_app", "()Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Authorized implements DesktopPlatformAuthentication {
    private final DesktopAppLockPlatformRequest request;
    
    public Authorized(DesktopAppLockPlatformRequest param1DesktopAppLockPlatformRequest) {
      this.request = param1DesktopAppLockPlatformRequest;
    }
    
    public final DesktopAppLockPlatformRequest getRequest$AI_Browser_desktop_app() {
      return this.request;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Canceled;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Canceled implements DesktopPlatformAuthentication {
    public static final Canceled INSTANCE = new Canceled();
    
    public final String toString() {
      return "Canceled";
    }
    
    public final int hashCode() {
      return 892408673;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Canceled))
        return false; 
      (Canceled)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Failed;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Failed implements DesktopPlatformAuthentication {
    public static final Failed INSTANCE = new Failed();
    
    public final String toString() {
      return "Failed";
    }
    
    public final int hashCode() {
      return -1794886395;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Failed))
        return false; 
      (Failed)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication$Unavailable;", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Unavailable implements DesktopPlatformAuthentication {
    public static final Unavailable INSTANCE = new Unavailable();
    
    public final String toString() {
      return "Unavailable";
    }
    
    public final int hashCode() {
      return 800421000;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Unavailable))
        return false; 
      (Unavailable)param1Object;
      return true;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopPlatformAuthentication.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */