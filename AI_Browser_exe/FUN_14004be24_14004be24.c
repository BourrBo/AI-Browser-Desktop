// FUN_14004be24 @ 14004be24

undefined8 FUN_14004be24(short *param_1,uint *param_2,LPWSTR param_3)

{
  __acrt_ptd *p_Var1;
  __acrt_ptd *p_Var2;
  __acrt_ptd *p_Var3;
  LPWSTR pWVar4;
  LPWSTR pWVar5;
  bool bVar6;
  uint _Val;
  BOOL BVar7;
  ulong uVar8;
  int iVar9;
  __acrt_ptd *p_Var10;
  undefined7 extraout_var;
  ushort *puVar11;
  longlong lVar12;
  longlong lVar13;
  
  p_Var10 = FUN_140040054();
  p_Var2 = p_Var10 + 0x98;
  *(undefined4 *)(p_Var10 + 0xa8) = 0;
  p_Var3 = p_Var10 + 0x2f0;
  *(short **)p_Var2 = param_1;
  p_Var1 = p_Var10 + 0xa0;
  *(undefined2 *)p_Var3 = 0;
  *(short **)p_Var1 = param_1 + 0x40;
  if (param_1[0x40] != 0) {
    TranslateName(0x140061940,0x16,(longlong *)p_Var1);
  }
  if (**(short **)p_Var2 == 0) {
    FUN_14004b684((longlong)p_Var2);
LAB_14004bef1:
    if (*(int *)(p_Var10 + 0xa8) == 0) {
      return 0;
    }
  }
  else {
    if (**(short **)p_Var1 == 0) {
      GetLocaleNameFromLanguage((undefined8 *)p_Var2);
    }
    else {
      GetLocaleNameFromLangCountry((undefined8 *)p_Var2);
    }
    if (*(int *)(p_Var10 + 0xa8) == 0) {
      bVar6 = TranslateName(0x140061520,0x40,(longlong *)p_Var2);
      if ((int)CONCAT71(extraout_var,bVar6) != 0) {
        if (**(short **)p_Var1 == 0) {
          GetLocaleNameFromLanguage((undefined8 *)p_Var2);
        }
        else {
          GetLocaleNameFromLangCountry((undefined8 *)p_Var2);
        }
      }
      goto LAB_14004bef1;
    }
  }
  if (((param_1 == (short *)0x0) || (*param_1 != 0)) || (param_1[0x80] != 0)) {
    _Val = FUN_14004bc60((wchar_t *)
                         (-(ulonglong)(param_1 != (short *)0x0) & (ulonglong)(param_1 + 0x80)),
                         (longlong)p_Var2);
  }
  else {
    _Val = GetACP();
  }
  if (((_Val != 0) && (_Val != 65000)) && (BVar7 = IsValidCodePage(_Val & 0xffff), BVar7 != 0)) {
    if (param_2 != (uint *)0x0) {
      *param_2 = _Val;
    }
    if (param_3 == (LPWSTR)0x0) {
      return 1;
    }
    pWVar4 = param_3 + 0x90;
    *pWVar4 = L'\0';
    lVar12 = -1;
    do {
      lVar13 = lVar12;
      lVar12 = lVar13 + 1;
    } while (*(short *)(p_Var3 + lVar12 * 2) != 0);
    uVar8 = FUN_140049c3c(pWVar4,0x55,(longlong)p_Var3,lVar13 + 2);
    if (uVar8 != 0) {
LAB_14004c081:
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
    iVar9 = FUN_140041b30((ushort *)pWVar4,0x1001,param_3,0x40);
    if (iVar9 != 0) {
      pWVar5 = param_3 + 0x40;
      iVar9 = FUN_140041b30((ushort *)pWVar4,0x1002,pWVar5,0x40);
      if ((iVar9 != 0) &&
         (((puVar11 = FUN_140051e7c((ushort *)pWVar5,0x5f), puVar11 == (ushort *)0x0 &&
           (puVar11 = FUN_140051e7c((ushort *)pWVar5,0x2e), puVar11 == (ushort *)0x0)) ||
          (iVar9 = FUN_140041b30((ushort *)pWVar4,7,pWVar5,0x40), iVar9 != 0)))) {
        if (_Val != 0xfde9) {
          _itow_s(_Val,param_3 + 0x80,0x10,10);
          return 1;
        }
        uVar8 = FUN_140049c3c(param_3 + 0x80,0x10,0x1400624c8,5);
        if (uVar8 == 0) {
          return 1;
        }
        goto LAB_14004c081;
      }
    }
  }
  return 0;
}

