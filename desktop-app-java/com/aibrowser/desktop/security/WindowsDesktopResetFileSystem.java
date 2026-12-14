package com.aibrowser.desktop.security;

import com.aibrowser.desktop.storage.DesktopFileTransactionsKt;
import com.sun.jna.Function;
import com.sun.jna.Memory;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import java.io.Closeable;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000X\n\002\030\002\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\006\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\002\n\002\020\016\n\000\n\002\020\013\n\000\n\002\030\002\n\002\b\002\n\002\030\002\n\002\b\002\n\002\020\002\n\000\n\002\020 \n\002\b\002\n\002\030\002\n\000\bÁ\002\030\0002\0020\001:\001 B\t\b\002¢\006\004\b\002\020\003J\020\020\013\032\0020\f2\006\020\r\032\0020\016H\026J \020\017\032\0020\0202\006\020\021\032\0020\0202\006\020\022\032\0020\0232\006\020\024\032\0020\025H\002J \020\026\032\0020\0272\006\020\021\032\0020\0202\006\020\022\032\0020\0232\006\020\024\032\0020\025H\002J\030\020\030\032\0020\0272\006\020\031\032\0020\0322\006\020\033\032\0020\025H\002J\026\020\034\032\0020\0352\f\020\036\032\b\022\004\022\0020\f0\037H\002R#\020\004\032\n \006*\004\030\0010\0050\0058BX\002¢\006\f\n\004\b\t\020\n\032\004\b\007\020\bÊ\001\f\b\"\022\b\b#\022\004\b\003\020\002¨\006!"}, d2 = {"Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem;", "Lcom/aibrowser/desktop/security/DesktopResetFileSystem;", "<init>", "()V", "openRelative", "Lcom/sun/jna/Function;", "kotlin.jvm.PlatformType", "getOpenRelative", "()Lcom/sun/jna/Function;", "openRelative$delegate", "Lkotlin/Lazy;", "openRoot", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "path", "Ljava/nio/file/Path;", "child", "Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;", "parent", "leaf", "", "deletable", "", "openChildHandle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "checkedHandle", "returned", "Lcom/sun/jna/Pointer;", "succeeded", "closeNodes", "", "nodes", "", "Node", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class WindowsDesktopResetFileSystem implements DesktopResetFileSystem {
  public static final WindowsDesktopResetFileSystem INSTANCE = new WindowsDesktopResetFileSystem();
  
  private static final Lazy openRelative$delegate = LazyKt.lazy(WindowsDesktopResetFileSystem::openRelative_delegate$lambda$0);
  
  public final DesktopResetNode openRoot(Path paramPath) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 'path'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: getstatic com/sun/jna/Native.POINTER_SIZE : I
    //   9: bipush #8
    //   11: if_icmpne -> 25
    //   14: getstatic com/sun/jna/Native.WCHAR_SIZE : I
    //   17: iconst_2
    //   18: if_icmpne -> 25
    //   21: iconst_1
    //   22: goto -> 26
    //   25: iconst_0
    //   26: ifne -> 39
    //   29: new java/lang/IllegalStateException
    //   32: dup
    //   33: ldc 'Check failed.'
    //   35: invokespecial <init> : (Ljava/lang/String;)V
    //   38: athrow
    //   39: aload_1
    //   40: invokeinterface getRoot : ()Ljava/nio/file/Path;
    //   45: invokevirtual toString : ()Ljava/lang/String;
    //   48: astore_2
    //   49: aload_1
    //   50: invokeinterface isAbsolute : ()Z
    //   55: ifeq -> 135
    //   58: aload_1
    //   59: dup
    //   60: invokeinterface normalize : ()Ljava/nio/file/Path;
    //   65: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   68: ifeq -> 135
    //   71: aload_2
    //   72: invokevirtual length : ()I
    //   75: iconst_3
    //   76: if_icmpne -> 135
    //   79: aload_2
    //   80: iconst_0
    //   81: invokevirtual charAt : (I)C
    //   84: invokestatic toUpperCase : (C)C
    //   87: istore_3
    //   88: bipush #65
    //   90: iload_3
    //   91: if_icmpgt -> 108
    //   94: iload_3
    //   95: bipush #91
    //   97: if_icmpge -> 104
    //   100: iconst_1
    //   101: goto -> 109
    //   104: iconst_0
    //   105: goto -> 109
    //   108: iconst_0
    //   109: ifeq -> 135
    //   112: aload_2
    //   113: iconst_1
    //   114: invokevirtual substring : (I)Ljava/lang/String;
    //   117: dup
    //   118: ldc 'substring(...)'
    //   120: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   123: ldc ':\'
    //   125: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   128: ifeq -> 135
    //   131: iconst_1
    //   132: goto -> 136
    //   135: iconst_0
    //   136: ifne -> 156
    //   139: ldc 'Failed requirement.'
    //   141: astore #4
    //   143: new java/lang/IllegalArgumentException
    //   146: dup
    //   147: aload #4
    //   149: invokevirtual toString : ()Ljava/lang/String;
    //   152: invokespecial <init> : (Ljava/lang/String;)V
    //   155: athrow
    //   156: iconst_3
    //   157: anewarray java/lang/Integer
    //   160: dup
    //   161: astore_3
    //   162: iconst_0
    //   163: iconst_2
    //   164: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   167: aastore
    //   168: aload_3
    //   169: iconst_1
    //   170: iconst_3
    //   171: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   174: aastore
    //   175: aload_3
    //   176: iconst_2
    //   177: bipush #6
    //   179: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   182: aastore
    //   183: aload_3
    //   184: invokestatic setOf : ([Ljava/lang/Object;)Ljava/util/Set;
    //   187: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   190: aload_2
    //   191: invokeinterface GetDriveType : (Ljava/lang/String;)I
    //   196: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   199: invokeinterface contains : (Ljava/lang/Object;)Z
    //   204: ifne -> 224
    //   207: ldc 'Failed requirement.'
    //   209: astore #4
    //   211: new java/lang/IllegalArgumentException
    //   214: dup
    //   215: aload #4
    //   217: invokevirtual toString : ()Ljava/lang/String;
    //   220: invokespecial <init> : (Ljava/lang/String;)V
    //   223: athrow
    //   224: new java/util/ArrayList
    //   227: dup
    //   228: invokespecial <init> : ()V
    //   231: astore_3
    //   232: iconst_0
    //   233: istore #4
    //   235: getstatic com/sun/jna/platform/win32/Kernel32.INSTANCE : Lcom/sun/jna/platform/win32/Kernel32;
    //   238: aload_2
    //   239: ldc -2147483648
    //   241: iconst_1
    //   242: aconst_null
    //   243: iconst_3
    //   244: ldc 35651584
    //   246: aconst_null
    //   247: invokeinterface CreateFile : (Ljava/lang/String;IILcom/sun/jna/platform/win32/WinBase$SECURITY_ATTRIBUTES;IILcom/sun/jna/platform/win32/WinNT$HANDLE;)Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   252: dup
    //   253: astore_2
    //   254: ifnull -> 271
    //   257: aload_2
    //   258: getstatic com/sun/jna/platform/win32/WinBase.INVALID_HANDLE_VALUE : Lcom/sun/jna/platform/win32/WinNT$HANDLE;
    //   261: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   264: ifne -> 271
    //   267: iconst_1
    //   268: goto -> 272
    //   271: iconst_0
    //   272: ifne -> 290
    //   275: ldc 'Failed requirement.'
    //   277: astore_2
    //   278: new java/lang/IllegalArgumentException
    //   281: dup
    //   282: aload_2
    //   283: invokevirtual toString : ()Ljava/lang/String;
    //   286: invokespecial <init> : (Ljava/lang/String;)V
    //   289: athrow
    //   290: new kotlin/jvm/internal/Ref$ObjectRef
    //   293: dup
    //   294: invokespecial <init> : ()V
    //   297: dup
    //   298: astore #5
    //   300: new com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node
    //   303: dup
    //   304: aload_1
    //   305: invokeinterface getRoot : ()Ljava/nio/file/Path;
    //   310: dup
    //   311: ldc 'getRoot(...)'
    //   313: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   316: aload_2
    //   317: iconst_0
    //   318: invokespecial <init> : (Ljava/nio/file/Path;Lcom/sun/jna/platform/win32/WinNT$HANDLE;Z)V
    //   321: dup
    //   322: astore_2
    //   323: astore #6
    //   325: astore #7
    //   327: aload_3
    //   328: aload #6
    //   330: invokevirtual add : (Ljava/lang/Object;)Z
    //   333: pop
    //   334: aload #6
    //   336: invokevirtual validate : ()V
    //   339: aload #7
    //   341: aload_2
    //   342: putfield element : Ljava/lang/Object;
    //   345: aload_1
    //   346: checkcast java/lang/Iterable
    //   349: dup
    //   350: astore_2
    //   351: invokeinterface iterator : ()Ljava/util/Iterator;
    //   356: astore_1
    //   357: aload_1
    //   358: invokeinterface hasNext : ()Z
    //   363: ifeq -> 444
    //   366: aload_1
    //   367: invokeinterface next : ()Ljava/lang/Object;
    //   372: dup
    //   373: astore_2
    //   374: checkcast java/nio/file/Path
    //   377: astore_2
    //   378: aload #5
    //   380: getstatic com/aibrowser/desktop/security/WindowsDesktopResetFileSystem.INSTANCE : Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem;
    //   383: aload #5
    //   385: getfield element : Ljava/lang/Object;
    //   388: checkcast com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node
    //   391: aload_2
    //   392: invokevirtual toString : ()Ljava/lang/String;
    //   395: iconst_0
    //   396: invokespecial child : (Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;Ljava/lang/String;Z)Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;
    //   399: dup
    //   400: astore_2
    //   401: astore #6
    //   403: astore #7
    //   405: aload_3
    //   406: aload #6
    //   408: invokevirtual add : (Ljava/lang/Object;)Z
    //   411: pop
    //   412: aload #6
    //   414: invokevirtual getDirectory : ()Z
    //   417: ifne -> 435
    //   420: ldc 'Failed requirement.'
    //   422: astore_1
    //   423: new java/lang/IllegalArgumentException
    //   426: dup
    //   427: aload_1
    //   428: invokevirtual toString : ()Ljava/lang/String;
    //   431: invokespecial <init> : (Ljava/lang/String;)V
    //   434: athrow
    //   435: aload #7
    //   437: aload_2
    //   438: putfield element : Ljava/lang/Object;
    //   441: goto -> 357
    //   444: aload #5
    //   446: getfield element : Ljava/lang/Object;
    //   449: checkcast com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node
    //   452: astore_2
    //   453: new com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$openRoot$opened$1
    //   456: dup
    //   457: aload_2
    //   458: aload_3
    //   459: invokespecial <init> : (Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;Ljava/util/ArrayList;)V
    //   462: astore #6
    //   464: iconst_1
    //   465: istore #4
    //   467: aload #6
    //   469: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   472: astore_1
    //   473: aload_1
    //   474: areturn
    //   475: astore #5
    //   477: iload #4
    //   479: ifne -> 489
    //   482: aload_3
    //   483: checkcast java/util/List
    //   486: invokestatic closeNodes : (Ljava/util/List;)V
    //   489: aload #5
    //   491: athrow
    // Exception table:
    //   from	to	target	type
    //   235	473	475	finally
  }
  
  private final Node child(Node paramNode, String paramString, boolean paramBoolean) {
    String str;
    DesktopFileTransactionsKt.requireDesktopWindowsLeaf(paramString);
    paramNode.validate();
    if (!paramNode.getDirectory()) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Intrinsics.checkNotNullExpressionValue(paramNode.getPath().resolve(paramString), "resolve(...)");
    Node node = new Node(paramNode.getPath().resolve(paramString), openChildHandle(paramNode, paramString, str), str);
    boolean bool = false;
    try {
      node.validate();
      paramNode.validate();
      return node;
    } finally {
      if (!bool)
        node.close(); 
    } 
  }
  
  private static WinNT.HANDLE openChildHandle(Node paramNode, String paramString, boolean paramBoolean) {
    Intrinsics.checkNotNullExpressionValue(paramString.getBytes(Charsets.UTF_16LE), "getBytes(...)");
    byte[] arrayOfByte = paramString.getBytes(Charsets.UTF_16LE);
    Closeable closeable = (Closeable)new Memory(88L + arrayOfByte.length + 2L);
    Node node = null;
    try {
      Memory memory;
      (memory = (Memory)closeable).clear();
      Pointer pointer3 = memory.share(0L, 16L);
      Pointer pointer4 = memory.share(16L, 48L);
      Pointer pointer5 = memory.share(64L, 16L);
      Pointer pointer6 = memory.share(80L, 8L);
      Pointer pointer2;
      (pointer2 = memory.share(88L, arrayOfByte.length + 2L)).write(0L, arrayOfByte, 0, arrayOfByte.length);
      pointer3.setShort(0L, (short)arrayOfByte.length);
      pointer3.setShort(2L, (short)(arrayOfByte.length + 2));
      pointer3.setPointer(8L, pointer2);
      pointer4.setInt(0L, 48);
      pointer4.setPointer(8L, paramNode.getHandle().getPointer());
      pointer4.setPointer(16L, pointer3);
      pointer4.setInt(24L, 4160);
      int i = 0x100081 | (paramBoolean ? 65536 : 0);
      Object[] arrayOfObject;
      (arrayOfObject = new Object[11])[0] = pointer6;
      arrayOfObject[1] = Integer.valueOf(i);
      arrayOfObject[2] = pointer4;
      arrayOfObject[3] = pointer5;
      arrayOfObject[4] = null;
      arrayOfObject[5] = Integer.valueOf(128);
      arrayOfObject[6] = Integer.valueOf(1);
      arrayOfObject[7] = Integer.valueOf(1);
      arrayOfObject[8] = Integer.valueOf(2097184);
      arrayOfObject[9] = null;
      arrayOfObject[10] = Integer.valueOf(0);
      Lazy lazy;
      i = ((Function)(lazy = openRelative$delegate).getValue()).invokeInt(arrayOfObject);
      Intrinsics.checkNotNull(pointer6);
      boolean bool = (i == 0 && pointer5.getInt(0L) == 0) ? true : false;
      Pointer pointer1;
      if ((pointer1 = pointer6).getPointer(0L) != null) {
        pointer1 = (pointer1 = pointer6).getPointer(0L);
      } else {
        new WinNT.HANDLE(pointer1);
      } 
      paramBoolean = ((pointer1 = null) != null && !Intrinsics.areEqual(pointer1, WinBase.INVALID_HANDLE_VALUE));
      if (!bool || !paramBoolean) {
        if (paramBoolean)
          Kernel32.INSTANCE.CloseHandle((WinNT.HANDLE)pointer1); 
        throw new IllegalStateException("RESET_NAMESPACE_UNAVAILABLE".toString());
      } 
      pointer1 = pointer1;
      return (WinNT.HANDLE)pointer1;
    } catch (Throwable throwable) {
      node = paramNode = null;
      throw paramNode;
    } finally {
      CloseableKt.closeFinally(closeable, (Throwable)node);
    } 
  }
  
  private static void closeNodes(List<? extends DesktopResetNode> paramList) {
    // Byte code:
    //   0: aload_0
    //   1: invokestatic asReversed : (Ljava/util/List;)Ljava/util/List;
    //   4: checkcast java/lang/Iterable
    //   7: dup
    //   8: astore_0
    //   9: astore_1
    //   10: new java/util/ArrayList
    //   13: dup
    //   14: aload_0
    //   15: bipush #10
    //   17: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   20: invokespecial <init> : (I)V
    //   23: checkcast java/util/Collection
    //   26: astore_0
    //   27: aload_1
    //   28: invokeinterface iterator : ()Ljava/util/Iterator;
    //   33: astore_1
    //   34: aload_1
    //   35: invokeinterface hasNext : ()Z
    //   40: ifeq -> 108
    //   43: aload_1
    //   44: invokeinterface next : ()Ljava/lang/Object;
    //   49: astore_2
    //   50: aload_0
    //   51: aload_2
    //   52: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   55: astore_2
    //   56: astore_3
    //   57: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   60: pop
    //   61: aload_2
    //   62: invokeinterface close : ()V
    //   67: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   70: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   73: astore_2
    //   74: goto -> 90
    //   77: astore_2
    //   78: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   81: pop
    //   82: aload_2
    //   83: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   86: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   89: astore_2
    //   90: aload_2
    //   91: invokestatic isFailure-impl : (Ljava/lang/Object;)Z
    //   94: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   97: aload_3
    //   98: swap
    //   99: invokeinterface add : (Ljava/lang/Object;)Z
    //   104: pop
    //   105: goto -> 34
    //   108: aload_0
    //   109: checkcast java/util/List
    //   112: checkcast java/lang/Iterable
    //   115: dup
    //   116: astore_0
    //   117: checkcast java/util/Collection
    //   120: invokeinterface isEmpty : ()Z
    //   125: ifne -> 167
    //   128: aload_0
    //   129: invokeinterface iterator : ()Ljava/util/Iterator;
    //   134: astore_1
    //   135: aload_1
    //   136: invokeinterface hasNext : ()Z
    //   141: ifeq -> 167
    //   144: aload_1
    //   145: invokeinterface next : ()Ljava/lang/Object;
    //   150: dup
    //   151: astore_0
    //   152: checkcast java/lang/Boolean
    //   155: invokevirtual booleanValue : ()Z
    //   158: dup
    //   159: istore_0
    //   160: ifeq -> 135
    //   163: iconst_1
    //   164: goto -> 168
    //   167: iconst_0
    //   168: dup
    //   169: istore_0
    //   170: ifne -> 177
    //   173: iconst_1
    //   174: goto -> 178
    //   177: iconst_0
    //   178: ifne -> 196
    //   181: ldc 'RESET_RELEASE_FAILED'
    //   183: astore_0
    //   184: new java/lang/IllegalStateException
    //   187: dup
    //   188: aload_0
    //   189: invokevirtual toString : ()Ljava/lang/String;
    //   192: invokespecial <init> : (Ljava/lang/String;)V
    //   195: athrow
    //   196: return
    // Exception table:
    //   from	to	target	type
    //   57	74	77	java/lang/Throwable
  }
  
  private static final Function openRelative_delegate$lambda$0() {
    return NativeLibrary.getInstance("ntdll").getFunction("NtCreateFile", 63);
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000@\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\020\013\n\002\b\007\n\002\030\002\n\002\b\004\n\002\020\b\n\000\n\002\020\002\n\000\n\002\020 \n\000\n\002\020\016\n\002\b\003\b\002\030\0002\0020\001B\037\022\006\020\002\032\0020\003\022\006\020\004\032\0020\005\022\006\020\006\032\0020\007¢\006\004\b\b\020\tJ\b\020\023\032\0020\024H\002J\b\020\025\032\0020\026H\026J\016\020\027\032\b\022\004\022\0020\0010\030H\026J\016\020\031\032\b\022\004\022\0020\0320\030H\026J\b\020\033\032\0020\026H\026J\b\020\034\032\0020\026H\026R\024\020\002\032\0020\003X\004¢\006\b\n\000\032\004\b\n\020\013R\021\020\004\032\0020\005¢\006\b\n\000\032\004\b\f\020\rR\016\020\006\032\0020\007X\004¢\006\002\n\000R\016\020\016\032\0020\017X\004¢\006\002\n\000R\024\020\020\032\0020\0078VX\004¢\006\006\032\004\b\021\020\022¨\006\035"}, d2 = {"Lcom/aibrowser/desktop/security/WindowsDesktopResetFileSystem$Node;", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "path", "Ljava/nio/file/Path;", "handle", "Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "deletable", "", "<init>", "(Ljava/nio/file/Path;Lcom/sun/jna/platform/win32/WinNT$HANDLE;Z)V", "getPath", "()Ljava/nio/file/Path;", "getHandle", "()Lcom/sun/jna/platform/win32/WinNT$HANDLE;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "directory", "getDirectory", "()Z", "flags", "", "validate", "", "children", "", "childNames", "", "delete", "close", "AI Browser:desktop-app"})
  private static final class Node implements DesktopResetNode {
    private final Path path;
    
    private final WinNT.HANDLE handle;
    
    private final boolean deletable;
    
    private final AtomicBoolean closed;
    
    public Node(Path param1Path, WinNT.HANDLE param1HANDLE, boolean param1Boolean) {
      this.path = param1Path;
      this.handle = param1HANDLE;
      this.deletable = param1Boolean;
      this.closed = new AtomicBoolean();
    }
    
    public final Path getPath() {
      return this.path;
    }
    
    public final WinNT.HANDLE getHandle() {
      return this.handle;
    }
    
    public final boolean getDirectory() {
      return ((flags() & 0x10) != 0);
    }
    
    private final int flags() {
      Pointer pointer;
      if (!(!this.closed.get() ? 1 : 0))
        throw new IllegalStateException("Check failed."); 
      WinBase.FILE_BASIC_INFO fILE_BASIC_INFO = new WinBase.FILE_BASIC_INFO();
      try {
        if (!Kernel32.INSTANCE.GetFileInformationByHandleEx(this.handle, 0, fILE_BASIC_INFO.getPointer(), new WinDef.DWORD(fILE_BASIC_INFO.size())))
          throw new IllegalStateException("Check failed."); 
        fILE_BASIC_INFO.read();
        return fILE_BASIC_INFO.FileAttributes;
      } finally {
        if (((pointer = pointer.getPointer() instanceof Memory) ? pointer : null) != null) {
          ((pointer = pointer.getPointer() instanceof Memory) ? pointer : null).close();
        } else {
          (pointer = pointer.getPointer() instanceof Memory) ? pointer : null;
        } 
      } 
    }
    
    public final void validate() {
      if (!(((flags() & 0x400) == 0) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      LinkOption[] arrayOfLinkOption;
      (arrayOfLinkOption = new LinkOption[1])[0] = LinkOption.NOFOLLOW_LINKS;
      Node node;
      if (!((!(arrayOfLinkOption = Files.<BasicFileAttributes>readAttributes((node = this).path, BasicFileAttributes.class, arrayOfLinkOption)).isSymbolicLink() && !arrayOfLinkOption.isOther() && (arrayOfLinkOption.isDirectory() || arrayOfLinkOption.isRegularFile())) ? 1 : 0)) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
    }
    
    public final List<DesktopResetNode> children() {
      validate();
      if (!getDirectory()) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      ArrayList<Node> arrayList = new ArrayList();
      boolean bool = false;
      try {
        Node node;
        DirectoryStream<Path> directoryStream = Files.newDirectoryStream((node = this).path);
        Throwable throwable = null;
        try {
          DirectoryStream<Path> directoryStream1;
          Intrinsics.checkNotNull(directoryStream1 = directoryStream);
          Iterator<Path> iterator = (directoryStream1 = directoryStream1).iterator();
          while (iterator.hasNext()) {
            Path path = (Path)(path = (Path)iterator.next());
            arrayList.add(WindowsDesktopResetFileSystem.access$child(WindowsDesktopResetFileSystem.INSTANCE, this, path.getFileName().toString(), true));
          } 
        } catch (Throwable throwable2) {
          Throwable throwable1 = null;
          throw throwable1;
        } finally {
          CloseableKt.closeFinally(directoryStream, throwable);
        } 
        validate();
        return (List)arrayList;
      } finally {
        if (!bool)
          WindowsDesktopResetFileSystem.access$closeNodes(WindowsDesktopResetFileSystem.INSTANCE, arrayList); 
      } 
    }
    
    public final List<String> childNames() {
      validate();
      if (!getDirectory()) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      Node node;
      DirectoryStream<Path> directoryStream = Files.newDirectoryStream((node = this).path);
      Throwable throwable = null;
      try {
        DirectoryStream<Path> directoryStream1;
        Intrinsics.checkNotNull(directoryStream1 = directoryStream);
        DirectoryStream<Path> directoryStream2 = directoryStream1 = directoryStream1;
        ArrayList<String> arrayList1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(directoryStream1, 10));
        for (Path path : directoryStream2) {
          path = path;
          ArrayList<String> arrayList2 = arrayList1;
          arrayList2.add(path.getFileName().toString());
        } 
        arrayList1 = arrayList1;
      } catch (Throwable throwable2) {
        Throwable throwable1 = null;
        throw throwable1;
      } finally {
        CloseableKt.closeFinally(directoryStream, throwable);
      } 
      ArrayList<String> arrayList = arrayList1;
      validate();
      return arrayList;
    }
    
    public final void delete() {
      if (!this.deletable) {
        String str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      validate();
      Closeable closeable = (Closeable)new Memory(4L);
      Throwable throwable = null;
      try {
        Memory memory;
        (memory = (Memory)closeable).clear();
        memory.setByte(0L, (byte)1);
        if (!Kernel32.INSTANCE.SetFileInformationByHandle(this.handle, 4, (Pointer)memory, new WinDef.DWORD(4L))) {
          String str = "RESET_DELETE_FAILED";
          throw new IllegalStateException(str.toString());
        } 
        return;
      } catch (Throwable throwable2) {
        Throwable throwable1 = null;
        throw throwable1;
      } finally {
        CloseableKt.closeFinally(closeable, throwable);
      } 
    }
    
    public final void close() {
      if (this.closed.compareAndSet(false, true) && !Kernel32.INSTANCE.CloseHandle(this.handle))
        throw new IllegalStateException("Check failed."); 
    }
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000-\n\000\n\002\030\002\n\000\n\002\020\002\n\000\n\002\020 \n\002\020\016\n\002\b\004\n\002\020\013\n\002\b\003\n\002\030\002\n\002\b\003*\001\000\b\n\030\0002\0020\001J\b\020\002\032\0020\003H\026J\017\020\004\032\b\022\004\022\0020\0060\005H\001J\017\020\007\032\b\022\004\022\0020\0010\005H\001J\t\020\b\032\0020\003H\001J\t\020\t\032\0020\003H\001R\022\020\n\032\0020\013X\005¢\006\006\032\004\b\f\020\rR\022\020\016\032\0020\017X\005¢\006\006\032\004\b\020\020\021¨\006\022"}, d2 = {"com/aibrowser/desktop/security/WindowsDesktopResetFileSystem$openRoot$opened$1", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "close", "", "childNames", "", "", "children", "delete", "validate", "directory", "", "getDirectory", "()Z", "path", "Ljava/nio/file/Path;", "getPath", "()Ljava/nio/file/Path;", "AI Browser:desktop-app"})
  public static final class WindowsDesktopResetFileSystem$openRoot$opened$1 implements DesktopResetNode {
    WindowsDesktopResetFileSystem$openRoot$opened$1(WindowsDesktopResetFileSystem.Node param1Node, ArrayList<WindowsDesktopResetFileSystem.Node> param1ArrayList) {
      this.$$delegate_0 = param1Node;
    }
    
    public final void close() {
      WindowsDesktopResetFileSystem.access$closeNodes(WindowsDesktopResetFileSystem.INSTANCE, this.$ancestors);
    }
    
    public final Path getPath() {
      return this.$$delegate_0.getPath();
    }
    
    public final boolean getDirectory() {
      return this.$$delegate_0.getDirectory();
    }
    
    public final void validate() {
      this.$$delegate_0.validate();
    }
    
    public final List<DesktopResetNode> children() {
      return this.$$delegate_0.children();
    }
    
    public final List<String> childNames() {
      return this.$$delegate_0.childNames();
    }
    
    public final void delete() {
      this.$$delegate_0.delete();
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\WindowsDesktopResetFileSystem.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */