package com.aibrowser.desktop.security;

import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\022\n\000\n\002\020\016\n\000\bÂ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\020\020\004\032\0020\0052\006\020\006\032\0020\007H\026¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/security/DefaultDesktopAppLockBinaryCodec;", "Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;", "<init>", "()V", "decode", "", "value", "", "AI Browser:desktop-app"})
final class DefaultDesktopAppLockBinaryCodec implements DesktopAppLockBinaryCodec {
  public static final DefaultDesktopAppLockBinaryCodec INSTANCE = new DefaultDesktopAppLockBinaryCodec();
  
  public final byte[] decode(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "value");
    byte[] arrayOfByte = Base64.getDecoder().decode(paramString);
    DefaultDesktopAppLockBinaryCodec defaultDesktopAppLockBinaryCodec = this;
    try {
      if (!Intrinsics.areEqual(Base64.getEncoder().encodeToString(arrayOfByte), paramString)) {
        paramString = "Failed requirement.";
        throw new IllegalArgumentException(paramString.toString());
      } 
      object = Result.constructor-impl(arrayOfByte);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    if (Result.exceptionOrNull-impl(object = object) instanceof Exception) {
      Intrinsics.checkNotNull(arrayOfByte);
      ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
    } 
    ResultKt.throwOnFailure(object = object);
    Intrinsics.checkNotNullExpressionValue(object, "getOrThrow(...)");
    return (byte[])object;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DefaultDesktopAppLockBinaryCodec.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */