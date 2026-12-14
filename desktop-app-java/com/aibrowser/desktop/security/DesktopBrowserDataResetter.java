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
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000n\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\b\002\n\002\020 \n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\020\002\n\000\n\002\030\002\n\002\b\004\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\t\n\002\020!\n\000\n\002\020\b\n\002\b\002\n\002\030\002\n\000\b\001\030\000 +2\0020\001:\001+Bc\022\006\020\002\032\0020\003\022\006\020\004\032\0020\003\022\f\020\005\032\b\022\004\022\0020\0030\006\022\006\020\007\032\0020\b\022\034\020\t\032\030\b\001\022\n\022\b\022\004\022\0020\f0\013\022\006\022\004\030\0010\0010\n\022\f\020\r\032\b\022\004\022\0020\0170\016\022\b\b\002\020\020\032\0020\021¢\006\004\b\022\020\023J\026\020\027\032\0020\0302\006\020\031\032\0020\032H@¢\006\002\020\033J\026\020\034\032\0020\0172\006\020\035\032\0020\036H@¢\006\002\020\037J\036\020 \032\0020\0172\006\020\035\032\0020\0362\f\020!\032\b\022\004\022\0020\0360\006H\002J\026\020\"\032\0020\0172\006\020#\032\0020\036H@¢\006\002\020\037J\b\020$\032\0020\017H\002J&\020%\032\0020\0172\006\020&\032\0020\0362\f\020'\032\b\022\004\022\0020\0360(2\006\020)\032\0020*H\002R\016\020\002\032\0020\003X\004¢\006\002\n\000R\016\020\004\032\0020\003X\004¢\006\002\n\000R\024\020\005\032\b\022\004\022\0020\0030\006X\004¢\006\002\n\000R\016\020\007\032\0020\bX\004¢\006\002\n\000R&\020\t\032\030\b\001\022\n\022\b\022\004\022\0020\f0\013\022\006\022\004\030\0010\0010\nX\004¢\006\004\n\002\020\024R\024\020\r\032\b\022\004\022\0020\0170\016X\004¢\006\002\n\000R\016\020\020\032\0020\021X\004¢\006\002\n\000R\016\020\025\032\0020\026X\004¢\006\002\n\000Ê\001\f\b-\022\b\b.\022\004\b\003\020\000¨\006,"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;", "", "root", "Ljava/nio/file/Path;", "expectedParent", "preserved", "", "files", "Lcom/aibrowser/desktop/security/DesktopResetFileSystem;", "closeAndJoin", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "requestExit", "Lkotlin/Function0;", "", "edition", "Lcom/aibrowser/core/branding/BrowserEdition;", "<init>", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/util/List;Lcom/aibrowser/desktop/security/DesktopResetFileSystem;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/aibrowser/core/branding/BrowserEdition;)V", "Lkotlin/jvm/functions/Function1;", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "reset", "Lcom/aibrowser/desktop/security/DesktopBrowserResetResult;", "permit", "Lcom/aibrowser/desktop/security/DesktopResetPermit;", "(Lcom/aibrowser/desktop/security/DesktopResetPermit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePinnedTree", "opened", "Lcom/aibrowser/desktop/security/DesktopResetNode;", "(Lcom/aibrowser/desktop/security/DesktopResetNode;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateReservedTree", "reserved", "deleteNode", "node", "validateLocation", "collect", "parent", "nodes", "", "depth", "", "Companion", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopBrowserDataResetter {
  public static final Companion Companion = new Companion((byte)0);
  
  private final Path root;
  
  private final Path expectedParent;
  
  private final List<Path> preserved;
  
  private final DesktopResetFileSystem files;
  
  private final Function1<Continuation<? super Boolean>, Object> closeAndJoin;
  
  private final Function0<Unit> requestExit;
  
  private final BrowserEdition edition;
  
  private final AtomicBoolean started;
  
  public DesktopBrowserDataResetter(Path paramPath1, Path paramPath2, List<? extends Path> paramList, DesktopResetFileSystem paramDesktopResetFileSystem, Function1<? super Continuation<? super Boolean>, ? extends Object> paramFunction1, Function0<Unit> paramFunction0, BrowserEdition paramBrowserEdition) {
    this.root = paramPath1;
    this.expectedParent = paramPath2;
    this.preserved = (List)paramList;
    this.files = paramDesktopResetFileSystem;
    this.closeAndJoin = (Function1)paramFunction1;
    this.requestExit = paramFunction0;
    this.edition = paramBrowserEdition;
    this.started = new AtomicBoolean();
  }
  
  public final Object reset(DesktopResetPermit paramDesktopResetPermit, Continuation<? super DesktopBrowserResetResult> paramContinuation) {
    DesktopBrowserResetResult desktopBrowserResetResult2;
    DesktopResetPermit desktopResetPermit;
    DesktopBrowserResetResult desktopBrowserResetResult1;
    DesktopBrowserDataResetter$reset$1 desktopBrowserDataResetter$reset$1;
    if (paramContinuation instanceof DesktopBrowserDataResetter$reset$1 && ((desktopBrowserDataResetter$reset$1 = (DesktopBrowserDataResetter$reset$1)paramContinuation).label & Integer.MIN_VALUE) != 0) {
      desktopBrowserDataResetter$reset$1.label -= Integer.MIN_VALUE;
    } else {
      desktopBrowserDataResetter$reset$1 = new DesktopBrowserDataResetter$reset$1((Continuation)paramContinuation);
    } 
    Object object1 = desktopBrowserDataResetter$reset$1.result;
    Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
    switch (desktopBrowserDataResetter$reset$1.label) {
      case 0:
        ResultKt.throwOnFailure(object1);
        if (!paramDesktopResetPermit.consume$AI_Browser_desktop_app() || !this.started.compareAndSet(false, true))
          return DesktopBrowserResetResult.FAILED; 
        try {
          desktopBrowserDataResetter$reset$1.L$0 = SpillingKt.nullOutSpilledVariable(paramDesktopResetPermit);
          desktopBrowserDataResetter$reset$1.label = 1;
          if (this.closeAndJoin.invoke(desktopBrowserDataResetter$reset$1) == object2)
            return object2; 
          if (!((Boolean)this.closeAndJoin.invoke(desktopBrowserDataResetter$reset$1)).booleanValue())
            return DesktopBrowserResetResult.FAILED; 
          JobKt.ensureActive(desktopBrowserDataResetter$reset$1.getContext());
          desktopBrowserDataResetter$reset$1.L$0 = SpillingKt.nullOutSpilledVariable(paramDesktopResetPermit);
          desktopBrowserDataResetter$reset$1.label = 2;
          if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new DesktopBrowserDataResetter$reset$2(null), (Continuation)desktopBrowserDataResetter$reset$1) == object2)
            return object2; 
          this.requestExit.invoke();
          desktopBrowserResetResult2 = DesktopBrowserResetResult.REOPEN_REQUIRED;
        } catch (Exception exception) {
          desktopBrowserResetResult2 = DesktopBrowserResetResult.FAILED;
        } 
        return desktopBrowserResetResult2;
      case 1:
        desktopResetPermit = (DesktopResetPermit)desktopBrowserDataResetter$reset$1.L$0;
        ResultKt.throwOnFailure(object1);
        if (!((Boolean)object1).booleanValue())
          return DesktopBrowserResetResult.FAILED; 
        JobKt.ensureActive(desktopBrowserDataResetter$reset$1.getContext());
        desktopBrowserDataResetter$reset$1.L$0 = SpillingKt.nullOutSpilledVariable(desktopResetPermit);
        desktopBrowserDataResetter$reset$1.label = 2;
        if (BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new DesktopBrowserDataResetter$reset$2(null), (Continuation)desktopBrowserDataResetter$reset$1) == object2)
          return object2; 
        this.requestExit.invoke();
        desktopBrowserResetResult1 = DesktopBrowserResetResult.REOPEN_REQUIRED;
      case 2:
        (DesktopResetPermit)desktopBrowserDataResetter$reset$1.L$0;
        ResultKt.throwOnFailure(object1);
        this.requestExit.invoke();
        desktopBrowserResetResult1 = DesktopBrowserResetResult.REOPEN_REQUIRED;
    } 
    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
  }
  
  private final Object deletePinnedTree(DesktopResetNode paramDesktopResetNode, Continuation<? super Unit> paramContinuation) {
    // Byte code:
    //   0: aload_2
    //   1: instanceof com/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1
    //   4: ifeq -> 38
    //   7: aload_2
    //   8: checkcast com/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1
    //   11: dup
    //   12: astore #11
    //   14: getfield label : I
    //   17: ldc -2147483648
    //   19: iand
    //   20: ifeq -> 38
    //   23: aload #11
    //   25: dup
    //   26: getfield label : I
    //   29: ldc -2147483648
    //   31: isub
    //   32: putfield label : I
    //   35: goto -> 49
    //   38: new com/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1
    //   41: dup
    //   42: aload_0
    //   43: aload_2
    //   44: invokespecial <init> : (Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;Lkotlin/coroutines/Continuation;)V
    //   47: astore #11
    //   49: aload #11
    //   51: getfield result : Ljava/lang/Object;
    //   54: astore #7
    //   56: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
    //   59: astore #12
    //   61: aload #11
    //   63: getfield label : I
    //   66: tableswitch default -> 2176, 0 -> 96, 1 -> 906, 2 -> 1569, 3 -> 1863
    //   96: aload #7
    //   98: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   101: new java/util/ArrayList
    //   104: dup
    //   105: invokespecial <init> : ()V
    //   108: astore_2
    //   109: aload_0
    //   110: aload_1
    //   111: aload_2
    //   112: checkcast java/util/List
    //   115: iconst_0
    //   116: invokespecial collect : (Lcom/aibrowser/desktop/security/DesktopResetNode;Ljava/util/List;I)V
    //   119: aload_2
    //   120: checkcast java/lang/Iterable
    //   123: dup
    //   124: astore_3
    //   125: astore #5
    //   127: new java/util/ArrayList
    //   130: dup
    //   131: aload_3
    //   132: bipush #10
    //   134: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   137: invokespecial <init> : (I)V
    //   140: checkcast java/util/Collection
    //   143: astore #6
    //   145: aload #5
    //   147: invokeinterface iterator : ()Ljava/util/Iterator;
    //   152: astore #8
    //   154: aload #8
    //   156: invokeinterface hasNext : ()Z
    //   161: ifeq -> 201
    //   164: aload #8
    //   166: invokeinterface next : ()Ljava/lang/Object;
    //   171: astore #9
    //   173: aload #6
    //   175: aload #9
    //   177: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   180: astore #10
    //   182: astore_3
    //   183: aload #10
    //   185: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   190: aload_3
    //   191: swap
    //   192: invokeinterface add : (Ljava/lang/Object;)Z
    //   197: pop
    //   198: goto -> 154
    //   201: aload #6
    //   203: checkcast java/util/List
    //   206: checkcast java/lang/Iterable
    //   209: invokestatic toSet : (Ljava/lang/Iterable;)Ljava/util/Set;
    //   212: invokeinterface size : ()I
    //   217: aload_2
    //   218: invokevirtual size : ()I
    //   221: if_icmpne -> 228
    //   224: iconst_1
    //   225: goto -> 229
    //   228: iconst_0
    //   229: ifne -> 249
    //   232: ldc 'Failed requirement.'
    //   234: astore #4
    //   236: new java/lang/IllegalArgumentException
    //   239: dup
    //   240: aload #4
    //   242: invokevirtual toString : ()Ljava/lang/String;
    //   245: invokespecial <init> : (Ljava/lang/String;)V
    //   248: athrow
    //   249: aload_0
    //   250: getfield root : Ljava/nio/file/Path;
    //   253: ldc 'secrets/app-lock.dpapi'
    //   255: invokeinterface resolve : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   260: astore_3
    //   261: aload_2
    //   262: checkcast java/lang/Iterable
    //   265: astore #5
    //   267: aconst_null
    //   268: astore #7
    //   270: iconst_0
    //   271: istore #8
    //   273: aload #5
    //   275: invokeinterface iterator : ()Ljava/util/Iterator;
    //   280: astore #9
    //   282: aload #9
    //   284: invokeinterface hasNext : ()Z
    //   289: ifeq -> 339
    //   292: aload #9
    //   294: invokeinterface next : ()Ljava/lang/Object;
    //   299: dup
    //   300: astore #10
    //   302: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   305: dup
    //   306: astore #6
    //   308: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   313: aload_3
    //   314: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   317: ifeq -> 282
    //   320: iload #8
    //   322: ifeq -> 329
    //   325: aconst_null
    //   326: goto -> 350
    //   329: aload #10
    //   331: astore #7
    //   333: iconst_1
    //   334: istore #8
    //   336: goto -> 282
    //   339: iload #8
    //   341: ifne -> 348
    //   344: aconst_null
    //   345: goto -> 350
    //   348: aload #7
    //   350: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   353: dup
    //   354: astore #4
    //   356: ifnull -> 369
    //   359: aload #4
    //   361: invokeinterface getDirectory : ()Z
    //   366: ifne -> 373
    //   369: iconst_1
    //   370: goto -> 374
    //   373: iconst_0
    //   374: ifne -> 394
    //   377: ldc 'Failed requirement.'
    //   379: astore #6
    //   381: new java/lang/IllegalArgumentException
    //   384: dup
    //   385: aload #6
    //   387: invokevirtual toString : ()Ljava/lang/String;
    //   390: invokespecial <init> : (Ljava/lang/String;)V
    //   393: athrow
    //   394: aload #4
    //   396: ifnonnull -> 468
    //   399: aload_2
    //   400: checkcast java/lang/Iterable
    //   403: dup
    //   404: astore #5
    //   406: checkcast java/util/Collection
    //   409: invokeinterface isEmpty : ()Z
    //   414: ifne -> 464
    //   417: aload #5
    //   419: invokeinterface iterator : ()Ljava/util/Iterator;
    //   424: astore #7
    //   426: aload #7
    //   428: invokeinterface hasNext : ()Z
    //   433: ifeq -> 464
    //   436: aload #7
    //   438: invokeinterface next : ()Ljava/lang/Object;
    //   443: dup
    //   444: astore #8
    //   446: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   449: dup
    //   450: astore #9
    //   452: invokeinterface getDirectory : ()Z
    //   457: ifne -> 426
    //   460: iconst_0
    //   461: goto -> 465
    //   464: iconst_1
    //   465: ifeq -> 472
    //   468: iconst_1
    //   469: goto -> 473
    //   472: iconst_0
    //   473: ifne -> 493
    //   476: ldc 'Failed requirement.'
    //   478: astore #6
    //   480: new java/lang/IllegalArgumentException
    //   483: dup
    //   484: aload #6
    //   486: invokevirtual toString : ()Ljava/lang/String;
    //   489: invokespecial <init> : (Ljava/lang/String;)V
    //   492: athrow
    //   493: aload #4
    //   495: ifnonnull -> 504
    //   498: invokestatic emptyList : ()Ljava/util/List;
    //   501: goto -> 617
    //   504: aload_2
    //   505: checkcast java/lang/Iterable
    //   508: dup
    //   509: astore #6
    //   511: astore #8
    //   513: new java/util/ArrayList
    //   516: dup
    //   517: invokespecial <init> : ()V
    //   520: checkcast java/util/Collection
    //   523: astore #9
    //   525: aload #8
    //   527: invokeinterface iterator : ()Ljava/util/Iterator;
    //   532: astore #6
    //   534: aload #6
    //   536: invokeinterface hasNext : ()Z
    //   541: ifeq -> 612
    //   544: aload #6
    //   546: invokeinterface next : ()Ljava/lang/Object;
    //   551: dup
    //   552: astore #7
    //   554: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   557: dup
    //   558: astore #8
    //   560: aload #4
    //   562: if_acmpeq -> 591
    //   565: aload #8
    //   567: invokeinterface getDirectory : ()Z
    //   572: ifeq -> 595
    //   575: aload_3
    //   576: aload #8
    //   578: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   583: invokeinterface startsWith : (Ljava/nio/file/Path;)Z
    //   588: ifeq -> 595
    //   591: iconst_1
    //   592: goto -> 596
    //   595: iconst_0
    //   596: ifeq -> 534
    //   599: aload #9
    //   601: aload #7
    //   603: invokeinterface add : (Ljava/lang/Object;)Z
    //   608: pop
    //   609: goto -> 534
    //   612: aload #9
    //   614: checkcast java/util/List
    //   617: astore #5
    //   619: aload_1
    //   620: invokeinterface validate : ()V
    //   625: aload_2
    //   626: checkcast java/lang/Iterable
    //   629: dup
    //   630: astore #6
    //   632: invokeinterface iterator : ()Ljava/util/Iterator;
    //   637: astore #8
    //   639: aload #8
    //   641: invokeinterface hasNext : ()Z
    //   646: ifeq -> 673
    //   649: aload #8
    //   651: invokeinterface next : ()Ljava/lang/Object;
    //   656: dup
    //   657: astore #9
    //   659: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   662: dup
    //   663: astore #10
    //   665: invokeinterface validate : ()V
    //   670: goto -> 639
    //   673: aload_2
    //   674: checkcast java/lang/Iterable
    //   677: dup
    //   678: astore #6
    //   680: astore #8
    //   682: new java/util/ArrayList
    //   685: dup
    //   686: invokespecial <init> : ()V
    //   689: checkcast java/util/Collection
    //   692: astore #9
    //   694: aload #8
    //   696: invokeinterface iterator : ()Ljava/util/Iterator;
    //   701: astore #6
    //   703: aload #6
    //   705: invokeinterface hasNext : ()Z
    //   710: ifeq -> 753
    //   713: aload #6
    //   715: invokeinterface next : ()Ljava/lang/Object;
    //   720: dup
    //   721: astore #7
    //   723: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   726: astore #8
    //   728: aload #5
    //   730: aload #8
    //   732: invokeinterface contains : (Ljava/lang/Object;)Z
    //   737: ifne -> 703
    //   740: aload #9
    //   742: aload #7
    //   744: invokeinterface add : (Ljava/lang/Object;)Z
    //   749: pop
    //   750: goto -> 703
    //   753: aload #9
    //   755: checkcast java/util/List
    //   758: checkcast java/lang/Iterable
    //   761: dup
    //   762: astore #6
    //   764: new com/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$$inlined$sortedByDescending$1
    //   767: dup
    //   768: invokespecial <init> : ()V
    //   771: checkcast java/util/Comparator
    //   774: invokestatic sortedWith : (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
    //   777: checkcast java/lang/Iterable
    //   780: dup
    //   781: astore #6
    //   783: invokeinterface iterator : ()Ljava/util/Iterator;
    //   788: astore #8
    //   790: aload #8
    //   792: invokeinterface hasNext : ()Z
    //   797: ifeq -> 996
    //   800: aload #8
    //   802: invokeinterface next : ()Ljava/lang/Object;
    //   807: dup
    //   808: astore #9
    //   810: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   813: dup
    //   814: astore #10
    //   816: aload #11
    //   818: dup
    //   819: aload_1
    //   820: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   823: aload #11
    //   825: aload_2
    //   826: putfield L$1 : Ljava/lang/Object;
    //   829: aload #11
    //   831: aload_3
    //   832: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   835: putfield L$2 : Ljava/lang/Object;
    //   838: aload #11
    //   840: aload #4
    //   842: putfield L$3 : Ljava/lang/Object;
    //   845: aload #11
    //   847: aload #5
    //   849: putfield L$4 : Ljava/lang/Object;
    //   852: aload #11
    //   854: aload #6
    //   856: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   859: putfield L$5 : Ljava/lang/Object;
    //   862: aload #11
    //   864: aload #8
    //   866: putfield L$6 : Ljava/lang/Object;
    //   869: aload #11
    //   871: aload #9
    //   873: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   876: putfield L$7 : Ljava/lang/Object;
    //   879: aload #11
    //   881: aload #10
    //   883: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   886: putfield L$8 : Ljava/lang/Object;
    //   889: aload #11
    //   891: iconst_1
    //   892: putfield label : I
    //   895: invokestatic deleteNode$20cbdd18 : (Lcom/aibrowser/desktop/security/DesktopResetNode;Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1;)Ljava/lang/Object;
    //   898: aload #12
    //   900: if_acmpne -> 993
    //   903: aload #12
    //   905: areturn
    //   906: aload #11
    //   908: getfield L$8 : Ljava/lang/Object;
    //   911: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   914: pop
    //   915: aload #11
    //   917: getfield L$7 : Ljava/lang/Object;
    //   920: pop
    //   921: aload #11
    //   923: getfield L$6 : Ljava/lang/Object;
    //   926: checkcast java/util/Iterator
    //   929: astore #8
    //   931: aload #11
    //   933: getfield L$5 : Ljava/lang/Object;
    //   936: checkcast java/lang/Iterable
    //   939: astore #6
    //   941: aload #11
    //   943: getfield L$4 : Ljava/lang/Object;
    //   946: checkcast java/util/List
    //   949: astore #5
    //   951: aload #11
    //   953: getfield L$3 : Ljava/lang/Object;
    //   956: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   959: astore #4
    //   961: aload #11
    //   963: getfield L$2 : Ljava/lang/Object;
    //   966: checkcast java/nio/file/Path
    //   969: astore_3
    //   970: aload #11
    //   972: getfield L$1 : Ljava/lang/Object;
    //   975: checkcast java/util/ArrayList
    //   978: astore_2
    //   979: aload #11
    //   981: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   984: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   987: astore_1
    //   988: aload #7
    //   990: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   993: goto -> 790
    //   996: aload_1
    //   997: aload #5
    //   999: astore #7
    //   1001: dup
    //   1002: astore #6
    //   1004: invokestatic listOf : (Ljava/lang/Object;)Ljava/util/List;
    //   1007: checkcast java/util/Collection
    //   1010: aload #7
    //   1012: checkcast java/lang/Iterable
    //   1015: invokestatic plus : (Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
    //   1018: checkcast java/lang/Iterable
    //   1021: dup
    //   1022: astore #6
    //   1024: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1029: astore #6
    //   1031: aload #6
    //   1033: invokeinterface hasNext : ()Z
    //   1038: ifeq -> 1485
    //   1041: aload #6
    //   1043: invokeinterface next : ()Ljava/lang/Object;
    //   1048: dup
    //   1049: astore #8
    //   1051: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1054: dup
    //   1055: astore #8
    //   1057: invokeinterface validate : ()V
    //   1062: aload #8
    //   1064: invokeinterface getDirectory : ()Z
    //   1069: ifeq -> 1482
    //   1072: aload #8
    //   1074: invokeinterface childNames : ()Ljava/util/List;
    //   1079: dup
    //   1080: astore #9
    //   1082: checkcast java/lang/Iterable
    //   1085: dup
    //   1086: astore #10
    //   1088: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1093: astore #13
    //   1095: aload #13
    //   1097: invokeinterface hasNext : ()Z
    //   1102: ifeq -> 1127
    //   1105: aload #13
    //   1107: invokeinterface next : ()Ljava/lang/Object;
    //   1112: dup
    //   1113: astore #10
    //   1115: checkcast java/lang/String
    //   1118: dup
    //   1119: astore #14
    //   1121: invokestatic requireDesktopWindowsLeaf : (Ljava/lang/String;)V
    //   1124: goto -> 1095
    //   1127: aload #9
    //   1129: checkcast java/lang/Iterable
    //   1132: dup
    //   1133: astore #9
    //   1135: astore #10
    //   1137: new java/util/ArrayList
    //   1140: dup
    //   1141: aload #9
    //   1143: bipush #10
    //   1145: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   1148: invokespecial <init> : (I)V
    //   1151: checkcast java/util/Collection
    //   1154: astore #14
    //   1156: aload #10
    //   1158: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1163: astore #9
    //   1165: aload #9
    //   1167: invokeinterface hasNext : ()Z
    //   1172: ifeq -> 1221
    //   1175: aload #9
    //   1177: invokeinterface next : ()Ljava/lang/Object;
    //   1182: astore #13
    //   1184: aload #14
    //   1186: aload #13
    //   1188: checkcast java/lang/String
    //   1191: astore #15
    //   1193: astore #16
    //   1195: aload #8
    //   1197: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   1202: aload #15
    //   1204: invokeinterface resolve : (Ljava/lang/String;)Ljava/nio/file/Path;
    //   1209: aload #16
    //   1211: swap
    //   1212: invokeinterface add : (Ljava/lang/Object;)Z
    //   1217: pop
    //   1218: goto -> 1165
    //   1221: aload #14
    //   1223: checkcast java/util/List
    //   1226: astore #10
    //   1228: aload #7
    //   1230: checkcast java/lang/Iterable
    //   1233: dup
    //   1234: astore #13
    //   1236: astore #14
    //   1238: new java/util/ArrayList
    //   1241: dup
    //   1242: invokespecial <init> : ()V
    //   1245: checkcast java/util/Collection
    //   1248: astore #9
    //   1250: aload #14
    //   1252: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1257: astore #13
    //   1259: aload #13
    //   1261: invokeinterface hasNext : ()Z
    //   1266: ifeq -> 1321
    //   1269: aload #13
    //   1271: invokeinterface next : ()Ljava/lang/Object;
    //   1276: dup
    //   1277: astore #15
    //   1279: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1282: dup
    //   1283: astore #14
    //   1285: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   1290: invokeinterface getParent : ()Ljava/nio/file/Path;
    //   1295: aload #8
    //   1297: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   1302: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1305: ifeq -> 1259
    //   1308: aload #9
    //   1310: aload #15
    //   1312: invokeinterface add : (Ljava/lang/Object;)Z
    //   1317: pop
    //   1318: goto -> 1259
    //   1321: aload #9
    //   1323: checkcast java/util/List
    //   1326: checkcast java/lang/Iterable
    //   1329: dup
    //   1330: astore #13
    //   1332: astore #14
    //   1334: new java/util/ArrayList
    //   1337: dup
    //   1338: aload #13
    //   1340: bipush #10
    //   1342: invokestatic collectionSizeOrDefault : (Ljava/lang/Iterable;I)I
    //   1345: invokespecial <init> : (I)V
    //   1348: checkcast java/util/Collection
    //   1351: astore #9
    //   1353: aload #14
    //   1355: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1360: astore #13
    //   1362: aload #13
    //   1364: invokeinterface hasNext : ()Z
    //   1369: ifeq -> 1411
    //   1372: aload #13
    //   1374: invokeinterface next : ()Ljava/lang/Object;
    //   1379: astore #15
    //   1381: aload #9
    //   1383: aload #15
    //   1385: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1388: astore #14
    //   1390: astore #16
    //   1392: aload #14
    //   1394: invokeinterface getPath : ()Ljava/nio/file/Path;
    //   1399: aload #16
    //   1401: swap
    //   1402: invokeinterface add : (Ljava/lang/Object;)Z
    //   1407: pop
    //   1408: goto -> 1362
    //   1411: aload #9
    //   1413: checkcast java/util/List
    //   1416: checkcast java/lang/Iterable
    //   1419: invokestatic toSet : (Ljava/lang/Iterable;)Ljava/util/Set;
    //   1422: astore #9
    //   1424: aload #10
    //   1426: invokeinterface size : ()I
    //   1431: aload #9
    //   1433: invokeinterface size : ()I
    //   1438: if_icmpne -> 1461
    //   1441: aload #10
    //   1443: checkcast java/lang/Iterable
    //   1446: invokestatic toSet : (Ljava/lang/Iterable;)Ljava/util/Set;
    //   1449: aload #9
    //   1451: invokestatic areEqual : (Ljava/lang/Object;Ljava/lang/Object;)Z
    //   1454: ifeq -> 1461
    //   1457: iconst_1
    //   1458: goto -> 1462
    //   1461: iconst_0
    //   1462: ifne -> 1482
    //   1465: ldc 'Failed requirement.'
    //   1467: astore #10
    //   1469: new java/lang/IllegalArgumentException
    //   1472: dup
    //   1473: aload #10
    //   1475: invokevirtual toString : ()Ljava/lang/String;
    //   1478: invokespecial <init> : (Ljava/lang/String;)V
    //   1481: athrow
    //   1482: goto -> 1031
    //   1485: aload #4
    //   1487: ifnull -> 1621
    //   1490: aload #4
    //   1492: aload #11
    //   1494: dup
    //   1495: aload_1
    //   1496: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   1499: aload #11
    //   1501: aload_2
    //   1502: putfield L$1 : Ljava/lang/Object;
    //   1505: aload #11
    //   1507: aload_3
    //   1508: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1511: putfield L$2 : Ljava/lang/Object;
    //   1514: aload #11
    //   1516: aload #4
    //   1518: putfield L$3 : Ljava/lang/Object;
    //   1521: aload #11
    //   1523: aload #5
    //   1525: putfield L$4 : Ljava/lang/Object;
    //   1528: aload #11
    //   1530: aconst_null
    //   1531: putfield L$5 : Ljava/lang/Object;
    //   1534: aload #11
    //   1536: aconst_null
    //   1537: putfield L$6 : Ljava/lang/Object;
    //   1540: aload #11
    //   1542: aconst_null
    //   1543: putfield L$7 : Ljava/lang/Object;
    //   1546: aload #11
    //   1548: aconst_null
    //   1549: putfield L$8 : Ljava/lang/Object;
    //   1552: aload #11
    //   1554: iconst_2
    //   1555: putfield label : I
    //   1558: invokestatic deleteNode$20cbdd18 : (Lcom/aibrowser/desktop/security/DesktopResetNode;Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1;)Ljava/lang/Object;
    //   1561: aload #12
    //   1563: if_acmpne -> 1621
    //   1566: aload #12
    //   1568: areturn
    //   1569: aload #11
    //   1571: getfield L$4 : Ljava/lang/Object;
    //   1574: checkcast java/util/List
    //   1577: astore #5
    //   1579: aload #11
    //   1581: getfield L$3 : Ljava/lang/Object;
    //   1584: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1587: astore #4
    //   1589: aload #11
    //   1591: getfield L$2 : Ljava/lang/Object;
    //   1594: checkcast java/nio/file/Path
    //   1597: astore_3
    //   1598: aload #11
    //   1600: getfield L$1 : Ljava/lang/Object;
    //   1603: checkcast java/util/ArrayList
    //   1606: astore_2
    //   1607: aload #11
    //   1609: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   1612: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1615: astore_1
    //   1616: aload #7
    //   1618: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   1621: aload #5
    //   1623: checkcast java/lang/Iterable
    //   1626: dup
    //   1627: astore #6
    //   1629: astore #8
    //   1631: new java/util/ArrayList
    //   1634: dup
    //   1635: invokespecial <init> : ()V
    //   1638: checkcast java/util/Collection
    //   1641: astore #9
    //   1643: aload #8
    //   1645: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1650: astore #6
    //   1652: aload #6
    //   1654: invokeinterface hasNext : ()Z
    //   1659: ifeq -> 1704
    //   1662: aload #6
    //   1664: invokeinterface next : ()Ljava/lang/Object;
    //   1669: dup
    //   1670: astore #7
    //   1672: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1675: dup
    //   1676: astore #8
    //   1678: aload #4
    //   1680: if_acmpne -> 1687
    //   1683: iconst_1
    //   1684: goto -> 1688
    //   1687: iconst_0
    //   1688: ifne -> 1652
    //   1691: aload #9
    //   1693: aload #7
    //   1695: invokeinterface add : (Ljava/lang/Object;)Z
    //   1700: pop
    //   1701: goto -> 1652
    //   1704: aload #9
    //   1706: checkcast java/util/List
    //   1709: checkcast java/lang/Iterable
    //   1712: dup
    //   1713: astore #6
    //   1715: new com/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$$inlined$sortedByDescending$2
    //   1718: dup
    //   1719: invokespecial <init> : ()V
    //   1722: checkcast java/util/Comparator
    //   1725: invokestatic sortedWith : (Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;
    //   1728: checkcast java/lang/Iterable
    //   1731: dup
    //   1732: astore #6
    //   1734: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1739: astore #8
    //   1741: aload #8
    //   1743: invokeinterface hasNext : ()Z
    //   1748: ifeq -> 1953
    //   1751: aload #8
    //   1753: invokeinterface next : ()Ljava/lang/Object;
    //   1758: dup
    //   1759: astore #9
    //   1761: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1764: dup
    //   1765: astore #10
    //   1767: aload #11
    //   1769: dup
    //   1770: aload_1
    //   1771: putfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   1774: aload #11
    //   1776: aload_2
    //   1777: putfield L$1 : Ljava/lang/Object;
    //   1780: aload #11
    //   1782: aload_3
    //   1783: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1786: putfield L$2 : Ljava/lang/Object;
    //   1789: aload #11
    //   1791: aload #4
    //   1793: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1796: putfield L$3 : Ljava/lang/Object;
    //   1799: aload #11
    //   1801: aload #5
    //   1803: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1806: putfield L$4 : Ljava/lang/Object;
    //   1809: aload #11
    //   1811: aload #6
    //   1813: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1816: putfield L$5 : Ljava/lang/Object;
    //   1819: aload #11
    //   1821: aload #8
    //   1823: putfield L$6 : Ljava/lang/Object;
    //   1826: aload #11
    //   1828: aload #9
    //   1830: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1833: putfield L$7 : Ljava/lang/Object;
    //   1836: aload #11
    //   1838: aload #10
    //   1840: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
    //   1843: putfield L$8 : Ljava/lang/Object;
    //   1846: aload #11
    //   1848: iconst_3
    //   1849: putfield label : I
    //   1852: invokestatic deleteNode$20cbdd18 : (Lcom/aibrowser/desktop/security/DesktopResetNode;Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$deletePinnedTree$1;)Ljava/lang/Object;
    //   1855: aload #12
    //   1857: if_acmpne -> 1950
    //   1860: aload #12
    //   1862: areturn
    //   1863: aload #11
    //   1865: getfield L$8 : Ljava/lang/Object;
    //   1868: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1871: pop
    //   1872: aload #11
    //   1874: getfield L$7 : Ljava/lang/Object;
    //   1877: pop
    //   1878: aload #11
    //   1880: getfield L$6 : Ljava/lang/Object;
    //   1883: checkcast java/util/Iterator
    //   1886: astore #8
    //   1888: aload #11
    //   1890: getfield L$5 : Ljava/lang/Object;
    //   1893: checkcast java/lang/Iterable
    //   1896: astore #6
    //   1898: aload #11
    //   1900: getfield L$4 : Ljava/lang/Object;
    //   1903: checkcast java/util/List
    //   1906: astore #5
    //   1908: aload #11
    //   1910: getfield L$3 : Ljava/lang/Object;
    //   1913: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1916: astore #4
    //   1918: aload #11
    //   1920: getfield L$2 : Ljava/lang/Object;
    //   1923: checkcast java/nio/file/Path
    //   1926: astore_3
    //   1927: aload #11
    //   1929: getfield L$1 : Ljava/lang/Object;
    //   1932: checkcast java/util/ArrayList
    //   1935: astore_2
    //   1936: aload #11
    //   1938: getfield L$0$5f790d9c : Lcom/aibrowser/desktop/security/DesktopResetNode;
    //   1941: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   1944: astore_1
    //   1945: aload #7
    //   1947: invokestatic throwOnFailure : (Ljava/lang/Object;)V
    //   1950: goto -> 1741
    //   1953: aload_1
    //   1954: invokeinterface validate : ()V
    //   1959: aload_1
    //   1960: invokeinterface childNames : ()Ljava/util/List;
    //   1965: invokeinterface isEmpty : ()Z
    //   1970: ifne -> 1990
    //   1973: ldc 'Failed requirement.'
    //   1975: astore #7
    //   1977: new java/lang/IllegalArgumentException
    //   1980: dup
    //   1981: aload #7
    //   1983: invokevirtual toString : ()Ljava/lang/String;
    //   1986: invokespecial <init> : (Ljava/lang/String;)V
    //   1989: athrow
    //   1990: aload_2
    //   1991: checkcast java/util/List
    //   1994: invokestatic asReversedMutable : (Ljava/util/List;)Ljava/util/List;
    //   1997: checkcast java/lang/Iterable
    //   2000: dup
    //   2001: astore_3
    //   2002: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2007: astore #5
    //   2009: aload #5
    //   2011: invokeinterface hasNext : ()Z
    //   2016: ifeq -> 2082
    //   2019: aload #5
    //   2021: invokeinterface next : ()Ljava/lang/Object;
    //   2026: dup
    //   2027: astore #6
    //   2029: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   2032: astore #7
    //   2034: aload_0
    //   2035: astore #9
    //   2037: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   2040: pop
    //   2041: aload #9
    //   2043: checkcast com/aibrowser/desktop/security/DesktopBrowserDataResetter
    //   2046: pop
    //   2047: aload #7
    //   2049: invokeinterface close : ()V
    //   2054: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   2057: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2060: pop
    //   2061: goto -> 2009
    //   2064: astore #6
    //   2066: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   2069: pop
    //   2070: aload #6
    //   2072: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   2075: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2078: pop
    //   2079: goto -> 2009
    //   2082: goto -> 2172
    //   2085: astore_3
    //   2086: aload_2
    //   2087: checkcast java/util/List
    //   2090: invokestatic asReversedMutable : (Ljava/util/List;)Ljava/util/List;
    //   2093: checkcast java/lang/Iterable
    //   2096: dup
    //   2097: astore #4
    //   2099: invokeinterface iterator : ()Ljava/util/Iterator;
    //   2104: astore #6
    //   2106: aload #6
    //   2108: invokeinterface hasNext : ()Z
    //   2113: ifeq -> 2170
    //   2116: aload #6
    //   2118: invokeinterface next : ()Ljava/lang/Object;
    //   2123: dup
    //   2124: astore #7
    //   2126: checkcast com/aibrowser/desktop/security/DesktopResetNode
    //   2129: astore #8
    //   2131: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   2134: pop
    //   2135: aload #8
    //   2137: invokeinterface close : ()V
    //   2142: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   2145: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2148: pop
    //   2149: goto -> 2106
    //   2152: astore #7
    //   2154: getstatic kotlin/Result.Companion : Lkotlin/Result$Companion;
    //   2157: pop
    //   2158: aload #7
    //   2160: invokestatic createFailure : (Ljava/lang/Throwable;)Ljava/lang/Object;
    //   2163: invokestatic constructor-impl : (Ljava/lang/Object;)Ljava/lang/Object;
    //   2166: pop
    //   2167: goto -> 2106
    //   2170: aload_3
    //   2171: athrow
    //   2172: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   2175: areturn
    //   2176: new java/lang/IllegalStateException
    //   2179: dup
    //   2180: ldc 'call to 'resume' before 'invoke' with coroutine'
    //   2182: invokespecial <init> : (Ljava/lang/String;)V
    //   2185: athrow
    // Exception table:
    //   from	to	target	type
    //   109	898	2085	finally
    //   988	1561	2085	finally
    //   1616	1855	2085	finally
    //   1945	1990	2085	finally
    //   2037	2061	2064	java/lang/Throwable
    //   2131	2149	2152	java/lang/Throwable
  }
  
  private static Object deleteNode$20cbdd18(DesktopResetNode paramDesktopResetNode, Continuation<? super Unit> paramContinuation) {
    String str;
    JobKt.ensureActive(paramContinuation.getContext());
    paramDesktopResetNode.validate();
    if (paramDesktopResetNode.getDirectory() && !paramDesktopResetNode.childNames().isEmpty()) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    str.delete();
    str.close();
    return Unit.INSTANCE;
  }
  
  private final void collect(DesktopResetNode paramDesktopResetNode, List<DesktopResetNode> paramList, int paramInt) {
    String str;
    if (!((paramInt <= 128 && paramList.size() <= 100000) ? 1 : 0)) {
      String str1 = "Failed requirement.";
      throw new IllegalArgumentException(str1.toString());
    } 
    paramDesktopResetNode.validate();
    List<DesktopResetNode> list = paramDesktopResetNode.children();
    paramList.addAll(list);
    if (!((paramList.size() <= 100000) ? 1 : 0)) {
      str = "Failed requirement.";
      throw new IllegalArgumentException(str.toString());
    } 
    Iterator<DesktopResetNode> iterator = (list = list).iterator();
    while (iterator.hasNext()) {
      DesktopResetNode desktopResetNode;
      if (!(((desktopResetNode = (DesktopResetNode)(desktopResetNode = (DesktopResetNode)iterator.next())).getPath().isAbsolute() && Intrinsics.areEqual(desktopResetNode.getPath(), desktopResetNode.getPath().normalize()) && Intrinsics.areEqual(desktopResetNode.getPath().getParent(), str.getPath())) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      if (!((!Intrinsics.areEqual(desktopResetNode.getPath(), this.root) && desktopResetNode.getPath().startsWith(this.root)) ? 1 : 0)) {
        str = "Failed requirement.";
        throw new IllegalArgumentException(str.toString());
      } 
      desktopResetNode.validate();
      if (desktopResetNode.getDirectory())
        collect(desktopResetNode, paramList, paramInt + 1); 
    } 
  }
  
  @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000,\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\020\013\n\000\n\002\030\002\n\002\020\002\n\002\b\002\b\003\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J7\020\004\032\0020\0052\034\020\006\032\030\b\001\022\n\022\b\022\004\022\0020\t0\b\022\006\022\004\030\0010\0010\0072\f\020\n\032\b\022\004\022\0020\f0\013¢\006\002\020\r¨\006\016"}, d2 = {"Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter$Companion;", "", "<init>", "()V", "windows", "Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;", "closeAndJoin", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "requestExit", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lcom/aibrowser/desktop/security/DesktopBrowserDataResetter;", "AI Browser:desktop-app"})
  public static final class Companion {
    private Companion() {}
    
    public static DesktopBrowserDataResetter windows(Function1<? super Continuation<? super Boolean>, ? extends Object> param1Function1, Function0<Unit> param1Function0) {
      Intrinsics.checkNotNullParameter(param1Function1, "closeAndJoin");
      Intrinsics.checkNotNullParameter(param1Function0, "requestExit");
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
      return new DesktopBrowserDataResetter(DesktopDirectories.applicationData(browserEdition, path1), path1, CollectionsKt.plus(CollectionsKt.listOf((Object[])arrayOfPath), iterable1), WindowsDesktopResetFileSystem.INSTANCE, param1Function1, param1Function0, browserEdition);
    }
  }
  
  @DebugMetadata(f = "AI", l = {133, 137, 138}, nl = {442, 138, 448}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8"}, n = {"opened", "nodes", "credentialPath", "credential", "reserved", "$this$forEach$iv", "element$iv", "it", "opened", "nodes", "credentialPath", "credential", "reserved", "opened", "nodes", "credentialPath", "credential", "reserved", "$this$forEach$iv", "element$iv", "it"}, m = "deletePinnedTree", c = "com.aibrowser.desktop.security.DesktopBrowserDataResetter", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopBrowserDataResetter$deletePinnedTree$1 extends ContinuationImpl {
    DesktopResetNode L$0$5f790d9c;
    
    Object L$1;
    
    Object L$2;
    
    Object L$3;
    
    Object L$4;
    
    Object L$5;
    
    Object L$6;
    
    Object L$7;
    
    Object L$8;
    
    int label;
    
    DesktopBrowserDataResetter$deletePinnedTree$1(Continuation<? super DesktopBrowserDataResetter$deletePinnedTree$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopBrowserDataResetter.this.deletePinnedTree(null, (Continuation)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {95, 97}, nl = {96, 104}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"permit", "permit"}, m = "reset", c = "com.aibrowser.desktop.security.DesktopBrowserDataResetter", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
  static final class DesktopBrowserDataResetter$reset$1 extends ContinuationImpl {
    Object L$0;
    
    int label;
    
    DesktopBrowserDataResetter$reset$1(Continuation<? super DesktopBrowserDataResetter$reset$1> param1Continuation) {
      super(param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      this.result = param1Object;
      this.label |= Integer.MIN_VALUE;
      return DesktopBrowserDataResetter.this.reset(null, (Continuation<? super DesktopBrowserResetResult>)this);
    }
  }
  
  @DebugMetadata(f = "AI", l = {101}, nl = {102}, i = {0}, s = {"L$1"}, n = {"opened"}, m = "invokeSuspend", c = "com.aibrowser.desktop.security.DesktopBrowserDataResetter$reset$2", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\n\n\000\n\002\020\002\n\002\030\002\020\000\032\0020\001*\0020\002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
  static final class DesktopBrowserDataResetter$reset$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private Object L$0;
    
    private Object L$1;
    
    private int label;
    
    DesktopBrowserDataResetter$reset$2(Continuation<? super DesktopBrowserDataResetter$reset$2> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      DesktopResetNode desktopResetNode;
      AutoCloseable autoCloseable;
      Object object1;
      Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
        case 0:
          ResultKt.throwOnFailure(param1Object);
          DesktopBrowserDataResetter.access$validateLocation(DesktopBrowserDataResetter.this);
          desktopResetNode = DesktopBrowserDataResetter.this.files.openRoot(DesktopBrowserDataResetter.this.root);
          param1Object = DesktopBrowserDataResetter.this;
          object1 = null;
          try {
            DesktopResetNode desktopResetNode1;
            if (!((Intrinsics.areEqual((desktopResetNode1 = desktopResetNode).getPath(), ((DesktopBrowserDataResetter)param1Object).root) && desktopResetNode1.getDirectory()) ? 1 : 0)) {
              param1Object = "Failed requirement.";
              throw new IllegalArgumentException(param1Object.toString());
            } 
            this.L$0 = desktopResetNode;
            this.L$1 = SpillingKt.nullOutSpilledVariable(desktopResetNode1);
            this.label = 1;
            if (param1Object.deletePinnedTree(desktopResetNode1, (Continuation<? super Unit>)this) == object2)
              return object2; 
          } catch (Throwable throwable) {
            object1 = param1Object = null;
            throw param1Object;
          } finally {
            AutoCloseableKt.closeFinally(desktopResetNode, (Throwable)object1);
          } 
          return Unit.INSTANCE;
        case 1:
          (DesktopResetNode)this.L$1;
          object1 = null;
          autoCloseable = (AutoCloseable)this.L$0;
          ResultKt.throwOnFailure(param1Object);
          AutoCloseableKt.closeFinally(autoCloseable, null);
      } 
      throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      return (Continuation<Unit>)new DesktopBrowserDataResetter$reset$2((Continuation)param1Continuation);
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\security\DesktopBrowserDataResetter.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */