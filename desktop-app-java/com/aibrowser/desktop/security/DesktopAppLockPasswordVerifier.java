package com.aibrowser.desktop.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000J\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\000\n\002\020\031\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\002\n\002\030\002\n\000\b\007\030\000 \0302\0020\001:\001\030B/\b\000\022\006\020\002\032\0020\003\022\f\020\004\032\b\022\004\022\0020\0060\005\022\006\020\007\032\0020\b\022\006\020\t\032\0020\n¢\006\004\b\013\020\fB#\b\026\022\b\b\002\020\002\032\0020\003\022\016\b\002\020\004\032\b\022\004\022\0020\0060\005¢\006\004\b\013\020\rJ\026\020\016\032\0020\0172\006\020\020\032\0020\0212\006\020\022\032\0020\023J\032\020\024\032\0020\0232\006\020\020\032\0020\0212\n\b\002\020\025\032\004\030\0010\021J\026\020\026\032\0020\0272\006\020\020\032\0020\0212\006\020\022\032\0020\023R\016\020\002\032\0020\003X\004¢\006\002\n\000R\024\020\004\032\b\022\004\022\0020\0060\005X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\016\020\t\032\0020\nX\004¢\006\002\n\000Ê\001\f\b\032\022\b\b\033\022\004\b\003\020\000¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier;", "", "random", "Ljava/security/SecureRandom;", "clock", "Lkotlin/Function0;", "", "codec", "Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;", "deriver", "Lcom/aibrowser/desktop/security/DesktopAppLockKeyDeriver;", "<init>", "(Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;Lcom/aibrowser/desktop/security/DesktopAppLockKeyDeriver;)V", "(Ljava/security/SecureRandom;Lkotlin/jvm/functions/Function0;)V", "verifyResult", "Lcom/aibrowser/desktop/security/DesktopPasswordVerification;", "password", "", "credential", "Lcom/aibrowser/desktop/security/DesktopAppLockCredential;", "create", "confirmation", "verify", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockPasswordVerifier {
  private final SecureRandom random;
  
  private final Function0<Long> clock;
  
  private final DesktopAppLockBinaryCodec codec;
  
  private final DesktopAppLockKeyDeriver deriver;
  
  private DesktopAppLockPasswordVerifier(SecureRandom paramSecureRandom, Function0<Long> paramFunction0, DesktopAppLockBinaryCodec paramDesktopAppLockBinaryCodec, DesktopAppLockKeyDeriver paramDesktopAppLockKeyDeriver) {
    this.random = paramSecureRandom;
    this.clock = paramFunction0;
    this.codec = paramDesktopAppLockBinaryCodec;
    this.deriver = paramDesktopAppLockKeyDeriver;
  }
  
  public final DesktopPasswordVerification verifyResult(char[] paramArrayOfchar, DesktopAppLockCredential paramDesktopAppLockCredential) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'password'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'credential'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: new kotlin/jvm/internal/Ref$BooleanRef
    //   15: dup
    //   16: invokespecial <init> : ()V
    //   19: astore_3
    //   20: aload_0
    //   21: astore #4
    //   23: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   26: pop
    //   27: aload #4
    //   29: checkcast com/aibrowser/desktop/security/DesktopAppLockPasswordVerifier
    //   32: astore #4
    //   34: getstatic com/aibrowser/desktop/security/DesktopAppLockPasswordPolicy.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockPasswordPolicy;
    //   37: aload_1
    //   38: invokevirtual isValid : ([C)Z
    //   41: ifne -> 50
    //   44: getstatic com/aibrowser/desktop/security/DesktopPasswordVerification.MISMATCH : Lcom/aibrowser/desktop/security/DesktopPasswordVerification;
    //   47: goto -> 72
    //   50: aload_2
    //   51: aload #4
    //   53: getfield codec : Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;
    //   56: aload_3
    //   57: aload #4
    //   59: aload_1
    //   60: aload_2
    //   61: <illegal opcode> invoke : (Lkotlin/jvm/internal/Ref$BooleanRef;Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier;[CLcom/aibrowser/desktop/security/DesktopAppLockCredential;)Lkotlin/jvm/functions/Function2;
    //   66: invokestatic withDesktopAppLockCredential : (Lcom/aibrowser/desktop/security/DesktopAppLockCredential;Lcom/aibrowser/desktop/security/DesktopAppLockBinaryCodec;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    //   69: checkcast com/aibrowser/desktop/security/DesktopPasswordVerification
    //   72: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   75: astore #4
    //   77: goto -> 94
    //   80: astore_2
    //   81: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   84: pop
    //   85: aload_2
    //   86: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   89: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   92: astore #4
    //   94: aload #4
    //   96: dup
    //   97: astore_2
    //   98: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   101: dup
    //   102: astore #4
    //   104: instanceof java/util/concurrent/CancellationException
    //   107: ifeq -> 113
    //   110: aload #4
    //   112: athrow
    //   113: aload #4
    //   115: instanceof java/lang/Exception
    //   118: ifeq -> 152
    //   121: aload_3
    //   122: getfield element : Z
    //   125: ifeq -> 134
    //   128: getstatic com/aibrowser/desktop/security/DesktopPasswordVerification.UNAVAILABLE : Lcom/aibrowser/desktop/security/DesktopPasswordVerification;
    //   131: goto -> 137
    //   134: getstatic com/aibrowser/desktop/security/DesktopPasswordVerification.INVALID_CREDENTIAL : Lcom/aibrowser/desktop/security/DesktopPasswordVerification;
    //   137: astore #4
    //   139: aload_1
    //   140: iconst_0
    //   141: iconst_0
    //   142: iconst_0
    //   143: bipush #6
    //   145: aconst_null
    //   146: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   149: aload #4
    //   151: areturn
    //   152: aload_2
    //   153: dup
    //   154: astore #4
    //   156: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   159: aload #4
    //   161: checkcast com/aibrowser/desktop/security/DesktopPasswordVerification
    //   164: astore #4
    //   166: aload_1
    //   167: iconst_0
    //   168: iconst_0
    //   169: iconst_0
    //   170: bipush #6
    //   172: aconst_null
    //   173: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   176: aload #4
    //   178: areturn
    //   179: astore #4
    //   181: aload_1
    //   182: iconst_0
    //   183: iconst_0
    //   184: iconst_0
    //   185: bipush #6
    //   187: aconst_null
    //   188: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   191: aload #4
    //   193: athrow
    // Exception table:
    //   from	to	target	type
    //   20	139	179	finally
    //   23	77	80	java/lang/Throwable
    //   152	166	179	finally
  }
  
  private DesktopAppLockPasswordVerifier(SecureRandom paramSecureRandom, Function0<Long> paramFunction0) {
    this(paramSecureRandom, paramFunction0, DefaultDesktopAppLockBinaryCodec.INSTANCE, DefaultDesktopAppLockKeyDeriver.INSTANCE);
  }
  
  public final DesktopAppLockCredential create(char[] paramArrayOfchar1, char[] paramArrayOfchar2) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar1, "password");
    byte[] arrayOfByte1 = null;
    byte[] arrayOfByte2 = null;
    try {
      if (!DesktopAppLockPasswordPolicy.INSTANCE.isValid(paramArrayOfchar1)) {
        String str = "Password does not meet policy";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((paramArrayOfchar2 == null || Arrays.equals(paramArrayOfchar1, paramArrayOfchar2)) ? 1 : 0)) {
        String str = "Password confirmation does not match";
        throw new IllegalArgumentException(str.toString());
      } 
      DesktopAppLockPasswordVerifier desktopAppLockPasswordVerifier = this;
      try {
        String str;
        DesktopAppLockPasswordVerifier desktopAppLockPasswordVerifier1 = desktopAppLockPasswordVerifier;
        arrayOfByte1 = new byte[32];
        desktopAppLockPasswordVerifier1.random.nextBytes(arrayOfByte1);
        if (!(((arrayOfByte2 = desktopAppLockPasswordVerifier1.deriver.derive(paramArrayOfchar1, arrayOfByte1, 600000)).length == 32) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        long l;
        if (!(((l = ((Number)((DesktopAppLockPasswordVerifier)str).clock.invoke()).longValue()) >= 0L) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        Intrinsics.checkNotNullExpressionValue(Base64.getEncoder().encodeToString(arrayOfByte1), "encodeToString(...)");
        Intrinsics.checkNotNullExpressionValue(Base64.getEncoder().encodeToString(arrayOfByte2), "encodeToString(...)");
        object = Result.constructor-impl(new DesktopAppLockCredential(1, "PBKDF2WithHmacSHA256", 600000, Base64.getEncoder().encodeToString(arrayOfByte1), Base64.getEncoder().encodeToString(arrayOfByte2), l, 1));
      } catch (Throwable throwable1) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable1));
      } 
      Object object;
      Throwable throwable;
      if (throwable = Result.exceptionOrNull-impl(object = object) instanceof java.util.concurrent.CancellationException)
        throw throwable; 
      if (throwable instanceof Exception)
        throw new DesktopAppLockCredentialException(); 
      ResultKt.throwOnFailure(object = object);
      object = object;
      return (DesktopAppLockCredential)object;
    } finally {
      ArraysKt.fill$default(paramArrayOfchar1, false, 0, 0, 6, null);
      if (paramArrayOfchar2 != null) {
        ArraysKt.fill$default(paramArrayOfchar2, false, 0, 0, 6, null);
      } else {
      
      } 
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
  
  private static final DesktopPasswordVerification verifyResult$lambda$0$0(Ref.BooleanRef paramBooleanRef, DesktopAppLockPasswordVerifier paramDesktopAppLockPasswordVerifier, char[] paramArrayOfchar, DesktopAppLockCredential paramDesktopAppLockCredential, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte1, "salt");
    Intrinsics.checkNotNullParameter(paramArrayOfbyte2, "expected");
    paramBooleanRef.element = true;
    byte[] arrayOfByte = paramDesktopAppLockPasswordVerifier.deriver.derive(paramArrayOfchar, paramArrayOfbyte1, paramDesktopAppLockCredential.getIterations());
    try {
      DesktopPasswordVerification desktopPasswordVerification = (arrayOfByte.length != 32) ? DesktopPasswordVerification.UNAVAILABLE : (MessageDigest.isEqual(arrayOfByte, paramArrayOfbyte2) ? DesktopPasswordVerification.MATCH : DesktopPasswordVerification.MISMATCH);
    } finally {
      ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
    } 
    return (DesktopPasswordVerification)paramDesktopAppLockPasswordVerifier;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\020\b\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\007XT¢\006\002\n\000¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPasswordVerifier$Companion;", "", "<init>", "()V", "ALGORITHM", "", "ITERATIONS", "", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPasswordVerifier.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */