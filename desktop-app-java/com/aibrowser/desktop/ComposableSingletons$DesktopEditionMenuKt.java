package com.aibrowser.desktop;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.MoreVertKt;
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

@Metadata(mv = {2, 4, 0}, k = 3, xi = 48)
public final class ComposableSingletons$DesktopEditionMenuKt {
  public static final ComposableSingletons$DesktopEditionMenuKt INSTANCE = new ComposableSingletons$DesktopEditionMenuKt();
  
  private static Function2<Composer, Integer, Unit> lambda$-1334872414 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1334872414, false, (Function)ComposableSingletons$DesktopEditionMenuKt::lambda__1334872414$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$1069136921 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1069136921, false, (Function)ComposableSingletons$DesktopEditionMenuKt::lambda_1069136921$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$-1451036478 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1451036478, false, (Function)ComposableSingletons$DesktopEditionMenuKt::lambda__1451036478$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$-470285696 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-470285696, false, (Function)ComposableSingletons$DesktopEditionMenuKt::lambda__470285696$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$-2127393953 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-2127393953, false, (Function)ComposableSingletons$DesktopEditionMenuKt::lambda__2127393953$lambda$0);
  
  public static Function2<Composer, Integer, Unit> getLambda$-1334872414$AI_Browser_desktop_app() {
    return lambda$-1334872414;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$1069136921$AI_Browser_desktop_app() {
    return lambda$1069136921;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$-1451036478$AI_Browser_desktop_app() {
    return lambda$-1451036478;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$-470285696$AI_Browser_desktop_app() {
    return lambda$-470285696;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$-2127393953$AI_Browser_desktop_app() {
    return lambda$-2127393953;
  }
  
  private static final Unit lambda__1334872414$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(MoreVertKt.getMoreVert(Icons.getDefault()), "Browser menu", SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(20.0F)), 0L, paramComposer, 432, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1069136921$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Home", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1451036478$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Forward", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__470285696$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("New tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__2127393953$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("New private tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopEditionMenuKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */