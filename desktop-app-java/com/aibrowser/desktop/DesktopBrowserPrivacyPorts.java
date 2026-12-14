package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\013\n\002\b\006\n\002\030\002\n\000\b\001\030\0002\0020\001B+\022\022\b\002\020\002\032\f\022\b\022\0060\004j\002`\0050\003\022\016\b\002\020\006\032\b\022\004\022\0020\0070\003¢\006\004\b\b\020\tR\033\020\002\032\f\022\b\022\0060\004j\002`\0050\003¢\006\b\n\000\032\004\b\n\020\013R\027\020\006\032\b\022\004\022\0020\0070\003¢\006\b\n\000\032\004\b\f\020\013Ê\001\f\b\016\022\b\b\017\022\004\b\003\020\002¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/DesktopBrowserPrivacyPorts;", "", "ownedFileDialogLease", "Lkotlin/Function0;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "authority", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getOwnedFileDialogLease", "()Lkotlin/jvm/functions/Function0;", "getAuthority", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserPrivacyPorts {
  private final Function0<AutoCloseable> ownedFileDialogLease;
  
  private final Function0<Boolean> authority;
  
  public DesktopBrowserPrivacyPorts(Function0<? extends AutoCloseable> paramFunction0, Function0<Boolean> paramFunction01) {
    this.ownedFileDialogLease = (Function0)paramFunction0;
    this.authority = paramFunction01;
  }
  
  public final Function0<AutoCloseable> getOwnedFileDialogLease() {
    return this.ownedFileDialogLease;
  }
  
  public final Function0<Boolean> getAuthority() {
    return this.authority;
  }
  
  public DesktopBrowserPrivacyPorts() {
    this(null, null, 3);
  }
  
  private static final void _init_$lambda$0$0() {}
  
  private static final AutoCloseable _init_$lambda$0() {
    return DesktopBrowserPrivacyPorts::_init_$lambda$0$0;
  }
  
  private static final boolean _init_$lambda$1() {
    return true;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserPrivacyPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */