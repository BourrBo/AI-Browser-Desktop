// FUN_14001746c @ 14001746c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong * FUN_14001746c(longlong *param_1,char *param_2)

{
  size_t sVar1;
  LPVOID pvVar2;
  undefined8 ****ppppuVar3;
  undefined1 auStack_88 [40];
  longlong *local_60;
  undefined8 ***local_58 [2];
  ulonglong local_48;
  ulonglong local_40;
  LPVOID local_38;
  undefined8 uStack_30;
  undefined8 local_28;
  ulonglong uStack_20;
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_88;
  local_60 = param_1;
  FUN_140002e14(param_1,1);
  local_38 = (LPVOID)0x0;
  uStack_30 = 0;
  local_28 = 0;
  uStack_20 = 0;
  sVar1 = strlen(param_2);
  FUN_140001854(&local_38,(undefined8 *)param_2,sVar1);
  FUN_140024a4c((LPWSTR)local_58,(LPCSTR)&local_38);
  ppppuVar3 = local_58;
  if (7 < local_40) {
    ppppuVar3 = (undefined8 ****)local_58[0];
  }
  FUN_14000230c(param_1,ppppuVar3,local_48);
  FID_conflict__Tidy_deallocate((longlong *)local_58);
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

