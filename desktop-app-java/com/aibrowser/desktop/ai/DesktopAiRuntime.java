package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000.\n\002\030\002\n\002\030\002\n\002\030\002\n\000\n\002\020\002\n\002\b\002\n\002\030\002\n\002\020\016\n\002\b\002\n\002\020 \n\002\030\002\n\002\b\002\bf\030\0002\0060\001j\002`\002J\016\020\003\032\0020\004H¦@¢\006\002\020\005J,\020\006\032\b\022\004\022\0020\b0\0072\006\020\t\032\0020\b2\f\020\n\032\b\022\004\022\0020\f0\0132\006\020\r\032\0020\bH&¨\006\016À\006\003"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopAiRuntime;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "prepare", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stream", "Lkotlinx/coroutines/flow/Flow;", "", "systemInstruction", "history", "", "Lcom/aibrowser/desktop/model/DesktopAiMessage;", "prompt", "AI Browser:desktop-app"})
public interface DesktopAiRuntime extends AutoCloseable {
  Object prepare(Continuation<? super Unit> paramContinuation);
  
  Flow<String> stream(String paramString1, List<DesktopAiMessage> paramList, String paramString2);
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiRuntime.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */