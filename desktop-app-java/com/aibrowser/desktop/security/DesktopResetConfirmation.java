package com.aibrowser.desktop.security;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\007\n\002\020\013\n\002\b\n\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B\007¢\006\004\b\002\020\003J\006\020\027\032\0020\030J\b\020\031\032\004\030\0010\032R+\020\006\032\0020\0052\006\020\004\032\0020\0058F@FX\002¢\006\022\n\004\b\013\020\f\032\004\b\007\020\b\"\004\b\t\020\nR+\020\016\032\0020\r2\006\020\004\032\0020\r8F@BX\002¢\006\022\n\004\b\023\020\f\032\004\b\017\020\020\"\004\b\021\020\022R\016\020\024\032\0020\rX\016¢\006\002\n\000R\021\020\025\032\0020\r8F¢\006\006\032\004\b\026\020\020Ê\001\f\b\034\022\b\b\035\022\004\b\003\020\000¨\006\033"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopResetConfirmation;", "", "<init>", "()V", "<set-?>", "", "typed", "getTyped", "()Ljava/lang/String;", "setTyped", "(Ljava/lang/String;)V", "typed$delegate", "Landroidx/compose/runtime/MutableState;", "", "second", "getSecond", "()Z", "setSecond", "(Z)V", "second$delegate", "submitted", "canContinue", "getCanContinue", "next", "", "confirm", "Lcom/aibrowser/desktop/security/DesktopResetPermit;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopResetConfirmation {
  private final MutableState typed$delegate = SnapshotStateKt.mutableStateOf$default("", null, 2, null);
  
  private final MutableState second$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
  
  private boolean submitted;
  
  @JvmField
  public static final int $stable = 8;
  
  public final String getTyped() {
    State state;
    return (String)(state = (State)this.typed$delegate).getValue();
  }
  
  public final void setTyped(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "<set-?>");
    MutableState mutableState = this.typed$delegate;
    paramString = paramString;
    mutableState.setValue(paramString);
  }
  
  public final boolean getSecond() {
    State state;
    return ((Boolean)(state = (State)this.second$delegate).getValue()).booleanValue();
  }
  
  public final boolean getCanContinue() {
    return (!getSecond() && !this.submitted && Intrinsics.areEqual(getTyped(), "RESET BROWSER"));
  }
  
  public final void next() {
    if (getCanContinue()) {
      setTyped("");
      boolean bool = true;
      DesktopResetConfirmation desktopResetConfirmation;
      MutableState mutableState = (desktopResetConfirmation = this).second$delegate;
      Boolean bool1 = Boolean.TRUE;
      mutableState.setValue(bool1);
    } 
  }
  
  public final DesktopResetPermit confirm() {
    if (!getSecond() || this.submitted)
      return null; 
    this.submitted = true;
    return new DesktopResetPermit();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopResetConfirmation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */