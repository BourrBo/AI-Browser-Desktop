package com.aibrowser.desktop.engine.webview2;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000B\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\001\030\000 \0252\0020\001:\001\025B\007¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\007H@¢\006\002\020\bJ\026\020\t\032\0020\n2\006\020\013\032\0020\007H@¢\006\002\020\bJ\026\020\f\032\0020\r2\006\020\013\032\0020\007H@¢\006\002\020\bJ*\020\016\032\002H\017\"\f\b\000\020\017*\0060\020j\002`\0212\f\020\022\032\b\022\004\022\002H\0170\023H@¢\006\002\020\024Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\002¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;", "Lcom/aibrowser/desktop/engine/webview2/RendererPipeConnector;", "<init>", "()V", "connect", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "pipeName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectInput", "Ljava/io/InputStream;", "path", "connectOutput", "Ljava/io/OutputStream;", "connectStream", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "open", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsNamedPipeConnector implements RendererPipeConnector {
  private static final Regex PIPE_NAME = new Regex("^[A-Za-z0-9-]{20,100}$");
  
  public final Object connect(String paramString, Continuation<? super RendererDuplex> paramContinuation) {
    if (!PIPE_NAME.matches(paramString)) {
      paramString = "Renderer pipe name is invalid.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    return TimeoutKt.withTimeout(10000L, new WindowsNamedPipeConnector$connect$3(paramString, null), paramContinuation);
  }
  
  private final <T extends AutoCloseable> Object connectStream(Function0<? extends T> paramFunction0, Continuation<? super T> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector$connectStream$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector$connectStream$1
    //   11: dup
    //   12: astore #4
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #4
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector$connectStream$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;Lkotlin/coroutines/Continuation;)V
    //   47: astore #4
    //   49: aload #4
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore_3
    //   55: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   58: astore #5
    //   60: aload #4
    //   62: getfield label : I
    //   65: tableswitch default -> 245, 0 -> 92, 1 -> 154, 2 -> 218
    //   92: aload_3
    //   93: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   96: aconst_null
    //   97: astore_2
    //   98: aload_2
    //   99: ifnonnull -> 243
    //   102: invokestatic getIO : ()Lkotlinx/coroutines/CoroutineDispatcher;
    //   105: checkcast kotlin/coroutines/CoroutineContext
    //   108: new com/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector$connectStream$2
    //   111: dup
    //   112: aload_1
    //   113: aconst_null
    //   114: invokespecial <init> : (Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V
    //   117: checkcast kotlin/jvm/functions/Function2
    //   120: aload #4
    //   122: dup
    //   123: aload_1
    //   124: putfield L$0$5f790d9c : Lkotlin/jvm/functions/Function0;
    //   127: aload #4
    //   129: aload_2
    //   130: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   133: putfield L$1 : Ljava/lang/Object;
    //   136: aload #4
    //   138: iconst_1
    //   139: putfield label : I
    //   142: invokestatic withContext : (Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   145: dup
    //   146: aload #5
    //   148: if_acmpne -> 177
    //   151: aload #5
    //   153: areturn
    //   154: aload #4
    //   156: getfield L$1 : Ljava/lang/Object;
    //   159: checkcast java/lang/AutoCloseable
    //   162: pop
    //   163: aload #4
    //   165: getfield L$0$5f790d9c : Lkotlin/jvm/functions/Function0;
    //   168: checkcast kotlin/jvm/functions/Function0
    //   171: astore_1
    //   172: aload_3
    //   173: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   176: aload_3
    //   177: checkcast java/lang/AutoCloseable
    //   180: dup
    //   181: astore_2
    //   182: ifnonnull -> 98
    //   185: ldc2_w 50
    //   188: aload #4
    //   190: dup
    //   191: aload_1
    //   192: putfield L$0$5f790d9c : Lkotlin/jvm/functions/Function0;
    //   195: aload #4
    //   197: aload_2
    //   198: putfield L$1 : Ljava/lang/Object;
    //   201: aload #4
    //   203: iconst_2
    //   204: putfield label : I
    //   207: invokestatic delay : (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    //   210: aload #5
    //   212: if_acmpne -> 240
    //   215: aload #5
    //   217: areturn
    //   218: aload #4
    //   220: getfield L$1 : Ljava/lang/Object;
    //   223: checkcast java/lang/AutoCloseable
    //   226: astore_2
    //   227: aload #4
    //   229: getfield L$0$5f790d9c : Lkotlin/jvm/functions/Function0;
    //   232: checkcast kotlin/jvm/functions/Function0
    //   235: astore_1
    //   236: aload_3
    //   237: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   240: goto -> 98
    //   243: aload_2
    //   244: areturn
    //   245: new java/lang/IllegalStateException
    //   248: dup
    //   249: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   251: invokespecial <init> : (Ljava/lang/String;)V
    //   254: athrow
  }
  
  private static final FileInputStream connectInput$lambda$0(String paramString) {
    return new FileInputStream(paramString);
  }
  
  private static final FileOutputStream connectOutput$lambda$0(String paramString) {
    return new FileOutputStream(paramString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\003\n\002\020\016\n\002\b\002\n\002\020\t\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R\016\020\b\032\0020\tXT¢\006\002\n\000R\016\020\n\032\0020\tXT¢\006\002\n\000R\016\020\013\032\0020\fXT¢\006\002\n\000R\016\020\r\032\0020\fXT¢\006\002\n\000¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector$Companion;", "", "<init>", "()V", "PIPE_NAME", "Lkotlin/text/Regex;", "getPIPE_NAME", "()Lkotlin/text/Regex;", "COMMAND_SUFFIX", "", "EVENT_SUFFIX", "CONNECT_TIMEOUT_MILLIS", "", "RETRY_MILLIS", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
  
  @DebugMetadata(f = "AI", l = {20, 22}, nl = {21, 23}, i = {1}, s = {"L$0"}, n = {"commands"}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector$connect$3", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\030\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WindowsNamedPipeConnector$connect$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super RendererDuplex>, Object> {
    private Object L$0;
    
    private int label;
    
    WindowsNamedPipeConnector$connect$3(String param1String, Continuation<? super WindowsNamedPipeConnector$connect$3> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   3: astore_3
      //   4: aload_0
      //   5: getfield label : I
      //   8: tableswitch default -> 160, 0 -> 36, 1 -> 72, 2 -> 118
      //   36: aload_1
      //   37: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   40: aload_0
      //   41: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;
      //   44: aload_0
      //   45: getfield $pipeName : Ljava/lang/String;
      //   48: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
      //   53: aload_0
      //   54: checkcast kotlin/coroutines/Continuation
      //   57: aload_0
      //   58: iconst_1
      //   59: putfield label : I
      //   62: invokestatic access$connectOutput : (Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   65: dup
      //   66: aload_3
      //   67: if_acmpne -> 77
      //   70: aload_3
      //   71: areturn
      //   72: aload_1
      //   73: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   76: aload_1
      //   77: checkcast java/io/OutputStream
      //   80: astore_2
      //   81: aload_0
      //   82: getfield this$0 : Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;
      //   85: aload_0
      //   86: getfield $pipeName : Ljava/lang/String;
      //   89: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
      //   94: aload_0
      //   95: checkcast kotlin/coroutines/Continuation
      //   98: aload_0
      //   99: aload_2
      //   100: putfield L$0 : Ljava/lang/Object;
      //   103: aload_0
      //   104: iconst_2
      //   105: putfield label : I
      //   108: invokestatic access$connectInput : (Lcom/aibrowser/desktop/engine/webview2/WindowsNamedPipeConnector;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      //   111: dup
      //   112: aload_3
      //   113: if_acmpne -> 131
      //   116: aload_3
      //   117: areturn
      //   118: aload_0
      //   119: getfield L$0 : Ljava/lang/Object;
      //   122: checkcast java/io/OutputStream
      //   125: astore_2
      //   126: aload_1
      //   127: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   130: aload_1
      //   131: checkcast java/io/InputStream
      //   134: astore_1
      //   135: new com/aibrowser/desktop/engine/webview2/DirectionalPipeDuplex
      //   138: dup
      //   139: aload_2
      //   140: aload_1
      //   141: invokespecial <init> : (Ljava/io/OutputStream;Ljava/io/InputStream;)V
      //   144: invokevirtual asDuplex : ()Lcom/aibrowser/desktop/engine/webview2/RendererDuplex;
      //   147: astore_1
      //   148: goto -> 158
      //   151: astore_1
      //   152: aload_2
      //   153: invokevirtual close : ()V
      //   156: aload_1
      //   157: athrow
      //   158: aload_1
      //   159: areturn
      //   160: new java/lang/IllegalStateException
      //   163: dup
      //   164: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   166: invokespecial <init> : (Ljava/lang/String;)V
      //   169: athrow
      // Exception table:
      //   from	to	target	type
      //   81	111	151	java/util/concurrent/CancellationException
      //   126	148	151	java/util/concurrent/CancellationException
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WindowsNamedPipeConnector$connect$3(this.$pipeName, (Continuation)param1Continuation);
    }
  }
  
  @DebugMetadata(f = "AI", l = {38, 41}, nl = {41, 43}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"open", "connected", "open", "connected"}, m = "connectStream", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class WindowsNamedPipeConnector$connectStream$1<T extends AutoCloseable> extends ContinuationImpl {
    Function0 L$0$5f790d9c;
    
    Object L$1;
    
    int label;
    
    WindowsNamedPipeConnector$connectStream$1(Continuation<? super WindowsNamedPipeConnector$connectStream$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return WindowsNamedPipeConnector.access$connectStream(WindowsNamedPipeConnector.this, null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.engine.webview2.WindowsNamedPipeConnector$connectStream$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\020\n\002\b\002\n\002\030\002\n\002\030\002\n\002\030\002\020\000\032\004\030\001H\001\"\f\b\000\020\001*\0060\002j\002`\003*\0020\004H\n"}, d2 = {"<anonymous>", "T", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class WindowsNamedPipeConnector$connectStream$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
    private int label;
    
    WindowsNamedPipeConnector$connectStream$2(Function0<? extends T> param1Function0, Continuation<? super WindowsNamedPipeConnector$connectStream$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object<T> param1Object) {
      IntrinsicsKt.getCOROUTINE_SUSPENDED();
      ResultKt.throwOnFailure(param1Object);
      param1Object = (Object<T>)this.$open;
      try {
        param1Object = (Object<T>)Result.constructor-impl(param1Object.invoke());
      } catch (Throwable throwable) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Object object;
      return Result.isFailure-impl(object = object) ? null : object;
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new WindowsNamedPipeConnector$connectStream$2(this.$open, (Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsNamedPipeConnector.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */