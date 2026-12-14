package com.aibrowser.desktop.security;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\b\007\030\0002\0060\001j\002`\002B\017\022\006\020\003\032\0020\004¢\006\004\b\005\020\006R\021\020\003\032\0020\004¢\006\b\n\000\032\004\b\007\020\bÊ\001\f\b\n\022\b\b\013\022\004\b\003\020\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStorageException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "failure", "Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;)V", "getFailure", "()Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockStorageException extends IllegalStateException {
  private final DesktopAppLockStorageFailure failure;
  
  public DesktopAppLockStorageException(DesktopAppLockStorageFailure paramDesktopAppLockStorageFailure) {
    super(paramDesktopAppLockStorageFailure.name());
    this.failure = paramDesktopAppLockStorageFailure;
  }
  
  public final DesktopAppLockStorageFailure getFailure() {
    return this.failure;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockStorageException.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */