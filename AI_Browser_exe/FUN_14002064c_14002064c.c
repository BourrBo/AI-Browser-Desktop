// FUN_14002064c @ 14002064c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_14002064c(undefined8 *param_1,undefined8 *param_2)

{
  ulonglong uVar1;
  short *psVar2;
  longlong *plVar3;
  undefined8 *puVar4;
  LPVOID pvVar5;
  ulonglong uVar6;
  undefined8 ****ppppuVar7;
  undefined8 *puVar8;
  ulonglong uVar9;
  undefined1 auStack_108 [40];
  undefined8 *local_e0;
  undefined8 ***local_d8;
  undefined8 uStack_d0;
  ulonglong local_c8;
  ulonglong local_c0;
  LPVOID local_b8;
  undefined8 uStack_b0;
  undefined8 local_a8;
  ulonglong uStack_a0;
  LPVOID local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  ulonglong uStack_80;
  LPVOID local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  ulonglong uStack_60;
  longlong local_58 [4];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_108;
  puVar4 = (undefined8 *)0x0;
  uStack_d0 = 0;
  local_c8 = 0;
  local_c0 = 7;
  local_d8 = (undefined8 ****)0x0;
  local_78 = (LPVOID)0x0;
  uStack_70 = 0;
  local_68 = 0;
  uStack_60 = 0;
  local_e0 = param_1;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])L"jvm.dll");
  FUN_140001934(&local_78,(undefined8 *)L"jvm.dll",uVar1);
  local_98 = (LPVOID)0x0;
  uStack_90 = 0;
  local_88 = 0;
  uStack_80 = 0;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])L"server");
  FUN_140001934(&local_98,(undefined8 *)L"server",uVar1);
  local_b8 = (LPVOID)0x0;
  uStack_b0 = 0;
  local_a8 = 0;
  uStack_a0 = 0;
  puVar8 = param_2;
  if (7 < (ulonglong)param_2[3]) {
    puVar8 = (undefined8 *)*param_2;
  }
  FUN_140001b00(&local_b8,puVar8,param_2[2]);
  psVar2 = (short *)FUN_140018e8c(local_58,(ushort *)&local_b8);
  plVar3 = FUN_140003ef0((longlong *)&local_d8,psVar2);
  plVar3 = FUN_140003ef0(plVar3,(short *)&local_98);
  FUN_140003ef0(plVar3,(short *)&local_78);
  FID_conflict__Tidy_deallocate(local_58);
  if (7 < uStack_a0) {
    pvVar5 = local_b8;
    if ((0xfff < uStack_a0 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)local_b8 + -8),
       0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  local_a8 = _DAT_140055c10;
  uStack_a0 = _UNK_140055c18;
  local_b8 = (LPVOID)((ulonglong)local_b8 & 0xffffffffffff0000);
  if (7 < uStack_80) {
    pvVar5 = local_98;
    if ((0xfff < uStack_80 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)local_98 + -8),
       0x1f < (ulonglong)((longlong)local_98 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  local_88 = _DAT_140055c10;
  uStack_80 = _UNK_140055c18;
  local_98 = (LPVOID)((ulonglong)local_98 & 0xffffffffffff0000);
  if (7 < uStack_60) {
    pvVar5 = local_78;
    if ((0xfff < uStack_60 * 2 + 2) &&
       (pvVar5 = *(LPVOID *)((longlong)local_78 + -8),
       0x1f < (ulonglong)((longlong)local_78 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar5);
  }
  uVar1 = local_c8;
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  ppppuVar7 = &local_d8;
  if (7 < local_c0) {
    ppppuVar7 = (undefined8 ****)local_d8;
  }
  if (0x7ffffffffffffffe < local_c8) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  param_1[3] = 7;
  if (local_c8 < 8) {
    uVar9 = 0x10;
    puVar4 = param_1;
    goto LAB_1400208f6;
  }
  uVar9 = local_c8 | 7;
  if (uVar9 < 0x7fffffffffffffff) {
    if (uVar9 < 10) {
      uVar9 = 10;
    }
    if (0x7fffffffffffffff < uVar9 + 1) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar6 = (uVar9 + 1) * 2;
    if (0xfff < uVar6) goto LAB_1400208d0;
    if (uVar6 != 0) {
      puVar4 = (undefined8 *)FUN_140026798(uVar6);
    }
  }
  else {
    uVar6 = 0xfffffffffffffffe;
    uVar9 = 0x7ffffffffffffffe;
LAB_1400208d0:
    puVar4 = (undefined8 *)FUN_140001794(uVar6);
  }
  *param_1 = puVar4;
  param_1[3] = uVar9;
  uVar9 = uVar1 * 2 + 2;
LAB_1400208f6:
  param_1[2] = uVar1;
  FUN_140027850(puVar4,ppppuVar7,uVar9);
  if (7 < local_c0) {
    ppppuVar7 = (undefined8 ****)local_d8;
    if ((0xfff < local_c0 * 2 + 2) &&
       (ppppuVar7 = (undefined8 ****)local_d8[-1],
       0x1f < (ulonglong)((longlong)local_d8 + (-8 - (longlong)ppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppuVar7);
  }
  return param_1;
}

