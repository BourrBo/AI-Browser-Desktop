package com.aibrowser.desktop.search;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\013\n\002\030\002\b\002\030\000 \r2\b\022\004\022\0020\0000\001:\001\rB\031\b\002\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003¢\006\004\b\005\020\006R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\007\020\bR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\t\020\bj\002\b\nj\002\b\013j\002\b\fÊ\001\002\b\017¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;", "", "apiValue", "", "displayName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getApiValue", "()Ljava/lang/String;", "getDisplayName", "STRICT", "MODERATE", "OFF", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
public enum DesktopSafeSearchLevel {
  STRICT("2", "Strict"),
  MODERATE("1", "Moderate"),
  OFF("0", "Off");
  
  public static final Companion Companion;
  
  private final String apiValue;
  
  private final String displayName;
  
  private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
  
  DesktopSafeSearchLevel(String paramString1, String paramString2) {
    this.apiValue = paramString1;
    this.displayName = paramString2;
  }
  
  public final String getApiValue() {
    return this.apiValue;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public static EnumEntries<DesktopSafeSearchLevel> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopSafeSearchLevel[] arrayOfDesktopSafeSearchLevel;
    (arrayOfDesktopSafeSearchLevel = new DesktopSafeSearchLevel[3])[0] = STRICT;
    arrayOfDesktopSafeSearchLevel[1] = MODERATE;
    arrayOfDesktopSafeSearchLevel[2] = OFF;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopSafeSearchLevel));
    Companion = new Companion((byte)0);
    $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("com.aibrowser.desktop.search.DesktopSafeSearchLevel", (Enum[])$VALUES.clone()));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopSafeSearchLevel> serializer() {
      return (KSerializer<DesktopSafeSearchLevel>)DesktopSafeSearchLevel.$cachedSerializer$delegate.getValue();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSafeSearchLevel.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */