package com.aibrowser.desktop;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.SearchKt;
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
public final class ComposableSingletons$DesktopPrivateSearchPanelKt {
  public static final ComposableSingletons$DesktopPrivateSearchPanelKt INSTANCE = new ComposableSingletons$DesktopPrivateSearchPanelKt();
  
  private static Function2<Composer, Integer, Unit> lambda$1029185836 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1029185836, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda_1029185836$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$653352365 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(653352365, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda_653352365$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-1863869163 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-1863869163, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda__1863869163$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$135079973 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(135079973, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda_135079973$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-644653458 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-644653458, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda__644653458$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$940246712 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(940246712, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda_940246712$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-998612896 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-998612896, false, (Function)ComposableSingletons$DesktopPrivateSearchPanelKt::lambda__998612896$lambda$0);
  
  public static Function2<Composer, Integer, Unit> getLambda$1029185836$AI_Browser_desktop_app() {
    return lambda$1029185836;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$653352365$AI_Browser_desktop_app() {
    return lambda$653352365;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-1863869163$AI_Browser_desktop_app() {
    return lambda$-1863869163;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$135079973$AI_Browser_desktop_app() {
    return lambda$135079973;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-644653458$AI_Browser_desktop_app() {
    return lambda$-644653458;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$940246712$AI_Browser_desktop_app() {
    return lambda$940246712;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-998612896$AI_Browser_desktop_app() {
    return lambda$-998612896;
  }
  
  private static final Unit lambda_1029185836$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Search the web privately", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_653352365$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.getDefault()), null, SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(20.0F)), 0L, paramComposer, 432, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__1863869163$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Search", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_135079973$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(LockKt.getLock(Icons.getDefault()), null, SizeKt.size-3ABfNKs(PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(10.0F)), Dp.constructor-impl(24.0F)), 0L, paramComposer, 432, 8);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__644653458$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Close search", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_940246712$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Limit to site", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__998612896$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$OutlinedButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Apply", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopPrivateSearchPanelKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */