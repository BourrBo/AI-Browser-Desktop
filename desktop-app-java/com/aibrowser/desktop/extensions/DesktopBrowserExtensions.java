package com.aibrowser.desktop.extensions;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020 \n\002\030\002\n\002\b\003\n\002\020$\n\002\020\016\n\002\b\002\n\002\020\"\n\002\b\006\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\032\020\f\032\b\022\004\022\0020\0060\0052\f\020\r\032\b\022\004\022\0020\0130\016J\030\020\017\032\0020\0132\006\020\020\032\0020\0132\006\020\021\032\0020\013H\002J\020\020\022\032\0020\0132\006\020\023\032\0020\013H\002R\027\020\004\032\b\022\004\022\0020\0060\005¢\006\b\n\000\032\004\b\007\020\bR\032\020\t\032\016\022\004\022\0020\013\022\004\022\0020\0060\nX\004¢\006\002\n\000Ê\001\f\b\025\022\b\b\026\022\004\b\003\020\002¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/extensions/DesktopBrowserExtensions;", "", "<init>", "()V", "available", "", "Lcom/aibrowser/desktop/extensions/DesktopBrowserExtension;", "getAvailable", "()Ljava/util/List;", "byId", "", "", "resolve", "enabledIds", "", "styleScript", "id", "css", "jsString", "value", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserExtensions {
  public static final DesktopBrowserExtensions INSTANCE = new DesktopBrowserExtensions();
  
  private static final List<DesktopBrowserExtension> available;
  
  public static List<DesktopBrowserExtension> getAvailable() {
    return available;
  }
  
  private final String styleScript(String paramString1, String paramString2) {
    return StringsKt.trimIndent("\n        (() => {\n          'use strict';\n          if (location.protocol !== 'https:') return;\n          const id = " + jsString(paramString1) + ";\n          const install = () => {\n            if (document.getElementById(id)) return;\n            const style = document.createElement('style');\n            style.id = id;\n            style.textContent = " + jsString(paramString2) + ";\n            (document.head || document.documentElement).appendChild(style);\n          };\n          install();\n          if (!document.head) new MutationObserver((_, observer) => {\n            if (document.head) { install(); observer.disconnect(); }\n          }).observe(document.documentElement || document, {childList:true});\n        })();\n    ");
  }
  
  private static String jsString(String paramString) {
    int i = paramString.length() + 2;
    StringBuilder stringBuilder1;
    StringBuilder stringBuilder2;
    (stringBuilder2 = stringBuilder1 = new StringBuilder(i)).append('\'');
    paramString = paramString;
    for (byte b = 0; b < paramString.length(); b++) {
      char c;
      switch (c = paramString.charAt(b)) {
        case '\\':
          stringBuilder2.append("\\\\");
          break;
        case '\'':
          stringBuilder2.append("\\'");
          break;
        case '\n':
          stringBuilder2.append("\\n");
          break;
        case '\r':
          stringBuilder2.append("\\r");
          break;
        case ' ':
          stringBuilder2.append("\\u2028");
          break;
        case ' ':
          stringBuilder2.append("\\u2029");
          break;
        default:
          stringBuilder2.append(c);
          break;
      } 
    } 
    stringBuilder2.append('\'');
    return stringBuilder1.toString();
  }
  
  static {
    DesktopBrowserExtension[] arrayOfDesktopBrowserExtension;
    (arrayOfDesktopBrowserExtension = new DesktopBrowserExtension[3])[0] = new DesktopBrowserExtension("reduce_motion", "Reduce page motion", "Minimizes CSS transitions, animations, and smooth scrolling for calmer pages.", "1.0.0", "HTTPS pages only", INSTANCE.styleScript("ai-browser-extension-reduce-motion", "html{scroll-behavior:auto!important}*,*::before,*::after{animation-duration:.01ms!important;animation-iteration-count:1!important;transition-duration:.01ms!important}"));
    arrayOfDesktopBrowserExtension[1] = new DesktopBrowserExtension("focus_outlines", "Visible keyboard focus", "Adds a strong focus indicator when navigating page controls with a keyboard.", "1.0.0", "HTTPS pages only", INSTANCE.styleScript("ai-browser-extension-focus-outlines", ":where(a,button,input,select,textarea,[tabindex]):focus-visible{outline:3px solid #ffbf47!important;outline-offset:3px!important}"));
    arrayOfDesktopBrowserExtension[2] = new DesktopBrowserExtension("clean_print", "Clean article printing", "Hides common navigation and complementary regions only while a page is printed.", "1.0.0", "HTTPS pages only", INSTANCE.styleScript("ai-browser-extension-clean-print", "@media print{nav,aside,[role=\"navigation\"],[role=\"complementary\"]{display:none!important}}"));
    List<DesktopBrowserExtension> list;
    int i = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list = available = CollectionsKt.listOf((Object[])arrayOfDesktopBrowserExtension), 10)), 16);
    list = list;
    LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<>(i);
    for (DesktopBrowserExtension desktopBrowserExtension1 : list) {
      DesktopBrowserExtension desktopBrowserExtension2 = desktopBrowserExtension1;
      LinkedHashMap<Object, Object> linkedHashMap1 = linkedHashMap;
      linkedHashMap1.put(desktopBrowserExtension2.getId(), desktopBrowserExtension1);
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\extensions\DesktopBrowserExtensions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */