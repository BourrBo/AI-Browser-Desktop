package com.aibrowser.desktop;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020\013\n\002\020\002\n\002\b\003\n\002\020\t\n\002\b\f\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\0002\0020\001B\033\022\022\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003¢\006\004\b\006\020\007J\024\020\024\032\0020\0052\f\020\025\032\b\022\004\022\0020\0050\026J\016\020\027\032\0020\0052\006\020\n\032\0020\tJ\006\020\030\032\0020\005R\032\020\002\032\016\022\004\022\0020\004\022\004\022\0020\0050\003X\004¢\006\002\n\000R\036\020\n\032\0020\t2\006\020\b\032\0020\t@BX\016¢\006\b\n\000\032\004\b\013\020\fR\016\020\r\032\0020\004X\016¢\006\002\n\000R\016\020\016\032\0020\004X\016¢\006\002\n\000R\016\020\017\032\0020\004X\016¢\006\002\n\000R\016\020\020\032\0020\004X\016¢\006\002\n\000R\021\020\021\032\0020\0048F¢\006\006\032\004\b\022\020\023Ê\001\f\b\032\022\b\b\033\022\004\b\003\020\000¨\006\031"}, d2 = {"Lcom/aibrowser/desktop/DesktopPrivacyCurtain;", "", "visible", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "value", "", "epoch", "getEpoch", "()J", "shielded", "nativeClosed", "drawn", "covering", "readyToReveal", "getReadyToReveal", "()Z", "shield", "nativePrivacy", "Lkotlin/Function0;", "neutralDrawn", "reveal", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivacyCurtain {
  private final Function1<Boolean, Unit> visible;
  
  private long epoch;
  
  private boolean shielded;
  
  private boolean nativeClosed;
  
  private boolean drawn;
  
  private boolean covering;
  
  public DesktopPrivacyCurtain(Function1<? super Boolean, Unit> paramFunction1) {
    this.visible = (Function1)paramFunction1;
  }
  
  public final long getEpoch() {
    return this.epoch;
  }
  
  public final boolean getReadyToReveal() {
    return (this.nativeClosed && this.drawn);
  }
  
  public final void shield(Function0<Unit> paramFunction0) {
    Object object3;
    Intrinsics.checkNotNullParameter(paramFunction0, "nativePrivacy");
    if (!this.shielded) {
      this.shielded = true;
      long l = this.epoch;
      this.epoch = l + 1L;
      this.drawn = false;
      this.nativeClosed = false;
    } 
    if (!this.drawn && !this.covering) {
      this.visible.invoke(Boolean.TRUE);
      this.covering = true;
    } 
    this.nativeClosed = false;
    DesktopPrivacyCurtain desktopPrivacyCurtain = this;
    try {
      DesktopPrivacyCurtain desktopPrivacyCurtain1 = desktopPrivacyCurtain;
      paramFunction0.invoke();
      desktopPrivacyCurtain1.nativeClosed = true;
      object3 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object3 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1;
    if (Result.exceptionOrNull-impl(object1 = object3) instanceof Exception) {
      long l = this.epoch;
      this.epoch = l + 1L;
      this.drawn = false;
      if (!this.covering) {
        this.visible.invoke(Boolean.TRUE);
        this.covering = true;
      } 
    } 
    Object object2;
    ResultKt.throwOnFailure(object2 = object1);
  }
  
  public final void neutralDrawn(long paramLong) {
    if (this.epoch != paramLong || !this.shielded || !this.nativeClosed)
      return; 
    this.drawn = true;
    this.visible.invoke(Boolean.FALSE);
    this.covering = false;
  }
  
  public final void reveal() {
    if (getReadyToReveal()) {
      this.shielded = false;
      this.visible.invoke(Boolean.FALSE);
      this.covering = false;
    } 
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivacyCurtain.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */