package com.aibrowser.desktop.security;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\020\n\000\n\002\020\t\n\002\b\n\n\002\030\002\b\002\030\000 \f2\b\022\004\022\0020\0000\001:\001\fB\021\b\002\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007j\002\b\bj\002\b\tj\002\b\nj\002\b\013Ê\001\002\b\016¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "", "durationMillis", "", "<init>", "(Ljava/lang/String;IJ)V", "getDurationMillis", "()J", "IMMEDIATELY", "ONE_MINUTE", "FIVE_MINUTES", "FIFTEEN_MINUTES", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
public enum DesktopAppLockTimeout {
  IMMEDIATELY(0L),
  ONE_MINUTE(60000L),
  FIVE_MINUTES(300000L),
  FIFTEEN_MINUTES(900000L);
  
  public static final Companion Companion;
  
  private final long durationMillis;
  
  private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
  
  DesktopAppLockTimeout(long paramLong) {
    this.durationMillis = paramLong;
  }
  
  public final long getDurationMillis() {
    return this.durationMillis;
  }
  
  static {
    DesktopAppLockTimeout[] arrayOfDesktopAppLockTimeout;
    (arrayOfDesktopAppLockTimeout = new DesktopAppLockTimeout[4])[0] = IMMEDIATELY;
    arrayOfDesktopAppLockTimeout[1] = ONE_MINUTE;
    arrayOfDesktopAppLockTimeout[2] = FIVE_MINUTES;
    arrayOfDesktopAppLockTimeout[3] = FIFTEEN_MINUTES;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAppLockTimeout));
    Companion = new Companion((byte)0);
    $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("com.aibrowser.desktop.security.DesktopAppLockTimeout", (Enum[])$VALUES.clone()));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockTimeout$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<DesktopAppLockTimeout> serializer() {
      return (KSerializer<DesktopAppLockTimeout>)DesktopAppLockTimeout.$cachedSerializer$delegate.getValue();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockTimeout.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */