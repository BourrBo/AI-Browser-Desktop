package com.aibrowser.desktop.security;

import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\022\n\002\b\004\n\002\020\013\n\000\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\030\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\tH\026J \020\n\032\0020\0052\006\020\013\032\0020\0072\006\020\f\032\0020\0072\006\020\r\032\0020\016H\026Ê\001\f\b\020\022\b\b\021\022\004\b\003\020\002¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/security/DefaultDesktopAppLockFileIo;", "Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;", "<init>", "()V", "writeAndForce", "", "temporary", "Ljava/nio/file/Path;", "bytes", "", "move", "source", "target", "atomic", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DefaultDesktopAppLockFileIo implements DesktopAppLockFileIo {
  public static final DefaultDesktopAppLockFileIo INSTANCE = new DefaultDesktopAppLockFileIo();
  
  public final void writeAndForce(Path paramPath, byte[] paramArrayOfbyte) {
    Intrinsics.checkNotNullParameter(paramPath, "temporary");
    Intrinsics.checkNotNullParameter(paramArrayOfbyte, "bytes");
    OpenOption[] arrayOfOpenOption;
    (arrayOfOpenOption = new OpenOption[2])[0] = StandardOpenOption.WRITE;
    arrayOfOpenOption[1] = LinkOption.NOFOLLOW_LINKS;
    FileChannel fileChannel = FileChannel.open(paramPath, arrayOfOpenOption);
    byte[] arrayOfByte = null;
    try {
      FileChannel fileChannel1 = fileChannel;
      ByteBuffer byteBuffer = ByteBuffer.wrap(paramArrayOfbyte);
      while (byteBuffer.hasRemaining())
        fileChannel1.write(byteBuffer); 
      fileChannel1.force(true);
      return;
    } catch (Throwable throwable) {
      arrayOfByte = paramArrayOfbyte = null;
      throw paramArrayOfbyte;
    } finally {
      CloseableKt.closeFinally(fileChannel, (Throwable)arrayOfByte);
    } 
  }
  
  public final void move(Path paramPath1, Path paramPath2, boolean paramBoolean) {
    Intrinsics.checkNotNullParameter(paramPath1, "source");
    Intrinsics.checkNotNullParameter(paramPath2, "target");
    Intrinsics.checkNotNullExpressionValue(System.getProperty("os.name"), "getProperty(...)");
    if (StringsKt.startsWith(System.getProperty("os.name"), "Windows", true)) {
      DesktopWindowsFilePublication.INSTANCE.replaceSibling(paramPath1, paramPath2);
      return;
    } 
    if (paramBoolean) {
      (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.ATOMIC_MOVE;
      arrayOfCopyOption[1] = StandardCopyOption.REPLACE_EXISTING;
      Files.move(paramPath1, paramPath2, arrayOfCopyOption);
      return;
    } 
    CopyOption[] arrayOfCopyOption;
    (arrayOfCopyOption = new CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING;
    Files.move((Path)arrayOfCopyOption, paramPath2, arrayOfCopyOption);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DefaultDesktopAppLockFileIo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */