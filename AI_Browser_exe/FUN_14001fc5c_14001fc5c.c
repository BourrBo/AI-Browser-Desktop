// FUN_14001fc5c @ 14001fc5c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001fc5c(undefined8 *param_1)

{
  ulonglong uVar1;
  LPVOID pvVar2;
  undefined1 auStack_58 [40];
  LPVOID local_30;
  undefined8 uStack_28;
  undefined8 local_20;
  ulonglong uStack_18;
  ulonglong local_10;
  
  local_10 = DAT_140071348 ^ (ulonglong)auStack_58;
  if (*(char *)(param_1 + 1) == '\0') {
    local_30 = (LPVOID)0x0;
    uStack_28 = 0;
    local_20 = 0;
    uStack_18 = 0;
    uVar1 = FUN_14002d22c((undefined1 (*) [32])L"PATH");
    FUN_140001934(&local_30,(undefined8 *)L"PATH",uVar1);
    FUN_14002348c((LPCWSTR)&local_30,(LPCWSTR)*param_1);
    if (7 < uStack_18) {
      pvVar2 = local_30;
      if ((0xfff < uStack_18 * 2 + 2) &&
         (pvVar2 = *(LPVOID *)((longlong)local_30 + -8),
         0x1f < (ulonglong)((longlong)local_30 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(pvVar2);
    }
  }
  return;
}

