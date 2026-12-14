package com.aibrowser.desktop.security;

import java.nio.file.Path;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\022\n\002\b\004\n\002\020\013\n\000\b`\030\0002\0020\001J\030\020\002\032\0020\0032\006\020\004\032\0020\0052\006\020\006\032\0020\007H&J \020\b\032\0020\0032\006\020\t\032\0020\0052\006\020\n\032\0020\0052\006\020\013\032\0020\fH&¨\006\rÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockFileIo;", "", "writeAndForce", "", "temporary", "Ljava/nio/file/Path;", "bytes", "", "move", "source", "target", "atomic", "", "AI Browser:desktop-app"})
public interface DesktopAppLockFileIo {
  void writeAndForce(Path paramPath, byte[] paramArrayOfbyte);
  
  void move(Path paramPath1, Path paramPath2, boolean paramBoolean);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockFileIo.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */