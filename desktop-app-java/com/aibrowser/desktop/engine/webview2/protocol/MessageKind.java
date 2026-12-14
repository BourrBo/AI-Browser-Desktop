package com.aibrowser.desktop.engine.webview2.protocol;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\020\n\002\030\002\n\002\020\020\n\002\b\b\n\002\030\002\b\002\030\000 \b2\b\022\004\022\0020\0000\001:\001\bB\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007Ê\001\002\b\n¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;", "", "<init>", "(Ljava/lang/String;I)V", "REQUEST", "RESPONSE", "EVENT", "CANCEL", "Companion", "AI Browser:desktop-app", "Lkotlinx/serialization/Serializable;"})
public enum MessageKind {
  REQUEST, RESPONSE, EVENT, CANCEL;
  
  public static final Companion Companion;
  
  private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;
  
  static {
    MessageKind[] arrayOfMessageKind;
    (arrayOfMessageKind = new MessageKind[4])[0] = REQUEST;
    arrayOfMessageKind[1] = RESPONSE;
    arrayOfMessageKind[2] = EVENT;
    arrayOfMessageKind[3] = CANCEL;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfMessageKind));
    Companion = new Companion((byte)0);
    $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, () -> EnumsKt.createSimpleEnumSerializer("com.aibrowser.desktop.engine.webview2.protocol.MessageKind", (Enum[])values()));
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\026\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\004\032\b\022\004\022\0020\0060\005¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/engine/webview2/protocol/MessageKind;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public final KSerializer<MessageKind> serializer() {
      return (KSerializer<MessageKind>)MessageKind.$cachedSerializer$delegate.getValue();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\protocol\MessageKind.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */