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
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000R\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\003\n\002\020\016\n\002\b\002\n\002\030\002\n\000\b\007\030\000 \0342\0020\001:\001\034B\033\b\000\022\006\020\002\032\0020\003\022\b\020\004\032\004\030\0010\005¢\006\004\b\006\020\007B\025\b\026\022\n\b\002\020\004\032\004\030\0010\005¢\006\004\b\006\020\bB\033\b\020\022\b\020\004\032\004\030\0010\005\022\006\020\t\032\0020\n¢\006\004\b\006\020\013J\016\020\016\032\0020\017H@¢\006\002\020\020J\026\020\021\032\0020\0222\006\020\023\032\0020\024H@¢\006\002\020\025J\020\020\026\032\0020\027H@¢\006\004\b\030\020\020J\020\020\031\032\0020\0272\b\b\002\020\032\032\0020\033R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\f\032\0020\rX\004¢\006\002\n\000Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\000¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/security/WindowsUserVerification;", "Lcom/aibrowser/desktop/security/DesktopPlatformQuickUnlock;", "helper", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;", "dialogs", "Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;)V", "(Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;)V", "owners", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;", "(Lcom/aibrowser/desktop/security/DesktopOwnedDialogGuard;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;)V", "adapter", "Lcom/aibrowser/desktop/security/DesktopWindowsQuickUnlock;", "isAvailable", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "Lcom/aibrowser/desktop/security/DesktopPlatformAuthentication;", "request", "Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;", "(Lcom/aibrowser/desktop/security/DesktopAppLockPlatformRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifySavedPassword", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "verifySavedPassword$AI_Browser_desktop_app", "verify", "prompt", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsUserVerification implements DesktopPlatformQuickUnlock {
  public static final Companion Companion = new Companion((byte)0);
  
  private final DesktopWindowsVerificationHelper helper;
  
  private final DesktopWindowsQuickUnlock adapter;
  
  @JvmField
  public static final int $stable = DesktopWindowsQuickUnlock.$stable;
  
  private WindowsUserVerification(DesktopWindowsVerificationHelper paramDesktopWindowsVerificationHelper, DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard) {
    this.helper = paramDesktopWindowsVerificationHelper;
    this.adapter = new DesktopWindowsQuickUnlock(this.helper, paramDesktopOwnedDialogGuard);
  }
  
  private WindowsUserVerification(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard) {
    this(paramDesktopOwnedDialogGuard, WindowsUserVerification::_init_$lambda$0);
  }
  
  public WindowsUserVerification(DesktopOwnedDialogGuard paramDesktopOwnedDialogGuard, DesktopWindowsVerificationOwnerProvider paramDesktopWindowsVerificationOwnerProvider) {
    this(new DesktopWindowsOwnedVerificationHelper(paramDesktopWindowsVerificationOwnerProvider, DesktopNativeVerificationWindowFacts.INSTANCE, WindowsUserVerification::_init_$lambda$1), paramDesktopOwnedDialogGuard);
  }
  
  public final Object isAvailable(Continuation<? super Boolean> paramContinuation) {
    return this.adapter.isAvailable(paramContinuation);
  }
  
  public final Object authenticate(DesktopAppLockPlatformRequest paramDesktopAppLockPlatformRequest, Continuation<? super DesktopPlatformAuthentication> paramContinuation) {
    return this.adapter.authenticate(paramDesktopAppLockPlatformRequest, paramContinuation);
  }
  
  public final Object verifySavedPassword$AI_Browser_desktop_app(Continuation<? super WindowsVerificationResult> paramContinuation) {
    return this.adapter.exchange$AI_Browser_desktop_app(DesktopWindowsVerificationPurpose.SAVED_PASSWORD, paramContinuation);
  }
  
  private static final DesktopWindowsVerificationOwner _init_$lambda$0() {
    return null;
  }
  
  private static final Process _init_$lambda$1$0(long paramLong, Function0 paramFunction0, DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose) {
    Intrinsics.checkNotNullParameter(paramDesktopWindowsVerificationPurpose, "purpose");
    return Companion.access$launchHelper(Companion, paramDesktopWindowsVerificationPurpose, paramLong, paramFunction0);
  }
  
  private static final DesktopWindowsVerificationHelper _init_$lambda$1(long paramLong, Function0 paramFunction0) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 'stillCurrent'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: new com/aibrowser/desktop/security/DesktopWindowsVerificationProcess
    //   9: dup
    //   10: aconst_null
    //   11: aload_2
    //   12: lload_0
    //   13: aload_2
    //   14: <illegal opcode> invoke : (JLkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;
    //   19: iconst_1
    //   20: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;I)V
    //   23: checkcast com/aibrowser/desktop/security/DesktopWindowsVerificationHelper
    //   26: areturn
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\t\n\000\n\002\030\002\n\002\020\013\n\000\n\002\020$\n\002\020\016\n\002\b\002\n\002\020 \n\002\b\004\n\002\030\002\n\002\b\t\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J(\020\004\032\004\030\0010\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\f\020\n\032\b\022\004\022\0020\f0\013H\002J\031\020\r\032\016\022\004\022\0020\017\022\004\022\0020\0170\016H\000¢\006\002\b\020J/\020\021\032\b\022\004\022\0020\0170\0222\006\020\006\032\0020\0072\b\b\002\020\023\032\0020\0172\b\b\002\020\024\032\0020\tH\000¢\006\002\b\025J\025\020\026\032\0020\0272\006\020\030\032\0020\017H\000¢\006\002\b\031J\035\020\033\032\0020\0172\006\020\034\032\0020\0172\006\020\035\032\0020\017H\000¢\006\002\b\036R\016\020\032\032\0020\017XT¢\006\002\n\000R\016\020\037\032\0020\017XT¢\006\002\n\000¨\006 "}, d2 = {"Lcom/aibrowser/desktop/security/WindowsUserVerification$Companion;", "", "<init>", "()V", "launchHelper", "Ljava/lang/Process;", "purpose", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "hwnd", "", "stillCurrent", "Lkotlin/Function0;", "", "verificationEnvironment", "", "", "verificationEnvironment$AI_Browser_desktop_app", "verificationCommand", "", "platformScript", "ownerHwnd", "verificationCommand$AI_Browser_desktop_app", "parseResult", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "output", "parseResult$AI_Browser_desktop_app", "RESULT_PREFIX", "verificationResultScript", "availabilityCall", "requestCall", "verificationResultScript$AI_Browser_desktop_app", "VERIFICATION_SCRIPT", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static WindowsVerificationResult parseResult$AI_Browser_desktop_app(String param1String) {
      Intrinsics.checkNotNullParameter(param1String, "output");
      if (param1String.length() > 4096)
        return WindowsVerificationResult.FAILED; 
      List list;
      (String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(param1String), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0)));
      String str;
      if ((str = str = (String)(((String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(param1String), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0))) != null) ? StringsKt.removePrefix((String)CollectionsKt.singleOrNull(list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(param1String), WindowsUserVerification$Companion$parseResult$results$1.INSTANCE), Companion::parseResult$lambda$0))), "AI_BROWSER_VERIFICATION=") : null)) != null)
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
    
    private static final boolean parseResult$lambda$0(String param1String) {
      Intrinsics.checkNotNullParameter(param1String, "it");
      return StringsKt.startsWith$default(param1String, "AI_BROWSER_VERIFICATION=", false, 2, null);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\WindowsUserVerification.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */