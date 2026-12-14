package com.aibrowser.desktop.security;

import java.nio.file.Path;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\002\020\013\n\000\n\002\020$\n\002\020\016\n\002\b\002\n\002\020 \n\002\b\004\n\002\030\002\n\002\b\t\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J(\020\004\032\004\030\0010\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\f\020\n\032\b\022\004\022\0020\f0\013H\002J\031\020\r\032\016\022\004\022\0020\017\022\004\022\0020\0170\016H\000¢\006\002\b\020J/\020\021\032\b\022\004\022\0020\0170\0222\006\020\006\032\0020\0072\b\b\002\020\023\032\0020\0172\b\b\002\020\024\032\0020\tH\000¢\006\002\b\025J\025\020\026\032\0020\0272\006\020\030\032\0020\017H\000¢\006\002\b\031J\035\020\033\032\0020\0172\006\020\034\032\0020\0172\006\020\035\032\0020\017H\000¢\006\002\b\036R\016\020\032\032\0020\017XT¢\006\002\n\000R\016\020\037\032\0020\017XT¢\006\002\n\000¨\006 "}, d2 = {"Lcom/aibrowser/desktop/security/WindowsUserVerification$Companion;", "", "<init>", "()V", "launchHelper", "Ljava/lang/Process;", "purpose", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "hwnd", "", "stillCurrent", "Lkotlin/Function0;", "", "verificationEnvironment", "", "", "verificationEnvironment$AI_Browser_desktop_app", "verificationCommand", "", "platformScript", "ownerHwnd", "verificationCommand$AI_Browser_desktop_app", "parseResult", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "output", "parseResult$AI_Browser_desktop_app", "RESULT_PREFIX", "verificationResultScript", "availabilityCall", "requestCall", "verificationResultScript$AI_Browser_desktop_app", "VERIFICATION_SCRIPT", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public static WindowsVerificationResult parseResult$AI_Browser_desktop_app(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "output");
    if (paramString.length() > 4096)
      return WindowsVerificationResult.FAILED; 
    List list;
    (String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(paramString), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0)));
    String str;
    if ((str = str = (String)(((String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(paramString), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0))) != null) ? StringsKt.removePrefix((String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(paramString), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0))), "AI_BROWSER_VERIFICATION=") : null)) != null)
      switch (str.hashCode()) {
        case 659453081:
          if (!str.equals("CANCELED"))
            break; 
          return WindowsVerificationResult.CANCELED;
        case 1487498288:
          if (!str.equals("UNAVAILABLE"))
            break; 
          return WindowsVerificationResult.UNAVAILABLE;
        case -1211756856:
          if (str.equals("VERIFIED"))
            return WindowsVerificationResult.VERIFIED; 
          break;
      }  
    return WindowsVerificationResult.FAILED;
  }
  
  private static final boolean parseResult$lambda$0(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    return StringsKt.startsWith$default(paramString, "AI_BROWSER_VERIFICATION=", false, 2, null);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\WindowsUserVerification$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */