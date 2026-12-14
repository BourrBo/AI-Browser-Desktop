package com.aibrowser.desktop.security;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.io.Closeable;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000@\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\007\n\002\030\002\n\002\b\004\n\002\020\b\n\000\n\002\020\002\n\000\n\002\020 \n\000\n\002\020\016\n\002\b\003\b\002\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\b\020\023\032\0020\024H\002J\b\020\025\032\0020\026H\026J\016\020\027\032\b\022\004\022\0020\0010\030H\026J\016\020\031\032\b\022\004\022\0020\0320\030H\026J\b\020\033\032\0020\026H\026J\b\020\034\032\0020\026H\026R\024\020\002\032\0020\003X\004¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\016\032\0020\017X\004¢\006\002\n\000R\024\020\020\032\0020\0078VX\004¢\006\006\032\004\b\021\020\022¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "path", "Ljava/nio/file/Path;", "handle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "deletable", "", "<init>", "(Ljava/nio/file/Path;Lcom/sun/jna/platform/win32/WinNT$HANDLE;Z)V", "getPath", "()Ljava/nio/file/Path;", "getHandle", "()Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "directory", "getDirectory", "()Z", "flags", "", "validate", "", "children", "", "childNames", "", "delete", "close", "AI Browser:desktop-app"})
final class Node implements DesktopResetNode {
  private final Path path;
  
  private final WinNT.HANDLE handle;
  
  private final boolean deletable;
  
  private final AtomicBoolean closed;
  
  public Node(Path paramPath, WinNT.HANDLE paramHANDLE, boolean paramBoolean) {
    this.path = paramPath;
    this.handle = paramHANDLE;
    this.deletable = paramBoolean;
    this.closed = new AtomicBoolean();
  }
  
  public final Path getPath() {
    return this.path;
  }
  
  public final WinNT.HANDLE getHandle() {
    return this.handle;
  }
  
  public final boolean getDirectory() {
    return ((flags() & 0x10) != 0);
  }
  
  private final int flags() {
    Pointer pointer;
    if (!(!this.closed.get() ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    WinBase.FILE_BASIC_INFO fILE_BASIC_INFO = new WinBase.FILE_BASIC_INFO();
    try {
      if (!Kernel32.INSTANCE.GetFileInformationByHandleEx(this.handle, 0, fILE_BASIC_INFO.getPointer(), new WinDef.DWORD(fILE_BASIC_INFO.size())))
        throw new IllegalStateException("Check failed."); 
      fILE_BASIC_INFO.read();
      return fILE_BASIC_INFO.FileAttributes;
    } finally {
      if (((pointer = pointer.getPointer() instanceof Memory) ? pointer : null) != null) {
        ((pointer = pointer.getPointer() instanceof Memory) ? pointer : null).close();
      } else {
        (pointer = pointer.getPointer() instanceof Memory) ? pointer : null;
      } 
    } 
  }
  
  public final void validate() {
    if (!(((flags() & 0x400) == 0) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    LinkOption[] arrayOfLinkOption;
    (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
    Node node;
    if (!((!(arrayOfLinkOption = Files.<BasicFileAttributes>readAttributes((node = this).path, BasicFileAttributes.class, arrayOfLinkOption)).isSymbolicLink() && !arrayOfLinkOption.isOther() && (arrayOfLinkOption.isDirectory() || arrayOfLinkOption.isRegularFile())) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
  }
  
  public final List<DesktopResetNode> children() {
    validate();
    if (!getDirectory()) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    ArrayList<Node> arrayList = new ArrayList();
    boolean bool = false;
    try {
      Node node;
      DirectoryStream<Path> directoryStream = Files.newDirectoryStream((node = this).path);
      Throwable throwable = null;
      try {
        DirectoryStream<Path> directoryStream1;
        Intrinsics.checkNotNull(directoryStream1 = directoryStream);
        Iterator<Path> iterator = (directoryStream1 = directoryStream1).iterator();
        while (iterator.hasNext()) {
          Path path = (Path)(path = (Path)iterator.next());
          arrayList.add(WindowsDesktopResetFileSystem.access$child(WindowsDesktopResetFileSystem.INSTANCE, this, path.getFileName().toString(), true));
        } 
      } catch (Throwable throwable2) {
        Throwable throwable1 = null;
        throw throwable1;
      } finally {
        CloseableKt.closeFinally(directoryStream, throwable);
      } 
      validate();
      return (List)arrayList;
    } finally {
      if (!bool)
        WindowsDesktopResetFileSystem.access$closeNodes(WindowsDesktopResetFileSystem.INSTANCE, arrayList); 
    } 
  }
  
  public final List<String> childNames() {
    validate();
    if (!getDirectory()) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Node node;
    DirectoryStream<Path> directoryStream = Files.newDirectoryStream((node = this).path);
    Throwable throwable = null;
    try {
      DirectoryStream<Path> directoryStream1;
      Intrinsics.checkNotNull(directoryStream1 = directoryStream);
      DirectoryStream<Path> directoryStream2 = directoryStream1 = directoryStream1;
      ArrayList<String> arrayList1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(directoryStream1, 10));
      for (Path path : directoryStream2) {
        path = path;
        ArrayList<String> arrayList2 = arrayList1;
        arrayList2.add(path.getFileName().toString());
      } 
      arrayList1 = arrayList1;
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      CloseableKt.closeFinally(directoryStream, throwable);
    } 
    ArrayList<String> arrayList = arrayList1;
    validate();
    return arrayList;
  }
  
  public final void delete() {
    if (!this.deletable) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    validate();
    Closeable closeable = (Closeable)new Memory(4L);
    Throwable throwable = null;
    try {
      Memory memory;
      (memory = (Memory)closeable).clear();
      memory.setByte(0L, (byte)1);
      if (!Kernel32.INSTANCE.SetFileInformationByHandle(this.handle, 4, (Pointer)memory, new WinDef.DWORD(4L))) {
        String str = "RESET_DELETE_FAILED";
        throw new IllegalStateException(str.toString());
      } 
      return;
    } catch (Throwable throwable2) {
      Throwable throwable1 = null;
      throw throwable1;
    } finally {
      CloseableKt.closeFinally(closeable, throwable);
    } 
  }
  
  public final void close() {
    if (this.closed.compareAndSet(false, true) && !Kernel32.INSTANCE.CloseHandle(this.handle))
      throw new IllegalStateException("Check failed."); 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\WindowsDesktopResetFileSystem$Node.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */