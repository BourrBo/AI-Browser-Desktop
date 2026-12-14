package com.aibrowser.desktop;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopPrivateSearchResultsKt {
  public static final ComposableSingletons$DesktopPrivateSearchResultsKt INSTANCE = new ComposableSingletons$DesktopPrivateSearchResultsKt();
  
  private static Function2<Composer, Integer, Unit> lambda$-876226729 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-876226729, false, (Function)ComposableSingletons$DesktopPrivateSearchResultsKt::lambda__876226729$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$779014402 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(779014402, false, (Function)ComposableSingletons$DesktopPrivateSearchResultsKt::lambda_779014402$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$883232237 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(883232237, false, (Function)ComposableSingletons$DesktopPrivateSearchResultsKt::lambda_883232237$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$393638175 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(393638175, false, (Function)ComposableSingletons$DesktopPrivateSearchResultsKt::lambda_393638175$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1363026147 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1363026147, false, (Function)ComposableSingletons$DesktopPrivateSearchResultsKt::lambda__1363026147$lambda$0);
  
  public static Function2<Composer, Integer, Unit> getLambda$-876226729$AI_Browser_desktop_app() {
    return lambda$-876226729;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$779014402$AI_Browser_desktop_app() {
    return lambda$779014402;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$883232237$AI_Browser_desktop_app() {
    return lambda$883232237;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$393638175$AI_Browser_desktop_app() {
    return lambda$393638175;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1363026147$AI_Browser_desktop_app() {
    return lambda$-1363026147;
  }
  
  private static final Unit lambda__876226729$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(PlayArrowKt.getPlayArrow(Icons.getDefault()), "Play video", SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(10.0F)), Dp.constructor-impl(28.0F)), 0L, paramComposer, 432, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_779014402$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Open", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_883232237$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("New tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_393638175$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Previous", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1363026147$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Next", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopPrivateSearchResultsKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */