// FUN_14004c2e8 @ 14004c2e8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

uint FUN_14004c2e8(ushort *param_1)

{
  __acrt_ptd *p_Var1;
  uint *puVar2;
  bool bVar3;
  uint Locale;
  int iVar4;
  __acrt_ptd *p_Var5;
  __acrt_ptd *p_Var6;
  longlong lVar7;
  short *psVar8;
  undefined7 extraout_var;
  uint uVar9;
  uint uVar10;
  longlong lVar11;
  undefined1 auStack_138 [32];
  WCHAR local_118 [120];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_138;
  p_Var5 = FUN_140040054();
  p_Var1 = p_Var5 + 0x98;
  p_Var6 = FUN_140040054();
  puVar2 = *(uint **)(p_Var6 + 0x3a0);
  Locale = FUN_14004c638(param_1);
  iVar4 = GetLocaleInfoW(Locale,(-(uint)(*(int *)(p_Var5 + 0xb4) != 0) & 0xfffff005) + 0x1002,
                         local_118,0x78);
  if (iVar4 == 0) goto LAB_14004c4ff;
  iVar4 = _wcsicmp(*(wchar_t **)(p_Var5 + 0xa0),local_118);
  lVar11 = -1;
  if (iVar4 != 0) goto LAB_14004c434;
  iVar4 = GetLocaleInfoW(Locale,(-(uint)(*(int *)(p_Var5 + 0xb0) != 0) & 0xfffff002) + 0x1001,
                         local_118,0x78);
  if (iVar4 == 0) goto LAB_14004c4ff;
  iVar4 = _wcsicmp(*(wchar_t **)p_Var1,local_118);
  uVar9 = *puVar2;
  if (iVar4 == 0) {
    uVar9 = uVar9 | 0x304;
    puVar2[1] = Locale;
LAB_14004c42f:
    puVar2[2] = Locale;
    *puVar2 = uVar9;
  }
  else if ((uVar9 & 2) == 0) {
    if (*(int *)(p_Var5 + 0xac) != 0) {
      iVar4 = _wcsnicmp(*(wchar_t **)p_Var1,local_118,(longlong)*(int *)(p_Var5 + 0xac));
      uVar9 = *puVar2;
      if (iVar4 == 0) {
        puVar2[2] = Locale;
        *puVar2 = uVar9 | 2;
        lVar7 = -1;
        do {
          lVar7 = lVar7 + 1;
        } while (*(short *)(*(longlong *)p_Var1 + lVar7 * 2) != 0);
        if ((int)lVar7 == *(int *)(p_Var5 + 0xac)) {
          puVar2[1] = Locale;
        }
        goto LAB_14004c434;
      }
    }
    if ((uVar9 & 1) == 0) {
      uVar10 = 0;
      psVar8 = &DAT_1400624f8;
      do {
        if ((short)Locale == *psVar8) goto LAB_14004c434;
        uVar10 = uVar10 + 1;
        psVar8 = psVar8 + 1;
      } while (uVar10 < 10);
      uVar9 = uVar9 | 1;
      goto LAB_14004c42f;
    }
  }
LAB_14004c434:
  if ((*puVar2 & 0x300) == 0x300) goto LAB_14004c4f3;
  iVar4 = GetLocaleInfoW(Locale,(-(uint)(*(int *)(p_Var5 + 0xb0) != 0) & 0xfffff002) + 0x1001,
                         local_118,0x78);
  if (iVar4 == 0) {
LAB_14004c4ff:
    *puVar2 = 0;
    return 1;
  }
  iVar4 = _wcsicmp(*(wchar_t **)p_Var1,local_118);
  if (iVar4 == 0) {
    uVar9 = *puVar2;
    *puVar2 = uVar9 | 0x200;
    if ((*(int *)(p_Var5 + 0xb0) == 0) && (*(int *)(p_Var5 + 0xac) != 0)) {
      do {
        lVar11 = lVar11 + 1;
      } while (*(short *)(*(longlong *)p_Var1 + lVar11 * 2) != 0);
      if ((int)lVar11 == *(int *)(p_Var5 + 0xac)) {
        iVar4 = 1;
        goto LAB_14004c4d8;
      }
    }
    *puVar2 = uVar9 | 0x300;
  }
  else {
    if (((*(int *)(p_Var5 + 0xb0) != 0) || (*(int *)(p_Var5 + 0xac) == 0)) ||
       (iVar4 = _wcsicmp(*(wchar_t **)p_Var1,local_118), iVar4 != 0)) goto LAB_14004c4f3;
    iVar4 = 0;
LAB_14004c4d8:
    bVar3 = FUN_14004c738(Locale,iVar4);
    if ((int)CONCAT71(extraout_var,bVar3) == 0) goto LAB_14004c4f3;
    *puVar2 = *puVar2 | 0x100;
  }
  if (puVar2[1] == 0) {
    puVar2[1] = Locale;
  }
LAB_14004c4f3:
  return ~(*puVar2 >> 2) & 1;
}

