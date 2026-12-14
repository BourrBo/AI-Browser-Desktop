// FUN_140020994 @ 140020994

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_140020994(void)

{
  ulonglong *puVar1;
  bool bVar2;
  bool bVar3;
  bool bVar4;
  BOOL BVar5;
  DWORD DVar6;
  UINT UVar7;
  ulonglong uVar8;
  longlong *plVar9;
  longlong *plVar10;
  ulonglong uVar11;
  LPCWSTR pWVar12;
  undefined8 ****ppppuVar13;
  int *piVar14;
  undefined *puVar15;
  HMODULE pHVar16;
  short *psVar17;
  HMODULE pHVar18;
  undefined8 uVar19;
  undefined1 *puVar20;
  longlong lVar21;
  undefined8 *puVar22;
  undefined8 *puVar23;
  ulonglong uVar24;
  LPCWSTR ***ppppWVar25;
  undefined8 ***pppuVar26;
  LPVOID pvVar27;
  longlong *plVar28;
  LPCWSTR pWVar29;
  LPVOID *ppvVar30;
  LPCWSTR in_R9;
  bool bVar31;
  undefined1 auStackY_588 [32];
  undefined8 ***local_558;
  LPCWSTR local_550;
  HMODULE local_548;
  longlong *local_540;
  undefined8 **local_538 [2];
  LPVOID local_528 [2];
  longlong *local_518;
  HMODULE local_510;
  undefined8 local_508;
  undefined8 ***local_500;
  undefined8 uStack_4f8;
  ulonglong local_4f0;
  LPCWSTR pWStack_4e8;
  LPVOID local_4e0;
  undefined8 uStack_4d8;
  longlong local_4d0;
  LPCWSTR pWStack_4c8;
  LPVOID local_4c0;
  undefined8 uStack_4b8;
  undefined8 local_4b0;
  LPCWSTR pWStack_4a8;
  undefined8 ***local_4a0;
  undefined8 uStack_498;
  ulonglong local_490;
  ulonglong local_488;
  undefined8 ***local_480;
  undefined8 uStack_478;
  ulonglong local_470;
  ulonglong local_468;
  LPVOID local_460;
  undefined8 uStack_458;
  undefined8 local_450;
  LPCWSTR pWStack_448;
  LPCWSTR **local_440 [2];
  ulonglong local_430;
  ulonglong local_428;
  undefined8 ***local_420 [2];
  ulonglong local_410;
  ulonglong local_408;
  undefined8 ***local_400 [2];
  LPVOID *local_3f0;
  ulonglong local_3e8;
  ushort local_3e0 [20];
  longlong local_3b8 [8];
  undefined2 local_378 [40];
  longlong local_328 [3];
  longlong local_310 [4];
  longlong local_2f0 [4];
  longlong local_2d0 [4];
  longlong local_2b0 [4];
  longlong local_290 [4];
  longlong local_270 [3];
  longlong local_258 [6];
  longlong local_228 [3];
  longlong local_210 [4];
  longlong local_1f0 [4];
  longlong local_1d0 [4];
  longlong local_1b0 [4];
  longlong local_190 [4];
  longlong local_170 [3];
  longlong local_158 [6];
  longlong local_128 [2];
  undefined4 local_118;
  undefined **local_a0 [13];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStackY_588;
  local_558 = (undefined8 ***)((ulonglong)local_558 & 0xffffffff00000000);
  AllowSetForegroundWindow(0xffffffff);
  FUN_140023378((undefined8 *)local_3e0);
  FUN_140018e8c(local_420,local_3e0);
  local_500 = (undefined8 ***)0x0;
  uStack_4f8 = 0;
  local_4f0 = 0;
  pWStack_4e8 = (LPCWSTR)0x0;
  uVar8 = FUN_14002d22c((undefined1 (*) [32])&DAT_1400579a8);
  FUN_140001934(&local_500,(undefined8 *)&DAT_1400579a8,uVar8);
  uStack_4d8 = 0;
  local_4d0 = _DAT_140055c10;
  pWStack_4c8 = _UNK_140055c18;
  local_4e0 = (LPVOID)0x0;
  plVar9 = FUN_140003ef0((longlong *)&local_4e0,(short *)local_420);
  plVar10 = FUN_140003ef0(plVar9,(short *)&local_500);
  local_4a0 = (undefined8 ****)0x0;
  uStack_498 = 0;
  local_490 = 0;
  local_488 = 0;
  plVar9 = plVar10;
  if (7 < (ulonglong)plVar10[3]) {
    plVar9 = (longlong *)*plVar10;
  }
  FUN_140001b00(&local_4a0,plVar9,plVar10[2]);
  FID_conflict__Tidy_deallocate((longlong *)&local_4e0);
  FID_conflict__Tidy_deallocate((longlong *)&local_500);
  FUN_14001d074(local_400,(short *)&local_4a0);
  local_460 = (LPVOID)0x0;
  uStack_458 = 0;
  local_450 = 0;
  pWStack_448 = (LPCWSTR)0x0;
  uVar8 = FUN_14002d22c((undefined1 (*) [32])L"runtime");
  FUN_140001934(&local_460,(undefined8 *)L"runtime",uVar8);
  local_4c0 = (LPVOID)0x0;
  uStack_4b8 = 0;
  local_4b0 = 0;
  pWStack_4a8 = (LPCWSTR)0x0;
  local_480 = (undefined8 ****)0x0;
  uStack_478 = 0;
  local_470 = 0;
  local_468 = 0;
  uVar8 = FUN_14002d22c((undefined1 (*) [32])L"PATH");
  FUN_140001934(&local_480,(undefined8 *)L"PATH",uVar8);
  local_500 = (undefined8 ****)0x0;
  uStack_4f8 = 0;
  local_4f0 = 0;
  pWStack_4e8 = (LPCWSTR)0x0;
  uVar8 = FUN_14002d22c((undefined1 (*) [32])L"bin\\jli.dll");
  FUN_140001934(&local_500,(undefined8 *)L"bin\\jli.dll",uVar8);
  uStack_4b8 = 0;
  local_4b0 = _DAT_140055c10;
  pWStack_4a8 = _UNK_140055c18;
  local_4c0 = (LPVOID)0x0;
  plVar9 = FUN_140003004(local_228);
  if ((undefined8 ****)(plVar9 + 0x13) != local_420) {
    ppppuVar13 = local_420;
    if (7 < local_408) {
      ppppuVar13 = (undefined8 ****)local_420[0];
    }
    FID_conflict_assign(plVar9 + 0x13,ppppuVar13,local_410);
  }
  uVar8 = local_4f0;
  puVar22 = (undefined8 *)plVar9[0x18];
  if (puVar22 == (undefined8 *)plVar9[0x19]) {
    FUN_140001f24(plVar9 + 0x17,puVar22,&local_500);
  }
  else {
    *puVar22 = 0;
    puVar22[1] = 0;
    local_550 = (LPCWSTR)(puVar22 + 2);
    *(ulonglong *)local_550 = 0;
    puVar1 = puVar22 + 3;
    *puVar1 = 0;
    local_558 = &local_500;
    if (7 < pWStack_4e8) {
      local_558 = local_500;
    }
    if (0x7ffffffffffffffe < local_4f0) {
                    /* WARNING: Subroutine does not return */
      FUN_140004dbc();
    }
    if (local_4f0 < 8) {
      uVar24 = 0x10;
      uVar11 = 7;
      puVar23 = puVar22;
    }
    else {
      *puVar1 = 7;
      uVar11 = local_4f0 | 7;
      if (uVar11 < 0x7fffffffffffffff) {
        if (uVar11 < 10) {
          uVar11 = 10;
        }
        if (0x7fffffffffffffff < uVar11 + 1) {
                    /* WARNING: Subroutine does not return */
          FUN_140004bc4();
        }
        uVar24 = (uVar11 + 1) * 2;
        if (0xfff < uVar24) goto LAB_140020c52;
        if (uVar24 == 0) {
          puVar23 = (undefined8 *)0x0;
        }
        else {
          puVar23 = (undefined8 *)FUN_140026798(uVar24);
        }
      }
      else {
        uVar24 = 0xfffffffffffffffe;
        uVar11 = 0x7ffffffffffffffe;
LAB_140020c52:
        puVar23 = (undefined8 *)FUN_140001794(uVar24);
      }
      *puVar22 = puVar23;
      uVar24 = uVar8 * 2 + 2;
    }
    *(ulonglong *)local_550 = uVar8;
    *puVar1 = uVar11;
    in_R9 = local_550;
    FUN_140027850(puVar23,local_558,uVar24);
    plVar9[0x18] = plVar9[0x18] + 0x20;
  }
  pHVar18 = (HMODULE)0x0;
  if ((undefined8 ****)(plVar9 + 0xb) != &local_4a0) {
    ppppuVar13 = &local_4a0;
    if (7 < local_488) {
      ppppuVar13 = (undefined8 ****)local_4a0;
    }
    FID_conflict_assign(plVar9 + 0xb,ppppuVar13,local_490);
  }
  plVar10 = FUN_140003ef0((longlong *)&local_4c0,(short *)local_420);
  plVar10 = FUN_140003ef0(plVar10,(short *)&local_460);
  if ((undefined8 ****)(plVar9 + 0xf) != &local_480) {
    ppppuVar13 = &local_480;
    if (7 < local_468) {
      ppppuVar13 = (undefined8 ****)local_480;
    }
    FID_conflict_assign(plVar9 + 0xf,ppppuVar13,local_470);
  }
  if (plVar9 + 7 != plVar10) {
    plVar28 = plVar10;
    if (7 < (ulonglong)plVar10[3]) {
      plVar28 = (longlong *)*plVar10;
    }
    FID_conflict_assign(plVar9 + 7,plVar28,plVar10[2]);
  }
  FUN_14001f97c(local_328,plVar9);
  FUN_140004ccc(local_158);
  FUN_140004ccc(local_170);
  FID_conflict__Tidy_deallocate(local_190);
  FID_conflict__Tidy_deallocate(local_1b0);
  FID_conflict__Tidy_deallocate(local_1d0);
  FID_conflict__Tidy_deallocate(local_1f0);
  FID_conflict__Tidy_deallocate(local_210);
  FUN_140004ccc(local_228);
  if ((LPCWSTR)0x7 < pWStack_4a8) {
    pvVar27 = local_4c0;
    if ((0xfff < (longlong)pWStack_4a8 * 2 + 2U) &&
       (pvVar27 = *(LPVOID *)((longlong)local_4c0 + -8),
       0x1f < (ulonglong)((longlong)local_4c0 + (-8 - (longlong)pvVar27)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar27);
  }
  local_4b0 = _DAT_140055c10;
  pWStack_4a8 = _UNK_140055c18;
  local_4c0 = (LPVOID)((ulonglong)local_4c0 & 0xffffffffffff0000);
  if (7 < pWStack_4e8) {
    ppppuVar13 = (undefined8 ****)local_500;
    if ((0xfff < (longlong)pWStack_4e8 * 2 + 2U) &&
       (ppppuVar13 = (undefined8 ****)local_500[-1],
       0x1f < (ulonglong)((longlong)local_500 + (-8 - (longlong)ppppuVar13)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar13);
  }
  local_4f0 = 0;
  pWStack_4e8 = (LPCWSTR)0x7;
  local_500 = (undefined8 ***)((ulonglong)local_500 & 0xffffffffffff0000);
  if (7 < local_468) {
    ppppuVar13 = (undefined8 ****)local_480;
    if ((0xfff < local_468 * 2 + 2) &&
       (ppppuVar13 = (undefined8 ****)local_480[-1],
       0x1f < (ulonglong)((longlong)local_480 + (-8 - (longlong)ppppuVar13)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar13);
  }
  local_470 = 0;
  local_468 = 7;
  local_480 = (undefined8 ***)((ulonglong)local_480 & 0xffffffffffff0000);
  if (7 < pWStack_448) {
    pvVar27 = local_460;
    if ((0xfff < (longlong)pWStack_448 * 2 + 2U) &&
       (pvVar27 = *(LPVOID *)((longlong)local_460 + -8),
       0x1f < (ulonglong)((longlong)local_460 + (-8 - (longlong)pvVar27)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar27);
  }
  local_450 = _DAT_140055c10;
  pWStack_448 = _UNK_140055c18;
  local_460 = (LPVOID)((ulonglong)local_460 & 0xffffffffffff0000);
  local_4e0 = (LPVOID)0x0;
  uStack_4d8 = 0;
  local_4d0 = 0;
  pWStack_4c8 = (LPCWSTR)0x0;
  ppppuVar13 = local_400;
  if (7 < local_3e8) {
    ppppuVar13 = (undefined8 ****)local_400[0];
  }
  FUN_140001b00(&local_4e0,ppppuVar13,(ulonglong)local_3f0);
  bVar31 = local_4d0 != 0;
  ppvVar30 = local_3f0;
  if (7 < pWStack_4c8) {
    pvVar27 = local_4e0;
    if ((0xfff < (longlong)pWStack_4c8 * 2 + 2U) &&
       (pvVar27 = *(LPVOID *)((longlong)local_4e0 + -8),
       0x1f < (ulonglong)((longlong)local_4e0 + (-8 - (longlong)pvVar27)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar27);
    ppvVar30 = local_3f0;
  }
  if (bVar31) {
    local_4e0 = (LPVOID)0x0;
    uStack_4d8 = 0;
    local_4d0 = 0;
    pWStack_4c8 = (LPCWSTR)0x0;
    uVar8 = FUN_14002d22c((undefined1 (*) [32])L"LOCALAPPDATA");
    FUN_140001934(&local_4e0,(undefined8 *)L"LOCALAPPDATA",uVar8);
    FUN_14001ffc0(local_400,(longlong)local_328,(LPCWSTR)&local_4e0);
    if (7 < pWStack_4c8) {
      pvVar27 = local_4e0;
      if ((0xfff < (longlong)pWStack_4c8 * 2 + 2U) &&
         (pvVar27 = *(LPVOID *)((longlong)local_4e0 + -8),
         0x1f < (ulonglong)((longlong)local_4e0 + (-8 - (longlong)pvVar27)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar27);
    }
    local_4e0 = (LPVOID)0x0;
    uStack_4d8 = 0;
    local_4d0 = 0;
    pWStack_4c8 = (LPCWSTR)0x0;
    uVar8 = FUN_14002d22c((undefined1 (*) [32])L"APPDATA");
    FUN_140001934(&local_4e0,(undefined8 *)L"APPDATA",uVar8);
    ppvVar30 = &local_4e0;
    FUN_14001ffc0(local_400,(longlong)local_328,(LPCWSTR)ppvVar30);
    if (7 < pWStack_4c8) {
      pvVar27 = local_4e0;
      if ((0xfff < (longlong)pWStack_4c8 * 2 + 2U) &&
         (pvVar27 = *(LPVOID *)((longlong)local_4e0 + -8),
         0x1f < (ulonglong)((longlong)local_4e0 + (-8 - (longlong)pvVar27)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar27);
    }
  }
  FUN_140003238((longlong *)local_538);
  pppuVar26 = local_538;
  bVar31 = FUN_1400222b4((longlong)local_328,pppuVar26);
  pWVar12 = (LPCWSTR)FUN_1400059a8(local_328,pppuVar26,ppvVar30,in_R9);
  local_550 = pWVar12;
  if (!bVar31) {
    local_500 = (undefined8 ***)0x0;
    uStack_4f8 = 0;
    local_4f0 = 0;
    pWStack_4e8 = (LPCWSTR)0x0;
    pWVar29 = pWVar12;
    if (7 < *(ulonglong *)(pWVar12 + 0xc)) {
      pWVar29 = *(LPCWSTR *)pWVar12;
    }
    FUN_140001b00(&local_500,(undefined8 *)pWVar29,*(ulonglong *)(pWVar12 + 8));
    FUN_140018e8c(local_440,(ushort *)&local_500);
    if (7 < pWStack_4e8) {
      pppuVar26 = local_500;
      if ((0xfff < (longlong)pWStack_4e8 * 2 + 2U) &&
         (pppuVar26 = (undefined8 ***)local_500[-1],
         0x1f < (ulonglong)((longlong)local_500 + (-8 - (longlong)pppuVar26)))) goto LAB_14002191e;
      thunk_FUN_14002d0c8(pppuVar26);
    }
    local_4f0 = _DAT_140055c10;
    pWStack_4e8 = _UNK_140055c18;
    local_500 = (undefined8 ***)((ulonglong)local_500 & 0xffffffffffff0000);
    ppppWVar25 = local_440;
    if (7 < local_428) {
      ppppWVar25 = (LPCWSTR ***)local_440[0];
    }
    SetDllDirectoryW((LPCWSTR)ppppWVar25);
    piVar14 = (int *)FUN_14001c8bc();
    bVar31 = FUN_14001c930(piVar14,0);
    if (bVar31) {
      FUN_140002e14(local_128,1);
      FUN_1400012f0(local_128,"SetDllDirectory to: ");
      ppppWVar25 = local_440;
      if (7 < local_428) {
        ppppWVar25 = (LPCWSTR ***)local_440[0];
      }
      FUN_14000230c(local_128,ppppWVar25,local_430);
      puVar15 = FUN_14001c8bc();
      in_R9 = (LPCWSTR)0x143;
      FUN_140006fb4((longlong)puVar15,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp",
                    0x143,(undefined1 (*) [32])L"`anonymous-namespace\'::launchApp",
                    (longlong)local_128);
      FUN_140003a14((longlong)local_a0);
      local_a0[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_a0);
    }
    local_4e0 = (LPVOID)0x0;
    uStack_4d8 = 0;
    local_4d0 = 0;
    pWStack_4c8 = (LPCWSTR)0x0;
    pWVar29 = pWVar12;
    if (7 < *(ulonglong *)(pWVar12 + 0xc)) {
      pWVar29 = *(LPCWSTR *)pWVar12;
    }
    uVar8 = *(ulonglong *)(pWVar12 + 8);
    FUN_140001b00(&local_4e0,(undefined8 *)pWVar29,uVar8);
    bVar4 = false;
    bVar3 = false;
    bVar2 = false;
    bVar31 = false;
    FUN_14001fb28((HMODULE)&local_518,(LPCWSTR)&local_4e0);
    pWVar29 = pWStack_4c8;
    if ((LPCWSTR)0x7 < pWStack_4c8) {
      pWVar29 = (LPCWSTR)((longlong)pWStack_4c8 * 2 + 2);
      pvVar27 = local_4e0;
      if ((LPCWSTR)0xfff < pWVar29) {
        pWVar29 = (LPCWSTR)((longlong)pWStack_4c8 * 2 + 0x29);
        pvVar27 = *(LPVOID *)((longlong)local_4e0 + -8);
        if (0x1f < (ulonglong)((longlong)local_4e0 + (-8 - (longlong)pvVar27))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
      }
      thunk_FUN_14002d0c8(pvVar27);
    }
    local_548 = (HMODULE)0x0;
    uVar19 = FUN_14001b57c((longlong)pWVar12);
    if ((char)uVar19 != '\0') {
      pWVar29 = (LPCWSTR)FUN_14002064c(&local_460,(undefined8 *)pWVar12);
      FUN_14001fb28((HMODULE)&local_540,pWVar29);
      FID_conflict__Tidy_deallocate((longlong *)&local_460);
      pHVar16 = (HMODULE)FUN_140026798(8);
      local_510 = pHVar16;
      if (pHVar16 != (HMODULE)0x0) {
        local_4e0 = (LPVOID)0x0;
        uStack_4d8 = 0;
        local_4d0 = 0;
        pWStack_4c8 = (LPCWSTR)0x0;
        uVar8 = FUN_14002d22c((undefined1 (*) [32])L"splashscreen.dll");
        FUN_140001934(&local_4e0,(undefined8 *)L"splashscreen.dll",uVar8);
        local_558._0_4_ = 0x71;
        local_500 = (undefined8 ***)0x0;
        uStack_4f8 = 0;
        local_4f0 = 0;
        pWStack_4e8 = (LPCWSTR)0x0;
        local_4c0 = (LPVOID)0x0;
        uStack_4b8 = 0;
        local_4b0 = 0;
        pWStack_4a8 = (LPCWSTR)0x0;
        pWVar29 = pWVar12;
        if (7 < *(ulonglong *)(pWVar12 + 0xc)) {
          pWVar29 = *(LPCWSTR *)pWVar12;
        }
        uVar8 = *(ulonglong *)(pWVar12 + 8);
        FUN_140001b00(&local_4c0,(undefined8 *)pWVar29,uVar8);
        local_558._0_4_ = 0xf3;
        psVar17 = (short *)FUN_140018e8c(local_3b8,(ushort *)&local_4c0);
        uStack_4f8 = 0;
        local_4f0 = _DAT_140055c10;
        pWStack_4e8 = _UNK_140055c18;
        local_500 = (undefined8 ***)0x0;
        bVar4 = true;
        bVar3 = true;
        bVar2 = true;
        bVar31 = true;
        local_558 = (undefined8 ***)CONCAT44(local_558._4_4_,0xff);
        plVar9 = FUN_140003ef0((longlong *)&local_500,psVar17);
        pWVar29 = (LPCWSTR)FUN_140003ef0(plVar9,(short *)&local_4e0);
        pHVar18 = FUN_14001fb28(pHVar16,pWVar29);
      }
      local_548 = pHVar18;
      if (bVar31) {
        pWVar29 = pWStack_4e8;
        if ((LPCWSTR)0x7 < pWStack_4e8) {
          pWVar29 = (LPCWSTR)((longlong)pWStack_4e8 * 2 + 2);
          pppuVar26 = local_500;
          if ((LPCWSTR)0xfff < pWVar29) {
            pWVar29 = (LPCWSTR)((longlong)pWStack_4e8 * 2 + 0x29);
            pppuVar26 = (undefined8 ***)local_500[-1];
            if (0x1f < (ulonglong)((longlong)local_500 + (-8 - (longlong)pppuVar26))) {
                    /* WARNING: Subroutine does not return */
              FUN_14002d050();
            }
          }
          thunk_FUN_14002d0c8(pppuVar26);
        }
        local_4f0 = _DAT_140055c10;
        pWStack_4e8 = _UNK_140055c18;
        local_500 = (undefined8 ***)((ulonglong)local_500 & 0xffffffffffff0000);
      }
      if (bVar2) {
        FID_conflict__Tidy_deallocate(local_3b8);
      }
      if (bVar3) {
        pWVar29 = pWStack_4a8;
        if ((LPCWSTR)0x7 < pWStack_4a8) {
          pWVar29 = (LPCWSTR)((longlong)pWStack_4a8 * 2 + 2);
          pvVar27 = local_4c0;
          if ((LPCWSTR)0xfff < pWVar29) {
            pWVar29 = (LPCWSTR)((longlong)pWStack_4a8 * 2 + 0x29);
            pvVar27 = *(LPVOID *)((longlong)local_4c0 + -8);
            if (0x1f < (ulonglong)((longlong)local_4c0 + (-8 - (longlong)pvVar27))) {
                    /* WARNING: Subroutine does not return */
              FUN_14002d050();
            }
          }
          thunk_FUN_14002d0c8(pvVar27);
        }
        local_4b0 = _DAT_140055c10;
        pWStack_4a8 = _UNK_140055c18;
        local_4c0 = (LPVOID)((ulonglong)local_4c0 & 0xffffffffffff0000);
      }
      if ((bVar4) && (pWVar29 = pWStack_4c8, (LPCWSTR)0x7 < pWStack_4c8)) {
        pWVar29 = (LPCWSTR)((longlong)pWStack_4c8 * 2 + 2);
        pvVar27 = local_4e0;
        if ((LPCWSTR)0xfff < pWVar29) {
          pWVar29 = (LPCWSTR)((longlong)pWStack_4c8 * 2 + 0x29);
          pvVar27 = *(LPVOID *)((longlong)local_4e0 + -8);
          if (0x1f < (ulonglong)((longlong)local_4e0 + (-8 - (longlong)pvVar27))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
        }
        thunk_FUN_14002d0c8(pvVar27);
      }
      if (local_540 != (longlong *)0x0) {
        if ((HMODULE)local_540[4] != (HMODULE)0x0) {
          FUN_14001e578((HMODULE)local_540[4]);
        }
        FID_conflict__Tidy_deallocate(local_540);
        pWVar29 = (LPCWSTR)0x28;
        thunk_FUN_14002d0c8(local_540);
      }
    }
    FUN_14001b668(pWVar12,pWVar29,uVar8,in_R9);
    if (pHVar18 != (HMODULE)0x0) {
      plVar9 = *(longlong **)pHVar18;
      if (plVar9 != (longlong *)0x0) {
        if ((HMODULE)plVar9[4] != (HMODULE)0x0) {
          FUN_14001e578((HMODULE)plVar9[4]);
        }
        FID_conflict__Tidy_deallocate(plVar9);
        thunk_FUN_14002d0c8(plVar9);
      }
      thunk_FUN_14002d0c8(pHVar18);
    }
    if (local_518 != (longlong *)0x0) {
      if ((HMODULE)local_518[4] != (HMODULE)0x0) {
        FUN_14001e578((HMODULE)local_518[4]);
      }
      FID_conflict__Tidy_deallocate(local_518);
      thunk_FUN_14002d0c8(local_518);
    }
    FID_conflict__Tidy_deallocate((longlong *)local_440);
    FUN_140019d08((longlong *)pWVar12);
    thunk_FUN_14002d0c8(pWVar12);
    FUN_1400020b8(local_528,local_528,*(longlong **)((longlong)local_528[0] + 8));
    thunk_FUN_14002d0c8(local_528[0]);
    FUN_140002124(local_538,local_538,local_538[0][1]);
    thunk_FUN_14002d0c8(local_538[0]);
    FUN_140004ccc(local_258);
    FUN_140004ccc(local_270);
    FID_conflict__Tidy_deallocate(local_290);
    FID_conflict__Tidy_deallocate(local_2b0);
    FID_conflict__Tidy_deallocate(local_2d0);
    FID_conflict__Tidy_deallocate(local_2f0);
    FID_conflict__Tidy_deallocate(local_310);
    FUN_140004ccc(local_328);
    FID_conflict__Tidy_deallocate((longlong *)local_400);
    if (7 < local_488) {
      ppppuVar13 = (undefined8 ****)local_4a0;
      if ((0xfff < local_488 * 2 + 2) &&
         (ppppuVar13 = (undefined8 ****)local_4a0[-1],
         0x1f < (ulonglong)((longlong)local_4a0 + (-8 - (longlong)ppppuVar13)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(ppppuVar13);
    }
    local_490 = 0;
    local_488 = 7;
    local_4a0 = (undefined8 ***)((ulonglong)local_4a0 & 0xffffffffffff0000);
    FID_conflict__Tidy_deallocate((longlong *)local_420);
    FID_conflict__Tidy_deallocate((longlong *)local_3e0);
    return;
  }
  FUN_14001b90c((longlong)pWVar12);
  local_550 = (LPCWSTR)0x0;
  if (pWVar12 != (LPCWSTR)0x0) {
    FUN_140019d08((longlong *)pWVar12);
    thunk_FUN_14002d0c8(pWVar12);
  }
  ppppuVar13 = CreateJobObjectW((LPSECURITY_ATTRIBUTES)0x0,(LPCWSTR)0x0);
  local_558 = ppppuVar13;
  if (ppppuVar13 == (undefined8 ****)0x0) {
    plVar9 = FUN_1400034a4(local_228);
    DVar6 = GetLastError();
    plVar9 = FUN_1400015f4(plVar9,"CreateJobObject() failed");
    pHVar18 = FUN_14001e7d8((HMODULE)&local_4c0,(longlong)plVar9,(LPCWSTR)CreateJobObjectW_exref,
                            DVar6,"System error");
    puVar22 = FUN_1400032c0(&local_500,
                            "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                            ,"`anonymous-namespace\'::launchApp",0x126);
    FUN_1400171f0(local_3b8,(longlong *)pHVar18,puVar22);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_3b8,(ThrowInfo *)&DAT_14006f5a8);
  }
  FUN_140028d10((undefined1 (*) [32])local_128,0,0x90);
  local_118 = 0x3000;
  BVar5 = SetInformationJobObject(ppppuVar13,JobObjectExtendedLimitInformation,local_128,0x90);
  if (BVar5 == 0) {
    plVar9 = FUN_1400034a4(local_228);
    DVar6 = GetLastError();
    plVar9 = FUN_1400015f4(plVar9,"SetInformationJobObject() failed");
    pHVar18 = FUN_14001e7d8((HMODULE)&local_500,(longlong)plVar9,
                            (LPCWSTR)SetInformationJobObject_exref,DVar6,"System error");
    puVar22 = FUN_1400032c0(&local_4c0,
                            "s\\open\\src\\jdk.jpackage\\windows\\native\\applauncher\\WinLauncher.cpp"
                            ,"`anonymous-namespace\'::launchApp",0x12f);
    FUN_1400171f0(local_3b8,(longlong *)pHVar18,puVar22);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_3b8,(ThrowInfo *)&DAT_14006f5a8);
  }
  FUN_14001fbcc(local_378,(longlong *)local_3e0);
  uVar19 = FUN_140020648(&local_558);
  puVar20 = FUN_140022630((undefined1 *)local_378,1);
  lVar21 = FUN_140022638((longlong)puVar20,uVar19);
  lVar21 = FUN_140022628(lVar21,1);
  FUN_14002098c(lVar21,1);
  FUN_140022ae8((longlong *)&local_460,1);
  plVar9 = FUN_14001f788(&local_540,local_378);
  puVar22 = FUN_14002063c((longlong)&local_460,&local_548);
  puVar23 = FUN_140020630(&local_460,&local_508);
  FUN_14001f6e8((longlong *)&local_510,(undefined8 *)*puVar23,(undefined8 *)*puVar22,*plVar9);
  UVar7 = FUN_140020254(local_378);
  FUN_14003b8e4(UVar7);
LAB_14002191e:
                    /* WARNING: Subroutine does not return */
  FUN_14002d050();
}

