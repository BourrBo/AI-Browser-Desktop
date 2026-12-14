package com.aibrowser.desktop;

import java.awt.CardLayout;
import java.awt.Component;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import javax.swing.JPanel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000T\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\016\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\002\n\002\020\002\n\000\n\002\020\036\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\001\030\0002\0020\001B\007¢\006\004\b\002\020\003J\020\020\021\032\0020\0222\b\020\023\032\004\030\0010\bJ\024\020\024\032\0020\0252\f\020\026\032\b\022\004\022\0020\b0\027J\034\020\030\032\0020\0252\006\020\023\032\0020\b2\f\020\031\032\b\022\004\022\0020\0250\032J\006\020\033\032\0020\025R\016\020\004\032\0020\005X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007X\004¢\006\002\n\000R\016\020\n\032\0020\013X\016¢\006\002\n\000R\020\020\f\032\004\030\0010\bX\016¢\006\002\n\000R\021\020\r\032\0020\016¢\006\b\n\000\032\004\b\017\020\020Ê\001\f\b\035\022\b\b\036\022\004\b\003\020\000¨\006\034"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserSurfaceHost;", "", "<init>", "()V", "cards", "Ljava/awt/CardLayout;", "identities", "Ljava/util/IdentityHashMap;", "Ljava/awt/Component;", "", "nextIdentity", "", "selected", "panel", "Ljavax/swing/JPanel;", "getPanel", "()Ljavax/swing/JPanel;", "attach", "", "component", "retain", "", "components", "", "notifyWhenAttached", "callback", "Lkotlin/Function0;", "dispose", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserSurfaceHost {
  private final CardLayout cards = new CardLayout();
  
  private final IdentityHashMap<Component, String> identities = new IdentityHashMap<>();
  
  private long nextIdentity;
  
  private Component selected;
  
  private final JPanel panel;
  
  public DesktopBrowserSurfaceHost() {
    JPanel jPanel1 = new JPanel(this.cards);
    JPanel jPanel2 = jPanel1;
    DesktopBrowserSurfaceHost desktopBrowserSurfaceHost = this;
    jPanel2.setOpaque(true);
    jPanel2.setVisible(false);
    desktopBrowserSurfaceHost.panel = jPanel1;
  }
  
  public final JPanel getPanel() {
    return this.panel;
  }
  
  public final boolean attach(Component paramComponent) {
    if (paramComponent == null)
      this.panel.setVisible(false); 
    if (this.selected == paramComponent && (paramComponent == null || paramComponent.getParent() == this.panel))
      return false; 
    this.selected = paramComponent;
    if (paramComponent == null) {
      this.panel.setVisible(false);
      return true;
    } 
    IdentityHashMap<Component, String> identityHashMap = this.identities;
    Component component = paramComponent;
    long l = this.nextIdentity;
    this.nextIdentity = l + 1L;
    String str2 = "surface-" + l;
    identityHashMap.put(component, str2);
    String str1 = ((str2 = (String)identityHashMap.get(component)) == null) ? str2 : str2;
    if (paramComponent.getParent() != this.panel)
      this.panel.add(paramComponent, str1); 
    this.cards.show(this.panel, str1);
    this.panel.setVisible(true);
    this.panel.revalidate();
    this.panel.repaint();
    return true;
  }
  
  public final void retain(Collection<? extends Component> paramCollection) {
    Intrinsics.checkNotNullParameter(paramCollection, "components");
    Set<?> set1;
    Set<?> set2;
    (set2 = set1 = Collections.newSetFromMap(new IdentityHashMap<>())).addAll(paramCollection);
    paramCollection = (Collection)set1;
    Intrinsics.checkNotNullExpressionValue(this.panel.getComponents(), "getComponents(...)");
    Object[] arrayOfObject = (Object[])this.panel.getComponents();
    Object[] arrayOfObject = arrayOfObject;
    ArrayList<Object> arrayList2 = new ArrayList();
    byte b = 0;
    int i = arrayOfObject.length;
    while (b < i) {
      Object object;
      Component component = (Component)(object = arrayOfObject[b]);
      if (!paramCollection.contains(component))
        arrayList2.add(object); 
      b++;
    } 
    ArrayList<Object> arrayList1;
    Iterator<ArrayList<Object>> iterator = (arrayList1 = arrayList2).iterator();
    while (iterator.hasNext()) {
      Component component = (Component)(arrayList2 = iterator.next());
      this.panel.remove(component);
      this.identities.remove(component);
      if (this.selected == component) {
        this.selected = null;
        this.panel.setVisible(false);
      } 
    } 
  }
  
  public final void notifyWhenAttached(Component paramComponent, Function0<Unit> paramFunction0) {
    Intrinsics.checkNotNullParameter(paramComponent, "component");
    Intrinsics.checkNotNullParameter(paramFunction0, "callback");
    if (this.selected == paramComponent && this.panel.isVisible() && paramComponent.getParent() == this.panel) {
      this.panel.doLayout();
      paramFunction0.invoke();
    } 
  }
  
  public final void dispose() {
    this.panel.removeAll();
    this.identities.clear();
    this.selected = null;
    this.panel.setVisible(false);
    this.panel.revalidate();
    this.panel.repaint();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserSurfaceHost.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */