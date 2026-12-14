package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockResult;
import com.aibrowser.desktop.security.DesktopAppLockTimeout;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\034\n\000\n\002\020 \n\002\030\002\n\002\030\002\n\002\020\016\n\002\b\004\n\002\030\002\n\000\032\020\020\007\032\0020\0042\006\020\b\032\0020\tH\000\"&\020\000\032\024\022\020\022\016\022\004\022\0020\003\022\004\022\0020\0040\0020\001X\004¢\006\b\n\000\032\004\b\005\020\006¨\006\n"}, d2 = {"desktopLockTimeoutChoices", "", "Lkotlin/Pair;", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "", "getDesktopLockTimeoutChoices", "()Ljava/util/List;", "desktopLockResultMessage", "result", "Lcom/aibrowser/desktop/security/DesktopAppLockResult;", "AI Browser:desktop-app"})
public final class DesktopAppLockActionsKt {
  private static final List<Pair<DesktopAppLockTimeout, String>> desktopLockTimeoutChoices;
  
  public static final List<Pair<DesktopAppLockTimeout, String>> getDesktopLockTimeoutChoices() {
    return desktopLockTimeoutChoices;
  }
  
  public static final String desktopLockResultMessage(DesktopAppLockResult paramDesktopAppLockResult) {
    Intrinsics.checkNotNullParameter(paramDesktopAppLockResult, "result");
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopAppLockResult.ordinal()]) {
      case 1:
        return "Browser lock updated.";
      case 2:
        return "Password not accepted. Try again.";
      case 3:
        return "Use 12–128 Unicode code points. Spaces remain significant.";
      case 4:
        return "The new passwords do not match exactly.";
      case 5:
        return "Too many attempts. Wait for the cooldown before trying again.";
      case 6:
        return "Windows verification was not completed. Try again, or use your master password if one is configured.";
      case 7:
        return "Browser lock data cannot be read safely. Reset the browser or exit.";
      case 8:
        return "A verification is already in progress.";
      case 9:
      case 10:
        return "The change could not be completed. The browser remains protected.";
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  static {
    Pair[] arrayOfPair;
    (arrayOfPair = new Pair[4])[0] = TuplesKt.to(DesktopAppLockTimeout.IMMEDIATELY, "Immediately");
    arrayOfPair[1] = TuplesKt.to(DesktopAppLockTimeout.ONE_MINUTE, "1 minute");
    arrayOfPair[2] = TuplesKt.to(DesktopAppLockTimeout.FIVE_MINUTES, "5 minutes");
    arrayOfPair[3] = TuplesKt.to(DesktopAppLockTimeout.FIFTEEN_MINUTES, "15 minutes");
    desktopLockTimeoutChoices = CollectionsKt.listOf((Object[])arrayOfPair);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockActionsKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */