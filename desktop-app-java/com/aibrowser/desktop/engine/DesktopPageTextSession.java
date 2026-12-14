package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000 \n\002\030\002\n\002\020\000\n\000\n\002\020\002\n\000\n\002\030\002\n\002\020\016\n\000\n\002\030\002\n\000\bf\030\0002\0020\001J\034\020\002\032\0020\0032\022\020\004\032\016\022\004\022\0020\006\022\004\022\0020\0030\005H&J\"\020\007\032\0020\0032\030\020\004\032\024\022\n\022\b\022\004\022\0020\0060\b\022\004\022\0020\0030\005H\026¨\006\tÀ\006\003"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopPageTextSession;", "", "requestPageText", "", "completion", "Lkotlin/Function1;", "", "requestPageTextResult", "Lkotlin/Result;", "AI Browser:desktop-app"})
public interface DesktopPageTextSession {
  void requestPageText(Function1<? super String, Unit> paramFunction1);
  
  default void requestPageTextResult(Function1<? super Result<String>, Unit> paramFunction1) {
    Intrinsics.checkNotNullParameter(paramFunction1, "completion");
    requestPageText(paramFunction1::requestPageTextResult$lambda$0);
  }
  
  private static Unit requestPageTextResult$lambda$0(Function1 paramFunction1, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "text");
    paramFunction1.invoke(Result.box-impl(Result.constructor-impl(paramString)));
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopPageTextSession.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */