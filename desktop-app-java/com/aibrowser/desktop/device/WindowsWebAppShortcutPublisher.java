package com.aibrowser.desktop.device;

import com.aibrowser.desktop.storage.DesktopDirectories;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\"\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\004\n\002\020\002\n\002\b\003\n\002\030\002\n\000\b\007\030\000 \f2\0020\001:\001\fB\007¢\006\004\b\002\020\003J\036\020\004\032\0020\0052\006\020\006\032\0020\0052\006\020\007\032\0020\0052\006\020\b\032\0020\005J\016\020\t\032\0020\n2\006\020\013\032\0020\005Ê\001\f\b\016\022\b\b\017\022\004\b\003\020\002¨\006\r"}, d2 = {"Lcom/aibrowser/desktop/device/WindowsWebAppShortcutPublisher;", "", "<init>", "()V", "publish", "", "id", "name", "startUrl", "remove", "", "fileName", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsWebAppShortcutPublisher {
  private static Companion Companion = new Companion((byte)0);
  
  private static final Duration TIMEOUT = Duration.ofSeconds(20L);
  
  private static final Regex ID_PATTERN = new Regex("[0-9a-fA-F-]{36}");
  
  private static final Regex SHORTCUT_FILE_PATTERN = new Regex("[A-Za-z0-9 _.-]{1,100}-[0-9a-fA-F-]{36}\\.lnk");
  
  public static String publish(String paramString1, String paramString2, String paramString3) {
    String str2;
    Intrinsics.checkNotNullParameter(paramString1, "id");
    Intrinsics.checkNotNullParameter(paramString2, "name");
    Intrinsics.checkNotNullParameter(paramString3, "startUrl");
    if (!ID_PATTERN.matches(paramString1)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    System.getProperty("jpackage.app-path");
    Path path1;
    String str3;
    if (!(((path1 = (Path)((System.getProperty("jpackage.app-path") != null) ? Path.of(str3 = System.getProperty("jpackage.app-path"), new String[0]) : null)) != null && Files.isRegularFile(path1, new java.nio.file.LinkOption[0]) && StringsKt.endsWith(path1.getFileName().toString(), ".exe", true)) ? 1 : 0)) {
      paramString1 = "Web-app shortcuts can be installed from the packaged AI Browser application.";
      throw new IllegalArgumentException(paramString1.toString());
    } 
    Path path2;
    Files.createDirectories(path2 = DesktopDirectories.INSTANCE.webAppShortcuts(), (FileAttribute<?>[])new FileAttribute[0]);
    Intrinsics.checkNotNullParameter(paramString2 = paramString2, "value");
    CharSequence charSequence2 = paramString2;
    Regex regex = new Regex("[^A-Za-z0-9 _.-]");
    String str4 = "_";
    char[] arrayOfChar;
    (arrayOfChar = new char[2])[0] = ' ';
    arrayOfChar[1] = '.';
    CharSequence charSequence1;
    paramString1 = (String)(StringsKt.isBlank(charSequence1 = StringsKt.take(StringsKt.trim(regex.replace(charSequence2, str4), arrayOfChar), 48)) ? "Web App" : (String)charSequence1) + "-" + (String)(StringsKt.isBlank(charSequence1 = StringsKt.take(StringsKt.trim(regex.replace(charSequence2, str4), arrayOfChar), 48)) ? "Web App" : (String)charSequence1) + ".lnk";
    Path path3;
    if (!Intrinsics.areEqual((path3 = path2.resolve(paramString1).normalize()).getParent(), path2.toAbsolutePath().normalize())) {
      charSequence1 = "Failed requirement.";
      throw new IllegalArgumentException(charSequence1.toString());
    } 
    charSequence1 = "--web-app=" + DesktopWebAppLaunch.encode(paramString3);
    String[] arrayOfString;
    (arrayOfString = new String[11])[0] = "powershell.exe";
    arrayOfString[1] = "-NoLogo";
    arrayOfString[2] = "-NoProfile";
    arrayOfString[3] = "-NonInteractive";
    arrayOfString[4] = "-ExecutionPolicy";
    arrayOfString[5] = "Bypass";
    arrayOfString[6] = "-Command";
    arrayOfString[7] = "\n            $shell = New-Object -ComObject WScript.Shell\n            $shortcut = $shell.CreateShortcut($args[0])\n            $shortcut.TargetPath = $args[1]\n            $shortcut.Arguments = $args[2]\n            $shortcut.WorkingDirectory = Split-Path $args[1]\n            $shortcut.Description = 'Open this installed web app in AI Browser'\n            $shortcut.IconLocation = $args[1] + ',0'\n            $shortcut.Save()\n        ";
    arrayOfString[8] = path3.toString();
    arrayOfString[9] = path1.toAbsolutePath().toString();
    arrayOfString[10] = (String)charSequence1;
    Process process;
    if (!(process = (new ProcessBuilder(arrayOfString)).redirectErrorStream(true).start()).waitFor(TIMEOUT.toMillis(), TimeUnit.MILLISECONDS)) {
      process.destroyForcibly();
      String str = "Windows shortcut creation timed out.";
      throw new IllegalStateException(str.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(process.getInputStream(), "getInputStream(...)");
    InputStream inputStream = process.getInputStream();
    Charset charset = Charsets.UTF_8;
    InputStreamReader inputStreamReader = new InputStreamReader(inputStream, charset);
    BufferedReader bufferedReader = new BufferedReader(inputStreamReader, 8192);
    charset = null;
    try {
      BufferedReader bufferedReader1;
      String str = TextStreamsKt.readText(bufferedReader1 = bufferedReader);
    } catch (Throwable throwable) {
      str2 = paramString1 = null;
      throw paramString1;
    } finally {
      CloseableKt.closeFinally(bufferedReader, (Throwable)str2);
    } 
    String str1 = str;
    if (!((process.exitValue() == 0 && Files.isRegularFile(path3, new java.nio.file.LinkOption[0])) ? 1 : 0)) {
      CharSequence charSequence4;
      CharSequence charSequence3 = StringsKt.isBlank(charSequence4 = StringsKt.take(str1, 200)) ? "Windows did not create the web-app shortcut." : charSequence4;
      throw new IllegalStateException(charSequence3.toString());
    } 
    return paramString1;
  }
  
  public static void remove(String paramString) {
    String str;
    Intrinsics.checkNotNullParameter(paramString, "fileName");
    if (!SHORTCUT_FILE_PATTERN.matches(paramString)) {
      paramString = "Failed requirement.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    Path path1;
    Path path2;
    if (!Intrinsics.areEqual((path1 = (path2 = DesktopDirectories.INSTANCE.webAppShortcuts().toAbsolutePath().normalize()).resolve(paramString).normalize()).getParent(), path2)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Files.deleteIfExists((Path)str);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000$\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\016\n\002\b\004\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\025\020\n\032\0020\0132\006\020\f\032\0020\013H\000¢\006\002\b\rR\026\020\004\032\n \006*\004\030\0010\0050\005X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R\016\020\t\032\0020\bX\004¢\006\002\n\000R\016\020\016\032\0020\013XT¢\006\002\n\000¨\006\017"}, d2 = {"Lcom/aibrowser/desktop/device/WindowsWebAppShortcutPublisher$Companion;", "", "<init>", "()V", "TIMEOUT", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "ID_PATTERN", "Lkotlin/text/Regex;", "SHORTCUT_FILE_PATTERN", "sanitizeName", "", "value", "sanitizeName$AI_Browser_desktop_app", "SHORTCUT_SCRIPT", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\WindowsWebAppShortcutPublisher.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */