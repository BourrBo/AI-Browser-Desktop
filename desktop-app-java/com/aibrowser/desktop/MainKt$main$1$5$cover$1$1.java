package com.aibrowser.desktop;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/MainKt$main$1$5$cover$1$1", "Ljava/awt/Canvas;", "paint", "", "graphics", "Ljava/awt/Graphics;", "update", "AI Browser:desktop-app"})
public final class MainKt$main$1$5$cover$1$1 extends Canvas {
  public final void paint(Graphics paramGraphics) {
    Intrinsics.checkNotNullParameter(paramGraphics, "graphics");
    paramGraphics.setColor(new Color(14, 17, 22));
    paramGraphics.fillRect(0, 0, getWidth(), getHeight());
  }
  
  public final void update(Graphics paramGraphics) {
    Intrinsics.checkNotNullParameter(paramGraphics, "graphics");
    paint(paramGraphics);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\MainKt$main$1$5$cover$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */