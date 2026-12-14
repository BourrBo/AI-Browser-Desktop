package com.aibrowser.desktop.security;

import com.aibrowser.desktop.storage.DesktopFileTransactionsKt;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.io.Closeable;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\002\b\006\n\002\020\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\020\022\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\026\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\020J\030\020\022\032\0020\0162\006\020\023\032\0020\0242\006\020\025\032\0020\005H\002J\020\020\026\032\0020\0272\006\020\030\032\0020\020H\002J\020\020\031\032\0020\0272\006\020\023\032\0020\024H\002J\020\020\032\032\0020\0332\006\020\030\032\0020\020H\002J\b\020\034\032\0020\016H\002R\016\020\004\032\0020\005XT¢\006\002\n\000R#\020\006\032\n \b*\004\030\0010\0070\0078BX\002¢\006\f\n\004\b\013\020\f\032\004\b\t\020\nÊ\001\f\b\036\022\b\b\037\022\004\b\003\020\002¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsFilePublication;", "", "<init>", "()V", "FAILURE", "", "rename", "Lcom/sun/jna/Function;", "kotlin.jvm.PlatformType", "getRename", "()Lcom/sun/jna/Function;", "rename$delegate", "Lkotlin/Lazy;", "replaceSibling", "", "source", "Ljava/nio/file/Path;", "target", "renameSibling", "handle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "leaf", "pathIdentity", "", "path", "identity", "regular", "Ljava/nio/file/attribute/BasicFileAttributes;", "interrupted", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWindowsFilePublication {
  public static final DesktopWindowsFilePublication INSTANCE = new DesktopWindowsFilePublication();
  
  private static final Lazy rename$delegate = LazyKt.lazy(DesktopWindowsFilePublication::rename_delegate$lambda$0);
  
  public final void replaceSibling(Path paramPath1, Path paramPath2) {
    Intrinsics.checkNotNullParameter(paramPath1, "source");
    Intrinsics.checkNotNullParameter(paramPath2, "target");
    Object object2 = this;
    try {
      object2 = object2;
      interrupted();
      if (!((Native.POINTER_SIZE == 8 && Native.WCHAR_SIZE == 2) ? 1 : 0)) {
        String str = "DESKTOP_PUBLICATION_FAILED";
        throw new IllegalStateException(str.toString());
      } 
      if (!((Intrinsics.areEqual(paramPath1, paramPath1.toAbsolutePath().normalize()) && Intrinsics.areEqual(paramPath2, paramPath2.toAbsolutePath().normalize())) ? 1 : 0)) {
        String str = "DESKTOP_PUBLICATION_FAILED";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((paramPath1.getNameCount() >= 2 && Intrinsics.areEqual(paramPath1.getParent(), paramPath2.getParent()) && !Intrinsics.areEqual(paramPath1, paramPath2)) ? 1 : 0)) {
        String str = "DESKTOP_PUBLICATION_FAILED";
        throw new IllegalArgumentException(str.toString());
      } 
      DesktopFileTransactionsKt.requireDesktopWindowsLeaf(paramPath1.getFileName().toString());
      String str1;
      DesktopFileTransactionsKt.requireDesktopWindowsLeaf(null = str1 = paramPath2.getFileName().toString());
      String str2 = str1;
      regular(paramPath1);
      try {
        regular(paramPath2);
      } catch (NoSuchFileException noSuchFileException) {}
      byte[] arrayOfByte = object2.pathIdentity(paramPath1);
      try {
        WinNT.HANDLE hANDLE;
        if (!(((hANDLE = Kernel32.INSTANCE.CreateFile(paramPath1.toString(), 1073807488, 1, null, 3, 2097152, null)) != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE)) ? 1 : 0)) {
          String str = "DESKTOP_PUBLICATION_FAILED";
          throw new IllegalStateException(str.toString());
        } 
        try {
          byte[] arrayOfByte3 = identity(hANDLE);
          try {
            if (!Arrays.equals(arrayOfByte, arrayOfByte3)) {
              String str3 = "DESKTOP_PUBLICATION_FAILED";
              throw new IllegalArgumentException(str3.toString());
            } 
          } finally {
            ArraysKt.fill$default(arrayOfByte3, (byte)0, 0, 0, 6, null);
          } 
          if (!Kernel32.INSTANCE.FlushFileBuffers(hANDLE)) {
            String str3 = "DESKTOP_PUBLICATION_FAILED";
            throw new IllegalStateException(str3.toString());
          } 
          interrupted();
          String str = str2;
          null = hANDLE;
          DesktopWindowsFilePublication desktopWindowsFilePublication = (DesktopWindowsFilePublication)object2;
          Intrinsics.checkNotNullExpressionValue(str.getBytes(Charsets.UTF_16LE), "getBytes(...)");
          byte[] arrayOfByte2 = str.getBytes(Charsets.UTF_16LE);
          Memory memory1 = new Memory((20 + arrayOfByte2.length + 2 + 7 & 0xFFFFFFF8));
          Memory memory2 = new Memory(16L);
          try {
            memory1.clear();
            memory2.clear();
            memory1.setByte(0L, (byte)1);
            memory1.setInt(16L, arrayOfByte2.length);
            memory1.write(20L, arrayOfByte2, 0, arrayOfByte2.length);
            Object[] arrayOfObject;
            (arrayOfObject = new Object[5])[0] = null;
            arrayOfObject[1] = memory2;
            arrayOfObject[2] = memory1;
            arrayOfObject[3] = Integer.valueOf((int)memory1.size());
            arrayOfObject[4] = Integer.valueOf(10);
            int i;
            Lazy lazy;
            if (!(((i = ((Function)(lazy = rename$delegate).getValue()).invokeInt(arrayOfObject)) == 0 && memory2.getInt(0L) == 0) ? 1 : 0)) {
              String str3 = "DESKTOP_PUBLICATION_FAILED";
              throw new IllegalStateException(str3.toString());
            } 
          } finally {
            memory2.clear();
            memory2.close();
            memory1.clear();
            memory1.close();
            ArraysKt.fill$default(arrayOfByte2, (byte)0, 0, 0, 6, null);
          } 
          regular(paramPath2);
          byte[] arrayOfByte1 = object2.pathIdentity(paramPath2);
          try {
            if (!Arrays.equals(arrayOfByte, arrayOfByte1)) {
              String str3 = "DESKTOP_PUBLICATION_FAILED";
              throw new IllegalArgumentException(str3.toString());
            } 
          } finally {
            ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
          } 
          LinkOption[] arrayOfLinkOption;
          (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
          if (!(!Files.exists(paramPath1, arrayOfLinkOption) ? 1 : 0)) {
            String str3 = "DESKTOP_PUBLICATION_FAILED";
            throw new IllegalArgumentException(str3.toString());
          } 
          if (!Kernel32.INSTANCE.FlushFileBuffers(hANDLE)) {
            String str3 = "DESKTOP_PUBLICATION_FAILED";
            throw new IllegalStateException(str3.toString());
          } 
        } finally {
          Kernel32.INSTANCE.CloseHandle(hANDLE);
        } 
      } finally {
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
      } 
      Object object = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1;
    if (object2 = Result.exceptionOrNull-impl(object1 = object2) instanceof CancellationException)
      throw object2; 
    if (object2 instanceof Exception)
      throw new IllegalStateException("DESKTOP_PUBLICATION_FAILED"); 
    ResultKt.throwOnFailure(object2 = object1);
  }
  
  private final byte[] pathIdentity(Path paramPath) {
    WinNT.HANDLE hANDLE;
    if (!(((hANDLE = Kernel32.INSTANCE.CreateFile(paramPath.toString(), 128, 7, null, 3, 35651584, null)) != null && !Intrinsics.areEqual(hANDLE, WinBase.INVALID_HANDLE_VALUE)) ? 1 : 0)) {
      String str = "DESKTOP_PUBLICATION_FAILED";
      throw new IllegalStateException(str.toString());
    } 
    try {
      byte[] arrayOfByte = identity(hANDLE);
    } finally {
      Kernel32.INSTANCE.CloseHandle(hANDLE);
    } 
    return (byte[])SYNTHETIC_LOCAL_VARIABLE_2;
  }
  
  private static byte[] identity(WinNT.HANDLE paramHANDLE) {
    WinBase.FILE_BASIC_INFO fILE_BASIC_INFO = new WinBase.FILE_BASIC_INFO();
    try {
      if (!Kernel32.INSTANCE.GetFileInformationByHandleEx(paramHANDLE, 0, fILE_BASIC_INFO.getPointer(), new WinDef.DWORD(fILE_BASIC_INFO.size()))) {
        String str = "DESKTOP_PUBLICATION_FAILED";
        throw new IllegalStateException(str.toString());
      } 
      fILE_BASIC_INFO.read();
      if (!(((fILE_BASIC_INFO.FileAttributes & 0x410) == 0) ? 1 : 0)) {
        String str = "DESKTOP_PUBLICATION_FAILED";
        throw new IllegalArgumentException(str.toString());
      } 
      Closeable closeable = (Closeable)new Memory(24L);
      WinNT.HANDLE hANDLE = null;
      try {
        Memory memory = (Memory)closeable;
        try {
          memory.clear();
          if (!Kernel32.INSTANCE.GetFileInformationByHandleEx(paramHANDLE, 18, (Pointer)memory, new WinDef.DWORD(24L))) {
            String str = "DESKTOP_PUBLICATION_FAILED";
            throw new IllegalStateException(str.toString());
          } 
          byte[] arrayOfByte = memory.getByteArray(0L, 24);
        } finally {
          memory.clear();
        } 
        WinNT.HANDLE hANDLE1 = paramHANDLE;
      } catch (Throwable throwable) {
        hANDLE = paramHANDLE = null;
        throw paramHANDLE;
      } finally {
        CloseableKt.closeFinally(closeable, (Throwable)hANDLE);
      } 
      Intrinsics.checkNotNullExpressionValue(hANDLE1, "use(...)");
      paramHANDLE = hANDLE1;
      return (byte[])paramHANDLE;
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
  
  private static BasicFileAttributes regular(Path paramPath) {
    String str;
    LinkOption[] arrayOfLinkOption;
    (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
    BasicFileAttributes basicFileAttributes;
    if (!(((basicFileAttributes = Files.<BasicFileAttributes>readAttributes(paramPath, (Class)BasicFileAttributes.class, arrayOfLinkOption)).isRegularFile() && !basicFileAttributes.isSymbolicLink() && !basicFileAttributes.isOther()) ? 1 : 0)) {
      str = "DESKTOP_PUBLICATION_FAILED";
      throw new IllegalArgumentException(str.toString());
    } 
    int i;
    if (!(((i = Kernel32.INSTANCE.GetFileAttributes(str.toString())) != -1 && (i & 0x400) == 0) ? 1 : 0)) {
      str = "DESKTOP_PUBLICATION_FAILED";
      throw new IllegalArgumentException(str.toString());
    } 
    Intrinsics.checkNotNull(basicFileAttributes);
    return basicFileAttributes;
  }
  
  private static void interrupted() {
    if (Thread.currentThread().isInterrupted())
      throw new CancellationException("DESKTOP_PUBLICATION_CANCELLED"); 
  }
  
  private static final Function rename_delegate$lambda$0() {
    return NativeLibrary.getInstance("ntdll").getFunction("NtSetInformationFile", 63);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsFilePublication.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */