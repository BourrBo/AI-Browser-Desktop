// FUN_1400067b0 @ 1400067b0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_1400067b0(longlong param_1,undefined8 *param_2)

{
  short *psVar1;
  ulonglong uVar2;
  bool bVar3;
  short *psVar4;
  undefined8 *puVar5;
  longlong *plVar6;
  longlong *plVar7;
  int *piVar8;
  undefined *puVar9;
  undefined8 *puVar10;
  LPVOID pvVar11;
  ulonglong uVar12;
  undefined8 *****pppppuVar13;
  short *psVar14;
  ulonglong uVar15;
  undefined1 auStackY_1c8 [32];
  longlong local_188 [17];
  undefined **local_100 [12];
  LPVOID local_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  ulonglong uStack_88;
  undefined8 ****local_80;
  undefined8 uStack_78;
  ulonglong local_70;
  ulonglong local_68;
  longlong local_60 [4];
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_1c8;
  puVar10 = (undefined8 *)0x0;
  psVar14 = *(short **)(param_1 + 0xd0);
  psVar1 = *(short **)(param_1 + 0xd8);
  psVar4 = (short *)FUN_140018ac4(&local_80,(ushort *)(param_1 + 0x18));
  puVar5 = FUN_14001f320(&local_a0,psVar4);
  FUN_140001718(local_60,puVar5,(undefined1 (*) [32])L".cfg");
  FID_conflict__Tidy_deallocate((longlong *)&local_a0);
  FID_conflict__Tidy_deallocate((longlong *)&local_80);
  do {
    if (psVar14 == psVar1) {
      uStack_98 = 0;
      local_a0 = (LPVOID)0x0;
      local_90 = _DAT_140055c10;
      uStack_88 = _UNK_140055c18;
      plVar6 = FUN_140003ef0((longlong *)&local_a0,(short *)(param_1 + 0x58));
      plVar7 = FUN_140003ef0(plVar6,(short *)local_60);
      *param_2 = 0;
      param_2[1] = 0;
      param_2[2] = 0;
      param_2[3] = 0;
      plVar6 = plVar7;
      if (7 < (ulonglong)plVar7[3]) {
        plVar6 = (longlong *)*plVar7;
      }
      FUN_140001b00(param_2,plVar6,plVar7[2]);
      if (7 < uStack_88) {
        pvVar11 = local_a0;
        if ((0xfff < uStack_88 * 2 + 2) &&
           (pvVar11 = *(LPVOID *)((longlong)local_a0 + -8),
           0x1f < (ulonglong)((longlong)local_a0 + (-8 - (longlong)pvVar11)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(pvVar11);
      }
      local_90 = _DAT_140055c10;
      uStack_88 = _UNK_140055c18;
      local_a0 = (LPVOID)((ulonglong)local_a0 & 0xffffffffffff0000);
LAB_140006aa9:
      FID_conflict__Tidy_deallocate(local_60);
      return param_2;
    }
    uStack_98 = 0;
    local_90 = 0;
    uStack_88 = 7;
    local_a0 = (LPVOID)0x0;
    plVar6 = FUN_140003ef0((longlong *)&local_a0,psVar14);
    plVar7 = FUN_140003ef0(plVar6,(short *)local_60);
    local_80 = (undefined8 *****)0x0;
    uStack_78 = 0;
    local_70 = 0;
    local_68 = 0;
    plVar6 = plVar7;
    if (7 < (ulonglong)plVar7[3]) {
      plVar6 = (longlong *)*plVar7;
    }
    FUN_140001b00(&local_80,plVar6,plVar7[2]);
    if (7 < uStack_88) {
      pvVar11 = local_a0;
      if ((0xfff < uStack_88 * 2 + 2) &&
         (pvVar11 = *(LPVOID *)((longlong)local_a0 + -8),
         0x1f < (ulonglong)((longlong)local_a0 + (-8 - (longlong)pvVar11)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar11);
    }
    local_90 = 0;
    uStack_88 = 7;
    local_a0 = (LPVOID)((ulonglong)local_a0 & 0xffffffffffff0000);
    piVar8 = (int *)FUN_14001c8bc();
    bVar3 = FUN_14001c930(piVar8,0);
    if (bVar3) {
      FUN_140002e14(local_188,1);
      FUN_1400012f0(local_188,"Check [");
      pppppuVar13 = &local_80;
      if (7 < local_68) {
        pppppuVar13 = (undefined8 *****)local_80;
      }
      FUN_14000230c(local_188,pppppuVar13,local_70);
      FUN_1400012f0(local_188,"] file exit");
      puVar9 = FUN_14001c8bc();
      FUN_140006fb4((longlong)puVar9,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\AppLauncher.cpp",0xb7,
                    (undefined1 (*) [32])L"AppLauncher::getCfgFilePath",(longlong)local_188);
      FUN_140003a14((longlong)local_100);
      local_100[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_100);
    }
    bVar3 = FUN_14001f300((LPCWSTR)&local_80);
    uVar2 = local_70;
    if (bVar3) {
      *param_2 = 0;
      param_2[1] = 0;
      param_2[2] = 0;
      param_2[3] = 0;
      pppppuVar13 = &local_80;
      if (7 < local_68) {
        pppppuVar13 = (undefined8 *****)local_80;
      }
      if (0x7ffffffffffffffe < local_70) {
                    /* WARNING: Subroutine does not return */
        FUN_140004dbc();
      }
      param_2[3] = 7;
      if (local_70 < 8) {
        uVar15 = 0x10;
        puVar10 = param_2;
      }
      else {
        uVar15 = local_70 | 7;
        if (uVar15 < 0x7fffffffffffffff) {
          if (uVar15 < 10) {
            uVar15 = 10;
          }
          if (0x7fffffffffffffff < uVar15 + 1) {
                    /* WARNING: Subroutine does not return */
            FUN_140004bc4();
          }
          uVar12 = (uVar15 + 1) * 2;
          if (0xfff < uVar12) goto LAB_140006b70;
          if (uVar12 != 0) {
            puVar10 = (undefined8 *)FUN_140026798(uVar12);
          }
        }
        else {
          uVar12 = 0xfffffffffffffffe;
          uVar15 = 0x7ffffffffffffffe;
LAB_140006b70:
          puVar10 = (undefined8 *)FUN_140001794(uVar12);
        }
        *param_2 = puVar10;
        param_2[3] = uVar15;
        uVar15 = uVar2 * 2 + 2;
      }
      param_2[2] = uVar2;
      FUN_140027850(puVar10,pppppuVar13,uVar15);
      if (7 < local_68) {
        pppppuVar13 = (undefined8 *****)local_80;
        if ((0xfff < local_68 * 2 + 2) &&
           (pppppuVar13 = (undefined8 *****)local_80[-1],
           0x1f < (ulonglong)((longlong)local_80 + (-8 - (longlong)pppppuVar13)))) {
LAB_140006bef:
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(pppppuVar13);
      }
      local_70 = 0;
      local_68 = 7;
      local_80 = (undefined8 ****)((ulonglong)local_80 & 0xffffffffffff0000);
      goto LAB_140006aa9;
    }
    if (7 < local_68) {
      pppppuVar13 = (undefined8 *****)local_80;
      if ((0xfff < local_68 * 2 + 2) &&
         (pppppuVar13 = (undefined8 *****)local_80[-1],
         0x1f < (ulonglong)((longlong)local_80 + (-8 - (longlong)pppppuVar13)))) goto LAB_140006bef;
      thunk_FUN_14002d0c8(pppppuVar13);
    }
    psVar14 = psVar14 + 0x10;
  } while( true );
}

