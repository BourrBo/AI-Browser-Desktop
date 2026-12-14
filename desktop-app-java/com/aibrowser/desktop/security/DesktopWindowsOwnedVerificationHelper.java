package com.aibrowser.desktop.security;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000N\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\020\t\n\002\030\002\n\002\020\013\n\002\b\003\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\000\b\001\030\0002\0020\001B7\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\036\020\006\032\032\022\004\022\0020\b\022\n\022\b\022\004\022\0020\n0\t\022\004\022\0020\0010\007¢\006\004\b\013\020\fJ(\020\r\032\0060\016j\002`\0172\006\020\020\032\0020\0212\022\020\022\032\016\022\004\022\0020\024\022\004\022\0020\0250\023H\026R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R&\020\006\032\032\022\004\022\0020\b\022\n\022\b\022\004\022\0020\n0\t\022\004\022\0020\0010\007X\004¢\006\002\n\000Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\002¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopWindowsOwnedVerificationHelper;", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationHelper;", "owners", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;", "facts", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;", "helperForOwner", "Lkotlin/Function2;", "", "Lkotlin/Function0;", "", "<init>", "(Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationWindowFacts;Lkotlin/jvm/functions/Function2;)V", "start", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "purpose", "Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;", "complete", "Lkotlin/Function1;", "Lcom/aibrowser/desktop/security/WindowsVerificationResult;", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWindowsOwnedVerificationHelper implements DesktopWindowsVerificationHelper {
  private final DesktopWindowsVerificationOwnerProvider owners;
  
  private final DesktopWindowsVerificationWindowFacts facts;
  
  private final Function2<Long, Function0<Boolean>, DesktopWindowsVerificationHelper> helperForOwner;
  
  public DesktopWindowsOwnedVerificationHelper(DesktopWindowsVerificationOwnerProvider paramDesktopWindowsVerificationOwnerProvider, DesktopWindowsVerificationWindowFacts paramDesktopWindowsVerificationWindowFacts, Function2<? super Long, ? super Function0<Boolean>, ? extends DesktopWindowsVerificationHelper> paramFunction2) {
    this.owners = paramDesktopWindowsVerificationOwnerProvider;
    this.facts = paramDesktopWindowsVerificationWindowFacts;
    this.helperForOwner = (Function2)paramFunction2;
  }
  
  public final AutoCloseable start(DesktopWindowsVerificationPurpose paramDesktopWindowsVerificationPurpose, Function1<? super WindowsVerificationResult, Unit> paramFunction1) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'purpose'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'complete'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: getfield owners : Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwnerProvider;
    //   16: invokeinterface current : ()Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwner;
    //   21: astore_3
    //   22: goto -> 28
    //   25: pop
    //   26: aconst_null
    //   27: astore_3
    //   28: aload_3
    //   29: dup
    //   30: astore_3
    //   31: aload_0
    //   32: invokestatic start$valid : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwner;Lcom/aibrowser/desktop/security/DesktopWindowsOwnedVerificationHelper;)Z
    //   35: ifne -> 54
    //   38: aload_2
    //   39: getstatic com/aibrowser/desktop/security/WindowsVerificationResult.UNAVAILABLE : Lcom/aibrowser/desktop/security/WindowsVerificationResult;
    //   42: invokeinterface invoke : (Ljava/lang/Object;)Ljava/lang/Object;
    //   47: pop
    //   48: <illegal opcode> close : ()Ljava/lang/AutoCloseable;
    //   53: areturn
    //   54: aload_0
    //   55: getfield helperForOwner : Lkotlin/jvm/functions/Function2;
    //   58: aload_3
    //   59: dup
    //   60: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   63: invokevirtual getHwnd : ()J
    //   66: invokestatic valueOf : (J)Ljava/lang/Long;
    //   69: new com/aibrowser/desktop/security/DesktopWindowsOwnedVerificationHelper$start$2
    //   72: dup
    //   73: aload_3
    //   74: aload_0
    //   75: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwner;Lcom/aibrowser/desktop/security/DesktopWindowsOwnedVerificationHelper;)V
    //   78: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   83: checkcast com/aibrowser/desktop/security/DesktopWindowsVerificationHelper
    //   86: aload_1
    //   87: aload_2
    //   88: aload_3
    //   89: aload_0
    //   90: <illegal opcode> invoke : (Lkotlin/jvm/functions/Function1;Lcom/aibrowser/desktop/security/DesktopWindowsVerificationOwner;Lcom/aibrowser/desktop/security/DesktopWindowsOwnedVerificationHelper;)Lkotlin/jvm/functions/Function1;
    //   95: invokeinterface start : (Lcom/aibrowser/desktop/security/DesktopWindowsVerificationPurpose;Lkotlin/jvm/functions/Function1;)Ljava/lang/AutoCloseable;
    //   100: areturn
    // Exception table:
    //   from	to	target	type
    //   12	22	25	java/lang/Exception
  }
  
  private static final boolean start$valid(DesktopWindowsVerificationOwner paramDesktopWindowsVerificationOwner, DesktopWindowsOwnedVerificationHelper paramDesktopWindowsOwnedVerificationHelper) {
    boolean bool;
    try {
      bool = (paramDesktopWindowsVerificationOwner != null && paramDesktopWindowsOwnedVerificationHelper.owners.current() == paramDesktopWindowsVerificationOwner && DesktopWindowsVerificationOwnerKt.validWindowsVerificationOwner(paramDesktopWindowsVerificationOwner.getHwnd(), paramDesktopWindowsOwnedVerificationHelper.facts)) ? true : false;
    } catch (Exception exception) {
      bool = false;
    } 
    return bool;
  }
  
  private static final void start$lambda$0() {}
  
  private static final Unit start$lambda$1(Function1 paramFunction1, DesktopWindowsVerificationOwner paramDesktopWindowsVerificationOwner, DesktopWindowsOwnedVerificationHelper paramDesktopWindowsOwnedVerificationHelper, WindowsVerificationResult paramWindowsVerificationResult) {
    Intrinsics.checkNotNullParameter(paramWindowsVerificationResult, "result");
    paramFunction1.invoke(start$valid(paramDesktopWindowsVerificationOwner, paramDesktopWindowsOwnedVerificationHelper) ? paramWindowsVerificationResult : WindowsVerificationResult.UNAVAILABLE);
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopWindowsOwnedVerificationHelper.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */