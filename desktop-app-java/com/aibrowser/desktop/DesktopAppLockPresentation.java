package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\005\n\002\020\016\n\002\b\024\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\003\022\006\020\006\032\0020\003\022\006\020\007\032\0020\003\022\006\020\b\032\0020\t¢\006\004\b\n\020\013J\t\020\024\032\0020\003HÆ\003J\t\020\025\032\0020\003HÆ\003J\t\020\026\032\0020\003HÆ\003J\t\020\027\032\0020\003HÆ\003J\t\020\030\032\0020\003HÆ\003J\t\020\031\032\0020\tHÆ\003JE\020\032\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\0032\b\b\002\020\006\032\0020\0032\b\b\002\020\007\032\0020\0032\b\b\002\020\b\032\0020\tHÆ\001J\024\020\033\032\0020\0032\b\020\034\032\004\030\0010\001HÖ\004J\n\020\035\032\0020\036HÖ\004J\n\020\037\032\0020\tHÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\f\020\rR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\016\020\rR\021\020\005\032\0020\003¢\006\b\n\000\032\004\b\017\020\rR\021\020\006\032\0020\003¢\006\b\n\000\032\004\b\020\020\rR\021\020\007\032\0020\003¢\006\b\n\000\032\004\b\021\020\rR\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\022\020\023Ê\001\f\b!\022\b\b\"\022\004\b\003\020\002¨\006 "}, d2 = {"Lcom/aibrowser/desktop/DesktopAppLockPresentation;", "", "password", "", "hello", "legacySetup", "canSubmit", "reset", "status", "", "<init>", "(ZZZZZLjava/lang/String;)V", "getPassword", "()Z", "getHello", "getLegacySetup", "getCanSubmit", "getReset", "getStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockPresentation {
  private final boolean password;
  
  private final boolean hello;
  
  private final boolean legacySetup;
  
  private final boolean canSubmit;
  
  private final boolean reset;
  
  private final String status;
  
  public DesktopAppLockPresentation(boolean paramBoolean1, boolean paramBoolean2, boolean paramBoolean3, boolean paramBoolean4, boolean paramBoolean5, String paramString) {
    this.password = paramBoolean1;
    this.hello = paramBoolean2;
    this.legacySetup = paramBoolean3;
    this.canSubmit = paramBoolean4;
    this.reset = paramBoolean5;
    this.status = paramString;
  }
  
  public final boolean getPassword() {
    return this.password;
  }
  
  public final boolean getHello() {
    return this.hello;
  }
  
  public final boolean getLegacySetup() {
    return this.legacySetup;
  }
  
  public final boolean getCanSubmit() {
    return this.canSubmit;
  }
  
  public final boolean getReset() {
    return this.reset;
  }
  
  public final String getStatus() {
    return this.status;
  }
  
  public final String toString() {
    return "DesktopAppLockPresentation(password=" + this.password + ", hello=" + this.hello + ", legacySetup=" + this.legacySetup + ", canSubmit=" + this.canSubmit + ", reset=" + this.reset + ", status=" + this.status + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = (i = (i = (i = (i = Boolean.hashCode(this.password)) * 31 + Boolean.hashCode(this.hello)) * 31 + Boolean.hashCode(this.legacySetup)) * 31 + Boolean.hashCode(this.canSubmit)) * 31 + Boolean.hashCode(this.reset)) * 31 + this.status.hashCode();
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopAppLockPresentation))
      return false; 
    paramObject = paramObject;
    return (this.password != ((DesktopAppLockPresentation)paramObject).password) ? false : ((this.hello != ((DesktopAppLockPresentation)paramObject).hello) ? false : ((this.legacySetup != ((DesktopAppLockPresentation)paramObject).legacySetup) ? false : ((this.canSubmit != ((DesktopAppLockPresentation)paramObject).canSubmit) ? false : ((this.reset != ((DesktopAppLockPresentation)paramObject).reset) ? false : (!!Intrinsics.areEqual(this.status, ((DesktopAppLockPresentation)paramObject).status))))));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockPresentation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */