package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiMessage;
import com.aibrowser.desktop.model.DesktopAiRole;
import com.aibrowser.desktop.storage.DesktopDirectories;
import com.google.ai.edge.litertlm.Content;
import com.google.ai.edge.litertlm.Engine;
import com.google.ai.edge.litertlm.Message;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000V\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\002\n\002\b\002\n\002\030\002\n\002\020\016\n\002\b\002\n\002\020 \n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\013\n\002\b\002\n\002\020\022\n\002\b\002\n\002\030\002\n\000\b\007\030\000 \0342\0020\001:\001\034B\007¢\006\004\b\002\020\003J\016\020\t\032\0020\nH@¢\006\002\020\013J,\020\f\032\b\022\004\022\0020\0160\r2\006\020\017\032\0020\0162\f\020\020\032\b\022\004\022\0020\0220\0212\006\020\023\032\0020\016H\026J\b\020\024\032\0020\nH\026J\016\020\025\032\0020\026H@¢\006\002\020\013J\020\020\027\032\0020\0302\006\020\031\032\0020\026H\002J\f\020\032\032\0020\016*\0020\033H\002R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\005X\004¢\006\002\n\000R\020\020\007\032\004\030\0010\bX\016¢\006\002\n\000Ê\001\f\b\036\022\b\b\037\022\004\b\003\020\000¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;", "Lcom/aibrowser/desktop/ai/DesktopAiRuntime;", "<init>", "()V", "engineMutex", "Lkotlinx/coroutines/sync/Mutex;", "inferenceMutex", "engine", "Lcom/google/ai/edge/litertlm/Engine;", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stream", "Lkotlinx/coroutines/flow/Flow;", "", "systemInstruction", "history", "", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "prompt", "close", "installModel", "Ljava/nio/file/Path;", "matchesExpected", "", "path", "toHex", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopOfflineAiRuntime implements DesktopAiRuntime {
  private final Mutex engineMutex = MutexKt.Mutex$default$6246f416(false, 1);
  
  private final Mutex inferenceMutex = MutexKt.Mutex$default$6246f416(false, 1);
  
  private Engine engine;
  
  public final Object prepare(Continuation<? super Unit> paramContinuation) {
    // Byte code:
    //   0: aload_1
    //   1: instanceof com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$prepare$1
    //   4: ifeq -> 38
    //   7: aload_1
    //   8: checkcast com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$prepare$1
    //   11: dup
    //   12: astore #5
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #5
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$prepare$1
    //   41: dup
    //   42: aload_0
    //   43: aload_1
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime;Lkotlin/coroutines/Continuation;)V
    //   47: astore #5
    //   49: aload #5
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_2
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #6
    //   60: aload #5
    //   62: getfield label : I
    //   65: tableswitch default -> 487, 0 -> 96, 1 -> 133, 2 -> 192, 3 -> 369
    //   96: aload_2
    //   97: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   100: aload_0
    //   101: getfield engineMutex : Lkotlinx/coroutines/sync/Mutex;
    //   104: dup
    //   105: astore_1
    //   106: aconst_null
    //   107: aload #5
    //   109: dup
    //   110: aload_1
    //   111: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   114: aload #5
    //   116: iconst_1
    //   117: putfield label : I
    //   120: invokeinterface lock : (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   125: aload #6
    //   127: if_acmpne -> 146
    //   130: aload #6
    //   132: areturn
    //   133: aload #5
    //   135: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   138: checkcast kotlinx/coroutines/sync/Mutex
    //   141: astore_1
    //   142: aload_2
    //   143: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   146: aload_0
    //   147: getfield engine : Lcom/google/ai/edge/litertlm/Engine;
    //   150: ifnull -> 166
    //   153: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   156: astore_2
    //   157: aload_1
    //   158: aconst_null
    //   159: invokeinterface unlock : (Ljava/lang/Object;)V
    //   164: aload_2
    //   165: areturn
    //   166: aload_0
    //   167: aload #5
    //   169: dup
    //   170: aload_1
    //   171: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   174: aload #5
    //   176: iconst_2
    //   177: putfield label : I
    //   180: invokespecial installModel : (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   183: dup
    //   184: aload #6
    //   186: if_acmpne -> 206
    //   189: aload #6
    //   191: areturn
    //   192: aload #5
    //   194: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   197: checkcast kotlinx/coroutines/sync/Mutex
    //   200: astore_1
    //   201: aload_2
    //   202: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   205: aload_2
    //   206: checkcast java/nio/file/Path
    //   209: astore_2
    //   210: new com/google/ai/edge/litertlm/Engine
    //   213: dup
    //   214: new com/google/ai/edge/litertlm/EngineConfig
    //   217: dup
    //   218: aload_2
    //   219: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   224: invokevirtual toString : ()Ljava/lang/String;
    //   227: new com/google/ai/edge/litertlm/Backend$CPU
    //   230: dup
    //   231: invokestatic getRuntime : ()Ljava/lang/Runtime;
    //   234: invokevirtual availableProcessors : ()I
    //   237: iconst_2
    //   238: bipush #6
    //   240: invokestatic coerceIn : (III)I
    //   243: invokestatic boxInt : (I)Ljava/lang/Integer;
    //   246: aconst_null
    //   247: iconst_2
    //   248: aconst_null
    //   249: invokespecial <init> : (Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    //   252: checkcast com/google/ai/edge/litertlm/Backend
    //   255: aconst_null
    //   256: aconst_null
    //   257: sipush #1280
    //   260: invokestatic boxInt : (I)Ljava/lang/Integer;
    //   263: aconst_null
    //   264: getstatic com/aibrowser/desktop/storage/DesktopDirectories.INSTANCE : Lcom/aibrowser/desktop/storage/DesktopDirectories;
    //   267: invokevirtual aiCache : ()Ljava/nio/file/Path;
    //   270: invokeinterface toAbsolutePath : ()Ljava/nio/file/Path;
    //   275: invokevirtual toString : ()Ljava/lang/String;
    //   278: bipush #44
    //   280: aconst_null
    //   281: invokespecial <init> : (Ljava/lang/String;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Lcom/google/ai/edge/litertlm/Backend;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    //   284: invokespecial <init> : (Lcom/google/ai/edge/litertlm/EngineConfig;)V
    //   287: astore_3
    //   288: aload_0
    //   289: astore #4
    //   291: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   294: pop
    //   295: aload #4
    //   297: checkcast com/aibrowser/desktop/ai/DesktopOfflineAiRuntime
    //   300: astore #4
    //   302: invokestatic getDefault : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   305: checkcast kotlin/coroutines/CoroutineContext
    //   308: new com/aibrowser/desktop/ai/DesktopOfflineAiRuntime$prepare$2$1$1
    //   311: dup
    //   312: aload_3
    //   313: aconst_null
    //   314: invokespecial <init> : (Lcom/google/ai/edge/litertlm/Engine;Lkotlin/coroutines/Continuation;)V
    //   317: checkcast kotlin/jvm/functions/Function2
    //   320: aload #5
    //   322: dup
    //   323: aload_1
    //   324: putfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   327: aload #5
    //   329: aload_2
    //   330: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   333: putfield L$1 : Ljava/lang/Object;
    //   336: aload #5
    //   338: aload_3
    //   339: putfield L$2$5f790d9c : Lcom/google/ai/edge/litertlm/Engine;
    //   342: aload #5
    //   344: aload #4
    //   346: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   349: putfield L$3 : Ljava/lang/Object;
    //   352: aload #5
    //   354: iconst_3
    //   355: putfield label : I
    //   358: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   361: aload #6
    //   363: if_acmpne -> 409
    //   366: aload #6
    //   368: areturn
    //   369: aload #5
    //   371: getfield L$3 : Ljava/lang/Object;
    //   374: checkcast com/aibrowser/desktop/ai/DesktopOfflineAiRuntime
    //   377: pop
    //   378: aload #5
    //   380: getfield L$2$5f790d9c : Lcom/google/ai/edge/litertlm/Engine;
    //   383: checkcast com/google/ai/edge/litertlm/Engine
    //   386: astore_3
    //   387: aload #5
    //   389: getfield L$1 : Ljava/lang/Object;
    //   392: checkcast java/nio/file/Path
    //   395: pop
    //   396: aload #5
    //   398: getfield L$0$5f790d9c : Lkotlinx/coroutines/sync/Mutex;
    //   401: checkcast kotlinx/coroutines/sync/Mutex
    //   404: astore_1
    //   405: aload_2
    //   406: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   409: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   412: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   415: astore #4
    //   417: goto -> 434
    //   420: astore_2
    //   421: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   424: pop
    //   425: aload_2
    //   426: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   429: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   432: astore #4
    //   434: aload #4
    //   436: dup
    //   437: astore #4
    //   439: invokestatic exceptionOrNull-impl : (Ljava/lang/Object;)Ljava/lang/Throwable;
    //   442: ifnull -> 449
    //   445: aload_3
    //   446: invokevirtual close : ()V
    //   449: aload #4
    //   451: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   454: aload_0
    //   455: aload_3
    //   456: putfield engine : Lcom/google/ai/edge/litertlm/Engine;
    //   459: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   462: pop
    //   463: aload_1
    //   464: aconst_null
    //   465: invokeinterface unlock : (Ljava/lang/Object;)V
    //   470: goto -> 483
    //   473: astore_2
    //   474: aload_1
    //   475: aconst_null
    //   476: invokeinterface unlock : (Ljava/lang/Object;)V
    //   481: aload_2
    //   482: athrow
    //   483: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   486: areturn
    //   487: new java/lang/IllegalStateException
    //   490: dup
    //   491: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   493: invokespecial <init> : (Ljava/lang/String;)V
    //   496: athrow
    // Exception table:
    //   from	to	target	type
    //   146	157	473	finally
    //   166	183	473	finally
    //   201	361	473	finally
    //   291	361	420	java/lang/Throwable
    //   405	417	420	java/lang/Throwable
    //   405	463	473	finally
  }
  
  public final Flow<String> stream(String paramString1, List<DesktopAiMessage> paramList, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString1, "systemInstruction");
    Intrinsics.checkNotNullParameter(paramList, "history");
    Intrinsics.checkNotNullParameter(paramString2, "prompt");
    return FlowKt.flowOn(FlowKt.flow(new DesktopOfflineAiRuntime$stream$1(paramList, paramString1, paramString2, null)), (CoroutineContext)Dispatchers.getDefault());
  }
  
  public final void close() {
    if (this.engine != null) {
      this.engine.close();
    } else {
    
    } 
    this.engine = null;
  }
  
  private final Object installModel(Continuation<? super Path> paramContinuation) {
    DesktopOfflineAiRuntime$installModel$1 desktopOfflineAiRuntime$installModel$1;
    if (paramContinuation instanceof DesktopOfflineAiRuntime$installModel$1 && ((desktopOfflineAiRuntime$installModel$1 = (DesktopOfflineAiRuntime$installModel$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopOfflineAiRuntime$installModel$1.label -= Integer.MIN_VALUE;
    } else {
      desktopOfflineAiRuntime$installModel$1 = new DesktopOfflineAiRuntime$installModel$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopOfflineAiRuntime$installModel$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopOfflineAiRuntime$installModel$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        desktopOfflineAiRuntime$installModel$1.label = 1;
        if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new DesktopOfflineAiRuntime$installModel$2(null), (Continuation)desktopOfflineAiRuntime$installModel$1) == object2)
          return object2; 
        Intrinsics.checkNotNullExpressionValue(BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new DesktopOfflineAiRuntime$installModel$2(null), (Continuation)desktopOfflineAiRuntime$installModel$1), "withContext(...)");
        return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new DesktopOfflineAiRuntime$installModel$2(null), (Continuation)desktopOfflineAiRuntime$installModel$1);
      case 1:
        ResultKt.throwOnFailure(object1);
        Intrinsics.checkNotNullExpressionValue(object1, "withContext(...)");
        return object1;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private final boolean matchesExpected(Path paramPath) {
    if (!Files.isRegularFile(paramPath, new java.nio.file.LinkOption[0]) || Files.size(paramPath) != 347251840L)
      return false; 
    null = MessageDigest.getInstance("SHA-256");
    InputStream inputStream = Files.newInputStream(paramPath, new java.nio.file.OpenOption[0]);
    MessageDigest messageDigest = null;
    try {
      InputStream inputStream1 = inputStream;
      inputStream1 = new DigestInputStream(new BufferedInputStream(inputStream1), null);
      MessageDigest messageDigest1 = null;
      try {
        Intrinsics.checkNotNullExpressionValue(OutputStream.nullOutputStream(), "nullOutputStream(...)");
        DigestInputStream digestInputStream;
        ByteStreamsKt.copyTo$default(digestInputStream = (DigestInputStream)inputStream1, OutputStream.nullOutputStream(), 0, 2, null);
      } catch (Throwable throwable) {
        messageDigest1 = null = null;
        throw null;
      } finally {
        CloseableKt.closeFinally(inputStream1, (Throwable)messageDigest1);
      } 
    } catch (Throwable throwable) {
      messageDigest = null = null;
      throw null;
    } finally {
      CloseableKt.closeFinally(inputStream, (Throwable)messageDigest);
    } 
    Intrinsics.checkNotNullExpressionValue(SYNTHETIC_LOCAL_VARIABLE_2.digest(), "digest(...)");
    return StringsKt.equals(toHex(SYNTHETIC_LOCAL_VARIABLE_2.digest()), "2DF6821EC12702DAFD33915E7A1A1ADC7C4B053F3672FD9555DFAF3A114C4139", true);
  }
  
  private static String toHex(byte[] paramArrayOfbyte) {
    return ArraysKt.joinToString$default(paramArrayOfbyte, "", null, null, 0, null, DesktopOfflineAiRuntime::toHex$lambda$0, 30, null);
  }
  
  private static final CharSequence toHex$lambda$0(byte paramByte) {
    String str = "%02X";
    Object[] arrayOfObject;
    (arrayOfObject = new Object[1])[0] = Byte.valueOf(paramByte);
    Intrinsics.checkNotNullExpressionValue(String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length)), "format(...)");
    return String.format(str, Arrays.copyOf(arrayOfObject, arrayOfObject.length));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\003\n\002\020\t\n\000\n\002\020\b\n\002\b\003\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\tXT¢\006\002\n\000R\016\020\n\032\0020\013XT¢\006\002\n\000R\016\020\f\032\0020\013XT¢\006\002\n\000R\016\020\r\032\0020\013XT¢\006\002\n\000¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopOfflineAiRuntime$Companion;", "", "<init>", "()V", "MODEL_RESOURCE", "", "MODEL_FILE_NAME", "MODEL_SHA256", "MODEL_SIZE_BYTES", "", "MAX_CONTEXT_TOKENS", "", "MAX_OUTPUT_TOKENS", "COPY_BUFFER_SIZE", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @DebugMetadata(f = "AI", l = {104}, nl = {129}, i = {}, s = {}, n = {}, m = "installModel", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopOfflineAiRuntime$installModel$1 extends ContinuationImpl {
    int label;
    
    DesktopOfflineAiRuntime$installModel$1(Continuation<? super DesktopOfflineAiRuntime$installModel$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopOfflineAiRuntime.this.installModel((Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime$installModel$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\f\n\000\n\002\030\002\n\000\n\002\030\002\020\000\032\n \002*\004\030\0010\0010\001*\0020\003H\n"}, d2 = {"<anonymous>", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopOfflineAiRuntime$installModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Path>, Object> {
    private int label;
    
    DesktopOfflineAiRuntime$installModel$2(Continuation<? super DesktopOfflineAiRuntime$installModel$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      Files.createDirectories((Path)(param1Object = DesktopDirectories.INSTANCE.aiModels()), (FileAttribute<?>[])new FileAttribute[0]);
      Files.createDirectories(DesktopDirectories.INSTANCE.aiCache(), (FileAttribute<?>[])new FileAttribute[0]);
      Path path = param1Object.resolve("qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm");
      Intrinsics.checkNotNull(path);
      if (DesktopOfflineAiRuntime.this.matchesExpected(path))
        return path; 
      Files.deleteIfExists((Path)(param1Object = param1Object.resolve("qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm.part")));
      MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
      if (coroutineScope.getClass().getResourceAsStream("/models/qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm") == null) {
        coroutineScope.getClass().getResourceAsStream("/models/qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm");
        String str = "The bundled offline model is missing from this installation.";
        throw new IllegalArgumentException(str.toString());
      } 
      DesktopOfflineAiRuntime desktopOfflineAiRuntime = DesktopOfflineAiRuntime.this;
      try {
        object = new DigestInputStream(new BufferedInputStream((InputStream)object), messageDigest);
        Path path1 = null;
        try {
          DigestInputStream digestInputStream = (DigestInputStream)object;
          BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(Files.newOutputStream((Path)param1Object, new java.nio.file.OpenOption[0]));
          Path path2 = null;
          try {
            BufferedOutputStream bufferedOutputStream1 = bufferedOutputStream;
            ByteStreamsKt.copyTo(digestInputStream, bufferedOutputStream1, 262144);
          } catch (Throwable throwable) {
            path2 = path = null;
            throw path;
          } finally {
            CloseableKt.closeFinally(bufferedOutputStream, (Throwable)path2);
          } 
        } catch (Throwable throwable) {
          path1 = path = null;
          throw path;
        } finally {
          CloseableKt.closeFinally((Closeable)object, (Throwable)path1);
        } 
        if (!((Files.size((Path)param1Object) == 347251840L) ? 1 : 0)) {
          String str = "Bundled model size verification failed.";
          throw new IllegalArgumentException(str.toString());
        } 
        Intrinsics.checkNotNullExpressionValue(messageDigest.digest(), "digest(...)");
        if (!StringsKt.equals(DesktopOfflineAiRuntime.access$toHex(desktopOfflineAiRuntime, messageDigest.digest()), "2DF6821EC12702DAFD33915E7A1A1ADC7C4B053F3672FD9555DFAF3A114C4139", true)) {
          String str = "Bundled model integrity verification failed.";
          throw new IllegalArgumentException(str.toString());
        } 
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.REPLACE_EXISTING;
        arrayOfCopyOption[1] = StandardCopyOption.ATOMIC_MOVE;
        Files.move((Path)param1Object, path, arrayOfCopyOption);
        Object object1 = Result.constructor-impl(path);
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Object object;
      if (Result.exceptionOrNull-impl(object = object) != null)
        Files.deleteIfExists((Path)param1Object); 
      ResultKt.throwOnFailure(object);
      return object;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopOfflineAiRuntime$installModel$2 desktopOfflineAiRuntime$installModel$2;
      (desktopOfflineAiRuntime$installModel$2 = new DesktopOfflineAiRuntime$installModel$2((Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopOfflineAiRuntime$installModel$2;
    }
  }
  
  @DebugMetadata(f = "AI", l = {159, 49, 58}, nl = {160, 50, 58}, i = {0, 1, 2, 2, 2, 2}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$3"}, n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv", "model", "candidate", "$this$prepare_u24lambda_u240_u240"}, m = "prepare", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopOfflineAiRuntime$prepare$1 extends ContinuationImpl {
    Mutex L$0$5f790d9c;
    
    Object L$1;
    
    Engine L$2$5f790d9c;
    
    Object L$3;
    
    int label;
    
    DesktopOfflineAiRuntime$prepare$1(Continuation<? super DesktopOfflineAiRuntime$prepare$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopOfflineAiRuntime.this.prepare((Continuation<? super Unit>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime$prepare$2$1$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopOfflineAiRuntime$prepare$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private int label;
    
    DesktopOfflineAiRuntime$prepare$2$1$1(Engine param1Engine, Continuation<? super DesktopOfflineAiRuntime$prepare$2$1$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      this.$candidate.initialize();
      return Unit.INSTANCE;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopOfflineAiRuntime$prepare$2$1$1(this.$candidate, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {159, 69, 85}, nl = {160, 70, 91}, i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6"}, n = {"$this$flow", "$this$withLock_u24default$iv", "$this$flow", "$this$withLock_u24default$iv", "$this$flow", "$this$withLock_u24default$iv", "config", "loaded", "conversation", "initialMessages"}, m = "invokeSuspend", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime$stream$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\016\n\000\n\002\020\002\n\002\030\002\n\002\020\016\020\000\032\0020\001*\b\022\004\022\0020\0030\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""})
  static final class DesktopOfflineAiRuntime$stream$1 extends SuspendLambda implements Function2<FlowCollector<? super String>, Continuation<? super Unit>, Object> {
    private Mutex L$1$5f790d9c;
    
    private Object L$2;
    
    private Object L$3;
    
    private Object L$4;
    
    private Object L$5;
    
    private Object L$6;
    
    private int label;
    
    DesktopOfflineAiRuntime$stream$1(List<DesktopAiMessage> param1List, String param1String1, String param1String2, Continuation<? super DesktopOfflineAiRuntime$stream$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<DesktopAiMessage> param1Object) {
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
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopOfflineAiRuntime$stream$1 desktopOfflineAiRuntime$stream$1;
      (desktopOfflineAiRuntime$stream$1 = new DesktopOfflineAiRuntime$stream$1(this.$history, this.$systemInstruction, this.$prompt, (Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopOfflineAiRuntime$stream$1;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopOfflineAiRuntime.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */