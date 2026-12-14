package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import java.awt.Component;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\\\n\002\030\002\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\020\002\n\000\n\002\020\013\n\002\b\002\n\002\020\016\n\002\b\007\n\002\030\002\n\002\b\007\n\002\020\b\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\bf\030\0002\0060\001j\002`\0022\0020\003J\020\020\b\032\0020\t2\006\020\n\032\0020\013H\026J\020\020\f\032\0020\t2\006\020\r\032\0020\016H&J\b\020\017\032\0020\tH&J\b\020\020\032\0020\tH&J\b\020\021\032\0020\tH&J\b\020\022\032\0020\tH&J\b\020\023\032\0020\tH&J\020\020\024\032\0020\t2\006\020\025\032\0020\026H&J$\020\027\032\0020\t2\006\020\030\032\0020\0162\b\b\002\020\031\032\0020\0132\b\b\002\020\032\032\0020\013H&J\b\020\033\032\0020\tH&J\020\020\034\032\0020\t2\006\020\035\032\0020\036H&J\b\020\037\032\0020\tH&J$\020 \032\0020\t2\006\020!\032\0020\"2\022\020#\032\016\022\004\022\0020\013\022\004\022\0020\t0$H&J*\020%\032\0020\t2\006\020!\032\0020\"2\030\020#\032\024\022\n\022\b\022\004\022\0020\"0&\022\004\022\0020\t0$H&J\b\020'\032\0020\tH&J\b\020(\032\0020\tH&J\"\020)\032\0020\t2\030\020#\032\024\022\n\022\b\022\004\022\0020*0&\022\004\022\0020\t0$H&J\020\020+\032\0020\t2\006\020,\032\0020\016H&R\022\020\004\032\0020\005X¦\004¢\006\006\032\004\b\006\020\007¨\006-À\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lcom/aibrowser/desktop/engine/DesktopPageTextSession;", "component", "Ljava/awt/Component;", "getComponent", "()Ljava/awt/Component;", "setVisible", "", "visible", "", "load", "url", "", "goBack", "goForward", "reload", "stop", "requestFocus", "updateSettings", "settings", "Lcom/aibrowser/desktop/model/DesktopSettings;", "find", "query", "forward", "findNext", "stopFinding", "setZoomPercent", "percent", "", "print", "printToPdf", "destination", "Ljava/nio/file/Path;", "completion", "Lkotlin/Function1;", "captureMhtml", "Lkotlin/Result;", "openDeveloperTools", "viewSource", "discoverWebAppManifest", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "executeScript", "script", "AI Browser:desktop-app"})
public interface DesktopBrowserSession extends DesktopPageTextSession, AutoCloseable {
  Component getComponent();
  
  default void setVisible(boolean paramBoolean) {
    getComponent().setVisible(paramBoolean);
  }
  
  void load(String paramString);
  
  void goBack();
  
  void goForward();
  
  void reload();
  
  void stop();
  
  void requestFocus();
  
  void updateSettings(DesktopSettings paramDesktopSettings);
  
  void find(String paramString, boolean paramBoolean1, boolean paramBoolean2);
  
  void stopFinding();
  
  void setZoomPercent(int paramInt);
  
  void print();
  
  void printToPdf(Path paramPath, Function1<? super Boolean, Unit> paramFunction1);
  
  void captureMhtml(Path paramPath, Function1<? super Result<? extends Path>, Unit> paramFunction1);
  
  void openDeveloperTools();
  
  void viewSource();
  
  void discoverWebAppManifest(Function1<? super Result<DesktopWebAppManifest>, Unit> paramFunction1);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopBrowserSession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */