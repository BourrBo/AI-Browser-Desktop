package com.aibrowser.desktop.security;

import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\002\n\000\b\002\030\0002\0020\001B\007¢\006\004\b\002\020\003J\006\020\004\032\0020\005¨\006\006"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopAppLockStore$WipingOutputStream;", "Ljava/io/ByteArrayOutputStream;", "<init>", "()V", "wipe", "", "AI Browser:desktop-app"})
final class WipingOutputStream extends ByteArrayOutputStream {
  public WipingOutputStream() {
    super(65536);
  }
  
  public final void wipe() {
    Intrinsics.checkNotNullExpressionValue(this.buf, "buf");
    ArraysKt.fill$default(this.buf, (byte)0, 0, 0, 6, null);
    reset();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopAppLockStore$WipingOutputStream.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */