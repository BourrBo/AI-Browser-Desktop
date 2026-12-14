// ___lc_locale_name_func @ 14003bebc

/* Library Function - Single Match
    ___lc_locale_name_func
   
   Library: Visual Studio 2019 Release */

wchar_t ** __cdecl ___lc_locale_name_func(void)

{
  __acrt_ptd *p_Var1;
  longlong local_res8 [4];
  
  p_Var1 = FUN_140040054();
  local_res8[0] = *(longlong *)(p_Var1 + 0x90);
  __acrt_update_locale_info((longlong)p_Var1,local_res8);
  return (wchar_t **)(local_res8[0] + 0x128);
}

