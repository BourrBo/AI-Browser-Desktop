package com.aibrowser.desktop.storage;

import com.aibrowser.desktop.DesktopEdition;
import com.aibrowser.desktop.DesktopEditionDefaults;
import com.aibrowser.desktop.model.DesktopProfile;
import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.security.DefaultDesktopAppLockFileIo;
import com.aibrowser.desktop.security.DesktopAppLockFileIo;
import com.aibrowser.desktop.security.DesktopAppLockLegacyProfile;
import com.aibrowser.desktop.security.DesktopAppLockStorageException;
import com.aibrowser.desktop.security.DesktopAppLockStorageFailure;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\013\n\000\n\002\020\002\n\002\b\n\n\002\030\002\n\000\b\007\030\0002\0020\001B)\b\000\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\016\b\002\020\006\032\b\022\004\022\0020\b0\007¢\006\004\b\t\020\nB\023\b\026\022\b\b\002\020\002\032\0020\003¢\006\004\b\t\020\013B\031\b\020\022\006\020\002\032\0020\003\022\006\020\f\032\0020\r¢\006\004\b\t\020\016J\b\020\022\032\0020\023H\026J\b\020\024\032\0020\025H\026J\b\020\026\032\0020\bH\002J\006\020\027\032\0020\bJ\016\020\030\032\0020\0252\006\020\031\032\0020\bJ!\020\032\032\002H\033\"\004\b\000\020\0332\f\020\034\032\b\022\004\022\002H\0330\007H\002¢\006\002\020\035J\020\020\036\032\0020\0252\006\020\031\032\0020\bH\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\024\020\006\032\b\022\004\022\0020\b0\007X\004¢\006\002\n\000R\026\020\002\032\n \017*\004\030\0010\0030\003X\004¢\006\002\n\000R\016\020\020\032\0020\021X\004¢\006\002\n\000Ê\001\f\b \022\b\b!\022\004\b\003\020\000¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/storage/DesktopProfileStore;", "Lcom/aibrowser/desktop/security/DesktopAppLockLegacyProfile;", "profileFile", "Ljava/nio/file/Path;", "io", "Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;", "initialProfile", "Lkotlin/Function0;", "Lcom/aibrowser/desktop/model/DesktopProfile;", "<init>", "(Ljava/nio/file/Path;Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;Lkotlin/jvm/functions/Function0;)V", "(Ljava/nio/file/Path;)V", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "(Ljava/nio/file/Path;Lcom/aibrowser/core/branding/BrowserEdition;)V", "kotlin.jvm.PlatformType", "json", "Lkotlinx/serialization/json/Json;", "requiresLegacyVerification", "", "clearLegacyVerification", "", "loadForLockMigration", "load", "save", "profile", "transaction", "T", "operation", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "publish", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopProfileStore implements DesktopAppLockLegacyProfile {
  private final DesktopAppLockFileIo io;
  
  private final Function0<DesktopProfile> initialProfile;
  
  private final Path profileFile;
  
  private final Json json;
  
  @JvmField
  public static final int $stable = 8;
  
  private DesktopProfileStore(Path paramPath, DesktopAppLockFileIo paramDesktopAppLockFileIo, Function0<DesktopProfile> paramFunction0) {
    this.io = paramDesktopAppLockFileIo;
    this.initialProfile = paramFunction0;
    this.profileFile = paramPath.toAbsolutePath().normalize();
    this.json = JsonKt.Json$default$64563ca2(null, DesktopProfileStore::json$lambda$0, 1);
  }
  
  private DesktopProfileStore(Path paramPath) {
    this(paramPath, (DesktopAppLockFileIo)DefaultDesktopAppLockFileIo.INSTANCE, null, 4);
  }
  
  public final boolean requiresLegacyVerification() {
    return ((Boolean)transaction(this::requiresLegacyVerification$lambda$0)).booleanValue();
  }
  
  public final void clearLegacyVerification() {
    transaction(this::clearLegacyVerification$lambda$0);
  }
  
  private final DesktopProfile loadForLockMigration() {
    DesktopProfileStore desktopProfileStore = this;
    try {
      DesktopProfileStore desktopProfileStore1 = desktopProfileStore;
      try {
        LinkOption[] arrayOfLinkOption;
        (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
        arrayOfLinkOption = Files.readAttributes(desktopProfileStore1.profileFile, BasicFileAttributes.class, arrayOfLinkOption);
      } catch (NoSuchFileException noSuchFileException) {
        desktopProfileStore = null;
      } 
      if (!((desktopProfileStore.isRegularFile() && !desktopProfileStore.isSymbolicLink() && !desktopProfileStore.isOther()) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      Json json = ((DesktopProfileStore)str).json;
      Intrinsics.checkNotNullExpressionValue(Files.readString(((DesktopProfileStore)str).profileFile), "readString(...)");
      String str = Files.readString(((DesktopProfileStore)str).profileFile);
      json.getSerializersModule();
      DesktopProfile desktopProfile;
      Object object1;
      if (!(((desktopProfile = (DesktopProfile)(object1 = json.decodeFromString((DeserializationStrategy)DesktopProfile.Companion.serializer(), str))).getSchemaVersion() == 1) ? 1 : 0)) {
        String str1 = "Failed requirement.";
        throw new IllegalArgumentException(str1.toString());
      } 
      object = Result.constructor-impl(((desktopProfileStore = desktopProfileStore) == null) ? desktopProfileStore1.initialProfile.invoke() : object1);
    } catch (Throwable throwable1) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable1));
    } 
    Object object;
    Throwable throwable;
    if (throwable = Result.exceptionOrNull-impl(object = object) instanceof java.util.concurrent.CancellationException)
      throw throwable; 
    if (throwable instanceof Exception)
      throw new DesktopAppLockStorageException(DesktopAppLockStorageFailure.LEGACY_PROFILE_UNTRUSTED); 
    ResultKt.throwOnFailure(object = object);
    return (DesktopProfile)object;
  }
  
  public final DesktopProfile load() {
    DesktopProfileStore desktopProfileStore = this;
    try {
      DesktopProfileStore desktopProfileStore1;
      if (!Files.isRegularFile((desktopProfileStore1 = desktopProfileStore).profileFile, new LinkOption[0]))
        return (DesktopProfile)desktopProfileStore1.initialProfile.invoke(); 
      Json json = desktopProfileStore1.json;
      Intrinsics.checkNotNullExpressionValue(Files.readString(desktopProfileStore1.profileFile), "readString(...)");
      String str = Files.readString(desktopProfileStore1.profileFile);
      json.getSerializersModule();
      DesktopProfile desktopProfile;
      if (!(((desktopProfile = (DesktopProfile)json.decodeFromString((DeserializationStrategy)DesktopProfile.Companion.serializer(), str)).getSchemaVersion() == 1) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      object2 = Result.constructor-impl(desktopProfile);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = new DesktopProfile(0, null, null, null, null, null, null, null, null, null, null, 2047);
    return Result.isFailure-impl(object1) ? (DesktopProfile)object2 : (DesktopProfile)object1;
  }
  
  public final void save(DesktopProfile paramDesktopProfile) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'profile'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: dup
    //   8: aload_1
    //   9: <illegal opcode> invoke : (Lcom/aibrowser/desktop/storage/DesktopProfileStore;Lcom/aibrowser/desktop/model/DesktopProfile;)Lkotlin/jvm/functions/Function0;
    //   14: invokespecial transaction : (Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   17: pop
    //   18: return
  }
  
  private final <T> T transaction(Function0<? extends T> paramFunction0) {
    Intrinsics.checkNotNullExpressionValue(this.profileFile, "profileFile");
    return DesktopFileTransactions.INSTANCE.withLock(this.profileFile, DesktopTransactionRank.PROFILE, paramFunction0);
  }
  
  private final void publish(DesktopProfile paramDesktopProfile) {
    Path path = Files.createTempFile(this.profileFile.getParent(), "profile-", ".tmp", (FileAttribute<?>[])new FileAttribute[0]);
    try {
      Intrinsics.checkNotNull(path);
      Intrinsics.checkNotNullExpressionValue(this.json.encodeToString((SerializationStrategy)DesktopProfile.Companion.serializer(), paramDesktopProfile).getBytes(Charsets.UTF_8), "getBytes(...)");
      this.io.writeAndForce(path, this.json.encodeToString((SerializationStrategy)DesktopProfile.Companion.serializer(), paramDesktopProfile).getBytes(Charsets.UTF_8));
      try {
        Intrinsics.checkNotNullExpressionValue(this.profileFile, "profileFile");
        this.io.move(path, this.profileFile, true);
      } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
        Intrinsics.checkNotNullExpressionValue(this.profileFile, "profileFile");
        this.io.move(path, this.profileFile, false);
      } 
      return;
    } finally {
      Files.deleteIfExists(path);
    } 
  }
  
  private static final DesktopProfile _init_$lambda$0() {
    return DesktopEditionDefaults.initialProfile(DesktopEdition.getCurrent());
  }
  
  private static final Unit json$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setEncodeDefaults(true);
    paramJsonBuilder.setIgnoreUnknownKeys(true);
    paramJsonBuilder.setPrettyPrint(true);
    return Unit.INSTANCE;
  }
  
  private static final boolean requiresLegacyVerification$lambda$0(DesktopProfileStore paramDesktopProfileStore) {
    return paramDesktopProfileStore.loadForLockMigration().getSettings().getRequireAppVerification();
  }
  
  private static final Unit clearLegacyVerification$lambda$0(DesktopProfileStore paramDesktopProfileStore) {
    DesktopProfile desktopProfile;
    if ((desktopProfile = paramDesktopProfileStore.loadForLockMigration()).getSettings().getRequireAppVerification())
      paramDesktopProfileStore.publish(DesktopProfile.copy$default$41679c39(desktopProfile, 0, null, null, null, null, null, null, null, null, null, DesktopSettings.copy$default$50b124c7(desktopProfile.getSettings(), null, false, false, null, null, null, false, null, false, false, false, false, false, null, null, null, 65531), 1023)); 
    return Unit.INSTANCE;
  }
  
  private static final Unit save$lambda$0(DesktopProfileStore paramDesktopProfileStore, DesktopProfile paramDesktopProfile) {
    paramDesktopProfileStore.publish(paramDesktopProfile);
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopProfileStore.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */