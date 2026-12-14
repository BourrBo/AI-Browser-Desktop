package com.aibrowser.desktop.engine.webview2;

import java.awt.event.HierarchyBoundsAdapter;
import java.awt.event.HierarchyEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\031\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\002\b\002*\001\000\b\n\030\0002\0020\001J\020\020\002\032\0020\0032\006\020\004\032\0020\005H\026J\020\020\006\032\0020\0032\006\020\004\032\0020\005H\026¨\006\007"}, d2 = {"com/aibrowser/desktop/engine/webview2/WebView2SurfacePeer$ancestorBoundsListener$1", "Ljava/awt/event/HierarchyBoundsAdapter;", "ancestorMoved", "", "event", "Ljava/awt/event/HierarchyEvent;", "ancestorResized", "AI Browser:desktop-app"})
public final class WebView2SurfacePeer$ancestorBoundsListener$1 extends HierarchyBoundsAdapter {
  public final void ancestorMoved(HierarchyEvent paramHierarchyEvent) {
    Intrinsics.checkNotNullParameter(paramHierarchyEvent, "event");
    WebView2SurfacePeer.this.onAncestorBoundsChanged();
  }
  
  public final void ancestorResized(HierarchyEvent paramHierarchyEvent) {
    Intrinsics.checkNotNullParameter(paramHierarchyEvent, "event");
    WebView2SurfacePeer.this.onAncestorBoundsChanged();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SurfacePeer$ancestorBoundsListener$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */