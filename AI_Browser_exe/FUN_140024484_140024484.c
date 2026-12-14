// FUN_140024484 @ 140024484

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_140024484(longlong *param_1,undefined8 *param_2,short *param_3,int param_4)

{
  ulonglong uVar1;
  ulonglong uVar2;
  undefined8 *puVar3;
  LPVOID pvVar4;
  ulonglong uVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  short *psVar8;
  ulonglong uVar9;
  undefined1 auStackY_a8 [32];
  LPVOID local_60;
  undefined8 uStack_58;
  undefined8 local_50;
  ulonglong uStack_48;
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_a8;
  uVar6 = 0;
  uVar1 = param_2[2];
  if ((uVar1 != 0) && (*(ulonglong *)(param_3 + 8) != 0)) {
    psVar8 = param_3;
    if (7 < *(ulonglong *)(param_3 + 0xc)) {
      psVar8 = *(short **)param_3;
    }
    uVar9 = param_2[3];
    puVar3 = param_2;
    if (7 < uVar9) {
      puVar3 = (undefined8 *)*param_2;
    }
    uVar2 = FUN_14001cd0c((longlong)puVar3,uVar1,0,psVar8,*(ulonglong *)(param_3 + 8));
    uVar5 = uVar1;
    while (uVar2 != 0xffffffffffffffff) {
      uVar7 = uVar2 - uVar6;
      if ((param_4 == 0) || (1 < uVar7)) {
        local_60 = (LPVOID)0x0;
        uStack_58 = 0;
        local_50 = 0;
        uStack_48 = 0;
        if (uVar5 < uVar6) {
                    /* WARNING: Subroutine does not return */
          FUN_14000ea34();
        }
        if (uVar2 == 0xffffffffffffffff) {
          uVar7 = 0xffffffffffffffff;
        }
        if (uVar5 - uVar6 < uVar7) {
          uVar7 = uVar5 - uVar6;
        }
        puVar3 = param_2;
        if (7 < uVar9) {
          puVar3 = (undefined8 *)*param_2;
        }
        FUN_140001934(&local_60,(undefined8 *)((longlong)puVar3 + uVar6 * 2),uVar7);
        FUN_14001f044(param_1,&local_60);
        if (7 < uStack_48) {
          pvVar4 = local_60;
          if ((0xfff < uStack_48 * 2 + 2) &&
             (pvVar4 = *(LPVOID *)((longlong)local_60 + -8),
             0x1f < (ulonglong)((longlong)local_60 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          thunk_FUN_14002d0c8(pvVar4);
        }
      }
      uVar7 = *(ulonglong *)(param_3 + 8);
      uVar6 = 0xffffffffffffffff;
      if (uVar2 <= ~uVar7) {
        uVar6 = uVar7 + uVar2;
      }
      psVar8 = param_3;
      if (7 < *(ulonglong *)(param_3 + 0xc)) {
        psVar8 = *(short **)param_3;
      }
      uVar9 = param_2[3];
      puVar3 = param_2;
      if (7 < uVar9) {
        puVar3 = (undefined8 *)*param_2;
      }
      uVar5 = param_2[2];
      uVar2 = FUN_14001cd0c((longlong)puVar3,uVar5,uVar6,psVar8,uVar7);
    }
    if ((param_4 == 0) || (uVar6 < uVar1)) {
      local_60 = (LPVOID)0x0;
      uStack_58 = 0;
      local_50 = 0;
      uStack_48 = 0;
      if (uVar5 < uVar6) {
                    /* WARNING: Subroutine does not return */
        FUN_14000ea34();
      }
      uVar2 = uVar1 - uVar6;
      if (uVar5 - uVar6 < uVar1 - uVar6) {
        uVar2 = uVar5 - uVar6;
      }
      if (7 < uVar9) {
        param_2 = (undefined8 *)*param_2;
      }
      FUN_140001934(&local_60,(undefined8 *)((longlong)param_2 + uVar6 * 2),uVar2);
      FUN_14001f044(param_1,&local_60);
      if (7 < uStack_48) {
        pvVar4 = local_60;
        if ((0xfff < uStack_48 * 2 + 2) &&
           (pvVar4 = *(LPVOID *)((longlong)local_60 + -8),
           0x1f < (ulonglong)((longlong)local_60 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
          FUN_14002d050();
        }
        thunk_FUN_14002d0c8(pvVar4);
      }
    }
  }
  return;
}

