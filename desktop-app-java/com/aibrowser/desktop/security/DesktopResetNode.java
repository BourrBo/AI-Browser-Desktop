package com.aibrowser.desktop.security;

import java.nio.file.Path;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\003\n\002\020\002\n\000\n\002\020 \n\000\n\002\020\016\n\002\b\002\b`\030\0002\0060\001j\002`\002J\b\020\013\032\0020\fH&J\016\020\r\032\b\022\004\022\0020\0000\016H&J\016\020\017\032\b\022\004\022\0020\0200\016H&J\b\020\021\032\0020\fH&R\022\020\003\032\0020\004X¦\004¢\006\006\032\004\b\005\020\006R\022\020\007\032\0020\bX¦\004¢\006\006\032\004\b\t\020\n¨\006\022À\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopResetNode;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "path", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;", "directory", "", "getDirectory", "()Z", "validate", "", "children", "", "childNames", "", "delete", "AI Browser:desktop-app"})
public interface DesktopResetNode extends AutoCloseable {
  Path getPath();
  
  boolean getDirectory();
  
  void validate();
  
  List<DesktopResetNode> children();
  
  List<String> childNames();
  
  void delete();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopResetNode.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */