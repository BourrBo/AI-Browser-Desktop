package com.aibrowser.desktop;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopPasswordPanelKt {
  public static final ComposableSingletons$DesktopPasswordPanelKt INSTANCE = new ComposableSingletons$DesktopPasswordPanelKt();
  
  private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$-555598853 = (Function3<LazyItemScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-555598853, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda__555598853$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$-912404788 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-912404788, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda__912404788$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$1296719693 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1296719693, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda_1296719693$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1674757212 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1674757212, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda__1674757212$lambda$0);
  
  private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$-1866080554 = (Function3<LazyItemScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1866080554, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda__1866080554$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$1074915926 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1074915926, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda_1074915926$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$1415040788 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1415040788, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda_1415040788$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$441665469 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(441665469, false, (Function)ComposableSingletons$DesktopPasswordPanelKt::lambda_441665469$lambda$0);
  
  public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$-555598853$AI_Browser_desktop_app() {
    return lambda$-555598853;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$-912404788$AI_Browser_desktop_app() {
    return lambda$-912404788;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$1296719693$AI_Browser_desktop_app() {
    return lambda$1296719693;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1674757212$AI_Browser_desktop_app() {
    return lambda$-1674757212;
  }
  
  public static Function3<LazyItemScope, Composer, Integer, Unit> getLambda$-1866080554$AI_Browser_desktop_app() {
    return lambda$-1866080554;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$1074915926$AI_Browser_desktop_app() {
    return lambda$1074915926;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$1415040788$AI_Browser_desktop_app() {
    return lambda$1415040788;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$441665469$AI_Browser_desktop_app() {
    return lambda$441665469;
  }
  
  private static final Unit lambda__555598853$lambda$0(LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Passwords are encrypted for the current Windows account, require Windows Hello or device verification before access, and fill only on the exact saved HTTPS origin.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.getTypography(paramComposer, 6).getBodySmall(), paramComposer, 0, 0, 131070);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__912404788$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Username", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1296719693$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Password", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1674757212$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Save for current site", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1866080554$lambda$0(LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Saved logins", null, 0L, null, 0L, null, FontWeight.access$getSemiBold$cp(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 1572870, 0, 262078);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1074915926$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Fill", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1415040788$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Copy", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_441665469$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Delete", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopPasswordPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */