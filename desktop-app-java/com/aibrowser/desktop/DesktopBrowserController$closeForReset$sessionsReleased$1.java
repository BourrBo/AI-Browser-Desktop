package com.aibrowser.desktop;

import com.aibrowser.desktop.engine.DesktopBrowserSession;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {3195}, nl = {3650}, i = {0, 0, 0}, s = {"L$0", "L$2", "L$3"}, n = {"$this$forEach$iv", "element$iv", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopBrowserController$closeForReset$sessionsReleased$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\013\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopBrowserController$closeForReset$sessionsReleased$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
  private Object L$0;
  
  private Object L$1;
  
  private Object L$2;
  
  private Object L$3;
  
  private int label;
  
  DesktopBrowserController$closeForReset$sessionsReleased$1(List<? extends DesktopBrowserSession> paramList, Continuation<? super DesktopBrowserController$closeForReset$sessionsReleased$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore #5
    //   5: aload_0
    //   6: getfield label : I
    //   9: tableswitch default -> 187, 0 -> 32, 1 -> 142
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: getfield $oldSessions : Ljava/util/List;
    //   40: checkcast java/lang/Iterable
    //   43: dup
    //   44: astore_2
    //   45: invokeinterface iterator : ()Ljava/util/Iterator;
    //   50: astore_3
    //   51: aload_3
    //   52: invokeinterface hasNext : ()Z
    //   57: ifeq -> 182
    //   60: aload_3
    //   61: invokeinterface next : ()Ljava/lang/Object;
    //   66: dup
    //   67: astore_1
    //   68: checkcast com/aibrowser/desktop/engine/DesktopBrowserSession
    //   71: dup
    //   72: astore #4
    //   74: instanceof com/aibrowser/desktop/engine/DesktopAwaitableSession
    //   77: ifeq -> 88
    //   80: aload #4
    //   82: checkcast com/aibrowser/desktop/engine/DesktopAwaitableSession
    //   85: goto -> 89
    //   88: aconst_null
    //   89: dup
    //   90: ifnull -> 178
    //   93: aload_0
    //   94: dup
    //   95: aload_2
    //   96: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   99: putfield L$0 : Ljava/lang/Object;
    //   102: aload_0
    //   103: aload_3
    //   104: putfield L$1 : Ljava/lang/Object;
    //   107: aload_0
    //   108: aload_1
    //   109: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   112: putfield L$2 : Ljava/lang/Object;
    //   115: aload_0
    //   116: aload #4
    //   118: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   121: putfield L$3 : Ljava/lang/Object;
    //   124: aload_0
    //   125: iconst_1
    //   126: putfield label : I
    //   129: invokeinterface awaitClosed$72b156b5 : (Lkotlin/coroutines/jvm/internal/ContinuationImpl;)Ljava/lang/Object;
    //   134: aload #5
    //   136: if_acmpne -> 175
    //   139: aload #5
    //   141: areturn
    //   142: aload_0
    //   143: getfield L$3 : Ljava/lang/Object;
    //   146: checkcast com/aibrowser/desktop/engine/DesktopBrowserSession
    //   149: pop
    //   150: aload_0
    //   151: getfield L$2 : Ljava/lang/Object;
    //   154: pop
    //   155: aload_0
    //   156: getfield L$1 : Ljava/lang/Object;
    //   159: checkcast java/util/Iterator
    //   162: astore_3
    //   163: aload_0
    //   164: getfield L$0 : Ljava/lang/Object;
    //   167: checkcast java/lang/Iterable
    //   170: astore_2
    //   171: aload_1
    //   172: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   175: goto -> 51
    //   178: pop
    //   179: goto -> 51
    //   182: iconst_1
    //   183: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   186: areturn
    //   187: new java/lang/IllegalStateException
    //   190: dup
    //   191: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   193: invokespecial <init> : (Ljava/lang/String;)V
    //   196: athrow
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new DesktopBrowserController$closeForReset$sessionsReleased$1(this.$oldSessions, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopBrowserController$closeForReset$sessionsReleased$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */