package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\034\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\022\n\002\b\002\032?\020\000\032\002H\001\"\004\b\000\020\0012\006\020\002\032\0020\0032\b\b\002\020\004\032\0020\0052\030\020\006\032\024\022\004\022\0020\b\022\004\022\0020\b\022\004\022\002H\0010\007H\000¢\006\002\020\t¨\006\n"}, d2 = {"withDesktopAppLockCredential", "T", "credential", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "codec", "Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;", "operation", "Lkotlin/Function2;", "", "(Lcom/aibrowser/desktop/security/DesktopAppLockCredential;Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public final class DesktopAppLockPasswordVerifierKt {
  public static final <T> T withDesktopAppLockCredential(DesktopAppLockCredential paramDesktopAppLockCredential, DesktopAppLockBinaryCodec paramDesktopAppLockBinaryCodec, Function2<? super byte[], ? super byte[], ? extends T> paramFunction2) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockCredential, "credential");
    Intrinsics.checkNotNullParameter(paramDesktopAppLockBinaryCodec, "codec");
    Intrinsics.checkNotNullParameter(paramFunction2, "operation");
    byte[] arrayOfByte1 = null;
    byte[] arrayOfByte2 = null;
    try {
      String str;
      if (!((paramDesktopAppLockCredential.getSchemaVersion() == 1 && paramDesktopAppLockCredential.getIntegrityVersion() == 1) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!Intrinsics.areEqual(str.getAlgorithm(), "PBKDF2WithHmacSHA256")) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((str.getIterations() == 600000) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((str.getCreatedAtEpochMillis() >= 0L) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((str.getSaltBase64().length() == 44 && str.getVerifierBase64().length() == 44) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      arrayOfByte1 = paramDesktopAppLockBinaryCodec.decode(str.getSaltBase64());
      arrayOfByte2 = paramDesktopAppLockBinaryCodec.decode(str.getVerifierBase64());
      if (!((arrayOfByte1.length == 32 && arrayOfByte2.length == 32) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      return (T)paramFunction2.invoke(arrayOfByte1, arrayOfByte2);
    } finally {
      if (arrayOfByte1 != null) {
        ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      } else {
      
      } 
      if (arrayOfByte2 != null) {
        ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
      } else {
      
      } 
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPasswordVerifierKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */