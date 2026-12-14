package com.aibrowser.desktop;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\002\b\002\n\002\020\002\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B\007¢\006\004\b\002\020\003J\006\020\006\032\0020\005J\016\020\007\032\0020\b2\006\020\004\032\0020\005R\016\020\004\032\0020\005X\016¢\006\002\n\000Ê\001\f\b\n\022\b\b\013\022\004\b\003\020\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/DesktopKeyPressLatch;", "", "<init>", "()V", "pressed", "", "tryPress", "updatePhysicalState", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopKeyPressLatch {
  private boolean pressed;
  
  public final synchronized boolean tryPress() {
    if (this.pressed)
      return false; 
    this.pressed = true;
    return true;
  }
  
  public final synchronized void updatePhysicalState(boolean paramBoolean) {
    this.pressed = false;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopKeyPressLatch.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */