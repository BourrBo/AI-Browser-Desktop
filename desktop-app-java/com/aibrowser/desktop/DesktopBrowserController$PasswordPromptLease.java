package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\002\030\002\n\000\br\030\0002\0020\001:\002\002\003\001\002\004\005¨\006\006À\006\003"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease;", "", "Acquired", "Failed", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease$Acquired;", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease$Failed;", "AI Browser:desktop-app"})
interface PasswordPromptLease {
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\016\020\002\032\n\030\0010\003j\004\030\001`\004¢\006\004\b\005\020\006J\021\020\t\032\n\030\0010\003j\004\030\001`\004HÆ\003J\033\020\n\032\0020\0002\020\b\002\020\002\032\n\030\0010\003j\004\030\001`\004HÆ\001J\024\020\013\032\0020\f2\b\020\r\032\004\030\0010\016HÖ\004J\n\020\017\032\0020\020HÖ\004J\n\020\021\032\0020\022HÖ\004R\031\020\002\032\n\030\0010\003j\004\030\001`\004¢\006\b\n\000\032\004\b\007\020\bÊ\001\f\b\024\022\b\b\025\022\004\b\003\020\000¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease$Acquired;", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease;", "value", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "(Ljava/lang/AutoCloseable;)V", "getValue", "()Ljava/lang/AutoCloseable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Acquired implements PasswordPromptLease {
    private final AutoCloseable value;
    
    public Acquired(AutoCloseable param2AutoCloseable) {
      this.value = param2AutoCloseable;
    }
    
    public final AutoCloseable getValue() {
      return this.value;
    }
    
    public final String toString() {
      return "Acquired(value=" + this.value + ")";
    }
    
    public final int hashCode() {
      return (this.value == null) ? 0 : this.value.hashCode();
    }
    
    public final boolean equals(Object param2Object) {
      if (this == param2Object)
        return true; 
      if (!(param2Object instanceof Acquired))
        return false; 
      param2Object = param2Object;
      return !!Intrinsics.areEqual(this.value, ((Acquired)param2Object).value);
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000*\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\bÇ\n\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\024\020\004\032\0020\0052\b\020\006\032\004\030\0010\007HÖ\004J\n\020\b\032\0020\tHÖ\004J\n\020\n\032\0020\013HÖ\004Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease$Failed;", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
  public static final class Failed implements PasswordPromptLease {
    public static final Failed INSTANCE = new Failed();
    
    public final String toString() {
      return "Failed";
    }
    
    public final int hashCode() {
      return 1431280393;
    }
    
    public final boolean equals(Object param2Object) {
      if (this == param2Object)
        return true; 
      if (!(param2Object instanceof Failed))
        return false; 
      (Failed)param2Object;
      return true;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PasswordPromptLease.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */