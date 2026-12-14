package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {131}, nl = {132}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.CoordinatorDesktopAppLockActions$submit$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
final class CoordinatorDesktopAppLockActions$submit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
  private int label;
  
  CoordinatorDesktopAppLockActions$submit$2(Function2<? super List<char[]>, ? super Continuation<? super DesktopAppLockResult>, ? extends Object> paramFunction2, List<char[]> paramList, Continuation<? super CoordinatorDesktopAppLockActions$submit$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<char[]> paramObject) {
    // Byte code:
    //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   3: astore_2
    //   4: aload_0
    //   5: getfield label : I
    //   8: tableswitch default -> 434, 0 -> 32, 1 -> 84
    //   32: aload_1
    //   33: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   36: aload_0
    //   37: invokeinterface getContext : ()Lkotlin/coroutines/CoroutineContext;
    //   42: invokestatic ensureActive : (Lkotlin/coroutines/CoroutineContext;)V
    //   45: aload_0
    //   46: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   49: invokestatic access$getPrepareOperation$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlin/jvm/functions/Function0;
    //   52: invokeinterface invoke : ()Ljava/lang/Object;
    //   57: pop
    //   58: aload_0
    //   59: getfield $operation : Lkotlin/jvm/functions/Function2;
    //   62: aload_0
    //   63: getfield $owned : Ljava/util/List;
    //   66: aload_0
    //   67: dup
    //   68: iconst_1
    //   69: putfield label : I
    //   72: invokeinterface invoke : (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    //   77: dup
    //   78: aload_2
    //   79: if_acmpne -> 89
    //   82: aload_2
    //   83: areturn
    //   84: aload_1
    //   85: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   88: aload_1
    //   89: checkcast com/aibrowser/desktop/security/DesktopAppLockResult
    //   92: astore_1
    //   93: aload_0
    //   94: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   97: invokestatic access$getOutcome$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   100: new com/aibrowser/desktop/DesktopLockFeedback
    //   103: dup
    //   104: aload_0
    //   105: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   108: aload_0
    //   109: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   112: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
    //   115: lconst_1
    //   116: ladd
    //   117: invokestatic access$setSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;J)V
    //   120: aload_0
    //   121: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   124: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
    //   127: aload_1
    //   128: invokespecial <init> : (JLcom/aibrowser/desktop/security/DesktopAppLockResult;)V
    //   131: invokeinterface setValue : (Ljava/lang/Object;)V
    //   136: aload_1
    //   137: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.SUCCESS : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   140: if_acmpne -> 156
    //   143: aload_0
    //   144: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   147: invokestatic access$getCurrentForm$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   150: aconst_null
    //   151: invokeinterface setValue : (Ljava/lang/Object;)V
    //   156: aload_0
    //   157: getfield $owned : Ljava/util/List;
    //   160: checkcast java/lang/Iterable
    //   163: dup
    //   164: astore_1
    //   165: invokeinterface iterator : ()Ljava/util/Iterator;
    //   170: astore_1
    //   171: aload_1
    //   172: invokeinterface hasNext : ()Z
    //   177: ifeq -> 205
    //   180: aload_1
    //   181: invokeinterface next : ()Ljava/lang/Object;
    //   186: dup
    //   187: astore_2
    //   188: checkcast [C
    //   191: dup
    //   192: astore_3
    //   193: iconst_0
    //   194: iconst_0
    //   195: iconst_0
    //   196: bipush #6
    //   198: aconst_null
    //   199: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   202: goto -> 171
    //   205: aload_0
    //   206: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   209: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   212: iconst_0
    //   213: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   216: invokeinterface setValue : (Ljava/lang/Object;)V
    //   221: aload_0
    //   222: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   225: invokevirtual refreshAvailability : ()V
    //   228: goto -> 430
    //   231: dup
    //   232: astore_1
    //   233: athrow
    //   234: pop
    //   235: aload_0
    //   236: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   239: invokestatic access$getOutcome$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   242: new com/aibrowser/desktop/DesktopLockFeedback
    //   245: dup
    //   246: aload_0
    //   247: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   250: aload_0
    //   251: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   254: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
    //   257: lconst_1
    //   258: ladd
    //   259: invokestatic access$setSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;J)V
    //   262: aload_0
    //   263: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   266: invokestatic access$getSequence$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)J
    //   269: getstatic com/aibrowser/desktop/security/DesktopAppLockResult.STORAGE_FAILURE : Lcom/aibrowser/desktop/security/DesktopAppLockResult;
    //   272: invokespecial <init> : (JLcom/aibrowser/desktop/security/DesktopAppLockResult;)V
    //   275: invokeinterface setValue : (Ljava/lang/Object;)V
    //   280: aload_0
    //   281: getfield $owned : Ljava/util/List;
    //   284: checkcast java/lang/Iterable
    //   287: dup
    //   288: astore_1
    //   289: invokeinterface iterator : ()Ljava/util/Iterator;
    //   294: astore_1
    //   295: aload_1
    //   296: invokeinterface hasNext : ()Z
    //   301: ifeq -> 329
    //   304: aload_1
    //   305: invokeinterface next : ()Ljava/lang/Object;
    //   310: dup
    //   311: astore_2
    //   312: checkcast [C
    //   315: dup
    //   316: astore_3
    //   317: iconst_0
    //   318: iconst_0
    //   319: iconst_0
    //   320: bipush #6
    //   322: aconst_null
    //   323: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   326: goto -> 295
    //   329: aload_0
    //   330: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   333: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   336: iconst_0
    //   337: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   340: invokeinterface setValue : (Ljava/lang/Object;)V
    //   345: aload_0
    //   346: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   349: invokevirtual refreshAvailability : ()V
    //   352: goto -> 430
    //   355: astore_1
    //   356: aload_0
    //   357: getfield $owned : Ljava/util/List;
    //   360: checkcast java/lang/Iterable
    //   363: dup
    //   364: astore_2
    //   365: invokeinterface iterator : ()Ljava/util/Iterator;
    //   370: astore_2
    //   371: aload_2
    //   372: invokeinterface hasNext : ()Z
    //   377: ifeq -> 405
    //   380: aload_2
    //   381: invokeinterface next : ()Ljava/lang/Object;
    //   386: dup
    //   387: astore_3
    //   388: checkcast [C
    //   391: dup
    //   392: astore_3
    //   393: iconst_0
    //   394: iconst_0
    //   395: iconst_0
    //   396: bipush #6
    //   398: aconst_null
    //   399: invokestatic fill$default : ([CCIIILjava/lang/Object;)V
    //   402: goto -> 371
    //   405: aload_0
    //   406: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   409: invokestatic access$getRunning$p : (Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;)Lkotlinx/coroutines/flow/MutableStateFlow;
    //   412: iconst_0
    //   413: invokestatic boxBoolean : (Z)Ljava/lang/Boolean;
    //   416: invokeinterface setValue : (Ljava/lang/Object;)V
    //   421: aload_0
    //   422: getfield this$0 : Lcom/aibrowser/desktop/CoordinatorDesktopAppLockActions;
    //   425: invokevirtual refreshAvailability : ()V
    //   428: aload_1
    //   429: athrow
    //   430: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   433: areturn
    //   434: new java/lang/IllegalStateException
    //   437: dup
    //   438: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   440: invokespecial <init> : (Ljava/lang/String;)V
    //   443: athrow
    // Exception table:
    //   from	to	target	type
    //   36	77	231	java/util/concurrent/CancellationException
    //   36	77	234	java/lang/Exception
    //   36	77	355	finally
    //   84	156	231	java/util/concurrent/CancellationException
    //   84	156	234	java/lang/Exception
    //   84	156	355	finally
    //   231	234	355	finally
    //   234	280	355	finally
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    return (Continuation<Unit>)new CoordinatorDesktopAppLockActions$submit$2(this.$operation, this.$owned, (Continuation)paramContinuation);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\CoordinatorDesktopAppLockActions$submit$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */