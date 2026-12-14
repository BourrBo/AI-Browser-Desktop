package com.aibrowser.desktop;

import androidx.compose.ui.focus.FocusRequester;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(f = "AI", l = {524}, nl = {-1}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserAppKt$BrowserToolbar$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserAppKt$BrowserToolbar$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  DesktopBrowserAppKt$BrowserToolbar$2$1(DesktopBrowserController paramDesktopBrowserController, FocusRequester paramFocusRequester, Continuation<? super DesktopBrowserAppKt$BrowserToolbar$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (this.label) {
      case 0:
        ResultKt.throwOnFailure(paramObject);
        this.label = 1;
        if (this.$controller.getAddressFocusRequests().collect(new FlowCollector(this.$addressFocusRequester) {
            
            },  (Continuation)this) == object)
          return object; 
        throw new KotlinNothingValueException();
      case 1:
        ResultKt.throwOnFailure(paramObject);
        throw new KotlinNothingValueException();
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserAppKt$BrowserToolbar$2$1(this.$controller, this.$addressFocusRequester, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserAppKt$BrowserToolbar$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */