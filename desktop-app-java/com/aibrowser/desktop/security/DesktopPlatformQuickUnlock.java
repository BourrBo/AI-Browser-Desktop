package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\bf\030\0002\0020\001J\016\020\002\032\0020\003H¦@¢\006\002\020\004J\026\020\005\032\0020\0062\006\020\007\032\0020\bH¦@¢\006\002\020\t¨\006\nÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "request", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AI Browser:desktop-app"})
public interface DesktopPlatformQuickUnlock {
  Object isAvailable(Continuation<? super Boolean> paramContinuation);
  
  Object authenticate(DesktopAppLockPlatformRequest paramDesktopAppLockPlatformRequest, Continuation<? super DesktopPlatformAuthentication> paramContinuation);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopPlatformQuickUnlock.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */