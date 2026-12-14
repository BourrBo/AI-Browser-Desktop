package com.aibrowser.desktop;

import com.aibrowser.core.branding.BrowserEdition;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\027\020\n\032\0020\0052\b\020\013\032\004\030\0010\fH\000¢\006\002\b\rR\033\020\004\032\0020\0058FX\002¢\006\f\n\004\b\b\020\t\032\004\b\006\020\007Ê\001\f\b\017\022\b\b\020\022\004\b\003\020\002¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/DesktopEdition;", "", "<init>", "()V", "current", "Lcom/aibrowser/core/branding/BrowserEdition;", "getCurrent", "()Lcom/aibrowser/core/branding/BrowserEdition;", "current$delegate", "Lkotlin/Lazy;", "readMarker", "input", "Ljava/io/InputStream;", "readMarker$AI_Browser_desktop_app", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopEdition {
  public static final DesktopEdition INSTANCE = new DesktopEdition();
  
  private static final Lazy current$delegate = LazyKt.lazy(DesktopEdition::current_delegate$lambda$0);
  
  public static BrowserEdition getCurrent() {
    Lazy lazy;
    return (BrowserEdition)(lazy = current$delegate).getValue();
  }
  
  private static BrowserEdition readMarker$AI_Browser_desktop_app(InputStream paramInputStream) {
    // Byte code:
    //   0: aload_0
    //   1: dup
    //   2: ifnonnull -> 21
    //   5: pop
    //   6: ldc 'Packaged browser edition identity is missing.'
    //   8: astore_0
    //   9: new java/lang/IllegalStateException
    //   12: dup
    //   13: aload_0
    //   14: invokevirtual toString : ()Ljava/lang/String;
    //   17: invokespecial <init> : (Ljava/lang/String;)V
    //   20: athrow
    //   21: checkcast java/io/Closeable
    //   24: astore_0
    //   25: aconst_null
    //   26: astore_1
    //   27: aload_0
    //   28: checkcast java/io/InputStream
    //   31: dup
    //   32: astore_2
    //   33: sipush #1025
    //   36: invokevirtual readNBytes : (I)[B
    //   39: astore_2
    //   40: aload_0
    //   41: aconst_null
    //   42: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   45: aload_2
    //   46: goto -> 62
    //   49: dup
    //   50: astore_2
    //   51: astore_1
    //   52: aload_2
    //   53: athrow
    //   54: astore_2
    //   55: aload_0
    //   56: aload_1
    //   57: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   60: aload_2
    //   61: athrow
    //   62: dup
    //   63: astore_0
    //   64: arraylength
    //   65: sipush #1024
    //   68: if_icmpgt -> 75
    //   71: iconst_1
    //   72: goto -> 76
    //   75: iconst_0
    //   76: ifne -> 94
    //   79: ldc 'Packaged browser edition identity is invalid.'
    //   81: astore_1
    //   82: new java/lang/IllegalStateException
    //   85: dup
    //   86: aload_1
    //   87: invokevirtual toString : ()Ljava/lang/String;
    //   90: invokespecial <init> : (Ljava/lang/String;)V
    //   93: athrow
    //   94: new java/util/Properties
    //   97: dup
    //   98: invokespecial <init> : ()V
    //   101: dup
    //   102: astore_1
    //   103: astore_2
    //   104: new java/io/ByteArrayInputStream
    //   107: dup
    //   108: aload_0
    //   109: invokestatic checkNotNull : (Ljava/lang/Object;)V
    //   112: aload_0
    //   113: invokespecial <init> : ([B)V
    //   116: checkcast java/io/Closeable
    //   119: astore_0
    //   120: aconst_null
    //   121: astore_3
    //   122: aload_0
    //   123: checkcast java/io/InputStream
    //   126: astore #4
    //   128: aload_2
    //   129: aload #4
    //   131: invokevirtual load : (Ljava/io/InputStream;)V
    //   134: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   137: pop
    //   138: aload_0
    //   139: aconst_null
    //   140: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   143: goto -> 159
    //   146: dup
    //   147: astore_1
    //   148: astore_3
    //   149: aload_1
    //   150: athrow
    //   151: astore_1
    //   152: aload_0
    //   153: aload_3
    //   154: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   157: aload_1
    //   158: athrow
    //   159: aload_1
    //   160: dup
    //   161: astore_0
    //   162: invokevirtual stringPropertyNames : ()Ljava/util/Set;
    //   165: ldc 'key'
    //   167: invokestatic setOf : (Ljava/lang/Object;)Ljava/util/Set;
    //   170: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   173: ifne -> 191
    //   176: ldc 'Packaged browser edition identity is invalid.'
    //   178: astore_2
    //   179: new java/lang/IllegalStateException
    //   182: dup
    //   183: aload_2
    //   184: invokevirtual toString : ()Ljava/lang/String;
    //   187: invokespecial <init> : (Ljava/lang/String;)V
    //   190: athrow
    //   191: getstatic com/aibrowser/core/branding/BrowserEdition.Companion : Lcom/aibrowser/core/branding/BrowserEdition$Companion;
    //   194: pop
    //   195: aload_0
    //   196: ldc 'key'
    //   198: invokevirtual getProperty : (Ljava/lang/String;)Ljava/lang/String;
    //   201: dup
    //   202: ldc 'getProperty(...)'
    //   204: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   207: dup
    //   208: astore_0
    //   209: ldc 'key'
    //   211: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   214: invokestatic getEntries : ()Lkotlin/enums/EnumEntries;
    //   217: checkcast java/lang/Iterable
    //   220: dup
    //   221: astore_1
    //   222: invokeinterface iterator : ()Ljava/util/Iterator;
    //   227: astore_1
    //   228: aload_1
    //   229: invokeinterface hasNext : ()Z
    //   234: ifeq -> 264
    //   237: aload_1
    //   238: invokeinterface next : ()Ljava/lang/Object;
    //   243: dup
    //   244: astore_2
    //   245: checkcast com/aibrowser/core/branding/BrowserEdition
    //   248: dup
    //   249: astore_3
    //   250: invokevirtual getKey : ()Ljava/lang/String;
    //   253: aload_0
    //   254: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   257: ifeq -> 228
    //   260: aload_2
    //   261: goto -> 265
    //   264: aconst_null
    //   265: dup
    //   266: ifnonnull -> 285
    //   269: pop
    //   270: ldc 'Unknown browser edition. Expected original, sentinel, clarity or forge.'
    //   272: astore_0
    //   273: new java/lang/IllegalArgumentException
    //   276: dup
    //   277: aload_0
    //   278: invokevirtual toString : ()Ljava/lang/String;
    //   281: invokespecial <init> : (Ljava/lang/String;)V
    //   284: athrow
    //   285: checkcast com/aibrowser/core/branding/BrowserEdition
    //   288: areturn
    // Exception table:
    //   from	to	target	type
    //   27	40	49	java/lang/Throwable
    //   27	40	54	finally
    //   49	54	54	finally
    //   122	138	146	java/lang/Throwable
    //   122	138	151	finally
    //   146	151	151	finally
  }
  
  private static final BrowserEdition current_delegate$lambda$0() {
    return readMarker$AI_Browser_desktop_app(DesktopEdition.class.getResourceAsStream("/browser-build-edition.properties"));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEdition.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */