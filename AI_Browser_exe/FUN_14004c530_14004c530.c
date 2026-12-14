// FUN_14004c530 @ 14004c530

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

uint FUN_14004c530(ushort *param_1)

{
  uint *puVar1;
  bool bVar2;
  uint Locale;
  int iVar3;
  __acrt_ptd *p_Var4;
  __acrt_ptd *p_Var5;
  undefined7 extraout_var;
  undefined1 auStack_128 [32];
  WCHAR local_108 [120];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_128;
  p_Var4 = FUN_140040054();
  p_Var5 = FUN_140040054();
  puVar1 = *(uint **)(p_Var5 + 0x3a0);
  Locale = FUN_14004c638(param_1);
  iVar3 = GetLocaleInfoW(Locale,(-(uint)(*(int *)(p_Var4 + 0xb0) != 0) & 0xfffff002) + 0x1001,
                         local_108,0x78);
  if (iVar3 == 0) {
    *puVar1 = 0;
    return 1;
  }
  iVar3 = _wcsicmp(*(wchar_t **)(p_Var4 + 0x98),local_108);
  if (iVar3 == 0) {
    if (*(int *)(p_Var4 + 0xb0) == 0) {
      iVar3 = 1;
      goto LAB_14004c5f2;
    }
  }
  else {
    if (((*(int *)(p_Var4 + 0xb0) != 0) || (*(int *)(p_Var4 + 0xac) == 0)) ||
       (iVar3 = _wcsicmp(*(wchar_t **)(p_Var4 + 0x98),local_108), iVar3 != 0)) goto LAB_14004c609;
    iVar3 = 0;
LAB_14004c5f2:
    bVar2 = FUN_14004c738(Locale,iVar3);
    if ((int)CONCAT71(extraout_var,bVar2) == 0) goto LAB_14004c609;
  }
  *puVar1 = *puVar1 | 4;
  puVar1[1] = Locale;
  puVar1[2] = Locale;
LAB_14004c609:
  return ~(*puVar1 >> 2) & 1;
}

