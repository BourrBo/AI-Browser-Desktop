// FUN_1400253fc @ 1400253fc

ulonglong FUN_1400253fc(uint param_1,UINT *param_2)

{
  UINT UVar1;
  int iVar2;
  wchar_t **ppwVar3;
  ushort *puVar4;
  ulonglong uVar5;
  uint uVar6;
  ulonglong uVar7;
  wchar_t *pwVar8;
  char local_res10;
  char local_res11;
  undefined1 local_res12;
  byte local_res18;
  undefined1 local_res19;
  
  uVar7 = (ulonglong)(int)param_1;
  if (param_2 == (UINT *)0x0) {
    ppwVar3 = ___lc_locale_name_func();
    pwVar8 = ppwVar3[2];
    UVar1 = ___lc_codepage_func();
  }
  else {
    pwVar8 = *(wchar_t **)(param_2 + 6);
    UVar1 = *param_2;
  }
  if (pwVar8 == (LPCWSTR)0x0) {
    if (param_1 - 0x41 < 0x1a) {
      uVar7 = (ulonglong)(param_1 + 0x20);
    }
    goto LAB_14002543b;
  }
  if (param_1 < 0x100) {
    if (param_2 == (UINT *)0x0) {
      iVar2 = isupper(param_1);
      if (iVar2 == 0) goto LAB_14002543b;
      goto LAB_1400254ab;
    }
    if ((*(byte *)(*(longlong *)(param_2 + 2) + uVar7 * 2) & 1) == 0) goto LAB_14002543b;
LAB_14002546c:
    uVar6 = (uint)(int)*(short *)(*(longlong *)(param_2 + 2) + ((longlong)uVar7 >> 8 & 0xffU) * 2)
            >> 0xf & 1;
  }
  else {
    if (param_2 != (UINT *)0x0) goto LAB_14002546c;
LAB_1400254ab:
    puVar4 = __pctype_func();
    uVar6 = puVar4[(int)param_1 >> 8 & 0xff] & 0x8000;
  }
  if (uVar6 == 0) {
    iVar2 = 1;
    local_res11 = '\0';
    local_res10 = (char)param_1;
  }
  else {
    iVar2 = 2;
    local_res12 = 0;
    local_res10 = (char)(param_1 >> 8);
    local_res11 = (char)param_1;
  }
  uVar5 = FUN_140026418(pwVar8,0x100,&local_res10,iVar2,&local_res18,3,UVar1,1);
  if ((int)uVar5 != 0) {
    if ((int)uVar5 == 1) {
      return (ulonglong)local_res18;
    }
    return (ulonglong)CONCAT11(local_res18,local_res19);
  }
LAB_14002543b:
  return uVar7 & 0xffffffff;
}

