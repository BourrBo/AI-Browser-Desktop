package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\000\n\002\020\016\n\002\020\031\n\002\b\002\n\002\020\b\n\000\n\002\030\002\n\002\020\f\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J\016\020\004\032\0020\0052\006\020\006\032\0020\bJ%\020\t\032\0020\0052\006\020\n\032\0020\0132\022\020\f\032\016\022\004\022\0020\013\022\004\022\0020\0160\rH\bÊ\001\f\b\020\022\b\b\021\022\004\b\003\020\002¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockPasswordPolicy;", "", "<init>", "()V", "isValid", "", "password", "", "", "validScalars", "length", "", "unit", "Lkotlin/Function1;", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAppLockPasswordPolicy {
  public static final DesktopAppLockPasswordPolicy INSTANCE = new DesktopAppLockPasswordPolicy();
  
  public final boolean isValid(char[] paramArrayOfchar) {
    Intrinsics.checkNotNullParameter(paramArrayOfchar, "password");
    int i = paramArrayOfchar.length;
    byte b1 = 0;
    byte b2 = 0;
    byte b3 = 1;
    while (b1 < i && b3) {
      char c = b1++;
      if (Character.isHighSurrogate(c = paramArrayOfchar[c])) {
        if (b1 == i) {
          b3 = 0;
        } else {
          b3 = b1++;
          boolean bool = Character.isLowSurrogate(paramArrayOfchar[b3]);
        } 
      } else if (Character.isLowSurrogate(c)) {
        b3 = 0;
      } 
      if (b3 != 0)
        b3 = (++b2 <= '') ? 1 : 0; 
    } 
    return (b3 != 0 && b2 >= 12);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockPasswordPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */