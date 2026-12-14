package com.aibrowser.desktop.model;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\020\n\002\030\002\n\002\020\020\n\002\b\007\n\002\030\002\b\002\030\000 \0072\b\022\004\022\0020\0000\001:\001\007B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006Ê\001\002\b\t¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopCookiePolicy;", "", "<init>", "(Ljava/lang/String;I)V", "ALLOW_ALL", "BLOCK_THIRD_PARTY", "BLOCK_ALL", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
public enum DesktopCookiePolicy {
  ALLOW_ALL, BLOCK_THIRD_PARTY, BLOCK_ALL;
  
  public static final Companion Companion;
  
  private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
  
  public static EnumEntries<DesktopCookiePolicy> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopCookiePolicy[] arrayOfDesktopCookiePolicy;
    (arrayOfDesktopCookiePolicy = new DesktopCookiePolicy[3])[0] = ALLOW_ALL;
    arrayOfDesktopCookiePolicy[1] = BLOCK_THIRD_PARTY;
    arrayOfDesktopCookiePolicy[2] = BLOCK_ALL;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopCookiePolicy));
    Companion = new Companion((byte)0);
    $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("com.aibrowser.desktop.model.DesktopCookiePolicy", (Enum[])$VALUES.clone()));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopCookiePolicy$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopCookiePolicy;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopCookiePolicy> serializer() {
      return (KSerializer<DesktopCookiePolicy>)DesktopCookiePolicy.$cachedSerializer$delegate.getValue();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopCookiePolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */