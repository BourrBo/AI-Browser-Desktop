package com.aibrowser.desktop.engine;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0006\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\002\b\002\n\002\020\016\n\002\b\004\n\002\020\b\n\002\b\002\n\002\030\002\n\000\n\002\020\"\n\000\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\026\020\004\032\0020\0052\006\020\006\032\0020\0052\006\020\007\032\0020\bJ\020\020\t\032\0020\b2\006\020\n\032\0020\bH\002R\016\020\013\032\0020\bXT¢\006\002\n\000R\016\020\f\032\0020\rXT¢\006\002\n\000R\016\020\016\032\0020\rXT¢\006\002\n\000R\016\020\017\032\0020\020X\004¢\006\002\n\000R\024\020\021\032\b\022\004\022\0020\b0\022X\004¢\006\002\n\000Ê\001\f\b\024\022\b\b\025\022\004\b\003\020\002¨\006\023"}, d2 = {"Lcom/aibrowser/desktop/engine/DownloadPathResolver;", "", "<init>", "()V", "resolve", "Ljava/nio/file/Path;", "directory", "suggestedName", "", "avoidReservedWindowsName", "name", "DEFAULT_FILE_NAME", "MAX_FILE_NAME_LENGTH", "", "MAX_COLLISIONS", "INVALID_CHARACTERS", "Lkotlin/text/Regex;", "RESERVED_WINDOWS_NAMES", "", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DownloadPathResolver {
  public static final DownloadPathResolver INSTANCE = new DownloadPathResolver();
  
  private static final Regex INVALID_CHARACTERS = new Regex("[<>:\"/\\\\|?*\\u0000-\\u001F]");
  
  private static final Set<String> RESERVED_WINDOWS_NAMES;
  
  public final Path resolve(Path paramPath, String paramString) {
    Intrinsics.checkNotNullParameter(paramPath, "directory");
    Intrinsics.checkNotNullParameter(paramString, "suggestedName");
    Files.createDirectories(paramPath, (FileAttribute<?>[])new FileAttribute[0]);
    CharSequence charSequence2 = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(paramString, '/', null, 2, null), '\\', null, 2, null);
    Regex regex = INVALID_CHARACTERS;
    String str3 = "_";
    char[] arrayOfChar;
    (arrayOfChar = new char[2])[0] = '.';
    arrayOfChar[1] = ' ';
    CharSequence charSequence1;
    String str2;
    Intrinsics.checkNotNullExpressionValue(StringsKt.substringBefore$default(paramString = str2 = StringsKt.isBlank(charSequence1 = StringsKt.take(StringsKt.trimEnd(StringsKt.trim(regex.replace(charSequence2, str3)).toString(), arrayOfChar), 180)) ? "download" : (String)charSequence1, '.', null, 2, null).toUpperCase(Locale.ROOT), "toUpperCase(...)");
    charSequence1 = StringsKt.substringBefore$default(paramString = str2 = StringsKt.isBlank(charSequence1 = StringsKt.take(StringsKt.trimEnd(StringsKt.trim(regex.replace(charSequence2, str3)).toString(), arrayOfChar), 180)) ? "download" : (String)charSequence1, '.', null, 2, null).toUpperCase(Locale.ROOT);
    paramString = RESERVED_WINDOWS_NAMES.contains(charSequence1) ? ("_" + paramString) : paramString;
    Path path;
    if (!Intrinsics.areEqual((path = paramPath.resolve(paramString).normalize()).getParent(), paramPath.normalize())) {
      str3 = "Failed requirement.";
      throw new IllegalArgumentException(str3.toString());
    } 
    if (!Files.exists(path, new java.nio.file.LinkOption[0])) {
      Intrinsics.checkNotNull(path);
      return path;
    } 
    Integer integer;
    int i;
    (((i = (integer = Integer.valueOf(StringsKt.lastIndexOf$default(paramString, '.', 0, false, 6, null))).intValue()) > 0)) ? integer : null;
    i = (((((i = (integer = Integer.valueOf(StringsKt.lastIndexOf$default(paramString, '.', 0, false, 6, null))).intValue()) > 0)) ? integer : null) != null) ? ((((i = (integer = Integer.valueOf(StringsKt.lastIndexOf$default(paramString, '.', 0, false, 6, null))).intValue()) > 0)) ? integer : null).intValue() : paramString.length();
    Intrinsics.checkNotNullExpressionValue(paramString.substring(0, i), "substring(...)");
    str3 = paramString.substring(0, i);
    Intrinsics.checkNotNullExpressionValue(paramString.substring(i), "substring(...)");
    String str1 = paramString.substring(i);
    for (i = 1; i < 10001; i++) {
      Path path1;
      if (!Files.exists(path1 = paramPath.resolve(str3 + " (" + str3 + ")" + i).normalize(), new java.nio.file.LinkOption[0])) {
        Intrinsics.checkNotNull(path1);
        return path1;
      } 
    } 
    throw new IllegalStateException(("No available destination for " + paramString).toString());
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[4])[0] = "CON";
    arrayOfString[1] = "PRN";
    arrayOfString[2] = "AUX";
    arrayOfString[3] = "NUL";
    Set<?> set1;
    Set<?> set2;
    (set2 = set1 = SetsKt.createSetBuilder()).addAll(CollectionsKt.listOf((Object[])arrayOfString));
    Iterable<String> iterable1 = (Iterable)new IntRange(1, 9);
    Set<?> set3 = set2;
    Iterable<String> iterable3 = iterable1;
    iterable1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, 10));
    Iterator iterator1 = iterable3.iterator();
    while (iterator1.hasNext()) {
      int i = ((IntIterator)iterator1).nextInt();
      i = i;
      Iterable<String> iterable = iterable1;
      iterable.add("COM" + i);
    } 
    set3.addAll((List)iterable1);
    iterable1 = (Iterable<String>)new IntRange(1, 9);
    set3 = set2;
    Iterable<String> iterable2 = iterable1;
    iterable1 = new ArrayList<>(CollectionsKt.collectionSizeOrDefault(iterable1, 10));
    Iterator<String> iterator = iterable2.iterator();
    while (iterator.hasNext()) {
      int i = ((IntIterator)iterator).nextInt();
      i = i;
      Iterable<String> iterable = iterable1;
      iterable.add("LPT" + i);
    } 
    set3.addAll((List)iterable1);
    RESERVED_WINDOWS_NAMES = SetsKt.build(set1);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\engine\DownloadPathResolver.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */