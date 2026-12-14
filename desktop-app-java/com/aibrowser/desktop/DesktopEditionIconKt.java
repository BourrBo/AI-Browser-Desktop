package com.aibrowser.desktop;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.DesktopSvgResources_desktopKt;
import androidx.compose.ui.res.Resources_desktopKt;
import androidx.compose.ui.unit.Density;
import com.aibrowser.core.branding.BrowserEdition;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\024\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\032\033\020\000\032\004\030\0010\0012\006\020\002\032\0020\003H\001b\002\b\005¢\006\002\020\004¨\006\006"}, d2 = {"desktopEditionWindowIcon", "Landroidx/compose/ui/graphics/painter/Painter;", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "(Lcom/aibrowser/core/branding/BrowserEdition;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/painter/Painter;", "Landroidx/compose/runtime/Composable;", "AI Browser:desktop-app"})
public final class DesktopEditionIconKt {
  public static final Painter desktopEditionWindowIcon(BrowserEdition paramBrowserEdition, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramBrowserEdition, "edition");
    paramComposer.startReplaceGroup(-1823165022);
    if (paramBrowserEdition == BrowserEdition.ORIGINAL) {
      paramComposer.endReplaceGroup();
      return null;
    } 
    CompositionLocal compositionLocal = (CompositionLocal)CompositionLocalsKt.getLocalDensity();
    Composer composer;
    Object object1 = object1 = (composer = paramComposer).consume(compositionLocal);
    composer = paramComposer;
    int i = (paramComposer.changed(((Enum)paramBrowserEdition).ordinal()) ? 1 : 0) | paramComposer.changed(object1);
    Object object2 = composer.rememberedValue();
    String str;
    InputStream inputStream = Resources_desktopKt.openResource(str = "browser-edition-icon.svg");
    object2 = null;
    try {
      InputStream inputStream1;
      Painter painter = DesktopSvgResources_desktopKt.loadSvgPainter(inputStream1 = inputStream, (Density)object1);
    } catch (Throwable throwable) {
      object2 = paramComposer = null;
      throw paramComposer;
    } finally {
      CloseableKt.closeFinally(inputStream, (Throwable)object2);
    } 
    Painter painter1 = painter;
    composer.updateRememberedValue(painter1);
    Painter painter2 = (i != 0 || object2 == Composer.Companion.getEmpty()) ? painter1 : (Painter)object2;
    paramComposer.endReplaceGroup();
    return (Painter)object1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionIconKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */