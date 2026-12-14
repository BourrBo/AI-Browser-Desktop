package com.aibrowser.desktop.engine;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000:\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\t\n\002\b\003\n\002\030\002\n\002\020\016\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\020\002\n\002\b\004\n\002\030\002\n\000\b\001\030\000 \0242\0020\001:\002\023\024B\027\022\016\b\002\020\002\032\b\022\004\022\0020\0040\003¢\006\004\b\005\020\006J\016\020\013\032\0020\f2\006\020\r\032\0020\tJ\016\020\016\032\0020\t2\006\020\017\032\0020\fJ\006\020\020\032\0020\021J\b\020\022\032\0020\021H\002R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\032\020\007\032\016\022\004\022\0020\t\022\004\022\0020\n0\bX\004¢\006\002\n\000Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\000¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefPopupRegistry;", "", "nowNanos", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "pending", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/aibrowser/desktop/engine/JcefPopupRegistry$PendingPopup;", "issue", "Lcom/aibrowser/desktop/engine/DesktopPopupRequest;", "targetUrl", "consume", "request", "clear", "", "removeExpired", "PendingPopup", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class JcefPopupRegistry {
  private final Function0<Long> nowNanos;
  
  private final ConcurrentHashMap<String, PendingPopup> pending;
  
  private JcefPopupRegistry(Function0<Long> paramFunction0) {
    this.nowNanos = paramFunction0;
    this.pending = new ConcurrentHashMap<>();
  }
  
  public final String consume(DesktopPopupRequest paramDesktopPopupRequest) {
    PendingPopup pendingPopup;
    Intrinsics.checkNotNullParameter(paramDesktopPopupRequest, "request");
    if ((PendingPopup)this.pending.remove(paramDesktopPopupRequest.getToken()) == null) {
      (PendingPopup)this.pending.remove(paramDesktopPopupRequest.getToken());
      throw new IllegalStateException("Popup token is missing or already used.".toString());
    } 
    throw null;
  }
  
  public final void clear() {
    this.pending.clear();
  }
  
  public JcefPopupRegistry() {
    this(null, 1);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\030\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\007XT¢\006\002\n\000¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefPopupRegistry$Companion;", "", "<init>", "()V", "MAX_PENDING_POPUPS", "", "POPUP_TTL_NANOS", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\000\n\002\020\t\n\002\b\n\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\002\b\b\030\0002\0020\001B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0202\b\020\021\032\004\030\0010\001HÖ\004J\n\020\022\032\0020\023HÖ\004J\n\020\024\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefPopupRegistry$PendingPopup;", "", "targetUrl", "", "expiresAtNanos", "", "<init>", "(Ljava/lang/String;J)V", "getTargetUrl", "()Ljava/lang/String;", "getExpiresAtNanos", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AI Browser:desktop-app"})
  private static final class PendingPopup {
    public final String toString() {
      throw null;
    }
    
    public final int hashCode() {
      throw null;
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof PendingPopup))
        return false; 
      param1Object = param1Object;
      throw null;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefPopupRegistry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */