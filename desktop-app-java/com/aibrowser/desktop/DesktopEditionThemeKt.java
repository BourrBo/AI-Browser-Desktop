package com.aibrowser.desktop;

import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import com.aibrowser.core.branding.BrowserEdition;
import com.aibrowser.desktop.model.DesktopThemePreference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\000P\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\002\n\002\b\002\n\002\030\002\n\000\n\002\020\013\n\000\n\002\030\002\n\002\030\002\n\000\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\003\n\002\030\002\n\002\b\013\n\002\030\002\n\000\n\002\030\002\n\000\032J\020\005\032\0020\0062\006\020\007\032\0020\0022\006\020\b\032\0020\t2\006\020\n\032\0020\0132\021\020\f\032\r\022\004\022\0020\0060\r¢\006\002\b\016H\001b\002\b\016b\f\b\020\022\b\b\021\022\004\b\b(\022¢\006\002\020\017\032 \020\023\032\0020\0242\006\020\007\032\0020\0022\006\020\025\032\0020\0132\006\020\n\032\0020\013H\000\032/\020\026\032\0020\0242\006\020\027\032\0020\0302\006\020\031\032\0020\0302\006\020\032\032\0020\0302\006\020\033\032\0020\030H\002¢\006\004\b\034\020\035\032/\020\036\032\0020\0242\006\020\027\032\0020\0302\006\020\031\032\0020\0302\006\020\032\032\0020\0302\006\020\033\032\0020\030H\002¢\006\004\b\037\020\035\032#\020 \032\0020\024*\0020\0242\006\020\027\032\0020\0302\006\020\032\032\0020\030H\002¢\006\004\b!\020\"\032\020\020#\032\0020$2\006\020\007\032\0020\002H\002\032\020\020%\032\0020&2\006\020\007\032\0020\002H\002\"\032\020\000\032\b\022\004\022\0020\0020\001X\004¢\006\b\n\000\032\004\b\003\020\004¨\006'"}, d2 = {"LocalDesktopEdition", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/aibrowser/core/branding/BrowserEdition;", "getLocalDesktopEdition", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "DesktopEditionTheme", "", "edition", "theme", "Lcom/aibrowser/desktop/model/DesktopThemePreference;", "highContrast", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/model/DesktopThemePreference;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ComposableInferredTarget;", "scheme", "[0[0]]", "desktopEditionColorScheme", "Landroidx/compose/material3/ColorScheme;", "dark", "nativeDarkPalette", "base", "Landroidx/compose/ui/graphics/Color;", "accent", "variant", "container", "nativeDarkPalette-jRlVdoo", "(JJJJ)Landroidx/compose/material3/ColorScheme;", "nativeLightPalette", "nativeLightPalette-jRlVdoo", "nativeSurfaces", "nativeSurfaces-WkMS-hQ", "(Landroidx/compose/material3/ColorScheme;JJ)Landroidx/compose/material3/ColorScheme;", "desktopEditionShapes", "Landroidx/compose/material3/Shapes;", "desktopEditionTypography", "Landroidx/compose/material3/Typography;", "AI Browser:desktop-app"})
public final class DesktopEditionThemeKt {
  private static final ProvidableCompositionLocal<BrowserEdition> LocalDesktopEdition = CompositionLocalKt.staticCompositionLocalOf(DesktopEditionThemeKt::LocalDesktopEdition$lambda$0);
  
  public static final ProvidableCompositionLocal<BrowserEdition> getLocalDesktopEdition() {
    return LocalDesktopEdition;
  }
  
  public static final void DesktopEditionTheme(BrowserEdition paramBrowserEdition, DesktopThemePreference paramDesktopThemePreference, boolean paramBoolean, Function2<? super Composer, ? super Integer, Unit> paramFunction2, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'edition'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_1
    //   7: ldc 'theme'
    //   9: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   12: aload_3
    //   13: ldc 'content'
    //   15: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   18: aload #4
    //   20: ldc -308960538
    //   22: invokeinterface startRestartGroup : (I)Landroidx/compose/runtime/Composer;
    //   27: astore #4
    //   29: iload #5
    //   31: istore #6
    //   33: iload #5
    //   35: bipush #6
    //   37: iand
    //   38: ifne -> 68
    //   41: iload #6
    //   43: aload #4
    //   45: aload_0
    //   46: checkcast java/lang/Enum
    //   49: invokevirtual ordinal : ()I
    //   52: invokeinterface changed : (I)Z
    //   57: ifeq -> 64
    //   60: iconst_4
    //   61: goto -> 65
    //   64: iconst_2
    //   65: ior
    //   66: istore #6
    //   68: iload #5
    //   70: bipush #48
    //   72: iand
    //   73: ifne -> 105
    //   76: iload #6
    //   78: aload #4
    //   80: aload_1
    //   81: checkcast java/lang/Enum
    //   84: invokevirtual ordinal : ()I
    //   87: invokeinterface changed : (I)Z
    //   92: ifeq -> 100
    //   95: bipush #32
    //   97: goto -> 102
    //   100: bipush #16
    //   102: ior
    //   103: istore #6
    //   105: iload #5
    //   107: sipush #384
    //   110: iand
    //   111: ifne -> 139
    //   114: iload #6
    //   116: aload #4
    //   118: iload_2
    //   119: invokeinterface changed : (Z)Z
    //   124: ifeq -> 133
    //   127: sipush #256
    //   130: goto -> 136
    //   133: sipush #128
    //   136: ior
    //   137: istore #6
    //   139: iload #5
    //   141: sipush #3072
    //   144: iand
    //   145: ifne -> 173
    //   148: iload #6
    //   150: aload #4
    //   152: aload_3
    //   153: invokeinterface changedInstance : (Ljava/lang/Object;)Z
    //   158: ifeq -> 167
    //   161: sipush #2048
    //   164: goto -> 170
    //   167: sipush #1024
    //   170: ior
    //   171: istore #6
    //   173: aload #4
    //   175: iload #6
    //   177: sipush #1171
    //   180: iand
    //   181: sipush #1170
    //   184: if_icmpeq -> 191
    //   187: iconst_1
    //   188: goto -> 192
    //   191: iconst_0
    //   192: iload #6
    //   194: iconst_1
    //   195: iand
    //   196: invokeinterface shouldExecute : (ZI)Z
    //   201: ifeq -> 404
    //   204: aload_1
    //   205: getstatic com/aibrowser/desktop/DesktopEditionThemeKt$WhenMappings.$EnumSwitchMapping$0 : [I
    //   208: swap
    //   209: invokevirtual ordinal : ()I
    //   212: iaload
    //   213: tableswitch default -> 327, 1 -> 240, 2 -> 287, 3 -> 307
    //   240: aload #4
    //   242: ldc -558326309
    //   244: invokeinterface startReplaceGroup : (I)V
    //   249: aload #4
    //   251: iconst_0
    //   252: istore #6
    //   254: dup
    //   255: astore #6
    //   257: iconst_0
    //   258: istore #6
    //   260: dup
    //   261: astore #6
    //   263: iconst_0
    //   264: invokestatic isUiSystemInDarkTheme : (Landroidx/compose/runtime/Composer;I)Z
    //   267: dup
    //   268: istore #6
    //   270: dup
    //   271: istore #6
    //   273: istore #6
    //   275: aload #4
    //   277: invokeinterface endReplaceGroup : ()V
    //   282: iload #6
    //   284: goto -> 351
    //   287: aload #4
    //   289: ldc -128184150
    //   291: invokeinterface startReplaceGroup : (I)V
    //   296: aload #4
    //   298: invokeinterface endReplaceGroup : ()V
    //   303: iconst_0
    //   304: goto -> 351
    //   307: aload #4
    //   309: ldc -128139547
    //   311: invokeinterface startReplaceGroup : (I)V
    //   316: aload #4
    //   318: invokeinterface endReplaceGroup : ()V
    //   323: iconst_1
    //   324: goto -> 351
    //   327: aload #4
    //   329: ldc -558327949
    //   331: invokeinterface startReplaceGroup : (I)V
    //   336: aload #4
    //   338: invokeinterface endReplaceGroup : ()V
    //   343: new kotlin/NoWhenBranchMatchedException
    //   346: dup
    //   347: invokespecial <init> : ()V
    //   350: athrow
    //   351: istore #6
    //   353: getstatic com/aibrowser/desktop/DesktopEditionThemeKt.LocalDesktopEdition : Landroidx/compose/runtime/ProvidableCompositionLocal;
    //   356: aload_0
    //   357: astore #8
    //   359: dup
    //   360: astore #7
    //   362: aload #8
    //   364: invokevirtual defaultProvidedValue$runtime : (Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;
    //   367: ldc -365840858
    //   369: iconst_1
    //   370: aload_0
    //   371: iload #6
    //   373: iload_2
    //   374: aload_3
    //   375: <illegal opcode> invoke : (Lcom/aibrowser/core/branding/BrowserEdition;ZZLkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;
    //   380: aload #4
    //   382: bipush #54
    //   384: invokestatic rememberComposableLambda$2465fffb : (IZLkotlin/Function;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;
    //   387: checkcast kotlin/jvm/functions/Function2
    //   390: aload #4
    //   392: bipush #48
    //   394: getstatic androidx/compose/runtime/ProvidedValue.$stable : I
    //   397: ior
    //   398: invokestatic CompositionLocalProvider : (Landroidx/compose/runtime/ProvidedValue;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V
    //   401: goto -> 411
    //   404: aload #4
    //   406: invokeinterface skipToGroupEnd : ()V
    //   411: aload #4
    //   413: invokeinterface endRestartGroup : ()Landroidx/compose/runtime/ScopeUpdateScope;
    //   418: dup
    //   419: ifnull -> 439
    //   422: aload_0
    //   423: aload_1
    //   424: iload_2
    //   425: aload_3
    //   426: iload #5
    //   428: <illegal opcode> invoke : (Lcom/aibrowser/core/branding/BrowserEdition;Lcom/aibrowser/desktop/model/DesktopThemePreference;ZLkotlin/jvm/functions/Function2;I)Lkotlin/jvm/functions/Function2;
    //   433: invokeinterface updateScope : (Lkotlin/jvm/functions/Function2;)V
    //   438: return
    //   439: pop
    //   440: return
  }
  
  private static ColorScheme desktopEditionColorScheme(BrowserEdition paramBrowserEdition, boolean paramBoolean1, boolean paramBoolean2) {
    // Byte code:
    //   0: aload_0
    //   1: ldc 'edition'
    //   3: invokestatic checkNotNullParameter : (Ljava/lang/Object;Ljava/lang/String;)V
    //   6: aload_0
    //   7: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   10: if_acmpne -> 19
    //   13: iload_1
    //   14: iload_2
    //   15: invokestatic originalDesktopColorScheme : (ZZ)Landroidx/compose/material3/ColorScheme;
    //   18: areturn
    //   19: aload_0
    //   20: getstatic com/aibrowser/desktop/DesktopEditionThemeKt$WhenMappings.$EnumSwitchMapping$1 : [I
    //   23: swap
    //   24: invokevirtual ordinal : ()I
    //   27: iaload
    //   28: tableswitch default -> 265, 1 -> 60, 2 -> 124, 3 -> 188, 4 -> 252
    //   60: iload_1
    //   61: ifeq -> 94
    //   64: ldc2_w 4278719775
    //   67: invokestatic Color : (J)J
    //   70: ldc2_w 4286441197
    //   73: invokestatic Color : (J)J
    //   76: ldc2_w 4279775806
    //   79: invokestatic Color : (J)J
    //   82: ldc2_w 4279255883
    //   85: invokestatic Color : (J)J
    //   88: invokestatic nativeDarkPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   91: goto -> 273
    //   94: ldc2_w 4294113788
    //   97: invokestatic Color : (J)J
    //   100: ldc2_w 4278216563
    //   103: invokestatic Color : (J)J
    //   106: ldc2_w 4292668659
    //   109: invokestatic Color : (J)J
    //   112: ldc2_w 4290702320
    //   115: invokestatic Color : (J)J
    //   118: invokestatic nativeLightPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   121: goto -> 273
    //   124: iload_1
    //   125: ifeq -> 158
    //   128: ldc2_w 4279376165
    //   131: invokestatic Color : (J)J
    //   134: ldc2_w 4289316863
    //   137: invokestatic Color : (J)J
    //   140: ldc2_w 4280824903
    //   143: invokestatic Color : (J)J
    //   146: ldc2_w 4280499819
    //   149: invokestatic Color : (J)J
    //   152: invokestatic nativeDarkPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   155: goto -> 273
    //   158: ldc2_w 4294638590
    //   161: invokestatic Color : (J)J
    //   164: ldc2_w 4281362130
    //   167: invokestatic Color : (J)J
    //   170: ldc2_w 4293521145
    //   173: invokestatic Color : (J)J
    //   176: ldc2_w 4292667647
    //   179: invokestatic Color : (J)J
    //   182: invokestatic nativeLightPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   185: goto -> 273
    //   188: iload_1
    //   189: ifeq -> 222
    //   192: ldc2_w 4280295974
    //   195: invokestatic Color : (J)J
    //   198: ldc2_w 4293903747
    //   201: invokestatic Color : (J)J
    //   204: ldc2_w 4281809472
    //   207: invokestatic Color : (J)J
    //   210: ldc2_w 4283777316
    //   213: invokestatic Color : (J)J
    //   216: invokestatic nativeDarkPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   219: goto -> 273
    //   222: ldc2_w 4294637552
    //   225: invokestatic Color : (J)J
    //   228: ldc2_w 4286009872
    //   231: invokestatic Color : (J)J
    //   234: ldc2_w 4293715674
    //   237: invokestatic Color : (J)J
    //   240: ldc2_w 4294172084
    //   243: invokestatic Color : (J)J
    //   246: invokestatic nativeLightPalette-jRlVdoo : (JJJJ)Landroidx/compose/material3/ColorScheme;
    //   249: goto -> 273
    //   252: new java/lang/IllegalStateException
    //   255: dup
    //   256: ldc 'Original palette is resolved before edition palette selection.'
    //   258: invokevirtual toString : ()Ljava/lang/String;
    //   261: invokespecial <init> : (Ljava/lang/String;)V
    //   264: athrow
    //   265: new kotlin/NoWhenBranchMatchedException
    //   268: dup
    //   269: invokespecial <init> : ()V
    //   272: athrow
    //   273: astore_0
    //   274: iload_2
    //   275: ifne -> 280
    //   278: aload_0
    //   279: areturn
    //   280: iload_1
    //   281: ifeq -> 294
    //   284: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   287: pop
    //   288: invokestatic access$getWhite$cp : ()J
    //   291: goto -> 301
    //   294: getstatic androidx/compose/ui/graphics/Color.Companion : Landroidx/compose/ui/graphics/Color$Companion;
    //   297: pop
    //   298: invokestatic access$getBlack$cp : ()J
    //   301: lstore #4
    //   303: aload_0
    //   304: lconst_0
    //   305: lconst_0
    //   306: lconst_0
    //   307: lconst_0
    //   308: lconst_0
    //   309: lconst_0
    //   310: lconst_0
    //   311: lconst_0
    //   312: lconst_0
    //   313: lconst_0
    //   314: lconst_0
    //   315: lconst_0
    //   316: lconst_0
    //   317: lconst_0
    //   318: lload #4
    //   320: lconst_0
    //   321: lload #4
    //   323: lconst_0
    //   324: lload #4
    //   326: lconst_0
    //   327: lconst_0
    //   328: lconst_0
    //   329: lconst_0
    //   330: lconst_0
    //   331: lconst_0
    //   332: lconst_0
    //   333: lload #4
    //   335: lconst_0
    //   336: lconst_0
    //   337: lconst_0
    //   338: lconst_0
    //   339: lconst_0
    //   340: lconst_0
    //   341: lconst_0
    //   342: lconst_0
    //   343: lconst_0
    //   344: lconst_0
    //   345: lconst_0
    //   346: lconst_0
    //   347: lconst_0
    //   348: lconst_0
    //   349: lconst_0
    //   350: lconst_0
    //   351: lconst_0
    //   352: lconst_0
    //   353: lconst_0
    //   354: lconst_0
    //   355: lconst_0
    //   356: ldc -67452929
    //   358: ldc 65535
    //   360: aconst_null
    //   361: invokestatic copy-_VG5OTI$default : (Landroidx/compose/material3/ColorScheme;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJIILjava/lang/Object;)Landroidx/compose/material3/ColorScheme;
    //   364: areturn
  }
  
  private static final ColorScheme nativeDarkPalette-jRlVdoo(long paramLong1, long paramLong2, long paramLong3, long paramLong4) {
    return nativeSurfaces-WkMS-hQ(ColorSchemeKt.darkColorScheme-_VG5OTI$default(paramLong2, ColorKt.Color(4279245346L), paramLong4, ColorKt.Color(4294113279L), 0L, paramLong2, ColorKt.Color(4279245346L), paramLong4, ColorKt.Color(4294113279L), paramLong2, ColorKt.Color(4279245346L), 0L, 0L, paramLong1, ColorKt.Color(4293784570L), paramLong1, ColorKt.Color(4293784570L), paramLong3, ColorKt.Color(4292272621L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4288327359L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67626992, 65535, null), paramLong1, paramLong3);
  }
  
  private static final ColorScheme nativeLightPalette-jRlVdoo(long paramLong1, long paramLong2, long paramLong3, long paramLong4) {
    return nativeSurfaces-WkMS-hQ(ColorSchemeKt.lightColorScheme-_VG5OTI$default(paramLong2, Color.access$getWhite$cp(), paramLong4, ColorKt.Color(4279707453L), 0L, paramLong2, Color.access$getWhite$cp(), paramLong4, ColorKt.Color(4279707453L), paramLong2, Color.access$getWhite$cp(), 0L, 0L, paramLong1, ColorKt.Color(4279707453L), paramLong1, ColorKt.Color(4279707453L), paramLong3, ColorKt.Color(4281680987L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.Color(4284707722L), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -67626992, 65535, null), paramLong1, paramLong3);
  }
  
  private static final ColorScheme nativeSurfaces-WkMS-hQ(ColorScheme paramColorScheme, long paramLong1, long paramLong2) {
    long l1 = ColorKt.lerp-jxsXWHM(paramLong1, paramLong2, 0.2F);
    long l2 = ColorKt.lerp-jxsXWHM(paramLong1, paramLong2, 0.4F);
    long l3 = ColorKt.lerp-jxsXWHM(paramLong1, paramLong2, 0.7F);
    return ColorScheme.copy-_VG5OTI$default(paramColorScheme, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, paramLong2, paramLong1, l2, l3, paramLong2, l1, paramLong1, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 536870911, 65520, null);
  }
  
  private static final BrowserEdition LocalDesktopEdition$lambda$0() {
    return BrowserEdition.ORIGINAL;
  }
  
  private static final Unit DesktopEditionTheme$lambda$0(BrowserEdition paramBrowserEdition, boolean paramBoolean1, boolean paramBoolean2, Function2 paramFunction2, Composer paramComposer, int paramInt) {
    // Byte code:
    //   0: aload #4
    //   2: iload #5
    //   4: iconst_3
    //   5: iand
    //   6: iconst_2
    //   7: if_icmpeq -> 14
    //   10: iconst_1
    //   11: goto -> 15
    //   14: iconst_0
    //   15: iload #5
    //   17: iconst_1
    //   18: iand
    //   19: invokeinterface shouldExecute : (ZI)Z
    //   24: ifeq -> 599
    //   27: aload_0
    //   28: getstatic com/aibrowser/core/branding/BrowserEdition.ORIGINAL : Lcom/aibrowser/core/branding/BrowserEdition;
    //   31: if_acmpne -> 70
    //   34: aload #4
    //   36: ldc 1862050078
    //   38: invokeinterface startReplaceGroup : (I)V
    //   43: aload_0
    //   44: iload_1
    //   45: iload_2
    //   46: invokestatic desktopEditionColorScheme : (Lcom/aibrowser/core/branding/BrowserEdition;ZZ)Landroidx/compose/material3/ColorScheme;
    //   49: aconst_null
    //   50: aconst_null
    //   51: aload_3
    //   52: aload #4
    //   54: iconst_0
    //   55: bipush #6
    //   57: invokestatic MaterialTheme : (Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   60: aload #4
    //   62: invokeinterface endReplaceGroup : ()V
    //   67: goto -> 596
    //   70: aload #4
    //   72: ldc 1862186168
    //   74: invokeinterface startReplaceGroup : (I)V
    //   79: aload_0
    //   80: iload_1
    //   81: iload_2
    //   82: invokestatic desktopEditionColorScheme : (Lcom/aibrowser/core/branding/BrowserEdition;ZZ)Landroidx/compose/material3/ColorScheme;
    //   85: aload_0
    //   86: dup
    //   87: astore_1
    //   88: getstatic com/aibrowser/desktop/DesktopEditionThemeKt$WhenMappings.$EnumSwitchMapping$1 : [I
    //   91: swap
    //   92: invokevirtual ordinal : ()I
    //   95: iaload
    //   96: tableswitch default -> 272, 1 -> 128, 2 -> 172, 3 -> 216, 4 -> 259
    //   128: iconst_4
    //   129: anewarray java/lang/Integer
    //   132: dup
    //   133: astore_1
    //   134: iconst_0
    //   135: bipush #6
    //   137: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   140: aastore
    //   141: aload_1
    //   142: iconst_1
    //   143: bipush #12
    //   145: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   148: aastore
    //   149: aload_1
    //   150: iconst_2
    //   151: bipush #16
    //   153: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   156: aastore
    //   157: aload_1
    //   158: iconst_3
    //   159: bipush #24
    //   161: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   164: aastore
    //   165: aload_1
    //   166: invokestatic listOf : ([Ljava/lang/Object;)Ljava/util/List;
    //   169: goto -> 280
    //   172: iconst_4
    //   173: anewarray java/lang/Integer
    //   176: dup
    //   177: astore_1
    //   178: iconst_0
    //   179: bipush #16
    //   181: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   184: aastore
    //   185: aload_1
    //   186: iconst_1
    //   187: bipush #24
    //   189: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   192: aastore
    //   193: aload_1
    //   194: iconst_2
    //   195: bipush #32
    //   197: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   200: aastore
    //   201: aload_1
    //   202: iconst_3
    //   203: bipush #40
    //   205: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   208: aastore
    //   209: aload_1
    //   210: invokestatic listOf : ([Ljava/lang/Object;)Ljava/util/List;
    //   213: goto -> 280
    //   216: iconst_4
    //   217: anewarray java/lang/Integer
    //   220: dup
    //   221: astore_1
    //   222: iconst_0
    //   223: iconst_4
    //   224: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   227: aastore
    //   228: aload_1
    //   229: iconst_1
    //   230: bipush #8
    //   232: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   235: aastore
    //   236: aload_1
    //   237: iconst_2
    //   238: bipush #12
    //   240: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   243: aastore
    //   244: aload_1
    //   245: iconst_3
    //   246: bipush #16
    //   248: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   251: aastore
    //   252: aload_1
    //   253: invokestatic listOf : ([Ljava/lang/Object;)Ljava/util/List;
    //   256: goto -> 280
    //   259: new java/lang/IllegalStateException
    //   262: dup
    //   263: ldc 'Original uses its unchanged platform shapes.'
    //   265: invokevirtual toString : ()Ljava/lang/String;
    //   268: invokespecial <init> : (Ljava/lang/String;)V
    //   271: athrow
    //   272: new kotlin/NoWhenBranchMatchedException
    //   275: dup
    //   276: invokespecial <init> : ()V
    //   279: athrow
    //   280: astore_2
    //   281: new androidx/compose/material3/Shapes
    //   284: dup
    //   285: aconst_null
    //   286: aload_2
    //   287: iconst_0
    //   288: invokeinterface get : (I)Ljava/lang/Object;
    //   293: checkcast java/lang/Number
    //   296: invokevirtual intValue : ()I
    //   299: dup
    //   300: istore_1
    //   301: i2f
    //   302: invokestatic constructor-impl : (F)F
    //   305: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   308: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   311: aload_2
    //   312: iconst_1
    //   313: invokeinterface get : (I)Ljava/lang/Object;
    //   318: checkcast java/lang/Number
    //   321: invokevirtual intValue : ()I
    //   324: dup
    //   325: istore_1
    //   326: i2f
    //   327: invokestatic constructor-impl : (F)F
    //   330: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   333: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   336: aload_2
    //   337: iconst_2
    //   338: invokeinterface get : (I)Ljava/lang/Object;
    //   343: checkcast java/lang/Number
    //   346: invokevirtual intValue : ()I
    //   349: dup
    //   350: istore_1
    //   351: i2f
    //   352: invokestatic constructor-impl : (F)F
    //   355: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   358: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   361: aload_2
    //   362: iconst_3
    //   363: invokeinterface get : (I)Ljava/lang/Object;
    //   368: checkcast java/lang/Number
    //   371: invokevirtual intValue : ()I
    //   374: dup
    //   375: istore_1
    //   376: i2f
    //   377: invokestatic constructor-impl : (F)F
    //   380: invokestatic RoundedCornerShape-0680j_4 : (F)Landroidx/compose/foundation/shape/RoundedCornerShape;
    //   383: checkcast androidx/compose/foundation/shape/CornerBasedShape
    //   386: iconst_1
    //   387: invokespecial <init> : (Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;I)V
    //   390: aload_0
    //   391: astore_1
    //   392: new androidx/compose/material3/Typography
    //   395: dup
    //   396: aconst_null
    //   397: aconst_null
    //   398: aconst_null
    //   399: aconst_null
    //   400: aconst_null
    //   401: aconst_null
    //   402: aconst_null
    //   403: aconst_null
    //   404: aconst_null
    //   405: aconst_null
    //   406: aconst_null
    //   407: aconst_null
    //   408: aconst_null
    //   409: aconst_null
    //   410: aconst_null
    //   411: sipush #32767
    //   414: invokespecial <init> : (Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;I)V
    //   417: astore_2
    //   418: aload_1
    //   419: getstatic com/aibrowser/desktop/DesktopEditionThemeKt$WhenMappings.$EnumSwitchMapping$1 : [I
    //   422: swap
    //   423: invokevirtual ordinal : ()I
    //   426: iaload
    //   427: tableswitch default -> 580, 1 -> 514, 2 -> 448
    //   448: aload_2
    //   449: aconst_null
    //   450: aconst_null
    //   451: aload_2
    //   452: invokevirtual getDisplaySmall : ()Landroidx/compose/ui/text/TextStyle;
    //   455: lconst_0
    //   456: lconst_0
    //   457: aconst_null
    //   458: aconst_null
    //   459: aconst_null
    //   460: getstatic androidx/compose/ui/text/font/FontFamily.Companion : Landroidx/compose/ui/text/font/FontFamily$Companion;
    //   463: pop
    //   464: invokestatic access$getSerif$cp : ()Landroidx/compose/ui/text/font/GenericFontFamily;
    //   467: checkcast androidx/compose/ui/text/font/FontFamily
    //   470: aconst_null
    //   471: lconst_0
    //   472: aconst_null
    //   473: aconst_null
    //   474: aconst_null
    //   475: lconst_0
    //   476: aconst_null
    //   477: aconst_null
    //   478: aconst_null
    //   479: iconst_0
    //   480: iconst_0
    //   481: lconst_0
    //   482: aconst_null
    //   483: aconst_null
    //   484: aconst_null
    //   485: iconst_0
    //   486: iconst_0
    //   487: aconst_null
    //   488: ldc 16777183
    //   490: invokestatic copy-p1EtxEg$default$7db5f84e : (Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;I)Landroidx/compose/ui/text/TextStyle;
    //   493: aconst_null
    //   494: aconst_null
    //   495: aconst_null
    //   496: aconst_null
    //   497: aconst_null
    //   498: aconst_null
    //   499: aconst_null
    //   500: aconst_null
    //   501: aconst_null
    //   502: aconst_null
    //   503: aconst_null
    //   504: aconst_null
    //   505: sipush #32763
    //   508: invokestatic copy$default$5e6a8349 : (Landroidx/compose/material3/Typography;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;I)Landroidx/compose/material3/Typography;
    //   511: goto -> 581
    //   514: aload_2
    //   515: aconst_null
    //   516: aconst_null
    //   517: aconst_null
    //   518: aconst_null
    //   519: aconst_null
    //   520: aconst_null
    //   521: aconst_null
    //   522: aload_2
    //   523: invokevirtual getTitleMedium : ()Landroidx/compose/ui/text/TextStyle;
    //   526: lconst_0
    //   527: lconst_0
    //   528: aconst_null
    //   529: aconst_null
    //   530: aconst_null
    //   531: getstatic androidx/compose/ui/text/font/FontFamily.Companion : Landroidx/compose/ui/text/font/FontFamily$Companion;
    //   534: pop
    //   535: invokestatic access$getMonospace$cp : ()Landroidx/compose/ui/text/font/GenericFontFamily;
    //   538: checkcast androidx/compose/ui/text/font/FontFamily
    //   541: aconst_null
    //   542: lconst_0
    //   543: aconst_null
    //   544: aconst_null
    //   545: aconst_null
    //   546: lconst_0
    //   547: aconst_null
    //   548: aconst_null
    //   549: aconst_null
    //   550: iconst_0
    //   551: iconst_0
    //   552: lconst_0
    //   553: aconst_null
    //   554: aconst_null
    //   555: aconst_null
    //   556: iconst_0
    //   557: iconst_0
    //   558: aconst_null
    //   559: ldc 16777183
    //   561: invokestatic copy-p1EtxEg$default$7db5f84e : (Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;I)Landroidx/compose/ui/text/TextStyle;
    //   564: aconst_null
    //   565: aconst_null
    //   566: aconst_null
    //   567: aconst_null
    //   568: aconst_null
    //   569: aconst_null
    //   570: aconst_null
    //   571: sipush #32639
    //   574: invokestatic copy$default$5e6a8349 : (Landroidx/compose/material3/Typography;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;I)Landroidx/compose/material3/Typography;
    //   577: goto -> 581
    //   580: aload_2
    //   581: aload_3
    //   582: aload #4
    //   584: iconst_0
    //   585: iconst_0
    //   586: invokestatic MaterialTheme : (Landroidx/compose/material3/ColorScheme;Landroidx/compose/material3/Shapes;Landroidx/compose/material3/Typography;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V
    //   589: aload #4
    //   591: invokeinterface endReplaceGroup : ()V
    //   596: goto -> 606
    //   599: aload #4
    //   601: invokeinterface skipToGroupEnd : ()V
    //   606: getstatic kotlin/Unit.INSTANCE : Lkotlin/Unit;
    //   609: areturn
  }
  
  private static final Unit DesktopEditionTheme$lambda$1(BrowserEdition paramBrowserEdition, DesktopThemePreference paramDesktopThemePreference, boolean paramBoolean, Function2<? super Composer, ? super Integer, Unit> paramFunction2, int paramInt1, Composer paramComposer, int paramInt2) {
    DesktopEditionTheme(paramBrowserEdition, paramDesktopThemePreference, paramBoolean, paramFunction2, paramComposer, RecomposeScopeImplKt.updateChangedFlags(paramInt1 | 0x1));
    return Unit.INSTANCE;
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopEditionThemeKt.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */