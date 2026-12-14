package com.aibrowser.desktop.search;

import java.net.URI;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\020\"\n\000\n\002\020\013\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\034\020\004\032\0020\0052\006\020\006\032\0020\0052\f\020\007\032\b\022\004\022\0020\0050\bJ\030\020\t\032\0020\n2\006\020\013\032\0020\0052\006\020\f\032\0020\005H\002J\020\020\r\032\0020\0162\006\020\017\032\0020\020H\002R\016\020\021\032\0020\005XT¢\006\002\n\000Ê\001\f\b\023\022\b\b\024\022\004\b\003\020\002¨\006\022"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopPrivateSearchNavigation;", "", "<init>", "()V", "sanitizeRestoredUrl", "", "url", "privateSearchOrigins", "", "isSearchPageAtOrigin", "", "value", "originValue", "effectivePort", "", "uri", "Ljava/net/URI;", "SEARCH_PATH", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivateSearchNavigation {
  public static final DesktopPrivateSearchNavigation INSTANCE = new DesktopPrivateSearchNavigation();
  
  public static String sanitizeRestoredUrl(String paramString, Set<String> paramSet) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'url'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'privateSearchOrigins'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_1
    //   13: checkcast java/lang/Iterable
    //   16: dup
    //   17: astore_1
    //   18: instanceof java/util/Collection
    //   21: ifeq -> 36
    //   24: aload_1
    //   25: checkcast java/util/Collection
    //   28: invokeinterface isEmpty : ()Z
    //   33: ifne -> 79
    //   36: aload_1
    //   37: invokeinterface iterator : ()Ljava/util/Iterator;
    //   42: astore_1
    //   43: aload_1
    //   44: invokeinterface hasNext : ()Z
    //   49: ifeq -> 79
    //   52: aload_1
    //   53: invokeinterface next : ()Ljava/lang/Object;
    //   58: dup
    //   59: astore_2
    //   60: checkcast java/lang/String
    //   63: astore_2
    //   64: getstatic com/aibrowser/desktop/search/DesktopPrivateSearchNavigation.INSTANCE : Lcom/aibrowser/desktop/search/DesktopPrivateSearchNavigation;
    //   67: aload_0
    //   68: aload_2
    //   69: invokespecial isSearchPageAtOrigin : (Ljava/lang/String;Ljava/lang/String;)Z
    //   72: ifeq -> 43
    //   75: iconst_1
    //   76: goto -> 80
    //   79: iconst_0
    //   80: ifeq -> 86
    //   83: ldc 'aibrowser://home'
    //   85: areturn
    //   86: aload_0
    //   87: areturn
  }
  
  private final boolean isSearchPageAtOrigin(String paramString1, String paramString2) {
    DesktopPrivateSearchNavigation desktopPrivateSearchNavigation = this;
    try {
      URI uRI1 = new URI(paramString1);
      char[] arrayOfChar;
      (arrayOfChar = new char[1])[0] = '/';
      URI uRI2;
      if ((uRI2 = new URI(StringsKt.trimEnd(StringsKt.trim(paramString2).toString(), arrayOfChar))).getPath() == null)
        (uRI2 = new URI(StringsKt.trimEnd(StringsKt.trim(paramString2).toString(), arrayOfChar))).getPath(); 
      (arrayOfChar = new char[1])[0] = '/';
      String str = StringsKt.trimEnd("", arrayOfChar) + "/search";
      object1 = Result.constructor-impl(Boolean.valueOf((StringsKt.equals(uRI1.getScheme(), uRI2.getScheme(), true) && StringsKt.equals(uRI1.getHost(), uRI2.getHost(), true) && effectivePort(uRI1) == effectivePort(uRI2) && Intrinsics.areEqual(uRI1.getPath(), str))));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2 = object1;
    Object object1 = Boolean.FALSE;
    return ((Boolean)(Result.isFailure-impl(object2) ? (Boolean)object1 : (Boolean)object2)).booleanValue();
  }
  
  private static int effectivePort(URI paramURI) {
    return (paramURI.getPort() != -1) ? paramURI.getPort() : (StringsKt.equals(paramURI.getScheme(), "https", true) ? 443 : (StringsKt.equals(paramURI.getScheme(), "http", true) ? 80 : -1));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopPrivateSearchNavigation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */