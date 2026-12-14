// FUN_1400246e4 @ 1400246e4

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

ulonglong FUN_1400246e4(undefined8 *param_1,short *param_2,int param_3)

{
  undefined1 uVar1;
  undefined7 extraout_var;
  undefined7 extraout_var_00;
  undefined7 uVar2;
  LPVOID pvVar3;
  undefined1 auStack_58 [40];
  LPVOID local_30;
  undefined8 uStack_28;
  undefined8 local_20;
  ulonglong uStack_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_58;
  if ((ulonglong)param_1[2] < *(ulonglong *)(param_2 + 8)) {
    local_10 = local_10 & 0xffffffffffffff00;
  }
  else {
    local_30 = (LPVOID)0x0;
    uStack_28 = 0;
    local_20 = 0;
    uStack_18 = 0;
    if (7 < (ulonglong)param_1[3]) {
      param_1 = (undefined8 *)*param_1;
    }
    FUN_140001934(&local_30,param_1,*(ulonglong *)(param_2 + 8));
    uVar1 = FUN_140024030(&local_30,param_2,param_3);
    uVar2 = extraout_var;
    if (7 < uStack_18) {
      pvVar3 = local_30;
      if ((0xfff < uStack_18 * 2 + 2) &&
         (pvVar3 = *(LPVOID *)((longlong)local_30 + -8),
         0x1f < (ulonglong)((longlong)local_30 + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar3);
      uVar2 = extraout_var_00;
    }
    local_10 = CONCAT71(uVar2,uVar1);
  }
  return local_10;
}

