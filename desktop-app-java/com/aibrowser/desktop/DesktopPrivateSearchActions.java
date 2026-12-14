package com.aibrowser.desktop;

import java.awt.image.BufferedImage;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\020\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\004\n\002\020\b\n\000\b`\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H&J\020\020\006\032\0020\0032\006\020\004\032\0020\005H&J\030\020\007\032\004\030\0010\b2\006\020\004\032\0020\005H¦@¢\006\002\020\tJ\030\020\n\032\0020\0032\006\020\013\032\0020\0052\006\020\f\032\0020\rH&¨\006\016À\006\003"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivateSearchActions;", "", "openResult", "", "url", "", "openResultInNewTab", "loadThumbnail", "Ljava/awt/image/BufferedImage;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "search", "query", "page", "", "AI Browser:desktop-app"})
public interface DesktopPrivateSearchActions {
  void openResult(String paramString);
  
  void openResultInNewTab(String paramString);
  
  Object loadThumbnail$176a1fff(String paramString, Continuation<? super BufferedImage> paramContinuation);
  
  void search(String paramString, int paramInt);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivateSearchActions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */