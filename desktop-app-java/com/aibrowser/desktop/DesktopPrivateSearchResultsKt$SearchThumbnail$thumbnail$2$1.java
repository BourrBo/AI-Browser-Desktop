package com.aibrowser.desktop;

import androidx.compose.runtime.ProduceStateScope;
import com.aibrowser.desktop.search.DesktopSearchResult;
import java.awt.image.BufferedImage;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(f = "AI", l = {326}, nl = {326}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$produceState", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\016\n\000\n\002\020\002\n\002\030\002\n\002\030\002\020\000\032\0020\001*\n\022\006\022\004\030\0010\0030\002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Ljava/awt/image/BufferedImage;"})
final class DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 extends SuspendLambda implements Function2<ProduceStateScope<BufferedImage>, Continuation<? super Unit>, Object> {
  private Object L$1;
  
  private ProduceStateScope L$2$5f790d9c;
  
  private int label;
  
  DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Continuation<? super DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast androidx/compose/runtime/ProduceStateScope
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore #5
    //   13: aload_0
    //   14: getfield label : I
    //   17: tableswitch default -> 152, 0 -> 40, 1 -> 110
    //   40: aload_1
    //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   44: aload_2
    //   45: aload_0
    //   46: getfield $result : Lcom/aibrowser/desktop/search/DesktopSearchResult;
    //   49: invokevirtual getThumbnailUrl : ()Ljava/lang/String;
    //   52: dup
    //   53: ifnull -> 141
    //   56: astore_1
    //   57: aload_0
    //   58: getfield $actions : Lcom/aibrowser/desktop/DesktopPrivateSearchActions;
    //   61: astore_3
    //   62: aload_1
    //   63: astore_1
    //   64: astore #4
    //   66: aload_3
    //   67: aload_1
    //   68: aload_0
    //   69: dup
    //   70: aload_2
    //   71: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   74: putfield L$0 : Ljava/lang/Object;
    //   77: aload_0
    //   78: aload_1
    //   79: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   82: putfield L$1 : Ljava/lang/Object;
    //   85: aload_0
    //   86: aload #4
    //   88: putfield L$2$5f790d9c : Landroidx/compose/runtime/ProduceStateScope;
    //   91: aload_0
    //   92: iconst_1
    //   93: putfield label : I
    //   96: invokeinterface loadThumbnail$176a1fff : (Ljava/lang/String;Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;)Ljava/lang/Object;
    //   101: dup
    //   102: aload #5
    //   104: if_acmpne -> 132
    //   107: aload #5
    //   109: areturn
    //   110: aload_0
    //   111: getfield L$2$5f790d9c : Landroidx/compose/runtime/ProduceStateScope;
    //   114: checkcast androidx/compose/runtime/ProduceStateScope
    //   117: astore #4
    //   119: aload_0
    //   120: getfield L$1 : Ljava/lang/Object;
    //   123: checkcast java/lang/String
    //   126: pop
    //   127: aload_1
    //   128: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   131: aload_1
    //   132: checkcast java/awt/image/BufferedImage
    //   135: aload #4
    //   137: swap
    //   138: goto -> 143
    //   141: pop
    //   142: aconst_null
    //   143: invokeinterface setValue : (Ljava/lang/Object;)V
    //   148: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   151: areturn
    //   152: new java/lang/IllegalStateException
    //   155: dup
    //   156: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   158: invokespecial <init> : (Ljava/lang/String;)V
    //   161: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;
    (desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 = new DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1(this.$result, this.$actions, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */