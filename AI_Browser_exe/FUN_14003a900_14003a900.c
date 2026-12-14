// FUN_14003a900 @ 14003a900

undefined8 FUN_14003a900(void)

{
  __acrt_ptd *p_Var1;
  longlong local_res8 [4];
  
  p_Var1 = FUN_140040054();
  local_res8[0] = *(longlong *)(p_Var1 + 0x90);
  __acrt_update_locale_info((longlong)p_Var1,local_res8);
  return *(undefined8 *)(local_res8[0] + 0xf8);
}

