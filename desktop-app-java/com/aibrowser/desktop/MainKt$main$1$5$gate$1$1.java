package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000#\n\000\n\002\030\002\n\000\n\002\020\t\n\002\b\003\n\002\020\013\n\002\b\002\n\002\020\002\n\002\b\t*\001\000\b\n\030\0002\0020\001J\020\020\006\032\0020\0072\006\020\b\032\0020\003H\026J\016\020\t\032\0020\nH@¢\006\002\020\013J\016\020\f\032\0020\nH@¢\006\002\020\013J\020\020\020\032\0020\n2\006\020\021\032\0020\007H\026J\b\020\022\032\0020\nH\026R\024\020\002\032\0020\0038VX\004¢\006\006\032\004\b\004\020\005R\024\020\r\032\0020\0078VX\004¢\006\006\032\004\b\016\020\017¨\006\023"}, d2 = {"com/aibrowser/desktop/MainKt$main$1$5$gate$1$1", "Lcom/aibrowser/desktop/DesktopPrivacyTarget;", "privacyEpoch", "", "getPrivacyEpoch", "()J", "authorizePrivacyEpoch", "", "expectedEpoch", "initialize", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAfterPrivacy", "readyToReveal", "getReadyToReveal", "()Z", "setPrivacyShielded", "shielded", "prepareForPrivacy", "AI Browser:desktop-app"})
public final class MainKt$main$1$5$gate$1$1 implements DesktopPrivacyTarget {
  MainKt$main$1$5$gate$1$1(DesktopBrowserController paramDesktopBrowserController, DesktopFullscreenWindowController paramDesktopFullscreenWindowController, DesktopPrivacyCurtain paramDesktopPrivacyCurtain) {}
  
  public final long getPrivacyEpoch() {
    return this.$controller.getPrivacyEpoch();
  }
  
  public final boolean authorizePrivacyEpoch(long paramLong) {
    return this.$controller.authorizePrivacyEpoch(paramLong);
  }
  
  public final Object initialize(Continuation<? super Unit> paramContinuation) {
    if (this.$controller.initialize(paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return this.$controller.initialize(paramContinuation); 
    this.$controller.initialize(paramContinuation);
    return Unit.INSTANCE;
  }
  
  public final Object resumeAfterPrivacy(Continuation<? super Unit> paramContinuation) {
    this.$fullscreenController.restoreForPrivacy$AI_Browser_desktop_app();
    if (this.$controller.resumeAfterPrivacy(paramContinuation) == IntrinsicsKt.getCOROUTINE_SUSPENDED())
      return this.$controller.resumeAfterPrivacy(paramContinuation); 
    this.$controller.resumeAfterPrivacy(paramContinuation);
    return Unit.INSTANCE;
  }
  
  public final boolean getReadyToReveal() {
    return (this.$curtain.getReadyToReveal() && this.$controller.getReadyToReveal());
  }
  
  public final void setPrivacyShielded(boolean paramBoolean) {
    if (paramBoolean) {
      this.$curtain.shield(this.$controller::setPrivacyShielded$lambda$0);
      return;
    } 
    if (this.$curtain.getReadyToReveal()) {
      this.$controller.setPrivacyShielded(false);
      this.$curtain.reveal();
    } 
  }
  
  public final void prepareForPrivacy() {
    this.$controller.prepareForPrivacy();
    this.$fullscreenController.restoreForPrivacy$AI_Browser_desktop_app();
  }
  
  private static final Unit setPrivacyShielded$lambda$0(DesktopBrowserController paramDesktopBrowserController) {
    paramDesktopBrowserController.setPrivacyShielded(true);
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$gate$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */