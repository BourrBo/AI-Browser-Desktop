package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\020\016\n\002\030\002\n\002\b\005\n\002\020\002\n\002\b\007\n\002\030\002\n\000\b\001\030\0002\0020\001B+\022\f\020\002\032\b\022\004\022\0020\0040\003\022\024\020\005\032\020\022\004\022\0020\007\022\006\022\004\030\0010\b0\006¢\006\004\b\t\020\nB\037\b\026\022\024\020\005\032\020\022\004\022\0020\007\022\006\022\004\030\0010\b0\006¢\006\004\b\t\020\013J\016\020\r\032\0020\0162\006\020\017\032\0020\007J\016\020\020\032\0020\0162\006\020\017\032\0020\007J\016\020\021\032\0020\0162\006\020\017\032\0020\007J\016\020\022\032\0020\0162\006\020\017\032\0020\007J\006\020\023\032\0020\016J\006\020\024\032\0020\016R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\034\020\005\032\020\022\004\022\0020\007\022\006\022\004\030\0010\b0\006X\004¢\006\002\n\000R\020\020\f\032\004\030\0010\007X\016¢\006\002\n\000Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\000¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/DesktopTabSurfaceCoordinator;", "", "canReveal", "Lkotlin/Function0;", "", "session", "Lkotlin/Function1;", "", "Lcom/aibrowser/desktop/engine/DesktopBrowserSession;", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Lkotlin/jvm/functions/Function1;)V", "selectedSessionId", "select", "", "sessionId", "onSessionCreated", "onSurfaceAttached", "remove", "hideSelected", "clear", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopTabSurfaceCoordinator {
  private final Function0<Boolean> canReveal;
  
  private final Function1<String, DesktopBrowserSession> session;
  
  private String selectedSessionId;
  
  public DesktopTabSurfaceCoordinator(Function0<Boolean> paramFunction0, Function1<? super String, ? extends DesktopBrowserSession> paramFunction1) {
    this.canReveal = paramFunction0;
    this.session = (Function1)paramFunction1;
  }
  
  public final void select(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    if (Intrinsics.areEqual(this.selectedSessionId, paramString))
      return; 
    if (this.selectedSessionId != null) {
      String str = this.selectedSessionId;
      if ((DesktopBrowserSession)this.session.invoke(str) != null) {
        ((DesktopBrowserSession)this.session.invoke(str)).setVisible(false);
      } else {
        (DesktopBrowserSession)this.session.invoke(str);
      } 
    } else {
    
    } 
    this.selectedSessionId = paramString;
  }
  
  public final void onSessionCreated(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    if (!Intrinsics.areEqual(this.selectedSessionId, paramString) || !((Boolean)this.canReveal.invoke()).booleanValue()) {
      if ((DesktopBrowserSession)this.session.invoke(paramString) != null) {
        ((DesktopBrowserSession)this.session.invoke(paramString)).setVisible(false);
        return;
      } 
      (DesktopBrowserSession)this.session.invoke(paramString);
    } 
  }
  
  public final void onSurfaceAttached(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    if (!Intrinsics.areEqual(this.selectedSessionId, paramString) || !((Boolean)this.canReveal.invoke()).booleanValue())
      return; 
    if ((DesktopBrowserSession)this.session.invoke(paramString) != null) {
      DesktopBrowserSession desktopBrowserSession;
      (desktopBrowserSession = desktopBrowserSession = (DesktopBrowserSession)this.session.invoke(paramString)).setVisible(true);
      desktopBrowserSession.requestFocus();
      return;
    } 
    (DesktopBrowserSession)this.session.invoke(paramString);
  }
  
  public final void remove(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "sessionId");
    if (!Intrinsics.areEqual(this.selectedSessionId, paramString))
      return; 
    if ((DesktopBrowserSession)this.session.invoke(paramString) != null) {
      ((DesktopBrowserSession)this.session.invoke(paramString)).setVisible(false);
    } else {
      (DesktopBrowserSession)this.session.invoke(paramString);
    } 
    this.selectedSessionId = null;
  }
  
  public final void hideSelected() {
    if (this.selectedSessionId != null) {
      String str = this.selectedSessionId;
      if ((DesktopBrowserSession)this.session.invoke(str) != null) {
        ((DesktopBrowserSession)this.session.invoke(str)).setVisible(false);
      } else {
        (DesktopBrowserSession)this.session.invoke(str);
        return;
      } 
    } else {
    
    } 
  }
  
  public final void clear() {
    hideSelected();
    this.selectedSessionId = null;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopTabSurfaceCoordinator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */