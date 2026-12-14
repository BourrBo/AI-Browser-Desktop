// ___mb_cur_max_func @ 14003bef0

/* Library Function - Single Match
    ___mb_cur_max_func
   
   Library: Visual Studio 2019 Release */

int __cdecl ___mb_cur_max_func(void)

{
  __acrt_ptd *p_Var1;
  longlong local_res8 [4];
  
  p_Var1 = FUN_140040054();
  local_res8[0] = *(longlong *)(p_Var1 + 0x90);
  __acrt_update_locale_info((longlong)p_Var1,local_res8);
  return *(int *)(local_res8[0] + 8);
}

