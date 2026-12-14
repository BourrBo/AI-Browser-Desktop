// FUN_140025b68 @ 140025b68

ulonglong FUN_140025b68(uint param_1,UINT *param_2)

{
  UINT UVar1;
  int iVar2;
  wchar_t **ppwVar3;
  ushort *puVar4;
  ulonglong uVar5;
  uint uVar6;
  ulonglong uVar7;
  int iVar8;
  wchar_t *pwVar9;
  char local_res10;
  char local_res11;
  undefined1 local_res12;
  byte local_res18;
  undefined1 local_res19;
  
  uVar7 = (ulonglong)(int)param_1;
  if (param_2 == (UINT *)0x0) {
    ppwVar3 = ___lc_locale_name_func();
    pwVar9 = ppwVar3[2];
    UVar1 = ___lc_codepage_func();
  }
  else {
    pwVar9 = *(wchar_t **)(param_2 + 6);
    UVar1 = *param_2;
  }
  if (pwVar9 == (LPCWSTR)0x0) {
    if (param_1 - 0x61 < 0x1a) {
      uVar7 = (ulonglong)(param_1 - 0x20);
    }
    goto LAB_140025baf;
  }
  iVar8 = 2;
  if (param_1 < 0x100) {
    if (param_2 == (UINT *)0x0) {
      iVar2 = islower(param_1);
      if (iVar2 == 0) goto LAB_140025baf;
      goto LAB_140025c1e;
    }
    if ((*(byte *)(*(longlong *)(param_2 + 2) + uVar7 * 2) & 2) == 0) goto LAB_140025baf;
LAB_140025be5:
    uVar6 = (uint)(int)*(short *)(*(longlong *)(param_2 + 2) + ((longlong)uVar7 >> 8 & 0xffU) * 2)
            >> 0xf & 1;
  }
  else {
    if (param_2 != (UINT *)0x0) goto LAB_140025be5;
LAB_140025c1e:
    puVar4 = __pctype_func();
    uVar6 = puVar4[(int)param_1 >> 8 & 0xff] & 0x8000;
  }
  if (uVar6 == 0) {
    iVar8 = 1;
    local_res11 = '\0';
    local_res10 = (char)param_1;
  }
  else {
    local_res12 = 0;
    local_res10 = (char)(param_1 >> 8);
    local_res11 = (char)param_1;
  }
  uVar5 = FUN_140026418(pwVar9,0x200,&local_res10,iVar8,&local_res18,3,UVar1,1);
  if ((int)uVar5 != 0) {
    if ((int)uVar5 == 1) {
      return (ulonglong)local_res18;
    }
    return (ulonglong)CONCAT11(local_res18,local_res19);
  }
LAB_140025baf:
  return uVar7 & 0xffffffff;
}

