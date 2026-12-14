package com.aibrowser.desktop.engine.webview2;

import java.nio.file.Path;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\020\013\n\000\n\002\020\t\n\000\n\002\020\b\n\000\b`\030\0002\0060\001j\002`\002J\b\020\003\032\0020\004H&J\020\020\005\032\0020\0062\006\020\007\032\0020\bH&J\020\020\t\032\0020\0042\006\020\007\032\0020\bH&J\b\020\n\032\0020\004H&J\b\020\013\032\0020\004H&J\b\020\f\032\0020\004H&J\b\020\r\032\0020\004H&J\b\020\016\032\0020\004H&J\020\020\017\032\0020\0202\006\020\021\032\0020\022H&J\b\020\023\032\0020\024H&¨\006\025À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererJob;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "configureKillOnClose", "", "createSuspended", "Ljava/lang/Process;", "executable", "Ljava/nio/file/Path;", "validateRootIdentity", "assign", "validateAssigned", "closeLaunchHandles", "resume", "terminate", "waitForRoot", "", "timeoutMillis", "", "activeProcessCount", "", "AI Browser:desktop-app"})
public interface WindowsRendererJob extends AutoCloseable {
  void configureKillOnClose();
  
  Process createSuspended(Path paramPath);
  
  void validateRootIdentity(Path paramPath);
  
  void assign();
  
  void validateAssigned();
  
  void closeLaunchHandles();
  
  void resume();
  
  void terminate();
  
  boolean waitForRoot(long paramLong);
  
  int activeProcessCount();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererJob.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */