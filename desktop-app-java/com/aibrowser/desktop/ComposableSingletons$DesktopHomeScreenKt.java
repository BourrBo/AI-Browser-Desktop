package com.aibrowser.desktop;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopHomeScreenKt {
  public static final ComposableSingletons$DesktopHomeScreenKt INSTANCE = new ComposableSingletons$DesktopHomeScreenKt();
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$1945576021 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1945576021, false, (Function)ComposableSingletons$DesktopHomeScreenKt::lambda_1945576021$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-643531430 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-643531430, false, (Function)ComposableSingletons$DesktopHomeScreenKt::lambda__643531430$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-796258340 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-796258340, false, (Function)ComposableSingletons$DesktopHomeScreenKt::lambda__796258340$lambda$0);
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$1945576021$AI_Browser_desktop_app() {
    return lambda$1945576021;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-643531430$AI_Browser_desktop_app() {
    return lambda$-643531430;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-796258340$AI_Browser_desktop_app() {
    return lambda$-796258340;
  }
  
  private static final Unit lambda_1945576021$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Search", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__643531430$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Open offline AI", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__796258340$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Privacy settings", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopHomeScreenKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */