package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiMessage;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000&\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020 \n\002\030\002\n\002\b\002\n\002\020\b\n\002\b\003\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\032\020\004\032\b\022\004\022\0020\0060\0052\f\020\007\032\b\022\004\022\0020\0060\005R\016\020\b\032\0020\tXT¢\006\002\n\000R\016\020\n\032\0020\tXT¢\006\002\n\000R\016\020\013\032\0020\tXT¢\006\002\n\000Ê\001\f\b\r\022\b\b\016\022\004\b\003\020\002¨\006\f"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopAiRequestBudget;", "", "<init>", "()V", "history", "", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "messages", "MAX_HISTORY_MESSAGES", "", "MAX_HISTORY_CHARACTERS", "MAX_MESSAGE_CHARACTERS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiRequestBudget {
  public static final DesktopAiRequestBudget INSTANCE = new DesktopAiRequestBudget();
  
  public static List<DesktopAiMessage> history(List<DesktopAiMessage> paramList) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'messages'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: sipush #600
    //   9: istore_1
    //   10: aload_0
    //   11: invokestatic asReversed : (Ljava/util/List;)Ljava/util/List;
    //   14: checkcast java/lang/Iterable
    //   17: iconst_2
    //   18: invokestatic take : (Ljava/lang/Iterable;I)Ljava/util/List;
    //   21: checkcast java/lang/Iterable
    //   24: dup
    //   25: astore_0
    //   26: astore_0
    //   27: new java/util/ArrayList
    //   30: dup
    //   31: invokespecial <init> : ()V
    //   34: checkcast java/util/Collection
    //   37: astore_2
    //   38: aload_0
    //   39: dup
    //   40: astore_0
    //   41: invokeinterface iterator : ()Ljava/util/Iterator;
    //   46: astore_0
    //   47: aload_0
    //   48: invokeinterface hasNext : ()Z
    //   53: ifeq -> 165
    //   56: aload_0
    //   57: invokeinterface next : ()Ljava/lang/Object;
    //   62: dup
    //   63: astore_3
    //   64: dup
    //   65: astore_3
    //   66: checkcast com/aibrowser/desktop/model/DesktopAiMessage
    //   69: astore_3
    //   70: iload_1
    //   71: ifle -> 144
    //   74: aload_3
    //   75: invokevirtual getContent : ()Ljava/lang/String;
    //   78: checkcast java/lang/CharSequence
    //   81: invokestatic trim : (Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    //   84: invokevirtual toString : ()Ljava/lang/String;
    //   87: sipush #300
    //   90: iload_1
    //   91: invokestatic min : (II)I
    //   94: invokestatic take : (Ljava/lang/String;I)Ljava/lang/String;
    //   97: astore #4
    //   99: iload_1
    //   100: aload #4
    //   102: invokevirtual length : ()I
    //   105: isub
    //   106: istore_1
    //   107: aload_3
    //   108: aconst_null
    //   109: aconst_null
    //   110: aload #4
    //   112: lconst_0
    //   113: bipush #11
    //   115: invokestatic copy$default$1cbf09ff : (Lcom/aibrowser/desktop/model/DesktopAiMessage;Ljava/lang/String;Lcom/aibrowser/desktop/model/DesktopAiRole;Ljava/lang/String;JI)Lcom/aibrowser/desktop/model/DesktopAiMessage;
    //   118: astore_3
    //   119: aload #4
    //   121: checkcast java/lang/CharSequence
    //   124: invokeinterface length : ()I
    //   129: ifle -> 136
    //   132: iconst_1
    //   133: goto -> 137
    //   136: iconst_0
    //   137: ifeq -> 144
    //   140: aload_3
    //   141: goto -> 145
    //   144: aconst_null
    //   145: dup
    //   146: ifnull -> 161
    //   149: astore_3
    //   150: aload_2
    //   151: aload_3
    //   152: invokeinterface add : (Ljava/lang/Object;)Z
    //   157: pop
    //   158: goto -> 47
    //   161: pop
    //   162: goto -> 47
    //   165: aload_2
    //   166: checkcast java/util/List
    //   169: invokestatic asReversed : (Ljava/util/List;)Ljava/util/List;
    //   172: areturn
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiRequestBudget.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */