// isspace @ 14003ab80

/* Library Function - Single Match
    isspace
   
   Library: Visual Studio 2019 Release */

int __cdecl isspace(int _C)

{
  int iVar1;
  __acrt_ptd *p_Var2;
  longlong *local_res10 [3];
  
  if (DAT_140073fa4 == 0) {
    if (_C + 1U < 0x101) {
      return *(ushort *)(PTR_DAT_1400715a0 + (longlong)_C * 2) & 8;
    }
  }
  else {
    p_Var2 = FUN_140040054();
    local_res10[0] = *(longlong **)(p_Var2 + 0x90);
    __acrt_update_locale_info((longlong)p_Var2,(longlong *)local_res10);
    if (_C + 1U < 0x101) {
      return *(ushort *)(*local_res10[0] + (longlong)_C * 2) & 8;
    }
    if (1 < (int)local_res10[0][1]) {
      iVar1 = _isctype_l(_C,8,(_locale_t)0x0);
      return iVar1;
    }
  }
  return 0;
}

