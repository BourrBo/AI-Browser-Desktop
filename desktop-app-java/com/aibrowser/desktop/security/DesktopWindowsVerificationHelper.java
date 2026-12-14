package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000(\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\000\bà\001\030\0002\0020\001J(\020\002\032\0060\003j\002`\0042\006\020\005\032\0020\0062\022\020\007\032\016\022\004\022\0020\t\022\004\022\0020\n0\bH&¨\006\013À\006\003"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;", "", "start", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "purpose", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "complete", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "", "AI Browser:desktop-app"})
public interface DesktopWindowsVerificationHelper {
  AutoCloseable start(DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, Function1<? super WindowsVerificationResult, Unit> paramFunction1);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsVerificationHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */