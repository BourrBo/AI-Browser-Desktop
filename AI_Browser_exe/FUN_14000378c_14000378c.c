// FUN_14000378c @ 14000378c

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_14000378c(undefined8 *param_1,undefined8 *param_2,char *param_3)

{
  size_t sVar1;
  LPVOID pvVar2;
  undefined1 auStack_78 [32];
  undefined8 *local_58;
  undefined8 uStack_50;
  LPVOID local_48;
  undefined8 uStack_40;
  undefined8 local_38;
  ulonglong uStack_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_78;
  local_48 = (LPVOID)0x0;
  uStack_40 = 0;
  local_38 = 0;
  uStack_30 = 0;
  local_58 = param_1;
  sVar1 = strlen(param_3);
  FUN_140001854(&local_48,(undefined8 *)param_3,sVar1);
  local_58 = (undefined8 *)*param_2;
  uStack_50 = param_2[1];
  FUN_140003348(param_1,&local_58,&local_48);
  if (0xf < uStack_30) {
    pvVar2 = local_48;
    if ((0xfff < uStack_30 + 1) &&
       (pvVar2 = *(LPVOID *)((longlong)local_48 + -8),
       0x1f < (ulonglong)((longlong)local_48 + (-8 - (longlong)pvVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar2);
  }
  *param_1 = std::system_error::vftable;
  return param_1;
}

