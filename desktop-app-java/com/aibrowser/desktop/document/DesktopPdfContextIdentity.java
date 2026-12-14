package com.aibrowser.desktop.document;

import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\030\020\004\032\0020\0052\006\020\006\032\0020\0072\b\020\b\032\004\030\0010\007Ê\001\f\b\n\022\b\b\013\022\004\b\003\020\002¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/document/DesktopPdfContextIdentity;", "", "<init>", "()V", "matches", "", "requested", "Lcom/aibrowser/desktop/model/DesktopTab;", "current", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfContextIdentity {
  public static final DesktopPdfContextIdentity INSTANCE = new DesktopPdfContextIdentity();
  
  public static boolean matches(DesktopTab paramDesktopTab1, DesktopTab paramDesktopTab2) {
    Intrinsics.checkNotNullParameter(paramDesktopTab1, "requested");
    return (paramDesktopTab2 != null && !paramDesktopTab1.getPrivate() && !paramDesktopTab2.getPrivate() && Intrinsics.areEqual(paramDesktopTab2.getId(), paramDesktopTab1.getId()) && Intrinsics.areEqual(paramDesktopTab2.getUrl(), paramDesktopTab1.getUrl()) && Intrinsics.areEqual(paramDesktopTab2.getMainDocumentUrl(), paramDesktopTab1.getMainDocumentUrl()) && Intrinsics.areEqual(paramDesktopTab2.getMainDocumentMimeType(), paramDesktopTab1.getMainDocumentMimeType()));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\document\DesktopPdfContextIdentity.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */