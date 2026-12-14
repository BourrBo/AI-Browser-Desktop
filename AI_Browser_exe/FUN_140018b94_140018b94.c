// FUN_140018b94 @ 140018b94

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 * FUN_140018b94(undefined8 *param_1,short *param_2,short *param_3)

{
  ulonglong *puVar1;
  ulonglong *puVar2;
  short *psVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  undefined8 ****ppppuVar7;
  undefined8 ****ppppuVar8;
  uint uVar9;
  ulonglong uVar10;
  undefined1 auStack_e8 [32];
  uint local_c8;
  undefined8 *local_c0;
  undefined8 ***local_b8;
  undefined8 uStack_b0;
  ulonglong local_a8;
  ulonglong local_a0;
  undefined8 ***local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  ulonglong uStack_80;
  undefined8 ***local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  ulonglong uStack_60;
  longlong local_58 [4];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_e8;
  local_c8 = 0;
  puVar1 = (ulonglong *)(param_2 + 8);
  local_c0 = param_1;
  if (*puVar1 == 0) {
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    param_2 = param_3;
    if (7 < *(ulonglong *)(param_3 + 0xc)) {
      param_2 = *(short **)param_3;
    }
    uVar10 = *(ulonglong *)(param_3 + 8);
  }
  else {
    puVar2 = (ulonglong *)(param_3 + 8);
    if (*puVar2 != 0) {
      FUN_1400192a0(local_58,(undefined8 *)param_2);
      psVar3 = param_3;
      if (7 < *(ulonglong *)(param_3 + 0xc)) {
        psVar3 = *(short **)param_3;
      }
      if ((*psVar3 == 0x5c) || (*psVar3 == 0x2f)) {
        local_78 = (undefined8 ****)0x0;
        uStack_70 = 0;
        local_68 = 0;
        uStack_60 = 0;
        if (*puVar2 == 0) {
                    /* WARNING: Subroutine does not return */
          FUN_14000ea34();
        }
        uVar4 = *puVar2 - 1;
        uVar10 = 0xffffffffffffffff;
        if (uVar4 != 0xffffffffffffffff) {
          uVar10 = uVar4;
        }
        if (7 < *(ulonglong *)(param_3 + 0xc)) {
          param_3 = *(short **)param_3;
        }
        FUN_140001934(&local_78,(undefined8 *)(param_3 + 1),uVar10);
        ppppuVar7 = &local_78;
        uVar9 = 10;
        ppppuVar8 = (undefined8 ****)local_78;
      }
      else {
        local_98 = (undefined8 ****)0x0;
        uStack_90 = 0;
        local_88 = 0;
        uStack_80 = 0;
        if (7 < *(ulonglong *)(param_3 + 0xc)) {
          param_3 = *(short **)param_3;
        }
        FUN_140001b00(&local_98,(undefined8 *)param_3,*puVar2);
        ppppuVar7 = &local_98;
        uVar9 = 4;
        ppppuVar8 = (undefined8 ****)local_98;
      }
      local_b8 = (undefined8 ****)0x0;
      uStack_b0 = 0;
      local_a8 = 0;
      local_a0 = 0;
      if (ppppuVar7[3] < (undefined8 ***)0x8) {
        ppppuVar8 = ppppuVar7;
      }
      local_c8 = uVar9;
      FUN_140001b00(&local_b8,ppppuVar8,(ulonglong)ppppuVar7[2]);
      if ((uVar9 & 4) != 0) {
        uVar9 = uVar9 & 0xfffffffb;
        if (7 < uStack_80) {
          ppppuVar7 = (undefined8 ****)local_98;
          if ((0xfff < uStack_80 * 2 + 2) &&
             (ppppuVar7 = (undefined8 ****)local_98[-1],
             0x1f < (ulonglong)((longlong)local_98 + (-8 - (longlong)ppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          thunk_FUN_14002d0c8(ppppuVar7);
        }
        local_88 = _DAT_140055c10;
        uStack_80 = _UNK_140055c18;
        local_98 = (undefined8 ***)((ulonglong)local_98 & 0xffffffffffff0000);
      }
      if ((uVar9 & 2) != 0) {
        if (7 < uStack_60) {
          ppppuVar7 = (undefined8 ****)local_78;
          if ((0xfff < uStack_60 * 2 + 2) &&
             (ppppuVar7 = (undefined8 ****)local_78[-1],
             0x1f < (ulonglong)((longlong)local_78 + (-8 - (longlong)ppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          thunk_FUN_14002d0c8(ppppuVar7);
        }
        local_68 = _DAT_140055c10;
        uStack_60 = _UNK_140055c18;
        local_78 = (undefined8 ***)((ulonglong)local_78 & 0xffffffffffff0000);
      }
      puVar5 = FUN_140018a4c(local_58,1,0x5c);
      ppppuVar7 = &local_b8;
      if (7 < local_a0) {
        ppppuVar7 = (undefined8 ****)local_b8;
      }
      puVar6 = FID_conflict_append(puVar5,ppppuVar7,local_a8);
      *param_1 = 0;
      param_1[1] = 0;
      param_1[2] = 0;
      param_1[3] = 0;
      puVar5 = puVar6;
      if (7 < (ulonglong)puVar6[3]) {
        puVar5 = (undefined8 *)*puVar6;
      }
      FUN_140001b00(param_1,puVar5,puVar6[2]);
      if (7 < local_a0) {
        ppppuVar7 = (undefined8 ****)local_b8;
        if ((0xfff < local_a0 * 2 + 2) &&
           (ppppuVar7 = (undefined8 ****)local_b8[-1],
           0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)ppppuVar7)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(ppppuVar7);
      }
      local_a8 = 0;
      local_a0 = 7;
      local_b8 = (undefined8 ***)((ulonglong)local_b8 & 0xffffffffffff0000);
      FID_conflict__Tidy_deallocate(local_58);
      return param_1;
    }
    *param_1 = 0;
    param_1[1] = 0;
    param_1[2] = 0;
    param_1[3] = 0;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      param_2 = *(short **)param_2;
    }
    uVar10 = *puVar1;
  }
  FUN_140001b00(param_1,(undefined8 *)param_2,uVar10);
  return param_1;
}

