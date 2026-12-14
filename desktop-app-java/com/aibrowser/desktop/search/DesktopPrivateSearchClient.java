package com.aibrowser.desktop.search;

import com.sun.jna.platform.win32.Crypt32Util;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.cert.X509Certificate;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.tls.HandshakeCertificates;
import okio.BufferedSource;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\001\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\b\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020 \n\000\n\002\020\022\n\002\b\003\n\002\020\002\n\002\b\n\n\002\030\002\n\002\b\006\n\002\030\002\n\000\n\002\020\t\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\013\n\002\030\002\n\002\b\003\n\002\030\002\n\000\b\007\030\000 B2\0020\001:\001BB%\022\b\b\002\020\002\032\0020\003\022\b\b\002\020\004\032\0020\005\022\b\b\002\020\006\032\0020\007¢\006\004\b\b\020\tJ\025\020\n\032\0020\0132\006\020\f\032\0020\rH\000¢\006\002\b\016JH\020\017\032\0020\0202\006\020\021\032\0020\0222\006\020\023\032\0020\0222\b\b\002\020\024\032\0020\0252\b\b\002\020\026\032\0020\0272\b\b\002\020\030\032\0020\0312\b\b\002\020\032\032\0020\0332\b\b\002\020\034\032\0020\035J\034\020\036\032\b\022\004\022\0020\0220\0372\006\020\021\032\0020\0222\006\020\023\032\0020\022J\030\020 \032\004\030\0010!2\006\020\021\032\0020\0222\006\020\"\032\0020\022J\b\020#\032\004\030\0010\022J\006\020$\032\0020%J\035\020&\032\0020\0202\006\020'\032\0020\0222\006\020(\032\0020\022H\000¢\006\002\b)J\026\020*\032\b\022\004\022\0020\0220\0372\006\020'\032\0020\022H\002J\032\020+\032\004\030\0010\0222\006\020(\032\0020\0222\006\020'\032\0020\022H\002J\020\020,\032\0020\0072\006\020-\032\0020\013H\002J \020.\032\0020\0072\006\020\021\032\0020\0222\006\020/\032\002002\006\0201\032\0020\022H\002J\b\0202\032\0020\007H\002J\020\0203\032\0020\0222\006\020'\032\0020\022H\002J\n\0204\032\004\030\0010\013H\002J\020\0205\032\0020%2\006\020-\032\0020\013H\002J\024\0206\032\0020\022*\002072\006\0208\032\00209H\002J\024\020:\032\0020!*\002072\006\0208\032\00209H\002J\024\020;\032\0020\022*\0020<2\006\020=\032\0020\022H\002J\024\020>\032\0020?*\0020@2\006\020A\032\0020@H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\005X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000Ê\001\f\bD\022\b\bE\022\004\b\003\020\000¨\006C"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient;", "", "profileFile", "Ljava/nio/file/Path;", "json", "Lkotlinx/serialization/json/Json;", "baseClient", "Lokhttp3/OkHttpClient;", "<init>", "(Ljava/nio/file/Path;Lkotlinx/serialization/json/Json;Lokhttp3/OkHttpClient;)V", "pair", "Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;", "pairing", "Lcom/aibrowser/desktop/search/DesktopSearchPairing;", "pair$AI_Browser_desktop_app", "search", "Lcom/aibrowser/desktop/search/DesktopSearchPage;", "endpoint", "", "query", "page", "", "category", "Lcom/aibrowser/desktop/search/DesktopSearchCategory;", "timeRange", "Lcom/aibrowser/desktop/search/DesktopSearchTimeRange;", "language", "Lcom/aibrowser/desktop/search/DesktopSearchLanguage;", "safeSearch", "Lcom/aibrowser/desktop/search/DesktopSafeSearchLevel;", "suggestions", "", "thumbnail", "", "thumbnailUrl", "pairedEndpoint", "forgetLocalProfile", "", "parsePage", "value", "origin", "parsePage$AI_Browser_desktop_app", "parseSuggestions", "resolveThumbnail", "authenticatedClient", "profile", "pinnedClient", "certificate", "Ljava/security/cert/X509Certificate;", "pin", "defaultClient", "normalizeManualEndpoint", "load", "save", "readBounded", "Lokhttp3/ResponseBody;", "limit", "", "readBoundedBytes", "string", "Lkotlinx/serialization/json/JsonObject;", "key", "hasSameOrigin", "", "Lokhttp3/HttpUrl;", "expected", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPrivateSearchClient {
  private final Path profileFile;
  
  private final Json json;
  
  private final OkHttpClient baseClient;
  
  @JvmField
  public static final int $stable = 8;
  
  private static final MediaType JSON_MEDIA_TYPE = MediaType.Companion.get("application/json; charset=utf-8");
  
  private static final Regex HTML_TAGS = new Regex("<[^>]+>");
  
  private static final Regex WHITESPACE = new Regex("\\s+");
  
  private DesktopPrivateSearchClient(Path paramPath, Json paramJson, OkHttpClient paramOkHttpClient) {
    this.profileFile = paramPath;
    this.json = paramJson;
    this.baseClient = paramOkHttpClient;
  }
  
  public final DesktopPrivateSearchProfile pair$AI_Browser_desktop_app(DesktopSearchPairing paramDesktopSearchPairing) {
    DesktopSearchPairing desktopSearchPairing;
    Intrinsics.checkNotNullParameter(paramDesktopSearchPairing, "pairing");
    byte[] arrayOfByte1 = Base64.getUrlDecoder().decode(paramDesktopSearchPairing.getCertificateDer());
    Intrinsics.checkNotNull(arrayOfByte1);
    X509Certificate x509Certificate = DesktopSearchPairing.Companion.parseCertificate$AI_Browser_desktop_app(arrayOfByte1);
    if (!Intrinsics.areEqual(CertificatePinner.Companion.pin(x509Certificate), paramDesktopSearchPairing.getCertificatePin())) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    OkHttpClient okHttpClient = pinnedClient(paramDesktopSearchPairing.getEndpoint(), x509Certificate, paramDesktopSearchPairing.getCertificatePin());
    JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
    JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
    RequestBody.Companion companion2 = RequestBody.Companion;
    JsonElementBuildersKt.put(jsonObjectBuilder2, "code", paramDesktopSearchPairing.getOneTimeCode());
    if (System.getenv("COMPUTERNAME") == null || StringsKt.take(System.getenv("COMPUTERNAME"), 80) == null)
      StringsKt.take(System.getenv("COMPUTERNAME"), 80); 
    JsonElementBuildersKt.put((JsonObjectBuilder)"device_name", StringsKt.take(System.getenv("COMPUTERNAME"), 80), "Windows AI Browser");
    MediaType mediaType2 = JSON_MEDIA_TYPE;
    String str1 = jsonObjectBuilder1.build().toString();
    RequestBody.Companion companion1 = companion2;
    Intrinsics.checkNotNullParameter(str1, "<this>");
    MediaType mediaType1 = mediaType2;
    Charset charset1 = Charsets.UTF_8;
    mediaType2 = mediaType1;
    if (mediaType1 != null)
      if ((charset1 = MediaType.charset$default$7ca0bb7f(mediaType1, null, 1)) == null) {
        charset1 = Charsets.UTF_8;
        mediaType2 = MediaType.Companion.parse(mediaType1 + "; charset=utf-8");
      } else {
        charset1 = charset1;
      }  
    Pair pair;
    Charset charset2 = (Charset)(pair = TuplesKt.to(charset1, mediaType2)).component1();
    null = (MediaType)pair.component2();
    Intrinsics.checkNotNullExpressionValue(str1.getBytes(charset2), "getBytes(...)");
    byte[] arrayOfByte2;
    RequestBody requestBody1 = RequestBody.Companion.create(arrayOfByte2 = str1.getBytes(charset2), null, 0, arrayOfByte2.length);
    RequestBody requestBody2 = requestBody1;
    Request.Builder builder = (new Request.Builder()).url(paramDesktopSearchPairing.getEndpoint() + "/v1/pair");
    Intrinsics.checkNotNullParameter(requestBody2, "body");
    Request request = builder.method("POST", requestBody2).build();
    Closeable closeable = (Closeable)okHttpClient.newCall(request).execute();
    okHttpClient = null;
    try {
      DesktopPrivateSearchProfile desktopPrivateSearchProfile1;
      Response response;
      if ((response = (Response)closeable).code() != 201)
        throw new IOException("Private-search pairing was rejected (HTTP " + response.code() + ")."); 
      String str3 = readBounded(response.body(), 16384L);
      JsonObject jsonObject;
      JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(str3))).get("protocol_version"));
      if (!Intrinsics.areEqual(((JsonElement)(jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(str3))).get("protocol_version") != null && JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(str3))).get("protocol_version")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)(jsonObject = JsonElementKt.getJsonObject(this.json.parseToJsonElement(str3))).get("protocol_version")).getContent() : null, "1")) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("access_token"));
      if ((((JsonElement)jsonObject.get("access_token") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("access_token")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("access_token")).getContent() : null) == null)
        ((JsonElement)jsonObject.get("access_token") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("access_token")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("access_token")).getContent() : null; 
      String str4 = "";
      DesktopPrivateSearchClient desktopPrivateSearchClient1 = this;
      try {
        object2 = Result.constructor-impl(Boolean.valueOf(((Base64.getUrlDecoder().decode(str4)).length == 32)));
      } catch (Throwable throwable) {
        object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      Object object = object2;
      object2 = Boolean.FALSE;
      if (!((Boolean)(Result.isFailure-impl(object) ? (Boolean)object2 : (Boolean)object)).booleanValue()) {
        object2 = "Failed requirement.";
        throw new IllegalArgumentException(object2.toString());
      } 
      JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name"));
      if ((((JsonElement)jsonObject.get("server_name") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")).getContent() : null) == null)
        ((JsonElement)jsonObject.get("server_name") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")).getContent() : null; 
      super(paramDesktopSearchPairing.getCertificatePin(), paramDesktopSearchPairing.getCertificateDer(), str4, ((JsonElement)jsonObject.get("server_name") != null && JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")) != null) ? JsonElementKt.getJsonPrimitive((JsonElement)jsonObject.get("server_name")).getContent() : null, StringsKt.take("", 100), System.currentTimeMillis());
    } catch (Throwable throwable) {
      desktopSearchPairing = paramDesktopSearchPairing = null;
      throw paramDesktopSearchPairing;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)desktopSearchPairing);
    } 
    null = desktopPrivateSearchProfile1;
    DesktopPrivateSearchProfile desktopPrivateSearchProfile = null;
    DesktopPrivateSearchClient desktopPrivateSearchClient;
    Files.createDirectories((desktopPrivateSearchClient = this).profileFile.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    String str2 = desktopPrivateSearchClient.json.encodeToString((SerializationStrategy)DesktopPrivateSearchProfile.Companion.serializer(), desktopPrivateSearchProfile);
    Intrinsics.checkNotNullExpressionValue(str2.getBytes(Charsets.UTF_8), "getBytes(...)");
    byte[] arrayOfByte3 = str2.getBytes(Charsets.UTF_8);
    try {
      object2 = Crypt32Util.cryptProtectData(arrayOfByte3);
    } finally {
      ArraysKt.fill$default(arrayOfByte3, (byte)0, 0, 0, 6, null);
    } 
    Object object1 = object2;
    Object object2 = Files.createTempFile(desktopPrivateSearchClient.profileFile.getParent(), "private-search-", ".tmp", (FileAttribute<?>[])new FileAttribute[0]);
    try {
      Files.write((Path)object2, (byte[])object1, new java.nio.file.OpenOption[0]);
      try {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.ATOMIC_MOVE;
        arrayOfCopyOption[1] = StandardCopyOption.REPLACE_EXISTING;
        Files.move((Path)object2, desktopPrivateSearchClient.profileFile, arrayOfCopyOption);
      } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING;
        Files.move((Path)object2, desktopPrivateSearchClient.profileFile, arrayOfCopyOption);
      } 
    } finally {
      Intrinsics.checkNotNull(object1);
      ArraysKt.fill$default((byte[])object1, (byte)0, 0, 0, 6, null);
      Files.deleteIfExists((Path)object2);
    } 
    return (DesktopPrivateSearchProfile)request;
  }
  
  public final DesktopSearchPage search(String paramString1, String paramString2, int paramInt, DesktopSearchCategory paramDesktopSearchCategory, DesktopSearchTimeRange paramDesktopSearchTimeRange, DesktopSearchLanguage paramDesktopSearchLanguage, DesktopSafeSearchLevel paramDesktopSafeSearchLevel) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'endpoint'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'query'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload #4
    //   14: ldc 'category'
    //   16: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   19: aload #5
    //   21: ldc 'timeRange'
    //   23: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   26: aload #6
    //   28: ldc 'language'
    //   30: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   33: aload #7
    //   35: ldc 'safeSearch'
    //   37: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   40: aload_2
    //   41: checkcast java/lang/CharSequence
    //   44: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   47: ifne -> 54
    //   50: iconst_1
    //   51: goto -> 55
    //   54: iconst_0
    //   55: ifeq -> 84
    //   58: iload_3
    //   59: ifle -> 76
    //   62: iload_3
    //   63: bipush #101
    //   65: if_icmpge -> 72
    //   68: iconst_1
    //   69: goto -> 77
    //   72: iconst_0
    //   73: goto -> 77
    //   76: iconst_0
    //   77: ifeq -> 84
    //   80: iconst_1
    //   81: goto -> 85
    //   84: iconst_0
    //   85: ifne -> 105
    //   88: ldc 'Failed requirement.'
    //   90: astore #8
    //   92: new java/lang/IllegalArgumentException
    //   95: dup
    //   96: aload #8
    //   98: invokevirtual toString : ()Ljava/lang/String;
    //   101: invokespecial <init> : (Ljava/lang/String;)V
    //   104: athrow
    //   105: aload_1
    //   106: invokestatic normalizeManualEndpoint : (Ljava/lang/String;)Ljava/lang/String;
    //   109: astore_1
    //   110: aload_0
    //   111: invokespecial load : ()Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;
    //   114: dup
    //   115: ifnull -> 143
    //   118: dup
    //   119: astore #10
    //   121: dup
    //   122: astore #11
    //   124: invokevirtual getEndpoint : ()Ljava/lang/String;
    //   127: aload_1
    //   128: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   131: ifeq -> 139
    //   134: aload #10
    //   136: goto -> 145
    //   139: aconst_null
    //   140: goto -> 145
    //   143: pop
    //   144: aconst_null
    //   145: dup
    //   146: astore #8
    //   148: dup
    //   149: ifnull -> 164
    //   152: astore #12
    //   154: aload_0
    //   155: aload #12
    //   157: invokespecial authenticatedClient : (Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;)Lokhttp3/OkHttpClient;
    //   160: dup
    //   161: ifnonnull -> 169
    //   164: pop
    //   165: aload_0
    //   166: invokespecial defaultClient : ()Lokhttp3/OkHttpClient;
    //   169: astore #9
    //   171: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   174: pop
    //   175: aload_1
    //   176: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   181: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   184: invokevirtual newBuilder : ()Lokhttp3/HttpUrl$Builder;
    //   187: ldc 'q'
    //   189: aload_2
    //   190: sipush #500
    //   193: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   196: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   199: ldc 'format'
    //   201: ldc 'json'
    //   203: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   206: ldc 'pageno'
    //   208: iload_3
    //   209: invokestatic valueOf : (I)Ljava/lang/String;
    //   212: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   215: ldc 'categories'
    //   217: aload #4
    //   219: invokevirtual getApiValue : ()Ljava/lang/String;
    //   222: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   225: ldc 'language'
    //   227: aload #6
    //   229: invokevirtual getApiValue : ()Ljava/lang/String;
    //   232: bipush #32
    //   234: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   237: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   240: ldc 'safesearch'
    //   242: aload #7
    //   244: invokevirtual getApiValue : ()Ljava/lang/String;
    //   247: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   250: dup
    //   251: astore #11
    //   253: astore #12
    //   255: aload #5
    //   257: invokevirtual getApiValue : ()Ljava/lang/String;
    //   260: dup
    //   261: ifnull -> 277
    //   264: astore_3
    //   265: aload #12
    //   267: ldc 'time_range'
    //   269: aload_3
    //   270: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   273: pop
    //   274: goto -> 278
    //   277: pop
    //   278: aload #11
    //   280: invokevirtual build : ()Lokhttp3/HttpUrl;
    //   283: astore #10
    //   285: new okhttp3/Request$Builder
    //   288: dup
    //   289: invokespecial <init> : ()V
    //   292: aload #10
    //   294: invokevirtual url : (Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;
    //   297: ldc 'Accept'
    //   299: ldc 'application/json'
    //   301: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   304: dup
    //   305: astore #12
    //   307: astore_2
    //   308: aload #8
    //   310: dup
    //   311: ifnull -> 338
    //   314: invokevirtual getAccessToken : ()Ljava/lang/String;
    //   317: dup
    //   318: ifnull -> 338
    //   321: astore_3
    //   322: aload_2
    //   323: ldc 'Authorization'
    //   325: aload_3
    //   326: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   331: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   334: pop
    //   335: goto -> 339
    //   338: pop
    //   339: aload #12
    //   341: invokevirtual get : ()Lokhttp3/Request$Builder;
    //   344: invokevirtual build : ()Lokhttp3/Request;
    //   347: astore #11
    //   349: aload #9
    //   351: aload #11
    //   353: invokevirtual newCall : (Lokhttp3/Request;)Lokhttp3/Call;
    //   356: invokeinterface execute : ()Lokhttp3/Response;
    //   361: checkcast java/io/Closeable
    //   364: astore #12
    //   366: aconst_null
    //   367: astore_2
    //   368: aload #12
    //   370: checkcast okhttp3/Response
    //   373: dup
    //   374: astore_3
    //   375: invokevirtual request : ()Lokhttp3/Request;
    //   378: invokevirtual url : ()Lokhttp3/HttpUrl;
    //   381: aload #10
    //   383: invokestatic hasSameOrigin : (Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z
    //   386: ifne -> 404
    //   389: ldc 'Failed requirement.'
    //   391: astore_1
    //   392: new java/lang/IllegalArgumentException
    //   395: dup
    //   396: aload_1
    //   397: invokevirtual toString : ()Ljava/lang/String;
    //   400: invokespecial <init> : (Ljava/lang/String;)V
    //   403: athrow
    //   404: aload_3
    //   405: invokevirtual isSuccessful : ()Z
    //   408: ifne -> 428
    //   411: new java/io/IOException
    //   414: dup
    //   415: aload_3
    //   416: invokevirtual code : ()I
    //   419: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   424: invokespecial <init> : (Ljava/lang/String;)V
    //   427: athrow
    //   428: aload_0
    //   429: aload_3
    //   430: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   433: ldc2_w 2097152
    //   436: invokestatic readBounded : (Lokhttp3/ResponseBody;J)Ljava/lang/String;
    //   439: aload_1
    //   440: invokevirtual parsePage$AI_Browser_desktop_app : (Ljava/lang/String;Ljava/lang/String;)Lcom/aibrowser/desktop/search/DesktopSearchPage;
    //   443: astore_3
    //   444: aload #12
    //   446: aconst_null
    //   447: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   450: aload_3
    //   451: areturn
    //   452: dup
    //   453: astore_3
    //   454: astore_2
    //   455: aload_3
    //   456: athrow
    //   457: astore_3
    //   458: aload #12
    //   460: aload_2
    //   461: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   464: aload_3
    //   465: athrow
    // Exception table:
    //   from	to	target	type
    //   368	444	452	java/lang/Throwable
    //   368	444	457	finally
    //   452	457	457	finally
  }
  
  public final List<String> suggestions(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'endpoint'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'query'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_2
    //   13: checkcast java/lang/CharSequence
    //   16: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   19: invokevirtual toString : ()Ljava/lang/String;
    //   22: invokevirtual length : ()I
    //   25: iconst_2
    //   26: if_icmpge -> 33
    //   29: invokestatic emptyList : ()Ljava/util/List;
    //   32: areturn
    //   33: aload_1
    //   34: invokestatic normalizeManualEndpoint : (Ljava/lang/String;)Ljava/lang/String;
    //   37: astore_1
    //   38: aload_0
    //   39: invokespecial load : ()Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;
    //   42: dup
    //   43: ifnull -> 70
    //   46: dup
    //   47: astore #5
    //   49: dup
    //   50: astore_3
    //   51: invokevirtual getEndpoint : ()Ljava/lang/String;
    //   54: aload_1
    //   55: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   58: ifeq -> 66
    //   61: aload #5
    //   63: goto -> 72
    //   66: aconst_null
    //   67: goto -> 72
    //   70: pop
    //   71: aconst_null
    //   72: dup
    //   73: astore_3
    //   74: dup
    //   75: ifnull -> 90
    //   78: astore #6
    //   80: aload_0
    //   81: aload #6
    //   83: invokespecial authenticatedClient : (Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;)Lokhttp3/OkHttpClient;
    //   86: dup
    //   87: ifnonnull -> 95
    //   90: pop
    //   91: aload_0
    //   92: invokespecial defaultClient : ()Lokhttp3/OkHttpClient;
    //   95: astore #4
    //   97: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   100: pop
    //   101: aload_1
    //   102: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   107: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   110: invokevirtual newBuilder : ()Lokhttp3/HttpUrl$Builder;
    //   113: ldc 'q'
    //   115: aload_2
    //   116: checkcast java/lang/CharSequence
    //   119: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   122: invokevirtual toString : ()Ljava/lang/String;
    //   125: sipush #200
    //   128: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   131: invokevirtual addQueryParameter : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;
    //   134: invokevirtual build : ()Lokhttp3/HttpUrl;
    //   137: astore #5
    //   139: new okhttp3/Request$Builder
    //   142: dup
    //   143: invokespecial <init> : ()V
    //   146: aload #5
    //   148: invokevirtual url : (Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;
    //   151: ldc 'Accept'
    //   153: ldc 'application/json'
    //   155: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   158: dup
    //   159: astore #6
    //   161: astore_1
    //   162: aload_3
    //   163: dup
    //   164: ifnull -> 191
    //   167: invokevirtual getAccessToken : ()Ljava/lang/String;
    //   170: dup
    //   171: ifnull -> 191
    //   174: astore_2
    //   175: aload_1
    //   176: ldc 'Authorization'
    //   178: aload_2
    //   179: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   184: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   187: pop
    //   188: goto -> 192
    //   191: pop
    //   192: aload #6
    //   194: invokevirtual get : ()Lokhttp3/Request$Builder;
    //   197: invokevirtual build : ()Lokhttp3/Request;
    //   200: astore_3
    //   201: aload #4
    //   203: aload_3
    //   204: invokevirtual newCall : (Lokhttp3/Request;)Lokhttp3/Call;
    //   207: invokeinterface execute : ()Lokhttp3/Response;
    //   212: checkcast java/io/Closeable
    //   215: astore #6
    //   217: aconst_null
    //   218: astore_1
    //   219: aload #6
    //   221: checkcast okhttp3/Response
    //   224: dup
    //   225: astore_2
    //   226: invokevirtual request : ()Lokhttp3/Request;
    //   229: invokevirtual url : ()Lokhttp3/HttpUrl;
    //   232: aload #5
    //   234: invokestatic hasSameOrigin : (Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z
    //   237: ifeq -> 247
    //   240: aload_2
    //   241: invokevirtual isSuccessful : ()Z
    //   244: ifne -> 259
    //   247: invokestatic emptyList : ()Ljava/util/List;
    //   250: astore_2
    //   251: aload #6
    //   253: aconst_null
    //   254: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   257: aload_2
    //   258: areturn
    //   259: aload_0
    //   260: aload_2
    //   261: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   264: ldc2_w 131072
    //   267: invokestatic readBounded : (Lokhttp3/ResponseBody;J)Ljava/lang/String;
    //   270: invokespecial parseSuggestions : (Ljava/lang/String;)Ljava/util/List;
    //   273: astore_2
    //   274: aload #6
    //   276: aconst_null
    //   277: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   280: aload_2
    //   281: areturn
    //   282: dup
    //   283: astore_2
    //   284: astore_1
    //   285: aload_2
    //   286: athrow
    //   287: astore_2
    //   288: aload #6
    //   290: aload_1
    //   291: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   294: aload_2
    //   295: athrow
    // Exception table:
    //   from	to	target	type
    //   219	251	282	java/lang/Throwable
    //   219	251	287	finally
    //   259	274	282	java/lang/Throwable
    //   259	274	287	finally
    //   282	287	287	finally
  }
  
  public final byte[] thumbnail(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'endpoint'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'thumbnailUrl'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_1
    //   13: invokestatic normalizeManualEndpoint : (Ljava/lang/String;)Ljava/lang/String;
    //   16: astore_1
    //   17: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   20: pop
    //   21: aload_1
    //   22: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   25: astore_3
    //   26: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   29: pop
    //   30: aload_2
    //   31: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   34: dup
    //   35: astore #4
    //   37: dup
    //   38: astore #5
    //   40: aload_3
    //   41: invokestatic hasSameOrigin : (Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z
    //   44: ifeq -> 52
    //   47: aload #4
    //   49: goto -> 53
    //   52: aconst_null
    //   53: dup
    //   54: ifnonnull -> 60
    //   57: pop
    //   58: aconst_null
    //   59: areturn
    //   60: astore_2
    //   61: aload_0
    //   62: invokespecial load : ()Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;
    //   65: dup
    //   66: ifnull -> 93
    //   69: dup
    //   70: astore #5
    //   72: dup
    //   73: astore_3
    //   74: invokevirtual getEndpoint : ()Ljava/lang/String;
    //   77: aload_1
    //   78: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   81: ifeq -> 89
    //   84: aload #5
    //   86: goto -> 95
    //   89: aconst_null
    //   90: goto -> 95
    //   93: pop
    //   94: aconst_null
    //   95: dup
    //   96: astore_1
    //   97: dup
    //   98: ifnull -> 113
    //   101: astore #5
    //   103: aload_0
    //   104: aload #5
    //   106: invokespecial authenticatedClient : (Lcom/aibrowser/desktop/search/DesktopPrivateSearchProfile;)Lokhttp3/OkHttpClient;
    //   109: dup
    //   110: ifnonnull -> 118
    //   113: pop
    //   114: aload_0
    //   115: invokespecial defaultClient : ()Lokhttp3/OkHttpClient;
    //   118: astore #4
    //   120: new okhttp3/Request$Builder
    //   123: dup
    //   124: invokespecial <init> : ()V
    //   127: aload_2
    //   128: invokevirtual url : (Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;
    //   131: ldc 'Accept'
    //   133: ldc 'image/*'
    //   135: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   138: ldc 'Cache-Control'
    //   140: ldc 'no-store'
    //   142: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   145: dup
    //   146: astore_3
    //   147: astore #5
    //   149: aload_1
    //   150: dup
    //   151: ifnull -> 179
    //   154: invokevirtual getAccessToken : ()Ljava/lang/String;
    //   157: dup
    //   158: ifnull -> 179
    //   161: astore_1
    //   162: aload #5
    //   164: ldc 'Authorization'
    //   166: aload_1
    //   167: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   172: invokevirtual header : (Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;
    //   175: pop
    //   176: goto -> 180
    //   179: pop
    //   180: aload_3
    //   181: invokevirtual get : ()Lokhttp3/Request$Builder;
    //   184: invokevirtual build : ()Lokhttp3/Request;
    //   187: astore #5
    //   189: aload #4
    //   191: aload #5
    //   193: invokevirtual newCall : (Lokhttp3/Request;)Lokhttp3/Call;
    //   196: invokeinterface execute : ()Lokhttp3/Response;
    //   201: checkcast java/io/Closeable
    //   204: astore_3
    //   205: aconst_null
    //   206: astore #5
    //   208: aload_3
    //   209: checkcast okhttp3/Response
    //   212: dup
    //   213: astore_1
    //   214: invokevirtual isSuccessful : ()Z
    //   217: ifeq -> 234
    //   220: aload_1
    //   221: invokevirtual request : ()Lokhttp3/Request;
    //   224: invokevirtual url : ()Lokhttp3/HttpUrl;
    //   227: aload_2
    //   228: invokestatic hasSameOrigin : (Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z
    //   231: ifne -> 241
    //   234: aload_3
    //   235: aconst_null
    //   236: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   239: aconst_null
    //   240: areturn
    //   241: aload_1
    //   242: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   245: invokevirtual contentType : ()Lokhttp3/MediaType;
    //   248: dup
    //   249: ifnull -> 258
    //   252: invokevirtual type : ()Ljava/lang/String;
    //   255: goto -> 260
    //   258: pop
    //   259: aconst_null
    //   260: ldc 'image'
    //   262: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   265: ifne -> 275
    //   268: aload_3
    //   269: aconst_null
    //   270: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   273: aconst_null
    //   274: areturn
    //   275: aload_1
    //   276: invokevirtual body : ()Lokhttp3/ResponseBody;
    //   279: ldc2_w 8388608
    //   282: lstore #14
    //   284: dup
    //   285: astore_1
    //   286: invokevirtual contentLength : ()J
    //   289: ldc2_w 8388608
    //   292: lcmp
    //   293: ifle -> 306
    //   296: new java/io/IOException
    //   299: dup
    //   300: ldc 'Private-search image is too large.'
    //   302: invokespecial <init> : (Ljava/lang/String;)V
    //   305: athrow
    //   306: aload_1
    //   307: invokevirtual source : ()Lokio/BufferedSource;
    //   310: dup
    //   311: astore_1
    //   312: ldc2_w 8388609
    //   315: invokeinterface request : (J)Z
    //   320: pop
    //   321: aload_1
    //   322: invokeinterface getBuffer : ()Lokio/Buffer;
    //   327: invokevirtual size : ()J
    //   330: ldc2_w 8388608
    //   333: lcmp
    //   334: ifle -> 347
    //   337: new java/io/IOException
    //   340: dup
    //   341: ldc 'Private-search image is too large.'
    //   343: invokespecial <init> : (Ljava/lang/String;)V
    //   346: athrow
    //   347: aload_1
    //   348: invokeinterface readByteArray : ()[B
    //   353: astore_1
    //   354: aload_3
    //   355: aconst_null
    //   356: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   359: aload_1
    //   360: areturn
    //   361: dup
    //   362: astore_1
    //   363: astore #5
    //   365: aload_1
    //   366: athrow
    //   367: astore_1
    //   368: aload_3
    //   369: aload #5
    //   371: invokestatic closeFinally : (Ljava/io/Closeable;Ljava/lang/Throwable;)V
    //   374: aload_1
    //   375: athrow
    // Exception table:
    //   from	to	target	type
    //   208	234	361	java/lang/Throwable
    //   208	234	367	finally
    //   241	268	361	java/lang/Throwable
    //   241	268	367	finally
    //   275	354	361	java/lang/Throwable
    //   275	354	367	finally
    //   361	367	367	finally
  }
  
  public final String pairedEndpoint() {
    if (load() != null)
      return load().getEndpoint(); 
    load();
    return null;
  }
  
  public final void forgetLocalProfile() {
    Files.deleteIfExists(this.profileFile);
  }
  
  private DesktopSearchPage parsePage$AI_Browser_desktop_app(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'value'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_2
    //   7: ldc 'origin'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_0
    //   13: getfield json : Lkotlinx/serialization/json/Json;
    //   16: aload_1
    //   17: invokevirtual parseToJsonElement : (Ljava/lang/String;)Lkotlinx/serialization/json/JsonElement;
    //   20: invokestatic getJsonObject : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;
    //   23: dup
    //   24: astore_1
    //   25: ldc 'results'
    //   27: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   30: checkcast kotlinx/serialization/json/JsonElement
    //   33: dup
    //   34: ifnull -> 43
    //   37: invokestatic getJsonArray : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;
    //   40: goto -> 45
    //   43: pop
    //   44: aconst_null
    //   45: checkcast java/util/List
    //   48: dup
    //   49: ifnonnull -> 56
    //   52: pop
    //   53: invokestatic emptyList : ()Ljava/util/List;
    //   56: checkcast java/lang/Iterable
    //   59: dup
    //   60: astore_3
    //   61: astore #4
    //   63: new java/util/ArrayList
    //   66: dup
    //   67: invokespecial <init> : ()V
    //   70: checkcast java/util/Collection
    //   73: astore #5
    //   75: aload #4
    //   77: dup
    //   78: astore_3
    //   79: invokeinterface iterator : ()Ljava/util/Iterator;
    //   84: astore_3
    //   85: aload_3
    //   86: invokeinterface hasNext : ()Z
    //   91: ifeq -> 1191
    //   94: aload_3
    //   95: invokeinterface next : ()Ljava/lang/Object;
    //   100: dup
    //   101: astore #4
    //   103: dup
    //   104: astore #4
    //   106: checkcast kotlinx/serialization/json/JsonElement
    //   109: astore #4
    //   111: aload_0
    //   112: astore #6
    //   114: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   117: pop
    //   118: aload #6
    //   120: checkcast com/aibrowser/desktop/search/DesktopPrivateSearchClient
    //   123: astore #6
    //   125: aload #4
    //   127: invokestatic getJsonObject : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonObject;
    //   130: dup
    //   131: astore #4
    //   133: ldc 'url'
    //   135: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   138: astore #7
    //   140: iconst_2
    //   141: anewarray java/lang/String
    //   144: dup
    //   145: astore #8
    //   147: iconst_0
    //   148: ldc 'http'
    //   150: aastore
    //   151: aload #8
    //   153: iconst_1
    //   154: ldc 'https'
    //   156: aastore
    //   157: aload #8
    //   159: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   162: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   165: pop
    //   166: aload #7
    //   168: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   171: invokevirtual scheme : ()Ljava/lang/String;
    //   174: invokeinterface contains : (Ljava/lang/Object;)Z
    //   179: ifne -> 199
    //   182: ldc 'Failed requirement.'
    //   184: astore #7
    //   186: new java/lang/IllegalArgumentException
    //   189: dup
    //   190: aload #7
    //   192: invokevirtual toString : ()Ljava/lang/String;
    //   195: invokespecial <init> : (Ljava/lang/String;)V
    //   198: athrow
    //   199: aload #4
    //   201: ldc 'title'
    //   203: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   206: checkcast java/lang/CharSequence
    //   209: dup
    //   210: astore #8
    //   212: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   215: ifeq -> 223
    //   218: aload #7
    //   220: goto -> 225
    //   223: aload #8
    //   225: checkcast java/lang/String
    //   228: sipush #300
    //   231: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   234: aload #7
    //   236: aload #4
    //   238: ldc 'content'
    //   240: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   243: checkcast java/lang/CharSequence
    //   246: astore #8
    //   248: getstatic com/aibrowser/desktop/search/DesktopPrivateSearchClient.HTML_TAGS : Lkotlin/text/Regex;
    //   251: astore #7
    //   253: ldc ' '
    //   255: astore #10
    //   257: aload #7
    //   259: aload #8
    //   261: aload #10
    //   263: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;
    //   266: checkcast java/lang/CharSequence
    //   269: astore #8
    //   271: getstatic com/aibrowser/desktop/search/DesktopPrivateSearchClient.WHITESPACE : Lkotlin/text/Regex;
    //   274: astore #7
    //   276: ldc ' '
    //   278: astore #10
    //   280: aload #7
    //   282: aload #8
    //   284: aload #10
    //   286: invokevirtual replace : (Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;
    //   289: checkcast java/lang/CharSequence
    //   292: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   295: invokevirtual toString : ()Ljava/lang/String;
    //   298: sipush #1000
    //   301: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   304: aload #4
    //   306: ldc 'engines'
    //   308: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   311: checkcast kotlinx/serialization/json/JsonElement
    //   314: dup
    //   315: ifnull -> 324
    //   318: invokestatic getJsonArray : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;
    //   321: goto -> 326
    //   324: pop
    //   325: aconst_null
    //   326: checkcast java/util/List
    //   329: dup
    //   330: ifnonnull -> 337
    //   333: pop
    //   334: invokestatic emptyList : ()Ljava/util/List;
    //   337: checkcast java/lang/Iterable
    //   340: astore #8
    //   342: astore #11
    //   344: astore #12
    //   346: astore #9
    //   348: aload #8
    //   350: astore #10
    //   352: new java/util/ArrayList
    //   355: dup
    //   356: invokespecial <init> : ()V
    //   359: checkcast java/util/Collection
    //   362: astore #7
    //   364: aload #10
    //   366: dup
    //   367: astore #10
    //   369: invokeinterface iterator : ()Ljava/util/Iterator;
    //   374: astore #8
    //   376: aload #8
    //   378: invokeinterface hasNext : ()Z
    //   383: ifeq -> 434
    //   386: aload #8
    //   388: invokeinterface next : ()Ljava/lang/Object;
    //   393: dup
    //   394: astore #10
    //   396: dup
    //   397: astore #10
    //   399: checkcast kotlinx/serialization/json/JsonElement
    //   402: dup
    //   403: astore #10
    //   405: invokestatic getJsonPrimitive : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonPrimitive;
    //   408: invokestatic getContentOrNull : (Lkotlinx/serialization/json/JsonPrimitive;)Ljava/lang/String;
    //   411: dup
    //   412: ifnull -> 430
    //   415: astore #10
    //   417: aload #7
    //   419: aload #10
    //   421: invokeinterface add : (Ljava/lang/Object;)Z
    //   426: pop
    //   427: goto -> 376
    //   430: pop
    //   431: goto -> 376
    //   434: aload #7
    //   436: checkcast java/util/List
    //   439: astore #13
    //   441: aload #9
    //   443: aload #12
    //   445: aload #11
    //   447: aload #13
    //   449: checkcast java/lang/Iterable
    //   452: invokestatic distinct : (Ljava/lang/Iterable;)Ljava/util/List;
    //   455: checkcast java/lang/Iterable
    //   458: aconst_null
    //   459: aconst_null
    //   460: aconst_null
    //   461: iconst_0
    //   462: aconst_null
    //   463: aconst_null
    //   464: bipush #63
    //   466: aconst_null
    //   467: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   470: sipush #200
    //   473: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   476: iconst_2
    //   477: anewarray java/lang/String
    //   480: dup
    //   481: astore #7
    //   483: iconst_0
    //   484: aload #4
    //   486: ldc 'thumbnail'
    //   488: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   491: aastore
    //   492: aload #7
    //   494: iconst_1
    //   495: aload #4
    //   497: ldc 'img_src'
    //   499: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   502: aastore
    //   503: aload #7
    //   505: invokestatic sequenceOf : ([Ljava/lang/Object;)Lkotlin/sequences/Sequence;
    //   508: astore #7
    //   510: astore #13
    //   512: astore #11
    //   514: astore #12
    //   516: astore #9
    //   518: aload #7
    //   520: invokeinterface iterator : ()Ljava/util/Iterator;
    //   525: astore #7
    //   527: aload #7
    //   529: invokeinterface hasNext : ()Z
    //   534: ifeq -> 575
    //   537: aload #7
    //   539: invokeinterface next : ()Ljava/lang/Object;
    //   544: dup
    //   545: astore #8
    //   547: checkcast java/lang/String
    //   550: dup
    //   551: astore #10
    //   553: checkcast java/lang/CharSequence
    //   556: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   559: ifne -> 566
    //   562: iconst_1
    //   563: goto -> 567
    //   566: iconst_0
    //   567: ifeq -> 527
    //   570: aload #8
    //   572: goto -> 576
    //   575: aconst_null
    //   576: astore #10
    //   578: aload #9
    //   580: aload #12
    //   582: aload #11
    //   584: aload #13
    //   586: aload #10
    //   588: checkcast java/lang/String
    //   591: dup
    //   592: astore #8
    //   594: ifnull -> 632
    //   597: aload #8
    //   599: astore #10
    //   601: astore #13
    //   603: astore #11
    //   605: astore #12
    //   607: astore #9
    //   609: aload #6
    //   611: aload_2
    //   612: aload #10
    //   614: invokespecial resolveThumbnail : (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    //   617: astore #10
    //   619: aload #9
    //   621: aload #12
    //   623: aload #11
    //   625: aload #13
    //   627: aload #10
    //   629: goto -> 633
    //   632: aconst_null
    //   633: aload #4
    //   635: ldc 'publishedDate'
    //   637: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   640: checkcast java/lang/CharSequence
    //   643: dup
    //   644: astore #8
    //   646: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   649: ifeq -> 686
    //   652: astore #10
    //   654: astore #13
    //   656: astore #11
    //   658: astore #12
    //   660: astore #9
    //   662: aload #4
    //   664: ldc 'published_date'
    //   666: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   669: astore #6
    //   671: aload #9
    //   673: aload #12
    //   675: aload #11
    //   677: aload #13
    //   679: aload #10
    //   681: aload #6
    //   683: goto -> 688
    //   686: aload #8
    //   688: checkcast java/lang/String
    //   691: bipush #100
    //   693: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   696: dup
    //   697: astore #8
    //   699: astore #7
    //   701: astore #10
    //   703: astore #13
    //   705: astore #11
    //   707: astore #12
    //   709: astore #9
    //   711: aload #7
    //   713: checkcast java/lang/CharSequence
    //   716: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   719: ifne -> 726
    //   722: iconst_1
    //   723: goto -> 727
    //   726: iconst_0
    //   727: istore #6
    //   729: aload #9
    //   731: aload #12
    //   733: aload #11
    //   735: aload #13
    //   737: aload #10
    //   739: iload #6
    //   741: ifeq -> 749
    //   744: aload #8
    //   746: goto -> 750
    //   749: aconst_null
    //   750: aload #4
    //   752: ldc 'author'
    //   754: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   757: sipush #160
    //   760: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   763: dup
    //   764: astore #8
    //   766: astore #7
    //   768: astore #6
    //   770: astore #10
    //   772: astore #13
    //   774: astore #11
    //   776: astore #12
    //   778: astore #9
    //   780: aload #7
    //   782: checkcast java/lang/CharSequence
    //   785: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   788: ifne -> 795
    //   791: iconst_1
    //   792: goto -> 796
    //   795: iconst_0
    //   796: istore #14
    //   798: aload #9
    //   800: aload #12
    //   802: aload #11
    //   804: aload #13
    //   806: aload #10
    //   808: aload #6
    //   810: iload #14
    //   812: ifeq -> 820
    //   815: aload #8
    //   817: goto -> 821
    //   820: aconst_null
    //   821: aload #4
    //   823: ldc 'length'
    //   825: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   828: invokestatic toLongOrNull : (Ljava/lang/String;)Ljava/lang/Long;
    //   831: dup
    //   832: ifnull -> 915
    //   835: dup
    //   836: astore #7
    //   838: checkcast java/lang/Number
    //   841: invokevirtual longValue : ()J
    //   844: lstore #39
    //   846: astore #14
    //   848: astore #6
    //   850: astore #10
    //   852: astore #13
    //   854: astore #11
    //   856: astore #12
    //   858: astore #9
    //   860: lconst_1
    //   861: lload #39
    //   863: lcmp
    //   864: ifgt -> 884
    //   867: lload #39
    //   869: ldc2_w 604801
    //   872: lcmp
    //   873: ifge -> 880
    //   876: iconst_1
    //   877: goto -> 885
    //   880: iconst_0
    //   881: goto -> 885
    //   884: iconst_0
    //   885: istore #15
    //   887: aload #9
    //   889: aload #12
    //   891: aload #11
    //   893: aload #13
    //   895: aload #10
    //   897: aload #6
    //   899: aload #14
    //   901: iload #15
    //   903: ifeq -> 911
    //   906: aload #7
    //   908: goto -> 917
    //   911: aconst_null
    //   912: goto -> 917
    //   915: pop
    //   916: aconst_null
    //   917: aload #4
    //   919: ldc 'resolution'
    //   921: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   924: bipush #40
    //   926: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   929: dup
    //   930: astore #8
    //   932: astore #7
    //   934: astore #15
    //   936: astore #14
    //   938: astore #6
    //   940: astore #10
    //   942: astore #13
    //   944: astore #11
    //   946: astore #12
    //   948: astore #9
    //   950: aload #7
    //   952: checkcast java/lang/CharSequence
    //   955: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   958: ifne -> 965
    //   961: iconst_1
    //   962: goto -> 966
    //   965: iconst_0
    //   966: istore #16
    //   968: aload #9
    //   970: aload #12
    //   972: aload #11
    //   974: aload #13
    //   976: aload #10
    //   978: aload #6
    //   980: aload #14
    //   982: aload #15
    //   984: iload #16
    //   986: ifeq -> 994
    //   989: aload #8
    //   991: goto -> 995
    //   994: aconst_null
    //   995: aload #4
    //   997: ldc 'source'
    //   999: invokestatic string : (Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)Ljava/lang/String;
    //   1002: bipush #120
    //   1004: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   1007: dup
    //   1008: astore #8
    //   1010: astore #7
    //   1012: astore #16
    //   1014: astore #15
    //   1016: astore #14
    //   1018: astore #6
    //   1020: astore #10
    //   1022: astore #13
    //   1024: astore #11
    //   1026: astore #12
    //   1028: astore #9
    //   1030: aload #7
    //   1032: checkcast java/lang/CharSequence
    //   1035: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   1038: ifne -> 1045
    //   1041: iconst_1
    //   1042: goto -> 1046
    //   1045: iconst_0
    //   1046: istore #4
    //   1048: aload #9
    //   1050: aload #12
    //   1052: aload #11
    //   1054: aload #13
    //   1056: aload #10
    //   1058: aload #6
    //   1060: aload #14
    //   1062: aload #15
    //   1064: aload #16
    //   1066: iload #4
    //   1068: ifeq -> 1076
    //   1071: aload #8
    //   1073: goto -> 1077
    //   1076: aconst_null
    //   1077: astore #4
    //   1079: astore #6
    //   1081: astore #7
    //   1083: astore #8
    //   1085: astore #9
    //   1087: astore #10
    //   1089: astore #11
    //   1091: astore #12
    //   1093: astore #13
    //   1095: astore #14
    //   1097: new com/aibrowser/desktop/search/DesktopSearchResult
    //   1100: dup
    //   1101: aload #14
    //   1103: aload #13
    //   1105: aload #12
    //   1107: aload #11
    //   1109: aload #10
    //   1111: aload #9
    //   1113: aload #8
    //   1115: aload #7
    //   1117: aload #6
    //   1119: aload #4
    //   1121: invokespecial <init> : (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V
    //   1124: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1127: astore #6
    //   1129: goto -> 1148
    //   1132: astore #4
    //   1134: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   1137: pop
    //   1138: aload #4
    //   1140: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   1143: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1146: astore #6
    //   1148: aload #6
    //   1150: dup
    //   1151: astore #6
    //   1153: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   1156: ifeq -> 1163
    //   1159: aconst_null
    //   1160: goto -> 1165
    //   1163: aload #6
    //   1165: checkcast com/aibrowser/desktop/search/DesktopSearchResult
    //   1168: dup
    //   1169: ifnull -> 1187
    //   1172: astore #4
    //   1174: aload #5
    //   1176: aload #4
    //   1178: invokeinterface add : (Ljava/lang/Object;)Z
    //   1183: pop
    //   1184: goto -> 85
    //   1187: pop
    //   1188: goto -> 85
    //   1191: aload #5
    //   1193: checkcast java/util/List
    //   1196: checkcast java/lang/Iterable
    //   1199: astore_3
    //   1200: new java/util/HashSet
    //   1203: dup
    //   1204: invokespecial <init> : ()V
    //   1207: astore #4
    //   1209: new java/util/ArrayList
    //   1212: dup
    //   1213: invokespecial <init> : ()V
    //   1216: astore #5
    //   1218: aload_3
    //   1219: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1224: astore_2
    //   1225: aload_2
    //   1226: invokeinterface hasNext : ()Z
    //   1231: ifeq -> 1273
    //   1234: aload_2
    //   1235: invokeinterface next : ()Ljava/lang/Object;
    //   1240: dup
    //   1241: astore_3
    //   1242: checkcast com/aibrowser/desktop/search/DesktopSearchResult
    //   1245: dup
    //   1246: astore #6
    //   1248: invokevirtual getUrl : ()Ljava/lang/String;
    //   1251: astore #6
    //   1253: aload #4
    //   1255: aload #6
    //   1257: invokevirtual add : (Ljava/lang/Object;)Z
    //   1260: ifeq -> 1225
    //   1263: aload #5
    //   1265: aload_3
    //   1266: invokevirtual add : (Ljava/lang/Object;)Z
    //   1269: pop
    //   1270: goto -> 1225
    //   1273: aload #5
    //   1275: checkcast java/util/List
    //   1278: checkcast java/lang/Iterable
    //   1281: bipush #50
    //   1283: invokestatic take : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   1286: astore_2
    //   1287: iconst_2
    //   1288: anewarray java/lang/String
    //   1291: dup
    //   1292: astore_3
    //   1293: iconst_0
    //   1294: ldc 'corrections'
    //   1296: aastore
    //   1297: aload_3
    //   1298: iconst_1
    //   1299: ldc 'suggestions'
    //   1301: aastore
    //   1302: aload_3
    //   1303: invokestatic sequenceOf : ([Ljava/lang/Object;)Lkotlin/sequences/Sequence;
    //   1306: aload_1
    //   1307: <illegal opcode> invoke : (Lkotlinx/serialization/json/JsonObject;)Lkotlin/jvm/functions/Function1;
    //   1312: invokestatic flatMap : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   1315: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   1320: invokestatic mapNotNull : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   1323: getstatic com/aibrowser/desktop/search/DesktopPrivateSearchClient$parsePage$related$3.INSTANCE : Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient$parsePage$related$3;
    //   1326: checkcast kotlin/jvm/functions/Function1
    //   1329: invokestatic filter : (Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)Lkotlin/sequences/Sequence;
    //   1332: invokestatic distinct : (Lkotlin/sequences/Sequence;)Lkotlin/sequences/Sequence;
    //   1335: bipush #6
    //   1337: invokestatic take : (Lkotlin/sequences/Sequence;I)Lkotlin/sequences/Sequence;
    //   1340: invokestatic toList : (Lkotlin/sequences/Sequence;)Ljava/util/List;
    //   1343: astore_3
    //   1344: new com/aibrowser/desktop/search/DesktopSearchPage
    //   1347: dup
    //   1348: aload_2
    //   1349: aload_3
    //   1350: aload_1
    //   1351: ldc 'unresponsive_engines'
    //   1353: invokevirtual get : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1356: checkcast kotlinx/serialization/json/JsonElement
    //   1359: dup
    //   1360: ifnull -> 1381
    //   1363: invokestatic getJsonArray : (Lkotlinx/serialization/json/JsonElement;)Lkotlinx/serialization/json/JsonArray;
    //   1366: dup
    //   1367: ifnull -> 1381
    //   1370: invokevirtual size : ()I
    //   1373: bipush #100
    //   1375: invokestatic coerceAtMost : (II)I
    //   1378: goto -> 1383
    //   1381: pop
    //   1382: iconst_0
    //   1383: invokespecial <init> : (Ljava/util/List;Ljava/util/List;I)V
    //   1386: areturn
    // Exception table:
    //   from	to	target	type
    //   114	1129	1132	java/lang/Throwable
  }
  
  private final List<String> parseSuggestions(String paramString) {
    DesktopPrivateSearchClient desktopPrivateSearchClient = this;
    try {
      JsonArray jsonArray;
      DesktopPrivateSearchClient desktopPrivateSearchClient1;
      (JsonElement)CollectionsKt.getOrNull((List)(jsonArray = JsonElementKt.getJsonArray((desktopPrivateSearchClient1 = desktopPrivateSearchClient).json.parseToJsonElement(paramString))), 1);
      if ((List)(((JsonElement)CollectionsKt.getOrNull((List)(jsonArray = JsonElementKt.getJsonArray((desktopPrivateSearchClient1 = desktopPrivateSearchClient).json.parseToJsonElement(paramString))), 1) != null) ? (List)JsonElementKt.getJsonArray((JsonElement)CollectionsKt.getOrNull((List)(jsonArray = JsonElementKt.getJsonArray((desktopPrivateSearchClient1 = desktopPrivateSearchClient).json.parseToJsonElement(paramString))), 1)) : null) == null)
        (List)(((JsonElement)CollectionsKt.getOrNull((List)(jsonArray = JsonElementKt.getJsonArray((desktopPrivateSearchClient1 = desktopPrivateSearchClient).json.parseToJsonElement(paramString))), 1) != null) ? (List)JsonElementKt.getJsonArray((JsonElement)CollectionsKt.getOrNull((List)(jsonArray = JsonElementKt.getJsonArray((desktopPrivateSearchClient1 = desktopPrivateSearchClient).json.parseToJsonElement(paramString))), 1)) : null); 
      List<?> list = CollectionsKt.emptyList();
      List<?> list = list;
      ArrayList<Object> arrayList = new ArrayList();
      Iterator<?> iterator2 = (list = list).iterator();
      while (iterator2.hasNext()) {
        JsonElement jsonElement;
        StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString();
        if (((JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next()))) != null && StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString() != null) ? StringsKt.take(StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString(), 200) : null) != null) {
          Object object = (JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next()))) != null && StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString() != null) ? StringsKt.take(StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString(), 200) : null;
          arrayList.add(object);
          continue;
        } 
        (JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next()))) != null && StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString() != null) ? StringsKt.take(StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(jsonElement = (JsonElement)(list = list = (List<?>)iterator2.next())))).toString(), 200) : null;
      } 
      list = list = arrayList;
      arrayList = new ArrayList();
      Iterator<?> iterator1 = list.iterator();
      while (iterator1.hasNext()) {
        String str;
        if (!StringsKt.isBlank(str = (String)(desktopPrivateSearchClient1 = (DesktopPrivateSearchClient)iterator1.next())))
          arrayList.add(desktopPrivateSearchClient1); 
      } 
      object2 = Result.constructor-impl(CollectionsKt.take(CollectionsKt.distinct(arrayList), 8));
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = CollectionsKt.emptyList();
    return Result.isFailure-impl(object1) ? (List<String>)object2 : (List<String>)object1;
  }
  
  private final String resolveThumbnail(String paramString1, String paramString2) {
    // Byte code:
    //   0: aload_0
    //   1: astore_3
    //   2: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   5: pop
    //   6: aload_3
    //   7: checkcast com/aibrowser/desktop/search/DesktopPrivateSearchClient
    //   10: pop
    //   11: getstatic okhttp3/HttpUrl.Companion : Lokhttp3/HttpUrl$Companion;
    //   14: pop
    //   15: aload_1
    //   16: invokestatic get : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   19: dup
    //   20: astore_1
    //   21: aload_2
    //   22: invokevirtual resolve : (Ljava/lang/String;)Lokhttp3/HttpUrl;
    //   25: dup
    //   26: ifnull -> 55
    //   29: dup
    //   30: astore_2
    //   31: dup
    //   32: astore_3
    //   33: aload_1
    //   34: invokestatic hasSameOrigin : (Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z
    //   37: ifeq -> 44
    //   40: aload_2
    //   41: goto -> 45
    //   44: aconst_null
    //   45: dup
    //   46: ifnull -> 55
    //   49: invokevirtual toString : ()Ljava/lang/String;
    //   52: goto -> 57
    //   55: pop
    //   56: aconst_null
    //   57: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   60: astore_1
    //   61: goto -> 77
    //   64: astore_1
    //   65: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   68: pop
    //   69: aload_1
    //   70: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   73: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   76: astore_1
    //   77: aload_1
    //   78: dup
    //   79: astore_3
    //   80: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   83: ifeq -> 90
    //   86: aconst_null
    //   87: goto -> 91
    //   90: aload_3
    //   91: checkcast java/lang/String
    //   94: areturn
    // Exception table:
    //   from	to	target	type
    //   2	61	64	java/lang/Throwable
  }
  
  private final OkHttpClient authenticatedClient(DesktopPrivateSearchProfile paramDesktopPrivateSearchProfile) {
    String str;
    Intrinsics.checkNotNullExpressionValue(Base64.getUrlDecoder().decode(paramDesktopPrivateSearchProfile.getCertificateDer()), "decode(...)");
    X509Certificate x509Certificate = DesktopSearchPairing.Companion.parseCertificate$AI_Browser_desktop_app(Base64.getUrlDecoder().decode(paramDesktopPrivateSearchProfile.getCertificateDer()));
    if (!Intrinsics.areEqual(CertificatePinner.Companion.pin(x509Certificate), paramDesktopPrivateSearchProfile.getCertificatePin())) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    return pinnedClient(str.getEndpoint(), x509Certificate, str.getCertificatePin());
  }
  
  private final OkHttpClient pinnedClient(String paramString1, X509Certificate paramX509Certificate, String paramString2) {
    HttpUrl httpUrl = HttpUrl.Companion.get(paramString1);
    HandshakeCertificates handshakeCertificates = (new HandshakeCertificates.Builder()).addTrustedCertificate(paramX509Certificate).build();
    String[] arrayOfString;
    (arrayOfString = new String[1])[0] = paramString2;
    return defaultClient().newBuilder().sslSocketFactory(handshakeCertificates.sslSocketFactory(), handshakeCertificates.trustManager()).certificatePinner((new CertificatePinner.Builder()).add(httpUrl.host(), arrayOfString).build()).build();
  }
  
  private final OkHttpClient defaultClient() {
    Intrinsics.checkNotNullExpressionValue(Duration.ofSeconds(8L), "ofSeconds(...)");
    Intrinsics.checkNotNullExpressionValue(Duration.ofSeconds(30L), "ofSeconds(...)");
    Intrinsics.checkNotNullExpressionValue(Duration.ofSeconds(45L), "ofSeconds(...)");
    return this.baseClient.newBuilder().followRedirects(false).connectTimeout(Duration.ofSeconds(8L)).readTimeout(Duration.ofSeconds(30L)).callTimeout(Duration.ofSeconds(45L)).build();
  }
  
  private static String normalizeManualEndpoint(String paramString) {
    String str;
    char[] arrayOfChar2;
    (arrayOfChar2 = new char[1])[0] = '/';
    HttpUrl httpUrl;
    if (!((Intrinsics.areEqual((httpUrl = HttpUrl.Companion.get(StringsKt.trimEnd(StringsKt.trim(paramString).toString(), arrayOfChar2))).scheme(), "https") && ((httpUrl.username().length() == 0)) && ((httpUrl.password().length() == 0))) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    if (!((Intrinsics.areEqual(str.encodedPath(), "/") && str.query() == null && str.fragment() == null) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    char[] arrayOfChar1;
    (arrayOfChar1 = new char[1])[0] = '/';
    return StringsKt.trimEnd(str.newBuilder().encodedPath("/").build().toString(), arrayOfChar1);
  }
  
  private final DesktopPrivateSearchProfile load() {
    Object object = this;
    try {
      DesktopPrivateSearchProfile desktopPrivateSearchProfile;
      if (Files.isRegularFile((object = object).profileFile, new java.nio.file.LinkOption[0])) {
        long l = Files.size(((DesktopPrivateSearchClient)object).profileFile);
        if (!((1L <= l) ? ((l < 16385L) ? 1 : 0) : 0))
          return null; 
      } else {
        return null;
      } 
      byte[] arrayOfByte = Crypt32Util.cryptUnprotectData(Files.readAllBytes(((DesktopPrivateSearchClient)object).profileFile));
      try {
        Json json = ((DesktopPrivateSearchClient)object).json;
        Intrinsics.checkNotNull(arrayOfByte);
        String str = new String(arrayOfByte, Charsets.UTF_8);
        json.getSerializersModule();
      } finally {
        Intrinsics.checkNotNull(arrayOfByte);
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
      } 
      Object object1 = Result.constructor-impl(desktopPrivateSearchProfile);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    return Result.isFailure-impl(object = object) ? null : (DesktopPrivateSearchProfile)object;
  }
  
  private static String readBounded(ResponseBody paramResponseBody, long paramLong) {
    if (paramResponseBody.contentLength() > paramLong)
      throw new IOException("Private-search response is too large."); 
    BufferedSource bufferedSource;
    (bufferedSource = paramResponseBody.source()).request(paramLong + 1L);
    if (bufferedSource.getBuffer().size() > paramLong)
      throw new IOException("Private-search response is too large."); 
    return bufferedSource.readUtf8();
  }
  
  private static String string(JsonObject paramJsonObject, String paramString) {
    JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString));
    if ((((JsonElement)paramJsonObject.get(paramString) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString))) : null) == null)
      ((JsonElement)paramJsonObject.get(paramString) != null && JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString)) != null) ? JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive((JsonElement)paramJsonObject.get(paramString))) : null; 
    return "";
  }
  
  private static boolean hasSameOrigin(HttpUrl paramHttpUrl1, HttpUrl paramHttpUrl2) {
    return (Intrinsics.areEqual(paramHttpUrl1.scheme(), "https") && Intrinsics.areEqual(paramHttpUrl1.scheme(), paramHttpUrl2.scheme()) && Intrinsics.areEqual(paramHttpUrl1.host(), paramHttpUrl2.host()) && paramHttpUrl1.port() == paramHttpUrl2.port());
  }
  
  public DesktopPrivateSearchClient() {
    this(null, null, null, 7);
  }
  
  private static final Unit _init_$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setIgnoreUnknownKeys(true);
    return Unit.INSTANCE;
  }
  
  private static final Sequence parsePage$lambda$2(JsonObject paramJsonObject, String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "key");
    (JsonElement)paramJsonObject.get(paramString);
    if ((List)(((JsonElement)paramJsonObject.get(paramString) != null) ? (List)JsonElementKt.getJsonArray((JsonElement)paramJsonObject.get(paramString)) : null) == null)
      (List)(((JsonElement)paramJsonObject.get(paramString) != null) ? (List)JsonElementKt.getJsonArray((JsonElement)paramJsonObject.get(paramString)) : null); 
    return CollectionsKt.asSequence(CollectionsKt.emptyList());
  }
  
  private static final String parsePage$lambda$3(JsonElement paramJsonElement) {
    Intrinsics.checkNotNullParameter(paramJsonElement, "item");
    if (JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(paramJsonElement)) != null && StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(paramJsonElement))).toString() != null)
      return StringsKt.take(StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(paramJsonElement))).toString(), 200); 
    StringsKt.trim(JsonElementKt.getContentOrNull(JsonElementKt.getJsonPrimitive(paramJsonElement))).toString();
    return null;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\005\n\002\020\t\n\002\b\004\n\002\020\b\n\002\b\004\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\006\020\007R\021\020\b\032\0020\t¢\006\b\n\000\032\004\b\n\020\013R\021\020\f\032\0020\t¢\006\b\n\000\032\004\b\r\020\013R\016\020\016\032\0020\017XT¢\006\002\n\000R\016\020\020\032\0020\017XT¢\006\002\n\000R\016\020\021\032\0020\017XT¢\006\002\n\000R\016\020\022\032\0020\017XT¢\006\002\n\000R\016\020\023\032\0020\024XT¢\006\002\n\000R\016\020\025\032\0020\024XT¢\006\002\n\000R\016\020\026\032\0020\024XT¢\006\002\n\000R\016\020\027\032\0020\017XT¢\006\002\n\000¨\006\030"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopPrivateSearchClient$Companion;", "", "<init>", "()V", "JSON_MEDIA_TYPE", "Lokhttp3/MediaType;", "getJSON_MEDIA_TYPE", "()Lokhttp3/MediaType;", "HTML_TAGS", "Lkotlin/text/Regex;", "getHTML_TAGS", "()Lkotlin/text/Regex;", "WHITESPACE", "getWHITESPACE", "MAX_PAIR_RESPONSE_BYTES", "", "MAX_SEARCH_RESPONSE_BYTES", "MAX_SUGGESTION_RESPONSE_BYTES", "MAX_THUMBNAIL_RESPONSE_BYTES", "MIN_SUGGESTION_QUERY_LENGTH", "", "MAX_SUGGESTION_QUERY_LENGTH", "MAX_LANGUAGE_LENGTH", "MAX_PROFILE_BYTES", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopPrivateSearchClient.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */