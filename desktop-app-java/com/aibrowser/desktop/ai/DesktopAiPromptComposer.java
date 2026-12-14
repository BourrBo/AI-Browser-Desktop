package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiContextKind;
import com.aibrowser.desktop.model.DesktopAiOperation;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0004\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\000\n\002\030\002\n\002\b\006\n\002\030\002\n\000\n\002\020\b\n\000\n\002\020\"\n\002\b\005\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\016\020\004\032\0020\0052\006\020\006\032\0020\007J:\020\b\032\0020\0052\006\020\t\032\0020\0052\006\020\n\032\0020\0052\006\020\013\032\0020\0052\006\020\f\032\0020\0052\b\b\002\020\r\032\0020\0162\b\b\002\020\017\032\0020\020R\024\020\021\032\b\022\004\022\0020\0160\022X\004¢\006\002\n\000R\016\020\023\032\0020\020XT¢\006\002\n\000R\016\020\024\032\0020\020XT¢\006\002\n\000R\016\020\025\032\0020\020XT¢\006\002\n\000R\016\020\026\032\0020\020XT¢\006\002\n\000Ê\001\f\b\030\022\b\b\031\022\004\b\003\020\002¨\006\027"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopAiPromptComposer;", "", "<init>", "()V", "systemInstruction", "", "operation", "Lcom/aibrowser/desktop/model/DesktopAiOperation;", "prompt", "input", "title", "url", "pageText", "contextKind", "Lcom/aibrowser/desktop/model/DesktopAiContextKind;", "pageCount", "", "PDF_CONTEXT_KINDS", "", "MAX_CONTEXT_CHARACTERS", "MAX_INPUT_CHARACTERS", "MAX_TITLE_CHARACTERS", "MAX_URL_CHARACTERS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopAiPromptComposer {
  public static final DesktopAiPromptComposer INSTANCE = new DesktopAiPromptComposer();
  
  private static final Set<DesktopAiContextKind> PDF_CONTEXT_KINDS;
  
  public static String systemInstruction(DesktopAiOperation paramDesktopAiOperation) {
    Intrinsics.checkNotNullParameter(paramDesktopAiOperation, "operation");
    switch (WhenMappings.$EnumSwitchMapping$0[paramDesktopAiOperation.ordinal()]) {
      case 1:
      
      case 2:
      
      case 3:
      
      case 4:
      
      case 5:
      
      case 6:
      
      case 7:
      
      case 8:
      
      case 9:
      
      case 10:
      
      case 11:
      
      case 12:
      
      case 13:
      
      case 14:
      
      case 15:
      
      case 16:
      
      case 17:
      
      case 18:
      
      case 19:
      
      case 20:
      
      case 21:
      
      case 22:
      
      case 23:
      
      case 24:
      
      case 25:
      
    } 
    throw new NoWhenBranchMatchedException();
  }
  
  public static String prompt(String paramString1, String paramString2, String paramString3, String paramString4, DesktopAiContextKind paramDesktopAiContextKind, int paramInt) {
    Intrinsics.checkNotNullParameter(paramString1, "input");
    Intrinsics.checkNotNullParameter(paramString2, "title");
    Intrinsics.checkNotNullParameter(paramString3, "url");
    Intrinsics.checkNotNullParameter(paramString4, "pageText");
    Intrinsics.checkNotNullParameter(paramDesktopAiContextKind, "contextKind");
    StringBuilder stringBuilder1 = new StringBuilder();
    StringBuilder stringBuilder2 = stringBuilder1;
    if (!StringsKt.isBlank(paramString4)) {
      String str = PDF_CONTEXT_KINDS.contains(paramDesktopAiContextKind) ? DesktopAiContextSelector.INSTANCE.select(paramString4, paramString1, 1600) : DesktopAiContextSelector.INSTANCE.selectWebPage(paramString4, paramString1, 1600);
      stringBuilder2.append("USER-SHARED PAGE CONTEXT\nTitle: ").append(StringsKt.take(paramString2, 160));
      stringBuilder2.append("\nSource: ").append(StringsKt.take(paramString3, 400));
      if (PDF_CONTEXT_KINDS.contains(paramDesktopAiContextKind)) {
        stringBuilder2.append("\nContext type: ").append((paramDesktopAiContextKind == DesktopAiContextKind.PDF_OCR) ? "PDF OCR" : "PDF text");
        stringBuilder2.append("\nDocument pages: ").append(paramInt);
        stringBuilder2.append("\nReadable characters: ").append(paramString4.length());
      } 
      stringBuilder2.append("\nContent:\n").append(str);
      stringBuilder2.append("\nEND PAGE CONTEXT\n\n");
    } 
    stringBuilder2.append("USER REQUEST:\n").append(StringsKt.take(StringsKt.trim(paramString1).toString(), 400));
    return stringBuilder1.toString();
  }
  
  static {
    DesktopAiContextKind[] arrayOfDesktopAiContextKind;
    (arrayOfDesktopAiContextKind = new DesktopAiContextKind[2])[0] = DesktopAiContextKind.PDF_TEXT;
    arrayOfDesktopAiContextKind[1] = DesktopAiContextKind.PDF_OCR;
    PDF_CONTEXT_KINDS = SetsKt.setOf((Object[])arrayOfDesktopAiContextKind);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopAiPromptComposer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */