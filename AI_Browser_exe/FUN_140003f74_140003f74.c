// FUN_140003f74 @ 140003f74

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

byte FUN_140003f74(undefined8 *param_1,undefined8 *param_2)

{
  undefined1 (*pauVar1) [32];
  uint uVar2;
  ulonglong uVar3;
  LPVOID pvVar4;
  undefined1 auStack_78 [32];
  LPVOID local_58;
  undefined8 uStack_50;
  undefined8 local_48;
  ulonglong uStack_40;
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_78;
  pauVar1 = (undefined1 (*) [32])*param_2;
  local_38 = (LPVOID)0x0;
  uStack_30 = 0;
  local_28 = 0;
  uStack_20 = 0;
  uVar3 = FUN_14002d22c(pauVar1);
  FUN_140001934(&local_38,(undefined8 *)pauVar1,uVar3);
  pauVar1 = (undefined1 (*) [32])*param_1;
  local_58 = (LPVOID)0x0;
  uStack_50 = 0;
  local_48 = 0;
  uStack_40 = 0;
  uVar3 = FUN_14002d22c(pauVar1);
  FUN_140001934(&local_58,(undefined8 *)pauVar1,uVar3);
  uVar2 = FUN_140005070(&local_58,(ushort *)&local_38);
  if (7 < uStack_40) {
    pvVar4 = local_58;
    if ((0xfff < uStack_40 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_58 + -8),
       0x1f < (ulonglong)((longlong)local_58 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  local_48 = _DAT_140055c10;
  uStack_40 = _UNK_140055c18;
  local_58 = (LPVOID)((ulonglong)local_58 & 0xffffffffffff0000);
  if (7 < uStack_20) {
    pvVar4 = local_38;
    if ((0xfff < uStack_20 * 2 + 2) &&
       (pvVar4 = *(LPVOID *)((longlong)local_38 + -8),
       0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar4)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar4);
  }
  return (byte)(uVar2 >> 0x1f);
}

