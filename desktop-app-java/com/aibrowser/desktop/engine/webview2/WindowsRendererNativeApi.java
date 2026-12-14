package com.aibrowser.desktop.engine.webview2;

import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;
import java.io.Closeable;
import java.nio.file.Path;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000v\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\000\n\002\020\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\003\n\002\020\b\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\000\n\002\030\002\n\002\b\005\n\002\030\002\n\000\n\002\020\016\n\002\b\002\n\002\020\021\n\002\b\005\n\002\020\t\n\002\b\b\n\002\030\002\n\000\bÁ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\006\020\013\032\0020\fJ\016\020\r\032\0020\0162\006\020\017\032\0020\020J\030\020\021\032\0020\0222\006\020\023\032\0020\0202\b\020\017\032\004\030\0010\020J\026\020\024\032\0020\0162\006\020\017\032\0020\0202\006\020\023\032\0020\020J\016\020\025\032\0020\0262\006\020\017\032\0020\020J\016\020\027\032\0020\0162\006\020\017\032\0020\020J\026\020\030\032\0020\0162\006\020\031\032\0020\0322\006\020\033\032\0020\034J\016\020\035\032\0020\0162\006\020\036\032\0020\020J\036\020\037\032\0020\0162\006\020\033\032\0020\0342\006\020 \032\0020!2\006\020\031\032\0020\032J\006\020\"\032\0020#J\026\020$\032\0020\0162\006\020%\032\0020#2\006\020&\032\0020#J\016\020'\032\0020\0162\006\020%\032\0020#J\030\020(\032\n \006*\004\030\0010)0)2\006\020*\032\0020+H\002J-\020,\032\0020\0162\006\020*\032\0020+2\026\020-\032\f\022\b\b\001\022\004\030\0010\0010.\"\004\030\0010\001H\002¢\006\002\020/J\022\0200\032\0020\0202\b\0201\032\004\030\0010!H\002R#\020\004\032\n \006*\004\030\0010\0050\0058BX\002¢\006\f\n\004\b\t\020\n\032\004\b\007\020\bR\016\0202\032\0020\026XT¢\006\002\n\000R\016\0203\032\00204XT¢\006\002\n\000R\016\0205\032\00204XT¢\006\002\n\000R\016\0206\032\00204XT¢\006\002\n\000R\016\0207\032\00204XT¢\006\002\n\000R\016\0208\032\0020\026XT¢\006\002\n\000R\016\0209\032\0020\026XT¢\006\002\n\000R\016\020:\032\0020\026XT¢\006\002\n\000R\016\020;\032\0020\026XT¢\006\002\n\000Ê\001\f\b=\022\b\b>\022\004\b\003\020\002¨\006<"}, d2 = {"Lcom/aibrowser/desktop/engine/webview2/WindowsRendererNativeApi;", "", "<init>", "()V", "kernel", "Lcom/sun/jna/NativeLibrary;", "kotlin.jvm.PlatformType", "getKernel", "()Lcom/sun/jna/NativeLibrary;", "kernel$delegate", "Lkotlin/Lazy;", "createJob", "Lcom/aibrowser/desktop/engine/webview2/RendererNativeHandle;", "configureJob", "", "job", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "inJob", "", "process", "assign", "activeProcesses", "", "terminateJob", "validateIdentity", "info", "Lcom/sun/jna/platform/win32/WinBase$PROCESS_INFORMATION;", "executable", "Ljava/nio/file/Path;", "resume", "thread", "createSuspended", "startup", "Lcom/sun/jna/Pointer;", "initializeAttributes", "Lcom/sun/jna/Memory;", "inheritOnly", "attributes", "handles", "deleteAttributes", "function", "Lcom/sun/jna/Function;", "name", "", "requireCall", "arguments", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "checkedHandle", "pointer", "KILL_ON_JOB_CLOSE", "EXTENDED_LIMIT_BYTES", "", "LIMIT_FLAGS_OFFSET", "ACCOUNTING_BYTES", "ACTIVE_PROCESSES_OFFSET", "WAIT_TIMEOUT", "CREATE_SUSPENDED", "CREATE_NO_WINDOW", "EXTENDED_STARTUPINFO_PRESENT", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsRendererNativeApi {
  public static final WindowsRendererNativeApi INSTANCE = new WindowsRendererNativeApi();
  
  private static final Lazy kernel$delegate = LazyKt.lazy(WindowsRendererNativeApi::kernel_delegate$lambda$0);
  
  private static NativeLibrary getKernel() {
    Lazy lazy;
    return (NativeLibrary)(lazy = kernel$delegate).getValue();
  }
  
  public final RendererNativeHandle createJob() {
    Object[] arrayOfObject;
    (arrayOfObject = new Object[2])[0] = null;
    arrayOfObject[1] = null;
    Pointer pointer = function("CreateJobObjectW").invokePointer(arrayOfObject);
    return new RendererNativeHandle(checkedHandle(pointer), null, 2);
  }
  
  public static void configureJob(WinNT.HANDLE paramHANDLE) {
    Intrinsics.checkNotNullParameter(paramHANDLE, "job");
    Closeable closeable = (Closeable)new Memory(144L);
    WinNT.HANDLE hANDLE = null;
    try {
      Memory memory;
      (memory = (Memory)closeable).clear();
      memory.setInt(16L, 8192);
      Object[] arrayOfObject;
      (arrayOfObject = new Object[4])[0] = paramHANDLE;
      arrayOfObject[1] = Integer.valueOf(9);
      arrayOfObject[2] = memory;
      arrayOfObject[3] = Integer.valueOf((int)memory.size());
      INSTANCE.requireCall("SetInformationJobObject", arrayOfObject);
      memory.clear();
      (arrayOfObject = new Object[5])[0] = paramHANDLE;
      arrayOfObject[1] = Integer.valueOf(9);
      arrayOfObject[2] = memory;
      arrayOfObject[3] = Integer.valueOf((int)memory.size());
      arrayOfObject[4] = null;
      INSTANCE.requireCall("QueryInformationJobObject", arrayOfObject);
      if (!((memory.getInt(16L) == 8192) ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
    } catch (Throwable throwable) {
      hANDLE = paramHANDLE = null;
      throw paramHANDLE;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)hANDLE);
    } 
    closeable = (Closeable)new Memory(4L);
    hANDLE = null;
    try {
      Memory memory = (Memory)closeable;
      Object[] arrayOfObject;
      (arrayOfObject = new Object[2])[0] = paramHANDLE;
      arrayOfObject[1] = memory;
      INSTANCE.requireCall("GetHandleInformation", arrayOfObject);
      if (!(((memory.getInt(0L) & 0x1) == 0) ? 1 : 0)) {
        String str = "Renderer job must not be inheritable.";
        throw new IllegalStateException(str.toString());
      } 
      return;
    } catch (Throwable throwable) {
      hANDLE = paramHANDLE = null;
      throw paramHANDLE;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)hANDLE);
    } 
  }
  
  public static boolean inJob(WinNT.HANDLE paramHANDLE1, WinNT.HANDLE paramHANDLE2) {
    Intrinsics.checkNotNullParameter(paramHANDLE1, "process");
    Closeable closeable = (Closeable)new Memory(4L);
    WinNT.HANDLE hANDLE = null;
    try {
      Memory memory = (Memory)closeable;
      Object[] arrayOfObject;
      (arrayOfObject = new Object[3])[0] = paramHANDLE1;
      arrayOfObject[1] = paramHANDLE2;
      arrayOfObject[2] = memory;
      INSTANCE.requireCall("IsProcessInJob", arrayOfObject);
      return (memory.getInt(0L) != 0);
    } catch (Throwable throwable) {
      hANDLE = paramHANDLE1 = null;
      throw paramHANDLE1;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)hANDLE);
    } 
  }
  
  public final void assign(WinNT.HANDLE paramHANDLE1, WinNT.HANDLE paramHANDLE2) {
    Intrinsics.checkNotNullParameter(paramHANDLE1, "job");
    Intrinsics.checkNotNullParameter(paramHANDLE2, "process");
    Object[] arrayOfObject;
    (arrayOfObject = new Object[2])[0] = paramHANDLE1;
    arrayOfObject[1] = paramHANDLE2;
    requireCall("AssignProcessToJobObject", arrayOfObject);
  }
  
  public static int activeProcesses(WinNT.HANDLE paramHANDLE) {
    Intrinsics.checkNotNullParameter(paramHANDLE, "job");
    Closeable closeable = (Closeable)new Memory(48L);
    WinNT.HANDLE hANDLE = null;
    try {
      Memory memory;
      (memory = (Memory)closeable).clear();
      Object[] arrayOfObject;
      (arrayOfObject = new Object[5])[0] = paramHANDLE;
      arrayOfObject[1] = Integer.valueOf(1);
      arrayOfObject[2] = memory;
      arrayOfObject[3] = Integer.valueOf((int)memory.size());
      arrayOfObject[4] = null;
      INSTANCE.requireCall("QueryInformationJobObject", arrayOfObject);
      int i;
      int j;
      if (!(((i = j = memory.getInt(40L)) >= 0) ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
      return j;
    } catch (Throwable throwable) {
      hANDLE = paramHANDLE = null;
      throw paramHANDLE;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)hANDLE);
    } 
  }
  
  public final void terminateJob(WinNT.HANDLE paramHANDLE) {
    Intrinsics.checkNotNullParameter(paramHANDLE, "job");
    Object[] arrayOfObject;
    (arrayOfObject = new Object[2])[0] = paramHANDLE;
    arrayOfObject[1] = Integer.valueOf(1);
    requireCall("TerminateJobObject", arrayOfObject);
  }
  
  public final void validateIdentity(WinBase.PROCESS_INFORMATION paramPROCESS_INFORMATION, Path paramPath) {
    Intrinsics.checkNotNullParameter(paramPROCESS_INFORMATION, "info");
    Intrinsics.checkNotNullParameter(paramPath, "executable");
    if (!((Kernel32.INSTANCE.GetProcessId(paramPROCESS_INFORMATION.hProcess) == paramPROCESS_INFORMATION.dwProcessId.intValue()) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    WinNT.HANDLE[] arrayOfHANDLE;
    (arrayOfHANDLE = new WinNT.HANDLE[1])[0] = paramPROCESS_INFORMATION.hThread;
    if (!((function("GetProcessIdOfThread").invokeInt((Object[])arrayOfHANDLE) == paramPROCESS_INFORMATION.dwProcessId.intValue()) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    (arrayOfHANDLE = new WinNT.HANDLE[1])[0] = paramPROCESS_INFORMATION.hThread;
    if (!((function("GetThreadId").invokeInt((Object[])arrayOfHANDLE) == paramPROCESS_INFORMATION.dwThreadId.intValue()) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
    char[] arrayOfChar = new char[32768];
    IntByReference intByReference = new IntByReference(arrayOfChar.length);
    if (!Kernel32.INSTANCE.QueryFullProcessImageName(paramPROCESS_INFORMATION.hProcess, 0, arrayOfChar, intByReference))
      throw new IllegalStateException("Check failed."); 
    if (!Intrinsics.areEqual(Path.of(new String(arrayOfChar, 0, intByReference.getValue()), new String[0]).toAbsolutePath().normalize(), paramPath))
      throw new IllegalStateException("Check failed."); 
    if (!((Kernel32.INSTANCE.WaitForSingleObject(paramPROCESS_INFORMATION.hProcess, 0) == 258) ? 1 : 0))
      throw new IllegalStateException("Check failed."); 
  }
  
  public final void resume(WinNT.HANDLE paramHANDLE) {
    Intrinsics.checkNotNullParameter(paramHANDLE, "thread");
    WinNT.HANDLE[] arrayOfHANDLE;
    (arrayOfHANDLE = new WinNT.HANDLE[1])[0] = paramHANDLE;
    if (!((function("ResumeThread").invokeInt((Object[])arrayOfHANDLE) == 1) ? 1 : 0)) {
      String str = "Renderer resume was not acknowledged.";
      throw new IllegalStateException(str.toString());
    } 
  }
  
  public final void createSuspended(Path paramPath, Pointer paramPointer, WinBase.PROCESS_INFORMATION paramPROCESS_INFORMATION) {
    int j;
    Intrinsics.checkNotNullParameter(paramPath, "executable");
    Intrinsics.checkNotNullParameter(paramPointer, "startup");
    Intrinsics.checkNotNullParameter(paramPROCESS_INFORMATION, "info");
    if (!((paramPath.isAbsolute() && Intrinsics.areEqual(paramPath.normalize(), paramPath)) ? 1 : 0)) {
      String str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    paramPROCESS_INFORMATION.write();
    try {
      Object[] arrayOfObject;
      (arrayOfObject = new Object[10])[0] = new WString(paramPath.toString());
      arrayOfObject[1] = null;
      arrayOfObject[2] = null;
      arrayOfObject[3] = null;
      arrayOfObject[4] = Integer.valueOf(1);
      arrayOfObject[5] = Integer.valueOf(134742020);
      arrayOfObject[6] = null;
      arrayOfObject[7] = new WString(paramPath.getParent().toString());
      arrayOfObject[8] = paramPointer;
      arrayOfObject[9] = paramPROCESS_INFORMATION.getPointer();
      j = function("CreateProcessW").invokeInt(arrayOfObject);
    } finally {
      paramPROCESS_INFORMATION.read();
    } 
    int i;
    if (!(((i = j) != 0) ? 1 : 0)) {
      String str = "Renderer suspended creation failed.";
      throw new IllegalStateException(str.toString());
    } 
    checkedHandle((paramPROCESS_INFORMATION.hProcess != null) ? paramPROCESS_INFORMATION.hProcess.getPointer() : null);
    checkedHandle((paramPROCESS_INFORMATION.hThread != null) ? paramPROCESS_INFORMATION.hThread.getPointer() : null);
  }
  
  public final Memory initializeAttributes() {
    Memory memory = new Memory(8L);
    try {
      Memory memory2;
      memory.clear();
      Object[] arrayOfObject;
      (arrayOfObject = new Object[4])[0] = null;
      arrayOfObject[1] = Integer.valueOf(1);
      arrayOfObject[2] = Integer.valueOf(0);
      arrayOfObject[3] = memory;
      function("InitializeProcThreadAttributeList").invokeInt(arrayOfObject);
      long l = memory.getLong(0L);
      if (!((1L <= l) ? ((l < 65537L) ? 1 : 0) : 0))
        throw new IllegalStateException("Check failed."); 
      Memory memory1 = new Memory(l);
      try {
        Object[] arrayOfObject1;
        (arrayOfObject1 = new Object[4])[0] = memory1;
        arrayOfObject1[1] = Integer.valueOf(1);
        arrayOfObject1[2] = Integer.valueOf(0);
        arrayOfObject1[3] = memory;
        requireCall("InitializeProcThreadAttributeList", arrayOfObject1);
      } finally {
        memory1.close();
      } 
      return memory2;
    } finally {
      memory.close();
    } 
  }
  
  public final void inheritOnly(Memory paramMemory1, Memory paramMemory2) {
    Intrinsics.checkNotNullParameter(paramMemory1, "attributes");
    Intrinsics.checkNotNullParameter(paramMemory2, "handles");
    Object[] arrayOfObject;
    (arrayOfObject = new Object[7])[0] = paramMemory1;
    arrayOfObject[1] = Integer.valueOf(0);
    arrayOfObject[2] = Long.valueOf(131074L);
    arrayOfObject[3] = paramMemory2;
    arrayOfObject[4] = Long.valueOf(paramMemory2.size());
    arrayOfObject[5] = null;
    arrayOfObject[6] = null;
    requireCall("UpdateProcThreadAttribute", arrayOfObject);
  }
  
  public final void deleteAttributes(Memory paramMemory) {
    Intrinsics.checkNotNullParameter(paramMemory, "attributes");
    Memory[] arrayOfMemory;
    (arrayOfMemory = new Memory[1])[0] = paramMemory;
    function("DeleteProcThreadAttributeList").invokeVoid((Object[])arrayOfMemory);
  }
  
  private final Function function(String paramString) {
    return getKernel().getFunction(paramString, 63);
  }
  
  private final void requireCall(String paramString, Object... paramVarArgs) {
    if (!((function(paramString).invokeInt(paramVarArgs) != 0) ? 1 : 0)) {
      paramString = "Renderer containment operation failed: " + paramString + ".";
      throw new IllegalStateException(paramString.toString());
    } 
  }
  
  private static WinNT.HANDLE checkedHandle(Pointer paramPointer) {
    String str;
    if (!((paramPointer != null && Pointer.nativeValue(paramPointer) != -1L) ? 1 : 0)) {
      str = "Renderer returned an invalid handle.";
      throw new IllegalStateException(str.toString());
    } 
    return new WinNT.HANDLE((Pointer)str);
  }
  
  private static final NativeLibrary kernel_delegate$lambda$0() {
    if (!((Platform.isWindows() && Native.POINTER_SIZE == 8) ? 1 : 0)) {
      String str = "Renderer containment requires Windows x64.";
      throw new IllegalStateException(str.toString());
    } 
    return NativeLibrary.getInstance("kernel32");
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\webview2\WindowsRendererNativeApi.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */