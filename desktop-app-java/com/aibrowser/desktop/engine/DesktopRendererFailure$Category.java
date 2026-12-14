package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\f\n\002\030\002\n\002\020\020\n\002\b\b\b\002\030\0002\b\022\004\022\0020\0000\001B\t\b\002¢\006\004\b\002\020\003j\002\b\004j\002\b\005j\002\b\006j\002\b\007j\002\b\b¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;", "", "<init>", "(Ljava/lang/String;I)V", "RENDERER_EXITED", "HELPER_EXITED", "RUNTIME_MISSING", "RUNTIME_DAMAGED", "PROTOCOL_MISMATCH", "AI Browser:desktop-app"})
public enum Category {
  RENDERER_EXITED, HELPER_EXITED, RUNTIME_MISSING, RUNTIME_DAMAGED, PROTOCOL_MISMATCH;
  
  static {
    Category[] arrayOfCategory;
    (arrayOfCategory = new Category[5])[0] = RENDERER_EXITED;
    arrayOfCategory[1] = HELPER_EXITED;
    arrayOfCategory[2] = RUNTIME_MISSING;
    arrayOfCategory[3] = RUNTIME_DAMAGED;
    arrayOfCategory[4] = PROTOCOL_MISMATCH;
    EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfCategory));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRendererFailure$Category.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */