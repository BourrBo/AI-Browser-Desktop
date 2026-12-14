package com.aibrowser.desktop.security;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\000\n\002\020\"\n\002\020\016\n\002\b\004\n\002\020\013\n\002\b\f\n\002\030\002\n\000\b\007\030\000 \0242\0020\001:\001\024B%\b\002\022\f\020\002\032\b\022\004\022\0020\0040\003\022\f\020\005\032\b\022\004\022\0020\0040\003¢\006\004\b\006\020\007J\030\020\b\032\0020\t2\b\020\n\032\004\030\0010\0042\006\020\013\032\0020\004J\030\020\f\032\0020\t2\b\020\n\032\004\030\0010\0042\006\020\013\032\0020\004J\006\020\r\032\0020\004J\032\020\016\032\0020\t*\b\022\004\022\0020\0040\0032\006\020\017\032\0020\004H\002J\022\020\017\032\004\030\0010\0042\006\020\020\032\0020\004H\002J\030\020\021\032\0020\t2\006\020\022\032\0020\0042\006\020\023\032\0020\004H\002R\024\020\002\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000R\024\020\005\032\b\022\004\022\0020\0040\003X\004¢\006\002\n\000Ê\001\f\b\026\022\b\b\027\022\004\b\003\020\002¨\006\025"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopTrackerBlocker;", "", "blockedHosts", "", "", "allowedHosts", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "shouldBlock", "", "topLevelUrl", "resourceUrl", "isThirdParty", "rendererRulesJson", "matches", "host", "value", "sameSite", "first", "second", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopTrackerBlocker {
  public static final Companion Companion = new Companion((byte)0);
  
  private final Set<String> blockedHosts;
  
  private final Set<String> allowedHosts;
  
  private DesktopTrackerBlocker(Set<String> paramSet1, Set<String> paramSet2) {
    this.blockedHosts = paramSet1;
    this.allowedHosts = paramSet2;
  }
  
  public final String rendererRulesJson() {
    JsonObjectBuilder jsonObjectBuilder1;
    JsonObjectBuilder jsonObjectBuilder2;
    JsonElementBuildersKt.put(jsonObjectBuilder2 = jsonObjectBuilder1 = new JsonObjectBuilder(), "version", Integer.valueOf(1));
    List<JsonPrimitive> list2 = CollectionsKt.sorted(this.blockedHosts);
    String str2 = "blockedHosts";
    JsonObjectBuilder jsonObjectBuilder3 = jsonObjectBuilder2;
    List<JsonPrimitive> list3 = list2;
    list2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
    for (String str : list3) {
      str = str;
      List<JsonPrimitive> list = list2;
      list.add(JsonElementKt.JsonPrimitive(str));
    } 
    List<JsonPrimitive> list4 = list2;
    list2 = list4;
    jsonObjectBuilder3.put(str2, (JsonElement)new JsonArray(list2));
    list2 = CollectionsKt.sorted(this.allowedHosts);
    str2 = "allowedHosts";
    jsonObjectBuilder3 = jsonObjectBuilder2;
    list3 = list2;
    list2 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(list2, 10));
    for (String str : list3) {
      str = str;
      list4 = list2;
      list4.add(JsonElementKt.JsonPrimitive(str));
    } 
    list4 = list2;
    List<JsonPrimitive> list1 = list4;
    jsonObjectBuilder3.put(str2, (JsonElement)new JsonArray(list1));
    String str1;
    if (!(((StringsKt.encodeToByteArray(str1 = jsonObjectBuilder1.build().toString())).length <= 5242880) ? 1 : 0)) {
      str1 = "The renderer tracker rule set exceeds its safety limit.";
      throw new IllegalArgumentException(str1.toString());
    } 
    return str1;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\002\n\002\020\016\n\002\b\003\n\002\020\b\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\004\032\0020\005J\016\020\006\032\0020\0052\006\020\007\032\0020\bJ\022\020\t\032\004\030\0010\b2\006\020\n\032\0020\bH\002R\016\020\013\032\0020\fXT¢\006\002\n\000¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopTrackerBlocker$Companion;", "", "<init>", "()V", "bundled", "Lcom/aibrowser/desktop/security/DesktopTrackerBlocker;", "parse", "text", "", "normalizeRule", "rule", "MAX_RENDERER_RULE_BYTES", "", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final DesktopTrackerBlocker bundled() {
      InputStream inputStream;
      InputStreamReader inputStreamReader;
      if (DesktopTrackerBlocker.class.getResourceAsStream("/privacy_filter_list.txt") == null) {
        DesktopTrackerBlocker.class.getResourceAsStream("/privacy_filter_list.txt");
        String str1 = "The bundled privacy filter is missing.";
        throw new IllegalArgumentException(str1.toString());
      } 
      Charset charset = Charsets.UTF_8;
      null = new InputStreamReader(inputStream, charset);
      BufferedReader bufferedReader = new BufferedReader(null, 8192);
      charset = null;
      try {
        BufferedReader bufferedReader1;
        String str1 = TextStreamsKt.readText(bufferedReader1 = bufferedReader);
      } catch (Throwable throwable) {
        inputStreamReader = null = null;
        throw null;
      } finally {
        CloseableKt.closeFinally(bufferedReader, (Throwable)inputStreamReader);
      } 
      String str;
      Intrinsics.checkNotNullParameter(str = str = str1, "text");
      LinkedHashSet<String> linkedHashSet1 = new LinkedHashSet();
      LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet();
      Sequence sequence;
      Iterator<Object> iterator = (sequence = StringsKt.lineSequence(str)).iterator();
      while (iterator.hasNext()) {
        String str1;
        if (!StringsKt.isBlank(str1 = StringsKt.trim(str1 = (String)(str1 = (String)iterator.next())).toString()) && !StringsKt.startsWith$default(str1, '!', false, 2, null) && !StringsKt.startsWith$default(str1, '#', false, 2, null)) {
          boolean bool;
          str1 = (bool = StringsKt.startsWith$default(str1, "@@", false, 2, null)) ? StringsKt.removePrefix(str1, "@@") : str1;
          if (DesktopTrackerBlocker.Companion.normalizeRule(str1) != null) {
            str1 = DesktopTrackerBlocker.Companion.normalizeRule(str1);
            if (bool) {
              linkedHashSet2.add(str1);
              continue;
            } 
            linkedHashSet1.add(str1);
            continue;
          } 
          DesktopTrackerBlocker.Companion.normalizeRule(str1);
        } 
      } 
      return new DesktopTrackerBlocker(linkedHashSet1, linkedHashSet2, (byte)0);
    }
    
    private final String normalizeRule(String param1String) {
      // Byte code:
      //   0: aload_0
      //   1: astore_2
      //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   5: pop
      //   6: aload_2
      //   7: checkcast com/aibrowser/desktop/security/DesktopTrackerBlocker$Companion
      //   10: pop
      //   11: aload_1
      //   12: ldc '||'
      //   14: checkcast java/lang/CharSequence
      //   17: invokestatic removePrefix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
      //   20: ldc '^'
      //   22: checkcast java/lang/CharSequence
      //   25: invokestatic removeSuffix : (Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;
      //   28: checkcast java/lang/CharSequence
      //   31: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
      //   34: invokevirtual toString : ()Ljava/lang/String;
      //   37: iconst_1
      //   38: newarray char
      //   40: dup
      //   41: astore_1
      //   42: iconst_0
      //   43: bipush #46
      //   45: castore
      //   46: aload_1
      //   47: invokestatic trimEnd : (Ljava/lang/String;[C)Ljava/lang/String;
      //   50: dup
      //   51: astore_2
      //   52: checkcast java/lang/CharSequence
      //   55: invokeinterface length : ()I
      //   60: ifle -> 67
      //   63: iconst_1
      //   64: goto -> 68
      //   67: iconst_0
      //   68: ifeq -> 134
      //   71: aload_2
      //   72: checkcast java/lang/CharSequence
      //   75: astore_1
      //   76: iconst_0
      //   77: istore_3
      //   78: iload_3
      //   79: aload_1
      //   80: invokeinterface length : ()I
      //   85: if_icmpge -> 126
      //   88: aload_1
      //   89: iload_3
      //   90: invokeinterface charAt : (I)C
      //   95: dup
      //   96: istore #4
      //   98: istore #4
      //   100: ldc '*/:'
      //   102: checkcast java/lang/CharSequence
      //   105: iload #4
      //   107: iconst_0
      //   108: iconst_2
      //   109: aconst_null
      //   110: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
      //   113: ifeq -> 120
      //   116: iconst_0
      //   117: goto -> 127
      //   120: iinc #3, 1
      //   123: goto -> 78
      //   126: iconst_1
      //   127: ifeq -> 134
      //   130: iconst_1
      //   131: goto -> 135
      //   134: iconst_0
      //   135: ifne -> 153
      //   138: ldc 'Failed requirement.'
      //   140: astore_2
      //   141: new java/lang/IllegalArgumentException
      //   144: dup
      //   145: aload_2
      //   146: invokevirtual toString : ()Ljava/lang/String;
      //   149: invokespecial <init> : (Ljava/lang/String;)V
      //   152: athrow
      //   153: aload_2
      //   154: iconst_2
      //   155: invokestatic toASCII : (Ljava/lang/String;I)Ljava/lang/String;
      //   158: dup
      //   159: ldc 'toASCII(...)'
      //   161: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   164: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
      //   167: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
      //   170: dup
      //   171: ldc 'toLowerCase(...)'
      //   173: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
      //   176: dup
      //   177: astore_1
      //   178: dup
      //   179: astore_2
      //   180: invokevirtual length : ()I
      //   183: sipush #253
      //   186: if_icmpgt -> 208
      //   189: aload_2
      //   190: checkcast java/lang/CharSequence
      //   193: bipush #46
      //   195: iconst_0
      //   196: iconst_2
      //   197: aconst_null
      //   198: invokestatic contains$default : (Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
      //   201: ifeq -> 208
      //   204: iconst_1
      //   205: goto -> 209
      //   208: iconst_0
      //   209: ifeq -> 216
      //   212: aload_1
      //   213: goto -> 217
      //   216: aconst_null
      //   217: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   220: astore_1
      //   221: goto -> 237
      //   224: astore_1
      //   225: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
      //   228: pop
      //   229: aload_1
      //   230: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
      //   233: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
      //   236: astore_1
      //   237: aload_1
      //   238: dup
      //   239: astore_2
      //   240: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
      //   243: ifeq -> 250
      //   246: aconst_null
      //   247: goto -> 251
      //   250: aload_2
      //   251: checkcast java/lang/String
      //   254: areturn
      // Exception table:
      //   from	to	target	type
      //   2	221	224	java/lang/Throwable
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopTrackerBlocker.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */