package com.aibrowser.desktop;

import com.aibrowser.desktop.model.DesktopBrowserState;
import java.awt.image.BufferedImage;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$loadPrivateSearchThumbnail$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\004\030\0010\001*\0020\002H\n"}, d2 = {"<anonymous>", "Ljava/awt/image/BufferedImage;", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$loadPrivateSearchThumbnail$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BufferedImage>, Object> {
  private int label;
  
  DesktopBrowserController$loadPrivateSearchThumbnail$2(String paramString, Continuation<? super DesktopBrowserController$loadPrivateSearchThumbnail$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    if (((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this).getValue()).getPairedSearchEndpoint() == null) {
      ((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this).getValue()).getPairedSearchEndpoint();
      String str1;
      if (((!StringsKt.isBlank((CharSequence)(paramObject = str1 = ((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this).getValue()).getSettings().getAiBrowserBaseUrl()))) ? str1 : null) == null) {
        (!StringsKt.isBlank((CharSequence)(paramObject = str1 = ((DesktopBrowserState)DesktopBrowserController.access$getMutableState$p(DesktopBrowserController.this).getValue()).getSettings().getAiBrowserBaseUrl()))) ? str1 : null;
        return null;
      } 
    } 
    DesktopBrowserController desktopBrowserController = DesktopBrowserController.this;
    String str = this.$url;
    try {
      paramObject = DesktopBrowserController.access$getPrivateSearch$p(desktopBrowserController).thumbnail((String)paramObject, str);
      DesktopBrowserController.access$getPrivateSearch$p(desktopBrowserController).thumbnail((String)paramObject, str);
      paramObject = Result.constructor-impl((DesktopBrowserController.access$getPrivateSearch$p(desktopBrowserController).thumbnail((String)paramObject, str) != null) ? DesktopBrowserController.access$decodeBoundedSearchImage(desktopBrowserController, (byte[])paramObject) : null);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    return Result.isFailure-impl(object = object) ? null : object;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopBrowserController$loadPrivateSearchThumbnail$2 desktopBrowserController$loadPrivateSearchThumbnail$2;
    (desktopBrowserController$loadPrivateSearchThumbnail$2 = new DesktopBrowserController$loadPrivateSearchThumbnail$2(this.$url, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopBrowserController$loadPrivateSearchThumbnail$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$loadPrivateSearchThumbnail$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */