package com.aibrowser.desktop;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\b\n\002\020\031\n\000\n\002\020\002\n\000\n\002\020\016\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B\007¢\006\004\b\002\020\003J\006\020\021\032\0020\022J\006\020\023\032\0020\024J\n\020\025\032\0020\026H\004R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R+\020\n\032\0020\t2\006\020\b\032\0020\t8F@FX\002¢\006\022\n\004\b\017\020\020\032\004\b\013\020\f\"\004\b\r\020\016Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\002¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/DesktopLockPasswordEntry;", "", "<init>", "()V", "text", "Landroidx/compose/foundation/text/input/TextFieldState;", "getText", "()Landroidx/compose/foundation/text/input/TextFieldState;", "<set-?>", "", "revealed", "getRevealed", "()Z", "setRevealed", "(Z)V", "revealed$delegate", "Landroidx/compose/runtime/MutableState;", "take", "", "clear", "", "toString", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopLockPasswordEntry {
  private final TextFieldState text = new TextFieldState(null, 0L, 3);
  
  private final MutableState revealed$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, null, 2, null);
  
  public final TextFieldState getText() {
    return this.text;
  }
  
  public final boolean getRevealed() {
    State state;
    return ((Boolean)(state = (State)this.revealed$delegate).getValue()).booleanValue();
  }
  
  public final void setRevealed(boolean paramBoolean) {
    MutableState mutableState = this.revealed$delegate;
    Boolean bool = Boolean.valueOf(paramBoolean);
    mutableState.setValue(bool);
  }
  
  public final char[] take() {
    byte b = 0;
    int i;
    char[] arrayOfChar2 = new char[i = this.text.getText().length()];
    while (b < i) {
      byte b1 = b;
      arrayOfChar2[b1] = this.text.getText().charAt(b1);
      b++;
    } 
    char[] arrayOfChar1 = arrayOfChar2;
    clear();
    return arrayOfChar1;
  }
  
  public final void clear() {
    TextFieldState textFieldState;
    TextFieldBuffer textFieldBuffer = (textFieldState = this.text).startEdit();
    try {
      TextFieldBuffer textFieldBuffer1;
      (textFieldBuffer1 = textFieldBuffer).replace(0, textFieldBuffer1.getLength(), "");
      textFieldState.commitEdit(textFieldBuffer);
    } finally {
      textFieldState.finishEditing();
    } 
    this.text.getUndoState().clearHistory();
    setRevealed(false);
  }
  
  public final String toString() {
    return "DesktopLockPasswordEntry(redacted)";
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopLockPasswordEntry.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */