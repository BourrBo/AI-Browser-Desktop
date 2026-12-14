package com.aibrowser.desktop.storage;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000r\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\b\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\002\n\002\b\003\n\002\020!\n\002\030\002\n\002\b\005\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\001\n\002\b\005\n\002\020\013\n\002\b\n\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J/\020\020\032\002H\021\"\004\b\000\020\0212\006\020\022\032\0020\0232\006\020\024\032\0020\b2\f\020\025\032\b\022\004\022\002H\0210\026¢\006\002\020\027J&\020\030\032\0020\0312\006\020\032\032\0020\0232\006\020\033\032\0020\0232\f\020\034\032\b\022\004\022\0020\0360\035H\002J)\020\037\032\002H\021\"\004\b\000\020\0212\006\020\033\032\0020\0232\f\020\025\032\b\022\004\022\002H\0210\026H\002¢\006\002\020 J!\020!\032\002H\021\"\004\b\000\020\0212\f\020\025\032\b\022\004\022\002H\0210\026H\002¢\006\002\020\"J\020\020#\032\0020$2\006\020%\032\0020&H\002J\b\020'\032\0020(H\002J\020\020)\032\0020\0312\006\020\022\032\0020\023H\002J.\020*\032\0020\0362\006\020+\032\0020\0362\006\020,\032\0020\0232\006\020-\032\0020.2\f\020\034\032\b\022\004\022\0020\0360\035H\002J.\020/\032\0020\0362\006\020+\032\0020\0362\006\020,\032\0020\0232\006\020-\032\0020.2\f\020\034\032\b\022\004\022\0020\0360\035H\002J&\0200\032\0020\0362\006\020,\032\0020\0232\006\020-\032\0020.2\f\020\034\032\b\022\004\022\0020\0360\035H\002J\030\0201\032\0020\0312\006\0202\032\0020\0362\006\020-\032\0020.H\002J \0203\032\0020\0312\006\020,\032\0020\0232\006\0204\032\0020\0362\006\020-\032\0020.H\002J\030\0205\032\0020\0312\006\0206\032\0020\0362\006\0207\032\0020\036H\002J\022\0208\032\004\030\001092\006\020,\032\0020\023H\002J\b\020:\032\0020\031H\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\024\020\006\032\b\022\004\022\0020\b0\007X\004¢\006\002\n\000R#\020\t\032\n \013*\004\030\0010\n0\n8BX\002¢\006\f\n\004\b\016\020\017\032\004\b\f\020\rÊ\001\f\b<\022\b\b=\022\004\b\003\020\002¨\006;"}, d2 = {"Lcom/aibrowser/desktop/storage/DesktopFileTransactions;", "", "<init>", "()V", "monitor", "Ljava/util/concurrent/locks/ReentrantLock;", "heldRank", "Ljava/lang/ThreadLocal;", "Lcom/aibrowser/desktop/storage/DesktopTransactionRank;", "createRelative", "Lcom/sun/jna/Function;", "kotlin.jvm.PlatformType", "getCreateRelative", "()Lcom/sun/jna/Function;", "createRelative$delegate", "Lkotlin/Lazy;", "withLock", "T", "target", "Ljava/nio/file/Path;", "rank", "operation", "Lkotlin/Function0;", "(Ljava/nio/file/Path;Lcom/aibrowser/desktop/storage/DesktopTransactionRank;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "prepareNamespace", "", "file", "lock", "handles", "", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "operateLocked", "(Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withJvmMonitor", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "acquire", "Ljava/nio/channels/FileLock;", "channel", "Ljava/nio/channels/FileChannel;", "cancelled", "", "validateTarget", "pinChild", "parent", "path", "directory", "", "openRelative", "pin", "validateHandle", "handle", "verifyPathIdentity", "pinned", "verifyIdentity", "expectedHandle", "actualHandle", "attributes", "Ljava/nio/file/attribute/BasicFileAttributes;", "interrupted", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopFileTransactions {
  public static final DesktopFileTransactions INSTANCE = new DesktopFileTransactions();
  
  private static final ReentrantLock monitor = new ReentrantLock(true);
  
  private static final ThreadLocal<DesktopTransactionRank> heldRank = new ThreadLocal<>();
  
  private static final Lazy createRelative$delegate = LazyKt.lazy(DesktopFileTransactions::createRelative_delegate$lambda$0);
  
  public final <T> T withLock(Path paramPath, DesktopTransactionRank paramDesktopTransactionRank, Function0<? extends T> paramFunction0) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'target'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'rank'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc 'operation'
    //   15: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   18: aload_0
    //   19: aload_2
    //   20: aload_1
    //   21: aload_3
    //   22: <illegal opcode> invoke : (Lcom/aibrowser/desktop/storage/DesktopTransactionRank;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function0;
    //   27: invokespecial withJvmMonitor : (Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   30: areturn
  }
  
  private static <T> T operateLocked(Path paramPath, Function0<? extends T> paramFunction0) {
    OpenOption[] arrayOfOpenOption;
    (arrayOfOpenOption = new OpenOption[3])[0] = StandardOpenOption.CREATE;
    arrayOfOpenOption[1] = StandardOpenOption.WRITE;
    arrayOfOpenOption[2] = LinkOption.NOFOLLOW_LINKS;
    FileChannel fileChannel = FileChannel.open(paramPath, arrayOfOpenOption);
    Path path = null;
    try {
      Function0<? extends T> function0;
      FileChannel fileChannel1 = fileChannel;
      if (attributes(paramPath) == null) {
        attributes(paramPath);
        String str = "Required value was null.";
        throw new IllegalArgumentException(str.toString());
      } 
      BasicFileAttributes basicFileAttributes;
      if (!(((basicFileAttributes = attributes(paramPath)).isRegularFile() && !basicFileAttributes.isSymbolicLink() && !basicFileAttributes.isOther() && basicFileAttributes.size() == 0L) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      Intrinsics.checkNotNull(fileChannel1);
      FileLock fileLock = INSTANCE.acquire(fileChannel1);
      basicFileAttributes = null;
      try {
        String str;
        interrupted();
        if (!((fileChannel1.size() == 0L) ? 1 : 0)) {
          str = "Failed requirement.";
          throw new IllegalArgumentException(str.toString());
        } 
        Object object = str.invoke();
      } catch (Throwable throwable) {
        function0 = paramFunction0 = null;
        throw paramFunction0;
      } finally {
        AutoCloseableKt.closeFinally(fileLock, (Throwable)function0);
      } 
      return (T)object;
    } catch (Throwable throwable) {
      path = paramPath = null;
      throw paramPath;
    } finally {
      CloseableKt.closeFinally(fileChannel, (Throwable)path);
    } 
  }
  
  private final <T> T withJvmMonitor(Function0<? extends T> paramFunction0) {
    try {
      monitor.lockInterruptibly();
    } catch (InterruptedException interruptedException) {
      cancelled();
      throw new KotlinNothingValueException();
    } 
    try {
      Object object = paramFunction0.invoke();
    } finally {
      monitor.unlock();
    } 
    return (T)paramFunction0;
  }
  
  private final FileLock acquire(FileChannel paramFileChannel) {
    while (true) {
      interrupted();
      if (paramFileChannel.tryLock() != null) {
        FileLock fileLock;
        return fileLock = paramFileChannel.tryLock();
      } 
      paramFileChannel.tryLock();
      try {
        Thread.sleep(25L);
      } catch (InterruptedException interruptedException) {
        cancelled();
        throw new KotlinNothingValueException();
      } 
    } 
  }
  
  private static Void cancelled() {
    Thread.currentThread().interrupt();
    throw new CancellationException("DESKTOP_TRANSACTION_CANCELLED");
  }
  
  private final WinNT.HANDLE pinChild(WinNT.HANDLE paramHANDLE, Path paramPath, boolean paramBoolean, List<WinNT.HANDLE> paramList) {
    validateHandle(paramHANDLE, true);
    WinNT.HANDLE hANDLE;
    validateHandle(hANDLE = openRelative(paramHANDLE, paramPath, paramBoolean, paramList), paramBoolean);
    validateHandle(paramHANDLE, true);
    verifyPathIdentity(paramPath, hANDLE, paramBoolean);
    return hANDLE;
  }
  
  private final WinNT.HANDLE openRelative(WinNT.HANDLE paramHANDLE, Path paramPath, boolean paramBoolean, List<WinNT.HANDLE> paramList) {
    interrupted();
    String str1;
    String str2;
    DesktopFileTransactionsKt.requireDesktopWindowsLeaf(str2 = str1 = paramPath.getFileName().toString());
    Intrinsics.checkNotNullExpressionValue((str1 = str1).getBytes(Charsets.UTF_16LE), "getBytes(...)");
    byte[] arrayOfByte = (str1 = str1).getBytes(Charsets.UTF_16LE);
    ArrayList<Memory> arrayList = new ArrayList();
    try {
      Memory memory1 = openRelative$allocate(arrayList, arrayOfByte.length + 2L);
      Memory memory2 = openRelative$allocate(arrayList, 16L);
      Memory memory3 = openRelative$allocate(arrayList, 48L);
      Memory memory4 = openRelative$allocate(arrayList, 16L);
      Memory memory5 = openRelative$allocate(arrayList, 8L);
      memory1.write(0L, arrayOfByte, 0, arrayOfByte.length);
      memory2.setShort(0L, (short)arrayOfByte.length);
      memory2.setShort(2L, (short)(arrayOfByte.length + 2));
      memory2.setPointer(8L, (Pointer)memory1);
      memory3.setInt(0L, 48);
      memory3.setPointer(8L, paramHANDLE.getPointer());
      memory3.setPointer(16L, (Pointer)memory2);
      memory3.setInt(24L, 4160);
      int i = paramBoolean ? 1048737 : -1072693248;
      boolean bool = paramBoolean ? true : true;
      int j = 0x200020 | (paramBoolean ? 1 : 64);
      Object[] arrayOfObject;
      (arrayOfObject = new Object[11])[0] = memory5;
      arrayOfObject[1] = Integer.valueOf(i);
      arrayOfObject[2] = memory3;
      arrayOfObject[3] = memory4;
      arrayOfObject[4] = null;
      arrayOfObject[5] = Integer.valueOf(128);
      arrayOfObject[6] = Integer.valueOf(bool);
      arrayOfObject[7] = Integer.valueOf(3);
      arrayOfObject[8] = Integer.valueOf(j);
      arrayOfObject[9] = null;
      arrayOfObject[10] = Integer.valueOf(0);
      Lazy lazy;
      i = ((Function)(lazy = createRelative$delegate).getValue()).invokeInt(arrayOfObject);
      if (memory5.getPointer(0L) != null) {
        Pointer pointer = memory5.getPointer(0L);
      } else {
        new WinNT.HANDLE(pointer);
      } 
      if ((arrayOfObject = null) != null && !Intrinsics.areEqual(arrayOfObject, WinBase.INVALID_HANDLE_VALUE))
        paramList.add(arrayOfObject); 
      if (!((i == 0 && memory4.getInt(0L) == 0 && arrayOfObject != null && !Intrinsics.areEqual(arrayOfObject, WinBase.INVALID_HANDLE_VALUE)) ? 1 : 0)) {
        String str = "DESKTOP_NAMESPACE_UNAVAILABLE";
        throw new IllegalStateException(str.toString());
      } 
      return (WinNT.HANDLE)arrayOfObject;
    } finally {
      List<?> list;
      Iterator<?> iterator = (list = CollectionsKt.asReversedMutable(arrayList)).iterator();
      while (iterator.hasNext()) {
        Memory memory;
        (memory = (Memory)(paramHANDLE = (WinNT.HANDLE)iterator.next())).clear();
        memory.close();
      } 
      ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
    } 
  }
  
  private static void validateHandle(WinNT.HANDLE paramHANDLE, boolean paramBoolean) {
    WinBase.FILE_BASIC_INFO fILE_BASIC_INFO = new WinBase.FILE_BASIC_INFO();
    try {
      String str;
      if (!Kernel32.INSTANCE.GetFileInformationByHandleEx(paramHANDLE, 0, fILE_BASIC_INFO.getPointer(), new WinDef.DWORD(fILE_BASIC_INFO.size()))) {
        str = "DESKTOP_NAMESPACE_UNTRUSTED";
        throw new IllegalStateException(str.toString());
      } 
      fILE_BASIC_INFO.read();
      if (!(((fILE_BASIC_INFO.FileAttributes & 0x400) == 0) ? 1 : 0)) {
        str = "DESKTOP_NAMESPACE_UNTRUSTED";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!(((((fILE_BASIC_INFO.FileAttributes & 0x10) != 0) ? 1 : 0) == str) ? 1 : 0)) {
        str = "DESKTOP_NAMESPACE_UNTRUSTED";
        throw new IllegalArgumentException(str.toString());
      } 
    } finally {
      Pointer pointer;
      (pointer = fILE_BASIC_INFO.getPointer()).clear(fILE_BASIC_INFO.size());
      if (((pointer instanceof Memory) ? pointer : null) != null) {
        ((pointer instanceof Memory) ? pointer : null).close();
      } else {
        (pointer instanceof Memory) ? pointer : null;
      } 
    } 
  }
  
  private final void verifyPathIdentity(Path paramPath, WinNT.HANDLE paramHANDLE, boolean paramBoolean) {
    String str;
    WinNT.HANDLE hANDLE;
    if (!(((hANDLE = Kernel32.INSTANCE.CreateFile(paramPath.toString(), 128, 7, null, 3, 35651584, null)) != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE)) ? 1 : 0)) {
      str = "DESKTOP_NAMESPACE_UNTRUSTED";
      throw new IllegalStateException(str.toString());
    } 
    try {
      validateHandle((WinNT.HANDLE)str, paramBoolean);
      verifyIdentity(paramHANDLE, (WinNT.HANDLE)str);
      return;
    } finally {
      Kernel32.INSTANCE.CloseHandle((WinNT.HANDLE)str);
    } 
  }
  
  private static void verifyIdentity(WinNT.HANDLE paramHANDLE1, WinNT.HANDLE paramHANDLE2) {
    // Byte code:
    //   0: new com/sun/jna/Memory
    //   3: dup
    //   4: ldc2_w 24
    //   7: invokespecial <init> : (J)V
    //   10: astore_2
    //   11: new com/sun/jna/Memory
    //   14: dup
    //   15: ldc2_w 24
    //   18: invokespecial <init> : (J)V
    //   21: astore_3
    //   22: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   25: aload_0
    //   26: bipush #18
    //   28: aload_2
    //   29: checkcast com/sun/jna/Pointer
    //   32: new com/sun/jna/platform/win32/WinDef$DWORD
    //   35: dup
    //   36: ldc2_w 24
    //   39: invokespecial <init> : (J)V
    //   42: invokeinterface GetFileInformationByHandleEx : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;ILcom/sun/jna/Pointer;Lcom/sun/jna/platform/win32/WinDef$DWORD;)Z
    //   47: ifne -> 65
    //   50: ldc 'DESKTOP_NAMESPACE_UNTRUSTED'
    //   52: astore_0
    //   53: new java/lang/IllegalStateException
    //   56: dup
    //   57: aload_0
    //   58: invokevirtual toString : ()Ljava/lang/String;
    //   61: invokespecial <init> : (Ljava/lang/String;)V
    //   64: athrow
    //   65: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   68: aload_1
    //   69: bipush #18
    //   71: aload_3
    //   72: checkcast com/sun/jna/Pointer
    //   75: new com/sun/jna/platform/win32/WinDef$DWORD
    //   78: dup
    //   79: ldc2_w 24
    //   82: invokespecial <init> : (J)V
    //   85: invokeinterface GetFileInformationByHandleEx : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;ILcom/sun/jna/Pointer;Lcom/sun/jna/platform/win32/WinDef$DWORD;)Z
    //   90: ifne -> 108
    //   93: ldc 'DESKTOP_NAMESPACE_UNTRUSTED'
    //   95: astore_0
    //   96: new java/lang/IllegalStateException
    //   99: dup
    //   100: aload_0
    //   101: invokevirtual toString : ()Ljava/lang/String;
    //   104: invokespecial <init> : (Ljava/lang/String;)V
    //   107: athrow
    //   108: lconst_0
    //   109: ldc2_w 24
    //   112: invokestatic until : (JJ)Lkotlin/ranges/LongRange;
    //   115: checkcast java/lang/Iterable
    //   118: dup
    //   119: astore_0
    //   120: instanceof java/util/Collection
    //   123: ifeq -> 138
    //   126: aload_0
    //   127: checkcast java/util/Collection
    //   130: invokeinterface isEmpty : ()Z
    //   135: ifne -> 193
    //   138: aload_0
    //   139: invokeinterface iterator : ()Ljava/util/Iterator;
    //   144: astore_0
    //   145: aload_0
    //   146: invokeinterface hasNext : ()Z
    //   151: ifeq -> 193
    //   154: aload_0
    //   155: checkcast kotlin/collections/LongIterator
    //   158: invokevirtual nextLong : ()J
    //   161: dup2
    //   162: lstore #7
    //   164: lstore #9
    //   166: aload_2
    //   167: lload #9
    //   169: invokevirtual getByte : (J)B
    //   172: aload_3
    //   173: lload #9
    //   175: invokevirtual getByte : (J)B
    //   178: if_icmpne -> 185
    //   181: iconst_1
    //   182: goto -> 186
    //   185: iconst_0
    //   186: ifne -> 145
    //   189: iconst_0
    //   190: goto -> 194
    //   193: iconst_1
    //   194: ifne -> 212
    //   197: ldc 'DESKTOP_NAMESPACE_UNTRUSTED'
    //   199: astore_0
    //   200: new java/lang/IllegalArgumentException
    //   203: dup
    //   204: aload_0
    //   205: invokevirtual toString : ()Ljava/lang/String;
    //   208: invokespecial <init> : (Ljava/lang/String;)V
    //   211: athrow
    //   212: aload_3
    //   213: invokevirtual clear : ()V
    //   216: aload_3
    //   217: invokevirtual close : ()V
    //   220: aload_2
    //   221: invokevirtual clear : ()V
    //   224: aload_2
    //   225: invokevirtual close : ()V
    //   228: return
    //   229: astore_0
    //   230: aload_3
    //   231: invokevirtual clear : ()V
    //   234: aload_3
    //   235: invokevirtual close : ()V
    //   238: aload_2
    //   239: invokevirtual clear : ()V
    //   242: aload_2
    //   243: invokevirtual close : ()V
    //   246: aload_0
    //   247: athrow
    // Exception table:
    //   from	to	target	type
    //   22	212	229	finally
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
  
  private static void interrupted() {
    if (Thread.currentThread().isInterrupted())
      throw new CancellationException("DESKTOP_TRANSACTION_CANCELLED"); 
  }
  
  private static final Memory openRelative$allocate(ArrayList<Memory> paramArrayList, long paramLong) {
    Memory memory1 = new Memory(paramLong);
    Memory memory2 = memory1;
    paramArrayList.add(memory2);
    memory2.clear();
    return memory1;
  }
  
  private static final Function createRelative_delegate$lambda$0() {
    return NativeLibrary.getInstance("ntdll").getFunction("NtCreateFile", 63);
  }
  
  private static final Object withLock$lambda$0(DesktopTransactionRank paramDesktopTransactionRank, Path paramPath, Function0 paramFunction0) {
    // Byte code:
    //   0: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   3: invokevirtual get : ()Ljava/lang/Object;
    //   6: checkcast com/aibrowser/desktop/storage/DesktopTransactionRank
    //   9: dup
    //   10: astore_3
    //   11: ifnull -> 25
    //   14: aload_0
    //   15: invokevirtual ordinal : ()I
    //   18: aload_3
    //   19: invokevirtual ordinal : ()I
    //   22: if_icmple -> 29
    //   25: iconst_1
    //   26: goto -> 30
    //   29: iconst_0
    //   30: ifne -> 48
    //   33: ldc 'DESKTOP_TRANSACTION_ORDER'
    //   35: astore_1
    //   36: new java/lang/IllegalStateException
    //   39: dup
    //   40: aload_1
    //   41: invokevirtual toString : ()Ljava/lang/String;
    //   44: invokespecial <init> : (Ljava/lang/String;)V
    //   47: athrow
    //   48: invokestatic interrupted : ()V
    //   51: aload_1
    //   52: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   57: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   62: astore #4
    //   64: aload_1
    //   65: dup
    //   66: astore #6
    //   68: invokeinterface isAbsolute : ()Z
    //   73: ifeq -> 105
    //   76: aload #6
    //   78: dup
    //   79: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   84: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   87: ifeq -> 105
    //   90: aload #6
    //   92: invokeinterface getNameCount : ()I
    //   97: iconst_2
    //   98: if_icmplt -> 105
    //   101: iconst_1
    //   102: goto -> 106
    //   105: iconst_0
    //   106: ifne -> 126
    //   109: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   111: astore #8
    //   113: new java/lang/IllegalArgumentException
    //   116: dup
    //   117: aload #8
    //   119: invokevirtual toString : ()Ljava/lang/String;
    //   122: invokespecial <init> : (Ljava/lang/String;)V
    //   125: athrow
    //   126: ldc 'os.name'
    //   128: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   131: dup
    //   132: ldc 'getProperty(...)'
    //   134: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   137: ldc 'Windows'
    //   139: iconst_1
    //   140: invokestatic startsWith : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   143: ifeq -> 413
    //   146: getstatic com/sun/jna/Native.POINTER_SIZE : I
    //   149: bipush #8
    //   151: if_icmpne -> 165
    //   154: getstatic com/sun/jna/Native.WCHAR_SIZE : I
    //   157: iconst_2
    //   158: if_icmpne -> 165
    //   161: iconst_1
    //   162: goto -> 166
    //   165: iconst_0
    //   166: ifne -> 186
    //   169: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   171: astore #8
    //   173: new java/lang/IllegalStateException
    //   176: dup
    //   177: aload #8
    //   179: invokevirtual toString : ()Ljava/lang/String;
    //   182: invokespecial <init> : (Ljava/lang/String;)V
    //   185: athrow
    //   186: aload #6
    //   188: invokeinterface getRoot : ()Ljava/nio/file/Path;
    //   193: invokevirtual toString : ()Ljava/lang/String;
    //   196: dup
    //   197: astore #7
    //   199: invokevirtual length : ()I
    //   202: iconst_3
    //   203: if_icmpne -> 269
    //   206: aload #7
    //   208: iconst_0
    //   209: invokevirtual charAt : (I)C
    //   212: invokestatic toUpperCase : (C)C
    //   215: istore #8
    //   217: bipush #65
    //   219: iload #8
    //   221: if_icmpgt -> 239
    //   224: iload #8
    //   226: bipush #91
    //   228: if_icmpge -> 235
    //   231: iconst_1
    //   232: goto -> 240
    //   235: iconst_0
    //   236: goto -> 240
    //   239: iconst_0
    //   240: ifeq -> 269
    //   243: aload #7
    //   245: iconst_1
    //   246: invokevirtual charAt : (I)C
    //   249: bipush #58
    //   251: if_icmpne -> 269
    //   254: aload #7
    //   256: iconst_2
    //   257: invokevirtual charAt : (I)C
    //   260: bipush #92
    //   262: if_icmpne -> 269
    //   265: iconst_1
    //   266: goto -> 270
    //   269: iconst_0
    //   270: ifne -> 290
    //   273: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   275: astore #4
    //   277: new java/lang/IllegalArgumentException
    //   280: dup
    //   281: aload #4
    //   283: invokevirtual toString : ()Ljava/lang/String;
    //   286: invokespecial <init> : (Ljava/lang/String;)V
    //   289: athrow
    //   290: iconst_3
    //   291: anewarray java/lang/Integer
    //   294: dup
    //   295: astore #8
    //   297: iconst_0
    //   298: iconst_2
    //   299: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   302: aastore
    //   303: aload #8
    //   305: iconst_1
    //   306: iconst_3
    //   307: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   310: aastore
    //   311: aload #8
    //   313: iconst_2
    //   314: bipush #6
    //   316: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   319: aastore
    //   320: aload #8
    //   322: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   325: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   328: aload #7
    //   330: invokeinterface GetDriveType : (Ljava/lang/String;)I
    //   335: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   338: invokeinterface contains : (Ljava/lang/Object;)Z
    //   343: ifne -> 363
    //   346: ldc 'DESKTOP_NAMESPACE_UNSUPPORTED'
    //   348: astore #4
    //   350: new java/lang/IllegalArgumentException
    //   353: dup
    //   354: aload #4
    //   356: invokevirtual toString : ()Ljava/lang/String;
    //   359: invokespecial <init> : (Ljava/lang/String;)V
    //   362: athrow
    //   363: aload #6
    //   365: checkcast java/lang/Iterable
    //   368: dup
    //   369: astore #8
    //   371: invokeinterface iterator : ()Ljava/util/Iterator;
    //   376: astore #9
    //   378: aload #9
    //   380: invokeinterface hasNext : ()Z
    //   385: ifeq -> 413
    //   388: aload #9
    //   390: invokeinterface next : ()Ljava/lang/Object;
    //   395: dup
    //   396: astore #10
    //   398: checkcast java/nio/file/Path
    //   401: dup
    //   402: astore #11
    //   404: invokevirtual toString : ()Ljava/lang/String;
    //   407: invokestatic requireDesktopWindowsLeaf : (Ljava/lang/String;)V
    //   410: goto -> 378
    //   413: aload #4
    //   415: dup
    //   416: invokeinterface getFileName : ()Ljava/nio/file/Path;
    //   421: <illegal opcode> makeConcatWithConstants : (Ljava/nio/file/Path;)Ljava/lang/String;
    //   426: invokeinterface resolveSibling : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   431: astore_1
    //   432: new java/util/ArrayList
    //   435: dup
    //   436: invokespecial <init> : ()V
    //   439: astore #5
    //   441: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   444: aload_0
    //   445: invokevirtual set : (Ljava/lang/Object;)V
    //   448: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.INSTANCE : Lcom/aibrowser/desktop/storage/DesktopFileTransactions;
    //   451: astore #6
    //   453: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   456: pop
    //   457: aload #6
    //   459: dup
    //   460: astore_0
    //   461: aload #4
    //   463: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   466: aload #4
    //   468: aload_1
    //   469: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   472: aload_1
    //   473: aload #5
    //   475: checkcast java/util/List
    //   478: astore #8
    //   480: astore #7
    //   482: astore_0
    //   483: astore #6
    //   485: ldc 'os.name'
    //   487: invokestatic getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   490: dup
    //   491: ldc 'getProperty(...)'
    //   493: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   496: ldc 'Windows'
    //   498: iconst_1
    //   499: invokestatic startsWith : (Ljava/lang/String;Ljava/lang/String;Z)Z
    //   502: istore #4
    //   504: aload_0
    //   505: invokeinterface getRoot : ()Ljava/nio/file/Path;
    //   510: astore #9
    //   512: iload #4
    //   514: ifeq -> 628
    //   517: aload #6
    //   519: aload #9
    //   521: dup
    //   522: astore #11
    //   524: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   527: aload #11
    //   529: iconst_1
    //   530: aload #8
    //   532: astore #12
    //   534: istore #10
    //   536: astore #11
    //   538: astore #10
    //   540: invokestatic interrupted : ()V
    //   543: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   546: aload #11
    //   548: invokevirtual toString : ()Ljava/lang/String;
    //   551: ldc -2147483648
    //   553: iconst_1
    //   554: aconst_null
    //   555: iconst_3
    //   556: ldc 35651584
    //   558: aconst_null
    //   559: invokeinterface CreateFile : (Ljava/lang/String;IILcom/sun/jna/platform/win32/WinBase$SECURITY_ATTRIBUTES;IILcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   564: dup
    //   565: astore #10
    //   567: ifnull -> 585
    //   570: aload #10
    //   572: getstatic com/sun/jna/platform/win32/WinBase.INVALID_HANDLE_VALUE : Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   575: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   578: ifne -> 585
    //   581: iconst_1
    //   582: goto -> 586
    //   585: iconst_0
    //   586: ifne -> 604
    //   589: ldc 'DESKTOP_NAMESPACE_UNAVAILABLE'
    //   591: astore_0
    //   592: new java/lang/IllegalStateException
    //   595: dup
    //   596: aload_0
    //   597: invokevirtual toString : ()Ljava/lang/String;
    //   600: invokespecial <init> : (Ljava/lang/String;)V
    //   603: athrow
    //   604: aload #12
    //   606: checkcast java/util/Collection
    //   609: aload #10
    //   611: invokeinterface add : (Ljava/lang/Object;)Z
    //   616: pop
    //   617: aload #10
    //   619: iconst_1
    //   620: invokestatic validateHandle : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;Z)V
    //   623: aload #10
    //   625: goto -> 629
    //   628: aconst_null
    //   629: astore #10
    //   631: aload #9
    //   633: aload_0
    //   634: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   639: invokeinterface relativize : (Ljava/nio/file/Path;)Ljava/nio/file/Path;
    //   644: invokeinterface iterator : ()Ljava/util/Iterator;
    //   649: dup
    //   650: ldc 'iterator(...)'
    //   652: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   655: astore #11
    //   657: aload #11
    //   659: invokeinterface hasNext : ()Z
    //   664: ifeq -> 864
    //   667: aload #11
    //   669: invokeinterface next : ()Ljava/lang/Object;
    //   674: checkcast java/nio/file/Path
    //   677: astore_0
    //   678: aload #9
    //   680: aload_0
    //   681: invokeinterface resolve : (Ljava/nio/file/Path;)Ljava/nio/file/Path;
    //   686: astore #9
    //   688: iload #4
    //   690: ifeq -> 720
    //   693: aload #6
    //   695: aload #10
    //   697: dup
    //   698: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   701: aload #9
    //   703: dup
    //   704: astore_0
    //   705: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   708: aload_0
    //   709: iconst_1
    //   710: aload #8
    //   712: invokespecial pinChild : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;Ljava/nio/file/Path;ZLjava/util/List;)Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   715: astore #10
    //   717: goto -> 748
    //   720: aload #9
    //   722: dup
    //   723: astore_0
    //   724: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   727: aload_0
    //   728: invokestatic attributes : (Ljava/nio/file/Path;)Ljava/nio/file/attribute/BasicFileAttributes;
    //   731: ifnonnull -> 748
    //   734: aload #9
    //   736: iconst_0
    //   737: anewarray java/nio/file/attribute/FileAttribute
    //   740: invokestatic createDirectory : (Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;
    //   743: pop
    //   744: goto -> 748
    //   747: pop
    //   748: aload #9
    //   750: dup
    //   751: astore_0
    //   752: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   755: aload_0
    //   756: invokestatic attributes : (Ljava/nio/file/Path;)Ljava/nio/file/attribute/BasicFileAttributes;
    //   759: dup
    //   760: ifnonnull -> 779
    //   763: pop
    //   764: ldc 'Required value was null.'
    //   766: astore_0
    //   767: new java/lang/IllegalArgumentException
    //   770: dup
    //   771: aload_0
    //   772: invokevirtual toString : ()Ljava/lang/String;
    //   775: invokespecial <init> : (Ljava/lang/String;)V
    //   778: athrow
    //   779: dup
    //   780: astore_0
    //   781: invokeinterface isDirectory : ()Z
    //   786: ifeq -> 811
    //   789: aload_0
    //   790: invokeinterface isSymbolicLink : ()Z
    //   795: ifne -> 811
    //   798: aload_0
    //   799: invokeinterface isOther : ()Z
    //   804: ifne -> 811
    //   807: iconst_1
    //   808: goto -> 812
    //   811: iconst_0
    //   812: ifne -> 830
    //   815: ldc 'Failed requirement.'
    //   817: astore_0
    //   818: new java/lang/IllegalArgumentException
    //   821: dup
    //   822: aload_0
    //   823: invokevirtual toString : ()Ljava/lang/String;
    //   826: invokespecial <init> : (Ljava/lang/String;)V
    //   829: athrow
    //   830: aload #9
    //   832: iconst_0
    //   833: anewarray java/nio/file/LinkOption
    //   836: invokeinterface toRealPath : ([Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;
    //   841: aload #9
    //   843: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   846: ifne -> 657
    //   849: ldc 'Failed requirement.'
    //   851: astore_0
    //   852: new java/lang/IllegalArgumentException
    //   855: dup
    //   856: aload_0
    //   857: invokevirtual toString : ()Ljava/lang/String;
    //   860: invokespecial <init> : (Ljava/lang/String;)V
    //   863: athrow
    //   864: iload #4
    //   866: ifeq -> 886
    //   869: aload #6
    //   871: aload #10
    //   873: dup
    //   874: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   877: aload #7
    //   879: iconst_0
    //   880: aload #8
    //   882: invokespecial pinChild : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;Ljava/nio/file/Path;ZLjava/util/List;)Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   885: pop
    //   886: aload_1
    //   887: aload_2
    //   888: invokestatic operateLocked : (Ljava/nio/file/Path;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    //   891: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   894: astore_0
    //   895: goto -> 911
    //   898: astore_1
    //   899: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   902: pop
    //   903: aload_1
    //   904: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   907: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   910: astore_0
    //   911: aload_0
    //   912: dup
    //   913: astore_0
    //   914: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   917: dup
    //   918: astore #6
    //   920: instanceof java/nio/channels/FileLockInterruptionException
    //   923: ifne -> 934
    //   926: aload #6
    //   928: instanceof java/nio/channels/ClosedByInterruptException
    //   931: ifeq -> 944
    //   934: new java/util/concurrent/CancellationException
    //   937: dup
    //   938: ldc 'DESKTOP_TRANSACTION_CANCELLED'
    //   940: invokespecial <init> : (Ljava/lang/String;)V
    //   943: athrow
    //   944: aload_0
    //   945: dup
    //   946: astore_0
    //   947: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   950: aload_0
    //   951: astore_0
    //   952: aload #5
    //   954: checkcast java/util/List
    //   957: invokestatic asReversedMutable : (Ljava/util/List;)Ljava/util/List;
    //   960: checkcast java/lang/Iterable
    //   963: dup
    //   964: astore #6
    //   966: invokeinterface iterator : ()Ljava/util/Iterator;
    //   971: astore_1
    //   972: aload_1
    //   973: invokeinterface hasNext : ()Z
    //   978: ifeq -> 1008
    //   981: aload_1
    //   982: invokeinterface next : ()Ljava/lang/Object;
    //   987: dup
    //   988: astore_2
    //   989: checkcast com/sun/jna/platform/win32/WinNT$HANDLE
    //   992: astore #4
    //   994: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   997: aload #4
    //   999: invokeinterface CloseHandle : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z
    //   1004: pop
    //   1005: goto -> 972
    //   1008: aload_3
    //   1009: dup
    //   1010: ifnonnull -> 1023
    //   1013: pop
    //   1014: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   1017: invokevirtual remove : ()V
    //   1020: goto -> 1114
    //   1023: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   1026: swap
    //   1027: invokevirtual set : (Ljava/lang/Object;)V
    //   1030: goto -> 1114
    //   1033: astore #6
    //   1035: aload #5
    //   1037: checkcast java/util/List
    //   1040: invokestatic asReversedMutable : (Ljava/util/List;)Ljava/util/List;
    //   1043: checkcast java/lang/Iterable
    //   1046: dup
    //   1047: astore_0
    //   1048: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1053: astore_2
    //   1054: aload_2
    //   1055: invokeinterface hasNext : ()Z
    //   1060: ifeq -> 1089
    //   1063: aload_2
    //   1064: invokeinterface next : ()Ljava/lang/Object;
    //   1069: dup
    //   1070: astore #4
    //   1072: checkcast com/sun/jna/platform/win32/WinNT$HANDLE
    //   1075: astore_0
    //   1076: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   1079: aload_0
    //   1080: invokeinterface CloseHandle : (Lcom/sun/jna/platform/win32/WinNT$HANDLE;)Z
    //   1085: pop
    //   1086: goto -> 1054
    //   1089: aload_3
    //   1090: dup
    //   1091: ifnonnull -> 1104
    //   1094: pop
    //   1095: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   1098: invokevirtual remove : ()V
    //   1101: goto -> 1111
    //   1104: getstatic com/aibrowser/desktop/storage/DesktopFileTransactions.heldRank : Ljava/lang/ThreadLocal;
    //   1107: swap
    //   1108: invokevirtual set : (Ljava/lang/Object;)V
    //   1111: aload #6
    //   1113: athrow
    //   1114: aload_0
    //   1115: areturn
    // Exception table:
    //   from	to	target	type
    //   448	952	1033	finally
    //   453	895	898	java/lang/Throwable
    //   734	744	747	java/nio/file/FileAlreadyExistsException
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\storage\DesktopFileTransactions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */