package com.aibrowser.desktop.security;

import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.DesktopEdition;
import com.aibrowser.desktop.storage.DesktopDirectories;
import com.sun.jna.platform.win32.Guid;
import com.sun.jna.platform.win32.KnownFolders;
import com.sun.jna.platform.win32.Ole32;
import com.sun.jna.platform.win32.Shell32;
import com.sun.jna.platform.win32.ShlObj;
import com.sun.jna.platform.win32.W32Errors;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.PointerByReference;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\020\002\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J7\020\004\032\0020\0052\034\020\006\032\030\b\001\022\n\022\b\022\004\022\0020\t0\b\022\006\022\004\030\0010\0010\0072\f\020\n\032\b\022\004\022\0020\f0\013¢\006\002\020\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$Companion;", "", "<init>", "()V", "windows", "Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;", "closeAndJoin", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "requestExit", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;", "AI Browser:desktop-app"})
public final class Companion {
  private Companion() {}
  
  public static DesktopBrowserDataResetter windows(Function1<? super Continuation<? super Boolean>, ? extends Object> paramFunction1, Function0<Unit> paramFunction0) {
    Intrinsics.checkNotNullParameter(paramFunction1, "closeAndJoin");
    Intrinsics.checkNotNullParameter(paramFunction0, "requestExit");
    Intrinsics.checkNotNullExpressionValue(System.getProperty("os.name"), "getProperty(...)");
    if (!StringsKt.startsWith(System.getProperty("os.name"), "Windows", true))
      throw new IllegalStateException("Check failed."); 
    Guid.GUID gUID = KnownFolders.FOLDERID_LocalAppData;
    int i = ShlObj.KNOWN_FOLDER_FLAG.NONE.getFlag();
    PointerByReference pointerByReference = new PointerByReference();
    WinNT.HRESULT hRESULT;
    if (!W32Errors.SUCCEEDED((hRESULT = Shell32.INSTANCE.SHGetKnownFolderPath(gUID, i, null, pointerByReference)).intValue()))
      throw new Win32Exception(hRESULT); 
    String str = pointerByReference.getValue().getWideString(0L);
    Ole32.INSTANCE.CoTaskMemFree(pointerByReference.getValue());
    Path path1 = Path.of(str, new String[0]).toAbsolutePath().normalize();
    if (System.getenv("LOCALAPPDATA") == null) {
      System.getenv("LOCALAPPDATA");
      String str1 = "Required value was null.";
      throw new IllegalArgumentException(str1.toString());
    } 
    Path path2;
    if (!(((path2 = Path.of(System.getenv("LOCALAPPDATA"), new String[0])).isAbsolute() && Intrinsics.areEqual(path2.normalize(), path1)) ? 1 : 0)) {
      String str1 = "Failed requirement.";
      throw new IllegalArgumentException(str1.toString());
    } 
    if (System.getProperty("compose.application.resources.dir") == null)
      System.getProperty("compose.application.resources.dir"); 
    path2 = Path.of(System.getProperty("user.dir"), new String[0]);
    BrowserEdition browserEdition = DesktopEdition.getCurrent();
    Iterable<BrowserEdition> iterable2 = (Iterable)BrowserEdition.getEntries();
    Iterable iterable = iterable2;
    iterable2 = new ArrayList();
    Iterator<Object> iterator = iterable.iterator();
    while (iterator.hasNext()) {
      BrowserEdition browserEdition1;
      BrowserEdition browserEdition2;
      if (((browserEdition2 = (BrowserEdition)(browserEdition1 = (BrowserEdition)iterator.next())) != browserEdition))
        iterable2.add(browserEdition1); 
    } 
    Iterable<BrowserEdition> iterable1 = iterable2 = iterable2;
    iterable2 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
    for (BrowserEdition browserEdition1 : iterable1) {
      BrowserEdition browserEdition2 = browserEdition1;
      Iterable<BrowserEdition> iterable3 = iterable2;
      Intrinsics.checkNotNull(path1);
      iterable3.add(DesktopDirectories.applicationData(browserEdition2, path1));
    } 
    iterable1 = iterable2;
    Intrinsics.checkNotNull(path1);
    Path[] arrayOfPath;
    (arrayOfPath = new Path[3])[0] = DesktopDirectories.INSTANCE.downloads();
    arrayOfPath[1] = path2;
    arrayOfPath[2] = path1.resolve("Programs");
    return new DesktopBrowserDataResetter(DesktopDirectories.applicationData(browserEdition, path1), path1, CollectionsKt.plus(CollectionsKt.listOf((Object[])arrayOfPath), iterable1), WindowsDesktopResetFileSystem.INSTANCE, paramFunction1, paramFunction0, browserEdition);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserDataResetter$Companion.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */