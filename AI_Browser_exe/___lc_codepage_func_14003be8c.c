// ___lc_codepage_func @ 14003be8c

/* Library Function - Single Match
    ___lc_codepage_func
   
   Library: Visual Studio 2019 Release */

UINT __cdecl ___lc_codepage_func(void)

{
  __acrt_ptd *p_Var1;
  longlong local_res8 [4];
  
  p_Var1 = FUN_140040054();
  local_res8[0] = *(longlong *)(p_Var1 + 0x90);
  __acrt_update_locale_info((longlong)p_Var1,local_res8);
  return *(UINT *)(local_res8[0] + 0xc);
}

