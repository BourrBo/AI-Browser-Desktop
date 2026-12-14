package com.aibrowser.desktop.ai;

import com.aibrowser.desktop.model.DesktopAiContextKind;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000<\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\016\n\002\b\002\n\002\030\002\n\000\n\002\020\b\n\002\b\002\n\002\020\013\n\000\n\002\020\"\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J(\020\004\032\004\030\0010\0052\006\020\006\032\0020\0052\006\020\007\032\0020\b2\006\020\t\032\0020\n2\006\020\013\032\0020\005J\020\020\f\032\0020\r2\006\020\006\032\0020\005H\002R\024\020\016\032\b\022\004\022\0020\b0\017X\004¢\006\002\n\000R\016\020\020\032\0020\021X\004¢\006\002\n\000R\016\020\022\032\0020\021X\004¢\006\002\n\000R\016\020\023\032\0020\021X\004¢\006\002\n\000Ê\001\f\b\025\022\b\b\026\022\004\b\003\020\002¨\006\024"}, d2 = {"Lcom/aibrowser/desktop/ai/DesktopPdfContextAnswer;", "", "<init>", "()V", "answer", "", "input", "contextKind", "Lcom/aibrowser/desktop/model/DesktopAiContextKind;", "pageCount", "", "text", "asksAboutReadCapability", "", "PDF_CONTEXT_KINDS", "", "DOCUMENT_REFERENCE", "Lkotlin/text/Regex;", "READ_REFERENCE", "CAPABILITY_REFERENCE", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopPdfContextAnswer {
  public static final DesktopPdfContextAnswer INSTANCE = new DesktopPdfContextAnswer();
  
  private static final Set<DesktopAiContextKind> PDF_CONTEXT_KINDS;
  
  private static final Regex DOCUMENT_REFERENCE = new Regex("\\b(pdf|rdf|document|file)\\b");
  
  private static final Regex READ_REFERENCE = new Regex("\\b(read|loaded|see|access)\\b");
  
  private static final Regex CAPABILITY_REFERENCE = new Regex("\\b(can|could|what|able|did|do)\\b");
  
  public final String answer(String paramString1, DesktopAiContextKind paramDesktopAiContextKind, int paramInt, String paramString2) {
    Intrinsics.checkNotNullParameter(paramString1, "input");
    Intrinsics.checkNotNullParameter(paramDesktopAiContextKind, "contextKind");
    Intrinsics.checkNotNullParameter(paramString2, "text");
    if (!PDF_CONTEXT_KINDS.contains(paramDesktopAiContextKind) || paramInt <= 0 || StringsKt.isBlank(paramString2))
      return null; 
    Intrinsics.checkNotNullExpressionValue(paramString1.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    paramString1 = paramString1 = paramString1.toLowerCase(Locale.ROOT);
    boolean bool2 = DOCUMENT_REFERENCE.containsMatchIn(paramString1);
    boolean bool3 = READ_REFERENCE.containsMatchIn(paramString1);
    boolean bool1 = CAPABILITY_REFERENCE.containsMatchIn(paramString1);
    if (!((bool2 && bool3 && bool1) ? 1 : 0))
      return null; 
    String str1 = (paramInt == 1) ? "1 page" : ("" + paramInt + " pages");
    String str3 = NumberFormat.getIntegerInstance(Locale.US).format(Integer.valueOf(paramString2.length()));
    String str2;
    return "Yes. I loaded " + (str2 = (paramDesktopAiContextKind == DesktopAiContextKind.PDF_OCR) ? "locally recognized PDF OCR text" : "extracted PDF text") + " from " + str1 + " (" + str3 + " readable characters). I can answer questions grounded in that text; ask about a topic, name, number, or page for the best result.";
  }
  
  static {
    DesktopAiContextKind[] arrayOfDesktopAiContextKind;
    (arrayOfDesktopAiContextKind = new DesktopAiContextKind[2])[0] = DesktopAiContextKind.PDF_TEXT;
    arrayOfDesktopAiContextKind[1] = DesktopAiContextKind.PDF_OCR;
    PDF_CONTEXT_KINDS = SetsKt.setOf((Object[])arrayOfDesktopAiContextKind);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\ai\DesktopPdfContextAnswer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */