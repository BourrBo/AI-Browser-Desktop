package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiMessage;
import com.aibrowser.desktop.model.DesktopAiRole;
import com.google.ai.edge.litertlm.Content;
import com.google.ai.edge.litertlm.Message;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(f = "AI", l = {159, 69, 85}, nl = {160, 70, 91}, i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6"}, n = {"$this$flow", "$this$withLock_u24default$iv", "$this$flow", "$this$withLock_u24default$iv", "$this$flow", "$this$withLock_u24default$iv", "config", "loaded", "conversation", "initialMessages"}, m = "invokeSuspend", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime$stream$1", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\016\n\000\n\002\020\002\n\002\030\002\n\002\020\016\020\000\032\0020\001*\b\022\004\022\0020\0030\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""})
final class DesktopOfflineAiRuntime$stream$1 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
  private Mutex L$1$5f790d9c;
  
  private Object L$2;
  
  private Object L$3;
  
  private Object L$4;
  
  private Object L$5;
  
  private Object L$6;
  
  private int label;
  
  DesktopOfflineAiRuntime$stream$1(List<DesktopAiMessage> paramList, String paramString1, String paramString2, Continuation<? super DesktopOfflineAiRuntime$stream$1> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object<DesktopAiMessage> paramObject) {
    // Byte code:
    //   0: aload_0
    //   1: getfield L$0 : Ljava/lang/Object;
    //   4: checkcast kotlinx/coroutines/flow/FlowCollector
    //   7: astore_2
    //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   11: astore #11
    //   13: aload_0
    //   14: getfield label : I
    //   17: tableswitch default -> 776, 0 -> 48, 1 -> 142, 2 -> 243, 3 -> 651
    //   48: aload_1
    //   49: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   52: aload_0
    //   53: getfield this$0 : Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;
    //   56: invokestatic access$getInferenceMutex$p : (Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;)Lkotlinx/coroutines/sync/Mutex;
    //   59: astore_3
    //   60: aload_0
    //   61: getfield this$0 : Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;
    //   64: astore #4
    //   66: aload_0
    //   67: getfield $history : Ljava/util/List;
    //   70: astore #5
    //   72: aload_0
    //   73: getfield $systemInstruction : Ljava/lang/String;
    //   76: astore #6
    //   78: aload_0
    //   79: getfield $prompt : Ljava/lang/String;
    //   82: astore #7
    //   84: aload_3
    //   85: aconst_null
    //   86: aload_0
    //   87: checkcast kotlin/coroutines/Continuation
    //   90: aload_0
    //   91: aload_2
    //   92: putfield L$0 : Ljava/lang/Object;
    //   95: aload_0
    //   96: aload_3
    //   97: putfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   100: aload_0
    //   101: aload #4
    //   103: putfield L$2 : Ljava/lang/Object;
    //   106: aload_0
    //   107: aload #5
    //   109: putfield L$3 : Ljava/lang/Object;
    //   112: aload_0
    //   113: aload #6
    //   115: putfield L$4 : Ljava/lang/Object;
    //   118: aload_0
    //   119: aload #7
    //   121: putfield L$5 : Ljava/lang/Object;
    //   124: aload_0
    //   125: iconst_1
    //   126: putfield label : I
    //   129: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   134: aload #11
    //   136: if_acmpne -> 190
    //   139: aload #11
    //   141: areturn
    //   142: aload_0
    //   143: getfield L$5 : Ljava/lang/Object;
    //   146: checkcast java/lang/String
    //   149: astore #7
    //   151: aload_0
    //   152: getfield L$4 : Ljava/lang/Object;
    //   155: checkcast java/lang/String
    //   158: astore #6
    //   160: aload_0
    //   161: getfield L$3 : Ljava/lang/Object;
    //   164: checkcast java/util/List
    //   167: astore #5
    //   169: aload_0
    //   170: getfield L$2 : Ljava/lang/Object;
    //   173: checkcast com/aibrowser/desktop/ai/DesktopOfflineAiRuntime
    //   176: astore #4
    //   178: aload_0
    //   179: getfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   182: checkcast kotlinx/coroutines/sync/Mutex
    //   185: astore_3
    //   186: aload_1
    //   187: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   190: aload #4
    //   192: aload_0
    //   193: dup
    //   194: aload_2
    //   195: putfield L$0 : Ljava/lang/Object;
    //   198: aload_0
    //   199: aload_3
    //   200: putfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   203: aload_0
    //   204: aload #4
    //   206: putfield L$2 : Ljava/lang/Object;
    //   209: aload_0
    //   210: aload #5
    //   212: putfield L$3 : Ljava/lang/Object;
    //   215: aload_0
    //   216: aload #6
    //   218: putfield L$4 : Ljava/lang/Object;
    //   221: aload_0
    //   222: aload #7
    //   224: putfield L$5 : Ljava/lang/Object;
    //   227: aload_0
    //   228: iconst_2
    //   229: putfield label : I
    //   232: invokevirtual prepare : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   235: aload #11
    //   237: if_acmpne -> 291
    //   240: aload #11
    //   242: areturn
    //   243: aload_0
    //   244: getfield L$5 : Ljava/lang/Object;
    //   247: checkcast java/lang/String
    //   250: astore #7
    //   252: aload_0
    //   253: getfield L$4 : Ljava/lang/Object;
    //   256: checkcast java/lang/String
    //   259: astore #6
    //   261: aload_0
    //   262: getfield L$3 : Ljava/lang/Object;
    //   265: checkcast java/util/List
    //   268: astore #5
    //   270: aload_0
    //   271: getfield L$2 : Ljava/lang/Object;
    //   274: checkcast com/aibrowser/desktop/ai/DesktopOfflineAiRuntime
    //   277: astore #4
    //   279: aload_0
    //   280: getfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   283: checkcast kotlinx/coroutines/sync/Mutex
    //   286: astore_3
    //   287: aload_1
    //   288: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   291: aload #4
    //   293: invokestatic access$getEngine$p : (Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;)Lcom/google/ai/edge/litertlm/Engine;
    //   296: dup
    //   297: ifnonnull -> 316
    //   300: pop
    //   301: ldc 'Required value was null.'
    //   303: astore_1
    //   304: new java/lang/IllegalStateException
    //   307: dup
    //   308: aload_1
    //   309: invokevirtual toString : ()Ljava/lang/String;
    //   312: invokespecial <init> : (Ljava/lang/String;)V
    //   315: athrow
    //   316: astore #4
    //   318: getstatic com/aibrowser/desktop/ai/DesktopAiRequestBudget.INSTANCE : Lcom/aibrowser/desktop/ai/DesktopAiRequestBudget;
    //   321: pop
    //   322: aload #5
    //   324: invokestatic history : (Ljava/util/List;)Ljava/util/List;
    //   327: checkcast java/lang/Iterable
    //   330: dup
    //   331: astore_1
    //   332: astore #8
    //   334: new java/util/ArrayList
    //   337: dup
    //   338: aload_1
    //   339: bipush #10
    //   341: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   344: invokespecial <init> : (I)V
    //   347: checkcast java/util/Collection
    //   350: astore #9
    //   352: aload #8
    //   354: invokeinterface iterator : ()Ljava/util/Iterator;
    //   359: astore_1
    //   360: aload_1
    //   361: invokeinterface hasNext : ()Z
    //   366: ifeq -> 472
    //   369: aload_1
    //   370: invokeinterface next : ()Ljava/lang/Object;
    //   375: astore #5
    //   377: aload #9
    //   379: aload #5
    //   381: checkcast com/aibrowser/desktop/model/DesktopAiMessage
    //   384: astore #5
    //   386: astore #8
    //   388: aload #5
    //   390: invokevirtual getRole : ()Lcom/aibrowser/desktop/model/DesktopAiRole;
    //   393: getstatic com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$stream$1$WhenMappings.$EnumSwitchMapping$0 : [I
    //   396: swap
    //   397: invokevirtual ordinal : ()I
    //   400: iaload
    //   401: tableswitch default -> 452, 1 -> 424, 2 -> 438
    //   424: getstatic com/google/ai/edge/litertlm/Message.Companion : Lcom/google/ai/edge/litertlm/Message$Companion;
    //   427: aload #5
    //   429: invokevirtual getContent : ()Ljava/lang/String;
    //   432: invokevirtual user : (Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Message;
    //   435: goto -> 460
    //   438: getstatic com/google/ai/edge/litertlm/Message.Companion : Lcom/google/ai/edge/litertlm/Message$Companion;
    //   441: aload #5
    //   443: invokevirtual getContent : ()Ljava/lang/String;
    //   446: invokevirtual model : (Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Message;
    //   449: goto -> 460
    //   452: new kotlin/NoWhenBranchMatchedException
    //   455: dup
    //   456: invokespecial <init> : ()V
    //   459: athrow
    //   460: aload #8
    //   462: swap
    //   463: invokeinterface add : (Ljava/lang/Object;)Z
    //   468: pop
    //   469: goto -> 360
    //   472: aload #9
    //   474: checkcast java/util/List
    //   477: astore #10
    //   479: new com/google/ai/edge/litertlm/ConversationConfig
    //   482: dup
    //   483: getstatic com/google/ai/edge/litertlm/Contents.Companion : Lcom/google/ai/edge/litertlm/Contents$Companion;
    //   486: aload #6
    //   488: invokevirtual of : (Ljava/lang/String;)Lcom/google/ai/edge/litertlm/Contents;
    //   491: aload #10
    //   493: aconst_null
    //   494: new com/google/ai/edge/litertlm/SamplerConfig
    //   497: dup
    //   498: iconst_4
    //   499: ldc2_w 0.7
    //   502: ldc2_w 0.1
    //   505: bipush #42
    //   507: invokespecial <init> : (IDDI)V
    //   510: iconst_0
    //   511: aconst_null
    //   512: aconst_null
    //   513: aconst_null
    //   514: iconst_0
    //   515: sipush #192
    //   518: invokestatic boxInt : (I)Ljava/lang/Integer;
    //   521: aconst_null
    //   522: iconst_0
    //   523: sipush #3572
    //   526: aconst_null
    //   527: invokespecial <init> : (Lcom/google/ai/edge/litertlm/Contents;Ljava/util/List;Ljava/util/List;Lcom/google/ai/edge/litertlm/SamplerConfig;ZLjava/util/List;Ljava/util/Map;Lcom/google/ai/edge/litertlm/LoraConfig;ZLjava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    //   530: astore_1
    //   531: aload #4
    //   533: aload_1
    //   534: invokevirtual createConversation : (Lcom/google/ai/edge/litertlm/ConversationConfig;)Lcom/google/ai/edge/litertlm/Conversation;
    //   537: checkcast java/lang/AutoCloseable
    //   540: astore #5
    //   542: aconst_null
    //   543: astore #8
    //   545: aload #5
    //   547: checkcast com/google/ai/edge/litertlm/Conversation
    //   550: astore #9
    //   552: aload #9
    //   554: aload #7
    //   556: aconst_null
    //   557: aconst_null
    //   558: aconst_null
    //   559: aconst_null
    //   560: aconst_null
    //   561: aconst_null
    //   562: aconst_null
    //   563: sipush #254
    //   566: aconst_null
    //   567: invokestatic sendMessageAsync$default : (Lcom/google/ai/edge/litertlm/Conversation;Ljava/lang/String;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;ILjava/lang/Object;)Lkotlinx/coroutines/flow/Flow;
    //   570: new com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$stream$1$1$1$1
    //   573: dup
    //   574: aload_2
    //   575: invokespecial <init> : (Lkotlinx/coroutines/flow/FlowCollector;)V
    //   578: checkcast kotlinx/coroutines/flow/FlowCollector
    //   581: aload_0
    //   582: dup
    //   583: aload_2
    //   584: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   587: putfield L$0 : Ljava/lang/Object;
    //   590: aload_0
    //   591: aload_3
    //   592: putfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   595: aload_0
    //   596: aload_1
    //   597: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   600: putfield L$2 : Ljava/lang/Object;
    //   603: aload_0
    //   604: aload #4
    //   606: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   609: putfield L$3 : Ljava/lang/Object;
    //   612: aload_0
    //   613: aload #5
    //   615: putfield L$4 : Ljava/lang/Object;
    //   618: aload_0
    //   619: aload #9
    //   621: putfield L$5 : Ljava/lang/Object;
    //   624: aload_0
    //   625: aload #10
    //   627: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   630: putfield L$6 : Ljava/lang/Object;
    //   633: aload_0
    //   634: iconst_3
    //   635: putfield label : I
    //   638: invokeinterface collect : (Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   643: aload #11
    //   645: if_acmpne -> 708
    //   648: aload #11
    //   650: areturn
    //   651: aload_0
    //   652: getfield L$6 : Ljava/lang/Object;
    //   655: checkcast java/util/List
    //   658: pop
    //   659: aload_0
    //   660: getfield L$5 : Ljava/lang/Object;
    //   663: checkcast com/google/ai/edge/litertlm/Conversation
    //   666: astore #9
    //   668: aconst_null
    //   669: astore #8
    //   671: aload_0
    //   672: getfield L$4 : Ljava/lang/Object;
    //   675: checkcast java/lang/AutoCloseable
    //   678: astore #5
    //   680: aload_0
    //   681: getfield L$3 : Ljava/lang/Object;
    //   684: checkcast com/google/ai/edge/litertlm/Engine
    //   687: pop
    //   688: aload_0
    //   689: getfield L$2 : Ljava/lang/Object;
    //   692: checkcast com/google/ai/edge/litertlm/ConversationConfig
    //   695: pop
    //   696: aload_0
    //   697: getfield L$1$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   700: checkcast kotlinx/coroutines/sync/Mutex
    //   703: astore_3
    //   704: aload_1
    //   705: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   708: goto -> 719
    //   711: astore_1
    //   712: aload #9
    //   714: invokevirtual cancelProcess : ()V
    //   717: aload_1
    //   718: athrow
    //   719: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   722: pop
    //   723: aload #5
    //   725: aconst_null
    //   726: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   729: goto -> 748
    //   732: dup
    //   733: astore_1
    //   734: astore #8
    //   736: aload_1
    //   737: athrow
    //   738: astore_1
    //   739: aload #5
    //   741: aload #8
    //   743: invokestatic closeFinally : (Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    //   746: aload_1
    //   747: athrow
    //   748: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   751: pop
    //   752: aload_3
    //   753: aconst_null
    //   754: invokeinterface unlock : (Ljava/lang/Object;)V
    //   759: goto -> 772
    //   762: astore_1
    //   763: aload_3
    //   764: aconst_null
    //   765: invokeinterface unlock : (Ljava/lang/Object;)V
    //   770: aload_1
    //   771: athrow
    //   772: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   775: areturn
    //   776: new java/lang/IllegalStateException
    //   779: dup
    //   780: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   782: invokespecial <init> : (Ljava/lang/String;)V
    //   785: athrow
    // Exception table:
    //   from	to	target	type
    //   190	235	762	finally
    //   287	643	762	finally
    //   545	643	732	java/lang/Throwable
    //   545	643	738	finally
    //   552	643	711	java/util/concurrent/CancellationException
    //   704	708	711	java/util/concurrent/CancellationException
    //   704	723	732	java/lang/Throwable
    //   704	723	738	finally
    //   704	752	762	finally
    //   732	738	738	finally
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopOfflineAiRuntime$stream$1 desktopOfflineAiRuntime$stream$1;
    (desktopOfflineAiRuntime$stream$1 = new DesktopOfflineAiRuntime$stream$1(this.$history, this.$systemInstruction, this.$prompt, (Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopOfflineAiRuntime$stream$1;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopOfflineAiRuntime$stream$1.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */