package com.aibrowser.desktop.security;

import com.aibrowser.desktop.model.DesktopAiMessage;
import com.sun.jna.platform.win32.Crypt32Util;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0000\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\n\002\020 \n\002\030\002\n\000\n\002\020\002\n\002\b\004\n\002\030\002\n\000\b\007\030\000 \0172\0020\001:\001\017B\021\022\b\b\002\020\002\032\0020\003¢\006\004\b\004\020\005J\f\020\b\032\b\022\004\022\0020\n0\tJ\024\020\013\032\0020\f2\f\020\r\032\b\022\004\022\0020\n0\tJ\006\020\016\032\0020\fR\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\006\032\0020\007X\004¢\006\002\n\000Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\000¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAiConversationStore;", "", "file", "Ljava/nio/file/Path;", "<init>", "(Ljava/nio/file/Path;)V", "json", "Lkotlinx/serialization/json/Json;", "load", "", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "save", "", "messages", "clear", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiConversationStore {
  private final Path file;
  
  private final Json json;
  
  @JvmField
  public static final int $stable = 8;
  
  private DesktopAiConversationStore(Path paramPath) {
    this.file = paramPath;
    this.json = JsonKt.Json$default$64563ca2(null, DesktopAiConversationStore::json$lambda$0, 1);
  }
  
  public final synchronized List<DesktopAiMessage> load() {
    DesktopAiConversationStore desktopAiConversationStore = this;
    try {
      List list;
      if (!Files.isRegularFile((null = desktopAiConversationStore).file, new java.nio.file.LinkOption[0]))
        return CollectionsKt.emptyList(); 
      long l = Files.size(null.file);
      if (!((1L <= l) ? ((l < 4194305L) ? 1 : 0) : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      byte[] arrayOfByte = Crypt32Util.cryptUnprotectData(Files.readAllBytes(null.file));
      try {
        Json json = null.json;
        Intrinsics.checkNotNull(arrayOfByte);
        String str = new String(arrayOfByte, Charsets.UTF_8);
        json.getSerializersModule();
        List<DesktopAiMessage> list1 = ((ConversationEnvelope)json.decodeFromString((DeserializationStrategy)ConversationEnvelope.Companion.serializer(), str)).getMessages();
        List<DesktopAiMessage> list1 = list1;
        ArrayList<long> arrayList = new ArrayList();
        Iterator<DesktopAiMessage> iterator = list1.iterator();
        while (iterator.hasNext()) {
          DesktopAiMessage desktopAiMessage;
          if (((desktopAiMessage = (DesktopAiMessage)(l = iterator.next())).getContent().length() <= 8000))
            arrayList.add(l); 
        } 
      } finally {
        Intrinsics.checkNotNull(arrayOfByte);
        ArraysKt.fill$default(arrayOfByte, (byte)0, 0, 0, 6, null);
      } 
      object2 = Result.constructor-impl(list);
    } catch (Throwable throwable) {
      object2 = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    Object object1 = object2;
    Object object2 = CollectionsKt.emptyList();
    return Result.isFailure-impl(object1) ? (List<DesktopAiMessage>)object2 : (List<DesktopAiMessage>)object1;
  }
  
  public final synchronized void save(List<DesktopAiMessage> paramList) {
    byte[] arrayOfByte2;
    Intrinsics.checkNotNullParameter(paramList, "messages");
    List<DesktopAiMessage> list1 = paramList = paramList;
    null = new ArrayList();
    Iterator<DesktopAiMessage> iterator = list1.iterator();
    while (iterator.hasNext()) {
      DesktopAiMessage desktopAiMessage1;
      DesktopAiMessage desktopAiMessage2;
      if (((desktopAiMessage2 = (DesktopAiMessage)(desktopAiMessage1 = (DesktopAiMessage)iterator.next())).getContent().length() <= 8000))
        null.add(desktopAiMessage1); 
    } 
    List list = CollectionsKt.takeLast(null, 200);
    Json json = this.json;
    ConversationEnvelope conversationEnvelope = new ConversationEnvelope(0, list, 1);
    json.getSerializersModule();
    String str = json.encodeToString((SerializationStrategy)ConversationEnvelope.Companion.serializer(), conversationEnvelope);
    Intrinsics.checkNotNullExpressionValue(str.getBytes(Charsets.UTF_8), "getBytes(...)");
    if (!(((null = str.getBytes(Charsets.UTF_8)).length <= 2097152) ? 1 : 0)) {
      String str1 = "Failed requirement.";
      throw new IllegalArgumentException(str1.toString());
    } 
    try {
      arrayOfByte2 = Crypt32Util.cryptProtectData(null);
    } finally {
      ArraysKt.fill$default(null, (byte)0, 0, 0, 6, null);
    } 
    byte[] arrayOfByte1 = arrayOfByte2;
    Files.createDirectories(this.file.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
    Path path = Files.createTempFile(this.file.getParent(), "ai-conversation-", ".tmp", (FileAttribute<?>[])new FileAttribute[0]);
    try {
      Files.write(path, arrayOfByte1, new java.nio.file.OpenOption[0]);
      try {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[2])[0] = StandardCopyOption.ATOMIC_MOVE;
        arrayOfCopyOption[1] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, this.file, arrayOfCopyOption);
      } catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
        CopyOption[] arrayOfCopyOption;
        (arrayOfCopyOption = new CopyOption[1])[0] = StandardCopyOption.REPLACE_EXISTING;
        Files.move(path, this.file, arrayOfCopyOption);
      } 
      return;
    } finally {
      Intrinsics.checkNotNull(arrayOfByte1);
      ArraysKt.fill$default(arrayOfByte1, (byte)0, 0, 0, 6, null);
      Files.deleteIfExists(path);
    } 
  }
  
  public final synchronized void clear() {
    Files.deleteIfExists(this.file);
  }
  
  public DesktopAiConversationStore() {
    this(null, 1);
  }
  
  private static final Unit json$lambda$0(JsonBuilder paramJsonBuilder) {
    Intrinsics.checkNotNullParameter(paramJsonBuilder, "$this$Json");
    paramJsonBuilder.setEncodeDefaults(true);
    return Unit.INSTANCE;
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\032\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\002\b\003\n\002\020\t\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003R\016\020\004\032\0020\005XT¢\006\002\n\000R\016\020\006\032\0020\005XT¢\006\002\n\000R\016\020\007\032\0020\005XT¢\006\002\n\000R\016\020\b\032\0020\tXT¢\006\002\n\000¨\006\n"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAiConversationStore$Companion;", "", "<init>", "()V", "MAX_MESSAGES", "", "MAX_MESSAGE_CHARACTERS", "MAX_PLAINTEXT_BYTES", "MAX_FILE_BYTES", "", "AI Browser:desktop-app"})
  private static final class Companion {
    private Companion() {}
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAiConversationStore.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */