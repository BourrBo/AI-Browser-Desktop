package com.aibrowser.desktop.security;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\022\n\000\n\002\020\031\n\002\b\002\n\002\020\b\n\000\bÂ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J \020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\0052\006\020\t\032\0020\nH\026¨\006\013"}, d2 = {"Lcom/aibrowser/desktop/security/DefaultDesktopAppLockKeyDeriver;", "Lcom/aibrowser/desktop/security/DesktopAppLockKeyDeriver;", "<init>", "()V", "derive", "", "password", "", "salt", "iterations", "", "AI Browser:desktop-app"})
final class DefaultDesktopAppLockKeyDeriver implements DesktopAppLockKeyDeriver {
  public static final DefaultDesktopAppLockKeyDeriver INSTANCE = new DefaultDesktopAppLockKeyDeriver();
  
  public final byte[] derive(char[] paramArrayOfchar, byte[] paramArrayOfbyte, int paramInt) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar, "password");
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "salt");
    PBEKeySpec pBEKeySpec = new PBEKeySpec(paramArrayOfchar, paramArrayOfbyte, paramInt, 256);
    try {
      Intrinsics.checkNotNull(paramArrayOfbyte = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded());
    } finally {
      pBEKeySpec.clearPassword();
    } 
    return paramArrayOfbyte;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DefaultDesktopAppLockKeyDeriver.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */