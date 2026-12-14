// FUN_1400060b8 @ 1400060b8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 *
FUN_1400060b8(undefined8 *param_1,longlong *param_2,undefined8 ****param_3,undefined8 *param_4)

{
  short *psVar1;
  byte bVar2;
  bool bVar3;
  ulonglong *puVar4;
  undefined8 ******ppppppuVar5;
  int *piVar6;
  ulonglong uVar7;
  undefined *puVar8;
  longlong *plVar9;
  longlong *plVar10;
  undefined8 *puVar11;
  undefined8 ******ppppppuVar12;
  undefined8 ****ppppuVar13;
  undefined8 ***pppuVar14;
  short *psVar15;
  undefined1 auStackY_1f8 [32];
  longlong local_1b8 [17];
  undefined **local_130 [12];
  undefined8 ***local_d0;
  undefined8 uStack_c8;
  ulonglong local_c0;
  ulonglong uStack_b8;
  undefined8 *****local_b0;
  undefined8 uStack_a8;
  ulonglong local_a0;
  ulonglong local_98;
  undefined8 ***local_88;
  undefined8 uStack_80;
  ulonglong local_78;
  ulonglong uStack_70;
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_1f8;
  puVar4 = (ulonglong *)FUN_140010ae0(param_2,&PTR_u_Application_140071010);
  FUN_140002234((longlong *)puVar4,&local_d0,&PTR_u_app_runtime_140071068);
  uVar7 = local_c0;
  if (*(char *)(local_c0 + 0x19) == '\0') {
    bVar2 = FUN_140003f74(&PTR_u_app_runtime_140071068,(undefined8 *)(local_c0 + 0x20));
    if (bVar2 != 0) goto LAB_14000613f;
  }
  else {
LAB_14000613f:
    uVar7 = *puVar4;
  }
  uStack_a8 = 0;
  local_a0 = 0;
  local_98 = 7;
  local_b0 = (undefined8 ******)0x0;
  if (uVar7 == *puVar4) {
    if (&local_b0 != (undefined8 ******)param_3) {
      ppppuVar13 = param_3;
      if ((undefined8 ***)0x7 < param_3[3]) {
        ppppuVar13 = (undefined8 ****)*param_3;
      }
      FID_conflict_assign((longlong *)&local_b0,ppppuVar13,(ulonglong)param_3[2]);
    }
    piVar6 = (int *)FUN_14001c8bc();
    bVar3 = FUN_14001c930(piVar6,0);
    puVar8 = PTR_u_Application_140071010;
    if (!bVar3) goto LAB_1400063b2;
    local_88 = (undefined8 ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    uStack_70 = 0;
    uVar7 = FUN_14002d22c((undefined1 (*) [32])PTR_u_Application_140071010);
    FUN_140001934(&local_88,(undefined8 *)puVar8,uVar7);
    puVar8 = PTR_u_app_runtime_140071068;
    local_d0 = (undefined8 ****)0x0;
    uStack_c8 = 0;
    local_c0 = 0;
    uStack_b8 = 0;
    uVar7 = FUN_14002d22c((undefined1 (*) [32])PTR_u_app_runtime_140071068);
    FUN_140001934(&local_d0,(undefined8 *)puVar8,uVar7);
    FUN_140002e14(local_1b8,1);
    FUN_1400012f0(local_1b8,"Property \"");
    ppppuVar13 = &local_d0;
    if (7 < uStack_b8) {
      ppppuVar13 = (undefined8 ****)local_d0;
    }
    FUN_14000230c(local_1b8,ppppuVar13,local_c0);
    FUN_1400012f0(local_1b8,"\" not found in \"");
    ppppuVar13 = &local_88;
    if (7 < uStack_70) {
      ppppuVar13 = (undefined8 ****)local_88;
    }
    FUN_14000230c(local_1b8,ppppuVar13,local_78);
    FUN_1400012f0(local_1b8,"\" section of launcher config file.");
    FUN_1400012f0(local_1b8," Using Java runtime from \"");
    ppppppuVar5 = &local_b0;
    if (7 < local_98) {
      ppppppuVar5 = (undefined8 ******)local_b0;
    }
    FUN_14000230c(local_1b8,ppppppuVar5,local_a0);
    FUN_1400012f0(local_1b8,"\" directory");
    puVar8 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar8,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\AppLauncher.cpp",0x4d,
                  (undefined1 (*) [32])L"`anonymous-namespace\'::findJvmLib",(longlong)local_1b8);
    FUN_140003a14((longlong)local_130);
    local_130[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_130);
    FID_conflict__Tidy_deallocate((longlong *)&local_d0);
  }
  else {
    ppppppuVar5 = (undefined8 ******)FUN_14000ec28(&local_88,uVar7 + 0x20);
    if (&local_b0 != ppppppuVar5) {
      if (7 < local_98) {
        ppppppuVar12 = (undefined8 ******)local_b0;
        if ((0xfff < local_98 * 2 + 2) &&
           (ppppppuVar12 = (undefined8 ******)local_b0[-1],
           0x1f < (ulonglong)((longlong)local_b0 + (-8 - (longlong)ppppppuVar12)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(ppppppuVar12);
      }
      local_a0 = 0;
      local_98 = 7;
      local_b0 = (undefined8 *****)((ulonglong)local_b0 & 0xffffffffffff0000);
      FUN_140027850(&local_b0,ppppppuVar5,0x20);
      ppppppuVar5[2] = (undefined8 *****)0x0;
      ppppppuVar5[3] = (undefined8 *****)0x7;
      *(undefined2 *)ppppppuVar5 = 0;
    }
  }
  FID_conflict__Tidy_deallocate((longlong *)&local_88);
LAB_1400063b2:
  psVar1 = (short *)param_4[1];
  for (psVar15 = (short *)*param_4; psVar15 != psVar1; psVar15 = psVar15 + 0x10) {
    uStack_c8 = 0;
    local_c0 = 0;
    uStack_b8 = 7;
    local_d0 = (undefined8 ***)0x0;
    plVar9 = FUN_140003ef0((longlong *)&local_d0,(short *)&local_b0);
    plVar10 = FUN_140003ef0(plVar9,psVar15);
    local_88 = (undefined8 ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    uStack_70 = 0;
    plVar9 = plVar10;
    if (7 < (ulonglong)plVar10[3]) {
      plVar9 = (longlong *)*plVar10;
    }
    FUN_140001b00(&local_88,plVar9,plVar10[2]);
    if (7 < uStack_b8) {
      pppuVar14 = local_d0;
      if ((0xfff < uStack_b8 * 2 + 2) &&
         (pppuVar14 = (undefined8 ***)local_d0[-1],
         0x1f < (ulonglong)((longlong)local_d0 + (-8 - (longlong)pppuVar14)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pppuVar14);
    }
    local_c0 = 0;
    uStack_b8 = 7;
    local_d0 = (undefined8 ***)((ulonglong)local_d0 & 0xffffffffffff0000);
    bVar3 = FUN_14001f300((LPCWSTR)&local_88);
    if (7 < uStack_70) {
      ppppuVar13 = (undefined8 ****)local_88;
      if ((0xfff < uStack_70 * 2 + 2) &&
         (ppppuVar13 = (undefined8 ****)local_88[-1],
         0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)ppppuVar13)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(ppppuVar13);
    }
    if (bVar3) break;
  }
  if (psVar15 == (short *)param_4[1]) {
    plVar9 = FUN_1400034a4(local_1b8);
    puVar11 = FUN_1400032c0(&local_d0,
                            "s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\AppLauncher.cpp"
                            ,"`anonymous-namespace\'::findJvmLib",0x58);
    plVar9 = FUN_1400015f4(plVar9,"Failed to find JVM in \"");
    plVar9 = FUN_140003ec4(plVar9,&local_b0);
    plVar9 = FUN_1400015f4(plVar9,"\" directory.");
    FUN_140007140(&local_88,(longlong)plVar9,puVar11);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(&local_88,(ThrowInfo *)&DAT_14006f4c0);
  }
  uStack_c8 = 0;
  local_c0 = _DAT_140055c10;
  uStack_b8 = _UNK_140055c18;
  local_d0 = (undefined8 ***)0x0;
  plVar9 = FUN_140003ef0((longlong *)&local_d0,(short *)&local_b0);
  plVar10 = FUN_140003ef0(plVar9,psVar15);
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  plVar9 = plVar10;
  if (7 < (ulonglong)plVar10[3]) {
    plVar9 = (longlong *)*plVar10;
  }
  FUN_140001b00(param_1,plVar9,plVar10[2]);
  if (7 < uStack_b8) {
    pppuVar14 = local_d0;
    if ((0xfff < uStack_b8 * 2 + 2) &&
       (pppuVar14 = (undefined8 ***)local_d0[-1],
       0x1f < (ulonglong)((longlong)local_d0 + (-8 - (longlong)pppuVar14)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppuVar14);
  }
  local_c0 = _DAT_140055c10;
  uStack_b8 = _UNK_140055c18;
  local_d0 = (undefined8 ***)((ulonglong)local_d0 & 0xffffffffffff0000);
  if (7 < local_98) {
    ppppppuVar5 = (undefined8 ******)local_b0;
    if ((0xfff < local_98 * 2 + 2) &&
       (ppppppuVar5 = (undefined8 ******)local_b0[-1],
       0x1f < (ulonglong)((longlong)local_b0 + (-8 - (longlong)ppppppuVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppppuVar5);
  }
  return param_1;
}

