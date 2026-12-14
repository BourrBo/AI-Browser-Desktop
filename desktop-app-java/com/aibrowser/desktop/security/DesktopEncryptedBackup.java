package com.aibrowser.desktop.security;

import com.aibrowser.desktop.model.DesktopProfile;
import com.aibrowser.desktop.model.DesktopSettings;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000T\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\031\n\002\b\005\n\002\030\002\n\000\n\002\020\022\n\002\b\013\n\002\030\002\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\007\030\000 &2\0020\001:\001&B\007¢\006\004\b\002\020\003J\036\020\b\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\016\032\0020\017J\026\020\020\032\0020\0132\006\020\021\032\0020\r2\006\020\016\032\0020\017J \020\022\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\016\032\0020\017H\002J0\020\023\032\0020\t2\006\020\n\032\0020\0132\006\020\f\032\0020\r2\006\020\024\032\0020\0252\006\020\026\032\0020\0272\006\020\030\032\0020\027H\002J(\020\031\032\0020\t2\006\020\f\032\0020\r2\006\020\026\032\0020\0272\006\020\030\032\0020\0272\006\020\032\032\0020\027H\002J\030\020\033\032\0020\0132\006\020\021\032\0020\r2\006\020\016\032\0020\017H\002J\030\020\034\032\0020\0132\006\020\035\032\0020\0272\006\020\016\032\0020\017H\002J(\020\036\032\0020\0132\006\020\016\032\0020\0172\006\020\026\032\0020\0272\006\020\030\032\0020\0272\006\020\032\032\0020\027H\002J\020\020\037\032\0020\0132\006\020 \032\0020\027H\002J\030\020!\032\0020\0252\006\020\016\032\0020\0172\006\020\026\032\0020\027H\002J\024\020\"\032\0020\027*\0020#2\006\020$\032\0020%H\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000Ê\001\f\b(\022\b\b)\022\004\b\003\020\000¨\006'"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopEncryptedBackup;", "", "<init>", "()V", "json", "Lkotlinx/serialization/json/Json;", "random", "Ljava/security/SecureRandom;", "export", "", "profile", "Lcom/aibrowser/desktop/model/DesktopProfile;", "destination", "Ljava/nio/file/Path;", "passphrase", "", "restore", "source", "exportValidated", "encryptAndWrite", "key", "Ljavax/crypto/spec/SecretKeySpec;", "salt", "", "iv", "writeArchive", "ciphertext", "restoreValidated", "decodeArchive", "bytes", "decryptAndDecode", "decodePortableProfile", "plain", "deriveKey", "readBounded", "Ljava/io/DataInputStream;", "expectedMaximum", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopEncryptedBackup {
  private final Json json = JsonKt.Json$default$64563ca2(null, DesktopEncryptedBackup::json$lambda$0, 1);
  
  private final SecureRandom random = new SecureRandom();
  
  private static final byte[] MAGIC = "AIBDESKBACKUP".getBytes(Charsets.US_ASCII);
  
  public final void export(DesktopProfile paramDesktopProfile, Path paramPath, char[] paramArrayOfchar) {
    Intrinsics.checkNotNullParameter(paramDesktopProfile, "profile");
    Intrinsics.checkNotNullParameter(paramPath, "destination");
    Intrinsics.checkNotNullParameter(paramArrayOfchar, "passphrase");
    try {
      String str1;
      int i = paramArrayOfchar.length;
      if (!((12 <= i) ? ((i < 1025) ? 1 : 0) : 0)) {
        str1 = "Failed requirement.";
        throw new IllegalArgumentException(str1.toString());
      } 
      null = paramArrayOfchar;
      Path path = paramPath;
      String str2 = str1;
      DesktopEncryptedBackup desktopEncryptedBackup = this;
      byte[] arrayOfByte1 = new byte[32];
      byte[] arrayOfByte2 = new byte[12];
      try {
        desktopEncryptedBackup.random.nextBytes(arrayOfByte1);
        desktopEncryptedBackup.random.nextBytes(arrayOfByte2);
        SecretKeySpec secretKeySpec = deriveKey(null, arrayOfByte1);
        try {
          desktopEncryptedBackup.encryptAndWrite((DesktopProfile)str2, path, secretKeySpec, arrayOfByte1, arrayOfByte2);
        } finally {
          Intrinsics.checkNotNullExpressionValue(secretKeySpec.getEncoded(), "getEncoded(...)");
          ArraysKt.fill$default(secretKeySpec.getEncoded(), (byte)0, 0, 0, 6, null);
        } 
      } finally {
        ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
        ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
      } 
      return;
    } finally {
      ArraysKt.fill$default(paramArrayOfchar, false, 0, 0, 6, null);
    } 
  }
  
  public final DesktopProfile restore(Path paramPath, char[] paramArrayOfchar) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'source'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'passphrase'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: arraylength
    //   14: istore_3
    //   15: bipush #12
    //   17: iload_3
    //   18: if_icmpgt -> 36
    //   21: iload_3
    //   22: sipush #1025
    //   25: if_icmpge -> 32
    //   28: iconst_1
    //   29: goto -> 37
    //   32: iconst_0
    //   33: goto -> 37
    //   36: iconst_0
    //   37: ifne -> 57
    //   40: ldc 'Failed requirement.'
    //   42: astore #4
    //   44: new java/lang/IllegalArgumentException
    //   47: dup
    //   48: aload #4
    //   50: invokevirtual toString : ()Ljava/lang/String;
    //   53: invokespecial <init> : (Ljava/lang/String;)V
    //   56: athrow
    //   57: aload_1
    //   58: iconst_0
    //   59: anewarray java/nio/file/LinkOption
    //   62: invokestatic isRegularFile : (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
    //   65: ifeq -> 103
    //   68: aload_1
    //   69: invokestatic size : (Ljava/nio/file/Path;)J
    //   72: lstore_3
    //   73: lconst_1
    //   74: lload_3
    //   75: lcmp
    //   76: ifgt -> 95
    //   79: lload_3
    //   80: ldc2_w 33554433
    //   83: lcmp
    //   84: ifge -> 91
    //   87: iconst_1
    //   88: goto -> 96
    //   91: iconst_0
    //   92: goto -> 96
    //   95: iconst_0
    //   96: ifeq -> 103
    //   99: iconst_1
    //   100: goto -> 104
    //   103: iconst_0
    //   104: ifne -> 124
    //   107: ldc 'Failed requirement.'
    //   109: astore #4
    //   111: new java/lang/IllegalArgumentException
    //   114: dup
    //   115: aload #4
    //   117: invokevirtual toString : ()Ljava/lang/String;
    //   120: invokespecial <init> : (Ljava/lang/String;)V
    //   123: athrow
    //   124: aload_0
    //   125: aload_1
    //   126: aload_2
    //   127: invokespecial restoreValidated : (Ljava/nio/file/Path;[C)Lcom/aibrowser/desktop/model/DesktopProfile;
    //   130: astore_3
    //   131: aload_2
    //   132: iconst_0
    //   133: iconst_0
    //   134: iconst_0
    //   135: bipush #6
    //   137: aconst_null
    //   138: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   141: aload_3
    //   142: areturn
    //   143: astore #4
    //   145: aload_2
    //   146: iconst_0
    //   147: iconst_0
    //   148: iconst_0
    //   149: bipush #6
    //   151: aconst_null
    //   152: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   155: aload #4
    //   157: athrow
    // Exception table:
    //   from	to	target	type
    //   12	131	143	finally
  }
  
  private final void encryptAndWrite(DesktopProfile paramDesktopProfile, Path paramPath, SecretKeySpec paramSecretKeySpec, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    DesktopSettings desktopSettings = DesktopSettings.copy$default$50b124c7(paramDesktopProfile.getSettings(), null, false, false, null, null, null, false, null, false, false, false, false, false, null, null, null, 65531);
    null = CollectionsKt.emptyList();
    List list1 = CollectionsKt.emptyList();
    List list2 = CollectionsKt.emptyList();
    paramDesktopProfile = DesktopProfile.copy$default$41679c39(paramDesktopProfile, 0, null, null, null, null, null, null, null, list1, list2, desktopSettings, 127);
    Intrinsics.checkNotNullExpressionValue(this.json.encodeToString((SerializationStrategy)DesktopProfile.Companion.serializer(), paramDesktopProfile).getBytes(Charsets.UTF_8), "getBytes(...)");
    byte[] arrayOfByte = this.json.encodeToString((SerializationStrategy)DesktopProfile.Companion.serializer(), paramDesktopProfile).getBytes(Charsets.UTF_8);
    try {
      Cipher cipher;
      (cipher = Cipher.getInstance("AES/GCM/NoPadding")).init(1, paramSecretKeySpec, new GCMParameterSpec(128, paramArrayOfbyte2));
      cipher.updateAAD(MAGIC);
      byte[] arrayOfByte1 = cipher.doFinal(arrayOfByte);
      try {
        Intrinsics.checkNotNull(arrayOfByte1);
      } finally {
        Intrinsics.checkNotNull(arrayOfByte1);
        ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      } 
      return;
    } finally {
      ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
    } 
  }
  
  private static void writeArchive(Path paramPath, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
    if (!((paramArrayOfbyte3.length <= 33554432) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Files.createDirectories(paramPath.toAbsolutePath().getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    DataOutputStream dataOutputStream = new DataOutputStream(Files.newOutputStream(paramPath, new java.nio.file.OpenOption[0]));
    byte[] arrayOfByte = null;
    try {
      DataOutputStream dataOutputStream1;
      (dataOutputStream1 = dataOutputStream).write(MAGIC);
      dataOutputStream1.writeInt(1);
      dataOutputStream1.writeInt(310000);
      dataOutputStream1.writeInt(paramArrayOfbyte1.length);
      dataOutputStream1.write(paramArrayOfbyte1);
      dataOutputStream1.writeInt(paramArrayOfbyte2.length);
      dataOutputStream1.write(paramArrayOfbyte2);
      dataOutputStream1.writeInt(paramArrayOfbyte3.length);
      dataOutputStream1.write(paramArrayOfbyte3);
      return;
    } catch (Throwable throwable) {
      arrayOfByte = paramArrayOfbyte1 = null;
      throw paramArrayOfbyte1;
    } finally {
      CloseableKt.closeFinally(dataOutputStream, (Throwable)arrayOfByte);
    } 
  }
  
  private final DesktopProfile restoreValidated(Path paramPath, char[] paramArrayOfchar) {
    byte[] arrayOfByte = Files.readAllBytes(paramPath);
    try {
      Intrinsics.checkNotNull(arrayOfByte);
    } finally {
      Intrinsics.checkNotNull(arrayOfByte);
      ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
    } 
    return (DesktopProfile)paramArrayOfchar;
  }
  
  private final DesktopProfile decodeArchive(byte[] paramArrayOfbyte, char[] paramArrayOfchar) {
    if (!Arrays.equals((null = new DataInputStream(new ByteArrayInputStream(paramArrayOfbyte))).readNBytes(MAGIC.length), MAGIC)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!((null.readInt() == 1) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!((null.readInt() == 310000) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    byte[] arrayOfByte1 = readBounded(null, 32);
    byte[] arrayOfByte2 = readBounded(null, 12);
    byte[] arrayOfByte3 = readBounded(null, 33554432);
    try {
      if (!((null.read() == -1) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      DesktopProfile desktopProfile = decryptAndDecode(paramArrayOfchar, arrayOfByte1, arrayOfByte2, arrayOfByte3);
    } finally {
      ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
      ArraysKt.fill$default(arrayOfByte3, (byte)0, 0, 0, 6, null);
    } 
    return (DesktopProfile)paramArrayOfbyte;
  }
  
  private final DesktopProfile decryptAndDecode(char[] paramArrayOfchar, byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2, byte[] paramArrayOfbyte3) {
    SecretKeySpec secretKeySpec = deriveKey(paramArrayOfchar, paramArrayOfbyte1);
    try {
      Cipher cipher;
      (cipher = Cipher.getInstance("AES/GCM/NoPadding")).init(2, secretKeySpec, new GCMParameterSpec(128, paramArrayOfbyte2));
      cipher.updateAAD(MAGIC);
      byte[] arrayOfByte = cipher.doFinal(paramArrayOfbyte3);
      try {
        Intrinsics.checkNotNull(arrayOfByte);
        paramArrayOfbyte3 = arrayOfByte;
        DesktopEncryptedBackup desktopEncryptedBackup;
        Json json = (desktopEncryptedBackup = this).json;
        String str = new String(paramArrayOfbyte3, Charsets.UTF_8);
        json.getSerializersModule();
        DesktopProfile desktopProfile;
        if (!(((desktopProfile = (DesktopProfile)json.decodeFromString((DeserializationStrategy)DesktopProfile.Companion.serializer(), str)).getSchemaVersion() == 1) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
      } finally {
        Intrinsics.checkNotNull(arrayOfByte);
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
      } 
      return (DesktopProfile)paramArrayOfbyte2;
    } finally {
      Intrinsics.checkNotNullExpressionValue(secretKeySpec.getEncoded(), "getEncoded(...)");
      ArraysKt.fill$default(secretKeySpec.getEncoded(), (byte)0, 0, 0, 6, null);
    } 
  }
  
  private static SecretKeySpec deriveKey(char[] paramArrayOfchar, byte[] paramArrayOfbyte) {
    Object object;
    PBEKeySpec pBEKeySpec = new PBEKeySpec(paramArrayOfchar, paramArrayOfbyte, 310000, 256);
    try {
      paramArrayOfbyte = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
      try {
        SecretKeySpec secretKeySpec = new SecretKeySpec(paramArrayOfbyte, "AES");
      } finally {
        Intrinsics.checkNotNull(paramArrayOfbyte);
        ArraysKt.fill$default(paramArrayOfbyte, (byte)0, 0, 0, 6, null);
      } 
      object = SYNTHETIC_LOCAL_VARIABLE_2;
    } finally {
      pBEKeySpec.clearPassword();
    } 
    return (SecretKeySpec)object;
  }
  
  private static byte[] readBounded(DataInputStream paramDataInputStream, int paramInt) {
    String str2;
    String str1;
    int i = paramDataInputStream.readInt();
    if (!((i > 0) ? ((i <= paramInt) ? 1 : 0) : 0)) {
      str2 = "Failed requirement.";
      throw new IllegalArgumentException(str2.toString());
    } 
    byte[] arrayOfByte1;
    byte[] arrayOfByte2;
    if (!(((arrayOfByte2 = arrayOfByte1 = str2.readNBytes(i)).length == i) ? 1 : 0)) {
      str1 = "Failed requirement.";
      throw new IllegalArgumentException(str1.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(str1, "also(...)");
    return (byte[])str1;
  }
  
  private static final Unit json$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setEncodeDefaults(true);
    paramJsonBuilder.setIgnoreUnknownKeys(false);
    return Unit.INSTANCE;
  }
  
  static {
    Intrinsics.checkNotNullExpressionValue("AIBDESKBACKUP".getBytes(Charsets.US_ASCII), "getBytes(...)");
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\022\n\002\b\003\n\002\020\b\n\002\b\t\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R\016\020\b\032\0020\tXT¢\006\002\n\000R\016\020\n\032\0020\tXT¢\006\002\n\000R\016\020\013\032\0020\tXT¢\006\002\n\000R\016\020\f\032\0020\tXT¢\006\002\n\000R\016\020\r\032\0020\tXT¢\006\002\n\000R\016\020\016\032\0020\tXT¢\006\002\n\000R\016\020\017\032\0020\tXT¢\006\002\n\000R\016\020\020\032\0020\tXT¢\006\002\n\000R\016\020\021\032\0020\tXT¢\006\002\n\000¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopEncryptedBackup$Companion;", "", "<init>", "()V", "MAGIC", "", "getMAGIC", "()[B", "VERSION", "", "PBKDF2_ITERATIONS", "SALT_BYTES", "IV_BYTES", "GCM_TAG_BITS", "AES_KEY_BITS", "MIN_PASSPHRASE_LENGTH", "MAX_PASSPHRASE_LENGTH", "MAX_ARCHIVE_BYTES", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopEncryptedBackup.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */