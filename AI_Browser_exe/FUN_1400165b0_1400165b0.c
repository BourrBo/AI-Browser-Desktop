// FUN_1400165b0 @ 1400165b0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_1400165b0(undefined8 *param_1)

{
  ulonglong uVar1;
  LPVOID pvVar2;
  undefined1 auStack_58 [32];
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_58;
  local_38 = (LPVOID)0x0;
  uStack_30 = 0;
  local_28 = 0;
  uStack_20 = 0;
  uVar1 = FUN_14002d22c((undefined1 (*) [32])L"Unknown exception caught");
  FUN_140001934(&local_38,(undefined8 *)L"Unknown exception caught",uVar1);
  FUN_14001632c(param_1,(longlong *)&local_38);
  if (7 < uStack_20) {
    pvVar2 = local_38;
    if ((0xfff < uStack_20 * 2 + 2) &&
       (pvVar2 = *(LPVOID *)((longlong)local_38 + -8),
       0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  return;
}

