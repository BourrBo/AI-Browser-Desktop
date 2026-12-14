package com.aibrowser.desktop.engine.webview2;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000\032\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\b\n\002\b\004\032\f\020\000\032\0020\001*\0020\002H\000\032(\020\003\032\0020\0042\006\020\005\032\0020\0062\006\020\007\032\0020\0062\006\020\b\032\0020\0062\006\020\t\032\0020\006H\002¨\006\n"}, d2 = {"toProtocolRequest", "Lcom/aibrowser/desktop/engine/webview2/SurfaceProtocolRequest;", "Lcom/aibrowser/desktop/engine/webview2/SurfaceCommand;", "boundsPayload", "Lkotlinx/serialization/json/JsonObject;", "x", "", "y", "width", "height", "AI Browser:desktop-app"})
public final class WebView2SurfacePeerKt {
  public static final SurfaceProtocolRequest toProtocolRequest(SurfaceCommand paramSurfaceCommand) {
    JsonObject jsonObject2;
    int i;
    JsonObject jsonObject1;
    String str2;
    int j;
    String str1;
    Intrinsics.checkNotNullParameter(paramSurfaceCommand, "<this>");
    SurfaceCommand surfaceCommand;
    if (surfaceCommand = paramSurfaceCommand instanceof SurfaceCommand.Attach) {
      JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
      JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
      String str5 = ((SurfaceCommand.Attach)paramSurfaceCommand).getSessionId();
      String str4 = "attach-surface";
      JsonElementBuildersKt.put(jsonObjectBuilder2, "hwnd", Long.valueOf(((SurfaceCommand.Attach)paramSurfaceCommand).getHwnd()));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "x", Integer.valueOf(((SurfaceCommand.Attach)paramSurfaceCommand).getX()));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "y", Integer.valueOf(((SurfaceCommand.Attach)paramSurfaceCommand).getY()));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "width", Integer.valueOf(((SurfaceCommand.Attach)paramSurfaceCommand).getWidth()));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "height", Integer.valueOf(((SurfaceCommand.Attach)paramSurfaceCommand).getHeight()));
      jsonObject2 = jsonObjectBuilder1.build();
      str2 = str5;
      String str3 = str4;
      return new SurfaceProtocolRequest(str3, str2, jsonObject2);
    } 
    if (str2 instanceof SurfaceCommand.Bounds) {
      int m = ((SurfaceCommand.Bounds)jsonObject2).getHeight();
      int k = ((SurfaceCommand.Bounds)jsonObject2).getWidth();
      j = ((SurfaceCommand.Bounds)jsonObject2).getY();
      i = ((SurfaceCommand.Bounds)jsonObject2).getX();
      JsonObjectBuilder jsonObjectBuilder1;
      JsonObjectBuilder jsonObjectBuilder2;
      JsonElementBuildersKt.put(jsonObjectBuilder2 = jsonObjectBuilder1 = new JsonObjectBuilder(), "x", Integer.valueOf(i));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "y", Integer.valueOf(j));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "width", Integer.valueOf(k));
      JsonElementBuildersKt.put(jsonObjectBuilder2, "height", Integer.valueOf(m));
      return new SurfaceProtocolRequest("surface-bounds", ((SurfaceCommand.Bounds)jsonObject2).getSessionId(), jsonObjectBuilder1.build());
    } 
    if (j instanceof SurfaceCommand.Visible) {
      JsonObjectBuilder jsonObjectBuilder1 = new JsonObjectBuilder();
      JsonObjectBuilder jsonObjectBuilder2 = jsonObjectBuilder1;
      String str5 = ((SurfaceCommand.Visible)i).getSessionId();
      String str4 = "surface-visible";
      JsonElementBuildersKt.put(jsonObjectBuilder2, "visible", Boolean.valueOf(((SurfaceCommand.Visible)i).getVisible()));
      jsonObject1 = jsonObjectBuilder1.build();
      str1 = str5;
      String str3 = str4;
      return new SurfaceProtocolRequest(str3, str1, jsonObject1);
    } 
    if (str1 instanceof SurfaceCommand.Focus) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      String str5 = ((SurfaceCommand.Focus)jsonObject1).getSessionId();
      String str4 = "surface-focus";
      jsonObject1 = jsonObjectBuilder.build();
      str1 = str5;
      String str3 = str4;
      return new SurfaceProtocolRequest(str3, str1, jsonObject1);
    } 
    if (str1 instanceof SurfaceCommand.Destroy) {
      JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
      String str6 = ((SurfaceCommand.Destroy)jsonObject1).getSessionId();
      String str5 = "destroy-surface";
      jsonObject1 = jsonObjectBuilder.build();
      String str3 = str6;
      String str4 = str5;
      return new SurfaceProtocolRequest(str4, str3, jsonObject1);
    } 
    throw new NoWhenBranchMatchedException();
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WebView2SurfacePeerKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */