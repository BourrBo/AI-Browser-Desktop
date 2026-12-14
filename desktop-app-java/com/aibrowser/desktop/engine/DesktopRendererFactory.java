package com.aibrowser.desktop.engine;

import com.aibrowser.desktop.model.DesktopSettings;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\002\b\006\n\002\030\002\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B/\022\022\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003\022\022\020\006\032\016\022\004\022\0020\004\022\004\022\0020\0050\003¢\006\004\b\007\020\bJ\026\020\t\032\0020\0052\006\020\n\032\0020\0042\006\020\013\032\0020\fR\032\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\004\022\004\022\0020\0050\003X\004¢\006\002\n\000Ê\001\f\b\016\022\b\b\017\022\004\b\003\020\002¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererFactory;", "", "webView2", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/model/DesktopSettings;", "Lcom/aibrowser/desktop/engine/DesktopBrowserEngine;", "jcef", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "create", "settings", "launchPolicy", "Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRendererFactory {
  private final Function1<DesktopSettings, DesktopBrowserEngine> webView2;
  
  private final Function1<DesktopSettings, DesktopBrowserEngine> jcef;
  
  public DesktopRendererFactory(Function1<? super DesktopSettings, ? extends DesktopBrowserEngine> paramFunction11, Function1<? super DesktopSettings, ? extends DesktopBrowserEngine> paramFunction12) {
    this.webView2 = (Function1)paramFunction11;
    this.jcef = (Function1)paramFunction12;
  }
  
  public final DesktopBrowserEngine create(DesktopSettings paramDesktopSettings, DesktopRendererLaunchPolicy paramDesktopRendererLaunchPolicy) {
    Intrinsics.checkNotNullParameter(paramDesktopSettings, "settings");
    Intrinsics.checkNotNullParameter(paramDesktopRendererLaunchPolicy, "launchPolicy");
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopRendererLaunchPolicy.getKind$AI_Browser_desktop_app().ordinal()]) {
      case 1:
        return (DesktopBrowserEngine)this.webView2.invoke(paramDesktopSettings);
      case 2:
        return (DesktopBrowserEngine)this.jcef.invoke(paramDesktopSettings);
    } 
    throw new NoWhenBranchMatchedException();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRendererFactory.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */