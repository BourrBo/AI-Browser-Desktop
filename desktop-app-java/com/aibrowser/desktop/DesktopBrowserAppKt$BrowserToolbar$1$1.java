package com.aibrowser.desktop;

import androidx.compose.runtime.MutableState;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.model.DesktopPanel;
import com.aibrowser.desktop.model.DesktopTab;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserAppKt$BrowserToolbar$1$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserAppKt$BrowserToolbar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserAppKt$BrowserToolbar$1$1(DesktopBrowserState paramDesktopBrowserState, DesktopTab paramDesktopTab, MutableState<String> paramMutableState, Continuation<? super DesktopBrowserAppKt$BrowserToolbar$1$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    Object object = paramObject = this.$tab.getUrl();
    MutableState<String> mutableState = this.$address$delegate;
    boolean bool = Intrinsics.areEqual(object, "aibrowser://home");
    if ((!bool ? (MutableState)paramObject : null) == null)
      !bool ? (MutableState)paramObject : null; 
    DesktopBrowserAppKt.access$BrowserToolbar$lambda$2(!bool ? (MutableState)paramObject : null, (this.$state.getPanel() == DesktopPanel.SEARCH) ? this.$state.getPrivateSearchQuery() : "");
    return Unit.INSTANCE;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserAppKt$BrowserToolbar$1$1(this.$state, this.$tab, this.$address$delegate, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserAppKt$BrowserToolbar$1$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */