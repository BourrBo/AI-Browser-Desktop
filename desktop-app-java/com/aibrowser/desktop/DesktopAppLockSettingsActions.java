package com.aibrowser.desktop;

import com.aibrowser.desktop.security.DesktopAppLockPolicy;
import com.aibrowser.desktop.security.DesktopAppLockTimeout;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\000F\n\002\030\002\n\002\020\000\n\000\n\002\030\002\n\002\030\002\n\002\b\003\n\002\020\013\n\002\b\002\n\002\030\002\n\002\b\004\n\002\030\002\n\002\b\002\n\002\020\002\n\002\b\003\n\002\020\031\n\002\b\006\n\002\030\002\n\002\b\005\b`\030\0002\0020\001J\020\020\022\032\0020\0232\006\020\017\032\0020\020H&J\b\020\024\032\0020\023H&J\030\020\025\032\0020\0232\006\020\026\032\0020\0272\006\020\030\032\0020\027H&J \020\031\032\0020\0232\006\020\032\032\0020\0272\006\020\026\032\0020\0272\006\020\030\032\0020\027H&J\020\020\033\032\0020\0232\006\020\032\032\0020\027H&J\020\020\034\032\0020\0232\006\020\035\032\0020\036H&J\020\020\037\032\0020\0232\006\020 \032\0020\bH&J\b\020!\032\0020\023H&J\b\020\"\032\0020\023H&R\032\020\002\032\n\022\006\022\004\030\0010\0040\003X¦\004¢\006\006\032\004\b\005\020\006R\030\020\007\032\b\022\004\022\0020\b0\003X¦\004¢\006\006\032\004\b\t\020\006R\032\020\n\032\n\022\006\022\004\030\0010\0130\003X¦\004¢\006\006\032\004\b\f\020\006R\030\020\r\032\b\022\004\022\0020\b0\003X¦\004¢\006\006\032\004\b\016\020\006R\032\020\017\032\n\022\006\022\004\030\0010\0200\003X¦\004¢\006\006\032\004\b\021\020\006¨\006#À\006\003"}, d2 = {"Lcom/aibrowser/desktop/DesktopAppLockSettingsActions;", "", "policy", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/aibrowser/desktop/security/DesktopAppLockPolicy;", "getPolicy", "()Lkotlinx/coroutines/flow/StateFlow;", "helloAvailable", "", "getHelloAvailable", "feedback", "Lcom/aibrowser/desktop/DesktopLockFeedback;", "getFeedback", "busy", "getBusy", "form", "Lcom/aibrowser/desktop/DesktopLockForm;", "getForm", "showForm", "", "dismissForm", "configure", "password", "", "confirmation", "changePassword", "current", "disable", "setTimeout", "timeout", "Lcom/aibrowser/desktop/security/DesktopAppLockTimeout;", "setQuickUnlock", "enabled", "refreshAvailability", "lockNow", "AI Browser:desktop-app"})
public interface DesktopAppLockSettingsActions {
  StateFlow<DesktopAppLockPolicy> getPolicy();
  
  StateFlow<Boolean> getHelloAvailable();
  
  StateFlow<DesktopLockFeedback> getFeedback();
  
  StateFlow<Boolean> getBusy();
  
  StateFlow<DesktopLockForm> getForm();
  
  void showForm(DesktopLockForm paramDesktopLockForm);
  
  void dismissForm();
  
  void configure(char[] paramArrayOfchar1, char[] paramArrayOfchar2);
  
  void changePassword(char[] paramArrayOfchar1, char[] paramArrayOfchar2, char[] paramArrayOfchar3);
  
  void disable(char[] paramArrayOfchar);
  
  void setTimeout(DesktopAppLockTimeout paramDesktopAppLockTimeout);
  
  void setQuickUnlock(boolean paramBoolean);
  
  void refreshAvailability();
  
  void lockNow();
}


/* Location:              C:\Users\SuperUser\Videos\ai_browser\desktop-app.jar!\com\aibrowser\desktop\DesktopAppLockSettingsActions.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.1.3
 */