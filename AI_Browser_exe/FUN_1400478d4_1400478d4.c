// FUN_1400478d4 @ 1400478d4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Function: __chkstk replaced with injection: alloca_probe */

undefined4
FUN_1400478d4(__crt_locale_pointers *param_1,ushort *param_2,LCTYPE param_3,ulonglong param_4,
             int param_5)

{
  uint uVar1;
  longlong lVar2;
  int iVar3;
  undefined4 uVar4;
  ulonglong uVar5;
  undefined4 *puVar6;
  ulonglong uVar7;
  LPWSTR pWVar8;
  undefined1 *puVar9;
  undefined1 *puVar10;
  undefined4 uVar11;
  undefined1 auStack_88 [64];
  undefined4 local_48 [2];
  longlong local_40;
  longlong local_38;
  char local_28;
  ulonglong local_20;
  
  puVar9 = auStack_88;
  puVar10 = auStack_88;
  local_20 = DAT_140071348 ^ (ulonglong)local_48;
  _LocaleUpdate::_LocaleUpdate((_LocaleUpdate *)&local_40,param_1);
  uVar1 = *(uint *)(local_38 + 0xc);
  iVar3 = FUN_140041b30(param_2,param_3,(LPWSTR)0x0,0);
  if (iVar3 == 0) {
    uVar11 = 0;
    puVar10 = auStack_88;
    goto LAB_140047a16;
  }
  uVar7 = (longlong)iVar3 * 2 + 0x10;
  uVar7 = -(ulonglong)((ulonglong)((longlong)iVar3 * 2) < uVar7) & uVar7;
  if (uVar7 == 0) {
    pWVar8 = (LPWSTR)0x0;
LAB_1400479fe:
    uVar11 = 0;
    uVar4 = 0;
    if (pWVar8 == (LPWSTR)0x0) goto LAB_140047a16;
  }
  else {
    if (uVar7 < 0x401) {
      uVar5 = uVar7 + 0xf;
      if (uVar5 <= uVar7) {
        uVar5 = 0xffffffffffffff0;
      }
      lVar2 = -(uVar5 & 0xfffffffffffffff0);
      puVar10 = auStack_88 + lVar2;
      puVar9 = auStack_88 + lVar2;
      puVar6 = (undefined4 *)((longlong)local_48 + lVar2);
      pWVar8 = (LPWSTR)0x0;
      if (puVar6 == (undefined4 *)0x0) goto LAB_1400479fe;
      *puVar6 = 0xcccc;
LAB_1400479a5:
      pWVar8 = (LPWSTR)(puVar6 + 4);
      puVar10 = puVar9;
    }
    else {
      puVar6 = _malloc_base(uVar7);
      pWVar8 = (LPWSTR)0x0;
      puVar10 = auStack_88;
      if (puVar6 != (undefined4 *)0x0) {
        *puVar6 = 0xdddd;
        goto LAB_1400479a5;
      }
    }
    if (pWVar8 == (LPWSTR)0x0) goto LAB_1400479fe;
    *(undefined8 *)(puVar10 + -8) = 0x1400479be;
    iVar3 = FUN_140041b30(param_2,param_3,pWVar8,iVar3);
    if (iVar3 == 0) goto LAB_1400479fe;
    *(undefined8 *)(puVar10 + 0x38) = 0;
    *(undefined8 *)(puVar10 + 0x30) = 0;
    *(int *)(puVar10 + 0x28) = param_5;
    *(ulonglong *)(puVar10 + 0x20) = -(ulonglong)(param_5 != 0) & param_4;
    *(undefined8 *)(puVar10 + -8) = 0x1400479f8;
    uVar4 = FUN_140046dc0(uVar1,0,pWVar8,-1,*(LPSTR *)(puVar10 + 0x20),*(int *)(puVar10 + 0x28),
                          *(LPBOOL *)(puVar10 + 0x30),*(LPBOOL *)(puVar10 + 0x38));
  }
  uVar11 = uVar4;
  if (*(int *)(pWVar8 + -8) == 0xdddd) {
    *(undefined8 *)(puVar10 + -8) = 0x140047a16;
    FUN_1400403b4(pWVar8 + -8);
  }
LAB_140047a16:
  if (local_28 != '\0') {
    *(uint *)(local_40 + 0x3a8) = *(uint *)(local_40 + 0x3a8) & 0xfffffffd;
  }
  *(undefined8 *)(puVar10 + -8) = 0x140047a35;
  return uVar11;
}

