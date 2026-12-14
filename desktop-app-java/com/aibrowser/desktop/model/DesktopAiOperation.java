package com.aibrowser.desktop.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000\022\n\002\030\002\n\002\020\020\n\000\n\002\020\016\n\002\b\036\b\002\030\0002\b\022\004\022\0020\0000\001B\021\b\002\022\006\020\002\032\0020\003¢\006\004\b\004\020\005R\021\020\002\032\0020\003¢\006\b\n\000\032\004\b\006\020\007j\002\b\bj\002\b\tj\002\b\nj\002\b\013j\002\b\fj\002\b\rj\002\b\016j\002\b\017j\002\b\020j\002\b\021j\002\b\022j\002\b\023j\002\b\024j\002\b\025j\002\b\026j\002\b\027j\002\b\030j\002\b\031j\002\b\032j\002\b\033j\002\b\034j\002\b\035j\002\b\036j\002\b\037j\002\b ¨\006!"}, d2 = {"Lcom/aibrowser/desktop/model/DesktopAiOperation;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "CHAT", "SUMMARIZE", "EXPLAIN", "KEY_POINTS", "ACTION_ITEMS", "SIMPLIFY", "REWRITE", "GRAMMAR", "EMAIL", "SOCIAL_POST", "MEETING_NOTES", "RESEARCH", "COMPARE", "SHOPPING", "TRIP_PLAN", "LEARNING", "EXPLAIN_CODE", "GENERATE_CODE", "GENERATE_SQL", "GENERATE_REGEX", "WRITE_DOCUMENT", "BUILD_RESUME", "SECURITY_REVIEW", "ACCESSIBILITY", "TRANSLATE", "AI Browser:desktop-app"})
public enum DesktopAiOperation {
  CHAT("Chat"),
  SUMMARIZE("Summarize"),
  EXPLAIN("Explain"),
  KEY_POINTS("Key points"),
  ACTION_ITEMS("Action items"),
  SIMPLIFY("Simplify"),
  REWRITE("Rewrite"),
  GRAMMAR("Grammar"),
  EMAIL("Email"),
  SOCIAL_POST("Social post"),
  MEETING_NOTES("Meeting notes"),
  RESEARCH("Research"),
  COMPARE("Compare"),
  SHOPPING("Shopping"),
  TRIP_PLAN("Trip plan"),
  LEARNING("Learning"),
  EXPLAIN_CODE("Explain code"),
  GENERATE_CODE("Generate code"),
  GENERATE_SQL("Generate SQL"),
  GENERATE_REGEX("Generate regex"),
  WRITE_DOCUMENT("Write document"),
  BUILD_RESUME("Build resume"),
  SECURITY_REVIEW("Security review"),
  ACCESSIBILITY("Accessibility"),
  TRANSLATE("Translate");
  
  private final String displayName;
  
  DesktopAiOperation(String paramString1) {
    this.displayName = paramString1;
  }
  
  public final String getDisplayName() {
    return this.displayName;
  }
  
  public static EnumEntries<DesktopAiOperation> getEntries() {
    return $ENTRIES;
  }
  
  static {
    DesktopAiOperation[] arrayOfDesktopAiOperation;
    (arrayOfDesktopAiOperation = new DesktopAiOperation[25])[0] = CHAT;
    arrayOfDesktopAiOperation[1] = SUMMARIZE;
    arrayOfDesktopAiOperation[2] = EXPLAIN;
    arrayOfDesktopAiOperation[3] = KEY_POINTS;
    arrayOfDesktopAiOperation[4] = ACTION_ITEMS;
    arrayOfDesktopAiOperation[5] = SIMPLIFY;
    arrayOfDesktopAiOperation[6] = REWRITE;
    arrayOfDesktopAiOperation[7] = GRAMMAR;
    arrayOfDesktopAiOperation[8] = EMAIL;
    arrayOfDesktopAiOperation[9] = SOCIAL_POST;
    arrayOfDesktopAiOperation[10] = MEETING_NOTES;
    arrayOfDesktopAiOperation[11] = RESEARCH;
    arrayOfDesktopAiOperation[12] = COMPARE;
    arrayOfDesktopAiOperation[13] = SHOPPING;
    arrayOfDesktopAiOperation[14] = TRIP_PLAN;
    arrayOfDesktopAiOperation[15] = LEARNING;
    arrayOfDesktopAiOperation[16] = EXPLAIN_CODE;
    arrayOfDesktopAiOperation[17] = GENERATE_CODE;
    arrayOfDesktopAiOperation[18] = GENERATE_SQL;
    arrayOfDesktopAiOperation[19] = GENERATE_REGEX;
    arrayOfDesktopAiOperation[20] = WRITE_DOCUMENT;
    arrayOfDesktopAiOperation[21] = BUILD_RESUME;
    arrayOfDesktopAiOperation[22] = SECURITY_REVIEW;
    arrayOfDesktopAiOperation[23] = ACCESSIBILITY;
    arrayOfDesktopAiOperation[24] = TRANSLATE;
    $ENTRIES = EnumEntriesKt.enumEntries((Enum[])($VALUES = arrayOfDesktopAiOperation));
  }
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\model\DesktopAiOperation.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */