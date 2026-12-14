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
public final class ComposableSingletons$DesktopWebAppsPanelKt {
  public static final ComposableSingletons$DesktopWebAppsPanelKt INSTANCE = new ComposableSingletons$DesktopWebAppsPanelKt();
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$691398683 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(691398683, false, (Function)ComposableSingletons$DesktopWebAppsPanelKt::lambda_691398683$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1530305575 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1530305575, false, (Function)ComposableSingletons$DesktopWebAppsPanelKt::lambda__1530305575$lambda$0);
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$691398683$AI_Browser_desktop_app() {
    return lambda$691398683;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1530305575$AI_Browser_desktop_app() {
    return lambda$-1530305575;
  }
  
  private static final Unit lambda_691398683$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Open", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1530305575$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Remove", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopWebAppsPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */