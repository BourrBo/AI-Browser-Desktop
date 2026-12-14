package com.aibrowser.desktop.security;

import com.aibrowser.desktop.model.DesktopCredentialSummary;
import com.sun.jna.platform.win32.Crypt32Util;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020 \n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020\002\n\002\b\b\n\002\030\002\n\000\b\007\030\000 \0272\0020\001:\001\027B\021\022\b\b\002\020\002\032\0020\003¢\006\004\b\004\020\005J\f\020\b\032\b\022\004\022\0020\n0\tJ\020\020\013\032\004\030\0010\f2\006\020\r\032\0020\016J\016\020\017\032\0020\0202\006\020\021\032\0020\fJ\016\020\022\032\0020\0202\006\020\r\032\0020\016J\016\020\023\032\b\022\004\022\0020\f0\tH\002J\026\020\024\032\0020\0202\f\020\025\032\b\022\004\022\0020\f0\tH\002J\f\020\026\032\0020\n*\0020\fH\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000Ê\001\f\b\031\022\b\b\032\022\004\b\003\020\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPasswordVault;", "", "file", "Ljava/nio/file/Path;", "<init>", "(Ljava/nio/file/Path;)V", "json", "Lkotlinx/serialization/json/Json;", "summaries", "", "Lcom/aibrowser/desktop/model/DesktopCredentialSummary;", "find", "Lcom/aibrowser/desktop/security/DesktopPasswordRecord;", "id", "", "save", "", "record", "delete", "read", "write", "records", "summary", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPasswordVault {
  private final Path file;
  
  private final Json json;
  
  @JvmField
  public static final int $stable = 8;
  
  private DesktopPasswordVault(Path paramPath) {
    this.file = paramPath;
    this.json = JsonKt.Json$default$64563ca2(null, DesktopPasswordVault::json$lambda$0, 1);
  }
  
  public final synchronized List<DesktopCredentialSummary> summaries() {
    List<DesktopPasswordRecord> list1 = read();
    List<DesktopPasswordRecord> list2 = list1;
    list1 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list1, 10));
    for (DesktopPasswordRecord desktopPasswordRecord : list2) {
      desktopPasswordRecord = desktopPasswordRecord;
      List<DesktopPasswordRecord> list = list1;
      desktopPasswordRecord = desktopPasswordRecord;
      list.add(new DesktopCredentialSummary(desktopPasswordRecord.getId(), desktopPasswordRecord.getOrigin(), desktopPasswordRecord.getUsername()));
    } 
    return (List)list1;
  }
  
  public final synchronized DesktopPasswordRecord find(String paramString) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'id'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: invokespecial read : ()Ljava/util/List;
    //   10: checkcast java/lang/Iterable
    //   13: dup
    //   14: astore_2
    //   15: invokeinterface iterator : ()Ljava/util/Iterator;
    //   20: astore_2
    //   21: aload_2
    //   22: invokeinterface hasNext : ()Z
    //   27: ifeq -> 58
    //   30: aload_2
    //   31: invokeinterface next : ()Ljava/lang/Object;
    //   36: dup
    //   37: astore_3
    //   38: checkcast com/aibrowser/desktop/security/DesktopPasswordRecord
    //   41: dup
    //   42: astore #4
    //   44: invokevirtual getId : ()Ljava/lang/String;
    //   47: aload_1
    //   48: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   51: ifeq -> 21
    //   54: aload_3
    //   55: goto -> 59
    //   58: aconst_null
    //   59: checkcast com/aibrowser/desktop/security/DesktopPasswordRecord
    //   62: areturn
  }
  
  public final synchronized void save(DesktopPasswordRecord paramDesktopPasswordRecord) {
    Intrinsics.checkNotNullParameter(paramDesktopPasswordRecord, "record");
    if (!((StringsKt.startsWith$default(paramDesktopPasswordRecord.getOrigin(), "https://", false, 2, null) && paramDesktopPasswordRecord.getUsername().length() <= 4096 && paramDesktopPasswordRecord.getPassword().length() <= 4096) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    List<DesktopPasswordRecord> list = read();
    List list2 = CollectionsKt.listOf(paramDesktopPasswordRecord);
    list = list;
    ArrayList<DesktopPasswordRecord> arrayList = new ArrayList();
    Iterator<DesktopPasswordRecord> iterator = list.iterator();
    while (iterator.hasNext()) {
      DesktopPasswordRecord desktopPasswordRecord1;
      DesktopPasswordRecord desktopPasswordRecord2;
      if (!((Intrinsics.areEqual((desktopPasswordRecord2 = (DesktopPasswordRecord)(desktopPasswordRecord1 = (DesktopPasswordRecord)iterator.next())).getOrigin(), paramDesktopPasswordRecord.getOrigin()) && Intrinsics.areEqual(desktopPasswordRecord2.getUsername(), paramDesktopPasswordRecord.getUsername())) ? 1 : 0))
        arrayList.add(desktopPasswordRecord1); 
    } 
    List list1 = CollectionsKt.plus(list2, arrayList);
    write(CollectionsKt.take(list1, 5000));
  }
  
  public final synchronized void delete(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "id");
    List<DesktopPasswordRecord> list = read();
    DesktopPasswordVault desktopPasswordVault = this;
    list = list;
    ArrayList<DesktopPasswordRecord> arrayList = new ArrayList();
    Iterator<DesktopPasswordRecord> iterator = list.iterator();
    while (iterator.hasNext()) {
      DesktopPasswordRecord desktopPasswordRecord1;
      DesktopPasswordRecord desktopPasswordRecord2;
      if (!Intrinsics.areEqual((desktopPasswordRecord2 = (DesktopPasswordRecord)(desktopPasswordRecord1 = (DesktopPasswordRecord)iterator.next())).getId(), paramString))
        arrayList.add(desktopPasswordRecord1); 
    } 
    desktopPasswordVault.write(arrayList);
  }
  
  private final List<DesktopPasswordRecord> read() {
    DesktopPasswordVault desktopPasswordVault = this;
    try {
      List<DesktopPasswordRecord> list;
      if (!Files.isRegularFile((null = desktopPasswordVault).file, new java.nio.file.LinkOption[0]))
        return CollectionsKt.emptyList(); 
      long l = Files.size(null.file);
      if (!((1L <= l) ? ((l < 16777217L) ? 1 : 0) : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      byte[] arrayOfByte = Crypt32Util.cryptUnprotectData(Files.readAllBytes(null.file));
      try {
        Json json = null.json;
        Intrinsics.checkNotNull(arrayOfByte);
        String str = new String(arrayOfByte, Charsets.UTF_8);
        json.getSerializersModule();
      } finally {
        Intrinsics.checkNotNull(arrayOfByte);
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
      } 
      object2 = Result.constructor-impl(list);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = CollectionsKt.emptyList();
    return Result.isFailure-impl(object1) ? (List<DesktopPasswordRecord>)object2 : (List<DesktopPasswordRecord>)object1;
  }
  
  private final void write(List<DesktopPasswordRecord> paramList) {
    byte[] arrayOfByte2;
    Files.createDirectories(this.file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    Json json = this.json;
    VaultEnvelope vaultEnvelope = new VaultEnvelope(0, paramList, 1);
    json.getSerializersModule();
    String str = json.encodeToString((SerializationStrategy)VaultEnvelope.Companion.serializer(), vaultEnvelope);
    Intrinsics.checkNotNullExpressionValue(str.getBytes(Charsets.UTF_8), "getBytes(...)");
    null = str.getBytes(Charsets.UTF_8);
    try {
      arrayOfByte2 = Crypt32Util.cryptProtectData(null);
    } finally {
      ArraysKt.fill$default(null, (byte)0, 0, 0, 6, null);
    } 
    byte[] arrayOfByte1 = arrayOfByte2;
    Path path = Files.createTempFile(this.file.getParent(), "passwords-", ".tmp", (FileAttribute<?>[])new FileAttribute[0]);
    try {
      Files.write(path, arrayOfByte1, new java.nio.file.OpenOption[0]);
      try {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.ATOMIC_MOVE;
        arrayOfCopyOption[1] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, this.file, arrayOfCopyOption);
      } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, this.file, arrayOfCopyOption);
      } 
      return;
    } finally {
      Intrinsics.checkNotNull(arrayOfByte1);
      ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      Files.deleteIfExists(path);
    } 
  }
  
  public DesktopPasswordVault() {
    this(null, 1);
  }
  
  private static final Unit json$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setEncodeDefaults(true);
    paramJsonBuilder.setIgnoreUnknownKeys(false);
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\002\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\bXT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPasswordVault$Companion;", "", "<init>", "()V", "MAX_FIELD", "", "MAX_RECORDS", "MAX_VAULT_BYTES", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopPasswordVault.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */