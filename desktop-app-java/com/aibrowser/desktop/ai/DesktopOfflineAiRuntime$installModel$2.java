package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.storage.DesktopDirectories;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(f = "AI", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.aibrowser.desktop.ai.DesktopOfflineAiRuntime$installModel$2", v = 2)
@Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\f\n\000\n\002\030\002\n\000\n\002\030\002\020\000\032\n \002*\004\030\0010\0010\001*\0020\003H\n"}, d2 = {"<anonymous>", "Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"})
final class DesktopOfflineAiRuntime$installModel$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Path>, Object> {
  private int label;
  
  DesktopOfflineAiRuntime$installModel$2(Continuation<? super DesktopOfflineAiRuntime$installModel$2> paramContinuation) {
    super(2, paramContinuation);
  }
  
  public final Object invokeSuspend(Object paramObject) {
    CoroutineScope coroutineScope = (CoroutineScope)this.L$0;
    IntrinsicsKt.getCOROUTINE_SUSPENDED();
    ResultKt.throwOnFailure(paramObject);
    Files.createDirectories((Path)(paramObject = DesktopDirectories.INSTANCE.aiModels()), (FileAttribute<?>[])new FileAttribute[0]);
    Files.createDirectories(DesktopDirectories.INSTANCE.aiCache(), (FileAttribute<?>[])new FileAttribute[0]);
    Path path = paramObject.resolve("qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm");
    Intrinsics.checkNotNull(path);
    if (DesktopOfflineAiRuntime.access$matchesExpected(DesktopOfflineAiRuntime.this, path))
      return path; 
    Files.deleteIfExists((Path)(paramObject = paramObject.resolve("qwen3_0.6b_nothink_q4_block32_ekv1280.litertlm.part")));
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
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(Files.newOutputStream((Path)paramObject, new java.nio.file.OpenOption[0]));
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
      if (!((Files.size((Path)paramObject) == 347251840L) ? 1 : 0)) {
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
      Files.move((Path)paramObject, path, arrayOfCopyOption);
      Object object1 = Result.constructor-impl(path);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object;
    if (Result.exceptionOrNull-impl(object = object) != null)
      Files.deleteIfExists((Path)paramObject); 
    ResultKt.throwOnFailure(object);
    return object;
  }
  
  public final Continuation<Unit> create(Object paramObject, Continuation<?> paramContinuation) {
    DesktopOfflineAiRuntime$installModel$2 desktopOfflineAiRuntime$installModel$2;
    (desktopOfflineAiRuntime$installModel$2 = new DesktopOfflineAiRuntime$installModel$2((Continuation)paramContinuation)).L$0 = paramObject;
    return (Continuation<Unit>)desktopOfflineAiRuntime$installModel$2;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopOfflineAiRuntime$installModel$2.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */