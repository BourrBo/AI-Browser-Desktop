// FUN_14003a490 @ 14003a490

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_14003a490(byte *param_1,byte *param_2)

{
  byte bVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  undefined1 auStack_58 [32];
  byte local_38 [32];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  uVar3 = 0;
  uVar2 = uVar3;
  do {
    if (0x1f < uVar2) {
                    /* WARNING: Subroutine does not return */
      FUN_140026aa8();
    }
    local_38[uVar2] = 0;
    uVar2 = uVar2 + 1;
  } while ((longlong)uVar2 < 0x20);
  bVar1 = *param_2;
  while (bVar1 != 0) {
    param_2 = param_2 + 1;
    local_38[bVar1 >> 3] = local_38[bVar1 >> 3] | (byte)(1 << (bVar1 & 7));
    bVar1 = *param_2;
  }
  local_38[0] = local_38[0] | 1;
  while ((local_38[*param_1 >> 3] & (byte)(1 << (*param_1 & 7))) == 0) {
    uVar3 = (ulonglong)((int)uVar3 + 1);
    param_1 = param_1 + 1;
  }
  return (longlong)(int)uVar3;
}

