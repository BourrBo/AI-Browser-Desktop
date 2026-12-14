package com.aibrowser.desktop.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\006\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006¨\006\007"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopPdfContextStage;", "", "<init>", "(Ljava/lang/String;I)V", "DOWNLOADING", "EXTRACTING_TEXT", "OCR", "AI Browser:desktop-app"})
public enum DesktopPdfContextStage {
  DOWNLOADING, EXTRACTING_TEXT, OCR;
  
  static {
    DesktopPdfContextStage[] arrayOfDesktopPdfContextStage;
    (arrayOfDesktopPdfContextStage = new DesktopPdfContextStage[3])[0] = DOWNLOADING;
    arrayOfDesktopPdfContextStage[1] = EXTRACTING_TEXT;
    arrayOfDesktopPdfContextStage[2] = OCR;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopPdfContextStage));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopPdfContextStage.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */