package com.aibrowser.desktop.security;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000D\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\013\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\020\022\n\002\b\003\n\002\020\"\n\002\b\005\n\002\020\b\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\0072\006\020\b\032\0020\007J\016\020\t\032\0020\n2\006\020\013\032\0020\fJ\f\020\r\032\0020\007*\0020\007H\002J\024\020\016\032\0020\005*\0020\0172\006\020\020\032\0020\017H\002J\f\020\021\032\0020\005*\0020\017H\002R\024\020\022\032\b\022\004\022\0020\0070\023X\004¢\006\002\n\000R\024\020\024\032\b\022\004\022\0020\0070\023X\004¢\006\002\n\000R\016\020\025\032\0020\017X\004¢\006\002\n\000R\016\020\026\032\0020\017X\004¢\006\002\n\000R\016\020\027\032\0020\017X\004¢\006\002\n\000R\016\020\030\032\0020\031XT¢\006\002\n\000Ê\001\f\b\033\022\b\b\034\022\004\b\003\020\002¨\006\032"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopDownloadPolicy;", "", "<init>", "()V", "isRequestAllowed", "", "sourceUrl", "", "fileName", "inspect", "Lcom/aibrowser/desktop/security/DesktopDownloadAssessment;", "file", "Ljava/nio/file/Path;", "extension", "startsWith", "", "signature", "looksLikeHtml", "EXECUTABLE_EXTENSIONS", "", "MEDIA_EXTENSIONS", "PE", "ELF", "DEX", "MAX_PREFIX_BYTES", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopDownloadPolicy {
  public static final DesktopDownloadPolicy INSTANCE = new DesktopDownloadPolicy();
  
  private static final Set<String> MEDIA_EXTENSIONS;
  
  private static final byte[] PE;
  
  private static final byte[] ELF;
  
  private static final byte[] DEX = StringsKt.encodeToByteArray("dex\n");
  
  public final DesktopDownloadAssessment inspect(Path paramPath) {
    Object object1;
    Intrinsics.checkNotNullParameter(paramPath, "file");
    DesktopDownloadPolicy desktopDownloadPolicy = this;
    try {
      if (!Files.isRegularFile(paramPath, new java.nio.file.LinkOption[0]) || Files.size(paramPath) == 0L)
        return new DesktopDownloadAssessment(false, "The downloaded file is missing or empty."); 
      InputStream inputStream = Files.newInputStream(paramPath, new java.nio.file.OpenOption[0]);
      Path path = null;
      try {
        InputStream inputStream1;
        byte[] arrayOfByte = (inputStream1 = inputStream).readNBytes(8192);
      } catch (Throwable throwable) {
        path = paramPath = null;
        throw paramPath;
      } finally {
        CloseableKt.closeFinally(inputStream, (Throwable)path);
      } 
      byte[] arrayOfByte2;
      Intrinsics.checkNotNull(arrayOfByte2 = arrayOfByte);
      if (startsWith(arrayOfByte2, PE) || startsWith(arrayOfByte2, ELF) || startsWith(arrayOfByte2, DEX))
        return new DesktopDownloadAssessment(false, "Executable content was blocked."); 
      String str2;
      Intrinsics.checkNotNullExpressionValue(StringsKt.substringAfterLast(str2 = paramPath.getFileName().toString(), '.', "").toLowerCase(Locale.ROOT), "toLowerCase(...)");
      byte[] arrayOfByte1;
      Intrinsics.checkNotNullExpressionValue(StringsKt.trimStart(StringsKt.decodeToString(CollectionsKt.toByteArray(ArraysKt.take(arrayOfByte1 = arrayOfByte2, 256)))).toString().toLowerCase(Locale.ROOT), "toLowerCase(...)");
      String str1;
      if (MEDIA_EXTENSIONS.contains(StringsKt.substringAfterLast(str2 = paramPath.getFileName().toString(), '.', "").toLowerCase(Locale.ROOT)) && ((StringsKt.startsWith$default(str1 = StringsKt.trimStart(StringsKt.decodeToString(CollectionsKt.toByteArray(ArraysKt.take(arrayOfByte1 = arrayOfByte2, 256)))).toString().toLowerCase(Locale.ROOT), "<!doctype html", false, 2, null) || StringsKt.startsWith$default(str1, "<html", false, 2, null) || StringsKt.startsWith$default(str1, "<script", false, 2, null))))
        return new DesktopDownloadAssessment(false, "Media content did not match its filename."); 
      object1 = Result.constructor-impl(new DesktopDownloadAssessment(true, null, 2));
    } catch (Throwable throwable) {
      object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object2;
    return (Result.exceptionOrNull-impl(object2 = object1) == null) ? (DesktopDownloadAssessment)object2 : new DesktopDownloadAssessment(false, "Downloaded content inspection failed.");
  }
  
  private static boolean startsWith(byte[] paramArrayOfbyte1, byte[] paramArrayOfbyte2) {
    // Byte code:
    //   0: aload_0
    //   1: arraylength
    //   2: aload_1
    //   3: arraylength
    //   4: if_icmplt -> 87
    //   7: aload_1
    //   8: invokestatic getIndices : ([B)Lkotlin/ranges/IntRange;
    //   11: checkcast java/lang/Iterable
    //   14: dup
    //   15: astore_2
    //   16: instanceof java/util/Collection
    //   19: ifeq -> 34
    //   22: aload_2
    //   23: checkcast java/util/Collection
    //   26: invokeinterface isEmpty : ()Z
    //   31: ifne -> 81
    //   34: aload_2
    //   35: invokeinterface iterator : ()Ljava/util/Iterator;
    //   40: astore_2
    //   41: aload_2
    //   42: invokeinterface hasNext : ()Z
    //   47: ifeq -> 81
    //   50: aload_2
    //   51: checkcast kotlin/collections/IntIterator
    //   54: invokevirtual nextInt : ()I
    //   57: dup
    //   58: istore_3
    //   59: istore_3
    //   60: aload_0
    //   61: iload_3
    //   62: baload
    //   63: aload_1
    //   64: iload_3
    //   65: baload
    //   66: if_icmpne -> 73
    //   69: iconst_1
    //   70: goto -> 74
    //   73: iconst_0
    //   74: ifne -> 41
    //   77: iconst_0
    //   78: goto -> 82
    //   81: iconst_1
    //   82: ifeq -> 87
    //   85: iconst_1
    //   86: ireturn
    //   87: iconst_0
    //   88: ireturn
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[13])[0] = "apk";
    arrayOfString[1] = "appx";
    arrayOfString[2] = "bat";
    arrayOfString[3] = "cmd";
    arrayOfString[4] = "com";
    arrayOfString[5] = "dex";
    arrayOfString[6] = "exe";
    arrayOfString[7] = "jar";
    arrayOfString[8] = "js";
    arrayOfString[9] = "msi";
    arrayOfString[10] = "ps1";
    arrayOfString[11] = "scr";
    arrayOfString[12] = "sh";
    SetsKt.setOf((Object[])arrayOfString);
    (arrayOfString = new String[11])[0] = "aac";
    arrayOfString[1] = "avi";
    arrayOfString[2] = "m4a";
    arrayOfString[3] = "m4v";
    arrayOfString[4] = "mkv";
    arrayOfString[5] = "mov";
    arrayOfString[6] = "mp3";
    arrayOfString[7] = "mp4";
    arrayOfString[8] = "ogg";
    arrayOfString[9] = "wav";
    arrayOfString[10] = "webm";
    MEDIA_EXTENSIONS = SetsKt.setOf((Object[])arrayOfString);
    byte[] arrayOfByte;
    (arrayOfByte = new byte[2])[0] = 77;
    arrayOfByte[1] = 90;
    PE = arrayOfByte;
    (arrayOfByte = new byte[4])[0] = Byte.MAX_VALUE;
    arrayOfByte[1] = 69;
    arrayOfByte[2] = 76;
    arrayOfByte[3] = 70;
    ELF = arrayOfByte;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopDownloadPolicy.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */