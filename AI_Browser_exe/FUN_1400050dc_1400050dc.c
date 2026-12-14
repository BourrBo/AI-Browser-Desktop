// FUN_1400050dc @ 1400050dc

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *** FUN_1400050dc(longlong param_1)

{
  undefined8 ***pppuVar1;
  undefined8 ***pppuVar2;
  ushort uVar3;
  undefined8 **ppuVar4;
  LPVOID pvVar5;
  bool bVar6;
  uint uVar7;
  int *piVar8;
  undefined *puVar9;
  ulonglong uVar10;
  undefined8 *puVar11;
  longlong *plVar12;
  longlong *plVar13;
  ushort *puVar14;
  undefined8 ***pppuVar15;
  undefined8 ***pppuVar16;
  ulonglong uVar17;
  undefined8 ****ppppuVar18;
  uint uVar19;
  longlong lVar20;
  undefined8 ****ppppuVar21;
  undefined1 auStackY_258 [32];
  LPVOID local_220;
  longlong local_218;
  undefined8 ***local_208;
  undefined8 uStack_200;
  LPVOID local_1f8;
  LPVOID local_1f0;
  LPVOID local_1e8 [2];
  undefined8 ***local_1d8;
  undefined8 uStack_1d0;
  longlong *local_1c8 [2];
  longlong local_1b8 [17];
  undefined **local_130 [12];
  undefined8 ***local_d0;
  undefined8 uStack_c8;
  ulonglong local_c0;
  ulonglong local_b8;
  undefined8 ***local_b0;
  undefined8 uStack_a8;
  ulonglong local_a0;
  ulonglong local_98;
  undefined8 ***local_90;
  undefined8 uStack_88;
  ulonglong local_80;
  ulonglong local_78;
  undefined8 ***local_70 [2];
  ulonglong local_60;
  ulonglong local_58;
  longlong local_50 [4];
  ulonglong local_30;
  
  local_30 = DAT_140071348 ^ (ulonglong)auStackY_258;
  FUN_1400067b0(param_1,local_70);
  piVar8 = (int *)FUN_14001c8bc();
  bVar6 = FUN_14001c930(piVar8,0);
  pppuVar15 = (undefined8 ***)0x0;
  if (bVar6) {
    FUN_140002e14(local_1b8,1);
    FUN_1400012f0(local_1b8,"Launcher config file path: \"");
    ppppuVar21 = local_70;
    if (7 < local_58) {
      ppppuVar21 = (undefined8 ****)local_70[0];
    }
    FUN_14000230c(local_1b8,ppppuVar21,local_60);
    FUN_1400012f0(local_1b8,"\"");
    puVar9 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar9,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\AppLauncher.cpp",0xa4,
                  (undefined1 (*) [32])L"AppLauncher::createCfgFile",(longlong)local_1b8);
    FUN_140003a14((longlong)local_130);
    local_130[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_130);
  }
  local_220 = (LPVOID)0x0;
  local_218 = 0;
  local_220 = (LPVOID)FUN_140026798(0x60);
  *(LPVOID *)local_220 = local_220;
  *(LPVOID *)((longlong)local_220 + 8) = local_220;
  *(LPVOID *)((longlong)local_220 + 0x10) = local_220;
  *(undefined2 *)((longlong)local_220 + 0x18) = 0x101;
  local_d0 = (undefined8 ****)0x0;
  uStack_c8 = 0;
  local_c0 = 0;
  local_b8 = 0;
  uVar10 = FUN_14002d22c((undefined1 (*) [32])L"$APPDIR");
  FUN_140001934(&local_d0,(undefined8 *)L"$APPDIR",uVar10);
  FUN_1400022a0((longlong *)&local_220,&local_1d8,(ushort *)&local_d0);
  uVar19 = 0xffffffff;
  if (*(char *)((longlong)local_1c8[0] + 0x19) == '\0') {
    puVar14 = (ushort *)(local_1c8[0] + 4);
    if (7 < (ulonglong)local_1c8[0][7]) {
      puVar14 = (ushort *)local_1c8[0][4];
    }
    ppppuVar21 = &local_d0;
    if (7 < local_b8) {
      ppppuVar21 = (undefined8 ****)local_d0;
    }
    uVar10 = local_1c8[0][6];
    uVar17 = local_c0;
    if (uVar10 < local_c0) {
      uVar17 = uVar10;
    }
    if (uVar17 != 0) {
      lVar20 = (longlong)ppppuVar21 - (longlong)puVar14;
      do {
        uVar3 = *(ushort *)(lVar20 + (longlong)puVar14);
        if (uVar3 != *puVar14) {
          uVar7 = (-(uint)(uVar3 < *puVar14) & 0xfffffffe) + 1;
          goto LAB_1400052de;
        }
        puVar14 = puVar14 + 1;
        uVar17 = uVar17 - 1;
      } while (uVar17 != 0);
    }
    if (local_c0 < uVar10) {
      uVar7 = 0xffffffff;
    }
    else {
      uVar7 = (uint)(uVar10 < local_c0);
    }
LAB_1400052de:
    plVar12 = local_1c8[0];
    if ((int)uVar7 < 0) goto LAB_1400052e9;
  }
  else {
LAB_1400052e9:
    if (local_218 == 0x2aaaaaaaaaaaaaa) {
                    /* WARNING: Subroutine does not return */
      FUN_140004c04();
    }
    local_208 = &local_d0;
    puVar11 = FUN_140001230(&local_1f8,&local_220,local_220,&DAT_140055500,&local_208);
    pvVar5 = local_1f0;
    plVar12 = (longlong *)puVar11[1];
    puVar11[1] = 0;
    if (local_1f0 != (LPVOID)0x0) {
      FID_conflict__Tidy_deallocate((longlong *)((longlong)local_1f0 + 0x40));
      FID_conflict__Tidy_deallocate((longlong *)((longlong)pvVar5 + 0x20));
      if (local_1f0 != (LPVOID)0x0) {
        thunk_FUN_14002d0c8(local_1f0);
      }
    }
    local_208 = local_1d8;
    uStack_200 = uStack_1d0;
    plVar12 = FUN_1400047e0((longlong *)&local_220,(longlong *)&local_208,plVar12);
  }
  plVar13 = (longlong *)(param_1 + 0x58);
  if (plVar12 + 8 != plVar13) {
    if (7 < *(ulonglong *)(param_1 + 0x70)) {
      plVar13 = (longlong *)*plVar13;
    }
    FID_conflict_assign(plVar12 + 8,plVar13,*(ulonglong *)(param_1 + 0x68));
  }
  if (7 < local_b8) {
    ppppuVar21 = (undefined8 ****)local_d0;
    if ((0xfff < local_b8 * 2 + 2) &&
       (ppppuVar21 = (undefined8 ****)local_d0[-1],
       0x1f < (ulonglong)((longlong)local_d0 + (-8 - (longlong)ppppuVar21)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar21);
  }
  local_90 = (undefined8 ****)0x0;
  uStack_88 = 0;
  local_80 = 0;
  local_78 = 0;
  uVar10 = FUN_14002d22c((undefined1 (*) [32])L"$BINDIR");
  FUN_140001934(&local_90,(undefined8 *)L"$BINDIR",uVar10);
  plVar12 = FUN_140018e8c(local_50,(ushort *)(param_1 + 0x18));
  FUN_1400022a0((longlong *)&local_220,&local_1d8,(ushort *)&local_90);
  if (*(char *)((longlong)local_1c8[0] + 0x19) == '\0') {
    puVar14 = (ushort *)(local_1c8[0] + 4);
    if (7 < (ulonglong)local_1c8[0][7]) {
      puVar14 = (ushort *)local_1c8[0][4];
    }
    ppppuVar21 = &local_90;
    if (7 < local_78) {
      ppppuVar21 = (undefined8 ****)local_90;
    }
    uVar10 = local_1c8[0][6];
    uVar17 = local_80;
    if (uVar10 < local_80) {
      uVar17 = uVar10;
    }
    if (uVar17 != 0) {
      lVar20 = (longlong)ppppuVar21 - (longlong)puVar14;
      do {
        uVar3 = *(ushort *)((longlong)puVar14 + lVar20);
        if (uVar3 != *puVar14) {
          uVar7 = (-(uint)(uVar3 < *puVar14) & 0xfffffffe) + 1;
          goto LAB_1400054d2;
        }
        puVar14 = puVar14 + 1;
        uVar17 = uVar17 - 1;
      } while (uVar17 != 0);
    }
    if (local_80 < uVar10) {
      uVar7 = 0xffffffff;
    }
    else {
      uVar7 = (uint)(uVar10 < local_80);
    }
LAB_1400054d2:
    plVar13 = local_1c8[0];
    if ((int)uVar7 < 0) goto LAB_1400054dd;
  }
  else {
LAB_1400054dd:
    if (local_218 == 0x2aaaaaaaaaaaaaa) {
                    /* WARNING: Subroutine does not return */
      FUN_140004c04();
    }
    local_208 = &local_90;
    puVar11 = FUN_140001230(&local_1f8,&local_220,local_220,&DAT_140055500,&local_208);
    pvVar5 = local_1f0;
    plVar13 = (longlong *)puVar11[1];
    puVar11[1] = 0;
    if (local_1f0 != (LPVOID)0x0) {
      FID_conflict__Tidy_deallocate((longlong *)((longlong)local_1f0 + 0x40));
      FID_conflict__Tidy_deallocate((longlong *)((longlong)pvVar5 + 0x20));
      if (local_1f0 != (LPVOID)0x0) {
        thunk_FUN_14002d0c8(local_1f0);
      }
    }
    local_208 = local_1d8;
    uStack_200 = uStack_1d0;
    plVar13 = FUN_1400047e0((longlong *)&local_220,(longlong *)&local_208,plVar13);
  }
  plVar13 = plVar13 + 8;
  if (plVar13 != plVar12) {
    FID_conflict__Tidy_deallocate(plVar13);
    FUN_140027850(plVar13,plVar12,0x20);
    plVar12[2] = 0;
    plVar12[3] = 7;
    *(undefined2 *)plVar12 = 0;
  }
  FID_conflict__Tidy_deallocate(local_50);
  if (7 < local_78) {
    ppppuVar21 = (undefined8 ****)local_90;
    if ((0xfff < local_78 * 2 + 2) &&
       (ppppuVar21 = (undefined8 ****)local_90[-1],
       0x1f < (ulonglong)((longlong)local_90 + (-8 - (longlong)ppppuVar21)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar21);
  }
  local_b0 = (undefined8 ****)0x0;
  uStack_a8 = 0;
  local_a0 = 0;
  local_98 = 0;
  uVar10 = FUN_14002d22c((undefined1 (*) [32])L"$ROOTDIR");
  FUN_140001934(&local_b0,(undefined8 *)L"$ROOTDIR",uVar10);
  FUN_1400022a0((longlong *)&local_220,&local_1d8,(ushort *)&local_b0);
  if (*(char *)((longlong)local_1c8[0] + 0x19) == '\0') {
    puVar14 = (ushort *)(local_1c8[0] + 4);
    if (7 < (ulonglong)local_1c8[0][7]) {
      puVar14 = (ushort *)local_1c8[0][4];
    }
    ppppuVar21 = &local_b0;
    if (7 < local_98) {
      ppppuVar21 = (undefined8 ****)local_b0;
    }
    uVar10 = local_1c8[0][6];
    uVar17 = local_a0;
    if (uVar10 < local_a0) {
      uVar17 = uVar10;
    }
    if (uVar17 != 0) {
      ppppuVar21 = (undefined8 ****)((longlong)ppppuVar21 - (longlong)puVar14);
      do {
        if (*(ushort *)((longlong)puVar14 + (longlong)ppppuVar21) != *puVar14) {
          uVar19 = (-(uint)(*(ushort *)((longlong)puVar14 + (longlong)ppppuVar21) < *puVar14) &
                   0xfffffffe) + 1;
          goto LAB_1400056c5;
        }
        puVar14 = puVar14 + 1;
        uVar17 = uVar17 - 1;
      } while (uVar17 != 0);
    }
    if (uVar10 <= local_a0) {
      uVar19 = (uint)(local_a0 != uVar10);
    }
LAB_1400056c5:
    plVar12 = local_1c8[0];
    if (-1 < (int)uVar19) goto LAB_14000577f;
  }
  if (local_218 == 0x2aaaaaaaaaaaaaa) {
                    /* WARNING: Subroutine does not return */
    FUN_140004c04();
  }
  local_208 = &local_b0;
  ppppuVar21 = (undefined8 ****)&DAT_140055500;
  puVar11 = FUN_140001230(&local_1f8,&local_220,local_220,&DAT_140055500,&local_208);
  pvVar5 = local_1f0;
  plVar12 = (longlong *)puVar11[1];
  puVar11[1] = 0;
  if (local_1f0 != (LPVOID)0x0) {
    FID_conflict__Tidy_deallocate((longlong *)((longlong)local_1f0 + 0x40));
    FID_conflict__Tidy_deallocate((longlong *)((longlong)pvVar5 + 0x20));
    if (local_1f0 != (LPVOID)0x0) {
      thunk_FUN_14002d0c8(local_1f0);
    }
  }
  local_208 = local_1d8;
  uStack_200 = uStack_1d0;
  plVar12 = FUN_1400047e0((longlong *)&local_220,(longlong *)&local_208,plVar12);
LAB_14000577f:
  plVar13 = (longlong *)(param_1 + 0x98);
  if (plVar12 + 8 != plVar13) {
    if (7 < *(ulonglong *)(param_1 + 0xb0)) {
      plVar13 = (longlong *)*plVar13;
    }
    FID_conflict_assign(plVar12 + 8,plVar13,*(ulonglong *)(param_1 + 0xa8));
  }
  if (7 < local_98) {
    ppppuVar18 = (undefined8 ****)local_b0;
    if ((0xfff < local_98 * 2 + 2) &&
       (ppppuVar18 = (undefined8 ****)local_b0[-1],
       (undefined *)0x1f < (undefined *)((longlong)local_b0 + (-8 - (longlong)ppppuVar18)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar18);
  }
  local_208 = (undefined8 ***)FUN_140026798(0x20);
  if (local_208 != (undefined8 ***)0x0) {
    *local_208 = (undefined8 **)0x0;
    local_208[1] = (undefined8 **)0x0;
    local_208[2] = (undefined8 **)0x0;
    local_208[3] = (undefined8 **)0x0;
    pppuVar15 = (undefined8 ***)FUN_140003238((longlong *)local_208);
  }
  local_208 = pppuVar15;
  plVar12 = FUN_1400112b8((longlong *)&local_1f8,(wchar_t *)local_70);
  pppuVar16 = (undefined8 ***)
              FUN_1400107b8(plVar12,(longlong *)&local_1d8,(longlong *)&local_220,ppppuVar21);
  if (pppuVar16 != pppuVar15) {
    ppuVar4 = *pppuVar16;
    *pppuVar16 = *pppuVar15;
    *pppuVar15 = ppuVar4;
    ppuVar4 = pppuVar16[1];
    pppuVar16[1] = pppuVar15[1];
    pppuVar15[1] = ppuVar4;
  }
  pppuVar1 = pppuVar15 + 2;
  pppuVar2 = pppuVar16 + 2;
  if (pppuVar2 != pppuVar1) {
    ppuVar4 = *pppuVar2;
    *pppuVar2 = *pppuVar1;
    *pppuVar1 = ppuVar4;
    ppuVar4 = pppuVar16[3];
    pppuVar16[3] = pppuVar15[3];
    pppuVar15[3] = ppuVar4;
  }
  FUN_1400020b8(local_1c8,local_1c8,(longlong *)local_1c8[0][1]);
  thunk_FUN_14002d0c8(local_1c8[0]);
  FUN_140002124(&local_1d8,&local_1d8,(longlong *)local_1d8[1]);
  thunk_FUN_14002d0c8(local_1d8);
  FUN_1400020b8(local_1e8,local_1e8,*(longlong **)((longlong)local_1e8[0] + 8));
  thunk_FUN_14002d0c8(local_1e8[0]);
  FUN_140002124(&local_1f8,&local_1f8,*(longlong **)((longlong)local_1f8 + 8));
  thunk_FUN_14002d0c8(local_1f8);
  FUN_1400021b4(&local_220,&local_220,*(longlong **)((longlong)local_220 + 8));
  thunk_FUN_14002d0c8(local_220);
  FID_conflict__Tidy_deallocate((longlong *)local_70);
  return pppuVar15;
}

