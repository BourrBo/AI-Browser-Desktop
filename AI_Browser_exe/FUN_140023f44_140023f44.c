// FUN_140023f44 @ 140023f44

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_140023f44(undefined8 *param_1,short *param_2,int param_3)

{
  longlong *plVar1;
  undefined1 uVar2;
  ulonglong uVar3;
  undefined7 extraout_var;
  undefined7 extraout_var_00;
  undefined7 uVar4;
  LPVOID pvVar5;
  ulonglong uVar6;
  undefined1 auStack_58 [40];
  LPVOID local_30;
  undefined8 uStack_28;
  undefined8 local_20;
  ulonglong uStack_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_58;
  uVar3 = *(ulonglong *)(param_2 + 8);
  if ((ulonglong)param_1[2] < uVar3) {
    uVar3 = uVar3 & 0xffffffffffffff00;
  }
  else {
    plVar1 = param_1 + 2;
    local_30 = (LPVOID)0x0;
    uStack_28 = 0;
    local_20 = 0;
    uStack_18 = 0;
    if ((ulonglong)param_1[2] < *plVar1 - uVar3) {
                    /* WARNING: Subroutine does not return */
      FUN_14000ea34();
    }
    uVar6 = 0xffffffffffffffff;
    if (uVar3 != 0xffffffffffffffff) {
      uVar6 = uVar3;
    }
    if (7 < (ulonglong)param_1[3]) {
      param_1 = (undefined8 *)*param_1;
    }
    FUN_140001934(&local_30,(undefined8 *)((longlong)param_1 + (*plVar1 - uVar3) * 2),uVar6);
    uVar2 = FUN_140024030(&local_30,param_2,param_3);
    uVar4 = extraout_var;
    if (7 < uStack_18) {
      pvVar5 = local_30;
      if ((0xfff < uStack_18 * 2 + 2) &&
         (pvVar5 = *(LPVOID *)((longlong)local_30 + -8),
         0x1f < (ulonglong)((longlong)local_30 + (-8 - (longlong)pvVar5)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar5);
      uVar4 = extraout_var_00;
    }
    uVar3 = CONCAT71(uVar4,uVar2);
  }
  return uVar3;
}

