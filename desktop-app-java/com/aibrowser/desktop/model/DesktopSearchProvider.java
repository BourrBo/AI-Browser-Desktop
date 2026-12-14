package com.aibrowser.desktop.model;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\022\n\002\030\002\b\002\030\000 \0242\b\022\004\022\0020\0000\001:\001\024B\031\b\002\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006J\020\020\022\032\0020\0032\b\020\023\032\004\030\0010\003R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bj\002\b\nj\002\b\013j\002\b\fj\002\b\rj\002\b\016j\002\b\017j\002\b\020j\002\b\021Ê\001\002\b\026¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSearchProvider;", "", "displayName", "", "template", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getTemplate", "AI_BROWSER", "GOOGLE", "DUCK_DUCK_GO", "BING", "BRAVE", "STARTPAGE", "KAGI", "WIKIPEDIA", "searchTemplate", "aiBrowserBaseUrl", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
public enum DesktopSearchProvider {
  AI_BROWSER("AI Browser Search", ""),
  GOOGLE("Google", "https://www.google.com/search?q=%s"),
  DUCK_DUCK_GO("DuckDuckGo", "https://duckduckgo.com/?q=%s"),
  BING("Bing", "https://www.bing.com/search?q=%s"),
  BRAVE("Brave", "https://search.brave.com/search?q=%s"),
  STARTPAGE("Startpage", "https://www.startpage.com/sp/search?query=%s"),
  KAGI("Kagi", "https://kagi.com/search?q=%s"),
  WIKIPEDIA("Wikipedia", "https://en.wikipedia.org/w/index.php?search=%s");
  
  public static final Companion Companion;
  
  private final String displayName;
  
  private final String template;
  
  private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
  
  DesktopSearchProvider(String paramString1, String paramString2) {
    this.displayName = paramString1;
    this.template = paramString2;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public final String searchTemplate$16915f7f() {
    return (this == AI_BROWSER) ? BRAVE.template : this.template;
  }
  
  public static EnumEntries<DesktopSearchProvider> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopSearchProvider[] arrayOfDesktopSearchProvider;
    (arrayOfDesktopSearchProvider = new DesktopSearchProvider[8])[0] = AI_BROWSER;
    arrayOfDesktopSearchProvider[1] = GOOGLE;
    arrayOfDesktopSearchProvider[2] = DUCK_DUCK_GO;
    arrayOfDesktopSearchProvider[3] = BING;
    arrayOfDesktopSearchProvider[4] = BRAVE;
    arrayOfDesktopSearchProvider[5] = STARTPAGE;
    arrayOfDesktopSearchProvider[6] = KAGI;
    arrayOfDesktopSearchProvider[7] = WIKIPEDIA;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopSearchProvider));
    Companion = new Companion((byte)0);
    $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("com.aibrowser.desktop.model.DesktopSearchProvider", (Enum[])$VALUES.clone()));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopSearchProvider$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopSearchProvider;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopSearchProvider> serializer() {
      return (KSerializer<DesktopSearchProvider>)DesktopSearchProvider.$cachedSerializer$delegate.getValue();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopSearchProvider.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */