package com.aibrowser.desktop;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.material.icons.filled.SmartToyKt;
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
public final class ComposableSingletons$DesktopEditionSidebarKt {
  public static final ComposableSingletons$DesktopEditionSidebarKt INSTANCE = new ComposableSingletons$DesktopEditionSidebarKt();
  
  private static Function2<Composer, Integer, Unit> lambda$-609403223 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-609403223, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda__609403223$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$-89582012 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(-89582012, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda__89582012$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$1599721258 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1599721258, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_1599721258$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$1804865569 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1804865569, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_1804865569$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$423337398 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(423337398, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_423337398$lambda$0);
  
  private static Function3<RowScope, Composer, Integer, Unit> lambda$681413741 = (Function3<RowScope, Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(681413741, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_681413741$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$484003889 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(484003889, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_484003889$lambda$0);
  
  private static Function2<Composer, Integer, Unit> lambda$1385071824 = (Function2<Composer, Integer, Unit>)ComposableLambdaKt.composableLambdaInstance$5f26acf7(1385071824, false, (Function)ComposableSingletons$DesktopEditionSidebarKt::lambda_1385071824$lambda$0);
  
  public static Function2<Composer, Integer, Unit> getLambda$-609403223$AI_Browser_desktop_app() {
    return lambda$-609403223;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$-89582012$AI_Browser_desktop_app() {
    return lambda$-89582012;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$1599721258$AI_Browser_desktop_app() {
    return lambda$1599721258;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$1804865569$AI_Browser_desktop_app() {
    return lambda$1804865569;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$423337398$AI_Browser_desktop_app() {
    return lambda$423337398;
  }
  
  public static Function3<RowScope, Composer, Integer, Unit> getLambda$681413741$AI_Browser_desktop_app() {
    return lambda$681413741;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$484003889$AI_Browser_desktop_app() {
    return lambda$484003889;
  }
  
  public static Function2<Composer, Integer, Unit> getLambda$1385071824$AI_Browser_desktop_app() {
    return lambda$1385071824;
  }
  
  private static final Unit lambda__609403223$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.getDefault()), "New tab", null, 0L, paramComposer, 48, 12);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda__89582012$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$Button");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.getDefault()), null, SizeKt.size-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(18.0F)), 0L, paramComposer, 432, 8);
      TextKt.Text-Nvy7gAk("New tab", PaddingKt.padding-qDBjuR0$default$1e752774((Modifier)Modifier.Companion, Dp.constructor-impl(8.0F), 0.0F, 0.0F, 0.0F, 14), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 54, 0, 262140);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1599721258$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(SmartToyKt.getSmartToy(Icons.getDefault()), "Offline AI", null, 0L, paramComposer, 48, 12);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1804865569$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      IconKt.Icon-ww6aTOc(SettingsKt.getSettings(Icons.getDefault()), "Settings", null, 0L, paramComposer, 48, 12);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_423337398$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Offline AI", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_681413741$lambda$0(RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Settings", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_484003889$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Manage group", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit lambda_1385071824$lambda$0(Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk("Close tab", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 6, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ComposableSingletons$DesktopEditionSidebarKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */