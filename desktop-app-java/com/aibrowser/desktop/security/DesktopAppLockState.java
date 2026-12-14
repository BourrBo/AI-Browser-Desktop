package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\002\b\b\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\bv\030\0002\0020\001:\b\002\003\004\005\006\007\b\t\001\b\n\013\f\r\016\017\020\021¨\006\022À\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState;", "", "Loading", "Disabled", "Locked", "Verifying", "Cooldown", "Unlocked", "Corrupt", "ResetConfirmation", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Cooldown;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Corrupt;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Disabled;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Loading;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Locked;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Unlocked;", "Lcom/aibrowser/desktop/security/DesktopAppLockState$Verifying;", "AI Browser:desktop-app"})
public interface DesktopAppLockState {
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\030\002\n\000\n\002\020\t\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\017\022\006\020\002\032\0020\003¢\006\004\b\004\020\005J\t\020\b\032\0020\003HÆ\003J\023\020\t\032\0020\0002\b\b\002\020\002\032\0020\003HÆ\001J\024\020\n\032\0020\0132\b\020\f\032\004\030\0010\rHÖ\004J\n\020\016\032\0020\017HÖ\004J\n\020\020\032\0020\021HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\023\022\b\b\024\022\004\b\003\020\002¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Cooldown;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "remainingMillis", "", "<init>", "(J)V", "getRemainingMillis", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Cooldown implements DesktopAppLockState {
    private final long remainingMillis;
    
    public Cooldown(long param1Long) {
      this.remainingMillis = param1Long;
    }
    
    public final long getRemainingMillis() {
      return this.remainingMillis;
    }
    
    public final String toString() {
      return "Cooldown(remainingMillis=" + this.remainingMillis + ")";
    }
    
    public final int hashCode() {
      return Long.hashCode(this.remainingMillis);
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Cooldown))
        return false; 
      param1Object = param1Object;
      return !(this.remainingMillis != ((Cooldown)param1Object).remainingMillis);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Corrupt;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Corrupt implements DesktopAppLockState {
    public static final Corrupt INSTANCE = new Corrupt();
    
    public final String toString() {
      return "Corrupt";
    }
    
    public final int hashCode() {
      return -1463399105;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Corrupt))
        return false; 
      (Corrupt)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Disabled;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Disabled implements DesktopAppLockState {
    public static final Disabled INSTANCE = new Disabled();
    
    public final String toString() {
      return "Disabled";
    }
    
    public final int hashCode() {
      return -1690584694;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Disabled))
        return false; 
      (Disabled)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Loading;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Loading implements DesktopAppLockState {
    public static final Loading INSTANCE = new Loading();
    
    public final String toString() {
      return "Loading";
    }
    
    public final int hashCode() {
      return -2081929106;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Loading))
        return false; 
      (Loading)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Locked;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Locked implements DesktopAppLockState {
    public static final Locked INSTANCE = new Locked();
    
    public final String toString() {
      return "Locked";
    }
    
    public final int hashCode() {
      return -344187496;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Locked))
        return false; 
      (Locked)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$ResetConfirmation;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class ResetConfirmation implements DesktopAppLockState {
    public static final ResetConfirmation INSTANCE = new ResetConfirmation();
    
    public final String toString() {
      return "ResetConfirmation";
    }
    
    public final int hashCode() {
      return -432468010;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof ResetConfirmation))
        return false; 
      (ResetConfirmation)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Unlocked;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Unlocked implements DesktopAppLockState {
    public static final Unlocked INSTANCE = new Unlocked();
    
    public final String toString() {
      return "Unlocked";
    }
    
    public final int hashCode() {
      return 2122492401;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Unlocked))
        return false; 
      (Unlocked)param1Object;
      return true;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockState$Verifying;", "Lcom/aibrowser/desktop/security/DesktopAppLockState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Verifying implements DesktopAppLockState {
    public static final Verifying INSTANCE = new Verifying();
    
    public final String toString() {
      return "Verifying";
    }
    
    public final int hashCode() {
      return 1921348475;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof Verifying))
        return false; 
      (Verifying)param1Object;
      return true;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockState.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */