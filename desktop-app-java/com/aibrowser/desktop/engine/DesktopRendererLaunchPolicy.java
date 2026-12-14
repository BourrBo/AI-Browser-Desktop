package com.aibrowser.desktop.engine;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\006\n\002\030\002\n\000\b\001\030\000 \b2\0020\001:\001\bB\021\b\002\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\024\020\002\032\0020\003X\004¢\006\b\n\000\032\004\b\006\020\007Ê\001\f\b\n\022\b\b\013\022\004\b\003\020\002¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "", "kind", "Lcom/aibrowser/desktop/engine/DesktopRendererKind;", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopRendererKind;)V", "getKind$AI_Browser_desktop_app", "()Lcom/aibrowser/desktop/engine/DesktopRendererKind;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRendererLaunchPolicy {
  public static final Companion Companion = new Companion((byte)0);
  
  private final DesktopRendererKind kind;
  
  private DesktopRendererLaunchPolicy(DesktopRendererKind paramDesktopRendererKind) {
    this.kind = paramDesktopRendererKind;
  }
  
  public final DesktopRendererKind getKind$AI_Browser_desktop_app() {
    return this.kind;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\002\b\002\n\002\020\021\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\006\032\0020\007J\031\020\b\032\0020\0072\f\020\t\032\b\022\004\022\0020\0050\n¢\006\002\020\013R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy$Companion;", "", "<init>", "()V", "INTERNAL_RENDERER_ARGUMENT", "", "normal", "Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "parse", "arguments", "", "([Ljava/lang/String;)Lcom/aibrowser/desktop/engine/DesktopRendererLaunchPolicy;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static DesktopRendererLaunchPolicy parse(String[] param1ArrayOfString) {
      Intrinsics.checkNotNullParameter(param1ArrayOfString, "arguments");
      param1ArrayOfString = param1ArrayOfString = param1ArrayOfString;
      ArrayList<String> arrayList2 = new ArrayList();
      byte b = 0;
      int i = param1ArrayOfString.length;
      while (b < i) {
        String str1;
        String str2;
        if (StringsKt.startsWith$default(str2 = str1 = param1ArrayOfString[b], "--internal-renderer=", false, 2, null))
          arrayList2.add(str1); 
        b++;
      } 
      ArrayList<String> arrayList1;
      if (!(((arrayList1 = arrayList2).size() <= 1) ? 1 : 0)) {
        str = "Renderer selection was specified more than once.";
        throw new IllegalArgumentException(str.toString());
      } 
      (String)CollectionsKt.singleOrNull((List)str);
      if (Intrinsics.areEqual(str, "jcef-rollback")) {
      
      } else {
        throw new IllegalArgumentException("Internal renderer selection is invalid.");
      } 
      String str = ((str = (String)(((String)CollectionsKt.singleOrNull((List)str) != null) ? StringsKt.removePrefix((String)CollectionsKt.singleOrNull((List)str), "--internal-renderer=") : null)) == null || Intrinsics.areEqual(str, "webview2")) ? (String)DesktopRendererKind.WEBVIEW2 : "JD-Core does not support Kotlin";
      return new DesktopRendererLaunchPolicy((DesktopRendererKind)str, (byte)0);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRendererLaunchPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */