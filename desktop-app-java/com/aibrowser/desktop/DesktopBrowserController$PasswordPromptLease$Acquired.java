package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\007\n\002\020\013\n\000\n\002\020\000\n\000\n\002\020\b\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\b\030\0002\0020\001B\027\022\016\020\002\032\n\030\0010\003j\004\030\001`\004¢\006\004\b\005\020\006J\021\020\t\032\n\030\0010\003j\004\030\001`\004HÆ\003J\033\020\n\032\0020\0002\020\b\002\020\002\032\n\030\0010\003j\004\030\001`\004HÆ\001J\024\020\013\032\0020\f2\b\020\r\032\004\030\0010\016HÖ\004J\n\020\017\032\0020\020HÖ\004J\n\020\021\032\0020\022HÖ\004R\031\020\002\032\n\030\0010\003j\004\030\001`\004¢\006\b\n\000\032\004\b\007\020\bÊ\001\f\b\024\022\b\b\025\022\004\b\003\020\000¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease$Acquired;", "Lcom/aibrowser/desktop/DesktopBrowserController$PasswordPromptLease;", "value", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "(Ljava/lang/AutoCloseable;)V", "getValue", "()Ljava/lang/AutoCloseable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class Acquired implements DesktopBrowserController.PasswordPromptLease {
  private final AutoCloseable value;
  
  public Acquired(AutoCloseable paramAutoCloseable) {
    this.value = paramAutoCloseable;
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
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof Acquired))
      return false; 
    paramObject = paramObject;
    return !!Intrinsics.areEqual(this.value, ((Acquired)paramObject).value);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$PasswordPromptLease$Acquired.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */