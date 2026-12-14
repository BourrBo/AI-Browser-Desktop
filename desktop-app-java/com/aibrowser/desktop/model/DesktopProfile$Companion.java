package com.aibrowser.desktop.model;

import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\034\n\002\030\002\n\002\020\000\n\002\b\003\n\002\020\b\n\000\n\002\030\002\n\002\030\002\n\000\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\f\020\006\032\b\022\004\022\0020\b0\007R\016\020\004\032\0020\005XT¢\006\002\n\000¨\006\t"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopProfile$Companion;", "", "<init>", "()V", "CURRENT_SCHEMA_VERSION", "", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/aibrowser/desktop/model/DesktopProfile;", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public final KSerializer<DesktopProfile> serializer() {
    return (KSerializer<DesktopProfile>)DesktopProfile.$serializer.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopProfile$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */