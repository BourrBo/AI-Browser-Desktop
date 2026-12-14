package com.aibrowser.desktop.engine;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.cef.browser.CefBrowser;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\002\b\002\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\002\b\013\n\002\030\002\n\000\b\001\030\0002\0020\001B3\022\006\020\002\032\0020\001\022\f\020\003\032\b\022\004\022\0020\0050\004\022\024\b\002\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007¢\006\004\b\n\020\013J\016\020\022\032\0020\0052\006\020\002\032\0020\001J\006\020\023\032\0020\005R\016\020\002\032\0020\001X\004¢\006\002\n\000R\024\020\003\032\b\022\004\022\0020\0050\004X\004¢\006\002\n\000R\032\020\006\032\016\022\004\022\0020\b\022\004\022\0020\t0\007X\004¢\006\002\n\000R\016\020\f\032\0020\bX\004¢\006\002\n\000R\016\020\r\032\0020\tX\016¢\006\002\n\000R\036\020\017\032\0020\t2\006\020\016\032\0020\t@BX\016¢\006\b\n\000\032\004\b\020\020\021Ê\001\f\b\025\022\b\b\026\022\004\b\003\020\000¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/engine/JcefPrivacyRetirement;", "", "owner", "requestClose", "Lkotlin/Function0;", "", "await", "Lkotlin/Function1;", "Ljava/util/concurrent/CountDownLatch;", "", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "acknowledgement", "failed", "value", "retired", "getRetired", "()Z", "acknowledge", "retire", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class JcefPrivacyRetirement {
  private final Object owner;
  
  private final Function0<Unit> requestClose;
  
  private final Function1<CountDownLatch, Boolean> await;
  
  private final CountDownLatch acknowledgement;
  
  private volatile boolean failed;
  
  private volatile boolean retired;
  
  private JcefPrivacyRetirement(Object paramObject, Function0<Unit> paramFunction0, Function1<? super CountDownLatch, Boolean> paramFunction1) {
    this.owner = paramObject;
    this.requestClose = paramFunction0;
    this.await = (Function1)paramFunction1;
    this.acknowledgement = new CountDownLatch(1);
  }
  
  public final boolean getRetired() {
    return this.retired;
  }
  
  public final synchronized void retire() {
    if (!(!this.failed ? 1 : 0)) {
      String str = "Rollback renderer retirement was not acknowledged.";
      throw new IllegalStateException(str.toString());
    } 
    if (this.retired)
      return; 
    Object object = this;
    try {
      (object = object).requestClose.invoke();
      if (!((Boolean)((JcefPrivacyRetirement)object).await.invoke(((JcefPrivacyRetirement)object).acknowledgement)).booleanValue())
        throw new IllegalStateException("Check failed."); 
      ((JcefPrivacyRetirement)object).retired = true;
      Object object1 = Result.constructor-impl(Unit.INSTANCE);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    if (object = Result.exceptionOrNull-impl(object) instanceof Exception) {
      this.failed = true;
      if (object instanceof InterruptedException)
        Thread.currentThread().interrupt(); 
      throw new IllegalStateException("Rollback renderer retirement was not acknowledged.".toString());
    } 
    if (object != null)
      throw object; 
  }
  
  private static final boolean _init_$lambda$0(CountDownLatch paramCountDownLatch) {
    Intrinsics.checkNotNullParameter(paramCountDownLatch, "it");
    return paramCountDownLatch.await(250L, TimeUnit.MILLISECONDS);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\JcefPrivacyRetirement.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */