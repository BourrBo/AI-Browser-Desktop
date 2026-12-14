package com.aibrowser.desktop.security;

import com.sun.jna.platform.win32.Kernel32;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JvmStreamsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\002\n\002\020\b\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\003\n\002\020\022\n\002\b\007\n\002\030\002\n\002\b\002\n\002\020\013\n\002\b\002\n\002\030\002\n\002\b\n\n\002\030\002\n\000\b\007\030\000 F2\0020\001:\003DEFB!\b\000\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tB\035\b\026\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005¢\006\004\b\b\020\nJ\006\020\020\032\0020\021J\016\020\022\032\0020\0232\006\020\024\032\0020\025J\020\020\026\032\0020\0212\b\b\002\020\027\032\0020\025J\032\020\030\032\0020\0252\022\020\031\032\016\022\004\022\0020\025\022\004\022\0020\0250\032J\026\020\033\032\0020\0232\006\020\034\032\0020\0352\006\020\036\032\0020\037J\016\020 \032\0020\0212\006\020!\032\0020\"J\020\020#\032\0020\0212\006\020!\032\0020\"H\002J\020\020$\032\0020\0212\006\020!\032\0020\"H\002J\020\020%\032\0020&2\006\020!\032\0020\"H\002J\020\020'\032\0020\0232\006\020!\032\0020\"H\002J!\020(\032\002H)\"\004\b\000\020)2\f\020*\032\b\022\004\022\002H)0+H\002¢\006\002\020,J\b\020-\032\0020\021H\002J\b\020.\032\0020/H\002J\020\0200\032\0020\0232\006\020\024\032\0020\025H\002J\020\0201\032\0020/2\006\020\024\032\0020\025H\002J\020\0202\032\0020/2\006\0203\032\0020/H\002J\030\0204\032\0020\0232\006\0205\032\0020/2\006\0206\032\00207H\002J\020\0208\032\0020\0232\006\020\024\032\0020\025H\002J\020\0209\032\0020:2\006\020;\032\0020:H\002J\022\020<\032\004\030\0010=2\006\020>\032\0020\003H\002J\020\020?\032\0020\0232\006\020>\032\0020\003H\002J\032\020@\032\0020\0232\006\020A\032\0020\0032\b\020B\032\004\030\0010\001H\002J\032\020C\032\0020\0232\006\020A\032\0020\0032\b\020B\032\004\030\0010\001H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000R\026\020\013\032\n \f*\004\030\0010\0030\003X\004¢\006\002\n\000R\026\020\r\032\n \f*\004\030\0010\0030\003X\004¢\006\002\n\000R\016\020\016\032\0020\017X\004¢\006\002\n\000Ê\001\f\bH\022\b\bI\022\004\b\003\020\000¨\006G"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStore;", "", "applicationRoot", "Ljava/nio/file/Path;", "protector", "Lcom/aibrowser/desktop/security/DesktopDataProtector;", "io", "Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;", "<init>", "(Ljava/nio/file/Path;Lcom/aibrowser/desktop/security/DesktopDataProtector;Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;)V", "(Ljava/nio/file/Path;Lcom/aibrowser/desktop/security/DesktopDataProtector;)V", "root", "kotlin.jvm.PlatformType", "file", "json", "Lkotlinx/serialization/json/Json;", "load", "Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;", "replace", "", "value", "Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;", "initializeIfMissing", "canonicalDisabled", "update", "transform", "Lkotlin/Function1;", "updateCooldown", "failedPasswordAttempts", "", "cooldownUntilEpochMillis", "", "migrateLegacy", "profile", "Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;", "migrate", "migrateMissing", "legacyRequirement", "Lcom/aibrowser/desktop/security/DesktopLegacyRequirement;", "clearLegacyVerification", "transaction", "T", "operation", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "read", "readProtectedEnvelope", "", "write", "encode", "protectAndWipe", "plaintext", "publishProtectedEnvelope", "bytes", "publication", "Lcom/aibrowser/desktop/security/DesktopAppLockStore$DesktopAppLockPublicationWork;", "validateAggregate", "validateBoundary", "", "create", "attributes", "Ljava/nio/file/attribute/BasicFileAttributes;", "path", "rejectReparse", "validateTemporary", "temporary", "key", "cleanupTemporary", "WipingOutputStream", "DesktopAppLockPublicationWork", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockStore {
  private final Path applicationRoot;
  
  private final DesktopDataProtector protector;
  
  private final DesktopAppLockFileIo io;
  
  private final Path root;
  
  private final Path file;
  
  private final Json json;
  
  private DesktopAppLockStore(Path paramPath, DesktopDataProtector paramDesktopDataProtector, DesktopAppLockFileIo paramDesktopAppLockFileIo) {
    this.applicationRoot = paramPath;
    this.protector = paramDesktopDataProtector;
    this.io = paramDesktopAppLockFileIo;
    this.root = this.applicationRoot.toAbsolutePath().normalize();
    this.file = this.root.resolve("secrets").resolve("app-lock.dpapi");
    this.json = JsonKt.Json$default$64563ca2(null, DesktopAppLockStore::json$lambda$0, 1);
  }
  
  private DesktopAppLockStore(Path paramPath, DesktopDataProtector paramDesktopDataProtector) {
    this(paramPath, paramDesktopDataProtector, DefaultDesktopAppLockFileIo.INSTANCE);
  }
  
  public final DesktopAppLockLoadState load() {
    DesktopAppLockLoadState desktopAppLockLoadState;
    try {
      desktopAppLockLoadState = transaction(this::load$lambda$0);
    } catch (DesktopAppLockStorageException desktopAppLockStorageException) {
      desktopAppLockLoadState = new DesktopAppLockLoadState.Corrupt(desktopAppLockStorageException.getFailure());
    } 
    return desktopAppLockLoadState;
  }
  
  public final DesktopAppLockAggregate update(Function1<? super DesktopAppLockAggregate, DesktopAppLockAggregate> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'transform'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: dup
    //   8: aload_1
    //   9: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockStore;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function0;
    //   14: invokespecial transaction : (Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   17: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   20: areturn
  }
  
  public final DesktopAppLockLoadState migrateLegacy(DesktopAppLockLegacyProfile paramDesktopAppLockLegacyProfile) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'profile'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: dup
    //   8: aload_1
    //   9: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockStore;Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;)Lkotlin/jvm/functions/Function0;
    //   14: invokespecial transaction : (Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   17: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
    //   20: astore_1
    //   21: goto -> 52
    //   24: dup
    //   25: astore_1
    //   26: invokevirtual getFailure : ()Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   29: getstatic com/aibrowser/desktop/security/DesktopAppLockStorageFailure.CORRUPT_DATA : Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   32: if_acmpeq -> 37
    //   35: aload_1
    //   36: athrow
    //   37: new com/aibrowser/desktop/security/DesktopAppLockLoadState$Corrupt
    //   40: dup
    //   41: aload_1
    //   42: invokevirtual getFailure : ()Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   45: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;)V
    //   48: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState
    //   51: astore_1
    //   52: aload_1
    //   53: areturn
    // Exception table:
    //   from	to	target	type
    //   6	21	24	com/aibrowser/desktop/security/DesktopAppLockStorageException
  }
  
  private final DesktopAppLockLoadState migrate(DesktopAppLockLegacyProfile paramDesktopAppLockLegacyProfile) {
    if (Intrinsics.areEqual(desktopAppLockLoadState2, DesktopAppLockLoadState.Missing.INSTANCE)) {
      DesktopAppLockAggregate desktopAppLockAggregate;
      DesktopAppLockLegacyProfile desktopAppLockLegacyProfile = paramDesktopAppLockLegacyProfile;
      DesktopAppLockStore desktopAppLockStore;
      switch (WhenMappings.$EnumSwitchMapping$0[(desktopAppLockStore = this).legacyRequirement(desktopAppLockLegacyProfile).ordinal()]) {
        case 1:
        
        case 2:
        
        case 3:
          desktopAppLockAggregate = new DesktopAppLockAggregate(0, DesktopAppLockMode.LEGACY_PLATFORM_ONLY, null, true, null, 0, 0L, 117);
          desktopAppLockStore.write(desktopAppLockAggregate);
        default:
          throw new NoWhenBranchMatchedException();
      } 
    } else {
      throw new NoWhenBranchMatchedException();
    } 
    DesktopAppLockLoadState desktopAppLockLoadState1;
    DesktopAppLockLoadState desktopAppLockLoadState2;
    if (desktopAppLockLoadState1 = (desktopAppLockLoadState2 = desktopAppLockLoadState1 = read() instanceof DesktopAppLockLoadState.Corrupt) ? desktopAppLockLoadState1 : ((desktopAppLockLoadState2 instanceof DesktopAppLockLoadState.Available) ? desktopAppLockLoadState1 : (DesktopAppLockLoadState)"JD-Core does not support Kotlin") instanceof DesktopAppLockLoadState.Available) {
      DesktopAppLockLegacyProfile desktopAppLockLegacyProfile = paramDesktopAppLockLegacyProfile;
      DesktopAppLockStore desktopAppLockStore = this;
      Object object = desktopAppLockStore;
      try {
        desktopAppLockLegacyProfile.clearLegacyVerification();
        Object object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable1) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable1));
      } 
      Throwable throwable;
      if ((throwable = Result.exceptionOrNull-impl(object)) != null)
        DesktopAppLockStoreKt.access$nonCancellationExceptionOrThrow(throwable); 
    } 
    return desktopAppLockLoadState1;
  }
  
  private final DesktopLegacyRequirement legacyRequirement(DesktopAppLockLegacyProfile paramDesktopAppLockLegacyProfile) {
    Object object1;
    DesktopAppLockStore desktopAppLockStore = this;
    try {
      object1 = Result.constructor-impl(Boolean.valueOf(paramDesktopAppLockLegacyProfile.requiresLegacyVerification()));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    if (Result.exceptionOrNull-impl(object2 = object1) == null) {
      Result.exceptionOrNull-impl(object2 = object1);
      boolean bool;
      if (bool = ((Boolean)object2).booleanValue()) {
      
      } else {
        return DesktopLegacyRequirement.ABSENT;
      } 
    } else {
      DesktopAppLockStoreKt.access$nonCancellationExceptionOrThrow((Throwable)(object1 = Result.exceptionOrNull-impl(object2 = object1)));
    } 
    return DesktopLegacyRequirement.UNTRUSTED;
  }
  
  private final <T> T transaction(Function0<? extends T> paramFunction0) {
    // Byte code:
    //   0: aload_0
    //   1: astore_2
    //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   5: pop
    //   6: aload_2
    //   7: checkcast com/aibrowser/desktop/security/DesktopAppLockStore
    //   10: astore_2
    //   11: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.INSTANCE : Lcom/aibrowser/desktop/storage/DesktopFileTransactions;
    //   14: aload_2
    //   15: getfield file : Ljava/nio/file/Path;
    //   18: dup
    //   19: ldc 'file'
    //   21: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   24: getstatic com/aibrowser/desktop/storage/DesktopTransactionRank.APP_LOCK : Lcom/aibrowser/desktop/storage/DesktopTransactionRank;
    //   27: aload_2
    //   28: aload_1
    //   29: <illegal opcode> invoke : (Lcom/aibrowser/desktop/security/DesktopAppLockStore;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;
    //   34: invokevirtual withLock : (Ljava/nio/file/Path;Lcom/aibrowser/desktop/storage/DesktopTransactionRank;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   37: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   40: astore_2
    //   41: goto -> 57
    //   44: astore_1
    //   45: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   48: pop
    //   49: aload_1
    //   50: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   53: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   56: astore_2
    //   57: aload_2
    //   58: dup
    //   59: astore_2
    //   60: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   63: dup
    //   64: ifnonnull -> 70
    //   67: pop
    //   68: aload_2
    //   69: areturn
    //   70: dup
    //   71: astore_2
    //   72: invokestatic access$transactionFailureOrThrow : (Ljava/lang/Throwable;)Ljava/lang/Exception;
    //   75: athrow
    // Exception table:
    //   from	to	target	type
    //   2	41	44	java/lang/Throwable
  }
  
  private final DesktopAppLockLoadState read() {
    byte[] arrayOfByte1 = null;
    byte[] arrayOfByte2 = null;
    try {
      Object object = this;
      try {
        String str;
        byte[] arrayOfByte = object.readProtectedEnvelope();
        arrayOfByte2 = arrayOfByte = ((DesktopAppLockStore)object).protector.unprotect(arrayOfByte);
        int i = arrayOfByte.length;
        if (!((i > 0) ? ((i < 65537) ? 1 : 0) : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream((byte[])str);
        DesktopAppLockStore desktopAppLockStore = null;
        try {
          ByteArrayInputStream byteArrayInputStream1 = byteArrayInputStream;
          Json json = ((DesktopAppLockStore)object).json;
          byteArrayInputStream1 = byteArrayInputStream1;
          json.getSerializersModule();
          DesktopAppLockAggregate desktopAppLockAggregate1 = (DesktopAppLockAggregate)JvmStreamsKt.decodeFromStream(json, (DeserializationStrategy)DesktopAppLockAggregate.Companion.serializer(), byteArrayInputStream1);
        } catch (Throwable throwable) {
          desktopAppLockStore = object = null;
          throw object;
        } finally {
          CloseableKt.closeFinally(byteArrayInputStream, (Throwable)desktopAppLockStore);
        } 
        DesktopAppLockAggregate desktopAppLockAggregate;
        validateAggregate(desktopAppLockAggregate = desktopAppLockAggregate1);
        Object object1 = Result.constructor-impl(!(object = object).validateBoundary(false) ? DesktopAppLockLoadState.Missing.INSTANCE : new DesktopAppLockLoadState.Available(desktopAppLockAggregate));
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Result.exceptionOrNull-impl(object = object);
      DesktopAppLockStoreKt.access$nonCancellationExceptionOrThrow((Throwable)(object = Result.exceptionOrNull-impl(object = object)));
      object = (Result.exceptionOrNull-impl(object = object) == null) ? (DesktopAppLockLoadState)object : new DesktopAppLockLoadState.Corrupt(DesktopAppLockStorageFailure.CORRUPT_DATA);
    } finally {
      if (arrayOfByte2 != null) {
        ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
      } else {
      
      } 
      if (arrayOfByte1 != null) {
        ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      } else {
      
      } 
    } 
    return (DesktopAppLockLoadState)SYNTHETIC_LOCAL_VARIABLE_3;
  }
  
  private final byte[] readProtectedEnvelope() {
    OpenOption[] arrayOfOpenOption;
    (arrayOfOpenOption = new OpenOption[2])[0] = StandardOpenOption.READ;
    arrayOfOpenOption[1] = LinkOption.NOFOLLOW_LINKS;
    FileChannel fileChannel = FileChannel.open(this.file, arrayOfOpenOption);
    Throwable throwable = null;
    try {
      Object object1;
      long l = (object1 = fileChannel).size();
      if (!((1L <= l) ? ((l < 65537L) ? 1 : 0) : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      byte[] arrayOfByte = new byte[(int)l];
      DesktopAppLockStore desktopAppLockStore = this;
      try {
        String str;
        ByteBuffer byteBuffer = ByteBuffer.wrap(arrayOfByte);
        while (byteBuffer.hasRemaining()) {
          if (!((object1.read(byteBuffer) >= 0) ? 1 : 0)) {
            str = "Failed requirement.";
            throw new IllegalArgumentException(str.toString());
          } 
        } 
        if (!((str.read(ByteBuffer.allocate(1)) == -1) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        Object object = Result.constructor-impl(arrayOfByte);
      } catch (Throwable throwable1) {
        object1 = Result.constructor-impl(ResultKt.createFailure(throwable1));
      } 
      Object object2;
      if (Result.exceptionOrNull-impl(object2 = object1) == null) {
        Result.exceptionOrNull-impl(object2 = object1);
      } else {
        object1 = object2;
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
        throw object1;
      } 
      object1 = Result.exceptionOrNull-impl(object2 = object1);
      return (byte[])object1;
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      CloseableKt.closeFinally(fileChannel, throwable);
    } 
  }
  
  private final void write(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    DesktopAppLockStore desktopAppLockStore = this;
    try {
      validateAggregate(paramDesktopAppLockAggregate);
      object2 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1;
    if (Result.exceptionOrNull-impl(object1 = object2) == null) {
      Result.exceptionOrNull-impl(object1 = object2);
    } else {
      DesktopAppLockStoreKt.access$nonCancellationExceptionOrThrow((Throwable)(object2 = Result.exceptionOrNull-impl(object1 = object2)));
      throw new DesktopAppLockStorageException(DesktopAppLockStorageFailure.INVALID_STATE);
    } 
    object1 = null;
    Object object2 = null;
    DesktopAppLockPublicationWork desktopAppLockPublicationWork = new DesktopAppLockPublicationWork();
    try {
      Object object = this;
      try {
        String str;
        byte[] arrayOfByte1 = (object = object).encode(paramDesktopAppLockAggregate);
        int j = arrayOfByte1.length;
        if (!((j > 0) ? ((j < 65537) ? 1 : 0) : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        byte[] arrayOfByte2 = object.protectAndWipe((byte[])str);
        int i = arrayOfByte2.length;
        if (!((i > 0) ? ((i < 65537) ? 1 : 0) : 0)) {
          String str1 = "Failed requirement.";
          throw new IllegalArgumentException(str1.toString());
        } 
        object.publishProtectedEnvelope(arrayOfByte2, desktopAppLockPublicationWork);
        Object object3 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.exceptionOrNull-impl(object = object) == null) {
        Result.exceptionOrNull-impl(object = object);
      } else {
        throw DesktopAppLockStoreKt.access$writeFailureOrThrow(object = Result.exceptionOrNull-impl(object = object));
      } 
    } finally {
      if ((byte[])object1 != null) {
        ArraysKt.fill$default((byte[])object1, (byte)0, 0, 0, 6, null);
      } else {
        (byte[])object1;
      } 
      if ((byte[])object2 != null) {
        ArraysKt.fill$default((byte[])object2, (byte)0, 0, 0, 6, null);
      } else {
        (byte[])object2;
      } 
      if (desktopAppLockPublicationWork.getTemporary() != null) {
        Path path = desktopAppLockPublicationWork.getTemporary();
        cleanupTemporary(path, desktopAppLockPublicationWork.getTemporaryKey());
      } else {
        desktopAppLockPublicationWork.getTemporary();
      } 
    } 
  }
  
  private final byte[] encode(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    WipingOutputStream wipingOutputStream = new WipingOutputStream();
    DesktopAppLockAggregate desktopAppLockAggregate = null;
    try {
      WipingOutputStream wipingOutputStream1 = wipingOutputStream;
    } catch (Throwable throwable) {
      desktopAppLockAggregate = paramDesktopAppLockAggregate = null;
      throw paramDesktopAppLockAggregate;
    } finally {
      CloseableKt.closeFinally(wipingOutputStream, (Throwable)desktopAppLockAggregate);
    } 
  }
  
  private final byte[] protectAndWipe(byte[] paramArrayOfbyte) {
    try {
      byte[] arrayOfByte = this.protector.protect(paramArrayOfbyte);
    } finally {
      ArraysKt.fill$default(paramArrayOfbyte, (byte)0, 0, 0, 6, null);
    } 
    return (byte[])SYNTHETIC_LOCAL_VARIABLE_2;
  }
  
  private final void publishProtectedEnvelope(byte[] paramArrayOfbyte, DesktopAppLockPublicationWork paramDesktopAppLockPublicationWork) {
    validateBoundary(true);
    Path path = Files.createTempFile(this.file.getParent(), "app-lock-", ".tmp", (FileAttribute<?>[])new FileAttribute[0]);
    paramDesktopAppLockPublicationWork.setTemporary(path);
    Intrinsics.checkNotNull(path);
    Intrinsics.checkNotNull(attributes(path));
    Object object = attributes(path).fileKey();
    paramDesktopAppLockPublicationWork.setTemporaryKey(object);
    validateTemporary(path, object);
    this.io.writeAndForce(path, paramArrayOfbyte);
    validateBoundary(false);
    validateTemporary(path, object);
    try {
      Intrinsics.checkNotNullExpressionValue(this.file, "file");
      this.io.move(path, this.file, true);
      return;
    } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
      validateBoundary(false);
      validateTemporary(path, object);
      Intrinsics.checkNotNullExpressionValue(this.file, "file");
      this.io.move(path, this.file, false);
      return;
    } 
  }
  
  private static void validateAggregate(DesktopAppLockAggregate paramDesktopAppLockAggregate) {
    String str;
    if (!((paramDesktopAppLockAggregate.getSchemaVersion() == 1) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!((str.getFailedPasswordAttempts() >= 0 && str.getCooldownUntilEpochMillis() >= 0L) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    switch (WhenMappings.$EnumSwitchMapping$1[str.getMode().ordinal()]) {
      case 1:
        if (str.getCredential() == null) {
          str.getCredential();
          str = "Required value was null.";
          throw new IllegalArgumentException(str.toString());
        } 
        (Unit)DesktopAppLockPasswordVerifierKt.withDesktopAppLockCredential$default$57b4f227(str.getCredential(), null, DesktopAppLockStore::validateAggregate$lambda$0, 2);
        return;
      case 2:
      case 3:
        if (!((str.getCredential() == null) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        if (!((str.getQuickUnlockEnabled() == ((str.getMode() == DesktopAppLockMode.LEGACY_PLATFORM_ONLY))) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        if (!((str.getFailedPasswordAttempts() == 0 && str.getCooldownUntilEpochMillis() == 0L) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        return;
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  private final boolean validateBoundary(boolean paramBoolean) {
    if (!((this.root.getNameCount() >= 2 && Intrinsics.areEqual(this.file.getParent(), this.root.resolve("secrets")) && Intrinsics.areEqual(this.file.getFileName().toString(), "app-lock.dpapi")) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Path path;
    Intrinsics.checkNotNullExpressionValue((path = this.root.getRoot()).relativize(this.file.getParent()).iterator(), "iterator(...)");
    for (Path path2 : (path = this.root.getRoot()).relativize(this.file.getParent())) {
      Intrinsics.checkNotNull(path2 = path = path.resolve(path2));
      BasicFileAttributes basicFileAttributes1;
      if ((basicFileAttributes1 = attributes(path2)) == null) {
        if (!paramBoolean)
          return false; 
        Files.createDirectory(path, (FileAttribute<?>[])new FileAttribute[0]);
        Path path3;
        Intrinsics.checkNotNull(path3 = path);
        Intrinsics.checkNotNull(attributes(path3));
        basicFileAttributes1 = attributes(path3);
      } 
      if (!((basicFileAttributes1.isDirectory() && !basicFileAttributes1.isSymbolicLink() && !basicFileAttributes1.isOther()) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      Path path1;
      Intrinsics.checkNotNull(path1 = path);
      rejectReparse(path1);
      if (!Intrinsics.areEqual(path.toRealPath(new LinkOption[0]), path)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
    } 
    Intrinsics.checkNotNullExpressionValue(this.file, "file");
    if (attributes(this.file) == null) {
      attributes(this.file);
      return false;
    } 
    BasicFileAttributes basicFileAttributes;
    if (!(((basicFileAttributes = attributes(this.file)).isRegularFile() && !basicFileAttributes.isSymbolicLink() && !basicFileAttributes.isOther()) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(this.file, "file");
    rejectReparse(this.file);
    if (!Intrinsics.areEqual(this.file.toRealPath(new LinkOption[0]).getParent(), this.file.getParent().toRealPath(new LinkOption[0]))) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    return true;
  }
  
  private static BasicFileAttributes attributes(Path paramPath) {
    try {
      LinkOption[] arrayOfLinkOption;
      (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
      arrayOfLinkOption = Files.readAttributes(paramPath, BasicFileAttributes.class, arrayOfLinkOption);
    } catch (NoSuchFileException noSuchFileException) {
      paramPath = null;
    } 
    return (BasicFileAttributes)paramPath;
  }
  
  private static void rejectReparse(Path paramPath) {
    Intrinsics.checkNotNullExpressionValue(System.getProperty("os.name"), "getProperty(...)");
    int i;
    if (StringsKt.startsWith(System.getProperty("os.name"), "Windows", true) && !(((i = Kernel32.INSTANCE.GetFileAttributes(paramPath.toString())) != -1 && (i & 0x400) == 0) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
  }
  
  private final void validateTemporary(Path paramPath, Object paramObject) {
    String str;
    if (!((Intrinsics.areEqual(paramPath.getParent(), this.file.getParent()) && StringsKt.startsWith$default(paramPath.getFileName().toString(), "app-lock-", false, 2, null)) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (attributes((Path)str) == null) {
      attributes((Path)str);
      str = "Required value was null.";
      throw new IllegalArgumentException(str.toString());
    } 
    BasicFileAttributes basicFileAttributes;
    if (!(((basicFileAttributes = attributes((Path)str)).isRegularFile() && !basicFileAttributes.isSymbolicLink() && !basicFileAttributes.isOther() && Intrinsics.areEqual(basicFileAttributes.fileKey(), paramObject)) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    rejectReparse((Path)str);
  }
  
  private final void cleanupTemporary(Path paramPath, Object paramObject) {
    Object object = this;
    try {
      (object = object).validateBoundary(false);
      if (attributes(paramPath) != null) {
        object.validateTemporary(paramPath, paramObject);
        Files.delete(paramPath);
      } 
      Object object1 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable1) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable1));
    } 
    Throwable throwable;
    if ((throwable = Result.exceptionOrNull-impl(object)) != null)
      DesktopAppLockStoreKt.access$operationalExceptionOrThrow(throwable); 
  }
  
  private static final Unit json$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setEncodeDefaults(true);
    paramJsonBuilder.setIgnoreUnknownKeys(false);
    return Unit.INSTANCE;
  }
  
  private static final DesktopAppLockLoadState load$lambda$0(DesktopAppLockStore paramDesktopAppLockStore) {
    return paramDesktopAppLockStore.read();
  }
  
  private static final DesktopAppLockLoadState initializeIfMissing$lambda$0(DesktopAppLockAggregate paramDesktopAppLockAggregate, DesktopAppLockStore paramDesktopAppLockStore) {
    if (!Intrinsics.areEqual(paramDesktopAppLockAggregate, new DesktopAppLockAggregate(0, null, null, false, null, 0, 0L, 127)))
      throw new DesktopAppLockStorageException(DesktopAppLockStorageFailure.INVALID_STATE); 
    DesktopAppLockLoadState desktopAppLockLoadState;
    if (Intrinsics.areEqual(desktopAppLockLoadState = paramDesktopAppLockStore.read(), DesktopAppLockLoadState.Missing.INSTANCE)) {
      paramDesktopAppLockStore.write(paramDesktopAppLockAggregate);
      return new DesktopAppLockLoadState.Available(paramDesktopAppLockAggregate);
    } 
    return desktopAppLockLoadState;
  }
  
  private static final DesktopAppLockAggregate update$lambda$0(DesktopAppLockStore paramDesktopAppLockStore, Function1 paramFunction1) {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial read : ()Lcom/aibrowser/desktop/security/DesktopAppLockLoadState;
    //   4: dup
    //   5: astore_2
    //   6: instanceof com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   9: ifeq -> 22
    //   12: aload_2
    //   13: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Available
    //   16: invokevirtual getAggregate : ()Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;
    //   19: goto -> 73
    //   22: aload_2
    //   23: instanceof com/aibrowser/desktop/security/DesktopAppLockLoadState$Corrupt
    //   26: ifeq -> 44
    //   29: new com/aibrowser/desktop/security/DesktopAppLockStorageException
    //   32: dup
    //   33: aload_2
    //   34: checkcast com/aibrowser/desktop/security/DesktopAppLockLoadState$Corrupt
    //   37: invokevirtual getReason : ()Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   40: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;)V
    //   43: athrow
    //   44: aload_2
    //   45: getstatic com/aibrowser/desktop/security/DesktopAppLockLoadState$Missing.INSTANCE : Lcom/aibrowser/desktop/security/DesktopAppLockLoadState$Missing;
    //   48: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   51: ifeq -> 65
    //   54: new com/aibrowser/desktop/security/DesktopAppLockStorageException
    //   57: dup
    //   58: getstatic com/aibrowser/desktop/security/DesktopAppLockStorageFailure.MISSING_DATA : Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   61: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;)V
    //   64: athrow
    //   65: new kotlin/NoWhenBranchMatchedException
    //   68: dup
    //   69: invokespecial <init> : ()V
    //   72: athrow
    //   73: astore_2
    //   74: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   77: pop
    //   78: aload_1
    //   79: aload_2
    //   80: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   85: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   88: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   91: astore_1
    //   92: goto -> 108
    //   95: astore_1
    //   96: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   99: pop
    //   100: aload_1
    //   101: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   104: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   107: astore_1
    //   108: aload_1
    //   109: dup
    //   110: astore_1
    //   111: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   114: dup
    //   115: ifnonnull -> 123
    //   118: pop
    //   119: aload_1
    //   120: goto -> 140
    //   123: dup
    //   124: astore_1
    //   125: invokestatic access$nonCancellationExceptionOrThrow : (Ljava/lang/Throwable;)Ljava/lang/Exception;
    //   128: pop
    //   129: new com/aibrowser/desktop/security/DesktopAppLockStorageException
    //   132: dup
    //   133: getstatic com/aibrowser/desktop/security/DesktopAppLockStorageFailure.INVALID_STATE : Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;
    //   136: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopAppLockStorageFailure;)V
    //   139: athrow
    //   140: checkcast com/aibrowser/desktop/security/DesktopAppLockAggregate
    //   143: astore_2
    //   144: aload_0
    //   145: aload_2
    //   146: invokespecial write : (Lcom/aibrowser/desktop/security/DesktopAppLockAggregate;)V
    //   149: aload_2
    //   150: areturn
    // Exception table:
    //   from	to	target	type
    //   74	92	95	java/lang/Throwable
  }
  
  private static final DesktopAppLockLoadState migrateLegacy$lambda$0(DesktopAppLockStore paramDesktopAppLockStore, DesktopAppLockLegacyProfile paramDesktopAppLockLegacyProfile) {
    return paramDesktopAppLockStore.migrate(paramDesktopAppLockLegacyProfile);
  }
  
  private static final Object transaction$lambda$0$0(DesktopAppLockStore paramDesktopAppLockStore, Function0 paramFunction0) {
    paramDesktopAppLockStore.validateBoundary(true);
    return paramFunction0.invoke();
  }
  
  private static final Unit validateAggregate$lambda$0(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    Intrinsics.checkNotNullParameter(paramArrayOfbyte1, "<unused var>");
    Intrinsics.checkNotNullParameter(paramArrayOfbyte2, "<unused var>");
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStore$Companion;", "", "<init>", "()V", "MAX_BLOB_BYTES", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\024\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\n\b\002\030\0002\0020\001B\007¢\006\004\b\002\020\003R\034\020\004\032\004\030\0010\005X\016¢\006\016\n\000\032\004\b\006\020\007\"\004\b\b\020\tR\034\020\n\032\004\030\0010\001X\016¢\006\016\n\000\032\004\b\013\020\f\"\004\b\r\020\016¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStore$DesktopAppLockPublicationWork;", "", "<init>", "()V", "temporary", "Ljava/nio/file/Path;", "getTemporary", "()Ljava/nio/file/Path;", "setTemporary", "(Ljava/nio/file/Path;)V", "temporaryKey", "getTemporaryKey", "()Ljava/lang/Object;", "setTemporaryKey", "(Ljava/lang/Object;)V", "AI Browser:desktop-app"})
  private static final class DesktopAppLockPublicationWork {
    private Path temporary;
    
    private Object temporaryKey;
    
    public final Path getTemporary() {
      return this.temporary;
    }
    
    public final void setTemporary(Path param1Path) {
      this.temporary = param1Path;
    }
    
    public final Object getTemporaryKey() {
      return this.temporaryKey;
    }
    
    public final void setTemporaryKey(Object param1Object) {
      this.temporaryKey = param1Object;
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\002\n\000\b\002\030\0002\0020\001B\007¢\006\004\b\002\020\003J\006\020\004\032\0020\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStore$WipingOutputStream;", "Ljava/io/ByteArrayOutputStream;", "<init>", "()V", "wipe", "", "AI Browser:desktop-app"})
  private static final class WipingOutputStream extends ByteArrayOutputStream {
    public WipingOutputStream() {
      super(65536);
    }
    
    public final void wipe() {
      Intrinsics.checkNotNullExpressionValue(this.buf, "buf");
      ArraysKt.fill$default(this.buf, (byte)0, 0, 0, 6, null);
      reset();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockStore.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */