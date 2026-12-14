package com.aibrowser.desktop.security;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000-\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\020 \n\002\020\016\n\002\b\004\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\003*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026J\017\020\004\032\b\022\004\022\0020\0060\005H\001J\017\020\007\032\b\022\004\022\0020\0010\005H\001J\t\020\b\032\0020\003H\001J\t\020\t\032\0020\003H\001R\022\020\n\032\0020\013X\005¢\006\006\032\004\b\f\020\rR\022\020\016\032\0020\017X\005¢\006\006\032\004\b\020\020\021¨\006\022"}, d2 = {"com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$openRoot$opened$1", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "close", "", "childNames", "", "", "children", "delete", "validate", "directory", "", "getDirectory", "()Z", "path", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;", "AI Browser:desktop-app"})
public final class WindowsDesktopResetFileSystem$openRoot$opened$1 implements DesktopResetNode {
  WindowsDesktopResetFileSystem$openRoot$opened$1(WindowsDesktopResetFileSystem.Node paramNode, ArrayList<WindowsDesktopResetFileSystem.Node> paramArrayList) {
    this.$$delegate_0 = paramNode;
  }
  
  public final void close() {
    WindowsDesktopResetFileSystem.access$closeNodes(WindowsDesktopResetFileSystem.INSTANCE, this.$ancestors);
  }
  
  public final Path getPath() {
    return this.$$delegate_0.getPath();
  }
  
  public final boolean getDirectory() {
    return this.$$delegate_0.getDirectory();
  }
  
  public final void validate() {
    this.$$delegate_0.validate();
  }
  
  public final List<DesktopResetNode> children() {
    return this.$$delegate_0.children();
  }
  
  public final List<String> childNames() {
    return this.$$delegate_0.childNames();
  }
  
  public final void delete() {
    this.$$delegate_0.delete();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\WindowsDesktopResetFileSystem$openRoot$opened$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */