package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockTimeout$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public final KSerializer<DesktopAppLockTimeout> serializer() {
    return (KSerializer<DesktopAppLockTimeout>)DesktopAppLockTimeout.access$get$cachedSerializer$delegate$cp().getValue();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockTimeout$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */