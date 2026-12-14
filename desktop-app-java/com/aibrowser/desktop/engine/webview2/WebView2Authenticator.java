package com.aibrowser.desktop.engine.webview2;

import com.aibrowser.desktop.engine.webview2.protocol.MessageKind;
import com.aibrowser.desktop.engine.webview2.protocol.PipeFrameCodec;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolEnvelope;
import com.aibrowser.desktop.engine.webview2.protocol.ProtocolViolation;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Base64;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000N\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\022\n\000\n\002\020\016\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\007\n\002\020\013\n\002\b\002\n\002\020\b\n\002\b\005\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J2\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\t2\006\020\n\032\0020\0132\b\b\002\020\f\032\0020\r2\b\b\002\020\016\032\0020\017J\030\020\020\032\0020\0212\006\020\006\032\0020\0072\006\020\016\032\0020\017H\002J\020\020\022\032\0020\0052\006\020\023\032\0020\021H\002J\020\020\024\032\0020\0132\006\020\023\032\0020\021H\002J\030\020\025\032\0020\0052\006\020\026\032\0020\0212\006\020\f\032\0020\rH\002J\030\020\027\032\0020\0052\006\020\030\032\0020\0312\006\020\032\032\0020\rH\002R\016\020\033\032\0020\034XT¢\006\002\n\000R\016\020\035\032\0020\034XT¢\006\002\n\000R\016\020\036\032\0020\rXT¢\006\002\n\000R\016\020\037\032\0020\rXT¢\006\002\n\000R\016\020 \032\0020\rXT¢\006\002\n\000Ê\001\f\b\"\022\b\b#\022\004\b\003\020\002¨\006!"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WebView2Authenticator;", "", "<init>", "()V", "authenticate", "", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "credential", "", "requestId", "", "json", "Lkotlinx/serialization/json/Json;", "readEnvelope", "Lcom/aibrowser/desktop/engine/webview2/protocol/ProtocolEnvelope;", "validateChallenge", "challenge", "decodeNonce", "validateAcceptance", "accepted", "requireProtocol", "condition", "", "message", "CREDENTIAL_BYTES", "", "NONCE_BYTES", "CHALLENGE_TYPE", "HANDSHAKE_TYPE", "HMAC_ALGORITHM", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WebView2Authenticator {
  public static final WebView2Authenticator INSTANCE = new WebView2Authenticator();
  
  private static ProtocolEnvelope readEnvelope(InputStream paramInputStream, Json paramJson) {
    paramJson = paramJson;
    String str = PipeFrameCodec.INSTANCE.read(paramInputStream, 1048576);
    paramJson.getSerializersModule();
    return ProtocolEnvelope.requireCompatible$default$3d057e73((ProtocolEnvelope)paramJson.decodeFromString((DeserializationStrategy)ProtocolEnvelope.Companion.serializer(), str), 0, 1);
  }
  
  private final byte[] decodeNonce(ProtocolEnvelope paramProtocolEnvelope) {
    try {
      byte[] arrayOfByte = Base64.getDecoder().decode(JsonElementKt.getJsonPrimitive((JsonElement)MapsKt.getValue((Map)paramProtocolEnvelope.getPayload(), "nonce")).getContent());
    } catch (IllegalArgumentException illegalArgumentException) {
      throw new ProtocolViolation("Renderer authentication nonce was malformed", illegalArgumentException);
    } 
    requireProtocol(((illegalArgumentException = illegalArgumentException).length == 32), "Renderer authentication nonce had an invalid length");
    Intrinsics.checkNotNull(illegalArgumentException);
    return (byte[])illegalArgumentException;
  }
  
  private static void requireProtocol(boolean paramBoolean, String paramString) {
    if (!paramBoolean)
      throw new ProtocolViolation(paramString, null, 2); 
  }
  
  private static final Unit authenticate$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setIgnoreUnknownKeys(false);
    paramJsonBuilder.setExplicitNulls(false);
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2Authenticator.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */