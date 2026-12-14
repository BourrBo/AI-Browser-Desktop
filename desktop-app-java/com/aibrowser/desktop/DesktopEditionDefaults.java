package com.aibrowser.desktop;

import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.model.DesktopProfile;
import com.aibrowser.desktop.model.DesktopSettings;
import com.aibrowser.desktop.model.DesktopThemePreference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\036\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007Ê\001\f\b\t\022\b\b\n\022\004\b\003\020\002¨\006\b"}, d2 = {"Lcom/aibrowser/desktop/DesktopEditionDefaults;", "", "<init>", "()V", "initialProfile", "Lcom/aibrowser/desktop/model/DesktopProfile;", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopEditionDefaults {
  public static final DesktopEditionDefaults INSTANCE = new DesktopEditionDefaults();
  
  public static DesktopProfile initialProfile(BrowserEdition paramBrowserEdition) {
    Intrinsics.checkNotNullParameter(paramBrowserEdition, "edition");
    return new DesktopProfile(0, null, null, null, null, null, null, null, null, null, new DesktopSettings(DesktopThemePreference.valueOf(paramBrowserEdition.getIdentity().getDefaultTheme()), false, false, null, null, null, false, null, false, false, false, false, false, null, null, null, 65534), 1023);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionDefaults.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */