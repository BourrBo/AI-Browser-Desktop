package com.aibrowser.desktop.security;

import com.sun.jna.platform.win32.Crypt32Util;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\022\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\0020\0052\006\020\006\032\0020\005H\026J\020\020\007\032\0020\0052\006\020\b\032\0020\005H\026J\026\020\t\032\0020\0052\f\020\n\032\b\022\004\022\0020\0050\013H\002Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/security/CurrentUserDesktopDataProtector;", "Lcom/aibrowser/desktop/security/DesktopDataProtector;", "<init>", "()V", "protect", "", "plaintext", "unprotect", "protected", "sanitized", "operation", "Lkotlin/Function0;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class CurrentUserDesktopDataProtector implements DesktopDataProtector {
  public static final CurrentUserDesktopDataProtector INSTANCE = new CurrentUserDesktopDataProtector();
  
  public final byte[] protect(byte[] paramArrayOfbyte) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "plaintext");
    return sanitized(paramArrayOfbyte::protect$lambda$0);
  }
  
  public final byte[] unprotect(byte[] paramArrayOfbyte) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "protected");
    return sanitized(paramArrayOfbyte::unprotect$lambda$0);
  }
  
  private final byte[] sanitized(Function0<byte[]> paramFunction0) {
    Object object1;
    CurrentUserDesktopDataProtector currentUserDesktopDataProtector = this;
    try {
      Intrinsics.checkNotNullExpressionValue(System.getProperty("os.name"), "getProperty(...)");
      if (!StringsKt.startsWith(System.getProperty("os.name"), "Windows", true))
        throw new IllegalStateException("Check failed."); 
      object1 = Result.constructor-impl(paramFunction0.invoke());
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    if (Result.exceptionOrNull-impl(object2 = object1) == null) {
      Result.exceptionOrNull-impl(object2 = object1);
    } else {
      DesktopAppLockStoreKt.access$nonCancellationExceptionOrThrow((Throwable)(object1 = object2));
      throw new DesktopAppLockCredentialException();
    } 
    return (byte[])Result.exceptionOrNull-impl(object2 = object1);
  }
  
  private static final byte[] protect$lambda$0(byte[] paramArrayOfbyte) {
    Intrinsics.checkNotNullExpressionValue(Crypt32Util.cryptProtectData(paramArrayOfbyte, 1), "cryptProtectData(...)");
    return Crypt32Util.cryptProtectData(paramArrayOfbyte, 1);
  }
  
  private static final byte[] unprotect$lambda$0(byte[] paramArrayOfbyte) {
    Intrinsics.checkNotNullExpressionValue(Crypt32Util.cryptUnprotectData(paramArrayOfbyte, 1), "cryptUnprotectData(...)");
    return Crypt32Util.cryptUnprotectData(paramArrayOfbyte, 1);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\CurrentUserDesktopDataProtector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */