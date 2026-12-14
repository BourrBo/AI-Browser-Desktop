package com.aibrowser.desktop.search;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\0002\n\002\030\002\n\002\020\000\n\002\b\003\n\002\030\002\n\000\n\002\020\016\n\000\n\002\020 \n\002\030\002\n\002\b\002\n\002\020\"\n\002\b\003\n\002\030\002\n\000\bÇ\002\030\0002\0020\001B\t\b\002¢\006\004\b\002\020\003J\036\020\004\032\004\030\0010\0052\006\020\006\032\0020\0072\f\020\b\032\b\022\004\022\0020\n0\tJ\032\020\013\032\0020\007*\0020\0072\f\020\f\032\b\022\004\022\0020\0070\rH\002J\022\020\016\032\b\022\004\022\0020\0070\r*\0020\007H\002R\024\020\017\032\b\022\004\022\0020\0070\rX\004¢\006\002\n\000Ê\001\f\b\021\022\b\b\022\022\004\b\003\020\002¨\006\020"}, d2 = {"Lcom/aibrowser/desktop/search/DesktopSearchResearchComposer;", "", "<init>", "()V", "compose", "Lcom/aibrowser/desktop/search/DesktopSearchResearchAnswer;", "query", "", "results", "", "Lcom/aibrowser/desktop/search/DesktopSearchResult;", "bestSentence", "queryTerms", "", "terms", "STOP_WORDS", "AI Browser:desktop-app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class DesktopSearchResearchComposer {
  public static final DesktopSearchResearchComposer INSTANCE = new DesktopSearchResearchComposer();
  
  private static final Set<String> STOP_WORDS;
  
  public final DesktopSearchResearchAnswer compose(String paramString, List<DesktopSearchResult> paramList) {
    Intrinsics.checkNotNullParameter(paramString, "query");
    Intrinsics.checkNotNullParameter(paramList, "results");
    Set<String> set = terms(paramString);
    List<?> list;
    return (list = SequencesKt.toList(SequencesKt.mapIndexed(SequencesKt.take(SequencesKt.filter(CollectionsKt.asSequence(paramList), DesktopSearchResearchComposer::compose$lambda$0), 4), set::compose$lambda$1))).isEmpty() ? null : new DesktopSearchResearchAnswer(CollectionsKt.joinToString$default(list, "\n\n", null, null, 0, null, DesktopSearchResearchComposer::compose$lambda$2, 30, null), (List)list);
  }
  
  private static String bestSentence(String paramString, Set<String> paramSet) {
    CharSequence charSequence = paramString;
    Regex regex;
    List<String> list1 = (regex = new Regex("(?<=[.!?])\\s+")).split(charSequence, 0);
    List<String> list2 = list1;
    list1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list1, 10));
    for (String str1 : list2) {
      String str2 = str1;
      list2 = list1;
      list2.add(StringsKt.trim(str2).toString());
    } 
    list2 = list1 = list1;
    list1 = new ArrayList<>();
    Iterator<String> iterator2 = list2.iterator();
    while (iterator2.hasNext()) {
      String str1;
      String str2;
      if (((str2 = (String)(str1 = (String)iterator2.next())).length() >= 24))
        list1.add(str1); 
    } 
    list2 = (List<String>)iterator1.next();
    if (!iterator1.hasNext()) {
    
    } else {
      byte b2 = 0;
      Iterator<String> iterator = set.iterator();
      while (iterator.hasNext()) {
        String str1 = (String)(set = (Set<String>)iterator.next());
        if (paramSet.contains(str1) && ++b2 < 0)
          CollectionsKt.throwCountOverflow(); 
      } 
      String str;
      Set<String> set;
      byte b1 = (set = terms(str = (String)list2) instanceof java.util.Collection && set.isEmpty()) ? 0 : b2;
      while (true) {
        String str1;
        byte b = 0;
        Iterator<String> iterator3 = set1.iterator();
        while (iterator3.hasNext()) {
          String str4 = (String)(set1 = (Set<String>)iterator3.next());
          if (paramSet.contains(str4) && ++b < 0)
            CollectionsKt.throwCountOverflow(); 
        } 
        String str2;
        String str3;
        Set<String> set1;
        b = (set1 = terms(str3 = (String)(str2 = (String)iterator1.next())) instanceof java.util.Collection && set1.isEmpty()) ? 0 : b;
        if (b1 < b) {
          str1 = str2;
          b1 = b;
        } 
        if (!iterator1.hasNext()) {
        
        } else {
          continue;
        } 
        if (str1 == null);
        return StringsKt.trim(StringsKt.take(paramString, 320)).toString();
      } 
    } 
    Iterator<String> iterator1;
    if ((!(iterator1 = (list2 = list1 = list1).iterator()).hasNext() ? null : str1) == null)
      !(iterator1 = (list2 = list1 = list1).iterator()).hasNext() ? null : str1; 
    return StringsKt.trim(StringsKt.take(paramString, 320)).toString();
  }
  
  private static Set<String> terms(String paramString) {
    Intrinsics.checkNotNullExpressionValue(paramString.toLowerCase(Locale.ROOT), "toLowerCase(...)");
    CharSequence charSequence = paramString.toLowerCase(Locale.ROOT);
    Regex regex;
    return SequencesKt.toSet(SequencesKt.filter(CollectionsKt.asSequence((regex = new Regex("[^a-z0-9]+")).split(charSequence, 0)), DesktopSearchResearchComposer::terms$lambda$0));
  }
  
  private static final boolean compose$lambda$0(DesktopSearchResult paramDesktopSearchResult) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchResult, "it");
    return !StringsKt.isBlank(paramDesktopSearchResult.getExcerpt());
  }
  
  private static final DesktopSearchCitation compose$lambda$1(Set<String> paramSet, int paramInt, DesktopSearchResult paramDesktopSearchResult) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchResult, "result");
    return new DesktopSearchCitation(paramInt + 1, paramDesktopSearchResult.getTitle(), paramDesktopSearchResult.getUrl(), bestSentence(paramDesktopSearchResult.getExcerpt(), paramSet));
  }
  
  private static final CharSequence compose$lambda$2(DesktopSearchCitation paramDesktopSearchCitation) {
    Intrinsics.checkNotNullParameter(paramDesktopSearchCitation, "it");
    return paramDesktopSearchCitation.getExcerpt() + " [" + paramDesktopSearchCitation.getExcerpt() + "]";
  }
  
  private static final boolean terms$lambda$0(String paramString) {
    Intrinsics.checkNotNullParameter(paramString, "it");
    return (paramString.length() >= 3 && !STOP_WORDS.contains(paramString));
  }
  
  static {
    String[] arrayOfString;
    (arrayOfString = new String[10])[0] = "the";
    arrayOfString[1] = "and";
    arrayOfString[2] = "for";
    arrayOfString[3] = "that";
    arrayOfString[4] = "with";
    arrayOfString[5] = "from";
    arrayOfString[6] = "this";
    arrayOfString[7] = "what";
    arrayOfString[8] = "when";
    arrayOfString[9] = "where";
    STOP_WORDS = SetsKt.setOf((Object[])arrayOfString);
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\search\DesktopSearchResearchComposer.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */