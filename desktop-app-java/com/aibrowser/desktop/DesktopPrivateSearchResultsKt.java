package com.aibrowser.desktop;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.grid.GridItemSpan;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridSpanKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ImageKt;
import androidx.compose.material.icons.filled.NewspaperKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProduceStateScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.aibrowser.desktop.model.DesktopBrowserState;
import com.aibrowser.desktop.search.DesktopSearchCategory;
import com.aibrowser.desktop.search.DesktopSearchCitation;
import com.aibrowser.desktop.search.DesktopSearchResearchAnswer;
import com.aibrowser.desktop.search.DesktopSearchResult;
import java.awt.image.BufferedImage;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000x\n\000\n\002\020\b\n\000\n\002\030\002\n\002\b\003\n\002\020\016\n\000\n\002\020\t\n\002\b\002\n\002\020\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\000\n\002\030\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\006\n\002\030\002\n\002\b\b\n\002\030\002\n\002\b\n\n\002\030\002\n\002\b\003\n\002\020 \n\002\b\007\n\002\030\002\032\027\020\000\032\0020\0012\006\020\002\032\0020\003H\000¢\006\004\b\004\020\005\032\031\020\006\032\004\030\0010\0072\b\020\b\032\004\030\0010\tH\000¢\006\002\020\n\0329\020\013\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\b\b\002\020\021\032\0020\022H\001b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020\023\032V\020\030\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\0222\035\020\031\032\031\022\004\022\0020\033\022\004\022\0020\020\022\004\022\0020\f0\032¢\006\002\b\024H\003b\002\b\024b\f\b\035\022\b\b\036\022\004\b\b(\037¢\006\002\020\034\0327\020 \032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\022H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020!\0327\020\"\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\0202\006\020\021\032\0020\022H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020!\032\034\020#\032\0020\f*\0020$2\006\020\r\032\0020\0162\006\020\017\032\0020\020H\002\032/\020%\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020'\032/\020(\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020'\032/\020)\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020'\032/\020*\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020'\032?\020+\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\0202\006\020\021\032\0020\0222\006\020,\032\0020-H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020.\032'\020/\032\0020\f2\006\020&\032\0020\033H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\0200\032'\0201\032\0020\f2\006\0202\032\0020\007H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\0203\032'\0204\032\0020\f2\006\020&\032\0020\033H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\0200\032/\0205\032\0020\f2\006\020&\032\0020\0332\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020'\032/\0206\032\0020\f2\006\0207\032\002082\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\0209\0325\020:\032\0020\f2\f\020;\032\b\022\004\022\0020\0070<2\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020=\032/\020>\032\0020\f2\006\020\r\032\0020\0162\006\020\017\032\0020\020H\003b\002\b\024b\f\b\025\022\b\b\026\022\004\b\b(\027¢\006\002\020?\032\020\020@\032\0020\0072\006\020A\032\0020\007H\002¨\006B²\006\f\020C\032\004\030\0010DX\002"}, d2 = {"privateSearchImageColumnCount", "", "width", "Landroidx/compose/ui/unit/Dp;", "privateSearchImageColumnCount-0680j_4", "(F)I", "formatSearchDuration", "", "seconds", "", "(Ljava/lang/Long;)Ljava/lang/String;", "DesktopPrivateSearchResults", "", "state", "Lcom/aibrowser/desktop/model/DesktopBrowserState;", "actions", "Lcom/aibrowser/desktop/DesktopPrivateSearchActions;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "StandardResults", "card", "Lkotlin/Function2;", "Lcom/aibrowser/desktop/search/DesktopSearchResult;", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]", "ImageResults", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "VideoResults", "contextItems", "Landroidx/compose/foundation/lazy/LazyListScope;", "WebResultCard", "result", "(Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/runtime/Composer;I)V", "NewsResultCard", "ImageResultCard", "VideoResultCard", "SearchThumbnail", "placeholder", "Landroidx/compose/ui/graphics/vector/ImageVector;", "(Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)V", "ResultOrigin", "(Lcom/aibrowser/desktop/search/DesktopSearchResult;Landroidx/compose/runtime/Composer;I)V", "ResultTitle", "title", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "ResultMetadata", "ResultActions", "ResearchAnswer", "answer", "Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;", "(Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/runtime/Composer;I)V", "RelatedSearches", "queries", "", "(Ljava/util/List;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/runtime/Composer;I)V", "Pagination", "(Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/runtime/Composer;I)V", "resultOrigin", "value", "AI Browser:desktop-app", "thumbnail", "Ljava/awt/image/BufferedImage;"})
public final class DesktopPrivateSearchResultsKt {
  public static final void DesktopPrivateSearchResults(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, Composer paramComposer, int paramInt1, int paramInt2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'state'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'actions'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc -1678458011
    //   15: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   20: astore_3
    //   21: iload #4
    //   23: istore #6
    //   25: iload #4
    //   27: bipush #6
    //   29: iand
    //   30: ifne -> 71
    //   33: iload #6
    //   35: iload #4
    //   37: bipush #8
    //   39: iand
    //   40: ifne -> 53
    //   43: aload_3
    //   44: aload_0
    //   45: invokeinterface changed : (Ljava/lang/Object;)Z
    //   50: goto -> 60
    //   53: aload_3
    //   54: aload_0
    //   55: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   60: ifeq -> 67
    //   63: iconst_4
    //   64: goto -> 68
    //   67: iconst_2
    //   68: ior
    //   69: istore #6
    //   71: iload #4
    //   73: bipush #48
    //   75: iand
    //   76: ifne -> 119
    //   79: iload #6
    //   81: iload #4
    //   83: bipush #64
    //   85: iand
    //   86: ifne -> 99
    //   89: aload_3
    //   90: aload_1
    //   91: invokeinterface changed : (Ljava/lang/Object;)Z
    //   96: goto -> 106
    //   99: aload_3
    //   100: aload_1
    //   101: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   106: ifeq -> 114
    //   109: bipush #32
    //   111: goto -> 116
    //   114: bipush #16
    //   116: ior
    //   117: istore #6
    //   119: iload #5
    //   121: iconst_4
    //   122: iand
    //   123: ifeq -> 134
    //   126: iload #6
    //   128: sipush #384
    //   131: goto -> 164
    //   134: iload #4
    //   136: sipush #384
    //   139: iand
    //   140: ifne -> 167
    //   143: iload #6
    //   145: aload_3
    //   146: aload_2
    //   147: invokeinterface changed : (Ljava/lang/Object;)Z
    //   152: ifeq -> 161
    //   155: sipush #256
    //   158: goto -> 164
    //   161: sipush #128
    //   164: ior
    //   165: istore #6
    //   167: aload_3
    //   168: iload #6
    //   170: sipush #147
    //   173: iand
    //   174: sipush #146
    //   177: if_icmpeq -> 184
    //   180: iconst_1
    //   181: goto -> 185
    //   184: iconst_0
    //   185: iload #6
    //   187: iconst_1
    //   188: iand
    //   189: invokeinterface shouldExecute : (ZI)Z
    //   194: ifeq -> 603
    //   197: iload #5
    //   199: iconst_4
    //   200: iand
    //   201: ifeq -> 211
    //   204: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   207: checkcast androidx/compose/ui/Modifier
    //   210: astore_2
    //   211: aload_0
    //   212: invokevirtual getPrivateSearchCategory : ()Lcom/aibrowser/desktop/search/DesktopSearchCategory;
    //   215: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   218: swap
    //   219: invokevirtual ordinal : ()I
    //   222: iaload
    //   223: tableswitch default -> 578, 1 -> 252, 2 -> 371, 3 -> 490, 4 -> 534
    //   252: aload_3
    //   253: ldc 1909562015
    //   255: invokeinterface startReplaceGroup : (I)V
    //   260: aload_0
    //   261: aload_1
    //   262: aload_2
    //   263: ldc 'private-search-web-results'
    //   265: invokestatic testTag : (Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;
    //   268: aload_3
    //   269: dup
    //   270: astore #7
    //   272: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   277: dup
    //   278: astore #8
    //   280: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   283: pop
    //   284: invokestatic getEmpty : ()Ljava/lang/Object;
    //   287: if_acmpne -> 328
    //   290: astore #10
    //   292: astore #9
    //   294: astore #8
    //   296: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$DesktopPrivateSearchResults$1$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$DesktopPrivateSearchResults$1$1;
    //   299: checkcast kotlin/reflect/KFunction
    //   302: astore #11
    //   304: aload #8
    //   306: aload #9
    //   308: aload #10
    //   310: aload #11
    //   312: astore #8
    //   314: aload #7
    //   316: aload #8
    //   318: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   323: aload #8
    //   325: goto -> 330
    //   328: aload #8
    //   330: checkcast kotlin/reflect/KFunction
    //   333: dup
    //   334: astore #7
    //   336: checkcast kotlin/jvm/functions/Function4
    //   339: aload_3
    //   340: sipush #3072
    //   343: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   346: ior
    //   347: bipush #14
    //   349: iload #6
    //   351: iand
    //   352: ior
    //   353: bipush #112
    //   355: iload #6
    //   357: iand
    //   358: ior
    //   359: invokestatic StandardResults : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V
    //   362: aload_3
    //   363: invokeinterface endReplaceGroup : ()V
    //   368: goto -> 600
    //   371: aload_3
    //   372: ldc 1909568225
    //   374: invokeinterface startReplaceGroup : (I)V
    //   379: aload_0
    //   380: aload_1
    //   381: aload_2
    //   382: ldc 'private-search-news-results'
    //   384: invokestatic testTag : (Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;
    //   387: aload_3
    //   388: dup
    //   389: astore #7
    //   391: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   396: dup
    //   397: astore #8
    //   399: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   402: pop
    //   403: invokestatic getEmpty : ()Ljava/lang/Object;
    //   406: if_acmpne -> 447
    //   409: astore #10
    //   411: astore #9
    //   413: astore #8
    //   415: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$DesktopPrivateSearchResults$2$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$DesktopPrivateSearchResults$2$1;
    //   418: checkcast kotlin/reflect/KFunction
    //   421: astore #11
    //   423: aload #8
    //   425: aload #9
    //   427: aload #10
    //   429: aload #11
    //   431: astore #8
    //   433: aload #7
    //   435: aload #8
    //   437: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   442: aload #8
    //   444: goto -> 449
    //   447: aload #8
    //   449: checkcast kotlin/reflect/KFunction
    //   452: dup
    //   453: astore #7
    //   455: checkcast kotlin/jvm/functions/Function4
    //   458: aload_3
    //   459: sipush #3072
    //   462: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   465: ior
    //   466: bipush #14
    //   468: iload #6
    //   470: iand
    //   471: ior
    //   472: bipush #112
    //   474: iload #6
    //   476: iand
    //   477: ior
    //   478: invokestatic StandardResults : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V
    //   481: aload_3
    //   482: invokeinterface endReplaceGroup : ()V
    //   487: goto -> 600
    //   490: aload_3
    //   491: ldc 1909574526
    //   493: invokeinterface startReplaceGroup : (I)V
    //   498: aload_0
    //   499: aload_1
    //   500: aload_2
    //   501: ldc 'private-search-image-grid'
    //   503: invokestatic testTag : (Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;
    //   506: aload_3
    //   507: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   510: bipush #14
    //   512: iload #6
    //   514: iand
    //   515: ior
    //   516: bipush #112
    //   518: iload #6
    //   520: iand
    //   521: ior
    //   522: invokestatic ImageResults : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   525: aload_3
    //   526: invokeinterface endReplaceGroup : ()V
    //   531: goto -> 600
    //   534: aload_3
    //   535: ldc 1909579745
    //   537: invokeinterface startReplaceGroup : (I)V
    //   542: aload_0
    //   543: aload_1
    //   544: aload_2
    //   545: ldc 'private-search-video-results'
    //   547: invokestatic testTag : (Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;
    //   550: aload_3
    //   551: getstatic com/aibrowser/desktop/model/DesktopBrowserState.$stable : I
    //   554: bipush #14
    //   556: iload #6
    //   558: iand
    //   559: ior
    //   560: bipush #112
    //   562: iload #6
    //   564: iand
    //   565: ior
    //   566: invokestatic VideoResults : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   569: aload_3
    //   570: invokeinterface endReplaceGroup : ()V
    //   575: goto -> 600
    //   578: aload_3
    //   579: ldc 1909560252
    //   581: invokeinterface startReplaceGroup : (I)V
    //   586: aload_3
    //   587: invokeinterface endReplaceGroup : ()V
    //   592: new kotlin/NoWhenBranchMatchedException
    //   595: dup
    //   596: invokespecial <init> : ()V
    //   599: athrow
    //   600: goto -> 609
    //   603: aload_3
    //   604: invokeinterface skipToGroupEnd : ()V
    //   609: aload_3
    //   610: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   615: dup
    //   616: ifnull -> 637
    //   619: aload_0
    //   620: aload_1
    //   621: aload_2
    //   622: iload #4
    //   624: iload #5
    //   626: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;II)Lkotlin/jvm/functions/Function2;
    //   631: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   636: return
    //   637: pop
    //   638: return
  }
  
  private static final void StandardResults(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, Function4<? super DesktopSearchResult, ? super DesktopPrivateSearchActions, ? super Composer, ? super Integer, Unit> paramFunction4, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -1495016170
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #6
    //   25: iload #5
    //   27: bipush #8
    //   29: iand
    //   30: ifne -> 44
    //   33: aload #4
    //   35: aload_0
    //   36: invokeinterface changed : (Ljava/lang/Object;)Z
    //   41: goto -> 52
    //   44: aload #4
    //   46: aload_0
    //   47: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #6
    //   63: iload #5
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 113
    //   71: iload #6
    //   73: iload #5
    //   75: bipush #64
    //   77: iand
    //   78: ifne -> 92
    //   81: aload #4
    //   83: aload_1
    //   84: invokeinterface changed : (Ljava/lang/Object;)Z
    //   89: goto -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: ifeq -> 108
    //   103: bipush #32
    //   105: goto -> 110
    //   108: bipush #16
    //   110: ior
    //   111: istore #6
    //   113: iload #5
    //   115: sipush #384
    //   118: iand
    //   119: ifne -> 147
    //   122: iload #6
    //   124: aload #4
    //   126: aload_2
    //   127: invokeinterface changed : (Ljava/lang/Object;)Z
    //   132: ifeq -> 141
    //   135: sipush #256
    //   138: goto -> 144
    //   141: sipush #128
    //   144: ior
    //   145: istore #6
    //   147: iload #5
    //   149: sipush #3072
    //   152: iand
    //   153: ifne -> 181
    //   156: iload #6
    //   158: aload #4
    //   160: aload_3
    //   161: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   166: ifeq -> 175
    //   169: sipush #2048
    //   172: goto -> 178
    //   175: sipush #1024
    //   178: ior
    //   179: istore #6
    //   181: aload #4
    //   183: iload #6
    //   185: sipush #1171
    //   188: iand
    //   189: sipush #1170
    //   192: if_icmpeq -> 199
    //   195: iconst_1
    //   196: goto -> 200
    //   199: iconst_0
    //   200: iload #6
    //   202: iconst_1
    //   203: iand
    //   204: invokeinterface shouldExecute : (ZI)Z
    //   209: ifeq -> 444
    //   212: aload_2
    //   213: fconst_0
    //   214: iconst_1
    //   215: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   218: aconst_null
    //   219: fconst_0
    //   220: fconst_0
    //   221: fconst_0
    //   222: ldc 24.0
    //   224: invokestatic constructor-impl : (F)F
    //   227: bipush #7
    //   229: invokestatic PaddingValues-a9UjIt4$default$7a11cd6c : (FFFFI)Landroidx/compose/foundation/layout/PaddingValues;
    //   232: iconst_0
    //   233: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   236: pop
    //   237: ldc 10.0
    //   239: invokestatic constructor-impl : (F)F
    //   242: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   245: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   248: aconst_null
    //   249: aconst_null
    //   250: iconst_0
    //   251: aconst_null
    //   252: aload #4
    //   254: astore #7
    //   256: iload #6
    //   258: bipush #14
    //   260: iand
    //   261: iconst_4
    //   262: if_icmpeq -> 284
    //   265: iload #6
    //   267: bipush #8
    //   269: iand
    //   270: ifeq -> 288
    //   273: aload #4
    //   275: aload_0
    //   276: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   281: ifeq -> 288
    //   284: iconst_1
    //   285: goto -> 289
    //   288: iconst_0
    //   289: iload #6
    //   291: bipush #112
    //   293: iand
    //   294: bipush #32
    //   296: if_icmpeq -> 318
    //   299: iload #6
    //   301: bipush #64
    //   303: iand
    //   304: ifeq -> 322
    //   307: aload #4
    //   309: aload_1
    //   310: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   315: ifeq -> 322
    //   318: iconst_1
    //   319: goto -> 323
    //   322: iconst_0
    //   323: ior
    //   324: iload #6
    //   326: sipush #7168
    //   329: iand
    //   330: sipush #2048
    //   333: if_icmpne -> 340
    //   336: iconst_1
    //   337: goto -> 341
    //   340: iconst_0
    //   341: ior
    //   342: istore #6
    //   344: aload #7
    //   346: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   351: astore #8
    //   353: iload #6
    //   355: ifne -> 370
    //   358: aload #8
    //   360: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   363: pop
    //   364: invokestatic getEmpty : ()Ljava/lang/Object;
    //   367: if_acmpne -> 422
    //   370: pop
    //   371: pop
    //   372: pop
    //   373: pop
    //   374: astore #9
    //   376: pop
    //   377: astore #8
    //   379: pop
    //   380: astore #6
    //   382: aload_0
    //   383: aload_1
    //   384: aload_3
    //   385: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function1;
    //   390: astore #10
    //   392: aload #6
    //   394: aconst_null
    //   395: aload #8
    //   397: iconst_0
    //   398: aload #9
    //   400: aconst_null
    //   401: aconst_null
    //   402: iconst_0
    //   403: aconst_null
    //   404: aload #10
    //   406: astore #6
    //   408: aload #7
    //   410: aload #6
    //   412: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   417: aload #6
    //   419: goto -> 424
    //   422: aload #8
    //   424: checkcast kotlin/jvm/functions/Function1
    //   427: dup
    //   428: astore #6
    //   430: aload #4
    //   432: sipush #24960
    //   435: sipush #490
    //   438: invokestatic LazyColumn : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V
    //   441: goto -> 451
    //   444: aload #4
    //   446: invokeinterface skipToGroupEnd : ()V
    //   451: aload #4
    //   453: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   458: dup
    //   459: ifnull -> 479
    //   462: aload_0
    //   463: aload_1
    //   464: aload_2
    //   465: aload_3
    //   466: iload #5
    //   468: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;I)Lkotlin/jvm/functions/Function2;
    //   473: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   478: return
    //   479: pop
    //   480: return
  }
  
  private static final void ImageResults(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc -1629173771
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #5
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 59
    //   21: iload #5
    //   23: iload #4
    //   25: bipush #8
    //   27: iand
    //   28: ifne -> 41
    //   31: aload_3
    //   32: aload_0
    //   33: invokeinterface changed : (Ljava/lang/Object;)Z
    //   38: goto -> 48
    //   41: aload_3
    //   42: aload_0
    //   43: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   48: ifeq -> 55
    //   51: iconst_4
    //   52: goto -> 56
    //   55: iconst_2
    //   56: ior
    //   57: istore #5
    //   59: iload #4
    //   61: bipush #48
    //   63: iand
    //   64: ifne -> 107
    //   67: iload #5
    //   69: iload #4
    //   71: bipush #64
    //   73: iand
    //   74: ifne -> 87
    //   77: aload_3
    //   78: aload_1
    //   79: invokeinterface changed : (Ljava/lang/Object;)Z
    //   84: goto -> 94
    //   87: aload_3
    //   88: aload_1
    //   89: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   94: ifeq -> 102
    //   97: bipush #32
    //   99: goto -> 104
    //   102: bipush #16
    //   104: ior
    //   105: istore #5
    //   107: iload #4
    //   109: sipush #384
    //   112: iand
    //   113: ifne -> 140
    //   116: iload #5
    //   118: aload_3
    //   119: aload_2
    //   120: invokeinterface changed : (Ljava/lang/Object;)Z
    //   125: ifeq -> 134
    //   128: sipush #256
    //   131: goto -> 137
    //   134: sipush #128
    //   137: ior
    //   138: istore #5
    //   140: aload_3
    //   141: iload #5
    //   143: sipush #147
    //   146: iand
    //   147: sipush #146
    //   150: if_icmpeq -> 157
    //   153: iconst_1
    //   154: goto -> 158
    //   157: iconst_0
    //   158: iload #5
    //   160: iconst_1
    //   161: iand
    //   162: invokeinterface shouldExecute : (ZI)Z
    //   167: ifeq -> 209
    //   170: aload_2
    //   171: fconst_0
    //   172: iconst_1
    //   173: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   176: aconst_null
    //   177: iconst_0
    //   178: ldc -1783499553
    //   180: iconst_1
    //   181: aload_0
    //   182: aload_1
    //   183: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   188: aload_3
    //   189: bipush #54
    //   191: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   194: checkcast kotlin/jvm/functions/Function3
    //   197: aload_3
    //   198: sipush #3072
    //   201: bipush #6
    //   203: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   206: goto -> 215
    //   209: aload_3
    //   210: invokeinterface skipToGroupEnd : ()V
    //   215: aload_3
    //   216: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   221: dup
    //   222: ifnull -> 241
    //   225: aload_0
    //   226: aload_1
    //   227: aload_2
    //   228: iload #4
    //   230: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;I)Lkotlin/jvm/functions/Function2;
    //   235: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   240: return
    //   241: pop
    //   242: return
  }
  
  private static final void VideoResults(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_3
    //   1: ldc 1238632661
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_3
    //   9: iload #4
    //   11: istore #5
    //   13: iload #4
    //   15: bipush #6
    //   17: iand
    //   18: ifne -> 59
    //   21: iload #5
    //   23: iload #4
    //   25: bipush #8
    //   27: iand
    //   28: ifne -> 41
    //   31: aload_3
    //   32: aload_0
    //   33: invokeinterface changed : (Ljava/lang/Object;)Z
    //   38: goto -> 48
    //   41: aload_3
    //   42: aload_0
    //   43: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   48: ifeq -> 55
    //   51: iconst_4
    //   52: goto -> 56
    //   55: iconst_2
    //   56: ior
    //   57: istore #5
    //   59: iload #4
    //   61: bipush #48
    //   63: iand
    //   64: ifne -> 107
    //   67: iload #5
    //   69: iload #4
    //   71: bipush #64
    //   73: iand
    //   74: ifne -> 87
    //   77: aload_3
    //   78: aload_1
    //   79: invokeinterface changed : (Ljava/lang/Object;)Z
    //   84: goto -> 94
    //   87: aload_3
    //   88: aload_1
    //   89: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   94: ifeq -> 102
    //   97: bipush #32
    //   99: goto -> 104
    //   102: bipush #16
    //   104: ior
    //   105: istore #5
    //   107: iload #4
    //   109: sipush #384
    //   112: iand
    //   113: ifne -> 140
    //   116: iload #5
    //   118: aload_3
    //   119: aload_2
    //   120: invokeinterface changed : (Ljava/lang/Object;)Z
    //   125: ifeq -> 134
    //   128: sipush #256
    //   131: goto -> 137
    //   134: sipush #128
    //   137: ior
    //   138: istore #5
    //   140: aload_3
    //   141: iload #5
    //   143: sipush #147
    //   146: iand
    //   147: sipush #146
    //   150: if_icmpeq -> 157
    //   153: iconst_1
    //   154: goto -> 158
    //   157: iconst_0
    //   158: iload #5
    //   160: iconst_1
    //   161: iand
    //   162: invokeinterface shouldExecute : (ZI)Z
    //   167: ifeq -> 209
    //   170: aload_2
    //   171: fconst_0
    //   172: iconst_1
    //   173: invokestatic fillMaxSize$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   176: aconst_null
    //   177: iconst_0
    //   178: ldc 1084306879
    //   180: iconst_1
    //   181: aload_0
    //   182: aload_1
    //   183: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   188: aload_3
    //   189: bipush #54
    //   191: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   194: checkcast kotlin/jvm/functions/Function3
    //   197: aload_3
    //   198: sipush #3072
    //   201: bipush #6
    //   203: invokestatic BoxWithConstraints : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   206: goto -> 215
    //   209: aload_3
    //   210: invokeinterface skipToGroupEnd : ()V
    //   215: aload_3
    //   216: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   221: dup
    //   222: ifnull -> 241
    //   225: aload_0
    //   226: aload_1
    //   227: aload_2
    //   228: iload #4
    //   230: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;I)Lkotlin/jvm/functions/Function2;
    //   235: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   240: return
    //   241: pop
    //   242: return
  }
  
  private static final void WebResultCard(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -742187710
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 343
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: iconst_0
    //   142: aconst_null
    //   143: aconst_null
    //   144: aconst_null
    //   145: aload_2
    //   146: astore #5
    //   148: iload #4
    //   150: bipush #112
    //   152: iand
    //   153: bipush #32
    //   155: if_icmpeq -> 176
    //   158: iload #4
    //   160: bipush #64
    //   162: iand
    //   163: ifeq -> 180
    //   166: aload_2
    //   167: aload_1
    //   168: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   173: ifeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #4
    //   183: bipush #14
    //   185: iand
    //   186: iconst_4
    //   187: if_icmpeq -> 208
    //   190: iload #4
    //   192: bipush #8
    //   194: iand
    //   195: ifeq -> 212
    //   198: aload_2
    //   199: aload_0
    //   200: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   205: ifeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: ior
    //   214: istore #4
    //   216: aload #5
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: astore #6
    //   225: iload #4
    //   227: ifne -> 242
    //   230: aload #6
    //   232: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   235: pop
    //   236: invokestatic getEmpty : ()Ljava/lang/Object;
    //   239: if_acmpne -> 281
    //   242: pop
    //   243: pop
    //   244: pop
    //   245: pop
    //   246: astore #4
    //   248: aload_1
    //   249: aload_0
    //   250: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   255: astore #6
    //   257: aload #4
    //   259: iconst_0
    //   260: aconst_null
    //   261: aconst_null
    //   262: aconst_null
    //   263: aload #6
    //   265: astore #4
    //   267: aload #5
    //   269: aload #4
    //   271: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   276: aload #4
    //   278: goto -> 283
    //   281: aload #6
    //   283: checkcast kotlin/jvm/functions/Function0
    //   286: dup
    //   287: astore #4
    //   289: bipush #15
    //   291: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   294: ldc 18.0
    //   296: invokestatic constructor-impl : (F)F
    //   299: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   302: checkcast androidx/compose/ui/graphics/Shape
    //   305: lconst_0
    //   306: lconst_0
    //   307: fconst_1
    //   308: invokestatic constructor-impl : (F)F
    //   311: fconst_0
    //   312: aconst_null
    //   313: ldc -571027129
    //   315: iconst_1
    //   316: aload_0
    //   317: aload_1
    //   318: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function2;
    //   323: aload_2
    //   324: bipush #54
    //   326: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   329: checkcast kotlin/jvm/functions/Function2
    //   332: aload_2
    //   333: ldc 12607488
    //   335: bipush #108
    //   337: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   340: goto -> 349
    //   343: aload_2
    //   344: invokeinterface skipToGroupEnd : ()V
    //   349: aload_2
    //   350: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   355: dup
    //   356: ifnull -> 373
    //   359: aload_0
    //   360: aload_1
    //   361: iload_3
    //   362: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   367: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   372: return
    //   373: pop
    //   374: return
  }
  
  private static final void NewsResultCard(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 543481479
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 343
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: iconst_0
    //   142: aconst_null
    //   143: aconst_null
    //   144: aconst_null
    //   145: aload_2
    //   146: astore #5
    //   148: iload #4
    //   150: bipush #112
    //   152: iand
    //   153: bipush #32
    //   155: if_icmpeq -> 176
    //   158: iload #4
    //   160: bipush #64
    //   162: iand
    //   163: ifeq -> 180
    //   166: aload_2
    //   167: aload_1
    //   168: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   173: ifeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #4
    //   183: bipush #14
    //   185: iand
    //   186: iconst_4
    //   187: if_icmpeq -> 208
    //   190: iload #4
    //   192: bipush #8
    //   194: iand
    //   195: ifeq -> 212
    //   198: aload_2
    //   199: aload_0
    //   200: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   205: ifeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: ior
    //   214: istore #4
    //   216: aload #5
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: astore #6
    //   225: iload #4
    //   227: ifne -> 242
    //   230: aload #6
    //   232: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   235: pop
    //   236: invokestatic getEmpty : ()Ljava/lang/Object;
    //   239: if_acmpne -> 281
    //   242: pop
    //   243: pop
    //   244: pop
    //   245: pop
    //   246: astore #4
    //   248: aload_1
    //   249: aload_0
    //   250: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   255: astore #6
    //   257: aload #4
    //   259: iconst_0
    //   260: aconst_null
    //   261: aconst_null
    //   262: aconst_null
    //   263: aload #6
    //   265: astore #4
    //   267: aload #5
    //   269: aload #4
    //   271: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   276: aload #4
    //   278: goto -> 283
    //   281: aload #6
    //   283: checkcast kotlin/jvm/functions/Function0
    //   286: dup
    //   287: astore #4
    //   289: bipush #15
    //   291: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   294: ldc 18.0
    //   296: invokestatic constructor-impl : (F)F
    //   299: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   302: checkcast androidx/compose/ui/graphics/Shape
    //   305: lconst_0
    //   306: lconst_0
    //   307: fconst_1
    //   308: invokestatic constructor-impl : (F)F
    //   311: fconst_0
    //   312: aconst_null
    //   313: ldc 1554492194
    //   315: iconst_1
    //   316: aload_0
    //   317: aload_1
    //   318: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function2;
    //   323: aload_2
    //   324: bipush #54
    //   326: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   329: checkcast kotlin/jvm/functions/Function2
    //   332: aload_2
    //   333: ldc 12607488
    //   335: bipush #108
    //   337: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   340: goto -> 349
    //   343: aload_2
    //   344: invokeinterface skipToGroupEnd : ()V
    //   349: aload_2
    //   350: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   355: dup
    //   356: ifnull -> 373
    //   359: aload_0
    //   360: aload_1
    //   361: iload_3
    //   362: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   367: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   372: return
    //   373: pop
    //   374: return
  }
  
  private static final void ImageResultCard(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 17682715
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 343
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: iconst_0
    //   142: aconst_null
    //   143: aconst_null
    //   144: aconst_null
    //   145: aload_2
    //   146: astore #5
    //   148: iload #4
    //   150: bipush #112
    //   152: iand
    //   153: bipush #32
    //   155: if_icmpeq -> 176
    //   158: iload #4
    //   160: bipush #64
    //   162: iand
    //   163: ifeq -> 180
    //   166: aload_2
    //   167: aload_1
    //   168: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   173: ifeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #4
    //   183: bipush #14
    //   185: iand
    //   186: iconst_4
    //   187: if_icmpeq -> 208
    //   190: iload #4
    //   192: bipush #8
    //   194: iand
    //   195: ifeq -> 212
    //   198: aload_2
    //   199: aload_0
    //   200: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   205: ifeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: ior
    //   214: istore #4
    //   216: aload #5
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: astore #6
    //   225: iload #4
    //   227: ifne -> 242
    //   230: aload #6
    //   232: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   235: pop
    //   236: invokestatic getEmpty : ()Ljava/lang/Object;
    //   239: if_acmpne -> 281
    //   242: pop
    //   243: pop
    //   244: pop
    //   245: pop
    //   246: astore #4
    //   248: aload_1
    //   249: aload_0
    //   250: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   255: astore #6
    //   257: aload #4
    //   259: iconst_0
    //   260: aconst_null
    //   261: aconst_null
    //   262: aconst_null
    //   263: aload #6
    //   265: astore #4
    //   267: aload #5
    //   269: aload #4
    //   271: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   276: aload #4
    //   278: goto -> 283
    //   281: aload #6
    //   283: checkcast kotlin/jvm/functions/Function0
    //   286: dup
    //   287: astore #4
    //   289: bipush #15
    //   291: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   294: ldc 16.0
    //   296: invokestatic constructor-impl : (F)F
    //   299: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   302: checkcast androidx/compose/ui/graphics/Shape
    //   305: lconst_0
    //   306: lconst_0
    //   307: fconst_1
    //   308: invokestatic constructor-impl : (F)F
    //   311: fconst_0
    //   312: aconst_null
    //   313: ldc 1294243808
    //   315: iconst_1
    //   316: aload_0
    //   317: aload_1
    //   318: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function2;
    //   323: aload_2
    //   324: bipush #54
    //   326: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   329: checkcast kotlin/jvm/functions/Function2
    //   332: aload_2
    //   333: ldc 12607488
    //   335: bipush #108
    //   337: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   340: goto -> 349
    //   343: aload_2
    //   344: invokeinterface skipToGroupEnd : ()V
    //   349: aload_2
    //   350: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   355: dup
    //   356: ifnull -> 373
    //   359: aload_0
    //   360: aload_1
    //   361: iload_3
    //   362: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   367: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   372: return
    //   373: pop
    //   374: return
  }
  
  private static final void VideoResultCard(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1563900411
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 343
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: iconst_0
    //   142: aconst_null
    //   143: aconst_null
    //   144: aconst_null
    //   145: aload_2
    //   146: astore #5
    //   148: iload #4
    //   150: bipush #112
    //   152: iand
    //   153: bipush #32
    //   155: if_icmpeq -> 176
    //   158: iload #4
    //   160: bipush #64
    //   162: iand
    //   163: ifeq -> 180
    //   166: aload_2
    //   167: aload_1
    //   168: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   173: ifeq -> 180
    //   176: iconst_1
    //   177: goto -> 181
    //   180: iconst_0
    //   181: iload #4
    //   183: bipush #14
    //   185: iand
    //   186: iconst_4
    //   187: if_icmpeq -> 208
    //   190: iload #4
    //   192: bipush #8
    //   194: iand
    //   195: ifeq -> 212
    //   198: aload_2
    //   199: aload_0
    //   200: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   205: ifeq -> 212
    //   208: iconst_1
    //   209: goto -> 213
    //   212: iconst_0
    //   213: ior
    //   214: istore #4
    //   216: aload #5
    //   218: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   223: astore #6
    //   225: iload #4
    //   227: ifne -> 242
    //   230: aload #6
    //   232: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   235: pop
    //   236: invokestatic getEmpty : ()Ljava/lang/Object;
    //   239: if_acmpne -> 281
    //   242: pop
    //   243: pop
    //   244: pop
    //   245: pop
    //   246: astore #4
    //   248: aload_1
    //   249: aload_0
    //   250: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   255: astore #6
    //   257: aload #4
    //   259: iconst_0
    //   260: aconst_null
    //   261: aconst_null
    //   262: aconst_null
    //   263: aload #6
    //   265: astore #4
    //   267: aload #5
    //   269: aload #4
    //   271: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   276: aload #4
    //   278: goto -> 283
    //   281: aload #6
    //   283: checkcast kotlin/jvm/functions/Function0
    //   286: dup
    //   287: astore #4
    //   289: bipush #15
    //   291: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   294: ldc 18.0
    //   296: invokestatic constructor-impl : (F)F
    //   299: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   302: checkcast androidx/compose/ui/graphics/Shape
    //   305: lconst_0
    //   306: lconst_0
    //   307: fconst_1
    //   308: invokestatic constructor-impl : (F)F
    //   311: fconst_0
    //   312: aconst_null
    //   313: ldc -1454505792
    //   315: iconst_1
    //   316: aload_0
    //   317: aload_1
    //   318: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function2;
    //   323: aload_2
    //   324: bipush #54
    //   326: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   329: checkcast kotlin/jvm/functions/Function2
    //   332: aload_2
    //   333: ldc 12607488
    //   335: bipush #108
    //   337: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   340: goto -> 349
    //   343: aload_2
    //   344: invokeinterface skipToGroupEnd : ()V
    //   349: aload_2
    //   350: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   355: dup
    //   356: ifnull -> 373
    //   359: aload_0
    //   360: aload_1
    //   361: iload_3
    //   362: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   367: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   372: return
    //   373: pop
    //   374: return
  }
  
  private static final void SearchThumbnail(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, ImageVector paramImageVector, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: ldc -805499124
    //   4: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   9: astore #4
    //   11: iload #5
    //   13: istore #6
    //   15: iload #5
    //   17: bipush #6
    //   19: iand
    //   20: ifne -> 63
    //   23: iload #6
    //   25: iload #5
    //   27: bipush #8
    //   29: iand
    //   30: ifne -> 44
    //   33: aload #4
    //   35: aload_0
    //   36: invokeinterface changed : (Ljava/lang/Object;)Z
    //   41: goto -> 52
    //   44: aload #4
    //   46: aload_0
    //   47: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   52: ifeq -> 59
    //   55: iconst_4
    //   56: goto -> 60
    //   59: iconst_2
    //   60: ior
    //   61: istore #6
    //   63: iload #5
    //   65: bipush #48
    //   67: iand
    //   68: ifne -> 113
    //   71: iload #6
    //   73: iload #5
    //   75: bipush #64
    //   77: iand
    //   78: ifne -> 92
    //   81: aload #4
    //   83: aload_1
    //   84: invokeinterface changed : (Ljava/lang/Object;)Z
    //   89: goto -> 100
    //   92: aload #4
    //   94: aload_1
    //   95: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   100: ifeq -> 108
    //   103: bipush #32
    //   105: goto -> 110
    //   108: bipush #16
    //   110: ior
    //   111: istore #6
    //   113: iload #5
    //   115: sipush #384
    //   118: iand
    //   119: ifne -> 147
    //   122: iload #6
    //   124: aload #4
    //   126: aload_2
    //   127: invokeinterface changed : (Ljava/lang/Object;)Z
    //   132: ifeq -> 141
    //   135: sipush #256
    //   138: goto -> 144
    //   141: sipush #128
    //   144: ior
    //   145: istore #6
    //   147: iload #5
    //   149: sipush #3072
    //   152: iand
    //   153: ifne -> 181
    //   156: iload #6
    //   158: aload #4
    //   160: aload_3
    //   161: invokeinterface changed : (Ljava/lang/Object;)Z
    //   166: ifeq -> 175
    //   169: sipush #2048
    //   172: goto -> 178
    //   175: sipush #1024
    //   178: ior
    //   179: istore #6
    //   181: aload #4
    //   183: iload #6
    //   185: sipush #1171
    //   188: iand
    //   189: sipush #1170
    //   192: if_icmpeq -> 199
    //   195: iconst_1
    //   196: goto -> 200
    //   199: iconst_0
    //   200: iload #6
    //   202: iconst_1
    //   203: iand
    //   204: invokeinterface shouldExecute : (ZI)Z
    //   209: ifeq -> 803
    //   212: aconst_null
    //   213: aload_0
    //   214: invokevirtual getThumbnailUrl : ()Ljava/lang/String;
    //   217: aload #4
    //   219: astore #8
    //   221: iload #6
    //   223: bipush #14
    //   225: iand
    //   226: iconst_4
    //   227: if_icmpeq -> 249
    //   230: iload #6
    //   232: bipush #8
    //   234: iand
    //   235: ifeq -> 253
    //   238: aload #4
    //   240: aload_0
    //   241: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   246: ifeq -> 253
    //   249: iconst_1
    //   250: goto -> 254
    //   253: iconst_0
    //   254: iload #6
    //   256: bipush #112
    //   258: iand
    //   259: bipush #32
    //   261: if_icmpeq -> 283
    //   264: iload #6
    //   266: bipush #64
    //   268: iand
    //   269: ifeq -> 287
    //   272: aload #4
    //   274: aload_1
    //   275: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   280: ifeq -> 287
    //   283: iconst_1
    //   284: goto -> 288
    //   287: iconst_0
    //   288: ior
    //   289: istore #7
    //   291: aload #8
    //   293: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   298: astore #9
    //   300: iload #7
    //   302: ifne -> 317
    //   305: aload #9
    //   307: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   310: pop
    //   311: invokestatic getEmpty : ()Ljava/lang/Object;
    //   314: if_acmpne -> 356
    //   317: astore #7
    //   319: pop
    //   320: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1
    //   323: dup
    //   324: aload_0
    //   325: aload_1
    //   326: aconst_null
    //   327: invokespecial <init> : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lkotlin/coroutines/Continuation;)V
    //   330: checkcast kotlin/jvm/functions/Function2
    //   333: astore #9
    //   335: aconst_null
    //   336: aload #7
    //   338: aload #9
    //   340: astore #7
    //   342: aload #8
    //   344: aload #7
    //   346: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   351: aload #7
    //   353: goto -> 358
    //   356: aload #9
    //   358: checkcast kotlin/jvm/functions/Function2
    //   361: dup
    //   362: astore #7
    //   364: aload #4
    //   366: bipush #6
    //   368: invokestatic produceState : (Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;
    //   371: dup
    //   372: astore #7
    //   374: invokestatic SearchThumbnail$lambda$1 : (Landroidx/compose/runtime/State;)Ljava/awt/image/BufferedImage;
    //   377: ifnull -> 470
    //   380: aload #4
    //   382: ldc -641744517
    //   384: invokeinterface startReplaceGroup : (I)V
    //   389: aload #7
    //   391: invokestatic SearchThumbnail$lambda$1 : (Landroidx/compose/runtime/State;)Ljava/awt/image/BufferedImage;
    //   394: dup
    //   395: ifnonnull -> 416
    //   398: pop
    //   399: ldc 'Required value was null.'
    //   401: astore #8
    //   403: new java/lang/IllegalArgumentException
    //   406: dup
    //   407: aload #8
    //   409: invokevirtual toString : ()Ljava/lang/String;
    //   412: invokespecial <init> : (Ljava/lang/String;)V
    //   415: athrow
    //   416: invokestatic toComposeImageBitmap : (Ljava/awt/image/BufferedImage;)Landroidx/compose/ui/graphics/ImageBitmap;
    //   419: aload_0
    //   420: invokevirtual getTitle : ()Ljava/lang/String;
    //   423: aload_2
    //   424: ldc 12.0
    //   426: invokestatic constructor-impl : (F)F
    //   429: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   432: checkcast androidx/compose/ui/graphics/Shape
    //   435: invokestatic clip : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;
    //   438: aconst_null
    //   439: getstatic androidx/compose/ui/layout/ContentScale.Companion : Landroidx/compose/ui/layout/ContentScale$Companion;
    //   442: pop
    //   443: invokestatic getCrop : ()Landroidx/compose/ui/layout/ContentScale;
    //   446: fconst_0
    //   447: aconst_null
    //   448: iconst_0
    //   449: aload #4
    //   451: sipush #24576
    //   454: sipush #232
    //   457: invokestatic Image-5h-nEew : (Landroidx/compose/ui/graphics/ImageBitmap;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;ILandroidx/compose/runtime/Composer;II)V
    //   460: aload #4
    //   462: invokeinterface endReplaceGroup : ()V
    //   467: goto -> 800
    //   470: aload #4
    //   472: ldc -641513195
    //   474: invokeinterface startReplaceGroup : (I)V
    //   479: aload_2
    //   480: ldc 12.0
    //   482: invokestatic constructor-impl : (F)F
    //   485: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   488: checkcast androidx/compose/ui/graphics/Shape
    //   491: invokestatic clip : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;
    //   494: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   497: pop
    //   498: aload #4
    //   500: bipush #6
    //   502: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   505: invokevirtual getSurfaceVariant-0d7_KjU : ()J
    //   508: aconst_null
    //   509: iconst_2
    //   510: invokestatic background-bw27NRU$default$166757a0 : (Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;I)Landroidx/compose/ui/Modifier;
    //   513: ldc 'private-search-missing-thumbnail'
    //   515: invokestatic testTag : (Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;
    //   518: astore #7
    //   520: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   523: pop
    //   524: invokestatic getCenter : ()Landroidx/compose/ui/Alignment;
    //   527: astore #8
    //   529: aload #4
    //   531: astore #9
    //   533: aload #8
    //   535: iconst_0
    //   536: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   539: astore #8
    //   541: aload #7
    //   543: astore #7
    //   545: aload #8
    //   547: astore #8
    //   549: aload #9
    //   551: dup
    //   552: astore #9
    //   554: iconst_0
    //   555: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   558: invokestatic hashCode : (J)I
    //   561: istore #10
    //   563: aload #9
    //   565: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   570: astore #11
    //   572: aload #9
    //   574: aload #7
    //   576: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   579: astore #7
    //   581: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   584: pop
    //   585: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   588: astore #12
    //   590: aload #9
    //   592: dup
    //   593: astore #9
    //   595: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   600: instanceof androidx/compose/runtime/Applier
    //   603: ifne -> 609
    //   606: invokestatic invalidApplier : ()V
    //   609: aload #9
    //   611: invokeinterface startReusableNode : ()V
    //   616: aload #9
    //   618: invokeinterface getInserting : ()Z
    //   623: ifeq -> 638
    //   626: aload #9
    //   628: aload #12
    //   630: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   635: goto -> 645
    //   638: aload #9
    //   640: invokeinterface useNode : ()V
    //   645: aload #9
    //   647: dup
    //   648: astore #12
    //   650: dup
    //   651: astore #12
    //   653: aload #8
    //   655: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   658: pop
    //   659: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   662: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   665: aload #12
    //   667: aload #11
    //   669: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   672: pop
    //   673: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   676: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   679: aload #12
    //   681: iload #10
    //   683: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   686: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   689: pop
    //   690: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   693: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   696: aload #12
    //   698: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   701: pop
    //   702: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   705: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   708: aload #12
    //   710: aload #7
    //   712: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   715: pop
    //   716: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   719: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   722: aload #9
    //   724: astore #7
    //   726: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   729: aload #7
    //   731: astore #7
    //   733: checkcast androidx/compose/foundation/layout/BoxScope
    //   736: pop
    //   737: aload_3
    //   738: ldc 'Thumbnail unavailable'
    //   740: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   743: checkcast androidx/compose/ui/Modifier
    //   746: ldc 34.0
    //   748: invokestatic constructor-impl : (F)F
    //   751: invokestatic size-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   754: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   757: pop
    //   758: aload #7
    //   760: bipush #6
    //   762: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   765: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   768: aload #7
    //   770: sipush #432
    //   773: bipush #14
    //   775: iload #6
    //   777: bipush #9
    //   779: ishr
    //   780: iand
    //   781: ior
    //   782: iconst_0
    //   783: invokestatic Icon-ww6aTOc : (Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V
    //   786: aload #9
    //   788: invokeinterface endNode : ()V
    //   793: aload #4
    //   795: invokeinterface endReplaceGroup : ()V
    //   800: goto -> 810
    //   803: aload #4
    //   805: invokeinterface skipToGroupEnd : ()V
    //   810: aload #4
    //   812: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   817: dup
    //   818: ifnull -> 838
    //   821: aload_0
    //   822: aload_1
    //   823: aload_2
    //   824: aload_3
    //   825: iload #5
    //   827: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;I)Lkotlin/jvm/functions/Function2;
    //   832: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   837: return
    //   838: pop
    //   839: return
  }
  
  private static final void ResultOrigin(DesktopSearchResult paramDesktopSearchResult, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 42999974
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_1
    //   9: iload_2
    //   10: istore_3
    //   11: iload_2
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 53
    //   18: iload_3
    //   19: iload_2
    //   20: bipush #8
    //   22: iand
    //   23: ifne -> 36
    //   26: aload_1
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: goto -> 43
    //   36: aload_1
    //   37: aload_0
    //   38: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   43: ifeq -> 50
    //   46: iconst_4
    //   47: goto -> 51
    //   50: iconst_2
    //   51: ior
    //   52: istore_3
    //   53: aload_1
    //   54: iload_3
    //   55: iconst_3
    //   56: iand
    //   57: iconst_2
    //   58: if_icmpeq -> 65
    //   61: iconst_1
    //   62: goto -> 66
    //   65: iconst_0
    //   66: iload_3
    //   67: iconst_1
    //   68: iand
    //   69: invokeinterface shouldExecute : (ZI)Z
    //   74: ifeq -> 146
    //   77: aload_0
    //   78: invokevirtual getUrl : ()Ljava/lang/String;
    //   81: invokestatic resultOrigin : (Ljava/lang/String;)Ljava/lang/String;
    //   84: astore_3
    //   85: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   88: pop
    //   89: aload_1
    //   90: bipush #6
    //   92: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   95: invokevirtual getLabelMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   98: astore #4
    //   100: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   103: pop
    //   104: aload_1
    //   105: bipush #6
    //   107: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   110: invokevirtual getOnSurfaceVariant-0d7_KjU : ()J
    //   113: lstore #6
    //   115: aload_3
    //   116: aconst_null
    //   117: lload #6
    //   119: aconst_null
    //   120: lconst_0
    //   121: aconst_null
    //   122: aconst_null
    //   123: aconst_null
    //   124: lconst_0
    //   125: aconst_null
    //   126: aconst_null
    //   127: lconst_0
    //   128: iconst_0
    //   129: iconst_0
    //   130: iconst_0
    //   131: iconst_0
    //   132: aconst_null
    //   133: aload #4
    //   135: aload_1
    //   136: iconst_0
    //   137: iconst_0
    //   138: ldc 131066
    //   140: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   143: goto -> 152
    //   146: aload_1
    //   147: invokeinterface skipToGroupEnd : ()V
    //   152: aload_1
    //   153: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   158: dup
    //   159: ifnull -> 175
    //   162: aload_0
    //   163: iload_2
    //   164: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;I)Lkotlin/jvm/functions/Function2;
    //   169: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   174: return
    //   175: pop
    //   176: return
  }
  
  private static final void ResultTitle(String paramString, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc 490192420
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_1
    //   9: iload_2
    //   10: istore_3
    //   11: iload_2
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 36
    //   18: iload_3
    //   19: aload_1
    //   20: aload_0
    //   21: invokeinterface changed : (Ljava/lang/Object;)Z
    //   26: ifeq -> 33
    //   29: iconst_4
    //   30: goto -> 34
    //   33: iconst_2
    //   34: ior
    //   35: istore_3
    //   36: aload_1
    //   37: iload_3
    //   38: iconst_3
    //   39: iand
    //   40: iconst_2
    //   41: if_icmpeq -> 48
    //   44: iconst_1
    //   45: goto -> 49
    //   48: iconst_0
    //   49: iload_3
    //   50: iconst_1
    //   51: iand
    //   52: invokeinterface shouldExecute : (ZI)Z
    //   57: ifeq -> 149
    //   60: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   63: pop
    //   64: aload_1
    //   65: bipush #6
    //   67: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   70: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   73: astore #4
    //   75: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   78: pop
    //   79: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   82: astore #5
    //   84: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   87: pop
    //   88: invokestatic access$getEllipsis$cp : ()I
    //   91: istore #6
    //   93: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   96: pop
    //   97: aload_1
    //   98: bipush #6
    //   100: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   103: invokevirtual getPrimary-0d7_KjU : ()J
    //   106: lstore #7
    //   108: aload_0
    //   109: aconst_null
    //   110: lload #7
    //   112: aconst_null
    //   113: lconst_0
    //   114: aconst_null
    //   115: aload #5
    //   117: aconst_null
    //   118: lconst_0
    //   119: aconst_null
    //   120: aconst_null
    //   121: lconst_0
    //   122: iload #6
    //   124: iconst_0
    //   125: iconst_2
    //   126: iconst_0
    //   127: aconst_null
    //   128: aload #4
    //   130: aload_1
    //   131: ldc 1572864
    //   133: bipush #14
    //   135: iload_3
    //   136: iand
    //   137: ior
    //   138: sipush #24960
    //   141: ldc 110522
    //   143: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   146: goto -> 155
    //   149: aload_1
    //   150: invokeinterface skipToGroupEnd : ()V
    //   155: aload_1
    //   156: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   161: dup
    //   162: ifnull -> 178
    //   165: aload_0
    //   166: iload_2
    //   167: <illegal opcode> invoke : (Ljava/lang/String;I)Lkotlin/jvm/functions/Function2;
    //   172: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   177: return
    //   178: pop
    //   179: return
  }
  
  private static final void ResultMetadata(DesktopSearchResult paramDesktopSearchResult, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_1
    //   1: ldc -45508291
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_1
    //   9: iload_2
    //   10: istore_3
    //   11: iload_2
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 53
    //   18: iload_3
    //   19: iload_2
    //   20: bipush #8
    //   22: iand
    //   23: ifne -> 36
    //   26: aload_1
    //   27: aload_0
    //   28: invokeinterface changed : (Ljava/lang/Object;)Z
    //   33: goto -> 43
    //   36: aload_1
    //   37: aload_0
    //   38: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   43: ifeq -> 50
    //   46: iconst_4
    //   47: goto -> 51
    //   50: iconst_2
    //   51: ior
    //   52: istore_3
    //   53: aload_1
    //   54: iload_3
    //   55: iconst_3
    //   56: iand
    //   57: iconst_2
    //   58: if_icmpeq -> 65
    //   61: iconst_1
    //   62: goto -> 66
    //   65: iconst_0
    //   66: iload_3
    //   67: iconst_1
    //   68: iand
    //   69: invokeinterface shouldExecute : (ZI)Z
    //   74: ifeq -> 330
    //   77: iconst_4
    //   78: anewarray java/lang/String
    //   81: dup
    //   82: astore #4
    //   84: iconst_0
    //   85: aload_0
    //   86: invokevirtual getSource : ()Ljava/lang/String;
    //   89: aastore
    //   90: aload #4
    //   92: iconst_1
    //   93: aload_0
    //   94: invokevirtual getAuthor : ()Ljava/lang/String;
    //   97: aastore
    //   98: aload #4
    //   100: iconst_2
    //   101: aload_0
    //   102: invokevirtual getPublishedDate : ()Ljava/lang/String;
    //   105: aastore
    //   106: aload #4
    //   108: iconst_3
    //   109: aload_0
    //   110: invokevirtual getResolution : ()Ljava/lang/String;
    //   113: aastore
    //   114: aload #4
    //   116: invokestatic listOfNotNull : ([Ljava/lang/Object;)Ljava/util/List;
    //   119: checkcast java/lang/Iterable
    //   122: dup
    //   123: astore #4
    //   125: astore_3
    //   126: new java/util/ArrayList
    //   129: dup
    //   130: invokespecial <init> : ()V
    //   133: checkcast java/util/Collection
    //   136: astore #4
    //   138: aload_3
    //   139: invokeinterface iterator : ()Ljava/util/Iterator;
    //   144: astore_3
    //   145: aload_3
    //   146: invokeinterface hasNext : ()Z
    //   151: ifeq -> 199
    //   154: aload_3
    //   155: invokeinterface next : ()Ljava/lang/Object;
    //   160: dup
    //   161: astore #5
    //   163: checkcast java/lang/String
    //   166: dup
    //   167: astore #6
    //   169: checkcast java/lang/CharSequence
    //   172: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   175: ifne -> 182
    //   178: iconst_1
    //   179: goto -> 183
    //   182: iconst_0
    //   183: ifeq -> 145
    //   186: aload #4
    //   188: aload #5
    //   190: invokeinterface add : (Ljava/lang/Object;)Z
    //   195: pop
    //   196: goto -> 145
    //   199: aload #4
    //   201: checkcast java/util/List
    //   204: checkcast java/lang/Iterable
    //   207: ldc ' · '
    //   209: checkcast java/lang/CharSequence
    //   212: aconst_null
    //   213: aconst_null
    //   214: iconst_0
    //   215: aconst_null
    //   216: aconst_null
    //   217: bipush #62
    //   219: aconst_null
    //   220: invokestatic joinToString$default : (Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
    //   223: dup
    //   224: astore_3
    //   225: checkcast java/lang/CharSequence
    //   228: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   231: ifne -> 238
    //   234: iconst_1
    //   235: goto -> 239
    //   238: iconst_0
    //   239: ifeq -> 313
    //   242: aload_1
    //   243: ldc 1472429563
    //   245: invokeinterface startReplaceGroup : (I)V
    //   250: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   253: pop
    //   254: aload_1
    //   255: bipush #6
    //   257: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   260: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   263: astore #4
    //   265: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   268: pop
    //   269: invokestatic access$getEllipsis$cp : ()I
    //   272: istore #5
    //   274: aload_3
    //   275: aconst_null
    //   276: lconst_0
    //   277: aconst_null
    //   278: lconst_0
    //   279: aconst_null
    //   280: aconst_null
    //   281: aconst_null
    //   282: lconst_0
    //   283: aconst_null
    //   284: aconst_null
    //   285: lconst_0
    //   286: iload #5
    //   288: iconst_0
    //   289: iconst_1
    //   290: iconst_0
    //   291: aconst_null
    //   292: aload #4
    //   294: aload_1
    //   295: iconst_0
    //   296: sipush #24960
    //   299: ldc 110590
    //   301: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   304: aload_1
    //   305: invokeinterface endReplaceGroup : ()V
    //   310: goto -> 327
    //   313: aload_1
    //   314: ldc 1472537381
    //   316: invokeinterface startReplaceGroup : (I)V
    //   321: aload_1
    //   322: invokeinterface endReplaceGroup : ()V
    //   327: goto -> 336
    //   330: aload_1
    //   331: invokeinterface skipToGroupEnd : ()V
    //   336: aload_1
    //   337: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   342: dup
    //   343: ifnull -> 359
    //   346: aload_0
    //   347: iload_2
    //   348: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;I)Lkotlin/jvm/functions/Function2;
    //   353: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   358: return
    //   359: pop
    //   360: return
  }
  
  private static final void ResultActions(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 1105268739
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 854
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: astore #5
    //   143: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   146: pop
    //   147: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   150: astore #7
    //   152: aload_2
    //   153: astore #8
    //   155: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   158: pop
    //   159: invokestatic getStart : ()Landroidx/compose/foundation/layout/Arrangement$Horizontal;
    //   162: dup
    //   163: astore #6
    //   165: aload #7
    //   167: aload #8
    //   169: bipush #48
    //   171: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   174: astore #6
    //   176: aload #5
    //   178: astore #5
    //   180: aload #6
    //   182: astore #6
    //   184: aload #8
    //   186: dup
    //   187: astore #7
    //   189: iconst_0
    //   190: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   193: invokestatic hashCode : (J)I
    //   196: istore #8
    //   198: aload #7
    //   200: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   205: astore #9
    //   207: aload #7
    //   209: aload #5
    //   211: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   214: astore #5
    //   216: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   219: pop
    //   220: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   223: astore #10
    //   225: aload #7
    //   227: dup
    //   228: astore #7
    //   230: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   235: instanceof androidx/compose/runtime/Applier
    //   238: ifne -> 244
    //   241: invokestatic invalidApplier : ()V
    //   244: aload #7
    //   246: invokeinterface startReusableNode : ()V
    //   251: aload #7
    //   253: invokeinterface getInserting : ()Z
    //   258: ifeq -> 273
    //   261: aload #7
    //   263: aload #10
    //   265: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   270: goto -> 280
    //   273: aload #7
    //   275: invokeinterface useNode : ()V
    //   280: aload #7
    //   282: dup
    //   283: astore #10
    //   285: dup
    //   286: astore #10
    //   288: aload #6
    //   290: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   293: pop
    //   294: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   297: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   300: aload #10
    //   302: aload #9
    //   304: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   307: pop
    //   308: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   311: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   314: aload #10
    //   316: iload #8
    //   318: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   321: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   324: pop
    //   325: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   328: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   331: aload #10
    //   333: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   336: pop
    //   337: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   340: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   343: aload #10
    //   345: aload #5
    //   347: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   350: pop
    //   351: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   354: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   357: aload #7
    //   359: astore #5
    //   361: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   364: aload #5
    //   366: astore #5
    //   368: checkcast androidx/compose/foundation/layout/RowScope
    //   371: astore #6
    //   373: aload_0
    //   374: invokevirtual getEngines : ()Ljava/lang/String;
    //   377: checkcast java/lang/CharSequence
    //   380: invokestatic isBlank : (Ljava/lang/CharSequence;)Z
    //   383: ifne -> 390
    //   386: iconst_1
    //   387: goto -> 391
    //   390: iconst_0
    //   391: ifeq -> 499
    //   394: aload #5
    //   396: ldc -729137006
    //   398: invokeinterface startReplaceGroup : (I)V
    //   403: aload_0
    //   404: invokevirtual getEngines : ()Ljava/lang/String;
    //   407: <illegal opcode> makeConcatWithConstants : (Ljava/lang/String;)Ljava/lang/String;
    //   412: astore #8
    //   414: aload #6
    //   416: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   419: checkcast androidx/compose/ui/Modifier
    //   422: fconst_1
    //   423: iconst_0
    //   424: iconst_2
    //   425: aconst_null
    //   426: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   429: astore #6
    //   431: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   434: pop
    //   435: aload #5
    //   437: bipush #6
    //   439: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   442: invokevirtual getBodySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   445: astore #9
    //   447: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   450: pop
    //   451: invokestatic access$getEllipsis$cp : ()I
    //   454: istore #10
    //   456: aload #8
    //   458: aload #6
    //   460: lconst_0
    //   461: aconst_null
    //   462: lconst_0
    //   463: aconst_null
    //   464: aconst_null
    //   465: aconst_null
    //   466: lconst_0
    //   467: aconst_null
    //   468: aconst_null
    //   469: lconst_0
    //   470: iload #10
    //   472: iconst_0
    //   473: iconst_1
    //   474: iconst_0
    //   475: aconst_null
    //   476: aload #9
    //   478: aload #5
    //   480: iconst_0
    //   481: sipush #24960
    //   484: ldc 110588
    //   486: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   489: aload #5
    //   491: invokeinterface endReplaceGroup : ()V
    //   496: goto -> 536
    //   499: aload #5
    //   501: ldc -728887952
    //   503: invokeinterface startReplaceGroup : (I)V
    //   508: aload #6
    //   510: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   513: checkcast androidx/compose/ui/Modifier
    //   516: fconst_1
    //   517: iconst_0
    //   518: iconst_2
    //   519: aconst_null
    //   520: invokestatic weight$default : (Landroidx/compose/foundation/layout/RowScope;Landroidx/compose/ui/Modifier;FZILjava/lang/Object;)Landroidx/compose/ui/Modifier;
    //   523: aload #5
    //   525: iconst_0
    //   526: invokestatic Spacer : (Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V
    //   529: aload #5
    //   531: invokeinterface endReplaceGroup : ()V
    //   536: aload #5
    //   538: astore #6
    //   540: iload #4
    //   542: bipush #112
    //   544: iand
    //   545: bipush #32
    //   547: if_icmpeq -> 568
    //   550: iload #4
    //   552: bipush #64
    //   554: iand
    //   555: ifeq -> 572
    //   558: aload_2
    //   559: aload_1
    //   560: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   565: ifeq -> 572
    //   568: iconst_1
    //   569: goto -> 573
    //   572: iconst_0
    //   573: iload #4
    //   575: bipush #14
    //   577: iand
    //   578: iconst_4
    //   579: if_icmpeq -> 600
    //   582: iload #4
    //   584: bipush #8
    //   586: iand
    //   587: ifeq -> 604
    //   590: aload_2
    //   591: aload_0
    //   592: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   597: ifeq -> 604
    //   600: iconst_1
    //   601: goto -> 605
    //   604: iconst_0
    //   605: ior
    //   606: istore #9
    //   608: aload #6
    //   610: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   615: astore #8
    //   617: iload #9
    //   619: ifne -> 634
    //   622: aload #8
    //   624: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   627: pop
    //   628: invokestatic getEmpty : ()Ljava/lang/Object;
    //   631: if_acmpne -> 657
    //   634: aload_1
    //   635: aload_0
    //   636: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   641: astore #8
    //   643: aload #6
    //   645: aload #8
    //   647: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   652: aload #8
    //   654: goto -> 659
    //   657: aload #8
    //   659: checkcast kotlin/jvm/functions/Function0
    //   662: dup
    //   663: astore #8
    //   665: aconst_null
    //   666: iconst_0
    //   667: aconst_null
    //   668: aconst_null
    //   669: aconst_null
    //   670: aconst_null
    //   671: aconst_null
    //   672: aconst_null
    //   673: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt;
    //   676: pop
    //   677: invokestatic getLambda$779014402$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   680: aload #5
    //   682: ldc 805306368
    //   684: sipush #510
    //   687: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   690: aload #5
    //   692: astore #6
    //   694: iload #4
    //   696: bipush #112
    //   698: iand
    //   699: bipush #32
    //   701: if_icmpeq -> 722
    //   704: iload #4
    //   706: bipush #64
    //   708: iand
    //   709: ifeq -> 726
    //   712: aload_2
    //   713: aload_1
    //   714: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   719: ifeq -> 726
    //   722: iconst_1
    //   723: goto -> 727
    //   726: iconst_0
    //   727: iload #4
    //   729: bipush #14
    //   731: iand
    //   732: iconst_4
    //   733: if_icmpeq -> 754
    //   736: iload #4
    //   738: bipush #8
    //   740: iand
    //   741: ifeq -> 758
    //   744: aload_2
    //   745: aload_0
    //   746: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   751: ifeq -> 758
    //   754: iconst_1
    //   755: goto -> 759
    //   758: iconst_0
    //   759: ior
    //   760: istore #9
    //   762: aload #6
    //   764: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   769: astore #8
    //   771: iload #9
    //   773: ifne -> 788
    //   776: aload #8
    //   778: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   781: pop
    //   782: invokestatic getEmpty : ()Ljava/lang/Object;
    //   785: if_acmpne -> 811
    //   788: aload_1
    //   789: aload_0
    //   790: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchResult;)Lkotlin/jvm/functions/Function0;
    //   795: astore #8
    //   797: aload #6
    //   799: aload #8
    //   801: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   806: aload #8
    //   808: goto -> 813
    //   811: aload #8
    //   813: checkcast kotlin/jvm/functions/Function0
    //   816: dup
    //   817: astore #8
    //   819: aconst_null
    //   820: iconst_0
    //   821: aconst_null
    //   822: aconst_null
    //   823: aconst_null
    //   824: aconst_null
    //   825: aconst_null
    //   826: aconst_null
    //   827: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt;
    //   830: pop
    //   831: invokestatic getLambda$883232237$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   834: aload #5
    //   836: ldc 805306368
    //   838: sipush #510
    //   841: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   844: aload #7
    //   846: invokeinterface endNode : ()V
    //   851: goto -> 860
    //   854: aload_2
    //   855: invokeinterface skipToGroupEnd : ()V
    //   860: aload_2
    //   861: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   866: dup
    //   867: ifnull -> 884
    //   870: aload_0
    //   871: aload_1
    //   872: iload_3
    //   873: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   878: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   883: return
    //   884: pop
    //   885: return
  }
  
  private static final void ResearchAnswer(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -398844142
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 199
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: ldc 18.0
    //   143: invokestatic constructor-impl : (F)F
    //   146: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   149: checkcast androidx/compose/ui/graphics/Shape
    //   152: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   155: pop
    //   156: aload_2
    //   157: bipush #6
    //   159: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   162: invokevirtual getPrimaryContainer-0d7_KjU : ()J
    //   165: lconst_0
    //   166: fconst_0
    //   167: fconst_0
    //   168: aconst_null
    //   169: ldc 274735277
    //   171: iconst_1
    //   172: aload_0
    //   173: aload_1
    //   174: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function2;
    //   179: aload_2
    //   180: bipush #54
    //   182: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   185: checkcast kotlin/jvm/functions/Function2
    //   188: aload_2
    //   189: ldc 12582918
    //   191: bipush #120
    //   193: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   196: goto -> 205
    //   199: aload_2
    //   200: invokeinterface skipToGroupEnd : ()V
    //   205: aload_2
    //   206: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   211: dup
    //   212: ifnull -> 229
    //   215: aload_0
    //   216: aload_1
    //   217: iload_3
    //   218: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   223: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   228: return
    //   229: pop
    //   230: return
  }
  
  private static final void RelatedSearches(List<String> paramList, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc 33496443
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 655
    //   130: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   133: checkcast androidx/compose/ui/Modifier
    //   136: fconst_0
    //   137: iconst_1
    //   138: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   141: iconst_0
    //   142: aload_2
    //   143: iconst_0
    //   144: iconst_1
    //   145: invokestatic rememberScrollState : (ILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/ScrollState;
    //   148: iconst_0
    //   149: aconst_null
    //   150: iconst_0
    //   151: bipush #14
    //   153: invokestatic horizontalScroll$default$2838d355 : (Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/ScrollState;ZLandroidx/compose/foundation/gestures/FlingBehavior;ZI)Landroidx/compose/ui/Modifier;
    //   156: astore #5
    //   158: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   161: pop
    //   162: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   165: astore #6
    //   167: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   170: pop
    //   171: ldc 4.0
    //   173: invokestatic constructor-impl : (F)F
    //   176: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   179: astore #7
    //   181: aload #5
    //   183: astore #5
    //   185: aload #7
    //   187: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   190: astore #7
    //   192: aload #6
    //   194: astore #6
    //   196: aload_2
    //   197: astore #8
    //   199: aload #7
    //   201: aload #6
    //   203: aload #8
    //   205: bipush #54
    //   207: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   210: astore #6
    //   212: aload #5
    //   214: astore #5
    //   216: aload #6
    //   218: astore #6
    //   220: aload #8
    //   222: dup
    //   223: astore #7
    //   225: iconst_0
    //   226: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   229: invokestatic hashCode : (J)I
    //   232: istore #8
    //   234: aload #7
    //   236: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   241: astore #9
    //   243: aload #7
    //   245: aload #5
    //   247: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   250: astore #5
    //   252: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   255: pop
    //   256: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   259: astore #10
    //   261: aload #7
    //   263: dup
    //   264: astore #7
    //   266: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   271: instanceof androidx/compose/runtime/Applier
    //   274: ifne -> 280
    //   277: invokestatic invalidApplier : ()V
    //   280: aload #7
    //   282: invokeinterface startReusableNode : ()V
    //   287: aload #7
    //   289: invokeinterface getInserting : ()Z
    //   294: ifeq -> 309
    //   297: aload #7
    //   299: aload #10
    //   301: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   306: goto -> 316
    //   309: aload #7
    //   311: invokeinterface useNode : ()V
    //   316: aload #7
    //   318: dup
    //   319: astore #10
    //   321: dup
    //   322: astore #10
    //   324: aload #6
    //   326: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   329: pop
    //   330: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   333: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   336: aload #10
    //   338: aload #9
    //   340: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   343: pop
    //   344: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   347: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   350: aload #10
    //   352: iload #8
    //   354: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   357: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   360: pop
    //   361: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   364: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   367: aload #10
    //   369: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   372: pop
    //   373: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   376: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   379: aload #10
    //   381: aload #5
    //   383: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   386: pop
    //   387: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   390: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   393: aload #7
    //   395: astore #5
    //   397: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   400: aload #5
    //   402: astore #5
    //   404: checkcast androidx/compose/foundation/layout/RowScope
    //   407: pop
    //   408: ldc 'Related:'
    //   410: aconst_null
    //   411: lconst_0
    //   412: aconst_null
    //   413: lconst_0
    //   414: aconst_null
    //   415: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   418: pop
    //   419: invokestatic access$getSemiBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   422: aconst_null
    //   423: lconst_0
    //   424: aconst_null
    //   425: aconst_null
    //   426: lconst_0
    //   427: iconst_0
    //   428: iconst_0
    //   429: iconst_0
    //   430: iconst_0
    //   431: aconst_null
    //   432: aconst_null
    //   433: aload #5
    //   435: ldc 1572870
    //   437: iconst_0
    //   438: ldc 262078
    //   440: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   443: aload #5
    //   445: ldc -64148206
    //   447: invokeinterface startReplaceGroup : (I)V
    //   452: aload_0
    //   453: checkcast java/lang/Iterable
    //   456: dup
    //   457: astore #6
    //   459: invokeinterface iterator : ()Ljava/util/Iterator;
    //   464: astore #6
    //   466: aload #6
    //   468: invokeinterface hasNext : ()Z
    //   473: ifeq -> 638
    //   476: aload #6
    //   478: invokeinterface next : ()Ljava/lang/Object;
    //   483: dup
    //   484: astore #8
    //   486: checkcast java/lang/String
    //   489: astore #8
    //   491: aload #5
    //   493: astore #9
    //   495: iload #4
    //   497: bipush #112
    //   499: iand
    //   500: bipush #32
    //   502: if_icmpeq -> 523
    //   505: iload #4
    //   507: bipush #64
    //   509: iand
    //   510: ifeq -> 527
    //   513: aload_2
    //   514: aload_1
    //   515: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   520: ifeq -> 527
    //   523: iconst_1
    //   524: goto -> 528
    //   527: iconst_0
    //   528: aload_2
    //   529: aload #8
    //   531: invokeinterface changed : (Ljava/lang/Object;)Z
    //   536: ior
    //   537: istore #10
    //   539: aload #9
    //   541: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   546: astore #11
    //   548: iload #10
    //   550: ifne -> 565
    //   553: aload #11
    //   555: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   558: pop
    //   559: invokestatic getEmpty : ()Ljava/lang/Object;
    //   562: if_acmpne -> 589
    //   565: aload_1
    //   566: aload #8
    //   568: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Ljava/lang/String;)Lkotlin/jvm/functions/Function0;
    //   573: astore #10
    //   575: aload #9
    //   577: aload #10
    //   579: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   584: aload #10
    //   586: goto -> 591
    //   589: aload #11
    //   591: checkcast kotlin/jvm/functions/Function0
    //   594: dup
    //   595: astore #9
    //   597: aconst_null
    //   598: iconst_0
    //   599: aconst_null
    //   600: aconst_null
    //   601: aconst_null
    //   602: aconst_null
    //   603: aconst_null
    //   604: aconst_null
    //   605: ldc -97661358
    //   607: iconst_1
    //   608: aload #8
    //   610: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function3;
    //   615: aload #5
    //   617: bipush #54
    //   619: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   622: checkcast kotlin/jvm/functions/Function3
    //   625: aload #5
    //   627: ldc 805306368
    //   629: sipush #510
    //   632: invokestatic TextButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   635: goto -> 466
    //   638: aload #5
    //   640: invokeinterface endReplaceGroup : ()V
    //   645: aload #7
    //   647: invokeinterface endNode : ()V
    //   652: goto -> 661
    //   655: aload_2
    //   656: invokeinterface skipToGroupEnd : ()V
    //   661: aload_2
    //   662: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   667: dup
    //   668: ifnull -> 685
    //   671: aload_0
    //   672: aload_1
    //   673: iload_3
    //   674: <illegal opcode> invoke : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   679: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   684: return
    //   685: pop
    //   686: return
  }
  
  private static final void Pagination(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc -663120183
    //   3: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   8: astore_2
    //   9: iload_3
    //   10: istore #4
    //   12: iload_3
    //   13: bipush #6
    //   15: iand
    //   16: ifne -> 56
    //   19: iload #4
    //   21: iload_3
    //   22: bipush #8
    //   24: iand
    //   25: ifne -> 38
    //   28: aload_2
    //   29: aload_0
    //   30: invokeinterface changed : (Ljava/lang/Object;)Z
    //   35: goto -> 45
    //   38: aload_2
    //   39: aload_0
    //   40: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   45: ifeq -> 52
    //   48: iconst_4
    //   49: goto -> 53
    //   52: iconst_2
    //   53: ior
    //   54: istore #4
    //   56: iload_3
    //   57: bipush #48
    //   59: iand
    //   60: ifne -> 102
    //   63: iload #4
    //   65: iload_3
    //   66: bipush #64
    //   68: iand
    //   69: ifne -> 82
    //   72: aload_2
    //   73: aload_1
    //   74: invokeinterface changed : (Ljava/lang/Object;)Z
    //   79: goto -> 89
    //   82: aload_2
    //   83: aload_1
    //   84: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   89: ifeq -> 97
    //   92: bipush #32
    //   94: goto -> 99
    //   97: bipush #16
    //   99: ior
    //   100: istore #4
    //   102: aload_2
    //   103: iload #4
    //   105: bipush #19
    //   107: iand
    //   108: bipush #18
    //   110: if_icmpeq -> 117
    //   113: iconst_1
    //   114: goto -> 118
    //   117: iconst_0
    //   118: iload #4
    //   120: iconst_1
    //   121: iand
    //   122: invokeinterface shouldExecute : (ZI)Z
    //   127: ifeq -> 779
    //   130: aconst_null
    //   131: fconst_0
    //   132: lconst_0
    //   133: aload_2
    //   134: iconst_0
    //   135: bipush #7
    //   137: invokestatic HorizontalDivider-9IZ8Weo : (Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V
    //   140: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   143: checkcast androidx/compose/ui/Modifier
    //   146: fconst_0
    //   147: iconst_1
    //   148: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   151: fconst_0
    //   152: ldc 8.0
    //   154: invokestatic constructor-impl : (F)F
    //   157: iconst_1
    //   158: invokestatic padding-VpY3zN4$default$4d748e34 : (Landroidx/compose/ui/Modifier;FFI)Landroidx/compose/ui/Modifier;
    //   161: astore #5
    //   163: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   166: pop
    //   167: invokestatic getSpaceBetween : ()Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   170: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   173: astore #6
    //   175: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   178: pop
    //   179: invokestatic getCenterVertically : ()Landroidx/compose/ui/Alignment$Vertical;
    //   182: astore #7
    //   184: aload_2
    //   185: astore #8
    //   187: aload #6
    //   189: aload #7
    //   191: aload #8
    //   193: bipush #54
    //   195: invokestatic rowMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   198: astore #6
    //   200: aload #5
    //   202: astore #5
    //   204: aload #6
    //   206: astore #6
    //   208: aload #8
    //   210: dup
    //   211: astore #7
    //   213: iconst_0
    //   214: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   217: invokestatic hashCode : (J)I
    //   220: istore #8
    //   222: aload #7
    //   224: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   229: astore #9
    //   231: aload #7
    //   233: aload #5
    //   235: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   238: astore #5
    //   240: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   243: pop
    //   244: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   247: astore #10
    //   249: aload #7
    //   251: dup
    //   252: astore #7
    //   254: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   259: instanceof androidx/compose/runtime/Applier
    //   262: ifne -> 268
    //   265: invokestatic invalidApplier : ()V
    //   268: aload #7
    //   270: invokeinterface startReusableNode : ()V
    //   275: aload #7
    //   277: invokeinterface getInserting : ()Z
    //   282: ifeq -> 297
    //   285: aload #7
    //   287: aload #10
    //   289: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   294: goto -> 304
    //   297: aload #7
    //   299: invokeinterface useNode : ()V
    //   304: aload #7
    //   306: dup
    //   307: astore #10
    //   309: dup
    //   310: astore #10
    //   312: aload #6
    //   314: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   317: pop
    //   318: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   321: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   324: aload #10
    //   326: aload #9
    //   328: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   331: pop
    //   332: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   335: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   338: aload #10
    //   340: iload #8
    //   342: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   345: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   348: pop
    //   349: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   352: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   355: aload #10
    //   357: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   360: pop
    //   361: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   364: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   367: aload #10
    //   369: aload #5
    //   371: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   374: pop
    //   375: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   378: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   381: aload #7
    //   383: astore #5
    //   385: getstatic androidx/compose/foundation/layout/RowScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/RowScopeInstance;
    //   388: aload #5
    //   390: astore #5
    //   392: checkcast androidx/compose/foundation/layout/RowScope
    //   395: pop
    //   396: aload #5
    //   398: astore #6
    //   400: iload #4
    //   402: bipush #112
    //   404: iand
    //   405: bipush #32
    //   407: if_icmpeq -> 428
    //   410: iload #4
    //   412: bipush #64
    //   414: iand
    //   415: ifeq -> 432
    //   418: aload_2
    //   419: aload_1
    //   420: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   425: ifeq -> 432
    //   428: iconst_1
    //   429: goto -> 433
    //   432: iconst_0
    //   433: iload #4
    //   435: bipush #14
    //   437: iand
    //   438: iconst_4
    //   439: if_icmpeq -> 460
    //   442: iload #4
    //   444: bipush #8
    //   446: iand
    //   447: ifeq -> 464
    //   450: aload_2
    //   451: aload_0
    //   452: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   457: ifeq -> 464
    //   460: iconst_1
    //   461: goto -> 465
    //   464: iconst_0
    //   465: ior
    //   466: istore #8
    //   468: aload #6
    //   470: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   475: astore #9
    //   477: iload #8
    //   479: ifne -> 494
    //   482: aload #9
    //   484: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   487: pop
    //   488: invokestatic getEmpty : ()Ljava/lang/Object;
    //   491: if_acmpne -> 517
    //   494: aload_1
    //   495: aload_0
    //   496: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function0;
    //   501: astore #8
    //   503: aload #6
    //   505: aload #8
    //   507: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   512: aload #8
    //   514: goto -> 519
    //   517: aload #9
    //   519: checkcast kotlin/jvm/functions/Function0
    //   522: dup
    //   523: astore #6
    //   525: aconst_null
    //   526: aload_0
    //   527: invokevirtual getPrivateSearchPage : ()I
    //   530: iconst_1
    //   531: if_icmple -> 545
    //   534: aload_0
    //   535: invokevirtual getPrivateSearchLoading : ()Z
    //   538: ifne -> 545
    //   541: iconst_1
    //   542: goto -> 546
    //   545: iconst_0
    //   546: aconst_null
    //   547: aconst_null
    //   548: aconst_null
    //   549: aconst_null
    //   550: aconst_null
    //   551: aconst_null
    //   552: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt;
    //   555: pop
    //   556: invokestatic getLambda$393638175$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   559: aload #5
    //   561: ldc 805306368
    //   563: sipush #506
    //   566: invokestatic OutlinedButton : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   569: aload_0
    //   570: invokevirtual getPrivateSearchPage : ()I
    //   573: <illegal opcode> makeConcatWithConstants : (I)Ljava/lang/String;
    //   578: aconst_null
    //   579: lconst_0
    //   580: aconst_null
    //   581: lconst_0
    //   582: aconst_null
    //   583: aconst_null
    //   584: aconst_null
    //   585: lconst_0
    //   586: aconst_null
    //   587: aconst_null
    //   588: lconst_0
    //   589: iconst_0
    //   590: iconst_0
    //   591: iconst_0
    //   592: iconst_0
    //   593: aconst_null
    //   594: aconst_null
    //   595: aload #5
    //   597: iconst_0
    //   598: iconst_0
    //   599: ldc 262142
    //   601: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   604: aload #5
    //   606: astore #6
    //   608: iload #4
    //   610: bipush #112
    //   612: iand
    //   613: bipush #32
    //   615: if_icmpeq -> 636
    //   618: iload #4
    //   620: bipush #64
    //   622: iand
    //   623: ifeq -> 640
    //   626: aload_2
    //   627: aload_1
    //   628: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   633: ifeq -> 640
    //   636: iconst_1
    //   637: goto -> 641
    //   640: iconst_0
    //   641: iload #4
    //   643: bipush #14
    //   645: iand
    //   646: iconst_4
    //   647: if_icmpeq -> 668
    //   650: iload #4
    //   652: bipush #8
    //   654: iand
    //   655: ifeq -> 672
    //   658: aload_2
    //   659: aload_0
    //   660: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   665: ifeq -> 672
    //   668: iconst_1
    //   669: goto -> 673
    //   672: iconst_0
    //   673: ior
    //   674: istore #8
    //   676: aload #6
    //   678: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   683: astore #9
    //   685: iload #8
    //   687: ifne -> 702
    //   690: aload #9
    //   692: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   695: pop
    //   696: invokestatic getEmpty : ()Ljava/lang/Object;
    //   699: if_acmpne -> 725
    //   702: aload_1
    //   703: aload_0
    //   704: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/model/DesktopBrowserState;)Lkotlin/jvm/functions/Function0;
    //   709: astore #8
    //   711: aload #6
    //   713: aload #8
    //   715: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   720: aload #8
    //   722: goto -> 727
    //   725: aload #9
    //   727: checkcast kotlin/jvm/functions/Function0
    //   730: dup
    //   731: astore #6
    //   733: aconst_null
    //   734: aload_0
    //   735: invokevirtual getPrivateSearchLoading : ()Z
    //   738: ifne -> 745
    //   741: iconst_1
    //   742: goto -> 746
    //   745: iconst_0
    //   746: aconst_null
    //   747: aconst_null
    //   748: aconst_null
    //   749: aconst_null
    //   750: aconst_null
    //   751: aconst_null
    //   752: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt;
    //   755: pop
    //   756: invokestatic getLambda$-1363026147$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function3;
    //   759: aload #5
    //   761: ldc 805306368
    //   763: sipush #506
    //   766: invokestatic Button : (Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ButtonColors;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V
    //   769: aload #7
    //   771: invokeinterface endNode : ()V
    //   776: goto -> 785
    //   779: aload_2
    //   780: invokeinterface skipToGroupEnd : ()V
    //   785: aload_2
    //   786: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   791: dup
    //   792: ifnull -> 809
    //   795: aload_0
    //   796: aload_1
    //   797: iload_3
    //   798: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;I)Lkotlin/jvm/functions/Function2;
    //   803: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   808: return
    //   809: pop
    //   810: return
  }
  
  private static final String resultOrigin(String paramString) {
    Object object;
    try {
      if ((new URI(paramString)).getHost() == null || StringsKt.removePrefix((new URI(paramString)).getHost(), "www.") == null)
        StringsKt.removePrefix((new URI(paramString)).getHost(), "www."); 
      object = Result.constructor-impl(paramString);
    } catch (Throwable throwable) {
      object = Result.constructor-impl(ResultKt.createFailure(throwable));
    } 
    return Result.isFailure-impl(object) ? paramString : (String)object;
  }
  
  private static final BufferedImage SearchThumbnail$lambda$1(State<? extends BufferedImage> paramState) {
    return (BufferedImage)(paramState = paramState).getValue();
  }
  
  private static final Unit DesktopPrivateSearchResults$lambda$2(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, int paramInt1, int paramInt2, Composer paramComposer, int paramInt3) {
    DesktopPrivateSearchResults(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1), paramInt2);
    return Unit.INSTANCE;
  }
  
  private static final Object StandardResults$lambda$0$0$0(DesktopSearchResult paramDesktopSearchResult) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchResult, "it");
    return paramDesktopSearchResult.getUrl();
  }
  
  private static final Unit StandardResults$lambda$0$0$2(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Pagination(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramComposer, DesktopBrowserState.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit StandardResults$lambda$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Function4 paramFunction4, LazyListScope paramLazyListScope) {
    // Byte code:
    //   0: aload_3
    //   1: ldc '$this$LazyColumn'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_3
    //   7: aload_0
    //   8: aload_1
    //   9: astore #6
    //   11: astore #5
    //   13: astore #4
    //   15: aload #5
    //   17: invokevirtual getPrivateSearchResearchAnswer : ()Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;
    //   20: dup
    //   21: ifnull -> 56
    //   24: astore #7
    //   26: aload #4
    //   28: aconst_null
    //   29: aconst_null
    //   30: ldc -498040769
    //   32: iconst_1
    //   33: aload #7
    //   35: aload #6
    //   37: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   42: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   45: checkcast kotlin/jvm/functions/Function3
    //   48: iconst_3
    //   49: aconst_null
    //   50: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   53: goto -> 57
    //   56: pop
    //   57: aload #5
    //   59: invokevirtual getPrivateSearchRelatedQueries : ()Ljava/util/List;
    //   62: checkcast java/util/Collection
    //   65: invokeinterface isEmpty : ()Z
    //   70: ifne -> 77
    //   73: iconst_1
    //   74: goto -> 78
    //   77: iconst_0
    //   78: ifeq -> 108
    //   81: aload #4
    //   83: aconst_null
    //   84: aconst_null
    //   85: ldc -1134334974
    //   87: iconst_1
    //   88: aload #5
    //   90: aload #6
    //   92: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   97: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   100: checkcast kotlin/jvm/functions/Function3
    //   103: iconst_3
    //   104: aconst_null
    //   105: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   108: aload_3
    //   109: astore #4
    //   111: aload_0
    //   112: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   115: astore #5
    //   117: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   122: astore #6
    //   124: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$StandardResults$lambda$0$0$$inlined$items$default$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$StandardResults$lambda$0$0$$inlined$items$default$1;
    //   127: checkcast kotlin/jvm/functions/Function1
    //   130: astore #7
    //   132: aload #4
    //   134: aload #5
    //   136: invokeinterface size : ()I
    //   141: aload #6
    //   143: ifnull -> 163
    //   146: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$StandardResults$lambda$0$0$$inlined$items$default$2
    //   149: dup
    //   150: aload #6
    //   152: aload #5
    //   154: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   157: checkcast kotlin/jvm/functions/Function1
    //   160: goto -> 164
    //   163: aconst_null
    //   164: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$StandardResults$lambda$0$0$$inlined$items$default$3
    //   167: dup
    //   168: aload #7
    //   170: aload #5
    //   172: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   175: checkcast kotlin/jvm/functions/Function1
    //   178: ldc 802480018
    //   180: iconst_1
    //   181: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$StandardResults$lambda$0$0$$inlined$items$default$4
    //   184: dup
    //   185: aload #5
    //   187: aload_2
    //   188: aload_1
    //   189: invokespecial <init> : (Ljava/util/List;Lkotlin/jvm/functions/Function4;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)V
    //   192: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   195: checkcast kotlin/jvm/functions/Function4
    //   198: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   203: aload_0
    //   204: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   207: checkcast java/util/Collection
    //   210: invokeinterface isEmpty : ()Z
    //   215: ifne -> 222
    //   218: iconst_1
    //   219: goto -> 223
    //   222: iconst_0
    //   223: ifeq -> 250
    //   226: aload_3
    //   227: aconst_null
    //   228: aconst_null
    //   229: ldc -919279034
    //   231: iconst_1
    //   232: aload_0
    //   233: aload_1
    //   234: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   239: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   242: checkcast kotlin/jvm/functions/Function3
    //   245: iconst_3
    //   246: aconst_null
    //   247: invokestatic item$default : (Landroidx/compose/foundation/lazy/LazyListScope;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   250: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   253: areturn
  }
  
  private static final Unit StandardResults$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, Function4<? super DesktopSearchResult, ? super DesktopPrivateSearchActions, ? super Composer, ? super Integer, Unit> paramFunction4, int paramInt1, Composer paramComposer, int paramInt2) {
    StandardResults(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramModifier, paramFunction4, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final GridItemSpan ImageResults$lambda$0$0$0$0$0(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit ImageResults$lambda$0$0$0$0$1(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      ResearchAnswer(paramDesktopSearchResearchAnswer, paramDesktopPrivateSearchActions, paramComposer, DesktopSearchResearchAnswer.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final GridItemSpan ImageResults$lambda$0$0$0$1(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit ImageResults$lambda$0$0$0$2(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      RelatedSearches(paramDesktopBrowserState.getPrivateSearchRelatedQueries(), paramDesktopPrivateSearchActions, paramComposer, 0);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Object ImageResults$lambda$0$0$0$3(DesktopSearchResult paramDesktopSearchResult) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchResult, "it");
    return paramDesktopSearchResult.getUrl();
  }
  
  private static final GridItemSpan ImageResults$lambda$0$0$0$5(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit ImageResults$lambda$0$0$0$6(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Pagination(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramComposer, DesktopBrowserState.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ImageResults$lambda$0$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridScope paramLazyGridScope) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$LazyVerticalGrid'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: invokevirtual getPrivateSearchResearchAnswer : ()Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;
    //   10: dup
    //   11: ifnull -> 49
    //   14: astore #5
    //   16: aload_2
    //   17: aconst_null
    //   18: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   23: aconst_null
    //   24: ldc -443693909
    //   26: iconst_1
    //   27: aload #5
    //   29: aload_1
    //   30: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   35: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   38: checkcast kotlin/jvm/functions/Function3
    //   41: iconst_5
    //   42: aconst_null
    //   43: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   46: goto -> 50
    //   49: pop
    //   50: aload_0
    //   51: invokevirtual getPrivateSearchRelatedQueries : ()Ljava/util/List;
    //   54: checkcast java/util/Collection
    //   57: invokeinterface isEmpty : ()Z
    //   62: ifne -> 69
    //   65: iconst_1
    //   66: goto -> 70
    //   69: iconst_0
    //   70: ifeq -> 102
    //   73: aload_2
    //   74: aconst_null
    //   75: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   80: aconst_null
    //   81: ldc -1227004562
    //   83: iconst_1
    //   84: aload_0
    //   85: aload_1
    //   86: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   91: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   94: checkcast kotlin/jvm/functions/Function3
    //   97: iconst_5
    //   98: aconst_null
    //   99: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   102: aload_2
    //   103: astore_3
    //   104: aload_0
    //   105: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   108: astore #4
    //   110: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   115: astore #5
    //   117: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$ImageResults$lambda$0$0$0$$inlined$items$default$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$ImageResults$lambda$0$0$0$$inlined$items$default$1;
    //   120: checkcast kotlin/jvm/functions/Function1
    //   123: astore #6
    //   125: aload_3
    //   126: aload #4
    //   128: invokeinterface size : ()I
    //   133: aload #5
    //   135: ifnull -> 155
    //   138: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$ImageResults$lambda$0$0$0$$inlined$items$default$2
    //   141: dup
    //   142: aload #5
    //   144: aload #4
    //   146: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   149: checkcast kotlin/jvm/functions/Function1
    //   152: goto -> 156
    //   155: aconst_null
    //   156: aconst_null
    //   157: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$ImageResults$lambda$0$0$0$$inlined$items$default$4
    //   160: dup
    //   161: aload #6
    //   163: aload #4
    //   165: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   168: checkcast kotlin/jvm/functions/Function1
    //   171: ldc -1117249557
    //   173: iconst_1
    //   174: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$ImageResults$lambda$0$0$0$$inlined$items$default$5
    //   177: dup
    //   178: aload #4
    //   180: aload_1
    //   181: invokespecial <init> : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)V
    //   184: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   187: checkcast kotlin/jvm/functions/Function4
    //   190: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   195: aload_0
    //   196: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   199: checkcast java/util/Collection
    //   202: invokeinterface isEmpty : ()Z
    //   207: ifne -> 214
    //   210: iconst_1
    //   211: goto -> 215
    //   214: iconst_0
    //   215: ifeq -> 247
    //   218: aload_2
    //   219: aconst_null
    //   220: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   225: aconst_null
    //   226: ldc -315841435
    //   228: iconst_1
    //   229: aload_0
    //   230: aload_1
    //   231: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   236: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   239: checkcast kotlin/jvm/functions/Function3
    //   242: iconst_5
    //   243: aconst_null
    //   244: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   247: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   250: areturn
  }
  
  private static final Unit ImageResults$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$BoxWithConstraints'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: iload #4
    //   8: istore #5
    //   10: iload #4
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 38
    //   18: iload #5
    //   20: aload_3
    //   21: aload_2
    //   22: invokeinterface changed : (Ljava/lang/Object;)Z
    //   27: ifeq -> 34
    //   30: iconst_4
    //   31: goto -> 35
    //   34: iconst_2
    //   35: ior
    //   36: istore #5
    //   38: aload_3
    //   39: iload #5
    //   41: bipush #19
    //   43: iand
    //   44: bipush #18
    //   46: if_icmpeq -> 53
    //   49: iconst_1
    //   50: goto -> 54
    //   53: iconst_0
    //   54: iload #5
    //   56: iconst_1
    //   57: iand
    //   58: invokeinterface shouldExecute : (ZI)Z
    //   63: ifeq -> 310
    //   66: aload_2
    //   67: invokeinterface getMaxWidth-D9Ej5fM : ()F
    //   72: dup
    //   73: fstore_2
    //   74: ldc 1200.0
    //   76: invokestatic constructor-impl : (F)F
    //   79: invokestatic compareTo-0680j_4 : (FF)I
    //   82: iflt -> 89
    //   85: iconst_5
    //   86: goto -> 122
    //   89: fload_2
    //   90: ldc 920.0
    //   92: invokestatic constructor-impl : (F)F
    //   95: invokestatic compareTo-0680j_4 : (FF)I
    //   98: iflt -> 105
    //   101: iconst_4
    //   102: goto -> 122
    //   105: fload_2
    //   106: ldc 680.0
    //   108: invokestatic constructor-impl : (F)F
    //   111: invokestatic compareTo-0680j_4 : (FF)I
    //   114: iflt -> 121
    //   117: iconst_3
    //   118: goto -> 122
    //   121: iconst_2
    //   122: istore_2
    //   123: new androidx/compose/foundation/lazy/grid/GridCells$Fixed
    //   126: dup
    //   127: iload_2
    //   128: invokespecial <init> : (I)V
    //   131: astore_2
    //   132: fconst_0
    //   133: fconst_0
    //   134: fconst_0
    //   135: ldc 24.0
    //   137: invokestatic constructor-impl : (F)F
    //   140: bipush #7
    //   142: invokestatic PaddingValues-a9UjIt4$default$7a11cd6c : (FFFFI)Landroidx/compose/foundation/layout/PaddingValues;
    //   145: astore #4
    //   147: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   150: pop
    //   151: ldc 10.0
    //   153: invokestatic constructor-impl : (F)F
    //   156: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   159: astore #5
    //   161: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   164: pop
    //   165: ldc 10.0
    //   167: invokestatic constructor-impl : (F)F
    //   170: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   173: astore #6
    //   175: aload_2
    //   176: checkcast androidx/compose/foundation/lazy/grid/GridCells
    //   179: aconst_null
    //   180: aconst_null
    //   181: aload #4
    //   183: iconst_0
    //   184: aload #6
    //   186: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   189: aload #5
    //   191: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   194: aconst_null
    //   195: iconst_0
    //   196: aconst_null
    //   197: aload_3
    //   198: astore_2
    //   199: aload_3
    //   200: aload_0
    //   201: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   206: aload_3
    //   207: aload_1
    //   208: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   213: ior
    //   214: istore #4
    //   216: aload_2
    //   217: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   222: astore #5
    //   224: iload #4
    //   226: ifne -> 241
    //   229: aload #5
    //   231: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   234: pop
    //   235: invokestatic getEmpty : ()Ljava/lang/Object;
    //   238: if_acmpne -> 290
    //   241: pop
    //   242: pop
    //   243: pop
    //   244: astore #7
    //   246: astore #6
    //   248: pop
    //   249: astore #5
    //   251: pop
    //   252: pop
    //   253: astore #4
    //   255: aload_0
    //   256: aload_1
    //   257: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function1;
    //   262: astore_0
    //   263: aload #4
    //   265: aconst_null
    //   266: aconst_null
    //   267: aload #5
    //   269: iconst_0
    //   270: aload #6
    //   272: aload #7
    //   274: aconst_null
    //   275: iconst_0
    //   276: aconst_null
    //   277: aload_0
    //   278: astore_0
    //   279: aload_2
    //   280: aload_0
    //   281: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   286: aload_0
    //   287: goto -> 292
    //   290: aload #5
    //   292: checkcast kotlin/jvm/functions/Function1
    //   295: dup
    //   296: astore_0
    //   297: aload_3
    //   298: ldc 1772544
    //   300: iconst_0
    //   301: sipush #918
    //   304: invokestatic LazyVerticalGrid : (Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V
    //   307: goto -> 316
    //   310: aload_3
    //   311: invokeinterface skipToGroupEnd : ()V
    //   316: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   319: areturn
  }
  
  private static final Unit ImageResults$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, int paramInt1, Composer paramComposer, int paramInt2) {
    ImageResults(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final GridItemSpan VideoResults$lambda$0$0$0$0$0(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit VideoResults$lambda$0$0$0$0$1(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      ResearchAnswer(paramDesktopSearchResearchAnswer, paramDesktopPrivateSearchActions, paramComposer, DesktopSearchResearchAnswer.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final GridItemSpan VideoResults$lambda$0$0$0$1(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit VideoResults$lambda$0$0$0$2(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      RelatedSearches(paramDesktopBrowserState.getPrivateSearchRelatedQueries(), paramDesktopPrivateSearchActions, paramComposer, 0);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Object VideoResults$lambda$0$0$0$3(DesktopSearchResult paramDesktopSearchResult) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchResult, "it");
    return paramDesktopSearchResult.getUrl();
  }
  
  private static final GridItemSpan VideoResults$lambda$0$0$0$5(LazyGridItemSpanScope paramLazyGridItemSpanScope) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemSpanScope, "$this$item");
    return GridItemSpan.box-impl(LazyGridSpanKt.GridItemSpan(paramLazyGridItemSpanScope.getMaxLineSpan()));
  }
  
  private static final Unit VideoResults$lambda$0$0$0$6(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridItemScope paramLazyGridItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyGridItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      Pagination(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramComposer, DesktopBrowserState.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit VideoResults$lambda$0$0$0(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyGridScope paramLazyGridScope) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$LazyVerticalGrid'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: invokevirtual getPrivateSearchResearchAnswer : ()Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;
    //   10: dup
    //   11: ifnull -> 49
    //   14: astore #5
    //   16: aload_2
    //   17: aconst_null
    //   18: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   23: aconst_null
    //   24: ldc -1870854773
    //   26: iconst_1
    //   27: aload #5
    //   29: aload_1
    //   30: <illegal opcode> invoke : (Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   35: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   38: checkcast kotlin/jvm/functions/Function3
    //   41: iconst_5
    //   42: aconst_null
    //   43: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   46: goto -> 50
    //   49: pop
    //   50: aload_0
    //   51: invokevirtual getPrivateSearchRelatedQueries : ()Ljava/util/List;
    //   54: checkcast java/util/Collection
    //   57: invokeinterface isEmpty : ()Z
    //   62: ifne -> 69
    //   65: iconst_1
    //   66: goto -> 70
    //   69: iconst_0
    //   70: ifeq -> 102
    //   73: aload_2
    //   74: aconst_null
    //   75: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   80: aconst_null
    //   81: ldc 1640801870
    //   83: iconst_1
    //   84: aload_0
    //   85: aload_1
    //   86: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   91: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   94: checkcast kotlin/jvm/functions/Function3
    //   97: iconst_5
    //   98: aconst_null
    //   99: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   102: aload_2
    //   103: astore_3
    //   104: aload_0
    //   105: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   108: astore #4
    //   110: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   115: astore #5
    //   117: getstatic com/aibrowser/desktop/DesktopPrivateSearchResultsKt$VideoResults$lambda$0$0$0$$inlined$items$default$1.INSTANCE : Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$VideoResults$lambda$0$0$0$$inlined$items$default$1;
    //   120: checkcast kotlin/jvm/functions/Function1
    //   123: astore #6
    //   125: aload_3
    //   126: aload #4
    //   128: invokeinterface size : ()I
    //   133: aload #5
    //   135: ifnull -> 155
    //   138: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$VideoResults$lambda$0$0$0$$inlined$items$default$2
    //   141: dup
    //   142: aload #5
    //   144: aload #4
    //   146: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   149: checkcast kotlin/jvm/functions/Function1
    //   152: goto -> 156
    //   155: aconst_null
    //   156: aconst_null
    //   157: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$VideoResults$lambda$0$0$0$$inlined$items$default$4
    //   160: dup
    //   161: aload #6
    //   163: aload #4
    //   165: invokespecial <init> : (Lkotlin/jvm/functions/Function1;Ljava/util/List;)V
    //   168: checkcast kotlin/jvm/functions/Function1
    //   171: ldc -1117249557
    //   173: iconst_1
    //   174: new com/aibrowser/desktop/DesktopPrivateSearchResultsKt$VideoResults$lambda$0$0$0$$inlined$items$default$5
    //   177: dup
    //   178: aload #4
    //   180: aload_1
    //   181: invokespecial <init> : (Ljava/util/List;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)V
    //   184: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   187: checkcast kotlin/jvm/functions/Function4
    //   190: invokeinterface items : (ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V
    //   195: aload_0
    //   196: invokevirtual getPrivateSearchResults : ()Ljava/util/List;
    //   199: checkcast java/util/Collection
    //   202: invokeinterface isEmpty : ()Z
    //   207: ifne -> 214
    //   210: iconst_1
    //   211: goto -> 215
    //   214: iconst_0
    //   215: ifeq -> 247
    //   218: aload_2
    //   219: aconst_null
    //   220: <illegal opcode> invoke : ()Lkotlin/jvm/functions/Function1;
    //   225: aconst_null
    //   226: ldc -1743002299
    //   228: iconst_1
    //   229: aload_0
    //   230: aload_1
    //   231: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function3;
    //   236: invokestatic composableLambdaInstance$5f26acf7 : (IZLkotlin/Function;)Landroidx/compose/runtime/internal/ComposableLambda;
    //   239: checkcast kotlin/jvm/functions/Function3
    //   242: iconst_5
    //   243: aconst_null
    //   244: invokestatic item$default : (Landroidx/compose/foundation/lazy/grid/LazyGridScope;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    //   247: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   250: areturn
  }
  
  private static final Unit VideoResults$lambda$0(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, BoxWithConstraintsScope paramBoxWithConstraintsScope, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: ldc '$this$BoxWithConstraints'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: iload #4
    //   8: istore #5
    //   10: iload #4
    //   12: bipush #6
    //   14: iand
    //   15: ifne -> 38
    //   18: iload #5
    //   20: aload_3
    //   21: aload_2
    //   22: invokeinterface changed : (Ljava/lang/Object;)Z
    //   27: ifeq -> 34
    //   30: iconst_4
    //   31: goto -> 35
    //   34: iconst_2
    //   35: ior
    //   36: istore #5
    //   38: aload_3
    //   39: iload #5
    //   41: bipush #19
    //   43: iand
    //   44: bipush #18
    //   46: if_icmpeq -> 53
    //   49: iconst_1
    //   50: goto -> 54
    //   53: iconst_0
    //   54: iload #5
    //   56: iconst_1
    //   57: iand
    //   58: invokeinterface shouldExecute : (ZI)Z
    //   63: ifeq -> 297
    //   66: aload_2
    //   67: invokeinterface getMaxWidth-D9Ej5fM : ()F
    //   72: ldc 1050.0
    //   74: invokestatic constructor-impl : (F)F
    //   77: invokestatic compareTo-0680j_4 : (FF)I
    //   80: iflt -> 87
    //   83: iconst_3
    //   84: goto -> 109
    //   87: aload_2
    //   88: invokeinterface getMaxWidth-D9Ej5fM : ()F
    //   93: ldc 680.0
    //   95: invokestatic constructor-impl : (F)F
    //   98: invokestatic compareTo-0680j_4 : (FF)I
    //   101: iflt -> 108
    //   104: iconst_2
    //   105: goto -> 109
    //   108: iconst_1
    //   109: istore_2
    //   110: new androidx/compose/foundation/lazy/grid/GridCells$Fixed
    //   113: dup
    //   114: iload_2
    //   115: invokespecial <init> : (I)V
    //   118: astore_2
    //   119: fconst_0
    //   120: fconst_0
    //   121: fconst_0
    //   122: ldc 24.0
    //   124: invokestatic constructor-impl : (F)F
    //   127: bipush #7
    //   129: invokestatic PaddingValues-a9UjIt4$default$7a11cd6c : (FFFFI)Landroidx/compose/foundation/layout/PaddingValues;
    //   132: astore #4
    //   134: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   137: pop
    //   138: ldc 12.0
    //   140: invokestatic constructor-impl : (F)F
    //   143: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   146: astore #5
    //   148: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   151: pop
    //   152: ldc 12.0
    //   154: invokestatic constructor-impl : (F)F
    //   157: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   160: astore #6
    //   162: aload_2
    //   163: checkcast androidx/compose/foundation/lazy/grid/GridCells
    //   166: aconst_null
    //   167: aconst_null
    //   168: aload #4
    //   170: iconst_0
    //   171: aload #6
    //   173: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   176: aload #5
    //   178: checkcast androidx/compose/foundation/layout/Arrangement$Horizontal
    //   181: aconst_null
    //   182: iconst_0
    //   183: aconst_null
    //   184: aload_3
    //   185: astore_2
    //   186: aload_3
    //   187: aload_0
    //   188: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   193: aload_3
    //   194: aload_1
    //   195: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   200: ior
    //   201: istore #4
    //   203: aload_2
    //   204: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   209: astore #5
    //   211: iload #4
    //   213: ifne -> 228
    //   216: aload #5
    //   218: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   221: pop
    //   222: invokestatic getEmpty : ()Ljava/lang/Object;
    //   225: if_acmpne -> 277
    //   228: pop
    //   229: pop
    //   230: pop
    //   231: astore #7
    //   233: astore #6
    //   235: pop
    //   236: astore #5
    //   238: pop
    //   239: pop
    //   240: astore #4
    //   242: aload_0
    //   243: aload_1
    //   244: <illegal opcode> invoke : (Lcom/aibrowser/desktop/model/DesktopBrowserState;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;)Lkotlin/jvm/functions/Function1;
    //   249: astore_0
    //   250: aload #4
    //   252: aconst_null
    //   253: aconst_null
    //   254: aload #5
    //   256: iconst_0
    //   257: aload #6
    //   259: aload #7
    //   261: aconst_null
    //   262: iconst_0
    //   263: aconst_null
    //   264: aload_0
    //   265: astore_0
    //   266: aload_2
    //   267: aload_0
    //   268: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   273: aload_0
    //   274: goto -> 279
    //   277: aload #5
    //   279: checkcast kotlin/jvm/functions/Function1
    //   282: dup
    //   283: astore_0
    //   284: aload_3
    //   285: ldc 1772544
    //   287: iconst_0
    //   288: sipush #918
    //   291: invokestatic LazyVerticalGrid : (Landroidx/compose/foundation/lazy/grid/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLandroidx/compose/foundation/OverscrollEffect;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V
    //   294: goto -> 303
    //   297: aload_3
    //   298: invokeinterface skipToGroupEnd : ()V
    //   303: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   306: areturn
  }
  
  private static final Unit VideoResults$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, int paramInt1, Composer paramComposer, int paramInt2) {
    VideoResults(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramModifier, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit contextItems$lambda$0$0(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      ResearchAnswer(paramDesktopSearchResearchAnswer, paramDesktopPrivateSearchActions, paramComposer, DesktopSearchResearchAnswer.$stable);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit contextItems$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, LazyItemScope paramLazyItemScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramLazyItemScope, "$this$item");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      RelatedSearches(paramDesktopBrowserState.getPrivateSearchRelatedQueries(), paramDesktopPrivateSearchActions, paramComposer, 0);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit WebResultCard$lambda$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResult(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit WebResultCard$lambda$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    Composer composer;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(16.0F));
      Arrangement.Vertical vertical = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(5.0F));
      Composer composer2 = paramComposer;
      Alignment.Horizontal horizontal = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy = ColumnKt.columnMeasurePolicy(vertical, horizontal, composer2, 6);
      modifier = modifier;
      measurePolicy = measurePolicy;
      Composer composer1;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer1 = composer2, 0));
      CompositionLocalMap compositionLocalMap = composer1.getCurrentCompositionLocalMap();
      modifier = ComposedModifierKt.materializeModifier(composer1, modifier);
      Function0 function0 = ComposeUiNode.Companion.getConstructor();
      if (!((composer1 = composer1).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer1.startReusableNode();
      if (composer1.getInserting()) {
        composer1.createNode(function0);
      } else {
        composer1.useNode();
      } 
      Composer composer3;
      Updater.set-impl(composer3 = composer3 = composer1, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer3, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer3, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer3, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer3, modifier, ComposeUiNode.Companion.getSetModifier());
      composer = composer1;
      composer = composer;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      ResultOrigin(paramDesktopSearchResult, composer, 0);
      ResultTitle(paramDesktopSearchResult.getTitle(), composer, 0);
      if (!StringsKt.isBlank(paramDesktopSearchResult.getExcerpt())) {
        composer.startReplaceGroup(892495711);
        TextKt.Text-Nvy7gAk(paramDesktopSearchResult.getExcerpt(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 3, 0, null, null, composer, 0, 24576, 245758);
        composer.endReplaceGroup();
      } else {
        composer.startReplaceGroup(1897595941);
        composer.endReplaceGroup();
      } 
      ResultMetadata(paramDesktopSearchResult, composer, 0);
      ResultActions(paramDesktopSearchResult, paramDesktopPrivateSearchActions, composer, 0);
      composer1.endNode();
    } else {
      composer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit WebResultCard$lambda$2(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    WebResultCard(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit NewsResultCard$lambda$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResult(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit NewsResultCard$lambda$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    MeasurePolicy measurePolicy;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Modifier modifier2 = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(14.0F));
      Arrangement.Horizontal horizontal1 = (Arrangement.Horizontal)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(14.0F));
      Composer composer6 = paramComposer;
      Alignment.Vertical vertical = Alignment.Companion.getTop();
      MeasurePolicy measurePolicy1 = RowKt.rowMeasurePolicy(horizontal1, vertical, composer6, 6);
      modifier2 = modifier2;
      measurePolicy1 = measurePolicy1;
      Composer composer4;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4 = composer6, 0));
      CompositionLocalMap compositionLocalMap = composer4.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer4, modifier2);
      Function0 function02 = ComposeUiNode.Companion.getConstructor();
      if (!((composer4 = composer4).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer4.startReusableNode();
      if (composer4.getInserting()) {
        composer4.createNode(function02);
      } else {
        composer4.useNode();
      } 
      Composer composer8;
      Updater.set-impl(composer8 = composer8 = composer4, measurePolicy1, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer8, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer8, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer8, modifier2, ComposeUiNode.Companion.getSetModifier());
      Composer composer2 = composer4;
      composer2 = composer2;
      RowScope rowScope = (RowScope)RowScopeInstance.INSTANCE;
      SearchThumbnail(paramDesktopSearchResult, paramDesktopPrivateSearchActions, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(160.0F)), Dp.constructor-impl(100.0F)), NewspaperKt.getNewspaper(Icons.getDefault()), composer2, 384);
      Modifier modifier1 = RowScope.weight$default(rowScope, (Modifier)Modifier.Companion, 1.0F, false, 2, null);
      Arrangement.Vertical vertical1 = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(5.0F));
      Composer composer5 = composer2;
      Alignment.Horizontal horizontal = Alignment.Companion.getStart();
      measurePolicy = ColumnKt.columnMeasurePolicy(vertical1, horizontal, composer5, 6);
      modifier1 = modifier1;
      measurePolicy = measurePolicy;
      Composer composer3;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3 = composer5, 0));
      compositionLocalMap = composer3.getCurrentCompositionLocalMap();
      modifier1 = ComposedModifierKt.materializeModifier(composer3, modifier1);
      Function0 function01 = ComposeUiNode.Companion.getConstructor();
      if (!((composer3 = composer3).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer3.startReusableNode();
      if (composer3.getInserting()) {
        composer3.createNode(function01);
      } else {
        composer3.useNode();
      } 
      Composer composer7;
      Updater.set-impl(composer7 = composer7 = composer3, measurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer7, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer7, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer7, modifier1, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer3;
      composer1 = composer1;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      ResultOrigin(paramDesktopSearchResult, composer1, 0);
      ResultTitle(paramDesktopSearchResult.getTitle(), composer1, 0);
      ResultMetadata(paramDesktopSearchResult, composer1, 0);
      if (!StringsKt.isBlank(paramDesktopSearchResult.getExcerpt())) {
        composer1.startReplaceGroup(2110306122);
        TextKt.Text-Nvy7gAk(paramDesktopSearchResult.getExcerpt(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, null, composer1, 0, 24576, 245758);
        composer1.endReplaceGroup();
      } else {
        composer1.startReplaceGroup(995013018);
        composer1.endReplaceGroup();
      } 
      composer3.endNode();
      composer4.endNode();
    } else {
      measurePolicy.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit NewsResultCard$lambda$2(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    NewsResultCard(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ImageResultCard$lambda$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResult(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit ImageResultCard$lambda$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    String str;
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      Composer composer6 = paramComposer;
      Modifier modifier2 = (Modifier)Modifier.Companion;
      Arrangement.Vertical vertical2 = Arrangement.getTop();
      Alignment.Horizontal horizontal2 = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy2 = ColumnKt.columnMeasurePolicy(vertical2, horizontal2, composer6, 0);
      modifier2 = modifier2;
      measurePolicy2 = measurePolicy2;
      Composer composer4;
      int j = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4 = composer6, 0));
      CompositionLocalMap compositionLocalMap = composer4.getCurrentCompositionLocalMap();
      modifier2 = ComposedModifierKt.materializeModifier(composer4, modifier2);
      Function0 function02 = ComposeUiNode.Companion.getConstructor();
      if (!((composer4 = composer4).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer4.startReusableNode();
      if (composer4.getInserting()) {
        composer4.createNode(function02);
      } else {
        composer4.useNode();
      } 
      Composer composer8;
      Updater.set-impl(composer8 = composer8 = composer4, measurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer8, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer8, Integer.valueOf(j), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer8, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer8, modifier2, ComposeUiNode.Companion.getSetModifier());
      Composer composer2 = composer4;
      composer2 = composer2;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      SearchThumbnail(paramDesktopSearchResult, paramDesktopPrivateSearchActions, AspectRatioKt.aspectRatio$default$6963b20(SizeKt.fillMaxWidth$default$37eaabc2((Modifier)Modifier.Companion, 0.0F, 1), 1.3333334F, false, 2), ImageKt.getImage(Icons.getDefault()), composer2, 384);
      Modifier modifier1 = PaddingKt.padding-3ABfNKs((Modifier)Modifier.Companion, Dp.constructor-impl(10.0F));
      Arrangement.Vertical vertical1 = (Arrangement.Vertical)Arrangement.spacedBy-0680j_4(Dp.constructor-impl(3.0F));
      Composer composer5 = composer2;
      Alignment.Horizontal horizontal1 = Alignment.Companion.getStart();
      MeasurePolicy measurePolicy1 = ColumnKt.columnMeasurePolicy(vertical1, horizontal1, composer5, 6);
      modifier1 = modifier1;
      measurePolicy1 = measurePolicy1;
      Composer composer3;
      int i = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3 = composer5, 0));
      compositionLocalMap = composer3.getCurrentCompositionLocalMap();
      modifier1 = ComposedModifierKt.materializeModifier(composer3, modifier1);
      Function0 function01 = ComposeUiNode.Companion.getConstructor();
      if (!((composer3 = composer3).getApplier() instanceof androidx.compose.runtime.Applier))
        ComposablesKt.invalidApplier(); 
      composer3.startReusableNode();
      if (composer3.getInserting()) {
        composer3.createNode(function01);
      } else {
        composer3.useNode();
      } 
      Composer composer7;
      Updater.set-impl(composer7 = composer7 = composer3, measurePolicy1, ComposeUiNode.Companion.getSetMeasurePolicy());
      Updater.set-impl(composer7, compositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
      Updater.set-impl(composer7, Integer.valueOf(i), ComposeUiNode.Companion.getSetCompositeKeyHash());
      Updater.reconcile-impl(composer7, ComposeUiNode.Companion.getApplyOnDeactivatedNodeAssertion());
      Updater.set-impl(composer7, modifier1, ComposeUiNode.Companion.getSetModifier());
      Composer composer1 = composer3;
      composer1 = composer1;
      (ColumnScope)ColumnScopeInstance.INSTANCE;
      str = paramDesktopSearchResult.getTitle();
      FontWeight fontWeight = FontWeight.access$getSemiBold$cp();
      int k = TextOverflow.access$getEllipsis$cp();
      TextKt.Text-Nvy7gAk(str, null, 0L, null, 0L, null, fontWeight, null, 0L, null, null, 0L, k, false, 2, 0, null, null, composer1, 1572864, 24960, 241598);
      str = resultOrigin(paramDesktopSearchResult.getUrl());
      TextStyle textStyle = MaterialTheme.getTypography(composer1, 6).getBodySmall();
      TextKt.Text-Nvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, textStyle, composer1, 0, 24576, 114686);
      composer3.endNode();
      composer4.endNode();
    } else {
      str.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit ImageResultCard$lambda$2(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    ImageResultCard(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit VideoResultCard$lambda$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResultInNewTab(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit VideoResultCard$lambda$1$0$0$0$0(String paramString, Composer paramComposer, int paramInt) {
    if (paramComposer.shouldExecute(((paramInt & 0x3) != 2), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, PaddingKt.padding-VpY3zN4((Modifier)Modifier.Companion, Dp.constructor-impl(6.0F), Dp.constructor-impl(2.0F)), MaterialTheme.getColorScheme(paramComposer, 6).getInverseOnSurface-0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.getTypography(paramComposer, 6).getLabelSmall(), paramComposer, 48, 0, 131064);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit VideoResultCard$lambda$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: iload_3
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_3
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 1175
    //   24: aload_2
    //   25: astore #5
    //   27: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   30: checkcast androidx/compose/ui/Modifier
    //   33: astore_2
    //   34: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   37: pop
    //   38: invokestatic getTop : ()Landroidx/compose/foundation/layout/Arrangement$Vertical;
    //   41: astore_3
    //   42: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   45: pop
    //   46: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   49: astore #4
    //   51: aload_3
    //   52: aload #4
    //   54: aload #5
    //   56: iconst_0
    //   57: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   60: astore_3
    //   61: aload_2
    //   62: astore_2
    //   63: aload_3
    //   64: astore_3
    //   65: aload #5
    //   67: dup
    //   68: astore #4
    //   70: iconst_0
    //   71: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   74: invokestatic hashCode : (J)I
    //   77: istore #5
    //   79: aload #4
    //   81: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   86: astore #6
    //   88: aload #4
    //   90: aload_2
    //   91: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   94: astore_2
    //   95: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   98: pop
    //   99: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   102: astore #7
    //   104: aload #4
    //   106: dup
    //   107: astore #4
    //   109: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   114: instanceof androidx/compose/runtime/Applier
    //   117: ifne -> 123
    //   120: invokestatic invalidApplier : ()V
    //   123: aload #4
    //   125: invokeinterface startReusableNode : ()V
    //   130: aload #4
    //   132: invokeinterface getInserting : ()Z
    //   137: ifeq -> 152
    //   140: aload #4
    //   142: aload #7
    //   144: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   149: goto -> 159
    //   152: aload #4
    //   154: invokeinterface useNode : ()V
    //   159: aload #4
    //   161: dup
    //   162: astore #9
    //   164: dup
    //   165: astore #7
    //   167: aload_3
    //   168: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   171: pop
    //   172: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   175: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   178: aload #7
    //   180: aload #6
    //   182: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   185: pop
    //   186: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   189: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   192: aload #7
    //   194: iload #5
    //   196: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   199: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   202: pop
    //   203: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   206: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   209: aload #7
    //   211: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   214: pop
    //   215: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   218: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   221: aload #7
    //   223: aload_2
    //   224: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   227: pop
    //   228: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   231: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   234: aload #4
    //   236: astore_2
    //   237: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   240: aload_2
    //   241: astore_2
    //   242: checkcast androidx/compose/foundation/layout/ColumnScope
    //   245: pop
    //   246: aload_2
    //   247: astore_3
    //   248: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   251: checkcast androidx/compose/ui/Modifier
    //   254: astore #5
    //   256: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   259: pop
    //   260: invokestatic getTopStart : ()Landroidx/compose/ui/Alignment;
    //   263: dup
    //   264: astore #6
    //   266: iconst_0
    //   267: invokestatic maybeCachedBoxMeasurePolicy : (Landroidx/compose/ui/Alignment;Z)Landroidx/compose/ui/layout/MeasurePolicy;
    //   270: astore #6
    //   272: aload #5
    //   274: astore #5
    //   276: aload #6
    //   278: astore #6
    //   280: aload_3
    //   281: dup
    //   282: astore_3
    //   283: iconst_0
    //   284: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   287: invokestatic hashCode : (J)I
    //   290: istore #7
    //   292: aload_3
    //   293: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   298: astore #8
    //   300: aload_3
    //   301: aload #5
    //   303: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   306: astore #5
    //   308: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   311: pop
    //   312: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   315: astore #9
    //   317: aload_3
    //   318: dup
    //   319: astore_3
    //   320: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   325: instanceof androidx/compose/runtime/Applier
    //   328: ifne -> 334
    //   331: invokestatic invalidApplier : ()V
    //   334: aload_3
    //   335: invokeinterface startReusableNode : ()V
    //   340: aload_3
    //   341: invokeinterface getInserting : ()Z
    //   346: ifeq -> 360
    //   349: aload_3
    //   350: aload #9
    //   352: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   357: goto -> 366
    //   360: aload_3
    //   361: invokeinterface useNode : ()V
    //   366: aload_3
    //   367: dup
    //   368: astore #9
    //   370: dup
    //   371: astore #9
    //   373: aload #6
    //   375: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   378: pop
    //   379: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   382: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   385: aload #9
    //   387: aload #8
    //   389: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   392: pop
    //   393: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   396: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   399: aload #9
    //   401: iload #7
    //   403: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   406: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   409: pop
    //   410: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   413: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   416: aload #9
    //   418: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   421: pop
    //   422: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   425: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   428: aload #9
    //   430: aload #5
    //   432: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   435: pop
    //   436: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   439: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   442: aload_3
    //   443: astore #5
    //   445: getstatic androidx/compose/foundation/layout/BoxScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/BoxScopeInstance;
    //   448: aload #5
    //   450: astore #5
    //   452: checkcast androidx/compose/foundation/layout/BoxScope
    //   455: astore #6
    //   457: aload_0
    //   458: aload_1
    //   459: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   462: checkcast androidx/compose/ui/Modifier
    //   465: fconst_0
    //   466: iconst_1
    //   467: invokestatic fillMaxWidth$default$37eaabc2 : (Landroidx/compose/ui/Modifier;FI)Landroidx/compose/ui/Modifier;
    //   470: ldc 1.7777778
    //   472: iconst_0
    //   473: iconst_2
    //   474: invokestatic aspectRatio$default$6963b20 : (Landroidx/compose/ui/Modifier;FZI)Landroidx/compose/ui/Modifier;
    //   477: getstatic androidx/compose/material/icons/Icons.INSTANCE : Landroidx/compose/material/icons/Icons;
    //   480: pop
    //   481: invokestatic getDefault : ()Landroidx/compose/material/icons/Icons$Filled;
    //   484: invokestatic getPlayArrow : (Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;
    //   487: aload #5
    //   489: sipush #384
    //   492: invokestatic SearchThumbnail : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/runtime/Composer;I)V
    //   495: aload #6
    //   497: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   500: checkcast androidx/compose/ui/Modifier
    //   503: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   506: pop
    //   507: invokestatic getCenter : ()Landroidx/compose/ui/Alignment;
    //   510: invokeinterface align : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;)Landroidx/compose/ui/Modifier;
    //   515: bipush #50
    //   517: invokestatic RoundedCornerShape : (I)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   520: checkcast androidx/compose/ui/graphics/Shape
    //   523: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   526: pop
    //   527: aload #5
    //   529: bipush #6
    //   531: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   534: invokevirtual getSurface-0d7_KjU : ()J
    //   537: ldc 0.86
    //   539: fconst_0
    //   540: fconst_0
    //   541: fconst_0
    //   542: bipush #14
    //   544: invokestatic copy-wmQWz5c$default$65b62ebc : (JFFFFI)J
    //   547: lconst_0
    //   548: fconst_0
    //   549: fconst_0
    //   550: aconst_null
    //   551: getstatic com/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt.INSTANCE : Lcom/aibrowser/desktop/ComposableSingletons$DesktopPrivateSearchResultsKt;
    //   554: pop
    //   555: invokestatic getLambda$-876226729$AI_Browser_desktop_app : ()Lkotlin/jvm/functions/Function2;
    //   558: aload #5
    //   560: ldc 12582912
    //   562: bipush #120
    //   564: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   567: aload_0
    //   568: invokevirtual getDurationSeconds : ()Ljava/lang/Long;
    //   571: dup
    //   572: astore_1
    //   573: dup
    //   574: ifnull -> 632
    //   577: dup
    //   578: astore #43
    //   580: checkcast java/lang/Number
    //   583: invokevirtual longValue : ()J
    //   586: lstore #44
    //   588: lconst_0
    //   589: lload #44
    //   591: lcmp
    //   592: ifgt -> 612
    //   595: lload #44
    //   597: ldc2_w 360000
    //   600: lcmp
    //   601: ifge -> 608
    //   604: iconst_1
    //   605: goto -> 613
    //   608: iconst_0
    //   609: goto -> 613
    //   612: iconst_0
    //   613: ifeq -> 621
    //   616: aload #43
    //   618: goto -> 622
    //   621: aconst_null
    //   622: dup
    //   623: ifnull -> 632
    //   626: invokevirtual longValue : ()J
    //   629: goto -> 637
    //   632: pop
    //   633: aconst_null
    //   634: goto -> 771
    //   637: dup2
    //   638: lstore #40
    //   640: ldc2_w 3600
    //   643: ldiv
    //   644: lstore #42
    //   646: lload #40
    //   648: ldc2_w 3600
    //   651: lrem
    //   652: ldc2_w 60
    //   655: ldiv
    //   656: lstore #44
    //   658: lload #40
    //   660: ldc2_w 60
    //   663: lrem
    //   664: lstore #46
    //   666: lload #42
    //   668: lconst_0
    //   669: lcmp
    //   670: ifle -> 728
    //   673: ldc '%d:%02d:%02d'
    //   675: astore_1
    //   676: iconst_3
    //   677: anewarray java/lang/Object
    //   680: dup
    //   681: astore #7
    //   683: iconst_0
    //   684: lload #42
    //   686: invokestatic valueOf : (J)Ljava/lang/Long;
    //   689: aastore
    //   690: aload #7
    //   692: iconst_1
    //   693: lload #44
    //   695: invokestatic valueOf : (J)Ljava/lang/Long;
    //   698: aastore
    //   699: aload #7
    //   701: iconst_2
    //   702: lload #46
    //   704: invokestatic valueOf : (J)Ljava/lang/Long;
    //   707: aastore
    //   708: aload_1
    //   709: aload #7
    //   711: dup
    //   712: arraylength
    //   713: invokestatic copyOf : ([Ljava/lang/Object;I)[Ljava/lang/Object;
    //   716: invokestatic format : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   719: dup
    //   720: ldc 'format(...)'
    //   722: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   725: goto -> 771
    //   728: ldc '%d:%02d'
    //   730: astore_1
    //   731: iconst_2
    //   732: anewarray java/lang/Object
    //   735: dup
    //   736: astore #7
    //   738: iconst_0
    //   739: lload #44
    //   741: invokestatic valueOf : (J)Ljava/lang/Long;
    //   744: aastore
    //   745: aload #7
    //   747: iconst_1
    //   748: lload #46
    //   750: invokestatic valueOf : (J)Ljava/lang/Long;
    //   753: aastore
    //   754: aload_1
    //   755: aload #7
    //   757: dup
    //   758: arraylength
    //   759: invokestatic copyOf : ([Ljava/lang/Object;I)[Ljava/lang/Object;
    //   762: invokestatic format : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   765: dup
    //   766: ldc 'format(...)'
    //   768: invokestatic checkNotNullExpressionValue : (Ljava/lang/Object;Ljava/lang/String;)V
    //   771: dup
    //   772: astore_1
    //   773: ifnonnull -> 795
    //   776: aload #5
    //   778: ldc -464520607
    //   780: invokeinterface startReplaceGroup : (I)V
    //   785: aload #5
    //   787: invokeinterface endReplaceGroup : ()V
    //   792: goto -> 898
    //   795: aload #5
    //   797: ldc -464520606
    //   799: invokeinterface startReplaceGroup : (I)V
    //   804: aload_1
    //   805: astore_1
    //   806: aload #6
    //   808: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   811: checkcast androidx/compose/ui/Modifier
    //   814: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   817: pop
    //   818: invokestatic getBottomEnd : ()Landroidx/compose/ui/Alignment;
    //   821: invokeinterface align : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;)Landroidx/compose/ui/Modifier;
    //   826: ldc 8.0
    //   828: invokestatic constructor-impl : (F)F
    //   831: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   834: ldc 6.0
    //   836: invokestatic constructor-impl : (F)F
    //   839: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   842: checkcast androidx/compose/ui/graphics/Shape
    //   845: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   848: pop
    //   849: aload #5
    //   851: bipush #6
    //   853: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   856: invokevirtual getInverseSurface-0d7_KjU : ()J
    //   859: lconst_0
    //   860: fconst_0
    //   861: fconst_0
    //   862: aconst_null
    //   863: ldc -353228029
    //   865: iconst_1
    //   866: aload_1
    //   867: <illegal opcode> invoke : (Ljava/lang/String;)Lkotlin/jvm/functions/Function2;
    //   872: aload #5
    //   874: bipush #54
    //   876: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   879: checkcast kotlin/jvm/functions/Function2
    //   882: aload #5
    //   884: ldc 12582912
    //   886: bipush #120
    //   888: invokestatic Surface-T9BRK9s : (Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   891: aload #5
    //   893: invokeinterface endReplaceGroup : ()V
    //   898: aload_3
    //   899: invokeinterface endNode : ()V
    //   904: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   907: checkcast androidx/compose/ui/Modifier
    //   910: ldc 12.0
    //   912: invokestatic constructor-impl : (F)F
    //   915: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   918: astore #5
    //   920: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   923: pop
    //   924: ldc 4.0
    //   926: invokestatic constructor-impl : (F)F
    //   929: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   932: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   935: astore #6
    //   937: aload_2
    //   938: astore_3
    //   939: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   942: pop
    //   943: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   946: astore_1
    //   947: aload #6
    //   949: aload_1
    //   950: aload_3
    //   951: bipush #6
    //   953: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   956: astore #6
    //   958: aload #5
    //   960: astore #5
    //   962: aload #6
    //   964: astore #6
    //   966: aload_3
    //   967: dup
    //   968: astore_3
    //   969: iconst_0
    //   970: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   973: invokestatic hashCode : (J)I
    //   976: istore #7
    //   978: aload_3
    //   979: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   984: astore #8
    //   986: aload_3
    //   987: aload #5
    //   989: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   992: astore #5
    //   994: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   997: pop
    //   998: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   1001: astore #9
    //   1003: aload_3
    //   1004: dup
    //   1005: astore_3
    //   1006: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   1011: instanceof androidx/compose/runtime/Applier
    //   1014: ifne -> 1020
    //   1017: invokestatic invalidApplier : ()V
    //   1020: aload_3
    //   1021: invokeinterface startReusableNode : ()V
    //   1026: aload_3
    //   1027: invokeinterface getInserting : ()Z
    //   1032: ifeq -> 1046
    //   1035: aload_3
    //   1036: aload #9
    //   1038: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   1043: goto -> 1052
    //   1046: aload_3
    //   1047: invokeinterface useNode : ()V
    //   1052: aload_3
    //   1053: dup
    //   1054: astore #9
    //   1056: dup
    //   1057: astore #9
    //   1059: aload #6
    //   1061: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1064: pop
    //   1065: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   1068: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1071: aload #9
    //   1073: aload #8
    //   1075: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1078: pop
    //   1079: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   1082: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1085: aload #9
    //   1087: iload #7
    //   1089: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   1092: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1095: pop
    //   1096: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   1099: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1102: aload #9
    //   1104: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1107: pop
    //   1108: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   1111: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   1114: aload #9
    //   1116: aload #5
    //   1118: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   1121: pop
    //   1122: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   1125: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   1128: aload_3
    //   1129: astore #5
    //   1131: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   1134: aload #5
    //   1136: astore #5
    //   1138: checkcast androidx/compose/foundation/layout/ColumnScope
    //   1141: pop
    //   1142: aload_0
    //   1143: invokevirtual getTitle : ()Ljava/lang/String;
    //   1146: aload #5
    //   1148: iconst_0
    //   1149: invokestatic ResultTitle : (Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V
    //   1152: aload_0
    //   1153: aload #5
    //   1155: iconst_0
    //   1156: invokestatic ResultMetadata : (Lcom/aibrowser/desktop/search/DesktopSearchResult;Landroidx/compose/runtime/Composer;I)V
    //   1159: aload_3
    //   1160: invokeinterface endNode : ()V
    //   1165: aload #4
    //   1167: invokeinterface endNode : ()V
    //   1172: goto -> 1181
    //   1175: aload_2
    //   1176: invokeinterface skipToGroupEnd : ()V
    //   1181: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   1184: areturn
  }
  
  private static final Unit VideoResultCard$lambda$2(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    VideoResultCard(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit SearchThumbnail$lambda$3(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Modifier paramModifier, ImageVector paramImageVector, int paramInt1, Composer paramComposer, int paramInt2) {
    SearchThumbnail(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramModifier, paramImageVector, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultOrigin$lambda$0(DesktopSearchResult paramDesktopSearchResult, int paramInt1, Composer paramComposer, int paramInt2) {
    ResultOrigin(paramDesktopSearchResult, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultTitle$lambda$0(String paramString, int paramInt1, Composer paramComposer, int paramInt2) {
    ResultTitle(paramString, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultMetadata$lambda$0(DesktopSearchResult paramDesktopSearchResult, int paramInt1, Composer paramComposer, int paramInt2) {
    ResultMetadata(paramDesktopSearchResult, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultActions$lambda$0$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResult(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultActions$lambda$0$1$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchResult paramDesktopSearchResult) {
    paramDesktopPrivateSearchActions.openResultInNewTab(paramDesktopSearchResult.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit ResultActions$lambda$1(DesktopSearchResult paramDesktopSearchResult, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    ResultActions(paramDesktopSearchResult, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit ResearchAnswer$lambda$0$0$0$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopSearchCitation paramDesktopSearchCitation) {
    paramDesktopPrivateSearchActions.openResult(paramDesktopSearchCitation.getUrl());
    return Unit.INSTANCE;
  }
  
  private static final Unit ResearchAnswer$lambda$0(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_2
    //   1: iload_3
    //   2: iconst_3
    //   3: iand
    //   4: iconst_2
    //   5: if_icmpeq -> 12
    //   8: iconst_1
    //   9: goto -> 13
    //   12: iconst_0
    //   13: iload_3
    //   14: iconst_1
    //   15: iand
    //   16: invokeinterface shouldExecute : (ZI)Z
    //   21: ifeq -> 580
    //   24: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   27: checkcast androidx/compose/ui/Modifier
    //   30: ldc 18.0
    //   32: invokestatic constructor-impl : (F)F
    //   35: invokestatic padding-3ABfNKs : (Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;
    //   38: astore_3
    //   39: getstatic androidx/compose/foundation/layout/Arrangement.INSTANCE : Landroidx/compose/foundation/layout/Arrangement;
    //   42: pop
    //   43: ldc 8.0
    //   45: invokestatic constructor-impl : (F)F
    //   48: invokestatic spacedBy-0680j_4 : (F)Landroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical;
    //   51: checkcast androidx/compose/foundation/layout/Arrangement$Vertical
    //   54: astore #4
    //   56: aload_2
    //   57: astore #5
    //   59: getstatic androidx/compose/ui/Alignment.Companion : Landroidx/compose/ui/Alignment$Companion;
    //   62: pop
    //   63: invokestatic getStart : ()Landroidx/compose/ui/Alignment$Horizontal;
    //   66: astore_2
    //   67: aload #4
    //   69: aload_2
    //   70: aload #5
    //   72: bipush #6
    //   74: invokestatic columnMeasurePolicy : (Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;
    //   77: astore_2
    //   78: aload_3
    //   79: astore_3
    //   80: aload_2
    //   81: astore_2
    //   82: aload #5
    //   84: dup
    //   85: astore #4
    //   87: iconst_0
    //   88: invokestatic getCurrentCompositeKeyHashCode : (Landroidx/compose/runtime/Composer;I)J
    //   91: invokestatic hashCode : (J)I
    //   94: istore #5
    //   96: aload #4
    //   98: invokeinterface getCurrentCompositionLocalMap : ()Landroidx/compose/runtime/CompositionLocalMap;
    //   103: astore #6
    //   105: aload #4
    //   107: aload_3
    //   108: invokestatic materializeModifier : (Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;
    //   111: astore_3
    //   112: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   115: pop
    //   116: invokestatic getConstructor : ()Lkotlin/jvm/functions/Function0;
    //   119: astore #7
    //   121: aload #4
    //   123: dup
    //   124: astore #4
    //   126: invokeinterface getApplier : ()Landroidx/compose/runtime/Applier;
    //   131: instanceof androidx/compose/runtime/Applier
    //   134: ifne -> 140
    //   137: invokestatic invalidApplier : ()V
    //   140: aload #4
    //   142: invokeinterface startReusableNode : ()V
    //   147: aload #4
    //   149: invokeinterface getInserting : ()Z
    //   154: ifeq -> 169
    //   157: aload #4
    //   159: aload #7
    //   161: invokeinterface createNode : (Lkotlin/jvm/functions/Function0;)V
    //   166: goto -> 176
    //   169: aload #4
    //   171: invokeinterface useNode : ()V
    //   176: aload #4
    //   178: dup
    //   179: astore #7
    //   181: dup
    //   182: astore #7
    //   184: aload_2
    //   185: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   188: pop
    //   189: invokestatic getSetMeasurePolicy : ()Lkotlin/jvm/functions/Function2;
    //   192: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   195: aload #7
    //   197: aload #6
    //   199: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   202: pop
    //   203: invokestatic getSetResolvedCompositionLocals : ()Lkotlin/jvm/functions/Function2;
    //   206: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   209: aload #7
    //   211: iload #5
    //   213: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   216: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   219: pop
    //   220: invokestatic getSetCompositeKeyHash : ()Lkotlin/jvm/functions/Function2;
    //   223: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   226: aload #7
    //   228: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   231: pop
    //   232: invokestatic getApplyOnDeactivatedNodeAssertion : ()Lkotlin/jvm/functions/Function1;
    //   235: invokestatic reconcile-impl : (Landroidx/compose/runtime/Composer;Lkotlin/jvm/functions/Function1;)V
    //   238: aload #7
    //   240: aload_3
    //   241: getstatic androidx/compose/ui/node/ComposeUiNode.Companion : Landroidx/compose/ui/node/ComposeUiNode$Companion;
    //   244: pop
    //   245: invokestatic getSetModifier : ()Lkotlin/jvm/functions/Function2;
    //   248: invokestatic set-impl : (Landroidx/compose/runtime/Composer;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    //   251: aload #4
    //   253: astore_2
    //   254: getstatic androidx/compose/foundation/layout/ColumnScopeInstance.INSTANCE : Landroidx/compose/foundation/layout/ColumnScopeInstance;
    //   257: aload_2
    //   258: astore_2
    //   259: checkcast androidx/compose/foundation/layout/ColumnScope
    //   262: pop
    //   263: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   266: pop
    //   267: aload_2
    //   268: bipush #6
    //   270: invokestatic getTypography : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/Typography;
    //   273: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   276: astore_3
    //   277: getstatic androidx/compose/ui/text/font/FontWeight.Companion : Landroidx/compose/ui/text/font/FontWeight$Companion;
    //   280: pop
    //   281: invokestatic access$getBold$cp : ()Landroidx/compose/ui/text/font/FontWeight;
    //   284: astore #5
    //   286: ldc 'Answer from these results'
    //   288: aconst_null
    //   289: lconst_0
    //   290: aconst_null
    //   291: lconst_0
    //   292: aconst_null
    //   293: aload #5
    //   295: aconst_null
    //   296: lconst_0
    //   297: aconst_null
    //   298: aconst_null
    //   299: lconst_0
    //   300: iconst_0
    //   301: iconst_0
    //   302: iconst_0
    //   303: iconst_0
    //   304: aconst_null
    //   305: aload_3
    //   306: aload_2
    //   307: ldc 1572870
    //   309: iconst_0
    //   310: ldc 131006
    //   312: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   315: aload_0
    //   316: invokevirtual getText : ()Ljava/lang/String;
    //   319: aconst_null
    //   320: lconst_0
    //   321: aconst_null
    //   322: lconst_0
    //   323: aconst_null
    //   324: aconst_null
    //   325: aconst_null
    //   326: lconst_0
    //   327: aconst_null
    //   328: aconst_null
    //   329: lconst_0
    //   330: iconst_0
    //   331: iconst_0
    //   332: iconst_0
    //   333: iconst_0
    //   334: aconst_null
    //   335: aconst_null
    //   336: aload_2
    //   337: iconst_0
    //   338: iconst_0
    //   339: ldc 262142
    //   341: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   344: aload_2
    //   345: ldc 1813397827
    //   347: invokeinterface startReplaceGroup : (I)V
    //   352: aload_0
    //   353: invokevirtual getCitations : ()Ljava/util/List;
    //   356: checkcast java/lang/Iterable
    //   359: dup
    //   360: astore_3
    //   361: invokeinterface iterator : ()Ljava/util/Iterator;
    //   366: astore_0
    //   367: aload_0
    //   368: invokeinterface hasNext : ()Z
    //   373: ifeq -> 564
    //   376: aload_0
    //   377: invokeinterface next : ()Ljava/lang/Object;
    //   382: dup
    //   383: astore_3
    //   384: checkcast com/aibrowser/desktop/search/DesktopSearchCitation
    //   387: dup
    //   388: astore_3
    //   389: invokevirtual getNumber : ()I
    //   392: aload_3
    //   393: invokevirtual getTitle : ()Ljava/lang/String;
    //   396: <illegal opcode> makeConcatWithConstants : (ILjava/lang/String;)Ljava/lang/String;
    //   401: astore #5
    //   403: getstatic androidx/compose/ui/Modifier.Companion : Landroidx/compose/ui/Modifier$Companion;
    //   406: checkcast androidx/compose/ui/Modifier
    //   409: iconst_0
    //   410: aconst_null
    //   411: aconst_null
    //   412: aconst_null
    //   413: aload_2
    //   414: astore #6
    //   416: aload_2
    //   417: aload_1
    //   418: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   423: aload_2
    //   424: aload_3
    //   425: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   430: ior
    //   431: istore #7
    //   433: aload #6
    //   435: invokeinterface rememberedValue : ()Ljava/lang/Object;
    //   440: astore #8
    //   442: iload #7
    //   444: ifne -> 459
    //   447: aload #8
    //   449: getstatic androidx/compose/runtime/Composer.Companion : Landroidx/compose/runtime/Composer$Companion;
    //   452: pop
    //   453: invokestatic getEmpty : ()Ljava/lang/Object;
    //   456: if_acmpne -> 493
    //   459: pop
    //   460: pop
    //   461: pop
    //   462: pop
    //   463: astore #7
    //   465: aload_1
    //   466: aload_3
    //   467: <illegal opcode> invoke : (Lcom/aibrowser/desktop/DesktopPrivateSearchActions;Lcom/aibrowser/desktop/search/DesktopSearchCitation;)Lkotlin/jvm/functions/Function0;
    //   472: astore_3
    //   473: aload #7
    //   475: iconst_0
    //   476: aconst_null
    //   477: aconst_null
    //   478: aconst_null
    //   479: aload_3
    //   480: astore_3
    //   481: aload #6
    //   483: aload_3
    //   484: invokeinterface updateRememberedValue : (Ljava/lang/Object;)V
    //   489: aload_3
    //   490: goto -> 495
    //   493: aload #8
    //   495: checkcast kotlin/jvm/functions/Function0
    //   498: dup
    //   499: astore_3
    //   500: bipush #15
    //   502: invokestatic clickable-oSLSa3U$default$48cc2f28 : (Landroidx/compose/ui/Modifier;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;I)Landroidx/compose/ui/Modifier;
    //   505: astore #6
    //   507: getstatic androidx/compose/ui/text/style/TextOverflow.Companion : Landroidx/compose/ui/text/style/TextOverflow$Companion;
    //   510: pop
    //   511: invokestatic access$getEllipsis$cp : ()I
    //   514: istore_3
    //   515: getstatic androidx/compose/material3/MaterialTheme.INSTANCE : Landroidx/compose/material3/MaterialTheme;
    //   518: pop
    //   519: aload_2
    //   520: bipush #6
    //   522: invokestatic getColorScheme : (Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/ColorScheme;
    //   525: invokevirtual getPrimary-0d7_KjU : ()J
    //   528: lstore #34
    //   530: aload #5
    //   532: aload #6
    //   534: lload #34
    //   536: aconst_null
    //   537: lconst_0
    //   538: aconst_null
    //   539: aconst_null
    //   540: aconst_null
    //   541: lconst_0
    //   542: aconst_null
    //   543: aconst_null
    //   544: lconst_0
    //   545: iload_3
    //   546: iconst_0
    //   547: iconst_1
    //   548: iconst_0
    //   549: aconst_null
    //   550: aconst_null
    //   551: aload_2
    //   552: iconst_0
    //   553: sipush #24960
    //   556: ldc 241656
    //   558: invokestatic Text-Nvy7gAk : (Ljava/lang/String;Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/text/TextAutoSize;JLandroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontFamily;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/text/style/TextAlign;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/runtime/Composer;III)V
    //   561: goto -> 367
    //   564: aload_2
    //   565: invokeinterface endReplaceGroup : ()V
    //   570: aload #4
    //   572: invokeinterface endNode : ()V
    //   577: goto -> 586
    //   580: aload_2
    //   581: invokeinterface skipToGroupEnd : ()V
    //   586: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   589: areturn
  }
  
  private static final Unit ResearchAnswer$lambda$1(DesktopSearchResearchAnswer paramDesktopSearchResearchAnswer, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    ResearchAnswer(paramDesktopSearchResearchAnswer, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit RelatedSearches$lambda$0$0$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, String paramString) {
    paramDesktopPrivateSearchActions.search(paramString, 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit RelatedSearches$lambda$0$0$1(String paramString, RowScope paramRowScope, Composer paramComposer, int paramInt) {
    Intrinsics.checkNotNullParameter(paramRowScope, "$this$TextButton");
    if (paramComposer.shouldExecute(((paramInt & 0x11) != 16), paramInt & 0x1)) {
      TextKt.Text-Nvy7gAk(paramString, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, paramComposer, 0, 0, 262142);
    } else {
      paramComposer.skipToGroupEnd();
    } 
    return Unit.INSTANCE;
  }
  
  private static final Unit RelatedSearches$lambda$1(List<String> paramList, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    RelatedSearches(paramList, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  private static final Unit Pagination$lambda$0$0$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopBrowserState paramDesktopBrowserState) {
    paramDesktopPrivateSearchActions.search(paramDesktopBrowserState.getPrivateSearchQuery(), paramDesktopBrowserState.getPrivateSearchPage() - 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit Pagination$lambda$0$1$0(DesktopPrivateSearchActions paramDesktopPrivateSearchActions, DesktopBrowserState paramDesktopBrowserState) {
    paramDesktopPrivateSearchActions.search(paramDesktopBrowserState.getPrivateSearchQuery(), paramDesktopBrowserState.getPrivateSearchPage() + 1);
    return Unit.INSTANCE;
  }
  
  private static final Unit Pagination$lambda$1(DesktopBrowserState paramDesktopBrowserState, DesktopPrivateSearchActions paramDesktopPrivateSearchActions, int paramInt1, Composer paramComposer, int paramInt2) {
    Pagination(paramDesktopBrowserState, paramDesktopPrivateSearchActions, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
  
  @DebugMetadata(f = "AI", l = {326}, nl = {326}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"$this$produceState", "it"}, m = "invokeSuspend", c = "com.aibrowser.desktop.DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1", v = 2)
  @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\000\016\n\000\n\002\020\002\n\002\030\002\n\002\030\002\020\000\032\0020\001*\n\022\006\022\004\030\0010\0030\002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Ljava/awt/image/BufferedImage;"})
  static final class DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 extends SuspendLambda implements Function2<ProduceStateScope<BufferedImage>, Continuation<? super Unit>, Object> {
    private Object L$1;
    
    private ProduceStateScope L$2$5f790d9c;
    
    private int label;
    
    DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1(DesktopSearchResult param1DesktopSearchResult, DesktopPrivateSearchActions param1DesktopPrivateSearchActions, Continuation<? super DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1> param1Continuation) {
      super(2, param1Continuation);
    }
    
    public final Object invokeSuspend(Object param1Object) {
      // Byte code:
      //   0: aload_0
      //   1: getfield L$0 : Ljava/lang/Object;
      //   4: checkcast androidx/compose/runtime/ProduceStateScope
      //   7: astore_2
      //   8: invokestatic getCOROUTINE_SUSPENDED : ()Ljava/lang/Object;
      //   11: astore #5
      //   13: aload_0
      //   14: getfield label : I
      //   17: tableswitch default -> 152, 0 -> 40, 1 -> 110
      //   40: aload_1
      //   41: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   44: aload_2
      //   45: aload_0
      //   46: getfield $result : Lcom/aibrowser/desktop/search/DesktopSearchResult;
      //   49: invokevirtual getThumbnailUrl : ()Ljava/lang/String;
      //   52: dup
      //   53: ifnull -> 141
      //   56: astore_1
      //   57: aload_0
      //   58: getfield $actions : Lcom/aibrowser/desktop/DesktopPrivateSearchActions;
      //   61: astore_3
      //   62: aload_1
      //   63: astore_1
      //   64: astore #4
      //   66: aload_3
      //   67: aload_1
      //   68: aload_0
      //   69: dup
      //   70: aload_2
      //   71: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   74: putfield L$0 : Ljava/lang/Object;
      //   77: aload_0
      //   78: aload_1
      //   79: invokestatic nullOutSpilledVariable : (Ljava/lang/Object;)Ljava/lang/Object;
      //   82: putfield L$1 : Ljava/lang/Object;
      //   85: aload_0
      //   86: aload #4
      //   88: putfield L$2$5f790d9c : Landroidx/compose/runtime/ProduceStateScope;
      //   91: aload_0
      //   92: iconst_1
      //   93: putfield label : I
      //   96: invokeinterface loadThumbnail$176a1fff : (Ljava/lang/String;Lcom/aibrowser/desktop/DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;)Ljava/lang/Object;
      //   101: dup
      //   102: aload #5
      //   104: if_acmpne -> 132
      //   107: aload #5
      //   109: areturn
      //   110: aload_0
      //   111: getfield L$2$5f790d9c : Landroidx/compose/runtime/ProduceStateScope;
      //   114: checkcast androidx/compose/runtime/ProduceStateScope
      //   117: astore #4
      //   119: aload_0
      //   120: getfield L$1 : Ljava/lang/Object;
      //   123: checkcast java/lang/String
      //   126: pop
      //   127: aload_1
      //   128: invokestatic throwOnFailure : (Ljava/lang/Object;)V
      //   131: aload_1
      //   132: checkcast java/awt/image/BufferedImage
      //   135: aload #4
      //   137: swap
      //   138: goto -> 143
      //   141: pop
      //   142: aconst_null
      //   143: invokeinterface setValue : (Ljava/lang/Object;)V
      //   148: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
      //   151: areturn
      //   152: new java/lang/IllegalStateException
      //   155: dup
      //   156: ldc 'call to 'resume' before 'invoke' with coroutine'
      //   158: invokespecial <init> : (Ljava/lang/String;)V
      //   161: athrow
    }
    
    public final Continuation<Unit> create(Object param1Object, Continuation<?> param1Continuation) {
      DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;
      (desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1 = new DesktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1(this.$result, this.$actions, (Continuation)param1Continuation)).L$0 = param1Object;
      return (Continuation<Unit>)desktopPrivateSearchResultsKt$SearchThumbnail$thumbnail$2$1;
    }
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopPrivateSearchResultsKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */