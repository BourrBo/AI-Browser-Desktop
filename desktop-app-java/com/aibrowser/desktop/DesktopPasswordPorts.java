package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopPasswordRecord;
import com.aibrowser.desktop.security.DesktopPasswordVault;
import com.aibrowser.desktop.security.WindowsUserVerification;
import com.aibrowser.desktop.security.WindowsVerificationResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\016\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\017\n\002\030\002\n\000\b\001\030\0002\0020\001Bg\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\036\b\002\020\006\032\030\b\001\022\n\022\b\022\004\022\0020\t0\b\022\006\022\004\030\0010\0010\007\022\026\b\002\020\n\032\020\022\004\022\0020\013\022\006\022\004\030\0010\f0\007\022\b\b\002\020\r\032\0020\016\022\b\b\002\020\017\032\0020\020¢\006\004\b\021\020\022R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\023\020\024R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\025\020\026R)\020\006\032\030\b\001\022\n\022\b\022\004\022\0020\t0\b\022\006\022\004\030\0010\0010\007¢\006\n\n\002\020\031\032\004\b\027\020\030R\037\020\n\032\020\022\004\022\0020\013\022\006\022\004\030\0010\f0\007¢\006\b\n\000\032\004\b\032\020\030R\021\020\r\032\0020\016¢\006\b\n\000\032\004\b\033\020\034R\021\020\017\032\0020\020¢\006\b\n\000\032\004\b\035\020\036Ê\001\f\b \022\b\b!\022\004\b\003\020\000¨\006\037"}, d2 = {"Lcom/aibrowser/desktop/DesktopPasswordPorts;", "", "vault", "Lcom/aibrowser/desktop/security/DesktopPasswordVault;", "userVerification", "Lcom/aibrowser/desktop/security/WindowsUserVerification;", "verifyAccess", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "lookup", "", "Lcom/aibrowser/desktop/security/DesktopPasswordRecord;", "clipboard", "Lcom/aibrowser/desktop/DesktopPasswordClipboard;", "authorization", "Lcom/aibrowser/desktop/DesktopPasswordAuthorizationPorts;", "<init>", "(Lcom/aibrowser/desktop/security/DesktopPasswordVault;Lcom/aibrowser/desktop/security/WindowsUserVerification;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/DesktopPasswordClipboard;Lcom/aibrowser/desktop/DesktopPasswordAuthorizationPorts;)V", "getVault", "()Lcom/aibrowser/desktop/security/DesktopPasswordVault;", "getUserVerification", "()Lcom/aibrowser/desktop/security/WindowsUserVerification;", "getVerifyAccess", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function1;", "getLookup", "getClipboard", "()Lcom/aibrowser/desktop/DesktopPasswordClipboard;", "getAuthorization", "()Lcom/aibrowser/desktop/DesktopPasswordAuthorizationPorts;", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPasswordPorts {
  private final DesktopPasswordVault vault;
  
  private final WindowsUserVerification userVerification;
  
  private final Function1<Continuation<? super WindowsVerificationResult>, Object> verifyAccess;
  
  private final Function1<String, DesktopPasswordRecord> lookup;
  
  private final DesktopPasswordClipboard clipboard;
  
  private final DesktopPasswordAuthorizationPorts authorization;
  
  private DesktopPasswordPorts(DesktopPasswordVault paramDesktopPasswordVault, WindowsUserVerification paramWindowsUserVerification, Function1<? super Continuation<? super WindowsVerificationResult>, ? extends Object> paramFunction1, Function1<? super String, DesktopPasswordRecord> paramFunction11, DesktopPasswordClipboard paramDesktopPasswordClipboard, DesktopPasswordAuthorizationPorts paramDesktopPasswordAuthorizationPorts) {
    this.vault = paramDesktopPasswordVault;
    this.userVerification = paramWindowsUserVerification;
    this.verifyAccess = (Function1)paramFunction1;
    this.lookup = (Function1)paramFunction11;
    this.clipboard = paramDesktopPasswordClipboard;
    this.authorization = paramDesktopPasswordAuthorizationPorts;
  }
  
  public final DesktopPasswordVault getVault() {
    return this.vault;
  }
  
  public final WindowsUserVerification getUserVerification() {
    return this.userVerification;
  }
  
  public final Function1<Continuation<? super WindowsVerificationResult>, Object> getVerifyAccess() {
    return this.verifyAccess;
  }
  
  public final Function1<String, DesktopPasswordRecord> getLookup() {
    return this.lookup;
  }
  
  public final DesktopPasswordClipboard getClipboard() {
    return this.clipboard;
  }
  
  public final DesktopPasswordAuthorizationPorts getAuthorization() {
    return this.authorization;
  }
  
  public DesktopPasswordPorts() {
    this(null, null, null, null, null, null, 63);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPasswordPorts.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */