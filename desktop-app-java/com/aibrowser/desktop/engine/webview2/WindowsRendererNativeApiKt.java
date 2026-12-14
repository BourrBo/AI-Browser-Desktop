package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\030\n\000\n\002\020\002\n\000\n\002\020\021\n\002\030\002\n\002\030\002\n\002\b\002\0321\020\000\032\0020\0012\"\020\002\032\022\022\016\b\001\022\n\030\0010\004j\004\030\001`\0050\003\"\n\030\0010\004j\004\030\001`\005H\000¢\006\002\020\006¨\006\007"}, d2 = {"closeRendererResources", "", "resources", "", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "([Ljava/lang/AutoCloseable;)V", "AI Browser:desktop-app"})
public final class WindowsRendererNativeApiKt {
  public static final void closeRendererResources(AutoCloseable... paramVarArgs) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'resources'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: dup
    //   8: astore_0
    //   9: astore_1
    //   10: new java/util/ArrayList
    //   13: dup
    //   14: aload_0
    //   15: arraylength
    //   16: invokespecial <init> : (I)V
    //   19: checkcast java/util/Collection
    //   22: astore_0
    //   23: iconst_0
    //   24: istore_2
    //   25: aload_1
    //   26: arraylength
    //   27: istore_3
    //   28: iload_2
    //   29: iload_3
    //   30: if_icmpge -> 115
    //   33: aload_1
    //   34: iload_2
    //   35: aaload
    //   36: astore #4
    //   38: aload_0
    //   39: aload #4
    //   41: astore #4
    //   43: astore #5
    //   45: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   48: pop
    //   49: aload #4
    //   51: dup
    //   52: ifnull -> 66
    //   55: invokeinterface close : ()V
    //   60: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   63: goto -> 68
    //   66: pop
    //   67: aconst_null
    //   68: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   71: astore #4
    //   73: goto -> 92
    //   76: astore #4
    //   78: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   81: pop
    //   82: aload #4
    //   84: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   87: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   90: astore #4
    //   92: aload #4
    //   94: invokestatic isSuccess-impl : (Ljava/lang/Object;)Z
    //   97: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   100: aload #5
    //   102: swap
    //   103: invokeinterface add : (Ljava/lang/Object;)Z
    //   108: pop
    //   109: iinc #2, 1
    //   112: goto -> 28
    //   115: aload_0
    //   116: checkcast java/util/List
    //   119: dup
    //   120: astore_0
    //   121: checkcast java/lang/Iterable
    //   124: dup
    //   125: astore_0
    //   126: checkcast java/util/Collection
    //   129: invokeinterface isEmpty : ()Z
    //   134: ifne -> 176
    //   137: aload_0
    //   138: invokeinterface iterator : ()Ljava/util/Iterator;
    //   143: astore_1
    //   144: aload_1
    //   145: invokeinterface hasNext : ()Z
    //   150: ifeq -> 176
    //   153: aload_1
    //   154: invokeinterface next : ()Ljava/lang/Object;
    //   159: dup
    //   160: astore_0
    //   161: checkcast java/lang/Boolean
    //   164: invokevirtual booleanValue : ()Z
    //   167: dup
    //   168: istore_0
    //   169: ifne -> 144
    //   172: iconst_0
    //   173: goto -> 177
    //   176: iconst_1
    //   177: ifne -> 195
    //   180: ldc 'Renderer native cleanup was not acknowledged.'
    //   182: astore_0
    //   183: new java/lang/IllegalStateException
    //   186: dup
    //   187: aload_0
    //   188: invokevirtual toString : ()Ljava/lang/String;
    //   191: invokespecial <init> : (Ljava/lang/String;)V
    //   194: athrow
    //   195: return
    // Exception table:
    //   from	to	target	type
    //   45	73	76	java/lang/Throwable
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererNativeApiKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */