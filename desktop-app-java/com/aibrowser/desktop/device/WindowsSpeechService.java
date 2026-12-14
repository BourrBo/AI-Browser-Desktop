package com.aibrowser.desktop.device;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.time.Duration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\020 \n\002\020\016\n\002\030\002\n\002\b\005\n\002\020\013\n\002\b\002\n\002\020#\n\002\030\002\n\000\n\002\020\002\n\002\b\t\n\002\030\002\n\002\b\002\n\002\030\002\n\000\b\007\030\000 \0352\0020\001:\001\035B#\b\000\022\030\020\002\032\024\022\n\022\b\022\004\022\0020\0050\004\022\004\022\0020\0060\003¢\006\004\b\007\020\bB\t\b\026¢\006\004\b\007\020\tJ\016\020\021\032\0020\0222\006\020\013\032\0020\fJ\020\020\023\032\0020\0222\006\020\024\032\0020\006H\002J\006\020\025\032\0020\005J\016\020\026\032\0020\0222\006\020\027\032\0020\005J(\020\030\032\0020\0052\006\020\031\032\0020\0052\016\b\002\020\032\032\b\022\004\022\0020\0050\0042\006\020\033\032\0020\034H\002R \020\002\032\024\022\n\022\b\022\004\022\0020\0050\004\022\004\022\0020\0060\003X\004¢\006\002\n\000R\016\020\n\032\0020\001X\004¢\006\002\n\000R\016\020\013\032\0020\fX\016¢\006\002\n\000R\016\020\r\032\0020\fX\016¢\006\002\n\000R\032\020\016\032\016\022\n\022\b\022\004\022\0020\0060\0200\017X\004¢\006\002\n\000Ê\001\f\b\037\022\b\b \022\004\b\003\020\000¨\006\036"}, d2 = {"Lcom/aibrowser/desktop/device/WindowsSpeechService;", "", "start", "Lkotlin/Function1;", "", "", "Ljava/lang/Process;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "()V", "monitor", "shielded", "", "terminationFailed", "children", "", "Ljava/util/concurrent/CompletableFuture;", "setPrivacyShielded", "", "terminate", "process", "recognize", "speak", "text", "runPowerShell", "script", "arguments", "timeout", "Ljava/time/Duration;", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsSpeechService {
  private final Function1<List<String>, Process> start;
  
  private final Object monitor;
  
  private boolean shielded;
  
  private boolean terminationFailed;
  
  private final Set<CompletableFuture<Process>> children;
  
  private WindowsSpeechService(Function1<? super List<String>, ? extends Process> paramFunction1) {
    this.start = (Function1)paramFunction1;
    this.monitor = new Object();
    this.children = new LinkedHashSet<>();
  }
  
  public WindowsSpeechService() {
    this(WindowsSpeechService::_init_$lambda$0);
  }
  
  public final void setPrivacyShielded(boolean paramBoolean) {
    synchronized (this.monitor) {
      if (!((paramBoolean || !this.terminationFailed) ? 1 : 0)) {
        String str = "Speech privacy termination was not acknowledged.";
        throw new IllegalStateException(str.toString());
      } 
      this.shielded = paramBoolean;
      List list = paramBoolean ? CollectionsKt.toList(this.children) : CollectionsKt.emptyList();
    } 
    null = list;
    synchronized (this.monitor) {
      boolean bool1 = this.terminationFailed;
    } 
    boolean bool = bool1;
    Iterable<?> iterable;
    Iterator<?> iterator = (iterable = (Iterable)paramBoolean).iterator();
    while (iterator.hasNext()) {
      null = (CompletableFuture)(paramBoolean = iterator.next());
      null = this;
      try {
        Intrinsics.checkNotNullExpressionValue(null.get(250L, TimeUnit.MILLISECONDS), "get(...)");
        (null = null).terminate((Process)null.get(250L, TimeUnit.MILLISECONDS));
        Object object = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        null = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.isFailure-impl(null)) {
        bool = true;
        continue;
      } 
      synchronized (this.monitor) {
        this.children.remove(null);
      } 
    } 
    if (bool)
      synchronized (this.monitor) {
        this.terminationFailed = true;
      }  
    if (!(!bool ? 1 : 0)) {
      String str = "Speech privacy termination was not acknowledged.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  private final void terminate(Process paramProcess) {
    if (!paramProcess.isAlive())
      return; 
    boolean bool = Thread.interrupted();
    try {
      WindowsSpeechService windowsSpeechService = this;
      try {
        paramProcess.destroy();
        object = Result.constructor-impl(Boolean.valueOf(paramProcess.waitFor(100L, TimeUnit.MILLISECONDS)));
      } catch (Throwable throwable1) {
        object = Result.constructor-impl(ResultKt.createFailure(throwable1));
      } 
      Object object;
      Throwable throwable;
      if (throwable = Result.exceptionOrNull-impl(object = object) instanceof InterruptedException)
        bool = true; 
      if (throwable != null && !(throwable instanceof Exception))
        throw throwable; 
      object = object;
      Boolean bool2 = Boolean.FALSE;
      boolean bool1;
      if (!(bool1 = ((Boolean)(Result.isFailure-impl(object) ? bool2 : (Boolean)object)).booleanValue()) || paramProcess.isAlive()) {
        paramProcess.destroyForcibly();
        if (!paramProcess.waitFor(400L, TimeUnit.MILLISECONDS)) {
          String str = "Speech privacy termination was not acknowledged.";
          throw new IllegalStateException(str.toString());
        } 
      } 
      if (!(!paramProcess.isAlive() ? 1 : 0)) {
        String str = "Speech privacy termination was not acknowledged.";
        throw new IllegalStateException(str.toString());
      } 
      return;
    } finally {
      if (bool)
        Thread.currentThread().interrupt(); 
    } 
  }
  
  public final String recognize() {
    Intrinsics.checkNotNullExpressionValue(Duration.ofSeconds(20L), "ofSeconds(...)");
    byte b = 2;
    Duration duration = Duration.ofSeconds(20L);
    List<String> list = null;
    String str2 = "\n            Add-Type -AssemblyName System.Speech\n            $recognizer = New-Object System.Speech.Recognition.SpeechRecognitionEngine\n            $recognizer.LoadGrammar((New-Object System.Speech.Recognition.DictationGrammar))\n            $recognizer.SetInputToDefaultAudioDevice()\n            $result = $recognizer.Recognize([TimeSpan]::FromSeconds(12))\n            if ($null -eq $result) { exit 2 }\n            [Console]::OutputEncoding = [Text.Encoding]::UTF8\n            Write-Output $result.Text\n        ";
    WindowsSpeechService windowsSpeechService = this;
    list = CollectionsKt.emptyList();
    String str1;
    return StringsKt.take(StringsKt.trim(str1 = windowsSpeechService.runPowerShell(str2, list, duration)).toString(), 2000);
  }
  
  public final void speak(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "text");
    if (!(!StringsKt.isBlank(paramString = StringsKt.take(paramString, 40000)) ? 1 : 0)) {
      paramString = "Failed requirement.";
      throw new IllegalArgumentException(paramString.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(Duration.ofMinutes(3L), "ofMinutes(...)");
    runPowerShell("\n            Add-Type -AssemblyName System.Speech\n            $voice = New-Object System.Speech.Synthesis.SpeechSynthesizer\n            $voice.Speak($args[0])\n        ", CollectionsKt.listOf(paramString), Duration.ofMinutes(3L));
  }
  
  private final String runPowerShell(String paramString, List<String> paramList, Duration paramDuration) {
    String[] arrayOfString;
    (arrayOfString = new String[8])[0] = "powershell.exe";
    arrayOfString[1] = "-NoLogo";
    arrayOfString[2] = "-NoProfile";
    arrayOfString[3] = "-NonInteractive";
    arrayOfString[4] = "-ExecutionPolicy";
    arrayOfString[5] = "Bypass";
    arrayOfString[6] = "-Command";
    arrayOfString[7] = paramString;
    List<String> list2;
    Object object;
    (object = list2 = CollectionsKt.mutableListOf((Object[])arrayOfString)).addAll(paramList);
    List<String> list1 = list2;
    CompletableFuture<Process> completableFuture = new CompletableFuture();
    synchronized (this.monitor) {
      if (!((!this.shielded && !this.terminationFailed) ? 1 : 0)) {
        String str = "Speech is unavailable while the browser is shielded.";
        throw new IllegalStateException(str.toString());
      } 
      this.children.add(completableFuture);
    } 
    object = null;
    boolean bool = false;
    try {
      Object object2;
      Object object3;
      WindowsSpeechService windowsSpeechService1 = this;
      try {
        WindowsSpeechService windowsSpeechService3 = windowsSpeechService1;
        WindowsSpeechService windowsSpeechService4 = windowsSpeechService3;
        try {
          object4 = Result.constructor-impl((windowsSpeechService1 = windowsSpeechService4).start.invoke(list1));
        } catch (Throwable throwable1) {
          object4 = Result.constructor-impl(ResultKt.createFailure(throwable1));
        } 
        Throwable throwable;
        if (throwable = Result.exceptionOrNull-impl(null = object4) instanceof Exception)
          completableFuture.completeExceptionally(throwable); 
        ResultKt.throwOnFailure(null = null);
        Object object4 = null;
        completableFuture.complete(object4);
        synchronized (windowsSpeechService3.monitor) {
          boolean bool2 = windowsSpeechService3.shielded;
        } 
        if (bool2)
          windowsSpeechService3.terminate((Process)object4); 
        if (!object4.waitFor(paramDuration.toMillis(), TimeUnit.MILLISECONDS)) {
          String str1 = "Windows speech operation timed out.";
          throw new IllegalStateException(str1.toString());
        } 
        Intrinsics.checkNotNullExpressionValue(object4.getInputStream(), "getInputStream(...)");
        InputStream inputStream = object4.getInputStream();
        Charset charset = Charsets.UTF_8;
        null = new InputStreamReader(inputStream, charset);
        BufferedReader bufferedReader = new BufferedReader(null, 8192);
        charset = null;
        try {
          BufferedReader bufferedReader1;
          String str1 = TextStreamsKt.readText(bufferedReader1 = bufferedReader);
        } catch (Throwable throwable1) {
          object3 = null = null;
          throw null;
        } finally {
          CloseableKt.closeFinally(bufferedReader, (Throwable)object3);
        } 
        String str = str1;
        if (!((object4.exitValue() == 0) ? 1 : 0)) {
          String str1 = StringsKt.isBlank(str = StringsKt.take(str, 300)) ? "Windows speech service failed." : str;
          throw new IllegalStateException(str1.toString());
        } 
        object2 = Result.constructor-impl(str);
      } catch (Throwable throwable) {
        object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      if (Result.exceptionOrNull-impl(null = object2) instanceof InterruptedException)
        bool = true; 
      Object object1;
      ResultKt.throwOnFailure(object1 = null);
      return (String)object1;
    } finally {
      Object object1;
      null = (Process)object;
      WindowsSpeechService windowsSpeechService = this;
      try {
        WindowsSpeechService windowsSpeechService1;
        (windowsSpeechService1 = windowsSpeechService).terminate(null);
        object1 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
        object1 = Result.constructor-impl(ResultKt.createFailure(throwable));
      } 
      (Process)object;
      boolean bool1 = ((Process)object != null) ? Result.isSuccess-impl(object1) : true;
      synchronized (this.monitor) {
        if (bool1) {
          this.children.remove(completableFuture);
        } else {
          this.terminationFailed = true;
          this.shielded = true;
        } 
      } 
      if (bool)
        Thread.currentThread().interrupt(); 
    } 
  }
  
  private static final Process _init_$lambda$0(List<String> paramList) {
    Intrinsics.checkNotNullParameter(paramList, "it");
    Intrinsics.checkNotNullExpressionValue((new ProcessBuilder(paramList)).redirectErrorStream(true).start(), "start(...)");
    return (new ProcessBuilder(paramList)).redirectErrorStream(true).start();
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\002\n\002\020\016\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\bXT¢\006\002\n\000R\016\020\t\032\0020\bXT¢\006\002\n\000¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/device/WindowsSpeechService$Companion;", "", "<init>", "()V", "MAX_RECOGNIZED_CHARACTERS", "", "MAX_SPEECH_CHARACTERS", "RECOGNIZE_SCRIPT", "", "SPEAK_SCRIPT", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\device\WindowsSpeechService.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */