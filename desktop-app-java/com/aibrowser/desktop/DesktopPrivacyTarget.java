package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\020\t\n\002\b\003\n\002\020\013\n\002\b\002\n\002\020\002\n\002\b\t\b`\030\0002\0020\001J\020\020\006\032\0020\0072\006\020\b\032\0020\003H&J\016\020\t\032\0020\nH¦@¢\006\002\020\013J\016\020\f\032\0020\nH@¢\006\002\020\013J\020\020\020\032\0020\n2\006\020\021\032\0020\007H&J\b\020\022\032\0020\nH&R\022\020\002\032\0020\003X¦\004¢\006\006\032\004\b\004\020\005R\024\020\r\032\0020\0078VX\004¢\006\006\032\004\b\016\020\017¨\006\023À\006\003"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivacyTarget;", "", "privacyEpoch", "", "getPrivacyEpoch", "()J", "authorizePrivacyEpoch", "", "expectedEpoch", "initialize", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resumeAfterPrivacy", "readyToReveal", "getReadyToReveal", "()Z", "setPrivacyShielded", "shielded", "prepareForPrivacy", "AI Browser:desktop-app"})
public interface DesktopPrivacyTarget {
  long getPrivacyEpoch();
  
  boolean authorizePrivacyEpoch(long paramLong);
  
  Object initialize(Continuation<? super Unit> paramContinuation);
  
  default Object resumeAfterPrivacy(Continuation<? super Unit> paramContinuation) {
    return resumeAfterPrivacy$suspendImpl$25da9ea9();
  }
  
  default boolean getReadyToReveal() {
    return true;
  }
  
  void setPrivacyShielded(boolean paramBoolean);
  
  void prepareForPrivacy();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivacyTarget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */