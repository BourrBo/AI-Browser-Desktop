// FUN_1400233d0 @ 1400233d0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_1400233d0(undefined8 *param_1)

{
  size_t sVar1;
  LPVOID pvVar2;
  undefined1 auStack_68 [40];
  undefined8 *local_40;
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_68;
  local_38 = (LPVOID)0x0;
  uStack_30 = 0;
  local_28 = 0;
  uStack_20 = 0;
  local_40 = param_1;
  sVar1 = strlen("GetSystemDirectory");
  FUN_140001854(&local_38,(undefined8 *)"GetSystemDirectory",sVar1);
  FUN_140022768(param_1,GetSystemDirectoryW_exref,&local_38);
  if (0xf < uStack_20) {
    pvVar2 = local_38;
    if ((0xfff < uStack_20 + 1) &&
       (pvVar2 = *(LPVOID *)((longlong)local_38 + -8),
       0x1f < (ulonglong)((longlong)local_38 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  return param_1;
}

