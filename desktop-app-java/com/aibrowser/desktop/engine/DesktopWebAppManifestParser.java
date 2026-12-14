package com.aibrowser.desktop.engine;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000@\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\002\b\003\n\002\030\002\n\002\b\002\n\002\020\t\n\002\b\002\n\002\020\b\n\002\b\003\n\002\020\"\n\002\b\002\n\002\030\002\n\000\bÇ\002\030\0002\0020\001:\001\026B\t\b\002¢\006\004\b\002\020\003J \020\004\032\004\030\0010\0052\006\020\006\032\0020\0072\006\020\b\032\0020\0072\006\020\t\032\0020\007J\022\020\n\032\004\030\0010\0132\006\020\f\032\0020\007H\002J\027\020\r\032\004\030\0010\0162\006\020\f\032\0020\007H\002¢\006\002\020\017R\016\020\020\032\0020\021XT¢\006\002\n\000R\016\020\022\032\0020\021XT¢\006\002\n\000R\016\020\023\032\0020\021XT¢\006\002\n\000R\024\020\024\032\b\022\004\022\0020\0070\025X\004¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\002¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopWebAppManifestParser;", "", "<init>", "()V", "parse", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifest;", "pageUrl", "", "manifestUrl", "rawJson", "exactOrigin", "Lcom/aibrowser/desktop/engine/DesktopWebAppManifestParser$WebOrigin;", "value", "parseColor", "", "(Ljava/lang/String;)Ljava/lang/Long;", "MAX_MANIFEST_CHARACTERS", "", "MAX_NAME_CHARACTERS", "MAX_SHORT_NAME_CHARACTERS", "DISPLAY_MODES", "", "WebOrigin", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopWebAppManifestParser {
  public static final DesktopWebAppManifestParser INSTANCE = new DesktopWebAppManifestParser();
  
  private static final Set<String> DISPLAY_MODES;
  
  public final DesktopWebAppManifest parse(String paramString1, String paramString2, String paramString3) {
    Intrinsics.checkNotNullParameter(paramString1, "pageUrl");
    Intrinsics.checkNotNullParameter(paramString2, "manifestUrl");
    Intrinsics.checkNotNullParameter(paramString3, "rawJson");
    Object object = this;
    try {
      object = object;
      int i = paramString3.length();
      if (!((i > 0) ? ((i < 262145) ? 1 : 0) : 0)) {
        paramString3 = "Failed requirement.";
        throw new IllegalArgumentException(paramString3.toString());
      } 
      WebOrigin webOrigin;
      if (!(((webOrigin = object.exactOrigin(paramString1)) != null && Intrinsics.areEqual(webOrigin.getScheme(), "https") && Intrinsics.areEqual(object.exactOrigin(paramString2), webOrigin)) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      JsonObject jsonObject = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(paramString3));
      URI uRI1 = new URI(paramString2);
      URI uRI2 = uRI1;
      String str6;
      Intrinsics.checkNotNullExpressionValue(uRI2.resolve(StringsKt.isBlank(str6 = parse$lambda$0$string(jsonObject, "start_url")) ? paramString1 : (String)uRI2).normalize().toString(), "toString(...)");
      String str7 = uRI2.resolve(StringsKt.isBlank(str6 = parse$lambda$0$string(jsonObject, "start_url")) ? paramString1 : (String)uRI2).normalize().toString();
      Intrinsics.checkNotNullExpressionValue((new URI(str7)).resolve(".").toString(), "toString(...)");
      paramString1 = (new URI(str7)).resolve(".").toString();
      uRI2 = uRI1;
      String str4;
      Intrinsics.checkNotNullExpressionValue(uRI2.resolve(StringsKt.isBlank(str4 = parse$lambda$0$string(jsonObject, "scope")) ? paramString1 : str4).normalize().toString(), "toString(...)");
      String str5 = uRI2.resolve(StringsKt.isBlank(str4 = parse$lambda$0$string(jsonObject, "scope")) ? paramString1 : str4).normalize().toString();
      if (!((Intrinsics.areEqual(object.exactOrigin(str7), webOrigin) && Intrinsics.areEqual(object.exactOrigin(str5), webOrigin)) ? 1 : 0)) {
        str4 = "Failed requirement.";
        throw new IllegalArgumentException(str4.toString());
      } 
      if ((new URI(str7)).getPath() == null)
        (new URI(str7)).getPath(); 
      if ((new URI(str5)).getPath() == null)
        (new URI(str5)).getPath(); 
      if (!StringsKt.startsWith$default((new URI(str5)).getPath(), "", false, 2, null)) {
        str4 = "Failed requirement.";
        throw new IllegalArgumentException(str4.toString());
      } 
      paramString1 = StringsKt.take(StringsKt.trim(parse$lambda$0$string(jsonObject, "name")).toString(), 120);
      str4 = StringsKt.take(StringsKt.trim(parse$lambda$0$string(jsonObject, "short_name")).toString(), 48);
      Object object1;
      if (!(!StringsKt.isBlank(paramString1 = (String)(StringsKt.isBlank(object1 = paramString1) ? str4 : (CharSequence)object1)) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      String str3 = StringsKt.isBlank(str3 = parse$lambda$0$string(jsonObject, "display")) ? "standalone" : str3;
      Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
      Intrinsics.checkNotNullExpressionValue(str3.toLowerCase(Locale.ROOT), "toLowerCase(...)");
      object1 = str3.toLowerCase(Locale.ROOT);
      if (!DISPLAY_MODES.contains(object1)) {
        paramString1 = "Failed requirement.";
        throw new IllegalArgumentException(paramString1.toString());
      } 
      paramString2 = paramString1;
      str3 = str5;
      str4 = str7;
      str5 = paramString2;
      str7 = paramString1;
      String str2 = paramString1 = parse$lambda$0$string(jsonObject, "theme_color");
      object1 = object1;
      str7 = StringsKt.take(StringsKt.isBlank(str3 = str4) ? str7 : str3, 48);
      paramString2 = paramString2;
      str3 = str3;
      str4 = str4;
      str5 = str5;
      boolean bool = !StringsKt.isBlank(str2) ? true : false;
      if ((bool ? paramString1 : null) != null) {
        byte b;
        Object object3 = bool ? paramString1 : null;
        object1 = object1;
        str7 = str7;
        paramString2 = paramString2;
        str3 = str3;
        str4 = str4;
        str5 = str5;
        Object object2;
        switch ((object2 = StringsKt.removePrefix(StringsKt.trim((CharSequence)(object2 = object3)).toString(), "#")).length()) {
          case 3:
            object2 = object2 = object2;
            object3 = new ArrayList();
            for (b = 0; b < object2.length(); b++) {
              char c = object2.charAt(b);
              Character[] arrayOfCharacter;
              (arrayOfCharacter = new Character[2])[0] = Character.valueOf(c);
              arrayOfCharacter[1] = Character.valueOf(c);
              List list = CollectionsKt.listOf((Object[])arrayOfCharacter);
              CollectionsKt.addAll((Collection)object3, list);
            } 
          case 4:
            object2 = object2 = object2;
            object3 = new ArrayList();
            for (b = 0; b < object2.length(); b++) {
              char c = object2.charAt(b);
              Character[] arrayOfCharacter;
              (arrayOfCharacter = new Character[2])[0] = Character.valueOf(c);
              arrayOfCharacter[1] = Character.valueOf(c);
              List list = CollectionsKt.listOf((Object[])arrayOfCharacter);
              CollectionsKt.addAll((Collection)object3, list);
            } 
          case 6:
          
          case 8:
          
          default:
          
        } 
        StringsKt.toLongOrNull((String)(object2 = null), 16);
      } else {
        bool ? paramString1 : null;
        paramString1 = null;
        paramString2 = (String)object1;
        String str = str7;
        object1 = paramString2;
        str3 = str3;
        str4 = str4;
        str5 = str5;
        object1 = Result.constructor-impl(new DesktopWebAppManifest(str5, str4, str3, (String)object1, str, paramString2, (Long)paramString1));
      } 
      String str1 = "";
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    return Result.isFailure-impl(object = object) ? null : (DesktopWebAppManifest)object;
  }
  
  private final WebOrigin exactOrigin(String paramString) {
    // Byte code:
    //   0: aload_0
    //   1: astore_2
    //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   5: pop
    //   6: aload_2
    //   7: checkcast com/aibrowser/desktop/engine/DesktopWebAppManifestParser
    //   10: pop
    //   11: new java/net/URI
    //   14: dup
    //   15: aload_1
    //   16: invokespecial <init> : (Ljava/lang/String;)V
    //   19: dup
    //   20: astore_1
    //   21: invokevirtual getScheme : ()Ljava/lang/String;
    //   24: dup
    //   25: ifnull -> 44
    //   28: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   31: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   34: dup
    //   35: ldc 'toLowerCase(...)'
    //   37: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   40: dup
    //   41: ifnonnull -> 47
    //   44: pop
    //   45: aconst_null
    //   46: areturn
    //   47: astore_2
    //   48: aload_1
    //   49: invokevirtual getHost : ()Ljava/lang/String;
    //   52: dup
    //   53: ifnull -> 72
    //   56: getstatic java/util/Locale.ROOT : Ljava/util/Locale;
    //   59: invokevirtual toLowerCase : (Ljava/util/Locale;)Ljava/lang/String;
    //   62: dup
    //   63: ldc 'toLowerCase(...)'
    //   65: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   68: dup
    //   69: ifnonnull -> 75
    //   72: pop
    //   73: aconst_null
    //   74: areturn
    //   75: astore_3
    //   76: iconst_2
    //   77: anewarray java/lang/String
    //   80: dup
    //   81: astore #4
    //   83: iconst_0
    //   84: ldc 'http'
    //   86: aastore
    //   87: aload #4
    //   89: iconst_1
    //   90: ldc 'https'
    //   92: aastore
    //   93: aload #4
    //   95: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   98: aload_2
    //   99: invokeinterface contains : (Ljava/lang/Object;)Z
    //   104: ifeq -> 118
    //   107: aload_1
    //   108: invokevirtual getUserInfo : ()Ljava/lang/String;
    //   111: ifnonnull -> 118
    //   114: iconst_1
    //   115: goto -> 119
    //   118: iconst_0
    //   119: ifne -> 137
    //   122: ldc 'Failed requirement.'
    //   124: astore_1
    //   125: new java/lang/IllegalArgumentException
    //   128: dup
    //   129: aload_1
    //   130: invokevirtual toString : ()Ljava/lang/String;
    //   133: invokespecial <init> : (Ljava/lang/String;)V
    //   136: athrow
    //   137: aload_2
    //   138: aload_3
    //   139: aload_1
    //   140: invokevirtual getPort : ()I
    //   143: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   146: dup
    //   147: astore_1
    //   148: checkcast java/lang/Number
    //   151: invokevirtual intValue : ()I
    //   154: istore_3
    //   155: astore #4
    //   157: astore #5
    //   159: iload_3
    //   160: iflt -> 167
    //   163: iconst_1
    //   164: goto -> 168
    //   167: iconst_0
    //   168: istore_3
    //   169: aload #5
    //   171: aload #4
    //   173: iload_3
    //   174: ifeq -> 181
    //   177: aload_1
    //   178: goto -> 182
    //   181: aconst_null
    //   182: dup
    //   183: ifnull -> 192
    //   186: invokevirtual intValue : ()I
    //   189: goto -> 210
    //   192: pop
    //   193: aload_2
    //   194: ldc 'https'
    //   196: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   199: ifeq -> 208
    //   202: sipush #443
    //   205: goto -> 210
    //   208: bipush #80
    //   210: istore_1
    //   211: astore_2
    //   212: astore_3
    //   213: new com/aibrowser/desktop/engine/DesktopWebAppManifestParser$WebOrigin
    //   216: dup
    //   217: aload_3
    //   218: aload_2
    //   219: iload_1
    //   220: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;I)V
    //   223: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   226: astore_1
    //   227: goto -> 243
    //   230: astore_1
    //   231: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   234: pop
    //   235: aload_1
    //   236: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   239: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   242: astore_1
    //   243: aload_1
    //   244: dup
    //   245: astore_2
    //   246: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   249: ifeq -> 256
    //   252: aconst_null
    //   253: goto -> 257
    //   256: aload_2
    //   257: checkcast com/aibrowser/desktop/engine/DesktopWebAppManifestParser$WebOrigin
    //   260: areturn
    // Exception table:
    //   from	to	target	type
    //   2	227	230	java/lang/Throwable
  }
  
  private static final String parse$lambda$0$string(JsonObject paramJsonObject, String paramString) {
    JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString));
    if ((((JsonElement)paramJsonObject.get(paramString) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString))) : null) == null)
      ((JsonElement)paramJsonObject.get(paramString) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString))) : null; 
    return "";
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[4])[0] = "standalone";
    arrayOfString[1] = "fullscreen";
    arrayOfString[2] = "minimal-ui";
    arrayOfString[3] = "browser";
    DISPLAY_MODES = SetsKt.setOf((Object[])arrayOfString);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\000\n\002\020\016\n\002\b\002\n\002\020\b\n\002\b\f\n\002\020\013\n\002\b\004\b\b\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\006\020\005\032\0020\006¢\006\004\b\007\020\bJ\t\020\016\032\0020\003HÆ\003J\t\020\017\032\0020\003HÆ\003J\t\020\020\032\0020\006HÆ\003J'\020\021\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\0032\b\b\002\020\005\032\0020\006HÆ\001J\024\020\022\032\0020\0232\b\020\024\032\004\030\0010\001HÖ\004J\n\020\025\032\0020\006HÖ\004J\n\020\026\032\0020\003HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\t\020\nR\021\020\004\032\0020\003¢\006\b\n\000\032\004\b\013\020\nR\021\020\005\032\0020\006¢\006\b\n\000\032\004\b\f\020\r¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopWebAppManifestParser$WebOrigin;", "", "scheme", "", "host", "port", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getScheme", "()Ljava/lang/String;", "getHost", "getPort", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "AI Browser:desktop-app"})
  private static final class WebOrigin {
    private final String scheme;
    
    private final String host;
    
    private final int port;
    
    public WebOrigin(String param1String1, String param1String2, int param1Int) {
      this.scheme = param1String1;
      this.host = param1String2;
      this.port = param1Int;
    }
    
    public final String getScheme() {
      return this.scheme;
    }
    
    public final String toString() {
      return "WebOrigin(scheme=" + this.scheme + ", host=" + this.host + ", port=" + this.port + ")";
    }
    
    public final int hashCode() {
      int i;
      return i = (i = (i = this.scheme.hashCode()) * 31 + this.host.hashCode()) * 31 + Integer.hashCode(this.port);
    }
    
    public final boolean equals(Object param1Object) {
      if (this == param1Object)
        return true; 
      if (!(param1Object instanceof WebOrigin))
        return false; 
      param1Object = param1Object;
      return !Intrinsics.areEqual(this.scheme, ((WebOrigin)param1Object).scheme) ? false : (!Intrinsics.areEqual(this.host, ((WebOrigin)param1Object).host) ? false : (!(this.port != ((WebOrigin)param1Object).port)));
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopWebAppManifestParser.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */