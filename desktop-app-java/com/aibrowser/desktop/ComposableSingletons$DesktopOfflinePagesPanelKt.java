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
public final class ComposableSingletons$DesktopOfflinePagesPanelKt {
  public static final ComposableSingletons$DesktopOfflinePagesPanelKt INSTANCE = new ComposableSingletons$DesktopOfflinePagesPanelKt();
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1830618011 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1830618011, false, (Function)ComposableSingletons$DesktopOfflinePagesPanelKt::lambda__1830618011$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1388140125 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1388140125, false, (Function)ComposableSingletons$DesktopOfflinePagesPanelKt::lambda__1388140125$lambda$0);
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1830618011$AI_Browser_desktop_app() {
    return lambda$-1830618011;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1388140125$AI_Browser_desktop_app() {
    return lambda$-1388140125;
  }
  
  private static final Unit lambda__1830618011$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Open", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1388140125$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Delete", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopOfflinePagesPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */