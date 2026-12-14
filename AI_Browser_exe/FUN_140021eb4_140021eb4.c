// FUN_140021eb4 @ 140021eb4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_140021eb4(undefined8 *param_1,ushort *param_2)

{
  bool bVar1;
  ulonglong uVar2;
  int *piVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  undefined *puVar6;
  HMODULE pHVar7;
  HMODULE pHVar8;
  longlong *plVar9;
  LPVOID pvVar10;
  undefined8 *****pppppuVar11;
  ushort *puVar12;
  bool bVar13;
  undefined1 auStackY_298 [32];
  undefined1 local_258;
  longlong local_248 [17];
  undefined **local_1c0 [12];
  LPVOID local_160;
  undefined8 uStack_158;
  undefined8 local_150;
  ulonglong uStack_148;
  longlong *local_140;
  ulonglong uStack_138;
  undefined8 local_130;
  ulonglong uStack_128;
  undefined8 ****local_120 [2];
  ulonglong local_110;
  ulonglong local_108;
  longlong local_100 [4];
  longlong local_e0 [5];
  longlong local_b8 [16];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_298;
  pHVar8 = (HMODULE)0x0;
  local_140 = (longlong *)0x0;
  uStack_138 = 0;
  local_130 = 0;
  uStack_128 = 0;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAlteredPATH");
  FUN_140001934(&local_140,(undefined8 *)L"`anonymous-namespace\'::loadDllWithAlteredPATH",uVar2);
  piVar3 = (int *)FUN_14001c8bc();
  FUN_14001bf5c(local_b8,piVar3,0,
                (undefined1 (*) [32])
                L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",0x35,
                (undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAlteredPATH",&local_140);
  if (7 < uStack_128) {
    plVar9 = local_140;
    if ((0xfff < uStack_128 * 2 + 2) &&
       (plVar9 = (longlong *)local_140[-1],
       0x1f < (ulonglong)((longlong)local_140 + (-8 - (longlong)plVar9)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(plVar9);
  }
  local_130 = _DAT_140055c10;
  uStack_128 = _UNK_140055c18;
  local_140 = (longlong *)((ulonglong)local_140 & 0xffffffffffff0000);
  local_160 = (LPVOID)0x0;
  uStack_158 = 0;
  local_150 = 0;
  uStack_148 = 0;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"PATH");
  FUN_140001934(&local_160,(undefined8 *)L"PATH",uVar2);
  FUN_140022e80(local_100,(LPCWSTR)&local_160);
  if (7 < uStack_148) {
    pvVar10 = local_160;
    if ((0xfff < uStack_148 * 2 + 2) &&
       (pvVar10 = *(LPVOID *)((longlong)local_160 + -8),
       0x1f < (ulonglong)((longlong)local_160 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar10);
  }
  local_150 = _DAT_140055c10;
  uStack_148 = _UNK_140055c18;
  local_160 = (LPVOID)((ulonglong)local_160 & 0xffffffffffff0000);
  puVar4 = FUN_140018e8c(local_e0,param_2);
  plVar9 = local_100;
  puVar5 = FUN_14001f664(&local_140,plVar9,(undefined1 (*) [32])&DAT_140057578);
  FUN_14001f790((longlong *)local_120,CONCAT71((int7)((ulonglong)plVar9 >> 8),local_258),puVar5,
                puVar4);
  bVar13 = false;
  FID_conflict__Tidy_deallocate((longlong *)&local_140);
  FID_conflict__Tidy_deallocate(local_e0);
  local_160 = (LPVOID)0x0;
  uStack_158 = 0;
  local_150 = 0;
  uStack_148 = 0;
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"PATH");
  FUN_140001934(&local_160,(undefined8 *)L"PATH",uVar2);
  FUN_14002348c((LPCWSTR)&local_160,(LPCWSTR)local_120);
  if (7 < uStack_148) {
    pvVar10 = local_160;
    if ((0xfff < uStack_148 * 2 + 2) &&
       (pvVar10 = *(LPVOID *)((longlong)local_160 + -8),
       0x1f < (ulonglong)((longlong)local_160 + (-8 - (longlong)pvVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar10);
  }
  piVar3 = (int *)FUN_14001c8bc();
  bVar1 = FUN_14001c930(piVar3,0);
  if (bVar1) {
    FUN_140002e14(local_248,1);
    FUN_1400012f0(local_248,"New value of PATH: ");
    pppppuVar11 = local_120;
    if (7 < local_108) {
      pppppuVar11 = (undefined8 *****)local_120[0];
    }
    FUN_14000230c(local_248,pppppuVar11,local_110);
    puVar6 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar6,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",0x3f,
                  (undefined1 (*) [32])L"`anonymous-namespace\'::loadDllWithAlteredPATH",
                  (longlong)local_248);
    FUN_140003a14((longlong)local_1c0);
    local_1c0[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_1c0);
  }
  local_140 = local_100;
  uStack_138 = uStack_138 & 0xffffffffffffff00;
  pHVar7 = (HMODULE)FUN_140026798(0x28);
  if (pHVar7 != (HMODULE)0x0) {
    FUN_140002e14(local_248,1);
    puVar12 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      puVar12 = *(ushort **)param_2;
    }
    FUN_14000230c(local_248,puVar12,*(ulonglong *)(param_2 + 8));
    bVar13 = true;
    pHVar8 = FUN_14001e200(pHVar7,(longlong)local_248);
  }
  *param_1 = pHVar8;
  if (bVar13) {
    FUN_140003a14((longlong)local_1c0);
    local_1c0[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_1c0);
  }
  FUN_14001fc5c(&local_140);
  FID_conflict__Tidy_deallocate((longlong *)local_120);
  FID_conflict__Tidy_deallocate(local_100);
  FUN_14001c138(local_b8);
  return param_1;
}

