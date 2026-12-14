// FUN_14004c098 @ 14004c098

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

uint FUN_14004c098(ushort *param_1)

{
  uint *puVar1;
  LCID Locale;
  int iVar2;
  __acrt_ptd *p_Var3;
  __acrt_ptd *p_Var4;
  short *psVar5;
  uint uVar6;
  undefined1 auStack_128 [32];
  WCHAR local_108 [120];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_128;
  p_Var3 = FUN_140040054();
  p_Var4 = FUN_140040054();
  puVar1 = *(uint **)(p_Var4 + 0x3a0);
  Locale = FUN_14004c638(param_1);
  iVar2 = GetLocaleInfoW(Locale,(-(uint)(*(int *)(p_Var3 + 0xb4) != 0) & 0xfffff005) + 0x1002,
                         local_108,0x78);
  uVar6 = 0;
  if (iVar2 == 0) {
    *puVar1 = 0;
    uVar6 = 1;
  }
  else {
    iVar2 = _wcsicmp(*(wchar_t **)(p_Var3 + 0xa0),local_108);
    if (iVar2 == 0) {
      psVar5 = &DAT_1400624f8;
      do {
        if ((short)Locale == *psVar5) goto LAB_14004c14d;
        uVar6 = uVar6 + 1;
        psVar5 = psVar5 + 1;
      } while (uVar6 < 10);
      *puVar1 = *puVar1 | 4;
      puVar1[2] = Locale;
      puVar1[1] = Locale;
    }
LAB_14004c14d:
    uVar6 = ~(*puVar1 >> 2) & 1;
  }
  return uVar6;
}

