package com.aibrowser.desktop.engine;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\f\n\002\020\b\n\000\n\002\020\016\n\002\b\002\n\002\030\002\n\000\b\b\030\0002\0020\001:\001\025B\027\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005¢\006\004\b\006\020\007J\t\020\f\032\0020\003HÆ\003J\t\020\r\032\0020\005HÆ\003J\035\020\016\032\0020\0002\b\b\002\020\002\032\0020\0032\b\b\002\020\004\032\0020\005HÆ\001J\024\020\017\032\0020\0052\b\020\020\032\004\030\0010\001HÖ\004J\n\020\021\032\0020\022HÖ\004J\n\020\023\032\0020\024HÖ\004R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\b\020\tR\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\n\020\013Ê\001\f\b\027\022\b\b\030\022\004\b\003\020\002¨\006\026"}, d2 = {"Lcom/aibrowser/desktop/engine/DesktopRendererFailure;", "", "category", "Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;", "recoverable", "", "<init>", "(Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;Z)V", "getCategory", "()Lcom/aibrowser/desktop/engine/DesktopRendererFailure$Category;", "getRecoverable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Category", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopRendererFailure {
  private final Category category;
  
  private final boolean recoverable;
  
  public DesktopRendererFailure(Category paramCategory, boolean paramBoolean) {
    this.category = paramCategory;
    this.recoverable = paramBoolean;
  }
  
  public final Category getCategory() {
    return this.category;
  }
  
  public final boolean getRecoverable() {
    return this.recoverable;
  }
  
  public final String toString() {
    return "DesktopRendererFailure(category=" + this.category + ", recoverable=" + this.recoverable + ")";
  }
  
  public final int hashCode() {
    int i;
    return i = (i = this.category.hashCode()) * 31 + Boolean.hashCode(this.recoverable);
  }
  
  public final boolean equals(Object paramObject) {
    if (this == paramObject)
      return true; 
    if (!(paramObject instanceof DesktopRendererFailure))
      return false; 
    paramObject = paramObject;
    return (this.category != ((DesktopRendererFailure)paramObject).category) ? false : (!(this.recoverable != ((DesktopRendererFailure)paramObject).recoverable));
  }
  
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
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DesktopRendererFailure.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */